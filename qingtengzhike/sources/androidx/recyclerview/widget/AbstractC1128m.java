package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: classes.dex */
public abstract class AbstractC1128m extends RecyclerView.AbstractC1096l {

    /* renamed from: g */
    boolean f5181g = true;

    /* renamed from: A */
    public abstract boolean mo6530A(RecyclerView.AbstractC1086b0 abstractC1086b0);

    /* renamed from: B */
    public abstract boolean mo6531B(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1086b0 abstractC1086b02, int i6, int i7, int i8, int i9);

    /* renamed from: C */
    public abstract boolean mo6532C(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6, int i7, int i8, int i9);

    /* renamed from: D */
    public abstract boolean mo6533D(RecyclerView.AbstractC1086b0 abstractC1086b0);

    /* renamed from: E */
    public final void m6631E(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6639M(abstractC1086b0);
        m6136h(abstractC1086b0);
    }

    /* renamed from: F */
    public final void m6632F(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6640N(abstractC1086b0);
    }

    /* renamed from: G */
    public final void m6633G(RecyclerView.AbstractC1086b0 abstractC1086b0, boolean z5) {
        m6641O(abstractC1086b0, z5);
        m6136h(abstractC1086b0);
    }

    /* renamed from: H */
    public final void m6634H(RecyclerView.AbstractC1086b0 abstractC1086b0, boolean z5) {
        m6642P(abstractC1086b0, z5);
    }

    /* renamed from: I */
    public final void m6635I(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6643Q(abstractC1086b0);
        m6136h(abstractC1086b0);
    }

    /* renamed from: J */
    public final void m6636J(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6644R(abstractC1086b0);
    }

    /* renamed from: K */
    public final void m6637K(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6645S(abstractC1086b0);
        m6136h(abstractC1086b0);
    }

    /* renamed from: L */
    public final void m6638L(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6646T(abstractC1086b0);
    }

    /* renamed from: M */
    public void m6639M(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: N */
    public void m6640N(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: O */
    public void m6641O(RecyclerView.AbstractC1086b0 abstractC1086b0, boolean z5) {
    }

    /* renamed from: P */
    public void m6642P(RecyclerView.AbstractC1086b0 abstractC1086b0, boolean z5) {
    }

    /* renamed from: Q */
    public void m6643Q(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: R */
    public void m6644R(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: S */
    public void m6645S(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: T */
    public void m6646T(RecyclerView.AbstractC1086b0 abstractC1086b0) {
    }

    /* renamed from: U */
    public void m6647U(boolean z5) {
        this.f5181g = z5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: a */
    public boolean mo6130a(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2) {
        int i6;
        int i7;
        return (cVar == null || ((i6 = cVar.f4902a) == (i7 = cVar2.f4902a) && cVar.f4903b == cVar2.f4903b)) ? mo6530A(abstractC1086b0) : mo6532C(abstractC1086b0, i6, cVar.f4903b, i7, cVar2.f4903b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: b */
    public boolean mo6131b(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1086b0 abstractC1086b02, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2) {
        int i6;
        int i7;
        int i8 = cVar.f4902a;
        int i9 = cVar.f4903b;
        if (abstractC1086b02.m6065L()) {
            int i10 = cVar.f4902a;
            i7 = cVar.f4903b;
            i6 = i10;
        } else {
            i6 = cVar2.f4902a;
            i7 = cVar2.f4903b;
        }
        return mo6531B(abstractC1086b0, abstractC1086b02, i8, i9, i6, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: c */
    public boolean mo6132c(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2) {
        int i6 = cVar.f4902a;
        int i7 = cVar.f4903b;
        View view = abstractC1086b0.f4873a;
        int left = cVar2 == null ? view.getLeft() : cVar2.f4902a;
        int top = cVar2 == null ? view.getTop() : cVar2.f4903b;
        if (abstractC1086b0.m6090x() || (i6 == left && i7 == top)) {
            return mo6533D(abstractC1086b0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo6532C(abstractC1086b0, i6, i7, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: d */
    public boolean mo6133d(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2) {
        int i6 = cVar.f4902a;
        int i7 = cVar2.f4902a;
        if (i6 != i7 || cVar.f4903b != cVar2.f4903b) {
            return mo6532C(abstractC1086b0, i6, cVar.f4903b, i7, cVar2.f4903b);
        }
        m6635I(abstractC1086b0);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l
    /* renamed from: f */
    public boolean mo6134f(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        return !this.f5181g || abstractC1086b0.m6088v();
    }
}
