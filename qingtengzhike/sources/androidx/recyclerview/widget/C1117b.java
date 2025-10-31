package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: classes.dex */
class C1117b {

    /* renamed from: a */
    final b f5046a;

    /* renamed from: b */
    final a f5047b = new a();

    /* renamed from: c */
    final List<View> f5048c = new ArrayList();

    /* renamed from: androidx.recyclerview.widget.b$a */
    static class a {

        /* renamed from: a */
        long f5049a = 0;

        /* renamed from: b */
        a f5050b;

        a() {
        }

        /* renamed from: c */
        private void m6517c() {
            if (this.f5050b == null) {
                this.f5050b = new a();
            }
        }

        /* renamed from: a */
        void m6518a(int i6) {
            if (i6 < 64) {
                this.f5049a &= ~(1 << i6);
                return;
            }
            a aVar = this.f5050b;
            if (aVar != null) {
                aVar.m6518a(i6 - 64);
            }
        }

        /* renamed from: b */
        int m6519b(int i6) {
            a aVar = this.f5050b;
            return aVar == null ? i6 >= 64 ? Long.bitCount(this.f5049a) : Long.bitCount(this.f5049a & ((1 << i6) - 1)) : i6 < 64 ? Long.bitCount(this.f5049a & ((1 << i6) - 1)) : aVar.m6519b(i6 - 64) + Long.bitCount(this.f5049a);
        }

        /* renamed from: d */
        boolean m6520d(int i6) {
            if (i6 < 64) {
                return (this.f5049a & (1 << i6)) != 0;
            }
            m6517c();
            return this.f5050b.m6520d(i6 - 64);
        }

        /* renamed from: e */
        void m6521e(int i6, boolean z5) {
            if (i6 >= 64) {
                m6517c();
                this.f5050b.m6521e(i6 - 64, z5);
                return;
            }
            long j6 = this.f5049a;
            boolean z6 = (Long.MIN_VALUE & j6) != 0;
            long j7 = (1 << i6) - 1;
            this.f5049a = ((j6 & (~j7)) << 1) | (j6 & j7);
            if (z5) {
                m6524h(i6);
            } else {
                m6518a(i6);
            }
            if (z6 || this.f5050b != null) {
                m6517c();
                this.f5050b.m6521e(0, z6);
            }
        }

        /* renamed from: f */
        boolean m6522f(int i6) {
            if (i6 >= 64) {
                m6517c();
                return this.f5050b.m6522f(i6 - 64);
            }
            long j6 = 1 << i6;
            long j7 = this.f5049a;
            boolean z5 = (j7 & j6) != 0;
            long j8 = j7 & (~j6);
            this.f5049a = j8;
            long j9 = j6 - 1;
            this.f5049a = (j8 & j9) | Long.rotateRight((~j9) & j8, 1);
            a aVar = this.f5050b;
            if (aVar != null) {
                if (aVar.m6520d(0)) {
                    m6524h(63);
                }
                this.f5050b.m6522f(0);
            }
            return z5;
        }

        /* renamed from: g */
        void m6523g() {
            this.f5049a = 0L;
            a aVar = this.f5050b;
            if (aVar != null) {
                aVar.m6523g();
            }
        }

        /* renamed from: h */
        void m6524h(int i6) {
            if (i6 < 64) {
                this.f5049a |= 1 << i6;
            } else {
                m6517c();
                this.f5050b.m6524h(i6 - 64);
            }
        }

