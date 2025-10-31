package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p114q0.C3277c;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
public final class Recreator implements InterfaceC0990l {

    /* renamed from: f */
    public static final C1132a f5200f = new C1132a(null);

    /* renamed from: c */
    private final InterfaceC3279e f5201c;

    /* renamed from: androidx.savedstate.Recreator$a */
    public static final class C1132a {
        private C1132a() {
        }

        public /* synthetic */ C1132a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: androidx.savedstate.Recreator$b */
    public static final class C1133b implements C3277c.c {

        /* renamed from: a */
        private final Set<String> f5202a;

        public C1133b(C3277c registry) {
            C2706h.m14205f(registry, "registry");
            this.f5202a = new LinkedHashSet();
            registry.m16558h("androidx.savedstate.Restarter", this);
        }

        @Override // p114q0.C3277c.c
        /* renamed from: a */
        public Bundle mo223a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f5202a));
            return bundle;
        }

        /* renamed from: b */
        public final void m6681b(String className) {
            C2706h.m14205f(className, "className");
            this.f5202a.add(className);
        }
    }

    public Recreator(InterfaceC3279e owner) {
        C2706h.m14205f(owner, "owner");
        this.f5201c = owner;
    }

    /* renamed from: e */
    private final void m6680e(String str) {
        try {
            Class<? extends U> asSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(C3277c.a.class);
            C2706h.m14204e(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    Object newInstance = declaredConstructor.newInstance(new Object[0]);
                    C2706h.m14204e(newInstance, "{\n                constr…wInstance()\n            }");
                    ((C3277c.a) newInstance).mo5220a(this.f5201c);
                } catch (Exception e6) {
                    throw new RuntimeException("Failed to instantiate " + str, e6);
                }
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
            }
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException("Class " + str + " wasn't found", e8);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0990l
    /* renamed from: d */
    public void mo217d(InterfaceC0992n source, Lifecycle.Event event) {
        C2706h.m14205f(source, "source");
        C2706h.m14205f(event, "event");
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.mo200a().mo5223c(this);
        Bundle m16553b = this.f5201c.mo202d().m16553b("androidx.savedstate.Restarter");
        if (m16553b == null) {
            return;
        }
        ArrayList<String> stringArrayList = m16553b.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            m6680e(it.next());
        }
    }
}
