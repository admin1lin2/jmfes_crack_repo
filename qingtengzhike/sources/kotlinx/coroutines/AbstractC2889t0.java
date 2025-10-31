package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.internal.C2816d0;
import kotlinx.coroutines.internal.C2830p;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.InterfaceC2818e0;
import p124r4.C3308f;

/* renamed from: kotlinx.coroutines.t0 */
/* loaded from: classes.dex */
public abstract class AbstractC2889t0 extends AbstractC2892u0 implements InterfaceC2842j0 {

    /* renamed from: i */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12743i = AtomicReferenceFieldUpdater.newUpdater(AbstractC2889t0.class, Object.class, "_queue");

    /* renamed from: j */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12744j = AtomicReferenceFieldUpdater.newUpdater(AbstractC2889t0.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* renamed from: kotlinx.coroutines.t0$a */
    public static abstract class a implements Runnable, Comparable<a>, InterfaceC2860p0, InterfaceC2818e0 {

        /* renamed from: c */
        public long f12745c;

        /* renamed from: f */
        private Object f12746f;

        /* renamed from: g */
        private int f12747g;

        @Override // kotlinx.coroutines.InterfaceC2860p0
        /* renamed from: a */
        public final synchronized void mo14521a() {
            C2840z c2840z;
            C2840z c2840z2;
            Object obj = this.f12746f;
            c2840z = C2898w0.f12756a;
            if (obj == c2840z) {
                return;
            }
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.m14652g(this);
            }
            c2840z2 = C2898w0.f12756a;
            this.f12746f = c2840z2;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC2818e0
        /* renamed from: b */
        public void mo14655b(C2816d0<?> c2816d0) {
            C2840z c2840z;
            Object obj = this.f12746f;
            c2840z = C2898w0.f12756a;
            if (!(obj != c2840z)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.f12746f = c2816d0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC2818e0
        /* renamed from: c */
        public C2816d0<?> mo14656c() {
            Object obj = this.f12746f;
            if (obj instanceof C2816d0) {
                return (C2816d0) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            long j6 = this.f12745c - aVar.f12745c;
            if (j6 > 0) {
                return 1;
            }
            return j6 < 0 ? -1 : 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[Catch: all -> 0x0049, TryCatch #0 {, blocks: (B:10:0x000d, B:17:0x0021, B:18:0x0037, B:20:0x0040, B:21:0x0042, B:26:0x0024, B:29:0x002e), top: B:9:0x000d, outer: #1 }] */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final synchronized int m14939f(long r8, kotlinx.coroutines.AbstractC2889t0.b r10, kotlinx.coroutines.AbstractC2889t0 r11) {
            /*
                r7 = this;
                monitor-enter(r7)
                java.lang.Object r0 = r7.f12746f     // Catch: java.lang.Throwable -> L4c
                kotlinx.coroutines.internal.z r1 = kotlinx.coroutines.C2898w0.m14952b()     // Catch: java.lang.Throwable -> L4c
                if (r0 != r1) goto Lc
                monitor-exit(r7)
                r8 = 2
                return r8
            Lc:
                monitor-enter(r10)     // Catch: java.lang.Throwable -> L4c
                kotlinx.coroutines.internal.e0 r0 = r10.m14648b()     // Catch: java.lang.Throwable -> L49
                kotlinx.coroutines.t0$a r0 = (kotlinx.coroutines.AbstractC2889t0.a) r0     // Catch: java.lang.Throwable -> L49
                boolean r11 = kotlinx.coroutines.AbstractC2889t0.m14925S(r11)     // Catch: java.lang.Throwable -> L49
                if (r11 == 0) goto L1d
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4c
                monitor-exit(r7)
                r8 = 1
                return r8
            L1d:
                r1 = 0
                if (r0 != 0) goto L24
            L21:
                r10.f12748b = r8     // Catch: java.lang.Throwable -> L49
                goto L37
            L24:
                long r3 = r0.f12745c     // Catch: java.lang.Throwable -> L49
                long r5 = r3 - r8
                int r11 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r11 < 0) goto L2d
                goto L2e
            L2d:
                r8 = r3
            L2e:
                long r3 = r10.f12748b     // Catch: java.lang.Throwable -> L49
                long r3 = r8 - r3
                int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r11 <= 0) goto L37
                goto L21
            L37:
                long r8 = r7.f12745c     // Catch: java.lang.Throwable -> L49
                long r3 = r10.f12748b     // Catch: java.lang.Throwable -> L49
                long r8 = r8 - r3
                int r11 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r11 >= 0) goto L42
                r7.f12745c = r3     // Catch: java.lang.Throwable -> L49
            L42:
                r10.m14647a(r7)     // Catch: java.lang.Throwable -> L49
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4c
                monitor-exit(r7)
                r8 = 0
                return r8
            L49:
                r8 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4c
                throw r8     // Catch: java.lang.Throwable -> L4c
            L4c:
                r8 = move-exception
                monitor-exit(r7)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.AbstractC2889t0.a.m14939f(long, kotlinx.coroutines.t0$b, kotlinx.coroutines.t0):int");
        }

        /* renamed from: g */
        public final boolean m14940g(long j6) {
            return j6 - this.f12745c >= 0;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC2818e0
        public int getIndex() {
            return this.f12747g;
        }

        @Override // kotlinx.coroutines.internal.InterfaceC2818e0
        public void setIndex(int i6) {
            this.f12747g = i6;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f12745c + ']';
        }
    }

    /* renamed from: kotlinx.coroutines.t0$b */
    public static final class b extends C2816d0<a> {

        /* renamed from: b */
        public long f12748b;

        public b(long j6) {
            this.f12748b = j6;
        }
    }

    /* renamed from: T */
    private final void m14926T() {
        C2840z c2840z;
        C2840z c2840z2;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12743i;
                c2840z = C2898w0.f12757b;
                if (C2847l.m14743a(atomicReferenceFieldUpdater, this, null, c2840z)) {
                    return;
                }
            } else {
                if (obj instanceof C2830p) {
                    ((C2830p) obj).m14697d();
                    return;
                }
                c2840z2 = C2898w0.f12757b;
                if (obj == c2840z2) {
                    return;
                }
                C2830p c2830p = new C2830p(8, true);
                c2830p.m14696a((Runnable) obj);
                if (C2847l.m14743a(f12743i, this, obj, c2830p)) {
                    return;
                }
            }
        }
    }

    /* renamed from: U */
    private final Runnable m14927U() {
        C2840z c2840z;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof C2830p) {
                C2830p c2830p = (C2830p) obj;
                Object m14701j = c2830p.m14701j();
                if (m14701j != C2830p.f12638h) {
                    return (Runnable) m14701j;
                }
                C2847l.m14743a(f12743i, this, obj, c2830p.m14700i());
            } else {
                c2840z = C2898w0.f12757b;
                if (obj == c2840z) {
                    return null;
                }
                if (C2847l.m14743a(f12743i, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    /* renamed from: W */
    private final boolean m14928W(Runnable runnable) {
        C2840z c2840z;
        while (true) {
            Object obj = this._queue;
            if (m14929X()) {
                return false;
            }
            if (obj == null) {
                if (C2847l.m14743a(f12743i, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C2830p) {
                C2830p c2830p = (C2830p) obj;
                int m14696a = c2830p.m14696a(runnable);
                if (m14696a == 0) {
                    return true;
                }
                if (m14696a == 1) {
                    C2847l.m14743a(f12743i, this, obj, c2830p.m14700i());
                } else if (m14696a == 2) {
                    return false;
                }
            } else {
                c2840z = C2898w0.f12757b;
                if (obj == c2840z) {
                    return false;
                }
                C2830p c2830p2 = new C2830p(8, true);
                c2830p2.m14696a((Runnable) obj);
                c2830p2.m14696a(runnable);
                if (C2847l.m14743a(f12743i, this, obj, c2830p2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* renamed from: X */
    public final boolean m14929X() {
        return this._isCompleted;
    }

    /* renamed from: a0 */
    private final void m14930a0() {
        C2762c.m14469a();
        long nanoTime = System.nanoTime();
        while (true) {
            b bVar = (b) this._delayed;
            a m14654i = bVar == null ? null : bVar.m14654i();
            if (m14654i == null) {
                return;
            } else {
                mo14586Q(nanoTime, m14654i);
            }
        }
    }

    /* renamed from: d0 */
    private final int m14931d0(long j6, a aVar) {
        if (m14929X()) {
            return 1;
        }
        b bVar = (b) this._delayed;
        if (bVar == null) {
            C2847l.m14743a(f12744j, this, null, new b(j6));
            Object obj = this._delayed;
            C2706h.m14202c(obj);
            bVar = (b) obj;
        }
        return aVar.m14939f(j6, bVar, this);
    }

    /* renamed from: e0 */
    private final void m14932e0(boolean z5) {
        this._isCompleted = z5 ? 1 : 0;
    }

    /* renamed from: f0 */
    private final boolean m14933f0(a aVar) {
        b bVar = (b) this._delayed;
        return (bVar == null ? null : bVar.m14651e()) == aVar;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public final void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        mo14587V(runnable);
    }

    @Override // kotlinx.coroutines.AbstractC2869s0
    /* renamed from: J */
    protected long mo14861J() {
        long m16644c;
        C2840z c2840z;
        if (super.mo14861J() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof C2830p)) {
                c2840z = C2898w0.f12757b;
                return obj == c2840z ? Long.MAX_VALUE : 0L;
            }
            if (!((C2830p) obj).m14699g()) {
                return 0L;
            }
        }
        b bVar = (b) this._delayed;
        a m14651e = bVar == null ? null : bVar.m14651e();
        if (m14651e == null) {
            return Long.MAX_VALUE;
        }
        long j6 = m14651e.f12745c;
        C2762c.m14469a();
        m16644c = C3308f.m16644c(j6 - System.nanoTime(), 0L);
        return m16644c;
    }

    /* renamed from: V */
    public void mo14587V(Runnable runnable) {
        if (m14928W(runnable)) {
            m14941R();
        } else {
            RunnableC2802h0.f12590k.mo14587V(runnable);
        }
    }

    /* renamed from: Y */
    protected boolean m14934Y() {
        C2840z c2840z;
        if (!m14864N()) {
            return false;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.m14650d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof C2830p) {
                return ((C2830p) obj).m14699g();
            }
            c2840z = C2898w0.f12757b;
            if (obj != c2840z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Z */
    public long m14935Z() {
        a aVar;
        if (m14865O()) {
            return 0L;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.m14650d()) {
            C2762c.m14469a();
            long nanoTime = System.nanoTime();
            do {
                synchronized (bVar) {
                    a m14648b = bVar.m14648b();
                    aVar = null;
                    if (m14648b != null) {
                        a aVar2 = m14648b;
                        if (aVar2.m14940g(nanoTime) ? m14928W(aVar2) : false) {
                            aVar = bVar.m14653h(0);
                        }
                    }
                }
            } while (aVar != null);
        }
        Runnable m14927U = m14927U();
        if (m14927U == null) {
            return mo14861J();
        }
        m14927U.run();
        return 0L;
    }

    /* renamed from: b0 */
    protected final void m14936b0() {
        this._queue = null;
        this._delayed = null;
    }

    /* renamed from: c0 */
    public final void m14937c0(long j6, a aVar) {
        int m14931d0 = m14931d0(j6, aVar);
        if (m14931d0 == 0) {
            if (m14933f0(aVar)) {
                m14941R();
            }
        } else if (m14931d0 == 1) {
            mo14586Q(j6, aVar);
        } else if (m14931d0 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @Override // kotlinx.coroutines.AbstractC2869s0
    public void shutdown() {
        C2899w1.f12758a.m14954b();
        m14932e0(true);
        m14926T();
        while (m14935Z() <= 0) {
        }
        m14930a0();
    }
}
