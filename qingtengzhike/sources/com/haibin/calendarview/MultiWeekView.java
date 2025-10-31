package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* loaded from: classes.dex */
public abstract class MultiWeekView extends BaseWeekView {
    public MultiWeekView(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Calendar index;
        if (this.f9186y && (index = getIndex()) != null) {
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
            CalendarView.InterfaceC1952k interfaceC1952k = this.f9166c.f9358o0;
            if (interfaceC1952k != null) {
                interfaceC1952k.mo11202b(index, true);
            }
            if (this.f9179r != null) {
                this.f9179r.m11174A(C1966b.m11361v(index, this.f9166c.m11399R()));
            }
            this.f9166c.getClass();
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f9180s.size() == 0) {
            return;
        }
        this.f9182u = (getWidth() - (this.f9166c.m11418f() * 2)) / 7;
        m11154n();
        for (int i6 = 0; i6 < 7; i6++) {
            int m11418f = (this.f9182u * i6) + this.f9166c.m11418f();
            m11153m(m11418f);
            Calendar calendar = this.f9180s.get(i6);
            boolean m11253s = m11253s(calendar);
            boolean m11255u = m11255u(calendar);
            boolean m11254t = m11254t(calendar);
            boolean hasScheme = calendar.hasScheme();
            if (hasScheme) {
                if ((m11253s ? m11257w(canvas, calendar, m11418f, true, m11255u, m11254t) : false) || !m11253s) {
                    this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                    m11256v(canvas, calendar, m11418f, m11253s);
                }
            } else if (m11253s) {
                m11257w(canvas, calendar, m11418f, false, m11255u, m11254t);
            }
            m11258x(canvas, calendar, m11418f, hasScheme, m11253s);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    /* renamed from: s */
    protected boolean m11253s(Calendar calendar) {
        return !m11147e(calendar) && this.f9166c.f9364r0.containsKey(calendar.toString());
    }

    /* renamed from: t */
    protected final boolean m11254t(Calendar calendar) {
        Calendar m11354o = C1966b.m11354o(calendar);
        this.f9166c.m11393M0(m11354o);
        return m11253s(m11354o);
    }

    /* renamed from: u */
    protected final boolean m11255u(Calendar calendar) {
        Calendar m11355p = C1966b.m11355p(calendar);
        this.f9166c.m11393M0(m11355p);
        return m11253s(m11355p);
    }

    /* renamed from: v */
    protected abstract void m11256v(Canvas canvas, Calendar calendar, int i6, boolean z5);

    /* renamed from: w */
    protected abstract boolean m11257w(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6, boolean z7);

    /* renamed from: x */
    protected abstract void m11258x(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6);
}
