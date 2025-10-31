package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.C0618d;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.recyclerview.widget.C1125j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2974h;
import p088m2.C2975i;
import p088m2.C2977k;

/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends AbstractC1649q<S> {

    /* renamed from: u0 */
    static final Object f7565u0 = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: v0 */
    static final Object f7566v0 = "NAVIGATION_PREV_TAG";

    /* renamed from: w0 */
    static final Object f7567w0 = "NAVIGATION_NEXT_TAG";

    /* renamed from: x0 */
    static final Object f7568x0 = "SELECTOR_TOGGLE_TAG";

    /* renamed from: h0 */
    private int f7569h0;

    /* renamed from: i0 */
    private DateSelector<S> f7570i0;

    /* renamed from: j0 */
    private CalendarConstraints f7571j0;

    /* renamed from: k0 */
    private DayViewDecorator f7572k0;

    /* renamed from: l0 */
    private Month f7573l0;

    /* renamed from: m0 */
    private CalendarSelector f7574m0;

    /* renamed from: n0 */
    private C1634b f7575n0;

    /* renamed from: o0 */
    private RecyclerView f7576o0;

    /* renamed from: p0 */
    private RecyclerView f7577p0;

    /* renamed from: q0 */
    private View f7578q0;

    /* renamed from: r0 */
    private View f7579r0;

    /* renamed from: s0 */
    private View f7580s0;

    /* renamed from: t0 */
    private View f7581t0;

    enum CalendarSelector {
        DAY,
        YEAR
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$a */
    class ViewOnClickListenerC1614a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ C1647o f7583c;

        ViewOnClickListenerC1614a(C1647o c1647o) {
            this.f7583c = c1647o;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m5847a2 = MaterialCalendar.this.m9277W1().m5847a2() - 1;
            if (m5847a2 >= 0) {
                MaterialCalendar.this.m9278Z1(this.f7583c.m9404C(m5847a2));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$b */
    class RunnableC1615b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ int f7585c;

        RunnableC1615b(int i6) {
            this.f7585c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f7577p0.m5993q1(this.f7585c);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$c */
    class C1616c extends C0623a {
        C1616c() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3458e0(null);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$d */
    class C1617d extends C1650r {

        /* renamed from: I */
        final /* synthetic */ int f7588I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1617d(Context context, int i6, boolean z5, int i7) {
            super(context, i6, z5);
            this.f7588I = i7;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: M1 */
        protected void mo5838M1(RecyclerView.C1109y c1109y, int[] iArr) {
            if (this.f7588I == 0) {
                iArr[0] = MaterialCalendar.this.f7577p0.getWidth();
                iArr[1] = MaterialCalendar.this.f7577p0.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f7577p0.getHeight();
                iArr[1] = MaterialCalendar.this.f7577p0.getHeight();
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$e */
    class C1618e implements InterfaceC1625l {
        C1618e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.MaterialCalendar.InterfaceC1625l
        /* renamed from: a */
        public void mo9281a(long j6) {
            if (MaterialCalendar.this.f7571j0.m9218r().mo9226e(j6)) {
                MaterialCalendar.this.f7570i0.mo9243j(j6);
                Iterator<AbstractC1648p<S>> it = MaterialCalendar.this.f7722g0.iterator();
                while (it.hasNext()) {
                    it.next().mo9382b(MaterialCalendar.this.f7570i0.mo9242i());
                }
                MaterialCalendar.this.f7577p0.getAdapter().m6022j();
                if (MaterialCalendar.this.f7576o0 != null) {
                    MaterialCalendar.this.f7576o0.getAdapter().m6022j();
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$f */
    class C1619f extends C0623a {
        C1619f() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3491y0(false);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$g */
    class C1620g extends RecyclerView.AbstractC1098n {

        /* renamed from: a */
        private final Calendar f7592a = C1655w.m9432q();

        /* renamed from: b */
        private final Calendar f7593b = C1655w.m9432q();

        C1620g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1098n
        /* renamed from: g */
        public void mo6162g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1109y c1109y) {
            if ((recyclerView.getAdapter() instanceof C1656x) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C1656x c1656x = (C1656x) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C0618d<Long, Long> c0618d : MaterialCalendar.this.f7570i0.mo9239d()) {
                    Long l6 = c0618d.f3333a;
                    if (l6 != null && c0618d.f3334b != null) {
                        this.f7592a.setTimeInMillis(l6.longValue());
                        this.f7593b.setTimeInMillis(c0618d.f3334b.longValue());
                        int m9439D = c1656x.m9439D(this.f7592a.get(1));
                        int m9439D2 = c1656x.m9439D(this.f7593b.get(1));
                        View mo5833C = gridLayoutManager.mo5833C(m9439D);
                        View mo5833C2 = gridLayoutManager.mo5833C(m9439D2);
                        int m5781T2 = m9439D / gridLayoutManager.m5781T2();
                        int m5781T22 = m9439D2 / gridLayoutManager.m5781T2();
                        int i6 = m5781T2;
                        while (i6 <= m5781T22) {
                            if (gridLayoutManager.mo5833C(gridLayoutManager.m5781T2() * i6) != null) {
                                canvas.drawRect(i6 == m5781T2 ? mo5833C.getLeft() + (mo5833C.getWidth() / 2) : 0, r9.getTop() + MaterialCalendar.this.f7575n0.f7643d.m9324c(), i6 == m5781T22 ? mo5833C2.getLeft() + (mo5833C2.getWidth() / 2) : recyclerView.getWidth(), r9.getBottom() - MaterialCalendar.this.f7575n0.f7643d.m9323b(), MaterialCalendar.this.f7575n0.f7647h);
                            }
                            i6++;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$h */
    class C1621h extends C0623a {
        C1621h() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            MaterialCalendar materialCalendar;
            int i6;
            super.mo3371g(view, c0634c0);
            if (MaterialCalendar.this.f7581t0.getVisibility() == 0) {
                materialCalendar = MaterialCalendar.this;
                i6 = C2977k.mtrl_picker_toggle_to_year_selection;
            } else {
                materialCalendar = MaterialCalendar.this;
                i6 = C2977k.mtrl_picker_toggle_to_day_selection;
            }
            c0634c0.m3470m0(materialCalendar.m4591S(i6));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$i */
    class C1622i extends RecyclerView.AbstractC1103s {

        /* renamed from: a */
        final /* synthetic */ C1647o f7596a;

        /* renamed from: b */
        final /* synthetic */ MaterialButton f7597b;

        C1622i(C1647o c1647o, MaterialButton materialButton) {
            this.f7596a = c1647o;
            this.f7597b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
        /* renamed from: a */
        public void mo6279a(RecyclerView recyclerView, int i6) {
            if (i6 == 0) {
                recyclerView.announceForAccessibility(this.f7597b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
        /* renamed from: b */
        public void mo6280b(RecyclerView recyclerView, int i6, int i7) {
            LinearLayoutManager m9277W1 = MaterialCalendar.this.m9277W1();
            int m5845Y1 = i6 < 0 ? m9277W1.m5845Y1() : m9277W1.m5847a2();
            MaterialCalendar.this.f7573l0 = this.f7596a.m9404C(m5845Y1);
            this.f7597b.setText(this.f7596a.m9405D(m5845Y1));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$j */
    class ViewOnClickListenerC1623j implements View.OnClickListener {
        ViewOnClickListenerC1623j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.m9280c2();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$k */
    class ViewOnClickListenerC1624k implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ C1647o f7600c;

        ViewOnClickListenerC1624k(C1647o c1647o) {
            this.f7600c = c1647o;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int m5845Y1 = MaterialCalendar.this.m9277W1().m5845Y1() + 1;
            if (m5845Y1 < MaterialCalendar.this.f7577p0.getAdapter().mo6017e()) {
                MaterialCalendar.this.m9278Z1(this.f7600c.m9404C(m5845Y1));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$l */
    interface InterfaceC1625l {
        /* renamed from: a */
        void mo9281a(long j6);
    }

    /* renamed from: O1 */
    private void m9265O1(View view, C1647o c1647o) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C2973g.month_navigation_fragment_toggle);
        materialButton.setTag(f7568x0);
        C0664b1.m3638u0(materialButton, new C1621h());
        View findViewById = view.findViewById(C2973g.month_navigation_previous);
        this.f7578q0 = findViewById;
        findViewById.setTag(f7566v0);
        View findViewById2 = view.findViewById(C2973g.month_navigation_next);
        this.f7579r0 = findViewById2;
        findViewById2.setTag(f7567w0);
        this.f7580s0 = view.findViewById(C2973g.mtrl_calendar_year_selector_frame);
        this.f7581t0 = view.findViewById(C2973g.mtrl_calendar_day_selector_frame);
        m9279a2(CalendarSelector.DAY);
        materialButton.setText(this.f7573l0.m9294s());
        this.f7577p0.m5981l(new C1622i(c1647o, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC1623j());
        this.f7579r0.setOnClickListener(new ViewOnClickListenerC1624k(c1647o));
        this.f7578q0.setOnClickListener(new ViewOnClickListenerC1614a(c1647o));
    }

    /* renamed from: P1 */
    private RecyclerView.AbstractC1098n m9266P1() {
        return new C1620g();
    }

    /* renamed from: U1 */
    static int m9267U1(Context context) {
        return context.getResources().getDimensionPixelSize(C2971e.mtrl_calendar_day_height);
    }

    /* renamed from: V1 */
    private static int m9268V1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C2971e.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(C2971e.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(C2971e.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C2971e.mtrl_calendar_days_of_week_height);
        int i6 = C1646n.f7705k;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C2971e.mtrl_calendar_day_height) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(C2971e.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(C2971e.mtrl_calendar_bottom_padding);
    }

    /* renamed from: X1 */
    public static <T> MaterialCalendar<T> m9269X1(DateSelector<T> dateSelector, int i6, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i6);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.m9222v());
        materialCalendar.m4663w1(bundle);
        return materialCalendar;
    }

    /* renamed from: Y1 */
    private void m9270Y1(int i6) {
        this.f7577p0.post(new RunnableC1615b(i6));
    }

    /* renamed from: b2 */
    private void m9271b2() {
        C0664b1.m3638u0(this.f7577p0, new C1619f());
    }

    @Override // com.google.android.material.datepicker.AbstractC1649q
    /* renamed from: F1 */
    public boolean mo9272F1(AbstractC1648p<S> abstractC1648p) {
        return super.mo9272F1(abstractC1648p);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L0 */
    public void mo4578L0(Bundle bundle) {
        super.mo4578L0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f7569h0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f7570i0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f7571j0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f7572k0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f7573l0);
    }

    /* renamed from: Q1 */
    CalendarConstraints m9273Q1() {
        return this.f7571j0;
    }

    /* renamed from: R1 */
    C1634b m9274R1() {
        return this.f7575n0;
    }

    /* renamed from: S1 */
    Month m9275S1() {
        return this.f7573l0;
    }

    /* renamed from: T1 */
    public DateSelector<S> m9276T1() {
        return this.f7570i0;
    }

    /* renamed from: W1 */
    LinearLayoutManager m9277W1() {
        return (LinearLayoutManager) this.f7577p0.getLayoutManager();
    }

    /* renamed from: Z1 */
    void m9278Z1(Month month) {
        RecyclerView recyclerView;
        int i6;
        C1647o c1647o = (C1647o) this.f7577p0.getAdapter();
        int m9406E = c1647o.m9406E(month);
        int m9406E2 = m9406E - c1647o.m9406E(this.f7573l0);
        boolean z5 = Math.abs(m9406E2) > 3;
        boolean z6 = m9406E2 > 0;
        this.f7573l0 = month;
        if (!z5 || !z6) {
            if (z5) {
                recyclerView = this.f7577p0;
                i6 = m9406E + 3;
            }
            m9270Y1(m9406E);
        }
        recyclerView = this.f7577p0;
        i6 = m9406E - 3;
        recyclerView.m5976i1(i6);
        m9270Y1(m9406E);
    }

    /* renamed from: a2 */
    void m9279a2(CalendarSelector calendarSelector) {
        this.f7574m0 = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f7576o0.getLayoutManager().mo5865x1(((C1656x) this.f7576o0.getAdapter()).m9439D(this.f7573l0.f7607g));
            this.f7580s0.setVisibility(0);
            this.f7581t0.setVisibility(8);
            this.f7578q0.setVisibility(8);
            this.f7579r0.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f7580s0.setVisibility(8);
            this.f7581t0.setVisibility(0);
            this.f7578q0.setVisibility(0);
            this.f7579r0.setVisibility(0);
            m9278Z1(this.f7573l0);
        }
    }

    /* renamed from: c2 */
    void m9280c2() {
        CalendarSelector calendarSelector = this.f7574m0;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            m9279a2(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            m9279a2(calendarSelector2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: p0 */
    public void mo4643p0(Bundle bundle) {
        super.mo4643p0(bundle);
        if (bundle == null) {
            bundle = m4640o();
        }
        this.f7569h0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f7570i0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f7571j0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f7572k0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f7573l0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i6;
        int i7;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m4645q(), this.f7569h0);
        this.f7575n0 = new C1634b(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month m9223w = this.f7571j0.m9223w();
        if (C1643k.m9371k2(contextThemeWrapper)) {
            i6 = C2975i.mtrl_calendar_vertical;
            i7 = 1;
        } else {
            i6 = C2975i.mtrl_calendar_horizontal;
            i7 = 0;
        }
        View inflate = cloneInContext.inflate(i6, viewGroup, false);
        inflate.setMinimumHeight(m9268V1(m4647q1()));
        GridView gridView = (GridView) inflate.findViewById(C2973g.mtrl_calendar_days_of_week);
        C0664b1.m3638u0(gridView, new C1616c());
        int m9220t = this.f7571j0.m9220t();
        gridView.setAdapter((ListAdapter) (m9220t > 0 ? new C1642j(m9220t) : new C1642j()));
        gridView.setNumColumns(m9223w.f7608h);
        gridView.setEnabled(false);
        this.f7577p0 = (RecyclerView) inflate.findViewById(C2973g.mtrl_calendar_months);
        this.f7577p0.setLayoutManager(new C1617d(m4645q(), i7, false, i7));
        this.f7577p0.setTag(f7565u0);
        C1647o c1647o = new C1647o(contextThemeWrapper, this.f7570i0, this.f7571j0, this.f7572k0, new C1618e());
        this.f7577p0.setAdapter(c1647o);
        int integer = contextThemeWrapper.getResources().getInteger(C2974h.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C2973g.mtrl_calendar_year_selector_frame);
        this.f7576o0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f7576o0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f7576o0.setAdapter(new C1656x(this));
            this.f7576o0.m5973h(m9266P1());
        }
        if (inflate.findViewById(C2973g.month_navigation_fragment_toggle) != null) {
            m9265O1(inflate, c1647o);
        }
        if (!C1643k.m9371k2(contextThemeWrapper)) {
            new C1125j().m6651b(this.f7577p0);
        }
        this.f7577p0.m5976i1(c1647o.m9406E(this.f7573l0));
        m9271b2();
        return inflate;
    }
}
