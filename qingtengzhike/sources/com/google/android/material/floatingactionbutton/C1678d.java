package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1714u;
import java.util.ArrayList;
import java.util.Iterator;
import p011b3.C1343b;
import p018c3.InterfaceC1381b;
import p026d3.C2365h;
import p026d3.C2366i;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2974h;
import p095n2.C3008b;
import p095n2.C3009c;
import p095n2.C3013g;
import p095n2.C3014h;
import p095n2.C3015i;
import p164y2.C3488a;

/* renamed from: com.google.android.material.floatingactionbutton.d */
/* loaded from: classes.dex */
class C1678d {

    /* renamed from: D */
    static final TimeInterpolator f7829D = C3008b.f13146c;

    /* renamed from: E */
    private static final int f7830E = C2969c.motionDurationLong2;

    /* renamed from: F */
    private static final int f7831F = C2969c.motionEasingEmphasizedInterpolator;

    /* renamed from: G */
    private static final int f7832G = C2969c.motionDurationMedium1;

    /* renamed from: H */
    private static final int f7833H = C2969c.motionEasingEmphasizedAccelerateInterpolator;

    /* renamed from: I */
    static final int[] f7834I = {R.attr.state_pressed, R.attr.state_enabled};

    /* renamed from: J */
    static final int[] f7835J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: K */
    static final int[] f7836K = {R.attr.state_focused, R.attr.state_enabled};

    /* renamed from: L */
    static final int[] f7837L = {R.attr.state_hovered, R.attr.state_enabled};

    /* renamed from: M */
    static final int[] f7838M = {R.attr.state_enabled};

    /* renamed from: N */
    static final int[] f7839N = new int[0];

    /* renamed from: C */
    private ViewTreeObserver.OnPreDrawListener f7842C;

    /* renamed from: a */
    C2370m f7843a;

    /* renamed from: b */
    C2365h f7844b;

    /* renamed from: c */
    Drawable f7845c;

    /* renamed from: d */
    C1677c f7846d;

    /* renamed from: e */
    Drawable f7847e;

    /* renamed from: f */
    boolean f7848f;

    /* renamed from: h */
    float f7850h;

    /* renamed from: i */
    float f7851i;

    /* renamed from: j */
    float f7852j;

    /* renamed from: k */
    int f7853k;

    /* renamed from: l */
    private final C1714u f7854l;

    /* renamed from: m */
    private Animator f7855m;

    /* renamed from: n */
    private C3015i f7856n;

    /* renamed from: o */
    private C3015i f7857o;

    /* renamed from: p */
    private float f7858p;

    /* renamed from: r */
    private int f7860r;

    /* renamed from: t */
    private ArrayList<Animator.AnimatorListener> f7862t;

    /* renamed from: u */
    private ArrayList<Animator.AnimatorListener> f7863u;

    /* renamed from: v */
    private ArrayList<j> f7864v;

    /* renamed from: w */
    final FloatingActionButton f7865w;

    /* renamed from: x */
    final InterfaceC1381b f7866x;

    /* renamed from: g */
    boolean f7849g = true;

    /* renamed from: q */
    private float f7859q = 1.0f;

    /* renamed from: s */
    private int f7861s = 0;

    /* renamed from: y */
    private final Rect f7867y = new Rect();

    /* renamed from: z */
    private final RectF f7868z = new RectF();

    /* renamed from: A */
    private final RectF f7840A = new RectF();

    /* renamed from: B */
    private final Matrix f7841B = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.d$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f7869a;

        /* renamed from: b */
        final /* synthetic */ boolean f7870b;

        /* renamed from: c */
        final /* synthetic */ k f7871c;

