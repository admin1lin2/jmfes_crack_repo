package androidx.core.os;

import android.os.Handler;
import androidx.core.util.C0622h;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: androidx.core.os.f */
/* loaded from: classes.dex */
public final class C0587f {

    /* renamed from: androidx.core.os.f$a */
    private static class a implements Executor {

        /* renamed from: c */
        private final Handler f3237c;

        a(Handler handler) {
            this.f3237c = (Handler) C0622h.m3361f(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f3237c.post((Runnable) C0622h.m3361f(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f3237c + " is shutting down");
        }
    }

    /* renamed from: a */
    public static Executor m3244a(Handler handler) {
        return new a(handler);
    }
}
