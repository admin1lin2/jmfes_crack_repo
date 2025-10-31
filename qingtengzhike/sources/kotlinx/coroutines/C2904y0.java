package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.C2815d;

/* renamed from: kotlinx.coroutines.y0 */
/* loaded from: classes.dex */
public final class C2904y0 extends ExecutorCoroutineDispatcher implements InterfaceC2842j0 {

    /* renamed from: g */
    private final Executor f12763g;

    public C2904y0(Executor executor) {
        this.f12763g = executor;
        C2815d.m14641a(m14958H());
    }

    /* renamed from: G */
    private final void m14957G(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        C2843j1.m14725c(coroutineContext, C2901x0.m14956a("The task was rejected", rejectedExecutionException));
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor m14958H = m14958H();
            C2762c.m14469a();
            m14958H.execute(runnable);
        } catch (RejectedExecutionException e6) {
            C2762c.m14469a();
            m14957G(coroutineContext, e6);
            C2857o0.m14852b().mo14454D(coroutineContext, runnable);
        }
    }

    /* renamed from: H */
    public Executor m14958H() {
        return this.f12763g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor m14958H = m14958H();
        ExecutorService executorService = m14958H instanceof ExecutorService ? (ExecutorService) m14958H : null;
        if (executorService == null) {
            return;
        }
        executorService.shutdown();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2904y0) && ((C2904y0) obj).m14958H() == m14958H();
    }

    public int hashCode() {
        return System.identityHashCode(m14958H());
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return m14958H().toString();
    }
}
