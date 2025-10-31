package kotlinx.coroutines.flow;

import kotlinx.coroutines.flow.internal.C2790f;
import kotlinx.coroutines.internal.C2840z;

/* renamed from: kotlinx.coroutines.flow.o */
/* loaded from: classes.dex */
public final class C2796o {

    /* renamed from: a */
    private static final C2840z f12585a = new C2840z("NONE");

    /* renamed from: b */
    private static final C2840z f12586b = new C2840z("PENDING");

    /* renamed from: a */
    public static final <T> InterfaceC2782g<T> m14555a(T t5) {
        if (t5 == null) {
            t5 = (T) C2790f.f12578a;
        }
        return new StateFlowImpl(t5);
    }
}
