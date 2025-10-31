package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.C0664b1;
import p014c.C1363f;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: c */
    private boolean f1068c;

    /* renamed from: f */
    private boolean f1069f;

    /* renamed from: g */
    private int f1070g;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1070g = -1;
        int[] iArr = C1367j.ButtonBarLayout;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0664b1.m3634s0(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        this.f1068c = obtainStyledAttributes.getBoolean(C1367j.ButtonBarLayout_allowStacking, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f1068c);
        }
    }

    /* renamed from: a */
    private int m932a(int i6) {
        int childCount = getChildCount();
        while (i6 < childCount) {
            if (getChildAt(i6).getVisibility() == 0) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    /* renamed from: b */
    private boolean m933b() {
        return this.f1069f;
    }

    private void setStacked(boolean z5) {
        if (this.f1069f != z5) {
            if (!z5 || this.f1068c) {
                this.f1069f = z5;
                setOrientation(z5 ? 1 : 0);
                setGravity(z5 ? 8388613 : 80);
                View findViewById = findViewById(C1363f.spacer);
                if (findViewById != null) {
                    findViewById.setVisibility(z5 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean z5;
        int size = View.MeasureSpec.getSize(i6);
        int i9 = 0;
        if (this.f1068c) {
            if (size > this.f1070g && m933b()) {
                setStacked(false);
            }
            this.f1070g = size;
        }
        if (m933b() || View.MeasureSpec.getMode(i6) != 1073741824) {
            i8 = i6;
            z5 = false;
        } else {
            i8 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z5 = true;
        }
        super.onMeasure(i8, i7);
        if (this.f1068c && !m933b()) {
            if ((getMeasuredWidthAndState() & (-16777216)) == 16777216) {
                setStacked(true);
                z5 = true;
            }
        }
        if (z5) {
            super.onMeasure(i6, i7);
        }
        int m932a = m932a(0);
        if (m932a >= 0) {
            View childAt = getChildAt(m932a);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin + 0;
            if (m933b()) {
                int m932a2 = m932a(m932a + 1);
                if (m932a2 >= 0) {
                    paddingTop += getChildAt(m932a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                i9 = paddingTop;
            } else {
                i9 = paddingTop + getPaddingBottom();
            }
        }
        if (C0664b1.m3559F(this) != i9) {
            setMinimumHeight(i9);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z5) {
        if (this.f1068c != z5) {
            this.f1068c = z5;
            if (!z5 && m933b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
