package androidx.core.util;

import java.util.Locale;

/* renamed from: androidx.core.util.h */
/* loaded from: classes.dex */
public final class C0622h {
    /* renamed from: a */
    public static void m3356a(boolean z5, Object obj) {
        if (!z5) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public static int m3357b(int i6, int i7, int i8, String str) {
        if (i6 < i7) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        if (i6 <= i8) {
            return i6;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i7), Integer.valueOf(i8)));
    }

    /* renamed from: c */
    public static int m3358c(int i6) {
        if (i6 >= 0) {
            return i6;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: d */
    public static int m3359d(int i6, String str) {
        if (i6 >= 0) {
            return i6;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: e */
    public static int m3360e(int i6, int i7) {
        if ((i6 & i7) == i6) {
            return i6;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i6) + ", but only 0x" + Integer.toHexString(i7) + " are allowed");
    }

    /* renamed from: f */
    public static <T> T m3361f(T t5) {
        t5.getClass();
        return t5;
    }

    /* renamed from: g */
    public static <T> T m3362g(T t5, Object obj) {
        if (t5 != null) {
            return t5;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: h */
    public static void m3363h(boolean z5, String str) {
        if (!z5) {
            throw new IllegalStateException(str);
        }
    }
}
