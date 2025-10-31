package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.haibin.calendarview.a */
/* loaded from: classes.dex */
abstract class AbstractC1965a<T> extends RecyclerView.Adapter {

    /* renamed from: d */
    LayoutInflater f9297d;

    /* renamed from: f */
    private c f9299f;

    /* renamed from: h */
    Context f9301h;

    /* renamed from: e */
    private List<T> f9298e = new ArrayList();

    /* renamed from: g */
    private b f9300g = new a();

    /* renamed from: com.haibin.calendarview.a$a */
    class a extends b {
        a() {
        }

        @Override // com.haibin.calendarview.AbstractC1965a.b
        /* renamed from: a */
        public void mo11332a(int i6, long j6) {
            if (AbstractC1965a.this.f9299f != null) {
                AbstractC1965a.this.f9299f.mo11304a(i6, j6);
            }
        }
    }

    /* renamed from: com.haibin.calendarview.a$b */
    static abstract class b implements View.OnClickListener {
        b() {
        }

        /* renamed from: a */
        public abstract void mo11332a(int i6, long j6);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecyclerView.AbstractC1086b0 abstractC1086b0 = (RecyclerView.AbstractC1086b0) view.getTag();
            mo11332a(abstractC1086b0.m6077k(), abstractC1086b0.m6079m());
        }
    }

    /* renamed from: com.haibin.calendarview.a$c */
    interface c {
        /* renamed from: a */
        void mo11304a(int i6, long j6);
    }

    AbstractC1965a(Context context) {
        this.f9301h = context;
        this.f9297d = LayoutInflater.from(context);
    }

    /* renamed from: C */
    final void m11326C(T t5) {
        if (t5 != null) {
            this.f9298e.add(t5);
            m6023k(this.f9298e.size());
        }
    }

    /* renamed from: D */
    final T m11327D(int i6) {
        if (i6 < 0 || i6 >= this.f9298e.size()) {
            return null;
        }
        return this.f9298e.get(i6);
    }

    /* renamed from: E */
    final List<T> m11328E() {
        return this.f9298e;
    }

    /* renamed from: F */
    abstract void mo11329F(RecyclerView.AbstractC1086b0 abstractC1086b0, T t5, int i6);

    /* renamed from: G */
    abstract RecyclerView.AbstractC1086b0 mo11330G(ViewGroup viewGroup, int i6);

    /* renamed from: H */
    void m11331H(c cVar) {
        this.f9299f = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: e */
    public int mo6017e() {
        return this.f9298e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: q */
    public void mo6029q(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6) {
        mo11329F(abstractC1086b0, this.f9298e.get(i6), i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s */
    public RecyclerView.AbstractC1086b0 mo6031s(ViewGroup viewGroup, int i6) {
        RecyclerView.AbstractC1086b0 mo11330G = mo11330G(viewGroup, i6);
        if (mo11330G != null) {
            mo11330G.f4873a.setTag(mo11330G);
            mo11330G.f4873a.setOnClickListener(this.f9300g);
        }
        return mo11330G;
    }
}
