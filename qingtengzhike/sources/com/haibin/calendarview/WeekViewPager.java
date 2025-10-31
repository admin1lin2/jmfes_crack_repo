package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.AbstractC1266a;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.CalendarView;
import java.util.List;

/* loaded from: classes.dex */
public final class WeekViewPager extends ViewPager {

    /* renamed from: o0 */
    private boolean f9256o0;

    /* renamed from: p0 */
    private int f9257p0;

    /* renamed from: q0 */
    private C1967c f9258q0;

    /* renamed from: r0 */
    CalendarLayout f9259r0;

    /* renamed from: s0 */
    private boolean f9260s0;

    /* renamed from: com.haibin.calendarview.WeekViewPager$a */
    class C1960a implements ViewPager.InterfaceC1262i {
        C1960a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: a */
        public void mo7149a(int i6, float f6, int i7) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: b */
        public void mo7150b(int i6) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: c */
        public void mo7151c(int i6) {
            BaseWeekView baseWeekView;
            if (WeekViewPager.this.getVisibility() == 0 && !WeekViewPager.this.f9260s0 && (baseWeekView = (BaseWeekView) WeekViewPager.this.findViewWithTag(Integer.valueOf(i6))) != null) {
                baseWeekView.m11155o(WeekViewPager.this.f9258q0.m11384I() != 0 ? WeekViewPager.this.f9258q0.f9362q0 : WeekViewPager.this.f9258q0.f9360p0, !WeekViewPager.this.f9260s0);
                WeekViewPager.this.f9258q0.getClass();
            }
            WeekViewPager.this.f9260s0 = false;
        }
    }

    /* renamed from: com.haibin.calendarview.WeekViewPager$b */
    private class C1961b extends AbstractC1266a {
        private C1961b() {
        }

        /* synthetic */ C1961b(WeekViewPager weekViewPager, C1960a c1960a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: b */
        public void mo7203b(ViewGroup viewGroup, int i6, Object obj) {
            BaseWeekView baseWeekView = (BaseWeekView) obj;
            baseWeekView.mo11135f();
            viewGroup.removeView(baseWeekView);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: e */
        public int mo7206e() {
            return WeekViewPager.this.f9257p0;
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: f */
        public int mo7207f(Object obj) {
            if (WeekViewPager.this.f9256o0) {
                return -2;
            }
            return super.mo7207f(obj);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: j */
        public Object mo7211j(ViewGroup viewGroup, int i6) {
            Calendar m11345f = C1966b.m11345f(WeekViewPager.this.f9258q0.m11451w(), WeekViewPager.this.f9258q0.m11455y(), WeekViewPager.this.f9258q0.m11453x(), i6 + 1, WeekViewPager.this.f9258q0.m11399R());
            try {
                BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.f9258q0.m11402U().getConstructor(Context.class).newInstance(WeekViewPager.this.getContext());
                WeekViewPager weekViewPager = WeekViewPager.this;
                baseWeekView.f9179r = weekViewPager.f9259r0;
                baseWeekView.setup(weekViewPager.f9258q0);
                baseWeekView.setup(m11345f);
                baseWeekView.setTag(Integer.valueOf(i6));
                baseWeekView.setSelectedCalendar(WeekViewPager.this.f9258q0.f9360p0);
                viewGroup.addView(baseWeekView);
                return baseWeekView;
            } catch (Exception e6) {
                e6.printStackTrace();
                return new DefaultWeekView(WeekViewPager.this.getContext());
            }
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: k */
        public boolean mo7212k(View view, Object obj) {
            return view.equals(obj);
        }
    }

    public WeekViewPager(Context context) {
        this(context, null);
    }

    public WeekViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9260s0 = false;
    }

    /* renamed from: Y */
    private void m11280Y() {
        this.f9257p0 = C1966b.m11358s(this.f9258q0.m11451w(), this.f9258q0.m11455y(), this.f9258q0.m11453x(), this.f9258q0.m11441r(), this.f9258q0.m11445t(), this.f9258q0.m11443s(), this.f9258q0.m11399R());
        setAdapter(new C1961b(this, null));
        m7184c(new C1960a());
    }

    /* renamed from: Z */
    private void m11281Z() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().m7213l();
    }

    /* renamed from: W */
    final void m11282W() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i6);
            baseWeekView.f9187z = -1;
            baseWeekView.invalidate();
        }
    }

