package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.e1 */
/* loaded from: classes.dex */
final class C2770e1 extends AbstractC2803h1 {

    /* renamed from: j */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12537j = AtomicIntegerFieldUpdater.newUpdater(C2770e1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* renamed from: i */
    private final InterfaceC3031l<Throwable, C2449h> f12538i;

    /* JADX WARN: Multi-variable type inference failed */
    public C2770e1(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        this.f12538i = interfaceC3031l;
    }

    @Override // p097n4.InterfaceC3031l
    public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
        mo14475w(th);
        return C2449h.f11828a;
    }

    @Override // kotlinx.coroutines.AbstractC2903y
    /* renamed from: w */
    public void mo14475w(Throwable th) {
        if (f12537j.compareAndSet(this, 0, 1)) {
            this.f12538i.invoke(th);
        }
    }
}
