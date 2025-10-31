package com.haibin.calendarview;

import android.content.Context;
import android.view.View;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseWeekView extends BaseView {
    public BaseWeekView(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.BaseView
    /* renamed from: f */
    protected void mo11135f() {
    }

    protected Calendar getIndex() {
        int m11418f = ((int) (this.f9184w - this.f9166c.m11418f())) / this.f9182u;
        if (m11418f >= 7) {
            m11418f = 6;
        }
        int i6 = ((((int) this.f9185x) / this.f9181t) * 7) + m11418f;
        if (i6 < 0 || i6 >= this.f9180s.size()) {
            return null;
        }
        return this.f9180s.get(i6);
    }

    /* renamed from: k */
    final int m11151k(boolean z5) {
        for (int i6 = 0; i6 < this.f9180s.size(); i6++) {
            boolean m11146d = m11146d(this.f9180s.get(i6));
            if (z5 && m11146d) {
                return i6;
            }
            if (!z5 && !m11146d) {
                return i6 - 1;
            }
        }
        return z5 ? 6 : 0;
    }

    /* renamed from: l */
    final boolean m11152l(Calendar calendar) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(this.f9166c.m11451w(), this.f9166c.m11455y() - 1, this.f9166c.m11453x());
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    /* renamed from: m */
    protected void m11153m(int i6) {
    }

    /* renamed from: n */
    protected void m11154n() {
    }

    /* renamed from: o */
    final void m11155o(Calendar calendar, boolean z5) {
        List<Calendar> list;
        if (this.f9179r == null || this.f9166c.f9358o0 == null || (list = this.f9180s) == null || list.size() == 0) {
            return;
        }
        int m11363x = C1966b.m11363x(calendar, this.f9166c.m11399R());
        if (this.f9180s.contains(this.f9166c.m11424i())) {
            m11363x = C1966b.m11363x(this.f9166c.m11424i(), this.f9166c.m11399R());
        }
        Calendar calendar2 = this.f9180s.get(m11363x);
        if (this.f9166c.m11384I() != 0) {
            if (this.f9180s.contains(this.f9166c.f9360p0)) {
                calendar2 = this.f9166c.f9360p0;
            } else {
                this.f9187z = -1;
            }
        }
        if (!m11146d(calendar2)) {
            m11363x = m11151k(m11152l(calendar2));
            calendar2 = this.f9180s.get(m11363x);
        }
        calendar2.setCurrentDay(calendar2.equals(this.f9166c.m11424i()));
        this.f9166c.f9358o0.mo11202b(calendar2, false);
        this.f9179r.m11174A(C1966b.m11361v(calendar2, this.f9166c.m11399R()));
        C1967c c1967c = this.f9166c;
        if (c1967c.f9356n0 != null && z5 && c1967c.m11384I() == 0) {
            this.f9166c.f9356n0.mo11206b(calendar2, false);
        }
        this.f9179r.m11184y();
        if (this.f9166c.m11384I() == 0) {
            this.f9187z = m11363x;
        }
        C1967c c1967c2 = this.f9166c;
        if (!c1967c2.f9323U && c1967c2.f9362q0 != null && calendar.getYear() != this.f9166c.f9362q0.getYear()) {
            this.f9166c.getClass();
        }
        this.f9166c.f9362q0 = calendar2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(this.f9181t, 1073741824));
    }

    /* renamed from: p */
    final void m11156p() {
        invalidate();
    }

    /* renamed from: q */
    final void m11157q() {
        if (this.f9180s.contains(this.f9166c.f9360p0)) {
            return;
        }
        this.f9187z = -1;
        invalidate();
    }

    /* renamed from: r */
    final void m11158r() {
        Calendar m11345f = C1966b.m11345f(this.f9166c.m11451w(), this.f9166c.m11455y(), this.f9166c.m11453x(), ((Integer) getTag()).intValue() + 1, this.f9166c.m11399R());
        setSelectedCalendar(this.f9166c.f9360p0);
        setup(m11345f);
    }

    final void setSelectedCalendar(Calendar calendar) {
        if (this.f9166c.m11384I() != 1 || calendar.equals(this.f9166c.f9360p0)) {
            this.f9187z = this.f9180s.indexOf(calendar);
        }
    }

    final void setup(Calendar calendar) {
        C1967c c1967c = this.f9166c;
        this.f9180s = C1966b.m11333A(calendar, c1967c, c1967c.m11399R());
        m11144a();
        invalidate();
    }
}
