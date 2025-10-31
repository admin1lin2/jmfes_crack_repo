package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;
import p078l.C2909a;

/* renamed from: androidx.constraintlayout.core.d */
/* loaded from: classes.dex */
public class C0372d {

    /* renamed from: r */
    public static boolean f1651r = false;

    /* renamed from: s */
    public static boolean f1652s = true;

    /* renamed from: t */
    public static boolean f1653t = true;

    /* renamed from: u */
    public static boolean f1654u = true;

    /* renamed from: v */
    public static boolean f1655v = false;

    /* renamed from: w */
    private static int f1656w = 1000;

    /* renamed from: x */
    public static long f1657x;

    /* renamed from: y */
    public static long f1658y;

    /* renamed from: d */
    private a f1662d;

    /* renamed from: g */
    C0370b[] f1665g;

    /* renamed from: n */
    final C0371c f1672n;

    /* renamed from: q */
    private a f1675q;

    /* renamed from: a */
    public boolean f1659a = false;

    /* renamed from: b */
    int f1660b = 0;

    /* renamed from: c */
    private HashMap<String, SolverVariable> f1661c = null;

    /* renamed from: e */
    private int f1663e = 32;

    /* renamed from: f */
    private int f1664f = 32;

    /* renamed from: h */
    public boolean f1666h = false;

    /* renamed from: i */
    public boolean f1667i = false;

    /* renamed from: j */
    private boolean[] f1668j = new boolean[32];

    /* renamed from: k */
    int f1669k = 1;

    /* renamed from: l */
    int f1670l = 0;

    /* renamed from: m */
    private int f1671m = 32;

    /* renamed from: o */
    private SolverVariable[] f1673o = new SolverVariable[f1656w];

    /* renamed from: p */
    private int f1674p = 0;

    /* renamed from: androidx.constraintlayout.core.d$a */
    interface a {
        /* renamed from: a */
        SolverVariable mo1582a(C0372d c0372d, boolean[] zArr);

        /* renamed from: b */
        void mo1583b(SolverVariable solverVariable);

        /* renamed from: c */
        void mo1584c(a aVar);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* renamed from: androidx.constraintlayout.core.d$b */
    class b extends C0370b {
        public b(C0371c c0371c) {
            this.f1645e = new C0376h(this, c0371c);
        }
    }

    public C0372d() {
        this.f1665g = null;
        this.f1665g = new C0370b[32];
        m1607C();
        C0371c c0371c = new C0371c();
        this.f1672n = c0371c;
        this.f1662d = new C0375g(c0371c);
        this.f1675q = f1655v ? new b(c0371c) : new C0370b(c0371c);
    }

    /* renamed from: B */
    private final int m1606B(a aVar, boolean z5) {
        for (int i6 = 0; i6 < this.f1669k; i6++) {
            this.f1668j[i6] = false;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            if (i7 >= this.f1669k * 2) {
                return i7;
            }
            if (aVar.getKey() != null) {
                this.f1668j[aVar.getKey().f1613g] = true;
            }
            SolverVariable mo1582a = aVar.mo1582a(this, this.f1668j);
            if (mo1582a != null) {
                boolean[] zArr = this.f1668j;
                int i8 = mo1582a.f1613g;
                if (zArr[i8]) {
                    return i7;
                }
                zArr[i8] = true;
            }
            if (mo1582a != null) {
                float f6 = Float.MAX_VALUE;
                int i9 = -1;
                for (int i10 = 0; i10 < this.f1670l; i10++) {
                    C0370b c0370b = this.f1665g[i10];
                    if (c0370b.f1641a.f1620n != SolverVariable.Type.UNRESTRICTED && !c0370b.f1646f && c0370b.m1601t(mo1582a)) {
                        float mo1568d = c0370b.f1645e.mo1568d(mo1582a);
                        if (mo1568d < 0.0f) {
                            float f7 = (-c0370b.f1642b) / mo1568d;
                            if (f7 < f6) {
                                i9 = i10;
                                f6 = f7;
                            }
                        }
                    }
                }
                if (i9 > -1) {
                    C0370b c0370b2 = this.f1665g[i9];
                    c0370b2.f1641a.f1614h = -1;
                    c0370b2.m1603x(mo1582a);
                    SolverVariable solverVariable = c0370b2.f1641a;
                    solverVariable.f1614h = i9;
                    solverVariable.m1564h(this, c0370b2);
                }
            } else {
                z6 = true;
            }
        }
        return i7;
    }

