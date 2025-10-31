package androidx.core.content.res;

/* renamed from: androidx.core.content.res.o */
/* loaded from: classes.dex */
final class C0524o {

    /* renamed from: k */
    static final C0524o f3161k = m3038k(C0511b.f3127c, (float) ((C0511b.m2947h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a */
    private final float f3162a;

    /* renamed from: b */
    private final float f3163b;

    /* renamed from: c */
    private final float f3164c;

    /* renamed from: d */
    private final float f3165d;

    /* renamed from: e */
    private final float f3166e;

    /* renamed from: f */
    private final float f3167f;

    /* renamed from: g */
    private final float[] f3168g;

    /* renamed from: h */
    private final float f3169h;

    /* renamed from: i */
    private final float f3170i;

    /* renamed from: j */
    private final float f3171j;

    private C0524o(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f3167f = f6;
        this.f3162a = f7;
        this.f3163b = f8;
        this.f3164c = f9;
        this.f3165d = f10;
        this.f3166e = f11;
        this.f3168g = fArr;
        this.f3169h = f12;
        this.f3170i = f13;
        this.f3171j = f14;
    }

    /* renamed from: k */
    static C0524o m3038k(float[] fArr, float f6, float f7, float f8, boolean z5) {
        float[][] fArr2 = C0511b.f3125a;
        float f9 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f9;
        float f11 = fArr[1];
        float f12 = f10 + (fArr3[1] * f11);
        float f13 = fArr[2];
        float f14 = f12 + (fArr3[2] * f13);
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[0] * f9) + (fArr4[1] * f11) + (fArr4[2] * f13);
        float[] fArr5 = fArr2[2];
        float f16 = (f9 * fArr5[0]) + (f11 * fArr5[1]) + (f13 * fArr5[2]);
        float f17 = (f8 / 10.0f) + 0.8f;
        float m2943d = ((double) f17) >= 0.9d ? C0511b.m2943d(0.59f, 0.69f, (f17 - 0.9f) * 10.0f) : C0511b.m2943d(0.525f, 0.59f, (f17 - 0.8f) * 10.0f);
        float exp = z5 ? 1.0f : (1.0f - (((float) Math.exp(((-f6) - 42.0f) / 92.0f)) * 0.2777778f)) * f17;
        double d6 = exp;
        if (d6 > 1.0d) {
            exp = 1.0f;
        } else if (d6 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * exp) + 1.0f) - exp, (((100.0f / f15) * exp) + 1.0f) - exp, (((100.0f / f16) * exp) + 1.0f) - exp};
        float f18 = 1.0f / ((5.0f * f6) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float cbrt = (f19 * f6) + (0.1f * f20 * f20 * ((float) Math.cbrt(f6 * 5.0d)));
        float m2947h = C0511b.m2947h(f7) / fArr[1];
        double d7 = m2947h;
        float sqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float pow2 = (float) Math.pow(((fArr6[2] * cbrt) * f16) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f14) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f15) / 100.0d, 0.42d), pow2};
        float f21 = fArr7[0];
        float f22 = fArr7[1];
        return new C0524o(m2947h, ((((f21 * 400.0f) / (f21 + 27.13f)) * 2.0f) + ((f22 * 400.0f) / (f22 + 27.13f)) + (((400.0f * pow2) / (pow2 + 27.13f)) * 0.05f)) * pow, pow, pow, m2943d, f17, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    /* renamed from: a */
    float m3039a() {
        return this.f3162a;
    }

    /* renamed from: b */
    float m3040b() {
        return this.f3165d;
    }

    /* renamed from: c */
    float m3041c() {
        return this.f3169h;
    }

    /* renamed from: d */
    float m3042d() {
        return this.f3170i;
    }

    /* renamed from: e */
    float m3043e() {
        return this.f3167f;
    }

    /* renamed from: f */
    float m3044f() {
        return this.f3163b;
    }

    /* renamed from: g */
    float m3045g() {
        return this.f3166e;
    }

    /* renamed from: h */
    float m3046h() {
        return this.f3164c;
    }

    /* renamed from: i */
    float[] m3047i() {
        return this.f3168g;
    }

    /* renamed from: j */
    float m3048j() {
        return this.f3171j;
    }
}
