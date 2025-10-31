package androidx.lifecycle;

import androidx.lifecycle.C0973c;
import androidx.lifecycle.Lifecycle;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements InterfaceC0990l {

    /* renamed from: c */
    private final Object f4298c;

    /* renamed from: f */
    private final C0973c.a f4299f;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f4298c = obj;
        this.f4299f = C0973c.f4334c.m5274c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        this.f4299f.m5277a(interfaceC0992n, event, this.f4298c);
    }
}
