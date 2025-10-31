package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.C0525a;
import androidx.core.graphics.drawable.C0537a;
import p022d.C2348a;
import p088m2.C2969c;
import p088m2.C2978l;
import p140u2.C3380d;

/* loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {

    /* renamed from: n0 */
    private static final int f8143n0 = C2978l.Widget_Material3_CompoundButton_MaterialSwitch;

    /* renamed from: o0 */
    private static final int[] f8144o0 = {C2969c.state_with_icon};

    /* renamed from: b0 */
    private Drawable f8145b0;

    /* renamed from: c0 */
    private Drawable f8146c0;

    /* renamed from: d0 */
    private Drawable f8147d0;

    /* renamed from: e0 */
    private Drawable f8148e0;

    /* renamed from: f0 */
    private ColorStateList f8149f0;

    /* renamed from: g0 */
    private ColorStateList f8150g0;

    /* renamed from: h0 */
    private PorterDuff.Mode f8151h0;

    /* renamed from: i0 */
    private ColorStateList f8152i0;

    /* renamed from: j0 */
    private ColorStateList f8153j0;

    /* renamed from: k0 */
    private PorterDuff.Mode f8154k0;

    /* renamed from: l0 */
    private int[] f8155l0;

    /* renamed from: m0 */
    private int[] f8156m0;

    public MaterialSwitch(Context context) {
        this(context, null);
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialSwitchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialSwitch(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.materialswitch.MaterialSwitch.f8143n0
            android.content.Context r7 = p040f3.C2441a.m13271c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            android.graphics.drawable.Drawable r7 = super.getThumbDrawable()
            r6.f8145b0 = r7
            android.content.res.ColorStateList r7 = super.getThumbTintList()
            r6.f8149f0 = r7
            r7 = 0
            super.setThumbTintList(r7)
            android.graphics.drawable.Drawable r1 = super.getTrackDrawable()
            r6.f8147d0 = r1
            android.content.res.ColorStateList r1 = super.getTrackTintList()
            r6.f8152i0 = r1
            super.setTrackTintList(r7)
            int[] r2 = p088m2.C2979m.MaterialSwitch
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            androidx.appcompat.widget.m2 r8 = com.google.android.material.internal.C1690a0.m9679j(r0, r1, r2, r3, r4, r5)
            int r9 = p088m2.C2979m.MaterialSwitch_thumbIcon
            android.graphics.drawable.Drawable r9 = r8.m1339g(r9)
            r6.f8146c0 = r9
            int r9 = p088m2.C2979m.MaterialSwitch_thumbIconTint
            android.content.res.ColorStateList r9 = r8.m1335c(r9)
            r6.f8150g0 = r9
            int r9 = p088m2.C2979m.MaterialSwitch_thumbIconTintMode
            r0 = -1
            int r9 = r8.m1343k(r9, r0)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.C1698e0.m9807o(r9, r1)
            r6.f8151h0 = r9
            int r9 = p088m2.C2979m.MaterialSwitch_trackDecoration
            android.graphics.drawable.Drawable r9 = r8.m1339g(r9)
            r6.f8148e0 = r9
            int r9 = p088m2.C2979m.MaterialSwitch_trackDecorationTint
            android.content.res.ColorStateList r9 = r8.m1335c(r9)
            r6.f8153j0 = r9
            int r9 = p088m2.C2979m.MaterialSwitch_trackDecorationTintMode
            int r9 = r8.m1343k(r9, r0)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.C1698e0.m9807o(r9, r0)
            r6.f8154k0 = r9
            r8.m1352w()
            r6.setEnforceSwitchWidth(r7)
            r6.m9904p()
            r6.m9905q()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.materialswitch.MaterialSwitch.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: p */
    private void m9904p() {
        this.f8145b0 = C3380d.m16897b(this.f8145b0, this.f8149f0, getThumbTintMode());
        this.f8146c0 = C3380d.m16897b(this.f8146c0, this.f8150g0, this.f8151h0);
        m9907s();
        super.setThumbDrawable(C3380d.m16896a(this.f8145b0, this.f8146c0));
        refreshDrawableState();
    }

    /* renamed from: q */
    private void m9905q() {
        this.f8147d0 = C3380d.m16897b(this.f8147d0, this.f8152i0, getTrackTintMode());
        this.f8148e0 = C3380d.m16897b(this.f8148e0, this.f8153j0, this.f8154k0);
        m9907s();
        Drawable drawable = this.f8147d0;
        if (drawable != null && this.f8148e0 != null) {
            drawable = new LayerDrawable(new Drawable[]{this.f8147d0, this.f8148e0});
        } else if (drawable == null) {
            drawable = this.f8148e0;
        }
        if (drawable != null) {
            setSwitchMinWidth(drawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(drawable);
    }

    /* renamed from: r */
    private static void m9906r(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f6) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        C0537a.m3110n(drawable, C0525a.m3051c(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f6));
    }

    /* renamed from: s */
    private void m9907s() {
        if (this.f8149f0 == null && this.f8150g0 == null && this.f8152i0 == null && this.f8153j0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f8149f0;
        if (colorStateList != null) {
            m9906r(this.f8145b0, colorStateList, this.f8155l0, this.f8156m0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f8150g0;
        if (colorStateList2 != null) {
            m9906r(this.f8146c0, colorStateList2, this.f8155l0, this.f8156m0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f8152i0;
        if (colorStateList3 != null) {
            m9906r(this.f8147d0, colorStateList3, this.f8155l0, this.f8156m0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f8153j0;
        if (colorStateList4 != null) {
            m9906r(this.f8148e0, colorStateList4, this.f8155l0, this.f8156m0, thumbPosition);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.f8145b0;
    }

    public Drawable getThumbIconDrawable() {
        return this.f8146c0;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f8150g0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f8151h0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.f8149f0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f8148e0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f8153j0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f8154k0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.f8147d0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.f8152i0;
    }

    @Override // android.view.View
    public void invalidate() {
        m9907s();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (this.f8146c0 != null) {
            View.mergeDrawableStates(onCreateDrawableState, f8144o0);
        }
        this.f8155l0 = C3380d.m16901f(onCreateDrawableState);
        this.f8156m0 = C3380d.m16900e(onCreateDrawableState);
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.f8145b0 = drawable;
        m9904p();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.f8146c0 = drawable;
        m9904p();
    }

    public void setThumbIconResource(int i6) {
        setThumbIconDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f8150g0 = colorStateList;
        m9904p();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.f8151h0 = mode;
        m9904p();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f8149f0 = colorStateList;
        m9904p();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m9904p();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f8148e0 = drawable;
        m9905q();
    }

    public void setTrackDecorationResource(int i6) {
        setTrackDecorationDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f8153j0 = colorStateList;
        m9905q();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.f8154k0 = mode;
        m9905q();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.f8147d0 = drawable;
        m9905q();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f8152i0 = colorStateList;
        m9905q();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m9905q();
    }
}
