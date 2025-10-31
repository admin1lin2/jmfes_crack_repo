package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.C0757s;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ReportFragment;
import p071k.C2613g;

/* loaded from: classes.dex */
public class ComponentActivity extends Activity implements InterfaceC0992n, C0757s.a {

    /* renamed from: c */
    private C2613g<Class<? extends C0464a>, C0464a> f3038c = new C2613g<>();

    /* renamed from: f */
    private C0993o f3039f = new C0993o(this);

    @Deprecated
    /* renamed from: androidx.core.app.ComponentActivity$a */
    public static class C0464a {
    }

    /* renamed from: A */
    private static boolean m2792A(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        String str = strArr[0];
        str.hashCode();
        switch (str) {
            case "--translation":
                if (Build.VERSION.SDK_INT >= 31) {
                }
                break;
            case "--contentcapture":
                if (Build.VERSION.SDK_INT >= 29) {
                }
                break;
            case "--autofill":
                if (Build.VERSION.SDK_INT >= 26) {
                }
                break;
        }
        return false;
    }

    /* renamed from: a */
    public Lifecycle mo200a() {
        return this.f3039f;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C0757s.m4050d(decorView, keyEvent)) {
            return C0757s.m4051e(this, decorView, this, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        View decorView = getWindow().getDecorView();
        if (decorView == null || !C0757s.m4050d(decorView, keyEvent)) {
            return super.dispatchKeyShortcutEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.core.view.C0757s.a
    /* renamed from: f */
    public boolean mo474f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    @SuppressLint({"RestrictedApi"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReportFragment.m5247g(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        this.f3039f.m5320j(Lifecycle.State.CREATED);
        super.onSaveInstanceState(bundle);
    }

    @Deprecated
    /* renamed from: x */
    public <T extends C0464a> T m2793x(Class<T> cls) {
        return (T) this.f3038c.get(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: y */
    public void m2794y(C0464a c0464a) {
        this.f3038c.put(c0464a.getClass(), c0464a);
    }

    /* renamed from: z */
    protected final boolean m2795z(String[] strArr) {
        return !m2792A(strArr);
    }
}
