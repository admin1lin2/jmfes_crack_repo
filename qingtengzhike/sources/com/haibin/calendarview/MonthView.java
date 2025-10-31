package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* loaded from: classes.dex */
public abstract class MonthView extends BaseMonthView {
    public MonthView(Context context) {
        super(context);
    }

    /* renamed from: r */
    private void m11220r(Canvas canvas, Calendar calendar, int i6, int i7, int i8) {
        int m11418f = (i7 * this.f9182u) + this.f9166c.m11418f();
        int i9 = i6 * this.f9181t;
        m11139n(m11418f, i9);
        boolean z5 = i8 == this.f9187z;
        boolean hasScheme = calendar.hasScheme();
        if (hasScheme) {
            if ((z5 ? mo11209t(canvas, calendar, m11418f, i9, true) : false) || !z5) {
                this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                mo11208s(canvas, calendar, m11418f, i9);
            }
        } else if (z5) {
            mo11209t(canvas, calendar, m11418f, i9, false);
        }
        mo11210u(canvas, calendar, m11418f, i9, hasScheme, z5);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        MonthViewPager monthViewPager;
        if (this.f9186y && (index = getIndex()) != null) {
            if (this.f9166c.m11368A() != 1 || index.isCurrentMonth()) {
                if (m11147e(index)) {
                    this.f9166c.getClass();
                    throw null;
                }
                if (!m11146d(index)) {
                    CalendarView.InterfaceC1951j interfaceC1951j = this.f9166c.f9356n0;
                    if (interfaceC1951j != null) {
                        interfaceC1951j.mo11205a(index);
                        return;
                    }
                    return;
                }
                this.f9187z = this.f9180s.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.f9160A) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.f9160A.setCurrentItem(this.f9187z < 7 ? currentItem - 1 : currentItem + 1);
                }
                CalendarView.InterfaceC1952k interfaceC1952k = this.f9166c.f9358o0;
                if (interfaceC1952k != null) {
                    interfaceC1952k.mo11201a(index, true);
                }
                if (this.f9179r != null) {
                    if (index.isCurrentMonth()) {
                        this.f9179r.m11185z(this.f9180s.indexOf(index));
                    } else {
                        this.f9179r.m11174A(C1966b.m11361v(index, this.f9166c.m11399R()));
                    }
                }
                CalendarView.InterfaceC1951j interfaceC1951j2 = this.f9166c.f9356n0;
                if (interfaceC1951j2 != null) {
                    interfaceC1951j2.mo11206b(index, true);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f9163D == 0) {
            return;
        }
        this.f9182u = (getWidth() - (this.f9166c.m11418f() * 2)) / 7;
        m11140o();
        int i6 = this.f9163D * 7;
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.f9163D) {
            int i9 = i7;
            for (int i10 = 0; i10 < 7; i10++) {
                Calendar calendar = this.f9180s.get(i9);
                if (this.f9166c.m11368A() == 1) {
                    if (i9 > this.f9180s.size() - this.f9165F) {
                        return;
                    }
                    if (!calendar.isCurrentMonth()) {
                        i9++;
                    }
                } else if (this.f9166c.m11368A() == 2 && i9 >= i6) {
                    return;
                }
                m11220r(canvas, calendar, i8, i10, i9);
                i9++;
            }
            i8++;
            i7 = i9;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f9166c.getClass();
        return false;
    }

    /* renamed from: s */
    protected abstract void mo11208s(Canvas canvas, Calendar calendar, int i6, int i7);

    /* renamed from: t */
    protected abstract boolean mo11209t(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5);

    /* renamed from: u */
    protected abstract void mo11210u(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6);
}
