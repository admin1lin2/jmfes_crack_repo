package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0969a;
import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0970a0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.C1003y;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0985i;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.navigation.NavBackStackEntry;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.C2641b;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.InterfaceC2445d;
import p065j0.AbstractC2585a;
import p065j0.C2588d;
import p097n4.InterfaceC3020a;
import p114q0.C3277c;
import p114q0.C3278d;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
public final class NavBackStackEntry implements InterfaceC0992n, InterfaceC0984h0, InterfaceC0985i, InterfaceC3279e {

    /* renamed from: r */
    public static final C1037a f4517r = new C1037a(null);

    /* renamed from: c */
    private final Context f4518c;

    /* renamed from: f */
    private NavDestination f4519f;

    /* renamed from: g */
    private final Bundle f4520g;

    /* renamed from: h */
    private Lifecycle.State f4521h;

    /* renamed from: i */
    private final InterfaceC1070o f4522i;

    /* renamed from: j */
    private final String f4523j;

    /* renamed from: k */
    private final Bundle f4524k;

    /* renamed from: l */
    private C0993o f4525l;

    /* renamed from: m */
    private final C3278d f4526m;

    /* renamed from: n */
    private boolean f4527n;

    /* renamed from: o */
    private final InterfaceC2445d f4528o;

    /* renamed from: p */
    private final InterfaceC2445d f4529p;

    /* renamed from: q */
    private Lifecycle.State f4530q;

    /* renamed from: androidx.navigation.NavBackStackEntry$a */
    public static final class C1037a {
        private C1037a() {
        }

        public /* synthetic */ C1037a(C2704f c2704f) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ NavBackStackEntry m5460b(C1037a c1037a, Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC1070o interfaceC1070o, String str, Bundle bundle2, int i6, Object obj) {
            String str2;
            Bundle bundle3 = (i6 & 4) != 0 ? null : bundle;
            Lifecycle.State state2 = (i6 & 8) != 0 ? Lifecycle.State.CREATED : state;
            InterfaceC1070o interfaceC1070o2 = (i6 & 16) != 0 ? null : interfaceC1070o;
            if ((i6 & 32) != 0) {
                String uuid = UUID.randomUUID().toString();
                C2706h.m14204e(uuid, "randomUUID().toString()");
                str2 = uuid;
            } else {
                str2 = str;
            }
            return c1037a.m5461a(context, navDestination, bundle3, state2, interfaceC1070o2, str2, (i6 & 64) != 0 ? null : bundle2);
        }

        /* renamed from: a */
        public final NavBackStackEntry m5461a(Context context, NavDestination destination, Bundle bundle, Lifecycle.State hostLifecycleState, InterfaceC1070o interfaceC1070o, String id, Bundle bundle2) {
            C2706h.m14205f(destination, "destination");
            C2706h.m14205f(hostLifecycleState, "hostLifecycleState");
            C2706h.m14205f(id, "id");
            return new NavBackStackEntry(context, destination, bundle, hostLifecycleState, interfaceC1070o, id, bundle2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.navigation.NavBackStackEntry$b */
    static final class C1038b extends AbstractC0969a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1038b(InterfaceC3279e owner) {
            super(owner, null);
            C2706h.m14205f(owner, "owner");
        }

        @Override // androidx.lifecycle.AbstractC0969a
        /* renamed from: e */
        protected <T extends AbstractC0974c0> T mo5265e(String key, Class<T> modelClass, C1003y handle) {
            C2706h.m14205f(key, "key");
            C2706h.m14205f(modelClass, "modelClass");
            C2706h.m14205f(handle, "handle");
            return new C1039c(handle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.navigation.NavBackStackEntry$c */
    static final class C1039c extends AbstractC0974c0 {

        /* renamed from: d */
        private final C1003y f4531d;

        public C1039c(C1003y handle) {
            C2706h.m14205f(handle, "handle");
            this.f4531d = handle;
        }

        /* renamed from: g */
        public final C1003y m5462g() {
            return this.f4531d;
        }
    }

    private NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC1070o interfaceC1070o, String str, Bundle bundle2) {
        InterfaceC2445d m13972a;
        InterfaceC2445d m13972a2;
        this.f4518c = context;
        this.f4519f = navDestination;
        this.f4520g = bundle;
        this.f4521h = state;
        this.f4522i = interfaceC1070o;
        this.f4523j = str;
        this.f4524k = bundle2;
        this.f4525l = new C0993o(this);
        this.f4526m = C3278d.f14100d.m16565a(this);
        m13972a = C2641b.m13972a(new InterfaceC3020a<C0970a0>() { // from class: androidx.navigation.NavBackStackEntry$defaultFactory$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final C0970a0 invoke() {
                Context context2;
                context2 = NavBackStackEntry.this.f4518c;
                Context applicationContext = context2 != null ? context2.getApplicationContext() : null;
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                NavBackStackEntry navBackStackEntry = NavBackStackEntry.this;
                return new C0970a0(application, navBackStackEntry, navBackStackEntry.m5451g());
            }
        });
        this.f4528o = m13972a;
        m13972a2 = C2641b.m13972a(new InterfaceC3020a<C1003y>() { // from class: androidx.navigation.NavBackStackEntry$savedStateHandle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p097n4.InterfaceC3020a
            public final C1003y invoke() {
                boolean z5;
                C0993o c0993o;
                z5 = NavBackStackEntry.this.f4527n;
                if (!z5) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
                }
                c0993o = NavBackStackEntry.this.f4525l;
                if (!(c0993o.mo5222b() != Lifecycle.State.DESTROYED)) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                }
                NavBackStackEntry navBackStackEntry = NavBackStackEntry.this;
                return ((NavBackStackEntry.C1039c) new C0976d0(navBackStackEntry, new NavBackStackEntry.C1038b(navBackStackEntry)).m5288a(NavBackStackEntry.C1039c.class)).m5462g();
            }
        });
        this.f4529p = m13972a2;
        this.f4530q = Lifecycle.State.INITIALIZED;
    }

