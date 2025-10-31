package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* renamed from: androidx.core.widget.k */
/* loaded from: classes.dex */
public class C0819k {

    /* renamed from: androidx.core.widget.k$a */
    static class a {
        /* renamed from: a */
        static ColorStateList m4247a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* renamed from: b */
        static PorterDuff.Mode m4248b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* renamed from: c */
        static void m4249c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* renamed from: d */
        static void m4250d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* renamed from: a */
    public static ColorStateList m4243a(ImageView imageView) {
        return a.m4247a(imageView);
    }

    /* renamed from: b */
    public static PorterDuff.Mode m4244b(ImageView imageView) {
        return a.m4248b(imageView);
    }

    /* renamed from: c */
    public static void m4245c(ImageView imageView, ColorStateList colorStateList) {
        Drawable drawable;
        int i6 = Build.VERSION.SDK_INT;
        a.m4249c(imageView, colorStateList);
        if (i6 != 21 || (drawable = imageView.getDrawable()) == null || a.m4247a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }

    /* renamed from: d */
    public static void m4246d(ImageView imageView, PorterDuff.Mode mode) {
        Drawable drawable;
        int i6 = Build.VERSION.SDK_INT;
        a.m4250d(imageView, mode);
        if (i6 != 21 || (drawable = imageView.getDrawable()) == null || a.m4247a(imageView) == null) {
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(imageView.getDrawableState());
        }
        imageView.setImageDrawable(drawable);
    }
}
