package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C2661l;
import kotlin.jvm.internal.C2706h;

@Navigator.InterfaceC1054b("navigation")
/* renamed from: androidx.navigation.h */
/* loaded from: classes.dex */
public class C1063h extends Navigator<NavGraph> {

    /* renamed from: c */
    private final C1071p f4651c;

    public C1063h(C1071p navigatorProvider) {
        C2706h.m14205f(navigatorProvider, "navigatorProvider");
        this.f4651c = navigatorProvider;
    }

    /* renamed from: m */
    private final void m5648m(NavBackStackEntry navBackStackEntry, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        NavGraph navGraph = (NavGraph) navBackStackEntry.m5452i();
        Bundle m5451g = navBackStackEntry.m5451g();
        int m5594C = navGraph.m5594C();
        String m5595D = navGraph.m5595D();
        if (!((m5594C == 0 && m5595D == null) ? false : true)) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + navGraph.mo5573i()).toString());
        }
        NavDestination m5600z = m5595D != null ? navGraph.m5600z(m5595D, false) : navGraph.m5598x(m5594C, false);
        if (m5600z != null) {
            this.f4651c.m5739d(m5600z.m5576l()).mo5611e(C2661l.m14087b(m5609b().mo5533a(m5600z, m5600z.m5569d(m5451g))), c1066k, interfaceC1053a);
            return;
        }
        throw new IllegalArgumentException("navigation destination " + navGraph.m5593B() + " is not a direct child of this NavGraph");
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: e */
    public void mo5611e(List<NavBackStackEntry> entries, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        C2706h.m14205f(entries, "entries");
        Iterator<NavBackStackEntry> it = entries.iterator();
        while (it.hasNext()) {
            m5648m(it.next(), c1066k, interfaceC1053a);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavGraph mo5429a() {
        return new NavGraph(this);
    }
}
