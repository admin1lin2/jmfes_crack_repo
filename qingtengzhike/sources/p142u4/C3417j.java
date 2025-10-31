package p142u4;

import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: u4.j */
/* loaded from: classes.dex */
public class C3417j<E> extends AbstractC3408a<E> {

    /* renamed from: e */
    private final ReentrantLock f14337e;

    /* renamed from: f */
    private Object f14338f;

    public C3417j(InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        super(interfaceC3031l);
        this.f14337e = new ReentrantLock();
        this.f14338f = C3409b.f14314a;
    }

    /* renamed from: x */
    private final UndeliveredElementException m16972x(Object obj) {
        InterfaceC3031l<E, C2449h> interfaceC3031l;
        Object obj2 = this.f14338f;
        UndeliveredElementException undeliveredElementException = null;
        if (obj2 != C3409b.f14314a && (interfaceC3031l = this.f14321b) != null) {
            undeliveredElementException = OnUndeliveredElementKt.m14614d(interfaceC3031l, obj2, null, 2, null);
        }
        this.f14338f = obj;
        return undeliveredElementException;
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: c */
    protected String mo16946c() {
        return "(value=" + this.f14338f + ')';
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: i */
    protected Object mo16949i(E e6) {
        InterfaceC3421n<E> mo16924l;
        ReentrantLock reentrantLock = this.f14337e;
        reentrantLock.lock();
        try {
            C3416i<?> m16947d = m16947d();
            if (m16947d != null) {
                return m16947d;
            }
            if (this.f14338f == C3409b.f14314a) {
                do {
                    mo16924l = mo16924l();
                    if (mo16924l != null) {
                        if (mo16924l instanceof C3416i) {
                            return mo16924l;
                        }
                    }
                } while (mo16924l.mo16937e(e6, null) == null);
                C2449h c2449h = C2449h.f11828a;
                reentrantLock.unlock();
                mo16924l.mo16936b(e6);
                return mo16924l.mo16971c();
            }
            UndeliveredElementException m16972x = m16972x(e6);
            if (m16972x == null) {
                return C3409b.f14315b;
            }
            throw m16972x;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: q */
    protected boolean mo16925q(AbstractC3419l<? super E> abstractC3419l) {
        ReentrantLock reentrantLock = this.f14337e;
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
        return this.f14338f == C3409b.f14314a;
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: v */
    protected Object mo16930v() {
        ReentrantLock reentrantLock = this.f14337e;
        reentrantLock.lock();
        try {
            Object obj = this.f14338f;
            C2840z c2840z = C3409b.f14314a;
            if (obj != c2840z) {
                this.f14338f = c2840z;
                C2449h c2449h = C2449h.f11828a;
                return obj;
            }
            Object m16947d = m16947d();
            if (m16947d == null) {
                m16947d = C3409b.f14317d;
            }
            return m16947d;
        } finally {
            reentrantLock.unlock();
        }
    }
}
