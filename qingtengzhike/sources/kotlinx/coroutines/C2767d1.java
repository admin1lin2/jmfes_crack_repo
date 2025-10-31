package kotlinx.coroutines;

import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.d1 */
/* loaded from: classes.dex */
final class C2767d1 extends AbstractC2804i {

    /* renamed from: c */
    private final InterfaceC3031l<Throwable, C2449h> f12536c;

    /* JADX WARN: Multi-variable type inference failed */
    public C2767d1(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        this.f12536c = interfaceC3031l;
    }

    @Override // kotlinx.coroutines.AbstractC2841j
    /* renamed from: a */
    public void mo14474a(Throwable th) {
        this.f12536c.invoke(th);
    }

    @Override // p097n4.InterfaceC3031l
    public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
        mo14474a(th);
        return C2449h.f11828a;
    }

    public String toString() {
        return "InvokeOnCancel[" + C2799g0.m14565a(this.f12536c) + '@' + C2799g0.m14566b(this) + ']';
    }
}
