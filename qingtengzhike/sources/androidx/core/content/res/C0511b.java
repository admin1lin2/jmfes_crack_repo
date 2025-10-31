package androidx.core.content.res;

import android.graphics.Color;
import androidx.core.graphics.C0525a;

/* renamed from: androidx.core.content.res.b */
/* loaded from: classes.dex */
final class C0511b {

    /* renamed from: a */
    static final float[][] f3125a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b */
    static final float[][] f3126b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c */
    static final float[] f3127c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d */
    static final float[][] f3128d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: a */
    static int m2940a(float f6) {
        if (f6 < 1.0f) {
            return -16777216;
        }
        if (f6 > 99.0f) {
            return -1;
        }
        float f7 = (f6 + 16.0f) / 116.0f;
        float f8 = (f6 > 8.0f ? 1 : (f6 == 8.0f ? 0 : -1)) > 0 ? f7 * f7 * f7 : f6 / 903.2963f;
        float f9 = f7 * f7 * f7;
        boolean z5 = f9 > 0.008856452f;
        float f10 = z5 ? f9 : ((f7 * 116.0f) - 16.0f) / 903.2963f;
        if (!z5) {
            f9 = ((f7 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f3127c;
        return C0525a.m3050b(f10 * fArr[0], f8 * fArr[1], f9 * fArr[2]);
    }

    /* renamed from: b */
    static float m2941b(int i6) {
        return m2942c(m2946g(i6));
    }

    /* renamed from: c */
    static float m2942c(float f6) {
        float f7 = f6 / 100.0f;
        return f7 <= 0.008856452f ? f7 * 903.2963f : (((float) Math.cbrt(f7)) * 116.0f) - 16.0f;
    }

    /* renamed from: d */
    static float m2943d(float f6, float f7, float f8) {
        return f6 + ((f7 - f6) * f8);
    }

    /* renamed from: e */
    static float m2944e(int i6) {
        float f6 = i6 / 255.0f;
        return (f6 <= 0.04045f ? f6 / 12.92f : (float) Math.pow((f6 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* renamed from: f */
    static float[] m2945f(int i6) {
        float m2944e = m2944e(Color.red(i6));
        float m2944e2 = m2944e(Color.green(i6));
        float m2944e3 = m2944e(Color.blue(i6));
        float[][] fArr = f3128d;
        float[] fArr2 = fArr[0];
        float f6 = (fArr2[0] * m2944e) + (fArr2[1] * m2944e2) + (fArr2[2] * m2944e3);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[0] * m2944e) + (fArr3[1] * m2944e2) + (fArr3[2] * m2944e3);
        float[] fArr4 = fArr[2];
        return new float[]{f6, f7, (m2944e * fArr4[0]) + (m2944e2 * fArr4[1]) + (m2944e3 * fArr4[2])};
    }

    /* renamed from: g */
    static float m2946g(int i6) {
        float m2944e = m2944e(Color.red(i6));
        float m2944e2 = m2944e(Color.green(i6));
        float m2944e3 = m2944e(Color.blue(i6));
        float[] fArr = f3128d[1];
        return (m2944e * fArr[0]) + (m2944e2 * fArr[1]) + (m2944e3 * fArr[2]);
    }

    /* renamed from: h */
    static float m2947h(float f6) {
        return (f6 > 8.0f ? (float) Math.pow((f6 + 16.0d) / 116.0d, 3.0d) : f6 / 903.2963f) * 100.0f;
    }
}