        public String toString() {
            if (this.f5050b == null) {
                return Long.toBinaryString(this.f5049a);
            }
            return this.f5050b.toString() + "xx" + Long.toBinaryString(this.f5049a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.b$b */
    interface b {
        /* renamed from: a */
        View mo6097a(int i6);

        /* renamed from: b */
        void mo6098b(View view);

        /* renamed from: c */
        RecyclerView.AbstractC1086b0 mo6099c(View view);

        /* renamed from: d */
        void mo6100d(int i6);

        /* renamed from: e */
        void mo6101e(View view);

        /* renamed from: f */
        void mo6102f(View view, int i6);

        /* renamed from: g */
        int mo6103g();

        /* renamed from: h */
        void mo6104h(int i6);

        /* renamed from: i */
        void mo6105i();

        /* renamed from: j */
        void mo6106j(View view, int i6, ViewGroup.LayoutParams layoutParams);

        /* renamed from: k */
        int mo6107k(View view);
    }

    C1117b(b bVar) {
        this.f5046a = bVar;
    }

    /* renamed from: h */
    private int m6497h(int i6) {
        if (i6 < 0) {
            return -1;
        }
        int mo6103g = this.f5046a.mo6103g();
        int i7 = i6;
        while (i7 < mo6103g) {
            int m6519b = i6 - (i7 - this.f5047b.m6519b(i7));
            if (m6519b == 0) {
                while (this.f5047b.m6520d(i7)) {
                    i7++;
                }
                return i7;
            }
            i7 += m6519b;
        }
        return -1;
    }

    /* renamed from: l */
    private void m6498l(View view) {
        this.f5048c.add(view);
        this.f5046a.mo6098b(view);
    }

    /* renamed from: t */
    private boolean m6499t(View view) {
        if (!this.f5048c.remove(view)) {
            return false;
        }
        this.f5046a.mo6101e(view);
        return true;
    }

    /* renamed from: a */
    void m6500a(View view, int i6, boolean z5) {
        int mo6103g = i6 < 0 ? this.f5046a.mo6103g() : m6497h(i6);
        this.f5047b.m6521e(mo6103g, z5);
        if (z5) {
            m6498l(view);
        }
        this.f5046a.mo6102f(view, mo6103g);
    }

    /* renamed from: b */
    void m6501b(View view, boolean z5) {
        m6500a(view, -1, z5);
    }

    /* renamed from: c */
    void m6502c(View view, int i6, ViewGroup.LayoutParams layoutParams, boolean z5) {
        int mo6103g = i6 < 0 ? this.f5046a.mo6103g() : m6497h(i6);
        this.f5047b.m6521e(mo6103g, z5);
        if (z5) {
            m6498l(view);
        }
        this.f5046a.mo6106j(view, mo6103g, layoutParams);
    }

    /* renamed from: d */
    void m6503d(int i6) {
        int m6497h = m6497h(i6);
        this.f5047b.m6522f(m6497h);
        this.f5046a.mo6100d(m6497h);
    }

    /* renamed from: e */
    View m6504e(int i6) {
        int size = this.f5048c.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = this.f5048c.get(i7);
            RecyclerView.AbstractC1086b0 mo6099c = this.f5046a.mo6099c(view);
            if (mo6099c.m6081o() == i6 && !mo6099c.m6088v() && !mo6099c.m6090x()) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: f */
    View m6505f(int i6) {
        return this.f5046a.mo6097a(m6497h(i6));
    }

    /* renamed from: g */
    int m6506g() {
        return this.f5046a.mo6103g() - this.f5048c.size();
    }

    /* renamed from: i */
    View m6507i(int i6) {
        return this.f5046a.mo6097a(i6);
    }

    /* renamed from: j */
    int m6508j() {
        return this.f5046a.mo6103g();
    }

    /* renamed from: k */
    void m6509k(View view) {
        int mo6107k = this.f5046a.mo6107k(view);
        if (mo6107k >= 0) {
            this.f5047b.m6524h(mo6107k);
            m6498l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: m */
    int m6510m(View view) {
        int mo6107k = this.f5046a.mo6107k(view);
        if (mo6107k == -1 || this.f5047b.m6520d(mo6107k)) {
            return -1;
        }
        return mo6107k - this.f5047b.m6519b(mo6107k);
    }

    /* renamed from: n */
    boolean m6511n(View view) {
        return this.f5048c.contains(view);
    }

    /* renamed from: o */
    void m6512o() {
        this.f5047b.m6523g();
        for (int size = this.f5048c.size() - 1; size >= 0; size--) {
            this.f5046a.mo6101e(this.f5048c.get(size));
            this.f5048c.remove(size);
        }
        this.f5046a.mo6105i();
    }

    /* renamed from: p */
    void m6513p(View view) {
        int mo6107k = this.f5046a.mo6107k(view);
        if (mo6107k < 0) {
            return;
        }
        if (this.f5047b.m6522f(mo6107k)) {
            m6499t(view);
        }
        this.f5046a.mo6104h(mo6107k);
    }

    /* renamed from: q */
    void m6514q(int i6) {
        int m6497h = m6497h(i6);
        View mo6097a = this.f5046a.mo6097a(m6497h);
        if (mo6097a == null) {
            return;
        }
        if (this.f5047b.m6522f(m6497h)) {
            m6499t(mo6097a);
        }
        this.f5046a.mo6104h(m6497h);
    }

    /* renamed from: r */
    boolean m6515r(View view) {
        int mo6107k = this.f5046a.mo6107k(view);
        if (mo6107k == -1) {
            m6499t(view);
            return true;
        }
        if (!this.f5047b.m6520d(mo6107k)) {
            return false;
        }
        this.f5047b.m6522f(mo6107k);
        m6499t(view);
        this.f5046a.mo6104h(mo6107k);
        return true;
    }

    /* renamed from: s */
    void m6516s(View view) {
        int mo6107k = this.f5046a.mo6107k(view);
        if (mo6107k < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f5047b.m6520d(mo6107k)) {
            this.f5047b.m6518a(mo6107k);
            m6499t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f5047b.toString() + ", hidden list:" + this.f5048c.size();
    }
}
