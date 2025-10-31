package p063i5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.x */
/* loaded from: classes.dex */
public class C2578x {

    /* renamed from: d */
    public static final b f12192d = new b(null);

    /* renamed from: e */
    public static final C2578x f12193e = new a();

    /* renamed from: a */
    private boolean f12194a;

    /* renamed from: b */
    private long f12195b;

    /* renamed from: c */
    private long f12196c;

    /* renamed from: i5.x$a */
    public static final class a extends C2578x {
        a() {
        }

        @Override // p063i5.C2578x
        /* renamed from: d */
        public C2578x mo13708d(long j6) {
            return this;
        }

        @Override // p063i5.C2578x
        /* renamed from: f */
        public void mo13710f() {
        }

        @Override // p063i5.C2578x
        /* renamed from: g */
        public C2578x mo13711g(long j6, TimeUnit unit) {
            C2706h.m14205f(unit, "unit");
            return this;
        }
    }

    /* renamed from: i5.x$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: a */
    public C2578x mo13705a() {
        this.f12194a = false;
        return this;
    }

    /* renamed from: b */
    public C2578x mo13706b() {
        this.f12196c = 0L;
        return this;
    }

    /* renamed from: c */
    public long mo13707c() {
        if (this.f12194a) {
            return this.f12195b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    /* renamed from: d */
    public C2578x mo13708d(long j6) {
        this.f12194a = true;
        this.f12195b = j6;
        return this;
    }

    /* renamed from: e */
    public boolean mo13709e() {
        return this.f12194a;
    }

    /* renamed from: f */
    public void mo13710f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f12194a && this.f12195b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* renamed from: g */
    public C2578x mo13711g(long j6, TimeUnit unit) {
        C2706h.m14205f(unit, "unit");
        if (j6 >= 0) {
            this.f12196c = unit.toNanos(j6);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j6).toString());
    }

    /* renamed from: h */
    public long m13759h() {
        return this.f12196c;
    }
}
