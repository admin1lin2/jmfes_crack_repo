package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* renamed from: androidx.core.view.a3 */
/* loaded from: classes.dex */
public final class C0627a3 {

    /* renamed from: androidx.core.view.a3$a */
    static class a {
        /* renamed from: a */
        static boolean m3388a(ViewParent viewParent, View view, float f6, float f7, boolean z5) {
            return viewParent.onNestedFling(view, f6, f7, z5);
        }

        /* renamed from: b */
        static boolean m3389b(ViewParent viewParent, View view, float f6, float f7) {
            return viewParent.onNestedPreFling(view, f6, f7);
        }

        /* renamed from: c */
        static void m3390c(ViewParent viewParent, View view, int i6, int i7, int[] iArr) {
            viewParent.onNestedPreScroll(view, i6, i7, iArr);
        }

        /* renamed from: d */
        static void m3391d(ViewParent viewParent, View view, int i6, int i7, int i8, int i9) {
            viewParent.onNestedScroll(view, i6, i7, i8, i9);
        }

        /* renamed from: e */
        static void m3392e(ViewParent viewParent, View view, View view2, int i6) {
            viewParent.onNestedScrollAccepted(view, view2, i6);
        }

        /* renamed from: f */
        static boolean m3393f(ViewParent viewParent, View view, View view2, int i6) {
            return viewParent.onStartNestedScroll(view, view2, i6);
        }

        /* renamed from: g */
        static void m3394g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    /* renamed from: a */
    public static boolean m3381a(ViewParent viewParent, View view, float f6, float f7, boolean z5) {
        try {
            return a.m3388a(viewParent, view, f6, f7, z5);
        } catch (AbstractMethodError e6) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e6);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m3382b(ViewParent viewParent, View view, float f6, float f7) {
        try {
            return a.m3389b(viewParent, view, f6, f7);
        } catch (AbstractMethodError e6) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e6);
            return false;
        }
    }

    /* renamed from: c */
    public static void m3383c(ViewParent viewParent, View view, int i6, int i7, int[] iArr, int i8) {
        if (viewParent instanceof InterfaceC0743p0) {
            ((InterfaceC0743p0) viewParent).mo833h(view, i6, i7, iArr, i8);
            return;
        }
        if (i8 == 0) {
            try {
                a.m3390c(viewParent, view, i6, i7, iArr);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e6);
            }
        }
    }

    /* renamed from: d */
    public static void m3384d(ViewParent viewParent, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (viewParent instanceof InterfaceC0748q0) {
            ((InterfaceC0748q0) viewParent).mo836k(view, i6, i7, i8, i9, i10, iArr);
            return;
        }
        iArr[0] = iArr[0] + i8;
        iArr[1] = iArr[1] + i9;
        if (viewParent instanceof InterfaceC0743p0) {
            ((InterfaceC0743p0) viewParent).mo837l(view, i6, i7, i8, i9, i10);
            return;
        }
        if (i10 == 0) {
            try {
                a.m3391d(viewParent, view, i6, i7, i8, i9);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e6);
            }
        }
    }

    /* renamed from: e */
    public static void m3385e(ViewParent viewParent, View view, View view2, int i6, int i7) {
        if (viewParent instanceof InterfaceC0743p0) {
            ((InterfaceC0743p0) viewParent).mo831f(view, view2, i6, i7);
            return;
        }
        if (i7 == 0) {
            try {
                a.m3392e(viewParent, view, view2, i6);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e6);
            }
        }
    }

    /* renamed from: f */
    public static boolean m3386f(ViewParent viewParent, View view, View view2, int i6, int i7) {
        if (viewParent instanceof InterfaceC0743p0) {
            return ((InterfaceC0743p0) viewParent).mo838m(view, view2, i6, i7);
        }
        if (i7 != 0) {
            return false;
        }
        try {
            return a.m3393f(viewParent, view, view2, i6);
        } catch (AbstractMethodError e6) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e6);
            return false;
        }
    }

    /* renamed from: g */
    public static void m3387g(ViewParent viewParent, View view, int i6) {
        if (viewParent instanceof InterfaceC0743p0) {
            ((InterfaceC0743p0) viewParent).mo832g(view, i6);
            return;
        }
        if (i6 == 0) {
            try {
                a.m3394g(viewParent, view);
            } catch (AbstractMethodError e6) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e6);
            }
        }
    }
}
