package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.internal.C2838x;
import kotlinx.coroutines.internal.ThreadContextKt;
import p041f4.C2447f;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.y1 */
/* loaded from: classes.dex */
public final class C2905y1<T> extends C2838x<T> {

    /* renamed from: h */
    private ThreadLocal<Pair<CoroutineContext, Object>> f12764h;

    @Override // kotlinx.coroutines.internal.C2838x, kotlinx.coroutines.AbstractC2755a
    /* renamed from: t0 */
    protected void mo14462t0(Object obj) {
        Pair<CoroutineContext, Object> pair = this.f12764h.get();
        if (pair != null) {
            ThreadContextKt.m14615a(pair.component1(), pair.component2());
            this.f12764h.set(null);
        }
        Object m14961a = C2906z.m14961a(obj, this.f12651g);
        InterfaceC2681c<T> interfaceC2681c = this.f12651g;
        CoroutineContext context = interfaceC2681c.getContext();
        Object m14617c = ThreadContextKt.m14617c(context, null);
        C2905y1<?> m14453f = m14617c != ThreadContextKt.f12600a ? CoroutineContextKt.m14453f(interfaceC2681c, context, m14617c) : null;
        try {
            this.f12651g.resumeWith(m14961a);
            C2449h c2449h = C2449h.f11828a;
        } finally {
            if (m14453f == null || m14453f.m14959y0()) {
                ThreadContextKt.m14615a(context, m14617c);
            }
        }
    }

    /* renamed from: y0 */
    public final boolean m14959y0() {
        if (this.f12764h.get() == null) {
            return false;
        }
        this.f12764h.set(null);
        return true;
    }

    /* renamed from: z0 */
    public final void m14960z0(CoroutineContext coroutineContext, Object obj) {
        this.f12764h.set(C2447f.m13276a(coroutineContext, obj));
    }
}
