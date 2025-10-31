package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.g */
/* loaded from: classes.dex */
class C1212g implements InterfaceC1208e {

    /* renamed from: f */
    private static Class<?> f5548f;

    /* renamed from: g */
    private static boolean f5549g;

    /* renamed from: h */
    private static Method f5550h;

    /* renamed from: i */
    private static boolean f5551i;

    /* renamed from: j */
    private static Method f5552j;

    /* renamed from: k */
    private static boolean f5553k;

    /* renamed from: c */
    private final View f5554c;

    private C1212g(View view) {
        this.f5554c = view;
    }

    /* renamed from: b */
    static InterfaceC1208e m6988b(View view, ViewGroup viewGroup, Matrix matrix) {
        m6989c();
        Method method = f5550h;
        if (method != null) {
            try {
                return new C1212g((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
        return null;
    }

    /* renamed from: c */
    private static void m6989c() {
        if (f5551i) {
            return;
        }
        try {
            m6990d();
            Method declaredMethod = f5548f.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            f5550h = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e6) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e6);
        }
        f5551i = true;
    }

    /* renamed from: d */
    private static void m6990d() {
        if (f5549g) {
            return;
        }
        try {
            f5548f = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e6) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e6);
        }
        f5549g = true;
    }

    /* renamed from: e */
    private static void m6991e() {
        if (f5553k) {
            return;
        }
        try {
            m6990d();
            Method declaredMethod = f5548f.getDeclaredMethod("removeGhost", View.class);
            f5552j = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e6) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e6);
        }
        f5553k = true;
    }

    /* renamed from: f */
    static void m6992f(View view) {
        m6991e();
        Method method = f5552j;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
    }

    @Override // androidx.transition.InterfaceC1208e
    /* renamed from: a */
    public void mo6978a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.InterfaceC1208e
    public void setVisibility(int i6) {
        this.f5554c.setVisibility(i6);
    }
}
