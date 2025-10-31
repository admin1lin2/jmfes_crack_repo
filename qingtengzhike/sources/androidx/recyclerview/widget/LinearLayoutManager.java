package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC1099o implements RecyclerView.AbstractC1108x.b {

    /* renamed from: A */
    int f4728A;

    /* renamed from: B */
    int f4729B;

    /* renamed from: C */
    private boolean f4730C;

    /* renamed from: D */
    SavedState f4731D;

    /* renamed from: E */
    final C1079a f4732E;

    /* renamed from: F */
    private final C1080b f4733F;

    /* renamed from: G */
    private int f4734G;

    /* renamed from: H */
    private int[] f4735H;

    /* renamed from: s */
    int f4736s;

    /* renamed from: t */
    private C1081c f4737t;

    /* renamed from: u */
    AbstractC1124i f4738u;

    /* renamed from: v */
    private boolean f4739v;

    /* renamed from: w */
    private boolean f4740w;

    /* renamed from: x */
    boolean f4741x;

    /* renamed from: y */
    private boolean f4742y;

    /* renamed from: z */
    private boolean f4743z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1078a();

        /* renamed from: c */
        int f4744c;

        /* renamed from: f */
        int f4745f;

        /* renamed from: g */
        boolean f4746g;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$SavedState$a */
        class C1078a implements Parcelable.Creator<SavedState> {
            C1078a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f4744c = parcel.readInt();
            this.f4745f = parcel.readInt();
            this.f4746g = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f4744c = savedState.f4744c;
            this.f4745f = savedState.f4745f;
            this.f4746g = savedState.f4746g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: f */
        boolean m5869f() {
            return this.f4744c >= 0;
        }

        /* renamed from: m */
        void m5870m() {
            this.f4744c = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f4744c);
            parcel.writeInt(this.f4745f);
            parcel.writeInt(this.f4746g ? 1 : 0);
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    static class C1079a {

        /* renamed from: a */
        AbstractC1124i f4747a;

        /* renamed from: b */
        int f4748b;

        /* renamed from: c */
        int f4749c;

        /* renamed from: d */
        boolean f4750d;

        /* renamed from: e */
        boolean f4751e;

        C1079a() {
            m5877e();
        }

        /* renamed from: a */
        void m5873a() {
            this.f4749c = this.f4750d ? this.f4747a.mo6602i() : this.f4747a.mo6606m();
        }

        /* renamed from: b */
        public void m5874b(View view, int i6) {
            this.f4749c = this.f4750d ? this.f4747a.mo6597d(view) + this.f4747a.m6608o() : this.f4747a.mo6600g(view);
            this.f4748b = i6;
        }

        /* renamed from: c */
        public void m5875c(View view, int i6) {
            int m6608o = this.f4747a.m6608o();
            if (m6608o >= 0) {
                m5874b(view, i6);
                return;
            }
            this.f4748b = i6;
            if (this.f4750d) {
                int mo6602i = (this.f4747a.mo6602i() - m6608o) - this.f4747a.mo6597d(view);
                this.f4749c = this.f4747a.mo6602i() - mo6602i;
                if (mo6602i > 0) {
                    int mo6598e = this.f4749c - this.f4747a.mo6598e(view);
                    int mo6606m = this.f4747a.mo6606m();
                    int min = mo6598e - (mo6606m + Math.min(this.f4747a.mo6600g(view) - mo6606m, 0));
                    if (min < 0) {
                        this.f4749c += Math.min(mo6602i, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int mo6600g = this.f4747a.mo6600g(view);
            int mo6606m2 = mo6600g - this.f4747a.mo6606m();
            this.f4749c = mo6600g;
            if (mo6606m2 > 0) {
                int mo6602i2 = (this.f4747a.mo6602i() - Math.min(0, (this.f4747a.mo6602i() - m6608o) - this.f4747a.mo6597d(view))) - (mo6600g + this.f4747a.mo6598e(view));
                if (mo6602i2 < 0) {
                    this.f4749c -= Math.min(mo6606m2, -mo6602i2);
                }
            }
        }

        /* renamed from: d */
        boolean m5876d(View view, RecyclerView.C1109y c1109y) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m6041c() && layoutParams.m6039a() >= 0 && layoutParams.m6039a() < c1109y.m6358b();
        }

        /* renamed from: e */
        void m5877e() {
            this.f4748b = -1;
            this.f4749c = Integer.MIN_VALUE;
            this.f4750d = false;
            this.f4751e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f4748b + ", mCoordinate=" + this.f4749c + ", mLayoutFromEnd=" + this.f4750d + ", mValid=" + this.f4751e + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    protected static class C1080b {

        /* renamed from: a */
        public int f4752a;

        /* renamed from: b */
        public boolean f4753b;

        /* renamed from: c */
        public boolean f4754c;

        /* renamed from: d */
        public boolean f4755d;

        protected C1080b() {
        }

        /* renamed from: a */
        void m5878a() {
            this.f4752a = 0;
            this.f4753b = false;
            this.f4754c = false;
            this.f4755d = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    static class C1081c {

        /* renamed from: b */
        int f4757b;

        /* renamed from: c */
        int f4758c;

        /* renamed from: d */
        int f4759d;

        /* renamed from: e */
        int f4760e;

        /* renamed from: f */
        int f4761f;

        /* renamed from: g */
        int f4762g;

        /* renamed from: k */
        int f4766k;

        /* renamed from: m */
        boolean f4768m;

        /* renamed from: a */
        boolean f4756a = true;

        /* renamed from: h */
        int f4763h = 0;

        /* renamed from: i */
        int f4764i = 0;

        /* renamed from: j */
        boolean f4765j = false;

        /* renamed from: l */
        List<RecyclerView.AbstractC1086b0> f4767l = null;

        C1081c() {
        }

        /* renamed from: e */
        private View m5879e() {
            int size = this.f4767l.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = this.f4767l.get(i6).f4873a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m6041c() && this.f4759d == layoutParams.m6039a()) {
                    m5881b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m5880a() {
            m5881b(null);
        }

        /* renamed from: b */
        public void m5881b(View view) {
            View m5884f = m5884f(view);
            this.f4759d = m5884f == null ? -1 : ((RecyclerView.LayoutParams) m5884f.getLayoutParams()).m6039a();
        }

        /* renamed from: c */
        boolean m5882c(RecyclerView.C1109y c1109y) {
            int i6 = this.f4759d;
            return i6 >= 0 && i6 < c1109y.m6358b();
        }

        /* renamed from: d */
        View m5883d(RecyclerView.C1105u c1105u) {
            if (this.f4767l != null) {
                return m5879e();
            }
            View m6322o = c1105u.m6322o(this.f4759d);
            this.f4759d += this.f4760e;
            return m6322o;
        }

        /* renamed from: f */
        public View m5884f(View view) {
            int m6039a;
            int size = this.f4767l.size();
            View view2 = null;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < size; i7++) {
                View view3 = this.f4767l.get(i7).f4873a;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m6041c() && (m6039a = (layoutParams.m6039a() - this.f4759d) * this.f4760e) >= 0 && m6039a < i6) {
                    view2 = view3;
                    if (m6039a == 0) {
                        break;
                    }
                    i6 = m6039a;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i6, boolean z5) {
        this.f4736s = 1;
        this.f4740w = false;
        this.f4741x = false;
        this.f4742y = false;
        this.f4743z = true;
        this.f4728A = -1;
        this.f4729B = Integer.MIN_VALUE;
        this.f4731D = null;
        this.f4732E = new C1079a();
        this.f4733F = new C1080b();
        this.f4734G = 2;
        this.f4735H = new int[2];
        m5867y2(i6);
        m5868z2(z5);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f4736s = 1;
        this.f4740w = false;
        this.f4741x = false;
        this.f4742y = false;
        this.f4743z = true;
        this.f4728A = -1;
        this.f4729B = Integer.MIN_VALUE;
        this.f4731D = null;
        this.f4732E = new C1079a();
        this.f4733F = new C1080b();
        this.f4734G = 2;
        this.f4735H = new int[2];
        RecyclerView.AbstractC1099o.d m6168i0 = RecyclerView.AbstractC1099o.m6168i0(context, attributeSet, i6, i7);
        m5867y2(m6168i0.f4927a);
        m5868z2(m6168i0.f4929c);
        mo5767A2(m6168i0.f4930d);
    }

    /* renamed from: B2 */
    private boolean m5808B2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, C1079a c1079a) {
        View mo5787f2;
        boolean z5 = false;
        if (m6193J() == 0) {
            return false;
        }
        View m6209V = m6209V();
        if (m6209V != null && c1079a.m5876d(m6209V, c1109y)) {
            c1079a.m5875c(m6209V, m6233h0(m6209V));
            return true;
        }
        boolean z6 = this.f4739v;
        boolean z7 = this.f4742y;
        if (z6 != z7 || (mo5787f2 = mo5787f2(c1105u, c1109y, c1079a.f4750d, z7)) == null) {
            return false;
        }
        c1079a.m5874b(mo5787f2, m6233h0(mo5787f2));
        if (!c1109y.m6361e() && mo5773L1()) {
            int mo6600g = this.f4738u.mo6600g(mo5787f2);
            int mo6597d = this.f4738u.mo6597d(mo5787f2);
            int mo6606m = this.f4738u.mo6606m();
            int mo6602i = this.f4738u.mo6602i();
            boolean z8 = mo6597d <= mo6606m && mo6600g < mo6606m;
            if (mo6600g >= mo6602i && mo6597d > mo6602i) {
                z5 = true;
            }
            if (z8 || z5) {
                if (c1079a.f4750d) {
                    mo6606m = mo6602i;
                }
                c1079a.f4749c = mo6606m;
            }
        }
        return true;
    }

    /* renamed from: C2 */
    private boolean m5809C2(RecyclerView.C1109y c1109y, C1079a c1079a) {
        int i6;
        if (!c1109y.m6361e() && (i6 = this.f4728A) != -1) {
            if (i6 >= 0 && i6 < c1109y.m6358b()) {
                c1079a.f4748b = this.f4728A;
                SavedState savedState = this.f4731D;
                if (savedState != null && savedState.m5869f()) {
                    boolean z5 = this.f4731D.f4746g;
                    c1079a.f4750d = z5;
                    c1079a.f4749c = z5 ? this.f4738u.mo6602i() - this.f4731D.f4745f : this.f4738u.mo6606m() + this.f4731D.f4745f;
                    return true;
                }
                if (this.f4729B != Integer.MIN_VALUE) {
                    boolean z6 = this.f4741x;
                    c1079a.f4750d = z6;
                    c1079a.f4749c = z6 ? this.f4738u.mo6602i() - this.f4729B : this.f4738u.mo6606m() + this.f4729B;
                    return true;
                }
                View mo5833C = mo5833C(this.f4728A);
                if (mo5833C == null) {
                    if (m6193J() > 0) {
                        c1079a.f4750d = (this.f4728A < m6233h0(m6192I(0))) == this.f4741x;
                    }
                    c1079a.m5873a();
                } else {
                    if (this.f4738u.mo6598e(mo5833C) > this.f4738u.mo6607n()) {
                        c1079a.m5873a();
                        return true;
                    }
                    if (this.f4738u.mo6600g(mo5833C) - this.f4738u.mo6606m() < 0) {
                        c1079a.f4749c = this.f4738u.mo6606m();
                        c1079a.f4750d = false;
                        return true;
                    }
                    if (this.f4738u.mo6602i() - this.f4738u.mo6597d(mo5833C) < 0) {
                        c1079a.f4749c = this.f4738u.mo6602i();
                        c1079a.f4750d = true;
                        return true;
                    }
                    c1079a.f4749c = c1079a.f4750d ? this.f4738u.mo6597d(mo5833C) + this.f4738u.m6608o() : this.f4738u.mo6600g(mo5833C);
                }
                return true;
            }
            this.f4728A = -1;
            this.f4729B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: D2 */
    private void m5810D2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, C1079a c1079a) {
        if (m5809C2(c1109y, c1079a) || m5808B2(c1105u, c1109y, c1079a)) {
            return;
        }
        c1079a.m5873a();
        c1079a.f4748b = this.f4742y ? c1109y.m6358b() - 1 : 0;
    }

    /* renamed from: E2 */
    private void m5811E2(int i6, int i7, boolean z5, RecyclerView.C1109y c1109y) {
        int mo6606m;
        this.f4737t.f4768m = m5864v2();
        this.f4737t.f4761f = i6;
        int[] iArr = this.f4735H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo5838M1(c1109y, iArr);
        int max = Math.max(0, this.f4735H[0]);
        int max2 = Math.max(0, this.f4735H[1]);
        boolean z6 = i6 == 1;
        C1081c c1081c = this.f4737t;
        int i8 = z6 ? max2 : max;
        c1081c.f4763h = i8;
        if (!z6) {
            max = max2;
        }
        c1081c.f4764i = max;
        if (z6) {
            c1081c.f4763h = i8 + this.f4738u.mo6603j();
            View m5825i2 = m5825i2();
            C1081c c1081c2 = this.f4737t;
            c1081c2.f4760e = this.f4741x ? -1 : 1;
            int m6233h0 = m6233h0(m5825i2);
            C1081c c1081c3 = this.f4737t;
            c1081c2.f4759d = m6233h0 + c1081c3.f4760e;
            c1081c3.f4757b = this.f4738u.mo6597d(m5825i2);
            mo6606m = this.f4738u.mo6597d(m5825i2) - this.f4738u.mo6602i();
        } else {
            View m5826j2 = m5826j2();
            this.f4737t.f4763h += this.f4738u.mo6606m();
            C1081c c1081c4 = this.f4737t;
            c1081c4.f4760e = this.f4741x ? 1 : -1;
            int m6233h02 = m6233h0(m5826j2);
            C1081c c1081c5 = this.f4737t;
            c1081c4.f4759d = m6233h02 + c1081c5.f4760e;
            c1081c5.f4757b = this.f4738u.mo6600g(m5826j2);
            mo6606m = (-this.f4738u.mo6600g(m5826j2)) + this.f4738u.mo6606m();
        }
        C1081c c1081c6 = this.f4737t;
        c1081c6.f4758c = i7;
        if (z5) {
            c1081c6.f4758c = i7 - mo6606m;
        }
        c1081c6.f4762g = mo6606m;
    }

    /* renamed from: F2 */
    private void m5812F2(int i6, int i7) {
        this.f4737t.f4758c = this.f4738u.mo6602i() - i7;
        C1081c c1081c = this.f4737t;
        c1081c.f4760e = this.f4741x ? -1 : 1;
        c1081c.f4759d = i6;
        c1081c.f4761f = 1;
        c1081c.f4757b = i7;
        c1081c.f4762g = Integer.MIN_VALUE;
    }

    /* renamed from: G2 */
    private void m5813G2(C1079a c1079a) {
        m5812F2(c1079a.f4748b, c1079a.f4749c);
    }

    /* renamed from: H2 */
    private void m5814H2(int i6, int i7) {
        this.f4737t.f4758c = i7 - this.f4738u.mo6606m();
        C1081c c1081c = this.f4737t;
        c1081c.f4759d = i6;
        c1081c.f4760e = this.f4741x ? 1 : -1;
        c1081c.f4761f = -1;
        c1081c.f4757b = i7;
        c1081c.f4762g = Integer.MIN_VALUE;
    }

    /* renamed from: I2 */
    private void m5815I2(C1079a c1079a) {
        m5814H2(c1079a.f4748b, c1079a.f4749c);
    }

    /* renamed from: O1 */
    private int m5816O1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        m5841T1();
        return C1127l.m6628a(c1109y, this.f4738u, m5844X1(!this.f4743z, true), m5843W1(!this.f4743z, true), this, this.f4743z);
    }

    /* renamed from: P1 */
    private int m5817P1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        m5841T1();
        return C1127l.m6629b(c1109y, this.f4738u, m5844X1(!this.f4743z, true), m5843W1(!this.f4743z, true), this, this.f4743z, this.f4741x);
    }

    /* renamed from: Q1 */
    private int m5818Q1(RecyclerView.C1109y c1109y) {
        if (m6193J() == 0) {
            return 0;
        }
        m5841T1();
        return C1127l.m6630c(c1109y, this.f4738u, m5844X1(!this.f4743z, true), m5843W1(!this.f4743z, true), this, this.f4743z);
    }

    /* renamed from: V1 */
    private View m5819V1() {
        return m5848b2(0, m6193J());
    }

    /* renamed from: Z1 */
    private View m5820Z1() {
        return m5848b2(m6193J() - 1, -1);
    }

    /* renamed from: d2 */
    private View m5821d2() {
        return this.f4741x ? m5819V1() : m5820Z1();
    }

    /* renamed from: e2 */
    private View m5822e2() {
        return this.f4741x ? m5820Z1() : m5819V1();
    }

    /* renamed from: g2 */
    private int m5823g2(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5) {
        int mo6602i;
        int mo6602i2 = this.f4738u.mo6602i() - i6;
        if (mo6602i2 <= 0) {
            return 0;
        }
        int i7 = -m5866x2(-mo6602i2, c1105u, c1109y);
        int i8 = i6 + i7;
        if (!z5 || (mo6602i = this.f4738u.mo6602i() - i8) <= 0) {
            return i7;
        }
        this.f4738u.mo6611r(mo6602i);
        return mo6602i + i7;
    }

    /* renamed from: h2 */
    private int m5824h2(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5) {
        int mo6606m;
        int mo6606m2 = i6 - this.f4738u.mo6606m();
        if (mo6606m2 <= 0) {
            return 0;
        }
        int i7 = -m5866x2(mo6606m2, c1105u, c1109y);
        int i8 = i6 + i7;
        if (!z5 || (mo6606m = i8 - this.f4738u.mo6606m()) <= 0) {
            return i7;
        }
        this.f4738u.mo6611r(-mo6606m);
        return i7 - mo6606m;
    }

    /* renamed from: i2 */
    private View m5825i2() {
        return m6192I(this.f4741x ? 0 : m6193J() - 1);
    }

    /* renamed from: j2 */
    private View m5826j2() {
        return m6192I(this.f4741x ? m6193J() - 1 : 0);
    }

    /* renamed from: p2 */
    private void m5827p2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6, int i7) {
        if (!c1109y.m6363g() || m6193J() == 0 || c1109y.m6361e() || !mo5773L1()) {
            return;
        }
        List<RecyclerView.AbstractC1086b0> m6318k = c1105u.m6318k();
        int size = m6318k.size();
        int m6233h0 = m6233h0(m6192I(0));
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView.AbstractC1086b0 abstractC1086b0 = m6318k.get(i10);
            if (!abstractC1086b0.m6090x()) {
                char c6 = (abstractC1086b0.m6081o() < m6233h0) != this.f4741x ? (char) 65535 : (char) 1;
                int mo6598e = this.f4738u.mo6598e(abstractC1086b0.f4873a);
                if (c6 == 65535) {
                    i8 += mo6598e;
                } else {
                    i9 += mo6598e;
                }
            }
        }
        this.f4737t.f4767l = m6318k;
        if (i8 > 0) {
            m5814H2(m6233h0(m5826j2()), i6);
            C1081c c1081c = this.f4737t;
            c1081c.f4763h = i8;
            c1081c.f4758c = 0;
            c1081c.m5880a();
            m5842U1(c1105u, this.f4737t, c1109y, false);
        }
        if (i9 > 0) {
            m5812F2(m6233h0(m5825i2()), i7);
            C1081c c1081c2 = this.f4737t;
            c1081c2.f4763h = i9;
            c1081c2.f4758c = 0;
            c1081c2.m5880a();
            m5842U1(c1105u, this.f4737t, c1109y, false);
        }
        this.f4737t.f4767l = null;
    }

    /* renamed from: r2 */
    private void m5828r2(RecyclerView.C1105u c1105u, C1081c c1081c) {
        if (!c1081c.f4756a || c1081c.f4768m) {
            return;
        }
        int i6 = c1081c.f4762g;
        int i7 = c1081c.f4764i;
        if (c1081c.f4761f == -1) {
            m5830t2(c1105u, i6, i7);
        } else {
            m5831u2(c1105u, i6, i7);
        }
    }

    /* renamed from: s2 */
    private void m5829s2(RecyclerView.C1105u c1105u, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        if (i7 <= i6) {
            while (i6 > i7) {
                m6246n1(i6, c1105u);
                i6--;
            }
        } else {
            for (int i8 = i7 - 1; i8 >= i6; i8--) {
                m6246n1(i8, c1105u);
            }
        }
    }

    /* renamed from: t2 */
    private void m5830t2(RecyclerView.C1105u c1105u, int i6, int i7) {
        int m6193J = m6193J();
        if (i6 < 0) {
            return;
        }
        int mo6601h = (this.f4738u.mo6601h() - i6) + i7;
        if (this.f4741x) {
            for (int i8 = 0; i8 < m6193J; i8++) {
                View m6192I = m6192I(i8);
                if (this.f4738u.mo6600g(m6192I) < mo6601h || this.f4738u.mo6610q(m6192I) < mo6601h) {
                    m5829s2(c1105u, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = m6193J - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View m6192I2 = m6192I(i10);
            if (this.f4738u.mo6600g(m6192I2) < mo6601h || this.f4738u.mo6610q(m6192I2) < mo6601h) {
                m5829s2(c1105u, i9, i10);
                return;
            }
        }
    }

    /* renamed from: u2 */
    private void m5831u2(RecyclerView.C1105u c1105u, int i6, int i7) {
        if (i6 < 0) {
            return;
        }
        int i8 = i6 - i7;
        int m6193J = m6193J();
        if (!this.f4741x) {
            for (int i9 = 0; i9 < m6193J; i9++) {
                View m6192I = m6192I(i9);
                if (this.f4738u.mo6597d(m6192I) > i8 || this.f4738u.mo6609p(m6192I) > i8) {
                    m5829s2(c1105u, 0, i9);
                    return;
                }
            }
            return;
        }
        int i10 = m6193J - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            View m6192I2 = m6192I(i11);
            if (this.f4738u.mo6597d(m6192I2) > i8 || this.f4738u.mo6609p(m6192I2) > i8) {
                m5829s2(c1105u, i10, i11);
                return;
            }
        }
    }

    /* renamed from: w2 */
    private void m5832w2() {
        this.f4741x = (this.f4736s == 1 || !m5857m2()) ? this.f4740w : !this.f4740w;
    }

    /* renamed from: A2 */
    public void mo5767A2(boolean z5) {
        mo5852g(null);
        if (this.f4742y == z5) {
            return;
        }
        this.f4742y = z5;
        m6256t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: C */
    public View mo5833C(int i6) {
        int m6193J = m6193J();
        if (m6193J == 0) {
            return null;
        }
        int m6233h0 = i6 - m6233h0(m6192I(0));
        if (m6233h0 >= 0 && m6233h0 < m6193J) {
            View m6192I = m6192I(m6233h0);
            if (m6233h0(m6192I) == i6) {
                return m6192I;
            }
        }
        return super.mo5833C(i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: D */
    public RecyclerView.LayoutParams mo5769D() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: G1 */
    boolean mo5834G1() {
        return (m6212X() == 1073741824 || m6249p0() == 1073741824 || !m6251q0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: I0 */
    public void mo5835I0(RecyclerView recyclerView, RecyclerView.C1105u c1105u) {
        super.mo5835I0(recyclerView, c1105u);
        if (this.f4730C) {
            m6240k1(c1105u);
            c1105u.m6310c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: I1 */
    public void mo5836I1(RecyclerView recyclerView, RecyclerView.C1109y c1109y, int i6) {
        C1122g c1122g = new C1122g(recyclerView.getContext());
        c1122g.m6349p(i6);
        m6194J1(c1122g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: J0 */
    public View mo5772J0(View view, int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        int m5839R1;
        m5832w2();
        if (m6193J() == 0 || (m5839R1 = m5839R1(i6)) == Integer.MIN_VALUE) {
            return null;
        }
        m5841T1();
        m5811E2(m5839R1, (int) (this.f4738u.mo6607n() * 0.33333334f), false, c1109y);
        C1081c c1081c = this.f4737t;
        c1081c.f4762g = Integer.MIN_VALUE;
        c1081c.f4756a = false;
        m5842U1(c1105u, c1081c, c1109y, true);
        View m5822e2 = m5839R1 == -1 ? m5822e2() : m5821d2();
        View m5826j2 = m5839R1 == -1 ? m5826j2() : m5825i2();
        if (!m5826j2.hasFocusable()) {
            return m5822e2;
        }
        if (m5822e2 == null) {
            return null;
        }
        return m5826j2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: K0 */
    public void mo5837K0(AccessibilityEvent accessibilityEvent) {
        super.mo5837K0(accessibilityEvent);
        if (m6193J() > 0) {
            accessibilityEvent.setFromIndex(m5845Y1());
            accessibilityEvent.setToIndex(m5847a2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: L1 */
    public boolean mo5773L1() {
        return this.f4731D == null && this.f4739v == this.f4742y;
    }

    /* renamed from: M1 */
    protected void mo5838M1(RecyclerView.C1109y c1109y, int[] iArr) {
        int i6;
        int m5854k2 = m5854k2(c1109y);
        if (this.f4737t.f4761f == -1) {
            i6 = 0;
        } else {
            i6 = m5854k2;
            m5854k2 = 0;
        }
        iArr[0] = m5854k2;
        iArr[1] = i6;
    }

    /* renamed from: N1 */
    void mo5775N1(RecyclerView.C1109y c1109y, C1081c c1081c, RecyclerView.AbstractC1099o.c cVar) {
        int i6 = c1081c.f4759d;
        if (i6 < 0 || i6 >= c1109y.m6358b()) {
            return;
        }
        cVar.mo6272a(i6, Math.max(0, c1081c.f4762g));
    }

    /* renamed from: R1 */
    int m5839R1(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 17 ? i6 != 33 ? i6 != 66 ? (i6 == 130 && this.f4736s == 1) ? 1 : Integer.MIN_VALUE : this.f4736s == 0 ? 1 : Integer.MIN_VALUE : this.f4736s == 1 ? -1 : Integer.MIN_VALUE : this.f4736s == 0 ? -1 : Integer.MIN_VALUE : (this.f4736s != 1 && m5857m2()) ? -1 : 1 : (this.f4736s != 1 && m5857m2()) ? 1 : -1;
    }

    /* renamed from: S1 */
    C1081c m5840S1() {
        return new C1081c();
    }

    /* renamed from: T1 */
    void m5841T1() {
        if (this.f4737t == null) {
            this.f4737t = m5840S1();
        }
    }

    /* renamed from: U1 */
    int m5842U1(RecyclerView.C1105u c1105u, C1081c c1081c, RecyclerView.C1109y c1109y, boolean z5) {
        int i6 = c1081c.f4758c;
        int i7 = c1081c.f4762g;
        if (i7 != Integer.MIN_VALUE) {
            if (i6 < 0) {
                c1081c.f4762g = i7 + i6;
            }
            m5828r2(c1105u, c1081c);
        }
        int i8 = c1081c.f4758c + c1081c.f4763h;
        C1080b c1080b = this.f4733F;
        while (true) {
            if ((!c1081c.f4768m && i8 <= 0) || !c1081c.m5882c(c1109y)) {
                break;
            }
            c1080b.m5878a();
            mo5790o2(c1105u, c1109y, c1081c, c1080b);
            if (!c1080b.f4753b) {
                c1081c.f4757b += c1080b.f4752a * c1081c.f4761f;
                if (!c1080b.f4754c || c1081c.f4767l != null || !c1109y.m6361e()) {
                    int i9 = c1081c.f4758c;
                    int i10 = c1080b.f4752a;
                    c1081c.f4758c = i9 - i10;
                    i8 -= i10;
                }
                int i11 = c1081c.f4762g;
                if (i11 != Integer.MIN_VALUE) {
                    int i12 = i11 + c1080b.f4752a;
                    c1081c.f4762g = i12;
                    int i13 = c1081c.f4758c;
                    if (i13 < 0) {
                        c1081c.f4762g = i12 + i13;
                    }
                    m5828r2(c1105u, c1081c);
                }
                if (z5 && c1080b.f4755d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i6 - c1081c.f4758c;
    }

    /* renamed from: W1 */
    View m5843W1(boolean z5, boolean z6) {
        int m6193J;
        int i6;
        if (this.f4741x) {
            m6193J = 0;
            i6 = m6193J();
        } else {
            m6193J = m6193J() - 1;
            i6 = -1;
        }
        return m5850c2(m6193J, i6, z5, z6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: X0 */
    public void mo5784X0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        int i6;
        int i7;
        int i8;
        int i9;
        int m5823g2;
        int i10;
        View mo5833C;
        int mo6600g;
        int i11;
        int i12 = -1;
        if (!(this.f4731D == null && this.f4728A == -1) && c1109y.m6358b() == 0) {
            m6240k1(c1105u);
            return;
        }
        SavedState savedState = this.f4731D;
        if (savedState != null && savedState.m5869f()) {
            this.f4728A = this.f4731D.f4744c;
        }
        m5841T1();
        this.f4737t.f4756a = false;
        m5832w2();
        View m6209V = m6209V();
        C1079a c1079a = this.f4732E;
        if (!c1079a.f4751e || this.f4728A != -1 || this.f4731D != null) {
            c1079a.m5877e();
            C1079a c1079a2 = this.f4732E;
            c1079a2.f4750d = this.f4741x ^ this.f4742y;
            m5810D2(c1105u, c1109y, c1079a2);
            this.f4732E.f4751e = true;
        } else if (m6209V != null && (this.f4738u.mo6600g(m6209V) >= this.f4738u.mo6602i() || this.f4738u.mo6597d(m6209V) <= this.f4738u.mo6606m())) {
            this.f4732E.m5875c(m6209V, m6233h0(m6209V));
        }
        C1081c c1081c = this.f4737t;
        c1081c.f4761f = c1081c.f4766k >= 0 ? 1 : -1;
        int[] iArr = this.f4735H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo5838M1(c1109y, iArr);
        int max = Math.max(0, this.f4735H[0]) + this.f4738u.mo6606m();
        int max2 = Math.max(0, this.f4735H[1]) + this.f4738u.mo6603j();
        if (c1109y.m6361e() && (i10 = this.f4728A) != -1 && this.f4729B != Integer.MIN_VALUE && (mo5833C = mo5833C(i10)) != null) {
            if (this.f4741x) {
                i11 = this.f4738u.mo6602i() - this.f4738u.mo6597d(mo5833C);
                mo6600g = this.f4729B;
            } else {
                mo6600g = this.f4738u.mo6600g(mo5833C) - this.f4738u.mo6606m();
                i11 = this.f4729B;
            }
            int i13 = i11 - mo6600g;
            if (i13 > 0) {
                max += i13;
            } else {
                max2 -= i13;
            }
        }
        C1079a c1079a3 = this.f4732E;
        if (!c1079a3.f4750d ? !this.f4741x : this.f4741x) {
            i12 = 1;
        }
        mo5791q2(c1105u, c1109y, c1079a3, i12);
        m6260w(c1105u);
        this.f4737t.f4768m = m5864v2();
        this.f4737t.f4765j = c1109y.m6361e();
        this.f4737t.f4764i = 0;
        C1079a c1079a4 = this.f4732E;
        if (c1079a4.f4750d) {
            m5815I2(c1079a4);
            C1081c c1081c2 = this.f4737t;
            c1081c2.f4763h = max;
            m5842U1(c1105u, c1081c2, c1109y, false);
            C1081c c1081c3 = this.f4737t;
            i7 = c1081c3.f4757b;
            int i14 = c1081c3.f4759d;
            int i15 = c1081c3.f4758c;
            if (i15 > 0) {
                max2 += i15;
            }
            m5813G2(this.f4732E);
            C1081c c1081c4 = this.f4737t;
            c1081c4.f4763h = max2;
            c1081c4.f4759d += c1081c4.f4760e;
            m5842U1(c1105u, c1081c4, c1109y, false);
            C1081c c1081c5 = this.f4737t;
            i6 = c1081c5.f4757b;
            int i16 = c1081c5.f4758c;
            if (i16 > 0) {
                m5814H2(i14, i7);
                C1081c c1081c6 = this.f4737t;
                c1081c6.f4763h = i16;
                m5842U1(c1105u, c1081c6, c1109y, false);
                i7 = this.f4737t.f4757b;
            }
        } else {
            m5813G2(c1079a4);
            C1081c c1081c7 = this.f4737t;
            c1081c7.f4763h = max2;
            m5842U1(c1105u, c1081c7, c1109y, false);
            C1081c c1081c8 = this.f4737t;
            i6 = c1081c8.f4757b;
            int i17 = c1081c8.f4759d;
            int i18 = c1081c8.f4758c;
            if (i18 > 0) {
                max += i18;
            }
            m5815I2(this.f4732E);
            C1081c c1081c9 = this.f4737t;
            c1081c9.f4763h = max;
            c1081c9.f4759d += c1081c9.f4760e;
            m5842U1(c1105u, c1081c9, c1109y, false);
            C1081c c1081c10 = this.f4737t;
            i7 = c1081c10.f4757b;
            int i19 = c1081c10.f4758c;
            if (i19 > 0) {
                m5812F2(i17, i6);
                C1081c c1081c11 = this.f4737t;
                c1081c11.f4763h = i19;
                m5842U1(c1105u, c1081c11, c1109y, false);
                i6 = this.f4737t.f4757b;
            }
        }
        if (m6193J() > 0) {
            if (this.f4741x ^ this.f4742y) {
                int m5823g22 = m5823g2(i6, c1105u, c1109y, true);
                i8 = i7 + m5823g22;
                i9 = i6 + m5823g22;
                m5823g2 = m5824h2(i8, c1105u, c1109y, false);
            } else {
                int m5824h2 = m5824h2(i7, c1105u, c1109y, true);
                i8 = i7 + m5824h2;
                i9 = i6 + m5824h2;
                m5823g2 = m5823g2(i9, c1105u, c1109y, false);
            }
            i7 = i8 + m5823g2;
            i6 = i9 + m5823g2;
        }
        m5827p2(c1105u, c1109y, i7, i6);
        if (c1109y.m6361e()) {
            this.f4732E.m5877e();
        } else {
            this.f4738u.m6612s();
        }
        this.f4739v = this.f4742y;
    }

    /* renamed from: X1 */
    View m5844X1(boolean z5, boolean z6) {
        int i6;
        int m6193J;
        if (this.f4741x) {
            i6 = m6193J() - 1;
            m6193J = -1;
        } else {
            i6 = 0;
            m6193J = m6193J();
        }
        return m5850c2(i6, m6193J, z5, z6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: Y0 */
    public void mo5785Y0(RecyclerView.C1109y c1109y) {
        super.mo5785Y0(c1109y);
        this.f4731D = null;
        this.f4728A = -1;
        this.f4729B = Integer.MIN_VALUE;
        this.f4732E.m5877e();
    }

    /* renamed from: Y1 */
    public int m5845Y1() {
        View m5850c2 = m5850c2(0, m6193J(), false, true);
        if (m5850c2 == null) {
            return -1;
        }
        return m6233h0(m5850c2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1108x.b
    /* renamed from: a */
    public PointF mo5846a(int i6) {
        if (m6193J() == 0) {
            return null;
        }
        int i7 = (i6 < m6233h0(m6192I(0))) != this.f4741x ? -1 : 1;
        return this.f4736s == 0 ? new PointF(i7, 0.0f) : new PointF(0.0f, i7);
    }

    /* renamed from: a2 */
    public int m5847a2() {
        View m5850c2 = m5850c2(m6193J() - 1, -1, false, true);
        if (m5850c2 == null) {
            return -1;
        }
        return m6233h0(m5850c2);
    }

    /* renamed from: b2 */
    View m5848b2(int i6, int i7) {
        int i8;
        int i9;
        m5841T1();
        if ((i7 > i6 ? (char) 1 : i7 < i6 ? (char) 65535 : (char) 0) == 0) {
            return m6192I(i6);
        }
        if (this.f4738u.mo6600g(m6192I(i6)) < this.f4738u.mo6606m()) {
            i8 = 16644;
            i9 = 16388;
        } else {
            i8 = 4161;
            i9 = 4097;
        }
        return (this.f4736s == 0 ? this.f4911e : this.f4912f).m6653a(i6, i7, i8, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: c1 */
    public void mo5849c1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f4731D = savedState;
            if (this.f4728A != -1) {
                savedState.m5870m();
            }
            m6256t1();
        }
    }

    /* renamed from: c2 */
    View m5850c2(int i6, int i7, boolean z5, boolean z6) {
        m5841T1();
        return (this.f4736s == 0 ? this.f4911e : this.f4912f).m6653a(i6, i7, z5 ? 24579 : 320, z6 ? 320 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: d1 */
    public Parcelable mo5851d1() {
        if (this.f4731D != null) {
            return new SavedState(this.f4731D);
        }
        SavedState savedState = new SavedState();
        if (m6193J() > 0) {
            m5841T1();
            boolean z5 = this.f4739v ^ this.f4741x;
            savedState.f4746g = z5;
            if (z5) {
                View m5825i2 = m5825i2();
                savedState.f4745f = this.f4738u.mo6602i() - this.f4738u.mo6597d(m5825i2);
                savedState.f4744c = m6233h0(m5825i2);
            } else {
                View m5826j2 = m5826j2();
                savedState.f4744c = m6233h0(m5826j2);
                savedState.f4745f = this.f4738u.mo6600g(m5826j2) - this.f4738u.mo6606m();
            }
        } else {
            savedState.m5870m();
        }
        return savedState;
    }

    /* renamed from: f2 */
    View mo5787f2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, boolean z5, boolean z6) {
        int i6;
        int i7;
        int i8;
        m5841T1();
        int m6193J = m6193J();
        if (z6) {
            i7 = m6193J() - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = m6193J;
            i7 = 0;
            i8 = 1;
        }
        int m6358b = c1109y.m6358b();
        int mo6606m = this.f4738u.mo6606m();
        int mo6602i = this.f4738u.mo6602i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i7 != i6) {
            View m6192I = m6192I(i7);
            int m6233h0 = m6233h0(m6192I);
            int mo6600g = this.f4738u.mo6600g(m6192I);
            int mo6597d = this.f4738u.mo6597d(m6192I);
            if (m6233h0 >= 0 && m6233h0 < m6358b) {
                if (!((RecyclerView.LayoutParams) m6192I.getLayoutParams()).m6041c()) {
                    boolean z7 = mo6597d <= mo6606m && mo6600g < mo6606m;
                    boolean z8 = mo6600g >= mo6602i && mo6597d > mo6602i;
                    if (!z7 && !z8) {
                        return m6192I;
                    }
                    if (z5) {
                        if (!z8) {
                            if (view != null) {
                            }
                            view = m6192I;
                        }
                        view2 = m6192I;
                    } else {
                        if (!z7) {
                            if (view != null) {
                            }
                            view = m6192I;
                        }
                        view2 = m6192I;
                    }
                } else if (view3 == null) {
                    view3 = m6192I;
                }
            }
            i7 += i8;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: g */
    public void mo5852g(String str) {
        if (this.f4731D == null) {
            super.mo5852g(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: k */
    public boolean mo5853k() {
        return this.f4736s == 0;
    }

    @Deprecated
    /* renamed from: k2 */
    protected int m5854k2(RecyclerView.C1109y c1109y) {
        if (c1109y.m6360d()) {
            return this.f4738u.mo6607n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: l */
    public boolean mo5855l() {
        return this.f4736s == 1;
    }

    /* renamed from: l2 */
    public int m5856l2() {
        return this.f4736s;
    }

    /* renamed from: m2 */
    protected boolean m5857m2() {
        return m6214Z() == 1;
    }

    /* renamed from: n2 */
    public boolean m5858n2() {
        return this.f4743z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: o */
    public void mo5859o(int i6, int i7, RecyclerView.C1109y c1109y, RecyclerView.AbstractC1099o.c cVar) {
        if (this.f4736s != 0) {
            i6 = i7;
        }
        if (m6193J() == 0 || i6 == 0) {
            return;
        }
        m5841T1();
        m5811E2(i6 > 0 ? 1 : -1, Math.abs(i6), true, c1109y);
        mo5775N1(c1109y, this.f4737t, cVar);
    }

    /* renamed from: o2 */
    void mo5790o2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, C1081c c1081c, C1080b c1080b) {
        int i6;
        int i7;
        int i8;
        int i9;
        int mo6599f;
        View m5883d = c1081c.m5883d(c1105u);
        if (m5883d == null) {
            c1080b.f4753b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) m5883d.getLayoutParams();
        if (c1081c.f4767l == null) {
            if (this.f4741x == (c1081c.f4761f == -1)) {
                m6223d(m5883d);
            } else {
                m6225e(m5883d, 0);
            }
        } else {
            if (this.f4741x == (c1081c.f4761f == -1)) {
                m6218b(m5883d);
            } else {
                m6221c(m5883d, 0);
            }
        }
        m6175A0(m5883d, 0, 0);
        c1080b.f4752a = this.f4738u.mo6598e(m5883d);
        if (this.f4736s == 1) {
            if (m5857m2()) {
                mo6599f = m6247o0() - m6228f0();
                i9 = mo6599f - this.f4738u.mo6599f(m5883d);
            } else {
                i9 = m6226e0();
                mo6599f = this.f4738u.mo6599f(m5883d) + i9;
            }
            int i10 = c1081c.f4761f;
            int i11 = c1081c.f4757b;
            if (i10 == -1) {
                i8 = i11;
                i7 = mo6599f;
                i6 = i11 - c1080b.f4752a;
            } else {
                i6 = i11;
                i7 = mo6599f;
                i8 = c1080b.f4752a + i11;
            }
        } else {
            int m6230g0 = m6230g0();
            int mo6599f2 = this.f4738u.mo6599f(m5883d) + m6230g0;
            int i12 = c1081c.f4761f;
            int i13 = c1081c.f4757b;
            if (i12 == -1) {
                i7 = i13;
                i6 = m6230g0;
                i8 = mo6599f2;
                i9 = i13 - c1080b.f4752a;
            } else {
                i6 = m6230g0;
                i7 = c1080b.f4752a + i13;
                i8 = mo6599f2;
                i9 = i13;
            }
        }
        m6265z0(m5883d, i9, i6, i7, i8);
        if (layoutParams.m6041c() || layoutParams.m6040b()) {
            c1080b.f4754c = true;
        }
        c1080b.f4755d = m5883d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: p */
    public void mo5860p(int i6, RecyclerView.AbstractC1099o.c cVar) {
        boolean z5;
        int i7;
        SavedState savedState = this.f4731D;
        if (savedState == null || !savedState.m5869f()) {
            m5832w2();
            z5 = this.f4741x;
            i7 = this.f4728A;
            if (i7 == -1) {
                i7 = z5 ? i6 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.f4731D;
            z5 = savedState2.f4746g;
            i7 = savedState2.f4744c;
        }
        int i8 = z5 ? -1 : 1;
        for (int i9 = 0; i9 < this.f4734G && i7 >= 0 && i7 < i6; i9++) {
            cVar.mo6272a(i7, 0);
            i7 += i8;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: q */
    public int mo5861q(RecyclerView.C1109y c1109y) {
        return m5816O1(c1109y);
    }

    /* renamed from: q2 */
    void mo5791q2(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, C1079a c1079a, int i6) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: r */
    public int mo5792r(RecyclerView.C1109y c1109y) {
        return m5817P1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: s */
    public int mo5793s(RecyclerView.C1109y c1109y) {
        return m5818Q1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: s0 */
    public boolean mo5862s0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: t */
    public int mo5863t(RecyclerView.C1109y c1109y) {
        return m5816O1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: u */
    public int mo5794u(RecyclerView.C1109y c1109y) {
        return m5817P1(c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: v */
    public int mo5795v(RecyclerView.C1109y c1109y) {
        return m5818Q1(c1109y);
    }

    /* renamed from: v2 */
    boolean m5864v2() {
        return this.f4738u.mo6604k() == 0 && this.f4738u.mo6601h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: w1 */
    public int mo5796w1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (this.f4736s == 1) {
            return 0;
        }
        return m5866x2(i6, c1105u, c1109y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: x1 */
    public void mo5865x1(int i6) {
        this.f4728A = i6;
        this.f4729B = Integer.MIN_VALUE;
        SavedState savedState = this.f4731D;
        if (savedState != null) {
            savedState.m5870m();
        }
        m6256t1();
    }

    /* renamed from: x2 */
    int m5866x2(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (m6193J() == 0 || i6 == 0) {
            return 0;
        }
        m5841T1();
        this.f4737t.f4756a = true;
        int i7 = i6 > 0 ? 1 : -1;
        int abs = Math.abs(i6);
        m5811E2(i7, abs, true, c1109y);
        C1081c c1081c = this.f4737t;
        int m5842U1 = c1081c.f4762g + m5842U1(c1105u, c1081c, c1109y, false);
        if (m5842U1 < 0) {
            return 0;
        }
        if (abs > m5842U1) {
            i6 = i7 * m5842U1;
        }
        this.f4738u.mo6611r(-i6);
        this.f4737t.f4766k = i6;
        return i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
    /* renamed from: y1 */
    public int mo5797y1(int i6, RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y) {
        if (this.f4736s == 0) {
            return 0;
        }
        return m5866x2(i6, c1105u, c1109y);
    }

    /* renamed from: y2 */
    public void m5867y2(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i6);
        }
        mo5852g(null);
        if (i6 != this.f4736s || this.f4738u == null) {
            AbstractC1124i m6595b = AbstractC1124i.m6595b(this, i6);
            this.f4738u = m6595b;
            this.f4732E.f4747a = m6595b;
            this.f4736s = i6;
            m6256t1();
        }
    }

    /* renamed from: z2 */
    public void m5868z2(boolean z5) {
        mo5852g(null);
        if (z5 == this.f4740w) {
            return;
        }
        this.f4740w = z5;
        m6256t1();
    }
}
