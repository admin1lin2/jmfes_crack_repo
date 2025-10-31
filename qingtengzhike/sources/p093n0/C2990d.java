package p093n0;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.core.os.C0585d;
import androidx.fragment.app.AbstractC0937y;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.C1066k;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C2644a0;
import kotlin.collections.C2667r;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2447f;
import p041f4.C2449h;

@Navigator.InterfaceC1054b("fragment")
/* renamed from: n0.d */
/* loaded from: classes.dex */
public class C2990d extends Navigator<b> {

    /* renamed from: g */
    private static final a f13126g = new a(null);

    /* renamed from: c */
    private final Context f13127c;

    /* renamed from: d */
    private final FragmentManager f13128d;

    /* renamed from: e */
    private final int f13129e;

    /* renamed from: f */
    private final Set<String> f13130f;

    /* renamed from: n0.d$a */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: n0.d$b */
    public static class b extends NavDestination {

        /* renamed from: p */
        private String f13131p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Navigator<? extends b> fragmentNavigator) {
            super(fragmentNavigator);
            C2706h.m14205f(fragmentNavigator, "fragmentNavigator");
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            return obj != null && (obj instanceof b) && super.equals(obj) && C2706h.m14200a(this.f13131p, ((b) obj).f13131p);
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.f13131p;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: p */
        public void mo5438p(Context context, AttributeSet attrs) {
            C2706h.m14205f(context, "context");
            C2706h.m14205f(attrs, "attrs");
            super.mo5438p(context, attrs);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attrs, C2992f.FragmentNavigator);
            C2706h.m14204e(obtainAttributes, "context.resources.obtain…leable.FragmentNavigator)");
            String string = obtainAttributes.getString(C2992f.FragmentNavigator_android_name);
            if (string != null) {
                m15227w(string);
            }
            C2449h c2449h = C2449h.f11828a;
            obtainAttributes.recycle();
        }

