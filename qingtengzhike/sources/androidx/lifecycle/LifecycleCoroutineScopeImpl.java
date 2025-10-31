package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2846k1;

/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends AbstractC0987j implements InterfaceC0990l {

    /* renamed from: c */
    private final Lifecycle f4276c;

    /* renamed from: f */
    private final CoroutineContext f4277f;

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n source, Lifecycle.Event event) {
        C2706h.m14205f(source, "source");
        C2706h.m14205f(event, "event");
        if (m5225i().mo5222b().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            m5225i().mo5223c(this);
            C2846k1.m14740d(mo5224e(), null, 1, null);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC2769e0
    /* renamed from: e */
    public CoroutineContext mo5224e() {
        return this.f4277f;
    }

    /* renamed from: i */
    public Lifecycle m5225i() {
        return this.f4276c;
    }
}
