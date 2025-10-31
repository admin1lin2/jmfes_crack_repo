package androidx.core.util;

import java.util.Objects;

/* renamed from: androidx.core.util.c */
/* loaded from: classes.dex */
public class C0617c {

    /* renamed from: androidx.core.util.c$a */
    static class a {
        /* renamed from: a */
        static boolean m3352a(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }

        /* renamed from: b */
        static int m3353b(Object... objArr) {
            return Objects.hash(objArr);
        }
    }

    /* renamed from: a */
    public static boolean m3349a(Object obj, Object obj2) {
        return a.m3352a(obj, obj2);
    }

    /* renamed from: b */
    public static int m3350b(Object... objArr) {
        return a.m3353b(objArr);
    }

    /* renamed from: c */
    public static <T> T m3351c(T t5, String str) {
        if (t5 != null) {
            return t5;
        }
        throw new NullPointerException(str);
    }
}
