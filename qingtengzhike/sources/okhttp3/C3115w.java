package okhttp3;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;

/* renamed from: okhttp3.w */
/* loaded from: classes.dex */
public final class C3115w {

    /* renamed from: e */
    public static final a f13737e = new a(null);

    /* renamed from: f */
    private static final Pattern f13738f = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: g */
    private static final Pattern f13739g = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    private final String f13740a;

    /* renamed from: b */
    private final String f13741b;

    /* renamed from: c */
    private final String f13742c;

    /* renamed from: d */
    private final String[] f13743d;

    /* renamed from: okhttp3.w$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C3115w m15890a(String str) {
            C2706h.m14205f(str, "<this>");
            Matcher matcher = C3115w.f13738f.matcher(str);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
            }
            String group = matcher.group(1);
            C2706h.m14204e(group, "typeSubtype.group(1)");
            Locale US = Locale.US;
            C2706h.m14204e(US, "US");
            String lowerCase = group.toLowerCase(US);
            C2706h.m14204e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String group2 = matcher.group(2);
            C2706h.m14204e(group2, "typeSubtype.group(2)");
            C2706h.m14204e(US, "US");
            String lowerCase2 = group2.toLowerCase(US);
            C2706h.m14204e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = C3115w.f13739g.matcher(str);
            for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
                matcher2.region(end, str.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String substring = str.substring(end);
                    C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
                    sb.append(substring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                String group3 = matcher2.group(1);
                if (group3 != null) {
                    String group4 = matcher2.group(2);
                    if (group4 == null) {
                        group4 = matcher2.group(3);
                    } else if (C2749s.m14431C(group4, "'", false, 2, null) && C2749s.m14435p(group4, "'", false, 2, null) && group4.length() > 2) {
                        group4 = group4.substring(1, group4.length() - 1);
                        C2706h.m14204e(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    arrayList.add(group3);
                    arrayList.add(group4);
                }
            }
            return new C3115w(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]), null);
        }

        /* renamed from: b */
        public final C3115w m15891b(String str) {
            C2706h.m14205f(str, "<this>");
            try {
                return m15890a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private C3115w(String str, String str2, String str3, String[] strArr) {
        this.f13740a = str;
        this.f13741b = str2;
        this.f13742c = str3;
        this.f13743d = strArr;
    }

    public /* synthetic */ C3115w(String str, String str2, String str3, String[] strArr, C2704f c2704f) {
        this(str, str2, str3, strArr);
    }

    /* renamed from: d */
    public static /* synthetic */ Charset m15886d(C3115w c3115w, Charset charset, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            charset = null;
        }
        return c3115w.m15888c(charset);
    }

    /* renamed from: e */
    public static final C3115w m15887e(String str) {
        return f13737e.m15890a(str);
    }

    /* renamed from: c */
    public final Charset m15888c(Charset charset) {
        String m15889f = m15889f("charset");
        if (m15889f == null) {
            return charset;
        }
        try {
            return Charset.forName(m15889f);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3115w) && C2706h.m14200a(((C3115w) obj).f13740a, this.f13740a);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x001b */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m15889f(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.C2706h.m14205f(r5, r0)
            java.lang.String[] r0 = r4.f13743d
            int r0 = r0.length
            int r0 = r0 + (-1)
            r1 = 2
            r2 = 0
            int r0 = p062i4.C2554c.m13618b(r2, r0, r1)
            if (r0 < 0) goto L28
        L12:
            java.lang.String[] r1 = r4.f13743d
            r1 = r1[r2]
            r3 = 1
            boolean r1 = kotlin.text.C2741k.m14413q(r1, r5, r3)
            if (r1 == 0) goto L23
            java.lang.String[] r5 = r4.f13743d
            int r2 = r2 + r3
            r5 = r5[r2]
            return r5
        L23:
            if (r2 == r0) goto L28
            int r2 = r2 + 2
            goto L12
        L28:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3115w.m15889f(java.lang.String):java.lang.String");
    }

    public int hashCode() {
        return this.f13740a.hashCode();
    }

    public String toString() {
        return this.f13740a;
    }
}