    public /* synthetic */ NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, InterfaceC1070o interfaceC1070o, String str, Bundle bundle2, C2704f c2704f) {
        this(context, navDestination, bundle, state, interfaceC1070o, str, bundle2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry(NavBackStackEntry entry, Bundle bundle) {
        this(entry.f4518c, entry.f4519f, bundle, entry.f4521h, entry.f4522i, entry.f4523j, entry.f4524k);
        C2706h.m14205f(entry, "entry");
        this.f4521h = entry.f4521h;
        m5458q(entry.f4530q);
    }

    /* renamed from: h */
    private final C0970a0 m5450h() {
        return (C0970a0) this.f4528o.getValue();
    }

    @Override // androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public Lifecycle mo200a() {
        return this.f4525l;
    }

    @Override // p114q0.InterfaceC3279e
    /* renamed from: d */
    public C3277c mo202d() {
        return this.f4526m.m16561b();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L83
            boolean r1 = r7 instanceof androidx.navigation.NavBackStackEntry
            if (r1 != 0) goto L9
            goto L83
        L9:
            java.lang.String r1 = r6.f4523j
            androidx.navigation.NavBackStackEntry r7 = (androidx.navigation.NavBackStackEntry) r7
            java.lang.String r2 = r7.f4523j
            boolean r1 = kotlin.jvm.internal.C2706h.m14200a(r1, r2)
            if (r1 == 0) goto L83
            androidx.navigation.NavDestination r1 = r6.f4519f
            androidx.navigation.NavDestination r2 = r7.f4519f
            boolean r1 = kotlin.jvm.internal.C2706h.m14200a(r1, r2)
            if (r1 == 0) goto L83
            androidx.lifecycle.o r1 = r6.f4525l
            androidx.lifecycle.o r2 = r7.f4525l
            boolean r1 = kotlin.jvm.internal.C2706h.m14200a(r1, r2)
            if (r1 == 0) goto L83
            q0.c r1 = r6.mo202d()
            q0.c r2 = r7.mo202d()
            boolean r1 = kotlin.jvm.internal.C2706h.m14200a(r1, r2)
            if (r1 == 0) goto L83
            android.os.Bundle r1 = r6.f4520g
            android.os.Bundle r2 = r7.f4520g
            boolean r1 = kotlin.jvm.internal.C2706h.m14200a(r1, r2)
            r2 = 1
            if (r1 != 0) goto L82
            android.os.Bundle r1 = r6.f4520g
            if (r1 == 0) goto L7f
            java.util.Set r1 = r1.keySet()
            if (r1 == 0) goto L7f
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L54
        L52:
            r7 = 1
            goto L7b
        L54:
            java.util.Iterator r1 = r1.iterator()
        L58:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L52
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            android.os.Bundle r4 = r6.f4520g
            java.lang.Object r4 = r4.get(r3)
            android.os.Bundle r5 = r7.f4520g
            if (r5 == 0) goto L73
            java.lang.Object r3 = r5.get(r3)
            goto L74
        L73:
            r3 = 0
        L74:
            boolean r3 = kotlin.jvm.internal.C2706h.m14200a(r4, r3)
            if (r3 != 0) goto L58
            r7 = 0
        L7b:
            if (r7 != r2) goto L7f
            r7 = 1
            goto L80
        L7f:
            r7 = 0
        L80:
            if (r7 == 0) goto L83
        L82:
            r0 = 1
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavBackStackEntry.equals(java.lang.Object):boolean");
    }

    /* renamed from: g */
    public final Bundle m5451g() {
        return this.f4520g;
    }

    public int hashCode() {
        Set<String> keySet;
        int hashCode = (this.f4523j.hashCode() * 31) + this.f4519f.hashCode();
        Bundle bundle = this.f4520g;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i6 = hashCode * 31;
                Object obj = this.f4520g.get((String) it.next());
                hashCode = i6 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((hashCode * 31) + this.f4525l.hashCode()) * 31) + mo202d().hashCode();
    }

