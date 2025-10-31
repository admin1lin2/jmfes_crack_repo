package p065j0;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p065j0.AbstractC2585a;

/* renamed from: j0.d */
/* loaded from: classes.dex */
public final class C2588d extends AbstractC2585a {
    public C2588d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C2588d(AbstractC2585a initialExtras) {
        C2706h.m14205f(initialExtras, "initialExtras");
        m13765b().putAll(initialExtras.m13765b());
    }

    public /* synthetic */ C2588d(AbstractC2585a abstractC2585a, int i6, C2704f c2704f) {
        this((i6 & 1) != 0 ? AbstractC2585a.a.f12198b : abstractC2585a);
    }

    @Override // p065j0.AbstractC2585a
    /* renamed from: a */
    public <T> T mo13764a(AbstractC2585a.b<T> key) {
        C2706h.m14205f(key, "key");
        return (T) m13765b().get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final <T> void m13768c(AbstractC2585a.b<T> key, T t5) {
        C2706h.m14205f(key, "key");
        m13765b().put(key, t5);
    }
}
