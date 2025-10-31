package androidx.core.view;

import android.view.ViewGroup;

/* renamed from: androidx.core.view.u */
/* loaded from: classes.dex */
public final class C0767u {

    /* renamed from: androidx.core.view.u$a */
    static class a {
        /* renamed from: a */
        static int m4065a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.getLayoutDirection();
        }

        /* renamed from: b */
        static int m4066b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.getMarginEnd();
        }

        /* renamed from: c */
        static int m4067c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.getMarginStart();
        }

        /* renamed from: d */
        static boolean m4068d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.isMarginRelative();
        }

        /* renamed from: e */
        static void m4069e(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
            marginLayoutParams.resolveLayoutDirection(i6);
        }

        /* renamed from: f */
        static void m4070f(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
            marginLayoutParams.setLayoutDirection(i6);
        }

        /* renamed from: g */
        static void m4071g(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
            marginLayoutParams.setMarginEnd(i6);
        }

        /* renamed from: h */
        static void m4072h(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
            marginLayoutParams.setMarginStart(i6);
        }
    }

    /* renamed from: a */
    public static int m4061a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return a.m4066b(marginLayoutParams);
    }

    /* renamed from: b */
    public static int m4062b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return a.m4067c(marginLayoutParams);
    }

    /* renamed from: c */
    public static void m4063c(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
        a.m4071g(marginLayoutParams, i6);
    }

    /* renamed from: d */
    public static void m4064d(ViewGroup.MarginLayoutParams marginLayoutParams, int i6) {
        a.m4072h(marginLayoutParams, i6);
    }
}
