package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import p114q0.C3277c;

/* loaded from: classes.dex */
final class SavedStateHandleController implements InterfaceC0990l {

    /* renamed from: c */
    private final String f4309c;

    /* renamed from: f */
    private boolean f4310f = false;

    /* renamed from: g */
    private final C1003y f4311g;

    SavedStateHandleController(String str, C1003y c1003y) {
        this.f4309c = str;
        this.f4311g = c1003y;
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f4310f = false;
            interfaceC0992n.mo200a().mo5223c(this);
        }
    }

    /* renamed from: e */
    void m5252e(C3277c c3277c, Lifecycle lifecycle) {
        if (this.f4310f) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f4310f = true;
        lifecycle.mo5221a(this);
        c3277c.m16558h(this.f4309c, this.f4311g.m5344d());
    }

    /* renamed from: i */
    C1003y m5253i() {
        return this.f4311g;
    }

    /* renamed from: j */
    boolean m5254j() {
        return this.f4310f;
    }
}