        @Override // androidx.navigation.NavDestination
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append(" class=");
            String str = this.f13131p;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            String sb2 = sb.toString();
            C2706h.m14204e(sb2, "sb.toString()");
            return sb2;
        }

        /* renamed from: v */
        public final String m15226v() {
            String str = this.f13131p;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set".toString());
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        /* renamed from: w */
        public final b m15227w(String className) {
            C2706h.m14205f(className, "className");
            this.f13131p = className;
            return this;
        }
    }

    /* renamed from: n0.d$c */
    public static final class c implements Navigator.InterfaceC1053a {

        /* renamed from: a */
        private final LinkedHashMap<View, String> f13132a;

        /* renamed from: a */
        public final Map<View, String> m15228a() {
            Map<View, String> m13986i;
            m13986i = C2644a0.m13986i(this.f13132a);
            return m13986i;
        }
    }

    public C2990d(Context context, FragmentManager fragmentManager, int i6) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(fragmentManager, "fragmentManager");
        this.f13127c = context;
        this.f13128d = fragmentManager;
        this.f13129e = i6;
        this.f13130f = new LinkedHashSet();
    }

    /* renamed from: m */
    private final AbstractC0937y m15223m(NavBackStackEntry navBackStackEntry, C1066k c1066k) {
        b bVar = (b) navBackStackEntry.m5452i();
        Bundle m5451g = navBackStackEntry.m5451g();
        String m15226v = bVar.m15226v();
        if (m15226v.charAt(0) == '.') {
            m15226v = this.f13127c.getPackageName() + m15226v;
        }
        Fragment mo4836a = this.f13128d.m4819t0().mo4836a(this.f13127c.getClassLoader(), m15226v);
        C2706h.m14204e(mo4836a, "fragmentManager.fragment…t.classLoader, className)");
        mo4836a.m4663w1(m5451g);
        AbstractC0937y m4809o = this.f13128d.m4809o();
        C2706h.m14204e(m4809o, "fragmentManager.beginTransaction()");
        int m5658a = c1066k != null ? c1066k.m5658a() : -1;
        int m5659b = c1066k != null ? c1066k.m5659b() : -1;
        int m5660c = c1066k != null ? c1066k.m5660c() : -1;
        int m5661d = c1066k != null ? c1066k.m5661d() : -1;
        if (m5658a != -1 || m5659b != -1 || m5660c != -1 || m5661d != -1) {
            if (m5658a == -1) {
                m5658a = 0;
            }
            if (m5659b == -1) {
                m5659b = 0;
            }
            if (m5660c == -1) {
                m5660c = 0;
            }
            m4809o.m5101s(m5658a, m5659b, m5660c, m5661d != -1 ? m5661d : 0);
        }
        m4809o.m5099q(this.f13129e, mo4836a);
        m4809o.mo4898t(mo4836a);
        m4809o.m5102u(true);
        return m4809o;
    }

    /* renamed from: n */
    private final void m15224n(NavBackStackEntry navBackStackEntry, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        boolean isEmpty = m5609b().m5743b().getValue().isEmpty();
        if (c1066k != null && !isEmpty && c1066k.m5666i() && this.f13130f.remove(navBackStackEntry.m5453j())) {
            this.f13128d.m4801j1(navBackStackEntry.m5453j());
        } else {
            AbstractC0937y m15223m = m15223m(navBackStackEntry, c1066k);
            if (!isEmpty) {
                m15223m.m5096g(navBackStackEntry.m5453j());
            }
            if (interfaceC1053a instanceof c) {
                for (Map.Entry<View, String> entry : ((c) interfaceC1053a).m15228a().entrySet()) {
                    m15223m.m5095f(entry.getKey(), entry.getValue());
                }
            }
            m15223m.mo4891i();
        }
        m5609b().mo5536h(navBackStackEntry);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: e */
    public void mo5611e(List<NavBackStackEntry> entries, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        C2706h.m14205f(entries, "entries");
        if (this.f13128d.m4776Q0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<NavBackStackEntry> it = entries.iterator();
        while (it.hasNext()) {
            m15224n(it.next(), c1066k, interfaceC1053a);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: g */
    public void mo5613g(NavBackStackEntry backStackEntry) {
        C2706h.m14205f(backStackEntry, "backStackEntry");
        if (this.f13128d.m4776Q0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        AbstractC0937y m15223m = m15223m(backStackEntry, null);
        if (m5609b().m5743b().getValue().size() > 1) {
            this.f13128d.m4789b1(backStackEntry.m5453j(), 1);
            m15223m.m5096g(backStackEntry.m5453j());
        }
        m15223m.mo4891i();
        m5609b().m5746f(backStackEntry);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: h */
    public void mo5614h(Bundle savedState) {
        C2706h.m14205f(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.f13130f.clear();
            C2667r.m14103r(this.f13130f, stringArrayList);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: i */
    public Bundle mo5615i() {
        if (this.f13130f.isEmpty()) {
            return null;
        }
        return C0585d.m3238a(C2447f.m13276a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.f13130f)));
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: j */
    public void mo5616j(NavBackStackEntry popUpTo, boolean z5) {
        List<NavBackStackEntry> m14128R;
        C2706h.m14205f(popUpTo, "popUpTo");
        if (this.f13128d.m4776Q0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        if (z5) {
            List<NavBackStackEntry> value = m5609b().m5743b().getValue();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) C2670u.m14114D(value);
            m14128R = C2670u.m14128R(value.subList(value.indexOf(popUpTo), value.size()));
            for (NavBackStackEntry navBackStackEntry2 : m14128R) {
                if (C2706h.m14200a(navBackStackEntry2, navBackStackEntry)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + navBackStackEntry2);
                } else {
                    this.f13128d.m4811o1(navBackStackEntry2.m5453j());
                    this.f13130f.add(navBackStackEntry2.m5453j());
                }
            }
        } else {
            this.f13128d.m4789b1(popUpTo.m5453j(), 1);
        }
        m5609b().mo5535g(popUpTo, z5);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public b mo5429a() {
        return new b(this);
    }
}
