package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements InterfaceC0990l {

    /* renamed from: c */
    private final SavedStateHandlesProvider f4308c;

    public SavedStateHandleAttacher(SavedStateHandlesProvider provider) {
        C2706h.m14205f(provider, "provider");
        this.f4308c = provider;
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n source, Lifecycle.Event event) {
        C2706h.m14205f(source, "source");
        C2706h.m14205f(event, "event");
        if (event == Lifecycle.Event.ON_CREATE) {
            source.mo200a().mo5223c(this);
            this.f4308c.m5262d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
