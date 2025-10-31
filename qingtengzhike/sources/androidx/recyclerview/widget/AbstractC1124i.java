package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.i */
/* loaded from: classes.dex */
public abstract class AbstractC1124i {

    /* renamed from: a */
    protected final RecyclerView.AbstractC1099o f5171a;

    /* renamed from: b */
    private int f5172b;

    /* renamed from: c */
    final Rect f5173c;

    /* renamed from: androidx.recyclerview.widget.i$a */
    class a extends AbstractC1124i {
        a(RecyclerView.AbstractC1099o abstractC1099o) {
            super(abstractC1099o, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: d */
        public int mo6597d(View view) {
            return this.f5171a.m6207T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: e */
        public int mo6598e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f5171a.m6206S(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: f */
        public int mo6599f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f5171a.m6205R(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: g */
        public int mo6600g(View view) {
            return this.f5171a.m6203Q(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: h */
        public int mo6601h() {
            return this.f5171a.m6247o0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: i */
        public int mo6602i() {
            return this.f5171a.m6247o0() - this.f5171a.m6228f0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: j */
        public int mo6603j() {
            return this.f5171a.m6228f0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: k */
        public int mo6604k() {
            return this.f5171a.m6249p0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: l */
        public int mo6605l() {
            return this.f5171a.m6212X();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: m */
        public int mo6606m() {
            return this.f5171a.m6226e0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: n */
        public int mo6607n() {
            return (this.f5171a.m6247o0() - this.f5171a.m6226e0()) - this.f5171a.m6228f0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: p */
        public int mo6609p(View view) {
            this.f5171a.m6245n0(view, true, this.f5173c);
            return this.f5173c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: q */
        public int mo6610q(View view) {
            this.f5171a.m6245n0(view, true, this.f5173c);
            return this.f5173c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: r */
        public void mo6611r(int i6) {
            this.f5171a.mo6180C0(i6);
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$b */
    class b extends AbstractC1124i {
        b(RecyclerView.AbstractC1099o abstractC1099o) {
            super(abstractC1099o, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: d */
        public int mo6597d(View view) {
            return this.f5171a.m6200O(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: e */
        public int mo6598e(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f5171a.m6205R(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: f */
        public int mo6599f(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.f5171a.m6206S(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: g */
        public int mo6600g(View view) {
            return this.f5171a.m6208U(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: h */
        public int mo6601h() {
            return this.f5171a.m6211W();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: i */
        public int mo6602i() {
            return this.f5171a.m6211W() - this.f5171a.m6224d0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: j */
        public int mo6603j() {
            return this.f5171a.m6224d0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: k */
        public int mo6604k() {
            return this.f5171a.m6212X();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: l */
        public int mo6605l() {
            return this.f5171a.m6249p0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: m */
        public int mo6606m() {
            return this.f5171a.m6230g0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: n */
        public int mo6607n() {
            return (this.f5171a.m6211W() - this.f5171a.m6230g0()) - this.f5171a.m6224d0();
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: p */
        public int mo6609p(View view) {
            this.f5171a.m6245n0(view, true, this.f5173c);
            return this.f5173c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: q */
        public int mo6610q(View view) {
            this.f5171a.m6245n0(view, true, this.f5173c);
            return this.f5173c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC1124i
        /* renamed from: r */
        public void mo6611r(int i6) {
            this.f5171a.mo6181D0(i6);
        }
    }

    private AbstractC1124i(RecyclerView.AbstractC1099o abstractC1099o) {
        this.f5172b = Integer.MIN_VALUE;
        this.f5173c = new Rect();
        this.f5171a = abstractC1099o;
    }

    /* synthetic */ AbstractC1124i(RecyclerView.AbstractC1099o abstractC1099o, a aVar) {
        this(abstractC1099o);
    }

    /* renamed from: a */
    public static AbstractC1124i m6594a(RecyclerView.AbstractC1099o abstractC1099o) {
        return new a(abstractC1099o);
    }

    /* renamed from: b */
    public static AbstractC1124i m6595b(RecyclerView.AbstractC1099o abstractC1099o, int i6) {
        if (i6 == 0) {
            return m6594a(abstractC1099o);
        }
        if (i6 == 1) {
            return m6596c(abstractC1099o);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: c */
    public static AbstractC1124i m6596c(RecyclerView.AbstractC1099o abstractC1099o) {
        return new b(abstractC1099o);
    }

    /* renamed from: d */
    public abstract int mo6597d(View view);

    /* renamed from: e */
    public abstract int mo6598e(View view);

    /* renamed from: f */
    public abstract int mo6599f(View view);

    /* renamed from: g */
    public abstract int mo6600g(View view);

    /* renamed from: h */
    public abstract int mo6601h();

    /* renamed from: i */
    public abstract int mo6602i();

    /* renamed from: j */
    public abstract int mo6603j();

    /* renamed from: k */
    public abstract int mo6604k();

    /* renamed from: l */
    public abstract int mo6605l();

    /* renamed from: m */
    public abstract int mo6606m();

    /* renamed from: n */
    public abstract int mo6607n();

    /* renamed from: o */
    public int m6608o() {
        if (Integer.MIN_VALUE == this.f5172b) {
            return 0;
        }
        return mo6607n() - this.f5172b;
    }

    /* renamed from: p */
    public abstract int mo6609p(View view);

    /* renamed from: q */
    public abstract int mo6610q(View view);

    /* renamed from: r */
    public abstract void mo6611r(int i6);

    /* renamed from: s */
    public void m6612s() {
        this.f5172b = mo6607n();
    }
}
