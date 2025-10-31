package p006a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p160x4.C3479d;

/* renamed from: a5.e */
/* loaded from: classes.dex */
public final class C0027e {

    /* renamed from: h */
    public static final b f164h = new b(null);

    /* renamed from: i */
    public static final C0027e f165i = new C0027e(new c(C3479d.m17136L(C3479d.f14481i + " TaskRunner", true)));

    /* renamed from: j */
    private static final Logger f166j;

    /* renamed from: a */
    private final a f167a;

    /* renamed from: b */
    private int f168b;

    /* renamed from: c */
    private boolean f169c;

    /* renamed from: d */
    private long f170d;

    /* renamed from: e */
    private final List<C0026d> f171e;

    /* renamed from: f */
    private final List<C0026d> f172f;

    /* renamed from: g */
    private final Runnable f173g;

    /* renamed from: a5.e$a */
    public interface a {
        /* renamed from: a */
        void mo171a(C0027e c0027e, long j6);

        /* renamed from: b */
        void mo172b(C0027e c0027e);

        /* renamed from: c */
        long mo173c();

        void execute(Runnable runnable);
    }

    /* renamed from: a5.e$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final Logger m174a() {
            return C0027e.f166j;
        }
    }

    /* renamed from: a5.e$c */
    public static final class c implements a {

        /* renamed from: a */
        private final ThreadPoolExecutor f174a;

