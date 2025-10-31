package kotlin.text;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC2643a;
import kotlin.collections.AbstractC2672w;
import kotlin.jvm.internal.C2706h;
import p124r4.C3305c;
import p124r4.C3308f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlin.text.s */
/* loaded from: classes.dex */
public class C2749s extends C2748r {
    /* renamed from: A */
    public static boolean m14429A(String str, String prefix, boolean z5) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(prefix, "prefix");
        return !z5 ? str.startsWith(prefix) : m14438s(str, 0, prefix, 0, prefix.length(), z5);
    }

    /* renamed from: B */
    public static /* synthetic */ boolean m14430B(String str, String str2, int i6, boolean z5, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        return m14445z(str, str2, i6, z5);
    }

    /* renamed from: C */
    public static /* synthetic */ boolean m14431C(String str, String str2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14429A(str, str2, z5);
    }

    /* renamed from: m */
    public static String m14432m(char[] cArr) {
        C2706h.m14205f(cArr, "<this>");
        return new String(cArr);
    }

    /* renamed from: n */
    public static String m14433n(char[] cArr, int i6, int i7) {
        C2706h.m14205f(cArr, "<this>");
        AbstractC2643a.Companion.m13973a(i6, i7, cArr.length);
        return new String(cArr, i6, i7 - i6);
    }

    /* renamed from: o */
    public static final boolean m14434o(String str, String suffix, boolean z5) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(suffix, "suffix");
        return !z5 ? str.endsWith(suffix) : m14438s(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* renamed from: p */
    public static /* synthetic */ boolean m14435p(String str, String str2, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return m14434o(str, str2, z5);
    }

    /* renamed from: q */
    public static boolean m14436q(String str, String str2, boolean z5) {
        return str == null ? str2 == null : !z5 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: r */
    public static boolean m14437r(CharSequence charSequence) {
        boolean z5;
        C2706h.m14205f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable m14326L = StringsKt__StringsKt.m14326L(charSequence);
        if (!(m14326L instanceof Collection) || !((Collection) m14326L).isEmpty()) {
            Iterator it = m14326L.iterator();
            while (it.hasNext()) {
                if (!C2732b.m14370c(charSequence.charAt(((AbstractC2672w) it).nextInt()))) {
                    z5 = false;
                    break;
                }
            }
        }
        z5 = true;
        return z5;
    }

    /* renamed from: s */
    public static final boolean m14438s(String str, int i6, String other, int i7, int i8, boolean z5) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(other, "other");
        return !z5 ? str.regionMatches(i6, other, i7, i8) : str.regionMatches(z5, i6, other, i7, i8);
    }

    /* renamed from: u */
    public static String m14440u(CharSequence charSequence, int i6) {
        C2706h.m14205f(charSequence, "<this>");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i6 + '.').toString());
        }
        if (i6 == 0) {
            return "";
        }
        if (i6 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                cArr[i7] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i6);
        AbstractC2672w it = new C3305c(1, i6).iterator();
        while (it.hasNext()) {
            it.nextInt();
            sb.append(charSequence);
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "{\n                    va…tring()\n                }");
        return sb2;
    }

    /* renamed from: v */
    public static final String m14441v(String str, char c6, char c7, boolean z5) {
        String sb;
        String str2;
        C2706h.m14205f(str, "<this>");
        if (z5) {
            StringBuilder sb2 = new StringBuilder(str.length());
            for (int i6 = 0; i6 < str.length(); i6++) {
                char charAt = str.charAt(i6);
                if (C2733c.m14371d(charAt, c6, z5)) {
                    charAt = c7;
                }
                sb2.append(charAt);
            }
            sb = sb2.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        } else {
            sb = str.replace(c6, c7);
            str2 = "this as java.lang.String…replace(oldChar, newChar)";
        }
        C2706h.m14204e(sb, str2);
        return sb;
    }

    /* renamed from: w */
    public static final String m14442w(String str, String oldValue, String newValue, boolean z5) {
        int m16643b;
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(oldValue, "oldValue");
        C2706h.m14205f(newValue, "newValue");
        int i6 = 0;
        int m14329O = StringsKt__StringsKt.m14329O(str, oldValue, 0, z5);
        if (m14329O < 0) {
            return str;
        }
        int length = oldValue.length();
        m16643b = C3308f.m16643b(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i6, m14329O);
            sb.append(newValue);
            i6 = m14329O + length;
            if (m14329O >= str.length()) {
                break;
            }
            m14329O = StringsKt__StringsKt.m14329O(str, oldValue, m14329O + m16643b, z5);
        } while (m14329O > 0);
        sb.append((CharSequence) str, i6, str.length());
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "stringBuilder.append(this, i, length).toString()");
        return sb2;
    }

    /* renamed from: x */
    public static /* synthetic */ String m14443x(String str, char c6, char c7, boolean z5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        return m14441v(str, c6, c7, z5);
    }

    /* renamed from: y */
    public static /* synthetic */ String m14444y(String str, String str2, String str3, boolean z5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        return m14442w(str, str2, str3, z5);
    }

    /* renamed from: z */
    public static boolean m14445z(String str, String prefix, int i6, boolean z5) {
        C2706h.m14205f(str, "<this>");
        C2706h.m14205f(prefix, "prefix");
        return !z5 ? str.startsWith(prefix, i6) : m14438s(str, i6, prefix, 0, prefix.length(), z5);
    }
}