    /* renamed from: C */
    private void m1607C() {
        int i6 = 0;
        if (f1655v) {
            while (i6 < this.f1670l) {
                C0370b c0370b = this.f1665g[i6];
                if (c0370b != null) {
                    this.f1672n.f1647a.mo1636a(c0370b);
                }
                this.f1665g[i6] = null;
                i6++;
            }
            return;
        }
        while (i6 < this.f1670l) {
            C0370b c0370b2 = this.f1665g[i6];
            if (c0370b2 != null) {
                this.f1672n.f1648b.mo1636a(c0370b2);
            }
            this.f1665g[i6] = null;
            i6++;
        }
    }

    /* renamed from: a */
    private SolverVariable m1608a(SolverVariable.Type type, String str) {
        SolverVariable mo1637b = this.f1672n.f1649c.mo1637b();
        if (mo1637b == null) {
            mo1637b = new SolverVariable(type, str);
        } else {
            mo1637b.m1561e();
        }
        mo1637b.m1563g(type, str);
        int i6 = this.f1674p;
        int i7 = f1656w;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f1656w = i8;
            this.f1673o = (SolverVariable[]) Arrays.copyOf(this.f1673o, i8);
        }
        SolverVariable[] solverVariableArr = this.f1673o;
        int i9 = this.f1674p;
        this.f1674p = i9 + 1;
        solverVariableArr[i9] = mo1637b;
        return mo1637b;
    }

