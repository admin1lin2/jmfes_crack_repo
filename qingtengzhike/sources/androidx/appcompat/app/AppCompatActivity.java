package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.AbstractC0148b;
import androidx.appcompat.widget.C0348v2;
import androidx.core.app.C0475b;
import androidx.core.app.C0492s;
import androidx.core.app.C0497x;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C0986i0;
import androidx.lifecycle.C0988j0;
import p000a.InterfaceC0001b;
import p114q0.C3277c;
import p114q0.C3280f;

/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements InterfaceC0132c, C0497x.a {

    /* renamed from: A */
    private AbstractC0133d f359A;

    /* renamed from: B */
    private Resources f360B;

    /* renamed from: androidx.appcompat.app.AppCompatActivity$a */
    class C0108a implements C3277c.c {
        C0108a() {
        }

        @Override // p114q0.C3277c.c
        /* renamed from: a */
        public Bundle mo223a() {
            Bundle bundle = new Bundle();
            AppCompatActivity.this.m310b0().mo402v(bundle);
            return bundle;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatActivity$b */
    class C0109b implements InterfaceC0001b {
        C0109b() {
        }

        @Override // p000a.InterfaceC0001b
        /* renamed from: a */
        public void mo3a(Context context) {
            AbstractC0133d m310b0 = AppCompatActivity.this.m310b0();
            m310b0.mo390o();
            m310b0.mo396r(AppCompatActivity.this.mo202d().m16553b("androidx:appcompat"));
        }
    }

    public AppCompatActivity() {
        m308e0();
    }

    /* renamed from: H */
    private void m307H() {
        C0986i0.m5306a(getWindow().getDecorView(), this);
        C0988j0.m5307a(getWindow().getDecorView(), this);
        C3280f.m16566a(getWindow().getDecorView(), this);
    }

    /* renamed from: e0 */
    private void m308e0() {
        mo202d().m16558h("androidx:appcompat", new C0108a());
        m195E(new C0109b());
    }

    /* renamed from: k0 */
    private boolean m309k0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m307H();
        m310b0().mo379d(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(m310b0().mo381f(context));
    }

    /* renamed from: b0 */
    public AbstractC0133d m310b0() {
        if (this.f359A == null) {
            this.f359A = AbstractC0133d.m463g(this, this);
        }
        return this.f359A;
    }

    /* renamed from: c0 */
    public InterfaceC0130a m311c0() {
        return m310b0().mo385k();
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar m312d0 = m312d0();
        if (getWindow().hasFeature(0)) {
            if (m312d0 == null || !m312d0.m254g()) {
                super.closeOptionsMenu();
            }
        }
    }

    /* renamed from: d0 */
    public ActionBar m312d0() {
        return m310b0().mo388n();
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ActionBar m312d0 = m312d0();
        if (keyCode == 82 && m312d0 != null && m312d0.m263p(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: f0 */
    public void m313f0(C0497x c0497x) {
        c0497x.m2878c(this);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i6) {
        return (T) m310b0().mo384i(i6);
    }

    /* renamed from: g0 */
    protected void m314g0(int i6) {
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return m310b0().mo387m();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f360B == null && C0348v2.m1476c()) {
            this.f360B = new C0348v2(this, super.getResources());
        }
        Resources resources = this.f360B;
        return resources == null ? super.getResources() : resources;
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: h */
    public void mo315h(AbstractC0148b abstractC0148b) {
    }

    /* renamed from: h0 */
    public void m316h0(C0497x c0497x) {
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: i */
    public void mo317i(AbstractC0148b abstractC0148b) {
    }

    @Deprecated
    /* renamed from: i0 */
    public void m318i0() {
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        m310b0().mo392p();
    }

    /* renamed from: j0 */
    public boolean m319j0() {
        Intent mo322s = mo322s();
        if (mo322s == null) {
            return false;
        }
        if (!m321m0(mo322s)) {
            m320l0(mo322s);
            return true;
        }
        C0497x m2875e = C0497x.m2875e(this);
        m313f0(m2875e);
        m316h0(m2875e);
        m2875e.m2880f();
        try {
            C0475b.m2816m(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* renamed from: l0 */
    public void m320l0(Intent intent) {
        C0492s.m2869e(this, intent);
    }

    /* renamed from: m0 */
    public boolean m321m0(Intent intent) {
        return C0492s.m2870f(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m310b0().mo394q(configuration);
        if (this.f360B != null) {
            this.f360B.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        m318i0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m310b0().mo397s();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (m309k0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        ActionBar m312d0 = m312d0();
        if (menuItem.getItemId() != 16908332 || m312d0 == null || (m312d0.mo257j() & 4) == 0) {
            return false;
        }
        return m319j0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i6, Menu menu) {
        return super.onMenuOpened(i6, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i6, Menu menu) {
        super.onPanelClosed(i6, menu);
    }

    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m310b0().mo399t(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        m310b0().mo401u();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        m310b0().mo404w();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        m310b0().mo406x();
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence, int i6) {
        super.onTitleChanged(charSequence, i6);
        m310b0().mo361F(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar m312d0 = m312d0();
        if (getWindow().hasFeature(0)) {
            if (m312d0 == null || !m312d0.m264q()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.C0497x.a
    /* renamed from: s */
    public Intent mo322s() {
        return C0492s.m2865a(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i6) {
        m307H();
        m310b0().mo356B(i6);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m307H();
        m310b0().mo357C(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m307H();
        m310b0().mo358D(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        super.setTheme(i6);
        m310b0().mo359E(i6);
    }

    @Override // androidx.appcompat.app.InterfaceC0132c
    /* renamed from: v */
    public AbstractC0148b mo323v(AbstractC0148b.a aVar) {
        return null;
    }
}
