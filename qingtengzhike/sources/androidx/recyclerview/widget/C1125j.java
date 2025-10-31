package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes.dex */
public class C1125j extends AbstractC1129n {

    /* renamed from: d */
    private AbstractC1124i f5174d;

    /* renamed from: e */
    private AbstractC1124i f5175e;

    /* renamed from: androidx.recyclerview.widget.j$a */
    class a extends C1122g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1122g, androidx.recyclerview.widget.RecyclerView.AbstractC1108x
        /* renamed from: o */
        protected void mo6348o(View view, RecyclerView.C1109y c1109y, RecyclerView.AbstractC1108x.a aVar) {
            C1125j c1125j = C1125j.this;
            int[] mo6620c = c1125j.mo6620c(c1125j.f5182a.getLayoutManager(), view);
            int i6 = mo6620c[0];
            int i7 = mo6620c[1];
            int m6585w = m6585w(Math.max(Math.abs(i6), Math.abs(i7)));
            if (m6585w > 0) {
                aVar.m6356d(i6, i7, m6585w, this.f5163j);
            }
        }

        @Override // androidx.recyclerview.widget.C1122g
        /* renamed from: v */
        protected float mo6584v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C1122g
        /* renamed from: x */
        protected int mo6586x(int i6) {
            return Math.min(100, super.mo6586x(i6));
        }
    }

    /* renamed from: k */
    private int m6613k(View view, AbstractC1124i abstractC1124i) {
        return (abstractC1124i.mo6600g(view) + (abstractC1124i.mo6598e(view) / 2)) - (abstractC1124i.mo6606m() + (abstractC1124i.mo6607n() / 2));
    }

    /* renamed from: l */
    private View m6614l(RecyclerView.AbstractC1099o abstractC1099o, AbstractC1124i abstractC1124i) {
        int m6193J = abstractC1099o.m6193J();
        View view = null;
        if (m6193J == 0) {
            return null;
        }
        int mo6606m = abstractC1124i.mo6606m() + (abstractC1124i.mo6607n() / 2);
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < m6193J; i7++) {
            View m6192I = abstractC1099o.m6192I(i7);
            int abs = Math.abs((abstractC1124i.mo6600g(m6192I) + (abstractC1124i.mo6598e(m6192I) / 2)) - mo6606m);
            if (abs < i6) {
                view = m6192I;
                i6 = abs;
            }
        }
        return view;
    }

    /* renamed from: m */
    private AbstractC1124i m6615m(RecyclerView.AbstractC1099o abstractC1099o) {
        AbstractC1124i abstractC1124i = this.f5175e;
        if (abstractC1124i == null || abstractC1124i.f5171a != abstractC1099o) {
            this.f5175e = AbstractC1124i.m6594a(abstractC1099o);
        }
        return this.f5175e;
    }

    /* renamed from: n */
    private AbstractC1124i m6616n(RecyclerView.AbstractC1099o abstractC1099o) {
        if (abstractC1099o.mo5855l()) {
            return m6617o(abstractC1099o);
        }
        if (abstractC1099o.mo5853k()) {
            return m6615m(abstractC1099o);
        }
        return null;
    }

    /* renamed from: o */
    private AbstractC1124i m6617o(RecyclerView.AbstractC1099o abstractC1099o) {
        AbstractC1124i abstractC1124i = this.f5174d;
        if (abstractC1124i == null || abstractC1124i.f5171a != abstractC1099o) {
            this.f5174d = AbstractC1124i.m6596c(abstractC1099o);
        }
        return this.f5174d;
    }

    /* renamed from: p */
    private boolean m6618p(RecyclerView.AbstractC1099o abstractC1099o, int i6, int i7) {
        return abstractC1099o.mo5853k() ? i6 > 0 : i7 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    private boolean m6619q(RecyclerView.AbstractC1099o abstractC1099o) {
        PointF mo5846a;
        int m6213Y = abstractC1099o.m6213Y();
        if (!(abstractC1099o instanceof RecyclerView.AbstractC1108x.b) || (mo5846a = ((RecyclerView.AbstractC1108x.b) abstractC1099o).mo5846a(m6213Y - 1)) == null) {
            return false;
        }
        return mo5846a.x < 0.0f || mo5846a.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC1129n
    /* renamed from: c */
    public int[] mo6620c(RecyclerView.AbstractC1099o abstractC1099o, View view) {
        int[] iArr = new int[2];
        if (abstractC1099o.mo5853k()) {
            iArr[0] = m6613k(view, m6615m(abstractC1099o));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1099o.mo5855l()) {
            iArr[1] = m6613k(view, m6617o(abstractC1099o));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1129n
    /* renamed from: d */
    protected RecyclerView.AbstractC1108x mo6621d(RecyclerView.AbstractC1099o abstractC1099o) {
        if (abstractC1099o instanceof RecyclerView.AbstractC1108x.b) {
            return new a(this.f5182a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1129n
    /* renamed from: f */
    public View mo6622f(RecyclerView.AbstractC1099o abstractC1099o) {
        AbstractC1124i m6615m;
        if (abstractC1099o.mo5855l()) {
            m6615m = m6617o(abstractC1099o);
        } else {
            if (!abstractC1099o.mo5853k()) {
                return null;
            }
            m6615m = m6615m(abstractC1099o);
        }
        return m6614l(abstractC1099o, m6615m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1129n
    /* renamed from: g */
    public int mo6623g(RecyclerView.AbstractC1099o abstractC1099o, int i6, int i7) {
        AbstractC1124i m6616n;
        int m6213Y = abstractC1099o.m6213Y();
        if (m6213Y == 0 || (m6616n = m6616n(abstractC1099o)) == null) {
            return -1;
        }
        int m6193J = abstractC1099o.m6193J();
        View view = null;
        View view2 = null;
        int i8 = Integer.MIN_VALUE;
        int i9 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < m6193J; i10++) {
            View m6192I = abstractC1099o.m6192I(i10);
            if (m6192I != null) {
                int m6613k = m6613k(m6192I, m6616n);
                if (m6613k <= 0 && m6613k > i8) {
                    view2 = m6192I;
                    i8 = m6613k;
                }
                if (m6613k >= 0 && m6613k < i9) {
                    view = m6192I;
                    i9 = m6613k;
                }
            }
        }
        boolean m6618p = m6618p(abstractC1099o, i6, i7);
        if (m6618p && view != null) {
            return abstractC1099o.m6233h0(view);
        }
        if (!m6618p && view2 != null) {
            return abstractC1099o.m6233h0(view2);
        }
        if (m6618p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int m6233h0 = abstractC1099o.m6233h0(view) + (m6619q(abstractC1099o) == m6618p ? -1 : 1);
        if (m6233h0 < 0 || m6233h0 >= m6213Y) {
            return -1;
        }
        return m6233h0;
    }
}
