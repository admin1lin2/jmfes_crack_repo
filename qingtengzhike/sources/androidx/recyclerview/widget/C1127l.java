package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes.dex */
class C1127l {
    /* renamed from: a */
    static int m6628a(RecyclerView.C1109y c1109y, AbstractC1124i abstractC1124i, View view, View view2, RecyclerView.AbstractC1099o abstractC1099o, boolean z5) {
        if (abstractC1099o.m6193J() == 0 || c1109y.m6358b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return Math.abs(abstractC1099o.m6233h0(view) - abstractC1099o.m6233h0(view2)) + 1;
        }
        return Math.min(abstractC1124i.mo6607n(), abstractC1124i.mo6597d(view2) - abstractC1124i.mo6600g(view));
    }

    /* renamed from: b */
    static int m6629b(RecyclerView.C1109y c1109y, AbstractC1124i abstractC1124i, View view, View view2, RecyclerView.AbstractC1099o abstractC1099o, boolean z5, boolean z6) {
        if (abstractC1099o.m6193J() == 0 || c1109y.m6358b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z6 ? Math.max(0, (c1109y.m6358b() - Math.max(abstractC1099o.m6233h0(view), abstractC1099o.m6233h0(view2))) - 1) : Math.max(0, Math.min(abstractC1099o.m6233h0(view), abstractC1099o.m6233h0(view2)));
        if (z5) {
            return Math.round((max * (Math.abs(abstractC1124i.mo6597d(view2) - abstractC1124i.mo6600g(view)) / (Math.abs(abstractC1099o.m6233h0(view) - abstractC1099o.m6233h0(view2)) + 1))) + (abstractC1124i.mo6606m() - abstractC1124i.mo6600g(view)));
        }
        return max;
    }

    /* renamed from: c */
    static int m6630c(RecyclerView.C1109y c1109y, AbstractC1124i abstractC1124i, View view, View view2, RecyclerView.AbstractC1099o abstractC1099o, boolean z5) {
        if (abstractC1099o.m6193J() == 0 || c1109y.m6358b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return c1109y.m6358b();
        }
        return (int) (((abstractC1124i.mo6597d(view2) - abstractC1124i.mo6600g(view)) / (Math.abs(abstractC1099o.m6233h0(view) - abstractC1099o.m6233h0(view2)) + 1)) * c1109y.m6358b());
    }
}
