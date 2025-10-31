package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: androidx.transition.e0 */
/* loaded from: classes.dex */
class C1209e0 extends C1207d0 {

    /* renamed from: i */
    private static boolean f5544i = true;

    C1209e0() {
    }

    @Override // androidx.transition.C1215h0
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void mo6979f(View view, int i6, int i7, int i8, int i9) {
        if (f5544i) {
            try {
                view.setLeftTopRightBottom(i6, i7, i8, i9);
            } catch (NoSuchMethodError unused) {
                f5544i = false;
            }
        }
    }
}
