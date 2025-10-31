package androidx.recyclerview.widget;

import androidx.core.util.C0620f;
import androidx.core.util.InterfaceC0619e;
import androidx.recyclerview.widget.C1123h;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
final class C1116a implements C1123h.a {

    /* renamed from: a */
    private InterfaceC0619e<b> f5034a;

    /* renamed from: b */
    final ArrayList<b> f5035b;

    /* renamed from: c */
    final ArrayList<b> f5036c;

    /* renamed from: d */
    final a f5037d;

    /* renamed from: e */
    Runnable f5038e;

    /* renamed from: f */
    final boolean f5039f;

    /* renamed from: g */
    final C1123h f5040g;

    /* renamed from: h */
    private int f5041h;

    /* renamed from: androidx.recyclerview.widget.a$a */
    interface a {
        /* renamed from: a */
        void mo6108a(int i6, int i7);

        /* renamed from: b */
        void mo6109b(b bVar);

        /* renamed from: c */
        RecyclerView.AbstractC1086b0 mo6110c(int i6);

        /* renamed from: d */
        void mo6111d(int i6, int i7);

        /* renamed from: e */
        void mo6112e(int i6, int i7);

        /* renamed from: f */
        void mo6113f(int i6, int i7);

        /* renamed from: g */
        void mo6114g(b bVar);

        /* renamed from: h */
        void mo6115h(int i6, int i7, Object obj);
    }

    /* renamed from: androidx.recyclerview.widget.a$b */
    static final class b {

        /* renamed from: a */
        int f5042a;

        /* renamed from: b */
        int f5043b;

        /* renamed from: c */
        Object f5044c;

        /* renamed from: d */
        int f5045d;

        b(int i6, int i7, int i8, Object obj) {
            this.f5042a = i6;
            this.f5043b = i7;
            this.f5045d = i8;
            this.f5044c = obj;
        }

