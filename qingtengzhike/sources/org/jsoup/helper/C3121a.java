package org.jsoup.helper;

/* renamed from: org.jsoup.helper.a */
/* loaded from: classes.dex */
public final class C3121a {
    /* renamed from: a */
    public static void m16001a(String str) {
        throw new IllegalArgumentException(str);
    }

    /* renamed from: b */
    public static void m16002b(boolean z5) {
        if (z5) {
            throw new IllegalArgumentException("Must be false");
        }
    }

    /* renamed from: c */
    public static void m16003c(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException("Must be true");
        }
    }

    /* renamed from: d */
    public static void m16004d(boolean z5, String str) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: e */
    public static void m16005e(Object[] objArr) {
        m16006f(objArr, "Array must not contain any null objects");
    }

    /* renamed from: f */
    public static void m16006f(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException(str);
            }
        }
    }

    /* renamed from: g */
    public static void m16007g(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("String must not be empty");
        }
    }

    /* renamed from: h */
    public static void m16008h(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: i */
    public static void m16009i(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Object must not be null");
        }
    }

    /* renamed from: j */
    public static void m16010j(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
