package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.core.widgets.f */
/* loaded from: classes.dex */
public class C0398f extends ConstraintWidget {

    /* renamed from: V0 */
    protected float f1999V0 = -1.0f;

    /* renamed from: W0 */
    protected int f2000W0 = -1;

    /* renamed from: X0 */
    protected int f2001X0 = -1;

    /* renamed from: Y0 */
    protected boolean f2002Y0 = true;

    /* renamed from: Z0 */
    private ConstraintAnchor f2003Z0 = this.f1749R;

    /* renamed from: a1 */
    private int f2004a1 = 0;

    /* renamed from: b1 */
    private int f2005b1 = 0;

    /* renamed from: c1 */
    private boolean f2006c1;

    /* renamed from: androidx.constraintlayout.core.widgets.f$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f2007a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f2007a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2007a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2007a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2007a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2007a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2007a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2007a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2007a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2007a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C0398f() {
        this.f1760Z.clear();
        this.f1760Z.add(this.f2003Z0);
        int length = this.f1759Y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f1759Y[i6] = this.f2003Z0;
        }
    }

    /* renamed from: A1 */
    public void m1977A1(int i6) {
        this.f2003Z0.m1674t(i6);
        this.f2006c1 = true;
    }

    /* renamed from: B1 */
    public void m1978B1(int i6) {
        if (i6 > -1) {
            this.f1999V0 = -1.0f;
            this.f2000W0 = i6;
            this.f2001X0 = -1;
        }
    }

    /* renamed from: C1 */
    public void m1979C1(int i6) {
        if (i6 > -1) {
            this.f1999V0 = -1.0f;
            this.f2000W0 = -1;
            this.f2001X0 = i6;
        }
    }

    /* renamed from: D1 */
    public void m1980D1(float f6) {
        if (f6 > -1.0f) {
            this.f1999V0 = f6;
            this.f2000W0 = -1;
            this.f2001X0 = -1;
        }
    }

    /* renamed from: E1 */
    public void m1981E1(int i6) {
        if (this.f2004a1 == i6) {
            return;
        }
        this.f2004a1 = i6;
        this.f1760Z.clear();
        this.f2003Z0 = this.f2004a1 == 1 ? this.f1747Q : this.f1749R;
        this.f1760Z.add(this.f2003Z0);
        int length = this.f1759Y.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f1759Y[i7] = this.f2003Z0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo1745g(C0372d c0372d, boolean z5) {
        C0396d c0396d = (C0396d) m1705M();
        if (c0396d == null) {
            return;
        }
        ConstraintAnchor mo1773q = c0396d.mo1773q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor mo1773q2 = c0396d.mo1773q(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f1766c0;
        boolean z6 = constraintWidget != null && constraintWidget.f1764b0[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f2004a1 == 0) {
            mo1773q = c0396d.mo1773q(ConstraintAnchor.Type.TOP);
            mo1773q2 = c0396d.mo1773q(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f1766c0;
            z6 = constraintWidget2 != null && constraintWidget2.f1764b0[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f2006c1 && this.f2003Z0.m1668n()) {
            SolverVariable m1630q = c0372d.m1630q(this.f2003Z0);
            c0372d.m1621f(m1630q, this.f2003Z0.m1659e());
            if (this.f2000W0 != -1) {
                if (z6) {
                    c0372d.m1623h(c0372d.m1630q(mo1773q2), m1630q, 0, 5);
                }
            } else if (this.f2001X0 != -1 && z6) {
                SolverVariable m1630q2 = c0372d.m1630q(mo1773q2);
                c0372d.m1623h(m1630q, c0372d.m1630q(mo1773q), 0, 5);
                c0372d.m1623h(m1630q2, m1630q, 0, 5);
            }
            this.f2006c1 = false;
            return;
        }
        if (this.f2000W0 != -1) {
            SolverVariable m1630q3 = c0372d.m1630q(this.f2003Z0);
            c0372d.m1620e(m1630q3, c0372d.m1630q(mo1773q), this.f2000W0, 8);
            if (z6) {
                c0372d.m1623h(c0372d.m1630q(mo1773q2), m1630q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f2001X0 == -1) {
            if (this.f1999V0 != -1.0f) {
                c0372d.m1619d(C0372d.m1611s(c0372d, c0372d.m1630q(this.f2003Z0), c0372d.m1630q(mo1773q2), this.f1999V0));
                return;
            }
            return;
        }
        SolverVariable m1630q4 = c0372d.m1630q(this.f2003Z0);
        SolverVariable m1630q5 = c0372d.m1630q(mo1773q2);
        c0372d.m1620e(m1630q4, m1630q5, -this.f2001X0, 8);
        if (z6) {
            c0372d.m1623h(m1630q4, c0372d.m1630q(mo1773q), 0, 5);
            c0372d.m1623h(m1630q5, m1630q4, 0, 5);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: h */
    public boolean mo1748h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: n */
    public void mo1764n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1764n(constraintWidget, hashMap);
        C0398f c0398f = (C0398f) constraintWidget;
        this.f1999V0 = c0398f.f1999V0;
        this.f2000W0 = c0398f.f2000W0;
        this.f2001X0 = c0398f.f2001X0;
        this.f2002Y0 = c0398f.f2002Y0;
        m1981E1(c0398f.f2004a1);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: p0 */
    public boolean mo1771p0() {
        return this.f2006c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: q */
    public ConstraintAnchor mo1773q(ConstraintAnchor.Type type) {
        int i6 = a.f2007a[type.ordinal()];
        if (i6 == 1 || i6 == 2) {
            if (this.f2004a1 == 1) {
                return this.f2003Z0;
            }
            return null;
        }
        if ((i6 == 3 || i6 == 4) && this.f2004a1 == 0) {
            return this.f2003Z0;
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: q0 */
    public boolean mo1774q0() {
        return this.f2006c1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: u1 */
    public void mo1787u1(C0372d c0372d, boolean z5) {
        if (m1705M() == null) {
            return;
        }
        int m1634x = c0372d.m1634x(this.f2003Z0);
        if (this.f2004a1 == 1) {
            m1775q1(m1634x);
            m1778r1(0);
            m1712P0(m1705M().m1796z());
            m1769o1(0);
            return;
        }
        m1775q1(0);
        m1778r1(m1634x);
        m1769o1(m1705M().m1727Y());
        m1712P0(0);
    }

    /* renamed from: v1 */
    public ConstraintAnchor m1982v1() {
        return this.f2003Z0;
    }

    /* renamed from: w1 */
    public int m1983w1() {
        return this.f2004a1;
    }

    /* renamed from: x1 */
    public int m1984x1() {
        return this.f2000W0;
    }

    /* renamed from: y1 */
    public int m1985y1() {
        return this.f2001X0;
    }

    /* renamed from: z1 */
    public float m1986z1() {
        return this.f1999V0;
    }
}
