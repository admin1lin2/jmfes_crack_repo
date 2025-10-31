package androidx.window.layout;

import android.view.DisplayCutout;
import kotlin.jvm.internal.C2706h;

/* renamed from: androidx.window.layout.g */
/* loaded from: classes.dex */
public final class C1308g {

    /* renamed from: a */
    public static final C1308g f5975a = new C1308g();

    private C1308g() {
    }

    /* renamed from: a */
    public final int m7374a(DisplayCutout displayCutout) {
        int safeInsetBottom;
        C2706h.m14205f(displayCutout, "displayCutout");
        safeInsetBottom = displayCutout.getSafeInsetBottom();
        return safeInsetBottom;
    }

    /* renamed from: b */
    public final int m7375b(DisplayCutout displayCutout) {
        int safeInsetLeft;
        C2706h.m14205f(displayCutout, "displayCutout");
        safeInsetLeft = displayCutout.getSafeInsetLeft();
        return safeInsetLeft;
    }

    /* renamed from: c */
    public final int m7376c(DisplayCutout displayCutout) {
        int safeInsetRight;
        C2706h.m14205f(displayCutout, "displayCutout");
        safeInsetRight = displayCutout.getSafeInsetRight();
        return safeInsetRight;
    }

    /* renamed from: d */
    public final int m7377d(DisplayCutout displayCutout) {
        int safeInsetTop;
        C2706h.m14205f(displayCutout, "displayCutout");
        safeInsetTop = displayCutout.getSafeInsetTop();
        return safeInsetTop;
    }
}
