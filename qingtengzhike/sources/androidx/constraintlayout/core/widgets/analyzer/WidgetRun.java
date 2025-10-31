package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import p106p.InterfaceC3253a;

/* loaded from: classes.dex */
public abstract class WidgetRun implements InterfaceC3253a {

    /* renamed from: a */
    public int f1833a;

    /* renamed from: b */
    ConstraintWidget f1834b;

    /* renamed from: c */
    C0391k f1835c;

    /* renamed from: d */
    protected ConstraintWidget.DimensionBehaviour f1836d;

    /* renamed from: e */
    C0385e f1837e = new C0385e(this);

    /* renamed from: f */
    public int f1838f = 0;

    /* renamed from: g */
    boolean f1839g = false;

    /* renamed from: h */
    public DependencyNode f1840h = new DependencyNode(this);

    /* renamed from: i */
    public DependencyNode f1841i = new DependencyNode(this);

    /* renamed from: j */
    protected RunType f1842j = RunType.NONE;

    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.WidgetRun$a */
    static /* synthetic */ class C0380a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1844a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f1844a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1844a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1844a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1844a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1844a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f1834b = constraintWidget;
    }

    /* renamed from: l */
    private void m1811l(int i6, int i7) {
        C0385e c0385e;
        int m1817g;
        int i8 = this.f1833a;
        if (i8 != 0) {
            if (i8 == 1) {
                int m1817g2 = m1817g(this.f1837e.f1872m, i6);
                c0385e = this.f1837e;
                m1817g = Math.min(m1817g2, i7);
                c0385e.mo1810d(m1817g);
            }
            if (i8 != 2) {
                if (i8 != 3) {
                    return;
                }
                ConstraintWidget constraintWidget = this.f1834b;
                WidgetRun widgetRun = constraintWidget.f1769e;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f1836d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f1833a == 3) {
                    C0392l c0392l = constraintWidget.f1771f;
                    if (c0392l.f1836d == dimensionBehaviour2 && c0392l.f1833a == 3) {
                        return;
                    }
                }
                if (i6 == 0) {
                    widgetRun = constraintWidget.f1771f;
                }
                if (widgetRun.f1837e.f1829j) {
                    float m1792x = constraintWidget.m1792x();
                    this.f1837e.mo1810d(i6 == 1 ? (int) ((widgetRun.f1837e.f1826g / m1792x) + 0.5f) : (int) ((m1792x * widgetRun.f1837e.f1826g) + 0.5f));
                    return;
                }
                return;
            }
            ConstraintWidget m1705M = this.f1834b.m1705M();
            if (m1705M == null) {
                return;
            }
            if (!(i6 == 0 ? m1705M.f1769e : m1705M.f1771f).f1837e.f1829j) {
                return;
            }
            ConstraintWidget constraintWidget2 = this.f1834b;
            i7 = (int) ((r9.f1826g * (i6 == 0 ? constraintWidget2.f1717B : constraintWidget2.f1723E)) + 0.5f);
        }
        c0385e = this.f1837e;
        m1817g = m1817g(i7, i6);
        c0385e.mo1810d(m1817g);
    }

    @Override // p106p.InterfaceC3253a
    /* renamed from: a */
    public void mo1807a(InterfaceC3253a interfaceC3253a) {
    }

    /* renamed from: b */
    protected final void m1812b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i6) {
        dependencyNode.f1831l.add(dependencyNode2);
        dependencyNode.f1825f = i6;
        dependencyNode2.f1830k.add(dependencyNode);
    }

    /* renamed from: c */
    protected final void m1813c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i6, C0385e c0385e) {
        dependencyNode.f1831l.add(dependencyNode2);
        dependencyNode.f1831l.add(this.f1837e);
        dependencyNode.f1827h = i6;
        dependencyNode.f1828i = c0385e;
        dependencyNode2.f1830k.add(dependencyNode);
        c0385e.f1830k.add(dependencyNode);
    }

    /* renamed from: d */
    abstract void mo1814d();

    /* renamed from: e */
    abstract void mo1815e();

    /* renamed from: f */
    abstract void mo1816f();

    /* renamed from: g */
    protected final int m1817g(int i6, int i7) {
        int max;
        if (i7 == 0) {
            ConstraintWidget constraintWidget = this.f1834b;
            int i8 = constraintWidget.f1715A;
            max = Math.max(constraintWidget.f1811z, i6);
            if (i8 > 0) {
                max = Math.min(i8, i6);
            }
            if (max == i6) {
                return i6;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f1834b;
            int i9 = constraintWidget2.f1721D;
            max = Math.max(constraintWidget2.f1719C, i6);
            if (i9 > 0) {
                max = Math.min(i9, i6);
            }
            if (max == i6) {
                return i6;
            }
        }
        return max;
    }

    /* renamed from: h */
    protected final DependencyNode m1818h(ConstraintAnchor constraintAnchor) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1708f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1706d;
        int i6 = C0380a.f1844a[constraintAnchor2.f1707e.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                widgetRun2 = constraintWidget.f1769e;
            } else if (i6 == 3) {
                widgetRun = constraintWidget.f1771f;
            } else {
                if (i6 == 4) {
                    return constraintWidget.f1771f.f1886k;
                }
                if (i6 != 5) {
                    return null;
                }
                widgetRun2 = constraintWidget.f1771f;
            }
            return widgetRun2.f1841i;
        }
        widgetRun = constraintWidget.f1769e;
        return widgetRun.f1840h;
    }

    /* renamed from: i */
    protected final DependencyNode m1819i(ConstraintAnchor constraintAnchor, int i6) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f1708f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f1706d;
        WidgetRun widgetRun = i6 == 0 ? constraintWidget.f1769e : constraintWidget.f1771f;
        int i7 = C0380a.f1844a[constraintAnchor2.f1707e.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f1841i;
        }
        return widgetRun.f1840h;
    }

    /* renamed from: j */
    public long mo1820j() {
        if (this.f1837e.f1829j) {
            return r0.f1826g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean m1821k() {
        return this.f1839g;
    }

    /* renamed from: m */
    abstract boolean mo1822m();

    /* renamed from: n */
    protected void m1823n(InterfaceC3253a interfaceC3253a, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i6) {
        DependencyNode dependencyNode;
        DependencyNode m1818h = m1818h(constraintAnchor);
        DependencyNode m1818h2 = m1818h(constraintAnchor2);
        if (m1818h.f1829j && m1818h2.f1829j) {
            int m1660f = m1818h.f1826g + constraintAnchor.m1660f();
            int m1660f2 = m1818h2.f1826g - constraintAnchor2.m1660f();
            int i7 = m1660f2 - m1660f;
            if (!this.f1837e.f1829j && this.f1836d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m1811l(i6, i7);
            }
            C0385e c0385e = this.f1837e;
            if (c0385e.f1829j) {
                if (c0385e.f1826g == i7) {
                    this.f1840h.mo1810d(m1660f);
                    dependencyNode = this.f1841i;
                } else {
                    ConstraintWidget constraintWidget = this.f1834b;
                    float m1684A = i6 == 0 ? constraintWidget.m1684A() : constraintWidget.m1717T();
                    if (m1818h == m1818h2) {
                        m1660f = m1818h.f1826g;
                        m1660f2 = m1818h2.f1826g;
                        m1684A = 0.5f;
                    }
                    this.f1840h.mo1810d((int) (m1660f + 0.5f + (((m1660f2 - m1660f) - this.f1837e.f1826g) * m1684A)));
                    dependencyNode = this.f1841i;
                    m1660f2 = this.f1840h.f1826g + this.f1837e.f1826g;
                }
                dependencyNode.mo1810d(m1660f2);
            }
        }
    }

    /* renamed from: o */
    protected void m1824o(InterfaceC3253a interfaceC3253a) {
    }

    /* renamed from: p */
    protected void m1825p(InterfaceC3253a interfaceC3253a) {
    }
}
