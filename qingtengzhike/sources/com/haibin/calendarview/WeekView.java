package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.haibin.calendarview.CalendarView;

/* loaded from: classes.dex */
public abstract class WeekView extends BaseWeekView {
    public WeekView(Context context) {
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
                CalendarView.InterfaceC1951j interfaceC1951j = this.f9166c.f9356n0;
                if (interfaceC1951j != null) {
                    interfaceC1951j.mo11205a(index);
                    return;
                }
                return;
            }
            this.f9187z = this.f9180s.indexOf(index);
            CalendarView.InterfaceC1952k interfaceC1952k = this.f9166c.f9358o0;
            if (interfaceC1952k != null) {
                interfaceC1952k.mo11202b(index, true);
            }
            if (this.f9179r != null) {
                this.f9179r.m11174A(C1966b.m11361v(index, this.f9166c.m11399R()));
            }
            CalendarView.InterfaceC1951j interfaceC1951j2 = this.f9166c.f9356n0;
            if (interfaceC1951j2 != null) {
                interfaceC1951j2.mo11206b(index, true);
            }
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
        int i6 = 0;
        while (i6 < this.f9180s.size()) {
            int m11418f = (this.f9182u * i6) + this.f9166c.m11418f();
            m11153m(m11418f);
            Calendar calendar = this.f9180s.get(i6);
            boolean z5 = i6 == this.f9187z;
            boolean hasScheme = calendar.hasScheme();
            if (hasScheme) {
                if ((z5 ? mo11213t(canvas, calendar, m11418f, true) : false) || !z5) {
                    this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                    mo11212s(canvas, calendar, m11418f);
                }
            } else if (z5) {
                mo11213t(canvas, calendar, m11418f, false);
            }
            mo11214u(canvas, calendar, m11418f, hasScheme, z5);
            i6++;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f9166c.getClass();
        return false;
    }

    /* renamed from: s */
    protected abstract void mo11212s(Canvas canvas, Calendar calendar, int i6);

    /* renamed from: t */
    protected abstract boolean mo11213t(Canvas canvas, Calendar calendar, int i6, boolean z5);

    /* renamed from: u */
    protected abstract void mo11214u(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6);
}
