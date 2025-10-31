package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.C0664b1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import p088m2.C2973g;
import p088m2.C2975i;

/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
class C1647o extends RecyclerView.Adapter<b> {

    /* renamed from: d */
    private final CalendarConstraints f7713d;

    /* renamed from: e */
    private final DateSelector<?> f7714e;

    /* renamed from: f */
    private final DayViewDecorator f7715f;

    /* renamed from: g */
    private final MaterialCalendar.InterfaceC1625l f7716g;

    /* renamed from: h */
    private final int f7717h;

    /* renamed from: com.google.android.material.datepicker.o$a */
    class a implements AdapterView.OnItemClickListener {

        /* renamed from: c */
        final /* synthetic */ MaterialCalendarGridView f7718c;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f7718c = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
            if (this.f7718c.getAdapter().m9402r(i6)) {
                C1647o.this.f7716g.mo9281a(this.f7718c.getAdapter().getItem(i6).longValue());
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.o$b */
    public static class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        final TextView f7720u;

        /* renamed from: v */
        final MaterialCalendarGridView f7721v;

        b(LinearLayout linearLayout, boolean z5) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C2973g.month_title);
            this.f7720u = textView;
            C0664b1.m3640v0(textView, true);
            this.f7721v = (MaterialCalendarGridView) linearLayout.findViewById(C2973g.month_grid);
            if (z5) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    C1647o(Context context, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, MaterialCalendar.InterfaceC1625l interfaceC1625l) {
        Month m9223w = calendarConstraints.m9223w();
        Month m9219s = calendarConstraints.m9219s();
        Month m9222v = calendarConstraints.m9222v();
        if (m9223w.compareTo(m9222v) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (m9222v.compareTo(m9219s) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f7717h = (C1646n.f7705k * MaterialCalendar.m9267U1(context)) + (C1643k.m9371k2(context) ? MaterialCalendar.m9267U1(context) : 0);
        this.f7713d = calendarConstraints;
        this.f7714e = dateSelector;
        this.f7715f = dayViewDecorator;
        this.f7716g = interfaceC1625l;
        m6038z(true);
    }

    /* renamed from: C */
    Month m9404C(int i6) {
        return this.f7713d.m9223w().m9296u(i6);
    }

    /* renamed from: D */
    CharSequence m9405D(int i6) {
        return m9404C(i6).m9294s();
    }

    /* renamed from: E */
    int m9406E(Month month) {
        return this.f7713d.m9223w().m9297v(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        Month m9296u = this.f7713d.m9223w().m9296u(i6);
        bVar.f7720u.setText(m9296u.m9294s());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f7721v.findViewById(C2973g.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !m9296u.equals(materialCalendarGridView.getAdapter().f7707c)) {
            C1646n c1646n = new C1646n(m9296u, this.f7714e, this.f7713d, this.f7715f);
            materialCalendarGridView.setNumColumns(m9296u.f7608h);
            materialCalendarGridView.setAdapter((ListAdapter) c1646n);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m9401q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C2975i.mtrl_calendar_month_labeled, viewGroup, false);
        if (!C1643k.m9371k2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f7717h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f7713d.m9221u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: f */
    public long mo6018f(int i6) {
        return this.f7713d.m9223w().m9296u(i6).m9295t();
    }
}
