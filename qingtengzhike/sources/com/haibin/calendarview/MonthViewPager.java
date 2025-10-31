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
public final class MonthViewPager extends ViewPager {

    /* renamed from: o0 */
    private boolean f9243o0;

    /* renamed from: p0 */
    private int f9244p0;

    /* renamed from: q0 */
    private C1967c f9245q0;

    /* renamed from: r0 */
    private int f9246r0;

    /* renamed from: s0 */
    private int f9247s0;

    /* renamed from: t0 */
    private int f9248t0;

    /* renamed from: u0 */
    CalendarLayout f9249u0;

    /* renamed from: v0 */
    WeekViewPager f9250v0;

    /* renamed from: w0 */
    WeekBar f9251w0;

    /* renamed from: x0 */
    private boolean f9252x0;

    /* renamed from: com.haibin.calendarview.MonthViewPager$a */
    class C1958a implements ViewPager.InterfaceC1262i {
        C1958a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: a */
        public void mo7149a(int i6, float f6, int i7) {
            float f7;
            int i8;
            if (MonthViewPager.this.f9245q0.m11368A() == 0) {
                return;
            }
            if (i6 < MonthViewPager.this.getCurrentItem()) {
                f7 = MonthViewPager.this.f9247s0 * (1.0f - f6);
                i8 = MonthViewPager.this.f9248t0;
            } else {
                f7 = MonthViewPager.this.f9248t0 * (1.0f - f6);
                i8 = MonthViewPager.this.f9246r0;
            }
            int i9 = (int) (f7 + (i8 * f6));
            ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
            layoutParams.height = i9;
            MonthViewPager.this.setLayoutParams(layoutParams);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: b */
        public void mo7150b(int i6) {
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x00d3, code lost:
        
            if (r0.isSameMonth(r5.f9253a.f9245q0.f9360p0) != false) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0124  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0145  */
        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo7151c(int r6) {
            /*
                Method dump skipped, instructions count: 397
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.MonthViewPager.C1958a.mo7151c(int):void");
        }
    }

    /* renamed from: com.haibin.calendarview.MonthViewPager$b */
    private final class C1959b extends AbstractC1266a {
        private C1959b() {
        }

        /* synthetic */ C1959b(MonthViewPager monthViewPager, C1958a c1958a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: b */
        public void mo7203b(ViewGroup viewGroup, int i6, Object obj) {
            BaseView baseView = (BaseView) obj;
            baseView.mo11135f();
            viewGroup.removeView(baseView);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: e */
        public int mo7206e() {
            return MonthViewPager.this.f9244p0;
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: f */
        public int mo7207f(Object obj) {
            if (MonthViewPager.this.f9243o0) {
                return -2;
            }
            return super.mo7207f(obj);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: j */
        public Object mo7211j(ViewGroup viewGroup, int i6) {
            int m11455y = (((MonthViewPager.this.f9245q0.m11455y() + i6) - 1) / 12) + MonthViewPager.this.f9245q0.m11451w();
            int m11455y2 = (((MonthViewPager.this.f9245q0.m11455y() + i6) - 1) % 12) + 1;
            try {
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.f9245q0.m11456z().getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                baseMonthView.f9160A = monthViewPager;
                baseMonthView.f9179r = monthViewPager.f9249u0;
                baseMonthView.setup(monthViewPager.f9245q0);
                baseMonthView.setTag(Integer.valueOf(i6));
                baseMonthView.m11138m(m11455y, m11455y2);
                baseMonthView.setSelectedCalendar(MonthViewPager.this.f9245q0.f9360p0);
                viewGroup.addView(baseMonthView);
                return baseMonthView;
            } catch (Exception e6) {
                e6.printStackTrace();
                return new DefaultMonthView(MonthViewPager.this.getContext());
            }
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: k */
        public boolean mo7212k(View view, Object obj) {
            return view.equals(obj);
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9252x0 = false;
    }

    /* renamed from: c0 */
    private void m11230c0() {
        this.f9244p0 = (((this.f9245q0.m11441r() - this.f9245q0.m11451w()) * 12) - this.f9245q0.m11455y()) + 1 + this.f9245q0.m11445t();
        setAdapter(new C1959b(this, null));
        m7184c(new C1958a());
    }

    /* renamed from: d0 */
    private void m11231d0() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().m7213l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j0 */
    public void m11232j0(int i6, int i7) {
        int m11350k;
        if (this.f9245q0.m11368A() == 0) {
            this.f9248t0 = this.f9245q0.m11416e() * 6;
            getLayoutParams().height = this.f9248t0;
            return;
        }
        if (this.f9249u0 != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = C1966b.m11350k(i6, i7, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
                setLayoutParams(layoutParams);
            }
            this.f9249u0.m11184y();
        }
        this.f9248t0 = C1966b.m11350k(i6, i7, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        if (i7 == 1) {
            this.f9247s0 = C1966b.m11350k(i6 - 1, 12, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
            m11350k = C1966b.m11350k(i6, 2, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        } else {
            this.f9247s0 = C1966b.m11350k(i6, i7 - 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
            m11350k = i7 == 12 ? C1966b.m11350k(i6 + 1, 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A()) : C1966b.m11350k(i6, i7 + 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        }
        this.f9246r0 = m11350k;
    }

    /* renamed from: a0 */
    final void m11233a0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.f9187z = -1;
            baseMonthView.invalidate();
        }
    }

    /* renamed from: b0 */
    final void m11234b0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseMonthView) getChildAt(i6)).invalidate();
        }
    }

    /* renamed from: e0 */
    void m11235e0() {
        this.f9244p0 = (((this.f9245q0.m11441r() - this.f9245q0.m11451w()) * 12) - this.f9245q0.m11455y()) + 1 + this.f9245q0.m11445t();
        m11231d0();
    }

    /* renamed from: f0 */
    void m11236f0(int i6, int i7, int i8, boolean z5, boolean z6) {
        this.f9252x0 = true;
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        calendar.setCurrentDay(calendar.equals(this.f9245q0.m11424i()));
        C1968d.m11469l(calendar);
        C1967c c1967c = this.f9245q0;
        c1967c.f9362q0 = calendar;
        c1967c.f9360p0 = calendar;
        c1967c.m11395N0();
        int year = (((calendar.getYear() - this.f9245q0.m11451w()) * 12) + calendar.getMonth()) - this.f9245q0.m11455y();
        if (getCurrentItem() == year) {
            this.f9252x0 = false;
        }
        setCurrentItem(year, z5);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f9245q0.f9362q0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f9249u0;
            if (calendarLayout != null) {
                calendarLayout.m11185z(baseMonthView.m11137k(this.f9245q0.f9362q0));
            }
        }
        if (this.f9249u0 != null) {
            this.f9249u0.m11174A(C1966b.m11361v(calendar, this.f9245q0.m11399R()));
        }
        CalendarView.InterfaceC1951j interfaceC1951j = this.f9245q0.f9356n0;
        if (interfaceC1951j != null && z6) {
            interfaceC1951j.mo11206b(calendar, false);
        }
        CalendarView.InterfaceC1952k interfaceC1952k = this.f9245q0.f9358o0;
        if (interfaceC1952k != null) {
            interfaceC1952k.mo11201a(calendar, false);
        }
        m11242m0();
    }

    /* renamed from: g0 */
    void m11237g0() {
        CalendarLayout calendarLayout;
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView != null) {
            int m11137k = baseMonthView.m11137k(this.f9245q0.f9360p0);
            baseMonthView.f9187z = m11137k;
            if (m11137k >= 0 && (calendarLayout = this.f9249u0) != null) {
                calendarLayout.m11185z(m11137k);
            }
            baseMonthView.invalidate();
        }
    }

    List<Calendar> getCurrentMonthCalendars() {
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView == null) {
            return null;
        }
        return baseMonthView.f9180s;
    }

    /* renamed from: h0 */
    final void m11238h0() {
        int m11350k;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.mo11136i();
            baseMonthView.requestLayout();
        }
        int year = this.f9245q0.f9362q0.getYear();
        int month = this.f9245q0.f9362q0.getMonth();
        this.f9248t0 = C1966b.m11350k(year, month, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        if (month == 1) {
            this.f9247s0 = C1966b.m11350k(year - 1, 12, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
            m11350k = C1966b.m11350k(year, 2, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        } else {
            this.f9247s0 = C1966b.m11350k(year, month - 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
            m11350k = month == 12 ? C1966b.m11350k(year + 1, 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A()) : C1966b.m11350k(year, month + 1, this.f9245q0.m11416e(), this.f9245q0.m11399R(), this.f9245q0.m11368A());
        }
        this.f9246r0 = m11350k;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9248t0;
        setLayoutParams(layoutParams);
    }

    /* renamed from: i0 */
    void m11239i0() {
        this.f9243o0 = true;
        m11231d0();
        this.f9243o0 = false;
    }

    /* renamed from: k0 */
    final void m11240k0() {
        this.f9243o0 = true;
        m11235e0();
        this.f9243o0 = false;
        if (getVisibility() != 0) {
            return;
        }
        this.f9252x0 = false;
        Calendar calendar = this.f9245q0.f9360p0;
        int year = (((calendar.getYear() - this.f9245q0.m11451w()) * 12) + calendar.getMonth()) - this.f9245q0.m11455y();
        setCurrentItem(year, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.f9245q0.f9362q0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.f9249u0;
            if (calendarLayout != null) {
                calendarLayout.m11185z(baseMonthView.m11137k(this.f9245q0.f9362q0));
            }
        }
        if (this.f9249u0 != null) {
            this.f9249u0.m11174A(C1966b.m11361v(calendar, this.f9245q0.m11399R()));
        }
        CalendarView.InterfaceC1952k interfaceC1952k = this.f9245q0.f9358o0;
        if (interfaceC1952k != null) {
            interfaceC1952k.mo11201a(calendar, false);
        }
        CalendarView.InterfaceC1951j interfaceC1951j = this.f9245q0.f9356n0;
        if (interfaceC1951j != null) {
            interfaceC1951j.mo11206b(calendar, false);
        }
        m11242m0();
    }

    /* renamed from: l0 */
    void m11241l0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((BaseMonthView) getChildAt(i6)).m11149h();
        }
    }

    /* renamed from: m0 */
    void m11242m0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.setSelectedCalendar(this.f9245q0.f9360p0);
            baseMonthView.invalidate();
        }
    }

    /* renamed from: n0 */
    void m11243n0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.m11141p();
            baseMonthView.requestLayout();
        }
        if (this.f9245q0.m11368A() == 0) {
            int m11416e = this.f9245q0.m11416e() * 6;
            this.f9248t0 = m11416e;
            this.f9246r0 = m11416e;
            this.f9247s0 = m11416e;
        } else {
            m11232j0(this.f9245q0.f9360p0.getYear(), this.f9245q0.f9360p0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9248t0;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.f9249u0;
        if (calendarLayout != null) {
            calendarLayout.m11184y();
        }
    }

    /* renamed from: o0 */
    final void m11244o0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.m11150j();
            baseMonthView.invalidate();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9245q0.m11436o0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9245q0.m11436o0() && super.onTouchEvent(motionEvent);
    }

    /* renamed from: p0 */
    void m11245p0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i6);
            baseMonthView.m11142q();
            baseMonthView.requestLayout();
        }
        m11232j0(this.f9245q0.f9360p0.getYear(), this.f9245q0.f9360p0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9248t0;
        setLayoutParams(layoutParams);
        if (this.f9249u0 != null) {
            C1967c c1967c = this.f9245q0;
            this.f9249u0.m11174A(C1966b.m11361v(c1967c.f9360p0, c1967c.m11399R()));
        }
        m11242m0();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i6) {
        setCurrentItem(i6, true);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i6, boolean z5) {
        if (Math.abs(getCurrentItem() - i6) > 1) {
            z5 = false;
        }
        super.setCurrentItem(i6, z5);
    }

    void setup(C1967c c1967c) {
        this.f9245q0 = c1967c;
        m11232j0(c1967c.m11424i().getYear(), this.f9245q0.m11424i().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f9248t0;
        setLayoutParams(layoutParams);
        m11230c0();
    }
}
