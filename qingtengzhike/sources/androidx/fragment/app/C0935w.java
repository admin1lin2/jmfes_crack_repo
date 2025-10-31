package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.C0664b1;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.Lifecycle;
import p030e0.C2403b;

/* renamed from: androidx.fragment.app.w */
/* loaded from: classes.dex */
class C0935w {

    /* renamed from: a */
    private final C0924n f4126a;

    /* renamed from: b */
    private final C0936x f4127b;

    /* renamed from: c */
    private final Fragment f4128c;

    /* renamed from: d */
    private boolean f4129d = false;

    /* renamed from: e */
    private int f4130e = -1;

    /* renamed from: androidx.fragment.app.w$a */
    class a implements View.OnAttachStateChangeListener {

        /* renamed from: c */
        final /* synthetic */ View f4131c;

        a(View view) {
            this.f4131c = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f4131c.removeOnAttachStateChangeListener(this);
            C0664b1.m3632r0(this.f4131c);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: androidx.fragment.app.w$b */
    static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f4133a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f4133a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4133a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4133a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4133a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C0935w(C0924n c0924n, C0936x c0936x, Fragment fragment) {
        this.f4126a = c0924n;
        this.f4127b = c0936x;
        this.f4128c = fragment;
    }

    C0935w(C0924n c0924n, C0936x c0936x, Fragment fragment, FragmentState fragmentState) {
        this.f4126a = c0924n;
        this.f4127b = c0936x;
        this.f4128c = fragment;
        fragment.f3798g = null;
        fragment.f3799h = null;
        fragment.f3814w = 0;
        fragment.f3811t = false;
        fragment.f3807p = false;
        Fragment fragment2 = fragment.f3803l;
        fragment.f3804m = fragment2 != null ? fragment2.f3801j : null;
        fragment.f3803l = null;
        Bundle bundle = fragmentState.f3945q;
        fragment.f3797f = bundle == null ? new Bundle() : bundle;
    }

    C0935w(C0924n c0924n, C0936x c0936x, ClassLoader classLoader, C0921k c0921k, FragmentState fragmentState) {
        this.f4126a = c0924n;
        this.f4127b = c0936x;
        Fragment m4845f = fragmentState.m4845f(c0921k, classLoader);
        this.f4128c = m4845f;
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + m4845f);
        }
    }

