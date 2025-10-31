package p158x2;

/* renamed from: x2.a */
/* loaded from: classes.dex */
public final class C3472a {
    /* renamed from: a */
    public static float m17076a(float f6, float f7, float f8, float f9) {
        return (float) Math.hypot(f8 - f6, f9 - f7);
    }

    /* renamed from: b */
    public static float m17077b(float f6, float f7, float f8, float f9, float f10, float f11) {
        return m17080e(m17076a(f6, f7, f8, f9), m17076a(f6, f7, f10, f9), m17076a(f6, f7, f10, f11), m17076a(f6, f7, f8, f11));
    }

    /* renamed from: c */
    public static boolean m17078c(float f6, float f7, float f8) {
        return f6 + f8 >= f7;
    }

    /* renamed from: d */
    public static float m17079d(float f6, float f7, float f8) {
        return ((1.0f - f8) * f6) + (f8 * f7);
    }

    /* renamed from: e */
    private static float m17080e(float f6, float f7, float f8, float f9) {
        return (f6 <= f7 || f6 <= f8 || f6 <= f9) ? (f7 <= f8 || f7 <= f9) ? f8 > f9 ? f8 : f9 : f7 : f6;
    }
}
