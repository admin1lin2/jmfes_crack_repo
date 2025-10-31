package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.result.AbstractC0096c;
import androidx.activity.result.InterfaceC0097d;
import androidx.core.app.C0491r;
import androidx.core.app.C0495v;
import androidx.core.app.InterfaceC0493t;
import androidx.core.app.InterfaceC0494u;
import androidx.core.content.InterfaceC0506e;
import androidx.core.content.InterfaceC0507f;
import androidx.core.util.InterfaceC0615a;
import androidx.core.view.C0777w;
import androidx.core.view.InterfaceC0723l0;
import androidx.core.view.InterfaceC0772v;
import androidx.lifecycle.C0970a0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0986i0;
import androidx.lifecycle.C0988j0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0985i;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleSupport;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.C0000a;
import p000a.InterfaceC0001b;
import p065j0.AbstractC2585a;
import p065j0.C2588d;
import p114q0.C3277c;
import p114q0.C3278d;
import p114q0.C3280f;
import p114q0.InterfaceC3279e;
import p126s0.C3313b;

/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements InterfaceC0984h0, InterfaceC0985i, InterfaceC3279e, InterfaceC0089h, InterfaceC0097d, InterfaceC0506e, InterfaceC0507f, InterfaceC0493t, InterfaceC0494u, InterfaceC0772v {

    /* renamed from: g */
    final C0000a f176g = new C0000a();

    /* renamed from: h */
    private final C0777w f177h = new C0777w(new Runnable() { // from class: androidx.activity.b
        @Override // java.lang.Runnable
        public final void run() {
            ComponentActivity.this.m198I();
        }
    });

    /* renamed from: i */
    private final C0993o f178i = new C0993o(this);

    /* renamed from: j */
    final C3278d f179j;

    /* renamed from: k */
    private C0982g0 f180k;

    /* renamed from: l */
    private C0976d0.b f181l;

    /* renamed from: m */
    private final OnBackPressedDispatcher f182m;

    /* renamed from: n */
    private int f183n;

    /* renamed from: o */
    private final AtomicInteger f184o;

    /* renamed from: p */
    private final AbstractC0096c f185p;

    /* renamed from: q */
    private final CopyOnWriteArrayList<InterfaceC0615a<Configuration>> f186q;

    /* renamed from: r */
    private final CopyOnWriteArrayList<InterfaceC0615a<Integer>> f187r;

    /* renamed from: s */
    private final CopyOnWriteArrayList<InterfaceC0615a<Intent>> f188s;

    /* renamed from: t */
    private final CopyOnWriteArrayList<InterfaceC0615a<C0491r>> f189t;

    /* renamed from: u */
    private final CopyOnWriteArrayList<InterfaceC0615a<C0495v>> f190u;

    /* renamed from: androidx.activity.ComponentActivity$a */
    class RunnableC0077a implements Runnable {
        RunnableC0077a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e6) {
                if (!TextUtils.equals(e6.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e6;
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    class C0078b extends AbstractC0096c {
        C0078b() {
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$c */
    static class C0079c {
        /* renamed from: a */
        static void m218a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$d */
    static final class C0080d {

        /* renamed from: a */
        Object f196a;

        /* renamed from: b */
        C0982g0 f197b;

        C0080d() {
        }
    }

    public ComponentActivity() {
        C3278d m16560a = C3278d.m16560a(this);
        this.f179j = m16560a;
        this.f182m = new OnBackPressedDispatcher(new RunnableC0077a());
        this.f184o = new AtomicInteger();
        this.f185p = new C0078b();
        this.f186q = new CopyOnWriteArrayList<>();
        this.f187r = new CopyOnWriteArrayList<>();
        this.f188s = new CopyOnWriteArrayList<>();
        this.f189t = new CopyOnWriteArrayList<>();
        this.f190u = new CopyOnWriteArrayList<>();
        if (mo200a() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i6 = Build.VERSION.SDK_INT;
        mo200a().mo5221a(new InterfaceC0990l() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        C0079c.m218a(peekDecorView);
                    }
                }
            }
        });
        mo200a().mo5221a(new InterfaceC0990l() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ComponentActivity.this.f176g.m1b();
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.mo214t().m5301a();
                }
            }
        });
        mo200a().mo5221a(new InterfaceC0990l() { // from class: androidx.activity.ComponentActivity.5
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                ComponentActivity.this.m197G();
                ComponentActivity.this.mo200a().mo5223c(this);
            }
        });
        m16560a.m16562c();
        SavedStateHandleSupport.m5257c(this);
        if (i6 <= 23) {
            mo200a().mo5221a(new ImmLeaksCleaner(this));
        }
        mo202d().m16558h("android:support:activity-result", new C3277c.c() { // from class: androidx.activity.c
            @Override // p114q0.C3277c.c
            /* renamed from: a */
            public final Bundle mo223a() {
                Bundle m193J;
                m193J = ComponentActivity.this.m193J();
                return m193J;
            }
        });
        m195E(new InterfaceC0001b() { // from class: androidx.activity.d
            @Override // p000a.InterfaceC0001b
            /* renamed from: a */
            public final void mo3a(Context context) {
                ComponentActivity.this.m194K(context);
            }
        });
    }

    /* renamed from: H */
    private void m192H() {
        C0986i0.m5306a(getWindow().getDecorView(), this);
        C0988j0.m5307a(getWindow().getDecorView(), this);
        C3280f.m16566a(getWindow().getDecorView(), this);
        C0091j.m234a(getWindow().getDecorView(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ Bundle m193J() {
        Bundle bundle = new Bundle();
        this.f185p.m250f(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void m194K(Context context) {
        Bundle m16553b = mo202d().m16553b("android:support:activity-result");
        if (m16553b != null) {
            this.f185p.m249e(m16553b);
        }
    }

    /* renamed from: E */
    public final void m195E(InterfaceC0001b interfaceC0001b) {
        this.f176g.m0a(interfaceC0001b);
    }

    /* renamed from: F */
    public final void m196F(InterfaceC0615a<Intent> interfaceC0615a) {
        this.f188s.add(interfaceC0615a);
    }

    /* renamed from: G */
    void m197G() {
        if (this.f180k == null) {
            C0080d c0080d = (C0080d) getLastNonConfigurationInstance();
            if (c0080d != null) {
                this.f180k = c0080d.f197b;
            }
            if (this.f180k == null) {
                this.f180k = new C0982g0();
            }
        }
    }

    /* renamed from: I */
    public void m198I() {
        invalidateOptionsMenu();
    }

    @Deprecated
    /* renamed from: L */
    public Object m199L() {
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public Lifecycle mo200a() {
        return this.f178i;
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        m192H();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.InterfaceC0089h
    /* renamed from: c */
    public final OnBackPressedDispatcher mo201c() {
        return this.f182m;
    }

    @Override // p114q0.InterfaceC3279e
    /* renamed from: d */
    public final C3277c mo202d() {
        return this.f179j.m16561b();
    }

    @Override // androidx.core.view.InterfaceC0772v
    /* renamed from: e */
    public void mo203e(InterfaceC0723l0 interfaceC0723l0) {
        this.f177h.m4086f(interfaceC0723l0);
    }

    @Override // androidx.core.content.InterfaceC0506e
    /* renamed from: g */
    public final void mo204g(InterfaceC0615a<Configuration> interfaceC0615a) {
        this.f186q.add(interfaceC0615a);
    }

    @Override // androidx.core.app.InterfaceC0494u
    /* renamed from: j */
    public final void mo205j(InterfaceC0615a<C0495v> interfaceC0615a) {
        this.f190u.remove(interfaceC0615a);
    }

    @Override // androidx.core.content.InterfaceC0507f
    /* renamed from: k */
    public final void mo206k(InterfaceC0615a<Integer> interfaceC0615a) {
        this.f187r.remove(interfaceC0615a);
    }

    @Override // androidx.core.content.InterfaceC0507f
    /* renamed from: l */
    public final void mo207l(InterfaceC0615a<Integer> interfaceC0615a) {
        this.f187r.add(interfaceC0615a);
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: m */
    public C0976d0.b mo208m() {
        if (this.f181l == null) {
            this.f181l = new C0970a0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.f181l;
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: n */
    public AbstractC2585a mo209n() {
        C2588d c2588d = new C2588d();
        if (getApplication() != null) {
            c2588d.m13768c(C0976d0.a.f4349g, getApplication());
        }
        c2588d.m13768c(SavedStateHandleSupport.f4312a, this);
        c2588d.m13768c(SavedStateHandleSupport.f4313b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c2588d.m13768c(SavedStateHandleSupport.f4314c, getIntent().getExtras());
        }
        return c2588d;
    }

    @Override // androidx.core.app.InterfaceC0494u
    /* renamed from: o */
    public final void mo210o(InterfaceC0615a<C0495v> interfaceC0615a) {
        this.f190u.add(interfaceC0615a);
    }

    @Override // android.app.Activity
    @Deprecated
    protected void onActivityResult(int i6, int i7, Intent intent) {
        if (this.f185p.m248b(i6, i7, intent)) {
            return;
        }
        super.onActivityResult(i6, i7, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f182m.m222c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC0615a<Configuration>> it = this.f186q.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f179j.m16563d(bundle);
        this.f176g.m2c(this);
        super.onCreate(bundle);
        ReportFragment.m5247g(this);
        int i6 = this.f183n;
        if (i6 != 0) {
            setContentView(i6);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i6, Menu menu) {
        if (i6 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i6, menu);
        this.f177h.m4082b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 0) {
            return this.f177h.m4084d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5) {
        Iterator<InterfaceC0615a<C0491r>> it = this.f189t.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0491r(z5));
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5, Configuration configuration) {
        Iterator<InterfaceC0615a<C0491r>> it = this.f189t.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0491r(z5, configuration));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC0615a<Intent>> it = this.f188s.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i6, Menu menu) {
        this.f177h.m4083c(menu);
        super.onPanelClosed(i6, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5) {
        Iterator<InterfaceC0615a<C0495v>> it = this.f190u.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0495v(z5));
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5, Configuration configuration) {
        Iterator<InterfaceC0615a<C0495v>> it = this.f190u.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0495v(z5, configuration));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i6, View view, Menu menu) {
        if (i6 != 0) {
            return true;
        }
        super.onPreparePanel(i6, view, menu);
        this.f177h.m4085e(menu);
        return true;
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        if (this.f185p.m248b(i6, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0080d c0080d;
        Object m199L = m199L();
        C0982g0 c0982g0 = this.f180k;
        if (c0982g0 == null && (c0080d = (C0080d) getLastNonConfigurationInstance()) != null) {
            c0982g0 = c0080d.f197b;
        }
        if (c0982g0 == null && m199L == null) {
            return null;
        }
        C0080d c0080d2 = new C0080d();
        c0080d2.f196a = m199L;
        c0080d2.f197b = c0982g0;
        return c0080d2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        Lifecycle mo200a = mo200a();
        if (mo200a instanceof C0993o) {
            ((C0993o) mo200a).m5321o(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f179j.m16564e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        Iterator<InterfaceC0615a<Integer>> it = this.f187r.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i6));
        }
    }

    @Override // androidx.core.view.InterfaceC0772v
    /* renamed from: p */
    public void mo211p(InterfaceC0723l0 interfaceC0723l0) {
        this.f177h.m4081a(interfaceC0723l0);
    }

    @Override // androidx.activity.result.InterfaceC0097d
    /* renamed from: q */
    public final AbstractC0096c mo212q() {
        return this.f185p;
    }

    @Override // androidx.core.app.InterfaceC0493t
    /* renamed from: r */
    public final void mo213r(InterfaceC0615a<C0491r> interfaceC0615a) {
        this.f189t.add(interfaceC0615a);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C3313b.m16655d()) {
                C3313b.m16652a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
        } finally {
            C3313b.m16653b();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i6) {
        m192H();
        super.setContentView(i6);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        m192H();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        m192H();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i6) {
        super.startActivityForResult(intent, i6);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i6, Bundle bundle) {
        super.startActivityForResult(intent, i6, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9) {
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
    }

    @Override // androidx.lifecycle.InterfaceC0984h0
    /* renamed from: t */
    public C0982g0 mo214t() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m197G();
        return this.f180k;
    }

    @Override // androidx.core.app.InterfaceC0493t
    /* renamed from: u */
    public final void mo215u(InterfaceC0615a<C0491r> interfaceC0615a) {
        this.f189t.remove(interfaceC0615a);
    }

    @Override // androidx.core.content.InterfaceC0506e
    /* renamed from: w */
    public final void mo216w(InterfaceC0615a<Configuration> interfaceC0615a) {
        this.f186q.remove(interfaceC0615a);
    }
}
