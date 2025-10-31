package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.C0285g;
import androidx.appcompat.widget.C0301k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.C1678d;
import com.google.android.material.internal.C1695d;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import java.util.List;
import p018c3.InterfaceC1381b;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3015i;
import p095n2.InterfaceC3018l;
import p152w2.C3457b;
import p152w2.InterfaceC3456a;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements InterfaceC3456a, InterfaceC2373p, CoordinatorLayout.InterfaceC0456b {

    /* renamed from: v */
    private static final int f7779v = C2978l.Widget_Design_FloatingActionButton;

    /* renamed from: f */
    private ColorStateList f7780f;

    /* renamed from: g */
    private PorterDuff.Mode f7781g;

    /* renamed from: h */
    private ColorStateList f7782h;

    /* renamed from: i */
    private PorterDuff.Mode f7783i;

    /* renamed from: j */
    private ColorStateList f7784j;

    /* renamed from: k */
    private int f7785k;

    /* renamed from: l */
    private int f7786l;

    /* renamed from: m */
    private int f7787m;

    /* renamed from: n */
    private int f7788n;

    /* renamed from: o */
    private int f7789o;

    /* renamed from: p */
    boolean f7790p;

    /* renamed from: q */
    final Rect f7791q;

    /* renamed from: r */
    private final Rect f7792r;

    /* renamed from: s */
    private final C0301k f7793s;

    /* renamed from: t */
    private final C3457b f7794t;

    /* renamed from: u */
    private C1678d f7795u;

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: a */
        private Rect f7796a;

        /* renamed from: b */
        private AbstractC1672b f7797b;

        /* renamed from: c */
        private boolean f7798c;

        public BaseBehavior() {
            this.f7798c = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.FloatingActionButton_Behavior_Layout);
            this.f7798c = obtainStyledAttributes.getBoolean(C2979m.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: F */
        private static boolean m9511F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0459e) {
                return ((CoordinatorLayout.C0459e) layoutParams).m2765f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: G */
        private void m9512G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f7791q;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0459e c0459e = (CoordinatorLayout.C0459e) floatingActionButton.getLayoutParams();
            int i6 = 0;
            int i7 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0459e).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin) {
                i6 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0459e).topMargin) {
                i6 = -rect.top;
            }
            if (i6 != 0) {
                C0664b1.m3608f0(floatingActionButton, i6);
            }
            if (i7 != 0) {
                C0664b1.m3606e0(floatingActionButton, i7);
            }
        }

        /* renamed from: J */
        private boolean m9513J(View view, FloatingActionButton floatingActionButton) {
            return this.f7798c && ((CoordinatorLayout.C0459e) floatingActionButton.getLayoutParams()).m2764e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: K */
        private boolean m9514K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m9513J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f7796a == null) {
                this.f7796a = new Rect();
            }
            Rect rect = this.f7796a;
            C1695d.m9784a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m9506m(this.f7797b, false);
                return true;
            }
            floatingActionButton.m9510s(this.f7797b, false);
            return true;
        }

        /* renamed from: L */
        private boolean m9515L(View view, FloatingActionButton floatingActionButton) {
            if (!m9513J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0459e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m9506m(this.f7797b, false);
                return true;
            }
            floatingActionButton.m9510s(this.f7797b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo2729b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f7791q;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m9514K(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m9511F(view)) {
                return false;
            }
            m9515L(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo2739l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i6) {
            List<View> m2720v = coordinatorLayout.m2720v(floatingActionButton);
            int size = m2720v.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = m2720v.get(i7);
                if (!(view instanceof AppBarLayout)) {
                    if (m9511F(view) && m9515L(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m9514K(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m2708M(floatingActionButton, i6);
            m9512G(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: g */
        public void mo2734g(CoordinatorLayout.C0459e c0459e) {
            if (c0459e.f3020h == 0) {
                c0459e.f3020h = 80;
            }
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: E */
        public /* bridge */ /* synthetic */ boolean mo2729b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo2729b(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo2735h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo2735h(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo2739l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i6) {
            return super.mo2739l(coordinatorLayout, floatingActionButton, i6);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo2734g(CoordinatorLayout.C0459e c0459e) {
            super.mo2734g(c0459e);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    class C1671a implements C1678d.k {

        /* renamed from: a */
        final /* synthetic */ AbstractC1672b f7799a;

        C1671a(AbstractC1672b abstractC1672b) {
            this.f7799a = abstractC1672b;
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.k
        /* renamed from: a */
        public void mo9519a() {
            this.f7799a.mo8713b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.k
        /* renamed from: b */
        public void mo9520b() {
            this.f7799a.mo8712a(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    public static abstract class AbstractC1672b {
        /* renamed from: a */
        public void mo8712a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo8713b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    private class C1673c implements InterfaceC1381b {
        C1673c() {
        }

        @Override // p018c3.InterfaceC1381b
        /* renamed from: a */
        public void mo7578a(int i6, int i7, int i8, int i9) {
            FloatingActionButton.this.f7791q.set(i6, i7, i8, i9);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i6 + floatingActionButton.f7788n, i7 + FloatingActionButton.this.f7788n, i8 + FloatingActionButton.this.f7788n, i9 + FloatingActionButton.this.f7788n);
        }

        @Override // p018c3.InterfaceC1381b
        /* renamed from: b */
        public void mo7579b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p018c3.InterfaceC1381b
        /* renamed from: c */
        public boolean mo7580c() {
            return FloatingActionButton.this.f7790p;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    class C1674d<T extends FloatingActionButton> implements C1678d.j {

        /* renamed from: a */
        private final InterfaceC3018l<T> f7802a;

        C1674d(InterfaceC3018l<T> interfaceC3018l) {
            this.f7802a = interfaceC3018l;
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.j
        /* renamed from: a */
        public void mo9521a() {
            this.f7802a.mo8707a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C1678d.j
        /* renamed from: b */
        public void mo9522b() {
            this.f7802a.mo8708b(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C1674d) && ((C1674d) obj).f7802a.equals(this.f7802a);
        }

        public int hashCode() {
            return this.f7802a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.floatingActionButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FloatingActionButton(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private C1678d getImpl() {
        if (this.f7795u == null) {
            this.f7795u = m9494h();
        }
        return this.f7795u;
    }

    /* renamed from: h */
    private C1678d m9494h() {
        return new C1679e(this, new C1673c());
    }

    /* renamed from: k */
    private int m9495k(int i6) {
        int i7 = this.f7787m;
        if (i7 != 0) {
            return i7;
        }
        Resources resources = getResources();
        if (i6 != -1) {
            return resources.getDimensionPixelSize(i6 != 1 ? C2971e.design_fab_size_normal : C2971e.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m9495k(1) : m9495k(0);
    }

    /* renamed from: p */
    private void m9496p(Rect rect) {
        int i6 = rect.left;
        Rect rect2 = this.f7791q;
        rect.left = i6 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: q */
    private void m9497q() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f7782h;
        if (colorStateList == null) {
            C0537a.m3099c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f7783i;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0285g.m1218e(colorForState, mode));
    }

    /* renamed from: t */
    private C1678d.k m9498t(AbstractC1672b abstractC1672b) {
        if (abstractC1672b == null) {
            return null;
        }
        return new C1671a(abstractC1672b);
    }

    @Override // p152w2.InterfaceC3456a
    /* renamed from: a */
    public boolean mo9499a() {
        return this.f7794t.m17060c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo9554D(getDrawableState());
    }

    /* renamed from: e */
    public void m9500e(Animator.AnimatorListener animatorListener) {
        getImpl().m9580e(animatorListener);
    }

    /* renamed from: f */
    public void m9501f(Animator.AnimatorListener animatorListener) {
        getImpl().m9582f(animatorListener);
    }

    /* renamed from: g */
    public void m9502g(InterfaceC3018l<? extends FloatingActionButton> interfaceC3018l) {
        getImpl().m9584g(new C1674d(interfaceC3018l));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f7780f;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f7781g;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0456b
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo9586m();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m9589p();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m9591s();
    }

    public Drawable getContentBackground() {
        return getImpl().m9585l();
    }

    public int getCustomSize() {
        return this.f7787m;
    }

    public int getExpandedComponentIdHint() {
        return this.f7794t.m17059b();
    }

    public C3015i getHideMotionSpec() {
        return getImpl().m9588o();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f7784j;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f7784j;
    }

    public C2370m getShapeAppearanceModel() {
        return (C2370m) C0622h.m3361f(getImpl().m9592t());
    }

    public C3015i getShowMotionSpec() {
        return getImpl().m9593u();
    }

    public int getSize() {
        return this.f7786l;
    }

    int getSizeDimension() {
        return m9495k(this.f7786l);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f7782h;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f7783i;
    }

    public boolean getUseCompatPadding() {
        return this.f7790p;
    }

    @Deprecated
    /* renamed from: i */
    public boolean m9503i(Rect rect) {
        if (!C0664b1.m3595Y(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m9496p(rect);
        return true;
    }

    /* renamed from: j */
    public void m9504j(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m9496p(rect);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo9598z();
    }

    /* renamed from: l */
    public void m9505l(AbstractC1672b abstractC1672b) {
        m9506m(abstractC1672b, true);
    }

    /* renamed from: m */
    void m9506m(AbstractC1672b abstractC1672b, boolean z5) {
        getImpl().m9594v(m9498t(abstractC1672b), z5);
    }

    /* renamed from: n */
    public boolean m9507n() {
        return getImpl().m9596x();
    }

    /* renamed from: o */
    public boolean m9508o() {
        return getImpl().m9597y();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m9551A();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m9553C();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        int sizeDimension = getSizeDimension();
        this.f7788n = (sizeDimension - this.f7789o) / 2;
        getImpl().m9581e0();
        int min = Math.min(View.resolveSize(sizeDimension, i6), View.resolveSize(sizeDimension, i7));
        Rect rect = this.f7791q;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.m4322f());
        this.f7794t.m17061d((Bundle) C0622h.m3361f(extendableSavedState.f8651g.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(onSaveInstanceState);
        extendableSavedState.f8651g.put("expandableWidgetHelper", this.f7794t.m17062e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && m9503i(this.f7792r) && !this.f7792r.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: r */
    public void m9509r(AbstractC1672b abstractC1672b) {
        m9510s(abstractC1672b, true);
    }

    /* renamed from: s */
    void m9510s(AbstractC1672b abstractC1672b, boolean z5) {
        getImpl().m9577b0(m9498t(abstractC1672b), z5);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f7780f != colorStateList) {
            this.f7780f = colorStateList;
            getImpl().m9561K(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f7781g != mode) {
            this.f7781g = mode;
            getImpl().m9562L(mode);
        }
    }

    public void setCompatElevation(float f6) {
        getImpl().m9563M(f6);
    }

    public void setCompatElevationResource(int i6) {
        setCompatElevation(getResources().getDimension(i6));
    }

    public void setCompatHoveredFocusedTranslationZ(float f6) {
        getImpl().m9566P(f6);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i6) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i6));
    }

    public void setCompatPressedTranslationZ(float f6) {
        getImpl().m9570T(f6);
    }

    public void setCompatPressedTranslationZResource(int i6) {
        setCompatPressedTranslationZ(getResources().getDimension(i6));
    }

    public void setCustomSize(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i6 != this.f7787m) {
            this.f7787m = i6;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        getImpl().m9583f0(f6);
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        if (z5 != getImpl().m9587n()) {
            getImpl().m9564N(z5);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i6) {
        this.f7794t.m17063f(i6);
    }

    public void setHideMotionSpec(C3015i c3015i) {
        getImpl().m9565O(c3015i);
    }

    public void setHideMotionSpecResource(int i6) {
        setHideMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m9579d0();
            if (this.f7782h != null) {
                m9497q();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f7793s.m1300i(i6);
        m9497q();
    }

    public void setMaxImageSize(int i6) {
        this.f7789o = i6;
        getImpl().m9568R(i6);
    }

    public void setRippleColor(int i6) {
        setRippleColor(ColorStateList.valueOf(i6));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f7784j != colorStateList) {
            this.f7784j = colorStateList;
            getImpl().mo9571U(this.f7784j);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        super.setScaleX(f6);
        getImpl().m9558H();
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        super.setScaleY(f6);
        getImpl().m9558H();
    }

    public void setShadowPaddingEnabled(boolean z5) {
        getImpl().m9572V(z5);
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        getImpl().m9573W(c2370m);
    }

    public void setShowMotionSpec(C3015i c3015i) {
        getImpl().m9574X(c3015i);
    }

    public void setShowMotionSpecResource(int i6) {
        setShowMotionSpec(C3015i.m15259d(getContext(), i6));
    }

    public void setSize(int i6) {
        this.f7787m = 0;
        if (i6 != this.f7786l) {
            this.f7786l = i6;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f7782h != colorStateList) {
            this.f7782h = colorStateList;
            m9497q();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f7783i != mode) {
            this.f7783i = mode;
            m9497q();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
        getImpl().m9559I();
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        getImpl().m9559I();
    }

    @Override // android.view.View
    public void setTranslationZ(float f6) {
        super.setTranslationZ(f6);
        getImpl().m9559I();
    }

    public void setUseCompatPadding(boolean z5) {
        if (this.f7790p != z5) {
            this.f7790p = z5;
            getImpl().mo9552B();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
    }
}
