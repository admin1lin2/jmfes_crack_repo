package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.haibin.calendarview.l */
/* loaded from: classes.dex */
final class C1976l extends AbstractC1965a<Month> {

    /* renamed from: i */
    private C1967c f9428i;

    /* renamed from: j */
    private int f9429j;

    /* renamed from: k */
    private int f9430k;

    /* renamed from: com.haibin.calendarview.l$a */
    private static class a extends RecyclerView.AbstractC1086b0 {

        /* renamed from: u */
        YearView f9431u;

        a(View view, C1967c c1967c) {
            super(view);
            YearView yearView = (YearView) view;
            this.f9431u = yearView;
            yearView.setup(c1967c);
        }
    }

    C1976l(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.AbstractC1965a
    /* renamed from: G */
    RecyclerView.AbstractC1086b0 mo11330G(ViewGroup viewGroup, int i6) {
        View defaultYearView;
        if (TextUtils.isEmpty(this.f9428i.m11405X())) {
            defaultYearView = new DefaultYearView(this.f9301h);
        } else {
            try {
                defaultYearView = (YearView) this.f9428i.m11404W().getConstructor(Context.class).newInstance(this.f9301h);
            } catch (Exception e6) {
                e6.printStackTrace();
                defaultYearView = new DefaultYearView(this.f9301h);
            }
        }
        defaultYearView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new a(defaultYearView, this.f9428i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.haibin.calendarview.AbstractC1965a
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo11329F(RecyclerView.AbstractC1086b0 abstractC1086b0, Month month, int i6) {
        YearView yearView = ((a) abstractC1086b0).f9431u;
        yearView.m11311c(month.getYear(), month.getMonth());
        yearView.m11312e(this.f9429j, this.f9430k);
    }

    /* renamed from: J */
    final void m11511J(int i6, int i7) {
        this.f9429j = i6;
        this.f9430k = i7;
    }

    /* renamed from: K */
    final void m11512K(C1967c c1967c) {
        this.f9428i = c1967c;
    }
}
