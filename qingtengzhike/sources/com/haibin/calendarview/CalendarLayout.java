package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class CalendarLayout extends LinearLayout {

    /* renamed from: c */
    private int f9188c;

    /* renamed from: f */
    private int f9189f;

    /* renamed from: g */
    private boolean f9190g;

    /* renamed from: h */
    WeekBar f9191h;

    /* renamed from: i */
    MonthViewPager f9192i;

    /* renamed from: j */
    CalendarView f9193j;

    /* renamed from: k */
    WeekViewPager f9194k;

    /* renamed from: l */
    YearViewPager f9195l;

    /* renamed from: m */
    ViewGroup f9196m;

    /* renamed from: n */
    private int f9197n;

    /* renamed from: o */
    private int f9198o;

    /* renamed from: p */
    private int f9199p;

    /* renamed from: q */
    private int f9200q;

    /* renamed from: r */
    private float f9201r;

    /* renamed from: s */
    private float f9202s;

    /* renamed from: t */
    private float f9203t;

    /* renamed from: u */
    private boolean f9204u;

    /* renamed from: v */
    private int f9205v;

    /* renamed from: w */
    private VelocityTracker f9206w;

    /* renamed from: x */
    private int f9207x;

    /* renamed from: y */
    private int f9208y;

    /* renamed from: z */
    private C1967c f9209z;

    /* renamed from: com.haibin.calendarview.CalendarLayout$a */
    class C1933a extends AnimatorListenerAdapter {
        C1933a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$b */
    class RunnableC1934b implements Runnable {
        RunnableC1934b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.m11176j(0);
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$c */
    class RunnableC1935c implements Runnable {
        RunnableC1935c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.m11182v(0);
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$d */
    class C1936d implements ValueAnimator.AnimatorUpdateListener {
        C1936d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9199p;
            CalendarLayout.this.f9192i.setTranslationY(r0.f9200q * floatValue);
            CalendarLayout.this.f9204u = true;
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$e */
    class C1937e extends AnimatorListenerAdapter {
        C1937e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f9204u = false;
            if (CalendarLayout.this.f9197n == 2) {
                CalendarLayout.this.requestLayout();
            }
            CalendarLayout.this.m11168l(true);
            CalendarLayout.this.f9209z.getClass();
            CalendarLayout.this.f9190g = false;
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$f */
    class C1938f implements ValueAnimator.AnimatorUpdateListener {
        C1938f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9199p;
            CalendarLayout.this.f9192i.setTranslationY(r0.f9200q * floatValue);
            CalendarLayout.this.f9204u = true;
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$g */
    class C1939g extends AnimatorListenerAdapter {
        C1939g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.f9204u = false;
            CalendarLayout.this.m11172t();
            CalendarLayout.this.f9190g = true;
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$h */
    class RunnableC1940h implements Runnable {

        /* renamed from: com.haibin.calendarview.CalendarLayout$h$a */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.f9199p;
                CalendarLayout.this.f9192i.setTranslationY(r0.f9200q * floatValue);
                CalendarLayout.this.f9204u = true;
            }
        }

        /* renamed from: com.haibin.calendarview.CalendarLayout$h$b */
        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.f9204u = false;
                CalendarLayout.this.f9190g = true;
                CalendarLayout.this.m11172t();
                if (CalendarLayout.this.f9209z != null) {
                    CalendarLayout.this.f9209z.getClass();
                }
            }
        }

        RunnableC1940h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = CalendarLayout.this.f9196m;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -CalendarLayout.this.f9199p);
            ofFloat.setDuration(0L);
            ofFloat.addUpdateListener(new a());
            ofFloat.addListener(new b());
            ofFloat.start();
        }
    }

    /* renamed from: com.haibin.calendarview.CalendarLayout$i */
    public interface InterfaceC1941i {
        /* renamed from: a */
        boolean m11186a();
    }

    public CalendarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9200q = 0;
        this.f9204u = false;
        setOrientation(1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1973i.CalendarLayout);
        this.f9205v = obtainStyledAttributes.getResourceId(C1973i.CalendarLayout_calendar_content_view_id, 0);
        this.f9189f = obtainStyledAttributes.getInt(C1973i.CalendarLayout_default_status, 0);
        this.f9198o = obtainStyledAttributes.getInt(C1973i.CalendarLayout_calendar_show_mode, 0);
        this.f9197n = obtainStyledAttributes.getInt(C1973i.CalendarLayout_gesture_mode, 0);
        obtainStyledAttributes.recycle();
        this.f9206w = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.f9207x = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private int getCalendarViewHeight() {
        int m11396O;
        int m11416e;
        if (this.f9192i.getVisibility() == 0) {
            m11396O = this.f9209z.m11396O();
            m11416e = this.f9192i.getHeight();
        } else {
            m11396O = this.f9209z.m11396O();
            m11416e = this.f9209z.m11416e();
        }
        return m11396O + m11416e;
    }

    /* renamed from: k */
    private int m11167k(MotionEvent motionEvent, int i6) {
        int findPointerIndex = motionEvent.findPointerIndex(i6);
        if (findPointerIndex == -1) {
            this.f9188c = -1;
        }
        return findPointerIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m11168l(boolean z5) {
        if (z5) {
            m11170q();
        }
        this.f9194k.setVisibility(8);
        this.f9192i.setVisibility(0);
    }

    /* renamed from: m */
    private void m11169m(Calendar calendar) {
        m11185z((C1966b.m11353n(calendar, this.f9209z.m11399R()) + calendar.getDay()) - 1);
    }

    /* renamed from: q */
    private void m11170q() {
        C1967c c1967c;
        if (this.f9192i.getVisibility() == 0 || (c1967c = this.f9209z) == null) {
            return;
        }
        c1967c.getClass();
    }

    /* renamed from: r */
    private void m11171r() {
        C1967c c1967c;
        if (this.f9194k.getVisibility() == 0 || (c1967c = this.f9209z) == null) {
            return;
        }
        c1967c.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m11172t() {
        m11171r();
        WeekViewPager weekViewPager = this.f9194k;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            this.f9194k.getAdapter().m7213l();
            this.f9194k.setVisibility(0);
        }
        this.f9192i.setVisibility(4);
    }

    /* renamed from: w */
    private void m11173w() {
        this.f9192i.setTranslationY(this.f9200q * ((this.f9196m.getTranslationY() * 1.0f) / this.f9199p));
    }

    /* renamed from: A */
    final void m11174A(int i6) {
        this.f9200q = (i6 - 1) * this.f9208y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (!this.f9204u && this.f9197n != 2) {
            if (this.f9195l == null || (calendarView = this.f9193j) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f9196m) == null || viewGroup.getVisibility() != 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int i6 = this.f9198o;
            if (i6 == 2 || i6 == 1) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.f9195l.getVisibility() == 0 || this.f9209z.f9323U) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            float y5 = motionEvent.getY();
            if (action != 2 || y5 - this.f9202s <= 0.0f || this.f9196m.getTranslationY() != (-this.f9199p) || !m11179p()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            requestDisallowInterceptTouchEvent(false);
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i */
    public boolean m11175i() {
        return m11176j(240);
    }

    /* renamed from: j */
    public boolean m11176j(int i6) {
        if (this.f9204u || this.f9198o == 1 || this.f9196m == null) {
            return false;
        }
        if (this.f9192i.getVisibility() != 0) {
            this.f9194k.setVisibility(8);
            m11170q();
            this.f9190g = false;
            this.f9192i.setVisibility(0);
        }
        ViewGroup viewGroup = this.f9196m;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        ofFloat.setDuration(i6);
        ofFloat.addUpdateListener(new C1936d());
        ofFloat.addListener(new C1937e());
        ofFloat.start();
        return true;
    }

    /* renamed from: n */
    final void m11177n() {
        if ((this.f9189f != 1 && this.f9198o != 1) || this.f9198o == 2) {
            this.f9209z.getClass();
        } else if (this.f9196m != null) {
            post(new RunnableC1940h());
        } else {
            this.f9194k.setVisibility(0);
            this.f9192i.setVisibility(8);
        }
    }

    /* renamed from: o */
    public final boolean m11178o() {
        return this.f9192i.getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f9192i = (MonthViewPager) findViewById(C1971g.vp_month);
        this.f9194k = (WeekViewPager) findViewById(C1971g.vp_week);
        if (getChildCount() > 0) {
            this.f9193j = (CalendarView) getChildAt(0);
        }
        this.f9196m = (ViewGroup) findViewById(this.f9205v);
        this.f9195l = (YearViewPager) findViewById(C1971g.selectLayout);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.f9204u) {
            return true;
        }
        if (this.f9197n == 2) {
            return false;
        }
        if (this.f9195l == null || (calendarView = this.f9193j) == null || calendarView.getVisibility() == 8 || (viewGroup = this.f9196m) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i6 = this.f9198o;
        if (i6 == 2 || i6 == 1) {
            return false;
        }
        if (this.f9195l.getVisibility() == 0 || this.f9209z.f9323U) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y5 = motionEvent.getY();
        float x5 = motionEvent.getX();
        if (action == 0) {
            this.f9188c = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f9201r = y5;
            this.f9202s = y5;
            this.f9203t = x5;
        } else if (action == 2) {
            float f6 = y5 - this.f9202s;
            float f7 = x5 - this.f9203t;
            if (f6 < 0.0f && this.f9196m.getTranslationY() == (-this.f9199p)) {
                return false;
            }
            if (f6 > 0.0f && this.f9196m.getTranslationY() == (-this.f9199p) && y5 >= this.f9209z.m11416e() + this.f9209z.m11396O() && !m11179p()) {
                return false;
            }
            if (f6 > 0.0f && this.f9196m.getTranslationY() == 0.0f && y5 >= C1966b.m11342c(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f6) > Math.abs(f7) && ((f6 > 0.0f && this.f9196m.getTranslationY() <= 0.0f) || (f6 < 0.0f && this.f9196m.getTranslationY() >= (-this.f9199p)))) {
                this.f9202s = y5;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        if (this.f9196m == null || this.f9193j == null) {
            super.onMeasure(i6, i7);
            return;
        }
        int year = this.f9209z.f9362q0.getYear();
        int month = this.f9209z.f9362q0.getMonth();
        int m11342c = C1966b.m11342c(getContext(), 1.0f) + this.f9209z.m11396O();
        int m11350k = C1966b.m11350k(year, month, this.f9209z.m11416e(), this.f9209z.m11399R(), this.f9209z.m11368A()) + m11342c;
        int size = View.MeasureSpec.getSize(i7);
        if (this.f9209z.m11434n0()) {
            super.onMeasure(i6, i7);
            i8 = (size - m11342c) - this.f9209z.m11416e();
        } else {
            if (m11350k >= size && this.f9192i.getHeight() > 0) {
                i7 = View.MeasureSpec.makeMeasureSpec(m11350k + m11342c + this.f9209z.m11396O(), 1073741824);
                size = m11350k;
            } else if (m11350k < size && this.f9192i.getHeight() > 0) {
                i7 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            }
            if (this.f9198o == 2 || this.f9193j.getVisibility() == 8) {
                m11350k = this.f9193j.getVisibility() == 8 ? 0 : this.f9193j.getHeight();
            } else if (this.f9197n != 2 || this.f9204u || !m11178o()) {
                size -= m11342c;
                m11350k = this.f9208y;
            }
            i8 = size - m11350k;
            super.onMeasure(i6, i7);
        }
        this.f9196m.measure(i6, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
        ViewGroup viewGroup = this.f9196m;
        viewGroup.layout(viewGroup.getLeft(), this.f9196m.getTop(), this.f9196m.getRight(), this.f9196m.getBottom());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        post(bundle.getBoolean("isExpand") ? new RunnableC1934b() : new RunnableC1935c());
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putBoolean("isExpand", m11178o());
        return bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r0 != 6) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0055, code lost:
    
        if (r0 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0064, code lost:
    
        r8.f9202s = r9.getY(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
    
        if (r8.f9188c == (-1)) goto L84;
     */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.haibin.calendarview.CalendarLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    protected boolean m11179p() {
        ViewGroup viewGroup = this.f9196m;
        if (viewGroup instanceof InterfaceC1941i) {
            return ((InterfaceC1941i) viewGroup).m11186a();
        }
        if (viewGroup instanceof RecyclerView) {
            return ((RecyclerView) viewGroup).computeVerticalScrollOffset() == 0;
        }
        if (!(viewGroup instanceof AbsListView)) {
            return viewGroup.getScrollY() == 0;
        }
        AbsListView absListView = (AbsListView) viewGroup;
        if (absListView.getFirstVisiblePosition() == 0) {
            return absListView.getChildAt(0).getTop() == 0;
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: s */
    final void m11180s() {
        ViewGroup viewGroup = this.f9196m;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(getHeight() - this.f9192i.getHeight());
        this.f9196m.setVisibility(0);
        this.f9196m.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new C1933a());
    }

    public void setModeBothMonthWeekView() {
        this.f9198o = 0;
        requestLayout();
    }

    public void setModeOnlyMonthView() {
        this.f9198o = 2;
        requestLayout();
    }

    public void setModeOnlyWeekView() {
        this.f9198o = 1;
        requestLayout();
    }

    final void setup(C1967c c1967c) {
        this.f9209z = c1967c;
        this.f9208y = c1967c.m11416e();
        m11169m(c1967c.f9360p0.isAvailable() ? c1967c.f9360p0 : c1967c.m11414d());
        m11184y();
    }

    /* renamed from: u */
    public boolean m11181u() {
        return m11182v(240);
    }

    /* renamed from: v */
    public boolean m11182v(int i6) {
        ViewGroup viewGroup;
        if (this.f9197n == 2) {
            requestLayout();
        }
        if (this.f9204u || (viewGroup = this.f9196m) == null) {
            return false;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.f9199p);
        ofFloat.setDuration(i6);
        ofFloat.addUpdateListener(new C1938f());
        ofFloat.addListener(new C1939g());
        ofFloat.start();
        return true;
    }

    /* renamed from: x */
    final void m11183x() {
        this.f9208y = this.f9209z.m11416e();
        if (this.f9196m == null) {
            return;
        }
        C1967c c1967c = this.f9209z;
        Calendar calendar = c1967c.f9362q0;
        m11174A(C1966b.m11361v(calendar, c1967c.m11399R()));
        this.f9199p = this.f9209z.m11368A() == 0 ? this.f9208y * 5 : C1966b.m11349j(calendar.getYear(), calendar.getMonth(), this.f9208y, this.f9209z.m11399R()) - this.f9208y;
        m11173w();
        if (this.f9194k.getVisibility() == 0) {
            this.f9196m.setTranslationY(-this.f9199p);
        }
    }

    /* renamed from: y */
    void m11184y() {
        ViewGroup viewGroup;
        C1967c c1967c = this.f9209z;
        Calendar calendar = c1967c.f9362q0;
        this.f9199p = c1967c.m11368A() == 0 ? this.f9208y * 5 : C1966b.m11349j(calendar.getYear(), calendar.getMonth(), this.f9208y, this.f9209z.m11399R()) - this.f9208y;
        if (this.f9194k.getVisibility() != 0 || (viewGroup = this.f9196m) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.f9199p);
    }

    /* renamed from: z */
    final void m11185z(int i6) {
        this.f9200q = (((i6 + 7) / 7) - 1) * this.f9208y;
    }
}
