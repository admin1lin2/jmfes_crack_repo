package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.core.widgets.e */
/* loaded from: classes.dex */
public class C0397e extends C0401i {

    /* renamed from: H1 */
    private ConstraintWidget[] f1963H1;

    /* renamed from: k1 */
    private int f1965k1 = -1;

    /* renamed from: l1 */
    private int f1966l1 = -1;

    /* renamed from: m1 */
    private int f1967m1 = -1;

    /* renamed from: n1 */
    private int f1968n1 = -1;

    /* renamed from: o1 */
    private int f1969o1 = -1;

    /* renamed from: p1 */
    private int f1970p1 = -1;

    /* renamed from: q1 */
    private float f1971q1 = 0.5f;

    /* renamed from: r1 */
    private float f1972r1 = 0.5f;

    /* renamed from: s1 */
    private float f1973s1 = 0.5f;

    /* renamed from: t1 */
    private float f1974t1 = 0.5f;

    /* renamed from: u1 */
    private float f1975u1 = 0.5f;

    /* renamed from: v1 */
    private float f1976v1 = 0.5f;

    /* renamed from: w1 */
    private int f1977w1 = 0;

    /* renamed from: x1 */
    private int f1978x1 = 0;

    /* renamed from: y1 */
    private int f1979y1 = 2;

    /* renamed from: z1 */
    private int f1980z1 = 2;

    /* renamed from: A1 */
    private int f1956A1 = 0;

    /* renamed from: B1 */
    private int f1957B1 = -1;

    /* renamed from: C1 */
    private int f1958C1 = 0;

    /* renamed from: D1 */
    private ArrayList<a> f1959D1 = new ArrayList<>();

    /* renamed from: E1 */
    private ConstraintWidget[] f1960E1 = null;

    /* renamed from: F1 */
    private ConstraintWidget[] f1961F1 = null;

    /* renamed from: G1 */
    private int[] f1962G1 = null;

    /* renamed from: I1 */
    private int f1964I1 = 0;

    /* renamed from: androidx.constraintlayout.core.widgets.e$a */
    private class a {

        /* renamed from: a */
        private int f1981a;

        /* renamed from: d */
        private ConstraintAnchor f1984d;

        /* renamed from: e */
        private ConstraintAnchor f1985e;

        /* renamed from: f */
        private ConstraintAnchor f1986f;

        /* renamed from: g */
        private ConstraintAnchor f1987g;

        /* renamed from: h */
        private int f1988h;

        /* renamed from: i */
        private int f1989i;

        /* renamed from: j */
        private int f1990j;

        /* renamed from: k */
        private int f1991k;

        /* renamed from: q */
        private int f1997q;

        /* renamed from: b */
        private ConstraintWidget f1982b = null;

        /* renamed from: c */
        int f1983c = 0;

        /* renamed from: l */
        private int f1992l = 0;

        /* renamed from: m */
        private int f1993m = 0;

        /* renamed from: n */
        private int f1994n = 0;

        /* renamed from: o */
        private int f1995o = 0;

        /* renamed from: p */
        private int f1996p = 0;

        public a(int i6, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i7) {
            this.f1988h = 0;
            this.f1989i = 0;
            this.f1990j = 0;
            this.f1991k = 0;
            this.f1997q = 0;
            this.f1981a = i6;
            this.f1984d = constraintAnchor;
            this.f1985e = constraintAnchor2;
            this.f1986f = constraintAnchor3;
            this.f1987g = constraintAnchor4;
            this.f1988h = C0397e.this.m1992D1();
            this.f1989i = C0397e.this.m1994F1();
            this.f1990j = C0397e.this.m1993E1();
            this.f1991k = C0397e.this.m1991C1();
            this.f1997q = i7;
        }

