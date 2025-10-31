package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.h */
/* loaded from: classes.dex */
class C0388h extends WidgetRun {
    public C0388h(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f1769e.mo1816f();
        constraintWidget.f1771f.mo1816f();
        this.f1838f = ((C0398f) constraintWidget).m1983w1();
    }

    /* renamed from: q */
    private void m1863q(DependencyNode dependencyNode) {
        this.f1840h.f1830k.add(dependencyNode);
        dependencyNode.f1831l.add(this.f1840h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, p106p.InterfaceC3253a
    /* renamed from: a */
    public void mo1807a(InterfaceC3253a interfaceC3253a) {
        DependencyNode dependencyNode = this.f1840h;
        if (dependencyNode.f1822c && !dependencyNode.f1829j) {
            this.f1840h.mo1810d((int) ((dependencyNode.f1831l.get(0).f1826g * ((C0398f) this.f1834b).m1986z1()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: d */
    void mo1814d() {
        DependencyNode dependencyNode;
        WidgetRun widgetRun;
        DependencyNode dependencyNode2;
        C0398f c0398f = (C0398f) this.f1834b;
        int m1984x1 = c0398f.m1984x1();
        int m1985y1 = c0398f.m1985y1();
        c0398f.m1986z1();
        if (c0398f.m1983w1() == 1) {
            DependencyNode dependencyNode3 = this.f1840h;
            if (m1984x1 != -1) {
                dependencyNode3.f1831l.add(this.f1834b.f1766c0.f1769e.f1840h);
                this.f1834b.f1766c0.f1769e.f1840h.f1830k.add(this.f1840h);
                dependencyNode2 = this.f1840h;
            } else if (m1985y1 != -1) {
                dependencyNode3.f1831l.add(this.f1834b.f1766c0.f1769e.f1841i);
                this.f1834b.f1766c0.f1769e.f1841i.f1830k.add(this.f1840h);
                dependencyNode2 = this.f1840h;
                m1984x1 = -m1985y1;
            } else {
                dependencyNode3.f1821b = true;
                dependencyNode3.f1831l.add(this.f1834b.f1766c0.f1769e.f1841i);
                this.f1834b.f1766c0.f1769e.f1841i.f1830k.add(this.f1840h);
                m1863q(this.f1834b.f1769e.f1840h);
                widgetRun = this.f1834b.f1769e;
            }
            dependencyNode2.f1825f = m1984x1;
            m1863q(this.f1834b.f1769e.f1840h);
            widgetRun = this.f1834b.f1769e;
        } else {
            DependencyNode dependencyNode4 = this.f1840h;
            if (m1984x1 != -1) {
                dependencyNode4.f1831l.add(this.f1834b.f1766c0.f1771f.f1840h);
                this.f1834b.f1766c0.f1771f.f1840h.f1830k.add(this.f1840h);
                dependencyNode = this.f1840h;
            } else if (m1985y1 != -1) {
                dependencyNode4.f1831l.add(this.f1834b.f1766c0.f1771f.f1841i);
                this.f1834b.f1766c0.f1771f.f1841i.f1830k.add(this.f1840h);
                dependencyNode = this.f1840h;
                m1984x1 = -m1985y1;
            } else {
                dependencyNode4.f1821b = true;
                dependencyNode4.f1831l.add(this.f1834b.f1766c0.f1771f.f1841i);
                this.f1834b.f1766c0.f1771f.f1841i.f1830k.add(this.f1840h);
                m1863q(this.f1834b.f1771f.f1840h);
                widgetRun = this.f1834b.f1771f;
            }
            dependencyNode.f1825f = m1984x1;
            m1863q(this.f1834b.f1771f.f1840h);
            widgetRun = this.f1834b.f1771f;
        }
        m1863q(widgetRun.f1841i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo1815e() {
        if (((C0398f) this.f1834b).m1983w1() == 1) {
            this.f1834b.m1775q1(this.f1840h.f1826g);
        } else {
            this.f1834b.m1778r1(this.f1840h.f1826g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: f */
    void mo1816f() {
        this.f1840h.m1809c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: m */
    boolean mo1822m() {
        return false;
    }
}
