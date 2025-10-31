package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* renamed from: androidx.core.widget.c */
/* loaded from: classes.dex */
public final class C0805c {

    /* renamed from: androidx.core.widget.c$a */
    private static class a {
        /* renamed from: a */
        static Drawable m4213a(CheckedTextView checkedTextView) {
            return checkedTextView.getCheckMarkDrawable();
        }
    }

    /* renamed from: androidx.core.widget.c$b */
    private static class b {
        /* renamed from: a */
        static void m4214a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* renamed from: b */
        static void m4215b(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    /* renamed from: a */
    public static Drawable m4210a(CheckedTextView checkedTextView) {
        return a.m4213a(checkedTextView);
    }

    /* renamed from: b */
    public static void m4211b(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        b.m4214a(checkedTextView, colorStateList);
    }

    /* renamed from: c */
    public static void m4212c(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        b.m4215b(checkedTextView, mode);
    }
}
