package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;
import p099o.C3045b;

/* renamed from: androidx.constraintlayout.core.widgets.a */
/* loaded from: classes.dex */
public class C0379a extends C3045b {

    /* renamed from: X0 */
    private int f1816X0 = 0;

    /* renamed from: Y0 */
    private boolean f1817Y0 = true;

    /* renamed from: Z0 */
    private int f1818Z0 = 0;

    /* renamed from: a1 */
    boolean f1819a1 = false;

    /* renamed from: A1 */
    public int m1798A1() {
        return this.f1818Z0;
    }

    /* renamed from: B1 */
    public int m1799B1() {
        int i6 = this.f1816X0;
        if (i6 == 0 || i6 == 1) {
            return 0;
        }
        return (i6 == 2 || i6 == 3) ? 1 : -1;
    }

    /* renamed from: C1 */
    protected void m1800C1() {
        for (int i6 = 0; i6 < this.f13170W0; i6++) {
            ConstraintWidget constraintWidget = this.f13169V0[i6];
            if (this.f1817Y0 || constraintWidget.mo1748h()) {
                int i7 = this.f1816X0;
                if (i7 == 0 || i7 == 1) {
                    constraintWidget.m1724W0(0, true);
                } else if (i7 == 2 || i7 == 3) {
                    constraintWidget.m1724W0(1, true);
                }
            }
        }
    }

    /* renamed from: D1 */
    public void m1801D1(boolean z5) {
        this.f1817Y0 = z5;
    }

    /* renamed from: E1 */
    public void m1802E1(int i6) {
        this.f1816X0 = i6;
    }

