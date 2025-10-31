package org.jsoup.parser;

import org.jsoup.helper.C3121a;
import p105o5.C3068b;

/* renamed from: org.jsoup.parser.g */
/* loaded from: classes.dex */
public class C3244g {

    /* renamed from: a */
    private String f13998a;

    /* renamed from: b */
    private int f13999b = 0;

    public C3244g(String str) {
        C3121a.m16009i(str);
        this.f13998a = str;
    }

    /* renamed from: r */
    private int m16413r() {
        return this.f13998a.length() - this.f13999b;
    }

    /* renamed from: s */
    public static String m16414s(String str) {
        StringBuilder m15326b = C3068b.m15326b();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i6 = 0;
        char c6 = 0;
        while (i6 < length) {
            char c7 = charArray[i6];
            if (c7 != '\\' || (c6 != 0 && c6 == '\\')) {
                m15326b.append(c7);
            }
            i6++;
            c6 = c7;
        }
        return C3068b.m15337m(m15326b);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[EDGE_INSN: B:14:0x0048->B:15:0x0048 BREAK  A[LOOP:0: B:2:0x0007->B:22:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[LOOP:0: B:2:0x0007->B:22:?, LOOP_END, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m16415a(char r10, char r11) {
        /*
            r9 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = -1
        L7:
            boolean r7 = r9.m16424j()
            if (r7 == 0) goto Le
            goto L48
        Le:
            char r7 = r9.m16417c()
            if (r1 == 0) goto L18
            r8 = 92
            if (r1 == r8) goto L3f
        L18:
            r8 = 39
            if (r7 != r8) goto L23
            if (r7 == r10) goto L23
            if (r2 != 0) goto L23
            r3 = r3 ^ 1
            goto L2d
        L23:
            r8 = 34
            if (r7 != r8) goto L2d
            if (r7 == r10) goto L2d
            if (r3 != 0) goto L2d
            r2 = r2 ^ 1
        L2d:
            if (r3 != 0) goto L46
            if (r2 == 0) goto L32
            goto L46
        L32:
            if (r7 != r10) goto L3b
            int r4 = r4 + 1
            if (r5 != r0) goto L3f
            int r5 = r9.f13999b
            goto L3f
        L3b:
            if (r7 != r11) goto L3f
            int r4 = r4 + (-1)
        L3f:
            if (r4 <= 0) goto L45
            if (r1 == 0) goto L45
            int r6 = r9.f13999b
        L45:
            r1 = r7
        L46:
            if (r4 > 0) goto L7
        L48:
            if (r6 < 0) goto L51
            java.lang.String r10 = r9.f13998a
            java.lang.String r10 = r10.substring(r5, r6)
            goto L53
        L51:
            java.lang.String r10 = ""
        L53:
            if (r4 <= 0) goto L6e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r11.append(r0)
            r11.append(r10)
            java.lang.String r0 = "'"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            org.jsoup.helper.C3121a.m16001a(r11)
        L6e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.C3244g.m16415a(char, char):java.lang.String");
    }

    /* renamed from: b */
    public String m16416b(String str) {
        String m16421g = m16421g(str);
        m16425k(str);
        return m16421g;
    }

    /* renamed from: c */
    public char m16417c() {
        String str = this.f13998a;
        int i6 = this.f13999b;
        this.f13999b = i6 + 1;
        return str.charAt(i6);
    }

    /* renamed from: d */
    public void m16418d(String str) {
        if (!m16426l(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > m16413r()) {
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        this.f13999b += length;
    }

    /* renamed from: e */
    public String m16419e() {
        int i6 = this.f13999b;
        while (!m16424j() && (m16430p() || m16427m('-', '_'))) {
            this.f13999b++;
        }
        return this.f13998a.substring(i6, this.f13999b);
    }

    /* renamed from: f */
    public String m16420f() {
        int i6 = this.f13999b;
        while (!m16424j() && (m16430p() || m16428n("*|", "|", "_", "-"))) {
            this.f13999b++;
        }
        return this.f13998a.substring(i6, this.f13999b);
    }

    /* renamed from: g */
    public String m16421g(String str) {
        int indexOf = this.f13998a.indexOf(str, this.f13999b);
        if (indexOf == -1) {
            return m16431q();
        }
        String substring = this.f13998a.substring(this.f13999b, indexOf);
        this.f13999b += substring.length();
        return substring;
    }

    /* renamed from: h */
    public String m16422h(String... strArr) {
        int i6 = this.f13999b;
        while (!m16424j() && !m16428n(strArr)) {
            this.f13999b++;
        }
        return this.f13998a.substring(i6, this.f13999b);
    }

    /* renamed from: i */
    public boolean m16423i() {
        boolean z5 = false;
        while (m16429o()) {
            this.f13999b++;
            z5 = true;
        }
        return z5;
    }

    /* renamed from: j */
    public boolean m16424j() {
        return m16413r() == 0;
    }

    /* renamed from: k */
    public boolean m16425k(String str) {
        if (!m16426l(str)) {
            return false;
        }
        this.f13999b += str.length();
        return true;
    }

    /* renamed from: l */
    public boolean m16426l(String str) {
        return this.f13998a.regionMatches(true, this.f13999b, str, 0, str.length());
    }

    /* renamed from: m */
    public boolean m16427m(char... cArr) {
        if (m16424j()) {
            return false;
        }
        for (char c6 : cArr) {
            if (this.f13998a.charAt(this.f13999b) == c6) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public boolean m16428n(String... strArr) {
        for (String str : strArr) {
            if (m16426l(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean m16429o() {
        return !m16424j() && C3068b.m15333i(this.f13998a.charAt(this.f13999b));
    }

    /* renamed from: p */
    public boolean m16430p() {
        return !m16424j() && Character.isLetterOrDigit(this.f13998a.charAt(this.f13999b));
    }

    /* renamed from: q */
    public String m16431q() {
        String str = this.f13998a;
        String substring = str.substring(this.f13999b, str.length());
        this.f13999b = this.f13998a.length();
        return substring;
    }

    public String toString() {
        return this.f13998a.substring(this.f13999b);
    }
}
