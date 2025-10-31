package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.tabs.TabLayout;
import p095n2.C3008b;

/* renamed from: com.google.android.material.tabs.c */
/* loaded from: classes.dex */
class C1826c {
    C1826c() {
    }

    /* renamed from: a */
    static RectF m10574a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.m10496C() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m10575b((TabLayout.TabView) view, 24);
    }

    /* renamed from: b */
    static RectF m10575b(TabLayout.TabView tabView, int i6) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int m9797e = (int) C1698e0.m9797e(tabView.getContext(), i6);
        if (contentWidth < m9797e) {
            contentWidth = m9797e;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i7 = contentWidth / 2;
        return new RectF(left - i7, top - (contentHeight / 2), i7 + left, top + (left / 2));
    }

    /* renamed from: c */
    void m10576c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF m10574a = m10574a(tabLayout, view);
        drawable.setBounds((int) m10574a.left, drawable.getBounds().top, (int) m10574a.right, drawable.getBounds().bottom);
    }

    /* renamed from: d */
    void mo10573d(TabLayout tabLayout, View view, View view2, float f6, Drawable drawable) {
        RectF m10574a = m10574a(tabLayout, view);
        RectF m10574a2 = m10574a(tabLayout, view2);
        drawable.setBounds(C3008b.m15246c((int) m10574a.left, (int) m10574a2.left, f6), drawable.getBounds().top, C3008b.m15246c((int) m10574a.right, (int) m10574a2.right, f6), drawable.getBounds().bottom);
    }
}
