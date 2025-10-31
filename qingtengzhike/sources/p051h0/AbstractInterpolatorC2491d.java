package p051h0;

import android.view.animation.Interpolator;

/* renamed from: h0.d */
/* loaded from: classes.dex */
abstract class AbstractInterpolatorC2491d implements Interpolator {

    /* renamed from: a */
    private final float[] f11904a;

    /* renamed from: b */
    private final float f11905b;

    protected AbstractInterpolatorC2491d(float[] fArr) {
        this.f11904a = fArr;
        this.f11905b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f11904a;
        int min = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f11905b;
        float f8 = (f6 - (min * f7)) / f7;
        float[] fArr2 = this.f11904a;
        float f9 = fArr2[min];
        return f9 + (f8 * (fArr2[min + 1] - f9));
    }
}
