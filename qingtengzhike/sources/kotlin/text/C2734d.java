package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.text.d */
/* loaded from: classes.dex */
public final class C2734d {

    /* renamed from: a */
    public static final C2734d f12501a = new C2734d();

    /* renamed from: b */
    public static final Charset f12502b;

    /* renamed from: c */
    public static final Charset f12503c;

    /* renamed from: d */
    public static final Charset f12504d;

    /* renamed from: e */
    public static final Charset f12505e;

    /* renamed from: f */
    public static final Charset f12506f;

    /* renamed from: g */
    public static final Charset f12507g;

    /* renamed from: h */
    private static volatile Charset f12508h;

    /* renamed from: i */
    private static volatile Charset f12509i;

    static {
        Charset forName = Charset.forName("UTF-8");
        C2706h.m14204e(forName, "forName(\"UTF-8\")");
        f12502b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        C2706h.m14204e(forName2, "forName(\"UTF-16\")");
        f12503c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        C2706h.m14204e(forName3, "forName(\"UTF-16BE\")");
        f12504d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        C2706h.m14204e(forName4, "forName(\"UTF-16LE\")");
        f12505e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        C2706h.m14204e(forName5, "forName(\"US-ASCII\")");
        f12506f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        C2706h.m14204e(forName6, "forName(\"ISO-8859-1\")");
        f12507g = forName6;
    }

    private C2734d() {
    }

    /* renamed from: a */
    public final Charset m14372a() {
        Charset charset = f12509i;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C2706h.m14204e(forName, "forName(\"UTF-32BE\")");
        f12509i = forName;
        return forName;
    }

    /* renamed from: b */
    public final Charset m14373b() {
        Charset charset = f12508h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C2706h.m14204e(forName, "forName(\"UTF-32LE\")");
        f12508h = forName;
        return forName;
    }
}
