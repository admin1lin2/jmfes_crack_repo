package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.internal.C2810a0;
import kotlinx.coroutines.internal.C2814c0;
import p124r4.C3308f;

/* renamed from: kotlinx.coroutines.scheduling.a */
/* loaded from: classes.dex */
public final class ExecutorC2874a extends ExecutorCoroutineDispatcher implements Executor {

    /* renamed from: g */
    public static final ExecutorC2874a f12717g = new ExecutorC2874a();

    /* renamed from: h */
    private static final CoroutineDispatcher f12718h;

    static {
        int m16643b;
        int m14639d;
        C2885l c2885l = C2885l.f12737f;
        m16643b = C3308f.m16643b(64, C2810a0.m14622a());
        m14639d = C2814c0.m14639d("kotlinx.coroutines.io.parallelism", m16643b, 0, 0, 12, null);
        f12718h = c2885l.m14456F(m14639d);
    }

    private ExecutorC2874a() {
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        f12718h.mo14454D(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo14454D(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.IO";
    }
}
