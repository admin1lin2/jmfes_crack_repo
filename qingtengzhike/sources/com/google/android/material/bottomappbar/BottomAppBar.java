package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C1698e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026d3.C2365h;
import p026d3.C2366i;
import p088m2.C2968b;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p095n2.C3008b;
import p095n2.InterfaceC3018l;
import p164y2.C3488a;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC0456b {

    /* renamed from: x0 */
    private static final int f7138x0 = C2978l.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: y0 */
    private static final int f7139y0 = C2969c.motionDurationLong2;

    /* renamed from: z0 */
    private static final int f7140z0 = C2969c.motionEasingEmphasizedInterpolator;

    /* renamed from: U */
    private Integer f7141U;

    /* renamed from: V */
    private final C2365h f7142V;

    /* renamed from: W */
    private Animator f7143W;

    /* renamed from: a0 */
    private Animator f7144a0;

    /* renamed from: b0 */
    private int f7145b0;

    /* renamed from: c0 */
    private int f7146c0;

    /* renamed from: d0 */
    private int f7147d0;

    /* renamed from: e0 */
    private final int f7148e0;

    /* renamed from: f0 */
    private int f7149f0;

    /* renamed from: g0 */
    private int f7150g0;

    /* renamed from: h0 */
    private final boolean f7151h0;

    /* renamed from: i0 */
    private boolean f7152i0;

    /* renamed from: j0 */
    private final boolean f7153j0;

    /* renamed from: k0 */
    private final boolean f7154k0;

    /* renamed from: l0 */
    private final boolean f7155l0;

    /* renamed from: m0 */
    private int f7156m0;

    /* renamed from: n0 */
    private ArrayList<InterfaceC1560j> f7157n0;

    /* renamed from: o0 */
    private int f7158o0;

    /* renamed from: p0 */
    private boolean f7159p0;

    /* renamed from: q0 */
    private boolean f7160q0;

    /* renamed from: r0 */
    private Behavior f7161r0;

    /* renamed from: s0 */
    private int f7162s0;

    /* renamed from: t0 */
    private int f7163t0;

    /* renamed from: u0 */
    private int f7164u0;

    /* renamed from: v0 */
    AnimatorListenerAdapter f7165v0;

    /* renamed from: w0 */
    InterfaceC3018l<FloatingActionButton> f7166w0;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m */
        private final Rect f7167m;

        /* renamed from: n */
        private WeakReference<BottomAppBar> f7168n;

        /* renamed from: o */
        private int f7169o;

        /* renamed from: p */
        private final View.OnLayoutChangeListener f7170p;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        class ViewOnLayoutChangeListenerC1549a implements View.OnLayoutChangeListener {
            ViewOnLayoutChangeListenerC1549a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f7168n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.m9504j(Behavior.this.f7167m);
                    int height2 = Behavior.this.f7167m.height();
                    bottomAppBar.m8698S0(height2);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m12832r().mo12735a(new RectF(Behavior.this.f7167m)));
                    height = height2;
                }
                CoordinatorLayout.C0459e c0459e = (CoordinatorLayout.C0459e) view.getLayoutParams();
                if (Behavior.this.f7169o == 0) {
                    int measuredHeight = (view.getMeasuredHeight() - height) / 2;
                    if (bottomAppBar.f7147d0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C2971e.mtrl_bottomappbar_fab_bottom_margin) - measuredHeight);
                    } else if (bottomAppBar.f7147d0 == 0) {
                        ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin = ((bottomAppBar.getMeasuredHeight() + bottomAppBar.getBottomInset()) - view.getMeasuredHeight()) / 2;
                    }
                    ((ViewGroup.MarginLayoutParams) c0459e).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c0459e).rightMargin = bottomAppBar.getRightInset();
                    if (C1698e0.m9806n(view)) {
                        ((ViewGroup.MarginLayoutParams) c0459e).leftMargin += bottomAppBar.f7148e0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0459e).rightMargin += bottomAppBar.f7148e0;
                    }
                }
            }
        }

        public Behavior() {
            this.f7170p = new ViewOnLayoutChangeListenerC1549a();
            this.f7167m = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7170p = new ViewOnLayoutChangeListenerC1549a();
            this.f7167m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public boolean mo2739l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i6) {
            this.f7168n = new WeakReference<>(bottomAppBar);
            View m8645H0 = bottomAppBar.m8645H0();
            if (m8645H0 != null && !C0664b1.m3595Y(m8645H0)) {
                BottomAppBar.m8664V0(bottomAppBar, m8645H0);
                this.f7169o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0459e) m8645H0.getLayoutParams())).bottomMargin;
                if (m8645H0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) m8645H0;
                    if (bottomAppBar.f7147d0 == 0 && bottomAppBar.f7151h0) {
                        C0664b1.m3554C0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(C2968b.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(C2968b.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.m8694z0(floatingActionButton);
                }
                m8645H0.addOnLayoutChangeListener(this.f7170p);
                bottomAppBar.m8657R0();
            }
            coordinatorLayout.m2708M(bottomAppBar, i6);
            return super.mo2739l(coordinatorLayout, bottomAppBar, i6);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public boolean mo2724A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i6, int i7) {
            return bottomAppBar.getHideOnScroll() && super.mo2724A(coordinatorLayout, bottomAppBar, view, view2, i6, i7);
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1550a();

        /* renamed from: g */
        int f7172g;

        /* renamed from: h */
        boolean f7173h;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$SavedState$a */
        class C1550a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1550a() {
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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7172g = parcel.readInt();
            this.f7173h = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f7172g);
            parcel.writeInt(this.f7173h ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    class C1551a extends AnimatorListenerAdapter {
        C1551a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.f7159p0) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m8649M0(bottomAppBar.f7145b0, BottomAppBar.this.f7160q0);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    class C1552b implements InterfaceC3018l<FloatingActionButton> {
        C1552b() {
        }

        @Override // p095n2.InterfaceC3018l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo8708b(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f7142V.m12784c0((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.f7147d0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // p095n2.InterfaceC3018l
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo8707a(FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.f7147d0 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().m8722i() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().m8728o(translationX);
                BottomAppBar.this.f7142V.invalidateSelf();
            }
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().m8717c() != max) {
                BottomAppBar.this.getTopEdgeTreatment().m8723j(max);
                BottomAppBar.this.f7142V.invalidateSelf();
            }
            BottomAppBar.this.f7142V.m12784c0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    class C1553c implements C1698e0.e {
        C1553c() {
        }

        @Override // com.google.android.material.internal.C1698e0.e
        /* renamed from: a */
        public C0708i3 mo8711a(View view, C0708i3 c0708i3, C1698e0.f fVar) {
            boolean z5;
            if (BottomAppBar.this.f7153j0) {
                BottomAppBar.this.f7162s0 = c0708i3.m3892i();
            }
            boolean z6 = false;
            if (BottomAppBar.this.f7154k0) {
                z5 = BottomAppBar.this.f7164u0 != c0708i3.m3893j();
                BottomAppBar.this.f7164u0 = c0708i3.m3893j();
            } else {
                z5 = false;
            }
            if (BottomAppBar.this.f7155l0) {
                boolean z7 = BottomAppBar.this.f7163t0 != c0708i3.m3894k();
                BottomAppBar.this.f7163t0 = c0708i3.m3894k();
                z6 = z7;
            }
            if (z5 || z6) {
                BottomAppBar.this.m8639A0();
                BottomAppBar.this.m8657R0();
                BottomAppBar.this.m8655Q0();
            }
            return c0708i3;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    class C1554d extends AnimatorListenerAdapter {
        C1554d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m8642E0();
            BottomAppBar.this.f7143W = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m8643F0();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    class C1555e extends FloatingActionButton.AbstractC1672b {

        /* renamed from: a */
        final /* synthetic */ int f7178a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        class a extends FloatingActionButton.AbstractC1672b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC1672b
            /* renamed from: b */
            public void mo8713b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m8642E0();
            }
        }

        C1555e(int i6) {
            this.f7178a = i6;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC1672b
        /* renamed from: a */
        public void mo8712a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m8646J0(this.f7178a));
            floatingActionButton.m9509r(new a());
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    class C1556f extends AnimatorListenerAdapter {
        C1556f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m8642E0();
            BottomAppBar.this.f7159p0 = false;
            BottomAppBar.this.f7144a0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m8643F0();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    class C1557g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f7182a;

        /* renamed from: b */
        final /* synthetic */ ActionMenuView f7183b;

        /* renamed from: c */
        final /* synthetic */ int f7184c;

        /* renamed from: d */
        final /* synthetic */ boolean f7185d;

        C1557g(ActionMenuView actionMenuView, int i6, boolean z5) {
            this.f7183b = actionMenuView;
            this.f7184c = i6;
            this.f7185d = z5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7182a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f7182a) {
                return;
            }
            boolean z5 = BottomAppBar.this.f7158o0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m8697P0(bottomAppBar.f7158o0);
            BottomAppBar.this.m8662U0(this.f7183b, this.f7184c, this.f7185d, z5);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    class RunnableC1558h implements Runnable {

        /* renamed from: c */
        final /* synthetic */ ActionMenuView f7187c;

        /* renamed from: f */
        final /* synthetic */ int f7188f;

        /* renamed from: g */
        final /* synthetic */ boolean f7189g;

        RunnableC1558h(ActionMenuView actionMenuView, int i6, boolean z5) {
            this.f7187c = actionMenuView;
            this.f7188f = i6;
            this.f7189g = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7187c.setTranslationX(BottomAppBar.this.m8696I0(r0, this.f7188f, this.f7189g));
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$i */
    class C1559i extends AnimatorListenerAdapter {
        C1559i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f7165v0.onAnimationStart(animator);
            FloatingActionButton m8644G0 = BottomAppBar.this.m8644G0();
            if (m8644G0 != null) {
                m8644G0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$j */
    interface InterfaceC1560j {
        /* renamed from: a */
        void m8714a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void m8715b(BottomAppBar bottomAppBar);
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.bottomAppBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BottomAppBar(android.content.Context r13, android.util.AttributeSet r14, int r15) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A0 */
    public void m8639A0() {
        Animator animator = this.f7144a0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f7143W;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: C0 */
    private void m8640C0(int i6, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m8644G0(), "translationX", m8646J0(i6));
        ofFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(ofFloat);
    }

    /* renamed from: D0 */
    private void m8641D0(int i6, boolean z5, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        ofFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m8696I0(actionMenuView, i6, z5)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        } else {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            ofFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            ofFloat2.addListener(new C1557g(actionMenuView, i6, z5));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(ofFloat2, ofFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public void m8642E0() {
        ArrayList<InterfaceC1560j> arrayList;
        int i6 = this.f7156m0 - 1;
        this.f7156m0 = i6;
        if (i6 != 0 || (arrayList = this.f7157n0) == null) {
            return;
        }
        Iterator<InterfaceC1560j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m8714a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F0 */
    public void m8643F0() {
        ArrayList<InterfaceC1560j> arrayList;
        int i6 = this.f7156m0;
        this.f7156m0 = i6 + 1;
        if (i6 != 0 || (arrayList = this.f7157n0) == null) {
            return;
        }
        Iterator<InterfaceC1560j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m8715b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public FloatingActionButton m8644G0() {
        View m8645H0 = m8645H0();
        if (m8645H0 instanceof FloatingActionButton) {
            return (FloatingActionButton) m8645H0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H0 */
    public View m8645H0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m2721w(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public float m8646J0(int i6) {
        boolean m9806n = C1698e0.m9806n(this);
        if (i6 != 1) {
            return 0.0f;
        }
        return ((getMeasuredWidth() / 2) - ((m9806n ? this.f7164u0 : this.f7163t0) + ((this.f7149f0 == -1 || m8645H0() == null) ? this.f7148e0 : (r6.getMeasuredWidth() / 2) + this.f7149f0))) * (m9806n ? -1 : 1);
    }

    /* renamed from: K0 */
    private boolean m8647K0() {
        FloatingActionButton m8644G0 = m8644G0();
        return m8644G0 != null && m8644G0.m9508o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m8649M0(int i6, boolean z5) {
        if (!C0664b1.m3595Y(this)) {
            this.f7159p0 = false;
            m8697P0(this.f7158o0);
            return;
        }
        Animator animator = this.f7144a0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m8647K0()) {
            i6 = 0;
            z5 = false;
        }
        m8641D0(i6, z5, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f7144a0 = animatorSet;
        animatorSet.addListener(new C1556f());
        this.f7144a0.start();
    }

    /* renamed from: N0 */
    private void m8650N0(int i6) {
        if (this.f7145b0 == i6 || !C0664b1.m3595Y(this)) {
            return;
        }
        Animator animator = this.f7143W;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f7146c0 == 1) {
            m8640C0(i6, arrayList);
        } else {
            m8695B0(i6, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(C3488a.m17281g(getContext(), f7140z0, C3008b.f13144a));
        this.f7143W = animatorSet;
        animatorSet.addListener(new C1554d());
        this.f7143W.start();
    }

    /* renamed from: O0 */
    private Drawable m8652O0(Drawable drawable) {
        if (drawable == null || this.f7141U == null) {
            return drawable;
        }
        Drawable m3114r = C0537a.m3114r(drawable.mutate());
        C0537a.m3110n(m3114r, this.f7141U.intValue());
        return m3114r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m8655Q0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f7144a0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m8647K0()) {
            m8660T0(actionMenuView, this.f7145b0, this.f7160q0);
        } else {
            m8660T0(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public void m8657R0() {
        getTopEdgeTreatment().m8728o(getFabTranslationX());
        this.f7142V.m12784c0((this.f7160q0 && m8647K0() && this.f7147d0 == 1) ? 1.0f : 0.0f);
        View m8645H0 = m8645H0();
        if (m8645H0 != null) {
            m8645H0.setTranslationY(getFabTranslationY());
            m8645H0.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: T0 */
    private void m8660T0(ActionMenuView actionMenuView, int i6, boolean z5) {
        m8662U0(actionMenuView, i6, z5, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m8662U0(ActionMenuView actionMenuView, int i6, boolean z5, boolean z6) {
        RunnableC1558h runnableC1558h = new RunnableC1558h(actionMenuView, i6, z5);
        if (z6) {
            actionMenuView.post(runnableC1558h);
        } else {
            runnableC1558h.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public static void m8664V0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C0459e c0459e = (CoordinatorLayout.C0459e) view.getLayoutParams();
        c0459e.f3016d = 17;
        int i6 = bottomAppBar.f7147d0;
        if (i6 == 1) {
            c0459e.f3016d = 17 | 48;
        }
        if (i6 == 0) {
            c0459e.f3016d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f7162s0;
    }

    private int getFabAlignmentAnimationDuration() {
        return C3488a.m17280f(getContext(), f7139y0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m8646J0(this.f7145b0);
    }

    private float getFabTranslationY() {
        if (this.f7147d0 == 1) {
            return -getTopEdgeTreatment().m8717c();
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f7164u0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f7163t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1562b getTopEdgeTreatment() {
        return (C1562b) this.f7142V.m12768E().m12830p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z0 */
    public void m8694z0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m9500e(this.f7165v0);
        floatingActionButton.m9501f(new C1559i());
        floatingActionButton.m9502g(this.f7166w0);
    }

    /* renamed from: B0 */
    protected void m8695B0(int i6, List<Animator> list) {
        FloatingActionButton m8644G0 = m8644G0();
        if (m8644G0 == null || m8644G0.m9507n()) {
            return;
        }
        m8643F0();
        m8644G0.m9505l(new C1555e(i6));
    }

    /* renamed from: I0 */
    protected int m8696I0(ActionMenuView actionMenuView, int i6, boolean z5) {
        int i7 = 0;
        if (this.f7150g0 != 1 && (i6 != 1 || !z5)) {
            return 0;
        }
        boolean m9806n = C1698e0.m9806n(this);
        int measuredWidth = m9806n ? getMeasuredWidth() : 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f244a & 8388615) == 8388611) {
                measuredWidth = m9806n ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = m9806n ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i9 = m9806n ? this.f7163t0 : -this.f7164u0;
        if (getNavigationIcon() == null) {
            i7 = getResources().getDimensionPixelOffset(C2971e.m3_bottomappbar_horizontal_padding);
            if (!m9806n) {
                i7 = -i7;
            }
        }
        return measuredWidth - ((right + i9) + i7);
    }

    /* renamed from: P0 */
    public void m8697P0(int i6) {
        if (i6 != 0) {
            this.f7158o0 = 0;
            getMenu().clear();
            mo1115z(i6);
        }
    }

    /* renamed from: S0 */
    boolean m8698S0(int i6) {
        float f6 = i6;
        if (f6 == getTopEdgeTreatment().m8721h()) {
            return false;
        }
        getTopEdgeTreatment().m8727n(f6);
        this.f7142V.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f7142V.m12771I();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0456b
    public Behavior getBehavior() {
        if (this.f7161r0 == null) {
            this.f7161r0 = new Behavior();
        }
        return this.f7161r0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m8717c();
    }

    public int getFabAlignmentMode() {
        return this.f7145b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f7149f0;
    }

    public int getFabAnchorMode() {
        return this.f7147d0;
    }

    public int getFabAnimationMode() {
        return this.f7146c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m8719e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m8720g();
    }

    public boolean getHideOnScroll() {
        return this.f7152i0;
    }

    public int getMenuAlignmentMode() {
        return this.f7150g0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12813f(this, this.f7142V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            m8639A0();
            m8657R0();
            final View m8645H0 = m8645H0();
            if (m8645H0 != null && C0664b1.m3595Y(m8645H0)) {
                m8645H0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        m8645H0.requestLayout();
                    }
                });
            }
        }
        m8655Q0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        this.f7145b0 = savedState.f7172g;
        this.f7160q0 = savedState.f7173h;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f7172g = this.f7145b0;
        savedState.f7173h = this.f7160q0;
        return savedState;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C0537a.m3111o(this.f7142V, colorStateList);
    }

    public void setCradleVerticalOffset(float f6) {
        if (f6 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m8723j(f6);
            this.f7142V.invalidateSelf();
            m8657R0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        this.f7142V.m12782a0(f6);
        getBehavior().m8619I(this, this.f7142V.m12767D() - this.f7142V.m12766C());
    }

    public void setFabAlignmentMode(int i6) {
        setFabAlignmentModeAndReplaceMenu(i6, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i6, int i7) {
        this.f7158o0 = i7;
        this.f7159p0 = true;
        m8649M0(i6, this.f7160q0);
        m8650N0(i6);
        this.f7145b0 = i6;
    }

    public void setFabAlignmentModeEndMargin(int i6) {
        if (this.f7149f0 != i6) {
            this.f7149f0 = i6;
            m8657R0();
        }
    }

    public void setFabAnchorMode(int i6) {
        this.f7147d0 = i6;
        m8657R0();
        View m8645H0 = m8645H0();
        if (m8645H0 != null) {
            m8664V0(this, m8645H0);
            m8645H0.requestLayout();
            this.f7142V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i6) {
        this.f7146c0 = i6;
    }

    void setFabCornerSize(float f6) {
        if (f6 != getTopEdgeTreatment().m8718d()) {
            getTopEdgeTreatment().m8724k(f6);
            this.f7142V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f6) {
        if (f6 != getFabCradleMargin()) {
            getTopEdgeTreatment().m8725l(f6);
            this.f7142V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f6) {
        if (f6 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m8726m(f6);
            this.f7142V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z5) {
        this.f7152i0 = z5;
    }

    public void setMenuAlignmentMode(int i6) {
        if (this.f7150g0 != i6) {
            this.f7150g0 = i6;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m8660T0(actionMenuView, this.f7145b0, m8647K0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m8652O0(drawable));
    }

    public void setNavigationIconTint(int i6) {
        this.f7141U = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