        /* renamed from: a */
        String m6496a() {
            int i6 = this.f5042a;
            return i6 != 1 ? i6 != 2 ? i6 != 4 ? i6 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i6 = this.f5042a;
            if (i6 != bVar.f5042a) {
                return false;
            }
            if (i6 == 8 && Math.abs(this.f5045d - this.f5043b) == 1 && this.f5045d == bVar.f5043b && this.f5043b == bVar.f5045d) {
                return true;
            }
            if (this.f5045d != bVar.f5045d || this.f5043b != bVar.f5043b) {
                return false;
            }
            Object obj2 = this.f5044c;
            Object obj3 = bVar.f5044c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f5042a * 31) + this.f5043b) * 31) + this.f5045d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m6496a() + ",s:" + this.f5043b + "c:" + this.f5045d + ",p:" + this.f5044c + "]";
        }
    }

    C1116a(a aVar) {
        this(aVar, false);
    }

    C1116a(a aVar, boolean z5) {
        this.f5034a = new C0620f(30);
        this.f5035b = new ArrayList<>();
        this.f5036c = new ArrayList<>();
        this.f5041h = 0;
        this.f5037d = aVar;
        this.f5039f = z5;
        this.f5040g = new C1123h(this);
    }

    /* renamed from: c */
    private void m6471c(b bVar) {
        m6477u(bVar);
    }

    /* renamed from: d */
    private void m6472d(b bVar) {
        m6477u(bVar);
    }

    /* renamed from: f */
    private void m6473f(b bVar) {
        boolean z5;
        char c6;
        int i6 = bVar.f5043b;
        int i7 = bVar.f5045d + i6;
        char c7 = 65535;
        int i8 = i6;
        int i9 = 0;
        while (i8 < i7) {
            if (this.f5037d.mo6110c(i8) != null || m6475h(i8)) {
                if (c7 == 0) {
                    m6476k(mo6480b(2, i6, i9, null));
                    z5 = true;
                } else {
                    z5 = false;
                }
                c6 = 1;
            } else {
                if (c7 == 1) {
                    m6477u(mo6480b(2, i6, i9, null));
                    z5 = true;
                } else {
                    z5 = false;
                }
                c6 = 0;
            }
            if (z5) {
                i8 -= i9;
                i7 -= i9;
                i9 = 1;
            } else {
                i9++;
            }
            i8++;
            c7 = c6;
        }
        if (i9 != bVar.f5045d) {
            mo6479a(bVar);
            bVar = mo6480b(2, i6, i9, null);
        }
        if (c7 == 0) {
            m6476k(bVar);
        } else {
            m6477u(bVar);
        }
    }

    /* renamed from: g */
    private void m6474g(b bVar) {
        int i6 = bVar.f5043b;
        int i7 = bVar.f5045d + i6;
        int i8 = i6;
        char c6 = 65535;
        int i9 = 0;
        while (i6 < i7) {
            if (this.f5037d.mo6110c(i6) != null || m6475h(i6)) {
                if (c6 == 0) {
                    m6476k(mo6480b(4, i8, i9, bVar.f5044c));
                    i8 = i6;
                    i9 = 0;
                }
                c6 = 1;
            } else {
                if (c6 == 1) {
                    m6477u(mo6480b(4, i8, i9, bVar.f5044c));
                    i8 = i6;
                    i9 = 0;
                }
                c6 = 0;
            }
            i9++;
            i6++;
        }
        if (i9 != bVar.f5045d) {
            Object obj = bVar.f5044c;
            mo6479a(bVar);
            bVar = mo6480b(4, i8, i9, obj);
        }
        if (c6 == 0) {
            m6476k(bVar);
        } else {
            m6477u(bVar);
        }
    }

    /* renamed from: h */
    private boolean m6475h(int i6) {
        int size = this.f5036c.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = this.f5036c.get(i7);
            int i8 = bVar.f5042a;
            if (i8 == 8) {
                if (m6486n(bVar.f5045d, i7 + 1) == i6) {
                    return true;
                }
            } else if (i8 == 1) {
                int i9 = bVar.f5043b;
                int i10 = bVar.f5045d + i9;
                while (i9 < i10) {
                    if (m6486n(i9, i7 + 1) == i6) {
                        return true;
                    }
                    i9++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m6476k(b bVar) {
        int i6;
        int i7 = bVar.f5042a;
        if (i7 == 1 || i7 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m6478y = m6478y(bVar.f5043b, i7);
        int i8 = bVar.f5043b;
        int i9 = bVar.f5042a;
        if (i9 == 2) {
            i6 = 0;
        } else {
            if (i9 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i6 = 1;
        }
        int i10 = 1;
        for (int i11 = 1; i11 < bVar.f5045d; i11++) {
            int m6478y2 = m6478y(bVar.f5043b + (i6 * i11), bVar.f5042a);
            int i12 = bVar.f5042a;
            if (i12 == 2 ? m6478y2 == m6478y : i12 == 4 && m6478y2 == m6478y + 1) {
                i10++;
            } else {
                b mo6480b = mo6480b(i12, m6478y, i10, bVar.f5044c);
                m6484l(mo6480b, i8);
                mo6479a(mo6480b);
                if (bVar.f5042a == 4) {
                    i8 += i10;
                }
                m6478y = m6478y2;
                i10 = 1;
            }
        }
        Object obj = bVar.f5044c;
        mo6479a(bVar);
        if (i10 > 0) {
            b mo6480b2 = mo6480b(bVar.f5042a, m6478y, i10, obj);
            m6484l(mo6480b2, i8);
            mo6479a(mo6480b2);
        }
    }

    /* renamed from: u */
    private void m6477u(b bVar) {
        this.f5036c.add(bVar);
        int i6 = bVar.f5042a;
        if (i6 == 1) {
            this.f5037d.mo6112e(bVar.f5043b, bVar.f5045d);
            return;
        }
        if (i6 == 2) {
            this.f5037d.mo6111d(bVar.f5043b, bVar.f5045d);
            return;
        }
        if (i6 == 4) {
            this.f5037d.mo6115h(bVar.f5043b, bVar.f5045d, bVar.f5044c);
        } else {
            if (i6 == 8) {
                this.f5037d.mo6108a(bVar.f5043b, bVar.f5045d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* renamed from: y */
    private int m6478y(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        for (int size = this.f5036c.size() - 1; size >= 0; size--) {
            b bVar = this.f5036c.get(size);
            int i14 = bVar.f5042a;
            if (i14 == 8) {
                int i15 = bVar.f5043b;
                int i16 = bVar.f5045d;
                if (i15 < i16) {
                    i10 = i15;
                    i9 = i16;
                } else {
                    i9 = i15;
                    i10 = i16;
                }
                if (i6 < i10 || i6 > i9) {
                    if (i6 < i15) {
                        if (i7 == 1) {
                            bVar.f5043b = i15 + 1;
                            i11 = i16 + 1;
                        } else if (i7 == 2) {
                            bVar.f5043b = i15 - 1;
                            i11 = i16 - 1;
                        }
                        bVar.f5045d = i11;
                    }
                } else if (i10 == i15) {
                    if (i7 == 1) {
                        i13 = i16 + 1;
                    } else {
                        if (i7 == 2) {
                            i13 = i16 - 1;
                        }
                        i6++;
                    }
                    bVar.f5045d = i13;
                    i6++;
                } else {
                    if (i7 == 1) {
                        i12 = i15 + 1;
                    } else {
                        if (i7 == 2) {
                            i12 = i15 - 1;
                        }
                        i6--;
                    }
                    bVar.f5043b = i12;
                    i6--;
                }
            } else {
                int i17 = bVar.f5043b;
                if (i17 > i6) {
                    if (i7 == 1) {
                        i8 = i17 + 1;
                    } else if (i7 == 2) {
                        i8 = i17 - 1;
                    }
                    bVar.f5043b = i8;
                } else if (i14 == 1) {
                    i6 -= bVar.f5045d;
                } else if (i14 == 2) {
                    i6 += bVar.f5045d;
                }
            }
        }
        for (int size2 = this.f5036c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f5036c.get(size2);
            if (bVar2.f5042a == 8) {
                int i18 = bVar2.f5045d;
                if (i18 != bVar2.f5043b && i18 >= 0) {
                }
                this.f5036c.remove(size2);
                mo6479a(bVar2);
            } else {
                if (bVar2.f5045d > 0) {
                }
                this.f5036c.remove(size2);
                mo6479a(bVar2);
            }
        }
        return i6;
    }

    @Override // androidx.recyclerview.widget.C1123h.a
    /* renamed from: a */
    public void mo6479a(b bVar) {
        if (this.f5039f) {
            return;
        }
        bVar.f5044c = null;
        this.f5034a.mo80a(bVar);
    }

    @Override // androidx.recyclerview.widget.C1123h.a
    /* renamed from: b */
    public b mo6480b(int i6, int i7, int i8, Object obj) {
        b mo81b = this.f5034a.mo81b();
        if (mo81b == null) {
            return new b(i6, i7, i8, obj);
        }
        mo81b.f5042a = i6;
        mo81b.f5043b = i7;
        mo81b.f5045d = i8;
        mo81b.f5044c = obj;
        return mo81b;
    }

    /* renamed from: e */
    public int m6481e(int i6) {
        int size = this.f5035b.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar = this.f5035b.get(i7);
            int i8 = bVar.f5042a;
            if (i8 != 1) {
                if (i8 == 2) {
                    int i9 = bVar.f5043b;
                    if (i9 <= i6) {
                        int i10 = bVar.f5045d;
                        if (i9 + i10 > i6) {
                            return -1;
                        }
                        i6 -= i10;
                    } else {
                        continue;
                    }
                } else if (i8 == 8) {
                    int i11 = bVar.f5043b;
                    if (i11 == i6) {
                        i6 = bVar.f5045d;
                    } else {
                        if (i11 < i6) {
                            i6--;
                        }
                        if (bVar.f5045d <= i6) {
                            i6++;
                        }
                    }
                }
            } else if (bVar.f5043b <= i6) {
                i6 += bVar.f5045d;
            }
        }
        return i6;
    }

    /* renamed from: i */
    void m6482i() {
        int size = this.f5036c.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5037d.mo6109b(this.f5036c.get(i6));
        }
        m6494w(this.f5036c);
        this.f5041h = 0;
    }

    /* renamed from: j */
    void m6483j() {
        m6482i();
        int size = this.f5035b.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.f5035b.get(i6);
            int i7 = bVar.f5042a;
            if (i7 == 1) {
                this.f5037d.mo6109b(bVar);
                this.f5037d.mo6112e(bVar.f5043b, bVar.f5045d);
            } else if (i7 == 2) {
                this.f5037d.mo6109b(bVar);
                this.f5037d.mo6113f(bVar.f5043b, bVar.f5045d);
            } else if (i7 == 4) {
                this.f5037d.mo6109b(bVar);
                this.f5037d.mo6115h(bVar.f5043b, bVar.f5045d, bVar.f5044c);
            } else if (i7 == 8) {
                this.f5037d.mo6109b(bVar);
                this.f5037d.mo6108a(bVar.f5043b, bVar.f5045d);
            }
            Runnable runnable = this.f5038e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m6494w(this.f5035b);
        this.f5041h = 0;
    }

    /* renamed from: l */
    void m6484l(b bVar, int i6) {
        this.f5037d.mo6114g(bVar);
        int i7 = bVar.f5042a;
        if (i7 == 2) {
            this.f5037d.mo6113f(i6, bVar.f5045d);
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f5037d.mo6115h(i6, bVar.f5045d, bVar.f5044c);
        }
    }

    /* renamed from: m */
    int m6485m(int i6) {
        return m6486n(i6, 0);
    }

    /* renamed from: n */
    int m6486n(int i6, int i7) {
        int size = this.f5036c.size();
        while (i7 < size) {
            b bVar = this.f5036c.get(i7);
            int i8 = bVar.f5042a;
            if (i8 == 8) {
                int i9 = bVar.f5043b;
                if (i9 == i6) {
                    i6 = bVar.f5045d;
                } else {
                    if (i9 < i6) {
                        i6--;
                    }
                    if (bVar.f5045d <= i6) {
                        i6++;
                    }
                }
            } else {
                int i10 = bVar.f5043b;
                if (i10 > i6) {
                    continue;
                } else if (i8 == 2) {
                    int i11 = bVar.f5045d;
                    if (i6 < i10 + i11) {
                        return -1;
                    }
                    i6 -= i11;
                } else if (i8 == 1) {
                    i6 += bVar.f5045d;
                }
            }
            i7++;
        }
        return i6;
    }

    /* renamed from: o */
    boolean m6487o(int i6) {
        return (i6 & this.f5041h) != 0;
    }

    /* renamed from: p */
    boolean m6488p() {
        return this.f5035b.size() > 0;
    }

    /* renamed from: q */
    boolean m6489q() {
        return (this.f5036c.isEmpty() || this.f5035b.isEmpty()) ? false : true;
    }

    /* renamed from: r */
    boolean m6490r(int i6, int i7, Object obj) {
        if (i7 < 1) {
            return false;
        }
        this.f5035b.add(mo6480b(4, i6, i7, obj));
        this.f5041h |= 4;
        return this.f5035b.size() == 1;
    }

    /* renamed from: s */
    boolean m6491s(int i6, int i7) {
        if (i7 < 1) {
            return false;
        }
        this.f5035b.add(mo6480b(1, i6, i7, null));
        this.f5041h |= 1;
        return this.f5035b.size() == 1;
    }

    /* renamed from: t */
    boolean m6492t(int i6, int i7) {
        if (i7 < 1) {
            return false;
        }
        this.f5035b.add(mo6480b(2, i6, i7, null));
        this.f5041h |= 2;
        return this.f5035b.size() == 1;
    }

    /* renamed from: v */
    void m6493v() {
        this.f5040g.m6591b(this.f5035b);
        int size = this.f5035b.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.f5035b.get(i6);
            int i7 = bVar.f5042a;
            if (i7 == 1) {
                m6471c(bVar);
            } else if (i7 == 2) {
                m6473f(bVar);
            } else if (i7 == 4) {
                m6474g(bVar);
            } else if (i7 == 8) {
                m6472d(bVar);
            }
            Runnable runnable = this.f5038e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f5035b.clear();
    }

    /* renamed from: w */
    void m6494w(List<b> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            mo6479a(list.get(i6));
        }
        list.clear();
    }

    /* renamed from: x */
    void m6495x() {
        m6494w(this.f5035b);
        m6494w(this.f5036c);
        this.f5041h = 0;
    }
}
