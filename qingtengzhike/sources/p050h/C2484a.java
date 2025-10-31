package p050h;

import java.util.concurrent.Executor;

/* renamed from: h.a */
/* loaded from: classes.dex */
public class C2484a extends AbstractC2487d {

    /* renamed from: c */
    private static volatile C2484a f11891c;

    /* renamed from: d */
    private static final Executor f11892d = new a();

    /* renamed from: e */
    private static final Executor f11893e = new b();

    /* renamed from: a */
    private AbstractC2487d f11894a;

    /* renamed from: b */
    private AbstractC2487d f11895b;

    /* renamed from: h.a$a */
    static class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C2484a.m13345d().mo13348c(runnable);
        }
    }

    /* renamed from: h.a$b */
    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C2484a.m13345d().mo13346a(runnable);
        }
    }

    private C2484a() {
        C2486c c2486c = new C2486c();
        this.f11895b = c2486c;
        this.f11894a = c2486c;
    }

    /* renamed from: d */
    public static C2484a m13345d() {
        if (f11891c != null) {
            return f11891c;
        }
        synchronized (C2484a.class) {
            if (f11891c == null) {
                f11891c = new C2484a();
            }
        }
        return f11891c;
    }

    @Override // p050h.AbstractC2487d
    /* renamed from: a */
    public void mo13346a(Runnable runnable) {
        this.f11894a.mo13346a(runnable);
    }

    @Override // p050h.AbstractC2487d
    /* renamed from: b */
    public boolean mo13347b() {
        return this.f11894a.mo13347b();
    }

    @Override // p050h.AbstractC2487d
    /* renamed from: c */
    public void mo13348c(Runnable runnable) {
        this.f11894a.mo13348c(runnable);
    }
}
