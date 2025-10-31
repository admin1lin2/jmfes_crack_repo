package androidx.transition;

import android.animation.TypeEvaluator;

/* renamed from: androidx.transition.c */
/* loaded from: classes.dex */
class C1204c implements TypeEvaluator<float[]> {

    /* renamed from: a */
    private float[] f5521a;

    C1204c(float[] fArr) {
        this.f5521a = fArr;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public float[] evaluate(float f6, float[] fArr, float[] fArr2) {
        float[] fArr3 = this.f5521a;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i6 = 0; i6 < fArr3.length; i6++) {
            float f7 = fArr[i6];
            fArr3[i6] = f7 + ((fArr2[i6] - f7) * f6);
        }
        return fArr3;
    }
}
