package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p088m2.C2969c;
import p095n2.C3008b;
import p164y2.C3488a;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: j */
    private static final int f7107j = C2969c.motionDurationLong2;

    /* renamed from: k */
    private static final int f7108k = C2969c.motionDurationMedium4;

    /* renamed from: l */
    private static final int f7109l = C2969c.motionEasingEmphasizedInterpolator;

    /* renamed from: a */
    private final LinkedHashSet<InterfaceC1544b> f7110a;

    /* renamed from: b */
    private int f7111b;

    /* renamed from: c */
    private int f7112c;

    /* renamed from: d */
    private TimeInterpolator f7113d;

    /* renamed from: e */
    private TimeInterpolator f7114e;

    /* renamed from: f */
    private int f7115f;

    /* renamed from: g */
    private int f7116g;

    /* renamed from: h */
    private int f7117h;

    /* renamed from: i */
    private ViewPropertyAnimator f7118i;

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$a */
    class C1543a extends AnimatorListenerAdapter {
        C1543a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f7118i = null;
        }
    }

    /* renamed from: com.google.android.material.behavior.HideBottomViewOnScrollBehavior$b */
    public interface InterfaceC1544b {
        /* renamed from: a */
        void m8624a(View view, int i6);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f7110a = new LinkedHashSet<>();
        this.f7115f = 0;
        this.f7116g = 2;
        this.f7117h = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7110a = new LinkedHashSet<>();
        this.f7115f = 0;
        this.f7116g = 2;
        this.f7117h = 0;
    }

    /* renamed from: F */
    private void m8615F(V v5, int i6, long j6, TimeInterpolator timeInterpolator) {
        this.f7118i = v5.animate().translationY(i6).setInterpolator(timeInterpolator).setDuration(j6).setListener(new C1543a());
    }

    /* renamed from: N */
    private void m8616N(V v5, int i6) {
        this.f7116g = i6;
        Iterator<InterfaceC1544b> it = this.f7110a.iterator();
        while (it.hasNext()) {
            it.next().m8624a(v5, this.f7116g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: A */
    public boolean mo2724A(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
        return i6 == 2;
    }

    /* renamed from: G */
    public boolean m8617G() {
        return this.f7116g == 1;
    }

    /* renamed from: H */
    public boolean m8618H() {
        return this.f7116g == 2;
    }

    /* renamed from: I */
    public void m8619I(V v5, int i6) {
        this.f7117h = i6;
        if (this.f7116g == 1) {
            v5.setTranslationY(this.f7115f + i6);
        }
    }

    /* renamed from: J */
    public void m8620J(V v5) {
        m8621K(v5, true);
    }

    /* renamed from: K */
    public void m8621K(V v5, boolean z5) {
        if (m8617G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7118i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v5.clearAnimation();
        }
        m8616N(v5, 1);
        int i6 = this.f7115f + this.f7117h;
        if (z5) {
            m8615F(v5, i6, this.f7112c, this.f7114e);
        } else {
            v5.setTranslationY(i6);
        }
    }

    /* renamed from: L */
    public void m8622L(V v5) {
        m8623M(v5, true);
    }

    /* renamed from: M */
    public void m8623M(V v5, boolean z5) {
        if (m8618H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f7118i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v5.clearAnimation();
        }
        m8616N(v5, 2);
        if (z5) {
            m8615F(v5, 0, this.f7111b, this.f7113d);
        } else {
            v5.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    public boolean mo2739l(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        this.f7115f = v5.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v5.getLayoutParams()).bottomMargin;
        this.f7111b = C3488a.m17280f(v5.getContext(), f7107j, 225);
        this.f7112c = C3488a.m17280f(v5.getContext(), f7108k, 175);
        Context context = v5.getContext();
        int i7 = f7109l;
        this.f7113d = C3488a.m17281g(context, i7, C3008b.f13147d);
        this.f7114e = C3488a.m17281g(v5.getContext(), i7, C3008b.f13146c);
        return super.mo2739l(coordinatorLayout, v5, i6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: t */
    public void mo2747t(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (i7 > 0) {
            m8620J(v5);
        } else if (i7 < 0) {
            m8622L(v5);
        }
    }
}
