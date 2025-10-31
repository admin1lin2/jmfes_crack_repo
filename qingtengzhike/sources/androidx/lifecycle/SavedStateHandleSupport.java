package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2708j;
import p065j0.AbstractC2585a;
import p065j0.C2587c;
import p097n4.InterfaceC3031l;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
public final class SavedStateHandleSupport {

    /* renamed from: a */
    public static final AbstractC2585a.b<InterfaceC3279e> f4312a = new C0966b();

    /* renamed from: b */
    public static final AbstractC2585a.b<InterfaceC0984h0> f4313b = new C0967c();

    /* renamed from: c */
    public static final AbstractC2585a.b<Bundle> f4314c = new C0965a();

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$a */
    public static final class C0965a implements AbstractC2585a.b<Bundle> {
        C0965a() {
        }
    }

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$b */
    public static final class C0966b implements AbstractC2585a.b<InterfaceC3279e> {
        C0966b() {
        }
    }

    /* renamed from: androidx.lifecycle.SavedStateHandleSupport$c */
    public static final class C0967c implements AbstractC2585a.b<InterfaceC0984h0> {
        C0967c() {
        }
    }

    /* renamed from: a */
    public static final C1003y m5255a(AbstractC2585a abstractC2585a) {
        C2706h.m14205f(abstractC2585a, "<this>");
        InterfaceC3279e interfaceC3279e = (InterfaceC3279e) abstractC2585a.mo13764a(f4312a);
        if (interfaceC3279e == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC0984h0 interfaceC0984h0 = (InterfaceC0984h0) abstractC2585a.mo13764a(f4313b);
        if (interfaceC0984h0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC2585a.mo13764a(f4314c);
        String str = (String) abstractC2585a.mo13764a(C0976d0.c.f4354c);
        if (str != null) {
            return m5256b(interfaceC3279e, interfaceC0984h0, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* renamed from: b */
    private static final C1003y m5256b(InterfaceC3279e interfaceC3279e, InterfaceC0984h0 interfaceC0984h0, String str, Bundle bundle) {
        SavedStateHandlesProvider m5258d = m5258d(interfaceC3279e);
        C1004z m5259e = m5259e(interfaceC0984h0);
        C1003y c1003y = m5259e.m5348g().get(str);
        if (c1003y != null) {
            return c1003y;
        }
        C1003y m5346a = C1003y.f4383f.m5346a(m5258d.m5261b(str), bundle);
        m5259e.m5348g().put(str, m5346a);
        return m5346a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T extends InterfaceC3279e & InterfaceC0984h0> void m5257c(T t5) {
        C2706h.m14205f(t5, "<this>");
        Lifecycle.State mo5222b = t5.mo200a().mo5222b();
        C2706h.m14204e(mo5222b, "lifecycle.currentState");
        if (!(mo5222b == Lifecycle.State.INITIALIZED || mo5222b == Lifecycle.State.CREATED)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (t5.mo202d().m16554c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(t5.mo202d(), t5);
            t5.mo202d().m16558h("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            t5.mo200a().mo5221a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    /* renamed from: d */
    public static final SavedStateHandlesProvider m5258d(InterfaceC3279e interfaceC3279e) {
        C2706h.m14205f(interfaceC3279e, "<this>");
        C3277c.c m16554c = interfaceC3279e.mo202d().m16554c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        SavedStateHandlesProvider savedStateHandlesProvider = m16554c instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) m16554c : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    /* renamed from: e */
    public static final C1004z m5259e(InterfaceC0984h0 interfaceC0984h0) {
        C2706h.m14205f(interfaceC0984h0, "<this>");
        C2587c c2587c = new C2587c();
        c2587c.m13766a(C2708j.m14219b(C1004z.class), new InterfaceC3031l<AbstractC2585a, C1004z>() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @Override // p097n4.InterfaceC3031l
            public final C1004z invoke(AbstractC2585a initializer) {
                C2706h.m14205f(initializer, "$this$initializer");
                return new C1004z();
            }
        });
        return (C1004z) new C0976d0(interfaceC0984h0, c2587c.m13767b()).m5289b("androidx.lifecycle.internal.SavedStateHandlesVM", C1004z.class);
    }
}
