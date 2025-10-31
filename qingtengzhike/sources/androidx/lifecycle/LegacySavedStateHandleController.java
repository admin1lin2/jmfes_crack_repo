package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
class LegacySavedStateHandleController {

    /* renamed from: androidx.lifecycle.LegacySavedStateHandleController$a */
    static final class C0957a implements C3277c.a {
        C0957a() {
        }

        @Override // p114q0.C3277c.a
        /* renamed from: a */
        public void mo5220a(InterfaceC3279e interfaceC3279e) {
            if (!(interfaceC3279e instanceof InterfaceC0984h0)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            C0982g0 mo214t = ((InterfaceC0984h0) interfaceC3279e).mo214t();
            C3277c mo202d = interfaceC3279e.mo202d();
            Iterator<String> it = mo214t.m5303c().iterator();
            while (it.hasNext()) {
                LegacySavedStateHandleController.m5217a(mo214t.m5302b(it.next()), mo202d, interfaceC3279e.mo200a());
            }
            if (mo214t.m5303c().isEmpty()) {
                return;
            }
            mo202d.m16559i(C0957a.class);
        }
    }

    /* renamed from: a */
    static void m5217a(AbstractC0974c0 abstractC0974c0, C3277c c3277c, Lifecycle lifecycle) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC0974c0.m5281d("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.m5254j()) {
            return;
        }
        savedStateHandleController.m5252e(c3277c, lifecycle);
        m5219c(c3277c, lifecycle);
    }

    /* renamed from: b */
    static SavedStateHandleController m5218b(C3277c c3277c, Lifecycle lifecycle, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C1003y.m5342c(c3277c.m16553b(str), bundle));
        savedStateHandleController.m5252e(c3277c, lifecycle);
        m5219c(c3277c, lifecycle);
        return savedStateHandleController;
    }

    /* renamed from: c */
    private static void m5219c(final C3277c c3277c, final Lifecycle lifecycle) {
        Lifecycle.State mo5222b = lifecycle.mo5222b();
        if (mo5222b == Lifecycle.State.INITIALIZED || mo5222b.isAtLeast(Lifecycle.State.STARTED)) {
            c3277c.m16559i(C0957a.class);
        } else {
            lifecycle.mo5221a(new InterfaceC0990l() { // from class: androidx.lifecycle.LegacySavedStateHandleController.1
                @Override // androidx.lifecycle.InterfaceC0990l
                /* renamed from: d */
                public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        Lifecycle.this.mo5223c(this);
                        c3277c.m16559i(C0957a.class);
                    }
                }
            });
        }
    }
}
