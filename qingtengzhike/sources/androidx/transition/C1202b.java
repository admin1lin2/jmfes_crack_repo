package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.b */
/* loaded from: classes.dex */
class C1202b {

    /* renamed from: a */
    private static Method f5515a;

    /* renamed from: b */
    private static Method f5516b;

    /* renamed from: c */
    private static boolean f5517c;

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* renamed from: a */
    static void m6952a(Canvas canvas, boolean z5) {
        Method method;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            if (z5) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (i6 == 28) {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
        if (!f5517c) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                f5515a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                f5516b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f5517c = true;
        }
        if (z5) {
            try {
                Method method2 = f5515a;
                if (method2 != null) {
                    method2.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
        if (z5 || (method = f5516b) == null) {
            return;
        }
        method.invoke(canvas, new Object[0]);
    }
}
