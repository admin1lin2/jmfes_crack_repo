package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.C0312m2;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.navigation.NavigationBarView;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {

    /* renamed from: j */
    private final int f8262j;

    /* renamed from: k */
    private View f8263k;

    /* renamed from: l */
    private Boolean f8264l;

    /* renamed from: m */
    private Boolean f8265m;

    /* renamed from: com.google.android.material.navigationrail.NavigationRailView$a */
    class C1736a implements C1698e0.e {
        C1736a() {
        }

        @Override // com.google.android.material.internal.C1698e0.e
        /* renamed from: a */
        public C0708i3 mo8711a(View view, C0708i3 c0708i3, C1698e0.f fVar) {
            NavigationRailView navigationRailView = NavigationRailView.this;
            if (navigationRailView.m9987p(navigationRailView.f8264l)) {
                fVar.f8071b += c0708i3.m3889f(C0708i3.m.m3944d()).f3175b;
            }
            NavigationRailView navigationRailView2 = NavigationRailView.this;
            if (navigationRailView2.m9987p(navigationRailView2.f8265m)) {
                fVar.f8073d += c0708i3.m3889f(C0708i3.m.m3944d()).f3177d;
            }
            boolean z5 = C0664b1.m3557E(view) == 1;
            int m3893j = c0708i3.m3893j();
            int m3894k = c0708i3.m3894k();
            int i6 = fVar.f8070a;
            if (z5) {
                m3893j = m3894k;
            }
            fVar.f8070a = i6 + m3893j;
            fVar.m9811a(view);
            return c0708i3;
        }
    }

    public NavigationRailView(Context context) {
        this(context, null);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.navigationRailStyle);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, C2978l.Widget_MaterialComponents_NavigationRailView);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f8264l = null;
        this.f8265m = null;
        this.f8262j = getResources().getDimensionPixelSize(C2971e.mtrl_navigation_rail_margin);
        C0312m2 m9679j = C1690a0.m9679j(getContext(), attributeSet, C2979m.NavigationRailView, i6, i7, new int[0]);
        int m1346n = m9679j.m1346n(C2979m.NavigationRailView_headerLayout, 0);
        if (m1346n != 0) {
            m9988i(m1346n);
        }
        setMenuGravity(m9679j.m1343k(C2979m.NavigationRailView_menuGravity, 49));
        int i8 = C2979m.NavigationRailView_itemMinHeight;
        if (m9679j.m1351s(i8)) {
            setItemMinimumHeight(m9679j.m1338f(i8, -1));
        }
        int i9 = C2979m.NavigationRailView_paddingTopSystemWindowInsets;
        if (m9679j.m1351s(i9)) {
            this.f8264l = Boolean.valueOf(m9679j.m1333a(i9, false));
        }
        int i10 = C2979m.NavigationRailView_paddingBottomSystemWindowInsets;
        if (m9679j.m1351s(i10)) {
            this.f8265m = Boolean.valueOf(m9679j.m1333a(i10, false));
        }
        m9679j.m1352w();
        m9984k();
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    /* renamed from: k */
    private void m9984k() {
        C1698e0.m9796d(this, new C1736a());
    }

    /* renamed from: m */
    private boolean m9985m() {
        View view = this.f8263k;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: n */
    private int m9986n(int i6) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i6) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i6;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i6), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m9987p(Boolean bool) {
        return bool != null ? bool.booleanValue() : C0664b1.m3551B(this);
    }

    public View getHeaderView() {
        return this.f8263k;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    /* renamed from: i */
    public void m9988i(int i6) {
        m9989j(LayoutInflater.from(getContext()).inflate(i6, (ViewGroup) this, false));
    }

    /* renamed from: j */
    public void m9989j(View view) {
        m9991o();
        this.f8263k = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = this.f8262j;
        addView(view, 0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavigationRailMenuView mo8735d(Context context) {
        return new NavigationRailMenuView(context);
    }

    /* renamed from: o */
    public void m9991o() {
        View view = this.f8263k;
        if (view != null) {
            removeView(view);
            this.f8263k = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i10 = 0;
        if (m9985m()) {
            int bottom = this.f8263k.getBottom() + this.f8262j;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i10 = bottom - top;
            }
        } else if (navigationRailMenuView.m9980n()) {
            i10 = this.f8262j;
        }
        if (i10 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i10, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i10);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int m9986n = m9986n(i6);
        super.onMeasure(m9986n, i7);
        if (m9985m()) {
            measureChild(getNavigationRailMenuView(), m9986n, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f8263k.getMeasuredHeight()) - this.f8262j, Integer.MIN_VALUE));
        }
    }

    public void setItemMinimumHeight(int i6) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i6);
    }

    public void setMenuGravity(int i6) {
        getNavigationRailMenuView().setMenuGravity(i6);
    }
}
