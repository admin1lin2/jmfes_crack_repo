package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import p022d.C2348a;
import p026d3.C2366i;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC2373p {

    /* renamed from: r */
    private static final int[] f7356r = {R.attr.state_checkable};

    /* renamed from: s */
    private static final int[] f7357s = {R.attr.state_checked};

    /* renamed from: t */
    private static final int[] f7358t = {C2969c.state_dragged};

    /* renamed from: u */
    private static final int f7359u = C2978l.Widget_MaterialComponents_CardView;

    /* renamed from: n */
    private final C1588c f7360n;

    /* renamed from: o */
    private boolean f7361o;

    /* renamed from: p */
    private boolean f7362p;

    /* renamed from: q */
    private boolean f7363q;

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    public interface InterfaceC1585a {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialCardViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r6 = com.google.android.material.card.MaterialCardView.f7359u
            android.content.Context r8 = p040f3.C2441a.m13271c(r8, r9, r10, r6)
            r7.<init>(r8, r9, r10)
            r8 = 0
            r7.f7362p = r8
            r7.f7363q = r8
            r0 = 1
            r7.f7361o = r0
            android.content.Context r0 = r7.getContext()
            int[] r2 = p088m2.C2979m.MaterialCardView
            int[] r5 = new int[r8]
            r1 = r9
            r3 = r10
            r4 = r6
            android.content.res.TypedArray r8 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            com.google.android.material.card.c r0 = new com.google.android.material.card.c
            r0.<init>(r7, r9, r10, r6)
            r7.f7360n = r0
            android.content.res.ColorStateList r9 = super.getCardBackgroundColor()
            r0.m8947M(r9)
            int r9 = super.getContentPaddingLeft()
            int r10 = super.getContentPaddingTop()
            int r1 = super.getContentPaddingRight()
            int r2 = super.getContentPaddingBottom()
            r0.m8964c0(r9, r10, r1, r2)
            r0.m8944J(r8)
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: g */
    private void m8915g() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f7360n.m8969k();
        }
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f7360n.m8970l().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f7360n.m8972m();
    }

    public ColorStateList getCardForegroundColor() {
        return this.f7360n.m8973n();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f7360n.m8974o();
    }

    public int getCheckedIconGravity() {
        return this.f7360n.m8975p();
    }

    public int getCheckedIconMargin() {
        return this.f7360n.m8976q();
    }

    public int getCheckedIconSize() {
        return this.f7360n.m8977r();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f7360n.m8978s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f7360n.m8941C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f7360n.m8941C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f7360n.m8941C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f7360n.m8941C().top;
    }

    public float getProgress() {
        return this.f7360n.m8980w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f7360n.m8979u();
    }

    public ColorStateList getRippleColor() {
        return this.f7360n.m8981x();
    }

    public C2370m getShapeAppearanceModel() {
        return this.f7360n.m8982y();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.f7360n.m8983z();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f7360n.m8939A();
    }

    public int getStrokeWidth() {
        return this.f7360n.m8940B();
    }

    /* renamed from: h */
    public boolean m8916h() {
        C1588c c1588c = this.f7360n;
        return c1588c != null && c1588c.m8943F();
    }

    /* renamed from: i */
    public boolean m8917i() {
        return this.f7363q;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f7362p;
    }

    /* renamed from: j */
    void m8918j(int i6, int i7, int i8, int i9) {
        super.setContentPadding(i6, i7, i8, i9);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12813f(this, this.f7360n.m8970l());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 3);
        if (m8916h()) {
            View.mergeDrawableStates(onCreateDrawableState, f7356r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7357s);
        }
        if (m8917i()) {
            View.mergeDrawableStates(onCreateDrawableState, f7358t);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m8916h());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        this.f7360n.m8945K(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f7361o) {
            if (!this.f7360n.m8942E()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f7360n.m8946L(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i6) {
        this.f7360n.m8947M(ColorStateList.valueOf(i6));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f7360n.m8947M(colorStateList);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f6) {
        super.setCardElevation(f6);
        this.f7360n.m8967h0();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.f7360n.m8948N(colorStateList);
    }

    public void setCheckable(boolean z5) {
        this.f7360n.m8949O(z5);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (this.f7362p != z5) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f7360n.m8952R(drawable);
    }

    public void setCheckedIconGravity(int i6) {
        if (this.f7360n.m8975p() != i6) {
            this.f7360n.m8953S(i6);
        }
    }

    public void setCheckedIconMargin(int i6) {
        this.f7360n.m8954T(i6);
    }

    public void setCheckedIconMarginResource(int i6) {
        if (i6 != -1) {
            this.f7360n.m8954T(getResources().getDimensionPixelSize(i6));
        }
    }

    public void setCheckedIconResource(int i6) {
        this.f7360n.m8952R(C2348a.m12578b(getContext(), i6));
    }

    public void setCheckedIconSize(int i6) {
        this.f7360n.m8955U(i6);
    }

    public void setCheckedIconSizeResource(int i6) {
        if (i6 != 0) {
            this.f7360n.m8955U(getResources().getDimensionPixelSize(i6));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.f7360n.m8956V(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z5) {
        super.setClickable(z5);
        C1588c c1588c = this.f7360n;
        if (c1588c != null) {
            c1588c.m8965f0();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i6, int i7, int i8, int i9) {
        this.f7360n.m8964c0(i6, i7, i8, i9);
    }

    public void setDragged(boolean z5) {
        if (this.f7363q != z5) {
            this.f7363q = z5;
            refreshDrawableState();
            m8915g();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f6) {
        super.setMaxCardElevation(f6);
        this.f7360n.m8968j0();
    }

    public void setOnCheckedChangeListener(InterfaceC1585a interfaceC1585a) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z5) {
        super.setPreventCornerOverlap(z5);
        this.f7360n.m8968j0();
        this.f7360n.m8966g0();
    }

    public void setProgress(float f6) {
        this.f7360n.m8958X(f6);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f6) {
        super.setRadius(f6);
        this.f7360n.m8957W(f6);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.f7360n.m8959Y(colorStateList);
    }

    public void setRippleColorResource(int i6) {
        this.f7360n.m8959Y(C2348a.m12577a(getContext(), i6));
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        setClipToOutline(c2370m.m12835u(getBoundsAsRectF()));
        this.f7360n.m8960Z(c2370m);
    }

    public void setStrokeColor(int i6) {
        setStrokeColor(ColorStateList.valueOf(i6));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f7360n.m8961a0(colorStateList);
        invalidate();
    }

    public void setStrokeWidth(int i6) {
        this.f7360n.m8963b0(i6);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z5) {
        super.setUseCompatPadding(z5);
        this.f7360n.m8968j0();
        this.f7360n.m8966g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m8916h() && isEnabled()) {
            this.f7362p = !this.f7362p;
            refreshDrawableState();
            m8915g();
            this.f7360n.m8951Q(this.f7362p, true);
        }
    }
}