    /* renamed from: X */
    final void m11283X() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseWeekView) getChildAt(i6)).invalidate();
        }
    }

    /* renamed from: a0 */
    void m11284a0() {
        this.f9257p0 = C1966b.m11358s(this.f9258q0.m11451w(), this.f9258q0.m11455y(), this.f9258q0.m11453x(), this.f9258q0.m11441r(), this.f9258q0.m11445t(), this.f9258q0.m11443s(), this.f9258q0.m11399R());
        m11281Z();
    }

    /* renamed from: b0 */
    void m11285b0(int i6, int i7, int i8, boolean z5, boolean z6) {
        this.f9260s0 = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setCurrentDay(calendar.equals(this.f9258q0.m11424i()));
        C1968d.m11469l(calendar);
        C1967c c1967c = this.f9258q0;
        c1967c.f9362q0 = calendar;
        c1967c.f9360p0 = calendar;
        c1967c.m11395N0();
        m11291h0(calendar, z5);
        CalendarView.InterfaceC1952k interfaceC1952k = this.f9258q0.f9358o0;
        if (interfaceC1952k != null) {
            interfaceC1952k.mo11202b(calendar, false);
        }
        CalendarView.InterfaceC1951j interfaceC1951j = this.f9258q0.f9356n0;
        if (interfaceC1951j != null && z6) {
            interfaceC1951j.mo11206b(calendar, false);
        }
        this.f9259r0.m11174A(C1966b.m11361v(calendar, this.f9258q0.m11399R()));
    }

    /* renamed from: c0 */
    void m11286c0() {
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(this.f9258q0.f9360p0);
            baseWeekView.invalidate();
        }
    }

    /* renamed from: d0 */
    final void m11287d0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i6);
            baseWeekView.mo11136i();
            baseWeekView.requestLayout();
        }
    }

    /* renamed from: e0 */
    void m11288e0() {
        this.f9256o0 = true;
        m11284a0();
        this.f9256o0 = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f9260s0 = true;
        Calendar calendar = this.f9258q0.f9360p0;
        m11291h0(calendar, false);
        CalendarView.InterfaceC1952k interfaceC1952k = this.f9258q0.f9358o0;
        if (interfaceC1952k != null) {
            interfaceC1952k.mo11202b(calendar, false);
        }
        CalendarView.InterfaceC1951j interfaceC1951j = this.f9258q0.f9356n0;
        if (interfaceC1951j != null) {
            interfaceC1951j.mo11206b(calendar, false);
        }
        this.f9259r0.m11174A(C1966b.m11361v(calendar, this.f9258q0.m11399R()));
    }

    /* renamed from: f0 */
    void m11289f0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseWeekView) getChildAt(i6)).m11149h();
        }
    }

    /* renamed from: g0 */
    void m11290g0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i6);
            baseWeekView.setSelectedCalendar(this.f9258q0.f9360p0);
            baseWeekView.invalidate();
        }
    }

    List<Calendar> getCurrentWeekCalendars() {
        C1967c c1967c = this.f9258q0;
        List<Calendar> m11357r = C1966b.m11357r(c1967c.f9362q0, c1967c);
        this.f9258q0.m11408a(m11357r);
        return m11357r;
    }

    /* renamed from: h0 */
    void m11291h0(Calendar calendar, boolean z5) {
        int m11360u = C1966b.m11360u(calendar, this.f9258q0.m11451w(), this.f9258q0.m11455y(), this.f9258q0.m11453x(), this.f9258q0.m11399R()) - 1;
        this.f9260s0 = getCurrentItem() != m11360u;
        setCurrentItem(m11360u, z5);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(m11360u));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(calendar);
            baseWeekView.invalidate();
        }
    }

    /* renamed from: i0 */
    void m11292i0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseWeekView) getChildAt(i6)).m11156p();
        }
    }

    /* renamed from: j0 */
    void m11293j0() {
        if (this.f9258q0.m11384I() == 0) {
            return;
        }
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseWeekView) getChildAt(i6)).m11157q();
        }
    }

    /* renamed from: k0 */
    final void m11294k0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i6);
            baseWeekView.m11150j();
            baseWeekView.invalidate();
        }
    }

    /* renamed from: l0 */
    void m11295l0() {
        if (getAdapter() == null) {
            return;
        }
        int mo7206e = getAdapter().mo7206e();
        int m11358s = C1966b.m11358s(this.f9258q0.m11451w(), this.f9258q0.m11455y(), this.f9258q0.m11453x(), this.f9258q0.m11441r(), this.f9258q0.m11445t(), this.f9258q0.m11443s(), this.f9258q0.m11399R());
        this.f9257p0 = m11358s;
        if (mo7206e != m11358s) {
            this.f9256o0 = true;
            getAdapter().m7213l();
        }
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseWeekView) getChildAt(i6)).m11158r();
        }
        this.f9256o0 = false;
        m11291h0(this.f9258q0.f9360p0, false);
    }

    /* renamed from: m0 */
    void m11296m0() {
        this.f9256o0 = true;
        m11281Z();
        this.f9256o0 = false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9258q0.m11438p0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(this.f9258q0.m11416e(), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9258q0.m11438p0() && super.onTouchEvent(motionEvent);
    }

    void setup(C1967c c1967c) {
        this.f9258q0 = c1967c;
        m11280Y();
    }
}
