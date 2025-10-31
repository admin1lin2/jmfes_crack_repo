package androidx.recyclerview.widget;

import androidx.core.util.C0620f;
import androidx.core.util.InterfaceC0619e;
import androidx.recyclerview.widget.RecyclerView;
import p071k.C2610d;
import p071k.C2613g;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
class C1131p {

    /* renamed from: a */
    final C2613g<RecyclerView.AbstractC1086b0, a> f5194a = new C2613g<>();

    /* renamed from: b */
    final C2610d<RecyclerView.AbstractC1086b0> f5195b = new C2610d<>();

    /* renamed from: androidx.recyclerview.widget.p$a */
    static class a {

        /* renamed from: d */
        static InterfaceC0619e<a> f5196d = new C0620f(20);

        /* renamed from: a */
        int f5197a;

        /* renamed from: b */
        RecyclerView.AbstractC1096l.c f5198b;

        /* renamed from: c */
        RecyclerView.AbstractC1096l.c f5199c;

        private a() {
        }

        /* renamed from: a */
        static void m6677a() {
            while (f5196d.mo81b() != null) {
            }
        }

        /* renamed from: b */
        static a m6678b() {
            a mo81b = f5196d.mo81b();
            return mo81b == null ? new a() : mo81b;
        }

        /* renamed from: c */
        static void m6679c(a aVar) {
            aVar.f5197a = 0;
            aVar.f5198b = null;
            aVar.f5199c = null;
            f5196d.mo80a(aVar);
        }
    }

    /* renamed from: androidx.recyclerview.widget.p$b */
    interface b {
        /* renamed from: a */
        void mo6093a(RecyclerView.AbstractC1086b0 abstractC1086b0);

        /* renamed from: b */
        void mo6094b(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2);

        /* renamed from: c */
        void mo6095c(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2);

        /* renamed from: d */
        void mo6096d(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar, RecyclerView.AbstractC1096l.c cVar2);
    }

    C1131p() {
    }

    /* renamed from: l */
    private RecyclerView.AbstractC1096l.c m6660l(RecyclerView.AbstractC1086b0 abstractC1086b0, int i6) {
        a m13886m;
        RecyclerView.AbstractC1096l.c cVar;
        int m13879f = this.f5194a.m13879f(abstractC1086b0);
        if (m13879f >= 0 && (m13886m = this.f5194a.m13886m(m13879f)) != null) {
            int i7 = m13886m.f5197a;
            if ((i7 & i6) != 0) {
                int i8 = (~i6) & i7;
                m13886m.f5197a = i8;
                if (i6 == 4) {
                    cVar = m13886m.f5198b;
                } else {
                    if (i6 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = m13886m.f5199c;
                }
                if ((i8 & 12) == 0) {
                    this.f5194a.mo13884k(m13879f);
                    a.m6679c(m13886m);
                }
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    void m6661a(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar) {
        a aVar = this.f5194a.get(abstractC1086b0);
        if (aVar == null) {
            aVar = a.m6678b();
            this.f5194a.put(abstractC1086b0, aVar);
        }
        aVar.f5197a |= 2;
        aVar.f5198b = cVar;
    }

    /* renamed from: b */
    void m6662b(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        a aVar = this.f5194a.get(abstractC1086b0);
        if (aVar == null) {
            aVar = a.m6678b();
            this.f5194a.put(abstractC1086b0, aVar);
        }
        aVar.f5197a |= 1;
    }

    /* renamed from: c */
    void m6663c(long j6, RecyclerView.AbstractC1086b0 abstractC1086b0) {
        this.f5195b.m13851j(j6, abstractC1086b0);
    }

    /* renamed from: d */
    void m6664d(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar) {
        a aVar = this.f5194a.get(abstractC1086b0);
        if (aVar == null) {
            aVar = a.m6678b();
            this.f5194a.put(abstractC1086b0, aVar);
        }
        aVar.f5199c = cVar;
        aVar.f5197a |= 8;
    }

    /* renamed from: e */
    void m6665e(RecyclerView.AbstractC1086b0 abstractC1086b0, RecyclerView.AbstractC1096l.c cVar) {
        a aVar = this.f5194a.get(abstractC1086b0);
        if (aVar == null) {
            aVar = a.m6678b();
            this.f5194a.put(abstractC1086b0, aVar);
        }
        aVar.f5198b = cVar;
        aVar.f5197a |= 4;
    }

    /* renamed from: f */
    void m6666f() {
        this.f5194a.clear();
        this.f5195b.m13845b();
    }

    /* renamed from: g */
    RecyclerView.AbstractC1086b0 m6667g(long j6) {
        return this.f5195b.m13847e(j6);
    }

    /* renamed from: h */
    boolean m6668h(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        a aVar = this.f5194a.get(abstractC1086b0);
        return (aVar == null || (aVar.f5197a & 1) == 0) ? false : true;
    }

    /* renamed from: i */
    boolean m6669i(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        a aVar = this.f5194a.get(abstractC1086b0);
        return (aVar == null || (aVar.f5197a & 4) == 0) ? false : true;
    }

    /* renamed from: j */
    void m6670j() {
        a.m6677a();
    }

    /* renamed from: k */
    public void m6671k(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        m6675p(abstractC1086b0);
    }

    /* renamed from: m */
    RecyclerView.AbstractC1096l.c m6672m(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        return m6660l(abstractC1086b0, 8);
    }

    /* renamed from: n */
    RecyclerView.AbstractC1096l.c m6673n(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        return m6660l(abstractC1086b0, 4);
    }

    /* renamed from: o */
    void m6674o(b bVar) {
        RecyclerView.AbstractC1096l.c cVar;
        RecyclerView.AbstractC1096l.c cVar2;
        for (int size = this.f5194a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC1086b0 m13882i = this.f5194a.m13882i(size);
            a mo13884k = this.f5194a.mo13884k(size);
            int i6 = mo13884k.f5197a;
            if ((i6 & 3) != 3) {
                if ((i6 & 1) != 0) {
                    cVar = mo13884k.f5198b;
                    cVar2 = cVar != null ? mo13884k.f5199c : null;
                } else {
                    if ((i6 & 14) != 14) {
                        if ((i6 & 12) == 12) {
                            bVar.mo6096d(m13882i, mo13884k.f5198b, mo13884k.f5199c);
                        } else if ((i6 & 4) != 0) {
                            cVar = mo13884k.f5198b;
                        } else if ((i6 & 8) == 0) {
                        }
                        a.m6679c(mo13884k);
                    }
                    bVar.mo6094b(m13882i, mo13884k.f5198b, mo13884k.f5199c);
                    a.m6679c(mo13884k);
                }
                bVar.mo6095c(m13882i, cVar, cVar2);
                a.m6679c(mo13884k);
            }
            bVar.mo6093a(m13882i);
            a.m6679c(mo13884k);
        }
    }

    /* renamed from: p */
    void m6675p(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        a aVar = this.f5194a.get(abstractC1086b0);
        if (aVar == null) {
            return;
        }
        aVar.f5197a &= -2;
    }

    /* renamed from: q */
    void m6676q(RecyclerView.AbstractC1086b0 abstractC1086b0) {
        int m13854m = this.f5195b.m13854m() - 1;
        while (true) {
            if (m13854m < 0) {
                break;
            }
            if (abstractC1086b0 == this.f5195b.m13855n(m13854m)) {
                this.f5195b.m13853l(m13854m);
                break;
            }
            m13854m--;
        }
        a remove = this.f5194a.remove(abstractC1086b0);
        if (remove != null) {
            a.m6679c(remove);
        }
    }
}
