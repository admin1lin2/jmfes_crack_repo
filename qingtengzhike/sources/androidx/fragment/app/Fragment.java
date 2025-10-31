package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.AbstractC0496w;
import androidx.core.view.C0762t;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.C0970a0;
import androidx.lifecycle.C0976d0;
import androidx.lifecycle.C0982g0;
import androidx.lifecycle.C0986i0;
import androidx.lifecycle.C0988j0;
import androidx.lifecycle.C0993o;
import androidx.lifecycle.C0997s;
import androidx.lifecycle.InterfaceC0984h0;
import androidx.lifecycle.InterfaceC0985i;
import androidx.lifecycle.InterfaceC0990l;
import androidx.lifecycle.InterfaceC0992n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.loader.app.AbstractC1005a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p065j0.AbstractC2585a;
import p065j0.C2588d;
import p114q0.C3277c;
import p114q0.C3278d;
import p114q0.C3280f;
import p114q0.InterfaceC3279e;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0992n, InterfaceC0984h0, InterfaceC0985i, InterfaceC3279e {

    /* renamed from: f0 */
    static final Object f3764f0 = new Object();

    /* renamed from: A */
    Fragment f3765A;

    /* renamed from: B */
    int f3766B;

    /* renamed from: C */
    int f3767C;

    /* renamed from: D */
    String f3768D;

    /* renamed from: E */
    boolean f3769E;

    /* renamed from: F */
    boolean f3770F;

    /* renamed from: G */
    boolean f3771G;

    /* renamed from: H */
    boolean f3772H;

    /* renamed from: I */
    boolean f3773I;

    /* renamed from: J */
    boolean f3774J;

    /* renamed from: K */
    private boolean f3775K;

    /* renamed from: L */
    ViewGroup f3776L;

    /* renamed from: M */
    View f3777M;

    /* renamed from: N */
    boolean f3778N;

    /* renamed from: O */
    boolean f3779O;

    /* renamed from: P */
    C0875f f3780P;

    /* renamed from: Q */
    Runnable f3781Q;

    /* renamed from: R */
    boolean f3782R;

    /* renamed from: S */
    LayoutInflater f3783S;

    /* renamed from: T */
    boolean f3784T;

    /* renamed from: U */
    public String f3785U;

    /* renamed from: V */
    Lifecycle.State f3786V;

    /* renamed from: W */
    C0993o f3787W;

    /* renamed from: X */
    C0911c0 f3788X;

    /* renamed from: Y */
    C0997s<InterfaceC0992n> f3789Y;

    /* renamed from: Z */
    C0976d0.b f3790Z;

    /* renamed from: a0 */
    C3278d f3791a0;

    /* renamed from: b0 */
    private int f3792b0;

    /* renamed from: c */
    int f3793c;

    /* renamed from: c0 */
    private final AtomicInteger f3794c0;

    /* renamed from: d0 */
    private final ArrayList<AbstractC0877h> f3795d0;

    /* renamed from: e0 */
    private final AbstractC0877h f3796e0;

    /* renamed from: f */
    Bundle f3797f;

    /* renamed from: g */
    SparseArray<Parcelable> f3798g;

    /* renamed from: h */
    Bundle f3799h;

    /* renamed from: i */
    Boolean f3800i;

    /* renamed from: j */
    String f3801j;

    /* renamed from: k */
    Bundle f3802k;

    /* renamed from: l */
    Fragment f3803l;

    /* renamed from: m */
    String f3804m;

    /* renamed from: n */
    int f3805n;

    /* renamed from: o */
    private Boolean f3806o;

    /* renamed from: p */
    boolean f3807p;

    /* renamed from: q */
    boolean f3808q;

    /* renamed from: r */
    boolean f3809r;

    /* renamed from: s */
    boolean f3810s;

    /* renamed from: t */
    boolean f3811t;

    /* renamed from: u */
    boolean f3812u;

    /* renamed from: v */
    boolean f3813v;

    /* renamed from: w */
    int f3814w;

    /* renamed from: x */
    FragmentManager f3815x;

    /* renamed from: y */
    AbstractC0922l<?> f3816y;

    /* renamed from: z */
    FragmentManager f3817z;

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0869a();

        /* renamed from: c */
        final Bundle f3819c;

        /* renamed from: androidx.fragment.app.Fragment$SavedState$a */
        class C0869a implements Parcelable.ClassLoaderCreator<SavedState> {
            C0869a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f3819c = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeBundle(this.f3819c);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$a */
    class RunnableC0870a implements Runnable {
        RunnableC0870a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m4564E1();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$b */
    class C0871b extends AbstractC0877h {
        C0871b() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0877h
        /* renamed from: a */
        void mo4676a() {
            Fragment.this.f3791a0.m16562c();
            SavedStateHandleSupport.m5257c(Fragment.this);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$c */
    class RunnableC0872c implements Runnable {
        RunnableC0872c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m4606b(false);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$d */
    class RunnableC0873d implements Runnable {

        /* renamed from: c */
        final /* synthetic */ SpecialEffectsController f3823c;

        RunnableC0873d(SpecialEffectsController specialEffectsController) {
            this.f3823c = specialEffectsController;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3823c.m4866g();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$e */
    class C0874e extends AbstractC0919i {
        C0874e() {
        }

        @Override // androidx.fragment.app.AbstractC0919i
        /* renamed from: h */
        public View mo4677h(int i6) {
            View view = Fragment.this.f3777M;
            if (view != null) {
                return view.findViewById(i6);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC0919i
        /* renamed from: i */
        public boolean mo4678i() {
            return Fragment.this.f3777M != null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$f */
    static class C0875f {

        /* renamed from: a */
        View f3826a;

        /* renamed from: b */
        boolean f3827b;

        /* renamed from: c */
        int f3828c;

        /* renamed from: d */
        int f3829d;

        /* renamed from: e */
        int f3830e;

        /* renamed from: f */
        int f3831f;

        /* renamed from: g */
        int f3832g;

        /* renamed from: h */
        ArrayList<String> f3833h;

        /* renamed from: i */
        ArrayList<String> f3834i;

        /* renamed from: j */
        Object f3835j = null;

        /* renamed from: k */
        Object f3836k;

        /* renamed from: l */
        Object f3837l;

        /* renamed from: m */
        Object f3838m;

        /* renamed from: n */
        Object f3839n;

        /* renamed from: o */
        Object f3840o;

        /* renamed from: p */
        Boolean f3841p;

        /* renamed from: q */
        Boolean f3842q;

        /* renamed from: r */
        float f3843r;

        /* renamed from: s */
        View f3844s;

        /* renamed from: t */
        boolean f3845t;

        C0875f() {
            Object obj = Fragment.f3764f0;
            this.f3836k = obj;
            this.f3837l = null;
            this.f3838m = obj;
            this.f3839n = null;
            this.f3840o = obj;
            this.f3843r = 1.0f;
            this.f3844s = null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$g */
    static class C0876g {
        /* renamed from: a */
        static void m4679a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$h */
    private static abstract class AbstractC0877h {
        private AbstractC0877h() {
        }

        /* synthetic */ AbstractC0877h(RunnableC0870a runnableC0870a) {
            this();
        }

        /* renamed from: a */
        abstract void mo4676a();
    }

    public Fragment() {
        this.f3793c = -1;
        this.f3801j = UUID.randomUUID().toString();
        this.f3804m = null;
        this.f3806o = null;
        this.f3817z = new C0932t();
        this.f3774J = true;
        this.f3779O = true;
        this.f3781Q = new RunnableC0870a();
        this.f3786V = Lifecycle.State.RESUMED;
        this.f3789Y = new C0997s<>();
        this.f3794c0 = new AtomicInteger();
        this.f3795d0 = new ArrayList<>();
        this.f3796e0 = new C0871b();
        m4546Y();
    }

    public Fragment(int i6) {
        this();
        this.f3792b0 = i6;
    }

    /* renamed from: D */
    private int m4544D() {
        Lifecycle.State state = this.f3786V;
        return (state == Lifecycle.State.INITIALIZED || this.f3765A == null) ? state.ordinal() : Math.min(state.ordinal(), this.f3765A.m4544D());
    }

    /* renamed from: U */
    private Fragment m4545U(boolean z5) {
        String str;
        if (z5) {
            FragmentStrictMode.m5017h(this);
        }
        Fragment fragment = this.f3803l;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f3815x;
        if (fragmentManager == null || (str = this.f3804m) == null) {
            return null;
        }
        return fragmentManager.m4793f0(str);
    }

    /* renamed from: Y */
    private void m4546Y() {
        this.f3787W = new C0993o(this);
        this.f3791a0 = C3278d.m16560a(this);
        this.f3790Z = null;
        if (this.f3795d0.contains(this.f3796e0)) {
            return;
        }
        m4549o1(this.f3796e0);
    }

    @Deprecated
    /* renamed from: a0 */
    public static Fragment m4547a0(Context context, String str, Bundle bundle) {
        try {
            Fragment newInstance = C0921k.m4991d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(newInstance.getClass().getClassLoader());
                newInstance.m4663w1(bundle);
            }
            return newInstance;
        } catch (IllegalAccessException e6) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e6);
        } catch (java.lang.InstantiationException e7) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e7);
        } catch (NoSuchMethodException e8) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e8);
        } catch (InvocationTargetException e9) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e9);
        }
    }

    /* renamed from: g */
    private C0875f m4548g() {
        if (this.f3780P == null) {
            this.f3780P = new C0875f();
        }
        return this.f3780P;
    }

    /* renamed from: o1 */
    private void m4549o1(AbstractC0877h abstractC0877h) {
        if (this.f3793c >= 0) {
            abstractC0877h.mo4676a();
        } else {
            this.f3795d0.add(abstractC0877h);
        }
    }

    /* renamed from: t1 */
    private void m4550t1() {
        if (FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f3777M != null) {
            m4657u1(this.f3797f);
        }
        this.f3797f = null;
    }

    /* renamed from: A */
    public final Object m4551A() {
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        if (abstractC0922l == null) {
            return null;
        }
        return abstractC0922l.mo4700x();
    }

    @Deprecated
    /* renamed from: A0 */
    public void m4552A0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f3775K = true;
    }

    /* renamed from: A1 */
    void m4553A1(float f6) {
        m4548g().f3843r = f6;
    }

    /* renamed from: B */
    public final int m4554B() {
        return this.f3766B;
    }

    /* renamed from: B0 */
    public void mo4555B0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f3775K = true;
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        Activity m4992m = abstractC0922l == null ? null : abstractC0922l.m4992m();
        if (m4992m != null) {
            this.f3775K = false;
            m4552A0(m4992m, attributeSet, bundle);
        }
    }

    /* renamed from: B1 */
    void m4556B1(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m4548g();
        C0875f c0875f = this.f3780P;
        c0875f.f3833h = arrayList;
        c0875f.f3834i = arrayList2;
    }

    @Deprecated
    /* renamed from: C */
    public LayoutInflater m4557C(Bundle bundle) {
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        if (abstractC0922l == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater mo4701y = abstractC0922l.mo4701y();
        C0762t.m4056a(mo4701y, this.f3817z.m4828x0());
        return mo4701y;
    }

    /* renamed from: C0 */
    public void m4558C0(boolean z5) {
    }

    /* renamed from: C1 */
    public void m4559C1(@SuppressLint({"UnknownNullness"}) Intent intent) {
        m4561D1(intent, null);
    }

    @Deprecated
    /* renamed from: D0 */
    public boolean m4560D0(MenuItem menuItem) {
        return false;
    }

    /* renamed from: D1 */
    public void m4561D1(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        if (abstractC0922l != null) {
            abstractC0922l.m4995z(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: E */
    int m4562E() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 0;
        }
        return c0875f.f3832g;
    }

    @Deprecated
    /* renamed from: E0 */
    public void m4563E0(Menu menu) {
    }

    /* renamed from: E1 */
    public void m4564E1() {
        if (this.f3780P == null || !m4548g().f3845t) {
            return;
        }
        if (this.f3816y == null) {
            m4548g().f3845t = false;
        } else if (Looper.myLooper() != this.f3816y.m4994s().getLooper()) {
            this.f3816y.m4994s().postAtFrontOfQueue(new RunnableC0872c());
        } else {
            m4606b(true);
        }
    }

    /* renamed from: F */
    public final Fragment m4565F() {
        return this.f3765A;
    }

    /* renamed from: F0 */
    public void m4566F0() {
        this.f3775K = true;
    }

    /* renamed from: G */
    public final FragmentManager m4567G() {
        FragmentManager fragmentManager = this.f3815x;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: G0 */
    public void m4568G0(boolean z5) {
    }

    /* renamed from: H */
    boolean m4569H() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return false;
        }
        return c0875f.f3827b;
    }

    @Deprecated
    /* renamed from: H0 */
    public void m4570H0(Menu menu) {
    }

    /* renamed from: I */
    int m4571I() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 0;
        }
        return c0875f.f3830e;
    }

    /* renamed from: I0 */
    public void mo4572I0(boolean z5) {
    }

    /* renamed from: J */
    int m4573J() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 0;
        }
        return c0875f.f3831f;
    }

    @Deprecated
    /* renamed from: J0 */
    public void mo4574J0(int i6, String[] strArr, int[] iArr) {
    }

    /* renamed from: K */
    float m4575K() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 1.0f;
        }
        return c0875f.f3843r;
    }

    /* renamed from: K0 */
    public void mo4576K0() {
        this.f3775K = true;
    }

    /* renamed from: L */
    public Object m4577L() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        Object obj = c0875f.f3838m;
        return obj == f3764f0 ? m4661w() : obj;
    }

    /* renamed from: L0 */
    public void mo4578L0(Bundle bundle) {
    }

    /* renamed from: M */
    public final Resources m4579M() {
        return m4647q1().getResources();
    }

    /* renamed from: M0 */
    public void mo4580M0() {
        this.f3775K = true;
    }

    /* renamed from: N */
    public Object m4581N() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        Object obj = c0875f.f3836k;
        return obj == f3764f0 ? m4651s() : obj;
    }

    /* renamed from: N0 */
    public void mo4582N0() {
        this.f3775K = true;
    }

    /* renamed from: O */
    public Object m4583O() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        return c0875f.f3839n;
    }

    /* renamed from: O0 */
    public void mo4584O0(View view, Bundle bundle) {
    }

    /* renamed from: P */
    public Object m4585P() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        Object obj = c0875f.f3840o;
        return obj == f3764f0 ? m4583O() : obj;
    }

    /* renamed from: P0 */
    public void mo4586P0(Bundle bundle) {
        this.f3775K = true;
    }

    /* renamed from: Q */
    ArrayList<String> m4587Q() {
        ArrayList<String> arrayList;
        C0875f c0875f = this.f3780P;
        return (c0875f == null || (arrayList = c0875f.f3833h) == null) ? new ArrayList<>() : arrayList;
    }

    /* renamed from: Q0 */
    void m4588Q0(Bundle bundle) {
        this.f3817z.m4782X0();
        this.f3793c = 3;
        this.f3775K = false;
        mo4628j0(bundle);
        if (this.f3775K) {
            m4550t1();
            this.f3817z.m4827x();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    /* renamed from: R */
    ArrayList<String> m4589R() {
        ArrayList<String> arrayList;
        C0875f c0875f = this.f3780P;
        return (c0875f == null || (arrayList = c0875f.f3834i) == null) ? new ArrayList<>() : arrayList;
    }

    /* renamed from: R0 */
    void m4590R0() {
        Iterator<AbstractC0877h> it = this.f3795d0.iterator();
        while (it.hasNext()) {
            it.next().mo4676a();
        }
        this.f3795d0.clear();
        this.f3817z.m4806m(this.f3816y, mo4613e(), this);
        this.f3793c = 0;
        this.f3775K = false;
        mo4636m0(this.f3816y.m4993n());
        if (this.f3775K) {
            this.f3815x.m4761H(this);
            this.f3817z.m4829y();
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    /* renamed from: S */
    public final String m4591S(int i6) {
        return m4579M().getString(i6);
    }

    /* renamed from: S0 */
    void m4592S0(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    /* renamed from: T */
    public final String m4593T() {
        return this.f3768D;
    }

    /* renamed from: T0 */
    boolean m4594T0(MenuItem menuItem) {
        if (this.f3769E) {
            return false;
        }
        if (m4641o0(menuItem)) {
            return true;
        }
        return this.f3817z.m4748A(menuItem);
    }

    /* renamed from: U0 */
    void m4595U0(Bundle bundle) {
        this.f3817z.m4782X0();
        this.f3793c = 1;
        this.f3775K = false;
        this.f3787W.mo5221a(new InterfaceC0990l() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.InterfaceC0990l
            /* renamed from: d */
            public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
                View view;
                if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.f3777M) == null) {
                    return;
                }
                C0876g.m4679a(view);
            }
        });
        this.f3791a0.m16563d(bundle);
        mo4643p0(bundle);
        this.f3784T = true;
        if (this.f3775K) {
            this.f3787W.m5319h(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* renamed from: V */
    public View m4596V() {
        return this.f3777M;
    }

    /* renamed from: V0 */
    boolean m4597V0(Menu menu, MenuInflater menuInflater) {
        boolean z5 = false;
        if (this.f3769E) {
            return false;
        }
        if (this.f3773I && this.f3774J) {
            m4652s0(menu, menuInflater);
            z5 = true;
        }
        return z5 | this.f3817z.m4752C(menu, menuInflater);
    }

    /* renamed from: W */
    public InterfaceC0992n m4598W() {
        C0911c0 c0911c0 = this.f3788X;
        if (c0911c0 != null) {
            return c0911c0;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* renamed from: W0 */
    void mo4599W0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f3817z.m4782X0();
        this.f3813v = true;
        this.f3788X = new C0911c0(this, mo214t());
        View mo4654t0 = mo4654t0(layoutInflater, viewGroup, bundle);
        this.f3777M = mo4654t0;
        if (mo4654t0 == null) {
            if (this.f3788X.m4965f()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f3788X = null;
        } else {
            this.f3788X.m4964e();
            C0986i0.m5306a(this.f3777M, this.f3788X);
            C0988j0.m5307a(this.f3777M, this.f3788X);
            C3280f.m16566a(this.f3777M, this.f3788X);
            this.f3789Y.mo5235j(this.f3788X);
        }
    }

    /* renamed from: X */
    public LiveData<InterfaceC0992n> m4600X() {
        return this.f3789Y;
    }

    /* renamed from: X0 */
    void m4601X0() {
        this.f3817z.m4754D();
        this.f3787W.m5319h(Lifecycle.Event.ON_DESTROY);
        this.f3793c = 0;
        this.f3775K = false;
        this.f3784T = false;
        mo4656u0();
        if (this.f3775K) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
    }

    /* renamed from: Y0 */
    void m4602Y0() {
        this.f3817z.m4755E();
        if (this.f3777M != null && this.f3788X.mo200a().mo5222b().isAtLeast(Lifecycle.State.CREATED)) {
            this.f3788X.m4963b(Lifecycle.Event.ON_DESTROY);
        }
        this.f3793c = 1;
        this.f3775K = false;
        mo4662w0();
        if (this.f3775K) {
            AbstractC1005a.m5349b(this).mo5351c();
            this.f3813v = false;
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    /* renamed from: Z */
    void m4603Z() {
        m4546Y();
        this.f3785U = this.f3801j;
        this.f3801j = UUID.randomUUID().toString();
        this.f3807p = false;
        this.f3808q = false;
        this.f3810s = false;
        this.f3811t = false;
        this.f3812u = false;
        this.f3814w = 0;
        this.f3815x = null;
        this.f3817z = new C0932t();
        this.f3816y = null;
        this.f3766B = 0;
        this.f3767C = 0;
        this.f3768D = null;
        this.f3769E = false;
        this.f3770F = false;
    }

    /* renamed from: Z0 */
    void m4604Z0() {
        this.f3793c = -1;
        this.f3775K = false;
        mo4665x0();
        this.f3783S = null;
        if (this.f3775K) {
            if (this.f3817z.m4764I0()) {
                return;
            }
            this.f3817z.m4754D();
            this.f3817z = new C0932t();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
    }

    @Override // androidx.lifecycle.InterfaceC0992n
    /* renamed from: a */
    public Lifecycle mo200a() {
        return this.f3787W;
    }

    /* renamed from: a1 */
    LayoutInflater m4605a1(Bundle bundle) {
        LayoutInflater mo4668y0 = mo4668y0(bundle);
        this.f3783S = mo4668y0;
        return mo4668y0;
    }

    /* renamed from: b */
    void m4606b(boolean z5) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C0875f c0875f = this.f3780P;
        if (c0875f != null) {
            c0875f.f3845t = false;
        }
        if (this.f3777M == null || (viewGroup = this.f3776L) == null || (fragmentManager = this.f3815x) == null) {
            return;
        }
        SpecialEffectsController m4858n = SpecialEffectsController.m4858n(viewGroup, fragmentManager);
        m4858n.m4871p();
        if (z5) {
            this.f3816y.m4994s().post(new RunnableC0873d(m4858n));
        } else {
            m4858n.m4866g();
        }
    }

    /* renamed from: b0 */
    public final boolean m4607b0() {
        return this.f3816y != null && this.f3807p;
    }

    /* renamed from: b1 */
    void m4608b1() {
        onLowMemory();
    }

    /* renamed from: c0 */
    public final boolean m4609c0() {
        return this.f3770F;
    }

    /* renamed from: c1 */
    void m4610c1(boolean z5) {
        m4558C0(z5);
    }

    @Override // p114q0.InterfaceC3279e
    /* renamed from: d */
    public final C3277c mo202d() {
        return this.f3791a0.m16561b();
    }

    /* renamed from: d0 */
    public final boolean m4611d0() {
        FragmentManager fragmentManager;
        return this.f3769E || ((fragmentManager = this.f3815x) != null && fragmentManager.m4768M0(this.f3765A));
    }

    /* renamed from: d1 */
    boolean m4612d1(MenuItem menuItem) {
        if (this.f3769E) {
            return false;
        }
        if (this.f3773I && this.f3774J && m4560D0(menuItem)) {
            return true;
        }
        return this.f3817z.m4765J(menuItem);
    }

    /* renamed from: e */
    AbstractC0919i mo4613e() {
        return new C0874e();
    }

    /* renamed from: e0 */
    final boolean m4614e0() {
        return this.f3814w > 0;
    }

    /* renamed from: e1 */
    void m4615e1(Menu menu) {
        if (this.f3769E) {
            return;
        }
        if (this.f3773I && this.f3774J) {
            m4563E0(menu);
        }
        this.f3817z.m4766K(menu);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* renamed from: f */
    public void m4616f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f3766B));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f3767C));
        printWriter.print(" mTag=");
        printWriter.println(this.f3768D);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f3793c);
        printWriter.print(" mWho=");
        printWriter.print(this.f3801j);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f3814w);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f3807p);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f3808q);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f3810s);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f3811t);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f3769E);
        printWriter.print(" mDetached=");
        printWriter.print(this.f3770F);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f3774J);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f3773I);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f3771G);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f3779O);
        if (this.f3815x != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f3815x);
        }
        if (this.f3816y != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f3816y);
        }
        if (this.f3765A != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f3765A);
        }
        if (this.f3802k != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f3802k);
        }
        if (this.f3797f != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f3797f);
        }
        if (this.f3798g != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f3798g);
        }
        if (this.f3799h != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f3799h);
        }
        Fragment m4545U = m4545U(false);
        if (m4545U != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(m4545U);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f3805n);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m4569H());
        if (m4648r() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m4648r());
        }
        if (m4658v() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m4658v());
        }
        if (m4571I() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m4571I());
        }
        if (m4573J() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m4573J());
        }
        if (this.f3776L != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f3776L);
        }
        if (this.f3777M != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f3777M);
        }
        if (m4633l() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m4633l());
        }
        if (m4645q() != null) {
            AbstractC1005a.m5349b(this).mo5350a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f3817z + ":");
        this.f3817z.m4780W(str + "  ", fileDescriptor, printWriter, strArr);
    }

    /* renamed from: f0 */
    public final boolean m4617f0() {
        FragmentManager fragmentManager;
        return this.f3774J && ((fragmentManager = this.f3815x) == null || fragmentManager.m4770N0(this.f3765A));
    }

    /* renamed from: f1 */
    void m4618f1() {
        this.f3817z.m4767M();
        if (this.f3777M != null) {
            this.f3788X.m4963b(Lifecycle.Event.ON_PAUSE);
        }
        this.f3787W.m5319h(Lifecycle.Event.ON_PAUSE);
        this.f3793c = 6;
        this.f3775K = false;
        m4566F0();
        if (this.f3775K) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
    }

    /* renamed from: g0 */
    boolean m4619g0() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return false;
        }
        return c0875f.f3845t;
    }

    /* renamed from: g1 */
    void m4620g1(boolean z5) {
        m4568G0(z5);
    }

    /* renamed from: h */
    Fragment m4621h(String str) {
        return str.equals(this.f3801j) ? this : this.f3817z.m4800j0(str);
    }

    /* renamed from: h0 */
    public final boolean m4622h0() {
        FragmentManager fragmentManager = this.f3815x;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m4776Q0();
    }

    /* renamed from: h1 */
    boolean m4623h1(Menu menu) {
        boolean z5 = false;
        if (this.f3769E) {
            return false;
        }
        if (this.f3773I && this.f3774J) {
            m4570H0(menu);
            z5 = true;
        }
        return z5 | this.f3817z.m4771O(menu);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* renamed from: i */
    public final FragmentActivity m4624i() {
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        if (abstractC0922l == null) {
            return null;
        }
        return (FragmentActivity) abstractC0922l.m4992m();
    }

    /* renamed from: i0 */
    void m4625i0() {
        this.f3817z.m4782X0();
    }

    /* renamed from: i1 */
    void m4626i1() {
        boolean m4772O0 = this.f3815x.m4772O0(this);
        Boolean bool = this.f3806o;
        if (bool == null || bool.booleanValue() != m4772O0) {
            this.f3806o = Boolean.valueOf(m4772O0);
            mo4572I0(m4772O0);
            this.f3817z.m4773P();
        }
    }

    /* renamed from: j */
    public boolean m4627j() {
        Boolean bool;
        C0875f c0875f = this.f3780P;
        if (c0875f == null || (bool = c0875f.f3842q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Deprecated
    /* renamed from: j0 */
    public void mo4628j0(Bundle bundle) {
        this.f3775K = true;
    }

    /* renamed from: j1 */
    void m4629j1() {
        this.f3817z.m4782X0();
        this.f3817z.m4786a0(true);
        this.f3793c = 7;
        this.f3775K = false;
        mo4576K0();
        if (!this.f3775K) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
        }
        C0993o c0993o = this.f3787W;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        c0993o.m5319h(event);
        if (this.f3777M != null) {
            this.f3788X.m4963b(event);
        }
        this.f3817z.m4775Q();
    }

    /* renamed from: k */
    public boolean m4630k() {
        Boolean bool;
        C0875f c0875f = this.f3780P;
        if (c0875f == null || (bool = c0875f.f3841p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Deprecated
    /* renamed from: k0 */
    public void m4631k0(int i6, int i7, Intent intent) {
        if (FragmentManager.m4705J0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i6 + " resultCode: " + i7 + " data: " + intent);
        }
    }

    /* renamed from: k1 */
    void m4632k1(Bundle bundle) {
        mo4578L0(bundle);
        this.f3791a0.m16564e(bundle);
        Bundle m4709R0 = this.f3817z.m4709R0();
        if (m4709R0 != null) {
            bundle.putParcelable("android:support:fragments", m4709R0);
        }
    }

    /* renamed from: l */
    View m4633l() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        return c0875f.f3826a;
    }

    @Deprecated
    /* renamed from: l0 */
    public void m4634l0(Activity activity) {
        this.f3775K = true;
    }

    /* renamed from: l1 */
    void m4635l1() {
        this.f3817z.m4782X0();
        this.f3817z.m4786a0(true);
        this.f3793c = 5;
        this.f3775K = false;
        mo4580M0();
        if (!this.f3775K) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
        }
        C0993o c0993o = this.f3787W;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        c0993o.m5319h(event);
        if (this.f3777M != null) {
            this.f3788X.m4963b(event);
        }
        this.f3817z.m4777R();
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: m */
    public C0976d0.b mo208m() {
        Application application;
        if (this.f3815x == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f3790Z == null) {
            Context applicationContext = m4647q1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.m4705J0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + m4647q1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f3790Z = new C0970a0(application, this, m4640o());
        }
        return this.f3790Z;
    }

    /* renamed from: m0 */
    public void mo4636m0(Context context) {
        this.f3775K = true;
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        Activity m4992m = abstractC0922l == null ? null : abstractC0922l.m4992m();
        if (m4992m != null) {
            this.f3775K = false;
            m4634l0(m4992m);
        }
    }

    /* renamed from: m1 */
    void m4637m1() {
        this.f3817z.m4778T();
        if (this.f3777M != null) {
            this.f3788X.m4963b(Lifecycle.Event.ON_STOP);
        }
        this.f3787W.m5319h(Lifecycle.Event.ON_STOP);
        this.f3793c = 4;
        this.f3775K = false;
        mo4582N0();
        if (this.f3775K) {
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
    }

    @Override // androidx.lifecycle.InterfaceC0985i
    /* renamed from: n */
    public AbstractC2585a mo209n() {
        Application application;
        Context applicationContext = m4647q1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.m4705J0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m4647q1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C2588d c2588d = new C2588d();
        if (application != null) {
            c2588d.m13768c(C0976d0.a.f4349g, application);
        }
        c2588d.m13768c(SavedStateHandleSupport.f4312a, this);
        c2588d.m13768c(SavedStateHandleSupport.f4313b, this);
        if (m4640o() != null) {
            c2588d.m13768c(SavedStateHandleSupport.f4314c, m4640o());
        }
        return c2588d;
    }

    @Deprecated
    /* renamed from: n0 */
    public void m4638n0(Fragment fragment) {
    }

    /* renamed from: n1 */
    void m4639n1() {
        mo4584O0(this.f3777M, this.f3797f);
        this.f3817z.m4779U();
    }

    /* renamed from: o */
    public final Bundle m4640o() {
        return this.f3802k;
    }

    /* renamed from: o0 */
    public boolean m4641o0(MenuItem menuItem) {
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f3775K = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m4644p1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f3775K = true;
    }

    /* renamed from: p */
    public final FragmentManager m4642p() {
        if (this.f3816y != null) {
            return this.f3817z;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* renamed from: p0 */
    public void mo4643p0(Bundle bundle) {
        this.f3775K = true;
        m4653s1(bundle);
        if (this.f3817z.m4774P0(1)) {
            return;
        }
        this.f3817z.m4750B();
    }

    /* renamed from: p1 */
    public final FragmentActivity m4644p1() {
        FragmentActivity m4624i = m4624i();
        if (m4624i != null) {
            return m4624i;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* renamed from: q */
    public Context m4645q() {
        AbstractC0922l<?> abstractC0922l = this.f3816y;
        if (abstractC0922l == null) {
            return null;
        }
        return abstractC0922l.m4993n();
    }

    /* renamed from: q0 */
    public Animation m4646q0(int i6, boolean z5, int i7) {
        return null;
    }

    /* renamed from: q1 */
    public final Context m4647q1() {
        Context m4645q = m4645q();
        if (m4645q != null) {
            return m4645q;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* renamed from: r */
    int m4648r() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 0;
        }
        return c0875f.f3828c;
    }

    /* renamed from: r0 */
    public Animator m4649r0(int i6, boolean z5, int i7) {
        return null;
    }

    /* renamed from: r1 */
    public final View m4650r1() {
        View m4596V = m4596V();
        if (m4596V != null) {
            return m4596V;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* renamed from: s */
    public Object m4651s() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        return c0875f.f3835j;
    }

    @Deprecated
    /* renamed from: s0 */
    public void m4652s0(Menu menu, MenuInflater menuInflater) {
    }

    /* renamed from: s1 */
    void m4653s1(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.f3817z.m4805l1(parcelable);
        this.f3817z.m4750B();
    }

    @Override // androidx.lifecycle.InterfaceC0984h0
    /* renamed from: t */
    public C0982g0 mo214t() {
        if (this.f3815x == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m4544D() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.f3815x.m4756E0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i6 = this.f3792b0;
        if (i6 != 0) {
            return layoutInflater.inflate(i6, viewGroup, false);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f3801j);
        if (this.f3766B != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3766B));
        }
        if (this.f3768D != null) {
            sb.append(" tag=");
            sb.append(this.f3768D);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    AbstractC0496w m4655u() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        c0875f.getClass();
        return null;
    }

    /* renamed from: u0 */
    public void mo4656u0() {
        this.f3775K = true;
    }

    /* renamed from: u1 */
    final void m4657u1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f3798g;
        if (sparseArray != null) {
            this.f3777M.restoreHierarchyState(sparseArray);
            this.f3798g = null;
        }
        if (this.f3777M != null) {
            this.f3788X.m4966g(this.f3799h);
            this.f3799h = null;
        }
        this.f3775K = false;
        mo4586P0(bundle);
        if (this.f3775K) {
            if (this.f3777M != null) {
                this.f3788X.m4963b(Lifecycle.Event.ON_CREATE);
            }
        } else {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* renamed from: v */
    int m4658v() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return 0;
        }
        return c0875f.f3829d;
    }

    @Deprecated
    /* renamed from: v0 */
    public void m4659v0() {
    }

    /* renamed from: v1 */
    void m4660v1(int i6, int i7, int i8, int i9) {
        if (this.f3780P == null && i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return;
        }
        m4548g().f3828c = i6;
        m4548g().f3829d = i7;
        m4548g().f3830e = i8;
        m4548g().f3831f = i9;
    }

    /* renamed from: w */
    public Object m4661w() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        return c0875f.f3837l;
    }

    /* renamed from: w0 */
    public void mo4662w0() {
        this.f3775K = true;
    }

    /* renamed from: w1 */
    public void m4663w1(Bundle bundle) {
        if (this.f3815x != null && m4622h0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f3802k = bundle;
    }

    /* renamed from: x */
    AbstractC0496w m4664x() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        c0875f.getClass();
        return null;
    }

    /* renamed from: x0 */
    public void mo4665x0() {
        this.f3775K = true;
    }

    /* renamed from: x1 */
    void m4666x1(View view) {
        m4548g().f3844s = view;
    }

    /* renamed from: y */
    View m4667y() {
        C0875f c0875f = this.f3780P;
        if (c0875f == null) {
            return null;
        }
        return c0875f.f3844s;
    }

    /* renamed from: y0 */
    public LayoutInflater mo4668y0(Bundle bundle) {
        return m4557C(bundle);
    }

    /* renamed from: y1 */
    void m4669y1(int i6) {
        if (this.f3780P == null && i6 == 0) {
            return;
        }
        m4548g();
        this.f3780P.f3832g = i6;
    }

    @Deprecated
    /* renamed from: z */
    public final FragmentManager m4670z() {
        return this.f3815x;
    }

    /* renamed from: z0 */
    public void m4671z0(boolean z5) {
    }

    /* renamed from: z1 */
    void m4672z1(boolean z5) {
        if (this.f3780P == null) {
            return;
        }
        m4548g().f3827b = z5;
    }
}
