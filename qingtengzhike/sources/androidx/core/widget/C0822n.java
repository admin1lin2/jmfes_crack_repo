package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: androidx.core.widget.n */
/* loaded from: classes.dex */
public final class C0822n {

    /* renamed from: a */
    private static Method f3581a;

    /* renamed from: b */
    private static boolean f3582b;

    /* renamed from: c */
    private static Field f3583c;

    /* renamed from: d */
    private static boolean f3584d;

    /* renamed from: androidx.core.widget.n$a */
    static class a {
        /* renamed from: a */
        static void m4258a(PopupWindow popupWindow, View view, int i6, int i7, int i8) {
            popupWindow.showAsDropDown(view, i6, i7, i8);
        }
    }

    /* renamed from: androidx.core.widget.n$b */
    static class b {
        /* renamed from: a */
        static boolean m4259a(PopupWindow popupWindow) {
            boolean overlapAnchor;
            overlapAnchor = popupWindow.getOverlapAnchor();
            return overlapAnchor;
        }

        /* renamed from: b */
        static int m4260b(PopupWindow popupWindow) {
            int windowLayoutType;
            windowLayoutType = popupWindow.getWindowLayoutType();
            return windowLayoutType;
        }

        /* renamed from: c */
        static void m4261c(PopupWindow popupWindow, boolean z5) {
            popupWindow.setOverlapAnchor(z5);
        }

        /* renamed from: d */
        static void m4262d(PopupWindow popupWindow, int i6) {
            popupWindow.setWindowLayoutType(i6);
        }
    }

    /* renamed from: a */
    public static void m4255a(PopupWindow popupWindow, boolean z5) {
        if (Build.VERSION.SDK_INT >= 23) {
            b.m4261c(popupWindow, z5);
            return;
        }
        if (!f3584d) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f3583c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e6);
            }
            f3584d = true;
        }
        Field field = f3583c;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z5));
            } catch (IllegalAccessException e7) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e7);
            }
        }
    }

    /* renamed from: b */
    public static void m4256b(PopupWindow popupWindow, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            b.m4262d(popupWindow, i6);
            return;
        }
        if (!f3582b) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f3581a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f3582b = true;
        }
        Method method = f3581a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i6));
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: c */
    public static void m4257c(PopupWindow popupWindow, View view, int i6, int i7, int i8) {
        a.m4258a(popupWindow, view, i6, i7, i8);
    }
}
