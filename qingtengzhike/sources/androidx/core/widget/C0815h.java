package androidx.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* renamed from: androidx.core.widget.h */
/* loaded from: classes.dex */
public final class C0815h {

    /* renamed from: androidx.core.widget.h$a */
    static class a {
        /* renamed from: a */
        static void m4237a(EdgeEffect edgeEffect, float f6, float f7) {
            edgeEffect.onPull(f6, f7);
        }
    }

    /* renamed from: androidx.core.widget.h$b */
    private static class b {
        /* renamed from: a */
        public static EdgeEffect m4238a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        /* renamed from: b */
        public static float m4239b(EdgeEffect edgeEffect) {
            float distance;
            try {
                distance = edgeEffect.getDistance();
                return distance;
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        /* renamed from: c */
        public static float m4240c(EdgeEffect edgeEffect, float f6, float f7) {
            float onPullDistance;
            try {
                onPullDistance = edgeEffect.onPullDistance(f6, f7);
                return onPullDistance;
            } catch (Throwable unused) {
                edgeEffect.onPull(f6, f7);
                return 0.0f;
            }
        }
    }

    /* renamed from: a */
    public static EdgeEffect m4233a(Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? b.m4238a(context, attributeSet) : new EdgeEffect(context);
    }

    /* renamed from: b */
    public static float m4234b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m4239b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: c */
    public static void m4235c(EdgeEffect edgeEffect, float f6, float f7) {
        a.m4237a(edgeEffect, f6, f7);
    }

    /* renamed from: d */
    public static float m4236d(EdgeEffect edgeEffect, float f6, float f7) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m4240c(edgeEffect, f6, f7);
        }
        m4235c(edgeEffect, f6, f7);
        return f6;
    }
}
