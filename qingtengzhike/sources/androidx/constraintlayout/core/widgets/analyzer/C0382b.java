package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.C0399g;
import androidx.constraintlayout.core.widgets.C0401i;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import p099o.InterfaceC3044a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.b */
/* loaded from: classes.dex */
public class C0382b {

    /* renamed from: a */
    private final ArrayList<ConstraintWidget> f1845a = new ArrayList<>();

    /* renamed from: b */
    private a f1846b = new a();

    /* renamed from: c */
    private C0396d f1847c;

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.b$a */
    public static class a {

        /* renamed from: k */
        public static int f1848k = 0;

        /* renamed from: l */
        public static int f1849l = 1;

        /* renamed from: m */
        public static int f1850m = 2;

        /* renamed from: a */
        public ConstraintWidget.DimensionBehaviour f1851a;

        /* renamed from: b */
        public ConstraintWidget.DimensionBehaviour f1852b;

        /* renamed from: c */
        public int f1853c;

        /* renamed from: d */
        public int f1854d;

        /* renamed from: e */
        public int f1855e;

        /* renamed from: f */
        public int f1856f;

        /* renamed from: g */
        public int f1857g;

        /* renamed from: h */
        public boolean f1858h;

        /* renamed from: i */
        public boolean f1859i;

        /* renamed from: j */
        public int f1860j;
    }

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.b$b */
    public interface b {
        /* renamed from: a */
        void mo1831a();

        /* renamed from: b */
        void mo1832b(ConstraintWidget constraintWidget, a aVar);
    }

    public C0382b(C0396d c0396d) {
        this.f1847c = c0396d;
    }

