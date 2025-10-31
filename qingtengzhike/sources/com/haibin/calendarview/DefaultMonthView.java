package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class DefaultMonthView extends MonthView {

    /* renamed from: G */
    private Paint f9232G;

    /* renamed from: H */
    private Paint f9233H;

    /* renamed from: I */
    private float f9234I;

    /* renamed from: J */
    private int f9235J;

    /* renamed from: K */
    private float f9236K;

    public DefaultMonthView(Context context) {
        super(context);
        this.f9232G = new Paint();
        this.f9233H = new Paint();
        this.f9232G.setTextSize(C1966b.m11342c(context, 8.0f));
        this.f9232G.setColor(-1);
        this.f9232G.setAntiAlias(true);
        this.f9232G.setFakeBoldText(true);
        this.f9233H.setAntiAlias(true);
        this.f9233H.setStyle(Paint.Style.FILL);
        this.f9233H.setTextAlign(Paint.Align.CENTER);
        this.f9233H.setColor(-1223853);
        this.f9233H.setFakeBoldText(true);
        this.f9234I = C1966b.m11342c(getContext(), 7.0f);
        this.f9235J = C1966b.m11342c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.f9233H.getFontMetrics();
        this.f9236K = (this.f9234I - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + C1966b.m11342c(getContext(), 1.0f);
    }

    /* renamed from: v */
    private float m11207v(String str) {
        return this.f9232G.measureText(str);
    }

    @Override // com.haibin.calendarview.MonthView
    /* renamed from: s */
    protected void mo11208s(Canvas canvas, Calendar calendar, int i6, int i7) {
        this.f9233H.setColor(calendar.getSchemeColor());
        int i8 = this.f9182u + i6;
        int i9 = this.f9235J;
        float f6 = this.f9234I;
        canvas.drawCircle((i8 - i9) - (f6 / 2.0f), i9 + i7 + f6, f6, this.f9233H);
        canvas.drawText(calendar.getScheme(), (((i6 + this.f9182u) - this.f9235J) - (this.f9234I / 2.0f)) - (m11207v(calendar.getScheme()) / 2.0f), i7 + this.f9235J + this.f9236K, this.f9232G);
    }

    @Override // com.haibin.calendarview.MonthView
    /* renamed from: t */
    protected boolean mo11209t(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5) {
        this.f9174m.setStyle(Paint.Style.FILL);
        int i8 = this.f9235J;
        canvas.drawRect(i6 + i8, i7 + i8, (i6 + this.f9182u) - i8, (i7 + this.f9181t) - i8, this.f9174m);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    /* renamed from: u */
    protected void mo11210u(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6) {
        float f6;
        String lunar;
        float f7;
        Paint paint;
        int i8 = i6 + (this.f9182u / 2);
        int i9 = i7 - (this.f9181t / 6);
        if (z6) {
            float f8 = i8;
            canvas.drawText(String.valueOf(calendar.getDay()), f8, this.f9183v + i9, this.f9176o);
            canvas.drawText(calendar.getLunar(), f8, this.f9183v + i7 + (this.f9181t / 10), this.f9170i);
            return;
        }
        if (z5) {
            f6 = i8;
            canvas.drawText(String.valueOf(calendar.getDay()), f6, this.f9183v + i9, calendar.isCurrentDay() ? this.f9177p : calendar.isCurrentMonth() ? this.f9175n : this.f9168g);
            lunar = calendar.getLunar();
            f7 = this.f9183v + i7 + (this.f9181t / 10);
            if (!calendar.isCurrentDay()) {
                paint = this.f9172k;
            }
            paint = this.f9178q;
        } else {
            f6 = i8;
            canvas.drawText(String.valueOf(calendar.getDay()), f6, this.f9183v + i9, calendar.isCurrentDay() ? this.f9177p : calendar.isCurrentMonth() ? this.f9167f : this.f9168g);
            lunar = calendar.getLunar();
            f7 = this.f9183v + i7 + (this.f9181t / 10);
            if (!calendar.isCurrentDay()) {
                paint = calendar.isCurrentMonth() ? this.f9169h : this.f9171j;
            }
            paint = this.f9178q;
        }
        canvas.drawText(lunar, f6, f7, paint);
    }
}
