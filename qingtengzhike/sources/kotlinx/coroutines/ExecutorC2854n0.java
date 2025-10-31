package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

/* renamed from: kotlinx.coroutines.n0 */
/* loaded from: classes.dex */
final class ExecutorC2854n0 implements Executor {

    /* renamed from: c */
    public final CoroutineDispatcher f12673c;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f12673c.mo14454D(EmptyCoroutineContext.INSTANCE, runnable);
    }

    public String toString() {
        return this.f12673c.toString();
    }
}
