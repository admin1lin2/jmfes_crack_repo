package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.core.view.s */
/* loaded from: classes.dex */
public class C0757s {

    /* renamed from: a */
    private static boolean f3496a = false;

    /* renamed from: b */
    private static Method f3497b = null;

    /* renamed from: c */
    private static boolean f3498c = false;

    /* renamed from: d */
    private static Field f3499d;

    /* renamed from: androidx.core.view.s$a */
    public interface a {
        /* renamed from: f */
        boolean mo474f(KeyEvent keyEvent);
    }

    /* renamed from: a */
    private static boolean m4047a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f3496a) {
            try {
                f3497b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f3496a = true;
        }
        Method method = f3497b;
        if (method != null) {
            try {
                Object invoke = method.invoke(actionBar, keyEvent);
                if (invoke == null) {
                    return false;
                }
                return ((Boolean) invoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m4048b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m4047a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C0664b1.m3615j(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: c */
    private static boolean m4049c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener m4052f = m4052f(dialog);
        if (m4052f != null && m4052f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C0664b1.m3615j(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* renamed from: d */
    public static boolean m4050d(View view, KeyEvent keyEvent) {
        return C0664b1.m3617k(view, keyEvent);
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: e */
    public static boolean m4051e(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? aVar.mo474f(keyEvent) : callback instanceof Activity ? m4048b((Activity) callback, keyEvent) : callback instanceof Dialog ? m4049c((Dialog) callback, keyEvent) : (view != null && C0664b1.m3615j(view, keyEvent)) || aVar.mo474f(keyEvent);
    }

    /* renamed from: f */
    private static DialogInterface.OnKeyListener m4052f(Dialog dialog) {
        if (!f3498c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f3499d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3498c = true;
        }
        Field field = f3499d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
