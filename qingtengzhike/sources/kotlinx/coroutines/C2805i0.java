package kotlinx.coroutines;

import kotlinx.coroutines.internal.C2810a0;
import kotlinx.coroutines.internal.C2833s;

/* renamed from: kotlinx.coroutines.i0 */
/* loaded from: classes.dex */
public final class C2805i0 {

    /* renamed from: a */
    private static final boolean f12592a = C2810a0.m14626e("kotlinx.coroutines.main.delay", false);

    /* renamed from: b */
    private static final InterfaceC2842j0 f12593b = m14589b();

    /* renamed from: a */
    public static final InterfaceC2842j0 m14588a() {
        return f12593b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static final InterfaceC2842j0 m14589b() {
        if (!f12592a) {
            return RunnableC2802h0.f12590k;
        }
        AbstractC2861p1 m14853c = C2857o0.m14853c();
        return (C2833s.m14709c(m14853c) || !(m14853c instanceof InterfaceC2842j0)) ? RunnableC2802h0.f12590k : (InterfaceC2842j0) m14853c;
    }
}
