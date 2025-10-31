package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2847l;
import kotlinx.coroutines.C2850m;
import kotlinx.coroutines.flow.internal.AbstractC2787c;
import kotlinx.coroutines.flow.internal.C2786b;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.flow.p */
/* loaded from: classes.dex */
final class C2797p extends AbstractC2787c<StateFlowImpl<?>> {

    /* renamed from: a */
    static final /* synthetic */ AtomicReferenceFieldUpdater f12587a = AtomicReferenceFieldUpdater.newUpdater(C2797p.class, Object.class, "_state");
    volatile /* synthetic */ Object _state = null;

    @Override // kotlinx.coroutines.flow.internal.AbstractC2787c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14545a(StateFlowImpl<?> stateFlowImpl) {
        C2840z c2840z;
        if (this._state != null) {
            return false;
        }
        c2840z = C2796o.f12585a;
        this._state = c2840z;
        return true;
    }

    /* renamed from: d */
    public final Object m14559d(InterfaceC2681c<? super C2449h> interfaceC2681c) {
        InterfaceC2681c m14171c;
        C2840z c2840z;
        Object m14176d;
        Object m14176d2;
        m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(interfaceC2681c);
        C2850m c2850m = new C2850m(m14171c, 1);
        c2850m.m14777z();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12587a;
        c2840z = C2796o.f12585a;
        if (!C2847l.m14743a(atomicReferenceFieldUpdater, this, c2840z, c2850m)) {
            Result.C2639a c2639a = Result.Companion;
            c2850m.resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
        }
        Object m14775w = c2850m.m14775w();
        m14176d = C2689b.m14176d();
        if (m14775w == m14176d) {
            C2695f.m14189c(interfaceC2681c);
        }
        m14176d2 = C2689b.m14176d();
        return m14775w == m14176d2 ? m14775w : C2449h.f11828a;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC2787c
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC2681c<C2449h>[] mo14546b(StateFlowImpl<?> stateFlowImpl) {
        this._state = null;
        return C2786b.f12573a;
    }

    /* renamed from: f */
    public final void m14561f() {
        C2840z c2840z;
        C2840z c2840z2;
        C2840z c2840z3;
        C2840z c2840z4;
        while (true) {
            Object obj = this._state;
            if (obj == null) {
                return;
            }
            c2840z = C2796o.f12586b;
            if (obj == c2840z) {
                return;
            }
            c2840z2 = C2796o.f12585a;
            if (obj == c2840z2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12587a;
                c2840z3 = C2796o.f12586b;
                if (C2847l.m14743a(atomicReferenceFieldUpdater, this, obj, c2840z3)) {
                    return;
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f12587a;
                c2840z4 = C2796o.f12585a;
                if (C2847l.m14743a(atomicReferenceFieldUpdater2, this, obj, c2840z4)) {
                    Result.C2639a c2639a = Result.Companion;
                    ((C2850m) obj).resumeWith(Result.m17391constructorimpl(C2449h.f11828a));
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public final boolean m14562g() {
        C2840z c2840z;
        C2840z c2840z2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12587a;
        c2840z = C2796o.f12585a;
        Object andSet = atomicReferenceFieldUpdater.getAndSet(this, c2840z);
        C2706h.m14202c(andSet);
        c2840z2 = C2796o.f12586b;
        return andSet == c2840z2;
    }
}
