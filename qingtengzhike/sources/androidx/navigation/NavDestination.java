package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.navigation.NavDeepLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C2644a0;
import kotlin.collections.C2649d;
import kotlin.collections.C2663n;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2711m;
import kotlin.sequences.InterfaceC2720g;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C2749s;
import p041f4.C2449h;
import p071k.C2614h;
import p071k.C2615i;
import p086m0.C2959a;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public class NavDestination {

    /* renamed from: n */
    public static final Companion f4596n = new Companion(null);

    /* renamed from: o */
    private static final Map<String, Class<?>> f4597o = new LinkedHashMap();

    /* renamed from: c */
    private final String f4598c;

    /* renamed from: f */
    private NavGraph f4599f;

    /* renamed from: g */
    private String f4600g;

    /* renamed from: h */
    private CharSequence f4601h;

    /* renamed from: i */
    private final List<NavDeepLink> f4602i;

    /* renamed from: j */
    private final C2614h<C1057c> f4603j;

    /* renamed from: k */
    private Map<String, C1058d> f4604k;

    /* renamed from: l */
    private int f4605l;

    /* renamed from: m */
    private String f4606m;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final String m5584a(String str) {
            if (str == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + str;
        }

        /* renamed from: b */
        public final String m5585b(Context context, int i6) {
            String valueOf;
            C2706h.m14205f(context, "context");
            if (i6 <= 16777215) {
                return String.valueOf(i6);
            }
            try {
                valueOf = context.getResources().getResourceName(i6);
            } catch (Resources.NotFoundException unused) {
                valueOf = String.valueOf(i6);
            }
            C2706h.m14204e(valueOf, "try {\n                co….toString()\n            }");
            return valueOf;
        }

        /* renamed from: c */
        public final InterfaceC2720g<NavDestination> m5586c(NavDestination navDestination) {
            InterfaceC2720g<NavDestination> m14246e;
            C2706h.m14205f(navDestination, "<this>");
            m14246e = SequencesKt__SequencesKt.m14246e(navDestination, new InterfaceC3031l<NavDestination, NavDestination>() { // from class: androidx.navigation.NavDestination$Companion$hierarchy$1
                @Override // p097n4.InterfaceC3031l
                public final NavDestination invoke(NavDestination it) {
                    C2706h.m14205f(it, "it");
                    return it.m5577m();
                }
            });
            return m14246e;
        }
    }

    /* renamed from: androidx.navigation.NavDestination$a */
    public static final class C1051a implements Comparable<C1051a> {

        /* renamed from: c */
        private final NavDestination f4607c;

        /* renamed from: f */
        private final Bundle f4608f;

        /* renamed from: g */
        private final boolean f4609g;

        /* renamed from: h */
        private final boolean f4610h;

        /* renamed from: i */
        private final int f4611i;

        public C1051a(NavDestination destination, Bundle bundle, boolean z5, boolean z6, int i6) {
            C2706h.m14205f(destination, "destination");
            this.f4607c = destination;
            this.f4608f = bundle;
            this.f4609g = z5;
            this.f4610h = z6;
            this.f4611i = i6;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C1051a other) {
            C2706h.m14205f(other, "other");
            boolean z5 = this.f4609g;
            if (z5 && !other.f4609g) {
                return 1;
            }
            if (!z5 && other.f4609g) {
                return -1;
            }
            Bundle bundle = this.f4608f;
            if (bundle != null && other.f4608f == null) {
                return 1;
            }
            if (bundle == null && other.f4608f != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = other.f4608f;
                C2706h.m14202c(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z6 = this.f4610h;
            if (z6 && !other.f4610h) {
                return 1;
            }
            if (z6 || !other.f4610h) {
                return this.f4611i - other.f4611i;
            }
            return -1;
        }

        /* renamed from: b */
        public final NavDestination m5588b() {
            return this.f4607c;
        }

        /* renamed from: c */
        public final Bundle m5589c() {
            return this.f4608f;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NavDestination(Navigator<? extends NavDestination> navigator) {
        this(C1071p.f4702b.m5741a(navigator.getClass()));
        C2706h.m14205f(navigator, "navigator");
    }

    public NavDestination(String navigatorName) {
        C2706h.m14205f(navigatorName, "navigatorName");
        this.f4598c = navigatorName;
        this.f4602i = new ArrayList();
        this.f4603j = new C2614h<>();
        this.f4604k = new LinkedHashMap();
    }

    /* renamed from: f */
    public static /* synthetic */ int[] m5565f(NavDestination navDestination, NavDestination navDestination2, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i6 & 1) != 0) {
            navDestination2 = null;
        }
        return navDestination.m5570e(navDestination2);
    }

    /* renamed from: a */
    public final void m5566a(String argumentName, C1058d argument) {
        C2706h.m14205f(argumentName, "argumentName");
        C2706h.m14205f(argument, "argument");
        this.f4604k.put(argumentName, argument);
    }

    /* renamed from: b */
    public final void m5567b(NavDeepLink navDeepLink) {
        C2706h.m14205f(navDeepLink, "navDeepLink");
        Map<String, C1058d> m5572h = m5572h();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, C1058d>> it = m5572h.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, C1058d> next = it.next();
            C1058d value = next.getValue();
            if ((value.m5630c() || value.m5629b()) ? false : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        Set keySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!navDeepLink.m5546e().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            this.f4602i.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.m5550k() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + arrayList).toString());
    }

    /* renamed from: c */
    public final void m5568c(String uriPattern) {
        C2706h.m14205f(uriPattern, "uriPattern");
        m5567b(new NavDeepLink.C1047a().m5555d(uriPattern).m5552a());
    }

    /* renamed from: d */
    public final Bundle m5569d(Bundle bundle) {
        if (bundle == null) {
            Map<String, C1058d> map = this.f4604k;
            if (map == null || map.isEmpty()) {
                return null;
            }
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, C1058d> entry : this.f4604k.entrySet()) {
            entry.getValue().m5631d(entry.getKey(), bundle2);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry<String, C1058d> entry2 : this.f4604k.entrySet()) {
                String key = entry2.getKey();
                C1058d value = entry2.getValue();
                if (!value.m5632e(key, bundle2)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + key + "' in argument bundle. " + value.m5628a().mo5685b() + " expected.").toString());
                }
            }
        }
        return bundle2;
    }

    /* renamed from: e */
    public final int[] m5570e(NavDestination navDestination) {
        int[] m14133W;
        C2649d c2649d = new C2649d();
        NavDestination navDestination2 = this;
        while (true) {
            C2706h.m14202c(navDestination2);
            NavGraph navGraph = navDestination2.f4599f;
            if ((navDestination != null ? navDestination.f4599f : null) != null) {
                NavGraph navGraph2 = navDestination.f4599f;
                C2706h.m14202c(navGraph2);
                if (navGraph2.m5597w(navDestination2.f4605l) == navDestination2) {
                    c2649d.addFirst(navDestination2);
                    break;
                }
            }
            if (navGraph == null || navGraph.m5594C() != navDestination2.f4605l) {
                c2649d.addFirst(navDestination2);
            }
            if (C2706h.m14200a(navGraph, navDestination) || navGraph == null) {
                break;
            }
            navDestination2 = navGraph;
        }
        List m14134X = C2670u.m14134X(c2649d);
        ArrayList arrayList = new ArrayList(C2663n.m14101p(m14134X, 10));
        Iterator it = m14134X.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((NavDestination) it.next()).f4605l));
        }
        m14133W = C2670u.m14133W(arrayList);
        return m14133W;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.equals(java.lang.Object):boolean");
    }

    /* renamed from: g */
    public final C1057c m5571g(int i6) {
        C1057c m13892g = this.f4603j.m13896k() ? null : this.f4603j.m13892g(i6);
        if (m13892g != null) {
            return m13892g;
        }
        NavGraph navGraph = this.f4599f;
        if (navGraph != null) {
            return navGraph.m5571g(i6);
        }
        return null;
    }

    /* renamed from: h */
    public final Map<String, C1058d> m5572h() {
        Map<String, C1058d> m13986i;
        m13986i = C2644a0.m13986i(this.f4604k);
        return m13986i;
    }

    public int hashCode() {
        Set<String> keySet;
        int i6 = this.f4605l * 31;
        String str = this.f4606m;
        int hashCode = i6 + (str != null ? str.hashCode() : 0);
        for (NavDeepLink navDeepLink : this.f4602i) {
            int i7 = hashCode * 31;
            String m5550k = navDeepLink.m5550k();
            int hashCode2 = (i7 + (m5550k != null ? m5550k.hashCode() : 0)) * 31;
            String m5545d = navDeepLink.m5545d();
            int hashCode3 = (hashCode2 + (m5545d != null ? m5545d.hashCode() : 0)) * 31;
            String m5548g = navDeepLink.m5548g();
            hashCode = hashCode3 + (m5548g != null ? m5548g.hashCode() : 0);
        }
        Iterator m13903a = C2615i.m13903a(this.f4603j);
        while (m13903a.hasNext()) {
            C1057c c1057c = (C1057c) m13903a.next();
            int m5624b = ((hashCode * 31) + c1057c.m5624b()) * 31;
            C1066k m5625c = c1057c.m5625c();
            hashCode = m5624b + (m5625c != null ? m5625c.hashCode() : 0);
            Bundle m5623a = c1057c.m5623a();
            if (m5623a != null && (keySet = m5623a.keySet()) != null) {
                C2706h.m14204e(keySet, "keySet()");
                for (String str2 : keySet) {
                    int i8 = hashCode * 31;
                    Bundle m5623a2 = c1057c.m5623a();
                    C2706h.m14202c(m5623a2);
                    Object obj = m5623a2.get(str2);
                    hashCode = i8 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : m5572h().keySet()) {
            int hashCode4 = ((hashCode * 31) + str3.hashCode()) * 31;
            C1058d c1058d = m5572h().get(str3);
            hashCode = hashCode4 + (c1058d != null ? c1058d.hashCode() : 0);
        }
        return hashCode;
    }

    /* renamed from: i */
    public String mo5573i() {
        String str = this.f4600g;
        return str == null ? String.valueOf(this.f4605l) : str;
    }

    /* renamed from: j */
    public final int m5574j() {
        return this.f4605l;
    }

    /* renamed from: k */
    public final CharSequence m5575k() {
        return this.f4601h;
    }

    /* renamed from: l */
    public final String m5576l() {
        return this.f4598c;
    }

    /* renamed from: m */
    public final NavGraph m5577m() {
        return this.f4599f;
    }

    /* renamed from: n */
    public final String m5578n() {
        return this.f4606m;
    }

    /* renamed from: o */
    public C1051a mo5579o(C1062g navDeepLinkRequest) {
        C2706h.m14205f(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.f4602i.isEmpty()) {
            return null;
        }
        C1051a c1051a = null;
        for (NavDeepLink navDeepLink : this.f4602i) {
            Uri m5647c = navDeepLinkRequest.m5647c();
            Bundle m5547f = m5647c != null ? navDeepLink.m5547f(m5647c, m5572h()) : null;
            String m5645a = navDeepLinkRequest.m5645a();
            boolean z5 = m5645a != null && C2706h.m14200a(m5645a, navDeepLink.m5545d());
            String m5646b = navDeepLinkRequest.m5646b();
            int m5549h = m5646b != null ? navDeepLink.m5549h(m5646b) : -1;
            if (m5547f != null || z5 || m5549h > -1) {
                C1051a c1051a2 = new C1051a(this, m5547f, navDeepLink.m5551l(), z5, m5549h);
                if (c1051a == null || c1051a2.compareTo(c1051a) > 0) {
                    c1051a = c1051a2;
                }
            }
        }
        return c1051a;
    }

    /* renamed from: p */
    public void mo5438p(Context context, AttributeSet attrs) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(attrs, "attrs");
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attrs, C2959a.Navigator);
        C2706h.m14204e(obtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        m5583t(obtainAttributes.getString(C2959a.Navigator_route));
        int i6 = C2959a.Navigator_android_id;
        if (obtainAttributes.hasValue(i6)) {
            m5581r(obtainAttributes.getResourceId(i6, 0));
            this.f4600g = f4596n.m5585b(context, this.f4605l);
        }
        this.f4601h = obtainAttributes.getText(C2959a.Navigator_android_label);
        C2449h c2449h = C2449h.f11828a;
        obtainAttributes.recycle();
    }

    /* renamed from: q */
    public final void m5580q(int i6, C1057c action) {
        C2706h.m14205f(action, "action");
        if (mo5439u()) {
            if (!(i6 != 0)) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0".toString());
            }
            this.f4603j.m13898m(i6, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + i6 + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* renamed from: r */
    public final void m5581r(int i6) {
        this.f4605l = i6;
        this.f4600g = null;
    }

    /* renamed from: s */
    public final void m5582s(NavGraph navGraph) {
        this.f4599f = navGraph;
    }

    /* renamed from: t */
    public final void m5583t(String str) {
        boolean m14437r;
        Object obj;
        if (str == null) {
            m5581r(0);
        } else {
            m14437r = C2749s.m14437r(str);
            if (!(!m14437r)) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String m5584a = f4596n.m5584a(str);
            m5581r(m5584a.hashCode());
            m5568c(m5584a);
        }
        List<NavDeepLink> list = this.f4602i;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (C2706h.m14200a(((NavDeepLink) obj).m5550k(), f4596n.m5584a(this.f4606m))) {
                    break;
                }
            }
        }
        C2711m.m14230a(list).remove(obj);
        this.f4606m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "("
            r0.append(r1)
            java.lang.String r1 = r2.f4600g
            if (r1 != 0) goto L24
            java.lang.String r1 = "0x"
            r0.append(r1)
            int r1 = r2.f4605l
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L24:
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r1 = r2.f4606m
            if (r1 == 0) goto L39
            boolean r1 = kotlin.text.C2741k.m14414r(r1)
            if (r1 == 0) goto L37
            goto L39
        L37:
            r1 = 0
            goto L3a
        L39:
            r1 = 1
        L3a:
            if (r1 != 0) goto L46
            java.lang.String r1 = " route="
            r0.append(r1)
            java.lang.String r1 = r2.f4606m
            r0.append(r1)
        L46:
            java.lang.CharSequence r1 = r2.f4601h
            if (r1 == 0) goto L54
            java.lang.String r1 = " label="
            r0.append(r1)
            java.lang.CharSequence r1 = r2.f4601h
            r0.append(r1)
        L54:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "sb.toString()"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.toString():java.lang.String");
    }

    /* renamed from: u */
    public boolean mo5439u() {
        return true;
    }
}
