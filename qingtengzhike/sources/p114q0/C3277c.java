package p114q0;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p057i.C2519b;

@SuppressLint({"RestrictedApi"})
/* renamed from: q0.c */
/* loaded from: classes.dex */
public final class C3277c {

    /* renamed from: g */
    private static final b f14093g = new b(null);

    /* renamed from: b */
    private boolean f14095b;

    /* renamed from: c */
    private Bundle f14096c;

    /* renamed from: d */
    private boolean f14097d;

    /* renamed from: e */
    private Recreator.C1133b f14098e;

    /* renamed from: a */
    private final C2519b<String, c> f14094a = new C2519b<>();

    /* renamed from: f */
    private boolean f14099f = true;

    /* renamed from: q0.c$a */
    public interface a {
        /* renamed from: a */
        void mo5220a(InterfaceC3279e interfaceC3279e);
    }

    /* renamed from: q0.c$b */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: q0.c$c */
    public interface c {
        /* renamed from: a */
        Bundle mo223a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m16552d(C3277c this$0, InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        boolean z5;
        C2706h.m14205f(this$0, "this$0");
        C2706h.m14205f(interfaceC0992n, "<anonymous parameter 0>");
        C2706h.m14205f(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            z5 = true;
        } else if (event != Lifecycle.Event.ON_STOP) {
            return;
        } else {
            z5 = false;
        }
        this$0.f14099f = z5;
    }

    /* renamed from: b */
    public final Bundle m16553b(String key) {
        C2706h.m14205f(key, "key");
        if (!this.f14097d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f14096c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f14096c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f14096c;
        boolean z5 = false;
        if (bundle4 != null && !bundle4.isEmpty()) {
            z5 = true;
        }
        if (!z5) {
            this.f14096c = null;
        }
        return bundle2;
    }

    /* renamed from: c */
    public final c m16554c(String key) {
        C2706h.m14205f(key, "key");
        Iterator<Map.Entry<String, c>> it = this.f14094a.iterator();
        while (it.hasNext()) {
            Map.Entry<String, c> components = it.next();
            C2706h.m14204e(components, "components");
            String key2 = components.getKey();
            c value = components.getValue();
            if (C2706h.m14200a(key2, key)) {
                return value;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m16555e(Lifecycle lifecycle) {
        C2706h.m14205f(lifecycle, "lifecycle");
        if (!(!this.f14095b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.mo5221a(new InterfaceC0990l() { // from class: q0.b
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public final void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                C3277c.m16552d(C3277c.this, interfaceC0992n, event);
            }
        });
        this.f14095b = true;
    }

    /* renamed from: f */
    public final void m16556f(Bundle bundle) {
        if (!this.f14095b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.f14097d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.f14096c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f14097d = true;
    }

    /* renamed from: g */
    public final void m16557g(Bundle outBundle) {
        C2706h.m14205f(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f14096c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        C2519b<String, c>.d m13405c = this.f14094a.m13405c();
        C2706h.m14204e(m13405c, "this.components.iteratorWithAdditions()");
        while (m13405c.hasNext()) {
            Map.Entry next = m13405c.next();
            bundle.putBundle((String) next.getKey(), ((c) next.getValue()).mo223a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    /* renamed from: h */
    public final void m16558h(String key, c provider) {
        C2706h.m14205f(key, "key");
        C2706h.m14205f(provider, "provider");
        if (!(this.f14094a.mo13401f(key, provider) == null)) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    /* renamed from: i */
    public final void m16559i(Class<? extends a> clazz) {
        C2706h.m14205f(clazz, "clazz");
        if (!this.f14099f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.C1133b c1133b = this.f14098e;
        if (c1133b == null) {
            c1133b = new Recreator.C1133b(this);
        }
        this.f14098e = c1133b;
        try {
            clazz.getDeclaredConstructor(new Class[0]);
            Recreator.C1133b c1133b2 = this.f14098e;
            if (c1133b2 != null) {
                String name = clazz.getName();
                C2706h.m14204e(name, "clazz.name");
                c1133b2.m6681b(name);
            }
        } catch (NoSuchMethodException e6) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
        }
    }
}
