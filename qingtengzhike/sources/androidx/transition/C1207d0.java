package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* renamed from: androidx.transition.d0 */
/* loaded from: classes.dex */
class C1207d0 extends C1205c0 {

    /* renamed from: f */
    private static boolean f5541f = true;

    /* renamed from: g */
    private static boolean f5542g = true;

    /* renamed from: h */
    private static boolean f5543h = true;

    C1207d0() {
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public void mo6975e(View view, Matrix matrix) {
        if (f5541f) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f5541f = false;
            }
        }
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: i */
    public void mo6976i(View view, Matrix matrix) {
        if (f5542g) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f5542g = false;
            }
        }
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: j */
    public void mo6977j(View view, Matrix matrix) {
        if (f5543h) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f5543h = false;
            }
        }
    }
}
