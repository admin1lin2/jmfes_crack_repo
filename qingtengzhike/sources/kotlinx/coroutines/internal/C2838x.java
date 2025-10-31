package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.InterfaceC2692c;
import kotlinx.coroutines.AbstractC2755a;
import kotlinx.coroutines.C2906z;
import kotlinx.coroutines.InterfaceC2800g1;
import kotlinx.coroutines.InterfaceC2865r;

/* renamed from: kotlinx.coroutines.internal.x */
/* loaded from: classes.dex */
public class C2838x<T> extends AbstractC2755a<T> implements InterfaceC2692c {

    /* renamed from: g */
    public final InterfaceC2681c<T> f12651g;

    /* JADX WARN: Multi-variable type inference failed */
    public C2838x(CoroutineContext coroutineContext, InterfaceC2681c<? super T> interfaceC2681c) {
        super(coroutineContext, true, true);
        this.f12651g = interfaceC2681c;
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: U */
    protected final boolean mo14719U() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC2692c
    public final InterfaceC2692c getCallerFrame() {
        InterfaceC2681c<T> interfaceC2681c = this.f12651g;
        if (interfaceC2681c instanceof InterfaceC2692c) {
            return (InterfaceC2692c) interfaceC2681c;
        }
        return null;
    }

    @Override // kotlinx.coroutines.AbstractC2755a
    /* renamed from: t0 */
    protected void mo14462t0(Object obj) {
        InterfaceC2681c<T> interfaceC2681c = this.f12651g;
        interfaceC2681c.resumeWith(C2906z.m14961a(obj, interfaceC2681c));
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: v */
    protected void mo14720v(Object obj) {
        InterfaceC2681c m14171c;
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(this.f12651g);
        C2821g.m14671c(m14171c, C2906z.m14961a(obj, this.f12651g), null, 2, null);
    }

    /* renamed from: x0 */
    public final InterfaceC2800g1 m14721x0() {
        InterfaceC2865r m14813O = m14813O();
        if (m14813O == null) {
            return null;
        }
        return m14813O.getParent();
    }
}
