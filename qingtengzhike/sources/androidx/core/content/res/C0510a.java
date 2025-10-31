package androidx.core.content.res;

import androidx.core.graphics.C0525a;

/* renamed from: androidx.core.content.res.a */
/* loaded from: classes.dex */
class C0510a {

    /* renamed from: a */
    private final float f3116a;

    /* renamed from: b */
    private final float f3117b;

    /* renamed from: c */
    private final float f3118c;

    /* renamed from: d */
    private final float f3119d;

    /* renamed from: e */
    private final float f3120e;

    /* renamed from: f */
    private final float f3121f;

    /* renamed from: g */
    private final float f3122g;

    /* renamed from: h */
    private final float f3123h;

    /* renamed from: i */
    private final float f3124i;

    C0510a(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f3116a = f6;
        this.f3117b = f7;
        this.f3118c = f8;
        this.f3119d = f9;
        this.f3120e = f10;
        this.f3121f = f11;
        this.f3122g = f12;
        this.f3123h = f13;
        this.f3124i = f14;
    }

    /* renamed from: b */
    private static C0510a m2924b(float f6, float f7, float f8) {
        float f9 = 100.0f;
        float f10 = 1000.0f;
        C0510a c0510a = null;
        float f11 = 1000.0f;
        float f12 = 0.0f;
        while (Math.abs(f12 - f9) > 0.01f) {
            float f13 = ((f9 - f12) / 2.0f) + f12;
            int m2939p = m2927e(f13, f7, f6).m2939p();
            float m2941b = C0511b.m2941b(m2939p);
            float abs = Math.abs(f8 - m2941b);
            if (abs < 0.2f) {
                C0510a m2925c = m2925c(m2939p);
                float m2931a = m2925c.m2931a(m2927e(m2925c.m2936k(), m2925c.m2934i(), f6));
                if (m2931a <= 1.0f) {
                    c0510a = m2925c;
                    f10 = abs;
                    f11 = m2931a;
                }
            }
            if (f10 == 0.0f && f11 == 0.0f) {
                break;
            }
            if (m2941b < f8) {
                f12 = f13;
            } else {
                f9 = f13;
            }
        }
        return c0510a;
    }

    /* renamed from: c */
    static C0510a m2925c(int i6) {
        return m2926d(i6, C0524o.f3161k);
    }

