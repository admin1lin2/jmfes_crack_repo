package p169z1;

import java.util.concurrent.Executor;

/* renamed from: z1.e */
/* loaded from: classes.dex */
public final class C3500e {

    /* renamed from: a */
    private static final Executor f14554a = new a();

    /* renamed from: b */
    private static final Executor f14555b = new b();

    /* renamed from: z1.e$a */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C3506k.m17358t(runnable);
        }
    }

    /* renamed from: z1.e$b */
    class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m17320a() {
        return f14555b;
    }

    /* renamed from: b */
    public static Executor m17321b() {
        return f14554a;
    }
}
