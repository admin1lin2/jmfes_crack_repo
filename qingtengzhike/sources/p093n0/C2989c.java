package p093n0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0910c;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.InterfaceC0934v;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.AbstractC1072q;
import androidx.navigation.C1066k;
import androidx.navigation.InterfaceC1056b;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2711m;

@Navigator.InterfaceC1054b("dialog")
/* renamed from: n0.c */
/* loaded from: classes.dex */
public final class C2989c extends Navigator<b> {

    /* renamed from: g */
    private static final a f13120g = new a(null);

    /* renamed from: c */
    private final Context f13121c;

    /* renamed from: d */
    private final FragmentManager f13122d;

    /* renamed from: e */
    private final Set<String> f13123e;

    /* renamed from: f */
    private final InterfaceC0990l f13124f;

    /* renamed from: n0.c$a */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: n0.c$b */
    public static class b extends NavDestination implements InterfaceC1056b {

        /* renamed from: p */
        private String f13125p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Navigator<? extends b> fragmentNavigator) {
            super(fragmentNavigator);
            C2706h.m14205f(fragmentNavigator, "fragmentNavigator");
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            return obj != null && (obj instanceof b) && super.equals(obj) && C2706h.m14200a(this.f13125p, ((b) obj).f13125p);
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.f13125p;
            return hashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: p */
        public void mo5438p(Context context, AttributeSet attrs) {
            C2706h.m14205f(context, "context");
            C2706h.m14205f(attrs, "attrs");
            super.mo5438p(context, attrs);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attrs, C2992f.DialogFragmentNavigator);
            C2706h.m14204e(obtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = obtainAttributes.getString(C2992f.DialogFragmentNavigator_android_name);
            if (string != null) {
                m15222w(string);
            }
            obtainAttributes.recycle();
        }

        /* renamed from: v */
        public final String m15221v() {
            String str = this.f13125p;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set".toString());
            }
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }

