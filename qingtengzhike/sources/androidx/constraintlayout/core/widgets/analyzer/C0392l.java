package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.l */
/* loaded from: classes.dex */
public class C0392l extends WidgetRun {

    /* renamed from: k */
    public DependencyNode f1886k;

    /* renamed from: l */
    C0385e f1887l;

    /* renamed from: androidx.constraintlayout.core.widgets.analyzer.l$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f1888a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f1888a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1888a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1888a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0392l(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f1886k = dependencyNode;
        this.f1887l = null;
        this.f1840h.f1824e = DependencyNode.Type.TOP;
        this.f1841i.f1824e = DependencyNode.Type.BOTTOM;
        dependencyNode.f1824e = DependencyNode.Type.BASELINE;
        this.f1838f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, p106p.InterfaceC3253a
    /* renamed from: a */
    public void mo1807a(InterfaceC3253a interfaceC3253a) {
        int i6;
        float m1792x;
        int i7 = a.f1888a[this.f1842j.ordinal()];
        if (i7 == 1) {
            m1825p(interfaceC3253a);
        } else if (i7 == 2) {
            m1824o(interfaceC3253a);
        } else if (i7 == 3) {
            ConstraintWidget constraintWidget = this.f1834b;
            m1823n(interfaceC3253a, constraintWidget.f1749R, constraintWidget.f1753T, 1);
            return;
        }
        C0385e c0385e = this.f1837e;
        if (c0385e.f1822c && !c0385e.f1829j && this.f1836d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f1834b;
            int i8 = constraintWidget2.f1807x;
            if (i8 == 2) {
                ConstraintWidget m1705M = constraintWidget2.m1705M();
                if (m1705M != null) {
                    if (m1705M.f1771f.f1837e.f1829j) {
                        i6 = (int) ((r7.f1826g * this.f1834b.f1723E) + 0.5f);
                        this.f1837e.mo1810d(i6);
                    }
                }
            } else if (i8 == 3 && constraintWidget2.f1769e.f1837e.f1829j) {
                int m1794y = constraintWidget2.m1794y();
                if (m1794y != -1) {
                    if (m1794y == 0) {
                        m1792x = r7.f1769e.f1837e.f1826g * this.f1834b.m1792x();
                        i6 = (int) (m1792x + 0.5f);
                        this.f1837e.mo1810d(i6);
                    } else if (m1794y != 1) {
                        i6 = 0;
                        this.f1837e.mo1810d(i6);
                    }
                }
                m1792x = r7.f1769e.f1837e.f1826g / this.f1834b.m1792x();
                i6 = (int) (m1792x + 0.5f);
                this.f1837e.mo1810d(i6);
            }
        }
        DependencyNode dependencyNode = this.f1840h;
        if (dependencyNode.f1822c) {
            DependencyNode dependencyNode2 = this.f1841i;
            if (dependencyNode2.f1822c) {
                if (dependencyNode.f1829j && dependencyNode2.f1829j && this.f1837e.f1829j) {
                    return;
                }
                if (!this.f1837e.f1829j && this.f1836d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget3 = this.f1834b;
                    if (constraintWidget3.f1805w == 0 && !constraintWidget3.m1762m0()) {
                        DependencyNode dependencyNode3 = this.f1840h.f1831l.get(0);
                        DependencyNode dependencyNode4 = this.f1841i.f1831l.get(0);
                        int i9 = dependencyNode3.f1826g;
                        DependencyNode dependencyNode5 = this.f1840h;
                        int i10 = i9 + dependencyNode5.f1825f;
                        int i11 = dependencyNode4.f1826g + this.f1841i.f1825f;
                        dependencyNode5.mo1810d(i10);
                        this.f1841i.mo1810d(i11);
                        this.f1837e.mo1810d(i11 - i10);
                        return;
                    }
                }
                if (!this.f1837e.f1829j && this.f1836d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f1833a == 1 && this.f1840h.f1831l.size() > 0 && this.f1841i.f1831l.size() > 0) {
                    DependencyNode dependencyNode6 = this.f1840h.f1831l.get(0);
                    int i12 = (this.f1841i.f1831l.get(0).f1826g + this.f1841i.f1825f) - (dependencyNode6.f1826g + this.f1840h.f1825f);
                    C0385e c0385e2 = this.f1837e;
                    int i13 = c0385e2.f1872m;
                    if (i12 < i13) {
                        c0385e2.mo1810d(i12);
                    } else {
                        c0385e2.mo1810d(i13);
                    }
                }
                if (this.f1837e.f1829j && this.f1840h.f1831l.size() > 0 && this.f1841i.f1831l.size() > 0) {
                    DependencyNode dependencyNode7 = this.f1840h.f1831l.get(0);
                    DependencyNode dependencyNode8 = this.f1841i.f1831l.get(0);
                    int i14 = dependencyNode7.f1826g + this.f1840h.f1825f;
                    int i15 = dependencyNode8.f1826g + this.f1841i.f1825f;
                    float m1717T = this.f1834b.m1717T();
                    if (dependencyNode7 == dependencyNode8) {
                        i14 = dependencyNode7.f1826g;
                        i15 = dependencyNode8.f1826g;
                        m1717T = 0.5f;
                    }
                    this.f1840h.mo1810d((int) (i14 + 0.5f + (((i15 - i14) - this.f1837e.f1826g) * m1717T)));
                    this.f1841i.mo1810d(this.f1840h.f1826g + this.f1837e.f1826g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02dd, code lost:
    
        if (r10.f1834b.m1733b0() != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02df, code lost:
    
        r0 = r10.f1886k;
        r1 = r10.f1840h;
        r2 = r10.f1887l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0332, code lost:
    
        if (r0.f1836d == r1) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03d9, code lost:
    
        r0.f1837e.f1830k.add(r10.f1837e);
        r10.f1837e.f1831l.add(r10.f1834b.f1769e.f1837e);
        r10.f1837e.f1820a = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0362, code lost:
    
        if (r10.f1834b.m1733b0() != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03d7, code lost:
    
        if (r0.f1836d == r1) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo1814d() {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0392l.mo1814d():void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo1815e() {
        DependencyNode dependencyNode = this.f1840h;
        if (dependencyNode.f1829j) {
            this.f1834b.m1778r1(dependencyNode.f1826g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: f */
    void mo1816f() {
        this.f1835c = null;
        this.f1840h.m1809c();
        this.f1841i.m1809c();
        this.f1886k.m1809c();
        this.f1837e.m1809c();
        this.f1839g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: m */
    boolean mo1822m() {
        return this.f1836d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f1834b.f1807x == 0;
    }

    /* renamed from: q */
    void m1871q() {
        this.f1839g = false;
        this.f1840h.m1809c();
        this.f1840h.f1829j = false;
        this.f1841i.m1809c();
        this.f1841i.f1829j = false;
        this.f1886k.m1809c();
        this.f1886k.f1829j = false;
        this.f1837e.f1829j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f1834b.m1788v();
    }
}
