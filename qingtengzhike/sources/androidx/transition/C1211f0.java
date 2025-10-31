package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* renamed from: androidx.transition.f0 */
/* loaded from: classes.dex */
class C1211f0 extends C1209e0 {

    /* renamed from: j */
    private static boolean f5547j = true;

    C1211f0() {
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: h */
    public void mo6987h(View view, int i6) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo6987h(view, i6);
        } else if (f5547j) {
            try {
                view.setTransitionVisibility(i6);
            } catch (NoSuchMethodError unused) {
                f5547j = false;
            }
        }
    }
}
