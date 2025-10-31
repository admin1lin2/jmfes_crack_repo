package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1692b0;
import p026d3.C2365h;
import p026d3.C2366i;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: c0 */
    private static final int f7037c0 = C2978l.Widget_MaterialComponents_Toolbar;

    /* renamed from: d0 */
    private static final ImageView.ScaleType[] f7038d0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: U */
    private Integer f7039U;

    /* renamed from: V */
    private boolean f7040V;

    /* renamed from: W */
    private boolean f7041W;

    /* renamed from: a0 */
    private ImageView.ScaleType f7042a0;

    /* renamed from: b0 */
    private Boolean f7043b0;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.toolbarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialToolbar(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            r7 = this;
            int r4 = com.google.android.material.appbar.MaterialToolbar.f7037c0
            android.content.Context r8 = p040f3.C2441a.m13271c(r8, r9, r10, r4)
            r7.<init>(r8, r9, r10)
            android.content.Context r8 = r7.getContext()
            int[] r2 = p088m2.C2979m.MaterialToolbar
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r8
            r1 = r9
            r3 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r10 = p088m2.C2979m.MaterialToolbar_navigationIconTint
            boolean r0 = r9.hasValue(r10)
            r1 = -1
            if (r0 == 0) goto L29
            int r10 = r9.getColor(r10, r1)
            r7.setNavigationIconTint(r10)
        L29:
            int r10 = p088m2.C2979m.MaterialToolbar_titleCentered
            boolean r10 = r9.getBoolean(r10, r6)
            r7.f7040V = r10
            int r10 = p088m2.C2979m.MaterialToolbar_subtitleCentered
            boolean r10 = r9.getBoolean(r10, r6)
            r7.f7041W = r10
            int r10 = p088m2.C2979m.MaterialToolbar_logoScaleType
            int r10 = r9.getInt(r10, r1)
            if (r10 < 0) goto L4a
            android.widget.ImageView$ScaleType[] r0 = com.google.android.material.appbar.MaterialToolbar.f7038d0
            int r1 = r0.length
            if (r10 >= r1) goto L4a
            r10 = r0[r10]
            r7.f7042a0 = r10
        L4a:
            int r10 = p088m2.C2979m.MaterialToolbar_logoAdjustViewBounds
            boolean r0 = r9.hasValue(r10)
            if (r0 == 0) goto L5c
            boolean r10 = r9.getBoolean(r10, r6)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r7.f7043b0 = r10
        L5c:
            r9.recycle()
            r7.m8500P(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.MaterialToolbar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: O */
    private Pair<Integer, Integer> m8499O(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i6 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair<>(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* renamed from: P */
    private void m8500P(Context context) {
        Drawable background = getBackground();
        if (background == null || (background instanceof ColorDrawable)) {
            C2365h c2365h = new C2365h();
            c2365h.m12783b0(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
            c2365h.m12776Q(context);
            c2365h.m12782a0(C0664b1.m3645y(this));
            C0664b1.m3646y0(this, c2365h);
        }
    }

    /* renamed from: Q */
    private void m8501Q(View view, Pair<Integer, Integer> pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i6 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i7 = measuredWidth2 + i6;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i6, 0), Math.max(i7 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i6 += max;
            i7 -= max;
            view.measure(View.MeasureSpec.makeMeasureSpec(i7 - i6, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i6, view.getTop(), i7, view.getBottom());
    }

    /* renamed from: R */
    private void m8502R() {
        if (this.f7040V || this.f7041W) {
            TextView m9779g = C1692b0.m9779g(this);
            TextView m9777e = C1692b0.m9777e(this);
            if (m9779g == null && m9777e == null) {
                return;
            }
            Pair<Integer, Integer> m8499O = m8499O(m9779g, m9777e);
            if (this.f7040V && m9779g != null) {
                m8501Q(m9779g, m8499O);
            }
            if (!this.f7041W || m9777e == null) {
                return;
            }
            m8501Q(m9777e, m8499O);
        }
    }

    /* renamed from: S */
    private Drawable m8503S(Drawable drawable) {
        if (drawable == null || this.f7039U == null) {
            return drawable;
        }
        Drawable m3114r = C0537a.m3114r(drawable.mutate());
        C0537a.m3110n(m3114r, this.f7039U.intValue());
        return m3114r;
    }

    /* renamed from: T */
    private void m8504T() {
        ImageView m9775c = C1692b0.m9775c(this);
        if (m9775c != null) {
            Boolean bool = this.f7043b0;
            if (bool != null) {
                m9775c.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f7042a0;
            if (scaleType != null) {
                m9775c.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f7042a0;
    }

    public Integer getNavigationIconTint() {
        return this.f7039U;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        m8502R();
        m8504T();
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2366i.m12811d(this, f6);
    }

    public void setLogoAdjustViewBounds(boolean z5) {
        Boolean bool = this.f7043b0;
        if (bool == null || bool.booleanValue() != z5) {
            this.f7043b0 = Boolean.valueOf(z5);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f7042a0 != scaleType) {
            this.f7042a0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m8503S(drawable));
    }

    public void setNavigationIconTint(int i6) {
        this.f7039U = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z5) {
        if (this.f7041W != z5) {
            this.f7041W = z5;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z5) {
        if (this.f7040V != z5) {
            this.f7040V = z5;
            requestLayout();
        }
    }
}
