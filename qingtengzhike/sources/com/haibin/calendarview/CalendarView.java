package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.YearRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CalendarView extends FrameLayout {

    /* renamed from: c */
    private final C1967c f9220c;

    /* renamed from: f */
    private MonthViewPager f9221f;

    /* renamed from: g */
    private WeekViewPager f9222g;

    /* renamed from: h */
    private View f9223h;

    /* renamed from: i */
    private YearViewPager f9224i;

    /* renamed from: j */
    private WeekBar f9225j;

    /* renamed from: k */
    CalendarLayout f9226k;

    /* renamed from: com.haibin.calendarview.CalendarView$a */
    class C1942a implements ViewPager.InterfaceC1262i {
        C1942a() {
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
            if (CalendarView.this.f9222g.getVisibility() == 0) {
                return;
            }
            CalendarView.this.f9220c.getClass();
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarView$b */
    class C1943b implements InterfaceC1952k {
        C1943b() {
        }

        @Override // com.haibin.calendarview.CalendarView.InterfaceC1952k
        /* renamed from: a */
        public void mo11201a(Calendar calendar, boolean z5) {
            if (calendar.getYear() == CalendarView.this.f9220c.m11424i().getYear() && calendar.getMonth() == CalendarView.this.f9220c.m11424i().getMonth() && CalendarView.this.f9221f.getCurrentItem() != CalendarView.this.f9220c.f9352l0) {
                return;
            }
            CalendarView.this.f9220c.f9362q0 = calendar;
            if (CalendarView.this.f9220c.m11384I() == 0 || z5) {
                CalendarView.this.f9220c.f9360p0 = calendar;
            }
            CalendarView.this.f9222g.m11291h0(CalendarView.this.f9220c.f9362q0, false);
            CalendarView.this.f9221f.m11242m0();
            if (CalendarView.this.f9225j != null) {
                if (CalendarView.this.f9220c.m11384I() == 0 || z5) {
                    CalendarView.this.f9225j.m11273b(calendar, CalendarView.this.f9220c.m11399R(), z5);
                }
            }
        }

        @Override // com.haibin.calendarview.CalendarView.InterfaceC1952k
        /* renamed from: b */
        public void mo11202b(Calendar calendar, boolean z5) {
            CalendarView.this.f9220c.f9362q0 = calendar;
            if (CalendarView.this.f9220c.m11384I() == 0 || z5 || CalendarView.this.f9220c.f9362q0.equals(CalendarView.this.f9220c.f9360p0)) {
                CalendarView.this.f9220c.f9360p0 = calendar;
            }
            int year = (((calendar.getYear() - CalendarView.this.f9220c.m11451w()) * 12) + CalendarView.this.f9220c.f9362q0.getMonth()) - CalendarView.this.f9220c.m11455y();
            CalendarView.this.f9222g.m11293j0();
            CalendarView.this.f9221f.setCurrentItem(year, false);
            CalendarView.this.f9221f.m11242m0();
            if (CalendarView.this.f9225j != null) {
                if (CalendarView.this.f9220c.m11384I() == 0 || z5 || CalendarView.this.f9220c.f9362q0.equals(CalendarView.this.f9220c.f9360p0)) {
                    CalendarView.this.f9225j.m11273b(calendar, CalendarView.this.f9220c.m11399R(), z5);
                }
            }
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarView$c */
    class C1944c implements YearRecyclerView.InterfaceC1963b {
        C1944c() {
        }

        @Override // com.haibin.calendarview.YearRecyclerView.InterfaceC1963b
        /* renamed from: a */
        public void mo11203a(int i6, int i7) {
            CalendarView.this.m11192h((((i6 - CalendarView.this.f9220c.m11451w()) * 12) + i7) - CalendarView.this.f9220c.m11455y());
            CalendarView.this.f9220c.f9323U = false;
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarView$d */
    class C1945d extends AnimatorListenerAdapter {
        C1945d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f9225j.setVisibility(0);
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarView$e */
    class C1946e extends AnimatorListenerAdapter {
        C1946e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f9220c.getClass();
            CalendarView calendarView = CalendarView.this;
            CalendarLayout calendarLayout = calendarView.f9226k;
            if (calendarLayout != null) {
                calendarLayout.m11180s();
                if (!CalendarView.this.f9226k.m11178o()) {
                    CalendarView.this.f9222g.setVisibility(0);
                    CalendarView.this.f9226k.m11181u();
                    CalendarView.this.f9221f.clearAnimation();
                }
                calendarView = CalendarView.this;
            }
            calendarView.f9221f.setVisibility(0);
            CalendarView.this.f9221f.clearAnimation();
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarView$f */
    public interface InterfaceC1947f {
        /* renamed from: a */
        boolean m11204a(Calendar calendar);
    }

    /* renamed from: com.haibin.calendarview.CalendarView$g */
    public interface InterfaceC1948g {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$h */
    public interface InterfaceC1949h {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$i */
    public interface InterfaceC1950i {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$j */
    public interface InterfaceC1951j {
        /* renamed from: a */
        void mo11205a(Calendar calendar);

        /* renamed from: b */
        void mo11206b(Calendar calendar, boolean z5);
    }

    /* renamed from: com.haibin.calendarview.CalendarView$k */
    interface InterfaceC1952k {
        /* renamed from: a */
        void mo11201a(Calendar calendar, boolean z5);

        /* renamed from: b */
        void mo11202b(Calendar calendar, boolean z5);
    }

    /* renamed from: com.haibin.calendarview.CalendarView$l */
    public interface InterfaceC1953l {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$m */
    public interface InterfaceC1954m {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$n */
    public interface InterfaceC1955n {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$o */
    public interface InterfaceC1956o {
    }

    /* renamed from: com.haibin.calendarview.CalendarView$p */
    public interface InterfaceC1957p {
    }

    public CalendarView(Context context) {
        this(context, null);
    }

    public CalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9220c = new C1967c(context, attributeSet);
        m11193i(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m11192h(int i6) {
        this.f9224i.setVisibility(8);
        this.f9225j.setVisibility(0);
        if (i6 == this.f9221f.getCurrentItem()) {
            C1967c c1967c = this.f9220c;
            if (c1967c.f9356n0 != null && c1967c.m11384I() != 1) {
                C1967c c1967c2 = this.f9220c;
                c1967c2.f9356n0.mo11206b(c1967c2.f9360p0, false);
            }
        } else {
            this.f9221f.setCurrentItem(i6, false);
        }
        this.f9225j.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new C1945d());
        this.f9221f.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new C1946e());
    }

    /* renamed from: i */
    private void m11193i(Context context) {
        C1967c c1967c;
        Calendar calendar;
        LayoutInflater.from(context).inflate(C1972h.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(C1971g.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(C1971g.vp_week);
        this.f9222g = weekViewPager;
        weekViewPager.setup(this.f9220c);
        try {
            this.f9225j = (WeekBar) this.f9220c.m11394N().getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        frameLayout.addView(this.f9225j, 2);
        this.f9225j.setup(this.f9220c);
        this.f9225j.m11274c(this.f9220c.m11399R());
        View findViewById = findViewById(C1971g.line);
        this.f9223h = findViewById;
        findViewById.setBackgroundColor(this.f9220c.m11397P());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f9223h.getLayoutParams();
        layoutParams.setMargins(this.f9220c.m11398Q(), this.f9220c.m11396O(), this.f9220c.m11398Q(), 0);
        this.f9223h.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(C1971g.vp_month);
        this.f9221f = monthViewPager;
        monthViewPager.f9250v0 = this.f9222g;
        monthViewPager.f9251w0 = this.f9225j;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, this.f9220c.m11396O() + C1966b.m11342c(context, 1.0f), 0, 0);
        this.f9222g.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(C1971g.selectLayout);
        this.f9224i = yearViewPager;
        yearViewPager.setBackgroundColor(this.f9220c.m11403V());
        this.f9224i.m7184c(new C1942a());
        this.f9220c.f9358o0 = new C1943b();
        if (this.f9220c.m11384I() != 0) {
            c1967c = this.f9220c;
            calendar = new Calendar();
        } else if (m11196j(this.f9220c.m11424i())) {
            c1967c = this.f9220c;
            calendar = c1967c.m11414d();
        } else {
            c1967c = this.f9220c;
            calendar = c1967c.m11447u();
        }
        c1967c.f9360p0 = calendar;
        C1967c c1967c2 = this.f9220c;
        Calendar calendar2 = c1967c2.f9360p0;
        c1967c2.f9362q0 = calendar2;
        this.f9225j.m11273b(calendar2, c1967c2.m11399R(), false);
        this.f9221f.setup(this.f9220c);
        this.f9221f.setCurrentItem(this.f9220c.f9352l0);
        this.f9224i.setOnMonthSelectedListener(new C1944c());
        this.f9224i.setup(this.f9220c);
        this.f9222g.m11291h0(this.f9220c.m11414d(), false);
    }

    private void setShowMode(int i6) {
        if ((i6 == 0 || i6 == 1 || i6 == 2) && this.f9220c.m11368A() != i6) {
            this.f9220c.m11452w0(i6);
            this.f9222g.m11292i0();
            this.f9221f.m11243n0();
            this.f9222g.m11284a0();
        }
    }

    private void setWeekStart(int i6) {
        if ((i6 == 1 || i6 == 2 || i6 == 7) && i6 != this.f9220c.m11399R()) {
            this.f9220c.m11383H0(i6);
            this.f9225j.m11274c(i6);
            this.f9225j.m11273b(this.f9220c.f9360p0, i6, false);
            this.f9222g.m11295l0();
            this.f9221f.m11245p0();
            this.f9224i.m11324a0();
        }
    }

    /* renamed from: f */
    public final void m11194f() {
        this.f9220c.f9364r0.clear();
        this.f9221f.m11233a0();
        this.f9222g.m11282W();
    }

    /* renamed from: g */
    public final void m11195g() {
        this.f9220c.m11410b();
        this.f9221f.m11234b0();
        this.f9222g.m11283X();
    }

    public int getCurDay() {
        return this.f9220c.m11424i().getDay();
    }

    public int getCurMonth() {
        return this.f9220c.m11424i().getMonth();
    }

    public int getCurYear() {
        return this.f9220c.m11424i().getYear();
    }

    public List<Calendar> getCurrentMonthCalendars() {
        return this.f9221f.getCurrentMonthCalendars();
    }

    public List<Calendar> getCurrentWeekCalendars() {
        return this.f9222g.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.f9220c.m11435o();
    }

    public Calendar getMaxRangeCalendar() {
        return this.f9220c.m11437p();
    }

    public final int getMaxSelectRange() {
        return this.f9220c.m11439q();
    }

    public Calendar getMinRangeCalendar() {
        return this.f9220c.m11447u();
    }

    public final int getMinSelectRange() {
        return this.f9220c.m11449v();
    }

    public MonthViewPager getMonthViewPager() {
        return this.f9221f;
    }

    public final List<Calendar> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        if (this.f9220c.f9364r0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(this.f9220c.f9364r0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public final List<Calendar> getSelectCalendarRange() {
        return this.f9220c.m11382H();
    }

    public Calendar getSelectedCalendar() {
        return this.f9220c.f9360p0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.f9222g;
    }

    /* renamed from: j */
    protected final boolean m11196j(Calendar calendar) {
        C1967c c1967c = this.f9220c;
        return c1967c != null && C1966b.m11335C(calendar, c1967c);
    }

    /* renamed from: k */
    protected final boolean m11197k(Calendar calendar) {
        this.f9220c.getClass();
        return false;
    }

    /* renamed from: l */
    public void m11198l(int i6, int i7, int i8) {
        m11199m(i6, i7, i8, false, true);
    }

    /* renamed from: m */
    public void m11199m(int i6, int i7, int i8, boolean z5, boolean z6) {
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        if (calendar.isAvailable() && m11196j(calendar)) {
            this.f9220c.getClass();
            if (this.f9222g.getVisibility() == 0) {
                this.f9222g.m11285b0(i6, i7, i8, z5, z6);
            } else {
                this.f9221f.m11236f0(i6, i7, i8, z5, z6);
            }
        }
    }

    /* renamed from: n */
    public final void m11200n() {
        this.f9225j.m11274c(this.f9220c.m11399R());
        this.f9224i.m11321X();
        this.f9221f.m11241l0();
        this.f9222g.m11289f0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.f9226k = calendarLayout;
        this.f9221f.f9249u0 = calendarLayout;
        this.f9222g.f9259r0 = calendarLayout;
        calendarLayout.f9191h = this.f9225j;
        calendarLayout.setup(this.f9220c);
        this.f9226k.m11177n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i7);
        C1967c c1967c = this.f9220c;
        if (c1967c == null || !c1967c.m11434n0()) {
            super.onMeasure(i6, i7);
        } else {
            setCalendarItemHeight((size - this.f9220c.m11396O()) / 6);
            super.onMeasure(i6, i7);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        this.f9220c.f9360p0 = (Calendar) bundle.getSerializable("selected_calendar");
        this.f9220c.f9362q0 = (Calendar) bundle.getSerializable("index_calendar");
        C1967c c1967c = this.f9220c;
        InterfaceC1951j interfaceC1951j = c1967c.f9356n0;
        if (interfaceC1951j != null) {
            interfaceC1951j.mo11206b(c1967c.f9360p0, false);
        }
        Calendar calendar = this.f9220c.f9362q0;
        if (calendar != null) {
            m11198l(calendar.getYear(), this.f9220c.f9362q0.getMonth(), this.f9220c.f9362q0.getDay());
        }
        m11200n();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        if (this.f9220c == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.f9220c.f9360p0);
        bundle.putSerializable("index_calendar", this.f9220c.f9362q0);
        return bundle;
    }

    public void setAllMode() {
        setShowMode(0);
    }

    public void setBackground(int i6, int i7, int i8) {
        this.f9225j.setBackgroundColor(i7);
        this.f9224i.setBackgroundColor(i6);
        this.f9223h.setBackgroundColor(i8);
    }

    public final void setCalendarItemHeight(int i6) {
        if (this.f9220c.m11416e() == i6) {
            return;
        }
        this.f9220c.m11442r0(i6);
        this.f9221f.m11238h0();
        this.f9222g.m11287d0();
        CalendarLayout calendarLayout = this.f9226k;
        if (calendarLayout == null) {
            return;
        }
        calendarLayout.m11183x();
    }

    public final void setDefaultMonthViewSelectDay() {
        this.f9220c.m11444s0(0);
    }

    public void setFixMode() {
        setShowMode(2);
    }

    public final void setLastMonthViewSelectDay() {
        this.f9220c.m11444s0(1);
    }

    public final void setLastMonthViewSelectDayIgnoreCurrent() {
        this.f9220c.m11444s0(2);
    }

    public final void setMaxMultiSelectSize(int i6) {
        this.f9220c.m11446t0(i6);
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null || this.f9220c.m11456z().equals(cls)) {
            return;
        }
        this.f9220c.m11448u0(cls);
        this.f9221f.m11239i0();
    }

    public final void setMonthViewScrollable(boolean z5) {
        this.f9220c.m11450v0(z5);
    }

    public final void setOnCalendarInterceptListener(InterfaceC1947f interfaceC1947f) {
        if (interfaceC1947f == null) {
            this.f9220c.getClass();
        }
        if (interfaceC1947f == null || this.f9220c.m11384I() == 0) {
            return;
        }
        this.f9220c.getClass();
        if (interfaceC1947f.m11204a(this.f9220c.f9360p0)) {
            this.f9220c.f9360p0 = new Calendar();
        }
    }

    public void setOnCalendarLongClickListener(InterfaceC1948g interfaceC1948g) {
        this.f9220c.getClass();
    }

    public void setOnCalendarLongClickListener(InterfaceC1948g interfaceC1948g, boolean z5) {
        this.f9220c.getClass();
        this.f9220c.m11454x0(z5);
    }

    public final void setOnCalendarMultiSelectListener(InterfaceC1949h interfaceC1949h) {
        this.f9220c.getClass();
    }

    public final void setOnCalendarRangeSelectListener(InterfaceC1950i interfaceC1950i) {
        this.f9220c.getClass();
    }

    public void setOnCalendarSelectListener(InterfaceC1951j interfaceC1951j) {
        C1967c c1967c = this.f9220c;
        c1967c.f9356n0 = interfaceC1951j;
        if (interfaceC1951j != null && c1967c.m11384I() == 0 && m11196j(this.f9220c.f9360p0)) {
            this.f9220c.m11395N0();
        }
    }

    public void setOnMonthChangeListener(InterfaceC1953l interfaceC1953l) {
        this.f9220c.getClass();
    }

    public void setOnViewChangeListener(InterfaceC1954m interfaceC1954m) {
        this.f9220c.getClass();
    }

    public void setOnWeekChangeListener(InterfaceC1955n interfaceC1955n) {
        this.f9220c.getClass();
    }

    public void setOnYearChangeListener(InterfaceC1956o interfaceC1956o) {
        this.f9220c.getClass();
    }

    public void setOnYearViewChangeListener(InterfaceC1957p interfaceC1957p) {
        this.f9220c.getClass();
    }

    public void setOnlyCurrentMode() {
        setShowMode(1);
    }

    public void setRange(int i6, int i7, int i8, int i9, int i10, int i11) {
        if (C1966b.m11340a(i6, i7, i8, i9, i10, i11) > 0) {
            return;
        }
        this.f9220c.m11457z0(i6, i7, i8, i9, i10, i11);
        this.f9222g.m11284a0();
        this.f9224i.m11320W();
        this.f9221f.m11235e0();
        if (!m11196j(this.f9220c.f9360p0)) {
            C1967c c1967c = this.f9220c;
            c1967c.f9360p0 = c1967c.m11447u();
            this.f9220c.m11395N0();
            C1967c c1967c2 = this.f9220c;
            c1967c2.f9362q0 = c1967c2.f9360p0;
        }
        this.f9222g.m11288e0();
        this.f9221f.m11240k0();
        this.f9224i.m11322Y();
    }

    public void setSchemeColor(int i6, int i7, int i8) {
        C1967c c1967c = this.f9220c;
        if (c1967c == null || this.f9221f == null || this.f9222g == null) {
            return;
        }
        c1967c.m11369A0(i6, i7, i8);
        this.f9221f.m11244o0();
        this.f9222g.m11294k0();
    }

    public final void setSchemeDate(Map<String, Calendar> map) {
        C1967c c1967c = this.f9220c;
        c1967c.f9354m0 = map;
        c1967c.m11395N0();
        this.f9224i.m11321X();
        this.f9221f.m11241l0();
        this.f9222g.m11289f0();
    }

    public final void setSelectCalendarRange(int i6, int i7, int i8, int i9, int i10, int i11) {
        if (this.f9220c.m11384I() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i9);
        calendar2.setMonth(i10);
        calendar2.setDay(i11);
        setSelectCalendarRange(calendar, calendar2);
    }

    public final void setSelectCalendarRange(Calendar calendar, Calendar calendar2) {
        if (this.f9220c.m11384I() != 2 || calendar == null || calendar2 == null) {
            return;
        }
        if (m11197k(calendar)) {
            this.f9220c.getClass();
            return;
        }
        if (m11197k(calendar2)) {
            this.f9220c.getClass();
            return;
        }
        int differ = calendar2.differ(calendar);
        if (differ >= 0 && m11196j(calendar) && m11196j(calendar2)) {
            if (this.f9220c.m11449v() != -1 && this.f9220c.m11449v() > differ + 1) {
                this.f9220c.getClass();
                return;
            }
            if (this.f9220c.m11439q() != -1 && this.f9220c.m11439q() < differ + 1) {
                this.f9220c.getClass();
                return;
            }
            if (this.f9220c.m11449v() == -1 && differ == 0) {
                C1967c c1967c = this.f9220c;
                c1967c.f9368t0 = calendar;
                c1967c.f9370u0 = null;
                c1967c.getClass();
            } else {
                C1967c c1967c2 = this.f9220c;
                c1967c2.f9368t0 = calendar;
                c1967c2.f9370u0 = calendar2;
                c1967c2.getClass();
            }
            m11198l(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public final void setSelectDefaultMode() {
        if (this.f9220c.m11384I() == 0) {
            return;
        }
        C1967c c1967c = this.f9220c;
        c1967c.f9360p0 = c1967c.f9362q0;
        c1967c.m11373C0(0);
        WeekBar weekBar = this.f9225j;
        C1967c c1967c2 = this.f9220c;
        weekBar.m11273b(c1967c2.f9360p0, c1967c2.m11399R(), false);
        this.f9221f.m11237g0();
        this.f9222g.m11286c0();
    }

    public final void setSelectEndCalendar(int i6, int i7, int i8) {
        if (this.f9220c.m11384I() == 2 && this.f9220c.f9368t0 != null) {
            Calendar calendar = new Calendar();
            calendar.setYear(i6);
            calendar.setMonth(i7);
            calendar.setDay(i8);
            setSelectEndCalendar(calendar);
        }
    }

    public final void setSelectEndCalendar(Calendar calendar) {
        Calendar calendar2;
        if (this.f9220c.m11384I() == 2 && (calendar2 = this.f9220c.f9368t0) != null) {
            setSelectCalendarRange(calendar2, calendar);
        }
    }

    public void setSelectMultiMode() {
        if (this.f9220c.m11384I() == 3) {
            return;
        }
        this.f9220c.m11373C0(3);
        m11194f();
    }

    public final void setSelectRange(int i6, int i7) {
        if (i6 > i7) {
            return;
        }
        this.f9220c.m11375D0(i6, i7);
    }

    public void setSelectRangeMode() {
        if (this.f9220c.m11384I() == 2) {
            return;
        }
        this.f9220c.m11373C0(2);
        m11195g();
    }

    public void setSelectSingleMode() {
        if (this.f9220c.m11384I() == 1) {
            return;
        }
        this.f9220c.m11373C0(1);
        this.f9222g.m11290g0();
        this.f9221f.m11242m0();
    }

    public final void setSelectStartCalendar(int i6, int i7, int i8) {
        if (this.f9220c.m11384I() != 2) {
            return;
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i6);
        calendar.setMonth(i7);
        calendar.setDay(i8);
        setSelectStartCalendar(calendar);
    }

    public final void setSelectStartCalendar(Calendar calendar) {
        if (this.f9220c.m11384I() == 2 && calendar != null) {
            if (!m11196j(calendar)) {
                this.f9220c.getClass();
                return;
            }
            if (m11197k(calendar)) {
                this.f9220c.getClass();
                return;
            }
            C1967c c1967c = this.f9220c;
            c1967c.f9370u0 = null;
            c1967c.f9368t0 = calendar;
            m11198l(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    public void setSelectedColor(int i6, int i7, int i8) {
        C1967c c1967c = this.f9220c;
        if (c1967c == null || this.f9221f == null || this.f9222g == null) {
            return;
        }
        c1967c.m11371B0(i6, i7, i8);
        this.f9221f.m11244o0();
        this.f9222g.m11294k0();
    }

    public void setTextColor(int i6, int i7, int i8, int i9, int i10) {
        C1967c c1967c = this.f9220c;
        if (c1967c == null || this.f9221f == null || this.f9222g == null) {
            return;
        }
        c1967c.m11377E0(i6, i7, i8, i9, i10);
        this.f9221f.m11244o0();
        this.f9222g.m11294k0();
    }

    public void setThemeColor(int i6, int i7) {
        C1967c c1967c = this.f9220c;
        if (c1967c == null || this.f9221f == null || this.f9222g == null) {
            return;
        }
        c1967c.m11379F0(i6, i7);
        this.f9221f.m11244o0();
        this.f9222g.m11294k0();
    }

    public void setWeeColor(int i6, int i7) {
        WeekBar weekBar = this.f9225j;
        if (weekBar == null) {
            return;
        }
        weekBar.setBackgroundColor(i6);
        this.f9225j.setTextColor(i7);
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null || this.f9220c.m11394N().equals(cls)) {
            return;
        }
        this.f9220c.m11381G0(cls);
        FrameLayout frameLayout = (FrameLayout) findViewById(C1971g.frameContent);
        frameLayout.removeView(this.f9225j);
        try {
            this.f9225j = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        frameLayout.addView(this.f9225j, 2);
        this.f9225j.setup(this.f9220c);
        this.f9225j.m11274c(this.f9220c.m11399R());
        MonthViewPager monthViewPager = this.f9221f;
        WeekBar weekBar = this.f9225j;
        monthViewPager.f9251w0 = weekBar;
        C1967c c1967c = this.f9220c;
        weekBar.m11273b(c1967c.f9360p0, c1967c.m11399R(), false);
    }

    public void setWeekStarWithMon() {
        setWeekStart(2);
    }

    public void setWeekStarWithSat() {
        setWeekStart(7);
    }

    public void setWeekStarWithSun() {
        setWeekStart(1);
    }

    public final void setWeekView(Class<?> cls) {
        if (cls == null || this.f9220c.m11394N().equals(cls)) {
            return;
        }
        this.f9220c.m11385I0(cls);
        this.f9222g.m11296m0();
    }

    public final void setWeekViewScrollable(boolean z5) {
        this.f9220c.m11387J0(z5);
    }

    public final void setYearViewScrollable(boolean z5) {
        this.f9220c.m11389K0(z5);
    }

    public void setYearViewTextColor(int i6, int i7, int i8) {
        C1967c c1967c = this.f9220c;
        if (c1967c == null || this.f9224i == null) {
            return;
        }
        c1967c.m11391L0(i6, i7, i8);
        this.f9224i.m11323Z();
    }
}
