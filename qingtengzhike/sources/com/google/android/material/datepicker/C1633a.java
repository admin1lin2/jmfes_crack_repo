package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import p004a3.C0014d;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2979m;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes.dex */
final class C1633a {

    /* renamed from: a */
    private final Rect f7634a;

    /* renamed from: b */
    private final ColorStateList f7635b;

    /* renamed from: c */
    private final ColorStateList f7636c;

    /* renamed from: d */
    private final ColorStateList f7637d;

    /* renamed from: e */
    private final int f7638e;

    /* renamed from: f */
    private final C2370m f7639f;

    private C1633a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i6, C2370m c2370m, Rect rect) {
        C0622h.m3358c(rect.left);
        C0622h.m3358c(rect.top);
        C0622h.m3358c(rect.right);
        C0622h.m3358c(rect.bottom);
        this.f7634a = rect;
        this.f7635b = colorStateList2;
        this.f7636c = colorStateList;
        this.f7637d = colorStateList3;
        this.f7638e = i6;
        this.f7639f = c2370m;
    }

    /* renamed from: a */
    static C1633a m9322a(Context context, int i6) {
        C0622h.m3356a(i6 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C2979m.MaterialCalendarItem);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(C2979m.MaterialCalendarItem_android_insetLeft, 0), obtainStyledAttributes.getDimensionPixelOffset(C2979m.MaterialCalendarItem_android_insetTop, 0), obtainStyledAttributes.getDimensionPixelOffset(C2979m.MaterialCalendarItem_android_insetRight, 0), obtainStyledAttributes.getDimensionPixelOffset(C2979m.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList m102a = C0014d.m102a(context, obtainStyledAttributes, C2979m.MaterialCalendarItem_itemFillColor);
        ColorStateList m102a2 = C0014d.m102a(context, obtainStyledAttributes, C2979m.MaterialCalendarItem_itemTextColor);
        ColorStateList m102a3 = C0014d.m102a(context, obtainStyledAttributes, C2979m.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2979m.MaterialCalendarItem_itemStrokeWidth, 0);
        C2370m m12863m = C2370m.m12816b(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendarItem_itemShapeAppearance, 0), obtainStyledAttributes.getResourceId(C2979m.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m12863m();
        obtainStyledAttributes.recycle();
        return new C1633a(m102a, m102a2, m102a3, dimensionPixelSize, m12863m, rect);
    }

    /* renamed from: b */
    int m9323b() {
        return this.f7634a.bottom;
    }

    /* renamed from: c */
    int m9324c() {
        return this.f7634a.top;
    }

    /* renamed from: d */
    void m9325d(TextView textView) {
        m9326e(textView, null);
    }

    /* renamed from: e */
    void m9326e(TextView textView, ColorStateList colorStateList) {
        C2365h c2365h = new C2365h();
        C2365h c2365h2 = new C2365h();
        c2365h.setShapeAppearanceModel(this.f7639f);
        c2365h2.setShapeAppearanceModel(this.f7639f);
        if (colorStateList == null) {
            colorStateList = this.f7636c;
        }
        c2365h.m12783b0(colorStateList);
        c2365h.m12793k0(this.f7638e, this.f7637d);
        textView.setTextColor(this.f7635b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f7635b.withAlpha(30), c2365h, c2365h2);
        Rect rect = this.f7634a;
        C0664b1.m3646y0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
