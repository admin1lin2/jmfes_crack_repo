package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.haibin.calendarview.AbstractC1965a;

/* loaded from: classes.dex */
public final class YearRecyclerView extends RecyclerView {

    /* renamed from: O0 */
    private C1967c f9263O0;

    /* renamed from: P0 */
    private C1976l f9264P0;

    /* renamed from: Q0 */
    private InterfaceC1963b f9265Q0;

    /* renamed from: com.haibin.calendarview.YearRecyclerView$a */
    class C1962a implements AbstractC1965a.c {
        C1962a() {
        }

        @Override // com.haibin.calendarview.AbstractC1965a.c
        /* renamed from: a */
        public void mo11304a(int i6, long j6) {
            Month m11327D;
            if (YearRecyclerView.this.f9265Q0 == null || YearRecyclerView.this.f9263O0 == null || (m11327D = YearRecyclerView.this.f9264P0.m11327D(i6)) == null || !C1966b.m11338F(m11327D.getYear(), m11327D.getMonth(), YearRecyclerView.this.f9263O0.m11451w(), YearRecyclerView.this.f9263O0.m11455y(), YearRecyclerView.this.f9263O0.m11441r(), YearRecyclerView.this.f9263O0.m11445t())) {
                return;
            }
            YearRecyclerView.this.f9265Q0.mo11203a(m11327D.getYear(), m11327D.getMonth());
            YearRecyclerView.this.f9263O0.getClass();
        }
    }

    /* renamed from: com.haibin.calendarview.YearRecyclerView$b */
    interface InterfaceC1963b {
        /* renamed from: a */
        void mo11203a(int i6, int i7);
    }

    public YearRecyclerView(Context context) {
        this(context, null);
    }

    public YearRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9264P0 = new C1976l(context);
        setLayoutManager(new GridLayoutManager(context, 3));
        setAdapter(this.f9264P0);
        this.f9264P0.m11331H(new C1962a());
    }

    /* renamed from: B1 */
    final void m11300B1(int i6) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        for (int i7 = 1; i7 <= 12; i7++) {
            calendar.set(i6, i7 - 1, 1);
            int m11346g = C1966b.m11346g(i6, i7);
            Month month = new Month();
            month.setDiff(C1966b.m11352m(i6, i7, this.f9263O0.m11399R()));
            month.setCount(m11346g);
            month.setMonth(i7);
            month.setYear(i6);
            this.f9264P0.m11326C(month);
        }
    }

    /* renamed from: C1 */
    void m11301C1() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().m6022j();
    }

    /* renamed from: D1 */
    final void m11302D1() {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            YearView yearView = (YearView) getChildAt(i6);
            yearView.m11314o();
            yearView.invalidate();
        }
    }

    /* renamed from: E1 */
    final void m11303E1() {
        for (Month month : this.f9264P0.m11328E()) {
            month.setDiff(C1966b.m11352m(month.getYear(), month.getMonth(), this.f9263O0.m11399R()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int size = View.MeasureSpec.getSize(i7);
        this.f9264P0.m11511J(View.MeasureSpec.getSize(i6) / 3, size / 4);
    }

    final void setOnMonthSelectedListener(InterfaceC1963b interfaceC1963b) {
        this.f9265Q0 = interfaceC1963b;
    }

    final void setup(C1967c c1967c) {
        this.f9263O0 = c1967c;
        this.f9264P0.m11512K(c1967c);
    }
}
