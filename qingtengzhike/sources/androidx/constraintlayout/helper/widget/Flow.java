package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.C0397e;
import androidx.constraintlayout.core.widgets.C0401i;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import p099o.C3045b;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: p */
    private C0397e f2054p;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        this.f2054p = new C0397e();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_Layout_android_orientation) {
                    this.f2054p.m1955H2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_padding) {
                    this.f2054p.m2000M1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingStart) {
                    this.f2054p.m2005R1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f2054p.m2002O1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f2054p.m2003P1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingTop) {
                    this.f2054p.m2006S1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingRight) {
                    this.f2054p.m2004Q1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f2054p.m2001N1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f2054p.m1960M2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f2054p.m1948B2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f2054p.m1959L2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f2054p.m1962v2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f2054p.m1950D2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f2054p.m1964x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f2054p.m1952F2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f2054p.m1966z2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f2054p.m1961u2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f2054p.m1949C2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f2054p.m1963w2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f2054p.m1951E2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f2054p.m1957J2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f2054p.m1965y2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f2054p.m1956I2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f2054p.m1947A2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f2054p.m1958K2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C0451e.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f2054p.m1954G2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2674h = this.f2054p;
        m2567w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i6, int i7) {
        mo2025x(this.f2054p, i6, i7);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: p */
    public void mo2023p(C0448b.a aVar, C3045b c3045b, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.mo2023p(aVar, c3045b, layoutParams, sparseArray);
        if (c3045b instanceof C0397e) {
            C0397e c0397e = (C0397e) c3045b;
            int i6 = layoutParams.f2729Z;
            if (i6 != -1) {
                c0397e.m1955H2(i6);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: q */
    public void mo2024q(ConstraintWidget constraintWidget, boolean z5) {
        this.f2054p.m2008x1(z5);
    }

    public void setFirstHorizontalBias(float f6) {
        this.f2054p.m1961u2(f6);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i6) {
        this.f2054p.m1962v2(i6);
        requestLayout();
    }

    public void setFirstVerticalBias(float f6) {
        this.f2054p.m1963w2(f6);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i6) {
        this.f2054p.m1964x2(i6);
        requestLayout();
    }

    public void setHorizontalAlign(int i6) {
        this.f2054p.m1965y2(i6);
        requestLayout();
    }

    public void setHorizontalBias(float f6) {
        this.f2054p.m1966z2(f6);
        requestLayout();
    }

    public void setHorizontalGap(int i6) {
        this.f2054p.m1947A2(i6);
        requestLayout();
    }

    public void setHorizontalStyle(int i6) {
        this.f2054p.m1948B2(i6);
        requestLayout();
    }

    public void setLastHorizontalBias(float f6) {
        this.f2054p.m1949C2(f6);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i6) {
        this.f2054p.m1950D2(i6);
        requestLayout();
    }

    public void setLastVerticalBias(float f6) {
        this.f2054p.m1951E2(f6);
        requestLayout();
    }

    public void setLastVerticalStyle(int i6) {
        this.f2054p.m1952F2(i6);
        requestLayout();
    }

    public void setMaxElementsWrap(int i6) {
        this.f2054p.m1954G2(i6);
        requestLayout();
    }

    public void setOrientation(int i6) {
        this.f2054p.m1955H2(i6);
        requestLayout();
    }

    public void setPadding(int i6) {
        this.f2054p.m2000M1(i6);
        requestLayout();
    }

    public void setPaddingBottom(int i6) {
        this.f2054p.m2001N1(i6);
        requestLayout();
    }

    public void setPaddingLeft(int i6) {
        this.f2054p.m2003P1(i6);
        requestLayout();
    }

    public void setPaddingRight(int i6) {
        this.f2054p.m2004Q1(i6);
        requestLayout();
    }

    public void setPaddingTop(int i6) {
        this.f2054p.m2006S1(i6);
        requestLayout();
    }

    public void setVerticalAlign(int i6) {
        this.f2054p.m1956I2(i6);
        requestLayout();
    }

    public void setVerticalBias(float f6) {
        this.f2054p.m1957J2(f6);
        requestLayout();
    }

    public void setVerticalGap(int i6) {
        this.f2054p.m1958K2(i6);
        requestLayout();
    }

    public void setVerticalStyle(int i6) {
        this.f2054p.m1959L2(i6);
        requestLayout();
    }

    public void setWrapMode(int i6) {
        this.f2054p.m1960M2(i6);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: x */
    public void mo2025x(C0401i c0401i, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (c0401i == null) {
            setMeasuredDimension(0, 0);
        } else {
            c0401i.mo1953G1(mode, size, mode2, size2);
            setMeasuredDimension(c0401i.m1990B1(), c0401i.m1989A1());
        }
    }
}
