package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p004a3.C0014d;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p143v.C3425a;
import p161y.C3483d;

/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: w */
    private static final int f8473w = C2977k.side_sheet_accessibility_pane_title;

    /* renamed from: x */
    private static final int f8474x = C2978l.Widget_Material3_SideSheet;

    /* renamed from: a */
    private AbstractC1782c f8475a;

    /* renamed from: b */
    private float f8476b;

    /* renamed from: c */
    private C2365h f8477c;

    /* renamed from: d */
    private ColorStateList f8478d;

    /* renamed from: e */
    private C2370m f8479e;

    /* renamed from: f */
    private final SideSheetBehavior<V>.C1779b f8480f;

    /* renamed from: g */
    private float f8481g;

    /* renamed from: h */
    private boolean f8482h;

    /* renamed from: i */
    private int f8483i;

    /* renamed from: j */
    private int f8484j;

    /* renamed from: k */
    private C3483d f8485k;

    /* renamed from: l */
    private boolean f8486l;

    /* renamed from: m */
    private float f8487m;

    /* renamed from: n */
    private int f8488n;

    /* renamed from: o */
    private int f8489o;

    /* renamed from: p */
    private WeakReference<V> f8490p;

    /* renamed from: q */
    private WeakReference<View> f8491q;

    /* renamed from: r */
    private int f8492r;

    /* renamed from: s */
    private VelocityTracker f8493s;

    /* renamed from: t */
    private int f8494t;

    /* renamed from: u */
    private final Set<AbstractC1785f> f8495u;

    /* renamed from: v */
    private final C3483d.c f8496v;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1777a();

        /* renamed from: g */
        final int f8497g;

        /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$SavedState$a */
        class C1777a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1777a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8497g = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f8497g = ((SideSheetBehavior) sideSheetBehavior).f8483i;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f8497g);
        }
    }

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    class C1778a extends C3483d.c {
        C1778a() {
        }

        @Override // p161y.C3483d.c
        /* renamed from: a */
        public int mo4378a(View view, int i6, int i7) {
            return C3425a.m16976b(i6, SideSheetBehavior.this.m10277Z(), SideSheetBehavior.this.f8489o);
        }

        @Override // p161y.C3483d.c
        /* renamed from: b */
        public int mo4379b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // p161y.C3483d.c
        /* renamed from: d */
        public int mo4380d(View view) {
            return SideSheetBehavior.this.f8489o;
        }

        @Override // p161y.C3483d.c
        /* renamed from: j */
        public void mo4385j(int i6) {
            if (i6 == 1 && SideSheetBehavior.this.f8482h) {
                SideSheetBehavior.this.m10287s0(1);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: k */
        public void mo4386k(View view, int i6, int i7, int i8, int i9) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View m10276X = SideSheetBehavior.this.m10276X();
            if (m10276X != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) m10276X.getLayoutParams()) != null) {
                SideSheetBehavior.this.f8475a.mo10304h(marginLayoutParams, view.getLeft(), view.getRight());
                m10276X.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m10257T(view, i6);
        }

        @Override // p161y.C3483d.c
        /* renamed from: l */
        public void mo4387l(View view, float f6, float f7) {
            int mo10298b = SideSheetBehavior.this.f8475a.mo10298b(view, f6, f7);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m10272w0(view, mo10298b, sideSheetBehavior.m10288v0());
        }

        @Override // p161y.C3483d.c
        /* renamed from: m */
        public boolean mo4388m(View view, int i6) {
            return (SideSheetBehavior.this.f8483i == 1 || SideSheetBehavior.this.f8490p == null || SideSheetBehavior.this.f8490p.get() != view) ? false : true;
        }
    }

    /* renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    class C1779b {

        /* renamed from: a */
        private int f8499a;

        /* renamed from: b */
        private boolean f8500b;

        /* renamed from: c */
        private final Runnable f8501c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C1779b.this.m10293c();
            }
        };

        C1779b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m10293c() {
            this.f8500b = false;
            if (SideSheetBehavior.this.f8485k != null && SideSheetBehavior.this.f8485k.m17268n(true)) {
                m10294b(this.f8499a);
            } else if (SideSheetBehavior.this.f8483i == 2) {
                SideSheetBehavior.this.m10287s0(this.f8499a);
            }
        }

        /* renamed from: b */
        void m10294b(int i6) {
            if (SideSheetBehavior.this.f8490p == null || SideSheetBehavior.this.f8490p.get() == null) {
                return;
            }
            this.f8499a = i6;
            if (this.f8500b) {
                return;
            }
            C0664b1.m3622m0((View) SideSheetBehavior.this.f8490p.get(), this.f8501c);
            this.f8500b = true;
        }
    }

    public SideSheetBehavior() {
        this.f8480f = new C1779b();
        this.f8482h = true;
        this.f8483i = 5;
        this.f8484j = 5;
        this.f8487m = 0.1f;
        this.f8492r = -1;
        this.f8495u = new LinkedHashSet();
        this.f8496v = new C1778a();
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8480f = new C1779b();
        this.f8482h = true;
        this.f8483i = 5;
        this.f8484j = 5;
        this.f8487m = 0.1f;
        this.f8492r = -1;
        this.f8495u = new LinkedHashSet();
        this.f8496v = new C1778a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.SideSheetBehavior_Layout);
        int i6 = C2979m.SideSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f8478d = C0014d.m102a(context, obtainStyledAttributes, i6);
        }
        if (obtainStyledAttributes.hasValue(C2979m.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f8479e = C2370m.m12819e(context, attributeSet, 0, f8474x).m12863m();
        }
        int i7 = C2979m.SideSheetBehavior_Layout_coplanarSiblingViewId;
        if (obtainStyledAttributes.hasValue(i7)) {
            m10284o0(obtainStyledAttributes.getResourceId(i7, -1));
        }
        m10256S(context);
        this.f8481g = obtainStyledAttributes.getDimension(C2979m.SideSheetBehavior_Layout_android_elevation, -1.0f);
        m10285p0(obtainStyledAttributes.getBoolean(C2979m.SideSheetBehavior_Layout_behavior_draggable, true));
        obtainStyledAttributes.recycle();
        m10269q0(m10260Y());
        this.f8476b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: O */
    private int m10252O(int i6, V v5) {
        int i7 = this.f8483i;
        if (i7 == 1 || i7 == 2) {
            return i6 - this.f8475a.mo10301e(v5);
        }
        if (i7 == 3) {
            return 0;
        }
        if (i7 == 5) {
            return this.f8475a.mo10300d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f8483i);
    }

    /* renamed from: P */
    private float m10253P(float f6, float f7) {
        return Math.abs(f6 - f7);
    }

    /* renamed from: Q */
    private void m10254Q() {
        WeakReference<View> weakReference = this.f8491q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f8491q = null;
    }

    /* renamed from: R */
    private InterfaceC0640f0 m10255R(final int i6) {
        return new InterfaceC0640f0() { // from class: e3.a
            @Override // androidx.core.view.accessibility.InterfaceC0640f0
            /* renamed from: a */
            public final boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
                boolean m10263i0;
                m10263i0 = SideSheetBehavior.this.m10263i0(i6, view, aVar);
                return m10263i0;
            }
        };
    }

    /* renamed from: S */
    private void m10256S(Context context) {
        if (this.f8479e == null) {
            return;
        }
        C2365h c2365h = new C2365h(this.f8479e);
        this.f8477c = c2365h;
        c2365h.m12776Q(context);
        ColorStateList colorStateList = this.f8478d;
        if (colorStateList != null) {
            this.f8477c.m12783b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f8477c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m10257T(View view, int i6) {
        if (this.f8495u.isEmpty()) {
            return;
        }
        float mo10297a = this.f8475a.mo10297a(i6);
        Iterator<AbstractC1785f> it = this.f8495u.iterator();
        while (it.hasNext()) {
            it.next().m10307b(view, mo10297a);
        }
    }

    /* renamed from: U */
    private void m10258U(View view) {
        if (C0664b1.m3631r(view) == null) {
            C0664b1.m3644x0(view, view.getResources().getString(f8473w));
        }
    }

    /* renamed from: V */
    private int m10259V(int i6, int i7, int i8, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, i7, i9);
        if (i8 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i8), 1073741824);
        }
        if (size != 0) {
            i8 = Math.min(size, i8);
        }
        return View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
    }

    /* renamed from: Y */
    private int m10260Y() {
        return 0;
    }

    /* renamed from: g0 */
    private boolean m10261g0(MotionEvent motionEvent) {
        return m10270t0() && m10253P((float) this.f8494t, motionEvent.getX()) > ((float) this.f8485k.m17249A());
    }

    /* renamed from: h0 */
    private boolean m10262h0(V v5) {
        ViewParent parent = v5.getParent();
        return parent != null && parent.isLayoutRequested() && C0664b1.m3594X(v5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0 */
    public /* synthetic */ boolean m10263i0(int i6, View view, InterfaceC0640f0.a aVar) {
        m10286r0(i6);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j0 */
    public /* synthetic */ void m10264j0(int i6) {
        V v5 = this.f8490p.get();
        if (v5 != null) {
            m10272w0(v5, i6, false);
        }
    }

    /* renamed from: k0 */
    private void m10265k0(CoordinatorLayout coordinatorLayout) {
        int i6;
        View findViewById;
        if (this.f8491q != null || (i6 = this.f8492r) == -1 || (findViewById = coordinatorLayout.findViewById(i6)) == null) {
            return;
        }
        this.f8491q = new WeakReference<>(findViewById);
    }

    /* renamed from: l0 */
    private void m10266l0(V v5, C0634c0.a aVar, int i6) {
        C0664b1.m3630q0(v5, aVar, null, m10255R(i6));
    }

    /* renamed from: m0 */
    private void m10267m0() {
        VelocityTracker velocityTracker = this.f8493s;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8493s = null;
        }
    }

    /* renamed from: n0 */
    private void m10268n0(V v5, Runnable runnable) {
        if (m10262h0(v5)) {
            v5.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: q0 */
    private void m10269q0(int i6) {
        AbstractC1782c abstractC1782c = this.f8475a;
        if (abstractC1782c == null || abstractC1782c.mo10302f() != i6) {
            if (i6 == 0) {
                this.f8475a = new C1780a(this);
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i6 + ". Must be 0");
        }
    }

    /* renamed from: t0 */
    private boolean m10270t0() {
        return this.f8485k != null && (this.f8482h || this.f8483i == 1);
    }

    /* renamed from: u0 */
    private boolean m10271u0(V v5) {
        return (v5.isShown() || C0664b1.m3631r(v5) != null) && this.f8482h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m10272w0(View view, int i6, boolean z5) {
        if (!this.f8475a.mo10303g(view, i6, z5)) {
            m10287s0(i6);
        } else {
            m10287s0(2);
            this.f8480f.m10294b(i6);
        }
    }

    /* renamed from: x0 */
    private void m10273x0() {
        V v5;
        WeakReference<V> weakReference = this.f8490p;
        if (weakReference == null || (v5 = weakReference.get()) == null) {
            return;
        }
        C0664b1.m3626o0(v5, 262144);
        C0664b1.m3626o0(v5, 1048576);
        if (this.f8483i != 5) {
            m10266l0(v5, C0634c0.a.f3387y, 5);
        }
        if (this.f8483i != 3) {
            m10266l0(v5, C0634c0.a.f3385w, 3);
        }
    }

    /* renamed from: y0 */
    private void m10274y0(View view) {
        int i6 = this.f8483i == 5 ? 4 : 0;
        if (view.getVisibility() != i6) {
            view.setVisibility(i6);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: D */
    public boolean mo2727D(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        if (!v5.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8483i == 1 && actionMasked == 0) {
            return true;
        }
        if (m10270t0()) {
            this.f8485k.m17254G(motionEvent);
        }
        if (actionMasked == 0) {
            m10267m0();
        }
        if (this.f8493s == null) {
            this.f8493s = VelocityTracker.obtain();
        }
        this.f8493s.addMovement(motionEvent);
        if (m10270t0() && actionMasked == 2 && !this.f8486l && m10261g0(motionEvent)) {
            this.f8485k.m17265c(v5, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f8486l;
    }

    /* renamed from: W */
    int m10275W() {
        return this.f8488n;
    }

    /* renamed from: X */
    public View m10276X() {
        WeakReference<View> weakReference = this.f8491q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: Z */
    public int m10277Z() {
        return this.f8475a.mo10299c();
    }

    /* renamed from: a0 */
    public float m10278a0() {
        return this.f8487m;
    }

    /* renamed from: b0 */
    float m10279b0() {
        return 0.5f;
    }

    /* renamed from: c0 */
    int m10280c0(int i6) {
        if (i6 == 3) {
            return m10277Z();
        }
        if (i6 == 5) {
            return this.f8475a.mo10300d();
        }
        throw new IllegalArgumentException("Invalid state to get outward edge offset: " + i6);
    }

    /* renamed from: d0 */
    int m10281d0() {
        return this.f8489o;
    }

    /* renamed from: e0 */
    int m10282e0() {
        return 500;
    }

    /* renamed from: f0 */
    C3483d m10283f0() {
        return this.f8485k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: g */
    public void mo2734g(CoordinatorLayout.C0459e c0459e) {
        super.mo2734g(c0459e);
        this.f8490p = null;
        this.f8485k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: j */
    public void mo2737j() {
        super.mo2737j();
        this.f8490p = null;
        this.f8485k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: k */
    public boolean mo2738k(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        C3483d c3483d;
        if (!m10271u0(v5)) {
            this.f8486l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m10267m0();
        }
        if (this.f8493s == null) {
            this.f8493s = VelocityTracker.obtain();
        }
        this.f8493s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f8494t = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f8486l) {
            this.f8486l = false;
            return false;
        }
        return (this.f8486l || (c3483d = this.f8485k) == null || !c3483d.m17260Q(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    public boolean mo2739l(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        if (C0664b1.m3551B(coordinatorLayout) && !C0664b1.m3551B(v5)) {
            v5.setFitsSystemWindows(true);
        }
        if (this.f8490p == null) {
            this.f8490p = new WeakReference<>(v5);
            C2365h c2365h = this.f8477c;
            if (c2365h != null) {
                C0664b1.m3646y0(v5, c2365h);
                C2365h c2365h2 = this.f8477c;
                float f6 = this.f8481g;
                if (f6 == -1.0f) {
                    f6 = C0664b1.m3645y(v5);
                }
                c2365h2.m12782a0(f6);
            } else {
                ColorStateList colorStateList = this.f8478d;
                if (colorStateList != null) {
                    C0664b1.m3648z0(v5, colorStateList);
                }
            }
            m10274y0(v5);
            m10273x0();
            if (C0664b1.m3553C(v5) == 0) {
                C0664b1.m3560F0(v5, 1);
            }
            m10258U(v5);
        }
        if (this.f8485k == null) {
            this.f8485k = C3483d.m17242p(coordinatorLayout, this.f8496v);
        }
        int mo10301e = this.f8475a.mo10301e(v5);
        coordinatorLayout.m2708M(v5, i6);
        this.f8489o = coordinatorLayout.getWidth();
        this.f8488n = v5.getWidth();
        C0664b1.m3606e0(v5, m10252O(mo10301e, v5));
        m10265k0(coordinatorLayout);
        for (AbstractC1785f abstractC1785f : this.f8495u) {
            if (abstractC1785f instanceof AbstractC1785f) {
                abstractC1785f.m10309c(v5);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: m */
    public boolean mo2740m(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v5.getLayoutParams();
        v5.measure(m10259V(i6, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, -1, marginLayoutParams.width), m10259V(i8, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, -1, marginLayoutParams.height));
        return true;
    }

    /* renamed from: o0 */
    public void m10284o0(int i6) {
        this.f8492r = i6;
        m10254Q();
        WeakReference<V> weakReference = this.f8490p;
        if (weakReference != null) {
            V v5 = weakReference.get();
            if (i6 == -1 || !C0664b1.m3595Y(v5)) {
                return;
            }
            v5.requestLayout();
        }
    }

    /* renamed from: p0 */
    public void m10285p0(boolean z5) {
        this.f8482h = z5;
    }

    /* renamed from: r0 */
    public void m10286r0(final int i6) {
        if (i6 == 1 || i6 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i6 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.f8490p;
        if (weakReference == null || weakReference.get() == null) {
            m10287s0(i6);
        } else {
            m10268n0(this.f8490p.get(), new Runnable() { // from class: e3.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.this.m10264j0(i6);
                }
            });
        }
    }

    /* renamed from: s0 */
    void m10287s0(int i6) {
        V v5;
        if (this.f8483i == i6) {
            return;
        }
        this.f8483i = i6;
        if (i6 == 3 || i6 == 5) {
            this.f8484j = i6;
        }
        WeakReference<V> weakReference = this.f8490p;
        if (weakReference == null || (v5 = weakReference.get()) == null) {
            return;
        }
        m10274y0(v5);
        Iterator<AbstractC1785f> it = this.f8495u.iterator();
        while (it.hasNext()) {
            it.next().m10306a(v5, i6);
        }
        m10273x0();
    }

    /* renamed from: v0 */
    public boolean m10288v0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: x */
    public void mo2751x(CoordinatorLayout coordinatorLayout, V v5, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.m4322f() != null) {
            super.mo2751x(coordinatorLayout, v5, savedState.m4322f());
        }
        int i6 = savedState.f8497g;
        if (i6 == 1 || i6 == 2) {
            i6 = 5;
        }
        this.f8483i = i6;
        this.f8484j = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: y */
    public Parcelable mo2752y(CoordinatorLayout coordinatorLayout, V v5) {
        return new SavedState(super.mo2752y(coordinatorLayout, v5), (SideSheetBehavior<?>) this);
    }
}
