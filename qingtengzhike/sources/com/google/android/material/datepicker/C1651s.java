package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.s */
/* loaded from: classes.dex */
class C1651s {

    /* renamed from: c */
    private static final C1651s f7724c = new C1651s(null, null);

    /* renamed from: a */
    private final Long f7725a;

    /* renamed from: b */
    private final TimeZone f7726b;

    private C1651s(Long l6, TimeZone timeZone) {
        this.f7725a = l6;
        this.f7726b = timeZone;
    }

    /* renamed from: c */
    static C1651s m9410c() {
        return f7724c;
    }

    /* renamed from: a */
    Calendar m9411a() {
        return m9412b(this.f7726b);
    }

    /* renamed from: b */
    Calendar m9412b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l6 = this.f7725a;
        if (l6 != null) {
            calendar.setTimeInMillis(l6.longValue());
        }
        return calendar;
    }
}
