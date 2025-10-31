package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0379a;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import java.util.Iterator;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.i */
/* loaded from: classes.dex */
class C0389i extends WidgetRun {
    public C0389i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* renamed from: q */
    private void m1864q(DependencyNode dependencyNode) {
        this.f1840h.f1830k.add(dependencyNode);
        dependencyNode.f1831l.add(this.f1840h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, p106p.InterfaceC3253a
    /* renamed from: a */
    public void mo1807a(InterfaceC3253a interfaceC3253a) {
        C0379a c0379a = (C0379a) this.f1834b;
        int m1806z1 = c0379a.m1806z1();
        Iterator<DependencyNode> it = this.f1840h.f1831l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = it.next().f1826g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (m1806z1 == 0 || m1806z1 == 2) {
            this.f1840h.mo1810d(i7 + c0379a.m1798A1());
        } else {
            this.f1840h.mo1810d(i6 + c0379a.m1798A1());
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: d */
    void mo1814d() {
        WidgetRun widgetRun;
        ConstraintWidget constraintWidget = this.f1834b;
        if (constraintWidget instanceof C0379a) {
            this.f1840h.f1821b = true;
            C0379a c0379a = (C0379a) constraintWidget;
            int m1806z1 = c0379a.m1806z1();
            boolean m1805y1 = c0379a.m1805y1();
            int i6 = 0;
            if (m1806z1 == 0) {
                this.f1840h.f1824e = DependencyNode.Type.LEFT;
                while (i6 < c0379a.f13170W0) {
                    ConstraintWidget constraintWidget2 = c0379a.f13169V0[i6];
                    if (m1805y1 || constraintWidget2.m1725X() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f1769e.f1840h;
                        dependencyNode.f1830k.add(this.f1840h);
                        this.f1840h.f1831l.add(dependencyNode);
                    }
                    i6++;
                }
            } else {
                if (m1806z1 != 1) {
                    if (m1806z1 == 2) {
                        this.f1840h.f1824e = DependencyNode.Type.TOP;
                        while (i6 < c0379a.f13170W0) {
                            ConstraintWidget constraintWidget3 = c0379a.f13169V0[i6];
                            if (m1805y1 || constraintWidget3.m1725X() != 8) {
                                DependencyNode dependencyNode2 = constraintWidget3.f1771f.f1840h;
                                dependencyNode2.f1830k.add(this.f1840h);
                                this.f1840h.f1831l.add(dependencyNode2);
                            }
                            i6++;
                        }
                    } else {
                        if (m1806z1 != 3) {
                            return;
                        }
                        this.f1840h.f1824e = DependencyNode.Type.BOTTOM;
                        while (i6 < c0379a.f13170W0) {
                            ConstraintWidget constraintWidget4 = c0379a.f13169V0[i6];
                            if (m1805y1 || constraintWidget4.m1725X() != 8) {
                                DependencyNode dependencyNode3 = constraintWidget4.f1771f.f1841i;
                                dependencyNode3.f1830k.add(this.f1840h);
                                this.f1840h.f1831l.add(dependencyNode3);
                            }
                            i6++;
                        }
                    }
                    m1864q(this.f1834b.f1771f.f1840h);
                    widgetRun = this.f1834b.f1771f;
                    m1864q(widgetRun.f1841i);
                }
                this.f1840h.f1824e = DependencyNode.Type.RIGHT;
                while (i6 < c0379a.f13170W0) {
                    ConstraintWidget constraintWidget5 = c0379a.f13169V0[i6];
                    if (m1805y1 || constraintWidget5.m1725X() != 8) {
                        DependencyNode dependencyNode4 = constraintWidget5.f1769e.f1841i;
                        dependencyNode4.f1830k.add(this.f1840h);
                        this.f1840h.f1831l.add(dependencyNode4);
                    }
                    i6++;
                }
            }
            m1864q(this.f1834b.f1769e.f1840h);
            widgetRun = this.f1834b.f1769e;
            m1864q(widgetRun.f1841i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo1815e() {
        ConstraintWidget constraintWidget = this.f1834b;
        if (constraintWidget instanceof C0379a) {
            int m1806z1 = ((C0379a) constraintWidget).m1806z1();
            if (m1806z1 == 0 || m1806z1 == 1) {
                this.f1834b.m1775q1(this.f1840h.f1826g);
            } else {
                this.f1834b.m1778r1(this.f1840h.f1826g);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: f */
    void mo1816f() {
        this.f1835c = null;
        this.f1840h.m1809c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: m */
    boolean mo1822m() {
        return false;
    }
}
