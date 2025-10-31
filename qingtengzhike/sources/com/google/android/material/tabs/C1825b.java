package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p095n2.C3008b;

/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes.dex */
class C1825b extends C1826c {
    C1825b() {
    }

    @Override // com.google.android.material.tabs.C1826c
    /* renamed from: d */
    void mo10573d(TabLayout tabLayout, View view, View view2, float f6, Drawable drawable) {
        if (f6 >= 0.5f) {
            view = view2;
        }
        RectF m10574a = C1826c.m10574a(tabLayout, view);
        float m15245b = f6 < 0.5f ? C3008b.m15245b(1.0f, 0.0f, 0.0f, 0.5f, f6) : C3008b.m15245b(0.0f, 1.0f, 0.5f, 1.0f, f6);
        drawable.setBounds((int) m10574a.left, drawable.getBounds().top, (int) m10574a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (m15245b * 255.0f));
    }
}
