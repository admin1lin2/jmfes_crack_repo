package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseMonthView extends BaseView {

    /* renamed from: A */
    MonthViewPager f9160A;

    /* renamed from: B */
    protected int f9161B;

    /* renamed from: C */
    protected int f9162C;

    /* renamed from: D */
    protected int f9163D;

    /* renamed from: E */
    protected int f9164E;

    /* renamed from: F */
    protected int f9165F;

    public BaseMonthView(Context context) {
        super(context);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: l */
    private void m11134l() {
        List<Calendar> list;
        Calendar calendar;
        this.f9165F = C1966b.m11347h(this.f9161B, this.f9162C, this.f9166c.m11399R());
        int m11352m = C1966b.m11352m(this.f9161B, this.f9162C, this.f9166c.m11399R());
        int m11346g = C1966b.m11346g(this.f9161B, this.f9162C);
        List<Calendar> m11365z = C1966b.m11365z(this.f9161B, this.f9162C, this.f9166c.m11424i(), this.f9166c.m11399R());
        this.f9180s = m11365z;
        if (m11365z.contains(this.f9166c.m11424i())) {
            list = this.f9180s;
            calendar = this.f9166c.m11424i();
        } else {
            list = this.f9180s;
            calendar = this.f9166c.f9360p0;
        }
        this.f9187z = list.indexOf(calendar);
        if (this.f9187z > 0) {
            this.f9166c.getClass();
        }
        this.f9163D = this.f9166c.m11368A() == 0 ? 6 : ((m11352m + m11346g) + this.f9165F) / 7;
        m11144a();
        invalidate();
    }

    @Override // com.haibin.calendarview.BaseView
    /* renamed from: f */
    protected void mo11135f() {
    }

    protected Calendar getIndex() {
        if (this.f9182u != 0 && this.f9181t != 0) {
            int m11418f = ((int) (this.f9184w - this.f9166c.m11418f())) / this.f9182u;
            if (m11418f >= 7) {
                m11418f = 6;
            }
            int i6 = ((((int) this.f9185x) / this.f9181t) * 7) + m11418f;
            if (i6 >= 0 && i6 < this.f9180s.size()) {
                return this.f9180s.get(i6);
            }
        }
        return null;
    }

    @Override // com.haibin.calendarview.BaseView
    /* renamed from: i */
    void mo11136i() {
        super.mo11136i();
        this.f9164E = C1966b.m11350k(this.f9161B, this.f9162C, this.f9181t, this.f9166c.m11399R(), this.f9166c.m11368A());
    }

    /* renamed from: k */
    protected final int m11137k(Calendar calendar) {
        return this.f9180s.indexOf(calendar);
    }

    /* renamed from: m */
    final void m11138m(int i6, int i7) {
        this.f9161B = i6;
        this.f9162C = i7;
        m11134l();
        this.f9164E = C1966b.m11350k(i6, i7, this.f9181t, this.f9166c.m11399R(), this.f9166c.m11368A());
    }

    /* renamed from: n */
    protected void m11139n(int i6, int i7) {
    }

    /* renamed from: o */
    protected void m11140o() {
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f9163D != 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(this.f9164E, 1073741824);
        }
        super.onMeasure(i6, i7);
    }

    /* renamed from: p */
    final void m11141p() {
        this.f9163D = C1966b.m11351l(this.f9161B, this.f9162C, this.f9166c.m11399R(), this.f9166c.m11368A());
        this.f9164E = C1966b.m11350k(this.f9161B, this.f9162C, this.f9181t, this.f9166c.m11399R(), this.f9166c.m11368A());
        invalidate();
    }

    /* renamed from: q */
    final void m11142q() {
        m11134l();
        this.f9164E = C1966b.m11350k(this.f9161B, this.f9162C, this.f9181t, this.f9166c.m11399R(), this.f9166c.m11368A());
    }

    final void setSelectedCalendar(Calendar calendar) {
        this.f9187z = this.f9180s.indexOf(calendar);
    }
}
