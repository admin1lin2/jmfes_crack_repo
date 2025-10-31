package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements InterfaceC0990l {

    /* renamed from: c */
    private final InterfaceC0983h[] f4266c;

    CompositeGeneratedAdaptersObserver(InterfaceC0983h[] interfaceC0983hArr) {
        this.f4266c = interfaceC0983hArr;
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        C0996r c0996r = new C0996r();
        for (InterfaceC0983h interfaceC0983h : this.f4266c) {
            interfaceC0983h.m5305a(interfaceC0992n, event, false, c0996r);
        }
        for (InterfaceC0983h interfaceC0983h2 : this.f4266c) {
            interfaceC0983h2.m5305a(interfaceC0992n, event, true, c0996r);
        }
    }
}
