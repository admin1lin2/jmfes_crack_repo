package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.core.graphics.drawable.a */
/* loaded from: classes.dex */
public final class C0537a {

    /* renamed from: a */
    private static Method f3189a;

    /* renamed from: b */
    private static boolean f3190b;

    /* renamed from: c */
    private static Method f3191c;

    /* renamed from: d */
    private static boolean f3192d;

    /* renamed from: androidx.core.graphics.drawable.a$a */
    static class a {
        /* renamed from: a */
        static int m3115a(Drawable drawable) {
            return drawable.getAlpha();
        }

        /* renamed from: b */
        static Drawable m3116b(DrawableContainer.DrawableContainerState drawableContainerState, int i6) {
            return drawableContainerState.getChild(i6);
        }

        /* renamed from: c */
        static Drawable m3117c(InsetDrawable insetDrawable) {
            return insetDrawable.getDrawable();
        }

        /* renamed from: d */
        static boolean m3118d(Drawable drawable) {
            return drawable.isAutoMirrored();
        }

        /* renamed from: e */
        static void m3119e(Drawable drawable, boolean z5) {
            drawable.setAutoMirrored(z5);
        }
    }

    /* renamed from: androidx.core.graphics.drawable.a$b */
    static class b {
        /* renamed from: a */
        static void m3120a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* renamed from: b */
        static boolean m3121b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* renamed from: c */
        static ColorFilter m3122c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* renamed from: d */
        static void m3123d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* renamed from: e */
        static void m3124e(Drawable drawable, float f6, float f7) {
            drawable.setHotspot(f6, f7);
        }

        /* renamed from: f */
        static void m3125f(Drawable drawable, int i6, int i7, int i8, int i9) {
            drawable.setHotspotBounds(i6, i7, i8, i9);
        }

        /* renamed from: g */
        static void m3126g(Drawable drawable, int i6) {
            drawable.setTint(i6);
        }

        /* renamed from: h */
        static void m3127h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* renamed from: i */
        static void m3128i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* renamed from: androidx.core.graphics.drawable.a$c */
    static class c {
        /* renamed from: a */
        static int m3129a(Drawable drawable) {
            int layoutDirection;
            layoutDirection = drawable.getLayoutDirection();
            return layoutDirection;
        }

        /* renamed from: b */
        static boolean m3130b(Drawable drawable, int i6) {
            boolean layoutDirection;
            layoutDirection = drawable.setLayoutDirection(i6);
            return layoutDirection;
        }
    }

    /* renamed from: a */
    public static void m3097a(Drawable drawable, Resources.Theme theme) {
        b.m3120a(drawable, theme);
    }

    /* renamed from: b */
    public static boolean m3098b(Drawable drawable) {
        return b.m3121b(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m3099c(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        Drawable mo3147b;
        int i6 = Build.VERSION.SDK_INT;
        drawable.clearColorFilter();
        if (i6 >= 23) {
            return;
        }
        if (drawable instanceof InsetDrawable) {
            mo3147b = a.m3117c((InsetDrawable) drawable);
        } else {
            if (!(drawable instanceof InterfaceC0554r)) {
                if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
                    return;
                }
                int childCount = drawableContainerState.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    Drawable m3116b = a.m3116b(drawableContainerState, i7);
                    if (m3116b != null) {
                        m3099c(m3116b);
                    }
                }
                return;
            }
            mo3147b = ((InterfaceC0554r) drawable).mo3147b();
        }
        m3099c(mo3147b);
    }

    /* renamed from: d */
    public static int m3100d(Drawable drawable) {
        return a.m3115a(drawable);
    }

    /* renamed from: e */
    public static ColorFilter m3101e(Drawable drawable) {
        return b.m3122c(drawable);
    }

    /* renamed from: f */
    public static int m3102f(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.m3129a(drawable);
        }
        if (!f3192d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                f3191c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e6) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e6);
            }
            f3192d = true;
        }
        Method method = f3191c;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, new Object[0])).intValue();
            } catch (Exception e7) {
                Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e7);
                f3191c = null;
            }
        }
        return 0;
    }

    /* renamed from: g */
    public static void m3103g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        b.m3123d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* renamed from: h */
    public static boolean m3104h(Drawable drawable) {
        return a.m3118d(drawable);
    }

    @Deprecated
    /* renamed from: i */
    public static void m3105i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* renamed from: j */
    public static void m3106j(Drawable drawable, boolean z5) {
        a.m3119e(drawable, z5);
    }

    /* renamed from: k */
    public static void m3107k(Drawable drawable, float f6, float f7) {
        b.m3124e(drawable, f6, f7);
    }

    /* renamed from: l */
    public static void m3108l(Drawable drawable, int i6, int i7, int i8, int i9) {
        b.m3125f(drawable, i6, i7, i8, i9);
    }

    /* renamed from: m */
    public static boolean m3109m(Drawable drawable, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.m3130b(drawable, i6);
        }
        if (!f3190b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f3189a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e6) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e6);
            }
            f3190b = true;
        }
        Method method = f3189a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i6));
                return true;
            } catch (Exception e7) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e7);
                f3189a = null;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static void m3110n(Drawable drawable, int i6) {
        b.m3126g(drawable, i6);
    }

    /* renamed from: o */
    public static void m3111o(Drawable drawable, ColorStateList colorStateList) {
        b.m3127h(drawable, colorStateList);
    }

    /* renamed from: p */
    public static void m3112p(Drawable drawable, PorterDuff.Mode mode) {
        b.m3128i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static <T extends Drawable> T m3113q(Drawable drawable) {
        return drawable instanceof InterfaceC0554r ? (T) ((InterfaceC0554r) drawable).mo3147b() : drawable;
    }

    /* renamed from: r */
    public static Drawable m3114r(Drawable drawable) {
        return (Build.VERSION.SDK_INT < 23 && !(drawable instanceof InterfaceC0553q)) ? new C0556t(drawable) : drawable;
    }
}
