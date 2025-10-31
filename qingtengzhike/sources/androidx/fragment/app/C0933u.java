package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0978e0;
import androidx.lifecycle.C0982g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import p065j0.AbstractC2585a;

/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
final class C0933u extends AbstractC0974c0 {

    /* renamed from: k */
    private static final C0976d0.b f4118k = new a();

    /* renamed from: g */
    private final boolean f4122g;

    /* renamed from: d */
    private final HashMap<String, Fragment> f4119d = new HashMap<>();

    /* renamed from: e */
    private final HashMap<String, C0933u> f4120e = new HashMap<>();

    /* renamed from: f */
    private final HashMap<String, C0982g0> f4121f = new HashMap<>();

    /* renamed from: h */
    private boolean f4123h = false;

    /* renamed from: i */
    private boolean f4124i = false;

    /* renamed from: j */
    private boolean f4125j = false;

    /* renamed from: androidx.fragment.app.u$a */
    class a implements C0976d0.b {
        a() {
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: a */
        public <T extends AbstractC0974c0> T mo5039a(Class<T> cls) {
            return new C0933u(true);
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: b */
        public /* synthetic */ AbstractC0974c0 mo5040b(Class cls, AbstractC2585a abstractC2585a) {
            return C0978e0.m5299b(this, cls, abstractC2585a);
        }
    }

    C0933u(boolean z5) {
        this.f4122g = z5;
    }

    /* renamed from: j */
    private void m5025j(String str) {
        C0933u c0933u = this.f4120e.get(str);
        if (c0933u != null) {
            c0933u.mo5027e();
            this.f4120e.remove(str);
        }
        C0982g0 c0982g0 = this.f4121f.get(str);
        if (c0982g0 != null) {
            c0982g0.m5301a();
            this.f4121f.remove(str);
        }
    }

    /* renamed from: m */
    static C0933u m5026m(C0982g0 c0982g0) {
        return (C0933u) new C0976d0(c0982g0, f4118k).m5288a(C0933u.class);
    }

    @Override // androidx.lifecycle.AbstractC0974c0
    /* renamed from: e */
    protected void mo5027e() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4123h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0933u.class != obj.getClass()) {
            return false;
        }
        C0933u c0933u = (C0933u) obj;
        return this.f4119d.equals(c0933u.f4119d) && this.f4120e.equals(c0933u.f4120e) && this.f4121f.equals(c0933u.f4121f);
    }

    /* renamed from: g */
    void m5028g(Fragment fragment) {
        if (this.f4125j) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4119d.containsKey(fragment.f3801j)) {
                return;
            }
            this.f4119d.put(fragment.f3801j, fragment);
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* renamed from: h */
    void m5029h(Fragment fragment) {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m5025j(fragment.f3801j);
    }

    public int hashCode() {
        return (((this.f4119d.hashCode() * 31) + this.f4120e.hashCode()) * 31) + this.f4121f.hashCode();
    }

    /* renamed from: i */
    void m5030i(String str) {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m5025j(str);
    }

    /* renamed from: k */
    Fragment m5031k(String str) {
        return this.f4119d.get(str);
    }

    /* renamed from: l */
    C0933u m5032l(Fragment fragment) {
        C0933u c0933u = this.f4120e.get(fragment.f3801j);
        if (c0933u != null) {
            return c0933u;
        }
        C0933u c0933u2 = new C0933u(this.f4122g);
        this.f4120e.put(fragment.f3801j, c0933u2);
        return c0933u2;
    }

    /* renamed from: n */
    Collection<Fragment> m5033n() {
        return new ArrayList(this.f4119d.values());
    }

    /* renamed from: o */
    C0982g0 m5034o(Fragment fragment) {
        C0982g0 c0982g0 = this.f4121f.get(fragment.f3801j);
        if (c0982g0 != null) {
            return c0982g0;
        }
        C0982g0 c0982g02 = new C0982g0();
        this.f4121f.put(fragment.f3801j, c0982g02);
        return c0982g02;
    }

    /* renamed from: p */
    boolean m5035p() {
        return this.f4123h;
    }

    /* renamed from: q */
    void m5036q(Fragment fragment) {
        if (this.f4125j) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f4119d.remove(fragment.f3801j) != null) && FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: r */
    void m5037r(boolean z5) {
        this.f4125j = z5;
    }

    /* renamed from: s */
    boolean m5038s(Fragment fragment) {
        if (this.f4119d.containsKey(fragment.f3801j)) {
            return this.f4122g ? this.f4123h : !this.f4124i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f4119d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f4120e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f4121f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
