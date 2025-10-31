package kotlinx.coroutines;

import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.q0 */
/* loaded from: classes.dex */
final class C2863q0 extends AbstractC2804i {

    /* renamed from: c */
    private final InterfaceC2860p0 f12688c;

    public C2863q0(InterfaceC2860p0 interfaceC2860p0) {
        this.f12688c = interfaceC2860p0;
    }

    @Override // kotlinx.coroutines.AbstractC2841j
    /* renamed from: a */
    public void mo14474a(Throwable th) {
        this.f12688c.mo14521a();
    }

    @Override // p097n4.InterfaceC3031l
    public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
        mo14474a(th);
        return C2449h.f11828a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f12688c + ']';
    }
}
