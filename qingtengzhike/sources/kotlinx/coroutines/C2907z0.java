package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* renamed from: kotlinx.coroutines.z0 */
/* loaded from: classes.dex */
public final class C2907z0 {
    /* renamed from: a */
    public static final CoroutineDispatcher m14965a(Executor executor) {
        ExecutorC2854n0 executorC2854n0 = executor instanceof ExecutorC2854n0 ? (ExecutorC2854n0) executor : null;
        CoroutineDispatcher coroutineDispatcher = executorC2854n0 != null ? executorC2854n0.f12673c : null;
        return coroutineDispatcher == null ? new C2904y0(executor) : coroutineDispatcher;
    }
}
