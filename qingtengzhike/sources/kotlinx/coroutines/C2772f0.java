package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlinx.coroutines.internal.C2817e;
import kotlinx.coroutines.internal.C2838x;
import p097n4.InterfaceC3035p;
import p148v4.C3439b;

/* renamed from: kotlinx.coroutines.f0 */
/* loaded from: classes.dex */
public final class C2772f0 {
    /* renamed from: a */
    public static final InterfaceC2769e0 m14477a(CoroutineContext coroutineContext) {
        InterfaceC2891u m14738b;
        if (coroutineContext.get(InterfaceC2800g1.f12588e) == null) {
            m14738b = C2846k1.m14738b(null, 1, null);
            coroutineContext = coroutineContext.plus(m14738b);
        }
        return new C2817e(coroutineContext);
    }

    /* renamed from: b */
    public static final <R> Object m14478b(InterfaceC3035p<? super InterfaceC2769e0, ? super InterfaceC2681c<? super R>, ? extends Object> interfaceC3035p, InterfaceC2681c<? super R> interfaceC2681c) {
        Object m14176d;
        C2838x c2838x = new C2838x(interfaceC2681c.getContext(), interfaceC2681c);
        Object m17017c = C3439b.m17017c(c2838x, c2838x, interfaceC3035p);
        m14176d = C2689b.m14176d();
        if (m17017c == m14176d) {
            C2695f.m14189c(interfaceC2681c);
        }
        return m17017c;
    }
}
