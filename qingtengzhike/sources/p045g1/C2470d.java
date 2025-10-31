package p045g1;

import java.security.MessageDigest;
import p071k.C2607a;
import p169z1.C3497b;

/* renamed from: g1.d */
/* loaded from: classes.dex */
public final class C2470d implements InterfaceC2468b {

    /* renamed from: b */
    private final C2607a<C2469c<?>, Object> f11865b = new C3497b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    private static <T> void m13317f(C2469c<T> c2469c, Object obj, MessageDigest messageDigest) {
        c2469c.m13316g(obj, messageDigest);
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        for (int i6 = 0; i6 < this.f11865b.size(); i6++) {
            m13317f(this.f11865b.m13882i(i6), this.f11865b.m13886m(i6), messageDigest);
        }
    }

    /* renamed from: c */
    public <T> T m13318c(C2469c<T> c2469c) {
        return this.f11865b.containsKey(c2469c) ? (T) this.f11865b.get(c2469c) : c2469c.m13315c();
    }

    /* renamed from: d */
    public void m13319d(C2470d c2470d) {
        this.f11865b.mo13883j(c2470d.f11865b);
    }

    /* renamed from: e */
    public <T> C2470d m13320e(C2469c<T> c2469c, T t5) {
        this.f11865b.put(c2469c, t5);
        return this;
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (obj instanceof C2470d) {
            return this.f11865b.equals(((C2470d) obj).f11865b);
        }
        return false;
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        return this.f11865b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f11865b + '}';
    }
}
