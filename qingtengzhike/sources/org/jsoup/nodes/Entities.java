package org.jsoup.nodes;

import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import org.jsoup.helper.C3121a;
import org.jsoup.nodes.Document;
import org.jsoup.parser.C3238a;

/* loaded from: classes.dex */
public class Entities {

    /* renamed from: a */
    private static final char[] f13854a = {',', ';'};

    /* renamed from: b */
    private static final HashMap<String, String> f13855b = new HashMap<>();

    /* renamed from: c */
    private static final Document.OutputSettings f13856c = new Document.OutputSettings();

    enum CoreCharset {
        ascii,
        utf,
        fallback;

        static CoreCharset byName(String str) {
            return str.equals("US-ASCII") ? ascii : str.startsWith("UTF-") ? utf : fallback;
        }
    }

    public enum EscapeMode {
        xhtml(C3130g.f13870a, 4),
        base(C3130g.f13871b, 106),
        extended(C3130g.f13872c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        EscapeMode(String str, int i6) {
            Entities.m16120h(this, str, i6);
        }

        int codepointForName(String str) {
            int binarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (binarySearch >= 0) {
                return this.codeVals[binarySearch];
            }
            return -1;
        }

        String nameForCodepoint(int i6) {
            int binarySearch = Arrays.binarySearch(this.codeKeys, i6);
            if (binarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (binarySearch < strArr.length - 1) {
                int i7 = binarySearch + 1;
                if (this.codeKeys[i7] == i6) {
                    return strArr[i7];
                }
            }
            return strArr[binarySearch];
        }
    }

    /* renamed from: org.jsoup.nodes.Entities$a */
    static /* synthetic */ class C3123a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13859a;

        static {
            int[] iArr = new int[CoreCharset.values().length];
            f13859a = iArr;
            try {
                iArr[CoreCharset.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13859a[CoreCharset.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    private static void m16114b(Appendable appendable, EscapeMode escapeMode, int i6) {
        Appendable append;
        String nameForCodepoint = escapeMode.nameForCodepoint(i6);
        if ("".equals(nameForCodepoint)) {
            append = appendable.append("&#x");
            nameForCodepoint = Integer.toHexString(i6);
        } else {
            append = appendable.append('&');
        }
        append.append(nameForCodepoint).append(';');
    }

    /* renamed from: c */
    private static boolean m16115c(CoreCharset coreCharset, char c6, CharsetEncoder charsetEncoder) {
        int i6 = C3123a.f13859a[coreCharset.ordinal()];
        if (i6 == 1) {
            return c6 < 128;
        }
        if (i6 != 2) {
            return charsetEncoder.canEncode(c6);
        }
        return true;
    }

    /* renamed from: d */
    public static int m16116d(String str, int[] iArr) {
        String str2 = f13855b.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int codepointForName = EscapeMode.extended.codepointForName(str);
        if (codepointForName == -1) {
            return 0;
        }
        iArr[0] = codepointForName;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if (m16115c(r12, r8, r1) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
    
        m16114b(r10, r0, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        if (r1.canEncode(r8) != false) goto L41;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m16117e(java.lang.Appendable r10, java.lang.String r11, org.jsoup.nodes.Document.OutputSettings r12, boolean r13, boolean r14, boolean r15) {
        /*
            org.jsoup.nodes.Entities$EscapeMode r0 = r12.m16029e()
            java.nio.charset.CharsetEncoder r1 = r12.m16028d()
            org.jsoup.nodes.Entities$CoreCharset r12 = r12.f13838h
            int r2 = r11.length()
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
        L12:
            if (r4 >= r2) goto L95
            int r7 = r11.codePointAt(r4)
            if (r14 == 0) goto L33
            boolean r8 = p105o5.C3068b.m15333i(r7)
            r9 = 1
            if (r8 == 0) goto L31
            if (r15 == 0) goto L25
            if (r5 == 0) goto L8e
        L25:
            if (r6 == 0) goto L29
            goto L8e
        L29:
            r6 = 32
            r10.append(r6)
            r6 = 1
            goto L8e
        L31:
            r5 = 1
            r6 = 0
        L33:
            r8 = 65536(0x10000, float:9.1835E-41)
            if (r7 >= r8) goto L7e
            char r8 = (char) r7
            r9 = 34
            if (r8 == r9) goto L75
            r9 = 38
            if (r8 == r9) goto L6f
            r9 = 60
            if (r8 == r9) goto L66
            r9 = 62
            if (r8 == r9) goto L61
            r9 = 160(0xa0, float:2.24E-43)
            if (r8 == r9) goto L57
            boolean r9 = m16115c(r12, r8, r1)
            if (r9 == 0) goto L53
            goto L7a
        L53:
            m16114b(r10, r0, r7)
            goto L8e
        L57:
            org.jsoup.nodes.Entities$EscapeMode r8 = org.jsoup.nodes.Entities.EscapeMode.xhtml
            if (r0 == r8) goto L5e
            java.lang.String r8 = "&nbsp;"
            goto L71
        L5e:
            java.lang.String r8 = "&#xa0;"
            goto L71
        L61:
            if (r13 != 0) goto L7a
            java.lang.String r8 = "&gt;"
            goto L71
        L66:
            if (r13 == 0) goto L6c
            org.jsoup.nodes.Entities$EscapeMode r9 = org.jsoup.nodes.Entities.EscapeMode.xhtml
            if (r0 != r9) goto L7a
        L6c:
            java.lang.String r8 = "&lt;"
            goto L71
        L6f:
            java.lang.String r8 = "&amp;"
        L71:
            r10.append(r8)
            goto L8e
        L75:
            if (r13 == 0) goto L7a
            java.lang.String r8 = "&quot;"
            goto L71
        L7a:
            r10.append(r8)
            goto L8e
        L7e:
            java.lang.String r8 = new java.lang.String
            char[] r9 = java.lang.Character.toChars(r7)
            r8.<init>(r9)
            boolean r9 = r1.canEncode(r8)
            if (r9 == 0) goto L53
            goto L71
        L8e:
            int r7 = java.lang.Character.charCount(r7)
            int r4 = r4 + r7
            goto L12
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.Entities.m16117e(java.lang.Appendable, java.lang.String, org.jsoup.nodes.Document$OutputSettings, boolean, boolean, boolean):void");
    }

    /* renamed from: f */
    public static boolean m16118f(String str) {
        return EscapeMode.base.codepointForName(str) != -1;
    }

    /* renamed from: g */
    public static boolean m16119g(String str) {
        return EscapeMode.extended.codepointForName(str) != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m16120h(EscapeMode escapeMode, String str, int i6) {
        int i7;
        escapeMode.nameKeys = new String[i6];
        escapeMode.codeVals = new int[i6];
        escapeMode.codeKeys = new int[i6];
        escapeMode.nameVals = new String[i6];
        C3238a c3238a = new C3238a(str);
        int i8 = 0;
        while (!c3238a.m16307t()) {
            String m16300m = c3238a.m16300m('=');
            c3238a.m16290a();
            int parseInt = Integer.parseInt(c3238a.m16302o(f13854a), 36);
            char m16306s = c3238a.m16306s();
            c3238a.m16290a();
            if (m16306s == ',') {
                i7 = Integer.parseInt(c3238a.m16300m(';'), 36);
                c3238a.m16290a();
            } else {
                i7 = -1;
            }
            int parseInt2 = Integer.parseInt(c3238a.m16300m('&'), 36);
            c3238a.m16290a();
            escapeMode.nameKeys[i8] = m16300m;
            escapeMode.codeVals[i8] = parseInt;
            escapeMode.codeKeys[parseInt2] = parseInt;
            escapeMode.nameVals[parseInt2] = m16300m;
            if (i7 != -1) {
                f13855b.put(m16300m, new String(new int[]{parseInt, i7}, 0, 2));
            }
            i8++;
        }
        C3121a.m16004d(i8 == i6, "Unexpected count of entities loaded");
    }
}
