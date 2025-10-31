package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import p088m2.C2975i;

/* renamed from: com.google.android.material.datepicker.x */
/* loaded from: classes.dex */
class C1656x extends RecyclerView.Adapter<b> {

    /* renamed from: d */
    private final MaterialCalendar<?> f7728d;

    /* renamed from: com.google.android.material.datepicker.x$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ int f7729c;

        a(int i6) {
            this.f7729c = i6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1656x.this.f7728d.m9278Z1(C1656x.this.f7728d.m9273Q1().m9217q(Month.m9287m(this.f7729c, C1656x.this.f7728d.m9275S1().f7606f)));
            C1656x.this.f7728d.m9279a2(MaterialCalendar.CalendarSelector.DAY);
        }
    }

    /* renamed from: com.google.android.material.datepicker.x$b */
    public static class b extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        final TextView f7731u;

        b(TextView textView) {
            super(textView);
            this.f7731u = textView;
        }
    }

    C1656x(MaterialCalendar<?> materialCalendar) {
        this.f7728d = materialCalendar;
    }

    /* renamed from: C */
    private View.OnClickListener m9438C(int i6) {
        return new a(i6);
    }

    /* renamed from: D */
    int m9439D(int i6) {
        return i6 - this.f7728d.m9273Q1().m9223w().f7607g;
    }

    /* renamed from: E */
    int m9440E(int i6) {
        return this.f7728d.m9273Q1().m9223w().f7607g + i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo6029q(b bVar, int i6) {
        int m9440E = m9440E(i6);
        bVar.f7731u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(m9440E)));
        TextView textView = bVar.f7731u;
        textView.setContentDescription(C1641i.m9347k(textView.getContext(), m9440E));
        C1634b m9274R1 = this.f7728d.m9274R1();
        Calendar m9430o = C1655w.m9430o();
        C1633a c1633a = m9430o.get(1) == m9440E ? m9274R1.f7645f : m9274R1.f7643d;
        Iterator<Long> it = this.f7728d.m9276T1().mo9241h().iterator();
        while (it.hasNext()) {
            m9430o.setTimeInMillis(it.next().longValue());
            if (m9430o.get(1) == m9440E) {
                c1633a = m9274R1.f7644e;
            }
        }
        c1633a.m9325d(bVar.f7731u);
        bVar.f7731u.setOnClickListener(m9438C(m9440E));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public b mo6031s(ViewGroup viewGroup, int i6) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2975i.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f7728d.m9273Q1().m9224x();
    }
}