    /* renamed from: i */
    public final NavDestination m5452i() {
        return this.f4519f;
    }

    /* renamed from: j */
    public final String m5453j() {
        return this.f4523j;
    }

    /* renamed from: k */
    public final Lifecycle.State m5454k() {
        return this.f4530q;
    }

    /* renamed from: l */
    public final void m5455l(Lifecycle.Event event) {
        C2706h.m14205f(event, "event");
        Lifecycle.State targetState = event.getTargetState();
        C2706h.m14204e(targetState, "event.targetState");
        this.f4521h = targetState;
        m5459r();
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: m */
    public C0976d0.b mo208m() {
        return m5450h();
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: n */
    public AbstractC2585a mo209n() {
        C2588d c2588d = new C2588d(null, 1, null);
        Context context = this.f4518c;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            c2588d.m13768c(C0976d0.a.f4349g, application);
        }
        c2588d.m13768c(SavedStateHandleSupport.f4312a, this);
        c2588d.m13768c(SavedStateHandleSupport.f4313b, this);
        Bundle bundle = this.f4520g;
        if (bundle != null) {
            c2588d.m13768c(SavedStateHandleSupport.f4314c, bundle);
        }
        return c2588d;
    }

    /* renamed from: o */
    public final void m5456o(Bundle outBundle) {
        C2706h.m14205f(outBundle, "outBundle");
        this.f4526m.m16564e(outBundle);
    }

    /* renamed from: p */
    public final void m5457p(NavDestination navDestination) {
        C2706h.m14205f(navDestination, "<set-?>");
        this.f4519f = navDestination;
    }

    /* renamed from: q */
    public final void m5458q(Lifecycle.State maxState) {
        C2706h.m14205f(maxState, "maxState");
        this.f4530q = maxState;
        m5459r();
    }

    /* renamed from: r */
    public final void m5459r() {
        C0993o c0993o;
        Lifecycle.State state;
        if (!this.f4527n) {
            this.f4526m.m16562c();
            this.f4527n = true;
            if (this.f4522i != null) {
                SavedStateHandleSupport.m5257c(this);
            }
            this.f4526m.m16563d(this.f4524k);
        }
        if (this.f4521h.ordinal() < this.f4530q.ordinal()) {
            c0993o = this.f4525l;
            state = this.f4521h;
        } else {
            c0993o = this.f4525l;
            state = this.f4530q;
        }
        c0993o.m5321o(state);
    }

    @Override // androidx.lifecycle.InterfaceC0984h0
    /* renamed from: t */
    public C0982g0 mo214t() {
        if (!this.f4527n) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (!(this.f4525l.mo5222b() != Lifecycle.State.DESTROYED)) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        InterfaceC1070o interfaceC1070o = this.f4522i;
        if (interfaceC1070o != null) {
            return interfaceC1070o.mo5638a(this.f4523j);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
    }
}
