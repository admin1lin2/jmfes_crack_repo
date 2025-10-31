package p105o5;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import org.jsoup.helper.C3121a;

/* renamed from: o5.b */
/* loaded from: classes.dex */
public final class C3068b {

    /* renamed from: a */
    static final String[] f13231a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* renamed from: b */
    private static final Stack<StringBuilder> f13232b = new Stack<>();

    /* renamed from: a */
    public static void m15325a(StringBuilder sb, String str, boolean z5) {
        int length = str.length();
        int i6 = 0;
        boolean z6 = false;
        boolean z7 = false;
        while (i6 < length) {
            int codePointAt = str.codePointAt(i6);
            if (m15329e(codePointAt)) {
                if ((!z5 || z6) && !z7) {
                    sb.append(' ');
                    z7 = true;
                }
            } else if (!m15331g(codePointAt)) {
                sb.appendCodePoint(codePointAt);
                z6 = true;
                z7 = false;
            }
            i6 += Character.charCount(codePointAt);
        }
    }

    /* renamed from: b */
    public static StringBuilder m15326b() {
        StringBuilder sb;
        Stack<StringBuilder> stack = f13232b;
        synchronized (stack) {
            sb = stack.empty() ? new StringBuilder(8192) : stack.pop();
        }
        return sb;
    }

    /* renamed from: c */
    public static boolean m15327c(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m15328d(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    /* renamed from: e */
    public static boolean m15329e(int i6) {
        return i6 == 32 || i6 == 9 || i6 == 10 || i6 == 12 || i6 == 13 || i6 == 160;
    }

    /* renamed from: f */
    public static boolean m15330f(String str) {
        if (str != null && str.length() != 0) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                if (!m15333i(str.codePointAt(i6))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m15331g(int i6) {
        return i6 == 8203 || i6 == 173;
    }

    /* renamed from: h */
    public static boolean m15332h(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            if (!Character.isDigit(str.codePointAt(i6))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m15333i(int i6) {
        return i6 == 32 || i6 == 9 || i6 == 10 || i6 == 12 || i6 == 13;
    }

    /* renamed from: j */
    public static String m15334j(Collection collection, String str) {
        return m15335k(collection.iterator(), str);
    }

    /* renamed from: k */
    public static String m15335k(Iterator it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String obj = it.next().toString();
        if (!it.hasNext()) {
            return obj;
        }
        StringBuilder m15326b = m15326b();
        m15326b.append(obj);
        while (it.hasNext()) {
            m15326b.append(str);
            m15326b.append(it.next());
        }
        return m15337m(m15326b);
    }

    /* renamed from: l */
    public static String m15336l(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("width must be > 0");
        }
        String[] strArr = f13231a;
        if (i6 < strArr.length) {
            return strArr[i6];
        }
        char[] cArr = new char[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            cArr[i7] = ' ';
        }
        return String.valueOf(cArr);
    }

    /* renamed from: m */
    public static String m15337m(StringBuilder sb) {
        C3121a.m16009i(sb);
        String sb2 = sb.toString();
        if (sb.length() > 8192) {
            sb = new StringBuilder(8192);
        } else {
            sb.delete(0, sb.length());
        }
        Stack<StringBuilder> stack = f13232b;
        synchronized (stack) {
            stack.push(sb);
            while (true) {
                Stack<StringBuilder> stack2 = f13232b;
                if (stack2.size() > 8) {
                    stack2.pop();
                }
            }
        }
        return sb2;
    }

    /* renamed from: n */
    public static String m15338n(String str, String str2) {
        try {
            try {
                return m15339o(new URL(str), str2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(str2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return "";
        }
    }

    /* renamed from: o */
    public static URL m15339o(URL url, String str) {
        if (str.startsWith("?")) {
            str = url.getPath() + str;
        }
        if (str.indexOf(46) == 0 && url.getFile().indexOf(47) != 0) {
            url = new URL(url.getProtocol(), url.getHost(), url.getPort(), "/" + url.getFile());
        }
        return new URL(url, str);
    }
}
