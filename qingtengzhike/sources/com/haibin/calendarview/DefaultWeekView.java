package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class DefaultWeekView extends WeekView {

    /* renamed from: A */
    private Paint f9237A;

    /* renamed from: B */
    private Paint f9238B;

    /* renamed from: C */
    private float f9239C;

    /* renamed from: D */
    private int f9240D;

    /* renamed from: E */
    private float f9241E;

    public DefaultWeekView(Context context) {
        super(context);
        this.f9237A = new Paint();
        this.f9238B = new Paint();
        this.f9237A.setTextSize(C1966b.m11342c(context, 8.0f));
        this.f9237A.setColor(-1);
        this.f9237A.setAntiAlias(true);
        this.f9237A.setFakeBoldText(true);
        this.f9238B.setAntiAlias(true);
        this.f9238B.setStyle(Paint.Style.FILL);
        this.f9238B.setTextAlign(Paint.Align.CENTER);
        this.f9238B.setColor(-1223853);
        this.f9238B.setFakeBoldText(true);
        this.f9239C = C1966b.m11342c(getContext(), 7.0f);
        this.f9240D = C1966b.m11342c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.f9238B.getFontMetrics();
        this.f9241E = (this.f9239C - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + C1966b.m11342c(getContext(), 1.0f);
    }

    /* renamed from: v */
    private float m11211v(String str) {
        return this.f9237A.measureText(str);
    }

    @Override // com.haibin.calendarview.WeekView
    /* renamed from: s */
    protected void mo11212s(Canvas canvas, Calendar calendar, int i6) {
        this.f9238B.setColor(calendar.getSchemeColor());
        int i7 = this.f9182u + i6;
        int i8 = this.f9240D;
        float f6 = this.f9239C;
        canvas.drawCircle((i7 - i8) - (f6 / 2.0f), i8 + f6, f6, this.f9238B);
        canvas.drawText(calendar.getScheme(), (((i6 + this.f9182u) - this.f9240D) - (this.f9239C / 2.0f)) - (m11211v(calendar.getScheme()) / 2.0f), this.f9240D + this.f9241E, this.f9237A);
    }

    @Override // com.haibin.calendarview.WeekView
    /* renamed from: t */
    protected boolean mo11213t(Canvas canvas, Calendar calendar, int i6, boolean z5) {
        this.f9174m.setStyle(Paint.Style.FILL);
        canvas.drawRect(i6 + r8, this.f9240D, (i6 + this.f9182u) - r8, this.f9181t - r8, this.f9174m);
        return true;
    }

    @Override // com.haibin.calendarview.WeekView
    /* renamed from: u */
    protected void mo11214u(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6) {
        float f6;
        String lunar;
        float f7;
        Paint paint;
        int i7 = i6 + (this.f9182u / 2);
        int i8 = (-this.f9181t) / 6;
        if (z6) {
            float f8 = i7;
            canvas.drawText(String.valueOf(calendar.getDay()), f8, this.f9183v + i8, this.f9176o);
            canvas.drawText(calendar.getLunar(), f8, this.f9183v + (this.f9181t / 10), this.f9170i);
            return;
        }
        if (z5) {
            f6 = i7;
            canvas.drawText(String.valueOf(calendar.getDay()), f6, this.f9183v + i8, calendar.isCurrentDay() ? this.f9177p : calendar.isCurrentMonth() ? this.f9175n : this.f9168g);
            lunar = calendar.getLunar();
            f7 = this.f9183v + (this.f9181t / 10);
            if (!calendar.isCurrentDay()) {
                paint = this.f9172k;
            }
            paint = this.f9178q;
        } else {
            f6 = i7;
            canvas.drawText(String.valueOf(calendar.getDay()), f6, this.f9183v + i8, calendar.isCurrentDay() ? this.f9177p : calendar.isCurrentMonth() ? this.f9167f : this.f9168g);
            lunar = calendar.getLunar();
            f7 = this.f9183v + (this.f9181t / 10);
            if (!calendar.isCurrentDay()) {
                paint = calendar.isCurrentMonth() ? this.f9169h : this.f9171j;
            }
            paint = this.f9178q;
        }
        canvas.drawText(lunar, f6, f7, paint);
    }
}
