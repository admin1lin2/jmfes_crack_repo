package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import p088m2.C2973g;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: c */
    private int f7927c;

    /* renamed from: f */
    private int f7928f;

    /* renamed from: g */
    private boolean f7929g;

    /* renamed from: h */
    private int f7930h;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7929g = false;
        m9624d(context, attributeSet);
    }

    /* renamed from: a */
    private static int m9623a(int i6, int i7, int i8) {
        return i7 != Integer.MIN_VALUE ? i7 != 1073741824 ? i8 : i6 : Math.min(i8, i6);
    }

    /* renamed from: d */
    private void m9624d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2979m.FlowLayout, 0, 0);
        this.f7927c = obtainStyledAttributes.getDimensionPixelSize(C2979m.FlowLayout_lineSpacing, 0);
        this.f7928f = obtainStyledAttributes.getDimensionPixelSize(C2979m.FlowLayout_itemSpacing, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public int m9625b(View view) {
        Object tag = view.getTag(C2973g.row_index_key);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* renamed from: c */
    public boolean mo9037c() {
        return this.f7929g;
    }

    protected int getItemSpacing() {
        return this.f7928f;
    }

    protected int getLineSpacing() {
        return this.f7927c;
    }

    protected int getRowCount() {
        return this.f7930h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        if (getChildCount() == 0) {
            this.f7930h = 0;
            return;
        }
        this.f7930h = 1;
        boolean z6 = C0664b1.m3557E(this) == 1;
        int paddingRight = z6 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z6 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i12 = (i8 - i6) - paddingLeft;
        int i13 = paddingRight;
        int i14 = paddingTop;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(C2973g.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i11 = C0767u.m4062b(marginLayoutParams);
                    i10 = C0767u.m4061a(marginLayoutParams);
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int measuredWidth = i13 + i11 + childAt.getMeasuredWidth();
                if (!this.f7929g && measuredWidth > i12) {
                    i14 = this.f7927c + paddingTop;
                    this.f7930h++;
                    i13 = paddingRight;
                }
                childAt.setTag(C2973g.row_index_key, Integer.valueOf(this.f7930h - 1));
                int i16 = i13 + i11;
                int measuredWidth2 = childAt.getMeasuredWidth() + i16;
                int measuredHeight = childAt.getMeasuredHeight() + i14;
                if (z6) {
                    i16 = i12 - measuredWidth2;
                    measuredWidth2 = (i12 - i13) - i11;
                }
                childAt.layout(i16, i14, measuredWidth2, measuredHeight);
                i13 += i11 + i10 + childAt.getMeasuredWidth() + this.f7928f;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i11 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i11 - getPaddingRight();
        int i12 = paddingTop;
        int i13 = 0;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i6, i7);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i8 = marginLayoutParams.leftMargin + 0;
                    i9 = marginLayoutParams.rightMargin + 0;
                } else {
                    i8 = 0;
                    i9 = 0;
                }
                int i15 = paddingLeft;
                if (paddingLeft + i8 + childAt.getMeasuredWidth() <= paddingRight || mo9037c()) {
                    i10 = i15;
                } else {
                    i10 = getPaddingLeft();
                    i12 = this.f7927c + paddingTop;
                }
                int measuredWidth = i10 + i8 + childAt.getMeasuredWidth();
                int measuredHeight = i12 + childAt.getMeasuredHeight();
                if (measuredWidth > i13) {
                    i13 = measuredWidth;
                }
                paddingLeft = i10 + i8 + i9 + childAt.getMeasuredWidth() + this.f7928f;
                if (i14 == getChildCount() - 1) {
                    i13 += i9;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m9623a(size, mode, i13 + getPaddingRight()), m9623a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i6) {
        this.f7928f = i6;
    }

    protected void setLineSpacing(int i6) {
        this.f7927c = i6;
    }

    public void setSingleLine(boolean z5) {
        this.f7929g = z5;
    }
}
