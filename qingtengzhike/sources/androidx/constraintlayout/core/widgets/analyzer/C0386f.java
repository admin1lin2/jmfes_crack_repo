package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0379a;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0382b;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.f */
/* loaded from: classes.dex */
public class C0386f {

    /* renamed from: a */
    private static C0382b.a f1873a = new C0382b.a();

    /* renamed from: b */
    private static int f1874b = 0;

    /* renamed from: c */
    private static int f1875c = 0;

    /* renamed from: a */
    private static boolean m1850a(int i6, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour m1686C = constraintWidget.m1686C();
        ConstraintWidget.DimensionBehaviour m1721V = constraintWidget.m1721V();
        C0396d c0396d = constraintWidget.m1705M() != null ? (C0396d) constraintWidget.m1705M() : null;
        if (c0396d != null) {
            c0396d.m1686C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (c0396d != null) {
            c0396d.m1721V();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z5 = m1686C == dimensionBehaviour5 || constraintWidget.mo1771p0() || m1686C == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (m1686C == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f1805w == 0 && constraintWidget.f1772f0 == 0.0f && constraintWidget.m1735c0(0)) || (m1686C == dimensionBehaviour2 && constraintWidget.f1805w == 1 && constraintWidget.m1743f0(0, constraintWidget.m1727Y()));
        boolean z6 = m1721V == dimensionBehaviour5 || constraintWidget.mo1774q0() || m1721V == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (m1721V == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f1807x == 0 && constraintWidget.f1772f0 == 0.0f && constraintWidget.m1735c0(1)) || (m1721V == dimensionBehaviour && constraintWidget.f1807x == 1 && constraintWidget.m1743f0(1, constraintWidget.m1796z()));
        if (constraintWidget.f1772f0 <= 0.0f || !(z5 || z6)) {
            return z5 && z6;
        }
        return true;
    }

    /* renamed from: b */
    private static void m1851b(int i6, ConstraintWidget constraintWidget, C0382b.b bVar, boolean z5) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.m1750i0()) {
            return;
        }
        f1874b++;
        if (!(constraintWidget instanceof C0396d) && constraintWidget.m1768o0()) {
            int i7 = i6 + 1;
            if (m1850a(i7, constraintWidget)) {
                C0396d.m1891W1(i7, constraintWidget, bVar, new C0382b.a(), C0382b.a.f1848k);
            }
        }
        ConstraintAnchor mo1773q = constraintWidget.mo1773q(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor mo1773q2 = constraintWidget.mo1773q(ConstraintAnchor.Type.RIGHT);
        int m1659e = mo1773q.m1659e();
        int m1659e2 = mo1773q2.m1659e();
        if (mo1773q.m1658d() != null && mo1773q.m1668n()) {
            Iterator<ConstraintAnchor> it = mo1773q.m1658d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f1706d;
                int i8 = i6 + 1;
                boolean m1850a = m1850a(i8, constraintWidget2);
                if (constraintWidget2.m1768o0() && m1850a) {
                    C0396d.m1891W1(i8, constraintWidget2, bVar, new C0382b.a(), C0382b.a.f1848k);
                }
                boolean z6 = (next == constraintWidget2.f1747Q && (constraintAnchor4 = constraintWidget2.f1751S.f1708f) != null && constraintAnchor4.m1668n()) || (next == constraintWidget2.f1751S && (constraintAnchor3 = constraintWidget2.f1747Q.f1708f) != null && constraintAnchor3.m1668n());
                ConstraintWidget.DimensionBehaviour m1686C = constraintWidget2.m1686C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (m1686C != dimensionBehaviour || m1850a) {
                    if (!constraintWidget2.m1768o0()) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget2.f1747Q;
                        if (next == constraintAnchor5 && constraintWidget2.f1751S.f1708f == null) {
                            int m1660f = constraintAnchor5.m1660f() + m1659e;
                            constraintWidget2.m1700J0(m1660f, constraintWidget2.m1727Y() + m1660f);
                        } else {
                            ConstraintAnchor constraintAnchor6 = constraintWidget2.f1751S;
                            if (next == constraintAnchor6 && constraintAnchor5.f1708f == null) {
                                int m1660f2 = m1659e - constraintAnchor6.m1660f();
                                constraintWidget2.m1700J0(m1660f2 - constraintWidget2.m1727Y(), m1660f2);
                            } else if (z6 && !constraintWidget2.m1756k0()) {
                                m1853d(i8, bVar, constraintWidget2, z5);
                            }
                        }
                        m1851b(i8, constraintWidget2, bVar, z5);
                    }
                } else if (constraintWidget2.m1686C() == dimensionBehaviour && constraintWidget2.f1715A >= 0 && constraintWidget2.f1811z >= 0 && ((constraintWidget2.m1725X() == 8 || (constraintWidget2.f1805w == 0 && constraintWidget2.m1792x() == 0.0f)) && !constraintWidget2.m1756k0() && !constraintWidget2.m1765n0() && z6 && !constraintWidget2.m1756k0())) {
                    m1854e(i8, constraintWidget, bVar, constraintWidget2, z5);
                }
            }
        }
        if (constraintWidget instanceof C0398f) {
            return;
        }
        if (mo1773q2.m1658d() != null && mo1773q2.m1668n()) {
            Iterator<ConstraintAnchor> it2 = mo1773q2.m1658d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next2 = it2.next();
                ConstraintWidget constraintWidget3 = next2.f1706d;
                int i9 = i6 + 1;
                boolean m1850a2 = m1850a(i9, constraintWidget3);
                if (constraintWidget3.m1768o0() && m1850a2) {
                    C0396d.m1891W1(i9, constraintWidget3, bVar, new C0382b.a(), C0382b.a.f1848k);
                }
                boolean z7 = (next2 == constraintWidget3.f1747Q && (constraintAnchor2 = constraintWidget3.f1751S.f1708f) != null && constraintAnchor2.m1668n()) || (next2 == constraintWidget3.f1751S && (constraintAnchor = constraintWidget3.f1747Q.f1708f) != null && constraintAnchor.m1668n());
                ConstraintWidget.DimensionBehaviour m1686C2 = constraintWidget3.m1686C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (m1686C2 != dimensionBehaviour2 || m1850a2) {
                    if (!constraintWidget3.m1768o0()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget3.f1747Q;
                        if (next2 == constraintAnchor7 && constraintWidget3.f1751S.f1708f == null) {
                            int m1660f3 = constraintAnchor7.m1660f() + m1659e2;
                            constraintWidget3.m1700J0(m1660f3, constraintWidget3.m1727Y() + m1660f3);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget3.f1751S;
                            if (next2 == constraintAnchor8 && constraintAnchor7.f1708f == null) {
                                int m1660f4 = m1659e2 - constraintAnchor8.m1660f();
                                constraintWidget3.m1700J0(m1660f4 - constraintWidget3.m1727Y(), m1660f4);
                            } else if (z7 && !constraintWidget3.m1756k0()) {
                                m1853d(i9, bVar, constraintWidget3, z5);
                            }
                        }
                        m1851b(i9, constraintWidget3, bVar, z5);
                    }
                } else if (constraintWidget3.m1686C() == dimensionBehaviour2 && constraintWidget3.f1715A >= 0 && constraintWidget3.f1811z >= 0 && (constraintWidget3.m1725X() == 8 || (constraintWidget3.f1805w == 0 && constraintWidget3.m1792x() == 0.0f))) {
                    if (!constraintWidget3.m1756k0() && !constraintWidget3.m1765n0() && z7 && !constraintWidget3.m1756k0()) {
                        m1854e(i9, constraintWidget, bVar, constraintWidget3, z5);
                    }
                }
            }
        }
        constraintWidget.m1780s0();
    }

    /* renamed from: c */
    private static void m1852c(int i6, C0379a c0379a, C0382b.b bVar, int i7, boolean z5) {
        if (c0379a.m1804x1()) {
            int i8 = i6 + 1;
            if (i7 == 0) {
                m1851b(i8, c0379a, bVar, z5);
            } else {
                m1858i(i8, c0379a, bVar);
            }
        }
    }

    /* renamed from: d */
    private static void m1853d(int i6, C0382b.b bVar, ConstraintWidget constraintWidget, boolean z5) {
        float m1684A = constraintWidget.m1684A();
        int m1659e = constraintWidget.f1747Q.f1708f.m1659e();
        int m1659e2 = constraintWidget.f1751S.f1708f.m1659e();
        int m1660f = constraintWidget.f1747Q.m1660f() + m1659e;
        int m1660f2 = m1659e2 - constraintWidget.f1751S.m1660f();
        if (m1659e == m1659e2) {
            m1684A = 0.5f;
        } else {
            m1659e = m1660f;
            m1659e2 = m1660f2;
        }
        int m1727Y = constraintWidget.m1727Y();
        int i7 = (m1659e2 - m1659e) - m1727Y;
        if (m1659e > m1659e2) {
            i7 = (m1659e - m1659e2) - m1727Y;
        }
        int i8 = ((int) (i7 > 0 ? (m1684A * i7) + 0.5f : m1684A * i7)) + m1659e;
        int i9 = i8 + m1727Y;
        if (m1659e > m1659e2) {
            i9 = i8 - m1727Y;
        }
        constraintWidget.m1700J0(i8, i9);
        m1851b(i6 + 1, constraintWidget, bVar, z5);
    }

    /* renamed from: e */
    private static void m1854e(int i6, ConstraintWidget constraintWidget, C0382b.b bVar, ConstraintWidget constraintWidget2, boolean z5) {
        float m1684A = constraintWidget2.m1684A();
        int m1659e = constraintWidget2.f1747Q.f1708f.m1659e() + constraintWidget2.f1747Q.m1660f();
        int m1659e2 = constraintWidget2.f1751S.f1708f.m1659e() - constraintWidget2.f1751S.m1660f();
        if (m1659e2 >= m1659e) {
            int m1727Y = constraintWidget2.m1727Y();
            if (constraintWidget2.m1725X() != 8) {
                int i7 = constraintWidget2.f1805w;
                if (i7 == 2) {
                    if (!(constraintWidget instanceof C0396d)) {
                        constraintWidget = constraintWidget.m1705M();
                    }
                    m1727Y = (int) (constraintWidget2.m1684A() * 0.5f * constraintWidget.m1727Y());
                } else if (i7 == 0) {
                    m1727Y = m1659e2 - m1659e;
                }
                m1727Y = Math.max(constraintWidget2.f1811z, m1727Y);
                int i8 = constraintWidget2.f1715A;
                if (i8 > 0) {
                    m1727Y = Math.min(i8, m1727Y);
                }
            }
            int i9 = m1659e + ((int) ((m1684A * ((m1659e2 - m1659e) - m1727Y)) + 0.5f));
            constraintWidget2.m1700J0(i9, m1727Y + i9);
            m1851b(i6 + 1, constraintWidget2, bVar, z5);
        }
    }

    /* renamed from: f */
    private static void m1855f(int i6, C0382b.b bVar, ConstraintWidget constraintWidget) {
        float m1717T = constraintWidget.m1717T();
        int m1659e = constraintWidget.f1749R.f1708f.m1659e();
        int m1659e2 = constraintWidget.f1753T.f1708f.m1659e();
        int m1660f = constraintWidget.f1749R.m1660f() + m1659e;
        int m1660f2 = m1659e2 - constraintWidget.f1753T.m1660f();
        if (m1659e == m1659e2) {
            m1717T = 0.5f;
        } else {
            m1659e = m1660f;
            m1659e2 = m1660f2;
        }
        int m1796z = constraintWidget.m1796z();
        int i7 = (m1659e2 - m1659e) - m1796z;
        if (m1659e > m1659e2) {
            i7 = (m1659e - m1659e2) - m1796z;
        }
        int i8 = (int) (i7 > 0 ? (m1717T * i7) + 0.5f : m1717T * i7);
        int i9 = m1659e + i8;
        int i10 = i9 + m1796z;
        if (m1659e > m1659e2) {
            i9 = m1659e - i8;
            i10 = i9 - m1796z;
        }
        constraintWidget.m1706M0(i9, i10);
        m1858i(i6 + 1, constraintWidget, bVar);
    }

    /* renamed from: g */
    private static void m1856g(int i6, ConstraintWidget constraintWidget, C0382b.b bVar, ConstraintWidget constraintWidget2) {
        float m1717T = constraintWidget2.m1717T();
        int m1659e = constraintWidget2.f1749R.f1708f.m1659e() + constraintWidget2.f1749R.m1660f();
        int m1659e2 = constraintWidget2.f1753T.f1708f.m1659e() - constraintWidget2.f1753T.m1660f();
        if (m1659e2 >= m1659e) {
            int m1796z = constraintWidget2.m1796z();
            if (constraintWidget2.m1725X() != 8) {
                int i7 = constraintWidget2.f1807x;
                if (i7 == 2) {
                    if (!(constraintWidget instanceof C0396d)) {
                        constraintWidget = constraintWidget.m1705M();
                    }
                    m1796z = (int) (m1717T * 0.5f * constraintWidget.m1796z());
                } else if (i7 == 0) {
                    m1796z = m1659e2 - m1659e;
                }
                m1796z = Math.max(constraintWidget2.f1719C, m1796z);
                int i8 = constraintWidget2.f1721D;
                if (i8 > 0) {
                    m1796z = Math.min(i8, m1796z);
                }
            }
            int i9 = m1659e + ((int) ((m1717T * ((m1659e2 - m1659e) - m1796z)) + 0.5f));
            constraintWidget2.m1706M0(i9, m1796z + i9);
            m1858i(i6 + 1, constraintWidget2, bVar);
        }
    }

    /* renamed from: h */
    public static void m1857h(C0396d c0396d, C0382b.b bVar) {
        int m1986z1;
        int m1986z12;
        ConstraintWidget.DimensionBehaviour m1686C = c0396d.m1686C();
        ConstraintWidget.DimensionBehaviour m1721V = c0396d.m1721V();
        f1874b = 0;
        f1875c = 0;
        c0396d.m1795y0();
        ArrayList<ConstraintWidget> m15284v1 = c0396d.m15284v1();
        int size = m15284v1.size();
        for (int i6 = 0; i6 < size; i6++) {
            m15284v1.get(i6).m1795y0();
        }
        boolean m1908T1 = c0396d.m1908T1();
        if (m1686C == ConstraintWidget.DimensionBehaviour.FIXED) {
            c0396d.m1700J0(0, c0396d.m1727Y());
        } else {
            c0396d.m1702K0(0);
        }
        boolean z5 = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            ConstraintWidget constraintWidget = m15284v1.get(i7);
            if (constraintWidget instanceof C0398f) {
                C0398f c0398f = (C0398f) constraintWidget;
                if (c0398f.m1983w1() == 1) {
                    if (c0398f.m1984x1() != -1) {
                        m1986z12 = c0398f.m1984x1();
                    } else if (c0398f.m1985y1() == -1 || !c0396d.mo1771p0()) {
                        if (c0396d.mo1771p0()) {
                            m1986z12 = (int) ((c0398f.m1986z1() * c0396d.m1727Y()) + 0.5f);
                        }
                        z5 = true;
                    } else {
                        m1986z12 = c0396d.m1727Y() - c0398f.m1985y1();
                    }
                    c0398f.m1977A1(m1986z12);
                    z5 = true;
                }
            } else if ((constraintWidget instanceof C0379a) && ((C0379a) constraintWidget).m1799B1() == 0) {
                z6 = true;
            }
        }
        if (z5) {
            for (int i8 = 0; i8 < size; i8++) {
                ConstraintWidget constraintWidget2 = m15284v1.get(i8);
                if (constraintWidget2 instanceof C0398f) {
                    C0398f c0398f2 = (C0398f) constraintWidget2;
                    if (c0398f2.m1983w1() == 1) {
                        m1851b(0, c0398f2, bVar, m1908T1);
                    }
                }
            }
        }
        m1851b(0, c0396d, bVar, m1908T1);
        if (z6) {
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget3 = m15284v1.get(i9);
                if (constraintWidget3 instanceof C0379a) {
                    C0379a c0379a = (C0379a) constraintWidget3;
                    if (c0379a.m1799B1() == 0) {
                        m1852c(0, c0379a, bVar, 0, m1908T1);
                    }
                }
            }
        }
        if (m1721V == ConstraintWidget.DimensionBehaviour.FIXED) {
            c0396d.m1706M0(0, c0396d.m1796z());
        } else {
            c0396d.m1704L0(0);
        }
        boolean z7 = false;
        boolean z8 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget4 = m15284v1.get(i10);
            if (constraintWidget4 instanceof C0398f) {
                C0398f c0398f3 = (C0398f) constraintWidget4;
                if (c0398f3.m1983w1() == 0) {
                    if (c0398f3.m1984x1() != -1) {
                        m1986z1 = c0398f3.m1984x1();
                    } else if (c0398f3.m1985y1() == -1 || !c0396d.mo1774q0()) {
                        if (c0396d.mo1774q0()) {
                            m1986z1 = (int) ((c0398f3.m1986z1() * c0396d.m1796z()) + 0.5f);
                        }
                        z7 = true;
                    } else {
                        m1986z1 = c0396d.m1796z() - c0398f3.m1985y1();
                    }
                    c0398f3.m1977A1(m1986z1);
                    z7 = true;
                }
            } else if ((constraintWidget4 instanceof C0379a) && ((C0379a) constraintWidget4).m1799B1() == 1) {
                z8 = true;
            }
        }
        if (z7) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget5 = m15284v1.get(i11);
                if (constraintWidget5 instanceof C0398f) {
                    C0398f c0398f4 = (C0398f) constraintWidget5;
                    if (c0398f4.m1983w1() == 0) {
                        m1858i(1, c0398f4, bVar);
                    }
                }
            }
        }
        m1858i(0, c0396d, bVar);
        if (z8) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget6 = m15284v1.get(i12);
                if (constraintWidget6 instanceof C0379a) {
                    C0379a c0379a2 = (C0379a) constraintWidget6;
                    if (c0379a2.m1799B1() == 1) {
                        m1852c(0, c0379a2, bVar, 1, m1908T1);
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            ConstraintWidget constraintWidget7 = m15284v1.get(i13);
            if (constraintWidget7.m1768o0() && m1850a(0, constraintWidget7)) {
                C0396d.m1891W1(0, constraintWidget7, bVar, f1873a, C0382b.a.f1848k);
                if (!(constraintWidget7 instanceof C0398f)) {
                    m1851b(0, constraintWidget7, bVar, m1908T1);
                } else if (((C0398f) constraintWidget7).m1983w1() != 0) {
                    m1851b(0, constraintWidget7, bVar, m1908T1);
                }
                m1858i(0, constraintWidget7, bVar);
            }
        }
    }

    /* renamed from: i */
    private static void m1858i(int i6, ConstraintWidget constraintWidget, C0382b.b bVar) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        if (constraintWidget.m1777r0()) {
            return;
        }
        f1875c++;
        if (!(constraintWidget instanceof C0396d) && constraintWidget.m1768o0()) {
            int i7 = i6 + 1;
            if (m1850a(i7, constraintWidget)) {
                C0396d.m1891W1(i7, constraintWidget, bVar, new C0382b.a(), C0382b.a.f1848k);
            }
        }
        ConstraintAnchor mo1773q = constraintWidget.mo1773q(ConstraintAnchor.Type.TOP);
        ConstraintAnchor mo1773q2 = constraintWidget.mo1773q(ConstraintAnchor.Type.BOTTOM);
        int m1659e = mo1773q.m1659e();
        int m1659e2 = mo1773q2.m1659e();
        if (mo1773q.m1658d() != null && mo1773q.m1668n()) {
            Iterator<ConstraintAnchor> it = mo1773q.m1658d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget2 = next.f1706d;
                int i8 = i6 + 1;
                boolean m1850a = m1850a(i8, constraintWidget2);
                if (constraintWidget2.m1768o0() && m1850a) {
                    C0396d.m1891W1(i8, constraintWidget2, bVar, new C0382b.a(), C0382b.a.f1848k);
                }
                boolean z5 = (next == constraintWidget2.f1749R && (constraintAnchor4 = constraintWidget2.f1753T.f1708f) != null && constraintAnchor4.m1668n()) || (next == constraintWidget2.f1753T && (constraintAnchor3 = constraintWidget2.f1749R.f1708f) != null && constraintAnchor3.m1668n());
                ConstraintWidget.DimensionBehaviour m1721V = constraintWidget2.m1721V();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (m1721V != dimensionBehaviour || m1850a) {
                    if (!constraintWidget2.m1768o0()) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget2.f1749R;
                        if (next == constraintAnchor5 && constraintWidget2.f1753T.f1708f == null) {
                            int m1660f = constraintAnchor5.m1660f() + m1659e;
                            constraintWidget2.m1706M0(m1660f, constraintWidget2.m1796z() + m1660f);
                        } else {
                            ConstraintAnchor constraintAnchor6 = constraintWidget2.f1753T;
                            if (next == constraintAnchor6 && constraintAnchor5.f1708f == null) {
                                int m1660f2 = m1659e - constraintAnchor6.m1660f();
                                constraintWidget2.m1706M0(m1660f2 - constraintWidget2.m1796z(), m1660f2);
                            } else if (z5 && !constraintWidget2.m1762m0()) {
                                m1855f(i8, bVar, constraintWidget2);
                            }
                        }
                        m1858i(i8, constraintWidget2, bVar);
                    }
                } else if (constraintWidget2.m1721V() == dimensionBehaviour && constraintWidget2.f1721D >= 0 && constraintWidget2.f1719C >= 0 && (constraintWidget2.m1725X() == 8 || (constraintWidget2.f1807x == 0 && constraintWidget2.m1792x() == 0.0f))) {
                    if (!constraintWidget2.m1762m0() && !constraintWidget2.m1765n0() && z5 && !constraintWidget2.m1762m0()) {
                        m1856g(i8, constraintWidget, bVar, constraintWidget2);
                    }
                }
            }
        }
        if (constraintWidget instanceof C0398f) {
            return;
        }
        if (mo1773q2.m1658d() != null && mo1773q2.m1668n()) {
            Iterator<ConstraintAnchor> it2 = mo1773q2.m1658d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor next2 = it2.next();
                ConstraintWidget constraintWidget3 = next2.f1706d;
                int i9 = i6 + 1;
                boolean m1850a2 = m1850a(i9, constraintWidget3);
                if (constraintWidget3.m1768o0() && m1850a2) {
                    C0396d.m1891W1(i9, constraintWidget3, bVar, new C0382b.a(), C0382b.a.f1848k);
                }
                boolean z6 = (next2 == constraintWidget3.f1749R && (constraintAnchor2 = constraintWidget3.f1753T.f1708f) != null && constraintAnchor2.m1668n()) || (next2 == constraintWidget3.f1753T && (constraintAnchor = constraintWidget3.f1749R.f1708f) != null && constraintAnchor.m1668n());
                ConstraintWidget.DimensionBehaviour m1721V2 = constraintWidget3.m1721V();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (m1721V2 != dimensionBehaviour2 || m1850a2) {
                    if (!constraintWidget3.m1768o0()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget3.f1749R;
                        if (next2 == constraintAnchor7 && constraintWidget3.f1753T.f1708f == null) {
                            int m1660f3 = constraintAnchor7.m1660f() + m1659e2;
                            constraintWidget3.m1706M0(m1660f3, constraintWidget3.m1796z() + m1660f3);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget3.f1753T;
                            if (next2 == constraintAnchor8 && constraintAnchor7.f1708f == null) {
                                int m1660f4 = m1659e2 - constraintAnchor8.m1660f();
                                constraintWidget3.m1706M0(m1660f4 - constraintWidget3.m1796z(), m1660f4);
                            } else if (z6 && !constraintWidget3.m1762m0()) {
                                m1855f(i9, bVar, constraintWidget3);
                            }
                        }
                        m1858i(i9, constraintWidget3, bVar);
                    }
                } else if (constraintWidget3.m1721V() == dimensionBehaviour2 && constraintWidget3.f1721D >= 0 && constraintWidget3.f1719C >= 0 && (constraintWidget3.m1725X() == 8 || (constraintWidget3.f1807x == 0 && constraintWidget3.m1792x() == 0.0f))) {
                    if (!constraintWidget3.m1762m0() && !constraintWidget3.m1765n0() && z6 && !constraintWidget3.m1762m0()) {
                        m1856g(i9, constraintWidget, bVar, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor mo1773q3 = constraintWidget.mo1773q(ConstraintAnchor.Type.BASELINE);
        if (mo1773q3.m1658d() != null && mo1773q3.m1668n()) {
            int m1659e3 = mo1773q3.m1659e();
            Iterator<ConstraintAnchor> it3 = mo1773q3.m1658d().iterator();
            while (it3.hasNext()) {
                ConstraintAnchor next3 = it3.next();
                ConstraintWidget constraintWidget4 = next3.f1706d;
                int i10 = i6 + 1;
                boolean m1850a3 = m1850a(i10, constraintWidget4);
                if (constraintWidget4.m1768o0() && m1850a3) {
                    C0396d.m1891W1(i10, constraintWidget4, bVar, new C0382b.a(), C0382b.a.f1848k);
                }
                if (constraintWidget4.m1721V() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || m1850a3) {
                    if (!constraintWidget4.m1768o0() && next3 == constraintWidget4.f1755U) {
                        constraintWidget4.m1698I0(next3.m1660f() + m1659e3);
                        m1858i(i10, constraintWidget4, bVar);
                    }
                }
            }
        }
        constraintWidget.m1783t0();
    }
}
