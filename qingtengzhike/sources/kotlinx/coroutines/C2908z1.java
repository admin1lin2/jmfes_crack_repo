package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.z1 */
/* loaded from: classes.dex */
final class C2908z1 implements CoroutineContext.InterfaceC2677a, CoroutineContext.InterfaceC2678b<C2908z1> {

    /* renamed from: c */
    public static final C2908z1 f12765c = new C2908z1();

    private C2908z1() {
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
        return this;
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
