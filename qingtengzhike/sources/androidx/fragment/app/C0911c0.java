package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0970a0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0985i;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import p065j0.AbstractC2585a;
import p065j0.C2588d;
import p114q0.C3277c;
import p114q0.C3278d;
import p114q0.InterfaceC3279e;

/* renamed from: androidx.fragment.app.c0 */
/* loaded from: classes.dex */
class C0911c0 implements InterfaceC0985i, InterfaceC3279e, InterfaceC0984h0 {

    /* renamed from: c */
    private final Fragment f4075c;

    /* renamed from: f */
    private final C0982g0 f4076f;

    /* renamed from: g */
    private C0976d0.b f4077g;

    /* renamed from: h */
    private C0993o f4078h = null;

    /* renamed from: i */
    private C3278d f4079i = null;

    C0911c0(Fragment fragment, C0982g0 c0982g0) {
        this.f4075c = fragment;
        this.f4076f = c0982g0;
    }

    @Override // androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public Lifecycle mo200a() {
        m4964e();
        return this.f4078h;
    }

    /* renamed from: b */
    void m4963b(Lifecycle.Event event) {
        this.f4078h.m5319h(event);
    }

    @Override // p114q0.InterfaceC3279e
    /* renamed from: d */
    public C3277c mo202d() {
        m4964e();
        return this.f4079i.m16561b();
    }

    /* renamed from: e */
    void m4964e() {
        if (this.f4078h == null) {
            this.f4078h = new C0993o(this);
            C3278d m16560a = C3278d.m16560a(this);
            this.f4079i = m16560a;
            m16560a.m16562c();
            SavedStateHandleSupport.m5257c(this);
        }
    }

    /* renamed from: f */
    boolean m4965f() {
        return this.f4078h != null;
    }

    /* renamed from: g */
    void m4966g(Bundle bundle) {
        this.f4079i.m16563d(bundle);
    }

    /* renamed from: h */
    void m4967h(Bundle bundle) {
        this.f4079i.m16564e(bundle);
    }

    /* renamed from: i */
    void m4968i(Lifecycle.State state) {
        this.f4078h.m5321o(state);
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: m */
    public C0976d0.b mo208m() {
        Application application;
        C0976d0.b mo208m = this.f4075c.mo208m();
        if (!mo208m.equals(this.f4075c.f3790Z)) {
            this.f4077g = mo208m;
            return mo208m;
        }
        if (this.f4077g == null) {
            Context applicationContext = this.f4075c.m4647q1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f4077g = new C0970a0(application, this, this.f4075c.m4640o());
        }
        return this.f4077g;
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: n */
    public AbstractC2585a mo209n() {
        Application application;
        Context applicationContext = this.f4075c.m4647q1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C2588d c2588d = new C2588d();
        if (application != null) {
            c2588d.m13768c(C0976d0.a.f4349g, application);
        }
        c2588d.m13768c(SavedStateHandleSupport.f4312a, this);
        c2588d.m13768c(SavedStateHandleSupport.f4313b, this);
        if (this.f4075c.m4640o() != null) {
            c2588d.m13768c(SavedStateHandleSupport.f4314c, this.f4075c.m4640o());
        }
        return c2588d;
    }

    @Override // androidx.lifecycle.InterfaceC0984h0
    /* renamed from: t */
    public C0982g0 mo214t() {
        m4964e();
        return this.f4076f;
    }
}
