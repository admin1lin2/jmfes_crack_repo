package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.viewpager.widget.AbstractC1266a;
import androidx.viewpager.widget.ViewPager;
import com.haibin.calendarview.YearRecyclerView;

/* loaded from: classes.dex */
public final class YearViewPager extends ViewPager {

    /* renamed from: o0 */
    private int f9292o0;

    /* renamed from: p0 */
    private boolean f9293p0;

    /* renamed from: q0 */
    private C1967c f9294q0;

    /* renamed from: r0 */
    private YearRecyclerView.InterfaceC1963b f9295r0;

    /* renamed from: com.haibin.calendarview.YearViewPager$a */
    class C1964a extends AbstractC1266a {
        C1964a() {
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: b */
        public void mo7203b(ViewGroup viewGroup, int i6, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: e */
        public int mo7206e() {
            return YearViewPager.this.f9292o0;
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: f */
        public int mo7207f(Object obj) {
            if (YearViewPager.this.f9293p0) {
                return -2;
            }
            return super.mo7207f(obj);
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: j */
        public Object mo7211j(ViewGroup viewGroup, int i6) {
            YearRecyclerView yearRecyclerView = new YearRecyclerView(YearViewPager.this.getContext());
            viewGroup.addView(yearRecyclerView);
            yearRecyclerView.setup(YearViewPager.this.f9294q0);
            yearRecyclerView.setOnMonthSelectedListener(YearViewPager.this.f9295r0);
            yearRecyclerView.m11300B1(i6 + YearViewPager.this.f9294q0.m11451w());
            return yearRecyclerView;
        }

        @Override // androidx.viewpager.widget.AbstractC1266a
        /* renamed from: k */
        public boolean mo7212k(View view, Object obj) {
            return view == obj;
        }
    }

    public YearViewPager(Context context) {
        this(context, null);
    }

    public YearViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: V */
    private static int m11319V(Context context, View view) {
        int height = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        view.getLocationOnScreen(iArr);
        return height - iArr[1];
    }

    /* renamed from: W */
    void m11320W() {
        this.f9292o0 = (this.f9294q0.m11441r() - this.f9294q0.m11451w()) + 1;
        if (getAdapter() != null) {
            getAdapter().m7213l();
        }
    }

    /* renamed from: X */
    final void m11321X() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((YearRecyclerView) getChildAt(i6)).m11301C1();
        }
    }

    /* renamed from: Y */
    final void m11322Y() {
        this.f9293p0 = true;
        m11320W();
        this.f9293p0 = false;
    }

    /* renamed from: Z */
    final void m11323Z() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((YearRecyclerView) getChildAt(i6)).m11302D1();
        }
    }

    /* renamed from: a0 */
    final void m11324a0() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            YearRecyclerView yearRecyclerView = (YearRecyclerView) getChildAt(i6);
            yearRecyclerView.m11303E1();
            yearRecyclerView.m11301C1();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9294q0.m11440q0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(m11319V(getContext(), this), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f9294q0.m11440q0() && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i6) {
        setCurrentItem(i6, false);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i6, boolean z5) {
        Math.abs(getCurrentItem() - i6);
        super.setCurrentItem(i6, false);
    }

    final void setOnMonthSelectedListener(YearRecyclerView.InterfaceC1963b interfaceC1963b) {
        this.f9295r0 = interfaceC1963b;
    }

    void setup(C1967c c1967c) {
        this.f9294q0 = c1967c;
        this.f9292o0 = (c1967c.m11441r() - this.f9294q0.m11451w()) + 1;
        setAdapter(new C1964a());
        setCurrentItem(this.f9294q0.m11424i().getYear() - this.f9294q0.m11451w());
    }
}
