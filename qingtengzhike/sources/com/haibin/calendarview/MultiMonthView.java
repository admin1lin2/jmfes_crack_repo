package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* loaded from: classes.dex */
public abstract class MultiMonthView extends BaseMonthView {
    public MultiMonthView(Context context) {
        super(context);
    }

    /* renamed from: r */
    private void m11246r(Canvas canvas, Calendar calendar, int i6, int i7) {
        int m11418f = (i7 * this.f9182u) + this.f9166c.m11418f();
        int i8 = i6 * this.f9181t;
        m11139n(m11418f, i8);
        boolean m11247s = m11247s(calendar);
        boolean hasScheme = calendar.hasScheme();
        boolean m11249u = m11249u(calendar);
        boolean m11248t = m11248t(calendar);
        if (hasScheme) {
            if ((m11247s ? m11251w(canvas, calendar, m11418f, i8, true, m11249u, m11248t) : false) || !m11247s) {
                this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                m11250v(canvas, calendar, m11418f, i8, true);
            }
        } else if (m11247s) {
            m11251w(canvas, calendar, m11418f, i8, false, m11249u, m11248t);
        }
        m11252x(canvas, calendar, m11418f, i8, hasScheme, m11247s);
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
                    this.f9166c.getClass();
                    return;
                }
                String calendar = index.toString();
                if (this.f9166c.f9364r0.containsKey(calendar)) {
                    this.f9166c.f9364r0.remove(calendar);
                } else {
                    if (this.f9166c.f9364r0.size() >= this.f9166c.m11435o()) {
                        this.f9166c.getClass();
                        return;
                    }
                    this.f9166c.f9364r0.put(calendar, index);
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
                this.f9166c.getClass();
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
        for (int i8 = 0; i8 < this.f9163D; i8++) {
            for (int i9 = 0; i9 < 7; i9++) {
                Calendar calendar = this.f9180s.get(i7);
                if (this.f9166c.m11368A() == 1) {
                    if (i7 > this.f9180s.size() - this.f9165F) {
                        return;
                    }
                    if (!calendar.isCurrentMonth()) {
                        i7++;
                    }
                } else if (this.f9166c.m11368A() == 2 && i7 >= i6) {
                    return;
                }
                m11246r(canvas, calendar, i8, i9);
                i7++;
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    /* renamed from: s */
    protected boolean m11247s(Calendar calendar) {
        return !m11147e(calendar) && this.f9166c.f9364r0.containsKey(calendar.toString());
    }

    /* renamed from: t */
    protected final boolean m11248t(Calendar calendar) {
        Calendar m11354o = C1966b.m11354o(calendar);
        this.f9166c.m11393M0(m11354o);
        return m11247s(m11354o);
    }

    /* renamed from: u */
    protected final boolean m11249u(Calendar calendar) {
        Calendar m11355p = C1966b.m11355p(calendar);
        this.f9166c.m11393M0(m11355p);
        return m11247s(m11355p);
    }

    /* renamed from: v */
    protected abstract void m11250v(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5);

    /* renamed from: w */
    protected abstract boolean m11251w(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6, boolean z7);

    /* renamed from: x */
    protected abstract void m11252x(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6);
}
