package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.NavDestination;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.C2662m;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C2749s;
import p041f4.C2449h;
import p071k.C2614h;
import p071k.C2615i;
import p086m0.C2959a;
import p097n4.InterfaceC3031l;
import p104o4.InterfaceC3064a;

/* loaded from: classes.dex */
public class NavGraph extends NavDestination implements Iterable<NavDestination>, InterfaceC3064a {

    /* renamed from: t */
    public static final Companion f4612t = new Companion(null);

    /* renamed from: p */
    private final C2614h<NavDestination> f4613p;

    /* renamed from: q */
    private int f4614q;

    /* renamed from: r */
    private String f4615r;

    /* renamed from: s */
    private String f4616s;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final NavDestination m5601a(NavGraph navGraph) {
            InterfaceC2720g m14246e;
            Object m14256o;
            C2706h.m14205f(navGraph, "<this>");
            m14246e = SequencesKt__SequencesKt.m14246e(navGraph.m5597w(navGraph.m5594C()), new InterfaceC3031l<NavDestination, NavDestination>() { // from class: androidx.navigation.NavGraph$Companion$findStartDestination$1
                @Override // p097n4.InterfaceC3031l
                public final NavDestination invoke(NavDestination it) {
                    C2706h.m14205f(it, "it");
                    if (!(it instanceof NavGraph)) {
                        return null;
                    }
                    NavGraph navGraph2 = (NavGraph) it;
                    return navGraph2.m5597w(navGraph2.m5594C());
                }
            });
            m14256o = SequencesKt___SequencesKt.m14256o(m14246e);
            return (NavDestination) m14256o;
        }
    }

    /* renamed from: androidx.navigation.NavGraph$a */
    public static final class C1052a implements Iterator<NavDestination>, InterfaceC3064a {

        /* renamed from: c */
        private int f4617c = -1;

        /* renamed from: f */
        private boolean f4618f;

        C1052a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NavDestination next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f4618f = true;
            C2614h<NavDestination> m5592A = NavGraph.this.m5592A();
            int i6 = this.f4617c + 1;
            this.f4617c = i6;
            NavDestination m13902q = m5592A.m13902q(i6);
            C2706h.m14204e(m13902q, "nodes.valueAt(++index)");
            return m13902q;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4617c + 1 < NavGraph.this.m5592A().m13901p();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f4618f) {
                throw new IllegalStateException("You must call next() before you can remove an element".toString());
            }
            C2614h<NavDestination> m5592A = NavGraph.this.m5592A();
            m5592A.m13902q(this.f4617c).m5582s(null);
            m5592A.m13899n(this.f4617c);
            this.f4617c--;
            this.f4618f = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator<? extends NavGraph> navGraphNavigator) {
        super(navGraphNavigator);
        C2706h.m14205f(navGraphNavigator, "navGraphNavigator");
        this.f4613p = new C2614h<>();
    }

    /* renamed from: E */
    private final void m5590E(int i6) {
        if (i6 != m5574j()) {
            if (this.f4616s != null) {
                m5591F(null);
            }
            this.f4614q = i6;
            this.f4615r = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i6 + " cannot use the same id as the graph " + this).toString());
    }

    /* renamed from: F */
    private final void m5591F(String str) {
        boolean m14437r;
        int hashCode;
        if (str == null) {
            hashCode = 0;
        } else {
            if (!(!C2706h.m14200a(str, m5578n()))) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            m14437r = C2749s.m14437r(str);
            if (!(!m14437r)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route".toString());
            }
            hashCode = NavDestination.f4596n.m5584a(str).hashCode();
        }
        this.f4614q = hashCode;
        this.f4616s = str;
    }

    /* renamed from: A */
    public final C2614h<NavDestination> m5592A() {
        return this.f4613p;
    }

    /* renamed from: B */
    public final String m5593B() {
        if (this.f4615r == null) {
            String str = this.f4616s;
            if (str == null) {
                str = String.valueOf(this.f4614q);
            }
            this.f4615r = str;
        }
        String str2 = this.f4615r;
        C2706h.m14202c(str2);
        return str2;
    }

    /* renamed from: C */
    public final int m5594C() {
        return this.f4614q;
    }

    /* renamed from: D */
    public final String m5595D() {
        return this.f4616s;
    }

    @Override // androidx.navigation.NavDestination
    public boolean equals(Object obj) {
        InterfaceC2720g m14244c;
        List m14262u;
        if (obj == null || !(obj instanceof NavGraph)) {
            return false;
        }
        m14244c = SequencesKt__SequencesKt.m14244c(C2615i.m13903a(this.f4613p));
        m14262u = SequencesKt___SequencesKt.m14262u(m14244c);
        NavGraph navGraph = (NavGraph) obj;
        Iterator m13903a = C2615i.m13903a(navGraph.f4613p);
        while (m13903a.hasNext()) {
            m14262u.remove((NavDestination) m13903a.next());
        }
        return super.equals(obj) && this.f4613p.m13901p() == navGraph.f4613p.m13901p() && m5594C() == navGraph.m5594C() && m14262u.isEmpty();
    }

    @Override // androidx.navigation.NavDestination
    public int hashCode() {
        int m5594C = m5594C();
        C2614h<NavDestination> c2614h = this.f4613p;
        int m13901p = c2614h.m13901p();
        for (int i6 = 0; i6 < m13901p; i6++) {
            m5594C = (((m5594C * 31) + c2614h.m13897l(i6)) * 31) + c2614h.m13902q(i6).hashCode();
        }
        return m5594C;
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: i */
    public String mo5573i() {
        return m5574j() != 0 ? super.mo5573i() : "the root navigation";
    }

    @Override // java.lang.Iterable
    public final Iterator<NavDestination> iterator() {
        return new C1052a();
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: o */
    public NavDestination.C1051a mo5579o(C1062g navDeepLinkRequest) {
        Comparable m14123M;
        List m14095j;
        Comparable m14123M2;
        C2706h.m14205f(navDeepLinkRequest, "navDeepLinkRequest");
        NavDestination.C1051a mo5579o = super.mo5579o(navDeepLinkRequest);
        ArrayList arrayList = new ArrayList();
        Iterator<NavDestination> it = iterator();
        while (it.hasNext()) {
            NavDestination.C1051a mo5579o2 = it.next().mo5579o(navDeepLinkRequest);
            if (mo5579o2 != null) {
                arrayList.add(mo5579o2);
            }
        }
        m14123M = C2670u.m14123M(arrayList);
        m14095j = C2662m.m14095j(mo5579o, (NavDestination.C1051a) m14123M);
        m14123M2 = C2670u.m14123M(m14095j);
        return (NavDestination.C1051a) m14123M2;
    }

    @Override // androidx.navigation.NavDestination
    /* renamed from: p */
    public void mo5438p(Context context, AttributeSet attrs) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(attrs, "attrs");
        super.mo5438p(context, attrs);
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attrs, C2959a.NavGraphNavigator);
        C2706h.m14204e(obtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        m5590E(obtainAttributes.getResourceId(C2959a.NavGraphNavigator_startDestination, 0));
        this.f4615r = NavDestination.f4596n.m5585b(context, this.f4614q);
        C2449h c2449h = C2449h.f11828a;
        obtainAttributes.recycle();
    }

    @Override // androidx.navigation.NavDestination
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        NavDestination m5599y = m5599y(this.f4616s);
        if (m5599y == null) {
            m5599y = m5597w(m5594C());
        }
        sb.append(" startDestination=");
        if (m5599y == null) {
            str = this.f4616s;
            if (str == null && (str = this.f4615r) == null) {
                str = "0x" + Integer.toHexString(this.f4614q);
            }
        } else {
            sb.append("{");
            sb.append(m5599y.toString());
            str = "}";
        }
        sb.append(str);
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "sb.toString()");
        return sb2;
    }

    /* renamed from: v */
    public final void m5596v(NavDestination node) {
        C2706h.m14205f(node, "node");
        int m5574j = node.m5574j();
        if (!((m5574j == 0 && node.m5578n() == null) ? false : true)) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        }
        if (m5578n() != null && !(!C2706h.m14200a(r1, m5578n()))) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this).toString());
        }
        if (!(m5574j != m5574j())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this).toString());
        }
        NavDestination m13892g = this.f4613p.m13892g(m5574j);
        if (m13892g == node) {
            return;
        }
        if (!(node.m5577m() == null)) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
        }
        if (m13892g != null) {
            m13892g.m5582s(null);
        }
        node.m5582s(this);
        this.f4613p.m13898m(node.m5574j(), node);
    }

    /* renamed from: w */
    public final NavDestination m5597w(int i6) {
        return m5598x(i6, true);
    }

    /* renamed from: x */
    public final NavDestination m5598x(int i6, boolean z5) {
        NavDestination m13892g = this.f4613p.m13892g(i6);
        if (m13892g != null) {
            return m13892g;
        }
        if (!z5 || m5577m() == null) {
            return null;
        }
        NavGraph m5577m = m5577m();
        C2706h.m14202c(m5577m);
        return m5577m.m5597w(i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.navigation.NavDestination m5599y(java.lang.String r3) {
        /*
            r2 = this;
            r0 = 1
            if (r3 == 0) goto Lc
            boolean r1 = kotlin.text.C2741k.m14414r(r3)
            if (r1 == 0) goto La
            goto Lc
        La:
            r1 = 0
            goto Ld
        Lc:
            r1 = 1
        Ld:
            if (r1 != 0) goto L14
            androidx.navigation.NavDestination r3 = r2.m5600z(r3, r0)
            goto L15
        L14:
            r3 = 0
        L15:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavGraph.m5599y(java.lang.String):androidx.navigation.NavDestination");
    }

    /* renamed from: z */
    public final NavDestination m5600z(String route, boolean z5) {
        C2706h.m14205f(route, "route");
        NavDestination m13892g = this.f4613p.m13892g(NavDestination.f4596n.m5584a(route).hashCode());
        if (m13892g != null) {
            return m13892g;
        }
        if (!z5 || m5577m() == null) {
            return null;
        }
        NavGraph m5577m = m5577m();
        C2706h.m14202c(m5577m);
        return m5577m.m5599y(route);
    }
}