    /* renamed from: d */
    static C0510a m2926d(int i6, C0524o c0524o) {
        float[] m2945f = C0511b.m2945f(i6);
        float[][] fArr = C0511b.f3125a;
        float f6 = m2945f[0];
        float[] fArr2 = fArr[0];
        float f7 = fArr2[0] * f6;
        float f8 = m2945f[1];
        float f9 = f7 + (fArr2[1] * f8);
        float f10 = m2945f[2];
        float f11 = f9 + (fArr2[2] * f10);
        float[] fArr3 = fArr[1];
        float f12 = (fArr3[0] * f6) + (fArr3[1] * f8) + (fArr3[2] * f10);
        float[] fArr4 = fArr[2];
        float f13 = (f6 * fArr4[0]) + (f8 * fArr4[1]) + (f10 * fArr4[2]);
        float f14 = c0524o.m3047i()[0] * f11;
        float f15 = c0524o.m3047i()[1] * f12;
        float f16 = c0524o.m3047i()[2] * f13;
        float pow = (float) Math.pow((c0524o.m3041c() * Math.abs(f14)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((c0524o.m3041c() * Math.abs(f15)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((c0524o.m3041c() * Math.abs(f16)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f14) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f15) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f16) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d6 = signum3;
        float f17 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d6)) / 11.0f;
        float f18 = ((float) ((signum + signum2) - (d6 * 2.0d))) / 9.0f;
        float f19 = signum2 * 20.0f;
        float f20 = (((signum * 20.0f) + f19) + (21.0f * signum3)) / 20.0f;
        float f21 = (((signum * 40.0f) + f19) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f22 = atan2;
        float f23 = (3.1415927f * f22) / 180.0f;
        float pow4 = ((float) Math.pow((f21 * c0524o.m3044f()) / c0524o.m3039a(), c0524o.m3040b() * c0524o.m3048j())) * 100.0f;
        float m3042d = c0524o.m3042d() * (4.0f / c0524o.m3040b()) * ((float) Math.sqrt(pow4 / 100.0f)) * (c0524o.m3039a() + 4.0f);
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0524o.m3043e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f22) < 20.14d ? 360.0f + f22 : f22) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0524o.m3045g()) * c0524o.m3046h()) * ((float) Math.sqrt((f17 * f17) + (f18 * f18)))) / (f20 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float m3042d2 = pow5 * c0524o.m3042d();
        float sqrt = ((float) Math.sqrt((r3 * c0524o.m3040b()) / (c0524o.m3039a() + 4.0f))) * 50.0f;
        float f24 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((0.0228f * m3042d2) + 1.0f)) * 43.85965f;
        double d7 = f23;
        return new C0510a(f22, pow5, pow4, m3042d, m3042d2, sqrt, f24, log * ((float) Math.cos(d7)), log * ((float) Math.sin(d7)));
    }

    /* renamed from: e */
    private static C0510a m2927e(float f6, float f7, float f8) {
        return m2928f(f6, f7, f8, C0524o.f3161k);
    }

    /* renamed from: f */
    private static C0510a m2928f(float f6, float f7, float f8, C0524o c0524o) {
        float m3040b = (4.0f / c0524o.m3040b()) * ((float) Math.sqrt(f6 / 100.0d)) * (c0524o.m3039a() + 4.0f) * c0524o.m3042d();
        float m3042d = f7 * c0524o.m3042d();
        float sqrt = ((float) Math.sqrt(((f7 / ((float) Math.sqrt(r4))) * c0524o.m3040b()) / (c0524o.m3039a() + 4.0f))) * 50.0f;
        float f9 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float log = ((float) Math.log((m3042d * 0.0228d) + 1.0d)) * 43.85965f;
        double d6 = (3.1415927f * f8) / 180.0f;
        return new C0510a(f8, f7, f6, m3040b, m3042d, sqrt, f9, log * ((float) Math.cos(d6)), log * ((float) Math.sin(d6)));
    }

    /* renamed from: m */
    static int m2929m(float f6, float f7, float f8) {
        return m2930n(f6, f7, f8, C0524o.f3161k);
    }

    /* renamed from: n */
    static int m2930n(float f6, float f7, float f8, C0524o c0524o) {
        if (f7 < 1.0d || Math.round(f8) <= 0.0d || Math.round(f8) >= 100.0d) {
            return C0511b.m2940a(f8);
        }
        float min = f6 < 0.0f ? 0.0f : Math.min(360.0f, f6);
        float f9 = f7;
        C0510a c0510a = null;
        float f10 = 0.0f;
        boolean z5 = true;
        while (Math.abs(f10 - f7) >= 0.4f) {
            C0510a m2924b = m2924b(min, f9, f8);
            if (!z5) {
                if (m2924b == null) {
                    f7 = f9;
                } else {
                    f10 = f9;
                    c0510a = m2924b;
                }
                f9 = ((f7 - f10) / 2.0f) + f10;
            } else {
                if (m2924b != null) {
                    return m2924b.m2938o(c0524o);
                }
                f9 = ((f7 - f10) / 2.0f) + f10;
                z5 = false;
            }
        }
        return c0510a == null ? C0511b.m2940a(f8) : c0510a.m2938o(c0524o);
    }

    /* renamed from: a */
    float m2931a(C0510a c0510a) {
        float m2937l = m2937l() - c0510a.m2937l();
        float m2932g = m2932g() - c0510a.m2932g();
        float m2933h = m2933h() - c0510a.m2933h();
        return (float) (Math.pow(Math.sqrt((m2937l * m2937l) + (m2932g * m2932g) + (m2933h * m2933h)), 0.63d) * 1.41d);
    }

    /* renamed from: g */
    float m2932g() {
        return this.f3123h;
    }

    /* renamed from: h */
    float m2933h() {
        return this.f3124i;
    }

    /* renamed from: i */
    float m2934i() {
        return this.f3117b;
    }

    /* renamed from: j */
    float m2935j() {
        return this.f3116a;
    }

    /* renamed from: k */
    float m2936k() {
        return this.f3118c;
    }

    /* renamed from: l */
    float m2937l() {
        return this.f3122g;
    }

    /* renamed from: o */
    int m2938o(C0524o c0524o) {
        float pow = (float) Math.pow(((((double) m2934i()) == 0.0d || ((double) m2936k()) == 0.0d) ? 0.0f : m2934i() / ((float) Math.sqrt(m2936k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, c0524o.m3043e()), 0.73d), 1.1111111111111112d);
        double m2935j = (m2935j() * 3.1415927f) / 180.0f;
        float cos = ((float) (Math.cos(2.0d + m2935j) + 3.8d)) * 0.25f;
        float m3039a = c0524o.m3039a() * ((float) Math.pow(m2936k() / 100.0d, (1.0d / c0524o.m3040b()) / c0524o.m3048j()));
        float m3045g = cos * 3846.1538f * c0524o.m3045g() * c0524o.m3046h();
        float m3044f = m3039a / c0524o.m3044f();
        float sin = (float) Math.sin(m2935j);
        float cos2 = (float) Math.cos(m2935j);
        float f6 = (((0.305f + m3044f) * 23.0f) * pow) / (((m3045g * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f7 = cos2 * f6;
        float f8 = f6 * sin;
        float f9 = m3044f * 460.0f;
        float f10 = (((451.0f * f7) + f9) + (288.0f * f8)) / 1403.0f;
        float f11 = ((f9 - (891.0f * f7)) - (261.0f * f8)) / 1403.0f;
        float signum = Math.signum(f10) * (100.0f / c0524o.m3041c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f10) * 27.13d) / (400.0d - Math.abs(f10))), 2.380952380952381d));
        float signum2 = Math.signum(f11) * (100.0f / c0524o.m3041c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f11) * 27.13d) / (400.0d - Math.abs(f11))), 2.380952380952381d));
        float signum3 = Math.signum(((f9 - (f7 * 220.0f)) - (f8 * 6300.0f)) / 1403.0f) * (100.0f / c0524o.m3041c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f12 = signum / c0524o.m3047i()[0];
        float f13 = signum2 / c0524o.m3047i()[1];
        float f14 = signum3 / c0524o.m3047i()[2];
        float[][] fArr = C0511b.f3126b;
        float[] fArr2 = fArr[0];
        float f15 = (fArr2[0] * f12) + (fArr2[1] * f13) + (fArr2[2] * f14);
        float[] fArr3 = fArr[1];
        float f16 = (fArr3[0] * f12) + (fArr3[1] * f13) + (fArr3[2] * f14);
        float[] fArr4 = fArr[2];
        return C0525a.m3050b(f15, f16, (f12 * fArr4[0]) + (f13 * fArr4[1]) + (f14 * fArr4[2]));
    }

    /* renamed from: p */
    int m2939p() {
        return m2938o(C0524o.f3161k);
    }
}
