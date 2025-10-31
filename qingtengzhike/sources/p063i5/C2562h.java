package p063i5;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.h */
/* loaded from: classes.dex */
public class C2562h extends C2578x {

    /* renamed from: f */
    private C2578x f12153f;

    public C2562h(C2578x delegate) {
        C2706h.m14205f(delegate, "delegate");
        this.f12153f = delegate;
    }

    @Override // p063i5.C2578x
    /* renamed from: a */
    public C2578x mo13705a() {
        return this.f12153f.mo13705a();
    }

    @Override // p063i5.C2578x
    /* renamed from: b */
    public C2578x mo13706b() {
        return this.f12153f.mo13706b();
    }

    @Override // p063i5.C2578x
    /* renamed from: c */
    public long mo13707c() {
        return this.f12153f.mo13707c();
    }

    @Override // p063i5.C2578x
    /* renamed from: d */
    public C2578x mo13708d(long j6) {
        return this.f12153f.mo13708d(j6);
    }

    @Override // p063i5.C2578x
    /* renamed from: e */
    public boolean mo13709e() {
        return this.f12153f.mo13709e();
    }

    @Override // p063i5.C2578x
    /* renamed from: f */
    public void mo13710f() {
        this.f12153f.mo13710f();
    }

    @Override // p063i5.C2578x
    /* renamed from: g */
    public C2578x mo13711g(long j6, TimeUnit unit) {
        C2706h.m14205f(unit, "unit");
        return this.f12153f.mo13711g(j6, unit);
    }

    /* renamed from: i */
    public final C2578x m13712i() {
        return this.f12153f;
    }

    /* renamed from: j */
    public final C2562h m13713j(C2578x delegate) {
        C2706h.m14205f(delegate, "delegate");
        this.f12153f = delegate;
        return this;
    }
}
