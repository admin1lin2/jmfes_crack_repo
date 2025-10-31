package com.google.android.material.internal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.graphics.C0525a;
import androidx.core.view.C0696g3;
import p128s2.C3322a;

/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes.dex */
public class C1697e {
    /* renamed from: a */
    public static void m9787a(Window window, boolean z5, Integer num, Integer num2) {
        boolean z6 = num == null || num.intValue() == 0;
        boolean z7 = num2 == null || num2.intValue() == 0;
        if (z6 || z7) {
            int m16667b = C3322a.m16667b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z6) {
                num = Integer.valueOf(m16667b);
            }
            if (z7) {
                num2 = Integer.valueOf(m16667b);
            }
        }
        C0696g3.m3849b(window, !z5);
        int m9789c = m9789c(window.getContext(), z5);
        int m9788b = m9788b(window.getContext(), z5);
        window.setStatusBarColor(m9789c);
        window.setNavigationBarColor(m9788b);
        m9792f(window, m9790d(m9789c, C3322a.m16673h(num.intValue())));
        m9791e(window, m9790d(m9788b, C3322a.m16673h(num2.intValue())));
    }

    @TargetApi(21)
    /* renamed from: b */
    private static int m9788b(Context context, boolean z5) {
        if (z5 && Build.VERSION.SDK_INT < 27) {
            return C0525a.m3059k(C3322a.m16667b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z5) {
            return 0;
        }
        return C3322a.m16667b(context, R.attr.navigationBarColor, -16777216);
    }

    @TargetApi(21)
    /* renamed from: c */
    private static int m9789c(Context context, boolean z5) {
        if (z5 && Build.VERSION.SDK_INT < 23) {
            return C0525a.m3059k(C3322a.m16667b(context, R.attr.statusBarColor, -16777216), 128);
        }
        if (z5) {
            return 0;
        }
        return C3322a.m16667b(context, R.attr.statusBarColor, -16777216);
    }

    /* renamed from: d */
    private static boolean m9790d(int i6, boolean z5) {
        return C3322a.m16673h(i6) || (i6 == 0 && z5);
    }

    /* renamed from: e */
    public static void m9791e(Window window, boolean z5) {
        C0696g3.m3848a(window, window.getDecorView()).m3854b(z5);
    }

    /* renamed from: f */
    public static void m9792f(Window window, boolean z5) {
        C0696g3.m3848a(window, window.getDecorView()).m3855c(z5);
    }
}
