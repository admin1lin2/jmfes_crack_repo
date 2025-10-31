package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.C2641b;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;

/* loaded from: classes.dex */
public final class Version implements Comparable<Version> {

    /* renamed from: j */
    public static final C1289a f5917j = new C1289a(null);

    /* renamed from: k */
    private static final Version f5918k = new Version(0, 0, 0, "");

    /* renamed from: l */
    private static final Version f5919l = new Version(0, 1, 0, "");

    /* renamed from: m */
    private static final Version f5920m;

    /* renamed from: n */
    private static final Version f5921n;

    /* renamed from: c */
    private final int f5922c;

    /* renamed from: f */
    private final int f5923f;

    /* renamed from: g */
    private final int f5924g;

    /* renamed from: h */
    private final String f5925h;

    /* renamed from: i */
    private final InterfaceC2445d f5926i;

    /* renamed from: androidx.window.core.Version$a */
    public static final class C1289a {
        private C1289a() {
        }

        public /* synthetic */ C1289a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final Version m7305a() {
            return Version.f5919l;
        }

        /* renamed from: b */
        public final Version m7306b(String str) {
            boolean m14437r;
            if (str != null) {
                m14437r = C2749s.m14437r(str);
                if (!m14437r) {
                    Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                    if (!matcher.matches()) {
                        return null;
                    }
                    String group = matcher.group(1);
                    Integer valueOf = group == null ? null : Integer.valueOf(Integer.parseInt(group));
                    if (valueOf == null) {
                        return null;
                    }
                    int intValue = valueOf.intValue();
                    String group2 = matcher.group(2);
                    Integer valueOf2 = group2 == null ? null : Integer.valueOf(Integer.parseInt(group2));
                    if (valueOf2 == null) {
                        return null;
                    }
                    int intValue2 = valueOf2.intValue();
                    String group3 = matcher.group(3);
                    Integer valueOf3 = group3 == null ? null : Integer.valueOf(Integer.parseInt(group3));
                    if (valueOf3 == null) {
                        return null;
                    }
                    int intValue3 = valueOf3.intValue();
                    String description = matcher.group(4) != null ? matcher.group(4) : "";
                    C2706h.m14204e(description, "description");
                    return new Version(intValue, intValue2, intValue3, description, null);
                }
            }
            return null;
        }
    }

    static {
        Version version = new Version(1, 0, 0, "");
        f5920m = version;
        f5921n = version;
    }

    private Version(int i6, int i7, int i8, String str) {
        InterfaceC2445d m13972a;
        this.f5922c = i6;
        this.f5923f = i7;
        this.f5924g = i8;
        this.f5925h = str;
        m13972a = C2641b.m13972a(new InterfaceC3020a<BigInteger>() { // from class: androidx.window.core.Version$bigInteger$2
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final BigInteger invoke() {
                return BigInteger.valueOf(Version.this.m7302d()).shiftLeft(32).or(BigInteger.valueOf(Version.this.m7303e())).shiftLeft(32).or(BigInteger.valueOf(Version.this.m7304f()));
            }
        });
        this.f5926i = m13972a;
    }

    public /* synthetic */ Version(int i6, int i7, int i8, String str, C2704f c2704f) {
        this(i6, i7, i8, str);
    }

    /* renamed from: c */
    private final BigInteger m7300c() {
        Object value = this.f5926i.getValue();
        C2706h.m14204e(value, "<get-bigInteger>(...)");
        return (BigInteger) value;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Version other) {
        C2706h.m14205f(other, "other");
        return m7300c().compareTo(other.m7300c());
    }

    /* renamed from: d */
    public final int m7302d() {
        return this.f5922c;
    }

    /* renamed from: e */
    public final int m7303e() {
        return this.f5923f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f5922c == version.f5922c && this.f5923f == version.f5923f && this.f5924g == version.f5924g;
    }

    /* renamed from: f */
    public final int m7304f() {
        return this.f5924g;
    }

    public int hashCode() {
        return ((((527 + this.f5922c) * 31) + this.f5923f) * 31) + this.f5924g;
    }

    public String toString() {
        boolean m14437r;
        m14437r = C2749s.m14437r(this.f5925h);
        return this.f5922c + '.' + this.f5923f + '.' + this.f5924g + (m14437r ^ true ? C2706h.m14211l("-", this.f5925h) : "");
    }
}
