package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* renamed from: androidx.core.widget.d */
/* loaded from: classes.dex */
public final class C0807d {

    /* renamed from: a */
    private static Field f3576a;

    /* renamed from: b */
    private static boolean f3577b;

    /* renamed from: androidx.core.widget.d$a */
    static class a {
        /* renamed from: a */
        static ColorStateList m4222a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* renamed from: b */
        static PorterDuff.Mode m4223b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* renamed from: c */
        static void m4224c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* renamed from: d */
        static void m4225d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* renamed from: androidx.core.widget.d$b */
    static class b {
        /* renamed from: a */
        static Drawable m4226a(CompoundButton compoundButton) {
            Drawable buttonDrawable;
            buttonDrawable = compoundButton.getButtonDrawable();
            return buttonDrawable;
        }
    }

    /* renamed from: a */
    public static Drawable m4217a(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return b.m4226a(compoundButton);
        }
        if (!f3577b) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f3576a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e6);
            }
            f3577b = true;
        }
        Field field = f3576a;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException e7) {
                Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e7);
                f3576a = null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static ColorStateList m4218b(CompoundButton compoundButton) {
        return a.m4222a(compoundButton);
    }

    /* renamed from: c */
    public static PorterDuff.Mode m4219c(CompoundButton compoundButton) {
        return a.m4223b(compoundButton);
    }

    /* renamed from: d */
    public static void m4220d(CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m4224c(compoundButton, colorStateList);
    }

    /* renamed from: e */
    public static void m4221e(CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m4225d(compoundButton, mode);
    }
}