    /* renamed from: F1 */
    public void m1803F1(int i6) {
        this.f1818Z0 = i6;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo1745g(C0372d c0372d, boolean z5) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z6;
        SolverVariable solverVariable;
        ConstraintAnchor constraintAnchor;
        int i6;
        int i7;
        int i8;
        SolverVariable solverVariable2;
        int i9;
        ConstraintAnchor[] constraintAnchorArr2 = this.f1759Y;
        constraintAnchorArr2[0] = this.f1747Q;
        constraintAnchorArr2[2] = this.f1749R;
        constraintAnchorArr2[1] = this.f1751S;
        constraintAnchorArr2[3] = this.f1753T;
        int i10 = 0;
        while (true) {
            constraintAnchorArr = this.f1759Y;
            if (i10 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i10];
            constraintAnchor2.f1711i = c0372d.m1630q(constraintAnchor2);
            i10++;
        }
        int i11 = this.f1816X0;
        if (i11 < 0 || i11 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i11];
        if (!this.f1819a1) {
            m1804x1();
        }
        if (this.f1819a1) {
            this.f1819a1 = false;
            int i12 = this.f1816X0;
            if (i12 == 0 || i12 == 1) {
                c0372d.m1621f(this.f1747Q.f1711i, this.f1776h0);
                solverVariable2 = this.f1751S.f1711i;
                i9 = this.f1776h0;
            } else {
                if (i12 != 2 && i12 != 3) {
                    return;
                }
                c0372d.m1621f(this.f1749R.f1711i, this.f1778i0);
                solverVariable2 = this.f1753T.f1711i;
                i9 = this.f1778i0;
            }
            c0372d.m1621f(solverVariable2, i9);
            return;
        }
        for (int i13 = 0; i13 < this.f13170W0; i13++) {
            ConstraintWidget constraintWidget = this.f13169V0[i13];
            if ((this.f1817Y0 || constraintWidget.mo1748h()) && ((((i7 = this.f1816X0) == 0 || i7 == 1) && constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1747Q.f1708f != null && constraintWidget.f1751S.f1708f != null) || (((i8 = this.f1816X0) == 2 || i8 == 3) && constraintWidget.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1749R.f1708f != null && constraintWidget.f1753T.f1708f != null))) {
                z6 = true;
                break;
            }
        }
        z6 = false;
        boolean z7 = this.f1747Q.m1666l() || this.f1751S.m1666l();
        boolean z8 = this.f1749R.m1666l() || this.f1753T.m1666l();
        int i14 = !(!z6 && (((i6 = this.f1816X0) == 0 && z7) || ((i6 == 2 && z8) || ((i6 == 1 && z7) || (i6 == 3 && z8))))) ? 4 : 5;
        for (int i15 = 0; i15 < this.f13170W0; i15++) {
            ConstraintWidget constraintWidget2 = this.f13169V0[i15];
            if (this.f1817Y0 || constraintWidget2.mo1748h()) {
                SolverVariable m1630q = c0372d.m1630q(constraintWidget2.f1759Y[this.f1816X0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.f1759Y;
                int i16 = this.f1816X0;
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr3[i16];
                constraintAnchor4.f1711i = m1630q;
                ConstraintAnchor constraintAnchor5 = constraintAnchor4.f1708f;
                int i17 = (constraintAnchor5 == null || constraintAnchor5.f1706d != this) ? 0 : constraintAnchor4.f1709g + 0;
                if (i16 == 0 || i16 == 2) {
                    c0372d.m1624i(constraintAnchor3.f1711i, m1630q, this.f1818Z0 - i17, z6);
                } else {
                    c0372d.m1622g(constraintAnchor3.f1711i, m1630q, this.f1818Z0 + i17, z6);
                }
                c0372d.m1620e(constraintAnchor3.f1711i, m1630q, this.f1818Z0 + i17, i14);
            }
        }
        int i18 = this.f1816X0;
        if (i18 == 0) {
            c0372d.m1620e(this.f1751S.f1711i, this.f1747Q.f1711i, 0, 8);
            c0372d.m1620e(this.f1747Q.f1711i, this.f1766c0.f1751S.f1711i, 0, 4);
            solverVariable = this.f1747Q.f1711i;
            constraintAnchor = this.f1766c0.f1747Q;
        } else if (i18 == 1) {
            c0372d.m1620e(this.f1747Q.f1711i, this.f1751S.f1711i, 0, 8);
            c0372d.m1620e(this.f1747Q.f1711i, this.f1766c0.f1747Q.f1711i, 0, 4);
            solverVariable = this.f1747Q.f1711i;
            constraintAnchor = this.f1766c0.f1751S;
        } else if (i18 == 2) {
            c0372d.m1620e(this.f1753T.f1711i, this.f1749R.f1711i, 0, 8);
            c0372d.m1620e(this.f1749R.f1711i, this.f1766c0.f1753T.f1711i, 0, 4);
            solverVariable = this.f1749R.f1711i;
            constraintAnchor = this.f1766c0.f1749R;
        } else {
            if (i18 != 3) {
                return;
            }
            c0372d.m1620e(this.f1749R.f1711i, this.f1753T.f1711i, 0, 8);
            c0372d.m1620e(this.f1749R.f1711i, this.f1766c0.f1749R.f1711i, 0, 4);
            solverVariable = this.f1749R.f1711i;
            constraintAnchor = this.f1766c0.f1753T;
        }
        c0372d.m1620e(solverVariable, constraintAnchor.f1711i, 0, 0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: h */
    public boolean mo1748h() {
        return true;
    }

    @Override // p099o.C3045b, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: n */
    public void mo1764n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1764n(constraintWidget, hashMap);
        C0379a c0379a = (C0379a) constraintWidget;
        this.f1816X0 = c0379a.f1816X0;
        this.f1817Y0 = c0379a.f1817Y0;
        this.f1818Z0 = c0379a.f1818Z0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: p0 */
    public boolean mo1771p0() {
        return this.f1819a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: q0 */
    public boolean mo1774q0() {
        return this.f1819a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m1788v() + " {";
        for (int i6 = 0; i6 < this.f13170W0; i6++) {
            ConstraintWidget constraintWidget = this.f13169V0[i6];
            if (i6 > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.m1788v();
        }
        return str + "}";
    }

    /* renamed from: x1 */
    public boolean m1804x1() {
        int i6;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        ConstraintAnchor.Type type3;
        int i7;
        int i8;
        int i9 = 0;
        boolean z5 = true;
        while (true) {
            i6 = this.f13170W0;
            if (i9 >= i6) {
                break;
            }
            ConstraintWidget constraintWidget = this.f13169V0[i9];
            if ((this.f1817Y0 || constraintWidget.mo1748h()) && ((((i7 = this.f1816X0) == 0 || i7 == 1) && !constraintWidget.mo1771p0()) || (((i8 = this.f1816X0) == 2 || i8 == 3) && !constraintWidget.mo1774q0()))) {
                z5 = false;
            }
            i9++;
        }
        if (!z5 || i6 <= 0) {
            return false;
        }
        int i10 = 0;
        boolean z6 = false;
        for (int i11 = 0; i11 < this.f13170W0; i11++) {
            ConstraintWidget constraintWidget2 = this.f13169V0[i11];
            if (this.f1817Y0 || constraintWidget2.mo1748h()) {
                if (!z6) {
                    int i12 = this.f1816X0;
                    if (i12 == 0) {
                        type3 = ConstraintAnchor.Type.LEFT;
                    } else if (i12 == 1) {
                        type3 = ConstraintAnchor.Type.RIGHT;
                    } else if (i12 == 2) {
                        type3 = ConstraintAnchor.Type.TOP;
                    } else {
                        if (i12 == 3) {
                            type3 = ConstraintAnchor.Type.BOTTOM;
                        }
                        z6 = true;
                    }
                    i10 = constraintWidget2.mo1773q(type3).m1659e();
                    z6 = true;
                }
                int i13 = this.f1816X0;
                if (i13 == 0) {
                    type2 = ConstraintAnchor.Type.LEFT;
                } else {
                    if (i13 == 1) {
                        type = ConstraintAnchor.Type.RIGHT;
                    } else if (i13 == 2) {
                        type2 = ConstraintAnchor.Type.TOP;
                    } else if (i13 == 3) {
                        type = ConstraintAnchor.Type.BOTTOM;
                    }
                    i10 = Math.max(i10, constraintWidget2.mo1773q(type).m1659e());
                }
                i10 = Math.min(i10, constraintWidget2.mo1773q(type2).m1659e());
            }
        }
        int i14 = i10 + this.f1818Z0;
        int i15 = this.f1816X0;
        if (i15 == 0 || i15 == 1) {
            m1700J0(i14, i14);
        } else {
            m1706M0(i14, i14);
        }
        this.f1819a1 = true;
        return true;
    }

    /* renamed from: y1 */
    public boolean m1805y1() {
        return this.f1817Y0;
    }

    /* renamed from: z1 */
    public int m1806z1() {
        return this.f1816X0;
    }
}
