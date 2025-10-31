package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.C2821g;
import kotlinx.coroutines.internal.C2838x;

/* renamed from: kotlinx.coroutines.k0 */
/* loaded from: classes.dex */
public final class C2845k0<T> extends C2838x<T> {

    /* renamed from: h */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12655h = AtomicIntegerFieldUpdater.newUpdater(C2845k0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    /* renamed from: y0 */
    private final boolean m14736y0() {
        do {
            int i6 = this._decision;
            if (i6 != 0) {
                if (i6 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f12655h.compareAndSet(this, 0, 2));
        return true;
    }

    @Override // kotlinx.coroutines.internal.C2838x, kotlinx.coroutines.AbstractC2755a
    /* renamed from: t0 */
    protected void mo14462t0(Object obj) {
        InterfaceC2681c m14171c;
        if (m14736y0()) {
            return;
        }
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(this.f12651g);
        C2821g.m14671c(m14171c, C2906z.m14961a(obj, this.f12651g), null, 2, null);
    }

    @Override // kotlinx.coroutines.internal.C2838x, kotlinx.coroutines.C2852m1
    /* renamed from: v */
    protected void mo14720v(Object obj) {
        mo14462t0(obj);
    }
}
