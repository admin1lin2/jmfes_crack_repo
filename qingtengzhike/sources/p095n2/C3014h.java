package p095n2;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: n2.h */
/* loaded from: classes.dex */
public class C3014h implements TypeEvaluator<Matrix> {

    /* renamed from: a */
    private final float[] f13154a = new float[9];

    /* renamed from: b */
    private final float[] f13155b = new float[9];

    /* renamed from: c */
    private final Matrix f13156c = new Matrix();

    /* renamed from: a */
    public Matrix mo9599a(float f6, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f13154a);
        matrix2.getValues(this.f13155b);
        for (int i6 = 0; i6 < 9; i6++) {
            float[] fArr = this.f13155b;
            float f7 = fArr[i6];
            float f8 = this.f13154a[i6];
            fArr[i6] = f8 + ((f7 - f8) * f6);
        }
        this.f13156c.setValues(this.f13155b);
        return this.f13156c;
    }
}
