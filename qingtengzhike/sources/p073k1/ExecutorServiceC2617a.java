package p073k1;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: k1.a */
/* loaded from: classes.dex */
public final class ExecutorServiceC2617a implements ExecutorService {

    /* renamed from: f */
    private static final long f12300f = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: g */
    private static volatile int f12301g;

    /* renamed from: c */
    private final ExecutorService f12302c;

    /* renamed from: k1.a$a */
    public static final class a {

        /* renamed from: a */
        private final boolean f12303a;

        /* renamed from: b */
        private int f12304b;

        /* renamed from: c */
        private int f12305c;

        /* renamed from: d */
        private c f12306d = c.f12317d;

        /* renamed from: e */
        private String f12307e;

        /* renamed from: f */
        private long f12308f;

        a(boolean z5) {
            this.f12303a = z5;
        }

        /* renamed from: a */
        public ExecutorServiceC2617a m13912a() {
            if (TextUtils.isEmpty(this.f12307e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f12307e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f12304b, this.f12305c, this.f12308f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.f12307e, this.f12306d, this.f12303a));
            if (this.f12308f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC2617a(threadPoolExecutor);
        }

        /* renamed from: b */
        public a m13913b(String str) {
            this.f12307e = str;
            return this;
        }

        /* renamed from: c */
        public a m13914c(int i6) {
            this.f12304b = i6;
            this.f12305c = i6;
            return this;
        }
    }

    /* renamed from: k1.a$b */
    private static final class b implements ThreadFactory {

        /* renamed from: a */
        private final String f12309a;

        /* renamed from: b */
        final c f12310b;

        /* renamed from: c */
        final boolean f12311c;

        /* renamed from: d */
        private int f12312d;

        /* renamed from: k1.a$b$a */
        class a extends Thread {
            a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.f12311c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    b.this.f12310b.mo13915a(th);
                }
            }
        }

        b(String str, c cVar, boolean z5) {
            this.f12309a = str;
            this.f12310b = cVar;
            this.f12311c = z5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            a aVar;
            aVar = new a(runnable, "glide-" + this.f12309a + "-thread-" + this.f12312d);
            this.f12312d = this.f12312d + 1;
            return aVar;
        }
    }

    /* renamed from: k1.a$c */
    public interface c {

        /* renamed from: a */
        public static final c f12314a = new a();

        /* renamed from: b */
        public static final c f12315b;

        /* renamed from: c */
        public static final c f12316c;

        /* renamed from: d */
        public static final c f12317d;

        /* renamed from: k1.a$c$a */
        class a implements c {
            a() {
            }

            @Override // p073k1.ExecutorServiceC2617a.c
            /* renamed from: a */
            public void mo13915a(Throwable th) {
            }
        }

        /* renamed from: k1.a$c$b */
        class b implements c {
            b() {
            }

            @Override // p073k1.ExecutorServiceC2617a.c
            /* renamed from: a */
            public void mo13915a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* renamed from: k1.a$c$c, reason: collision with other inner class name */
        class C3533c implements c {
            C3533c() {
            }

            @Override // p073k1.ExecutorServiceC2617a.c
            /* renamed from: a */
            public void mo13915a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f12315b = bVar;
            f12316c = new C3533c();
            f12317d = bVar;
        }

        /* renamed from: a */
        void mo13915a(Throwable th);
    }

    ExecutorServiceC2617a(ExecutorService executorService) {
        this.f12302c = executorService;
    }

    /* renamed from: a */
    public static int m13904a() {
        if (f12301g == 0) {
            f12301g = Math.min(4, C2618b.m13916a());
        }
        return f12301g;
    }

    /* renamed from: b */
    public static a m13905b() {
        return new a(true).m13914c(m13904a() >= 4 ? 2 : 1).m13913b("animation");
    }

    /* renamed from: c */
    public static ExecutorServiceC2617a m13906c() {
        return m13905b().m13912a();
    }

    /* renamed from: d */
    public static a m13907d() {
        return new a(true).m13914c(1).m13913b("disk-cache");
    }

    /* renamed from: e */
    public static ExecutorServiceC2617a m13908e() {
        return m13907d().m13912a();
    }

    /* renamed from: f */
    public static a m13909f() {
        return new a(false).m13914c(m13904a()).m13913b("source");
    }

    /* renamed from: g */
    public static ExecutorServiceC2617a m13910g() {
        return m13909f().m13912a();
    }

    /* renamed from: h */
    public static ExecutorServiceC2617a m13911h() {
        return new ExecutorServiceC2617a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f12300f, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b("source-unlimited", c.f12317d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j6, TimeUnit timeUnit) {
        return this.f12302c.awaitTermination(j6, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f12302c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f12302c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j6, TimeUnit timeUnit) {
        return this.f12302c.invokeAll(collection, j6, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f12302c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j6, TimeUnit timeUnit) {
        return (T) this.f12302c.invokeAny(collection, j6, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f12302c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f12302c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f12302c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f12302c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f12302c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t5) {
        return this.f12302c.submit(runnable, t5);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f12302c.submit(callable);
    }

    public String toString() {
        return this.f12302c.toString();
    }
}
