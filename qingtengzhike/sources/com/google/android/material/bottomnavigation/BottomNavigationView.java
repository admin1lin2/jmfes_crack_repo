package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.C0312m2;
import androidx.core.content.C0502a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import p088m2.C2969c;
import p088m2.C2970d;
import p088m2.C2971e;
import p088m2.C2978l;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class BottomNavigationView extends NavigationBarView {

    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$a */
    class C1563a implements C1698e0.e {
        C1563a() {
        }

        @Override // com.google.android.material.internal.C1698e0.e
        /* renamed from: a */
        public C0708i3 mo8711a(View view, C0708i3 c0708i3, C1698e0.f fVar) {
            fVar.f8073d += c0708i3.m3892i();
            boolean z5 = C0664b1.m3557E(view) == 1;
            int m3893j = c0708i3.m3893j();
            int m3894k = c0708i3.m3894k();
            fVar.f8070a += z5 ? m3894k : m3893j;
            int i6 = fVar.f8072c;
            if (!z5) {
                m3893j = m3894k;
            }
            fVar.f8072c = i6 + m3893j;
            fVar.m9811a(view);
            return c0708i3;
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$b */
    public interface InterfaceC1564b extends NavigationBarView.InterfaceC1729b {
    }

    @Deprecated
    /* renamed from: com.google.android.material.bottomnavigation.BottomNavigationView$c */
    public interface InterfaceC1565c extends NavigationBarView.InterfaceC1730c {
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.bottomNavigationStyle);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, C2978l.Widget_Design_BottomNavigationView);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        Context context2 = getContext();
        C0312m2 m9679j = C1690a0.m9679j(context2, attributeSet, C2979m.BottomNavigationView, i6, i7, new int[0]);
        setItemHorizontalTranslationEnabled(m9679j.m1333a(C2979m.BottomNavigationView_itemHorizontalTranslationEnabled, true));
        int i8 = C2979m.BottomNavigationView_android_minHeight;
        if (m9679j.m1351s(i8)) {
            setMinimumHeight(m9679j.m1338f(i8, 0));
        }
        if (m9679j.m1333a(C2979m.BottomNavigationView_compatShadowEnabled, true) && m8734i()) {
            m8731f(context2);
        }
        m9679j.m1352w();
        m8732g();
    }

    /* renamed from: f */
    private void m8731f(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C0502a.m2897b(context, C2970d.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(C2971e.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    /* renamed from: g */
    private void m8732g() {
        C1698e0.m9796d(this, new C1563a());
    }

    /* renamed from: h */
    private int m8733h(int i6) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i6) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i6;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i6), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    /* renamed from: i */
    private boolean m8734i() {
        return false;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: d */
    protected NavigationBarMenuView mo8735d(Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, m8733h(i7));
    }

    public void setItemHorizontalTranslationEnabled(boolean z5) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.m8730n() != z5) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z5);
            getPresenter().mo636g(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(InterfaceC1564b interfaceC1564b) {
        setOnItemReselectedListener(interfaceC1564b);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(InterfaceC1565c interfaceC1565c) {
        setOnItemSelectedListener(interfaceC1565c);
    }
}
