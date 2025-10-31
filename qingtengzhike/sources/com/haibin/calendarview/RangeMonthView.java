package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes.dex */
public abstract class RangeMonthView extends BaseMonthView {
    public RangeMonthView(Context context) {
        super(context);
    }

    /* renamed from: r */
    private void m11259r(Canvas canvas, Calendar calendar, int i6, int i7) {
        int m11418f = (i7 * this.f9182u) + this.f9166c.m11418f();
        int i8 = i6 * this.f9181t;
        m11139n(m11418f, i8);
        boolean m11260s = m11260s(calendar);
        boolean hasScheme = calendar.hasScheme();
        boolean m11262u = m11262u(calendar);
        boolean m11261t = m11261t(calendar);
        if (hasScheme) {
            if ((m11260s ? m11264w(canvas, calendar, m11418f, i8, true, m11262u, m11261t) : false) || !m11260s) {
                this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                m11263v(canvas, calendar, m11418f, i8, true);
            }
        } else if (m11260s) {
            m11264w(canvas, calendar, m11418f, i8, false, m11262u, m11261t);
        }
        m11265x(canvas, calendar, m11418f, i8, hasScheme, m11260s);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.RangeMonthView.onClick(android.view.View):void");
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
                m11259r(canvas, calendar, i8, i9);
                i7++;
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    /* renamed from: s */
    protected boolean m11260s(Calendar calendar) {
        if (this.f9166c.f9368t0 == null || m11147e(calendar)) {
            return false;
        }
        C1967c c1967c = this.f9166c;
        Calendar calendar2 = c1967c.f9370u0;
        Calendar calendar3 = c1967c.f9368t0;
        return calendar2 == null ? calendar.compareTo(calendar3) == 0 : calendar.compareTo(calendar3) >= 0 && calendar.compareTo(this.f9166c.f9370u0) <= 0;
    }

    /* renamed from: t */
    protected final boolean m11261t(Calendar calendar) {
        Calendar m11354o = C1966b.m11354o(calendar);
        this.f9166c.m11393M0(m11354o);
        return this.f9166c.f9368t0 != null && m11260s(m11354o);
    }

    /* renamed from: u */
    protected final boolean m11262u(Calendar calendar) {
        Calendar m11355p = C1966b.m11355p(calendar);
        this.f9166c.m11393M0(m11355p);
        return this.f9166c.f9368t0 != null && m11260s(m11355p);
    }

    /* renamed from: v */
    protected abstract void m11263v(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5);

    /* renamed from: w */
    protected abstract boolean m11264w(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6, boolean z7);

    /* renamed from: x */
    protected abstract void m11265x(Canvas canvas, Calendar calendar, int i6, int i7, boolean z5, boolean z6);
}