    /* renamed from: l */
    private boolean m5041l(View view) {
        if (view == this.f4128c.f3777M) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f4128c.f3777M) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    private Bundle m5042q() {
        Bundle bundle = new Bundle();
        this.f4128c.m4632k1(bundle);
        this.f4126a.m5005j(this.f4128c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f4128c.f3777M != null) {
            m5059s();
        }
        if (this.f4128c.f3798g != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f4128c.f3798g);
        }
        if (this.f4128c.f3799h != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f4128c.f3799h);
        }
        if (!this.f4128c.f3779O) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f4128c.f3779O);
        }
        return bundle;
    }

    /* renamed from: a */
    void m5043a() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        fragment.m4588Q0(fragment.f3797f);
        C0924n c0924n = this.f4126a;
        Fragment fragment2 = this.f4128c;
        c0924n.m4996a(fragment2, fragment2.f3797f, false);
    }

    /* renamed from: b */
    void m5044b() {
        int m5074j = this.f4127b.m5074j(this.f4128c);
        Fragment fragment = this.f4128c;
        fragment.f3776L.addView(fragment.f3777M, m5074j);
    }

    /* renamed from: c */
    void m5045c() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        Fragment fragment2 = fragment.f3803l;
        C0935w c0935w = null;
        if (fragment2 != null) {
            C0935w m5078n = this.f4127b.m5078n(fragment2.f3801j);
            if (m5078n == null) {
                throw new IllegalStateException("Fragment " + this.f4128c + " declared target fragment " + this.f4128c.f3803l + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f4128c;
            fragment3.f3804m = fragment3.f3803l.f3801j;
            fragment3.f3803l = null;
            c0935w = m5078n;
        } else {
            String str = fragment.f3804m;
            if (str != null && (c0935w = this.f4127b.m5078n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f4128c + " declared target fragment " + this.f4128c.f3804m + " that does not belong to this FragmentManager!");
            }
        }
        if (c0935w != null) {
            c0935w.m5054m();
        }
        Fragment fragment4 = this.f4128c;
        fragment4.f3816y = fragment4.f3815x.m4826w0();
        Fragment fragment5 = this.f4128c;
        fragment5.f3765A = fragment5.f3815x.m4832z0();
        this.f4126a.m5002g(this.f4128c, false);
        this.f4128c.m4590R0();
        this.f4126a.m4997b(this.f4128c, false);
    }

    /* renamed from: d */
    int m5046d() {
        Fragment fragment = this.f4128c;
        if (fragment.f3815x == null) {
            return fragment.f3793c;
        }
        int i6 = this.f4130e;
        int i7 = b.f4133a[fragment.f3786V.ordinal()];
        if (i7 != 1) {
            i6 = i7 != 2 ? i7 != 3 ? i7 != 4 ? Math.min(i6, -1) : Math.min(i6, 0) : Math.min(i6, 1) : Math.min(i6, 5);
        }
        Fragment fragment2 = this.f4128c;
        if (fragment2.f3810s) {
            if (fragment2.f3811t) {
                i6 = Math.max(this.f4130e, 2);
                View view = this.f4128c.f3777M;
                if (view != null && view.getParent() == null) {
                    i6 = Math.min(i6, 2);
                }
            } else {
                i6 = this.f4130e < 4 ? Math.min(i6, fragment2.f3793c) : Math.min(i6, 1);
            }
        }
        if (!this.f4128c.f3807p) {
            i6 = Math.min(i6, 1);
        }
        Fragment fragment3 = this.f4128c;
        ViewGroup viewGroup = fragment3.f3776L;
        SpecialEffectsController.Operation.LifecycleImpact m4869l = viewGroup != null ? SpecialEffectsController.m4858n(viewGroup, fragment3.m4567G()).m4869l(this) : null;
        if (m4869l == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            i6 = Math.min(i6, 6);
        } else if (m4869l == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            i6 = Math.max(i6, 3);
        } else {
            Fragment fragment4 = this.f4128c;
            if (fragment4.f3808q) {
                i6 = fragment4.m4614e0() ? Math.min(i6, 1) : Math.min(i6, -1);
            }
        }
        Fragment fragment5 = this.f4128c;
        if (fragment5.f3778N && fragment5.f3793c < 5) {
            i6 = Math.min(i6, 4);
        }
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i6 + " for " + this.f4128c);
        }
        return i6;
    }

    /* renamed from: e */
    void m5047e() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        if (fragment.f3784T) {
            fragment.m4653s1(fragment.f3797f);
            this.f4128c.f3793c = 1;
            return;
        }
        this.f4126a.m5003h(fragment, fragment.f3797f, false);
        Fragment fragment2 = this.f4128c;
        fragment2.m4595U0(fragment2.f3797f);
        C0924n c0924n = this.f4126a;
        Fragment fragment3 = this.f4128c;
        c0924n.m4998c(fragment3, fragment3.f3797f, false);
    }

    /* renamed from: f */
    void m5048f() {
        String str;
        if (this.f4128c.f3810s) {
            return;
        }
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        LayoutInflater m4605a1 = fragment.m4605a1(fragment.f3797f);
        Fragment fragment2 = this.f4128c;
        ViewGroup viewGroup = fragment2.f3776L;
        if (viewGroup == null) {
            int i6 = fragment2.f3767C;
            if (i6 == 0) {
                viewGroup = null;
            } else {
                if (i6 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f4128c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.f3815x.m4816r0().mo4677h(this.f4128c.f3767C);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f4128c;
                    if (!fragment3.f3812u) {
                        try {
                            str = fragment3.m4579M().getResourceName(this.f4128c.f3767C);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f4128c.f3767C) + " (" + str + ") for fragment " + this.f4128c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.m5018i(this.f4128c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f4128c;
        fragment4.f3776L = viewGroup;
        fragment4.mo4599W0(m4605a1, viewGroup, fragment4.f3797f);
        View view = this.f4128c.f3777M;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f4128c;
            fragment5.f3777M.setTag(C2403b.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                m5044b();
            }
            Fragment fragment6 = this.f4128c;
            if (fragment6.f3769E) {
                fragment6.f3777M.setVisibility(8);
            }
            if (C0664b1.m3594X(this.f4128c.f3777M)) {
                C0664b1.m3632r0(this.f4128c.f3777M);
            } else {
                View view2 = this.f4128c.f3777M;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f4128c.m4639n1();
            C0924n c0924n = this.f4126a;
            Fragment fragment7 = this.f4128c;
            c0924n.m5008m(fragment7, fragment7.f3777M, fragment7.f3797f, false);
            int visibility = this.f4128c.f3777M.getVisibility();
            this.f4128c.m4553A1(this.f4128c.f3777M.getAlpha());
            Fragment fragment8 = this.f4128c;
            if (fragment8.f3776L != null && visibility == 0) {
                View findFocus = fragment8.f3777M.findFocus();
                if (findFocus != null) {
                    this.f4128c.m4666x1(findFocus);
                    if (FragmentManager.m4705J0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.f4128c);
                    }
                }
                this.f4128c.f3777M.setAlpha(0.0f);
            }
        }
        this.f4128c.f3793c = 2;
    }

    /* renamed from: g */
    void m5049g() {
        Fragment m5070f;
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        boolean z5 = true;
        boolean z6 = fragment.f3808q && !fragment.m4614e0();
        if (z6) {
            Fragment fragment2 = this.f4128c;
            if (!fragment2.f3809r) {
                this.f4127b.m5064B(fragment2.f3801j, null);
            }
        }
        if (!(z6 || this.f4127b.m5080p().m5038s(this.f4128c))) {
            String str = this.f4128c.f3804m;
            if (str != null && (m5070f = this.f4127b.m5070f(str)) != null && m5070f.f3771G) {
                this.f4128c.f3803l = m5070f;
            }
            this.f4128c.f3793c = 0;
            return;
        }
        AbstractC0922l<?> abstractC0922l = this.f4128c.f3816y;
        if (abstractC0922l instanceof InterfaceC0984h0) {
            z5 = this.f4127b.m5080p().m5035p();
        } else if (abstractC0922l.m4993n() instanceof Activity) {
            z5 = true ^ ((Activity) abstractC0922l.m4993n()).isChangingConfigurations();
        }
        if ((z6 && !this.f4128c.f3809r) || z5) {
            this.f4127b.m5080p().m5029h(this.f4128c);
        }
        this.f4128c.m4601X0();
        this.f4126a.m4999d(this.f4128c, false);
        for (C0935w c0935w : this.f4127b.m5075k()) {
            if (c0935w != null) {
                Fragment m5053k = c0935w.m5053k();
                if (this.f4128c.f3801j.equals(m5053k.f3804m)) {
                    m5053k.f3803l = this.f4128c;
                    m5053k.f3804m = null;
                }
            }
        }
        Fragment fragment3 = this.f4128c;
        String str2 = fragment3.f3804m;
        if (str2 != null) {
            fragment3.f3803l = this.f4127b.m5070f(str2);
        }
        this.f4127b.m5083s(this);
    }

    /* renamed from: h */
    void m5050h() {
        View view;
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f4128c);
        }
        Fragment fragment = this.f4128c;
        ViewGroup viewGroup = fragment.f3776L;
        if (viewGroup != null && (view = fragment.f3777M) != null) {
            viewGroup.removeView(view);
        }
        this.f4128c.m4602Y0();
        this.f4126a.m5009n(this.f4128c, false);
        Fragment fragment2 = this.f4128c;
        fragment2.f3776L = null;
        fragment2.f3777M = null;
        fragment2.f3788X = null;
        fragment2.f3789Y.mo5235j(null);
        this.f4128c.f3811t = false;
    }

    /* renamed from: i */
    void m5051i() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f4128c);
        }
        this.f4128c.m4604Z0();
        boolean z5 = false;
        this.f4126a.m5000e(this.f4128c, false);
        Fragment fragment = this.f4128c;
        fragment.f3793c = -1;
        fragment.f3816y = null;
        fragment.f3765A = null;
        fragment.f3815x = null;
        if (fragment.f3808q && !fragment.m4614e0()) {
            z5 = true;
        }
        if (z5 || this.f4127b.m5080p().m5038s(this.f4128c)) {
            if (FragmentManager.m4705J0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f4128c);
            }
            this.f4128c.m4603Z();
        }
    }

    /* renamed from: j */
    void m5052j() {
        Fragment fragment = this.f4128c;
        if (fragment.f3810s && fragment.f3811t && !fragment.f3813v) {
            if (FragmentManager.m4705J0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f4128c);
            }
            Fragment fragment2 = this.f4128c;
            fragment2.mo4599W0(fragment2.m4605a1(fragment2.f3797f), null, this.f4128c.f3797f);
            View view = this.f4128c.f3777M;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f4128c;
                fragment3.f3777M.setTag(C2403b.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f4128c;
                if (fragment4.f3769E) {
                    fragment4.f3777M.setVisibility(8);
                }
                this.f4128c.m4639n1();
                C0924n c0924n = this.f4126a;
                Fragment fragment5 = this.f4128c;
                c0924n.m5008m(fragment5, fragment5.f3777M, fragment5.f3797f, false);
                this.f4128c.f3793c = 2;
            }
        }
    }

    /* renamed from: k */
    Fragment m5053k() {
        return this.f4128c;
    }

    /* renamed from: m */
    void m5054m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f4129d) {
            if (FragmentManager.m4705J0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m5053k());
                return;
            }
            return;
        }
        try {
            this.f4129d = true;
            boolean z5 = false;
            while (true) {
                int m5046d = m5046d();
                Fragment fragment = this.f4128c;
                int i6 = fragment.f3793c;
                if (m5046d == i6) {
                    if (!z5 && i6 == -1 && fragment.f3808q && !fragment.m4614e0() && !this.f4128c.f3809r) {
                        if (FragmentManager.m4705J0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f4128c);
                        }
                        this.f4127b.m5080p().m5029h(this.f4128c);
                        this.f4127b.m5083s(this);
                        if (FragmentManager.m4705J0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f4128c);
                        }
                        this.f4128c.m4603Z();
                    }
                    Fragment fragment2 = this.f4128c;
                    if (fragment2.f3782R) {
                        if (fragment2.f3777M != null && (viewGroup = fragment2.f3776L) != null) {
                            SpecialEffectsController m4858n = SpecialEffectsController.m4858n(viewGroup, fragment2.m4567G());
                            if (this.f4128c.f3769E) {
                                m4858n.m4862c(this);
                            } else {
                                m4858n.m4864e(this);
                            }
                        }
                        Fragment fragment3 = this.f4128c;
                        FragmentManager fragmentManager = fragment3.f3815x;
                        if (fragmentManager != null) {
                            fragmentManager.m4762H0(fragment3);
                        }
                        Fragment fragment4 = this.f4128c;
                        fragment4.f3782R = false;
                        fragment4.m4671z0(fragment4.f3769E);
                        this.f4128c.f3817z.m4763I();
                    }
                    return;
                }
                if (m5046d <= i6) {
                    switch (i6 - 1) {
                        case -1:
                            m5051i();
                            break;
                        case 0:
                            if (fragment.f3809r && this.f4127b.m5081q(fragment.f3801j) == null) {
                                m5058r();
                            }
                            m5049g();
                            break;
                        case 1:
                            m5050h();
                            this.f4128c.f3793c = 1;
                            break;
                        case 2:
                            fragment.f3811t = false;
                            fragment.f3793c = 2;
                            break;
                        case 3:
                            if (FragmentManager.m4705J0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f4128c);
                            }
                            Fragment fragment5 = this.f4128c;
                            if (fragment5.f3809r) {
                                m5058r();
                            } else if (fragment5.f3777M != null && fragment5.f3798g == null) {
                                m5059s();
                            }
                            Fragment fragment6 = this.f4128c;
                            if (fragment6.f3777M != null && (viewGroup2 = fragment6.f3776L) != null) {
                                SpecialEffectsController.m4858n(viewGroup2, fragment6.m4567G()).m4863d(this);
                            }
                            this.f4128c.f3793c = 3;
                            break;
                        case 4:
                            m5062v();
                            break;
                        case 5:
                            fragment.f3793c = 5;
                            break;
                        case 6:
                            m5055n();
                            break;
                    }
                } else {
                    switch (i6 + 1) {
                        case 0:
                            m5045c();
                            break;
                        case 1:
                            m5047e();
                            break;
                        case 2:
                            m5052j();
                            m5048f();
                            break;
                        case 3:
                            m5043a();
                            break;
                        case 4:
                            if (fragment.f3777M != null && (viewGroup3 = fragment.f3776L) != null) {
                                SpecialEffectsController.m4858n(viewGroup3, fragment.m4567G()).m4861b(SpecialEffectsController.Operation.State.from(this.f4128c.f3777M.getVisibility()), this);
                            }
                            this.f4128c.f3793c = 4;
                            break;
                        case 5:
                            m5061u();
                            break;
                        case 6:
                            fragment.f3793c = 6;
                            break;
                        case 7:
                            m5057p();
                            break;
                    }
                }
                z5 = true;
            }
        } finally {
            this.f4129d = false;
        }
    }

    /* renamed from: n */
    void m5055n() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f4128c);
        }
        this.f4128c.m4618f1();
        this.f4126a.m5001f(this.f4128c, false);
    }

    /* renamed from: o */
    void m5056o(ClassLoader classLoader) {
        Bundle bundle = this.f4128c.f3797f;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f4128c;
        fragment.f3798g = fragment.f3797f.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f4128c;
        fragment2.f3799h = fragment2.f3797f.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f4128c;
        fragment3.f3804m = fragment3.f3797f.getString("android:target_state");
        Fragment fragment4 = this.f4128c;
        if (fragment4.f3804m != null) {
            fragment4.f3805n = fragment4.f3797f.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f4128c;
        Boolean bool = fragment5.f3800i;
        if (bool != null) {
            fragment5.f3779O = bool.booleanValue();
            this.f4128c.f3800i = null;
        } else {
            fragment5.f3779O = fragment5.f3797f.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f4128c;
        if (fragment6.f3779O) {
            return;
        }
        fragment6.f3778N = true;
    }

    /* renamed from: p */
    void m5057p() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f4128c);
        }
        View m4667y = this.f4128c.m4667y();
        if (m4667y != null && m5041l(m4667y)) {
            boolean requestFocus = m4667y.requestFocus();
            if (FragmentManager.m4705J0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(m4667y);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f4128c);
                sb.append(" resulting in focused view ");
                sb.append(this.f4128c.f3777M.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f4128c.m4666x1(null);
        this.f4128c.m4629j1();
        this.f4126a.m5004i(this.f4128c, false);
        Fragment fragment = this.f4128c;
        fragment.f3797f = null;
        fragment.f3798g = null;
        fragment.f3799h = null;
    }

    /* renamed from: r */
    void m5058r() {
        FragmentState fragmentState = new FragmentState(this.f4128c);
        Fragment fragment = this.f4128c;
        if (fragment.f3793c <= -1 || fragmentState.f3945q != null) {
            fragmentState.f3945q = fragment.f3797f;
        } else {
            Bundle m5042q = m5042q();
            fragmentState.f3945q = m5042q;
            if (this.f4128c.f3804m != null) {
                if (m5042q == null) {
                    fragmentState.f3945q = new Bundle();
                }
                fragmentState.f3945q.putString("android:target_state", this.f4128c.f3804m);
                int i6 = this.f4128c.f3805n;
                if (i6 != 0) {
                    fragmentState.f3945q.putInt("android:target_req_state", i6);
                }
            }
        }
        this.f4127b.m5064B(this.f4128c.f3801j, fragmentState);
    }

    /* renamed from: s */
    void m5059s() {
        if (this.f4128c.f3777M == null) {
            return;
        }
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f4128c + " with view " + this.f4128c.f3777M);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f4128c.f3777M.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f4128c.f3798g = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f4128c.f3788X.m4967h(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f4128c.f3799h = bundle;
    }

    /* renamed from: t */
    void m5060t(int i6) {
        this.f4130e = i6;
    }

    /* renamed from: u */
    void m5061u() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f4128c);
        }
        this.f4128c.m4635l1();
        this.f4126a.m5006k(this.f4128c, false);
    }

    /* renamed from: v */
    void m5062v() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f4128c);
        }
        this.f4128c.m4637m1();
        this.f4126a.m5007l(this.f4128c, false);
    }
}