        a(boolean z5, k kVar) {
            this.f7870b = z5;
            this.f7871c = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f7869a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1678d.this.f7861s = 0;
            C1678d.this.f7855m = null;
            if (this.f7869a) {
                return;
            }
            FloatingActionButton floatingActionButton = C1678d.this.f7865w;
            boolean z5 = this.f7870b;
            floatingActionButton.m9649b(z5 ? 8 : 4, z5);
            k kVar = this.f7871c;
            if (kVar != null) {
                kVar.mo9520b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1678d.this.f7865w.m9649b(0, this.f7870b);
            C1678d.this.f7861s = 1;
            C1678d.this.f7855m = animator;
            this.f7869a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$b */
    class b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f7873a;

        /* renamed from: b */
        final /* synthetic */ k f7874b;

        b(boolean z5, k kVar) {
            this.f7873a = z5;
            this.f7874b = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1678d.this.f7861s = 0;
            C1678d.this.f7855m = null;
            k kVar = this.f7874b;
            if (kVar != null) {
                kVar.mo9519a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1678d.this.f7865w.m9649b(0, this.f7873a);
            C1678d.this.f7861s = 2;
            C1678d.this.f7855m = animator;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$c */
    class c extends C3014h {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f6, Matrix matrix, Matrix matrix2) {
            C1678d.this.f7859q = f6;
            return super.evaluate(f6, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d */
    class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f7877a;

        /* renamed from: b */
        final /* synthetic */ float f7878b;

        /* renamed from: c */
        final /* synthetic */ float f7879c;

        /* renamed from: d */
        final /* synthetic */ float f7880d;

        /* renamed from: e */
        final /* synthetic */ float f7881e;

        /* renamed from: f */
        final /* synthetic */ float f7882f;

        /* renamed from: g */
        final /* synthetic */ float f7883g;

        /* renamed from: h */
        final /* synthetic */ Matrix f7884h;

        d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, Matrix matrix) {
            this.f7877a = f6;
            this.f7878b = f7;
            this.f7879c = f8;
            this.f7880d = f9;
            this.f7881e = f10;
            this.f7882f = f11;
            this.f7883g = f12;
            this.f7884h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C1678d.this.f7865w.setAlpha(C3008b.m15245b(this.f7877a, this.f7878b, 0.0f, 0.2f, floatValue));
            C1678d.this.f7865w.setScaleX(C3008b.m15244a(this.f7879c, this.f7880d, floatValue));
            C1678d.this.f7865w.setScaleY(C3008b.m15244a(this.f7881e, this.f7880d, floatValue));
            C1678d.this.f7859q = C3008b.m15244a(this.f7882f, this.f7883g, floatValue);
            C1678d.this.m9546h(C3008b.m15244a(this.f7882f, this.f7883g, floatValue), this.f7884h);
            C1678d.this.f7865w.setImageMatrix(this.f7884h);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$e */
    class e implements TypeEvaluator<Float> {

        /* renamed from: a */
        FloatEvaluator f7886a = new FloatEvaluator();

        e() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f6, Float f7, Float f8) {
            float floatValue = this.f7886a.evaluate(f6, (Number) f7, (Number) f8).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$f */
    class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C1678d.this.m9557G();
            return true;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$g */
    private class g extends m {
        g() {
            super(C1678d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.m
        /* renamed from: a */
        protected float mo9601a() {
            return 0.0f;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$h */
    private class h extends m {
        h() {
            super(C1678d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.m
        /* renamed from: a */
        protected float mo9601a() {
            C1678d c1678d = C1678d.this;
            return c1678d.f7850h + c1678d.f7851i;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$i */
    private class i extends m {
        i() {
            super(C1678d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.m
        /* renamed from: a */
        protected float mo9601a() {
            C1678d c1678d = C1678d.this;
            return c1678d.f7850h + c1678d.f7852j;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$j */
    interface j {
        /* renamed from: a */
        void mo9521a();

        /* renamed from: b */
        void mo9522b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$k */
    interface k {
        /* renamed from: a */
        void mo9519a();

        /* renamed from: b */
        void mo9520b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$l */
    private class l extends m {
        l() {
            super(C1678d.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.m
        /* renamed from: a */
        protected float mo9601a() {
            return C1678d.this.f7850h;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$m */
    private abstract class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f7893a;

        /* renamed from: b */
        private float f7894b;

        /* renamed from: c */
        private float f7895c;

        private m() {
        }

        /* synthetic */ m(C1678d c1678d, a aVar) {
            this();
        }

        /* renamed from: a */
        protected abstract float mo9601a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1678d.this.m9583f0((int) this.f7895c);
            this.f7893a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f7893a) {
                C2365h c2365h = C1678d.this.f7844b;
                this.f7894b = c2365h == null ? 0.0f : c2365h.m12801w();
                this.f7895c = mo9601a();
                this.f7893a = true;
            }
            C1678d c1678d = C1678d.this;
            float f6 = this.f7894b;
            c1678d.m9583f0((int) (f6 + ((this.f7895c - f6) * valueAnimator.getAnimatedFraction())));
        }
    }

    C1678d(FloatingActionButton floatingActionButton, InterfaceC1381b interfaceC1381b) {
        this.f7865w = floatingActionButton;
        this.f7866x = interfaceC1381b;
        C1714u c1714u = new C1714u();
        this.f7854l = c1714u;
        c1714u.m9891a(f7834I, m9549k(new i()));
        c1714u.m9891a(f7835J, m9549k(new h()));
        c1714u.m9891a(f7836K, m9549k(new h()));
        c1714u.m9891a(f7837L, m9549k(new h()));
        c1714u.m9891a(f7838M, m9549k(new l()));
        c1714u.m9891a(f7839N, m9549k(new g()));
        this.f7858p = floatingActionButton.getRotation();
    }

    /* renamed from: Z */
    private boolean m9540Z() {
        return C0664b1.m3595Y(this.f7865w) && !this.f7865w.isInEditMode();
    }

    /* renamed from: g0 */
    private void m9545g0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m9546h(float f6, Matrix matrix) {
        matrix.reset();
        if (this.f7865w.getDrawable() == null || this.f7860r == 0) {
            return;
        }
        RectF rectF = this.f7868z;
        RectF rectF2 = this.f7840A;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        int i6 = this.f7860r;
        rectF2.set(0.0f, 0.0f, i6, i6);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i7 = this.f7860r;
        matrix.postScale(f6, f6, i7 / 2.0f, i7 / 2.0f);
    }

    /* renamed from: i */
    private AnimatorSet m9547i(C3015i c3015i, float f6, float f7, float f8) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f7865w, (Property<FloatingActionButton, Float>) View.ALPHA, f6);
        c3015i.m15263h("opacity").m15271a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f7865w, (Property<FloatingActionButton, Float>) View.SCALE_X, f7);
        c3015i.m15263h("scale").m15271a(ofFloat2);
        m9545g0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f7865w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f7);
        c3015i.m15263h("scale").m15271a(ofFloat3);
        m9545g0(ofFloat3);
        arrayList.add(ofFloat3);
        m9546h(f8, this.f7841B);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f7865w, new C3013g(), new c(), new Matrix(this.f7841B));
        c3015i.m15263h("iconScale").m15271a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C3009c.m15247a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: j */
    private AnimatorSet m9548j(float f6, float f7, float f8, int i6, int i7) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d(this.f7865w.getAlpha(), f6, this.f7865w.getScaleX(), f7, this.f7865w.getScaleY(), this.f7859q, f8, new Matrix(this.f7841B)));
        arrayList.add(ofFloat);
        C3009c.m15247a(animatorSet, arrayList);
        animatorSet.setDuration(C3488a.m17280f(this.f7865w.getContext(), i6, this.f7865w.getContext().getResources().getInteger(C2974h.material_motion_duration_long_1)));
        animatorSet.setInterpolator(C3488a.m17281g(this.f7865w.getContext(), i7, C3008b.f13145b));
        return animatorSet;
    }

    /* renamed from: k */
    private ValueAnimator m9549k(m mVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f7829D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(mVar);
        valueAnimator.addUpdateListener(mVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: q */
    private ViewTreeObserver.OnPreDrawListener m9550q() {
        if (this.f7842C == null) {
            this.f7842C = new f();
        }
        return this.f7842C;
    }

    /* renamed from: A */
    void m9551A() {
        C2365h c2365h = this.f7844b;
        if (c2365h != null) {
            C2366i.m12813f(this.f7865w, c2365h);
        }
        if (mo9560J()) {
            this.f7865w.getViewTreeObserver().addOnPreDrawListener(m9550q());
        }
    }

    /* renamed from: B */
    void mo9552B() {
        throw null;
    }

    /* renamed from: C */
    void m9553C() {
        ViewTreeObserver viewTreeObserver = this.f7865w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f7842C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f7842C = null;
        }
    }

    /* renamed from: D */
    void mo9554D(int[] iArr) {
        throw null;
    }

    /* renamed from: E */
    void mo9555E(float f6, float f7, float f8) {
        throw null;
    }

    /* renamed from: F */
    void m9556F(Rect rect) {
        InterfaceC1381b interfaceC1381b;
        Drawable drawable;
        C0622h.m3362g(this.f7847e, "Didn't initialize content background");
        if (mo9575Y()) {
            drawable = new InsetDrawable(this.f7847e, rect.left, rect.top, rect.right, rect.bottom);
            interfaceC1381b = this.f7866x;
        } else {
            interfaceC1381b = this.f7866x;
            drawable = this.f7847e;
        }
        interfaceC1381b.mo7579b(drawable);
    }

    /* renamed from: G */
    void m9557G() {
        float rotation = this.f7865w.getRotation();
        if (this.f7858p != rotation) {
            this.f7858p = rotation;
            mo9578c0();
        }
    }

    /* renamed from: H */
    void m9558H() {
        ArrayList<j> arrayList = this.f7864v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo9522b();
            }
        }
    }

    /* renamed from: I */
    void m9559I() {
        ArrayList<j> arrayList = this.f7864v;
        if (arrayList != null) {
            Iterator<j> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo9521a();
            }
        }
    }

    /* renamed from: J */
    boolean mo9560J() {
        throw null;
    }

    /* renamed from: K */
    void m9561K(ColorStateList colorStateList) {
        C2365h c2365h = this.f7844b;
        if (c2365h != null) {
            c2365h.setTintList(colorStateList);
        }
        C1677c c1677c = this.f7846d;
        if (c1677c != null) {
            c1677c.m9536c(colorStateList);
        }
    }

    /* renamed from: L */
    void m9562L(PorterDuff.Mode mode) {
        C2365h c2365h = this.f7844b;
        if (c2365h != null) {
            c2365h.setTintMode(mode);
        }
    }

    /* renamed from: M */
    final void m9563M(float f6) {
        if (this.f7850h != f6) {
            this.f7850h = f6;
            mo9555E(f6, this.f7851i, this.f7852j);
        }
    }

    /* renamed from: N */
    void m9564N(boolean z5) {
        this.f7848f = z5;
    }

    /* renamed from: O */
    final void m9565O(C3015i c3015i) {
        this.f7857o = c3015i;
    }

    /* renamed from: P */
    final void m9566P(float f6) {
        if (this.f7851i != f6) {
            this.f7851i = f6;
            mo9555E(this.f7850h, f6, this.f7852j);
        }
    }

    /* renamed from: Q */
    final void m9567Q(float f6) {
        this.f7859q = f6;
        Matrix matrix = this.f7841B;
        m9546h(f6, matrix);
        this.f7865w.setImageMatrix(matrix);
    }

    /* renamed from: R */
    final void m9568R(int i6) {
        if (this.f7860r != i6) {
            this.f7860r = i6;
            m9579d0();
        }
    }

    /* renamed from: S */
    void m9569S(int i6) {
        this.f7853k = i6;
    }

    /* renamed from: T */
    final void m9570T(float f6) {
        if (this.f7852j != f6) {
            this.f7852j = f6;
            mo9555E(this.f7850h, this.f7851i, f6);
        }
    }

    /* renamed from: U */
    void mo9571U(ColorStateList colorStateList) {
        Drawable drawable = this.f7845c;
        if (drawable != null) {
            C0537a.m3111o(drawable, C1343b.m7460e(colorStateList));
        }
    }

    /* renamed from: V */
    void m9572V(boolean z5) {
        this.f7849g = z5;
        m9581e0();
    }

    /* renamed from: W */
    final void m9573W(C2370m c2370m) {
        this.f7843a = c2370m;
        C2365h c2365h = this.f7844b;
        if (c2365h != null) {
            c2365h.setShapeAppearanceModel(c2370m);
        }
        Object obj = this.f7845c;
        if (obj instanceof InterfaceC2373p) {
            ((InterfaceC2373p) obj).setShapeAppearanceModel(c2370m);
        }
        C1677c c1677c = this.f7846d;
        if (c1677c != null) {
            c1677c.m9539f(c2370m);
        }
    }

    /* renamed from: X */
    final void m9574X(C3015i c3015i) {
        this.f7856n = c3015i;
    }

    /* renamed from: Y */
    boolean mo9575Y() {
        throw null;
    }

    /* renamed from: a0 */
    final boolean m9576a0() {
        return !this.f7848f || this.f7865w.getSizeDimension() >= this.f7853k;
    }

    /* renamed from: b0 */
    void m9577b0(k kVar, boolean z5) {
        if (m9597y()) {
            return;
        }
        Animator animator = this.f7855m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z6 = this.f7856n == null;
        if (!m9540Z()) {
            this.f7865w.m9649b(0, z5);
            this.f7865w.setAlpha(1.0f);
            this.f7865w.setScaleY(1.0f);
            this.f7865w.setScaleX(1.0f);
            m9567Q(1.0f);
            if (kVar != null) {
                kVar.mo9519a();
                return;
            }
            return;
        }
        if (this.f7865w.getVisibility() != 0) {
            this.f7865w.setAlpha(0.0f);
            this.f7865w.setScaleY(z6 ? 0.4f : 0.0f);
            this.f7865w.setScaleX(z6 ? 0.4f : 0.0f);
            m9567Q(z6 ? 0.4f : 0.0f);
        }
        C3015i c3015i = this.f7856n;
        AnimatorSet m9547i = c3015i != null ? m9547i(c3015i, 1.0f, 1.0f, 1.0f) : m9548j(1.0f, 1.0f, 1.0f, f7830E, f7831F);
        m9547i.addListener(new b(z5, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f7862t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m9547i.addListener(it.next());
            }
        }
        m9547i.start();
    }

    /* renamed from: c0 */
    void mo9578c0() {
        throw null;
    }

    /* renamed from: d0 */
    final void m9579d0() {
        m9567Q(this.f7859q);
    }

    /* renamed from: e */
    public void m9580e(Animator.AnimatorListener animatorListener) {
        if (this.f7863u == null) {
            this.f7863u = new ArrayList<>();
        }
        this.f7863u.add(animatorListener);
    }

    /* renamed from: e0 */
    final void m9581e0() {
        Rect rect = this.f7867y;
        mo9590r(rect);
        m9556F(rect);
        this.f7866x.mo7578a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: f */
    void m9582f(Animator.AnimatorListener animatorListener) {
        if (this.f7862t == null) {
            this.f7862t = new ArrayList<>();
        }
        this.f7862t.add(animatorListener);
    }

    /* renamed from: f0 */
    void m9583f0(float f6) {
        C2365h c2365h = this.f7844b;
        if (c2365h != null) {
            c2365h.m12782a0(f6);
        }
    }

    /* renamed from: g */
    void m9584g(j jVar) {
        if (this.f7864v == null) {
            this.f7864v = new ArrayList<>();
        }
        this.f7864v.add(jVar);
    }

    /* renamed from: l */
    final Drawable m9585l() {
        return this.f7847e;
    }

    /* renamed from: m */
    float mo9586m() {
        throw null;
    }

    /* renamed from: n */
    boolean m9587n() {
        return this.f7848f;
    }

    /* renamed from: o */
    final C3015i m9588o() {
        return this.f7857o;
    }

    /* renamed from: p */
    float m9589p() {
        return this.f7851i;
    }

    /* renamed from: r */
    void mo9590r(Rect rect) {
        int sizeDimension = this.f7848f ? (this.f7853k - this.f7865w.getSizeDimension()) / 2 : 0;
        int max = Math.max(sizeDimension, (int) Math.ceil(this.f7849g ? mo9586m() + this.f7852j : 0.0f));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(r1 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: s */
    float m9591s() {
        return this.f7852j;
    }

    /* renamed from: t */
    final C2370m m9592t() {
        return this.f7843a;
    }

    /* renamed from: u */
    final C3015i m9593u() {
        return this.f7856n;
    }

    /* renamed from: v */
    void m9594v(k kVar, boolean z5) {
        if (m9596x()) {
            return;
        }
        Animator animator = this.f7855m;
        if (animator != null) {
            animator.cancel();
        }
        if (!m9540Z()) {
            this.f7865w.m9649b(z5 ? 8 : 4, z5);
            if (kVar != null) {
                kVar.mo9520b();
                return;
            }
            return;
        }
        C3015i c3015i = this.f7857o;
        AnimatorSet m9547i = c3015i != null ? m9547i(c3015i, 0.0f, 0.0f, 0.0f) : m9548j(0.0f, 0.4f, 0.4f, f7832G, f7833H);
        m9547i.addListener(new a(z5, kVar));
        ArrayList<Animator.AnimatorListener> arrayList = this.f7863u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m9547i.addListener(it.next());
            }
        }
        m9547i.start();
    }

    /* renamed from: w */
    void mo9595w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6) {
        throw null;
    }

    /* renamed from: x */
    boolean m9596x() {
        return this.f7865w.getVisibility() == 0 ? this.f7861s == 1 : this.f7861s != 2;
    }

    /* renamed from: y */
    boolean m9597y() {
        return this.f7865w.getVisibility() != 0 ? this.f7861s == 2 : this.f7861s != 1;
    }

    /* renamed from: z */
    void mo9598z() {
        throw null;
    }
}