        public c(ThreadFactory threadFactory) {
            C2706h.m14205f(threadFactory, "threadFactory");
            this.f174a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // p006a5.C0027e.a
        /* renamed from: a */
        public void mo171a(C0027e taskRunner, long j6) {
            C2706h.m14205f(taskRunner, "taskRunner");
            long j7 = j6 / 1000000;
            long j8 = j6 - (1000000 * j7);
            if (j7 > 0 || j6 > 0) {
                taskRunner.wait(j7, (int) j8);
            }
        }

        @Override // p006a5.C0027e.a
        /* renamed from: b */
        public void mo172b(C0027e taskRunner) {
            C2706h.m14205f(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // p006a5.C0027e.a
        /* renamed from: c */
        public long mo173c() {
            return System.nanoTime();
        }

        @Override // p006a5.C0027e.a
        public void execute(Runnable runnable) {
            C2706h.m14205f(runnable, "runnable");
            this.f174a.execute(runnable);
        }
    }

    /* renamed from: a5.e$d */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0023a m166d;
            long j6;
            while (true) {
                C0027e c0027e = C0027e.this;
                synchronized (c0027e) {
                    m166d = c0027e.m166d();
                }
                if (m166d == null) {
                    return;
                }
                C0026d m140d = m166d.m140d();
                C2706h.m14202c(m140d);
                C0027e c0027e2 = C0027e.this;
                boolean isLoggable = C0027e.f164h.m174a().isLoggable(Level.FINE);
                if (isLoggable) {
                    j6 = m140d.m155h().m168g().mo173c();
                    C0024b.m146c(m166d, m140d, "starting");
                } else {
                    j6 = -1;
                }
                try {
                    try {
                        c0027e2.m165j(m166d);
                        C2449h c2449h = C2449h.f11828a;
                        if (isLoggable) {
                            C0024b.m146c(m166d, m140d, "finished run in " + C0024b.m145b(m140d.m155h().m168g().mo173c() - j6));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (isLoggable) {
                        C0024b.m146c(m166d, m140d, "failed a run in " + C0024b.m145b(m140d.m155h().m168g().mo173c() - j6));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(C0027e.class.getName());
        C2706h.m14204e(logger, "getLogger(TaskRunner::class.java.name)");
        f166j = logger;
    }

    public C0027e(a backend) {
        C2706h.m14205f(backend, "backend");
        this.f167a = backend;
        this.f168b = 10000;
        this.f171e = new ArrayList();
        this.f172f = new ArrayList();
        this.f173g = new d();
    }

    /* renamed from: c */
    private final void m163c(AbstractC0023a abstractC0023a, long j6) {
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        C0026d m140d = abstractC0023a.m140d();
        C2706h.m14202c(m140d);
        if (!(m140d.m150c() == abstractC0023a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean m151d = m140d.m151d();
        m140d.m159m(false);
        m140d.m158l(null);
        this.f171e.remove(m140d);
        if (j6 != -1 && !m151d && !m140d.m154g()) {
            m140d.m157k(abstractC0023a, j6, true);
        }
        if (!m140d.m152e().isEmpty()) {
            this.f172f.add(m140d);
        }
    }

    /* renamed from: e */
    private final void m164e(AbstractC0023a abstractC0023a) {
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        abstractC0023a.m143g(-1L);
        C0026d m140d = abstractC0023a.m140d();
        C2706h.m14202c(m140d);
        m140d.m152e().remove(abstractC0023a);
        this.f172f.remove(m140d);
        m140d.m158l(abstractC0023a);
        this.f171e.add(m140d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m165j(AbstractC0023a abstractC0023a) {
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(abstractC0023a.m138b());
        try {
            long mo142f = abstractC0023a.mo142f();
            synchronized (this) {
                m163c(abstractC0023a, mo142f);
                C2449h c2449h = C2449h.f11828a;
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                m163c(abstractC0023a, -1L);
                C2449h c2449h2 = C2449h.f11828a;
                currentThread.setName(name);
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC0023a m166d() {
        boolean z5;
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f172f.isEmpty()) {
            long mo173c = this.f167a.mo173c();
            Iterator<C0026d> it = this.f172f.iterator();
            long j6 = Long.MAX_VALUE;
            AbstractC0023a abstractC0023a = null;
            while (true) {
                if (!it.hasNext()) {
                    z5 = false;
                    break;
                }
                AbstractC0023a abstractC0023a2 = it.next().m152e().get(0);
                long max = Math.max(0L, abstractC0023a2.m139c() - mo173c);
                if (max > 0) {
                    j6 = Math.min(max, j6);
                } else {
                    if (abstractC0023a != null) {
                        z5 = true;
                        break;
                    }
                    abstractC0023a = abstractC0023a2;
                }
            }
            if (abstractC0023a != null) {
                m164e(abstractC0023a);
                if (z5 || (!this.f169c && (!this.f172f.isEmpty()))) {
                    this.f167a.execute(this.f173g);
                }
                return abstractC0023a;
            }
            if (this.f169c) {
                if (j6 < this.f170d - mo173c) {
                    this.f167a.mo172b(this);
                }
                return null;
            }
            this.f169c = true;
            this.f170d = mo173c + j6;
            try {
                try {
                    this.f167a.mo171a(this, j6);
                } catch (InterruptedException unused) {
                    m167f();
                }
            } finally {
                this.f169c = false;
            }
        }
        return null;
    }

    /* renamed from: f */
    public final void m167f() {
        int size = this.f171e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                this.f171e.get(size).m149b();
            }
        }
        for (int size2 = this.f172f.size() - 1; -1 < size2; size2--) {
            C0026d c0026d = this.f172f.get(size2);
            c0026d.m149b();
            if (c0026d.m152e().isEmpty()) {
                this.f172f.remove(size2);
            }
        }
    }

    /* renamed from: g */
    public final a m168g() {
        return this.f167a;
    }

    /* renamed from: h */
    public final void m169h(C0026d taskQueue) {
        C2706h.m14205f(taskQueue, "taskQueue");
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.m150c() == null) {
            if (!taskQueue.m152e().isEmpty()) {
                C3479d.m17152c(this.f172f, taskQueue);
            } else {
                this.f172f.remove(taskQueue);
            }
        }
        if (this.f169c) {
            this.f167a.mo172b(this);
        } else {
            this.f167a.execute(this.f173g);
        }
    }

    /* renamed from: i */
    public final C0026d m170i() {
        int i6;
        synchronized (this) {
            i6 = this.f168b;
            this.f168b = i6 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i6);
        return new C0026d(this, sb.toString());
    }
}
