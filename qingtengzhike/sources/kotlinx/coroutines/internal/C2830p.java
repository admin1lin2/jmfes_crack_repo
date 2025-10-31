package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C2704f;
import kotlinx.coroutines.C2847l;

/* renamed from: kotlinx.coroutines.internal.p */
/* loaded from: classes.dex */
public final class C2830p<E> {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* renamed from: a */
    private final int f12639a;

    /* renamed from: b */
    private final boolean f12640b;

    /* renamed from: c */
    private final int f12641c;

    /* renamed from: d */
    private /* synthetic */ AtomicReferenceArray f12642d;

    /* renamed from: e */
    public static final a f12635e = new a(null);

    /* renamed from: h */
    public static final C2840z f12638h = new C2840z("REMOVE_FROZEN");

    /* renamed from: f */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12636f = AtomicReferenceFieldUpdater.newUpdater(C2830p.class, Object.class, "_next");

    /* renamed from: g */
    private static final /* synthetic */ AtomicLongFieldUpdater f12637g = AtomicLongFieldUpdater.newUpdater(C2830p.class, "_state");

    /* renamed from: kotlinx.coroutines.internal.p$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final int m14702a(long j6) {
            return (j6 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* renamed from: b */
        public final long m14703b(long j6, int i6) {
            return m14705d(j6, 1073741823L) | (i6 << 0);
        }

        /* renamed from: c */
        public final long m14704c(long j6, int i6) {
            return m14705d(j6, 1152921503533105152L) | (i6 << 30);
        }

