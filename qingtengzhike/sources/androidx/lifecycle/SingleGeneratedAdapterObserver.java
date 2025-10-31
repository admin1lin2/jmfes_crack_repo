package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
class SingleGeneratedAdapterObserver implements InterfaceC0990l {

    /* renamed from: c */
    private final InterfaceC0983h f4319c;

    SingleGeneratedAdapterObserver(InterfaceC0983h interfaceC0983h) {
        this.f4319c = interfaceC0983h;
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        this.f4319c.m5305a(interfaceC0992n, event, false, null);
        this.f4319c.m5305a(interfaceC0992n, event, true, null);
    }
}
