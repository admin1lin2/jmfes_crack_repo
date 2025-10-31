package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

/* loaded from: classes.dex */
public class NavigationRailMenuView extends NavigationBarMenuView {

    /* renamed from: J */
    private int f8260J;

    /* renamed from: K */
    private final FrameLayout.LayoutParams f8261K;

    public NavigationRailMenuView(Context context) {
        super(context);
        this.f8260J = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f8261K = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    /* renamed from: o */
    private int m9976o(int i6, int i7, int i8) {
        int max = i7 / Math.max(1, i8);
        int i9 = this.f8260J;
        if (i9 == -1) {
            i9 = View.MeasureSpec.getSize(i6);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(i9, max), 0);
    }

    /* renamed from: p */
    private int m9977p(View view, int i6, int i7) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i6, i7);
        return view.getMeasuredHeight();
    }

    /* renamed from: q */
    private int m9978q(int i6, int i7, int i8, View view) {
        int m9976o = view == null ? m9976o(i6, i7, i8) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != view) {
                i9 += m9977p(childAt, i6, m9976o);
            }
        }
        return i9;
    }

    /* renamed from: r */
    private int m9979r(int i6, int i7, int i8) {
        int i9;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            i9 = m9977p(childAt, i6, m9976o(i6, i7, i8));
            i7 -= i9;
            i8--;
        } else {
            i9 = 0;
        }
        return i9 + m9978q(i6, i7, i8, childAt);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* renamed from: g */
    protected NavigationBarItemView mo8729g(Context context) {
        return new C1737a(context);
    }

    public int getItemMinimumHeight() {
        return this.f8260J;
    }

    int getMenuGravity() {
        return this.f8261K.gravity;
    }

    /* renamed from: n */
    boolean m9980n() {
        return (this.f8261K.gravity & 112) == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int i10 = i8 - i6;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i11;
                childAt.layout(0, i11, i10, measuredHeight);
                i11 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i7);
        int size2 = getMenu().m703G().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i6), View.resolveSizeAndState((size2 <= 1 || !m9943h(getLabelVisibilityMode(), size2)) ? m9978q(i6, size, size2, null) : m9979r(i6, size, size2), i7, 0));
    }

    public void setItemMinimumHeight(int i6) {
        if (this.f8260J != i6) {
            this.f8260J = i6;
            requestLayout();
        }
    }

    void setMenuGravity(int i6) {
        FrameLayout.LayoutParams layoutParams = this.f8261K;
        if (layoutParams.gravity != i6) {
            layoutParams.gravity = i6;
            setLayoutParams(layoutParams);
        }
    }
}
