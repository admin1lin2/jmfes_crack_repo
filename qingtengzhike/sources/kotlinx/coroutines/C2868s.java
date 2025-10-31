package kotlinx.coroutines;

import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.s */
/* loaded from: classes.dex */
public final class C2868s extends AbstractC2803h1 implements InterfaceC2865r {

    /* renamed from: i */
    public final InterfaceC2888t f12691i;

    public C2868s(InterfaceC2888t interfaceC2888t) {
        this.f12691i = interfaceC2888t;
    }

    @Override // kotlinx.coroutines.InterfaceC2865r
    /* renamed from: d */
    public boolean mo14856d(Throwable th) {
        return m14747x().m14812D(th);
    }

    @Override // kotlinx.coroutines.InterfaceC2865r
    public InterfaceC2800g1 getParent() {
        return m14747x();
    }

    @Override // p097n4.InterfaceC3031l
    public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
        mo14475w(th);
        return C2449h.f11828a;
    }

    @Override // kotlinx.coroutines.AbstractC2903y
    /* renamed from: w */
    public void mo14475w(Throwable th) {
        this.f12691i.mo14826u(m14747x());
    }
}
