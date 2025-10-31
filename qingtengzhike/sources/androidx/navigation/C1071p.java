package androidx.navigation;

import android.annotation.SuppressLint;
import androidx.navigation.Navigator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.C2644a0;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

@SuppressLint({"TypeParameterUnusedInFormals"})
/* renamed from: androidx.navigation.p */
/* loaded from: classes.dex */
public class C1071p {

    /* renamed from: b */
    public static final a f4702b = new a(null);

    /* renamed from: c */
    private static final Map<Class<?>, String> f4703c = new LinkedHashMap();

    /* renamed from: a */
    private final Map<String, Navigator<? extends NavDestination>> f4704a = new LinkedHashMap();

    /* renamed from: androidx.navigation.p$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final String m5741a(Class<? extends Navigator<?>> navigatorClass) {
            C2706h.m14205f(navigatorClass, "navigatorClass");
            String str = (String) C1071p.f4703c.get(navigatorClass);
            if (str == null) {
                Navigator.InterfaceC1054b interfaceC1054b = (Navigator.InterfaceC1054b) navigatorClass.getAnnotation(Navigator.InterfaceC1054b.class);
                str = interfaceC1054b != null ? interfaceC1054b.value() : null;
                if (!m5742b(str)) {
                    throw new IllegalArgumentException(("No @Navigator.Name annotation found for " + navigatorClass.getSimpleName()).toString());
                }
                C1071p.f4703c.put(navigatorClass, str);
            }
            C2706h.m14202c(str);
            return str;
        }

        /* renamed from: b */
        public final boolean m5742b(String str) {
            if (str != null) {
                return str.length() > 0;
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Navigator<? extends NavDestination> m5737b(Navigator<? extends NavDestination> navigator) {
        C2706h.m14205f(navigator, "navigator");
        return m5738c(f4702b.m5741a(navigator.getClass()), navigator);
    }

    /* renamed from: c */
    public Navigator<? extends NavDestination> m5738c(String name, Navigator<? extends NavDestination> navigator) {
        C2706h.m14205f(name, "name");
        C2706h.m14205f(navigator, "navigator");
        if (!f4702b.m5742b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        Navigator<? extends NavDestination> navigator2 = this.f4704a.get(name);
        if (C2706h.m14200a(navigator2, navigator)) {
            return navigator;
        }
        boolean z5 = false;
        if (navigator2 != null && navigator2.m5610c()) {
            z5 = true;
        }
        if (!(!z5)) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + navigator2).toString());
        }
        if (!navigator.m5610c()) {
            return this.f4704a.put(name, navigator);
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    /* renamed from: d */
    public <T extends Navigator<?>> T m5739d(String name) {
        C2706h.m14205f(name, "name");
        if (!f4702b.m5742b(name)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        Navigator<? extends NavDestination> navigator = this.f4704a.get(name);
        if (navigator != null) {
            return navigator;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + name + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    /* renamed from: e */
    public final Map<String, Navigator<? extends NavDestination>> m5740e() {
        Map<String, Navigator<? extends NavDestination>> m13986i;
        m13986i = C2644a0.m13986i(this.f4704a);
        return m13986i;
    }
}
