package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.UninitializedPropertyAccessException;

/* renamed from: kotlin.jvm.internal.h */
/* loaded from: classes.dex */
public class C2706h {
    private C2706h() {
    }

    /* renamed from: a */
    public static boolean m14200a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b */
    public static void m14201b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m14209j(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: c */
    public static void m14202c(Object obj) {
        if (obj == null) {
            m14212m();
        }
    }

    /* renamed from: d */
    public static void m14203d(Object obj, String str) {
        if (obj == null) {
            m14213n(str);
        }
    }

    /* renamed from: e */
    public static void m14204e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m14209j(new NullPointerException(str + " must not be null")));
    }

    /* renamed from: f */
    public static void m14205f(Object obj, String str) {
        if (obj == null) {
            m14215p(str);
        }
    }

    /* renamed from: g */
    public static void m14206g(Object obj, String str) {
        if (obj == null) {
            m14214o(str);
        }
    }

    /* renamed from: h */
    public static int m14207h(int i6, int i7) {
        if (i6 < i7) {
            return -1;
        }
        return i6 == i7 ? 0 : 1;
    }

    /* renamed from: i */
    private static String m14208i(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = C2706h.class.getName();
        int i6 = 0;
        while (!stackTrace[i6].getClassName().equals(name)) {
            i6++;
        }
        while (stackTrace[i6].getClassName().equals(name)) {
            i6++;
        }
        StackTraceElement stackTraceElement = stackTrace[i6];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* renamed from: j */
    private static <T extends Throwable> T m14209j(T t5) {
        return (T) m14210k(t5, C2706h.class.getName());
    }

    /* renamed from: k */
    static <T extends Throwable> T m14210k(T t5, String str) {
        StackTraceElement[] stackTrace = t5.getStackTrace();
        int length = stackTrace.length;
        int i6 = -1;
        for (int i7 = 0; i7 < length; i7++) {
            if (str.equals(stackTrace[i7].getClassName())) {
                i6 = i7;
            }
        }
        t5.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i6 + 1, length));
        return t5;
    }

    /* renamed from: l */
    public static String m14211l(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: m */
    public static void m14212m() {
        throw ((NullPointerException) m14209j(new NullPointerException()));
    }

    /* renamed from: n */
    public static void m14213n(String str) {
        throw ((NullPointerException) m14209j(new NullPointerException(str)));
    }

    /* renamed from: o */
    private static void m14214o(String str) {
        throw ((IllegalArgumentException) m14209j(new IllegalArgumentException(m14208i(str))));
    }

    /* renamed from: p */
    private static void m14215p(String str) {
        throw ((NullPointerException) m14209j(new NullPointerException(m14208i(str))));
    }

    /* renamed from: q */
    public static void m14216q(String str) {
        throw ((UninitializedPropertyAccessException) m14209j(new UninitializedPropertyAccessException(str)));
    }

    /* renamed from: r */
    public static void m14217r(String str) {
        m14216q("lateinit property " + str + " has not been initialized");
    }
}
