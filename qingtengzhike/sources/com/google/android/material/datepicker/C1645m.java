package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* renamed from: com.google.android.material.datepicker.m */
/* loaded from: classes.dex */
public final class C1645m<S> extends AbstractC1649q<S> {

    /* renamed from: h0 */
    private int f7701h0;

    /* renamed from: i0 */
    private DateSelector<S> f7702i0;

    /* renamed from: j0 */
    private CalendarConstraints f7703j0;

    /* renamed from: com.google.android.material.datepicker.m$a */
    class a extends AbstractC1648p<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC1648p
        /* renamed from: a */
        public void mo9381a() {
            Iterator<AbstractC1648p<S>> it = C1645m.this.f7722g0.iterator();
            while (it.hasNext()) {
                it.next().mo9381a();
            }
        }

        @Override // com.google.android.material.datepicker.AbstractC1648p
        /* renamed from: b */
        public void mo9382b(S s5) {
            Iterator<AbstractC1648p<S>> it = C1645m.this.f7722g0.iterator();
            while (it.hasNext()) {
                it.next().mo9382b(s5);
            }
        }
    }

    /* renamed from: H1 */
    static <T> C1645m<T> m9384H1(DateSelector<T> dateSelector, int i6, CalendarConstraints calendarConstraints) {
        C1645m<T> c1645m = new C1645m<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i6);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        c1645m.m4663w1(bundle);
        return c1645m;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L0 */
    public void mo4578L0(Bundle bundle) {
        super.mo4578L0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f7701h0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f7702i0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f7703j0);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: p0 */
    public void mo4643p0(Bundle bundle) {
        super.mo4643p0(bundle);
        if (bundle == null) {
            bundle = m4640o();
        }
        this.f7701h0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f7702i0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f7703j0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t0 */
    public View mo4654t0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f7702i0.mo9244k(layoutInflater.cloneInContext(new ContextThemeWrapper(m4645q(), this.f7701h0)), viewGroup, bundle, this.f7703j0, new a());
    }
}