    /* renamed from: a */
    private boolean m1826a(b bVar, ConstraintWidget constraintWidget, int i6) {
        this.f1846b.f1851a = constraintWidget.m1686C();
        this.f1846b.f1852b = constraintWidget.m1721V();
        this.f1846b.f1853c = constraintWidget.m1727Y();
        this.f1846b.f1854d = constraintWidget.m1796z();
        a aVar = this.f1846b;
        aVar.f1859i = false;
        aVar.f1860j = i6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1851a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z5 = dimensionBehaviour == dimensionBehaviour2;
        boolean z6 = aVar.f1852b == dimensionBehaviour2;
        boolean z7 = z5 && constraintWidget.f1772f0 > 0.0f;
        boolean z8 = z6 && constraintWidget.f1772f0 > 0.0f;
        if (z7 && constraintWidget.f1809y[0] == 4) {
            aVar.f1851a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z8 && constraintWidget.f1809y[1] == 4) {
            aVar.f1852b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.mo1832b(constraintWidget, aVar);
        constraintWidget.m1769o1(this.f1846b.f1855e);
        constraintWidget.m1712P0(this.f1846b.f1856f);
        constraintWidget.m1710O0(this.f1846b.f1858h);
        constraintWidget.m1690E0(this.f1846b.f1857g);
        a aVar2 = this.f1846b;
        aVar2.f1860j = a.f1848k;
        return aVar2.f1859i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        if (r8 != r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        if (r5.f1772f0 <= 0.0f) goto L56;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1827b(androidx.constraintlayout.core.widgets.C0396d r13) {
        /*
            r12 = this;
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r13.f13171V0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.m1911X1(r1)
            androidx.constraintlayout.core.widgets.analyzer.b$b r2 = r13.m1901M1()
            r3 = 0
            r4 = 0
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r5 = r13.f13171V0
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.C0398f
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof androidx.constraintlayout.core.widgets.C0379a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.m1765n0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.j r6 = r5.f1769e
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.l r7 = r5.f1771f
            if (r7 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.e r6 = r6.f1837e
            boolean r6 = r6.f1829j
            if (r6 == 0) goto L47
            androidx.constraintlayout.core.widgets.analyzer.e r6 = r7.f1837e
            boolean r6 = r6.f1829j
            if (r6 == 0) goto L47
            goto La0
        L47:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.m1790w(r3)
            r7 = 1
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.m1790w(r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f1805w
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f1807x
            if (r10 == r7) goto L60
            r10 = 1
            goto L61
        L60:
            r10 = 0
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.m1911X1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof androidx.constraintlayout.core.widgets.C0401i
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f1805w
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.m1756k0()
            if (r11 != 0) goto L7c
            r10 = 1
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f1807x
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.m1756k0()
            if (r11 != 0) goto L8b
            r10 = 1
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f1772f0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = androidx.constraintlayout.core.widgets.analyzer.C0382b.a.f1848k
            r12.m1826a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.mo1831a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0382b.m1827b(androidx.constraintlayout.core.widgets.d):void");
    }

    /* renamed from: c */
    private void m1828c(C0396d c0396d, String str, int i6, int i7, int i8) {
        int m1701K = c0396d.m1701K();
        int m1699J = c0396d.m1699J();
        c0396d.m1741e1(0);
        c0396d.m1738d1(0);
        c0396d.m1769o1(i7);
        c0396d.m1712P0(i8);
        c0396d.m1741e1(m1701K);
        c0396d.m1738d1(m1699J);
        this.f1847c.m1914b2(i6);
        this.f1847c.mo1918w1();
    }

    /* renamed from: d */
    public long m1829d(C0396d c0396d, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean z5;
        int i15;
        C0396d c0396d2;
        int i16;
        boolean z6;
        int i17;
        int i18;
        boolean z7;
        C0382b c0382b = this;
        b m1901M1 = c0396d.m1901M1();
        int size = c0396d.f13171V0.size();
        int m1727Y = c0396d.m1727Y();
        int m1796z = c0396d.m1796z();
        boolean m1988b = C0399g.m1988b(i6, 128);
        boolean z8 = m1988b || C0399g.m1988b(i6, 64);
        if (z8) {
            for (int i19 = 0; i19 < size; i19++) {
                ConstraintWidget constraintWidget = c0396d.f13171V0.get(i19);
                ConstraintWidget.DimensionBehaviour m1686C = constraintWidget.m1686C();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z9 = (m1686C == dimensionBehaviour) && (constraintWidget.m1721V() == dimensionBehaviour) && constraintWidget.m1792x() > 0.0f;
                if ((constraintWidget.m1756k0() && z9) || ((constraintWidget.m1762m0() && z9) || (constraintWidget instanceof C0401i) || constraintWidget.m1756k0() || constraintWidget.m1762m0())) {
                    z8 = false;
                    break;
                }
            }
        }
        if (z8) {
            boolean z10 = C0372d.f1651r;
        }
        boolean z11 = z8 & ((i9 == 1073741824 && i11 == 1073741824) || m1988b);
        if (z11) {
            int min = Math.min(c0396d.m1697I(), i10);
            int min2 = Math.min(c0396d.m1695H(), i12);
            if (i9 == 1073741824 && c0396d.m1727Y() != min) {
                c0396d.m1769o1(min);
                c0396d.m1905Q1();
            }
            if (i11 == 1073741824 && c0396d.m1796z() != min2) {
                c0396d.m1712P0(min2);
                c0396d.m1905Q1();
            }
            if (i9 == 1073741824 && i11 == 1073741824) {
                z5 = c0396d.m1898J1(m1988b);
                i15 = 2;
            } else {
                boolean m1899K1 = c0396d.m1899K1(m1988b);
                if (i9 == 1073741824) {
                    m1899K1 &= c0396d.m1900L1(m1988b, 0);
                    i15 = 1;
                } else {
                    i15 = 0;
                }
                if (i11 == 1073741824) {
                    z5 = c0396d.m1900L1(m1988b, 1) & m1899K1;
                    i15++;
                } else {
                    z5 = m1899K1;
                }
            }
            if (z5) {
                c0396d.mo1784t1(i9 == 1073741824, i11 == 1073741824);
            }
        } else {
            z5 = false;
            i15 = 0;
        }
        if (z5 && i15 == 2) {
            return 0L;
        }
        int m1902N1 = c0396d.m1902N1();
        if (size > 0) {
            m1827b(c0396d);
        }
        m1830e(c0396d);
        int size2 = c0382b.f1845a.size();
        if (size > 0) {
            m1828c(c0396d, "First pass", 0, m1727Y, m1796z);
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour m1686C2 = c0396d.m1686C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z12 = m1686C2 == dimensionBehaviour2;
            boolean z13 = c0396d.m1721V() == dimensionBehaviour2;
            int max = Math.max(c0396d.m1727Y(), c0382b.f1847c.m1701K());
            int max2 = Math.max(c0396d.m1796z(), c0382b.f1847c.m1699J());
            int i20 = 0;
            boolean z14 = false;
            while (i20 < size2) {
                ConstraintWidget constraintWidget2 = c0382b.f1845a.get(i20);
                if (constraintWidget2 instanceof C0401i) {
                    int m1727Y2 = constraintWidget2.m1727Y();
                    int m1796z2 = constraintWidget2.m1796z();
                    i18 = m1902N1;
                    boolean m1826a = c0382b.m1826a(m1901M1, constraintWidget2, a.f1849l) | z14;
                    int m1727Y3 = constraintWidget2.m1727Y();
                    int m1796z3 = constraintWidget2.m1796z();
                    if (m1727Y3 != m1727Y2) {
                        constraintWidget2.m1769o1(m1727Y3);
                        if (z12 && constraintWidget2.m1709O() > max) {
                            max = Math.max(max, constraintWidget2.m1709O() + constraintWidget2.mo1773q(ConstraintAnchor.Type.RIGHT).m1660f());
                        }
                        z7 = true;
                    } else {
                        z7 = m1826a;
                    }
                    if (m1796z3 != m1796z2) {
                        constraintWidget2.m1712P0(m1796z3);
                        if (z13 && constraintWidget2.m1782t() > max2) {
                            max2 = Math.max(max2, constraintWidget2.m1782t() + constraintWidget2.mo1773q(ConstraintAnchor.Type.BOTTOM).m1660f());
                        }
                        z7 = true;
                    }
                    z14 = z7 | ((C0401i) constraintWidget2).m1997J1();
                } else {
                    i18 = m1902N1;
                }
                i20++;
                m1902N1 = i18;
            }
            int i21 = m1902N1;
            int i22 = 0;
            int i23 = 2;
            while (i22 < i23) {
                int i24 = 0;
                while (i24 < size2) {
                    ConstraintWidget constraintWidget3 = c0382b.f1845a.get(i24);
                    if (((constraintWidget3 instanceof InterfaceC3044a) && !(constraintWidget3 instanceof C0401i)) || (constraintWidget3 instanceof C0398f) || constraintWidget3.m1725X() == 8 || ((z11 && constraintWidget3.f1769e.f1837e.f1829j && constraintWidget3.f1771f.f1837e.f1829j) || (constraintWidget3 instanceof C0401i))) {
                        z6 = z11;
                        i17 = size2;
                    } else {
                        int m1727Y4 = constraintWidget3.m1727Y();
                        int m1796z4 = constraintWidget3.m1796z();
                        z6 = z11;
                        int m1776r = constraintWidget3.m1776r();
                        int i25 = a.f1849l;
                        i17 = size2;
                        if (i22 == 1) {
                            i25 = a.f1850m;
                        }
                        boolean m1826a2 = c0382b.m1826a(m1901M1, constraintWidget3, i25) | z14;
                        int m1727Y5 = constraintWidget3.m1727Y();
                        int m1796z5 = constraintWidget3.m1796z();
                        if (m1727Y5 != m1727Y4) {
                            constraintWidget3.m1769o1(m1727Y5);
                            if (z12 && constraintWidget3.m1709O() > max) {
                                max = Math.max(max, constraintWidget3.m1709O() + constraintWidget3.mo1773q(ConstraintAnchor.Type.RIGHT).m1660f());
                            }
                            m1826a2 = true;
                        }
                        if (m1796z5 != m1796z4) {
                            constraintWidget3.m1712P0(m1796z5);
                            if (z13 && constraintWidget3.m1782t() > max2) {
                                max2 = Math.max(max2, constraintWidget3.m1782t() + constraintWidget3.mo1773q(ConstraintAnchor.Type.BOTTOM).m1660f());
                            }
                            m1826a2 = true;
                        }
                        z14 = (!constraintWidget3.m1733b0() || m1776r == constraintWidget3.m1776r()) ? m1826a2 : true;
                    }
                    i24++;
                    c0382b = this;
                    z11 = z6;
                    size2 = i17;
                }
                boolean z15 = z11;
                int i26 = size2;
                if (!z14) {
                    break;
                }
                i22++;
                m1828c(c0396d, "intermediate pass", i22, m1727Y, m1796z);
                c0382b = this;
                z11 = z15;
                size2 = i26;
                i23 = 2;
                z14 = false;
            }
            c0396d2 = c0396d;
            i16 = i21;
        } else {
            c0396d2 = c0396d;
            i16 = m1902N1;
        }
        c0396d2.m1913a2(i16);
        return 0L;
    }

    /* renamed from: e */
    public void m1830e(C0396d c0396d) {
        this.f1845a.clear();
        int size = c0396d.f13171V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget = c0396d.f13171V0.get(i6);
            ConstraintWidget.DimensionBehaviour m1686C = constraintWidget.m1686C();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (m1686C == dimensionBehaviour || constraintWidget.m1721V() == dimensionBehaviour) {
                this.f1845a.add(constraintWidget);
            }
        }
        c0396d.m1905Q1();
    }
}
