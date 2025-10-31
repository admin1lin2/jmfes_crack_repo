package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p095n2.C3008b;

/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
class C1824a extends C1826c {
    C1824a() {
    }

    /* renamed from: e */
    private static float m10571e(float f6) {
        return (float) (1.0d - Math.cos((f6 * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    private static float m10572f(float f6) {
        return (float) Math.sin((f6 * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.C1826c
    /* renamed from: d */
    void mo10573d(TabLayout tabLayout, View view, View view2, float f6, Drawable drawable) {
        float m10572f;
        float m10571e;
        RectF m10574a = C1826c.m10574a(tabLayout, view);
        RectF m10574a2 = C1826c.m10574a(tabLayout, view2);
        if (m10574a.left < m10574a2.left) {
            m10572f = m10571e(f6);
            m10571e = m10572f(f6);
        } else {
            m10572f = m10572f(f6);
            m10571e = m10571e(f6);
        }
        drawable.setBounds(C3008b.m15246c((int) m10574a.left, (int) m10574a2.left, m10572f), drawable.getBounds().top, C3008b.m15246c((int) m10574a.right, (int) m10574a2.right, m10571e), drawable.getBounds().bottom);
    }
}
