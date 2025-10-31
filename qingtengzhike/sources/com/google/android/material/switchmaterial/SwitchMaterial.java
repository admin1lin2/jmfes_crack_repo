package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.C1698e0;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p128s2.C3322a;
import p146v2.C3433a;

/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: f0 */
    private static final int f8652f0 = C2978l.Widget_MaterialComponents_CompoundButton_Switch;

    /* renamed from: g0 */
    private static final int[][] f8653g0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: b0 */
    private final C3433a f8654b0;

    /* renamed from: c0 */
    private ColorStateList f8655c0;

    /* renamed from: d0 */
    private ColorStateList f8656d0;

    /* renamed from: e0 */
    private boolean f8657e0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.switchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SwitchMaterial(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.switchmaterial.SwitchMaterial.f8652f0
            android.content.Context r7 = p040f3.C2441a.m13271c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            v2.a r7 = new v2.a
            r7.<init>(r0)
            r6.f8654b0 = r7
            int[] r2 = p088m2.C2979m.SwitchMaterial
            r7 = 0
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r9 = p088m2.C2979m.SwitchMaterial_useMaterialThemeColors
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f8657e0 = r7
            r8.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.switchmaterial.SwitchMaterial.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f8655c0 == null) {
            int m16669d = C3322a.m16669d(this, C2969c.colorSurface);
            int m16669d2 = C3322a.m16669d(this, C2969c.colorControlActivated);
            float dimension = getResources().getDimension(C2971e.mtrl_switch_thumb_elevation);
            if (this.f8654b0.m17004e()) {
                dimension += C1698e0.m9803k(this);
            }
            int m17002c = this.f8654b0.m17002c(m16669d, dimension);
            int[][] iArr = f8653g0;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C3322a.m16675j(m16669d, m16669d2, 1.0f);
            iArr2[1] = m17002c;
            iArr2[2] = C3322a.m16675j(m16669d, m16669d2, 0.38f);
            iArr2[3] = m17002c;
            this.f8655c0 = new ColorStateList(iArr, iArr2);
        }
        return this.f8655c0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f8656d0 == null) {
            int[][] iArr = f8653g0;
            int[] iArr2 = new int[iArr.length];
            int m16669d = C3322a.m16669d(this, C2969c.colorSurface);
            int m16669d2 = C3322a.m16669d(this, C2969c.colorControlActivated);
            int m16669d3 = C3322a.m16669d(this, C2969c.colorOnSurface);
            iArr2[0] = C3322a.m16675j(m16669d, m16669d2, 0.54f);
            iArr2[1] = C3322a.m16675j(m16669d, m16669d3, 0.32f);
            iArr2[2] = C3322a.m16675j(m16669d, m16669d2, 0.12f);
            iArr2[3] = C3322a.m16675j(m16669d, m16669d3, 0.12f);
            this.f8656d0 = new ColorStateList(iArr, iArr2);
        }
        return this.f8656d0;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8657e0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f8657e0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        ColorStateList colorStateList;
        this.f8657e0 = z5;
        if (z5) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            colorStateList = getMaterialThemeColorsTrackTintList();
        } else {
            colorStateList = null;
            setThumbTintList(null);
        }
        setTrackTintList(colorStateList);
    }
}