        /* renamed from: d */
        public final long m14705d(long j6, long j7) {
            return j6 & (~j7);
        }
    }

    /* renamed from: kotlinx.coroutines.internal.p$b */
    public static final class b {

        /* renamed from: a */
        public final int f12643a;

        public b(int i6) {
            this.f12643a = i6;
        }
    }

    public C2830p(int i6, boolean z5) {
        this.f12639a = i6;
        this.f12640b = z5;
        int i7 = i6 - 1;
        this.f12641c = i7;
        this.f12642d = new AtomicReferenceArray(i6);
        if (!(i7 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i6 & i7) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private final C2830p<E> m14691b(long j6) {
        C2830p<E> c2830p = new C2830p<>(this.f12639a * 2, this.f12640b);
        int i6 = (int) ((1073741823 & j6) >> 0);
        int i7 = (int) ((1152921503533105152L & j6) >> 30);
        while (true) {
            int i8 = this.f12641c;
            if ((i6 & i8) == (i7 & i8)) {
                c2830p._state = f12635e.m14705d(j6, 1152921504606846976L);
                return c2830p;
            }
            Object obj = this.f12642d.get(i8 & i6);
            if (obj == null) {
                obj = new b(i6);
            }
            c2830p.f12642d.set(c2830p.f12641c & i6, obj);
            i6++;
        }
    }

    /* renamed from: c */
    private final C2830p<E> m14692c(long j6) {
        while (true) {
            C2830p<E> c2830p = (C2830p) this._next;
            if (c2830p != null) {
                return c2830p;
            }
            C2847l.m14743a(f12636f, this, null, m14691b(j6));
        }
    }

    /* renamed from: e */
    private final C2830p<E> m14693e(int i6, E e6) {
        Object obj = this.f12642d.get(this.f12641c & i6);
        if (!(obj instanceof b) || ((b) obj).f12643a != i6) {
            return null;
        }
        this.f12642d.set(i6 & this.f12641c, e6);
        return this;
    }

    /* renamed from: h */
    private final long m14694h() {
        long j6;
        long j7;
        do {
            j6 = this._state;
            if ((j6 & 1152921504606846976L) != 0) {
                return j6;
            }
            j7 = j6 | 1152921504606846976L;
        } while (!f12637g.compareAndSet(this, j6, j7));
        return j7;
    }

    /* renamed from: k */
    private final C2830p<E> m14695k(int i6, int i7) {
        long j6;
        int i8;
        do {
            j6 = this._state;
            i8 = (int) ((1073741823 & j6) >> 0);
            if ((1152921504606846976L & j6) != 0) {
                return m14700i();
            }
        } while (!f12637g.compareAndSet(this, j6, f12635e.m14703b(j6, i7)));
        this.f12642d.set(i8 & this.f12641c, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m14696a(E r13) {
        /*
            r12 = this;
        L0:
            long r2 = r12._state
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 == 0) goto L12
            kotlinx.coroutines.internal.p$a r13 = kotlinx.coroutines.internal.C2830p.f12635e
            int r13 = r13.m14702a(r2)
            return r13
        L12:
            r0 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r0 = r0 & r2
            r8 = 0
            long r0 = r0 >> r8
            int r1 = (int) r0
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r0 = 30
            long r4 = r4 >> r0
            int r9 = (int) r4
            int r10 = r12.f12641c
            int r0 = r9 + 2
            r0 = r0 & r10
            r4 = r1 & r10
            r5 = 1
            if (r0 != r4) goto L2e
            return r5
        L2e:
            boolean r0 = r12.f12640b
            r4 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 != 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.f12642d
            r11 = r9 & r10
            java.lang.Object r0 = r0.get(r11)
            if (r0 == 0) goto L4d
            int r0 = r12.f12639a
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 < r2) goto L4c
            int r9 = r9 - r1
            r1 = r9 & r4
            int r0 = r0 >> 1
            if (r1 <= r0) goto L0
        L4c:
            return r5
        L4d:
            int r0 = r9 + 1
            r0 = r0 & r4
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.internal.C2830p.f12637g
            kotlinx.coroutines.internal.p$a r4 = kotlinx.coroutines.internal.C2830p.f12635e
            long r4 = r4.m14704c(r2, r0)
            r0 = r1
            r1 = r12
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.f12642d
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L68:
            long r1 = r0._state
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto L72
            goto L7c
        L72:
            kotlinx.coroutines.internal.p r0 = r0.m14700i()
            kotlinx.coroutines.internal.p r0 = r0.m14693e(r9, r13)
            if (r0 != 0) goto L68
        L7c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.C2830p.m14696a(java.lang.Object):int");
    }

    /* renamed from: d */
    public final boolean m14697d() {
        long j6;
        do {
            j6 = this._state;
            if ((j6 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j6) != 0) {
                return false;
            }
        } while (!f12637g.compareAndSet(this, j6, j6 | 2305843009213693952L));
        return true;
    }

    /* renamed from: f */
    public final int m14698f() {
        long j6 = this._state;
        return 1073741823 & (((int) ((j6 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j6) >> 0)));
    }

    /* renamed from: g */
    public final boolean m14699g() {
        long j6 = this._state;
        return ((int) ((1073741823 & j6) >> 0)) == ((int) ((j6 & 1152921503533105152L) >> 30));
    }

    /* renamed from: i */
    public final C2830p<E> m14700i() {
        return m14692c(m14694h());
    }

    /* renamed from: j */
    public final Object m14701j() {
        while (true) {
            long j6 = this._state;
            if ((1152921504606846976L & j6) != 0) {
                return f12638h;
            }
            int i6 = (int) ((1073741823 & j6) >> 0);
            int i7 = (int) ((1152921503533105152L & j6) >> 30);
            int i8 = this.f12641c;
            if ((i7 & i8) == (i6 & i8)) {
                return null;
            }
            Object obj = this.f12642d.get(i8 & i6);
            if (obj == null) {
                if (this.f12640b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i9 = (i6 + 1) & 1073741823;
                if (f12637g.compareAndSet(this, j6, f12635e.m14703b(j6, i9))) {
                    this.f12642d.set(this.f12641c & i6, null);
                    return obj;
                }
                if (this.f12640b) {
                    C2830p<E> c2830p = this;
                    do {
                        c2830p = c2830p.m14695k(i6, i9);
                    } while (c2830p != null);
                    return obj;
                }
            }
        }
    }
}
