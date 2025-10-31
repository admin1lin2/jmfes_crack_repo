package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.C1812b;
import java.util.List;
import p004a3.C0014d;
import p026d3.C2365h;
import p026d3.C2370m;
import p040f3.C2441a;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2979m;
import p095n2.C3008b;
import p128s2.C3322a;

/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a */
    private final int f8587a;

    /* renamed from: b */
    private final int f8588b;

    /* renamed from: c */
    private final int f8589c;

    /* renamed from: d */
    private final TimeInterpolator f8590d;

    /* renamed from: e */
    private final TimeInterpolator f8591e;

    /* renamed from: f */
    private final TimeInterpolator f8592f;

    /* renamed from: g */
    private final ViewGroup f8593g;

    /* renamed from: h */
    protected final SnackbarBaseLayout f8594h;

    /* renamed from: i */
    private final InterfaceC1811a f8595i;

    /* renamed from: j */
    private boolean f8596j;

    /* renamed from: k */
    private final Runnable f8597k;

    /* renamed from: l */
    private int f8598l;

    /* renamed from: m */
    private int f8599m;

    /* renamed from: n */
    private int f8600n;

    /* renamed from: o */
    private int f8601o;

    /* renamed from: p */
    private int f8602p;

    /* renamed from: q */
    private boolean f8603q;

    /* renamed from: r */
    private List<AbstractC1809m<B>> f8604r;

    /* renamed from: s */
    private Behavior f8605s;

    /* renamed from: t */
    private final AccessibilityManager f8606t;

    /* renamed from: u */
    C1812b.b f8607u;

    /* renamed from: v */
    private static final TimeInterpolator f8582v = C3008b.f13145b;

    /* renamed from: w */
    private static final TimeInterpolator f8583w = C3008b.f13144a;

    /* renamed from: x */
    private static final TimeInterpolator f8584x = C3008b.f13147d;

    /* renamed from: z */
    private static final boolean f8586z = false;

    /* renamed from: A */
    private static final int[] f8580A = {C2969c.snackbarStyle};

    /* renamed from: B */
    private static final String f8581B = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: y */
    static final Handler f8585y = new Handler(Looper.getMainLooper(), new C1804h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l */
        private final C1810n f8608l = new C1810n(this);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q */
        public void m10436Q(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8608l.m10445c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: F */
        public boolean mo8631F(View view) {
            return this.f8608l.m10443a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: k */
        public boolean mo2738k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f8608l.m10444b(coordinatorLayout, view, motionEvent);
            return super.mo2738k(coordinatorLayout, view, motionEvent);
        }
    }

    protected static class SnackbarBaseLayout extends FrameLayout {

        /* renamed from: p */
        private static final View.OnTouchListener f8609p = new ViewOnTouchListenerC1796a();

        /* renamed from: c */
        private BaseTransientBottomBar<?> f8610c;

        /* renamed from: f */
        C2370m f8611f;

        /* renamed from: g */
        private int f8612g;

        /* renamed from: h */
        private final float f8613h;

        /* renamed from: i */
        private final float f8614i;

        /* renamed from: j */
        private final int f8615j;

        /* renamed from: k */
        private final int f8616k;

        /* renamed from: l */
        private ColorStateList f8617l;

        /* renamed from: m */
        private PorterDuff.Mode f8618m;

        /* renamed from: n */
        private Rect f8619n;

        /* renamed from: o */
        private boolean f8620o;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
        class ViewOnTouchListenerC1796a implements View.OnTouchListener {
            ViewOnTouchListenerC1796a() {
            }

            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        protected SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(C2441a.m13271c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C2979m.SnackbarLayout);
            if (obtainStyledAttributes.hasValue(C2979m.SnackbarLayout_elevation)) {
                C0664b1.m3554C0(this, obtainStyledAttributes.getDimensionPixelSize(r2, 0));
            }
            this.f8612g = obtainStyledAttributes.getInt(C2979m.SnackbarLayout_animationMode, 0);
            if (obtainStyledAttributes.hasValue(C2979m.SnackbarLayout_shapeAppearance) || obtainStyledAttributes.hasValue(C2979m.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f8611f = C2370m.m12819e(context2, attributeSet, 0, 0).m12863m();
            }
            this.f8613h = obtainStyledAttributes.getFloat(C2979m.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(C0014d.m102a(context2, obtainStyledAttributes, C2979m.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(C1698e0.m9807o(obtainStyledAttributes.getInt(C2979m.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f8614i = obtainStyledAttributes.getFloat(C2979m.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f8615j = obtainStyledAttributes.getDimensionPixelSize(C2979m.SnackbarLayout_android_maxWidth, -1);
            this.f8616k = obtainStyledAttributes.getDimensionPixelSize(C2979m.SnackbarLayout_maxActionInlineWidth, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f8609p);
            setFocusable(true);
            if (getBackground() == null) {
                C0664b1.m3646y0(this, m10438c());
            }
        }

        /* renamed from: c */
        private Drawable m10438c() {
            int m16676k = C3322a.m16676k(this, C2969c.colorSurface, C2969c.colorOnSurface, getBackgroundOverlayColorAlpha());
            C2370m c2370m = this.f8611f;
            Drawable m10417o = c2370m != null ? BaseTransientBottomBar.m10417o(m16676k, c2370m) : BaseTransientBottomBar.m10416n(m16676k, getResources());
            ColorStateList colorStateList = this.f8617l;
            Drawable m3114r = C0537a.m3114r(m10417o);
            if (colorStateList != null) {
                C0537a.m3111o(m3114r, this.f8617l);
            }
            return m3114r;
        }

        /* renamed from: d */
        private void m10439d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f8619n = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8610c = baseTransientBottomBar;
        }

        /* renamed from: b */
        void m10440b(ViewGroup viewGroup) {
            this.f8620o = true;
            viewGroup.addView(this);
            this.f8620o = false;
        }

        float getActionTextColorAlpha() {
            return this.f8614i;
        }

        int getAnimationMode() {
            return this.f8612g;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f8613h;
        }

        int getMaxInlineActionWidth() {
            return this.f8616k;
        }

        int getMaxWidth() {
            return this.f8615j;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8610c;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m10433y();
            }
            C0664b1.m3632r0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8610c;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m10434z();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
            super.onLayout(z5, i6, i7, i8, i9);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8610c;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m10422A();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i6, int i7) {
            super.onMeasure(i6, i7);
            if (this.f8615j > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = this.f8615j;
                if (measuredWidth > i8) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
                }
            }
        }

        void setAnimationMode(int i6) {
            this.f8612g = i6;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f8617l != null) {
                drawable = C0537a.m3114r(drawable.mutate());
                C0537a.m3111o(drawable, this.f8617l);
                C0537a.m3112p(drawable, this.f8618m);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f8617l = colorStateList;
            if (getBackground() != null) {
                Drawable m3114r = C0537a.m3114r(getBackground().mutate());
                C0537a.m3111o(m3114r, colorStateList);
                C0537a.m3112p(m3114r, this.f8618m);
                if (m3114r != getBackground()) {
                    super.setBackgroundDrawable(m3114r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f8618m = mode;
            if (getBackground() != null) {
                Drawable m3114r = C0537a.m3114r(getBackground().mutate());
                C0537a.m3112p(m3114r, mode);
                if (m3114r != getBackground()) {
                    super.setBackgroundDrawable(m3114r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f8620o || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m10439d((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f8610c;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m10403N();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f8609p);
            super.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    class C1797a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f8621a;

        C1797a(int i6) {
            this.f8621a = i6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m10423B(this.f8621a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    class C1798b implements ValueAnimator.AnimatorUpdateListener {
        C1798b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f8594h.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    class C1799c implements ValueAnimator.AnimatorUpdateListener {
        C1799c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f8594h.setScaleX(floatValue);
            BaseTransientBottomBar.this.f8594h.setScaleY(floatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    class C1800d extends AnimatorListenerAdapter {
        C1800d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m10424C();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f8595i.mo10448a(BaseTransientBottomBar.this.f8589c - BaseTransientBottomBar.this.f8587a, BaseTransientBottomBar.this.f8587a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    class C1801e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f8626a;

        /* renamed from: b */
        final /* synthetic */ int f8627b;

        C1801e(int i6) {
            this.f8627b = i6;
            this.f8626a = i6;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f8586z) {
                C0664b1.m3608f0(BaseTransientBottomBar.this.f8594h, intValue - this.f8626a);
            } else {
                BaseTransientBottomBar.this.f8594h.setTranslationY(intValue);
            }
            this.f8626a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    class C1802f extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f8629a;

        C1802f(int i6) {
            this.f8629a = i6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m10423B(this.f8629a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f8595i.mo10449b(0, BaseTransientBottomBar.this.f8588b);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    class C1803g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private int f8631a = 0;

        C1803g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f8586z) {
                C0664b1.m3608f0(BaseTransientBottomBar.this.f8594h, intValue - this.f8631a);
            } else {
                BaseTransientBottomBar.this.f8594h.setTranslationY(intValue);
            }
            this.f8631a = intValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    class C1804h implements Handler.Callback {
        C1804h() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 0) {
                ((BaseTransientBottomBar) message.obj).m10426H();
                return true;
            }
            if (i6 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m10431v(message.arg1);
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    class RunnableC1805i implements Runnable {
        RunnableC1805i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.m10423B(3);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    class C1806j implements SwipeDismissBehavior.InterfaceC1547c {
        C1806j() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC1547c
        /* renamed from: a */
        public void mo8637a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m10428p(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC1547c
        /* renamed from: b */
        public void mo8638b(int i6) {
            if (i6 == 0) {
                C1812b.m10451c().m10462k(BaseTransientBottomBar.this.f8607u);
            } else if (i6 == 1 || i6 == 2) {
                C1812b.m10451c().m10461j(BaseTransientBottomBar.this.f8607u);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    class RunnableC1807k implements Runnable {
        RunnableC1807k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f8594h;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.f8594h.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f8594h.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m10399J();
            } else {
                BaseTransientBottomBar.this.m10401L();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    class C1808l extends AnimatorListenerAdapter {
        C1808l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m10424C();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    public static abstract class AbstractC1809m<B> {
        /* renamed from: a */
        public void m10441a(B b6, int i6) {
        }

        /* renamed from: b */
        public void m10442b(B b6) {
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    public static class C1810n {

        /* renamed from: a */
        private C1812b.b f8637a;

        public C1810n(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.m8634M(0.1f);
            swipeDismissBehavior.m8632K(0.6f);
            swipeDismissBehavior.m8635N(0);
        }

        /* renamed from: a */
        public boolean m10443a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* renamed from: b */
        public void m10444b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m2705F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C1812b.m10451c().m10461j(this.f8637a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C1812b.m10451c().m10462k(this.f8637a);
            }
        }

        /* renamed from: c */
        public void m10445c(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f8637a = baseTransientBottomBar.f8607u;
        }
    }

    /* renamed from: D */
    private void m10395D() {
        int m10415m = m10415m();
        if (m10415m == this.f8602p) {
            return;
        }
        this.f8602p = m10415m;
        m10403N();
    }

    /* renamed from: E */
    private void m10396E(CoordinatorLayout.C0459e c0459e) {
        SwipeDismissBehavior<? extends View> swipeDismissBehavior = this.f8605s;
        if (swipeDismissBehavior == null) {
            swipeDismissBehavior = m10430s();
        }
        if (swipeDismissBehavior instanceof Behavior) {
            ((Behavior) swipeDismissBehavior).m10436Q(this);
        }
        swipeDismissBehavior.m8633L(new C1806j());
        c0459e.m2773o(swipeDismissBehavior);
        if (m10429r() == null) {
            c0459e.f3019g = 80;
        }
    }

    /* renamed from: G */
    private boolean m10397G() {
        return this.f8601o > 0 && !this.f8596j && m10421x();
    }

    /* renamed from: I */
    private void m10398I() {
        if (m10425F()) {
            m10427k();
            return;
        }
        if (this.f8594h.getParent() != null) {
            this.f8594h.setVisibility(0);
        }
        m10424C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m10399J() {
        ValueAnimator m10418q = m10418q(0.0f, 1.0f);
        ValueAnimator m10419t = m10419t(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(m10418q, m10419t);
        animatorSet.setDuration(this.f8587a);
        animatorSet.addListener(new C1808l());
        animatorSet.start();
    }

    /* renamed from: K */
    private void m10400K(int i6) {
        ValueAnimator m10418q = m10418q(1.0f, 0.0f);
        m10418q.setDuration(this.f8588b);
        m10418q.addListener(new C1797a(i6));
        m10418q.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m10401L() {
        int m10420u = m10420u();
        if (f8586z) {
            C0664b1.m3608f0(this.f8594h, m10420u);
        } else {
            this.f8594h.setTranslationY(m10420u);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(m10420u, 0);
        valueAnimator.setInterpolator(this.f8591e);
        valueAnimator.setDuration(this.f8589c);
        valueAnimator.addListener(new C1800d());
        valueAnimator.addUpdateListener(new C1801e(m10420u));
        valueAnimator.start();
    }

    /* renamed from: M */
    private void m10402M(int i6) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m10420u());
        valueAnimator.setInterpolator(this.f8591e);
        valueAnimator.setDuration(this.f8589c);
        valueAnimator.addListener(new C1802f(i6));
        valueAnimator.addUpdateListener(new C1803g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m10403N() {
        ViewGroup.LayoutParams layoutParams = this.f8594h.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f8594h.f8619n == null) {
            Log.w(f8581B, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f8594h.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = this.f8594h.f8619n.bottom + (m10429r() != null ? this.f8602p : this.f8598l);
        marginLayoutParams.leftMargin = this.f8594h.f8619n.left + this.f8599m;
        marginLayoutParams.rightMargin = this.f8594h.f8619n.right + this.f8600n;
        marginLayoutParams.topMargin = this.f8594h.f8619n.top;
        this.f8594h.requestLayout();
        if (Build.VERSION.SDK_INT < 29 || !m10397G()) {
            return;
        }
        this.f8594h.removeCallbacks(this.f8597k);
        this.f8594h.post(this.f8597k);
    }

    /* renamed from: l */
    private void m10414l(int i6) {
        if (this.f8594h.getAnimationMode() == 1) {
            m10400K(i6);
        } else {
            m10402M(i6);
        }
    }

    /* renamed from: m */
    private int m10415m() {
        if (m10429r() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m10429r().getLocationOnScreen(iArr);
        int i6 = iArr[1];
        int[] iArr2 = new int[2];
        this.f8593g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f8593g.getHeight()) - i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static GradientDrawable m10416n(int i6, Resources resources) {
        float dimension = resources.getDimension(C2971e.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i6);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static C2365h m10417o(int i6, C2370m c2370m) {
        C2365h c2365h = new C2365h(c2370m);
        c2365h.m12783b0(ColorStateList.valueOf(i6));
        return c2365h;
    }

    /* renamed from: q */
    private ValueAnimator m10418q(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f8590d);
        ofFloat.addUpdateListener(new C1798b());
        return ofFloat;
    }

    /* renamed from: t */
    private ValueAnimator m10419t(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f8592f);
        ofFloat.addUpdateListener(new C1799c());
        return ofFloat;
    }

    /* renamed from: u */
    private int m10420u() {
        int height = this.f8594h.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f8594h.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: x */
    private boolean m10421x() {
        ViewGroup.LayoutParams layoutParams = this.f8594h.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C0459e) && (((CoordinatorLayout.C0459e) layoutParams).m2765f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: A */
    void m10422A() {
        if (this.f8603q) {
            m10398I();
            this.f8603q = false;
        }
    }

    /* renamed from: B */
    void m10423B(int i6) {
        C1812b.m10451c().m10459h(this.f8607u);
        List<AbstractC1809m<B>> list = this.f8604r;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8604r.get(size).m10441a(this, i6);
            }
        }
        ViewParent parent = this.f8594h.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f8594h);
        }
    }

    /* renamed from: C */
    void m10424C() {
        C1812b.m10451c().m10460i(this.f8607u);
        List<AbstractC1809m<B>> list = this.f8604r;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f8604r.get(size).m10442b(this);
            }
        }
    }

    /* renamed from: F */
    boolean m10425F() {
        AccessibilityManager accessibilityManager = this.f8606t;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: H */
    final void m10426H() {
        if (this.f8594h.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f8594h.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0459e) {
                m10396E((CoordinatorLayout.C0459e) layoutParams);
            }
            this.f8594h.m10440b(this.f8593g);
            m10395D();
            this.f8594h.setVisibility(4);
        }
        if (C0664b1.m3595Y(this.f8594h)) {
            m10398I();
        } else {
            this.f8603q = true;
        }
    }

    /* renamed from: k */
    void m10427k() {
        this.f8594h.post(new RunnableC1807k());
    }

    /* renamed from: p */
    protected void m10428p(int i6) {
        C1812b.m10451c().m10456b(this.f8607u, i6);
    }

    /* renamed from: r */
    public View m10429r() {
        return null;
    }

    /* renamed from: s */
    protected SwipeDismissBehavior<? extends View> m10430s() {
        return new Behavior();
    }

    /* renamed from: v */
    final void m10431v(int i6) {
        if (m10425F() && this.f8594h.getVisibility() == 0) {
            m10414l(i6);
        } else {
            m10423B(i6);
        }
    }

    /* renamed from: w */
    public boolean m10432w() {
        return C1812b.m10451c().m10458e(this.f8607u);
    }

    /* renamed from: y */
    void m10433y() {
        WindowInsets rootWindowInsets;
        Insets mandatorySystemGestureInsets;
        int i6;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f8594h.getRootWindowInsets()) == null) {
            return;
        }
        mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
        i6 = mandatorySystemGestureInsets.bottom;
        this.f8601o = i6;
        m10403N();
    }

    /* renamed from: z */
    void m10434z() {
        if (m10432w()) {
            f8585y.post(new RunnableC1805i());
        }
    }
}
