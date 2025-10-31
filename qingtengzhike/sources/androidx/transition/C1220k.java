package androidx.transition;

import android.graphics.Matrix;
import android.graphics.RectF;

/* renamed from: androidx.transition.k */
/* loaded from: classes.dex */
class C1220k {

    /* renamed from: a */
    static final Matrix f5568a = new a();

    /* renamed from: androidx.transition.k$a */
    class a extends Matrix {
        a() {
        }

        /* renamed from: a */
        void m7005a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f6) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f6, float f7, float f8) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f6, float f7, float f8, float f9) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f6, float f7, float f8, float f9) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f6) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f6, float f7, float f8) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f6, float f7, float f8, float f9) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f6, float f7, float f8, float f9) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f6, float f7) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i6, float[] fArr2, int i7, int i8) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m7005a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f6) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f6, float f7, float f8) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f6, float f7) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f6, float f7, float f8, float f9) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f6, float f7) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f6, float f7, float f8, float f9) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f6, float f7) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f6, float f7, float f8, float f9) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f6, float f7) {
            m7005a();
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m7005a();
        }
    }
}
