package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.core.util.C0617c;
import java.util.List;

/* renamed from: androidx.core.view.q */
/* loaded from: classes.dex */
public final class C0747q {

    /* renamed from: a */
    private final DisplayCutout f3493a;

    /* renamed from: androidx.core.view.q$a */
    static class a {
        /* renamed from: a */
        static DisplayCutout m4025a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        /* renamed from: b */
        static List<Rect> m4026b(DisplayCutout displayCutout) {
            List<Rect> boundingRects;
            boundingRects = displayCutout.getBoundingRects();
            return boundingRects;
        }

        /* renamed from: c */
        static int m4027c(DisplayCutout displayCutout) {
            int safeInsetBottom;
            safeInsetBottom = displayCutout.getSafeInsetBottom();
            return safeInsetBottom;
        }

        /* renamed from: d */
        static int m4028d(DisplayCutout displayCutout) {
            int safeInsetLeft;
            safeInsetLeft = displayCutout.getSafeInsetLeft();
            return safeInsetLeft;
        }

        /* renamed from: e */
        static int m4029e(DisplayCutout displayCutout) {
            int safeInsetRight;
            safeInsetRight = displayCutout.getSafeInsetRight();
            return safeInsetRight;
        }

        /* renamed from: f */
        static int m4030f(DisplayCutout displayCutout) {
            int safeInsetTop;
            safeInsetTop = displayCutout.getSafeInsetTop();
            return safeInsetTop;
        }
    }

    private C0747q(DisplayCutout displayCutout) {
        this.f3493a = displayCutout;
    }

    /* renamed from: e */
    static C0747q m4020e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0747q(displayCutout);
    }

    /* renamed from: a */
    public int m4021a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4027c(this.f3493a);
        }
        return 0;
    }

    /* renamed from: b */
    public int m4022b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4028d(this.f3493a);
        }
        return 0;
    }

    /* renamed from: c */
    public int m4023c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4029e(this.f3493a);
        }
        return 0;
    }

    /* renamed from: d */
    public int m4024d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4030f(this.f3493a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0747q.class != obj.getClass()) {
            return false;
        }
        return C0617c.m3349a(this.f3493a, ((C0747q) obj).f3493a);
    }

    public int hashCode() {
        int hashCode;
        DisplayCutout displayCutout = this.f3493a;
        if (displayCutout == null) {
            return 0;
        }
        hashCode = displayCutout.hashCode();
        return hashCode;
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f3493a + "}";
    }
}
