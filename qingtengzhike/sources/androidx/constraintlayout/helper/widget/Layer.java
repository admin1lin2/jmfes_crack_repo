package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* renamed from: A */
    View[] f2055A;

    /* renamed from: B */
    private float f2056B;

    /* renamed from: C */
    private float f2057C;

    /* renamed from: D */
    private boolean f2058D;

    /* renamed from: E */
    private boolean f2059E;

    /* renamed from: n */
    private float f2060n;

    /* renamed from: o */
    private float f2061o;

    /* renamed from: p */
    private float f2062p;

    /* renamed from: q */
    ConstraintLayout f2063q;

    /* renamed from: r */
    private float f2064r;

    /* renamed from: s */
    private float f2065s;

    /* renamed from: t */
    protected float f2066t;

    /* renamed from: u */
    protected float f2067u;

    /* renamed from: v */
    protected float f2068v;

    /* renamed from: w */
    protected float f2069w;

    /* renamed from: x */
    protected float f2070x;

    /* renamed from: y */
    protected float f2071y;

    /* renamed from: z */
    boolean f2072z;

    public Layer(Context context) {
        super(context);
        this.f2060n = Float.NaN;
        this.f2061o = Float.NaN;
        this.f2062p = Float.NaN;
        this.f2064r = 1.0f;
        this.f2065s = 1.0f;
        this.f2066t = Float.NaN;
        this.f2067u = Float.NaN;
        this.f2068v = Float.NaN;
        this.f2069w = Float.NaN;
        this.f2070x = Float.NaN;
        this.f2071y = Float.NaN;
        this.f2072z = true;
        this.f2055A = null;
        this.f2056B = 0.0f;
        this.f2057C = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2060n = Float.NaN;
        this.f2061o = Float.NaN;
        this.f2062p = Float.NaN;
        this.f2064r = 1.0f;
        this.f2065s = 1.0f;
        this.f2066t = Float.NaN;
        this.f2067u = Float.NaN;
        this.f2068v = Float.NaN;
        this.f2069w = Float.NaN;
        this.f2070x = Float.NaN;
        this.f2071y = Float.NaN;
        this.f2072z = true;
        this.f2055A = null;
        this.f2056B = 0.0f;
        this.f2057C = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2060n = Float.NaN;
        this.f2061o = Float.NaN;
        this.f2062p = Float.NaN;
        this.f2064r = 1.0f;
        this.f2065s = 1.0f;
        this.f2066t = Float.NaN;
        this.f2067u = Float.NaN;
        this.f2068v = Float.NaN;
        this.f2069w = Float.NaN;
        this.f2070x = Float.NaN;
        this.f2071y = Float.NaN;
        this.f2072z = true;
        this.f2055A = null;
        this.f2056B = 0.0f;
        this.f2057C = 0.0f;
    }

    /* renamed from: y */
    private void m2026y() {
        int i6;
        if (this.f2063q == null || (i6 = this.f2672f) == 0) {
            return;
        }
        View[] viewArr = this.f2055A;
        if (viewArr == null || viewArr.length != i6) {
            this.f2055A = new View[i6];
        }
        for (int i7 = 0; i7 < this.f2672f; i7++) {
            this.f2055A[i7] = this.f2063q.m2580o(this.f2671c[i7]);
        }
    }

    /* renamed from: z */
    private void m2027z() {
        if (this.f2063q == null) {
            return;
        }
        if (this.f2055A == null) {
            m2026y();
        }
        m2031x();
        double radians = Float.isNaN(this.f2062p) ? 0.0d : Math.toRadians(this.f2062p);
        float sin = (float) Math.sin(radians);
        float cos = (float) Math.cos(radians);
        float f6 = this.f2064r;
        float f7 = f6 * cos;
        float f8 = this.f2065s;
        float f9 = (-f8) * sin;
        float f10 = f6 * sin;
        float f11 = f8 * cos;
        for (int i6 = 0; i6 < this.f2672f; i6++) {
            View view = this.f2055A[i6];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f12 = left - this.f2066t;
            float f13 = top - this.f2067u;
            float f14 = (((f7 * f12) + (f9 * f13)) - f12) + this.f2056B;
            float f15 = (((f12 * f10) + (f11 * f13)) - f13) + this.f2057C;
            view.setTranslationX(f14);
            view.setTranslationY(f15);
            view.setScaleY(this.f2065s);
            view.setScaleX(this.f2064r);
            if (!Float.isNaN(this.f2062p)) {
                view.setRotation(this.f2062p);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: j */
    protected void mo2028j(ConstraintLayout constraintLayout) {
        m2563i(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        this.f2675i = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_Layout_android_visibility) {
                    this.f2058D = true;
                } else if (index == C0451e.ConstraintLayout_Layout_android_elevation) {
                    this.f2059E = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2063q = (ConstraintLayout) getParent();
        if (this.f2058D || this.f2059E) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i6 = 0; i6 < this.f2672f; i6++) {
                View m2580o = this.f2063q.m2580o(this.f2671c[i6]);
                if (m2580o != null) {
                    if (this.f2058D) {
                        m2580o.setVisibility(visibility);
                    }
                    if (this.f2059E && elevation > 0.0f) {
                        m2580o.setTranslationZ(m2580o.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: r */
    public void mo2029r(ConstraintLayout constraintLayout) {
        m2026y();
        this.f2066t = Float.NaN;
        this.f2067u = Float.NaN;
        ConstraintWidget m2587b = ((ConstraintLayout.LayoutParams) getLayoutParams()).m2587b();
        m2587b.m1769o1(0);
        m2587b.m1712P0(0);
        m2031x();
        layout(((int) this.f2070x) - getPaddingLeft(), ((int) this.f2071y) - getPaddingTop(), ((int) this.f2068v) + getPaddingRight(), ((int) this.f2069w) + getPaddingBottom());
        m2027z();
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        m2562h();
    }

    @Override // android.view.View
    public void setPivotX(float f6) {
        this.f2060n = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setPivotY(float f6) {
        this.f2061o = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setRotation(float f6) {
        this.f2062p = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        this.f2064r = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        this.f2065s = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        this.f2056B = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        this.f2057C = f6;
        m2027z();
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        m2562h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: t */
    public void mo2030t(ConstraintLayout constraintLayout) {
        this.f2063q = constraintLayout;
        float rotation = getRotation();
        if (rotation == 0.0f && Float.isNaN(this.f2062p)) {
            return;
        }
        this.f2062p = rotation;
    }

    /* renamed from: x */
    protected void m2031x() {
        if (this.f2063q == null) {
            return;
        }
        if (this.f2072z || Float.isNaN(this.f2066t) || Float.isNaN(this.f2067u)) {
            if (!Float.isNaN(this.f2060n) && !Float.isNaN(this.f2061o)) {
                this.f2067u = this.f2061o;
                this.f2066t = this.f2060n;
                return;
            }
            View[] m2564n = m2564n(this.f2063q);
            int left = m2564n[0].getLeft();
            int top = m2564n[0].getTop();
            int right = m2564n[0].getRight();
            int bottom = m2564n[0].getBottom();
            for (int i6 = 0; i6 < this.f2672f; i6++) {
                View view = m2564n[i6];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f2068v = right;
            this.f2069w = bottom;
            this.f2070x = left;
            this.f2071y = top;
            this.f2066t = Float.isNaN(this.f2060n) ? (left + right) / 2 : this.f2060n;
            this.f2067u = Float.isNaN(this.f2061o) ? (top + bottom) / 2 : this.f2061o;
        }
    }
}
