package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C0168g;
import androidx.core.view.C0664b1;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import java.util.ArrayList;
import java.util.List;
import p088m2.C2971e;

/* loaded from: classes.dex */
public class BottomNavigationMenuView extends NavigationBarMenuView {

    /* renamed from: J */
    private final int f7199J;

    /* renamed from: K */
    private final int f7200K;

    /* renamed from: L */
    private final int f7201L;

    /* renamed from: M */
    private final int f7202M;

    /* renamed from: N */
    private boolean f7203N;

    /* renamed from: O */
    private final List<Integer> f7204O;

    public BottomNavigationMenuView(Context context) {
        super(context);
        this.f7204O = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f7199J = resources.getDimensionPixelSize(C2971e.design_bottom_navigation_item_max_width);
        this.f7200K = resources.getDimensionPixelSize(C2971e.design_bottom_navigation_item_min_width);
        this.f7201L = resources.getDimensionPixelSize(C2971e.design_bottom_navigation_active_item_max_width);
        this.f7202M = resources.getDimensionPixelSize(C2971e.design_bottom_navigation_active_item_min_width);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* renamed from: g */
    protected NavigationBarItemView mo8729g(Context context) {
        return new BottomNavigationItemView(context);
    }

    /* renamed from: n */
    public boolean m8730n() {
        return this.f7203N;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                if (C0664b1.m3557E(this) == 1) {
                    int i14 = i10 - i12;
                    childAt.layout(i14 - childAt.getMeasuredWidth(), 0, i14, i11);
                } else {
                    childAt.layout(i12, 0, childAt.getMeasuredWidth() + i12, i11);
                }
                i12 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        C0168g menu = getMenu();
        int size = View.MeasureSpec.getSize(i6);
        int size2 = menu.m703G().size();
        int childCount = getChildCount();
        this.f7204O.clear();
        int size3 = View.MeasureSpec.getSize(i7);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        if (m9943h(getLabelVisibilityMode(), size2) && m8730n()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int i10 = this.f7202M;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f7201L, Integer.MIN_VALUE), makeMeasureSpec);
                i10 = Math.max(i10, childAt.getMeasuredWidth());
            }
            int i11 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min = Math.min(size - (this.f7200K * i11), Math.min(i10, this.f7201L));
            int i12 = size - min;
            int min2 = Math.min(i12 / (i11 != 0 ? i11 : 1), this.f7199J);
            int i13 = i12 - (i11 * min2);
            int i14 = 0;
            while (i14 < childCount) {
                if (getChildAt(i14).getVisibility() != 8) {
                    i9 = i14 == getSelectedItemPosition() ? min : min2;
                    if (i13 > 0) {
                        i9++;
                        i13--;
                    }
                } else {
                    i9 = 0;
                }
                this.f7204O.add(Integer.valueOf(i9));
                i14++;
            }
        } else {
            int min3 = Math.min(size / (size2 != 0 ? size2 : 1), this.f7201L);
            int i15 = size - (size2 * min3);
            for (int i16 = 0; i16 < childCount; i16++) {
                if (getChildAt(i16).getVisibility() == 8) {
                    i8 = 0;
                } else if (i15 > 0) {
                    i8 = min3 + 1;
                    i15--;
                } else {
                    i8 = min3;
                }
                this.f7204O.add(Integer.valueOf(i8));
            }
        }
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.f7204O.get(i18).intValue(), 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i17 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(i17, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z5) {
        this.f7203N = z5;
    }
}
