package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p004a3.C0012b;
import p004a3.C0014d;
import p088m2.C2969c;
import p088m2.C2979m;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes.dex */
final class C1634b {

    /* renamed from: a */
    final C1633a f7640a;

    /* renamed from: b */
    final C1633a f7641b;

    /* renamed from: c */
    final C1633a f7642c;

    /* renamed from: d */
    final C1633a f7643d;

    /* renamed from: e */
    final C1633a f7644e;

    /* renamed from: f */
    final C1633a f7645f;

    /* renamed from: g */
    final C1633a f7646g;

    /* renamed from: h */
    final Paint f7647h;

    C1634b(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0012b.m98d(context, C2969c.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()), C2979m.MaterialCalendar);
        this.f7640a = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_dayStyle, 0));
        this.f7646g = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_dayInvalidStyle, 0));
        this.f7641b = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_daySelectedStyle, 0));
        this.f7642c = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList m102a = C0014d.m102a(context, obtainStyledAttributes, C2979m.MaterialCalendar_rangeFillColor);
        this.f7643d = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_yearStyle, 0));
        this.f7644e = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_yearSelectedStyle, 0));
        this.f7645f = C1633a.m9322a(context, obtainStyledAttributes.getResourceId(C2979m.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f7647h = paint;
        paint.setColor(m102a.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
