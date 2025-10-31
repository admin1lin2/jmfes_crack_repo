package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.util.C0618d;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
class C1646n extends BaseAdapter {

    /* renamed from: k */
    static final int f7705k = C1655w.m9432q().getMaximum(4);

    /* renamed from: l */
    private static final int f7706l = (C1655w.m9432q().getMaximum(5) + C1655w.m9432q().getMaximum(7)) - 1;

    /* renamed from: c */
    final Month f7707c;

    /* renamed from: f */
    final DateSelector<?> f7708f;

    /* renamed from: g */
    private Collection<Long> f7709g;

    /* renamed from: h */
    C1634b f7710h;

    /* renamed from: i */
    final CalendarConstraints f7711i;

    /* renamed from: j */
    final DayViewDecorator f7712j;

    C1646n(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f7707c = month;
        this.f7708f = dateSelector;
        this.f7711i = calendarConstraints;
        this.f7712j = dayViewDecorator;
        this.f7709g = dateSelector.mo9241h();
    }

    /* renamed from: c */
    private String m9385c(Context context, long j6) {
        return C1641i.m9341e(context, j6, m9388l(j6), m9398k(j6), m9395g(j6));
    }

    /* renamed from: f */
    private void m9386f(Context context) {
        if (this.f7710h == null) {
            this.f7710h = new C1634b(context);
        }
    }

    /* renamed from: j */
    private boolean m9387j(long j6) {
        Iterator<Long> it = this.f7708f.mo9241h().iterator();
        while (it.hasNext()) {
            if (C1655w.m9416a(j6) == C1655w.m9416a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    private boolean m9388l(long j6) {
        return C1655w.m9430o().getTimeInMillis() == j6;
    }

    /* renamed from: o */
    private void m9389o(TextView textView, long j6, int i6) {
        C1633a c1633a;
        boolean z5;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String m9385c = m9385c(context, j6);
        textView.setContentDescription(m9385c);
        boolean mo9226e = this.f7711i.m9218r().mo9226e(j6);
        if (mo9226e) {
            textView.setEnabled(true);
            boolean m9387j = m9387j(j6);
            textView.setSelected(m9387j);
            c1633a = m9387j ? this.f7710h.f7641b : m9388l(j6) ? this.f7710h.f7642c : this.f7710h.f7640a;
            z5 = m9387j;
        } else {
            textView.setEnabled(false);
            c1633a = this.f7710h.f7646g;
            z5 = false;
        }
        DayViewDecorator dayViewDecorator = this.f7712j;
        if (dayViewDecorator == null || i6 == -1) {
            c1633a.m9325d(textView);
            return;
        }
        Month month = this.f7707c;
        int i7 = month.f7607g;
        int i8 = month.f7606f;
        boolean z6 = z5;
        c1633a.m9326e(textView, dayViewDecorator.m9251f(context, i7, i8, i6, mo9226e, z6));
        Drawable m9253n = this.f7712j.m9253n(context, i7, i8, i6, mo9226e, z6);
        Drawable m9255p = this.f7712j.m9255p(context, i7, i8, i6, mo9226e, z6);
        Drawable m9254o = this.f7712j.m9254o(context, i7, i8, i6, mo9226e, z5);
        boolean z7 = z5;
        textView.setCompoundDrawables(m9253n, m9255p, m9254o, this.f7712j.m9252m(context, i7, i8, i6, mo9226e, z7));
        textView.setContentDescription(this.f7712j.m9256q(context, i7, i8, i6, mo9226e, z7, m9385c));
    }

    /* renamed from: p */
    private void m9390p(MaterialCalendarGridView materialCalendarGridView, long j6) {
        if (Month.m9288n(j6).equals(this.f7707c)) {
            int m9293r = this.f7707c.m9293r(j6);
            m9389o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m9391a(m9293r) - materialCalendarGridView.getFirstVisiblePosition()), j6, m9293r);
        }
    }

    /* renamed from: a */
    int m9391a(int i6) {
        return m9392b() + (i6 - 1);
    }

    /* renamed from: b */
    int m9392b() {
        return this.f7707c.m9291p(this.f7711i.m9220t());
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i6) {
        if (i6 < m9392b() || i6 > m9399m()) {
            return null;
        }
        return Long.valueOf(this.f7707c.m9292q(m9400n(i6)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    @Override // android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.m9386f(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = p088m2.C2975i.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.m9392b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.Month r8 = r5.f7707c
            int r2 = r8.f7609i
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.m9389o(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C1646n.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* renamed from: g */
    boolean m9395g(long j6) {
        Iterator<C0618d<Long, Long>> it = this.f7708f.mo9239d().iterator();
        while (it.hasNext()) {
            Long l6 = it.next().f3334b;
            if (l6 != null && l6.longValue() == j6) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f7706l;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6 / this.f7707c.f7608h;
    }

    /* renamed from: h */
    boolean m9396h(int i6) {
        return i6 % this.f7707c.f7608h == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* renamed from: i */
    boolean m9397i(int i6) {
        return (i6 + 1) % this.f7707c.f7608h == 0;
    }

    /* renamed from: k */
    boolean m9398k(long j6) {
        Iterator<C0618d<Long, Long>> it = this.f7708f.mo9239d().iterator();
        while (it.hasNext()) {
            Long l6 = it.next().f3333a;
            if (l6 != null && l6.longValue() == j6) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    int m9399m() {
        return (m9392b() + this.f7707c.f7609i) - 1;
    }

    /* renamed from: n */
    int m9400n(int i6) {
        return (i6 - m9392b()) + 1;
    }

    /* renamed from: q */
    public void m9401q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f7709g.iterator();
        while (it.hasNext()) {
            m9390p(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.f7708f;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.mo9241h().iterator();
            while (it2.hasNext()) {
                m9390p(materialCalendarGridView, it2.next().longValue());
            }
            this.f7709g = this.f7708f.mo9241h();
        }
    }

    /* renamed from: r */
    boolean m9402r(int i6) {
        return i6 >= m9392b() && i6 <= m9399m();
    }
}