        /* renamed from: h */
        private void m1968h() {
            this.f1992l = 0;
            this.f1993m = 0;
            this.f1982b = null;
            this.f1983c = 0;
            int i6 = this.f1995o;
            for (int i7 = 0; i7 < i6 && this.f1994n + i7 < C0397e.this.f1964I1; i7++) {
                ConstraintWidget constraintWidget = C0397e.this.f1963H1[this.f1994n + i7];
                if (this.f1981a == 0) {
                    int m1727Y = constraintWidget.m1727Y();
                    int i8 = C0397e.this.f1977w1;
                    if (constraintWidget.m1725X() == 8) {
                        i8 = 0;
                    }
                    this.f1992l += m1727Y + i8;
                    int m1941o2 = C0397e.this.m1941o2(constraintWidget, this.f1997q);
                    if (this.f1982b == null || this.f1983c < m1941o2) {
                        this.f1982b = constraintWidget;
                        this.f1983c = m1941o2;
                        this.f1993m = m1941o2;
                    }
                } else {
                    int m1942p2 = C0397e.this.m1942p2(constraintWidget, this.f1997q);
                    int m1941o22 = C0397e.this.m1941o2(constraintWidget, this.f1997q);
                    int i9 = C0397e.this.f1978x1;
                    if (constraintWidget.m1725X() == 8) {
                        i9 = 0;
                    }
                    this.f1993m += m1941o22 + i9;
                    if (this.f1982b == null || this.f1983c < m1942p2) {
                        this.f1982b = constraintWidget;
                        this.f1983c = m1942p2;
                        this.f1992l = m1942p2;
                    }
                }
            }
        }

        /* renamed from: b */
        public void m1969b(ConstraintWidget constraintWidget) {
            if (this.f1981a == 0) {
                int m1942p2 = C0397e.this.m1942p2(constraintWidget, this.f1997q);
                if (constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1996p++;
                    m1942p2 = 0;
                }
                this.f1992l += m1942p2 + (constraintWidget.m1725X() != 8 ? C0397e.this.f1977w1 : 0);
                int m1941o2 = C0397e.this.m1941o2(constraintWidget, this.f1997q);
                if (this.f1982b == null || this.f1983c < m1941o2) {
                    this.f1982b = constraintWidget;
                    this.f1983c = m1941o2;
                    this.f1993m = m1941o2;
                }
            } else {
                int m1942p22 = C0397e.this.m1942p2(constraintWidget, this.f1997q);
                int m1941o22 = C0397e.this.m1941o2(constraintWidget, this.f1997q);
                if (constraintWidget.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f1996p++;
                    m1941o22 = 0;
                }
                this.f1993m += m1941o22 + (constraintWidget.m1725X() != 8 ? C0397e.this.f1978x1 : 0);
                if (this.f1982b == null || this.f1983c < m1942p22) {
                    this.f1982b = constraintWidget;
                    this.f1983c = m1942p22;
                    this.f1992l = m1942p22;
                }
            }
            this.f1995o++;
        }

