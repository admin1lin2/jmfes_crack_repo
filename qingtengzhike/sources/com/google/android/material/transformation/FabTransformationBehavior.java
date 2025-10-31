package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import com.google.android.material.circularreveal.C1603a;
import com.google.android.material.circularreveal.C1604b;
import com.google.android.material.circularreveal.InterfaceC1605c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p088m2.C2973g;
import p095n2.C3008b;
import p095n2.C3009c;
import p095n2.C3010d;
import p095n2.C3011e;
import p095n2.C3012f;
import p095n2.C3015i;
import p095n2.C3016j;
import p095n2.C3017k;
import p158x2.C3472a;

@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    private final Rect f9041c;

    /* renamed from: d */
    private final RectF f9042d;

    /* renamed from: e */
    private final RectF f9043e;

    /* renamed from: f */
    private final int[] f9044f;

    /* renamed from: g */
    private float f9045g;

    /* renamed from: h */
    private float f9046h;

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$a */
    class C1890a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f9047a;

        /* renamed from: b */
        final /* synthetic */ View f9048b;

        /* renamed from: c */
        final /* synthetic */ View f9049c;

        C1890a(boolean z5, View view, View view2) {
            this.f9047a = z5;
            this.f9048b = view;
            this.f9049c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f9047a) {
                return;
            }
            this.f9048b.setVisibility(4);
            this.f9049c.setAlpha(1.0f);
            this.f9049c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f9047a) {
                this.f9048b.setVisibility(0);
                this.f9049c.setAlpha(0.0f);
                this.f9049c.setVisibility(4);
            }
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$b */
    class C1891b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f9051a;

        C1891b(View view) {
            this.f9051a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f9051a.invalidate();
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$c */
    class C1892c extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1605c f9053a;

        /* renamed from: b */
        final /* synthetic */ Drawable f9054b;

        C1892c(InterfaceC1605c interfaceC1605c, Drawable drawable) {
            this.f9053a = interfaceC1605c;
            this.f9054b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9053a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f9053a.setCircularRevealOverlayDrawable(this.f9054b);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$d */
    class C1893d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1605c f9056a;

        C1893d(InterfaceC1605c interfaceC1605c) {
            this.f9056a = interfaceC1605c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC1605c.e revealInfo = this.f9056a.getRevealInfo();
            revealInfo.f7542c = Float.MAX_VALUE;
            this.f9056a.setRevealInfo(revealInfo);
        }
    }

    /* renamed from: com.google.android.material.transformation.FabTransformationBehavior$e */
    protected static class C1894e {

        /* renamed from: a */
        public C3015i f9058a;

        /* renamed from: b */
        public C3017k f9059b;

        protected C1894e() {
        }
    }

    public FabTransformationBehavior() {
        this.f9041c = new Rect();
        this.f9042d = new RectF();
        this.f9043e = new RectF();
        this.f9044f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9041c = new Rect();
        this.f9042d = new RectF();
        this.f9043e = new RectF();
        this.f9044f = new int[2];
    }

    /* renamed from: K */
    private ViewGroup m10978K(View view) {
        View findViewById = view.findViewById(C2973g.mtrl_child_content_container);
        return findViewById != null ? m10998f0(findViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? m10998f0(((ViewGroup) view).getChildAt(0)) : m10998f0(view);
    }

    /* renamed from: L */
    private void m10979L(View view, C1894e c1894e, C3016j c3016j, C3016j c3016j2, float f6, float f7, float f8, float f9, RectF rectF) {
        float m10986S = m10986S(c1894e, c3016j, f6, f8);
        float m10986S2 = m10986S(c1894e, c3016j2, f7, f9);
        Rect rect = this.f9041c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f9042d;
        rectF2.set(rect);
        RectF rectF3 = this.f9043e;
        m10987T(view, rectF3);
        rectF3.offset(m10986S, m10986S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    /* renamed from: M */
    private void m10980M(View view, RectF rectF) {
        m10987T(view, rectF);
        rectF.offset(this.f9045g, this.f9046h);
    }

    /* renamed from: N */
    private Pair<C3016j, C3016j> m10981N(float f6, float f7, boolean z5, C1894e c1894e) {
        C3016j m15263h;
        C3015i c3015i;
        String str;
        if (f6 == 0.0f || f7 == 0.0f) {
            m15263h = c1894e.f9058a.m15263h("translationXLinear");
            c3015i = c1894e.f9058a;
            str = "translationYLinear";
        } else if ((!z5 || f7 >= 0.0f) && (z5 || f7 <= 0.0f)) {
            m15263h = c1894e.f9058a.m15263h("translationXCurveDownwards");
            c3015i = c1894e.f9058a;
            str = "translationYCurveDownwards";
        } else {
            m15263h = c1894e.f9058a.m15263h("translationXCurveUpwards");
            c3015i = c1894e.f9058a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(m15263h, c3015i.m15263h(str));
    }

    /* renamed from: O */
    private float m10982O(View view, View view2, C3017k c3017k) {
        RectF rectF = this.f9042d;
        RectF rectF2 = this.f9043e;
        m10980M(view, rectF);
        m10987T(view2, rectF2);
        rectF2.offset(-m10984Q(view, view2, c3017k), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    /* renamed from: P */
    private float m10983P(View view, View view2, C3017k c3017k) {
        RectF rectF = this.f9042d;
        RectF rectF2 = this.f9043e;
        m10980M(view, rectF);
        m10987T(view2, rectF2);
        rectF2.offset(0.0f, -m10985R(view, view2, c3017k));
        return rectF.centerY() - rectF2.top;
    }

    /* renamed from: Q */
    private float m10984Q(View view, View view2, C3017k c3017k) {
        float centerX;
        float centerX2;
        float f6;
        RectF rectF = this.f9042d;
        RectF rectF2 = this.f9043e;
        m10980M(view, rectF);
        m10987T(view2, rectF2);
        int i6 = c3017k.f13164a & 7;
        if (i6 == 1) {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        } else if (i6 == 3) {
            centerX = rectF2.left;
            centerX2 = rectF.left;
        } else {
            if (i6 != 5) {
                f6 = 0.0f;
                return f6 + c3017k.f13165b;
            }
            centerX = rectF2.right;
            centerX2 = rectF.right;
        }
        f6 = centerX - centerX2;
        return f6 + c3017k.f13165b;
    }

    /* renamed from: R */
    private float m10985R(View view, View view2, C3017k c3017k) {
        float centerY;
        float centerY2;
        float f6;
        RectF rectF = this.f9042d;
        RectF rectF2 = this.f9043e;
        m10980M(view, rectF);
        m10987T(view2, rectF2);
        int i6 = c3017k.f13164a & 112;
        if (i6 == 16) {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        } else if (i6 == 48) {
            centerY = rectF2.top;
            centerY2 = rectF.top;
        } else {
            if (i6 != 80) {
                f6 = 0.0f;
                return f6 + c3017k.f13166c;
            }
            centerY = rectF2.bottom;
            centerY2 = rectF.bottom;
        }
        f6 = centerY - centerY2;
        return f6 + c3017k.f13166c;
    }

    /* renamed from: S */
    private float m10986S(C1894e c1894e, C3016j c3016j, float f6, float f7) {
        long m15272c = c3016j.m15272c();
        long m15273d = c3016j.m15273d();
        C3016j m15263h = c1894e.f9058a.m15263h("expansion");
        return C3008b.m15244a(f6, f7, c3016j.m15274e().getInterpolation((((m15263h.m15272c() + m15263h.m15273d()) + 17) - m15272c) / m15273d));
    }

    /* renamed from: T */
    private void m10987T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f9044f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* renamed from: U */
    private void m10988U(View view, View view2, boolean z5, boolean z6, C1894e c1894e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup m10978K;
        ObjectAnimator ofFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof InterfaceC1605c) && C1604b.f7526j == 0) || (m10978K = m10978K(view2)) == null) {
                return;
            }
            if (z5) {
                if (!z6) {
                    C3011e.f13150a.set(m10978K, Float.valueOf(0.0f));
                }
                ofFloat = ObjectAnimator.ofFloat(m10978K, C3011e.f13150a, 1.0f);
            } else {
                ofFloat = ObjectAnimator.ofFloat(m10978K, C3011e.f13150a, 0.0f);
            }
            c1894e.f9058a.m15263h("contentFade").m15271a(ofFloat);
            list.add(ofFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    private void m10989V(View view, View view2, boolean z5, boolean z6, C1894e c1894e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if (view2 instanceof InterfaceC1605c) {
            InterfaceC1605c interfaceC1605c = (InterfaceC1605c) view2;
            int m10997d0 = m10997d0(view);
            int i6 = 16777215 & m10997d0;
            if (z5) {
                if (!z6) {
                    interfaceC1605c.setCircularRevealScrimColor(m10997d0);
                }
                ofInt = ObjectAnimator.ofInt(interfaceC1605c, InterfaceC1605c.d.f7539a, i6);
            } else {
                ofInt = ObjectAnimator.ofInt(interfaceC1605c, InterfaceC1605c.d.f7539a, m10997d0);
            }
            ofInt.setEvaluator(C3010d.m15248b());
            c1894e.f9058a.m15263h("color").m15271a(ofInt);
            list.add(ofInt);
        }
    }

    /* renamed from: W */
    private void m10990W(View view, View view2, boolean z5, C1894e c1894e, List<Animator> list) {
        float m10984Q = m10984Q(view, view2, c1894e.f9059b);
        float m10985R = m10985R(view, view2, c1894e.f9059b);
        Pair<C3016j, C3016j> m10981N = m10981N(m10984Q, m10985R, z5, c1894e);
        C3016j c3016j = (C3016j) m10981N.first;
        C3016j c3016j2 = (C3016j) m10981N.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z5) {
            m10984Q = this.f9045g;
        }
        fArr[0] = m10984Q;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z5) {
            m10985R = this.f9046h;
        }
        fArr2[0] = m10985R;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        c3016j.m15271a(ofFloat);
        c3016j2.m15271a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    @TargetApi(21)
    /* renamed from: X */
    private void m10991X(View view, View view2, boolean z5, boolean z6, C1894e c1894e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        float m3645y = C0664b1.m3645y(view2) - C0664b1.m3645y(view);
        if (z5) {
            if (!z6) {
                view2.setTranslationZ(-m3645y);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -m3645y);
        }
        c1894e.f9058a.m15263h("elevation").m15271a(ofFloat);
        list.add(ofFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Y */
    private void m10992Y(View view, View view2, boolean z5, boolean z6, C1894e c1894e, float f6, float f7, List<Animator> list, List<Animator.AnimatorListener> list2) {
        Animator animator;
        if (view2 instanceof InterfaceC1605c) {
            InterfaceC1605c interfaceC1605c = (InterfaceC1605c) view2;
            float m10982O = m10982O(view, view2, c1894e.f9059b);
            float m10983P = m10983P(view, view2, c1894e.f9059b);
            ((FloatingActionButton) view).m9503i(this.f9041c);
            float width = this.f9041c.width() / 2.0f;
            C3016j m15263h = c1894e.f9058a.m15263h("expansion");
            if (z5) {
                if (!z6) {
                    interfaceC1605c.setRevealInfo(new InterfaceC1605c.e(m10982O, m10983P, width));
                }
                if (z6) {
                    width = interfaceC1605c.getRevealInfo().f7542c;
                }
                animator = C1603a.m9186a(interfaceC1605c, m10982O, m10983P, C3472a.m17077b(m10982O, m10983P, 0.0f, 0.0f, f6, f7));
                animator.addListener(new C1893d(interfaceC1605c));
                m10995b0(view2, m15263h.m15272c(), (int) m10982O, (int) m10983P, width, list);
            } else {
                float f8 = interfaceC1605c.getRevealInfo().f7542c;
                Animator m9186a = C1603a.m9186a(interfaceC1605c, m10982O, m10983P, width);
                int i6 = (int) m10982O;
                int i7 = (int) m10983P;
                m10995b0(view2, m15263h.m15272c(), i6, i7, f8, list);
                m10994a0(view2, m15263h.m15272c(), m15263h.m15273d(), c1894e.f9058a.m15264i(), i6, i7, width, list);
                animator = m9186a;
            }
            m15263h.m15271a(animator);
            list.add(animator);
            list2.add(C1603a.m9187b(interfaceC1605c));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Z */
    private void m10993Z(View view, View view2, boolean z5, boolean z6, C1894e c1894e, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof InterfaceC1605c) && (view instanceof ImageView)) {
            InterfaceC1605c interfaceC1605c = (InterfaceC1605c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z5) {
                if (!z6) {
                    drawable.setAlpha(255);
                }
                ofInt = ObjectAnimator.ofInt(drawable, C3012f.f13151b, 0);
            } else {
                ofInt = ObjectAnimator.ofInt(drawable, C3012f.f13151b, 255);
            }
            ofInt.addUpdateListener(new C1891b(view2));
            c1894e.f9058a.m15263h("iconFade").m15271a(ofInt);
            list.add(ofInt);
            list2.add(new C1892c(interfaceC1605c, drawable));
        }
    }

    /* renamed from: a0 */
    private void m10994a0(View view, long j6, long j7, long j8, int i6, int i7, float f6, List<Animator> list) {
        long j9 = j6 + j7;
        if (j9 < j8) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i6, i7, f6, f6);
            createCircularReveal.setStartDelay(j9);
            createCircularReveal.setDuration(j8 - j9);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: b0 */
    private void m10995b0(View view, long j6, int i6, int i7, float f6, List<Animator> list) {
        if (j6 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i6, i7, f6, f6);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j6);
            list.add(createCircularReveal);
        }
    }

    /* renamed from: c0 */
    private void m10996c0(View view, View view2, boolean z5, boolean z6, C1894e c1894e, List<Animator> list, List<Animator.AnimatorListener> list2, RectF rectF) {
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float m10984Q = m10984Q(view, view2, c1894e.f9059b);
        float m10985R = m10985R(view, view2, c1894e.f9059b);
        Pair<C3016j, C3016j> m10981N = m10981N(m10984Q, m10985R, z5, c1894e);
        C3016j c3016j = (C3016j) m10981N.first;
        C3016j c3016j2 = (C3016j) m10981N.second;
        if (z5) {
            if (!z6) {
                view2.setTranslationX(-m10984Q);
                view2.setTranslationY(-m10985R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            m10979L(view2, c1894e, c3016j, c3016j2, -m10984Q, -m10985R, 0.0f, 0.0f, rectF);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -m10984Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -m10985R);
        }
        c3016j.m15271a(ofFloat);
        c3016j2.m15271a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    /* renamed from: d0 */
    private int m10997d0(View view) {
        ColorStateList m3637u = C0664b1.m3637u(view);
        if (m3637u != null) {
            return m3637u.getColorForState(view.getDrawableState(), m3637u.getDefaultColor());
        }
        return 0;
    }

    /* renamed from: f0 */
    private ViewGroup m10998f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: J */
    protected AnimatorSet mo10977J(View view, View view2, boolean z5, boolean z6) {
        C1894e mo10999e0 = mo10999e0(view2.getContext(), z5);
        if (z5) {
            this.f9045g = view.getTranslationX();
            this.f9046h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m10991X(view, view2, z5, z6, mo10999e0, arrayList, arrayList2);
        RectF rectF = this.f9042d;
        m10996c0(view, view2, z5, z6, mo10999e0, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        m10990W(view, view2, z5, mo10999e0, arrayList);
        m10993Z(view, view2, z5, z6, mo10999e0, arrayList, arrayList2);
        m10992Y(view, view2, z5, z6, mo10999e0, width, height, arrayList, arrayList2);
        m10989V(view, view2, z5, z6, mo10999e0, arrayList, arrayList2);
        m10988U(view, view2, z5, z6, mo10999e0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        C3009c.m15247a(animatorSet, arrayList);
        animatorSet.addListener(new C1890a(z5, view2, view));
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            animatorSet.addListener(arrayList2.get(i6));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: e */
    public boolean mo2732e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    /* renamed from: e0 */
    protected abstract C1894e mo10999e0(Context context, boolean z5);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: g */
    public void mo2734g(CoordinatorLayout.C0459e c0459e) {
        if (c0459e.f3020h == 0) {
            c0459e.f3020h = 80;
        }
    }
}
