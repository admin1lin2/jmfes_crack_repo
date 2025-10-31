package kotlinx.coroutines;

import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.f1 */
/* loaded from: classes.dex */
final class C2773f1 extends AbstractC2849l1 {

    /* renamed from: i */
    private final InterfaceC3031l<Throwable, C2449h> f12540i;

    /* JADX WARN: Multi-variable type inference failed */
    public C2773f1(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        this.f12540i = interfaceC3031l;
    }

    @Override // p097n4.InterfaceC3031l
    public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
        mo14475w(th);
        return C2449h.f11828a;
    }

    @Override // kotlinx.coroutines.AbstractC2903y
    /* renamed from: w */
    public void mo14475w(Throwable th) {
        this.f12540i.invoke(th);
    }
}
