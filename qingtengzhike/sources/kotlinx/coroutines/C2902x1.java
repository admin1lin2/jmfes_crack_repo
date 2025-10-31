package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* renamed from: kotlinx.coroutines.x1 */
/* loaded from: classes.dex */
public final class C2902x1 extends CoroutineDispatcher {

    /* renamed from: f */
    public static final C2902x1 f12762f = new C2902x1();

    private C2902x1() {
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        C2758a2 c2758a2 = (C2758a2) coroutineContext.get(C2758a2.f12528f);
        if (c2758a2 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c2758a2.f12529c = true;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: E */
    public boolean mo14455E(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
