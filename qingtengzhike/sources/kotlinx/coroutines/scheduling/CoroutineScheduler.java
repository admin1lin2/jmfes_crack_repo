package kotlinx.coroutines.scheduling;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.random.Random;
import kotlinx.coroutines.C2762c;
import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.internal.C2837w;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;
import p124r4.C3308f;

/* loaded from: classes.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* renamed from: c */
    public final int f12700c;
    volatile /* synthetic */ long controlState;

    /* renamed from: f */
    public final int f12701f;

    /* renamed from: g */
    public final long f12702g;

    /* renamed from: h */
    public final String f12703h;

    /* renamed from: i */
    public final C2876c f12704i;

    /* renamed from: j */
    public final C2876c f12705j;

    /* renamed from: k */
    public final C2837w<C2873c> f12706k;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: l */
    public static final C2871a f12695l = new C2871a(null);

    /* renamed from: p */
    public static final C2840z f12699p = new C2840z("NOT_IN_STACK");

    /* renamed from: m */
    private static final /* synthetic */ AtomicLongFieldUpdater f12696m = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* renamed from: n */
    static final /* synthetic */ AtomicLongFieldUpdater f12697n = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* renamed from: o */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12698o = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$a */
    public static final class C2871a {
        private C2871a() {
        }

        public /* synthetic */ C2871a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$b */
    public /* synthetic */ class C2872b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12708a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            iArr[WorkerState.PARKING.ordinal()] = 1;
            iArr[WorkerState.BLOCKING.ordinal()] = 2;
            iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            iArr[WorkerState.DORMANT.ordinal()] = 4;
            iArr[WorkerState.TERMINATED.ordinal()] = 5;
            f12708a = iArr;
        }
    }

    /* renamed from: kotlinx.coroutines.scheduling.CoroutineScheduler$c */
    public final class C2873c extends Thread {

        /* renamed from: l */
        static final /* synthetic */ AtomicIntegerFieldUpdater f12709l = AtomicIntegerFieldUpdater.newUpdater(C2873c.class, "workerCtl");

        /* renamed from: c */
        public final C2887n f12710c;

        /* renamed from: f */
        public WorkerState f12711f;

        /* renamed from: g */
        private long f12712g;

        /* renamed from: h */
        private long f12713h;

        /* renamed from: i */
        private int f12714i;
        private volatile int indexInArray;

        /* renamed from: j */
        public boolean f12715j;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private C2873c() {
            setDaemon(true);
            this.f12710c = new C2887n();
            this.f12711f = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.f12699p;
            this.f12714i = Random.Default.nextInt();
        }

        public C2873c(int i6) {
            this();
            m14903o(i6);
        }

        /* renamed from: b */
        private final void m14886b(int i6) {
            if (i6 == 0) {
                return;
            }
            CoroutineScheduler.f12697n.addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.f12711f != WorkerState.TERMINATED) {
                this.f12711f = WorkerState.DORMANT;
            }
        }

        /* renamed from: c */
        private final void m14887c(int i6) {
            if (i6 != 0 && m14905s(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.m14878E();
            }
        }

        /* renamed from: d */
        private final void m14888d(AbstractRunnableC2880g abstractRunnableC2880g) {
            int mo14910b = abstractRunnableC2880g.f12727f.mo14910b();
            m14890i(mo14910b);
            m14887c(mo14910b);
            CoroutineScheduler.this.m14883y(abstractRunnableC2880g);
            m14886b(mo14910b);
        }

        /* renamed from: e */
        private final AbstractRunnableC2880g m14889e(boolean z5) {
            AbstractRunnableC2880g m14893m;
            AbstractRunnableC2880g m14893m2;
            if (z5) {
                boolean z6 = m14902k(CoroutineScheduler.this.f12700c * 2) == 0;
                if (z6 && (m14893m2 = m14893m()) != null) {
                    return m14893m2;
                }
                AbstractRunnableC2880g m14922h = this.f12710c.m14922h();
                if (m14922h != null) {
                    return m14922h;
                }
                if (!z6 && (m14893m = m14893m()) != null) {
                    return m14893m;
                }
            } else {
                AbstractRunnableC2880g m14893m3 = m14893m();
                if (m14893m3 != null) {
                    return m14893m3;
                }
            }
            return m14897t(false);
        }

        /* renamed from: i */
        private final void m14890i(int i6) {
            this.f12712g = 0L;
            if (this.f12711f == WorkerState.PARKING) {
                this.f12711f = WorkerState.BLOCKING;
            }
        }

        /* renamed from: j */
        private final boolean m14891j() {
            return this.nextParkedWorker != CoroutineScheduler.f12699p;
        }

        /* renamed from: l */
        private final void m14892l() {
            if (this.f12712g == 0) {
                this.f12712g = System.nanoTime() + CoroutineScheduler.this.f12702g;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.f12702g);
            if (System.nanoTime() - this.f12712g >= 0) {
                this.f12712g = 0L;
                m14898u();
            }
        }

        /* renamed from: m */
        private final AbstractRunnableC2880g m14893m() {
            C2876c c2876c;
            if (m14902k(2) == 0) {
                AbstractRunnableC2880g m14690d = CoroutineScheduler.this.f12704i.m14690d();
                if (m14690d != null) {
                    return m14690d;
                }
                c2876c = CoroutineScheduler.this.f12705j;
            } else {
                AbstractRunnableC2880g m14690d2 = CoroutineScheduler.this.f12705j.m14690d();
                if (m14690d2 != null) {
                    return m14690d2;
                }
                c2876c = CoroutineScheduler.this.f12704i;
            }
            return c2876c.m14690d();
        }

        /* renamed from: n */
        private final void m14894n() {
            loop0: while (true) {
                boolean z5 = false;
                while (!CoroutineScheduler.this.isTerminated() && this.f12711f != WorkerState.TERMINATED) {
                    AbstractRunnableC2880g m14899f = m14899f(this.f12715j);
                    if (m14899f != null) {
                        this.f12713h = 0L;
                        m14888d(m14899f);
                    } else {
                        this.f12715j = false;
                        if (this.f12713h == 0) {
                            m14896r();
                        } else if (z5) {
                            m14905s(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f12713h);
                            this.f12713h = 0L;
                        } else {
                            z5 = true;
                        }
                    }
                }
            }
            m14905s(WorkerState.TERMINATED);
        }

        /* renamed from: q */
        private final boolean m14895q() {
            boolean z5;
            if (this.f12711f == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            while (true) {
                long j6 = coroutineScheduler.controlState;
                if (((int) ((9223367638808264704L & j6) >> 42)) == 0) {
                    z5 = false;
                    break;
                }
                if (CoroutineScheduler.f12697n.compareAndSet(coroutineScheduler, j6, j6 - 4398046511104L)) {
                    z5 = true;
                    break;
                }
            }
            if (!z5) {
                return false;
            }
            this.f12711f = WorkerState.CPU_ACQUIRED;
            return true;
        }

        /* renamed from: r */
        private final void m14896r() {
            if (!m14891j()) {
                CoroutineScheduler.this.m14881s(this);
                return;
            }
            this.workerCtl = -1;
            while (m14891j() && this.workerCtl == -1 && !CoroutineScheduler.this.isTerminated() && this.f12711f != WorkerState.TERMINATED) {
                m14905s(WorkerState.PARKING);
                Thread.interrupted();
                m14892l();
            }
        }

        /* renamed from: t */
        private final AbstractRunnableC2880g m14897t(boolean z5) {
            int i6 = (int) (CoroutineScheduler.this.controlState & 2097151);
            if (i6 < 2) {
                return null;
            }
            int m14902k = m14902k(i6);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            int i7 = 0;
            long j6 = Long.MAX_VALUE;
            while (i7 < i6) {
                i7++;
                m14902k++;
                if (m14902k > i6) {
                    m14902k = 1;
                }
                C2873c m14717b = coroutineScheduler.f12706k.m14717b(m14902k);
                if (m14717b != null && m14717b != this) {
                    C2887n c2887n = this.f12710c;
                    C2887n c2887n2 = m14717b.f12710c;
                    long m14923k = z5 ? c2887n.m14923k(c2887n2) : c2887n.m14924l(c2887n2);
                    if (m14923k == -1) {
                        return this.f12710c.m14922h();
                    }
                    if (m14923k > 0) {
                        j6 = Math.min(j6, m14923k);
                    }
                }
            }
            if (j6 == Long.MAX_VALUE) {
                j6 = 0;
            }
            this.f12713h = j6;
            return null;
        }

        /* renamed from: u */
        private final void m14898u() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.f12706k) {
                if (coroutineScheduler.isTerminated()) {
                    return;
                }
                if (((int) (coroutineScheduler.controlState & 2097151)) <= coroutineScheduler.f12700c) {
                    return;
                }
                if (f12709l.compareAndSet(this, -1, 1)) {
                    int m14900g = m14900g();
                    m14903o(0);
                    coroutineScheduler.m14882u(this, m14900g, 0);
                    int andDecrement = (int) (CoroutineScheduler.f12697n.getAndDecrement(coroutineScheduler) & 2097151);
                    if (andDecrement != m14900g) {
                        C2873c m14717b = coroutineScheduler.f12706k.m14717b(andDecrement);
                        C2706h.m14202c(m14717b);
                        C2873c c2873c = m14717b;
                        coroutineScheduler.f12706k.m14718c(m14900g, c2873c);
                        c2873c.m14903o(m14900g);
                        coroutineScheduler.m14882u(c2873c, andDecrement, m14900g);
                    }
                    coroutineScheduler.f12706k.m14718c(andDecrement, null);
                    C2449h c2449h = C2449h.f11828a;
                    this.f12711f = WorkerState.TERMINATED;
                }
            }
        }

        /* renamed from: f */
        public final AbstractRunnableC2880g m14899f(boolean z5) {
            AbstractRunnableC2880g m14690d;
            if (m14895q()) {
                return m14889e(z5);
            }
            if (!z5 || (m14690d = this.f12710c.m14922h()) == null) {
                m14690d = CoroutineScheduler.this.f12705j.m14690d();
            }
            return m14690d == null ? m14897t(true) : m14690d;
        }

        /* renamed from: g */
        public final int m14900g() {
            return this.indexInArray;
        }

        /* renamed from: h */
        public final Object m14901h() {
            return this.nextParkedWorker;
        }

        /* renamed from: k */
        public final int m14902k(int i6) {
            int i7 = this.f12714i;
            int i8 = i7 ^ (i7 << 13);
            int i9 = i8 ^ (i8 >> 17);
            int i10 = i9 ^ (i9 << 5);
            this.f12714i = i10;
            int i11 = i6 - 1;
            return (i11 & i6) == 0 ? i10 & i11 : (i10 & Integer.MAX_VALUE) % i6;
        }

        /* renamed from: o */
        public final void m14903o(int i6) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.f12703h);
            sb.append("-worker-");
            sb.append(i6 == 0 ? "TERMINATED" : String.valueOf(i6));
            setName(sb.toString());
            this.indexInArray = i6;
        }

        /* renamed from: p */
        public final void m14904p(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m14894n();
        }

        /* renamed from: s */
        public final boolean m14905s(WorkerState workerState) {
            WorkerState workerState2 = this.f12711f;
            boolean z5 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z5) {
                CoroutineScheduler.f12697n.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f12711f = workerState;
            }
            return z5;
        }
    }

    public CoroutineScheduler(int i6, int i7, long j6, String str) {
        this.f12700c = i6;
        this.f12701f = i7;
        this.f12702g = j6;
        this.f12703h = str;
        if (!(i6 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i6 + " should be at least 1").toString());
        }
        if (!(i7 >= i6)) {
            throw new IllegalArgumentException(("Max pool size " + i7 + " should be greater than or equals to core pool size " + i6).toString());
        }
        if (!(i7 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i7 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j6 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j6 + " must be positive").toString());
        }
        this.f12704i = new C2876c();
        this.f12705j = new C2876c();
        this.parkedWorkersStack = 0L;
        this.f12706k = new C2837w<>(i6 + 1);
        this.controlState = i6 << 42;
        this._isTerminated = 0;
    }

    /* renamed from: D */
    private final void m14866D(boolean z5) {
        long addAndGet = f12697n.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        if (z5 || m14870I() || m14868G(addAndGet)) {
            return;
        }
        m14870I();
    }

    /* renamed from: F */
    private final AbstractRunnableC2880g m14867F(C2873c c2873c, AbstractRunnableC2880g abstractRunnableC2880g, boolean z5) {
        if (c2873c == null || c2873c.f12711f == WorkerState.TERMINATED) {
            return abstractRunnableC2880g;
        }
        if (abstractRunnableC2880g.f12727f.mo14910b() == 0 && c2873c.f12711f == WorkerState.BLOCKING) {
            return abstractRunnableC2880g;
        }
        c2873c.f12715j = true;
        return c2873c.f12710c.m14918a(abstractRunnableC2880g, z5);
    }

    /* renamed from: G */
    private final boolean m14868G(long j6) {
        int m16643b;
        m16643b = C3308f.m16643b(((int) (2097151 & j6)) - ((int) ((j6 & 4398044413952L) >> 21)), 0);
        if (m16643b < this.f12700c) {
            int m14872f = m14872f();
            if (m14872f == 1 && this.f12700c > 1) {
                m14872f();
            }
            if (m14872f > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    static /* synthetic */ boolean m14869H(CoroutineScheduler coroutineScheduler, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = coroutineScheduler.controlState;
        }
        return coroutineScheduler.m14868G(j6);
    }

    /* renamed from: I */
    private final boolean m14870I() {
        C2873c m14876q;
        do {
            m14876q = m14876q();
            if (m14876q == null) {
                return false;
            }
        } while (!C2873c.f12709l.compareAndSet(m14876q, -1, 0));
        LockSupport.unpark(m14876q);
        return true;
    }

    /* renamed from: c */
    private final boolean m14871c(AbstractRunnableC2880g abstractRunnableC2880g) {
        return (abstractRunnableC2880g.f12727f.mo14910b() == 1 ? this.f12705j : this.f12704i).m14687a(abstractRunnableC2880g);
    }

    /* renamed from: f */
    private final int m14872f() {
        int m16643b;
        synchronized (this.f12706k) {
            if (isTerminated()) {
                return -1;
            }
            long j6 = this.controlState;
            int i6 = (int) (j6 & 2097151);
            m16643b = C3308f.m16643b(i6 - ((int) ((j6 & 4398044413952L) >> 21)), 0);
            if (m16643b >= this.f12700c) {
                return 0;
            }
            if (i6 >= this.f12701f) {
                return 0;
            }
            int i7 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i7 > 0 && this.f12706k.m14717b(i7) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            C2873c c2873c = new C2873c(i7);
            this.f12706k.m14718c(i7, c2873c);
            if (!(i7 == ((int) (2097151 & f12697n.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c2873c.start();
            return m16643b + 1;
        }
    }

    /* renamed from: h */
    private final C2873c m14873h() {
        Thread currentThread = Thread.currentThread();
        C2873c c2873c = currentThread instanceof C2873c ? (C2873c) currentThread : null;
        if (c2873c != null && C2706h.m14200a(CoroutineScheduler.this, this)) {
            return c2873c;
        }
        return null;
    }

    /* renamed from: l */
    public static /* synthetic */ void m14874l(CoroutineScheduler coroutineScheduler, Runnable runnable, InterfaceC2881h interfaceC2881h, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            interfaceC2881h = C2884k.f12735f;
        }
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        coroutineScheduler.m14880j(runnable, interfaceC2881h, z5);
    }

    /* renamed from: p */
    private final int m14875p(C2873c c2873c) {
        int m14900g;
        do {
            Object m14901h = c2873c.m14901h();
            if (m14901h == f12699p) {
                return -1;
            }
            if (m14901h == null) {
                return 0;
            }
            c2873c = (C2873c) m14901h;
            m14900g = c2873c.m14900g();
        } while (m14900g == 0);
        return m14900g;
    }

    /* renamed from: q */
    private final C2873c m14876q() {
        while (true) {
            long j6 = this.parkedWorkersStack;
            C2873c m14717b = this.f12706k.m14717b((int) (2097151 & j6));
            if (m14717b == null) {
                return null;
            }
            long j7 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j6) & (-2097152);
            int m14875p = m14875p(m14717b);
            if (m14875p >= 0 && f12696m.compareAndSet(this, j6, m14875p | j7)) {
                m14717b.m14904p(f12699p);
                return m14717b;
            }
        }
    }

    /* renamed from: C */
    public final void m14877C(long j6) {
        int i6;
        if (f12698o.compareAndSet(this, 0, 1)) {
            C2873c m14873h = m14873h();
            synchronized (this.f12706k) {
                i6 = (int) (this.controlState & 2097151);
            }
            if (1 <= i6) {
                int i7 = 1;
                while (true) {
                    int i8 = i7 + 1;
                    C2873c m14717b = this.f12706k.m14717b(i7);
                    C2706h.m14202c(m14717b);
                    C2873c c2873c = m14717b;
                    if (c2873c != m14873h) {
                        while (c2873c.isAlive()) {
                            LockSupport.unpark(c2873c);
                            c2873c.join(j6);
                        }
                        c2873c.f12710c.m14921g(this.f12705j);
                    }
                    if (i7 == i6) {
                        break;
                    } else {
                        i7 = i8;
                    }
                }
            }
            this.f12705j.m14688b();
            this.f12704i.m14688b();
            while (true) {
                AbstractRunnableC2880g m14899f = m14873h == null ? null : m14873h.m14899f(true);
                if (m14899f == null && (m14899f = this.f12704i.m14690d()) == null && (m14899f = this.f12705j.m14690d()) == null) {
                    break;
                } else {
                    m14883y(m14899f);
                }
            }
            if (m14873h != null) {
                m14873h.m14905s(WorkerState.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    /* renamed from: E */
    public final void m14878E() {
        if (m14870I() || m14869H(this, 0L, 1, null)) {
            return;
        }
        m14870I();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m14877C(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m14874l(this, runnable, null, false, 6, null);
    }

    /* renamed from: g */
    public final AbstractRunnableC2880g m14879g(Runnable runnable, InterfaceC2881h interfaceC2881h) {
        long mo14906a = C2884k.f12734e.mo14906a();
        if (!(runnable instanceof AbstractRunnableC2880g)) {
            return new C2883j(runnable, mo14906a, interfaceC2881h);
        }
        AbstractRunnableC2880g abstractRunnableC2880g = (AbstractRunnableC2880g) runnable;
        abstractRunnableC2880g.f12726c = mo14906a;
        abstractRunnableC2880g.f12727f = interfaceC2881h;
        return abstractRunnableC2880g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    /* renamed from: j */
    public final void m14880j(Runnable runnable, InterfaceC2881h interfaceC2881h, boolean z5) {
        C2762c.m14469a();
        AbstractRunnableC2880g m14879g = m14879g(runnable, interfaceC2881h);
        C2873c m14873h = m14873h();
        AbstractRunnableC2880g m14867F = m14867F(m14873h, m14879g, z5);
        if (m14867F != null && !m14871c(m14867F)) {
            throw new RejectedExecutionException(C2706h.m14211l(this.f12703h, " was terminated"));
        }
        boolean z6 = z5 && m14873h != null;
        if (m14879g.f12727f.mo14910b() != 0) {
            m14866D(z6);
        } else {
            if (z6) {
                return;
            }
            m14878E();
        }
    }

    /* renamed from: s */
    public final boolean m14881s(C2873c c2873c) {
        long j6;
        long j7;
        int m14900g;
        if (c2873c.m14901h() != f12699p) {
            return false;
        }
        do {
            j6 = this.parkedWorkersStack;
            j7 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j6) & (-2097152);
            m14900g = c2873c.m14900g();
            c2873c.m14904p(this.f12706k.m14717b((int) (2097151 & j6)));
        } while (!f12696m.compareAndSet(this, j6, j7 | m14900g));
        return true;
    }

    public String toString() {
        StringBuilder sb;
        char c6;
        ArrayList arrayList = new ArrayList();
        int m14716a = this.f12706k.m14716a();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i11 < m14716a) {
            int i12 = i11 + 1;
            C2873c m14717b = this.f12706k.m14717b(i11);
            if (m14717b != null) {
                int m14920f = m14717b.f12710c.m14920f();
                int i13 = C2872b.f12708a[m14717b.f12711f.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        i7++;
                        sb = new StringBuilder();
                        sb.append(m14920f);
                        c6 = 'b';
                    } else if (i13 == 3) {
                        i6++;
                        sb = new StringBuilder();
                        sb.append(m14920f);
                        c6 = 'c';
                    } else if (i13 == 4) {
                        i9++;
                        if (m14920f > 0) {
                            sb = new StringBuilder();
                            sb.append(m14920f);
                            c6 = 'd';
                        }
                    } else if (i13 == 5) {
                        i10++;
                    }
                    sb.append(c6);
                    arrayList.add(sb.toString());
                } else {
                    i8++;
                }
            }
            i11 = i12;
        }
        long j6 = this.controlState;
        return this.f12703h + '@' + C2799g0.m14566b(this) + "[Pool Size {core = " + this.f12700c + ", max = " + this.f12701f + "}, Worker States {CPU = " + i6 + ", blocking = " + i7 + ", parked = " + i8 + ", dormant = " + i9 + ", terminated = " + i10 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f12704i.m14689c() + ", global blocking queue size = " + this.f12705j.m14689c() + ", Control State {created workers= " + ((int) (2097151 & j6)) + ", blocking tasks = " + ((int) ((4398044413952L & j6) >> 21)) + ", CPUs acquired = " + (this.f12700c - ((int) ((9223367638808264704L & j6) >> 42))) + "}]";
    }

    /* renamed from: u */
    public final void m14882u(C2873c c2873c, int i6, int i7) {
        while (true) {
            long j6 = this.parkedWorkersStack;
            int i8 = (int) (2097151 & j6);
            long j7 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j6) & (-2097152);
            if (i8 == i6) {
                i8 = i7 == 0 ? m14875p(c2873c) : i7;
            }
            if (i8 >= 0 && f12696m.compareAndSet(this, j6, j7 | i8)) {
                return;
            }
        }
    }

    /* renamed from: y */
    public final void m14883y(AbstractRunnableC2880g abstractRunnableC2880g) {
        try {
            abstractRunnableC2880g.run();
        } finally {
            try {
            } finally {
            }
        }
    }
}
