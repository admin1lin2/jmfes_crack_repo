package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.InterfaceC2677a;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlin.coroutines.b */
/* loaded from: classes.dex */
public abstract class AbstractC2680b<B extends CoroutineContext.InterfaceC2677a, E extends B> implements CoroutineContext.InterfaceC2678b<E> {

    /* renamed from: c */
    private final InterfaceC3031l<CoroutineContext.InterfaceC2677a, E> f12424c;

    /* renamed from: f */
    private final CoroutineContext.InterfaceC2678b<?> f12425f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.CoroutineContext$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, n4.l<? super kotlin.coroutines.CoroutineContext$a, ? extends E extends B>, n4.l<kotlin.coroutines.CoroutineContext$a, E extends B>] */
    public AbstractC2680b(CoroutineContext.InterfaceC2678b<B> baseKey, InterfaceC3031l<? super CoroutineContext.InterfaceC2677a, ? extends E> safeCast) {
        C2706h.m14205f(baseKey, "baseKey");
        C2706h.m14205f(safeCast, "safeCast");
        this.f12424c = safeCast;
        this.f12425f = baseKey instanceof AbstractC2680b ? (CoroutineContext.InterfaceC2678b<B>) ((AbstractC2680b) baseKey).f12425f : baseKey;
    }

    /* renamed from: a */
    public final boolean m14160a(CoroutineContext.InterfaceC2678b<?> key) {
        C2706h.m14205f(key, "key");
        return key == this || this.f12425f == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/coroutines/CoroutineContext$a;)TE; */
    /* renamed from: b */
    public final CoroutineContext.InterfaceC2677a m14161b(CoroutineContext.InterfaceC2677a element) {
        C2706h.m14205f(element, "element");
        return (CoroutineContext.InterfaceC2677a) this.f12424c.invoke(element);
    }
}
