package androidx.core.util;

/* renamed from: androidx.core.util.d */
/* loaded from: classes.dex */
public class C0618d<F, S> {

    /* renamed from: a */
    public final F f3333a;

    /* renamed from: b */
    public final S f3334b;

    public C0618d(F f6, S s5) {
        this.f3333a = f6;
        this.f3334b = s5;
    }

    /* renamed from: a */
    public static <A, B> C0618d<A, B> m3354a(A a6, B b6) {
        return new C0618d<>(a6, b6);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0618d)) {
            return false;
        }
        C0618d c0618d = (C0618d) obj;
        return C0617c.m3349a(c0618d.f3333a, this.f3333a) && C0617c.m3349a(c0618d.f3334b, this.f3334b);
    }

    public int hashCode() {
        F f6 = this.f3333a;
        int hashCode = f6 == null ? 0 : f6.hashCode();
        S s5 = this.f3334b;
        return hashCode ^ (s5 != null ? s5.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f3333a + " " + this.f3334b + "}";
    }
}
