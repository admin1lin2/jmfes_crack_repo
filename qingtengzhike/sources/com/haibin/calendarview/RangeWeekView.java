package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes.dex */
public abstract class RangeWeekView extends BaseWeekView {
    public RangeWeekView(Context context) {
        super(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r7) {
        /*
            r6 = this;
            boolean r7 = r6.f9186y
            if (r7 != 0) goto L5
            return
        L5:
            com.haibin.calendarview.Calendar r7 = r6.getIndex()
            if (r7 != 0) goto Lc
            return
        Lc:
            boolean r0 = r6.m11147e(r7)
            r1 = 0
            if (r0 != 0) goto Lc4
            boolean r0 = r6.m11146d(r7)
            if (r0 != 0) goto L1f
            com.haibin.calendarview.c r7 = r6.f9166c
            r7.getClass()
            return
        L1f:
            com.haibin.calendarview.c r0 = r6.f9166c
            com.haibin.calendarview.Calendar r2 = r0.f9368t0
            r3 = -1
            r4 = 1
            if (r2 == 0) goto L67
            com.haibin.calendarview.Calendar r0 = r0.f9370u0
            if (r0 != 0) goto L67
            int r0 = com.haibin.calendarview.C1966b.m11341b(r7, r2)
            if (r0 < 0) goto L48
            com.haibin.calendarview.c r2 = r6.f9166c
            int r2 = r2.m11449v()
            if (r2 == r3) goto L48
            com.haibin.calendarview.c r2 = r6.f9166c
            int r2 = r2.m11449v()
            int r0 = r0 + r4
            if (r2 <= r0) goto L48
            com.haibin.calendarview.c r7 = r6.f9166c
            r7.getClass()
            return
        L48:
            com.haibin.calendarview.c r0 = r6.f9166c
            int r0 = r0.m11439q()
            if (r0 == r3) goto L67
            com.haibin.calendarview.c r0 = r6.f9166c
            int r0 = r0.m11439q()
            com.haibin.calendarview.c r2 = r6.f9166c
            com.haibin.calendarview.Calendar r2 = r2.f9368t0
            int r2 = com.haibin.calendarview.C1966b.m11341b(r7, r2)
            int r2 = r2 + r4
            if (r0 >= r2) goto L67
            com.haibin.calendarview.c r7 = r6.f9166c
            r7.getClass()
            return
        L67:
            com.haibin.calendarview.c r0 = r6.f9166c
            com.haibin.calendarview.Calendar r2 = r0.f9368t0
            if (r2 == 0) goto L93
            com.haibin.calendarview.Calendar r5 = r0.f9370u0
            if (r5 == 0) goto L72
            goto L93
        L72:
            int r0 = r7.compareTo(r2)
            com.haibin.calendarview.c r2 = r6.f9166c
            int r2 = r2.m11449v()
            if (r2 != r3) goto L81
            if (r0 > 0) goto L81
            goto L83
        L81:
            if (r0 >= 0) goto L86
        L83:
            com.haibin.calendarview.c r0 = r6.f9166c
            goto L93
        L86:
            if (r0 != 0) goto L8e
            com.haibin.calendarview.c r0 = r6.f9166c
            int r0 = r0.m11449v()
        L8e:
            com.haibin.calendarview.c r0 = r6.f9166c
            r0.f9370u0 = r7
            goto L97
        L93:
            r0.f9368t0 = r7
            r0.f9370u0 = r1
        L97:
            java.util.List<com.haibin.calendarview.Calendar> r0 = r6.f9180s
            int r0 = r0.indexOf(r7)
            r6.f9187z = r0
            com.haibin.calendarview.c r0 = r6.f9166c
            com.haibin.calendarview.CalendarView$k r0 = r0.f9358o0
            if (r0 == 0) goto La8
            r0.mo11202b(r7, r4)
        La8:
            com.haibin.calendarview.CalendarLayout r0 = r6.f9179r
            if (r0 == 0) goto Lbb
            com.haibin.calendarview.c r0 = r6.f9166c
            int r0 = r0.m11399R()
            int r7 = com.haibin.calendarview.C1966b.m11361v(r7, r0)
            com.haibin.calendarview.CalendarLayout r0 = r6.f9179r
            r0.m11174A(r7)
        Lbb:
            com.haibin.calendarview.c r7 = r6.f9166c
            r7.getClass()
            r6.invalidate()
            return
        Lc4:
            com.haibin.calendarview.c r7 = r6.f9166c
            r7.getClass()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.RangeWeekView.onClick(android.view.View):void");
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
            boolean m11266s = m11266s(calendar);
            boolean m11268u = m11268u(calendar);
            boolean m11267t = m11267t(calendar);
            boolean hasScheme = calendar.hasScheme();
            if (hasScheme) {
                if ((m11266s ? m11270w(canvas, calendar, m11418f, true, m11268u, m11267t) : false) || !m11266s) {
                    this.f9173l.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f9166c.m11380G());
                    m11269v(canvas, calendar, m11418f, m11266s);
                }
            } else if (m11266s) {
                m11270w(canvas, calendar, m11418f, false, m11268u, m11267t);
            }
            m11271x(canvas, calendar, m11418f, hasScheme, m11266s);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    /* renamed from: s */
    protected boolean m11266s(Calendar calendar) {
        if (this.f9166c.f9368t0 == null || m11147e(calendar)) {
            return false;
        }
        C1967c c1967c = this.f9166c;
        Calendar calendar2 = c1967c.f9370u0;
        Calendar calendar3 = c1967c.f9368t0;
        return calendar2 == null ? calendar.compareTo(calendar3) == 0 : calendar.compareTo(calendar3) >= 0 && calendar.compareTo(this.f9166c.f9370u0) <= 0;
    }

    /* renamed from: t */
    protected final boolean m11267t(Calendar calendar) {
        Calendar m11354o = C1966b.m11354o(calendar);
        this.f9166c.m11393M0(m11354o);
        return this.f9166c.f9368t0 != null && m11266s(m11354o);
    }

    /* renamed from: u */
    protected final boolean m11268u(Calendar calendar) {
        Calendar m11355p = C1966b.m11355p(calendar);
        this.f9166c.m11393M0(m11355p);
        return this.f9166c.f9368t0 != null && m11266s(m11355p);
    }

    /* renamed from: v */
    protected abstract void m11269v(Canvas canvas, Calendar calendar, int i6, boolean z5);

    /* renamed from: w */
    protected abstract boolean m11270w(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6, boolean z7);

    /* renamed from: x */
    protected abstract void m11271x(Canvas canvas, Calendar calendar, int i6, boolean z5, boolean z6);
}
