package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.C1064i;
import androidx.navigation.C1071p;
import androidx.navigation.C1075t;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.Navigator;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p093n0.C2989c;
import p093n0.C2990d;
import p093n0.C2991e;
import p093n0.C2992f;

/* loaded from: classes.dex */
public class NavHostFragment extends Fragment {

    /* renamed from: l0 */
    public static final C1061a f4642l0 = new C1061a(null);

    /* renamed from: g0 */
    private C1064i f4643g0;

    /* renamed from: h0 */
    private Boolean f4644h0;

    /* renamed from: i0 */
    private View f4645i0;

    /* renamed from: j0 */
    private int f4646j0;

    /* renamed from: k0 */
    private boolean f4647k0;

    /* renamed from: androidx.navigation.fragment.NavHostFragment$a */
    public static final class C1061a {
        private C1061a() {
        }

        public /* synthetic */ C1061a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: G1 */
    private final int m5641G1() {
        int m4554B = m4554B();
        return (m4554B == 0 || m4554B == -1) ? C2991e.nav_host_fragment_container : m4554B;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: B0 */
    public void mo4555B0(Context context, AttributeSet attrs, Bundle bundle) {
        C2706h.m14205f(context, "context");
        C2706h.m14205f(attrs, "attrs");
        super.mo4555B0(context, attrs, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, C1075t.NavHost);
        C2706h.m14204e(obtainStyledAttributes, "context.obtainStyledAttr…yleable.NavHost\n        )");
        int resourceId = obtainStyledAttributes.getResourceId(C1075t.NavHost_navGraph, 0);
        if (resourceId != 0) {
            this.f4646j0 = resourceId;
        }
        C2449h c2449h = C2449h.f11828a;
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attrs, C2992f.NavHostFragment);
        C2706h.m14204e(obtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (obtainStyledAttributes2.getBoolean(C2992f.NavHostFragment_defaultNavHost, false)) {
            this.f4647k0 = true;
        }
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: F1 */
    protected Navigator<? extends C2990d.b> m5642F1() {
        Context m4647q1 = m4647q1();
        C2706h.m14204e(m4647q1, "requireContext()");
        FragmentManager childFragmentManager = m4642p();
        C2706h.m14204e(childFragmentManager, "childFragmentManager");
        return new C2990d(m4647q1, childFragmentManager, m5641G1());
    }

    /* renamed from: H1 */
    protected void m5643H1(NavController navController) {
        C2706h.m14205f(navController, "navController");
        C1071p m5505F = navController.m5505F();
        Context m4647q1 = m4647q1();
        C2706h.m14204e(m4647q1, "requireContext()");
        FragmentManager childFragmentManager = m4642p();
        C2706h.m14204e(childFragmentManager, "childFragmentManager");
        m5505F.m5737b(new C2989c(m4647q1, childFragmentManager));
        navController.m5505F().m5737b(m5642F1());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: I0 */
    public void mo4572I0(boolean z5) {
        C1064i c1064i = this.f4643g0;
        if (c1064i == null) {
            this.f4644h0 = Boolean.valueOf(z5);
        } else if (c1064i != null) {
            c1064i.mo5526s(z5);
        }
    }

    /* renamed from: I1 */
    protected void m5644I1(C1064i navHostController) {
        C2706h.m14205f(navHostController, "navHostController");
        m5643H1(navHostController);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L0 */
    public void mo4578L0(Bundle outState) {
        C2706h.m14205f(outState, "outState");
        super.mo4578L0(outState);
        C1064i c1064i = this.f4643g0;
        C2706h.m14202c(c1064i);
        Bundle m5516c0 = c1064i.m5516c0();
        if (m5516c0 != null) {
            outState.putBundle("android-support-nav:fragment:navControllerState", m5516c0);
        }
        if (this.f4647k0) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i6 = this.f4646j0;
        if (i6 != 0) {
            outState.putInt("android-support-nav:fragment:graphId", i6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: O0 */
    public void mo4584O0(View view, Bundle bundle) {
        C2706h.m14205f(view, "view");
        super.mo4584O0(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        Navigation.m5608f(view, this.f4643g0);
        if (view.getParent() != null) {
            Object parent = view.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view2 = (View) parent;
            this.f4645i0 = view2;
            C2706h.m14202c(view2);
            if (view2.getId() == m4554B()) {
                View view3 = this.f4645i0;
                C2706h.m14202c(view3);
                Navigation.m5608f(view3, this.f4643g0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: m0 */
    public void mo4636m0(Context context) {
        C2706h.m14205f(context, "context");
        super.mo4636m0(context);
        if (this.f4647k0) {
            m4567G().m4809o().mo4898t(this).mo4891i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    @Override // androidx.fragment.app.Fragment
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo4643p0(android.os.Bundle r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.m4647q1()
            java.lang.String r1 = "requireContext()"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            androidx.navigation.i r1 = new androidx.navigation.i
            r1.<init>(r0)
            r6.f4643g0 = r1
            kotlin.jvm.internal.C2706h.m14202c(r1)
            r1.mo5520g0(r6)
        L16:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L3e
            boolean r1 = r0 instanceof androidx.activity.InterfaceC0089h
            if (r1 == 0) goto L32
            androidx.navigation.i r1 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r1)
            androidx.activity.h r0 = (androidx.activity.InterfaceC0089h) r0
            androidx.activity.OnBackPressedDispatcher r0 = r0.mo201c()
            java.lang.String r2 = "context as OnBackPressed…).onBackPressedDispatcher"
            kotlin.jvm.internal.C2706h.m14204e(r0, r2)
            r1.mo5521h0(r0)
            goto L3e
        L32:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            java.lang.String r1 = "context.baseContext"
            kotlin.jvm.internal.C2706h.m14204e(r0, r1)
            goto L16
        L3e:
            androidx.navigation.i r0 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r0)
            java.lang.Boolean r1 = r6.f4644h0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L5b
            if (r1 == 0) goto L53
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5b
            r1 = 1
            goto L5c
        L53:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r7.<init>(r0)
            throw r7
        L5b:
            r1 = 0
        L5c:
            r0.mo5526s(r1)
            r0 = 0
            r6.f4644h0 = r0
            androidx.navigation.i r1 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r1)
            androidx.lifecycle.g0 r4 = r6.mo214t()
            java.lang.String r5 = "viewModelStore"
            kotlin.jvm.internal.C2706h.m14204e(r4, r5)
            r1.mo5522i0(r4)
            androidx.navigation.i r1 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r1)
            r6.m5644I1(r1)
            java.lang.String r1 = "android-support-nav:fragment:graphId"
            if (r7 == 0) goto La5
            java.lang.String r4 = "android-support-nav:fragment:navControllerState"
            android.os.Bundle r4 = r7.getBundle(r4)
            java.lang.String r5 = "android-support-nav:fragment:defaultHost"
            boolean r5 = r7.getBoolean(r5, r3)
            if (r5 == 0) goto L9e
            r6.f4647k0 = r2
            androidx.fragment.app.FragmentManager r2 = r6.m4567G()
            androidx.fragment.app.y r2 = r2.m4809o()
            androidx.fragment.app.y r2 = r2.mo4898t(r6)
            r2.mo4891i()
        L9e:
            int r2 = r7.getInt(r1)
            r6.f4646j0 = r2
            goto La6
        La5:
            r4 = r0
        La6:
            if (r4 == 0) goto Lb0
            androidx.navigation.i r2 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r2)
            r2.m5515a0(r4)
        Lb0:
            int r2 = r6.f4646j0
            if (r2 == 0) goto Lbf
            androidx.navigation.i r0 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r0)
            int r1 = r6.f4646j0
            r0.m5517d0(r1)
            goto Ldb
        Lbf:
            android.os.Bundle r2 = r6.m4640o()
            if (r2 == 0) goto Lc9
            int r3 = r2.getInt(r1)
        Lc9:
            if (r2 == 0) goto Ld1
            java.lang.String r0 = "android-support-nav:fragment:startDestinationArgs"
            android.os.Bundle r0 = r2.getBundle(r0)
        Ld1:
            if (r3 == 0) goto Ldb
            androidx.navigation.i r1 = r6.f4643g0
            kotlin.jvm.internal.C2706h.m14202c(r1)
            r1.m5518e0(r3, r0)
        Ldb:
            super.mo4643p0(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.NavHostFragment.mo4643p0(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C2706h.m14205f(inflater, "inflater");
        Context context = inflater.getContext();
        C2706h.m14204e(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(m5641G1());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w0 */
    public void mo4662w0() {
        super.mo4662w0();
        View view = this.f4645i0;
        if (view != null && Navigation.m5605c(view) == this.f4643g0) {
            Navigation.m5608f(view, null);
        }
        this.f4645i0 = null;
    }
}
