package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.List;
import p099o.InterfaceC3044a;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.j */
/* loaded from: classes.dex */
public class C0390j extends WidgetRun {

    /* renamed from: k */
    private static int[] f1876k = new int[2];

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.j$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1877a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1877a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1877a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1877a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0390j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f1840h.f1824e = DependencyNode.Type.LEFT;
        this.f1841i.f1824e = DependencyNode.Type.RIGHT;
        this.f1838f = 0;
    }

    /* renamed from: q */
    private void m1865q(int[] iArr, int i6, int i7, int i8, int i9, float f6, int i10) {
        int i11 = i7 - i6;
        int i12 = i9 - i8;
        if (i10 != -1) {
            if (i10 == 0) {
                iArr[0] = (int) ((i12 * f6) + 0.5f);
                iArr[1] = i12;
                return;
            } else {
                if (i10 != 1) {
                    return;
                }
                iArr[0] = i11;
                iArr[1] = (int) ((i11 * f6) + 0.5f);
                return;
            }
        }
        int i13 = (int) ((i12 * f6) + 0.5f);
        int i14 = (int) ((i11 / f6) + 0.5f);
        if (i13 <= i11) {
            iArr[0] = i13;
            iArr[1] = i12;
        } else if (i14 <= i12) {
            iArr[0] = i11;
            iArr[1] = i14;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0299, code lost:
    
        if (r14 != 1) goto L134;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, p106p.InterfaceC3253a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1807a(p106p.InterfaceC3253a r17) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0390j.mo1807a(p.a):void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: d */
    void mo1814d() {
        ConstraintWidget m1705M;
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        int m1729Z;
        DependencyNode dependencyNode3;
        ConstraintAnchor constraintAnchor;
        List<InterfaceC3253a> list;
        InterfaceC3253a interfaceC3253a;
        DependencyNode dependencyNode4;
        DependencyNode dependencyNode5;
        DependencyNode dependencyNode6;
        int m1729Z2;
        DependencyNode dependencyNode7;
        DependencyNode dependencyNode8;
        int i6;
        ConstraintWidget m1705M2;
        ConstraintWidget constraintWidget = this.f1834b;
        if (constraintWidget.f1761a) {
            this.f1837e.mo1810d(constraintWidget.m1727Y());
        }
        if (this.f1837e.f1829j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f1836d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (m1705M = this.f1834b.m1705M()) != null && (m1705M.m1686C() == ConstraintWidget.DimensionBehaviour.FIXED || m1705M.m1686C() == dimensionBehaviour2)) {
                m1812b(this.f1840h, m1705M.f1769e.f1840h, this.f1834b.f1747Q.m1660f());
                m1812b(this.f1841i, m1705M.f1769e.f1841i, -this.f1834b.f1751S.m1660f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour m1686C = this.f1834b.m1686C();
            this.f1836d = m1686C;
            if (m1686C != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (m1686C == dimensionBehaviour3 && (m1705M2 = this.f1834b.m1705M()) != null && (m1705M2.m1686C() == ConstraintWidget.DimensionBehaviour.FIXED || m1705M2.m1686C() == dimensionBehaviour3)) {
                    int m1727Y = (m1705M2.m1727Y() - this.f1834b.f1747Q.m1660f()) - this.f1834b.f1751S.m1660f();
                    m1812b(this.f1840h, m1705M2.f1769e.f1840h, this.f1834b.f1747Q.m1660f());
                    m1812b(this.f1841i, m1705M2.f1769e.f1841i, -this.f1834b.f1751S.m1660f());
                    this.f1837e.mo1810d(m1727Y);
                    return;
                }
                if (this.f1836d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f1837e.mo1810d(this.f1834b.m1727Y());
                }
            }
        }
        C0385e c0385e = this.f1837e;
        if (c0385e.f1829j) {
            ConstraintWidget constraintWidget2 = this.f1834b;
            if (constraintWidget2.f1761a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f1759Y;
                ConstraintAnchor constraintAnchor2 = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor3 = constraintAnchor2.f1708f;
                if (constraintAnchor3 != null && constraintAnchorArr[1].f1708f != null) {
                    if (constraintWidget2.m1756k0()) {
                        this.f1840h.f1825f = this.f1834b.f1759Y[0].m1660f();
                        dependencyNode3 = this.f1841i;
                        constraintAnchor = this.f1834b.f1759Y[1];
                        dependencyNode3.f1825f = -constraintAnchor.m1660f();
                        return;
                    }
                    DependencyNode m1818h = m1818h(this.f1834b.f1759Y[0]);
                    if (m1818h != null) {
                        m1812b(this.f1840h, m1818h, this.f1834b.f1759Y[0].m1660f());
                    }
                    DependencyNode m1818h2 = m1818h(this.f1834b.f1759Y[1]);
                    if (m1818h2 != null) {
                        m1812b(this.f1841i, m1818h2, -this.f1834b.f1759Y[1].m1660f());
                    }
                    this.f1840h.f1821b = true;
                    this.f1841i.f1821b = true;
                    return;
                }
                if (constraintAnchor3 != null) {
                    dependencyNode5 = m1818h(constraintAnchor2);
                    if (dependencyNode5 == null) {
                        return;
                    }
                    dependencyNode6 = this.f1840h;
                    m1729Z2 = this.f1834b.f1759Y[0].m1660f();
                } else {
                    ConstraintAnchor constraintAnchor4 = constraintAnchorArr[1];
                    if (constraintAnchor4.f1708f != null) {
                        DependencyNode m1818h3 = m1818h(constraintAnchor4);
                        if (m1818h3 != null) {
                            m1812b(this.f1841i, m1818h3, -this.f1834b.f1759Y[1].m1660f());
                            dependencyNode7 = this.f1840h;
                            dependencyNode8 = this.f1841i;
                            i6 = -this.f1837e.f1826g;
                            m1812b(dependencyNode7, dependencyNode8, i6);
                            return;
                        }
                        return;
                    }
                    if ((constraintWidget2 instanceof InterfaceC3044a) || constraintWidget2.m1705M() == null || this.f1834b.mo1773q(ConstraintAnchor.Type.CENTER).f1708f != null) {
                        return;
                    }
                    dependencyNode5 = this.f1834b.m1705M().f1769e.f1840h;
                    dependencyNode6 = this.f1840h;
                    m1729Z2 = this.f1834b.m1729Z();
                }
                m1812b(dependencyNode6, dependencyNode5, m1729Z2);
                dependencyNode7 = this.f1841i;
                dependencyNode8 = this.f1840h;
                i6 = this.f1837e.f1826g;
                m1812b(dependencyNode7, dependencyNode8, i6);
                return;
            }
        }
        if (this.f1836d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f1834b;
            int i7 = constraintWidget3.f1805w;
            if (i7 == 2) {
                ConstraintWidget m1705M3 = constraintWidget3.m1705M();
                if (m1705M3 != null) {
                    C0385e c0385e2 = m1705M3.f1771f.f1837e;
                    this.f1837e.f1831l.add(c0385e2);
                    c0385e2.f1830k.add(this.f1837e);
                    C0385e c0385e3 = this.f1837e;
                    c0385e3.f1821b = true;
                    c0385e3.f1830k.add(this.f1840h);
                    list = this.f1837e.f1830k;
                    interfaceC3253a = this.f1841i;
                    list.add(interfaceC3253a);
                }
            } else if (i7 == 3) {
                if (constraintWidget3.f1807x == 3) {
                    this.f1840h.f1820a = this;
                    this.f1841i.f1820a = this;
                    C0392l c0392l = constraintWidget3.f1771f;
                    c0392l.f1840h.f1820a = this;
                    c0392l.f1841i.f1820a = this;
                    c0385e.f1820a = this;
                    if (constraintWidget3.m1762m0()) {
                        this.f1837e.f1831l.add(this.f1834b.f1771f.f1837e);
                        this.f1834b.f1771f.f1837e.f1830k.add(this.f1837e);
                        C0392l c0392l2 = this.f1834b.f1771f;
                        c0392l2.f1837e.f1820a = this;
                        this.f1837e.f1831l.add(c0392l2.f1840h);
                        this.f1837e.f1831l.add(this.f1834b.f1771f.f1841i);
                        this.f1834b.f1771f.f1840h.f1830k.add(this.f1837e);
                        list = this.f1834b.f1771f.f1841i.f1830k;
                        interfaceC3253a = this.f1837e;
                        list.add(interfaceC3253a);
                    } else if (this.f1834b.m1756k0()) {
                        this.f1834b.f1771f.f1837e.f1831l.add(this.f1837e);
                        list = this.f1837e.f1830k;
                        interfaceC3253a = this.f1834b.f1771f.f1837e;
                        list.add(interfaceC3253a);
                    } else {
                        dependencyNode4 = this.f1834b.f1771f.f1837e;
                    }
                } else {
                    C0385e c0385e4 = constraintWidget3.f1771f.f1837e;
                    c0385e.f1831l.add(c0385e4);
                    c0385e4.f1830k.add(this.f1837e);
                    this.f1834b.f1771f.f1840h.f1830k.add(this.f1837e);
                    this.f1834b.f1771f.f1841i.f1830k.add(this.f1837e);
                    C0385e c0385e5 = this.f1837e;
                    c0385e5.f1821b = true;
                    c0385e5.f1830k.add(this.f1840h);
                    this.f1837e.f1830k.add(this.f1841i);
                    this.f1840h.f1831l.add(this.f1837e);
                    dependencyNode4 = this.f1841i;
                }
                list = dependencyNode4.f1831l;
                interfaceC3253a = this.f1837e;
                list.add(interfaceC3253a);
            }
            dependencyNode3.f1825f = -constraintAnchor.m1660f();
            return;
        }
        ConstraintWidget constraintWidget4 = this.f1834b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.f1759Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f1708f;
        if (constraintAnchor6 != null && constraintAnchorArr2[1].f1708f != null) {
            if (constraintWidget4.m1756k0()) {
                this.f1840h.f1825f = this.f1834b.f1759Y[0].m1660f();
                dependencyNode3 = this.f1841i;
                constraintAnchor = this.f1834b.f1759Y[1];
                dependencyNode3.f1825f = -constraintAnchor.m1660f();
                return;
            }
            DependencyNode m1818h4 = m1818h(this.f1834b.f1759Y[0]);
            DependencyNode m1818h5 = m1818h(this.f1834b.f1759Y[1]);
            if (m1818h4 != null) {
                m1818h4.m1808b(this);
            }
            if (m1818h5 != null) {
                m1818h5.m1808b(this);
            }
            this.f1842j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor6 != null) {
            dependencyNode = m1818h(constraintAnchor5);
            if (dependencyNode == null) {
                return;
            }
            dependencyNode2 = this.f1840h;
            m1729Z = this.f1834b.f1759Y[0].m1660f();
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[1];
            if (constraintAnchor7.f1708f != null) {
                DependencyNode m1818h6 = m1818h(constraintAnchor7);
                if (m1818h6 != null) {
                    m1812b(this.f1841i, m1818h6, -this.f1834b.f1759Y[1].m1660f());
                    m1813c(this.f1840h, this.f1841i, -1, this.f1837e);
                    return;
                }
                return;
            }
            if ((constraintWidget4 instanceof InterfaceC3044a) || constraintWidget4.m1705M() == null) {
                return;
            }
            dependencyNode = this.f1834b.m1705M().f1769e.f1840h;
            dependencyNode2 = this.f1840h;
            m1729Z = this.f1834b.m1729Z();
        }
        m1812b(dependencyNode2, dependencyNode, m1729Z);
        m1813c(this.f1841i, this.f1840h, 1, this.f1837e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo1815e() {
        DependencyNode dependencyNode = this.f1840h;
        if (dependencyNode.f1829j) {
            this.f1834b.m1775q1(dependencyNode.f1826g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: f */
    void mo1816f() {
        this.f1835c = null;
        this.f1840h.m1809c();
        this.f1841i.m1809c();
        this.f1837e.m1809c();
        this.f1839g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: m */
    boolean mo1822m() {
        return this.f1836d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1834b.f1805w == 0;
    }

    /* renamed from: r */
    void m1866r() {
        this.f1839g = false;
        this.f1840h.m1809c();
        this.f1840h.f1829j = false;
        this.f1841i.m1809c();
        this.f1841i.f1829j = false;
        this.f1837e.f1829j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f1834b.m1788v();
    }
}
