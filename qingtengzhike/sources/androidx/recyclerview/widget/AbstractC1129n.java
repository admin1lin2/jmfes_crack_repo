package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes.dex */
public abstract class AbstractC1129n extends RecyclerView.AbstractC1101q {

    /* renamed from: a */
    RecyclerView f5182a;

    /* renamed from: b */
    private Scroller f5183b;

    /* renamed from: c */
    private final RecyclerView.AbstractC1103s f5184c = new a();

    /* renamed from: androidx.recyclerview.widget.n$a */
    class a extends RecyclerView.AbstractC1103s {

        /* renamed from: a */
        boolean f5185a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
        /* renamed from: a */
        public void mo6279a(RecyclerView recyclerView, int i6) {
            super.mo6279a(recyclerView, i6);
            if (i6 == 0 && this.f5185a) {
                this.f5185a = false;
                AbstractC1129n.this.m6652j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
        /* renamed from: b */
        public void mo6280b(RecyclerView recyclerView, int i6, int i7) {
            if (i6 == 0 && i7 == 0) {
                return;
            }
            this.f5185a = true;
        }
    }

    /* renamed from: e */
    private void m6648e() {
        this.f5182a.m5962Z0(this.f5184c);
        this.f5182a.setOnFlingListener(null);
    }

    /* renamed from: h */
    private void m6649h() {
        if (this.f5182a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f5182a.m5981l(this.f5184c);
        this.f5182a.setOnFlingListener(this);
    }

    /* renamed from: i */
    private boolean m6650i(RecyclerView.AbstractC1099o abstractC1099o, int i6, int i7) {
        RecyclerView.AbstractC1108x mo6621d;
        int mo6623g;
        if (!(abstractC1099o instanceof RecyclerView.AbstractC1108x.b) || (mo6621d = mo6621d(abstractC1099o)) == null || (mo6623g = mo6623g(abstractC1099o, i6, i7)) == -1) {
            return false;
        }
        mo6621d.m6349p(mo6623g);
        abstractC1099o.m6194J1(mo6621d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1101q
    /* renamed from: a */
    public boolean mo6275a(int i6, int i7) {
        RecyclerView.AbstractC1099o layoutManager = this.f5182a.getLayoutManager();
        if (layoutManager == null || this.f5182a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f5182a.getMinFlingVelocity();
        return (Math.abs(i7) > minFlingVelocity || Math.abs(i6) > minFlingVelocity) && m6650i(layoutManager, i6, i7);
    }

    /* renamed from: b */
    public void m6651b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5182a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m6648e();
        }
        this.f5182a = recyclerView;
        if (recyclerView != null) {
            m6649h();
            this.f5183b = new Scroller(this.f5182a.getContext(), new DecelerateInterpolator());
            m6652j();
        }
    }

    /* renamed from: c */
    public abstract int[] mo6620c(RecyclerView.AbstractC1099o abstractC1099o, View view);

    /* renamed from: d */
    protected abstract RecyclerView.AbstractC1108x mo6621d(RecyclerView.AbstractC1099o abstractC1099o);

    /* renamed from: f */
    public abstract View mo6622f(RecyclerView.AbstractC1099o abstractC1099o);

    /* renamed from: g */
    public abstract int mo6623g(RecyclerView.AbstractC1099o abstractC1099o, int i6, int i7);

    /* renamed from: j */
    void m6652j() {
        RecyclerView.AbstractC1099o layoutManager;
        View mo6622f;
        RecyclerView recyclerView = this.f5182a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (mo6622f = mo6622f(layoutManager)) == null) {
            return;
        }
        int[] mo6620c = mo6620c(layoutManager, mo6622f);
        int i6 = mo6620c[0];
        if (i6 == 0 && mo6620c[1] == 0) {
            return;
        }
        this.f5182a.m5985m1(i6, mo6620c[1]);
    }
}
