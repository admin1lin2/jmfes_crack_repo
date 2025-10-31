package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* renamed from: androidx.core.view.g3 */
/* loaded from: classes.dex */
public final class C0696g3 {

    /* renamed from: androidx.core.view.g3$a */
    static class a {
        /* renamed from: a */
        static void m3850a(Window window, boolean z5) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: androidx.core.view.g3$b */
    static class b {
        /* renamed from: a */
        static void m3851a(Window window, boolean z5) {
            window.setDecorFitsSystemWindows(z5);
        }
    }

    /* renamed from: a */
    public static C0697g4 m3848a(Window window, View view) {
        return new C0697g4(window, view);
    }

    /* renamed from: b */
    public static void m3849b(Window window, boolean z5) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m3851a(window, z5);
        } else {
            a.m3850a(window, z5);
        }
    }
}
