package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: androidx.transition.c0 */
/* loaded from: classes.dex */
class C1205c0 extends C1215h0 {

    /* renamed from: e */
    private static boolean f5522e = true;

    C1205c0() {
    }

    @Override // androidx.transition.C1215h0
    /* renamed from: a */
    public void mo6969a(View view) {
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public float mo6970c(View view) {
        float transitionAlpha;
        if (f5522e) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f5522e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.C1215h0
    /* renamed from: d */
    public void mo6971d(View view) {
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public void mo6972g(View view, float f6) {
        if (f5522e) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                f5522e = false;
            }
        }
        view.setAlpha(f6);
    }
}
