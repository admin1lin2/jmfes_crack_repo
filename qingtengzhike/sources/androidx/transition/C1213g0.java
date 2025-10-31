package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: androidx.transition.g0 */
/* loaded from: classes.dex */
class C1213g0 extends C1211f0 {
    C1213g0() {
    }

    @Override // androidx.transition.C1205c0, androidx.transition.C1215h0
    /* renamed from: c */
    public float mo6970c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // androidx.transition.C1207d0, androidx.transition.C1215h0
    /* renamed from: e */
    public void mo6975e(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.C1209e0, androidx.transition.C1215h0
    /* renamed from: f */
    public void mo6979f(View view, int i6, int i7, int i8, int i9) {
        view.setLeftTopRightBottom(i6, i7, i8, i9);
    }

    @Override // androidx.transition.C1205c0, androidx.transition.C1215h0
    /* renamed from: g */
    public void mo6972g(View view, float f6) {
        view.setTransitionAlpha(f6);
    }

    @Override // androidx.transition.C1211f0, androidx.transition.C1215h0
    /* renamed from: h */
    public void mo6987h(View view, int i6) {
        view.setTransitionVisibility(i6);
    }

    @Override // androidx.transition.C1207d0, androidx.transition.C1215h0
    /* renamed from: i */
    public void mo6976i(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.C1207d0, androidx.transition.C1215h0
    /* renamed from: j */
    public void mo6977j(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
