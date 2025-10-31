package p045g1;

import java.security.MessageDigest;
import p169z1.C3505j;

/* renamed from: g1.c */
/* loaded from: classes.dex */
public final class C2469c<T> {

    /* renamed from: e */
    private static final b<Object> f11860e = new a();

    /* renamed from: a */
    private final T f11861a;

    /* renamed from: b */
    private final b<T> f11862b;

    /* renamed from: c */
    private final String f11863c;

    /* renamed from: d */
    private volatile byte[] f11864d;

    /* renamed from: g1.c$a */
    class a implements b<Object> {
        a() {
        }

        @Override // p045g1.C2469c.b
        /* renamed from: a */
        public void mo7958a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* renamed from: g1.c$b */
    public interface b<T> {
        /* renamed from: a */
        void mo7958a(byte[] bArr, T t5, MessageDigest messageDigest);
    }

    private C2469c(String str, T t5, b<T> bVar) {
        this.f11863c = C3505j.m17335b(str);
        this.f11861a = t5;
        this.f11862b = (b) C3505j.m17337d(bVar);
    }

    /* renamed from: a */
    public static <T> C2469c<T> m13310a(String str, T t5, b<T> bVar) {
        return new C2469c<>(str, t5, bVar);
    }

    /* renamed from: b */
    private static <T> b<T> m13311b() {
        return (b<T>) f11860e;
    }

    /* renamed from: d */
    private byte[] m13312d() {
        if (this.f11864d == null) {
            this.f11864d = this.f11863c.getBytes(InterfaceC2468b.f11859a);
        }
        return this.f11864d;
    }

    /* renamed from: e */
    public static <T> C2469c<T> m13313e(String str) {
        return new C2469c<>(str, null, m13311b());
    }

    /* renamed from: f */
    public static <T> C2469c<T> m13314f(String str, T t5) {
        return new C2469c<>(str, t5, m13311b());
    }

    /* renamed from: c */
    public T m13315c() {
        return this.f11861a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2469c) {
            return this.f11863c.equals(((C2469c) obj).f11863c);
        }
        return false;
    }

    /* renamed from: g */
    public void m13316g(T t5, MessageDigest messageDigest) {
        this.f11862b.mo7958a(m13312d(), t5, messageDigest);
    }

    public int hashCode() {
        return this.f11863c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f11863c + "'}";
    }
}
