package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.C2641b;
import kotlin.jvm.internal.C2706h;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;
import p114q0.C3277c;

/* loaded from: classes.dex */
public final class SavedStateHandlesProvider implements C3277c.c {

    /* renamed from: a */
    private final C3277c f4315a;

    /* renamed from: b */
    private boolean f4316b;

    /* renamed from: c */
    private Bundle f4317c;

    /* renamed from: d */
    private final InterfaceC2445d f4318d;

    public SavedStateHandlesProvider(C3277c savedStateRegistry, final InterfaceC0984h0 viewModelStoreOwner) {
        InterfaceC2445d m13972a;
        C2706h.m14205f(savedStateRegistry, "savedStateRegistry");
        C2706h.m14205f(viewModelStoreOwner, "viewModelStoreOwner");
        this.f4315a = savedStateRegistry;
        m13972a = C2641b.m13972a(new InterfaceC3020a<C1004z>() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final C1004z invoke() {
                return SavedStateHandleSupport.m5259e(InterfaceC0984h0.this);
            }
        });
        this.f4318d = m13972a;
    }

    /* renamed from: c */
    private final C1004z m5260c() {
        return (C1004z) this.f4318d.getValue();
    }

    @Override // p114q0.C3277c.c
    /* renamed from: a */
    public Bundle mo223a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4317c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, C1003y> entry : m5260c().m5348g().entrySet()) {
            String key = entry.getKey();
            Bundle mo223a = entry.getValue().m5344d().mo223a();
            if (!C2706h.m14200a(mo223a, Bundle.EMPTY)) {
                bundle.putBundle(key, mo223a);
            }
        }
        this.f4316b = false;
        return bundle;
    }

    /* renamed from: b */
    public final Bundle m5261b(String key) {
        C2706h.m14205f(key, "key");
        m5262d();
        Bundle bundle = this.f4317c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f4317c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f4317c;
        boolean z5 = false;
        if (bundle4 != null && bundle4.isEmpty()) {
            z5 = true;
        }
        if (z5) {
            this.f4317c = null;
        }
        return bundle2;
    }

    /* renamed from: d */
    public final void m5262d() {
        if (this.f4316b) {
            return;
        }
        this.f4317c = this.f4315a.m16553b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.f4316b = true;
        m5260c();
    }
}
