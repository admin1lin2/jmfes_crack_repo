package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.flow.internal.d */
/* loaded from: classes.dex */
public final class C2788d implements CoroutineContext {

    /* renamed from: c */
    public final Throwable f12574c;

    /* renamed from: f */
    private final /* synthetic */ CoroutineContext f12575f;

    public C2788d(Throwable th, CoroutineContext coroutineContext) {
        this.f12574c = th;
        this.f12575f = coroutineContext;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r5, InterfaceC3035p<? super R, ? super CoroutineContext.InterfaceC2677a, ? extends R> interfaceC3035p) {
        return (R) this.f12575f.fold(r5, interfaceC3035p);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.InterfaceC2677a> E get(CoroutineContext.InterfaceC2678b<E> interfaceC2678b) {
        return (E) this.f12575f.get(interfaceC2678b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC2678b<?> interfaceC2678b) {
        return this.f12575f.minusKey(interfaceC2678b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.f12575f.plus(coroutineContext);
    }
}
