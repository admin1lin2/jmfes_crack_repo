package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3035p;

/* renamed from: kotlin.coroutines.a */
/* loaded from: classes.dex */
public abstract class AbstractC2679a implements CoroutineContext.InterfaceC2677a {
    private final CoroutineContext.InterfaceC2678b<?> key;

    public AbstractC2679a(CoroutineContext.InterfaceC2678b<?> key) {
        C2706h.m14205f(key, "key");
        this.key = key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r5, InterfaceC3035p<? super R, ? super CoroutineContext.InterfaceC2677a, ? extends R> interfaceC3035p) {
        return (R) CoroutineContext.InterfaceC2677a.a.m14156a(this, r5, interfaceC3035p);
    }

    @Override // kotlin.coroutines.CoroutineContext.InterfaceC2677a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.InterfaceC2677a> E get(CoroutineContext.InterfaceC2678b<E> interfaceC2678b) {
        return (E) CoroutineContext.InterfaceC2677a.a.m14157b(this, interfaceC2678b);
    }

    @Override // kotlin.coroutines.CoroutineContext.InterfaceC2677a
    public CoroutineContext.InterfaceC2678b<?> getKey() {
        return this.key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC2678b<?> interfaceC2678b) {
        return CoroutineContext.InterfaceC2677a.a.m14158c(this, interfaceC2678b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.InterfaceC2677a.a.m14159d(this, coroutineContext);
    }
}
