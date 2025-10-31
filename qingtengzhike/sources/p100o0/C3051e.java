package p100o0;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import com.google.android.material.navigation.NavigationBarView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C2706h;

/* renamed from: o0.e */
/* loaded from: classes.dex */
public final class C3051e {

    /* renamed from: a */
    public static final C3051e f13183a = new C3051e();

    /* renamed from: o0.e$a */
    public static final class a implements NavController.InterfaceC1043b {

        /* renamed from: a */
        final /* synthetic */ WeakReference<NavigationBarView> f13184a;

        /* renamed from: b */
        final /* synthetic */ NavController f13185b;

        a(WeakReference<NavigationBarView> weakReference, NavController navController) {
            this.f13184a = weakReference;
            this.f13185b = navController;
        }

        @Override // androidx.navigation.NavController.InterfaceC1043b
        /* renamed from: a */
        public void mo5538a(NavController controller, NavDestination destination, Bundle bundle) {
            C2706h.m14205f(controller, "controller");
            C2706h.m14205f(destination, "destination");
            NavigationBarView navigationBarView = this.f13184a.get();
            if (navigationBarView == null) {
                this.f13185b.m5514Z(this);
                return;
            }
            Menu menu = navigationBarView.getMenu();
            C2706h.m14204e(menu, "view.menu");
            int size = menu.size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItem item = menu.getItem(i6);
                C2706h.m14201b(item, "getItem(index)");
                if (C3051e.m15294b(destination, item.getItemId())) {
                    item.setChecked(true);
                }
            }
        }
    }

    private C3051e() {
    }

    /* renamed from: b */
    public static final boolean m15294b(NavDestination navDestination, int i6) {
        boolean z5;
        C2706h.m14205f(navDestination, "<this>");
        Iterator<NavDestination> it = NavDestination.f4596n.m5586c(navDestination).iterator();
        do {
            z5 = false;
            if (!it.hasNext()) {
                return false;
            }
            if (it.next().m5574j() == i6) {
                z5 = true;
            }
        } while (!z5);
        return true;
    }

    /* renamed from: c */
    public static final boolean m15295c(NavDestination navDestination, Set<Integer> destinationIds) {
        C2706h.m14205f(navDestination, "<this>");
        C2706h.m14205f(destinationIds, "destinationIds");
        Iterator<NavDestination> it = NavDestination.f4596n.m5586c(navDestination).iterator();
        while (it.hasNext()) {
            if (destinationIds.contains(Integer.valueOf(it.next().m5574j()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
    
        if (m15294b(r6, r5.getItemId()) == true) goto L16;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m15296d(android.view.MenuItem r5, androidx.navigation.NavController r6) {
        /*
            java.lang.String r0 = "item"
            kotlin.jvm.internal.C2706h.m14205f(r5, r0)
            java.lang.String r0 = "navController"
            kotlin.jvm.internal.C2706h.m14205f(r6, r0)
            androidx.navigation.k$a r0 = new androidx.navigation.k$a
            r0.<init>()
            r1 = 1
            androidx.navigation.k$a r0 = r0.m5671d(r1)
            androidx.navigation.k$a r0 = r0.m5676j(r1)
            androidx.navigation.NavDestination r2 = r6.m5501A()
            kotlin.jvm.internal.C2706h.m14202c(r2)
            androidx.navigation.NavGraph r2 = r2.m5577m()
            kotlin.jvm.internal.C2706h.m14202c(r2)
            int r3 = r5.getItemId()
            androidx.navigation.NavDestination r2 = r2.m5597w(r3)
            boolean r2 = r2 instanceof androidx.navigation.ActivityNavigator.C1035b
            if (r2 == 0) goto L47
            int r2 = p100o0.C3052f.nav_default_enter_anim
            androidx.navigation.k$a r2 = r0.m5669b(r2)
            int r3 = p100o0.C3052f.nav_default_exit_anim
            androidx.navigation.k$a r2 = r2.m5670c(r3)
            int r3 = p100o0.C3052f.nav_default_pop_enter_anim
            androidx.navigation.k$a r2 = r2.m5672e(r3)
            int r3 = p100o0.C3052f.nav_default_pop_exit_anim
            goto L5b
        L47:
            int r2 = p100o0.C3053g.nav_default_enter_anim
            androidx.navigation.k$a r2 = r0.m5669b(r2)
            int r3 = p100o0.C3053g.nav_default_exit_anim
            androidx.navigation.k$a r2 = r2.m5670c(r3)
            int r3 = p100o0.C3053g.nav_default_pop_enter_anim
            androidx.navigation.k$a r2 = r2.m5672e(r3)
            int r3 = p100o0.C3053g.nav_default_pop_exit_anim
        L5b:
            r2.m5673f(r3)
            int r2 = r5.getOrder()
            r3 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r3
            r3 = 0
            if (r2 != 0) goto L79
            androidx.navigation.NavGraph$Companion r2 = androidx.navigation.NavGraph.f4612t
            androidx.navigation.NavGraph r4 = r6.m5502C()
            androidx.navigation.NavDestination r2 = r2.m5601a(r4)
            int r2 = r2.m5574j()
            r0.m5674g(r2, r3, r1)
        L79:
            androidx.navigation.k r0 = r0.m5668a()
            int r2 = r5.getItemId()     // Catch: java.lang.IllegalArgumentException -> L98
            r4 = 0
            r6.m5507K(r2, r4, r0)     // Catch: java.lang.IllegalArgumentException -> L98
            androidx.navigation.NavDestination r6 = r6.m5501A()     // Catch: java.lang.IllegalArgumentException -> L98
            if (r6 == 0) goto L96
            int r5 = r5.getItemId()     // Catch: java.lang.IllegalArgumentException -> L98
            boolean r5 = m15294b(r6, r5)     // Catch: java.lang.IllegalArgumentException -> L98
            if (r5 != r1) goto L96
            goto L97
        L96:
            r1 = 0
        L97:
            r3 = r1
        L98:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p100o0.C3051e.m15296d(android.view.MenuItem, androidx.navigation.NavController):boolean");
    }

    /* renamed from: e */
    public static final void m15297e(AppCompatActivity activity, NavController navController, C3049c configuration) {
        C2706h.m14205f(activity, "activity");
        C2706h.m14205f(navController, "navController");
        C2706h.m14205f(configuration, "configuration");
        navController.m5525p(new C3048b(activity, configuration));
    }

    /* renamed from: f */
    public static final void m15298f(NavigationBarView navigationBarView, final NavController navController) {
        C2706h.m14205f(navigationBarView, "navigationBarView");
        C2706h.m14205f(navController, "navController");
        navigationBarView.setOnItemSelectedListener(new NavigationBarView.InterfaceC1730c() { // from class: o0.d
            @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC1730c
            /* renamed from: a */
            public final boolean mo9960a(MenuItem menuItem) {
                boolean m15299g;
                m15299g = C3051e.m15299g(NavController.this, menuItem);
                return m15299g;
            }
        });
        navController.m5525p(new a(new WeakReference(navigationBarView), navController));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static final boolean m15299g(NavController navController, MenuItem item) {
        C2706h.m14205f(navController, "$navController");
        C2706h.m14205f(item, "item");
        return m15296d(item, navController);
    }
}
