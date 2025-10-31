package androidx.navigation;

import androidx.lifecycle.AbstractC0974c0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0978e0;
import androidx.lifecycle.C0982g0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p065j0.AbstractC2585a;

/* renamed from: androidx.navigation.f */
/* loaded from: classes.dex */
public final class C1060f extends AbstractC0974c0 implements InterfaceC1070o {

    /* renamed from: e */
    public static final b f4639e = new b(null);

    /* renamed from: f */
    private static final C0976d0.b f4640f = new a();

    /* renamed from: d */
    private final Map<String, C0982g0> f4641d = new LinkedHashMap();

    /* renamed from: androidx.navigation.f$a */
    public static final class a implements C0976d0.b {
        a() {
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: a */
        public <T extends AbstractC0974c0> T mo5039a(Class<T> modelClass) {
            C2706h.m14205f(modelClass, "modelClass");
            return new C1060f();
        }

        @Override // androidx.lifecycle.C0976d0.b
        /* renamed from: b */
        public /* synthetic */ AbstractC0974c0 mo5040b(Class cls, AbstractC2585a abstractC2585a) {
            return C0978e0.m5299b(this, cls, abstractC2585a);
        }
    }

    /* renamed from: androidx.navigation.f$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C1060f m5640a(C0982g0 viewModelStore) {
            C2706h.m14205f(viewModelStore, "viewModelStore");
            return (C1060f) new C0976d0(viewModelStore, C1060f.f4640f, null, 4, null).m5288a(C1060f.class);
        }
    }

    @Override // androidx.navigation.InterfaceC1070o
    /* renamed from: a */
    public C0982g0 mo5638a(String backStackEntryId) {
        C2706h.m14205f(backStackEntryId, "backStackEntryId");
        C0982g0 c0982g0 = this.f4641d.get(backStackEntryId);
        if (c0982g0 != null) {
            return c0982g0;
        }
        C0982g0 c0982g02 = new C0982g0();
        this.f4641d.put(backStackEntryId, c0982g02);
        return c0982g02;
    }

    @Override // androidx.lifecycle.AbstractC0974c0
    /* renamed from: e */
    protected void mo5027e() {
        Iterator<C0982g0> it = this.f4641d.values().iterator();
        while (it.hasNext()) {
            it.next().m5301a();
        }
        this.f4641d.clear();
    }

    /* renamed from: h */
    public final void m5639h(String backStackEntryId) {
        C2706h.m14205f(backStackEntryId, "backStackEntryId");
        C0982g0 remove = this.f4641d.remove(backStackEntryId);
        if (remove != null) {
            remove.m5301a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<String> it = this.f4641d.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "sb.toString()");
        return sb2;
    }
}
