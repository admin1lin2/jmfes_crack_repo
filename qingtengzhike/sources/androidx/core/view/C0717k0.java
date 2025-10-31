package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import p137u.InterfaceMenuItemC3370b;

/* renamed from: androidx.core.view.k0 */
/* loaded from: classes.dex */
public final class C0717k0 {

    /* renamed from: androidx.core.view.k0$a */
    static class a {
        /* renamed from: a */
        static int m3960a(MenuItem menuItem) {
            int alphabeticModifiers;
            alphabeticModifiers = menuItem.getAlphabeticModifiers();
            return alphabeticModifiers;
        }

        /* renamed from: b */
        static CharSequence m3961b(MenuItem menuItem) {
            CharSequence contentDescription;
            contentDescription = menuItem.getContentDescription();
            return contentDescription;
        }

        /* renamed from: c */
        static ColorStateList m3962c(MenuItem menuItem) {
            ColorStateList iconTintList;
            iconTintList = menuItem.getIconTintList();
            return iconTintList;
        }

        /* renamed from: d */
        static PorterDuff.Mode m3963d(MenuItem menuItem) {
            PorterDuff.Mode iconTintMode;
            iconTintMode = menuItem.getIconTintMode();
            return iconTintMode;
        }

        /* renamed from: e */
        static int m3964e(MenuItem menuItem) {
            int numericModifiers;
            numericModifiers = menuItem.getNumericModifiers();
            return numericModifiers;
        }

        /* renamed from: f */
        static CharSequence m3965f(MenuItem menuItem) {
            CharSequence tooltipText;
            tooltipText = menuItem.getTooltipText();
            return tooltipText;
        }

        /* renamed from: g */
        static MenuItem m3966g(MenuItem menuItem, char c6, int i6) {
            MenuItem alphabeticShortcut;
            alphabeticShortcut = menuItem.setAlphabeticShortcut(c6, i6);
            return alphabeticShortcut;
        }

        /* renamed from: h */
        static MenuItem m3967h(MenuItem menuItem, CharSequence charSequence) {
            MenuItem contentDescription;
            contentDescription = menuItem.setContentDescription(charSequence);
            return contentDescription;
        }

        /* renamed from: i */
        static MenuItem m3968i(MenuItem menuItem, ColorStateList colorStateList) {
            MenuItem iconTintList;
            iconTintList = menuItem.setIconTintList(colorStateList);
            return iconTintList;
        }

        /* renamed from: j */
        static MenuItem m3969j(MenuItem menuItem, PorterDuff.Mode mode) {
            MenuItem iconTintMode;
            iconTintMode = menuItem.setIconTintMode(mode);
            return iconTintMode;
        }

        /* renamed from: k */
        static MenuItem m3970k(MenuItem menuItem, char c6, int i6) {
            MenuItem numericShortcut;
            numericShortcut = menuItem.setNumericShortcut(c6, i6);
            return numericShortcut;
        }

        /* renamed from: l */
        static MenuItem m3971l(MenuItem menuItem, char c6, char c7, int i6, int i7) {
            MenuItem shortcut;
            shortcut = menuItem.setShortcut(c6, c7, i6, i7);
            return shortcut;
        }

        /* renamed from: m */
        static MenuItem m3972m(MenuItem menuItem, CharSequence charSequence) {
            MenuItem tooltipText;
            tooltipText = menuItem.setTooltipText(charSequence);
            return tooltipText;
        }
    }

    /* renamed from: a */
    public static MenuItem m3953a(MenuItem menuItem, AbstractC0662b abstractC0662b) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            return ((InterfaceMenuItemC3370b) menuItem).mo627a(abstractC0662b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static void m3954b(MenuItem menuItem, char c6, int i6) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setAlphabeticShortcut(c6, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3966g(menuItem, c6, i6);
        }
    }

    /* renamed from: c */
    public static void m3955c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3967h(menuItem, charSequence);
        }
    }

    /* renamed from: d */
    public static void m3956d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3968i(menuItem, colorStateList);
        }
    }

    /* renamed from: e */
    public static void m3957e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3969j(menuItem, mode);
        }
    }

    /* renamed from: f */
    public static void m3958f(MenuItem menuItem, char c6, int i6) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setNumericShortcut(c6, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3970k(menuItem, c6, i6);
        }
    }

    /* renamed from: g */
    public static void m3959g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC3370b) {
            ((InterfaceMenuItemC3370b) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m3972m(menuItem, charSequence);
        }
    }
}
