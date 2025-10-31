package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements InterfaceC0990l {

    /* renamed from: f */
    private static int f198f;

    /* renamed from: g */
    private static Field f199g;

    /* renamed from: h */
    private static Field f200h;

    /* renamed from: i */
    private static Field f201i;

    /* renamed from: c */
    private Activity f202c;

    ImmLeaksCleaner(Activity activity) {
        this.f202c = activity;
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    /* renamed from: e */
    private static void m219e() {
        try {
            f198f = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f200h = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f201i = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f199g = declaredField3;
            declaredField3.setAccessible(true);
            f198f = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f198f == 0) {
            m219e();
        }
        if (f198f == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f202c.getSystemService("input_method");
            try {
                Object obj = f199g.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f200h.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f201i.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (ClassCastException unused2) {
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
