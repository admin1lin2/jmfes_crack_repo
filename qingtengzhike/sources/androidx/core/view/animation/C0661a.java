package androidx.core.view.animation;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: androidx.core.view.animation.a */
/* loaded from: classes.dex */
public final class C0661a {

    /* renamed from: androidx.core.view.animation.a$a */
    static class a {
        /* renamed from: a */
        static PathInterpolator m3542a(float f6, float f7) {
            return new PathInterpolator(f6, f7);
        }

        /* renamed from: b */
        static PathInterpolator m3543b(float f6, float f7, float f8, float f9) {
            return new PathInterpolator(f6, f7, f8, f9);
        }

        /* renamed from: c */
        static PathInterpolator m3544c(Path path) {
            return new PathInterpolator(path);
        }
    }

    /* renamed from: a */
    public static Interpolator m3540a(float f6, float f7, float f8, float f9) {
        return a.m3543b(f6, f7, f8, f9);
    }

    /* renamed from: b */
    public static Interpolator m3541b(Path path) {
        return a.m3544c(path);
    }
}
