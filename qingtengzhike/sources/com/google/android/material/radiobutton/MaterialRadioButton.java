package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.C0807d;
import p088m2.C2969c;
import p088m2.C2978l;
import p128s2.C3322a;

/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: k */
    private static final int f8373k = C2978l.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* renamed from: l */
    private static final int[][] f8374l = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: i */
    private ColorStateList f8375i;

    /* renamed from: j */
    private boolean f8376j;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialRadioButton(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.radiobutton.MaterialRadioButton.f8373k
            android.content.Context r8 = p040f3.C2441a.m13271c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = p088m2.C2979m.MaterialRadioButton
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r10 = p088m2.C2979m.MaterialRadioButton_buttonTint
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L28
            android.content.res.ColorStateList r8 = p004a3.C0014d.m102a(r8, r9, r10)
            androidx.core.widget.C0807d.m4220d(r7, r8)
        L28:
            int r8 = p088m2.C2979m.MaterialRadioButton_useMaterialThemeColors
            boolean r8 = r9.getBoolean(r8, r6)
            r7.f8376j = r8
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.radiobutton.MaterialRadioButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f8375i == null) {
            int m16669d = C3322a.m16669d(this, C2969c.colorControlActivated);
            int m16669d2 = C3322a.m16669d(this, C2969c.colorOnSurface);
            int m16669d3 = C3322a.m16669d(this, C2969c.colorSurface);
            int[][] iArr = f8374l;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C3322a.m16675j(m16669d3, m16669d, 1.0f);
            iArr2[1] = C3322a.m16675j(m16669d3, m16669d2, 0.54f);
            iArr2[2] = C3322a.m16675j(m16669d3, m16669d2, 0.38f);
            iArr2[3] = C3322a.m16675j(m16669d3, m16669d2, 0.38f);
            this.f8375i = new ColorStateList(iArr, iArr2);
        }
        return this.f8375i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8376j && C0807d.m4218b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f8376j = z5;
        C0807d.m4220d(this, z5 ? getMaterialThemeColorsTintList() : null);
    }
}
