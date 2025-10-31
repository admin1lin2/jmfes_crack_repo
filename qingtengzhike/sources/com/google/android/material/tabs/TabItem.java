package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.C0312m2;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: c */
    public final CharSequence f8658c;

    /* renamed from: f */
    public final Drawable f8659f;

    /* renamed from: g */
    public final int f8660g;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0312m2 m1331u = C0312m2.m1331u(context, attributeSet, C2979m.TabItem);
        this.f8658c = m1331u.m1348p(C2979m.TabItem_android_text);
        this.f8659f = m1331u.m1339g(C2979m.TabItem_android_icon);
        this.f8660g = m1331u.m1346n(C2979m.TabItem_android_layout, 0);
        m1331u.m1352w();
    }
}
