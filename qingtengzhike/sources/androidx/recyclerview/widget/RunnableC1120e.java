package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.core.os.C0588g;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes.dex */
final class RunnableC1120e implements Runnable {

    /* renamed from: i */
    static final ThreadLocal<RunnableC1120e> f5138i = new ThreadLocal<>();

    /* renamed from: j */
    static Comparator<c> f5139j = new a();

    /* renamed from: f */
    long f5141f;

    /* renamed from: g */
    long f5142g;

    /* renamed from: c */
    ArrayList<RecyclerView> f5140c = new ArrayList<>();

    /* renamed from: h */
    private ArrayList<c> f5143h = new ArrayList<>();

    /* renamed from: androidx.recyclerview.widget.e$a */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f5151d;
            if ((recyclerView == null) != (cVar2.f5151d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z5 = cVar.f5148a;
            if (z5 != cVar2.f5148a) {
                return z5 ? -1 : 1;
            }
            int i6 = cVar2.f5149b - cVar.f5149b;
            if (i6 != 0) {
                return i6;
            }
            int i7 = cVar.f5150c - cVar2.f5150c;
            if (i7 != 0) {
                return i7;
            }
            return 0;
        }
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: androidx.recyclerview.widget.e$b */
    static class b implements RecyclerView.AbstractC1099o.c {

        /* renamed from: a */
        int f5144a;

        /* renamed from: b */
        int f5145b;

        /* renamed from: c */
        int[] f5146c;

        /* renamed from: d */
        int f5147d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o.c
        /* renamed from: a */
        public void mo6272a(int i6, int i7) {
            if (i6 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i7 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i8 = this.f5147d * 2;
            int[] iArr = this.f5146c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f5146c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i8 >= iArr.length) {
                int[] iArr3 = new int[i8 * 2];
                this.f5146c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f5146c;
            iArr4[i8] = i6;
            iArr4[i8 + 1] = i7;
            this.f5147d++;
        }

        /* renamed from: b */
        void m6570b() {
            int[] iArr = this.f5146c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5147d = 0;
        }

        /* renamed from: c */
        void m6571c(RecyclerView recyclerView, boolean z5) {
            this.f5147d = 0;
            int[] iArr = this.f5146c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC1099o abstractC1099o = recyclerView.f4834q;
            if (recyclerView.f4832p == null || abstractC1099o == null || !abstractC1099o.m6257u0()) {
                return;
            }
            if (z5) {
                if (!recyclerView.f4816h.m6488p()) {
                    abstractC1099o.mo5860p(recyclerView.f4832p.mo6017e(), this);
                }
            } else if (!recyclerView.m5984m0()) {
                abstractC1099o.mo5859o(this.f5144a, this.f5145b, recyclerView.f4827m0, this);
            }
            int i6 = this.f5147d;
            if (i6 > abstractC1099o.f4919m) {
                abstractC1099o.f4919m = i6;
                abstractC1099o.f4920n = z5;
                recyclerView.f4812f.m6306K();
            }
        }

        /* renamed from: d */
        boolean m6572d(int i6) {
            if (this.f5146c != null) {
                int i7 = this.f5147d * 2;
                for (int i8 = 0; i8 < i7; i8 += 2) {
                    if (this.f5146c[i8] == i6) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: e */
        void m6573e(int i6, int i7) {
            this.f5144a = i6;
            this.f5145b = i7;
        }
    }

    /* renamed from: androidx.recyclerview.widget.e$c */
    static class c {

        /* renamed from: a */
        public boolean f5148a;

        /* renamed from: b */
        public int f5149b;

        /* renamed from: c */
        public int f5150c;

        /* renamed from: d */
        public RecyclerView f5151d;

        /* renamed from: e */
        public int f5152e;

        c() {
        }

        /* renamed from: a */
        public void m6574a() {
            this.f5148a = false;
            this.f5149b = 0;
            this.f5150c = 0;
            this.f5151d = null;
            this.f5152e = 0;
        }
    }

    RunnableC1120e() {
    }

    /* renamed from: b */
    private void m6559b() {
        c cVar;
        int size = this.f5140c.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView = this.f5140c.get(i7);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f4825l0.m6571c(recyclerView, false);
                i6 += recyclerView.f4825l0.f5147d;
            }
        }
        this.f5143h.ensureCapacity(i6);
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView2 = this.f5140c.get(i9);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f4825l0;
                int abs = Math.abs(bVar.f5144a) + Math.abs(bVar.f5145b);
                for (int i10 = 0; i10 < bVar.f5147d * 2; i10 += 2) {
                    if (i8 >= this.f5143h.size()) {
                        cVar = new c();
                        this.f5143h.add(cVar);
                    } else {
                        cVar = this.f5143h.get(i8);
                    }
                    int[] iArr = bVar.f5146c;
                    int i11 = iArr[i10 + 1];
                    cVar.f5148a = i11 <= abs;
                    cVar.f5149b = abs;
                    cVar.f5150c = i11;
                    cVar.f5151d = recyclerView2;
                    cVar.f5152e = iArr[i10];
                    i8++;
                }
            }
        }
        Collections.sort(this.f5143h, f5139j);
    }

    /* renamed from: c */
    private void m6560c(c cVar, long j6) {
        RecyclerView.AbstractC1086b0 m6564i = m6564i(cVar.f5151d, cVar.f5152e, cVar.f5148a ? Long.MAX_VALUE : j6);
        if (m6564i == null || m6564i.f4874b == null || !m6564i.m6087u() || m6564i.m6088v()) {
            return;
        }
        m6563h(m6564i.f4874b.get(), j6);
    }

    /* renamed from: d */
    private void m6561d(long j6) {
        for (int i6 = 0; i6 < this.f5143h.size(); i6++) {
            c cVar = this.f5143h.get(i6);
            if (cVar.f5151d == null) {
                return;
            }
            m6560c(cVar, j6);
            cVar.m6574a();
        }
    }

    /* renamed from: e */
    static boolean m6562e(RecyclerView recyclerView, int i6) {
        int m6508j = recyclerView.f4818i.m6508j();
        for (int i7 = 0; i7 < m6508j; i7++) {
            RecyclerView.AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(recyclerView.f4818i.m6507i(i7));
            if (m5909g0.f4875c == i6 && !m5909g0.m6088v()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m6563h(RecyclerView recyclerView, long j6) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f4791I && recyclerView.f4818i.m6508j() != 0) {
            recyclerView.m5956V0();
        }
        b bVar = recyclerView.f4825l0;
        bVar.m6571c(recyclerView, true);
        if (bVar.f5147d != 0) {
            try {
                C0588g.m3245a("RV Nested Prefetch");
                recyclerView.f4827m0.m6362f(recyclerView.f4832p);
                for (int i6 = 0; i6 < bVar.f5147d * 2; i6 += 2) {
                    m6564i(recyclerView, bVar.f5146c[i6], j6);
                }
            } finally {
                C0588g.m3246b();
            }
        }
    }

    /* renamed from: i */
    private RecyclerView.AbstractC1086b0 m6564i(RecyclerView recyclerView, int i6, long j6) {
        if (m6562e(recyclerView, i6)) {
            return null;
        }
        RecyclerView.C1105u c1105u = recyclerView.f4812f;
        try {
            recyclerView.m5937H0();
            RecyclerView.AbstractC1086b0 m6304I = c1105u.m6304I(i6, false, j6);
            if (m6304I != null) {
                if (!m6304I.m6087u() || m6304I.m6088v()) {
                    c1105u.m6309a(m6304I, false);
                } else {
                    c1105u.m6298B(m6304I.f4873a);
                }
            }
            return m6304I;
        } finally {
            recyclerView.m5941J0(false);
        }
    }

    /* renamed from: a */
    public void m6565a(RecyclerView recyclerView) {
        this.f5140c.add(recyclerView);
    }

    /* renamed from: f */
    void m6566f(RecyclerView recyclerView, int i6, int i7) {
        if (recyclerView.isAttachedToWindow() && this.f5141f == 0) {
            this.f5141f = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f4825l0.m6573e(i6, i7);
    }

    /* renamed from: g */
    void m6567g(long j6) {
        m6559b();
        m6561d(j6);
    }

    /* renamed from: j */
    public void m6568j(RecyclerView recyclerView) {
        this.f5140c.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C0588g.m3245a("RV Prefetch");
            if (!this.f5140c.isEmpty()) {
                int size = this.f5140c.size();
                long j6 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    RecyclerView recyclerView = this.f5140c.get(i6);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j6 = Math.max(recyclerView.getDrawingTime(), j6);
                    }
                }
                if (j6 != 0) {
                    m6567g(TimeUnit.MILLISECONDS.toNanos(j6) + this.f5142g);
                }
            }
        } finally {
            this.f5141f = 0L;
            C0588g.m3246b();
        }
    }
}
