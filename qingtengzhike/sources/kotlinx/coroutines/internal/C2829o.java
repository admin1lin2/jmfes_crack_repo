package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.C2847l;

/* renamed from: kotlinx.coroutines.internal.o */
/* loaded from: classes.dex */
public class C2829o<E> {

    /* renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12634a = AtomicReferenceFieldUpdater.newUpdater(C2829o.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public C2829o(boolean z5) {
        this._cur = new C2830p(8, z5);
    }

    /* renamed from: a */
    public final boolean m14687a(E e6) {
        while (true) {
            C2830p c2830p = (C2830p) this._cur;
            int m14696a = c2830p.m14696a(e6);
            if (m14696a == 0) {
                return true;
            }
            if (m14696a == 1) {
                C2847l.m14743a(f12634a, this, c2830p, c2830p.m14700i());
            } else if (m14696a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m14688b() {
        while (true) {
            C2830p c2830p = (C2830p) this._cur;
            if (c2830p.m14697d()) {
                return;
            } else {
                C2847l.m14743a(f12634a, this, c2830p, c2830p.m14700i());
            }
        }
    }

    /* renamed from: c */
    public final int m14689c() {
        return ((C2830p) this._cur).m14698f();
    }

    /* renamed from: d */
    public final E m14690d() {
        while (true) {
            C2830p c2830p = (C2830p) this._cur;
            E e6 = (E) c2830p.m14701j();
            if (e6 != C2830p.f12638h) {
                return e6;
            }
            C2847l.m14743a(f12634a, this, c2830p, c2830p.m14700i());
        }
    }
}
