package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p106p.InterfaceC3253a;

/* loaded from: classes.dex */
public class DependencyNode implements InterfaceC3253a {

    /* renamed from: d */
    WidgetRun f1823d;

    /* renamed from: f */
    int f1825f;

    /* renamed from: g */
    public int f1826g;

    /* renamed from: a */
    public InterfaceC3253a f1820a = null;

    /* renamed from: b */
    public boolean f1821b = false;

    /* renamed from: c */
    public boolean f1822c = false;

    /* renamed from: e */
    Type f1824e = Type.UNKNOWN;

    /* renamed from: h */
    int f1827h = 1;

    /* renamed from: i */
    C0385e f1828i = null;

    /* renamed from: j */
    public boolean f1829j = false;

    /* renamed from: k */
    List<InterfaceC3253a> f1830k = new ArrayList();

    /* renamed from: l */
    List<DependencyNode> f1831l = new ArrayList();

    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f1823d = widgetRun;
    }

    @Override // p106p.InterfaceC3253a
    /* renamed from: a */
    public void mo1807a(InterfaceC3253a interfaceC3253a) {
        Iterator<DependencyNode> it = this.f1831l.iterator();
        while (it.hasNext()) {
            if (!it.next().f1829j) {
                return;
            }
        }
        this.f1822c = true;
        InterfaceC3253a interfaceC3253a2 = this.f1820a;
        if (interfaceC3253a2 != null) {
            interfaceC3253a2.mo1807a(this);
        }
        if (this.f1821b) {
            this.f1823d.mo1807a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i6 = 0;
        for (DependencyNode dependencyNode2 : this.f1831l) {
            if (!(dependencyNode2 instanceof C0385e)) {
                i6++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i6 == 1 && dependencyNode.f1829j) {
            C0385e c0385e = this.f1828i;
            if (c0385e != null) {
                if (!c0385e.f1829j) {
                    return;
                } else {
                    this.f1825f = this.f1827h * c0385e.f1826g;
                }
            }
            mo1810d(dependencyNode.f1826g + this.f1825f);
        }
        InterfaceC3253a interfaceC3253a3 = this.f1820a;
        if (interfaceC3253a3 != null) {
            interfaceC3253a3.mo1807a(this);
        }
    }

    /* renamed from: b */
    public void m1808b(InterfaceC3253a interfaceC3253a) {
        this.f1830k.add(interfaceC3253a);
        if (this.f1829j) {
            interfaceC3253a.mo1807a(interfaceC3253a);
        }
    }

    /* renamed from: c */
    public void m1809c() {
        this.f1831l.clear();
        this.f1830k.clear();
        this.f1829j = false;
        this.f1826g = 0;
        this.f1822c = false;
        this.f1821b = false;
    }

    /* renamed from: d */
    public void mo1810d(int i6) {
        if (this.f1829j) {
            return;
        }
        this.f1829j = true;
        this.f1826g = i6;
        for (InterfaceC3253a interfaceC3253a : this.f1830k) {
            interfaceC3253a.mo1807a(interfaceC3253a);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1823d.f1834b.m1788v());
        sb.append(":");
        sb.append(this.f1824e);
        sb.append("(");
        sb.append(this.f1829j ? Integer.valueOf(this.f1826g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f1831l.size());
        sb.append(":d=");
        sb.append(this.f1830k.size());
        sb.append(">");
        return sb.toString();
    }
}