        /* renamed from: c */
        public void m1970c() {
            this.f1983c = 0;
            this.f1982b = null;
            this.f1992l = 0;
            this.f1993m = 0;
            this.f1994n = 0;
            this.f1995o = 0;
            this.f1996p = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:154:0x026d  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0270  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m1971d(boolean r17, int r18, boolean r19) {
            /*
                Method dump skipped, instructions count: 850
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.C0397e.a.m1971d(boolean, int, boolean):void");
        }

        /* renamed from: e */
        public int m1972e() {
            return this.f1981a == 1 ? this.f1993m - C0397e.this.f1978x1 : this.f1993m;
        }

        /* renamed from: f */
        public int m1973f() {
            return this.f1981a == 0 ? this.f1992l - C0397e.this.f1977w1 : this.f1992l;
        }

        /* renamed from: g */
        public void m1974g(int i6) {
            C0397e c0397e;
            ConstraintWidget.DimensionBehaviour m1686C;
            int m1727Y;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour;
            int i7;
            int i8 = this.f1996p;
            if (i8 == 0) {
                return;
            }
            int i9 = this.f1995o;
            int i10 = i6 / i8;
            for (int i11 = 0; i11 < i9 && this.f1994n + i11 < C0397e.this.f1964I1; i11++) {
                ConstraintWidget constraintWidget = C0397e.this.f1963H1[this.f1994n + i11];
                if (this.f1981a == 0) {
                    if (constraintWidget != null && constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1805w == 0) {
                        c0397e = C0397e.this;
                        m1686C = ConstraintWidget.DimensionBehaviour.FIXED;
                        dimensionBehaviour = constraintWidget.m1721V();
                        i7 = constraintWidget.m1796z();
                        m1727Y = i10;
                        c0397e.m1995H1(constraintWidget, m1686C, m1727Y, dimensionBehaviour, i7);
                    }
                } else {
                    if (constraintWidget != null && constraintWidget.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f1807x == 0) {
                        c0397e = C0397e.this;
                        m1686C = constraintWidget.m1686C();
                        m1727Y = constraintWidget.m1727Y();
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                        i7 = i10;
                        c0397e.m1995H1(constraintWidget, m1686C, m1727Y, dimensionBehaviour, i7);
                    }
                }
            }
            m1968h();
        }

        /* renamed from: i */
        public void m1975i(int i6) {
            this.f1994n = i6;
        }

        /* renamed from: j */
        public void m1976j(int i6, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i7, int i8, int i9, int i10, int i11) {
            this.f1981a = i6;
            this.f1984d = constraintAnchor;
            this.f1985e = constraintAnchor2;
            this.f1986f = constraintAnchor3;
            this.f1987g = constraintAnchor4;
            this.f1988h = i7;
            this.f1989i = i8;
            this.f1990j = i9;
            this.f1991k = i10;
            this.f1997q = i11;
        }
    }

    /* renamed from: n2 */
    private void m1940n2(boolean z5) {
        ConstraintWidget constraintWidget;
        float f6;
        int i6;
        if (this.f1962G1 == null || this.f1961F1 == null || this.f1960E1 == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f1964I1; i7++) {
            this.f1963H1[i7].m1793x0();
        }
        int[] iArr = this.f1962G1;
        int i8 = iArr[0];
        int i9 = iArr[1];
        float f7 = this.f1971q1;
        ConstraintWidget constraintWidget2 = null;
        int i10 = 0;
        while (i10 < i8) {
            if (z5) {
                i6 = (i8 - i10) - 1;
                f6 = 1.0f - this.f1971q1;
            } else {
                f6 = f7;
                i6 = i10;
            }
            ConstraintWidget constraintWidget3 = this.f1961F1[i6];
            if (constraintWidget3 != null && constraintWidget3.m1725X() != 8) {
                if (i10 == 0) {
                    constraintWidget3.m1758l(constraintWidget3.f1747Q, this.f1747Q, m1992D1());
                    constraintWidget3.m1715R0(this.f1965k1);
                    constraintWidget3.m1714Q0(f6);
                }
                if (i10 == i8 - 1) {
                    constraintWidget3.m1758l(constraintWidget3.f1751S, this.f1751S, m1993E1());
                }
                if (i10 > 0 && constraintWidget2 != null) {
                    constraintWidget3.m1758l(constraintWidget3.f1747Q, constraintWidget2.f1751S, this.f1977w1);
                    constraintWidget2.m1758l(constraintWidget2.f1751S, constraintWidget3.f1747Q, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i10++;
            f7 = f6;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            ConstraintWidget constraintWidget4 = this.f1960E1[i11];
            if (constraintWidget4 != null && constraintWidget4.m1725X() != 8) {
                if (i11 == 0) {
                    constraintWidget4.m1758l(constraintWidget4.f1749R, this.f1749R, m1994F1());
                    constraintWidget4.m1751i1(this.f1966l1);
                    constraintWidget4.m1749h1(this.f1972r1);
                }
                if (i11 == i9 - 1) {
                    constraintWidget4.m1758l(constraintWidget4.f1753T, this.f1753T, m1991C1());
                }
                if (i11 > 0 && constraintWidget2 != null) {
                    constraintWidget4.m1758l(constraintWidget4.f1749R, constraintWidget2.f1753T, this.f1978x1);
                    constraintWidget2.m1758l(constraintWidget2.f1753T, constraintWidget4.f1749R, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i12 = 0; i12 < i8; i12++) {
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = (i13 * i8) + i12;
                if (this.f1958C1 == 1) {
                    i14 = (i12 * i9) + i13;
                }
                ConstraintWidget[] constraintWidgetArr = this.f1963H1;
                if (i14 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i14]) != null && constraintWidget.m1725X() != 8) {
                    ConstraintWidget constraintWidget5 = this.f1961F1[i12];
                    ConstraintWidget constraintWidget6 = this.f1960E1[i13];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.m1758l(constraintWidget.f1747Q, constraintWidget5.f1747Q, 0);
                        constraintWidget.m1758l(constraintWidget.f1751S, constraintWidget5.f1751S, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.m1758l(constraintWidget.f1749R, constraintWidget6.f1749R, 0);
                        constraintWidget.m1758l(constraintWidget.f1753T, constraintWidget6.f1753T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o2 */
    public final int m1941o2(ConstraintWidget constraintWidget, int i6) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i7 = constraintWidget.f1807x;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (constraintWidget.f1723E * i6);
                if (i8 != constraintWidget.m1796z()) {
                    constraintWidget.m1736c1(true);
                    m1995H1(constraintWidget, constraintWidget.m1686C(), constraintWidget.m1727Y(), ConstraintWidget.DimensionBehaviour.FIXED, i8);
                }
                return i8;
            }
            if (i7 == 1) {
                return constraintWidget.m1796z();
            }
            if (i7 == 3) {
                return (int) ((constraintWidget.m1727Y() * constraintWidget.f1772f0) + 0.5f);
            }
        }
        return constraintWidget.m1796z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p2 */
    public final int m1942p2(ConstraintWidget constraintWidget, int i6) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i7 = constraintWidget.f1805w;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (constraintWidget.f1717B * i6);
                if (i8 != constraintWidget.m1727Y()) {
                    constraintWidget.m1736c1(true);
                    m1995H1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i8, constraintWidget.m1721V(), constraintWidget.m1796z());
                }
                return i8;
            }
            if (i7 == 1) {
                return constraintWidget.m1727Y();
            }
            if (i7 == 3) {
                return (int) ((constraintWidget.m1796z() * constraintWidget.f1772f0) + 0.5f);
            }
        }
        return constraintWidget.m1727Y();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x010b -> B:21:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x010d -> B:21:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0113 -> B:21:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0115 -> B:21:0x0057). Please report as a decompilation issue!!! */
    /* renamed from: q2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1943q2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.C0397e.m1943q2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    /* renamed from: r2 */
    private void m1944r2(ConstraintWidget[] constraintWidgetArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        int i10;
        ConstraintAnchor constraintAnchor;
        int m1993E1;
        ConstraintAnchor constraintAnchor2;
        int m1991C1;
        int i11;
        if (i6 == 0) {
            return;
        }
        this.f1959D1.clear();
        a aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
        this.f1959D1.add(aVar);
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        if (i7 == 0) {
            while (i14 < i6) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i14];
                int m1942p2 = m1942p2(constraintWidget, i8);
                if (constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i12++;
                }
                int i15 = i12;
                boolean z5 = (i13 == i8 || (this.f1977w1 + i13) + m1942p2 > i8) && aVar.f1982b != null;
                if (!z5 && i14 > 0 && (i11 = this.f1957B1) > 0 && i14 % i11 == 0) {
                    z5 = true;
                }
                if (z5) {
                    aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
                    aVar.m1975i(i14);
                    this.f1959D1.add(aVar);
                } else if (i14 > 0) {
                    i13 += this.f1977w1 + m1942p2;
                    aVar.m1969b(constraintWidget);
                    i14++;
                    i12 = i15;
                }
                i13 = m1942p2;
                aVar.m1969b(constraintWidget);
                i14++;
                i12 = i15;
            }
        } else {
            while (i14 < i6) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i14];
                int m1941o2 = m1941o2(constraintWidget2, i8);
                if (constraintWidget2.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i12++;
                }
                int i16 = i12;
                boolean z6 = (i13 == i8 || (this.f1978x1 + i13) + m1941o2 > i8) && aVar.f1982b != null;
                if (!z6 && i14 > 0 && (i9 = this.f1957B1) > 0 && i14 % i9 == 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
                    aVar.m1975i(i14);
                    this.f1959D1.add(aVar);
                } else if (i14 > 0) {
                    i13 += this.f1978x1 + m1941o2;
                    aVar.m1969b(constraintWidget2);
                    i14++;
                    i12 = i16;
                }
                i13 = m1941o2;
                aVar.m1969b(constraintWidget2);
                i14++;
                i12 = i16;
            }
        }
        int size = this.f1959D1.size();
        ConstraintAnchor constraintAnchor3 = this.f1747Q;
        ConstraintAnchor constraintAnchor4 = this.f1749R;
        ConstraintAnchor constraintAnchor5 = this.f1751S;
        ConstraintAnchor constraintAnchor6 = this.f1753T;
        int m1992D1 = m1992D1();
        int m1994F1 = m1994F1();
        int m1993E12 = m1993E1();
        int m1991C12 = m1991C1();
        ConstraintWidget.DimensionBehaviour m1686C = m1686C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z7 = m1686C == dimensionBehaviour || m1721V() == dimensionBehaviour;
        if (i12 > 0 && z7) {
            for (int i17 = 0; i17 < size; i17++) {
                a aVar2 = this.f1959D1.get(i17);
                aVar2.m1974g(i8 - (i7 == 0 ? aVar2.m1973f() : aVar2.m1972e()));
            }
        }
        int i18 = m1994F1;
        int i19 = m1993E12;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = m1992D1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i24 = m1991C12;
        while (i22 < size) {
            a aVar3 = this.f1959D1.get(i22);
            if (i7 == 0) {
                if (i22 < size - 1) {
                    constraintAnchor2 = this.f1959D1.get(i22 + 1).f1982b.f1749R;
                    m1991C1 = 0;
                } else {
                    constraintAnchor2 = this.f1753T;
                    m1991C1 = m1991C1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f1982b.f1753T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i25 = i20;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i26 = i21;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i10 = i22;
                aVar3.m1976j(i7, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i23, i18, i19, m1991C1, i8);
                int max = Math.max(i26, aVar3.m1973f());
                i20 = i25 + aVar3.m1972e();
                if (i10 > 0) {
                    i20 += this.f1978x1;
                }
                constraintAnchor8 = constraintAnchor11;
                i21 = max;
                constraintAnchor7 = constraintAnchor9;
                i18 = 0;
                constraintAnchor = constraintAnchor14;
                int i27 = m1991C1;
                constraintAnchor6 = constraintAnchor2;
                i24 = i27;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i28 = i20;
                int i29 = i21;
                i10 = i22;
                if (i10 < size - 1) {
                    constraintAnchor = this.f1959D1.get(i10 + 1).f1982b.f1747Q;
                    m1993E1 = 0;
                } else {
                    constraintAnchor = this.f1751S;
                    m1993E1 = m1993E1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f1982b.f1751S;
                aVar3.m1976j(i7, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i23, i18, m1993E1, i24, i8);
                i21 = i29 + aVar3.m1973f();
                int max2 = Math.max(i28, aVar3.m1972e());
                if (i10 > 0) {
                    i21 += this.f1977w1;
                }
                i20 = max2;
                i19 = m1993E1;
                constraintAnchor8 = constraintAnchor16;
                i23 = 0;
            }
            i22 = i10 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i21;
        iArr[1] = i20;
    }

    /* renamed from: s2 */
    private void m1945s2(ConstraintWidget[] constraintWidgetArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        int i10;
        ConstraintAnchor constraintAnchor;
        int m1993E1;
        ConstraintAnchor constraintAnchor2;
        int m1991C1;
        int i11;
        if (i6 == 0) {
            return;
        }
        this.f1959D1.clear();
        a aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
        this.f1959D1.add(aVar);
        int i12 = 0;
        int i13 = 0;
        if (i7 == 0) {
            int i14 = 0;
            int i15 = 0;
            while (i15 < i6) {
                int i16 = i12 + 1;
                ConstraintWidget constraintWidget = constraintWidgetArr[i15];
                int m1942p2 = m1942p2(constraintWidget, i8);
                if (constraintWidget.m1686C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i17 = i13;
                boolean z5 = (i14 == i8 || (this.f1977w1 + i14) + m1942p2 > i8) && aVar.f1982b != null;
                if (!z5 && i15 > 0 && (i11 = this.f1957B1) > 0 && i16 > i11) {
                    z5 = true;
                }
                if (z5) {
                    aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
                    aVar.m1975i(i15);
                    this.f1959D1.add(aVar);
                    i12 = i16;
                    i14 = m1942p2;
                } else {
                    i14 = i15 > 0 ? i14 + this.f1977w1 + m1942p2 : m1942p2;
                    i12 = 0;
                }
                aVar.m1969b(constraintWidget);
                i15++;
                i13 = i17;
            }
        } else {
            int i18 = 0;
            while (i18 < i6) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i18];
                int m1941o2 = m1941o2(constraintWidget2, i8);
                if (constraintWidget2.m1721V() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z6 = (i12 == i8 || (this.f1978x1 + i12) + m1941o2 > i8) && aVar.f1982b != null;
                if (!z6 && i18 > 0 && (i9 = this.f1957B1) > 0 && i9 < 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
                    aVar.m1975i(i18);
                    this.f1959D1.add(aVar);
                } else if (i18 > 0) {
                    i12 += this.f1978x1 + m1941o2;
                    aVar.m1969b(constraintWidget2);
                    i18++;
                    i13 = i19;
                }
                i12 = m1941o2;
                aVar.m1969b(constraintWidget2);
                i18++;
                i13 = i19;
            }
        }
        int size = this.f1959D1.size();
        ConstraintAnchor constraintAnchor3 = this.f1747Q;
        ConstraintAnchor constraintAnchor4 = this.f1749R;
        ConstraintAnchor constraintAnchor5 = this.f1751S;
        ConstraintAnchor constraintAnchor6 = this.f1753T;
        int m1992D1 = m1992D1();
        int m1994F1 = m1994F1();
        int m1993E12 = m1993E1();
        int m1991C12 = m1991C1();
        ConstraintWidget.DimensionBehaviour m1686C = m1686C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z7 = m1686C == dimensionBehaviour || m1721V() == dimensionBehaviour;
        if (i13 > 0 && z7) {
            for (int i20 = 0; i20 < size; i20++) {
                a aVar2 = this.f1959D1.get(i20);
                aVar2.m1974g(i8 - (i7 == 0 ? aVar2.m1973f() : aVar2.m1972e()));
            }
        }
        int i21 = m1994F1;
        int i22 = m1993E12;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = m1992D1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i27 = m1991C12;
        while (i25 < size) {
            a aVar3 = this.f1959D1.get(i25);
            if (i7 == 0) {
                if (i25 < size - 1) {
                    constraintAnchor2 = this.f1959D1.get(i25 + 1).f1982b.f1749R;
                    m1991C1 = 0;
                } else {
                    constraintAnchor2 = this.f1753T;
                    m1991C1 = m1991C1();
                }
                ConstraintAnchor constraintAnchor9 = aVar3.f1982b.f1753T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i28 = i23;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i29 = i24;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i10 = i25;
                aVar3.m1976j(i7, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i26, i21, i22, m1991C1, i8);
                int max = Math.max(i29, aVar3.m1973f());
                i23 = i28 + aVar3.m1972e();
                if (i10 > 0) {
                    i23 += this.f1978x1;
                }
                constraintAnchor8 = constraintAnchor11;
                i24 = max;
                constraintAnchor7 = constraintAnchor9;
                i21 = 0;
                constraintAnchor = constraintAnchor14;
                int i30 = m1991C1;
                constraintAnchor6 = constraintAnchor2;
                i27 = i30;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i31 = i23;
                int i32 = i24;
                i10 = i25;
                if (i10 < size - 1) {
                    constraintAnchor = this.f1959D1.get(i10 + 1).f1982b.f1747Q;
                    m1993E1 = 0;
                } else {
                    constraintAnchor = this.f1751S;
                    m1993E1 = m1993E1();
                }
                ConstraintAnchor constraintAnchor16 = aVar3.f1982b.f1751S;
                aVar3.m1976j(i7, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i26, i21, m1993E1, i27, i8);
                i24 = i32 + aVar3.m1973f();
                int max2 = Math.max(i31, aVar3.m1972e());
                if (i10 > 0) {
                    i24 += this.f1977w1;
                }
                i23 = max2;
                i22 = m1993E1;
                constraintAnchor8 = constraintAnchor16;
                i26 = 0;
            }
            i25 = i10 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = i24;
        iArr[1] = i23;
    }

    /* renamed from: t2 */
    private void m1946t2(ConstraintWidget[] constraintWidgetArr, int i6, int i7, int i8, int[] iArr) {
        a aVar;
        if (i6 == 0) {
            return;
        }
        if (this.f1959D1.size() == 0) {
            aVar = new a(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, i8);
            this.f1959D1.add(aVar);
        } else {
            a aVar2 = this.f1959D1.get(0);
            aVar2.m1970c();
            aVar = aVar2;
            aVar.m1976j(i7, this.f1747Q, this.f1749R, this.f1751S, this.f1753T, m1992D1(), m1994F1(), m1993E1(), m1991C1(), i8);
        }
        for (int i9 = 0; i9 < i6; i9++) {
            aVar.m1969b(constraintWidgetArr[i9]);
        }
        iArr[0] = aVar.m1973f();
        iArr[1] = aVar.m1972e();
    }

    /* renamed from: A2 */
    public void m1947A2(int i6) {
        this.f1977w1 = i6;
    }

    /* renamed from: B2 */
    public void m1948B2(int i6) {
        this.f1965k1 = i6;
    }

    /* renamed from: C2 */
    public void m1949C2(float f6) {
        this.f1975u1 = f6;
    }

    /* renamed from: D2 */
    public void m1950D2(int i6) {
        this.f1969o1 = i6;
    }

    /* renamed from: E2 */
    public void m1951E2(float f6) {
        this.f1976v1 = f6;
    }

    /* renamed from: F2 */
    public void m1952F2(int i6) {
        this.f1970p1 = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (r18.f1966l1 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0054, code lost:
    
        r18.f1966l1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0052, code lost:
    
        if (r18.f1966l1 == (-1)) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ea  */
    @Override // androidx.constraintlayout.core.widgets.C0401i
    /* renamed from: G1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1953G1(int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.C0397e.mo1953G1(int, int, int, int):void");
    }

    /* renamed from: G2 */
    public void m1954G2(int i6) {
        this.f1957B1 = i6;
    }

    /* renamed from: H2 */
    public void m1955H2(int i6) {
        this.f1958C1 = i6;
    }

    /* renamed from: I2 */
    public void m1956I2(int i6) {
        this.f1980z1 = i6;
    }

    /* renamed from: J2 */
    public void m1957J2(float f6) {
        this.f1972r1 = f6;
    }

    /* renamed from: K2 */
    public void m1958K2(int i6) {
        this.f1978x1 = i6;
    }

    /* renamed from: L2 */
    public void m1959L2(int i6) {
        this.f1966l1 = i6;
    }

    /* renamed from: M2 */
    public void m1960M2(int i6) {
        this.f1956A1 = i6;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo1745g(C0372d c0372d, boolean z5) {
        super.mo1745g(c0372d, z5);
        boolean z6 = m1705M() != null && ((C0396d) m1705M()).m1908T1();
        int i6 = this.f1956A1;
        if (i6 != 0) {
            if (i6 == 1) {
                int size = this.f1959D1.size();
                int i7 = 0;
                while (i7 < size) {
                    this.f1959D1.get(i7).m1971d(z6, i7, i7 == size + (-1));
                    i7++;
                }
            } else if (i6 == 2) {
                m1940n2(z6);
            } else if (i6 == 3) {
                int size2 = this.f1959D1.size();
                int i8 = 0;
                while (i8 < size2) {
                    this.f1959D1.get(i8).m1971d(z6, i8, i8 == size2 + (-1));
                    i8++;
                }
            }
        } else if (this.f1959D1.size() > 0) {
            this.f1959D1.get(0).m1971d(z6, 0, true);
        }
        m1998K1(false);
    }

    @Override // p099o.C3045b, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: n */
    public void mo1764n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1764n(constraintWidget, hashMap);
        C0397e c0397e = (C0397e) constraintWidget;
        this.f1965k1 = c0397e.f1965k1;
        this.f1966l1 = c0397e.f1966l1;
        this.f1967m1 = c0397e.f1967m1;
        this.f1968n1 = c0397e.f1968n1;
        this.f1969o1 = c0397e.f1969o1;
        this.f1970p1 = c0397e.f1970p1;
        this.f1971q1 = c0397e.f1971q1;
        this.f1972r1 = c0397e.f1972r1;
        this.f1973s1 = c0397e.f1973s1;
        this.f1974t1 = c0397e.f1974t1;
        this.f1975u1 = c0397e.f1975u1;
        this.f1976v1 = c0397e.f1976v1;
        this.f1977w1 = c0397e.f1977w1;
        this.f1978x1 = c0397e.f1978x1;
        this.f1979y1 = c0397e.f1979y1;
        this.f1980z1 = c0397e.f1980z1;
        this.f1956A1 = c0397e.f1956A1;
        this.f1957B1 = c0397e.f1957B1;
        this.f1958C1 = c0397e.f1958C1;
    }

    /* renamed from: u2 */
    public void m1961u2(float f6) {
        this.f1973s1 = f6;
    }

    /* renamed from: v2 */
    public void m1962v2(int i6) {
        this.f1967m1 = i6;
    }

    /* renamed from: w2 */
    public void m1963w2(float f6) {
        this.f1974t1 = f6;
    }

    /* renamed from: x2 */
    public void m1964x2(int i6) {
        this.f1968n1 = i6;
    }

    /* renamed from: y2 */
    public void m1965y2(int i6) {
        this.f1979y1 = i6;
    }

    /* renamed from: z2 */
    public void m1966z2(float f6) {
        this.f1971q1 = f6;
    }
}
