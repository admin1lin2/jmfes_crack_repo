package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.C0502a;
import androidx.core.view.C0664b1;
import p026d3.C2365h;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class MaterialDivider extends View {

    /* renamed from: j */
    private static final int f7732j = C2978l.Widget_MaterialComponents_MaterialDivider;

    /* renamed from: c */
    private final C2365h f7733c;

    /* renamed from: f */
    private int f7734f;

    /* renamed from: g */
    private int f7735g;

    /* renamed from: h */
    private int f7736h;

    /* renamed from: i */
    private int f7737i;

    public MaterialDivider(Context context) {
        this(context, null);
    }

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialDividerStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialDivider(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.divider.MaterialDivider.f7732j
            android.content.Context r8 = p040f3.C2441a.m13271c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            d3.h r0 = new d3.h
            r0.<init>()
            r7.f7733c = r0
            int[] r2 = p088m2.C2979m.MaterialDivider
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r10 = p088m2.C2979m.MaterialDivider_dividerThickness
            android.content.res.Resources r0 = r7.getResources()
            int r1 = p088m2.C2971e.material_divider_thickness
            int r0 = r0.getDimensionPixelSize(r1)
            int r10 = r9.getDimensionPixelSize(r10, r0)
            r7.f7734f = r10
            int r10 = p088m2.C2979m.MaterialDivider_dividerInsetStart
            int r10 = r9.getDimensionPixelOffset(r10, r6)
            r7.f7736h = r10
            int r10 = p088m2.C2979m.MaterialDivider_dividerInsetEnd
            int r10 = r9.getDimensionPixelOffset(r10, r6)
            r7.f7737i = r10
            int r10 = p088m2.C2979m.MaterialDivider_dividerColor
            android.content.res.ColorStateList r8 = p004a3.C0014d.m102a(r8, r9, r10)
            int r8 = r8.getDefaultColor()
            r7.setDividerColor(r8)
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.divider.MaterialDivider.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public int getDividerColor() {
        return this.f7735g;
    }

    public int getDividerInsetEnd() {
        return this.f7737i;
    }

    public int getDividerInsetStart() {
        return this.f7736h;
    }

    public int getDividerThickness() {
        return this.f7734f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i6;
        super.onDraw(canvas);
        boolean z5 = C0664b1.m3557E(this) == 1;
        int i7 = z5 ? this.f7737i : this.f7736h;
        if (z5) {
            width = getWidth();
            i6 = this.f7736h;
        } else {
            width = getWidth();
            i6 = this.f7737i;
        }
        this.f7733c.setBounds(i7, 0, width - i6, getBottom() - getTop());
        this.f7733c.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i7);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i8 = this.f7734f;
            if (i8 > 0 && measuredHeight != i8) {
                measuredHeight = i8;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i6) {
        if (this.f7735g != i6) {
            this.f7735g = i6;
            this.f7733c.m12783b0(ColorStateList.valueOf(i6));
            invalidate();
        }
    }

    public void setDividerColorResource(int i6) {
        setDividerColor(C0502a.m2897b(getContext(), i6));
    }

    public void setDividerInsetEnd(int i6) {
        this.f7737i = i6;
    }

    public void setDividerInsetEndResource(int i6) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i6));
    }

    public void setDividerInsetStart(int i6) {
        this.f7736h = i6;
    }

    public void setDividerInsetStartResource(int i6) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i6));
    }

    public void setDividerThickness(int i6) {
        if (this.f7734f != i6) {
            this.f7734f = i6;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i6) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i6));
    }
}
