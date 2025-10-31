package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C1695d;
import java.util.Iterator;
import java.util.List;
import p088m2.C2968b;
import p088m2.C2969c;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3015i;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC0456b {

    /* renamed from: O */
    private static final int f7738O = C2978l.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* renamed from: P */
    static final Property<View, Float> f7739P = new C1662f(Float.class, "width");

    /* renamed from: Q */
    static final Property<View, Float> f7740Q = new C1663g(Float.class, "height");

    /* renamed from: R */
    static final Property<View, Float> f7741R = new C1664h(Float.class, "paddingStart");

    /* renamed from: S */
    static final Property<View, Float> f7742S = new C1665i(Float.class, "paddingEnd");

    /* renamed from: A */
    private final InterfaceC1680f f7743A;

    /* renamed from: B */
    private final InterfaceC1680f f7744B;

    /* renamed from: C */
    private final InterfaceC1680f f7745C;

    /* renamed from: D */
    private final int f7746D;

    /* renamed from: E */
    private int f7747E;

    /* renamed from: F */
    private int f7748F;

    /* renamed from: G */
    private final CoordinatorLayout.Behavior<ExtendedFloatingActionButton> f7749G;

    /* renamed from: H */
    private boolean f7750H;

    /* renamed from: I */
    private boolean f7751I;

    /* renamed from: J */
    private boolean f7752J;

    /* renamed from: K */
    protected ColorStateList f7753K;

    /* renamed from: L */
    private int f7754L;

    /* renamed from: M */
    private int f7755M;

    /* renamed from: N */
    private final int f7756N;

    /* renamed from: x */
    private int f7757x;

    /* renamed from: y */
    private final C1675a f7758y;

    /* renamed from: z */
    private final InterfaceC1680f f7759z;

    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: a */
        private Rect f7760a;

        /* renamed from: b */
        private boolean f7761b;

        /* renamed from: c */
        private boolean f7762c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f7761b = false;
            this.f7762c = true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ExtendedFloatingActionButton_Behavior_Layout);
            this.f7761b = obtainStyledAttributes.getBoolean(C2979m.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f7762c = obtainStyledAttributes.getBoolean(C2979m.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: G */
        private static boolean m9463G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0459e) {
                return ((CoordinatorLayout.C0459e) layoutParams).m2765f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: J */
        private boolean m9464J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f7761b || this.f7762c) && ((CoordinatorLayout.C0459e) extendedFloatingActionButton.getLayoutParams()).m2764e() == view.getId();
        }

        /* renamed from: L */
        private boolean m9465L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m9464J(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f7760a == null) {
                this.f7760a = new Rect();
            }
            Rect rect = this.f7760a;
            C1695d.m9784a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m9471K(extendedFloatingActionButton);
                return true;
            }
            m9467E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: M */
        private boolean m9466M(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m9464J(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0459e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m9471K(extendedFloatingActionButton);
                return true;
            }
            m9467E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: E */
        protected void m9467E(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m9461z(this.f7762c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public boolean mo2729b(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo2729b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m9465L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m9463G(view)) {
                return false;
            }
            m9466M(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo2739l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i6) {
            List<View> m2720v = coordinatorLayout.m2720v(extendedFloatingActionButton);
            int size = m2720v.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = m2720v.get(i7);
                if (!(view instanceof AppBarLayout)) {
                    if (m9463G(view) && m9466M(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m9465L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m2708M(extendedFloatingActionButton, i6);
            return true;
        }

        /* renamed from: K */
        protected void m9471K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m9461z(this.f7762c ? 2 : 1, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: g */
        public void mo2734g(CoordinatorLayout.C0459e c0459e) {
            if (c0459e.f3020h == 0) {
                c0459e.f3020h = 80;
            }
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    class C1657a implements InterfaceC1670n {
        C1657a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: a */
        public int mo9472a() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: b */
        public int mo9473b() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: c */
        public int mo9474c() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: d */
        public int mo9475d() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: e */
        public ViewGroup.LayoutParams mo9476e() {
            return new ViewGroup.LayoutParams(mo9475d(), mo9472a());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    class C1658b implements InterfaceC1670n {
        C1658b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: a */
        public int mo9472a() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: b */
        public int mo9473b() {
            return ExtendedFloatingActionButton.this.f7748F;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: c */
        public int mo9474c() {
            return ExtendedFloatingActionButton.this.f7747E;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: d */
        public int mo9475d() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f7747E + ExtendedFloatingActionButton.this.f7748F;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: e */
        public ViewGroup.LayoutParams mo9476e() {
            return new ViewGroup.LayoutParams(-2, -2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    class C1659c implements InterfaceC1670n {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1670n f7765a;

        C1659c(InterfaceC1670n interfaceC1670n) {
            this.f7765a = interfaceC1670n;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: a */
        public int mo9472a() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.f7755M != -1) {
                return (ExtendedFloatingActionButton.this.f7755M == 0 || ExtendedFloatingActionButton.this.f7755M == -2) ? this.f7765a.mo9472a() : ExtendedFloatingActionButton.this.f7755M;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f7765a.mo9472a();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.height == -2) {
                return this.f7765a.mo9472a();
            }
            int i6 = 0;
            int paddingTop = view.getPaddingTop() + view.getPaddingBottom() + 0;
            if ((ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) != null) {
                i6 = 0 + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            return (view.getHeight() - i6) - paddingTop;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: b */
        public int mo9473b() {
            return ExtendedFloatingActionButton.this.f7748F;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: c */
        public int mo9474c() {
            return ExtendedFloatingActionButton.this.f7747E;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: d */
        public int mo9475d() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f7765a.mo9475d();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && layoutParams.width == -2) {
                return this.f7765a.mo9475d();
            }
            int i6 = 0;
            int paddingLeft = view.getPaddingLeft() + view.getPaddingRight() + 0;
            if ((ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) != null) {
                i6 = 0 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
            return (view.getWidth() - i6) - paddingLeft;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: e */
        public ViewGroup.LayoutParams mo9476e() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.f7755M == 0 ? -2 : ExtendedFloatingActionButton.this.f7755M);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    class C1660d implements InterfaceC1670n {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1670n f7767a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC1670n f7768b;

        C1660d(InterfaceC1670n interfaceC1670n, InterfaceC1670n interfaceC1670n2) {
            this.f7767a = interfaceC1670n;
            this.f7768b = interfaceC1670n2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: a */
        public int mo9472a() {
            return ExtendedFloatingActionButton.this.f7755M == -1 ? this.f7767a.mo9472a() : (ExtendedFloatingActionButton.this.f7755M == 0 || ExtendedFloatingActionButton.this.f7755M == -2) ? this.f7768b.mo9472a() : ExtendedFloatingActionButton.this.f7755M;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: b */
        public int mo9473b() {
            return ExtendedFloatingActionButton.this.f7748F;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: c */
        public int mo9474c() {
            return ExtendedFloatingActionButton.this.f7747E;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: d */
        public int mo9475d() {
            return ExtendedFloatingActionButton.this.f7754L == -1 ? this.f7767a.mo9475d() : (ExtendedFloatingActionButton.this.f7754L == 0 || ExtendedFloatingActionButton.this.f7754L == -2) ? this.f7768b.mo9475d() : ExtendedFloatingActionButton.this.f7754L;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.InterfaceC1670n
        /* renamed from: e */
        public ViewGroup.LayoutParams mo9476e() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.f7754L == 0 ? -2 : ExtendedFloatingActionButton.this.f7754L, ExtendedFloatingActionButton.this.f7755M != 0 ? ExtendedFloatingActionButton.this.f7755M : -2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    class C1661e extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f7770a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC1680f f7771b;

        C1661e(InterfaceC1680f interfaceC1680f, AbstractC1668l abstractC1668l) {
            this.f7771b = interfaceC1680f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7770a = true;
            this.f7771b.mo9491b();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7771b.mo9485a();
            if (this.f7770a) {
                return;
            }
            this.f7771b.mo9489i(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f7771b.onAnimationStart(animator);
            this.f7770a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f */
    class C1662f extends Property<View, Float> {
        C1662f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            view.getLayoutParams().width = f6.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    class C1663g extends Property<View, Float> {
        C1663g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            view.getLayoutParams().height = f6.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    class C1664h extends Property<View, Float> {
        C1664h(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C0664b1.m3567J(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            C0664b1.m3570K0(view, f6.intValue(), view.getPaddingTop(), C0664b1.m3565I(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    class C1665i extends Property<View, Float> {
        C1665i(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C0664b1.m3565I(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            C0664b1.m3570K0(view, C0664b1.m3567J(view), view.getPaddingTop(), f6.intValue(), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    class C1666j extends AbstractC1676b {

        /* renamed from: g */
        private final InterfaceC1670n f7773g;

        /* renamed from: h */
        private final boolean f7774h;

        C1666j(C1675a c1675a, InterfaceC1670n interfaceC1670n, boolean z5) {
            super(ExtendedFloatingActionButton.this, c1675a);
            this.f7773g = interfaceC1670n;
            this.f7774h = z5;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: a */
        public void mo9485a() {
            super.mo9485a();
            ExtendedFloatingActionButton.this.f7751I = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f7773g.mo9476e().width;
            layoutParams.height = this.f7773g.mo9476e().height;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: c */
        public int mo9486c() {
            return this.f7774h ? C2968b.mtrl_extended_fab_change_size_expand_motion_spec : C2968b.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: e */
        public void mo9487e() {
            ExtendedFloatingActionButton.this.f7750H = this.f7774h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.f7774h) {
                ExtendedFloatingActionButton.this.f7754L = layoutParams.width;
                ExtendedFloatingActionButton.this.f7755M = layoutParams.height;
            }
            layoutParams.width = this.f7773g.mo9476e().width;
            layoutParams.height = this.f7773g.mo9476e().height;
            C0664b1.m3570K0(ExtendedFloatingActionButton.this, this.f7773g.mo9474c(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f7773g.mo9473b(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: g */
        public AnimatorSet mo9488g() {
            C3015i m9531m = m9531m();
            if (m9531m.m15265j("width")) {
                PropertyValuesHolder[] m15262g = m9531m.m15262g("width");
                m15262g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f7773g.mo9475d());
                m9531m.m15267l("width", m15262g);
            }
            if (m9531m.m15265j("height")) {
                PropertyValuesHolder[] m15262g2 = m9531m.m15262g("height");
                m15262g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f7773g.mo9472a());
                m9531m.m15267l("height", m15262g2);
            }
            if (m9531m.m15265j("paddingStart")) {
                PropertyValuesHolder[] m15262g3 = m9531m.m15262g("paddingStart");
                m15262g3[0].setFloatValues(C0664b1.m3567J(ExtendedFloatingActionButton.this), this.f7773g.mo9474c());
                m9531m.m15267l("paddingStart", m15262g3);
            }
            if (m9531m.m15265j("paddingEnd")) {
                PropertyValuesHolder[] m15262g4 = m9531m.m15262g("paddingEnd");
                m15262g4[0].setFloatValues(C0664b1.m3565I(ExtendedFloatingActionButton.this), this.f7773g.mo9473b());
                m9531m.m15267l("paddingEnd", m15262g4);
            }
            if (m9531m.m15265j("labelOpacity")) {
                PropertyValuesHolder[] m15262g5 = m9531m.m15262g("labelOpacity");
                boolean z5 = this.f7774h;
                m15262g5[0].setFloatValues(z5 ? 0.0f : 1.0f, z5 ? 1.0f : 0.0f);
                m9531m.m15267l("labelOpacity", m15262g5);
            }
            return super.m9530l(m9531m);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: i */
        public void mo9489i(AbstractC1668l abstractC1668l) {
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: j */
        public boolean mo9490j() {
            return this.f7774h == ExtendedFloatingActionButton.this.f7750H || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f7750H = this.f7774h;
            ExtendedFloatingActionButton.this.f7751I = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    class C1667k extends AbstractC1676b {

        /* renamed from: g */
        private boolean f7776g;

        public C1667k(C1675a c1675a) {
            super(ExtendedFloatingActionButton.this, c1675a);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: a */
        public void mo9485a() {
            super.mo9485a();
            ExtendedFloatingActionButton.this.f7757x = 0;
            if (this.f7776g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: b */
        public void mo9491b() {
            super.mo9491b();
            this.f7776g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: c */
        public int mo9486c() {
            return C2968b.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: e */
        public void mo9487e() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: i */
        public void mo9489i(AbstractC1668l abstractC1668l) {
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: j */
        public boolean mo9490j() {
            return ExtendedFloatingActionButton.this.m9459x();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f7776g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f7757x = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$l */
    public static abstract class AbstractC1668l {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m */
    class C1669m extends AbstractC1676b {
        public C1669m(C1675a c1675a) {
            super(ExtendedFloatingActionButton.this, c1675a);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: a */
        public void mo9485a() {
            super.mo9485a();
            ExtendedFloatingActionButton.this.f7757x = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: c */
        public int mo9486c() {
            return C2968b.mtrl_extended_fab_show_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: e */
        public void mo9487e() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: i */
        public void mo9489i(AbstractC1668l abstractC1668l) {
        }

        @Override // com.google.android.material.floatingactionbutton.InterfaceC1680f
        /* renamed from: j */
        public boolean mo9490j() {
            return ExtendedFloatingActionButton.this.m9460y();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC1676b, com.google.android.material.floatingactionbutton.InterfaceC1680f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f7757x = 2;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$n */
    interface InterfaceC1670n {
        /* renamed from: a */
        int mo9472a();

        /* renamed from: b */
        int mo9473b();

        /* renamed from: c */
        int mo9474c();

        /* renamed from: d */
        int mo9475d();

        /* renamed from: e */
        ViewGroup.LayoutParams mo9476e();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.extendedFloatingActionButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ExtendedFloatingActionButton(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = r19
            int r9 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f7738O
            r1 = r17
            android.content.Context r1 = p040f3.C2441a.m13271c(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            r10 = 0
            r0.f7757x = r10
            com.google.android.material.floatingactionbutton.a r1 = new com.google.android.material.floatingactionbutton.a
            r1.<init>()
            r0.f7758y = r1
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m r11 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$m
            r11.<init>(r1)
            r0.f7744B = r11
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k r12 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k
            r12.<init>(r1)
            r0.f7745C = r12
            r13 = 1
            r0.f7750H = r13
            r0.f7751I = r10
            r0.f7752J = r10
            android.content.Context r14 = r16.getContext()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior r1 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior
            r1.<init>(r14, r7)
            r0.f7749G = r1
            int[] r3 = p088m2.C2979m.ExtendedFloatingActionButton
            int[] r6 = new int[r10]
            r1 = r14
            r2 = r18
            r4 = r19
            r5 = r9
            android.content.res.TypedArray r1 = com.google.android.material.internal.C1690a0.m9678i(r1, r2, r3, r4, r5, r6)
            int r2 = p088m2.C2979m.ExtendedFloatingActionButton_showMotionSpec
            n2.i r2 = p095n2.C3015i.m15258c(r14, r1, r2)
            int r3 = p088m2.C2979m.ExtendedFloatingActionButton_hideMotionSpec
            n2.i r3 = p095n2.C3015i.m15258c(r14, r1, r3)
            int r4 = p088m2.C2979m.ExtendedFloatingActionButton_extendMotionSpec
            n2.i r4 = p095n2.C3015i.m15258c(r14, r1, r4)
            int r5 = p088m2.C2979m.ExtendedFloatingActionButton_shrinkMotionSpec
            n2.i r5 = p095n2.C3015i.m15258c(r14, r1, r5)
            int r6 = p088m2.C2979m.ExtendedFloatingActionButton_collapsedSize
            r15 = -1
            int r6 = r1.getDimensionPixelSize(r6, r15)
            r0.f7746D = r6
            int r6 = p088m2.C2979m.ExtendedFloatingActionButton_extendStrategy
            int r6 = r1.getInt(r6, r13)
            r0.f7756N = r6
            int r15 = androidx.core.view.C0664b1.m3567J(r16)
            r0.f7747E = r15
            int r15 = androidx.core.view.C0664b1.m3565I(r16)
            r0.f7748F = r15
            com.google.android.material.floatingactionbutton.a r15 = new com.google.android.material.floatingactionbutton.a
            r15.<init>()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j r10 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$n r6 = r0.m9458w(r6)
            r10.<init>(r15, r6, r13)
            r0.f7743A = r10
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j r6 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r13 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a
            r13.<init>()
            r7 = 0
            r6.<init>(r15, r13, r7)
            r0.f7759z = r6
            r11.mo9527d(r2)
            r12.mo9527d(r3)
            r10.mo9527d(r4)
            r6.mo9527d(r5)
            r1.recycle()
            d3.c r1 = p026d3.C2370m.f11470m
            r2 = r18
            d3.m$b r1 = p026d3.C2370m.m12821g(r14, r2, r8, r9, r1)
            d3.m r1 = r1.m12863m()
            r0.setShapeAppearanceModel(r1)
            r16.m9443A()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: A */
    private void m9443A() {
        this.f7753K = getTextColors();
    }

    /* renamed from: B */
    private boolean m9444B() {
        return (C0664b1.m3595Y(this) || (!m9460y() && this.f7752J)) && !isInEditMode();
    }

    /* renamed from: w */
    private InterfaceC1670n m9458w(int i6) {
        C1658b c1658b = new C1658b();
        C1659c c1659c = new C1659c(c1658b);
        return i6 != 1 ? i6 != 2 ? new C1660d(c1659c, c1658b) : c1659c : c1658b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public boolean m9459x() {
        return getVisibility() == 0 ? this.f7757x == 1 : this.f7757x != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m9460y() {
        return getVisibility() != 0 ? this.f7757x == 2 : this.f7757x != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void m9461z(int i6, AbstractC1668l abstractC1668l) {
        InterfaceC1680f interfaceC1680f;
        int height;
        if (i6 == 0) {
            interfaceC1680f = this.f7744B;
        } else if (i6 == 1) {
            interfaceC1680f = this.f7745C;
        } else if (i6 == 2) {
            interfaceC1680f = this.f7759z;
        } else {
            if (i6 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i6);
            }
            interfaceC1680f = this.f7743A;
        }
        if (interfaceC1680f.mo9490j()) {
            return;
        }
        if (!m9444B()) {
            interfaceC1680f.mo9487e();
            interfaceC1680f.mo9489i(abstractC1668l);
            return;
        }
        if (i6 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.f7754L = layoutParams.width;
                height = layoutParams.height;
            } else {
                this.f7754L = getWidth();
                height = getHeight();
            }
            this.f7755M = height;
        }
        measure(0, 0);
        AnimatorSet mo9488g = interfaceC1680f.mo9488g();
        mo9488g.addListener(new C1661e(interfaceC1680f, abstractC1668l));
        Iterator<Animator.AnimatorListener> it = interfaceC1680f.mo9529h().iterator();
        while (it.hasNext()) {
            mo9488g.addListener(it.next());
        }
        mo9488g.start();
    }

    /* renamed from: C */
    protected void m9462C(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0456b
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.f7749G;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i6 = this.f7746D;
        return i6 < 0 ? (Math.min(C0664b1.m3567J(this), C0664b1.m3565I(this)) * 2) + getIconSize() : i6;
    }

    public C3015i getExtendMotionSpec() {
        return this.f7743A.mo9528f();
    }

    public C3015i getHideMotionSpec() {
        return this.f7745C.mo9528f();
    }

    public C3015i getShowMotionSpec() {
        return this.f7744B.mo9528f();
    }

    public C3015i getShrinkMotionSpec() {
        return this.f7759z.mo9528f();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7750H && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f7750H = false;
            this.f7759z.mo9487e();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z5) {
        this.f7752J = z5;
    }

    public void setExtendMotionSpec(C3015i c3015i) {
        this.f7743A.mo9527d(c3015i);
    }

    public void setExtendMotionSpecResource(int i6) {
        setExtendMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    public void setExtended(boolean z5) {
        if (this.f7750H == z5) {
            return;
        }
        InterfaceC1680f interfaceC1680f = z5 ? this.f7743A : this.f7759z;
        if (interfaceC1680f.mo9490j()) {
            return;
        }
        interfaceC1680f.mo9487e();
    }

    public void setHideMotionSpec(C3015i c3015i) {
        this.f7745C.mo9527d(c3015i);
    }

    public void setHideMotionSpecResource(int i6) {
        setHideMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        super.setPadding(i6, i7, i8, i9);
        if (!this.f7750H || this.f7751I) {
            return;
        }
        this.f7747E = C0664b1.m3567J(this);
        this.f7748F = C0664b1.m3565I(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i6, int i7, int i8, int i9) {
        super.setPaddingRelative(i6, i7, i8, i9);
        if (!this.f7750H || this.f7751I) {
            return;
        }
        this.f7747E = i6;
        this.f7748F = i8;
    }

    public void setShowMotionSpec(C3015i c3015i) {
        this.f7744B.mo9527d(c3015i);
    }

    public void setShowMotionSpecResource(int i6) {
        setShowMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    public void setShrinkMotionSpec(C3015i c3015i) {
        this.f7759z.mo9527d(c3015i);
    }

    public void setShrinkMotionSpecResource(int i6) {
        setShrinkMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i6) {
        super.setTextColor(i6);
        m9443A();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m9443A();
    }
}
