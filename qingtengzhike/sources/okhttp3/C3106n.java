package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p013b5.C1349c;
import p160x4.C3476a;
import p160x4.C3479d;

/* renamed from: okhttp3.n */
/* loaded from: classes.dex */
public final class C3106n {

    /* renamed from: j */
    public static final a f13683j = new a(null);

    /* renamed from: k */
    private static final Pattern f13684k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: l */
    private static final Pattern f13685l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: m */
    private static final Pattern f13686m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: n */
    private static final Pattern f13687n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    private final String f13688a;

    /* renamed from: b */
    private final String f13689b;

    /* renamed from: c */
    private final long f13690c;

    /* renamed from: d */
    private final String f13691d;

    /* renamed from: e */
    private final String f13692e;

    /* renamed from: f */
    private final boolean f13693f;

    /* renamed from: g */
    private final boolean f13694g;

    /* renamed from: h */
    private final boolean f13695h;

    /* renamed from: i */
    private final boolean f13696i;

    /* renamed from: okhttp3.n$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x003b, code lost:
        
            if (r0 != ':') goto L31;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final int m15757a(java.lang.String r6, int r7, int r8, boolean r9) {
            /*
                r5 = this;
            L0:
                if (r7 >= r8) goto L46
                char r0 = r6.charAt(r7)
                r1 = 32
                r2 = 1
                if (r0 >= r1) goto Lf
                r1 = 9
                if (r0 != r1) goto L3d
            Lf:
                r1 = 127(0x7f, float:1.78E-43)
                if (r0 >= r1) goto L3d
                r1 = 48
                r3 = 58
                r4 = 0
                if (r1 > r0) goto L1e
                if (r0 >= r3) goto L1e
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                if (r1 != 0) goto L3d
                r1 = 97
                if (r1 > r0) goto L2b
                r1 = 123(0x7b, float:1.72E-43)
                if (r0 >= r1) goto L2b
                r1 = 1
                goto L2c
            L2b:
                r1 = 0
            L2c:
                if (r1 != 0) goto L3d
                r1 = 65
                if (r1 > r0) goto L38
                r1 = 91
                if (r0 >= r1) goto L38
                r1 = 1
                goto L39
            L38:
                r1 = 0
            L39:
                if (r1 != 0) goto L3d
                if (r0 != r3) goto L3e
            L3d:
                r4 = 1
            L3e:
                r0 = r9 ^ 1
                if (r4 != r0) goto L43
                return r7
            L43:
                int r7 = r7 + 1
                goto L0
            L46:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3106n.a.m15757a(java.lang.String, int, int, boolean):int");
        }

        /* renamed from: b */
        private final boolean m15758b(String str, String str2) {
            if (C2706h.m14200a(str, str2)) {
                return true;
            }
            return C2749s.m14435p(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C3479d.m17158i(str);
        }

        /* renamed from: f */
        private final String m15759f(String str) {
            String m14347g0;
            if (!(!C2749s.m14435p(str, ".", false, 2, null))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            m14347g0 = StringsKt__StringsKt.m14347g0(str, ".");
            String m17124e = C3476a.m17124e(m14347g0);
            if (m17124e != null) {
                return m17124e;
            }
            throw new IllegalArgumentException();
        }

        /* renamed from: g */
        private final long m15760g(String str, int i6, int i7) {
            int m15757a = m15757a(str, i6, i7, false);
            Matcher matcher = C3106n.f13687n.matcher(str);
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            while (m15757a < i7) {
                int m15757a2 = m15757a(str, m15757a + 1, i7, true);
                matcher.region(m15757a, m15757a2);
                if (i9 == -1 && matcher.usePattern(C3106n.f13687n).matches()) {
                    String group = matcher.group(1);
                    C2706h.m14204e(group, "matcher.group(1)");
                    i9 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    C2706h.m14204e(group2, "matcher.group(2)");
                    i12 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    C2706h.m14204e(group3, "matcher.group(3)");
                    i13 = Integer.parseInt(group3);
                } else if (i10 == -1 && matcher.usePattern(C3106n.f13686m).matches()) {
                    String group4 = matcher.group(1);
                    C2706h.m14204e(group4, "matcher.group(1)");
                    i10 = Integer.parseInt(group4);
                } else if (i11 == -1 && matcher.usePattern(C3106n.f13685l).matches()) {
                    String group5 = matcher.group(1);
                    C2706h.m14204e(group5, "matcher.group(1)");
                    Locale US = Locale.US;
                    C2706h.m14204e(US, "US");
                    String lowerCase = group5.toLowerCase(US);
                    C2706h.m14204e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String pattern = C3106n.f13685l.pattern();
                    C2706h.m14204e(pattern, "MONTH_PATTERN.pattern()");
                    i11 = StringsKt__StringsKt.m14333S(pattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i8 == -1 && matcher.usePattern(C3106n.f13684k).matches()) {
                    String group6 = matcher.group(1);
                    C2706h.m14204e(group6, "matcher.group(1)");
                    i8 = Integer.parseInt(group6);
                }
                m15757a = m15757a(str, m15757a2 + 1, i7, false);
            }
            if (70 <= i8 && i8 < 100) {
                i8 += 1900;
            }
            if (i8 >= 0 && i8 < 70) {
                i8 += 2000;
            }
            if (!(i8 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i11 != -1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(1 <= i10 && i10 < 32)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i9 >= 0 && i9 < 24)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i12 >= 0 && i12 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (!(i13 >= 0 && i13 < 60)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C3479d.f14478f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i8);
            gregorianCalendar.set(2, i11 - 1);
            gregorianCalendar.set(5, i10);
            gregorianCalendar.set(11, i9);
            gregorianCalendar.set(12, i12);
            gregorianCalendar.set(13, i13);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        /* renamed from: h */
        private final long m15761h(String str) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong <= 0) {
                    return Long.MIN_VALUE;
                }
                return parseLong;
            } catch (NumberFormatException e6) {
                if (new Regex("-?\\d+").matches(str)) {
                    return C2749s.m14431C(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e6;
            }
        }

        /* renamed from: c */
        public final C3106n m15762c(C3113u url, String setCookie) {
            C2706h.m14205f(url, "url");
            C2706h.m14205f(setCookie, "setCookie");
            return m15763d(System.currentTimeMillis(), url, setCookie);
        }

        /* JADX WARN: Code restructure failed: missing block: B:85:0x0103, code lost:
        
            if (r1 > 253402300799999L) goto L59;
         */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0118  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final okhttp3.C3106n m15763d(long r26, okhttp3.C3113u r28, java.lang.String r29) {
            /*
                Method dump skipped, instructions count: 369
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3106n.a.m15763d(long, okhttp3.u, java.lang.String):okhttp3.n");
        }

        /* renamed from: e */
        public final List<C3106n> m15764e(C3113u url, C3112t headers) {
            C2706h.m14205f(url, "url");
            C2706h.m14205f(headers, "headers");
            List<String> m15809e = headers.m15809e("Set-Cookie");
            int size = m15809e.size();
            ArrayList arrayList = null;
            for (int i6 = 0; i6 < size; i6++) {
                C3106n m15762c = m15762c(url, m15809e.get(i6));
                if (m15762c != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m15762c);
                }
            }
            if (arrayList == null) {
                return C2662m.m14091f();
            }
            List<C3106n> unmodifiableList = Collections.unmodifiableList(arrayList);
            C2706h.m14204e(unmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return unmodifiableList;
        }
    }

    private C3106n(String str, String str2, long j6, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f13688a = str;
        this.f13689b = str2;
        this.f13690c = j6;
        this.f13691d = str3;
        this.f13692e = str4;
        this.f13693f = z5;
        this.f13694g = z6;
        this.f13695h = z7;
        this.f13696i = z8;
    }

    public /* synthetic */ C3106n(String str, String str2, long j6, String str3, String str4, boolean z5, boolean z6, boolean z7, boolean z8, C2704f c2704f) {
        this(str, str2, j6, str3, str4, z5, z6, z7, z8);
    }

    /* renamed from: e */
    public final String m15754e() {
        return this.f13688a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3106n) {
            C3106n c3106n = (C3106n) obj;
            if (C2706h.m14200a(c3106n.f13688a, this.f13688a) && C2706h.m14200a(c3106n.f13689b, this.f13689b) && c3106n.f13690c == this.f13690c && C2706h.m14200a(c3106n.f13691d, this.f13691d) && C2706h.m14200a(c3106n.f13692e, this.f13692e) && c3106n.f13693f == this.f13693f && c3106n.f13694g == this.f13694g && c3106n.f13695h == this.f13695h && c3106n.f13696i == this.f13696i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m15755f(boolean z5) {
        String m7477b;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13688a);
        sb.append('=');
        sb.append(this.f13689b);
        if (this.f13695h) {
            if (this.f13690c == Long.MIN_VALUE) {
                m7477b = "; max-age=0";
            } else {
                sb.append("; expires=");
                m7477b = C1349c.m7477b(new Date(this.f13690c));
            }
            sb.append(m7477b);
        }
        if (!this.f13696i) {
            sb.append("; domain=");
            if (z5) {
                sb.append(".");
            }
            sb.append(this.f13691d);
        }
        sb.append("; path=");
        sb.append(this.f13692e);
        if (this.f13693f) {
            sb.append("; secure");
        }
        if (this.f13694g) {
            sb.append("; httponly");
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "toString()");
        return sb2;
    }

    /* renamed from: g */
    public final String m15756g() {
        return this.f13689b;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.f13688a.hashCode()) * 31) + this.f13689b.hashCode()) * 31) + C3104l.m15748a(this.f13690c)) * 31) + this.f13691d.hashCode()) * 31) + this.f13692e.hashCode()) * 31) + C3105m.m15749a(this.f13693f)) * 31) + C3105m.m15749a(this.f13694g)) * 31) + C3105m.m15749a(this.f13695h)) * 31) + C3105m.m15749a(this.f13696i);
    }

    public String toString() {
        return m15755f(false);
    }
}
