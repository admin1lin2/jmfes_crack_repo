package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.AbstractC0088g;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0991m;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.C1060f;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.C2641b;
import kotlin.collections.C2649d;
import kotlin.collections.C2662m;
import kotlin.collections.C2667r;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2700b;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2778c;
import kotlinx.coroutines.flow.C2793l;
import kotlinx.coroutines.flow.C2796o;
import kotlinx.coroutines.flow.InterfaceC2776a;
import kotlinx.coroutines.flow.InterfaceC2781f;
import kotlinx.coroutines.flow.InterfaceC2782g;
import kotlinx.coroutines.flow.InterfaceC2795n;
import p041f4.C2449h;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public class NavController {

    /* renamed from: G */
    public static final C1042a f4537G = new C1042a(null);

    /* renamed from: H */
    private static boolean f4538H = true;

    /* renamed from: A */
    private final Map<NavBackStackEntry, Boolean> f4539A;

    /* renamed from: B */
    private int f4540B;

    /* renamed from: C */
    private final List<NavBackStackEntry> f4541C;

    /* renamed from: D */
    private final InterfaceC2445d f4542D;

    /* renamed from: E */
    private final InterfaceC2781f<NavBackStackEntry> f4543E;

    /* renamed from: F */
    private final InterfaceC2776a<NavBackStackEntry> f4544F;

    /* renamed from: a */
    private final Context f4545a;

    /* renamed from: b */
    private Activity f4546b;

    /* renamed from: c */
    private C1065j f4547c;

    /* renamed from: d */
    private NavGraph f4548d;

    /* renamed from: e */
    private Bundle f4549e;

    /* renamed from: f */
    private Parcelable[] f4550f;

    /* renamed from: g */
    private boolean f4551g;

    /* renamed from: h */
    private final C2649d<NavBackStackEntry> f4552h;

    /* renamed from: i */
    private final InterfaceC2782g<List<NavBackStackEntry>> f4553i;

    /* renamed from: j */
    private final InterfaceC2795n<List<NavBackStackEntry>> f4554j;

    /* renamed from: k */
    private final Map<NavBackStackEntry, NavBackStackEntry> f4555k;

    /* renamed from: l */
    private final Map<NavBackStackEntry, AtomicInteger> f4556l;

    /* renamed from: m */
    private final Map<Integer, String> f4557m;

    /* renamed from: n */
    private final Map<String, C2649d<NavBackStackEntryState>> f4558n;

    /* renamed from: o */
    private InterfaceC0992n f4559o;

    /* renamed from: p */
    private OnBackPressedDispatcher f4560p;

    /* renamed from: q */
    private C1060f f4561q;

    /* renamed from: r */
    private final CopyOnWriteArrayList<InterfaceC1043b> f4562r;

    /* renamed from: s */
    private Lifecycle.State f4563s;

    /* renamed from: t */
    private final InterfaceC0991m f4564t;

    /* renamed from: u */
    private final AbstractC0088g f4565u;

    /* renamed from: v */
    private boolean f4566v;

    /* renamed from: w */
    private C1071p f4567w;

    /* renamed from: x */
    private final Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> f4568x;

    /* renamed from: y */
    private InterfaceC3031l<? super NavBackStackEntry, C2449h> f4569y;

    /* renamed from: z */
    private InterfaceC3031l<? super NavBackStackEntry, C2449h> f4570z;

    /* JADX INFO: Access modifiers changed from: private */
    final class NavControllerNavigatorState extends AbstractC1072q {

        /* renamed from: g */
        private final Navigator<? extends NavDestination> f4571g;

        /* renamed from: h */
        final /* synthetic */ NavController f4572h;

        public NavControllerNavigatorState(NavController navController, Navigator<? extends NavDestination> navigator) {
            C2706h.m14205f(navigator, "navigator");
            this.f4572h = navController;
            this.f4571g = navigator;
        }

        @Override // androidx.navigation.AbstractC1072q
        /* renamed from: a */
        public NavBackStackEntry mo5533a(NavDestination destination, Bundle bundle) {
            C2706h.m14205f(destination, "destination");
            return NavBackStackEntry.C1037a.m5460b(NavBackStackEntry.f4517r, this.f4572h.m5530y(), destination, bundle, this.f4572h.m5503D(), this.f4572h.f4561q, null, null, 96, null);
        }

        @Override // androidx.navigation.AbstractC1072q
        /* renamed from: e */
        public void mo5534e(NavBackStackEntry entry) {
            C1060f c1060f;
            C2706h.m14205f(entry, "entry");
            boolean m14200a = C2706h.m14200a(this.f4572h.f4539A.get(entry), Boolean.TRUE);
            super.mo5534e(entry);
            this.f4572h.f4539A.remove(entry);
            if (!this.f4572h.m5528w().contains(entry)) {
                this.f4572h.m5523j0(entry);
                if (entry.mo200a().mo5222b().isAtLeast(Lifecycle.State.CREATED)) {
                    entry.m5458q(Lifecycle.State.DESTROYED);
                }
                C2649d<NavBackStackEntry> m5528w = this.f4572h.m5528w();
                boolean z5 = true;
                if (!(m5528w instanceof Collection) || !m5528w.isEmpty()) {
                    Iterator<NavBackStackEntry> it = m5528w.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (C2706h.m14200a(it.next().m5453j(), entry.m5453j())) {
                            z5 = false;
                            break;
                        }
                    }
                }
                if (z5 && !m14200a && (c1060f = this.f4572h.f4561q) != null) {
                    c1060f.m5639h(entry.m5453j());
                }
            } else if (m5745d()) {
                return;
            }
            this.f4572h.m5524k0();
            this.f4572h.f4553i.mo14517c(this.f4572h.m5513Y());
        }

        @Override // androidx.navigation.AbstractC1072q
        /* renamed from: g */
        public void mo5535g(final NavBackStackEntry popUpTo, final boolean z5) {
            C2706h.m14205f(popUpTo, "popUpTo");
            Navigator m5739d = this.f4572h.f4567w.m5739d(popUpTo.m5452i().m5576l());
            if (!C2706h.m14200a(m5739d, this.f4571g)) {
                Object obj = this.f4572h.f4568x.get(m5739d);
                C2706h.m14202c(obj);
                ((NavControllerNavigatorState) obj).mo5535g(popUpTo, z5);
            } else {
                InterfaceC3031l interfaceC3031l = this.f4572h.f4570z;
                if (interfaceC3031l == null) {
                    this.f4572h.m5512S(popUpTo, new InterfaceC3020a<C2449h>() { // from class: androidx.navigation.NavController$NavControllerNavigatorState$pop$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p097n4.InterfaceC3020a
                        public /* bridge */ /* synthetic */ C2449h invoke() {
                            invoke2();
                            return C2449h.f11828a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            super/*androidx.navigation.q*/.mo5535g(popUpTo, z5);
                        }
                    });
                } else {
                    interfaceC3031l.invoke(popUpTo);
                    super.mo5535g(popUpTo, z5);
                }
            }
        }

        @Override // androidx.navigation.AbstractC1072q
        /* renamed from: h */
        public void mo5536h(NavBackStackEntry backStackEntry) {
            C2706h.m14205f(backStackEntry, "backStackEntry");
            Navigator m5739d = this.f4572h.f4567w.m5739d(backStackEntry.m5452i().m5576l());
            if (!C2706h.m14200a(m5739d, this.f4571g)) {
                Object obj = this.f4572h.f4568x.get(m5739d);
                if (obj != null) {
                    ((NavControllerNavigatorState) obj).mo5536h(backStackEntry);
                    return;
                }
                throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.m5452i().m5576l() + " should already be created").toString());
            }
            InterfaceC3031l interfaceC3031l = this.f4572h.f4569y;
            if (interfaceC3031l != null) {
                interfaceC3031l.invoke(backStackEntry);
                m5537k(backStackEntry);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.m5452i() + " outside of the call to navigate(). ");
        }

        /* renamed from: k */
        public final void m5537k(NavBackStackEntry backStackEntry) {
            C2706h.m14205f(backStackEntry, "backStackEntry");
            super.mo5536h(backStackEntry);
        }
    }

    /* renamed from: androidx.navigation.NavController$a */
    public static final class C1042a {
        private C1042a() {
        }

        public /* synthetic */ C1042a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: androidx.navigation.NavController$b */
    public interface InterfaceC1043b {
        /* renamed from: a */
        void mo5538a(NavController navController, NavDestination navDestination, Bundle bundle);
    }

    /* renamed from: androidx.navigation.NavController$c */
    public static final class C1044c extends AbstractC0088g {
        C1044c() {
            super(false);
        }

        @Override // androidx.activity.AbstractC0088g
        /* renamed from: b */
        public void mo229b() {
            NavController.this.m5509P();
        }
    }

    public NavController(Context context) {
        InterfaceC2720g m14246e;
        Object obj;
        InterfaceC2445d m13972a;
        C2706h.m14205f(context, "context");
        this.f4545a = context;
        m14246e = SequencesKt__SequencesKt.m14246e(context, new InterfaceC3031l<Context, Context>() { // from class: androidx.navigation.NavController$activity$1
            @Override // p097n4.InterfaceC3031l
            public final Context invoke(Context it) {
                C2706h.m14205f(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            }
        });
        Iterator it = m14246e.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f4546b = (Activity) obj;
        this.f4552h = new C2649d<>();
        InterfaceC2782g<List<NavBackStackEntry>> m14555a = C2796o.m14555a(C2662m.m14091f());
        this.f4553i = m14555a;
        this.f4554j = C2778c.m14527b(m14555a);
        this.f4555k = new LinkedHashMap();
        this.f4556l = new LinkedHashMap();
        this.f4557m = new LinkedHashMap();
        this.f4558n = new LinkedHashMap();
        this.f4562r = new CopyOnWriteArrayList<>();
        this.f4563s = Lifecycle.State.INITIALIZED;
        this.f4564t = new InterfaceC0990l() { // from class: androidx.navigation.e
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public final void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                NavController.m5470I(NavController.this, interfaceC0992n, event);
            }
        };
        this.f4565u = new C1044c();
        this.f4566v = true;
        this.f4567w = new C1071p();
        this.f4568x = new LinkedHashMap();
        this.f4539A = new LinkedHashMap();
        C1071p c1071p = this.f4567w;
        c1071p.m5737b(new C1063h(c1071p));
        this.f4567w.m5737b(new ActivityNavigator(this.f4545a));
        this.f4541C = new ArrayList();
        m13972a = C2641b.m13972a(new InterfaceC3020a<C1065j>() { // from class: androidx.navigation.NavController$navInflater$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final C1065j invoke() {
                C1065j c1065j;
                c1065j = NavController.this.f4547c;
                return c1065j == null ? new C1065j(NavController.this.m5530y(), NavController.this.f4567w) : c1065j;
            }
        });
        this.f4542D = m13972a;
        InterfaceC2781f<NavBackStackEntry> m14548b = C2793l.m14548b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this.f4543E = m14548b;
        this.f4544F = C2778c.m14526a(m14548b);
    }

    /* renamed from: B */
    private final int m5468B() {
        C2649d<NavBackStackEntry> m5528w = m5528w();
        int i6 = 0;
        if (!(m5528w instanceof Collection) || !m5528w.isEmpty()) {
            Iterator<NavBackStackEntry> it = m5528w.iterator();
            while (it.hasNext()) {
                if ((!(it.next().m5452i() instanceof NavGraph)) && (i6 = i6 + 1) < 0) {
                    C2662m.m14099n();
                }
            }
        }
        return i6;
    }

    /* renamed from: H */
    private final List<NavBackStackEntry> m5469H(C2649d<NavBackStackEntryState> c2649d) {
        NavDestination m5502C;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry m14000i = m5528w().m14000i();
        if (m14000i == null || (m5502C = m14000i.m5452i()) == null) {
            m5502C = m5502C();
        }
        if (c2649d != null) {
            for (NavBackStackEntryState navBackStackEntryState : c2649d) {
                NavDestination m5499u = m5499u(m5502C, navBackStackEntryState.m5463f());
                if (m5499u == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + NavDestination.f4596n.m5585b(this.f4545a, navBackStackEntryState.m5463f()) + " cannot be found from the current destination " + m5502C).toString());
                }
                arrayList.add(navBackStackEntryState.m5465n(this.f4545a, m5499u, m5503D(), this.f4561q));
                m5502C = m5499u;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public static final void m5470I(NavController this$0, InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
        C2706h.m14205f(this$0, "this$0");
        C2706h.m14205f(interfaceC0992n, "<anonymous parameter 0>");
        C2706h.m14205f(event, "event");
        Lifecycle.State targetState = event.getTargetState();
        C2706h.m14204e(targetState, "event.targetState");
        this$0.f4563s = targetState;
        if (this$0.f4548d != null) {
            Iterator<NavBackStackEntry> it = this$0.m5528w().iterator();
            while (it.hasNext()) {
                it.next().m5455l(event);
            }
        }
    }

    /* renamed from: J */
    private final void m5471J(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.f4555k.put(navBackStackEntry, navBackStackEntry2);
        if (this.f4556l.get(navBackStackEntry2) == null) {
            this.f4556l.put(navBackStackEntry2, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.f4556l.get(navBackStackEntry2);
        C2706h.m14202c(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0119 A[LOOP:1: B:22:0x0113->B:24:0x0119, LOOP_END] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m5472M(final androidx.navigation.NavDestination r21, android.os.Bundle r22, androidx.navigation.C1066k r23, androidx.navigation.Navigator.InterfaceC1053a r24) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.m5472M(androidx.navigation.NavDestination, android.os.Bundle, androidx.navigation.k, androidx.navigation.Navigator$a):void");
    }

    /* renamed from: N */
    private final void m5473N(Navigator<? extends NavDestination> navigator, List<NavBackStackEntry> list, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a, InterfaceC3031l<? super NavBackStackEntry, C2449h> interfaceC3031l) {
        this.f4569y = interfaceC3031l;
        navigator.mo5611e(list, c1066k, interfaceC1053a);
        this.f4569y = null;
    }

    /* renamed from: O */
    private final void m5474O(Bundle bundle) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle2 = this.f4549e;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                String name = it.next();
                C1071p c1071p = this.f4567w;
                C2706h.m14204e(name, "name");
                Navigator m5739d = c1071p.m5739d(name);
                Bundle bundle3 = bundle2.getBundle(name);
                if (bundle3 != null) {
                    m5739d.mo5614h(bundle3);
                }
            }
        }
        Parcelable[] parcelableArr = this.f4550f;
        boolean z5 = false;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                NavDestination m5527t = m5527t(navBackStackEntryState.m5463f());
                if (m5527t == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + NavDestination.f4596n.m5585b(this.f4545a, navBackStackEntryState.m5463f()) + " cannot be found from the current destination " + m5501A());
                }
                NavBackStackEntry m5465n = navBackStackEntryState.m5465n(this.f4545a, m5527t, m5503D(), this.f4561q);
                Navigator<? extends NavDestination> m5739d2 = this.f4567w.m5739d(m5527t.m5576l());
                Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map = this.f4568x;
                NavControllerNavigatorState navControllerNavigatorState = map.get(m5739d2);
                if (navControllerNavigatorState == null) {
                    navControllerNavigatorState = new NavControllerNavigatorState(this, m5739d2);
                    map.put(m5739d2, navControllerNavigatorState);
                }
                m5528w().add(m5465n);
                navControllerNavigatorState.m5537k(m5465n);
                NavGraph m5577m = m5465n.m5452i().m5577m();
                if (m5577m != null) {
                    m5471J(m5465n, m5529x(m5577m.m5574j()));
                }
            }
            m5493l0();
            this.f4550f = null;
        }
        Collection<Navigator<? extends NavDestination>> values = this.f4567w.m5740e().values();
        ArrayList<Navigator<? extends NavDestination>> arrayList = new ArrayList();
        for (Object obj : values) {
            if (!((Navigator) obj).m5610c()) {
                arrayList.add(obj);
            }
        }
        for (Navigator<? extends NavDestination> navigator : arrayList) {
            Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map2 = this.f4568x;
            NavControllerNavigatorState navControllerNavigatorState2 = map2.get(navigator);
            if (navControllerNavigatorState2 == null) {
                navControllerNavigatorState2 = new NavControllerNavigatorState(this, navigator);
                map2.put(navigator, navControllerNavigatorState2);
            }
            navigator.mo5612f(navControllerNavigatorState2);
        }
        if (this.f4548d == null || !m5528w().isEmpty()) {
            m5498r();
            return;
        }
        if (!this.f4551g && (activity = this.f4546b) != null) {
            C2706h.m14202c(activity);
            if (m5506G(activity.getIntent())) {
                z5 = true;
            }
        }
        if (z5) {
            return;
        }
        NavGraph navGraph = this.f4548d;
        C2706h.m14202c(navGraph);
        m5472M(navGraph, bundle, null, null);
    }

    /* renamed from: T */
    private final void m5475T(Navigator<? extends NavDestination> navigator, NavBackStackEntry navBackStackEntry, boolean z5, InterfaceC3031l<? super NavBackStackEntry, C2449h> interfaceC3031l) {
        this.f4570z = interfaceC3031l;
        navigator.mo5616j(navBackStackEntry, z5);
        this.f4570z = null;
    }

    /* renamed from: U */
    private final boolean m5476U(int i6, boolean z5, final boolean z6) {
        List m14128R;
        NavDestination navDestination;
        InterfaceC2720g m14246e;
        InterfaceC2720g m14259r;
        InterfaceC2720g m14246e2;
        InterfaceC2720g<NavDestination> m14259r2;
        if (m5528w().isEmpty()) {
            return false;
        }
        ArrayList<Navigator<? extends NavDestination>> arrayList = new ArrayList();
        m14128R = C2670u.m14128R(m5528w());
        Iterator it = m14128R.iterator();
        while (true) {
            if (!it.hasNext()) {
                navDestination = null;
                break;
            }
            NavDestination m5452i = ((NavBackStackEntry) it.next()).m5452i();
            Navigator m5739d = this.f4567w.m5739d(m5452i.m5576l());
            if (z5 || m5452i.m5574j() != i6) {
                arrayList.add(m5739d);
            }
            if (m5452i.m5574j() == i6) {
                navDestination = m5452i;
                break;
            }
        }
        if (navDestination == null) {
            Log.i("NavController", "Ignoring popBackStack to destination " + NavDestination.f4596n.m5585b(this.f4545a, i6) + " as it was not found on the current back stack");
            return false;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final C2649d<NavBackStackEntryState> c2649d = new C2649d<>();
        for (Navigator<? extends NavDestination> navigator : arrayList) {
            final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            m5475T(navigator, m5528w().last(), z6, new InterfaceC3031l<NavBackStackEntry, C2449h>() { // from class: androidx.navigation.NavController$popBackStackInternal$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // p097n4.InterfaceC3031l
                public /* bridge */ /* synthetic */ C2449h invoke(NavBackStackEntry navBackStackEntry) {
                    invoke2(navBackStackEntry);
                    return C2449h.f11828a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(NavBackStackEntry entry) {
                    C2706h.m14205f(entry, "entry");
                    Ref$BooleanRef.this.element = true;
                    ref$BooleanRef.element = true;
                    this.m5478W(entry, z6, c2649d);
                }
            });
            if (!ref$BooleanRef2.element) {
                break;
            }
        }
        if (z6) {
            if (!z5) {
                m14246e2 = SequencesKt__SequencesKt.m14246e(navDestination, new InterfaceC3031l<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$popBackStackInternal$3
                    @Override // p097n4.InterfaceC3031l
                    public final NavDestination invoke(NavDestination destination) {
                        C2706h.m14205f(destination, "destination");
                        NavGraph m5577m = destination.m5577m();
                        boolean z7 = false;
                        if (m5577m != null && m5577m.m5594C() == destination.m5574j()) {
                            z7 = true;
                        }
                        if (z7) {
                            return destination.m5577m();
                        }
                        return null;
                    }
                });
                m14259r2 = SequencesKt___SequencesKt.m14259r(m14246e2, new InterfaceC3031l<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$popBackStackInternal$4
                    {
                        super(1);
                    }

                    @Override // p097n4.InterfaceC3031l
                    public final Boolean invoke(NavDestination destination) {
                        Map map;
                        C2706h.m14205f(destination, "destination");
                        map = NavController.this.f4557m;
                        return Boolean.valueOf(!map.containsKey(Integer.valueOf(destination.m5574j())));
                    }
                });
                for (NavDestination navDestination2 : m14259r2) {
                    Map<Integer, String> map = this.f4557m;
                    Integer valueOf = Integer.valueOf(navDestination2.m5574j());
                    NavBackStackEntryState m13999g = c2649d.m13999g();
                    map.put(valueOf, m13999g != null ? m13999g.m5464m() : null);
                }
            }
            if (!c2649d.isEmpty()) {
                NavBackStackEntryState first = c2649d.first();
                m14246e = SequencesKt__SequencesKt.m14246e(m5527t(first.m5463f()), new InterfaceC3031l<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$popBackStackInternal$6
                    @Override // p097n4.InterfaceC3031l
                    public final NavDestination invoke(NavDestination destination) {
                        C2706h.m14205f(destination, "destination");
                        NavGraph m5577m = destination.m5577m();
                        boolean z7 = false;
                        if (m5577m != null && m5577m.m5594C() == destination.m5574j()) {
                            z7 = true;
                        }
                        if (z7) {
                            return destination.m5577m();
                        }
                        return null;
                    }
                });
                m14259r = SequencesKt___SequencesKt.m14259r(m14246e, new InterfaceC3031l<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$popBackStackInternal$7
                    {
                        super(1);
                    }

                    @Override // p097n4.InterfaceC3031l
                    public final Boolean invoke(NavDestination destination) {
                        Map map2;
                        C2706h.m14205f(destination, "destination");
                        map2 = NavController.this.f4557m;
                        return Boolean.valueOf(!map2.containsKey(Integer.valueOf(destination.m5574j())));
                    }
                });
                Iterator it2 = m14259r.iterator();
                while (it2.hasNext()) {
                    this.f4557m.put(Integer.valueOf(((NavDestination) it2.next()).m5574j()), first.m5464m());
                }
                this.f4558n.put(first.m5464m(), c2649d);
            }
        }
        m5493l0();
        return ref$BooleanRef.element;
    }

    /* renamed from: V */
    static /* synthetic */ boolean m5477V(NavController navController, int i6, boolean z5, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return navController.m5476U(i6, z5, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public final void m5478W(NavBackStackEntry navBackStackEntry, boolean z5, C2649d<NavBackStackEntryState> c2649d) {
        C1060f c1060f;
        InterfaceC2795n<Set<NavBackStackEntry>> m5744c;
        Set<NavBackStackEntry> value;
        NavBackStackEntry last = m5528w().last();
        if (!C2706h.m14200a(last, navBackStackEntry)) {
            throw new IllegalStateException(("Attempted to pop " + navBackStackEntry.m5452i() + ", which is not the top of the back stack (" + last.m5452i() + ')').toString());
        }
        m5528w().removeLast();
        NavControllerNavigatorState navControllerNavigatorState = this.f4568x.get(m5505F().m5739d(last.m5452i().m5576l()));
        boolean z6 = true;
        if (!((navControllerNavigatorState == null || (m5744c = navControllerNavigatorState.m5744c()) == null || (value = m5744c.getValue()) == null || !value.contains(last)) ? false : true) && !this.f4556l.containsKey(last)) {
            z6 = false;
        }
        Lifecycle.State mo5222b = last.mo200a().mo5222b();
        Lifecycle.State state = Lifecycle.State.CREATED;
        if (mo5222b.isAtLeast(state)) {
            if (z5) {
                last.m5458q(state);
                c2649d.addFirst(new NavBackStackEntryState(last));
            }
            if (z6) {
                last.m5458q(state);
            } else {
                last.m5458q(Lifecycle.State.DESTROYED);
                m5523j0(last);
            }
        }
        if (z5 || z6 || (c1060f = this.f4561q) == null) {
            return;
        }
        c1060f.m5639h(last.m5453j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: X */
    static /* synthetic */ void m5479X(NavController navController, NavBackStackEntry navBackStackEntry, boolean z5, C2649d c2649d, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        if ((i6 & 4) != 0) {
            c2649d = new C2649d();
        }
        navController.m5478W(navBackStackEntry, z5, c2649d);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[SYNTHETIC] */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean m5482b0(int r12, final android.os.Bundle r13, androidx.navigation.C1066k r14, androidx.navigation.Navigator.InterfaceC1053a r15) {
        /*
            r11 = this;
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f4557m
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            boolean r0 = r0.containsKey(r1)
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f4557m
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r12 = r0.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f4557m
            java.util.Collection r0 = r0.values()
            androidx.navigation.NavController$restoreStateInternal$1 r2 = new androidx.navigation.NavController$restoreStateInternal$1
            r2.<init>()
            kotlin.collections.C2660k.m14083v(r0, r2)
            java.util.Map<java.lang.String, kotlin.collections.d<androidx.navigation.NavBackStackEntryState>> r0 = r11.f4558n
            java.util.Map r0 = kotlin.jvm.internal.C2711m.m14232c(r0)
            java.lang.Object r12 = r0.remove(r12)
            kotlin.collections.d r12 = (kotlin.collections.C2649d) r12
            java.util.List r12 = r11.m5469H(r12)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r12.iterator()
        L46:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5f
            java.lang.Object r4 = r3.next()
            r5 = r4
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            androidx.navigation.NavDestination r5 = r5.m5452i()
            boolean r5 = r5 instanceof androidx.navigation.NavGraph
            if (r5 != 0) goto L46
            r2.add(r4)
            goto L46
        L5f:
            java.util.Iterator r2 = r2.iterator()
        L63:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Laa
            java.lang.Object r3 = r2.next()
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            java.lang.Object r4 = kotlin.collections.C2660k.m14055L(r0)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L8a
            java.lang.Object r5 = kotlin.collections.C2660k.m14054K(r4)
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            if (r5 == 0) goto L8a
            androidx.navigation.NavDestination r5 = r5.m5452i()
            if (r5 == 0) goto L8a
            java.lang.String r5 = r5.m5576l()
            goto L8b
        L8a:
            r5 = 0
        L8b:
            androidx.navigation.NavDestination r6 = r3.m5452i()
            java.lang.String r6 = r6.m5576l()
            boolean r5 = kotlin.jvm.internal.C2706h.m14200a(r5, r6)
            if (r5 == 0) goto L9d
            r4.add(r3)
            goto L63
        L9d:
            r4 = 1
            androidx.navigation.NavBackStackEntry[] r4 = new androidx.navigation.NavBackStackEntry[r4]
            r4[r1] = r3
            java.util.List r3 = kotlin.collections.C2660k.m14076k(r4)
            r0.add(r3)
            goto L63
        Laa:
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Lb3:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Led
            java.lang.Object r2 = r0.next()
            r8 = r2
            java.util.List r8 = (java.util.List) r8
            androidx.navigation.p r2 = r11.f4567w
            java.lang.Object r3 = kotlin.collections.C2660k.m14050D(r8)
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            androidx.navigation.NavDestination r3 = r3.m5452i()
            java.lang.String r3 = r3.m5576l()
            androidx.navigation.Navigator r9 = r2.m5739d(r3)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            androidx.navigation.NavController$restoreStateInternal$4 r10 = new androidx.navigation.NavController$restoreStateInternal$4
            r2 = r10
            r3 = r1
            r4 = r12
            r6 = r11
            r7 = r13
            r2.<init>()
            r3 = r11
            r4 = r9
            r5 = r8
            r6 = r14
            r7 = r15
            r8 = r10
            r3.m5473N(r4, r5, r6, r7, r8)
            goto Lb3
        Led:
            boolean r12 = r1.element
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.m5482b0(int, android.os.Bundle, androidx.navigation.k, androidx.navigation.Navigator$a):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (m5468B() > 1) goto L8;
     */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m5493l0() {
        /*
            r3 = this;
            androidx.activity.g r0 = r3.f4565u
            boolean r1 = r3.f4566v
            if (r1 == 0) goto Le
            int r1 = r3.m5468B()
            r2 = 1
            if (r1 <= r2) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            r0.m233f(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.m5493l0():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public final void m5495n(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List<NavBackStackEntry> list) {
        C2649d<NavBackStackEntry> c2649d;
        NavDestination navDestination2;
        List<NavBackStackEntry> list2;
        NavBackStackEntry navBackStackEntry2;
        Bundle bundle2;
        List<NavBackStackEntry> m14127Q;
        NavBackStackEntry navBackStackEntry3;
        NavGraph navGraph;
        NavBackStackEntry navBackStackEntry4;
        List<NavBackStackEntry> list3;
        Bundle bundle3;
        Bundle bundle4 = bundle;
        NavBackStackEntry navBackStackEntry5 = navBackStackEntry;
        List<NavBackStackEntry> list4 = list;
        NavDestination m5452i = navBackStackEntry.m5452i();
        if (!(m5452i instanceof InterfaceC1056b)) {
            while (!m5528w().isEmpty() && (m5528w().last().m5452i() instanceof InterfaceC1056b) && m5477V(this, m5528w().last().m5452i().m5574j(), true, false, 4, null)) {
            }
        }
        C2649d c2649d2 = new C2649d();
        NavBackStackEntry navBackStackEntry6 = null;
        if (navDestination instanceof NavGraph) {
            NavDestination navDestination3 = m5452i;
            while (true) {
                C2706h.m14202c(navDestination3);
                NavGraph m5577m = navDestination3.m5577m();
                if (m5577m != null) {
                    ListIterator<NavBackStackEntry> listIterator = list4.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            navBackStackEntry4 = listIterator.previous();
                            if (C2706h.m14200a(navBackStackEntry4.m5452i(), m5577m)) {
                                break;
                            }
                        } else {
                            navBackStackEntry4 = null;
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntry7 = navBackStackEntry4;
                    if (navBackStackEntry7 == null) {
                        navDestination2 = m5452i;
                        list3 = list4;
                        bundle3 = bundle4;
                        navBackStackEntry2 = navBackStackEntry5;
                        navBackStackEntry7 = NavBackStackEntry.C1037a.m5460b(NavBackStackEntry.f4517r, this.f4545a, m5577m, bundle, m5503D(), this.f4561q, null, null, 96, null);
                    } else {
                        navDestination2 = m5452i;
                        list3 = list4;
                        navBackStackEntry2 = navBackStackEntry5;
                        bundle3 = bundle4;
                    }
                    c2649d2.addFirst(navBackStackEntry7);
                    if ((!m5528w().isEmpty()) && m5528w().last().m5452i() == m5577m) {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = m5577m;
                        c2649d = c2649d2;
                        m5479X(this, m5528w().last(), false, null, 6, null);
                    } else {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = m5577m;
                        c2649d = c2649d2;
                    }
                } else {
                    navGraph = m5577m;
                    c2649d = c2649d2;
                    navDestination2 = m5452i;
                    list2 = list4;
                    navBackStackEntry2 = navBackStackEntry5;
                    bundle2 = bundle4;
                }
                if (navGraph == null || navGraph == navDestination) {
                    break;
                }
                navBackStackEntry5 = navBackStackEntry2;
                navDestination3 = navGraph;
                c2649d2 = c2649d;
                bundle4 = bundle2;
                list4 = list2;
                m5452i = navDestination2;
            }
        } else {
            c2649d = c2649d2;
            navDestination2 = m5452i;
            list2 = list4;
            navBackStackEntry2 = navBackStackEntry5;
            bundle2 = bundle4;
        }
        NavDestination m5452i2 = c2649d.isEmpty() ? navDestination2 : ((NavBackStackEntry) c2649d.first()).m5452i();
        while (m5452i2 != null && m5527t(m5452i2.m5574j()) == null) {
            m5452i2 = m5452i2.m5577m();
            if (m5452i2 != null) {
                ListIterator<NavBackStackEntry> listIterator2 = list2.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        navBackStackEntry3 = listIterator2.previous();
                        if (C2706h.m14200a(navBackStackEntry3.m5452i(), m5452i2)) {
                            break;
                        }
                    } else {
                        navBackStackEntry3 = null;
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntry8 = navBackStackEntry3;
                if (navBackStackEntry8 == null) {
                    navBackStackEntry8 = NavBackStackEntry.C1037a.m5460b(NavBackStackEntry.f4517r, this.f4545a, m5452i2, m5452i2.m5569d(bundle2), m5503D(), this.f4561q, null, null, 96, null);
                }
                c2649d.addFirst(navBackStackEntry8);
            }
        }
        if (!c2649d.isEmpty()) {
            navDestination2 = ((NavBackStackEntry) c2649d.first()).m5452i();
        }
        while (!m5528w().isEmpty() && (m5528w().last().m5452i() instanceof NavGraph) && ((NavGraph) m5528w().last().m5452i()).m5598x(navDestination2.m5574j(), false) == null) {
            m5479X(this, m5528w().last(), false, null, 6, null);
        }
        NavBackStackEntry m13999g = m5528w().m13999g();
        if (m13999g == null) {
            m13999g = (NavBackStackEntry) c2649d.m13999g();
        }
        if (!C2706h.m14200a(m13999g != null ? m13999g.m5452i() : null, this.f4548d)) {
            ListIterator<NavBackStackEntry> listIterator3 = list2.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                NavBackStackEntry previous = listIterator3.previous();
                NavDestination m5452i3 = previous.m5452i();
                NavGraph navGraph2 = this.f4548d;
                C2706h.m14202c(navGraph2);
                if (C2706h.m14200a(m5452i3, navGraph2)) {
                    navBackStackEntry6 = previous;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntry9 = navBackStackEntry6;
            if (navBackStackEntry9 == null) {
                NavBackStackEntry.C1037a c1037a = NavBackStackEntry.f4517r;
                Context context = this.f4545a;
                NavGraph navGraph3 = this.f4548d;
                C2706h.m14202c(navGraph3);
                NavGraph navGraph4 = this.f4548d;
                C2706h.m14202c(navGraph4);
                navBackStackEntry9 = NavBackStackEntry.C1037a.m5460b(c1037a, context, navGraph3, navGraph4.m5569d(bundle2), m5503D(), this.f4561q, null, null, 96, null);
            }
            c2649d.addFirst(navBackStackEntry9);
        }
        for (NavBackStackEntry navBackStackEntry10 : c2649d) {
            NavControllerNavigatorState navControllerNavigatorState = this.f4568x.get(this.f4567w.m5739d(navBackStackEntry10.m5452i().m5576l()));
            if (navControllerNavigatorState == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + navDestination.m5576l() + " should already be created").toString());
            }
            navControllerNavigatorState.m5537k(navBackStackEntry10);
        }
        m5528w().addAll(c2649d);
        m5528w().add(navBackStackEntry2);
        m14127Q = C2670u.m14127Q(c2649d, navBackStackEntry2);
        for (NavBackStackEntry navBackStackEntry11 : m14127Q) {
            NavGraph m5577m2 = navBackStackEntry11.m5452i().m5577m();
            if (m5577m2 != null) {
                m5471J(navBackStackEntry11, m5529x(m5577m2.m5574j()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    static /* synthetic */ void m5496o(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i6 & 8) != 0) {
            list = C2662m.m14091f();
        }
        navController.m5495n(navDestination, bundle, navBackStackEntry, list);
    }

    /* renamed from: q */
    private final boolean m5497q(int i6) {
        Iterator<T> it = this.f4568x.values().iterator();
        while (it.hasNext()) {
            ((NavControllerNavigatorState) it.next()).m5747i(true);
        }
        boolean m5482b0 = m5482b0(i6, null, null, null);
        Iterator<T> it2 = this.f4568x.values().iterator();
        while (it2.hasNext()) {
            ((NavControllerNavigatorState) it2.next()).m5747i(false);
        }
        return m5482b0 && m5476U(i6, true, false);
    }

    /* renamed from: r */
    private final boolean m5498r() {
        while (!m5528w().isEmpty() && (m5528w().last().m5452i() instanceof NavGraph)) {
            m5479X(this, m5528w().last(), false, null, 6, null);
        }
        NavBackStackEntry m14000i = m5528w().m14000i();
        if (m14000i != null) {
            this.f4541C.add(m14000i);
        }
        this.f4540B++;
        m5524k0();
        int i6 = this.f4540B - 1;
        this.f4540B = i6;
        if (i6 == 0) {
            List<NavBackStackEntry> m14136Z = C2670u.m14136Z(this.f4541C);
            this.f4541C.clear();
            for (NavBackStackEntry navBackStackEntry : m14136Z) {
                Iterator<InterfaceC1043b> it = this.f4562r.iterator();
                while (it.hasNext()) {
                    it.next().mo5538a(this, navBackStackEntry.m5452i(), navBackStackEntry.m5451g());
                }
                this.f4543E.mo14517c(navBackStackEntry);
            }
            this.f4553i.mo14517c(m5513Y());
        }
        return m14000i != null;
    }

    /* renamed from: u */
    private final NavDestination m5499u(NavDestination navDestination, int i6) {
        NavGraph m5577m;
        if (navDestination.m5574j() == i6) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            m5577m = (NavGraph) navDestination;
        } else {
            m5577m = navDestination.m5577m();
            C2706h.m14202c(m5577m);
        }
        return m5577m.m5597w(i6);
    }

    /* renamed from: v */
    private final String m5500v(int[] iArr) {
        NavGraph navGraph;
        NavGraph navGraph2 = this.f4548d;
        int length = iArr.length;
        int i6 = 0;
        while (true) {
            NavDestination navDestination = null;
            if (i6 >= length) {
                return null;
            }
            int i7 = iArr[i6];
            if (i6 == 0) {
                NavGraph navGraph3 = this.f4548d;
                C2706h.m14202c(navGraph3);
                if (navGraph3.m5574j() == i7) {
                    navDestination = this.f4548d;
                }
            } else {
                C2706h.m14202c(navGraph2);
                navDestination = navGraph2.m5597w(i7);
            }
            if (navDestination == null) {
                return NavDestination.f4596n.m5585b(this.f4545a, i7);
            }
            if (i6 != iArr.length - 1 && (navDestination instanceof NavGraph)) {
                while (true) {
                    navGraph = (NavGraph) navDestination;
                    C2706h.m14202c(navGraph);
                    if (!(navGraph.m5597w(navGraph.m5594C()) instanceof NavGraph)) {
                        break;
                    }
                    navDestination = navGraph.m5597w(navGraph.m5594C());
                }
                navGraph2 = navGraph;
            }
            i6++;
        }
    }

    /* renamed from: A */
    public NavDestination m5501A() {
        NavBackStackEntry m5531z = m5531z();
        if (m5531z != null) {
            return m5531z.m5452i();
        }
        return null;
    }

    /* renamed from: C */
    public NavGraph m5502C() {
        NavGraph navGraph = this.f4548d;
        if (navGraph == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        }
        if (navGraph != null) {
            return navGraph;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
    }

    /* renamed from: D */
    public final Lifecycle.State m5503D() {
        return this.f4559o == null ? Lifecycle.State.CREATED : this.f4563s;
    }

    /* renamed from: E */
    public C1065j m5504E() {
        return (C1065j) this.f4542D.getValue();
    }

    /* renamed from: F */
    public C1071p m5505F() {
        return this.f4567w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if ((r2.length == 0) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5506G(android.content.Intent r20) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.m5506G(android.content.Intent):boolean");
    }

    /* renamed from: K */
    public void m5507K(int i6, Bundle bundle, C1066k c1066k) {
        m5508L(i6, bundle, c1066k, null);
    }

    /* renamed from: L */
    public void m5508L(int i6, Bundle bundle, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        int i7;
        NavDestination m5452i = m5528w().isEmpty() ? this.f4548d : m5528w().last().m5452i();
        if (m5452i == null) {
            throw new IllegalStateException("no current navigation node");
        }
        C1057c m5571g = m5452i.m5571g(i6);
        Bundle bundle2 = null;
        if (m5571g != null) {
            if (c1066k == null) {
                c1066k = m5571g.m5625c();
            }
            i7 = m5571g.m5624b();
            Bundle m5623a = m5571g.m5623a();
            if (m5623a != null) {
                bundle2 = new Bundle();
                bundle2.putAll(m5623a);
            }
        } else {
            i7 = i6;
        }
        if (bundle != null) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putAll(bundle);
        }
        if (i7 == 0 && c1066k != null && c1066k.m5662e() != -1) {
            m5510Q(c1066k.m5662e(), c1066k.m5663f());
            return;
        }
        if (!(i7 != 0)) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo".toString());
        }
        NavDestination m5527t = m5527t(i7);
        if (m5527t != null) {
            m5472M(m5527t, bundle2, c1066k, interfaceC1053a);
            return;
        }
        NavDestination.Companion companion = NavDestination.f4596n;
        String m5585b = companion.m5585b(this.f4545a, i7);
        if (m5571g == null) {
            throw new IllegalArgumentException("Navigation action/destination " + m5585b + " cannot be found from the current destination " + m5452i);
        }
        throw new IllegalArgumentException(("Navigation destination " + m5585b + " referenced from action " + companion.m5585b(this.f4545a, i6) + " cannot be found from the current destination " + m5452i).toString());
    }

    /* renamed from: P */
    public boolean m5509P() {
        if (m5528w().isEmpty()) {
            return false;
        }
        NavDestination m5501A = m5501A();
        C2706h.m14202c(m5501A);
        return m5510Q(m5501A.m5574j(), true);
    }

    /* renamed from: Q */
    public boolean m5510Q(int i6, boolean z5) {
        return m5511R(i6, z5, false);
    }

    /* renamed from: R */
    public boolean m5511R(int i6, boolean z5, boolean z6) {
        return m5476U(i6, z5, z6) && m5498r();
    }

    /* renamed from: S */
    public final void m5512S(NavBackStackEntry popUpTo, InterfaceC3020a<C2449h> onComplete) {
        C2706h.m14205f(popUpTo, "popUpTo");
        C2706h.m14205f(onComplete, "onComplete");
        int indexOf = m5528w().indexOf(popUpTo);
        if (indexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i6 = indexOf + 1;
        if (i6 != m5528w().size()) {
            m5476U(m5528w().get(i6).m5452i().m5574j(), true, false);
        }
        m5479X(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        m5493l0();
        m5498r();
    }

    /* renamed from: Y */
    public final List<NavBackStackEntry> m5513Y() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.f4568x.values().iterator();
        while (it.hasNext()) {
            Set<NavBackStackEntry> value = ((NavControllerNavigatorState) it.next()).m5744c().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if ((arrayList.contains(navBackStackEntry) || navBackStackEntry.m5454k().isAtLeast(Lifecycle.State.STARTED)) ? false : true) {
                    arrayList2.add(obj);
                }
            }
            C2667r.m14103r(arrayList, arrayList2);
        }
        C2649d<NavBackStackEntry> m5528w = m5528w();
        ArrayList arrayList3 = new ArrayList();
        for (NavBackStackEntry navBackStackEntry2 : m5528w) {
            NavBackStackEntry navBackStackEntry3 = navBackStackEntry2;
            if (!arrayList.contains(navBackStackEntry3) && navBackStackEntry3.m5454k().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(navBackStackEntry2);
            }
        }
        C2667r.m14103r(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((NavBackStackEntry) obj2).m5452i() instanceof NavGraph)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    /* renamed from: Z */
    public void m5514Z(InterfaceC1043b listener) {
        C2706h.m14205f(listener, "listener");
        this.f4562r.remove(listener);
    }

    /* renamed from: a0 */
    public void m5515a0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(this.f4545a.getClassLoader());
        this.f4549e = bundle.getBundle("android-support-nav:controller:navigatorState");
        this.f4550f = bundle.getParcelableArray("android-support-nav:controller:backStack");
        this.f4558n.clear();
        int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length) {
                this.f4557m.put(Integer.valueOf(intArray[i6]), stringArrayList.get(i7));
                i6++;
                i7++;
            }
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String id : stringArrayList2) {
                Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + id);
                if (parcelableArray != null) {
                    Map<String, C2649d<NavBackStackEntryState>> map = this.f4558n;
                    C2706h.m14204e(id, "id");
                    C2649d<NavBackStackEntryState> c2649d = new C2649d<>(parcelableArray.length);
                    Iterator m14193a = C2700b.m14193a(parcelableArray);
                    while (m14193a.hasNext()) {
                        Parcelable parcelable = (Parcelable) m14193a.next();
                        if (parcelable == null) {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        }
                        c2649d.add((NavBackStackEntryState) parcelable);
                    }
                    map.put(id, c2649d);
                }
            }
        }
        this.f4551g = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    /* renamed from: c0 */
    public Bundle m5516c0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, Navigator<? extends NavDestination>> entry : this.f4567w.m5740e().entrySet()) {
            String key = entry.getKey();
            Bundle mo5615i = entry.getValue().mo5615i();
            if (mo5615i != null) {
                arrayList.add(key);
                bundle2.putBundle(key, mo5615i);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        } else {
            bundle = null;
        }
        if (!m5528w().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[m5528w().size()];
            Iterator<NavBackStackEntry> it = m5528w().iterator();
            int i6 = 0;
            while (it.hasNext()) {
                parcelableArr[i6] = new NavBackStackEntryState(it.next());
                i6++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.f4557m.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.f4557m.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i7 = 0;
            for (Map.Entry<Integer, String> entry2 : this.f4557m.entrySet()) {
                int intValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                iArr[i7] = intValue;
                arrayList2.add(value);
                i7++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.f4558n.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry<String, C2649d<NavBackStackEntryState>> entry3 : this.f4558n.entrySet()) {
                String key2 = entry3.getKey();
                C2649d<NavBackStackEntryState> value2 = entry3.getValue();
                arrayList3.add(key2);
                Parcelable[] parcelableArr2 = new Parcelable[value2.size()];
                int i8 = 0;
                for (NavBackStackEntryState navBackStackEntryState : value2) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        C2662m.m14100o();
                    }
                    parcelableArr2[i8] = navBackStackEntryState;
                    i8 = i9;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + key2, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.f4551g) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.f4551g);
        }
        return bundle;
    }

    /* renamed from: d0 */
    public void m5517d0(int i6) {
        m5519f0(m5504E().m5656b(i6), null);
    }

    /* renamed from: e0 */
    public void m5518e0(int i6, Bundle bundle) {
        m5519f0(m5504E().m5656b(i6), bundle);
    }

    /* renamed from: f0 */
    public void m5519f0(NavGraph graph, Bundle bundle) {
        C2706h.m14205f(graph, "graph");
        if (!C2706h.m14200a(this.f4548d, graph)) {
            NavGraph navGraph = this.f4548d;
            if (navGraph != null) {
                for (Integer id : new ArrayList(this.f4557m.keySet())) {
                    C2706h.m14204e(id, "id");
                    m5497q(id.intValue());
                }
                m5477V(this, navGraph.m5574j(), true, false, 4, null);
            }
            this.f4548d = graph;
            m5474O(bundle);
            return;
        }
        int m13901p = graph.m5592A().m13901p();
        for (int i6 = 0; i6 < m13901p; i6++) {
            NavDestination newDestination = graph.m5592A().m13902q(i6);
            NavGraph navGraph2 = this.f4548d;
            C2706h.m14202c(navGraph2);
            navGraph2.m5592A().m13900o(i6, newDestination);
            C2649d<NavBackStackEntry> m5528w = m5528w();
            ArrayList<NavBackStackEntry> arrayList = new ArrayList();
            for (NavBackStackEntry navBackStackEntry : m5528w) {
                if (newDestination != null && navBackStackEntry.m5452i().m5574j() == newDestination.m5574j()) {
                    arrayList.add(navBackStackEntry);
                }
            }
            for (NavBackStackEntry navBackStackEntry2 : arrayList) {
                C2706h.m14204e(newDestination, "newDestination");
                navBackStackEntry2.m5457p(newDestination);
            }
        }
    }

    /* renamed from: g0 */
    public void mo5520g0(InterfaceC0992n owner) {
        Lifecycle mo200a;
        C2706h.m14205f(owner, "owner");
        if (C2706h.m14200a(owner, this.f4559o)) {
            return;
        }
        InterfaceC0992n interfaceC0992n = this.f4559o;
        if (interfaceC0992n != null && (mo200a = interfaceC0992n.mo200a()) != null) {
            mo200a.mo5223c(this.f4564t);
        }
        this.f4559o = owner;
        owner.mo200a().mo5221a(this.f4564t);
    }

    /* renamed from: h0 */
    public void mo5521h0(OnBackPressedDispatcher dispatcher) {
        C2706h.m14205f(dispatcher, "dispatcher");
        if (C2706h.m14200a(dispatcher, this.f4560p)) {
            return;
        }
        InterfaceC0992n interfaceC0992n = this.f4559o;
        if (interfaceC0992n == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
        }
        this.f4565u.m231d();
        this.f4560p = dispatcher;
        dispatcher.m220a(interfaceC0992n, this.f4565u);
        Lifecycle mo200a = interfaceC0992n.mo200a();
        mo200a.mo5223c(this.f4564t);
        mo200a.mo5221a(this.f4564t);
    }

    /* renamed from: i0 */
    public void mo5522i0(C0982g0 viewModelStore) {
        C2706h.m14205f(viewModelStore, "viewModelStore");
        C1060f c1060f = this.f4561q;
        C1060f.b bVar = C1060f.f4639e;
        if (C2706h.m14200a(c1060f, bVar.m5640a(viewModelStore))) {
            return;
        }
        if (!m5528w().isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
        }
        this.f4561q = bVar.m5640a(viewModelStore);
    }

    /* renamed from: j0 */
    public final NavBackStackEntry m5523j0(NavBackStackEntry child) {
        C2706h.m14205f(child, "child");
        NavBackStackEntry remove = this.f4555k.remove(child);
        if (remove == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.f4556l.get(remove);
        Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = this.f4568x.get(this.f4567w.m5739d(remove.m5452i().m5576l()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.mo5534e(remove);
            }
            this.f4556l.remove(remove);
        }
        return remove;
    }

    /* renamed from: k0 */
    public final void m5524k0() {
        Object m14121K;
        NavDestination navDestination;
        List<NavBackStackEntry> m14128R;
        InterfaceC2795n<Set<NavBackStackEntry>> m5744c;
        Set<NavBackStackEntry> value;
        List m14128R2;
        List<NavBackStackEntry> m14136Z = C2670u.m14136Z(m5528w());
        if (m14136Z.isEmpty()) {
            return;
        }
        m14121K = C2670u.m14121K(m14136Z);
        NavDestination m5452i = ((NavBackStackEntry) m14121K).m5452i();
        if (m5452i instanceof InterfaceC1056b) {
            m14128R2 = C2670u.m14128R(m14136Z);
            Iterator it = m14128R2.iterator();
            while (it.hasNext()) {
                navDestination = ((NavBackStackEntry) it.next()).m5452i();
                if (!(navDestination instanceof NavGraph) && !(navDestination instanceof InterfaceC1056b)) {
                    break;
                }
            }
        }
        navDestination = null;
        HashMap hashMap = new HashMap();
        m14128R = C2670u.m14128R(m14136Z);
        for (NavBackStackEntry navBackStackEntry : m14128R) {
            Lifecycle.State m5454k = navBackStackEntry.m5454k();
            NavDestination m5452i2 = navBackStackEntry.m5452i();
            if (m5452i != null && m5452i2.m5574j() == m5452i.m5574j()) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                if (m5454k != state) {
                    NavControllerNavigatorState navControllerNavigatorState = this.f4568x.get(m5505F().m5739d(navBackStackEntry.m5452i().m5576l()));
                    if (!C2706h.m14200a((navControllerNavigatorState == null || (m5744c = navControllerNavigatorState.m5744c()) == null || (value = m5744c.getValue()) == null) ? null : Boolean.valueOf(value.contains(navBackStackEntry)), Boolean.TRUE)) {
                        AtomicInteger atomicInteger = this.f4556l.get(navBackStackEntry);
                        boolean z5 = false;
                        if (atomicInteger != null && atomicInteger.get() == 0) {
                            z5 = true;
                        }
                        if (!z5) {
                            hashMap.put(navBackStackEntry, state);
                        }
                    }
                    hashMap.put(navBackStackEntry, Lifecycle.State.STARTED);
                }
                m5452i = m5452i.m5577m();
            } else if (navDestination == null || m5452i2.m5574j() != navDestination.m5574j()) {
                navBackStackEntry.m5458q(Lifecycle.State.CREATED);
            } else {
                if (m5454k == Lifecycle.State.RESUMED) {
                    navBackStackEntry.m5458q(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (m5454k != state2) {
                        hashMap.put(navBackStackEntry, state2);
                    }
                }
                navDestination = navDestination.m5577m();
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : m14136Z) {
            Lifecycle.State state3 = (Lifecycle.State) hashMap.get(navBackStackEntry2);
            if (state3 != null) {
                navBackStackEntry2.m5458q(state3);
            } else {
                navBackStackEntry2.m5459r();
            }
        }
    }

    /* renamed from: p */
    public void m5525p(InterfaceC1043b listener) {
        C2706h.m14205f(listener, "listener");
        this.f4562r.add(listener);
        if (!m5528w().isEmpty()) {
            NavBackStackEntry last = m5528w().last();
            listener.mo5538a(this, last.m5452i(), last.m5451g());
        }
    }

    /* renamed from: s */
    public void mo5526s(boolean z5) {
        this.f4566v = z5;
        m5493l0();
    }

    /* renamed from: t */
    public final NavDestination m5527t(int i6) {
        NavDestination navDestination;
        NavGraph navGraph = this.f4548d;
        if (navGraph == null) {
            return null;
        }
        C2706h.m14202c(navGraph);
        if (navGraph.m5574j() == i6) {
            return this.f4548d;
        }
        NavBackStackEntry m14000i = m5528w().m14000i();
        if (m14000i == null || (navDestination = m14000i.m5452i()) == null) {
            navDestination = this.f4548d;
            C2706h.m14202c(navDestination);
        }
        return m5499u(navDestination, i6);
    }

    /* renamed from: w */
    public C2649d<NavBackStackEntry> m5528w() {
        return this.f4552h;
    }

    /* renamed from: x */
    public NavBackStackEntry m5529x(int i6) {
        NavBackStackEntry navBackStackEntry;
        C2649d<NavBackStackEntry> m5528w = m5528w();
        ListIterator<NavBackStackEntry> listIterator = m5528w.listIterator(m5528w.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntry = null;
                break;
            }
            navBackStackEntry = listIterator.previous();
            if (navBackStackEntry.m5452i().m5574j() == i6) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
        if (navBackStackEntry2 != null) {
            return navBackStackEntry2;
        }
        throw new IllegalArgumentException(("No destination with ID " + i6 + " is on the NavController's back stack. The current destination is " + m5501A()).toString());
    }

    /* renamed from: y */
    public final Context m5530y() {
        return this.f4545a;
    }

    /* renamed from: z */
    public NavBackStackEntry m5531z() {
        return m5528w().m14000i();
    }
}
