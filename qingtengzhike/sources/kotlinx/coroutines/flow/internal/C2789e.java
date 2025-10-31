package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;

/* renamed from: kotlinx.coroutines.flow.internal.e */
/* loaded from: classes.dex */
final class C2789e implements InterfaceC2681c<Object> {

    /* renamed from: c */
    public static final C2789e f12576c = new C2789e();

    /* renamed from: f */
    private static final CoroutineContext f12577f = EmptyCoroutineContext.INSTANCE;

    private C2789e() {
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        return f12577f;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public void resumeWith(Object obj) {
    }
}