        /* renamed from: w */
        public final b m15222w(String className) {
            C2706h.m14205f(className, "className");
            this.f13125p = className;
            return this;
        }
    }

    public C2989c(Context context, FragmentManager fragmentManager) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(fragmentManager, "fragmentManager");
        this.f13121c = context;
        this.f13122d = fragmentManager;
        this.f13123e = new LinkedHashSet();
        this.f13124f = new InterfaceC0990l() { // from class: n0.b
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public final void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                C2989c.m15218p(C2989c.this, interfaceC0992n, event);
            }
        };
    }

    /* renamed from: o */
    private final void m15217o(NavBackStackEntry navBackStackEntry) {
        b bVar = (b) navBackStackEntry.m5452i();
        String m15221v = bVar.m15221v();
        if (m15221v.charAt(0) == '.') {
            m15221v = this.f13121c.getPackageName() + m15221v;
        }
        Fragment mo4836a = this.f13122d.m4819t0().mo4836a(this.f13121c.getClassLoader(), m15221v);
        C2706h.m14204e(mo4836a, "fragmentManager.fragment…ader, className\n        )");
        if (!DialogInterfaceOnCancelListenerC0910c.class.isAssignableFrom(mo4836a.getClass())) {
            throw new IllegalArgumentException(("Dialog destination " + bVar.m15221v() + " is not an instance of DialogFragment").toString());
        }
        DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c = (DialogInterfaceOnCancelListenerC0910c) mo4836a;
        dialogInterfaceOnCancelListenerC0910c.m4663w1(navBackStackEntry.m5451g());
        dialogInterfaceOnCancelListenerC0910c.mo200a().mo5221a(this.f13124f);
        dialogInterfaceOnCancelListenerC0910c.m4960S1(this.f13122d, navBackStackEntry.m5453j());
        m5609b().mo5536h(navBackStackEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final void m15218p(C2989c this$0, InterfaceC0992n source, Lifecycle.Event event) {
        NavBackStackEntry navBackStackEntry;
        Object m14122L;
        C2706h.m14205f(this$0, "this$0");
        C2706h.m14205f(source, "source");
        C2706h.m14205f(event, "event");
        boolean z5 = false;
        if (event == Lifecycle.Event.ON_CREATE) {
            DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c = (DialogInterfaceOnCancelListenerC0910c) source;
            List<NavBackStackEntry> value = this$0.m5609b().m5743b().getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (C2706h.m14200a(((NavBackStackEntry) it.next()).m5453j(), dialogInterfaceOnCancelListenerC0910c.m4593T())) {
                        z5 = true;
                        break;
                    }
                }
            }
            if (z5) {
                return;
            }
            dialogInterfaceOnCancelListenerC0910c.m4952I1();
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c2 = (DialogInterfaceOnCancelListenerC0910c) source;
            if (dialogInterfaceOnCancelListenerC0910c2.m4958Q1().isShowing()) {
                return;
            }
            List<NavBackStackEntry> value2 = this$0.m5609b().m5743b().getValue();
            ListIterator<NavBackStackEntry> listIterator = value2.listIterator(value2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    navBackStackEntry = null;
                    break;
                } else {
                    navBackStackEntry = listIterator.previous();
                    if (C2706h.m14200a(navBackStackEntry.m5453j(), dialogInterfaceOnCancelListenerC0910c2.m4593T())) {
                        break;
                    }
                }
            }
            if (navBackStackEntry == null) {
                throw new IllegalStateException(("Dialog " + dialogInterfaceOnCancelListenerC0910c2 + " has already been popped off of the Navigation back stack").toString());
            }
            NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
            m14122L = C2670u.m14122L(value2);
            if (!C2706h.m14200a(m14122L, navBackStackEntry2)) {
                Log.i("DialogFragmentNavigator", "Dialog " + dialogInterfaceOnCancelListenerC0910c2 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            this$0.mo5616j(navBackStackEntry2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final void m15219q(C2989c this$0, FragmentManager fragmentManager, Fragment childFragment) {
        C2706h.m14205f(this$0, "this$0");
        C2706h.m14205f(fragmentManager, "<anonymous parameter 0>");
        C2706h.m14205f(childFragment, "childFragment");
        Set<String> set = this$0.f13123e;
        if (C2711m.m14230a(set).remove(childFragment.m4593T())) {
            childFragment.mo200a().mo5221a(this$0.f13124f);
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: e */
    public void mo5611e(List<NavBackStackEntry> entries, C1066k c1066k, Navigator.InterfaceC1053a interfaceC1053a) {
        C2706h.m14205f(entries, "entries");
        if (this.f13122d.m4776Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<NavBackStackEntry> it = entries.iterator();
        while (it.hasNext()) {
            m15217o(it.next());
        }
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: f */
    public void mo5612f(AbstractC1072q state) {
        Lifecycle mo200a;
        C2706h.m14205f(state, "state");
        super.mo5612f(state);
        for (NavBackStackEntry navBackStackEntry : state.m5743b().getValue()) {
            DialogInterfaceOnCancelListenerC0910c dialogInterfaceOnCancelListenerC0910c = (DialogInterfaceOnCancelListenerC0910c) this.f13122d.m4798i0(navBackStackEntry.m5453j());
            if (dialogInterfaceOnCancelListenerC0910c == null || (mo200a = dialogInterfaceOnCancelListenerC0910c.mo200a()) == null) {
                this.f13123e.add(navBackStackEntry.m5453j());
            } else {
                mo200a.mo5221a(this.f13124f);
            }
        }
        this.f13122d.m4802k(new InterfaceC0934v() { // from class: n0.a
            @Override // androidx.fragment.app.InterfaceC0934v
            /* renamed from: b */
            public final void mo4698b(FragmentManager fragmentManager, Fragment fragment) {
                C2989c.m15219q(C2989c.this, fragmentManager, fragment);
            }
        });
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: j */
    public void mo5616j(NavBackStackEntry popUpTo, boolean z5) {
        List m14128R;
        C2706h.m14205f(popUpTo, "popUpTo");
        if (this.f13122d.m4776Q0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List<NavBackStackEntry> value = m5609b().m5743b().getValue();
        m14128R = C2670u.m14128R(value.subList(value.indexOf(popUpTo), value.size()));
        Iterator it = m14128R.iterator();
        while (it.hasNext()) {
            Fragment m4798i0 = this.f13122d.m4798i0(((NavBackStackEntry) it.next()).m5453j());
            if (m4798i0 != null) {
                m4798i0.mo200a().mo5223c(this.f13124f);
                ((DialogInterfaceOnCancelListenerC0910c) m4798i0).m4952I1();
            }
        }
        m5609b().mo5535g(popUpTo, z5);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public b mo5429a() {
        return new b(this);
    }
}
