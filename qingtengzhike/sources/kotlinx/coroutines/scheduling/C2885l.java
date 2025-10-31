package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: kotlinx.coroutines.scheduling.l */
/* loaded from: classes.dex */
final class C2885l extends CoroutineDispatcher {

    /* renamed from: f */
    public static final C2885l f12737f = new C2885l();

    private C2885l() {
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        C2875b.f12719l.m14908H(runnable, C2884k.f12736g, false);
    }
}
