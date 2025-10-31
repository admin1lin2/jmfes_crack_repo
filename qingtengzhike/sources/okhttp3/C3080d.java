package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: okhttp3.d */
/* loaded from: classes.dex */
public final class C3080d {

    /* renamed from: n */
    public static final b f13297n = new b(null);

    /* renamed from: o */
    public static final C3080d f13298o = new a().m15435d().m15433a();

    /* renamed from: p */
    public static final C3080d f13299p = new a().m15436e().m15434c(Integer.MAX_VALUE, TimeUnit.SECONDS).m15433a();

    /* renamed from: a */
    private final boolean f13300a;

    /* renamed from: b */
    private final boolean f13301b;

    /* renamed from: c */
    private final int f13302c;

    /* renamed from: d */
    private final int f13303d;

    /* renamed from: e */
    private final boolean f13304e;

    /* renamed from: f */
    private final boolean f13305f;

    /* renamed from: g */
    private final boolean f13306g;

    /* renamed from: h */
    private final int f13307h;

    /* renamed from: i */
    private final int f13308i;

    /* renamed from: j */
    private final boolean f13309j;

    /* renamed from: k */
    private final boolean f13310k;

    /* renamed from: l */
    private final boolean f13311l;

    /* renamed from: m */
    private String f13312m;

    /* renamed from: okhttp3.d$a */
    public static final class a {

        /* renamed from: a */
        private boolean f13313a;

        /* renamed from: b */
        private boolean f13314b;

        /* renamed from: c */
        private int f13315c = -1;

        /* renamed from: d */
        private int f13316d = -1;

        /* renamed from: e */
        private int f13317e = -1;

        /* renamed from: f */
        private boolean f13318f;

        /* renamed from: g */
        private boolean f13319g;

        /* renamed from: h */
        private boolean f13320h;

        /* renamed from: b */
        private final int m15432b(long j6) {
            if (j6 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j6;
        }

        /* renamed from: a */
        public final C3080d m15433a() {
            return new C3080d(this.f13313a, this.f13314b, this.f13315c, -1, false, false, false, this.f13316d, this.f13317e, this.f13318f, this.f13319g, this.f13320h, null, null);
        }

        /* renamed from: c */
        public final a m15434c(int i6, TimeUnit timeUnit) {
            C2706h.m14205f(timeUnit, "timeUnit");
            if (i6 >= 0) {
                this.f13316d = m15432b(timeUnit.toSeconds(i6));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i6).toString());
        }

        /* renamed from: d */
        public final a m15435d() {
            this.f13313a = true;
            return this;
        }

        /* renamed from: e */
        public final a m15436e() {
            this.f13318f = true;
            return this;
        }
    }

    /* renamed from: okhttp3.d$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        private final int m15437a(String str, String str2, int i6) {
            boolean m14321G;
            int length = str.length();
            while (i6 < length) {
                m14321G = StringsKt__StringsKt.m14321G(str2, str.charAt(i6), false, 2, null);
                if (m14321G) {
                    return i6;
                }
                i6++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x00cf A[SYNTHETIC] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final okhttp3.C3080d m15438b(okhttp3.C3112t r31) {
            /*
                Method dump skipped, instructions count: 423
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3080d.b.m15438b(okhttp3.t):okhttp3.d");
        }
    }

    private C3080d(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, String str) {
        this.f13300a = z5;
        this.f13301b = z6;
        this.f13302c = i6;
        this.f13303d = i7;
        this.f13304e = z7;
        this.f13305f = z8;
        this.f13306g = z9;
        this.f13307h = i8;
        this.f13308i = i9;
        this.f13309j = z10;
        this.f13310k = z11;
        this.f13311l = z12;
        this.f13312m = str;
    }

    public /* synthetic */ C3080d(boolean z5, boolean z6, int i6, int i7, boolean z7, boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, String str, C2704f c2704f) {
        this(z5, z6, i6, i7, z7, z8, z9, i8, i9, z10, z11, z12, str);
    }

    /* renamed from: a */
    public final boolean m15423a() {
        return this.f13304e;
    }

    /* renamed from: b */
    public final boolean m15424b() {
        return this.f13305f;
    }

    /* renamed from: c */
    public final int m15425c() {
        return this.f13302c;
    }

    /* renamed from: d */
    public final int m15426d() {
        return this.f13307h;
    }

    /* renamed from: e */
    public final int m15427e() {
        return this.f13308i;
    }

    /* renamed from: f */
    public final boolean m15428f() {
        return this.f13306g;
    }

    /* renamed from: g */
    public final boolean m15429g() {
        return this.f13300a;
    }

    /* renamed from: h */
    public final boolean m15430h() {
        return this.f13301b;
    }

    /* renamed from: i */
    public final boolean m15431i() {
        return this.f13309j;
    }

    public String toString() {
        String str = this.f13312m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f13300a) {
            sb.append("no-cache, ");
        }
        if (this.f13301b) {
            sb.append("no-store, ");
        }
        if (this.f13302c != -1) {
            sb.append("max-age=");
            sb.append(this.f13302c);
            sb.append(", ");
        }
        if (this.f13303d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f13303d);
            sb.append(", ");
        }
        if (this.f13304e) {
            sb.append("private, ");
        }
        if (this.f13305f) {
            sb.append("public, ");
        }
        if (this.f13306g) {
            sb.append("must-revalidate, ");
        }
        if (this.f13307h != -1) {
            sb.append("max-stale=");
            sb.append(this.f13307h);
            sb.append(", ");
        }
        if (this.f13308i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f13308i);
            sb.append(", ");
        }
        if (this.f13309j) {
            sb.append("only-if-cached, ");
        }
        if (this.f13310k) {
            sb.append("no-transform, ");
        }
        if (this.f13311l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        this.f13312m = sb2;
        return sb2;
    }
}
