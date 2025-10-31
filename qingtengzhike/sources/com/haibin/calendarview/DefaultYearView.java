package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public class DefaultYearView extends YearView {

    /* renamed from: D */
    private int f9242D;

    public DefaultYearView(Context context) {
        super(context);
        this.f9242D = C1966b.m11342c(context, 3.0f);
    }

    @Override // com.haibin.calendarview.YearView
    /* renamed from: g */
    protected void mo11215g(Canvas canvas, int i6, int i7, int i8, int i9, int i10, int i11) {
        canvas.drawText(getContext().getResources().getStringArray(C1970f.month_string_array)[i7 - 1], (i8 + (this.f9287v / 2)) - this.f9242D, i9 + this.f9289x, this.f9283r);
    }

    @Override // com.haibin.calendarview.YearView
    /* renamed from: i */
    protected void mo11216i(Canvas canvas, Calendar calendar, int i6, int i7) {
    }

    @Override // com.haibin.calendarview.YearView
    /* renamed from: j */
    protected boolean mo11217j(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5) {
        return false;
    }

    @Override // com.haibin.calendarview.YearView
    /* renamed from: k */
    protected void mo11218k(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6) {
        Paint paint;
        float f6 = this.f9288w + i7;
        int i8 = i6 + (this.f9287v / 2);
        if (z6) {
            canvas.drawText(String.valueOf(calendar.getDay()), i8, f6, z5 ? this.f9279n : this.f9280o);
            return;
        }
        String valueOf = String.valueOf(calendar.getDay());
        float f7 = i8;
        if (z5) {
            if (!calendar.isCurrentDay()) {
                if (calendar.isCurrentMonth()) {
                    paint = this.f9279n;
                }
                paint = this.f9272g;
            }
            paint = this.f9281p;
        } else {
            if (!calendar.isCurrentDay()) {
                if (calendar.isCurrentMonth()) {
                    paint = this.f9271f;
                }
                paint = this.f9272g;
            }
            paint = this.f9281p;
        }
        canvas.drawText(valueOf, f7, f6, paint);
    }

    @Override // com.haibin.calendarview.YearView
    /* renamed from: m */
    protected void mo11219m(Canvas canvas, int i6, int i7, int i8, int i9, int i10) {
        canvas.drawText(getContext().getResources().getStringArray(C1970f.year_view_week_string_array)[i6], i7 + (i9 / 2), i8 + this.f9290y, this.f9284s);
    }
}
