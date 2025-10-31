package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.y */
/* loaded from: classes.dex */
class C1234y {

    /* renamed from: a */
    private static boolean f5613a = true;

    /* renamed from: b */
    private static Method f5614b;

    /* renamed from: c */
    private static boolean f5615c;

    /* renamed from: a */
    static int m7024a(ViewGroup viewGroup, int i6) {
        int childDrawingOrder;
        if (Build.VERSION.SDK_INT >= 29) {
            childDrawingOrder = viewGroup.getChildDrawingOrder(i6);
            return childDrawingOrder;
        }
        if (!f5615c) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                f5614b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f5615c = true;
        }
        Method method = f5614b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i6))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i6;
    }

    /* renamed from: b */
    static InterfaceC1233x m7025b(ViewGroup viewGroup) {
        return new C1232w(viewGroup);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    private static void m7026c(ViewGroup viewGroup, boolean z5) {
        if (f5613a) {
            try {
                viewGroup.suppressLayout(z5);
            } catch (NoSuchMethodError unused) {
                f5613a = false;
            }
        }
    }

    /* renamed from: d */
    static void m7027d(ViewGroup viewGroup, boolean z5) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z5);
        } else {
            m7026c(viewGroup, z5);
        }
    }
}
