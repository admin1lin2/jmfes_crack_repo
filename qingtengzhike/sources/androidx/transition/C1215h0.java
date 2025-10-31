package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.h0 */
/* loaded from: classes.dex */
class C1215h0 {

    /* renamed from: a */
    private static Method f5562a;

    /* renamed from: b */
    private static boolean f5563b;

    /* renamed from: c */
    private static Field f5564c;

    /* renamed from: d */
    private static boolean f5565d;

    C1215h0() {
    }

    @SuppressLint({"PrivateApi", "SoonBlockedPrivateApi"})
    /* renamed from: b */
    private void m7000b() {
        if (f5563b) {
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
            f5562a = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e6) {
            Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e6);
        }
        f5563b = true;
    }

    /* renamed from: a */
    public void mo6969a(View view) {
        throw null;
    }

    /* renamed from: c */
    public float mo6970c(View view) {
        throw null;
    }

    /* renamed from: d */
    public void mo6971d(View view) {
        throw null;
    }

    /* renamed from: e */
    public void mo6975e(View view, Matrix matrix) {
        throw null;
    }

    /* renamed from: f */
    public void mo6979f(View view, int i6, int i7, int i8, int i9) {
        m7000b();
        Method method = f5562a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
    }

    /* renamed from: g */
    public void mo6972g(View view, float f6) {
        throw null;
    }

    /* renamed from: h */
    public void mo6987h(View view, int i6) {
        if (!f5565d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f5564c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f5565d = true;
        }
        Field field = f5564c;
        if (field != null) {
            try {
                f5564c.setInt(view, i6 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* renamed from: i */
    public void mo6976i(View view, Matrix matrix) {
        throw null;
    }

    /* renamed from: j */
    public void mo6977j(View view, Matrix matrix) {
        throw null;
    }
}
