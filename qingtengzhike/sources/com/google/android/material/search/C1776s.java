package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import com.google.android.material.internal.C1692b0;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.C1699f;
import com.google.android.material.internal.C1700g;
import com.google.android.material.internal.C1708o;
import com.google.android.material.internal.C1712s;
import com.google.android.material.internal.C1713t;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import java.util.Objects;
import p029e.C2400d;
import p095n2.C3008b;

/* renamed from: com.google.android.material.search.s */
/* loaded from: classes.dex */
class C1776s {

    /* renamed from: a */
    private final SearchView f8454a;

    /* renamed from: b */
    private final View f8455b;

    /* renamed from: c */
    private final ClippableRoundedCornerLayout f8456c;

    /* renamed from: d */
    private final FrameLayout f8457d;

    /* renamed from: e */
    private final FrameLayout f8458e;

    /* renamed from: f */
    private final Toolbar f8459f;

    /* renamed from: g */
    private final Toolbar f8460g;

    /* renamed from: h */
    private final TextView f8461h;

    /* renamed from: i */
    private final EditText f8462i;

    /* renamed from: j */
    private final ImageButton f8463j;

    /* renamed from: k */
    private final View f8464k;

    /* renamed from: l */
    private final TouchObserverFrameLayout f8465l;

    /* renamed from: m */
    private SearchBar f8466m;

