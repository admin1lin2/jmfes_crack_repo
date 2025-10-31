package androidx.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.transition.i */
/* loaded from: classes.dex */
class C1216i {
    /* renamed from: a */
    static InterfaceC1208e m7001a(View view, ViewGroup viewGroup, Matrix matrix) {
        return Build.VERSION.SDK_INT == 28 ? C1212g.m6988b(view, viewGroup, matrix) : C1214h.m6993b(view, viewGroup, matrix);
    }

    /* renamed from: b */
    static void m7002b(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            C1212g.m6992f(view);
        } else {
            C1214h.m6997f(view);
        }
    }
}
