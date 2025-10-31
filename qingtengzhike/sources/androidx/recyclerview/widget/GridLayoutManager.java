package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.C0634c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: I */
    boolean f4713I;

    /* renamed from: J */
    int f4714J;

    /* renamed from: K */
    int[] f4715K;

    /* renamed from: L */
    View[] f4716L;

    /* renamed from: M */
    final SparseIntArray f4717M;

    /* renamed from: N */
    final SparseIntArray f4718N;

    /* renamed from: O */
    AbstractC1077b f4719O;

    /* renamed from: P */
    final Rect f4720P;

    /* renamed from: Q */
    private boolean f4721Q;

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* renamed from: e */
        int f4722e;

        /* renamed from: f */
        int f4723f;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f4722e = -1;
            this.f4723f = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4722e = -1;
            this.f4723f = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4722e = -1;
            this.f4723f = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4722e = -1;
            this.f4723f = 0;
        }

        /* renamed from: e */
        public int m5798e() {
            return this.f4722e;
        }

        /* renamed from: f */
        public int m5799f() {
            return this.f4723f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    public static final class C1076a extends AbstractC1077b {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1077b
        /* renamed from: e */
        public int mo5800e(int i6, int i7) {
            return i6 % i7;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1077b
        /* renamed from: f */
        public int mo5801f(int i6) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    public static abstract class AbstractC1077b {

        /* renamed from: a */
        final SparseIntArray f4724a = new SparseIntArray();

        /* renamed from: b */
        final SparseIntArray f4725b = new SparseIntArray();

        /* renamed from: c */
        private boolean f4726c = false;

        /* renamed from: d */
        private boolean f4727d = false;

        /* renamed from: a */
        static int m5802a(SparseIntArray sparseIntArray, int i6) {
            int size = sparseIntArray.size() - 1;
            int i7 = 0;
            while (i7 <= size) {
                int i8 = (i7 + size) >>> 1;
                if (sparseIntArray.keyAt(i8) < i6) {
                    i7 = i8 + 1;
                } else {
                    size = i8 - 1;
                }
            }
            int i9 = i7 - 1;
            if (i9 < 0 || i9 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i9);
        }

        /* renamed from: b */
        int m5803b(int i6, int i7) {
            if (!this.f4727d) {
                return m5805d(i6, i7);
            }
            int i8 = this.f4725b.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int m5805d = m5805d(i6, i7);
            this.f4725b.put(i6, m5805d);
            return m5805d;
        }

        /* renamed from: c */
        int m5804c(int i6, int i7) {
            if (!this.f4726c) {
                return mo5800e(i6, i7);
            }
            int i8 = this.f4724a.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int mo5800e = mo5800e(i6, i7);
            this.f4724a.put(i6, mo5800e);
            return mo5800e;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m5805d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f4727d
                r1 = 0
                if (r0 == 0) goto L24
                android.util.SparseIntArray r0 = r6.f4725b
                int r0 = m5802a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L24
                android.util.SparseIntArray r2 = r6.f4725b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.m5804c(r0, r8)
                int r0 = r6.mo5801f(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L27
                int r2 = r2 + 1
                goto L26
            L24:
                r2 = 0
                r3 = 0
            L26:
                r4 = 0
            L27:
                int r0 = r6.mo5801f(r7)
            L2b:
                if (r3 >= r7) goto L40
                int r5 = r6.mo5801f(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L38
                int r2 = r2 + 1
                r4 = 0
                goto L3d
            L38:
                if (r4 <= r8) goto L3d
                int r2 = r2 + 1
                r4 = r5
            L3d:
                int r3 = r3 + 1
                goto L2b
            L40:
                int r4 = r4 + r0
                if (r4 <= r8) goto L45
                int r2 = r2 + 1
            L45:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC1077b.m5805d(int, int):int");
        }

        /* renamed from: e */
        public abstract int mo5800e(int i6, int i7);

        /* renamed from: f */
        public abstract int mo5801f(int i6);

        /* renamed from: g */
        public void m5806g() {
            this.f4725b.clear();
        }

        /* renamed from: h */
        public void m5807h() {
            this.f4724a.clear();
        }
    }

    public GridLayoutManager(Context context, int i6) {
        super(context);
        this.f4713I = false;
        this.f4714J = -1;
        this.f4717M = new SparseIntArray();
        this.f4718N = new SparseIntArray();
        this.f4719O = new C1076a();
        this.f4720P = new Rect();
        m5786a3(i6);
    }

    public GridLayoutManager(Context context, int i6, int i7, boolean z5) {
        super(context, i7, z5);
        this.f4713I = false;
        this.f4714J = -1;
        this.f4717M = new SparseIntArray();
        this.f4718N = new SparseIntArray();
        this.f4719O = new C1076a();
        this.f4720P = new Rect();
        m5786a3(i6);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f4713I = false;
        this.f4714J = -1;
        this.f4717M = new SparseIntArray();
        this.f4718N = new SparseIntArray();
        this.f4719O = new C1076a();
        this.f4720P = new Rect();
        m5786a3(RecyclerView.AbstractC1099o.m6168i0(context, attributeSet, i6, i7).f4928b);
    }

    /* renamed from: J2 */
    private void m5751J2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6, boolean z5) {
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        if (z5) {
            i8 = i6;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = i6 - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View view = this.f4716L[i7];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int m5762W2 = m5762W2(c1105u, c1109y, m6233h0(view));
            layoutParams.f4723f = m5762W2;
            layoutParams.f4722e = i10;
            i10 += m5762W2;
            i7 += i9;
        }
    }

    /* renamed from: K2 */
    private void m5752K2() {
        int m6193J = m6193J();
        for (int i6 = 0; i6 < m6193J; i6++) {
            LayoutParams layoutParams = (LayoutParams) m6192I(i6).getLayoutParams();
            int m6039a = layoutParams.m6039a();
            this.f4717M.put(m6039a, layoutParams.m5799f());
            this.f4718N.put(m6039a, layoutParams.m5798e());
        }
    }

    /* renamed from: L2 */
    private void m5753L2(int i6) {
        this.f4715K = m5754M2(this.f4715K, this.f4714J, i6);
    }

    /* renamed from: M2 */
    static int[] m5754M2(int[] iArr, int i6, int i7) {
        int i8;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i7) {
            iArr = new int[i6 + 1];
        }
        int i9 = 0;
        iArr[0] = 0;
        int i10 = i7 / i6;
        int i11 = i7 % i6;
        int i12 = 0;
        for (int i13 = 1; i13 <= i6; i13++) {
            i9 += i11;
            if (i9 <= 0 || i6 - i9 >= i11) {
                i8 = i10;
            } else {
                i8 = i10 + 1;
                i9 -= i6;
            }
            i12 += i8;
            iArr[i13] = i12;
        }
        return iArr;
    }

    /* renamed from: N2 */
    private void m5755N2() {
        this.f4717M.clear();
        this.f4718N.clear();
    }

    /* renamed from: O2 */
    private int m5756O2(RecyclerView.C1109y c1109y) {
        if (m6193J() != 0 && c1109y.m6358b() != 0) {
            m5841T1();
            boolean m5858n2 = m5858n2();
            View m5844X1 = m5844X1(!m5858n2, true);
            View m5843W1 = m5843W1(!m5858n2, true);
            if (m5844X1 != null && m5843W1 != null) {
                int m5803b = this.f4719O.m5803b(m6233h0(m5844X1), this.f4714J);
                int m5803b2 = this.f4719O.m5803b(m6233h0(m5843W1), this.f4714J);
                int max = this.f4741x ? Math.max(0, ((this.f4719O.m5803b(c1109y.m6358b() - 1, this.f4714J) + 1) - Math.max(m5803b, m5803b2)) - 1) : Math.max(0, Math.min(m5803b, m5803b2));
                if (m5858n2) {
                    return Math.round((max * (Math.abs(this.f4738u.mo6597d(m5843W1) - this.f4738u.mo6600g(m5844X1)) / ((this.f4719O.m5803b(m6233h0(m5843W1), this.f4714J) - this.f4719O.m5803b(m6233h0(m5844X1), this.f4714J)) + 1))) + (this.f4738u.mo6606m() - this.f4738u.mo6600g(m5844X1)));
                }
                return max;
            }
        }
        return 0;
    }

    /* renamed from: P2 */
    private int m5757P2(RecyclerView.C1109y c1109y) {
        if (m6193J() != 0 && c1109y.m6358b() != 0) {
            m5841T1();
            View m5844X1 = m5844X1(!m5858n2(), true);
            View m5843W1 = m5843W1(!m5858n2(), true);
            if (m5844X1 != null && m5843W1 != null) {
                if (!m5858n2()) {
                    return this.f4719O.m5803b(c1109y.m6358b() - 1, this.f4714J) + 1;
                }
                int mo6597d = this.f4738u.mo6597d(m5843W1) - this.f4738u.mo6600g(m5844X1);
                int m5803b = this.f4719O.m5803b(m6233h0(m5844X1), this.f4714J);
                return (int) ((mo6597d / ((this.f4719O.m5803b(m6233h0(m5843W1), this.f4714J) - m5803b) + 1)) * (this.f4719O.m5803b(c1109y.m6358b() - 1, this.f4714J) + 1));
            }
        }
        return 0;
    }

    /* renamed from: Q2 */
    private void m5758Q2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, LinearLayoutManager.C1079a c1079a, int i6) {
        boolean z5 = i6 == 1;
        int m5761V2 = m5761V2(c1105u, c1109y, c1079a.f4748b);
        if (z5) {
            while (m5761V2 > 0) {
                int i7 = c1079a.f4748b;
                if (i7 <= 0) {
                    return;
                }
                int i8 = i7 - 1;
                c1079a.f4748b = i8;
                m5761V2 = m5761V2(c1105u, c1109y, i8);
            }
            return;
        }
        int m6358b = c1109y.m6358b() - 1;
        int i9 = c1079a.f4748b;
        while (i9 < m6358b) {
            int i10 = i9 + 1;
            int m5761V22 = m5761V2(c1105u, c1109y, i10);
            if (m5761V22 <= m5761V2) {
                break;
            }
            i9 = i10;
            m5761V2 = m5761V22;
        }
        c1079a.f4748b = i9;
    }

    /* renamed from: R2 */
    private void m5759R2() {
        View[] viewArr = this.f4716L;
        if (viewArr == null || viewArr.length != this.f4714J) {
            this.f4716L = new View[this.f4714J];
        }
    }

    /* renamed from: U2 */
    private int m5760U2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6) {
        if (!c1109y.m6361e()) {
            return this.f4719O.m5803b(i6, this.f4714J);
        }
        int m6313f = c1105u.m6313f(i6);
        if (m6313f != -1) {
            return this.f4719O.m5803b(m6313f, this.f4714J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i6);
        return 0;
    }

    /* renamed from: V2 */
    private int m5761V2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6) {
        if (!c1109y.m6361e()) {
            return this.f4719O.m5804c(i6, this.f4714J);
        }
        int i7 = this.f4718N.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int m6313f = c1105u.m6313f(i6);
        if (m6313f != -1) {
            return this.f4719O.m5804c(m6313f, this.f4714J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
        return 0;
    }

    /* renamed from: W2 */
    private int m5762W2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6) {
        if (!c1109y.m6361e()) {
            return this.f4719O.mo5801f(i6);
        }
        int i7 = this.f4717M.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int m6313f = c1105u.m6313f(i6);
        if (m6313f != -1) {
            return this.f4719O.mo5801f(m6313f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i6);
        return 1;
    }

    /* renamed from: X2 */
    private void m5763X2(float f6, int i6) {
        m5753L2(Math.max(Math.round(f6 * this.f4714J), i6));
    }

    /* renamed from: Y2 */
    private void m5764Y2(View view, int i6, boolean z5) {
        int i7;
        int i8;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f4859b;
        int i9 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i10 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int m5779S2 = m5779S2(layoutParams.f4722e, layoutParams.f4723f);
        if (this.f4736s == 1) {
            i8 = RecyclerView.AbstractC1099o.m6165K(m5779S2, i6, i10, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            i7 = RecyclerView.AbstractC1099o.m6165K(this.f4738u.mo6607n(), m6212X(), i9, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int m6165K = RecyclerView.AbstractC1099o.m6165K(m5779S2, i6, i9, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int m6165K2 = RecyclerView.AbstractC1099o.m6165K(this.f4738u.mo6607n(), m6249p0(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            i7 = m6165K;
            i8 = m6165K2;
        }
        m5765Z2(view, i8, i7, z5);
    }

    /* renamed from: Z2 */
    private void m5765Z2(View view, int i6, int i7, boolean z5) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z5 ? m6191H1(view, i6, i7, layoutParams) : m6186F1(view, i6, i7, layoutParams)) {
            view.measure(i6, i7);
        }
    }

    /* renamed from: b3 */
    private void m5766b3() {
        int m6211W;
        int m6230g0;
        if (m5856l2() == 1) {
            m6211W = m6247o0() - m6228f0();
            m6230g0 = m6226e0();
        } else {
            m6211W = m6211W() - m6224d0();
            m6230g0 = m6230g0();
        }
        m5753L2(m6211W - m6230g0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: A2 */
    public void mo5767A2(boolean z5) {
        if (z5) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo5767A2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: C1 */
    public void mo5768C1(Rect rect, int i6, int i7) {
        int m6169n;
        int m6169n2;
        if (this.f4715K == null) {
            super.mo5768C1(rect, i6, i7);
        }
        int m6226e0 = m6226e0() + m6228f0();
        int m6230g0 = m6230g0() + m6224d0();
        if (this.f4736s == 1) {
            m6169n2 = RecyclerView.AbstractC1099o.m6169n(i7, rect.height() + m6230g0, m6219b0());
            int[] iArr = this.f4715K;
            m6169n = RecyclerView.AbstractC1099o.m6169n(i6, iArr[iArr.length - 1] + m6226e0, m6222c0());
        } else {
            m6169n = RecyclerView.AbstractC1099o.m6169n(i6, rect.width() + m6226e0, m6222c0());
            int[] iArr2 = this.f4715K;
            m6169n2 = RecyclerView.AbstractC1099o.m6169n(i7, iArr2[iArr2.length - 1] + m6230g0, m6219b0());
        }
        m6179B1(m6169n, m6169n2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: D */
    public RecyclerView.LayoutParams mo5769D() {
        return this.f4736s == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: E */
    public RecyclerView.LayoutParams mo5770E(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: F */
    public RecyclerView.LayoutParams mo5771F(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d6, code lost:
    
        if (r13 == (r2 > r15)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f6, code lost:
    
        if (r13 == (r2 > r7)) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: J0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View mo5772J0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C1105u r26, androidx.recyclerview.widget.RecyclerView.C1109y r27) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo5772J0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: L1 */
    public boolean mo5773L1() {
        return this.f4731D == null && !this.f4713I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: N */
    public int mo5774N(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (this.f4736s == 1) {
            return this.f4714J;
        }
        if (c1109y.m6358b() < 1) {
            return 0;
        }
        return m5760U2(c1105u, c1109y, c1109y.m6358b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: N1 */
    void mo5775N1(RecyclerView.C1109y c1109y, LinearLayoutManager.C1081c c1081c, RecyclerView.AbstractC1099o.c cVar) {
        int i6 = this.f4714J;
        for (int i7 = 0; i7 < this.f4714J && c1081c.m5882c(c1109y) && i6 > 0; i7++) {
            int i8 = c1081c.f4759d;
            cVar.mo6272a(i8, Math.max(0, c1081c.f4762g));
            i6 -= this.f4719O.mo5801f(i8);
            c1081c.f4759d += c1081c.f4760e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: P0 */
    public void mo5776P0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, View view, C0634c0 c0634c0) {
        int i6;
        int m5798e;
        int m5799f;
        boolean z5;
        boolean z6;
        int i7;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.m6201O0(view, c0634c0);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int m5760U2 = m5760U2(c1105u, c1109y, layoutParams2.m6039a());
        if (this.f4736s == 0) {
            i7 = layoutParams2.m5798e();
            i6 = layoutParams2.m5799f();
            m5799f = 1;
            z5 = false;
            z6 = false;
            m5798e = m5760U2;
        } else {
            i6 = 1;
            m5798e = layoutParams2.m5798e();
            m5799f = layoutParams2.m5799f();
            z5 = false;
            z6 = false;
            i7 = m5760U2;
        }
        c0634c0.m3460f0(C0634c0.c.m3499a(i7, i6, m5798e, m5799f, z5, z6));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: R0 */
    public void mo5777R0(RecyclerView recyclerView, int i6, int i7) {
        this.f4719O.m5807h();
        this.f4719O.m5806g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: S0 */
    public void mo5778S0(RecyclerView recyclerView) {
        this.f4719O.m5807h();
        this.f4719O.m5806g();
    }

    /* renamed from: S2 */
    int m5779S2(int i6, int i7) {
        if (this.f4736s != 1 || !m5857m2()) {
            int[] iArr = this.f4715K;
            return iArr[i7 + i6] - iArr[i6];
        }
        int[] iArr2 = this.f4715K;
        int i8 = this.f4714J;
        return iArr2[i8 - i6] - iArr2[(i8 - i6) - i7];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: T0 */
    public void mo5780T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        this.f4719O.m5807h();
        this.f4719O.m5806g();
    }

    /* renamed from: T2 */
    public int m5781T2() {
        return this.f4714J;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: U0 */
    public void mo5782U0(RecyclerView recyclerView, int i6, int i7) {
        this.f4719O.m5807h();
        this.f4719O.m5806g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: W0 */
    public void mo5783W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
        this.f4719O.m5807h();
        this.f4719O.m5806g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: X0 */
    public void mo5784X0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (c1109y.m6361e()) {
            m5752K2();
        }
        super.mo5784X0(c1105u, c1109y);
        m5755N2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: Y0 */
    public void mo5785Y0(RecyclerView.C1109y c1109y) {
        super.mo5785Y0(c1109y);
        this.f4713I = false;
    }

    /* renamed from: a3 */
    public void m5786a3(int i6) {
        if (i6 == this.f4714J) {
            return;
        }
        this.f4713I = true;
        if (i6 >= 1) {
            this.f4714J = i6;
            this.f4719O.m5807h();
            m6256t1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i6);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: f2 */
    View mo5787f2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5, boolean z6) {
        int i6;
        int i7;
        int m6193J = m6193J();
        int i8 = 1;
        if (z6) {
            i7 = m6193J() - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = m6193J;
            i7 = 0;
        }
        int m6358b = c1109y.m6358b();
        m5841T1();
        int mo6606m = this.f4738u.mo6606m();
        int mo6602i = this.f4738u.mo6602i();
        View view = null;
        View view2 = null;
        while (i7 != i6) {
            View m6192I = m6192I(i7);
            int m6233h0 = m6233h0(m6192I);
            if (m6233h0 >= 0 && m6233h0 < m6358b && m5761V2(c1105u, c1109y, m6233h0) == 0) {
                if (((RecyclerView.LayoutParams) m6192I.getLayoutParams()).m6041c()) {
                    if (view2 == null) {
                        view2 = m6192I;
                    }
                } else {
                    if (this.f4738u.mo6600g(m6192I) < mo6602i && this.f4738u.mo6597d(m6192I) >= mo6606m) {
                        return m6192I;
                    }
                    if (view == null) {
                        view = m6192I;
                    }
                }
            }
            i7 += i8;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: k0 */
    public int mo5788k0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (this.f4736s == 0) {
            return this.f4714J;
        }
        if (c1109y.m6358b() < 1) {
            return 0;
        }
        return m5760U2(c1105u, c1109y, c1109y.m6358b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: m */
    public boolean mo5789m(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009f, code lost:
    
        r21.f4753b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        return;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo5790o2(androidx.recyclerview.widget.RecyclerView.C1105u r18, androidx.recyclerview.widget.RecyclerView.C1109y r19, androidx.recyclerview.widget.LinearLayoutManager.C1081c r20, androidx.recyclerview.widget.LinearLayoutManager.C1080b r21) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo5790o2(androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y, androidx.recyclerview.widget.LinearLayoutManager$c, androidx.recyclerview.widget.LinearLayoutManager$b):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: q2 */
    void mo5791q2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, LinearLayoutManager.C1079a c1079a, int i6) {
        super.mo5791q2(c1105u, c1109y, c1079a, i6);
        m5766b3();
        if (c1109y.m6358b() > 0 && !c1109y.m6361e()) {
            m5758Q2(c1105u, c1109y, c1079a, i6);
        }
        m5759R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: r */
    public int mo5792r(RecyclerView.C1109y c1109y) {
        return this.f4721Q ? m5756O2(c1109y) : super.mo5792r(c1109y);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: s */
    public int mo5793s(RecyclerView.C1109y c1109y) {
        return this.f4721Q ? m5757P2(c1109y) : super.mo5793s(c1109y);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: u */
    public int mo5794u(RecyclerView.C1109y c1109y) {
        return this.f4721Q ? m5756O2(c1109y) : super.mo5794u(c1109y);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: v */
    public int mo5795v(RecyclerView.C1109y c1109y) {
        return this.f4721Q ? m5757P2(c1109y) : super.mo5795v(c1109y);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: w1 */
    public int mo5796w1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        m5766b3();
        m5759R2();
        return super.mo5796w1(i6, c1105u, c1109y);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: y1 */
    public int mo5797y1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        m5766b3();
        m5759R2();
        return super.mo5797y1(i6, c1105u, c1109y);
    }
}
