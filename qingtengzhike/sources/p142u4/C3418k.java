package p142u4;

import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: u4.k */
/* loaded from: classes.dex */
public class C3418k<E> extends AbstractC3408a<E> {
    public C3418k(InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        super(interfaceC3031l);
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: i */
    protected Object mo16949i(E e6) {
        InterfaceC3421n<?> m16951k;
        do {
            Object mo16949i = super.mo16949i(e6);
            C2840z c2840z = C3409b.f14315b;
            if (mo16949i == c2840z) {
                return c2840z;
            }
            if (mo16949i != C3409b.f14316c) {
                if (mo16949i instanceof C3416i) {
                    return mo16949i;
                }
                throw new IllegalStateException(C2706h.m14211l("Invalid offerInternal result ", mo16949i).toString());
            }
            m16951k = m16951k(e6);
            if (m16951k == null) {
                return c2840z;
            }
        } while (!(m16951k instanceof C3416i));
        return m16951k;
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: r */
    protected final boolean mo16926r() {
        return true;
    }

    @Override // p142u4.AbstractC3408a
    /* renamed from: s */
    protected final boolean mo16927s() {
        return true;
    }
}
