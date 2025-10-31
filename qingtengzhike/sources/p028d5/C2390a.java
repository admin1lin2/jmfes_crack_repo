package p028d5;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;

/* renamed from: d5.a */
/* loaded from: classes.dex */
public final class C2390a {

    /* renamed from: d */
    public static final a f11544d = new a(null);

    /* renamed from: e */
    public static final ByteString f11545e;

    /* renamed from: f */
    public static final ByteString f11546f;

    /* renamed from: g */
    public static final ByteString f11547g;

    /* renamed from: h */
    public static final ByteString f11548h;

    /* renamed from: i */
    public static final ByteString f11549i;

    /* renamed from: j */
    public static final ByteString f11550j;

    /* renamed from: a */
    public final ByteString f11551a;

    /* renamed from: b */
    public final ByteString f11552b;

    /* renamed from: c */
    public final int f11553c;

    /* renamed from: d5.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    static {
        ByteString.C3119a c3119a = ByteString.Companion;
        f11545e = c3119a.m15989d(":");
        f11546f = c3119a.m15989d(":status");
        f11547g = c3119a.m15989d(":method");
        f11548h = c3119a.m15989d(":path");
        f11549i = c3119a.m15989d(":scheme");
        f11550j = c3119a.m15989d(":authority");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2390a(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.C2706h.m14205f(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            okio.ByteString$a r0 = okio.ByteString.Companion
            okio.ByteString r2 = r0.m15989d(r2)
            okio.ByteString r3 = r0.m15989d(r3)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p028d5.C2390a.<init>(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2390a(ByteString name, String value) {
        this(name, ByteString.Companion.m15989d(value));
        C2706h.m14205f(name, "name");
        C2706h.m14205f(value, "value");
    }

    public C2390a(ByteString name, ByteString value) {
        C2706h.m14205f(name, "name");
        C2706h.m14205f(value, "value");
        this.f11551a = name;
        this.f11552b = value;
        this.f11553c = name.size() + 32 + value.size();
    }

    /* renamed from: a */
    public final ByteString m12963a() {
        return this.f11551a;
    }

    /* renamed from: b */
    public final ByteString m12964b() {
        return this.f11552b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2390a)) {
            return false;
        }
        C2390a c2390a = (C2390a) obj;
        return C2706h.m14200a(this.f11551a, c2390a.f11551a) && C2706h.m14200a(this.f11552b, c2390a.f11552b);
    }

    public int hashCode() {
        return (this.f11551a.hashCode() * 31) + this.f11552b.hashCode();
    }

    public String toString() {
        return this.f11551a.utf8() + ": " + this.f11552b.utf8();
    }
}
