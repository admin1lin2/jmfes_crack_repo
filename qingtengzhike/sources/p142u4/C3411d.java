package p142u4;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C2657h;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: u4.d */
/* loaded from: classes.dex */
public class C3411d<E> extends AbstractC3408a<E> {

    /* renamed from: e */
    private final int f14324e;

    /* renamed from: f */
    private final BufferOverflow f14325f;

    /* renamed from: g */
    private final ReentrantLock f14326g;

    /* renamed from: h */
    private Object[] f14327h;

    /* renamed from: i */
    private int f14328i;
    private volatile /* synthetic */ int size;

    /* renamed from: u4.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14329a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            f14329a = iArr;
        }
    }

    public C3411d(int i6, BufferOverflow bufferOverflow, InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        super(interfaceC3031l);
        this.f14324e = i6;
        this.f14325f = bufferOverflow;
        if (!(i6 >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i6 + " was specified").toString());
        }
        this.f14326g = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i6, 8)];
        C2657h.m14034k(objArr, C3409b.f14314a, 0, 0, 6, null);
        this.f14327h = objArr;
        this.size = 0;
    }

    /* renamed from: x */
    private final void m16956x(int i6, E e6) {
        if (i6 < this.f14324e) {
            m16957y(i6);
            Object[] objArr = this.f14327h;
            objArr[(this.f14328i + i6) % objArr.length] = e6;
        } else {
            Object[] objArr2 = this.f14327h;
            int i7 = this.f14328i;
            objArr2[i7 % objArr2.length] = null;
            objArr2[(i6 + i7) % objArr2.length] = e6;
            this.f14328i = (i7 + 1) % objArr2.length;
        }
    }

    /* renamed from: y */
    private final void m16957y(int i6) {
        Object[] objArr = this.f14327h;
        if (i6 >= objArr.length) {
            int min = Math.min(objArr.length * 2, this.f14324e);
            Object[] objArr2 = new Object[min];
            for (int i7 = 0; i7 < i6; i7++) {
                Object[] objArr3 = this.f14327h;
                objArr2[i7] = objArr3[(this.f14328i + i7) % objArr3.length];
            }
            C2657h.m14033j(objArr2, C3409b.f14314a, i6, min);
            this.f14327h = objArr2;
            this.f14328i = 0;
        }
    }

    /* renamed from: z */
    private final C2840z m16958z(int i6) {
        if (i6 < this.f14324e) {
            this.size = i6 + 1;
            return null;
        }
        int i7 = a.f14329a[this.f14325f.ordinal()];
        if (i7 == 1) {
            return C3409b.f14316c;
        }
        if (i7 == 2) {
            return C3409b.f14315b;
        }
        if (i7 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: c */
    protected String mo16946c() {
        return "(buffer:capacity=" + this.f14324e + ",size=" + this.size + ')';
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: i */
    protected Object mo16949i(E e6) {
        InterfaceC3421n<E> mo16924l;
        ReentrantLock reentrantLock = this.f14326g;
        reentrantLock.lock();
        try {
            int i6 = this.size;
            C3416i<?> m16947d = m16947d();
            if (m16947d != null) {
                return m16947d;
            }
            C2840z m16958z = m16958z(i6);
            if (m16958z != null) {
                return m16958z;
            }
            if (i6 == 0) {
                do {
                    mo16924l = mo16924l();
                    if (mo16924l != null) {
                        if (mo16924l instanceof C3416i) {
                            this.size = i6;
                            return mo16924l;
                        }
                    }
                } while (mo16924l.mo16937e(e6, null) == null);
                this.size = i6;
                C2449h c2449h = C2449h.f11828a;
                reentrantLock.unlock();
                mo16924l.mo16936b(e6);
                return mo16924l.mo16971c();
            }
            m16956x(i6, e6);
            return C3409b.f14315b;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: q */
    protected boolean mo16925q(AbstractC3419l<? super E> abstractC3419l) {
        ReentrantLock reentrantLock = this.f14326g;
        reentrantLock.lock();
        try {
            return super.mo16925q(abstractC3419l);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: r */
    protected final boolean mo16926r() {
        return false;
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: s */
    protected final boolean mo16927s() {
        return this.size == 0;
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: v */
    protected Object mo16930v() {
        ReentrantLock reentrantLock = this.f14326g;
        reentrantLock.lock();
        try {
            int i6 = this.size;
            if (i6 == 0) {
                Object m16947d = m16947d();
                if (m16947d == null) {
                    m16947d = C3409b.f14317d;
                }
                return m16947d;
            }
            Object[] objArr = this.f14327h;
            int i7 = this.f14328i;
            Object obj = objArr[i7];
            AbstractC3423p abstractC3423p = null;
            objArr[i7] = null;
            this.size = i6 - 1;
            Object obj2 = C3409b.f14317d;
            boolean z5 = false;
            if (i6 == this.f14324e) {
                AbstractC3423p abstractC3423p2 = null;
                while (true) {
                    AbstractC3423p m16952m = m16952m();
                    if (m16952m == null) {
                        abstractC3423p = abstractC3423p2;
                        break;
                    }
                    if (m16952m.mo16955y(null) != null) {
                        obj2 = m16952m.mo16954x();
                        abstractC3423p = m16952m;
                        z5 = true;
                        break;
                    }
                    m16952m.m16974z();
                    abstractC3423p2 = m16952m;
                }
            }
            if (obj2 != C3409b.f14317d && !(obj2 instanceof C3416i)) {
                this.size = i6;
                Object[] objArr2 = this.f14327h;
                objArr2[(this.f14328i + i6) % objArr2.length] = obj2;
            }
            this.f14328i = (this.f14328i + 1) % this.f14327h.length;
            C2449h c2449h = C2449h.f11828a;
            if (z5) {
                C2706h.m14202c(abstractC3423p);
                abstractC3423p.mo16953w();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }
}