    /* renamed from: l */
    private final void m1609l(C0370b c0370b) {
        int i6;
        if (f1653t && c0370b.f1646f) {
            c0370b.f1641a.m1562f(this, c0370b.f1642b);
        } else {
            C0370b[] c0370bArr = this.f1665g;
            int i7 = this.f1670l;
            c0370bArr[i7] = c0370b;
            SolverVariable solverVariable = c0370b.f1641a;
            solverVariable.f1614h = i7;
            this.f1670l = i7 + 1;
            solverVariable.m1564h(this, c0370b);
        }
        if (f1653t && this.f1659a) {
            int i8 = 0;
            while (i8 < this.f1670l) {
                if (this.f1665g[i8] == null) {
                    System.out.println("WTF");
                }
                C0370b c0370b2 = this.f1665g[i8];
                if (c0370b2 != null && c0370b2.f1646f) {
                    c0370b2.f1641a.m1562f(this, c0370b2.f1642b);
                    (f1655v ? this.f1672n.f1647a : this.f1672n.f1648b).mo1636a(c0370b2);
                    this.f1665g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f1670l;
                        if (i9 >= i6) {
                            break;
                        }
                        C0370b[] c0370bArr2 = this.f1665g;
                        int i11 = i9 - 1;
                        C0370b c0370b3 = c0370bArr2[i9];
                        c0370bArr2[i11] = c0370b3;
                        SolverVariable solverVariable2 = c0370b3.f1641a;
                        if (solverVariable2.f1614h == i9) {
                            solverVariable2.f1614h = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f1665g[i10] = null;
                    }
                    this.f1670l = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f1659a = false;
        }
    }

    /* renamed from: n */
    private void m1610n() {
        for (int i6 = 0; i6 < this.f1670l; i6++) {
            C0370b c0370b = this.f1665g[i6];
            c0370b.f1641a.f1616j = c0370b.f1642b;
        }
    }

    /* renamed from: s */
    public static C0370b m1611s(C0372d c0372d, SolverVariable solverVariable, SolverVariable solverVariable2, float f6) {
        return c0372d.m1631r().m1591j(solverVariable, solverVariable2, f6);
    }

    /* renamed from: u */
    private int m1612u(a aVar) {
        boolean z5;
        int i6 = 0;
        while (true) {
            if (i6 >= this.f1670l) {
                z5 = false;
                break;
            }
            C0370b c0370b = this.f1665g[i6];
            if (c0370b.f1641a.f1620n != SolverVariable.Type.UNRESTRICTED && c0370b.f1642b < 0.0f) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (!z5) {
            return 0;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            float f6 = Float.MAX_VALUE;
            int i8 = -1;
            int i9 = -1;
            int i10 = 0;
            for (int i11 = 0; i11 < this.f1670l; i11++) {
                C0370b c0370b2 = this.f1665g[i11];
                if (c0370b2.f1641a.f1620n != SolverVariable.Type.UNRESTRICTED && !c0370b2.f1646f && c0370b2.f1642b < 0.0f) {
                    int i12 = 9;
                    if (f1654u) {
                        int mo1567c = c0370b2.f1645e.mo1567c();
                        int i13 = 0;
                        while (i13 < mo1567c) {
                            SolverVariable mo1572h = c0370b2.f1645e.mo1572h(i13);
                            float mo1568d = c0370b2.f1645e.mo1568d(mo1572h);
                            if (mo1568d > 0.0f) {
                                int i14 = 0;
                                while (i14 < i12) {
                                    float f7 = mo1572h.f1618l[i14] / mo1568d;
                                    if ((f7 < f6 && i14 == i10) || i14 > i10) {
                                        i9 = mo1572h.f1613g;
                                        i10 = i14;
                                        i8 = i11;
                                        f6 = f7;
                                    }
                                    i14++;
                                    i12 = 9;
                                }
                            }
                            i13++;
                            i12 = 9;
                        }
                    } else {
                        for (int i15 = 1; i15 < this.f1669k; i15++) {
                            SolverVariable solverVariable = this.f1672n.f1650d[i15];
                            float mo1568d2 = c0370b2.f1645e.mo1568d(solverVariable);
                            if (mo1568d2 > 0.0f) {
                                for (int i16 = 0; i16 < 9; i16++) {
                                    float f8 = solverVariable.f1618l[i16] / mo1568d2;
                                    if ((f8 < f6 && i16 == i10) || i16 > i10) {
                                        i9 = i15;
                                        i8 = i11;
                                        i10 = i16;
                                        f6 = f8;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i8 != -1) {
                C0370b c0370b3 = this.f1665g[i8];
                c0370b3.f1641a.f1614h = -1;
                c0370b3.m1603x(this.f1672n.f1650d[i9]);
                SolverVariable solverVariable2 = c0370b3.f1641a;
                solverVariable2.f1614h = i8;
                solverVariable2.m1564h(this, c0370b3);
            } else {
                z6 = true;
            }
            if (i7 > this.f1669k / 2) {
                z6 = true;
            }
        }
        return i7;
    }

    /* renamed from: w */
    public static C2909a m1613w() {
        return null;
    }

    /* renamed from: y */
    private void m1614y() {
        int i6 = this.f1663e * 2;
        this.f1663e = i6;
        this.f1665g = (C0370b[]) Arrays.copyOf(this.f1665g, i6);
        C0371c c0371c = this.f1672n;
        c0371c.f1650d = (SolverVariable[]) Arrays.copyOf(c0371c.f1650d, this.f1663e);
        int i7 = this.f1663e;
        this.f1668j = new boolean[i7];
        this.f1664f = i7;
        this.f1671m = i7;
    }

    /* renamed from: A */
    void m1615A(a aVar) {
        m1612u(aVar);
        m1606B(aVar, false);
        m1610n();
    }

    /* renamed from: D */
    public void m1616D() {
        C0371c c0371c;
        int i6 = 0;
        while (true) {
            c0371c = this.f1672n;
            SolverVariable[] solverVariableArr = c0371c.f1650d;
            if (i6 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i6];
            if (solverVariable != null) {
                solverVariable.m1561e();
            }
            i6++;
        }
        c0371c.f1649c.mo1638c(this.f1673o, this.f1674p);
        this.f1674p = 0;
        Arrays.fill(this.f1672n.f1650d, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f1661c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f1660b = 0;
        this.f1662d.clear();
        this.f1669k = 1;
        for (int i7 = 0; i7 < this.f1670l; i7++) {
            C0370b c0370b = this.f1665g[i7];
            if (c0370b != null) {
                c0370b.f1643c = false;
            }
        }
        m1607C();
        this.f1670l = 0;
        this.f1675q = f1655v ? new b(this.f1672n) : new C0370b(this.f1672n);
    }

    /* renamed from: b */
    public void m1617b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f6, int i6) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable m1630q = m1630q(constraintWidget.mo1773q(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable m1630q2 = m1630q(constraintWidget.mo1773q(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable m1630q3 = m1630q(constraintWidget.mo1773q(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable m1630q4 = m1630q(constraintWidget.mo1773q(type4));
        SolverVariable m1630q5 = m1630q(constraintWidget2.mo1773q(type));
        SolverVariable m1630q6 = m1630q(constraintWidget2.mo1773q(type2));
        SolverVariable m1630q7 = m1630q(constraintWidget2.mo1773q(type3));
        SolverVariable m1630q8 = m1630q(constraintWidget2.mo1773q(type4));
        C0370b m1631r = m1631r();
        double d6 = f6;
        double d7 = i6;
        m1631r.m1598q(m1630q2, m1630q4, m1630q6, m1630q8, (float) (Math.sin(d6) * d7));
        m1619d(m1631r);
        C0370b m1631r2 = m1631r();
        m1631r2.m1598q(m1630q, m1630q3, m1630q5, m1630q7, (float) (Math.cos(d6) * d7));
        m1619d(m1631r2);
    }

    /* renamed from: c */
    public void m1618c(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, float f6, SolverVariable solverVariable3, SolverVariable solverVariable4, int i7, int i8) {
        C0370b m1631r = m1631r();
        m1631r.m1589h(solverVariable, solverVariable2, i6, f6, solverVariable3, solverVariable4, i7);
        if (i8 != 8) {
            m1631r.m1585d(this, i8);
        }
        m1619d(m1631r);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1619d(androidx.constraintlayout.core.C0370b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            int r0 = r5.f1670l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f1671m
            if (r0 >= r2) goto L12
            int r0 = r5.f1669k
            int r0 = r0 + r1
            int r2 = r5.f1664f
            if (r0 < r2) goto L15
        L12:
            r5.m1614y()
        L15:
            boolean r0 = r6.f1646f
            r2 = 0
            if (r0 != 0) goto L81
            r6.m1581D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L24
            return
        L24:
            r6.m1599r()
            boolean r0 = r6.m1587f(r5)
            if (r0 == 0) goto L78
            androidx.constraintlayout.core.SolverVariable r0 = r5.m1629p()
            r6.f1641a = r0
            int r3 = r5.f1670l
            r5.m1609l(r6)
            int r4 = r5.f1670l
            int r3 = r3 + r1
            if (r4 != r3) goto L78
            androidx.constraintlayout.core.d$a r2 = r5.f1675q
            r2.mo1584c(r6)
            androidx.constraintlayout.core.d$a r2 = r5.f1675q
            r5.m1606B(r2, r1)
            int r2 = r0.f1614h
            r3 = -1
            if (r2 != r3) goto L79
            androidx.constraintlayout.core.SolverVariable r2 = r6.f1641a
            if (r2 != r0) goto L59
            androidx.constraintlayout.core.SolverVariable r0 = r6.m1602v(r0)
            if (r0 == 0) goto L59
            r6.m1603x(r0)
        L59:
            boolean r0 = r6.f1646f
            if (r0 != 0) goto L62
            androidx.constraintlayout.core.SolverVariable r0 = r6.f1641a
            r0.m1564h(r5, r6)
        L62:
            boolean r0 = androidx.constraintlayout.core.C0372d.f1655v
            if (r0 == 0) goto L6b
            androidx.constraintlayout.core.c r0 = r5.f1672n
            androidx.constraintlayout.core.e<androidx.constraintlayout.core.b> r0 = r0.f1647a
            goto L6f
        L6b:
            androidx.constraintlayout.core.c r0 = r5.f1672n
            androidx.constraintlayout.core.e<androidx.constraintlayout.core.b> r0 = r0.f1648b
        L6f:
            r0.mo1636a(r6)
            int r0 = r5.f1670l
            int r0 = r0 - r1
            r5.f1670l = r0
            goto L79
        L78:
            r1 = 0
        L79:
            boolean r0 = r6.m1600s()
            if (r0 != 0) goto L80
            return
        L80:
            r2 = r1
        L81:
            if (r2 != 0) goto L86
            r5.m1609l(r6)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.C0372d.m1619d(androidx.constraintlayout.core.b):void");
    }

    /* renamed from: e */
    public C0370b m1620e(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, int i7) {
        if (f1652s && i7 == 8 && solverVariable2.f1617k && solverVariable.f1614h == -1) {
            solverVariable.m1562f(this, solverVariable2.f1616j + i6);
            return null;
        }
        C0370b m1631r = m1631r();
        m1631r.m1595n(solverVariable, solverVariable2, i6);
        if (i7 != 8) {
            m1631r.m1585d(this, i7);
        }
        m1619d(m1631r);
        return m1631r;
    }

    /* renamed from: f */
    public void m1621f(SolverVariable solverVariable, int i6) {
        C0370b m1631r;
        if (f1652s && solverVariable.f1614h == -1) {
            float f6 = i6;
            solverVariable.m1562f(this, f6);
            for (int i7 = 0; i7 < this.f1660b + 1; i7++) {
                SolverVariable solverVariable2 = this.f1672n.f1650d[i7];
                if (solverVariable2 != null && solverVariable2.f1624r && solverVariable2.f1625s == solverVariable.f1613g) {
                    solverVariable2.m1562f(this, solverVariable2.f1626t + f6);
                }
            }
            return;
        }
        int i8 = solverVariable.f1614h;
        if (i8 != -1) {
            C0370b c0370b = this.f1665g[i8];
            if (!c0370b.f1646f) {
                if (c0370b.f1645e.mo1567c() == 0) {
                    c0370b.f1646f = true;
                } else {
                    m1631r = m1631r();
                    m1631r.m1594m(solverVariable, i6);
                }
            }
            c0370b.f1642b = i6;
            return;
        }
        m1631r = m1631r();
        m1631r.m1590i(solverVariable, i6);
        m1619d(m1631r);
    }

    /* renamed from: g */
    public void m1622g(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, boolean z5) {
        C0370b m1631r = m1631r();
        SolverVariable m1632t = m1632t();
        m1632t.f1615i = 0;
        m1631r.m1596o(solverVariable, solverVariable2, m1632t, i6);
        m1619d(m1631r);
    }

    /* renamed from: h */
    public void m1623h(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, int i7) {
        C0370b m1631r = m1631r();
        SolverVariable m1632t = m1632t();
        m1632t.f1615i = 0;
        m1631r.m1596o(solverVariable, solverVariable2, m1632t, i6);
        if (i7 != 8) {
            m1627m(m1631r, (int) (m1631r.f1645e.mo1568d(m1632t) * (-1.0f)), i7);
        }
        m1619d(m1631r);
    }

    /* renamed from: i */
    public void m1624i(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, boolean z5) {
        C0370b m1631r = m1631r();
        SolverVariable m1632t = m1632t();
        m1632t.f1615i = 0;
        m1631r.m1597p(solverVariable, solverVariable2, m1632t, i6);
        m1619d(m1631r);
    }

    /* renamed from: j */
    public void m1625j(SolverVariable solverVariable, SolverVariable solverVariable2, int i6, int i7) {
        C0370b m1631r = m1631r();
        SolverVariable m1632t = m1632t();
        m1632t.f1615i = 0;
        m1631r.m1597p(solverVariable, solverVariable2, m1632t, i6);
        if (i7 != 8) {
            m1627m(m1631r, (int) (m1631r.f1645e.mo1568d(m1632t) * (-1.0f)), i7);
        }
        m1619d(m1631r);
    }

    /* renamed from: k */
    public void m1626k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f6, int i6) {
        C0370b m1631r = m1631r();
        m1631r.m1592k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f6);
        if (i6 != 8) {
            m1631r.m1585d(this, i6);
        }
        m1619d(m1631r);
    }

    /* renamed from: m */
    void m1627m(C0370b c0370b, int i6, int i7) {
        c0370b.m1586e(m1628o(i7, null), i6);
    }

    /* renamed from: o */
    public SolverVariable m1628o(int i6, String str) {
        if (this.f1669k + 1 >= this.f1664f) {
            m1614y();
        }
        SolverVariable m1608a = m1608a(SolverVariable.Type.ERROR, str);
        int i7 = this.f1660b + 1;
        this.f1660b = i7;
        this.f1669k++;
        m1608a.f1613g = i7;
        m1608a.f1615i = i6;
        this.f1672n.f1650d[i7] = m1608a;
        this.f1662d.mo1583b(m1608a);
        return m1608a;
    }

    /* renamed from: p */
    public SolverVariable m1629p() {
        if (this.f1669k + 1 >= this.f1664f) {
            m1614y();
        }
        SolverVariable m1608a = m1608a(SolverVariable.Type.SLACK, null);
        int i6 = this.f1660b + 1;
        this.f1660b = i6;
        this.f1669k++;
        m1608a.f1613g = i6;
        this.f1672n.f1650d[i6] = m1608a;
        return m1608a;
    }

    /* renamed from: q */
    public SolverVariable m1630q(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f1669k + 1 >= this.f1664f) {
            m1614y();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.m1663i();
            if (solverVariable == null) {
                constraintAnchor.m1673s(this.f1672n);
                solverVariable = constraintAnchor.m1663i();
            }
            int i6 = solverVariable.f1613g;
            if (i6 == -1 || i6 > this.f1660b || this.f1672n.f1650d[i6] == null) {
                if (i6 != -1) {
                    solverVariable.m1561e();
                }
                int i7 = this.f1660b + 1;
                this.f1660b = i7;
                this.f1669k++;
                solverVariable.f1613g = i7;
                solverVariable.f1620n = SolverVariable.Type.UNRESTRICTED;
                this.f1672n.f1650d[i7] = solverVariable;
            }
        }
        return solverVariable;
    }

    /* renamed from: r */
    public C0370b m1631r() {
        C0370b mo1637b;
        if (f1655v) {
            mo1637b = this.f1672n.f1647a.mo1637b();
            if (mo1637b == null) {
                mo1637b = new b(this.f1672n);
                f1658y++;
            }
            mo1637b.m1604y();
        } else {
            mo1637b = this.f1672n.f1648b.mo1637b();
            if (mo1637b == null) {
                mo1637b = new C0370b(this.f1672n);
                f1657x++;
            }
            mo1637b.m1604y();
        }
        SolverVariable.m1557c();
        return mo1637b;
    }

    /* renamed from: t */
    public SolverVariable m1632t() {
        if (this.f1669k + 1 >= this.f1664f) {
            m1614y();
        }
        SolverVariable m1608a = m1608a(SolverVariable.Type.SLACK, null);
        int i6 = this.f1660b + 1;
        this.f1660b = i6;
        this.f1669k++;
        m1608a.f1613g = i6;
        this.f1672n.f1650d[i6] = m1608a;
        return m1608a;
    }

    /* renamed from: v */
    public C0371c m1633v() {
        return this.f1672n;
    }

    /* renamed from: x */
    public int m1634x(Object obj) {
        SolverVariable m1663i = ((ConstraintAnchor) obj).m1663i();
        if (m1663i != null) {
            return (int) (m1663i.f1616j + 0.5f);
        }
        return 0;
    }

    /* renamed from: z */
    public void m1635z() {
        if (this.f1662d.isEmpty()) {
            m1610n();
            return;
        }
        if (this.f1666h || this.f1667i) {
            boolean z5 = false;
            int i6 = 0;
            while (true) {
                if (i6 >= this.f1670l) {
                    z5 = true;
                    break;
                } else if (!this.f1665g[i6].f1646f) {
                    break;
                } else {
                    i6++;
                }
            }
            if (z5) {
                m1610n();
                return;
            }
        }
        m1615A(this.f1662d);
    }
}
