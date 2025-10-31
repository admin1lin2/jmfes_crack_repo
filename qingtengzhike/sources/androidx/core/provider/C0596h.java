package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.InterfaceC0615a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: androidx.core.provider.h */
/* loaded from: classes.dex */
class C0596h {

    /* renamed from: androidx.core.provider.h$a */
    private static class a implements ThreadFactory {

        /* renamed from: a */
        private String f3281a;

        /* renamed from: b */
        private int f3282b;

        /* renamed from: androidx.core.provider.h$a$a, reason: collision with other inner class name */
        private static class C3513a extends Thread {

            /* renamed from: c */
            private final int f3283c;

            C3513a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f3283c = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f3283c);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f3281a = str;
            this.f3282b = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C3513a(runnable, this.f3281a, this.f3282b);
        }
    }

    /* renamed from: androidx.core.provider.h$b */
    private static class b<T> implements Runnable {

        /* renamed from: c */
        private Callable<T> f3284c;

        /* renamed from: f */
        private InterfaceC0615a<T> f3285f;

        /* renamed from: g */
        private Handler f3286g;

        /* renamed from: androidx.core.provider.h$b$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ InterfaceC0615a f3287c;

            /* renamed from: f */
            final /* synthetic */ Object f3288f;

            a(InterfaceC0615a interfaceC0615a, Object obj) {
                this.f3287c = interfaceC0615a;
                this.f3288f = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f3287c.accept(this.f3288f);
            }
        }

        b(Handler handler, Callable<T> callable, InterfaceC0615a<T> interfaceC0615a) {
            this.f3284c = callable;
            this.f3285f = interfaceC0615a;
            this.f3286g = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T t5;
            try {
                t5 = this.f3284c.call();
            } catch (Exception unused) {
                t5 = null;
            }
            this.f3286g.post(new a(this.f3285f, t5));
        }
    }

    /* renamed from: a */
    static ThreadPoolExecutor m3291a(String str, int i6, int i7) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i7, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i6));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    static <T> void m3292b(Executor executor, Callable<T> callable, InterfaceC0615a<T> interfaceC0615a) {
        executor.execute(new b(C0590b.m3252a(), callable, interfaceC0615a));
    }

    /* renamed from: c */
    static <T> T m3293c(ExecutorService executorService, Callable<T> callable, int i6) {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw e6;
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
