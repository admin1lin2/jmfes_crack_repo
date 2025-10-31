package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import com.google.android.material.chip.C1602a;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.InterfaceC1703j;
import java.util.List;
import p004a3.AbstractC0017g;
import p004a3.C0015e;
import p011b3.C1343b;
import p026d3.C2366i;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3015i;
import p161y.AbstractC3480a;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements C1602a.a, InterfaceC2373p, InterfaceC1703j<Chip> {

    /* renamed from: B */
    private static final int f7420B = C2978l.Widget_MaterialComponents_Chip_Action;

    /* renamed from: C */
    private static final Rect f7421C = new Rect();

    /* renamed from: D */
    private static final int[] f7422D = {R.attr.state_selected};

    /* renamed from: E */
    private static final int[] f7423E = {R.attr.state_checkable};

    /* renamed from: A */
    private final AbstractC0017g f7424A;

    /* renamed from: i */
    private C1602a f7425i;

    /* renamed from: j */
    private InsetDrawable f7426j;

    /* renamed from: k */
    private RippleDrawable f7427k;

    /* renamed from: l */
    private View.OnClickListener f7428l;

    /* renamed from: m */
    private CompoundButton.OnCheckedChangeListener f7429m;

    /* renamed from: n */
    private InterfaceC1703j.a<Chip> f7430n;

    /* renamed from: o */
    private boolean f7431o;

    /* renamed from: p */
    private boolean f7432p;

    /* renamed from: q */
    private boolean f7433q;

    /* renamed from: r */
    private boolean f7434r;

    /* renamed from: s */
    private boolean f7435s;

    /* renamed from: t */
    private int f7436t;

    /* renamed from: u */
    private int f7437u;

    /* renamed from: v */
    private CharSequence f7438v;

    /* renamed from: w */
    private final C1596c f7439w;

    /* renamed from: x */
    private boolean f7440x;

    /* renamed from: y */
    private final Rect f7441y;

    /* renamed from: z */
    private final RectF f7442z;

    /* renamed from: com.google.android.material.chip.Chip$a */
    class C1594a extends AbstractC0017g {
        C1594a() {
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: a */
        public void mo91a(int i6) {
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: b */
        public void mo92b(Typeface typeface, boolean z5) {
            Chip chip = Chip.this;
            chip.setText(chip.f7425i.m9120S2() ? Chip.this.f7425i.m9158n1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$b */
    class C1595b extends ViewOutlineProvider {
        C1595b() {
        }

        @Override // android.view.ViewOutlineProvider
        @TargetApi(21)
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f7425i != null) {
                Chip.this.f7425i.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.chip.Chip$c */
    private class C1596c extends AbstractC3480a {
        C1596c(Chip chip) {
            super(chip);
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: B */
        protected int mo9028B(float f6, float f7) {
            return (Chip.this.m9013n() && Chip.this.getCloseIconTouchBounds().contains(f6, f7)) ? 1 : 0;
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: C */
        protected void mo9029C(List<Integer> list) {
            list.add(0);
            if (Chip.this.m9013n() && Chip.this.m9025s() && Chip.this.f7428l != null) {
                list.add(1);
            }
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: L */
        protected boolean mo9030L(int i6, int i7, Bundle bundle) {
            if (i7 != 16) {
                return false;
            }
            if (i6 == 0) {
                return Chip.this.performClick();
            }
            if (i6 == 1) {
                return Chip.this.m9026u();
            }
            return false;
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: O */
        protected void mo9031O(C0634c0 c0634c0) {
            c0634c0.m3451a0(Chip.this.m9024r());
            c0634c0.m3457d0(Chip.this.isClickable());
            c0634c0.m3455c0(Chip.this.getAccessibilityClassName());
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                c0634c0.m3430E0(text);
            } else {
                c0634c0.m3461g0(text);
            }
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: P */
        protected void mo9032P(int i6, C0634c0 c0634c0) {
            if (i6 != 1) {
                c0634c0.m3461g0("");
                c0634c0.m3447X(Chip.f7421C);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                int i7 = C2977k.mtrl_chip_close_icon_content_description;
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                closeIconContentDescription = context.getString(i7, objArr).trim();
            }
            c0634c0.m3461g0(closeIconContentDescription);
            c0634c0.m3447X(Chip.this.getCloseIconTouchBoundsInt());
            c0634c0.m3452b(C0634c0.a.f3371i);
            c0634c0.m3462h0(Chip.this.isEnabled());
        }

        @Override // p161y.AbstractC3480a
        /* renamed from: Q */
        protected void mo9033Q(int i6, boolean z5) {
            if (i6 == 1) {
                Chip.this.f7434r = z5;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.chipStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Chip(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.chip.Chip.f7420B
            android.content.Context r8 = p040f3.C2441a.m13271c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            r7.f7441y = r8
            android.graphics.RectF r8 = new android.graphics.RectF
            r8.<init>()
            r7.f7442z = r8
            com.google.android.material.chip.Chip$a r8 = new com.google.android.material.chip.Chip$a
            r8.<init>()
            r7.f7424A = r8
            android.content.Context r8 = r7.getContext()
            r7.m9001D(r9)
            com.google.android.material.chip.a r6 = com.google.android.material.chip.C1602a.m9045B0(r8, r9, r10, r4)
            r7.m9014o(r8, r9, r10)
            r7.setChipDrawable(r6)
            float r0 = androidx.core.view.C0664b1.m3645y(r7)
            r6.m12782a0(r0)
            int[] r2 = p088m2.C2979m.Chip
            r0 = 0
            int[] r5 = new int[r0]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r10 = android.os.Build.VERSION.SDK_INT
            r0 = 23
            if (r10 >= r0) goto L51
            int r10 = p088m2.C2979m.Chip_android_textColor
            android.content.res.ColorStateList r8 = p004a3.C0014d.m102a(r8, r9, r10)
            r7.setTextColor(r8)
        L51:
            int r8 = p088m2.C2979m.Chip_shapeAppearance
            boolean r8 = r9.hasValue(r8)
            r9.recycle()
            com.google.android.material.chip.Chip$c r9 = new com.google.android.material.chip.Chip$c
            r9.<init>(r7)
            r7.f7439w = r9
            r7.m9020y()
            if (r8 != 0) goto L69
            r7.m9015p()
        L69:
            boolean r8 = r7.f7431o
            r7.setChecked(r8)
            java.lang.CharSequence r8 = r6.m9158n1()
            r7.setText(r8)
            android.text.TextUtils$TruncateAt r8 = r6.m9147h1()
            r7.setEllipsize(r8)
            r7.m9000C()
            com.google.android.material.chip.a r8 = r7.f7425i
            boolean r8 = r8.m9120S2()
            if (r8 != 0) goto L8e
            r8 = 1
            r7.setLines(r8)
            r7.setHorizontallyScrolling(r8)
        L8e:
            r8 = 8388627(0x800013, float:1.175497E-38)
            r7.setGravity(r8)
            r7.m8999B()
            boolean r8 = r7.m9027w()
            if (r8 == 0) goto La2
            int r8 = r7.f7437u
            r7.setMinHeight(r8)
        La2:
            int r8 = androidx.core.view.C0664b1.m3557E(r7)
            r7.f7436t = r8
            r2.a r8 = new r2.a
            r8.<init>()
            super.setOnCheckedChangeListener(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: A */
    private void m8998A() {
        this.f7427k = new RippleDrawable(C1343b.m7460e(this.f7425i.m9154l1()), getBackgroundDrawable(), null);
        this.f7425i.m9117R2(false);
        C0664b1.m3646y0(this, this.f7427k);
        m8999B();
    }

    /* renamed from: B */
    private void m8999B() {
        C1602a c1602a;
        if (TextUtils.isEmpty(getText()) || (c1602a = this.f7425i) == null) {
            return;
        }
        int m9109P0 = (int) (c1602a.m9109P0() + this.f7425i.m9162p1() + this.f7425i.m9175w0());
        int m9123U0 = (int) (this.f7425i.m9123U0() + this.f7425i.m9164q1() + this.f7425i.m9167s0());
        if (this.f7426j != null) {
            Rect rect = new Rect();
            this.f7426j.getPadding(rect);
            m9123U0 += rect.left;
            m9109P0 += rect.right;
        }
        C0664b1.m3570K0(this, m9123U0, getPaddingTop(), m9109P0, getPaddingBottom());
    }

    /* renamed from: C */
    private void m9000C() {
        TextPaint paint = getPaint();
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            paint.drawableState = c1602a.getState();
        }
        C0015e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m125n(getContext(), paint, this.f7424A);
        }
    }

    /* renamed from: D */
    private void m9001D(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f7442z.setEmpty();
        if (m9013n() && this.f7428l != null) {
            this.f7425i.m9143e1(this.f7442z);
        }
        return this.f7442z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f7441y.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f7441y;
    }

    private C0015e getTextAppearance() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9160o1();
        }
        return null;
    }

    /* renamed from: j */
    private void m9010j(C1602a c1602a) {
        c1602a.m9174v2(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* renamed from: k */
    private int[] m9011k() {
        ?? isEnabled = isEnabled();
        int i6 = isEnabled;
        if (this.f7434r) {
            i6 = isEnabled + 1;
        }
        int i7 = i6;
        if (this.f7433q) {
            i7 = i6 + 1;
        }
        int i8 = i7;
        if (this.f7432p) {
            i8 = i7 + 1;
        }
        int i9 = i8;
        if (isChecked()) {
            i9 = i8 + 1;
        }
        int[] iArr = new int[i9];
        int i10 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i10 = 1;
        }
        if (this.f7434r) {
            iArr[i10] = 16842908;
            i10++;
        }
        if (this.f7433q) {
            iArr[i10] = 16843623;
            i10++;
        }
        if (this.f7432p) {
            iArr[i10] = 16842919;
            i10++;
        }
        if (isChecked()) {
            iArr[i10] = 16842913;
        }
        return iArr;
    }

    /* renamed from: m */
    private void m9012m() {
        if (getBackgroundDrawable() == this.f7426j && this.f7425i.getCallback() == null) {
            this.f7425i.setCallback(this.f7426j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m9013n() {
        C1602a c1602a = this.f7425i;
        return (c1602a == null || c1602a.m9129X0() == null) ? false : true;
    }

    /* renamed from: o */
    private void m9014o(Context context, AttributeSet attributeSet, int i6) {
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.Chip, i6, f7420B, new int[0]);
        this.f7435s = m9678i.getBoolean(C2979m.Chip_ensureMinTouchTargetSize, false);
        this.f7437u = (int) Math.ceil(m9678i.getDimension(C2979m.Chip_chipMinTouchTargetSize, (float) Math.ceil(C1698e0.m9797e(getContext(), 48))));
        m9678i.recycle();
    }

    /* renamed from: p */
    private void m9015p() {
        setOutlineProvider(new C1595b());
    }

    /* renamed from: q */
    private void m9016q(int i6, int i7, int i8, int i9) {
        this.f7426j = new InsetDrawable((Drawable) this.f7425i, i6, i7, i8, i9);
    }

    private void setCloseIconHovered(boolean z5) {
        if (this.f7433q != z5) {
            this.f7433q = z5;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z5) {
        if (this.f7432p != z5) {
            this.f7432p = z5;
            refreshDrawableState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public /* synthetic */ void m9017t(CompoundButton compoundButton, boolean z5) {
        InterfaceC1703j.a<Chip> aVar = this.f7430n;
        if (aVar != null) {
            aVar.mo9668a(this, z5);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f7429m;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z5);
        }
    }

    /* renamed from: v */
    private void m9018v() {
        if (this.f7426j != null) {
            this.f7426j = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m9021z();
        }
    }

    /* renamed from: x */
    private void m9019x(C1602a c1602a) {
        if (c1602a != null) {
            c1602a.m9174v2(null);
        }
    }

    /* renamed from: y */
    private void m9020y() {
        boolean z5;
        if (m9013n() && m9025s() && this.f7428l != null) {
            C0664b1.m3638u0(this, this.f7439w);
            z5 = true;
        } else {
            C0664b1.m3638u0(this, null);
            z5 = false;
        }
        this.f7440x = z5;
    }

    /* renamed from: z */
    private void m9021z() {
        if (C1343b.f6035a) {
            m8998A();
            return;
        }
        this.f7425i.m9117R2(true);
        C0664b1.m3646y0(this, getBackgroundDrawable());
        m8999B();
        m9012m();
    }

    @Override // com.google.android.material.chip.C1602a.a
    /* renamed from: a */
    public void mo9022a() {
        m9023l(this.f7437u);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f7440x ? super.dispatchHoverEvent(motionEvent) : this.f7439w.m17204v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f7440x) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f7439w.m17205w(keyEvent) || this.f7439w.m17193A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1602a c1602a = this.f7425i;
        if ((c1602a == null || !c1602a.m9173v1()) ? false : this.f7425i.m9166r2(m9011k())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f7438v)) {
            return this.f7438v;
        }
        if (!m9024r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).m9039i()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f7426j;
        return insetDrawable == null ? this.f7425i : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9097L0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9100M0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9103N0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return Math.max(0.0f, c1602a.m9106O0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f7425i;
    }

    public float getChipEndPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9109P0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9112Q0();
        }
        return null;
    }

    public float getChipIconSize() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9115R0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9118S0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9121T0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9123U0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9125V0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9127W0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9129X0();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9131Y0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9133Z0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9135a1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9137b1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9141d1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9147h1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f7440x && (this.f7439w.m17193A() == 1 || this.f7439w.m17206x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public C3015i getHideMotionSpec() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9148i1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9150j1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9152k1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9154l1();
        }
        return null;
    }

    public C2370m getShapeAppearanceModel() {
        return this.f7425i.m12768E();
    }

    public C3015i getShowMotionSpec() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9156m1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9162p1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            return c1602a.m9164q1();
        }
        return 0.0f;
    }

    /* renamed from: l */
    public boolean m9023l(int i6) {
        this.f7437u = i6;
        if (!m9027w()) {
            if (this.f7426j != null) {
                m9018v();
            } else {
                m9021z();
            }
            return false;
        }
        int max = Math.max(0, i6 - this.f7425i.getIntrinsicHeight());
        int max2 = Math.max(0, i6 - this.f7425i.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            if (this.f7426j != null) {
                m9018v();
            } else {
                m9021z();
            }
            return false;
        }
        int i7 = max2 > 0 ? max2 / 2 : 0;
        int i8 = max > 0 ? max / 2 : 0;
        if (this.f7426j != null) {
            Rect rect = new Rect();
            this.f7426j.getPadding(rect);
            if (rect.top == i8 && rect.bottom == i8 && rect.left == i7 && rect.right == i7) {
                m9021z();
                return true;
            }
        }
        if (getMinHeight() != i6) {
            setMinHeight(i6);
        }
        if (getMinWidth() != i6) {
            setMinWidth(i6);
        }
        m9016q(i7, i8, i7, i8);
        m9021z();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12813f(this, this.f7425i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7422D);
        }
        if (m9024r()) {
            View.mergeDrawableStates(onCreateDrawableState, f7423E);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z5, int i6, Rect rect) {
        super.onFocusChanged(z5, i6, rect);
        if (this.f7440x) {
            this.f7439w.m17197K(z5, i6, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean contains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                contains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(contains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m9024r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            C0634c0.m3407I0(accessibilityNodeInfo).m3460f0(C0634c0.c.m3499a(chipGroup.m9625b(this), 1, chipGroup.mo9037c() ? chipGroup.m9038g(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i6) {
        PointerIcon systemIcon;
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return null;
        }
        systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
        return systemIcon;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (this.f7436t != i6) {
            this.f7436t = i6;
            m8999B();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L39
            if (r0 == r2) goto L2b
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L34
            goto L40
        L21:
            boolean r0 = r5.f7432p
            if (r0 == 0) goto L40
            if (r1 != 0) goto L3e
            r5.setCloseIconPressed(r3)
            goto L3e
        L2b:
            boolean r0 = r5.f7432p
            if (r0 == 0) goto L34
            r5.m9026u()
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            r5.setCloseIconPressed(r3)
            goto L41
        L39:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
        L3e:
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            r2 = 0
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: r */
    public boolean m9024r() {
        C1602a c1602a = this.f7425i;
        return c1602a != null && c1602a.m9171u1();
    }

    /* renamed from: s */
    public boolean m9025s() {
        C1602a c1602a = this.f7425i;
        return c1602a != null && c1602a.m9176w1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f7438v = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f7427k) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f7427k) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i6) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z5) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9081D1(z5);
        }
    }

    public void setCheckableResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9083E1(i6);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        C1602a c1602a = this.f7425i;
        if (c1602a == null) {
            this.f7431o = z5;
        } else if (c1602a.m9171u1()) {
            super.setChecked(z5);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9085F1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z5) {
        setCheckedIconVisible(z5);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i6) {
        setCheckedIconVisible(i6);
    }

    public void setCheckedIconResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9087G1(i6);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9089H1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9091I1(i6);
        }
    }

    public void setCheckedIconVisible(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9093J1(i6);
        }
    }

    public void setCheckedIconVisible(boolean z5) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9095K1(z5);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9098L1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9101M1(i6);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9104N1(f6);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9107O1(i6);
        }
    }

    public void setChipDrawable(C1602a c1602a) {
        C1602a c1602a2 = this.f7425i;
        if (c1602a2 != c1602a) {
            m9019x(c1602a2);
            this.f7425i = c1602a;
            c1602a.m9088G2(false);
            m9010j(this.f7425i);
            m9023l(this.f7437u);
        }
    }

    public void setChipEndPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9110P1(f6);
        }
    }

    public void setChipEndPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9113Q1(i6);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9116R1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z5) {
        setChipIconVisible(z5);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i6) {
        setChipIconVisible(i6);
    }

    public void setChipIconResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9119S1(i6);
        }
    }

    public void setChipIconSize(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9122T1(f6);
        }
    }

    public void setChipIconSizeResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9124U1(i6);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9126V1(colorStateList);
        }
    }

    public void setChipIconTintResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9128W1(i6);
        }
    }

    public void setChipIconVisible(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9130X1(i6);
        }
    }

    public void setChipIconVisible(boolean z5) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9132Y1(z5);
        }
    }

    public void setChipMinHeight(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9134Z1(f6);
        }
    }

    public void setChipMinHeightResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9136a2(i6);
        }
    }

    public void setChipStartPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9138b2(f6);
        }
    }

    public void setChipStartPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9140c2(i6);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9142d2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9144e2(i6);
        }
    }

    public void setChipStrokeWidth(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9145f2(f6);
        }
    }

    public void setChipStrokeWidthResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9146g2(i6);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i6) {
        setText(getResources().getString(i6));
    }

    public void setCloseIcon(Drawable drawable) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9149i2(drawable);
        }
        m9020y();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9151j2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z5) {
        setCloseIconVisible(z5);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i6) {
        setCloseIconVisible(i6);
    }

    public void setCloseIconEndPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9153k2(f6);
        }
    }

    public void setCloseIconEndPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9155l2(i6);
        }
    }

    public void setCloseIconResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9157m2(i6);
        }
        m9020y();
    }

    public void setCloseIconSize(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9159n2(f6);
        }
    }

    public void setCloseIconSizeResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9161o2(i6);
        }
    }

    public void setCloseIconStartPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9163p2(f6);
        }
    }

    public void setCloseIconStartPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9165q2(i6);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9169s2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9170t2(i6);
        }
    }

    public void setCloseIconVisible(int i6) {
        setCloseIconVisible(getResources().getBoolean(i6));
    }

    public void setCloseIconVisible(boolean z5) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9172u2(z5);
        }
        m9020y();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i6, i7, i8, i9);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i6, int i7, int i8, int i9) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i6, i7, i8, i9);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m12782a0(f6);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f7425i == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9177w2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z5) {
        this.f7435s = z5;
        m9023l(this.f7437u);
    }

    @Override // android.widget.TextView
    public void setGravity(int i6) {
        if (i6 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i6);
        }
    }

    public void setHideMotionSpec(C3015i c3015i) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9178x2(c3015i);
        }
    }

    public void setHideMotionSpecResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9179y2(i6);
        }
    }

    public void setIconEndPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9181z2(f6);
        }
    }

    public void setIconEndPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9077A2(i6);
        }
    }

    public void setIconStartPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9079B2(f6);
        }
    }

    public void setIconStartPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9080C2(i6);
        }
    }

    @Override // com.google.android.material.internal.InterfaceC1703j
    public void setInternalOnCheckedChangeListener(InterfaceC1703j.a<Chip> aVar) {
        this.f7430n = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i6) {
        if (this.f7425i == null) {
            return;
        }
        super.setLayoutDirection(i6);
    }

    @Override // android.widget.TextView
    public void setLines(int i6) {
        if (i6 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i6);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i6) {
        if (i6 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i6);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i6) {
        super.setMaxWidth(i6);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9082D2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i6) {
        if (i6 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i6);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f7429m = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f7428l = onClickListener;
        m9020y();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9084E2(colorStateList);
        }
        if (this.f7425i.m9168s1()) {
            return;
        }
        m8998A();
    }

    public void setRippleColorResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9086F2(i6);
            if (this.f7425i.m9168s1()) {
                return;
            }
            m8998A();
        }
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        this.f7425i.setShapeAppearanceModel(c2370m);
    }

    public void setShowMotionSpec(C3015i c3015i) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9090H2(c3015i);
        }
    }

    public void setShowMotionSpecResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9092I2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z5) {
        if (!z5) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z5);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C1602a c1602a = this.f7425i;
        if (c1602a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c1602a.m9120S2() ? null : charSequence, bufferType);
        C1602a c1602a2 = this.f7425i;
        if (c1602a2 != null) {
            c1602a2.m9094J2(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i6) {
        super.setTextAppearance(i6);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9099L2(i6);
        }
        m9000C();
    }

    public void setTextAppearance(C0015e c0015e) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9096K2(c0015e);
        }
        m9000C();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9099L2(i6);
        }
        m9000C();
    }

    public void setTextAppearanceResource(int i6) {
        setTextAppearance(getContext(), i6);
    }

    public void setTextEndPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9102M2(f6);
        }
    }

    public void setTextEndPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9105N2(i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i6, float f6) {
        super.setTextSize(i6, f6);
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9108O2(TypedValue.applyDimension(i6, f6, getResources().getDisplayMetrics()));
        }
        m9000C();
    }

    public void setTextStartPadding(float f6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9111P2(f6);
        }
    }

    public void setTextStartPaddingResource(int i6) {
        C1602a c1602a = this.f7425i;
        if (c1602a != null) {
            c1602a.m9114Q2(i6);
        }
    }

    /* renamed from: u */
    public boolean m9026u() {
        boolean z5 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f7428l;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z5 = true;
        }
        if (this.f7440x) {
            this.f7439w.m17202W(1, 1);
        }
        return z5;
    }

    /* renamed from: w */
    public boolean m9027w() {
        return this.f7435s;
    }
}