    /* renamed from: com.google.android.material.search.s$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!C1776s.this.f8454a.m10179o()) {
                C1776s.this.f8454a.m10172E();
            }
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1776s.this.f8456c.setVisibility(0);
            C1776s.this.f8466m.m10132d0();
        }
    }

    /* renamed from: com.google.android.material.search.s$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1776s.this.f8456c.setVisibility(8);
            if (!C1776s.this.f8454a.m10179o()) {
                C1776s.this.f8454a.m10176l();
            }
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* renamed from: com.google.android.material.search.s$c */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!C1776s.this.f8454a.m10179o()) {
                C1776s.this.f8454a.m10172E();
            }
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.SHOWN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1776s.this.f8456c.setVisibility(0);
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.SHOWING);
        }
    }

    /* renamed from: com.google.android.material.search.s$d */
    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1776s.this.f8456c.setVisibility(8);
            if (!C1776s.this.f8454a.m10179o()) {
                C1776s.this.f8454a.m10176l();
            }
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1776s.this.f8454a.setTransitionState(SearchView.TransitionState.HIDING);
        }
    }

    /* renamed from: com.google.android.material.search.s$e */
    class e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f8471a;

        e(boolean z5) {
            this.f8471a = z5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1776s.this.m10205Q(this.f8471a ? 1.0f : 0.0f);
            if (this.f8471a) {
                C1776s.this.f8456c.m9619a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1776s.this.m10205Q(this.f8471a ? 0.0f : 1.0f);
        }
    }

    C1776s(SearchView searchView) {
        this.f8454a = searchView;
        this.f8455b = searchView.f8401c;
        this.f8456c = searchView.f8402f;
        this.f8457d = searchView.f8405i;
        this.f8458e = searchView.f8406j;
        this.f8459f = searchView.f8407k;
        this.f8460g = searchView.f8408l;
        this.f8461h = searchView.f8409m;
        this.f8462i = searchView.f8410n;
        this.f8463j = searchView.f8411o;
        this.f8464k = searchView.f8412p;
        this.f8465l = searchView.f8413q;
    }

    /* renamed from: A */
    private int m10190A(View view) {
        int m4062b = C0767u.m4062b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int m3567J = C0664b1.m3567J(this.f8466m);
        return C1698e0.m9806n(this.f8466m) ? ((this.f8466m.getWidth() - this.f8466m.getRight()) + m4062b) - m3567J : (this.f8466m.getLeft() - m4062b) + m3567J;
    }

    /* renamed from: B */
    private int m10191B() {
        return ((this.f8466m.getTop() + this.f8466m.getBottom()) / 2) - ((this.f8458e.getTop() + this.f8458e.getBottom()) / 2);
    }

    /* renamed from: C */
    private Animator m10192C(boolean z5) {
        return m10197H(z5, false, this.f8457d);
    }

    /* renamed from: D */
    private Animator m10193D(boolean z5) {
        Rect m9793a = C1698e0.m9793a(this.f8454a);
        Rect m10227o = m10227o();
        final Rect rect = new Rect(m10227o);
        final float cornerSize = this.f8466m.getCornerSize();
        ValueAnimator ofObject = ValueAnimator.ofObject(new C1712s(rect), m10227o, m9793a);
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.r
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1776s.this.m10201M(cornerSize, rect, valueAnimator);
            }
        });
        ofObject.setDuration(z5 ? 300L : 250L);
        ofObject.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        return ofObject;
    }

    /* renamed from: E */
    private Animator m10194E(boolean z5) {
        TimeInterpolator timeInterpolator = z5 ? C3008b.f13144a : C3008b.f13145b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z5 ? 300L : 250L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, timeInterpolator));
        ofFloat.addUpdateListener(C1708o.m9823e(this.f8455b));
        return ofFloat;
    }

    /* renamed from: F */
    private Animator m10195F(boolean z5) {
        return m10197H(z5, true, this.f8461h);
    }

    /* renamed from: G */
    private AnimatorSet m10196G(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m10198I());
        m10223k(animatorSet);
        animatorSet.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        animatorSet.setDuration(z5 ? 350L : 300L);
        return animatorSet;
    }

    /* renamed from: H */
    private Animator m10197H(boolean z5, boolean z6, View view) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z6 ? m10190A(view) : m10238z(view), 0.0f);
        ofFloat.addUpdateListener(C1708o.m9829k(view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(m10191B(), 0.0f);
        ofFloat2.addUpdateListener(C1708o.m9830l(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.setDuration(z5 ? 300L : 250L);
        animatorSet.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        return animatorSet;
    }

    /* renamed from: I */
    private Animator m10198I() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f8456c.getHeight(), 0.0f);
        ofFloat.addUpdateListener(C1708o.m9830l(this.f8456c));
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public static /* synthetic */ void m10199K(C2400d c2400d, ValueAnimator valueAnimator) {
        c2400d.setProgress(valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public static /* synthetic */ void m10200L(C1699f c1699f, ValueAnimator valueAnimator) {
        c1699f.m9812a(valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public /* synthetic */ void m10201M(float f6, Rect rect, ValueAnimator valueAnimator) {
        this.f8456c.m9621c(rect, f6 * (1.0f - valueAnimator.getAnimatedFraction()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void m10202N() {
        AnimatorSet m10237y = m10237y(true);
        m10237y.addListener(new a());
        m10237y.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void m10203O() {
        this.f8456c.setTranslationY(r0.getHeight());
        AnimatorSet m10196G = m10196G(true);
        m10196G.addListener(new c());
        m10196G.start();
    }

    /* renamed from: P */
    private void m10204P(float f6) {
        ActionMenuView m9773a;
        if (!this.f8454a.m10181q() || (m9773a = C1692b0.m9773a(this.f8459f)) == null) {
            return;
        }
        m9773a.setAlpha(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m10205Q(float f6) {
        this.f8463j.setAlpha(f6);
        this.f8464k.setAlpha(f6);
        this.f8465l.setAlpha(f6);
        m10204P(f6);
    }

    /* renamed from: R */
    private void m10206R(Drawable drawable) {
        if (drawable instanceof C2400d) {
            ((C2400d) drawable).setProgress(1.0f);
        }
        if (drawable instanceof C1699f) {
            ((C1699f) drawable).m9812a(1.0f);
        }
    }

    /* renamed from: S */
    private void m10207S(Toolbar toolbar) {
        ActionMenuView m9773a = C1692b0.m9773a(toolbar);
        if (m9773a != null) {
            for (int i6 = 0; i6 < m9773a.getChildCount(); i6++) {
                View childAt = m9773a.getChildAt(i6);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    /* renamed from: U */
    private void m10208U() {
        Toolbar toolbar;
        int i6;
        Menu menu = this.f8460g.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.f8466m.getMenuResId() == -1 || !this.f8454a.m10181q()) {
            toolbar = this.f8460g;
            i6 = 8;
        } else {
            this.f8460g.mo1115z(this.f8466m.getMenuResId());
            m10207S(this.f8460g);
            toolbar = this.f8460g;
            i6 = 0;
        }
        toolbar.setVisibility(i6);
    }

    /* renamed from: W */
    private void m10209W() {
        if (this.f8454a.m10179o()) {
            this.f8454a.m10176l();
        }
        AnimatorSet m10237y = m10237y(false);
        m10237y.addListener(new b());
        m10237y.start();
    }

    /* renamed from: X */
    private void m10210X() {
        if (this.f8454a.m10179o()) {
            this.f8454a.m10176l();
        }
        AnimatorSet m10196G = m10196G(false);
        m10196G.addListener(new d());
        m10196G.start();
    }

    /* renamed from: Y */
    private void m10211Y() {
        if (this.f8454a.m10179o()) {
            this.f8454a.m10172E();
        }
        this.f8454a.setTransitionState(SearchView.TransitionState.SHOWING);
        m10208U();
        this.f8462i.setText(this.f8466m.getText());
        EditText editText = this.f8462i;
        editText.setSelection(editText.getText().length());
        this.f8456c.setVisibility(4);
        this.f8456c.post(new Runnable() { // from class: com.google.android.material.search.o
            @Override // java.lang.Runnable
            public final void run() {
                C1776s.this.m10202N();
            }
        });
    }

    /* renamed from: Z */
    private void m10212Z() {
        if (this.f8454a.m10179o()) {
            final SearchView searchView = this.f8454a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.p
                @Override // java.lang.Runnable
                public final void run() {
                    SearchView.this.m10172E();
                }
            }, 150L);
        }
        this.f8456c.setVisibility(4);
        this.f8456c.post(new Runnable() { // from class: com.google.android.material.search.q
            @Override // java.lang.Runnable
            public final void run() {
                C1776s.this.m10203O();
            }
        });
    }

    /* renamed from: j */
    private void m10222j(AnimatorSet animatorSet) {
        ActionMenuView m9773a = C1692b0.m9773a(this.f8459f);
        if (m9773a == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m10238z(m9773a), 0.0f);
        ofFloat.addUpdateListener(C1708o.m9829k(m9773a));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(m10191B(), 0.0f);
        ofFloat2.addUpdateListener(C1708o.m9830l(m9773a));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    /* renamed from: k */
    private void m10223k(AnimatorSet animatorSet) {
        ImageButton m9776d = C1692b0.m9776d(this.f8459f);
        if (m9776d == null) {
            return;
        }
        Drawable m3113q = C0537a.m3113q(m9776d.getDrawable());
        if (!this.f8454a.m10180p()) {
            m10206R(m3113q);
        } else {
            m10225m(animatorSet, m3113q);
            m10226n(animatorSet, m3113q);
        }
    }

    /* renamed from: l */
    private void m10224l(AnimatorSet animatorSet) {
        ImageButton m9776d = C1692b0.m9776d(this.f8459f);
        if (m9776d == null) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m10190A(m9776d), 0.0f);
        ofFloat.addUpdateListener(C1708o.m9829k(m9776d));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(m10191B(), 0.0f);
        ofFloat2.addUpdateListener(C1708o.m9830l(m9776d));
        animatorSet.playTogether(ofFloat, ofFloat2);
    }

    /* renamed from: m */
    private void m10225m(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof C2400d) {
            final C2400d c2400d = (C2400d) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.n
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C1776s.m10199K(C2400d.this, valueAnimator);
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    /* renamed from: n */
    private void m10226n(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof C1699f) {
            final C1699f c1699f = (C1699f) drawable;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.m
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C1776s.m10200L(C1699f.this, valueAnimator);
                }
            });
            animatorSet.playTogether(ofFloat);
        }
    }

    /* renamed from: o */
    private Rect m10227o() {
        int[] iArr = new int[2];
        this.f8466m.getLocationOnScreen(iArr);
        int i6 = iArr[0];
        int i7 = iArr[1];
        int[] iArr2 = new int[2];
        this.f8456c.getLocationOnScreen(iArr2);
        int i8 = i6 - iArr2[0];
        int i9 = i7 - iArr2[1];
        return new Rect(i8, i9, this.f8466m.getWidth() + i8, this.f8466m.getHeight() + i9);
    }

    /* renamed from: p */
    private Animator m10228p(boolean z5) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z5 ? 300L : 250L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        if (this.f8454a.m10181q()) {
            ofFloat.addUpdateListener(new C1700g(C1692b0.m9773a(this.f8460g), C1692b0.m9773a(this.f8459f)));
        }
        return ofFloat;
    }

    /* renamed from: q */
    private Animator m10229q(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        m10224l(animatorSet);
        m10223k(animatorSet);
        m10222j(animatorSet);
        animatorSet.setDuration(z5 ? 300L : 250L);
        animatorSet.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        return animatorSet;
    }

    /* renamed from: r */
    private Animator m10230r(boolean z5) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z5 ? 50L : 42L);
        ofFloat.setStartDelay(z5 ? 250L : 0L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, C3008b.f13144a));
        ofFloat.addUpdateListener(C1708o.m9823e(this.f8463j));
        return ofFloat;
    }

    /* renamed from: s */
    private Animator m10231s(boolean z5) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(z5 ? 150L : 83L);
        ofFloat.setStartDelay(z5 ? 75L : 0L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, C3008b.f13144a));
        ofFloat.addUpdateListener(C1708o.m9823e(this.f8464k, this.f8465l));
        return ofFloat;
    }

    /* renamed from: t */
    private Animator m10232t(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m10231s(z5), m10234v(z5), m10233u(z5));
        return animatorSet;
    }

    /* renamed from: u */
    private Animator m10233u(boolean z5) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        ofFloat.setDuration(z5 ? 300L : 250L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        ofFloat.addUpdateListener(C1708o.m9824f(this.f8465l));
        return ofFloat;
    }

    /* renamed from: v */
    private Animator m10234v(boolean z5) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((this.f8465l.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        ofFloat.setDuration(z5 ? 300L : 250L);
        ofFloat.setInterpolator(C1713t.m9890a(z5, C3008b.f13145b));
        ofFloat.addUpdateListener(C1708o.m9830l(this.f8464k));
        return ofFloat;
    }

    /* renamed from: w */
    private Animator m10235w(boolean z5) {
        return m10197H(z5, false, this.f8460g);
    }

    /* renamed from: x */
    private Animator m10236x(boolean z5) {
        return m10197H(z5, true, this.f8462i);
    }

    /* renamed from: y */
    private AnimatorSet m10237y(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m10194E(z5), m10193D(z5), m10230r(z5), m10232t(z5), m10229q(z5), m10192C(z5), m10235w(z5), m10228p(z5), m10236x(z5), m10195F(z5));
        animatorSet.addListener(new e(z5));
        return animatorSet;
    }

    /* renamed from: z */
    private int m10238z(View view) {
        int m4061a = C0767u.m4061a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return C1698e0.m9806n(this.f8466m) ? this.f8466m.getLeft() - m4061a : (this.f8466m.getRight() - this.f8454a.getWidth()) + m4061a;
    }

    /* renamed from: J */
    void m10239J() {
        if (this.f8466m != null) {
            m10209W();
        } else {
            m10210X();
        }
    }

    /* renamed from: T */
    void m10240T(SearchBar searchBar) {
        this.f8466m = searchBar;
    }

    /* renamed from: V */
    void m10241V() {
        if (this.f8466m != null) {
            m10211Y();
        } else {
            m10212Z();
        }
    }
}
