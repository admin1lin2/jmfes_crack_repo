package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0382b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p099o.C3045b;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.d */
/* loaded from: classes.dex */
public class C0384d {

    /* renamed from: a */
    private C0396d f1863a;

    /* renamed from: d */
    private C0396d f1866d;

    /* renamed from: b */
    private boolean f1864b = true;

    /* renamed from: c */
    private boolean f1865c = true;

    /* renamed from: e */
    private ArrayList<WidgetRun> f1867e = new ArrayList<>();

    /* renamed from: f */
    private ArrayList<C0391k> f1868f = new ArrayList<>();

    /* renamed from: g */
    private C0382b.b f1869g = null;

    /* renamed from: h */
    private C0382b.a f1870h = new C0382b.a();

    /* renamed from: i */
    ArrayList<C0391k> f1871i = new ArrayList<>();

    public C0384d(C0396d c0396d) {
        this.f1863a = c0396d;
        this.f1866d = c0396d;
    }

    /* renamed from: a */
    private void m1836a(DependencyNode dependencyNode, int i6, int i7, DependencyNode dependencyNode2, ArrayList<C0391k> arrayList, C0391k c0391k) {
        WidgetRun widgetRun = dependencyNode.f1823d;
        if (widgetRun.f1835c == null) {
            C0396d c0396d = this.f1863a;
            if (widgetRun == c0396d.f1769e || widgetRun == c0396d.f1771f) {
                return;
            }
            if (c0391k == null) {
                c0391k = new C0391k(widgetRun, i7);
                arrayList.add(c0391k);
            }
            widgetRun.f1835c = c0391k;
            c0391k.m1869a(widgetRun);
            for (InterfaceC3253a interfaceC3253a : widgetRun.f1840h.f1830k) {
                if (interfaceC3253a instanceof DependencyNode) {
                    m1836a((DependencyNode) interfaceC3253a, i6, 0, dependencyNode2, arrayList, c0391k);
                }
            }
            for (InterfaceC3253a interfaceC3253a2 : widgetRun.f1841i.f1830k) {
                if (interfaceC3253a2 instanceof DependencyNode) {
                    m1836a((DependencyNode) interfaceC3253a2, i6, 1, dependencyNode2, arrayList, c0391k);
                }
            }
            if (i6 == 1 && (widgetRun instanceof C0392l)) {
                for (InterfaceC3253a interfaceC3253a3 : ((C0392l) widgetRun).f1886k.f1830k) {
                    if (interfaceC3253a3 instanceof DependencyNode) {
                        m1836a((DependencyNode) interfaceC3253a3, i6, 2, dependencyNode2, arrayList, c0391k);
                    }
                }
            }
            for (DependencyNode dependencyNode3 : widgetRun.f1840h.f1831l) {
                if (dependencyNode3 == dependencyNode2) {
                    c0391k.f1880b = true;
                }
                m1836a(dependencyNode3, i6, 0, dependencyNode2, arrayList, c0391k);
            }
            for (DependencyNode dependencyNode4 : widgetRun.f1841i.f1831l) {
                if (dependencyNode4 == dependencyNode2) {
                    c0391k.f1880b = true;
                }
                m1836a(dependencyNode4, i6, 1, dependencyNode2, arrayList, c0391k);
            }
            if (i6 == 1 && (widgetRun instanceof C0392l)) {
                Iterator<DependencyNode> it = ((C0392l) widgetRun).f1886k.f1831l.iterator();
                while (it.hasNext()) {
                    m1836a(it.next(), i6, 2, dependencyNode2, arrayList, c0391k);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        if (r2.f1807x == 0) goto L32;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m1837b(androidx.constraintlayout.core.widgets.C0396d r17) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0384d.m1837b(androidx.constraintlayout.core.widgets.d):boolean");
    }

    /* renamed from: e */
    private int m1838e(C0396d c0396d, int i6) {
        int size = this.f1871i.size();
        long j6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            j6 = Math.max(j6, this.f1871i.get(i7).m1870b(c0396d, i6));
        }
        return (int) j6;
    }

    /* renamed from: i */
    private void m1839i(WidgetRun widgetRun, int i6, ArrayList<C0391k> arrayList) {
        for (InterfaceC3253a interfaceC3253a : widgetRun.f1840h.f1830k) {
            if (interfaceC3253a instanceof DependencyNode) {
                m1836a((DependencyNode) interfaceC3253a, i6, 0, widgetRun.f1841i, arrayList, null);
            } else if (interfaceC3253a instanceof WidgetRun) {
                m1836a(((WidgetRun) interfaceC3253a).f1840h, i6, 0, widgetRun.f1841i, arrayList, null);
            }
        }
        for (InterfaceC3253a interfaceC3253a2 : widgetRun.f1841i.f1830k) {
            if (interfaceC3253a2 instanceof DependencyNode) {
                m1836a((DependencyNode) interfaceC3253a2, i6, 1, widgetRun.f1840h, arrayList, null);
            } else if (interfaceC3253a2 instanceof WidgetRun) {
                m1836a(((WidgetRun) interfaceC3253a2).f1841i, i6, 1, widgetRun.f1840h, arrayList, null);
            }
        }
        if (i6 == 1) {
            for (InterfaceC3253a interfaceC3253a3 : ((C0392l) widgetRun).f1886k.f1830k) {
                if (interfaceC3253a3 instanceof DependencyNode) {
                    m1836a((DependencyNode) interfaceC3253a3, i6, 2, null, arrayList, null);
                }
            }
        }
    }

    /* renamed from: l */
    private void m1840l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i6, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i7) {
        C0382b.a aVar = this.f1870h;
        aVar.f1851a = dimensionBehaviour;
        aVar.f1852b = dimensionBehaviour2;
        aVar.f1853c = i6;
        aVar.f1854d = i7;
        this.f1869g.mo1832b(constraintWidget, aVar);
        constraintWidget.m1769o1(this.f1870h.f1855e);
        constraintWidget.m1712P0(this.f1870h.f1856f);
        constraintWidget.m1710O0(this.f1870h.f1858h);
        constraintWidget.m1690E0(this.f1870h.f1857g);
    }

    /* renamed from: c */
    public void m1841c() {
        m1842d(this.f1867e);
        this.f1871i.clear();
        C0391k.f1878h = 0;
        m1839i(this.f1863a.f1769e, 0, this.f1871i);
        m1839i(this.f1863a.f1771f, 1, this.f1871i);
        this.f1864b = false;
    }

    /* renamed from: d */
    public void m1842d(ArrayList<WidgetRun> arrayList) {
        WidgetRun c0388h;
        arrayList.clear();
        this.f1866d.f1769e.mo1816f();
        this.f1866d.f1771f.mo1816f();
        arrayList.add(this.f1866d.f1769e);
        arrayList.add(this.f1866d.f1771f);
        Iterator<ConstraintWidget> it = this.f1866d.f13171V0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            if (next instanceof C0398f) {
                c0388h = new C0388h(next);
            } else {
                if (next.m1756k0()) {
                    if (next.f1765c == null) {
                        next.f1765c = new C0383c(next, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f1765c);
                } else {
                    arrayList.add(next.f1769e);
                }
                if (next.m1762m0()) {
                    if (next.f1767d == null) {
                        next.f1767d = new C0383c(next, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(next.f1767d);
                } else {
                    arrayList.add(next.f1771f);
                }
                if (next instanceof C3045b) {
                    c0388h = new C0389i(next);
                }
            }
            arrayList.add(c0388h);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().mo1816f();
        }
        Iterator<WidgetRun> it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f1834b != this.f1866d) {
                next2.mo1814d();
            }
        }
    }

    /* renamed from: f */
    public boolean m1843f(boolean z5) {
        boolean z6;
        boolean z7 = true;
        boolean z8 = z5 & true;
        if (this.f1864b || this.f1865c) {
            Iterator<ConstraintWidget> it = this.f1863a.f13171V0.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.m1770p();
                next.f1761a = false;
                next.f1769e.m1866r();
                next.f1771f.m1871q();
            }
            this.f1863a.m1770p();
            C0396d c0396d = this.f1863a;
            c0396d.f1761a = false;
            c0396d.f1769e.m1866r();
            this.f1863a.f1771f.m1871q();
            this.f1865c = false;
        }
        if (m1837b(this.f1866d)) {
            return false;
        }
        this.f1863a.m1775q1(0);
        this.f1863a.m1778r1(0);
        ConstraintWidget.DimensionBehaviour m1790w = this.f1863a.m1790w(0);
        ConstraintWidget.DimensionBehaviour m1790w2 = this.f1863a.m1790w(1);
        if (this.f1864b) {
            m1841c();
        }
        int m1729Z = this.f1863a.m1729Z();
        int m1731a0 = this.f1863a.m1731a0();
        this.f1863a.f1769e.f1840h.mo1810d(m1729Z);
        this.f1863a.f1771f.f1840h.mo1810d(m1731a0);
        m1848m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (m1790w == dimensionBehaviour || m1790w2 == dimensionBehaviour) {
            if (z8) {
                Iterator<WidgetRun> it2 = this.f1867e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!it2.next().mo1822m()) {
                        z8 = false;
                        break;
                    }
                }
            }
            if (z8 && m1790w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1863a.m1718T0(ConstraintWidget.DimensionBehaviour.FIXED);
                C0396d c0396d2 = this.f1863a;
                c0396d2.m1769o1(m1838e(c0396d2, 0));
                C0396d c0396d3 = this.f1863a;
                c0396d3.f1769e.f1837e.mo1810d(c0396d3.m1727Y());
            }
            if (z8 && m1790w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1863a.m1757k1(ConstraintWidget.DimensionBehaviour.FIXED);
                C0396d c0396d4 = this.f1863a;
                c0396d4.m1712P0(m1838e(c0396d4, 1));
                C0396d c0396d5 = this.f1863a;
                c0396d5.f1771f.f1837e.mo1810d(c0396d5.m1796z());
            }
        }
        C0396d c0396d6 = this.f1863a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = c0396d6.f1764b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int m1727Y = c0396d6.m1727Y() + m1729Z;
            this.f1863a.f1769e.f1841i.mo1810d(m1727Y);
            this.f1863a.f1769e.f1837e.mo1810d(m1727Y - m1729Z);
            m1848m();
            C0396d c0396d7 = this.f1863a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = c0396d7.f1764b0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int m1796z = c0396d7.m1796z() + m1731a0;
                this.f1863a.f1771f.f1841i.mo1810d(m1796z);
                this.f1863a.f1771f.f1837e.mo1810d(m1796z - m1731a0);
            }
            m1848m();
            z6 = true;
        } else {
            z6 = false;
        }
        Iterator<WidgetRun> it3 = this.f1867e.iterator();
        while (it3.hasNext()) {
            WidgetRun next2 = it3.next();
            if (next2.f1834b != this.f1863a || next2.f1839g) {
                next2.mo1815e();
            }
        }
        Iterator<WidgetRun> it4 = this.f1867e.iterator();
        while (it4.hasNext()) {
            WidgetRun next3 = it4.next();
            if (z6 || next3.f1834b != this.f1863a) {
                if (!next3.f1840h.f1829j || ((!next3.f1841i.f1829j && !(next3 instanceof C0388h)) || (!next3.f1837e.f1829j && !(next3 instanceof C0383c) && !(next3 instanceof C0388h)))) {
                    z7 = false;
                    break;
                }
            }
        }
        this.f1863a.m1718T0(m1790w);
        this.f1863a.m1757k1(m1790w2);
        return z7;
    }

    /* renamed from: g */
    public boolean m1844g(boolean z5) {
        if (this.f1864b) {
            Iterator<ConstraintWidget> it = this.f1863a.f13171V0.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.m1770p();
                next.f1761a = false;
                C0390j c0390j = next.f1769e;
                c0390j.f1837e.f1829j = false;
                c0390j.f1839g = false;
                c0390j.m1866r();
                C0392l c0392l = next.f1771f;
                c0392l.f1837e.f1829j = false;
                c0392l.f1839g = false;
                c0392l.m1871q();
            }
            this.f1863a.m1770p();
            C0396d c0396d = this.f1863a;
            c0396d.f1761a = false;
            C0390j c0390j2 = c0396d.f1769e;
            c0390j2.f1837e.f1829j = false;
            c0390j2.f1839g = false;
            c0390j2.m1866r();
            C0392l c0392l2 = this.f1863a.f1771f;
            c0392l2.f1837e.f1829j = false;
            c0392l2.f1839g = false;
            c0392l2.m1871q();
            m1841c();
        }
        if (m1837b(this.f1866d)) {
            return false;
        }
        this.f1863a.m1775q1(0);
        this.f1863a.m1778r1(0);
        this.f1863a.f1769e.f1840h.mo1810d(0);
        this.f1863a.f1771f.f1840h.mo1810d(0);
        return true;
    }

    /* renamed from: h */
    public boolean m1845h(boolean z5, int i6) {
        boolean z6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        C0385e c0385e;
        int m1796z;
        boolean z7 = true;
        boolean z8 = z5 & true;
        ConstraintWidget.DimensionBehaviour m1790w = this.f1863a.m1790w(0);
        ConstraintWidget.DimensionBehaviour m1790w2 = this.f1863a.m1790w(1);
        int m1729Z = this.f1863a.m1729Z();
        int m1731a0 = this.f1863a.m1731a0();
        if (z8 && (m1790w == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || m1790w2 == dimensionBehaviour)) {
            Iterator<WidgetRun> it = this.f1867e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun next = it.next();
                if (next.f1838f == i6 && !next.mo1822m()) {
                    z8 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z8 && m1790w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f1863a.m1718T0(ConstraintWidget.DimensionBehaviour.FIXED);
                    C0396d c0396d = this.f1863a;
                    c0396d.m1769o1(m1838e(c0396d, 0));
                    C0396d c0396d2 = this.f1863a;
                    c0385e = c0396d2.f1769e.f1837e;
                    m1796z = c0396d2.m1727Y();
                    c0385e.mo1810d(m1796z);
                }
            } else if (z8 && m1790w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f1863a.m1757k1(ConstraintWidget.DimensionBehaviour.FIXED);
                C0396d c0396d3 = this.f1863a;
                c0396d3.m1712P0(m1838e(c0396d3, 1));
                C0396d c0396d4 = this.f1863a;
                c0385e = c0396d4.f1771f.f1837e;
                m1796z = c0396d4.m1796z();
                c0385e.mo1810d(m1796z);
            }
        }
        C0396d c0396d5 = this.f1863a;
        if (i6 == 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = c0396d5.f1764b0[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int m1727Y = c0396d5.m1727Y() + m1729Z;
                this.f1863a.f1769e.f1841i.mo1810d(m1727Y);
                this.f1863a.f1769e.f1837e.mo1810d(m1727Y - m1729Z);
                z6 = true;
            }
            z6 = false;
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = c0396d5.f1764b0[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int m1796z2 = c0396d5.m1796z() + m1731a0;
                this.f1863a.f1771f.f1841i.mo1810d(m1796z2);
                this.f1863a.f1771f.f1837e.mo1810d(m1796z2 - m1731a0);
                z6 = true;
            }
            z6 = false;
        }
        m1848m();
        Iterator<WidgetRun> it2 = this.f1867e.iterator();
        while (it2.hasNext()) {
            WidgetRun next2 = it2.next();
            if (next2.f1838f == i6 && (next2.f1834b != this.f1863a || next2.f1839g)) {
                next2.mo1815e();
            }
        }
        Iterator<WidgetRun> it3 = this.f1867e.iterator();
        while (it3.hasNext()) {
            WidgetRun next3 = it3.next();
            if (next3.f1838f == i6 && (z6 || next3.f1834b != this.f1863a)) {
                if (!next3.f1840h.f1829j || !next3.f1841i.f1829j || (!(next3 instanceof C0383c) && !next3.f1837e.f1829j)) {
                    z7 = false;
                    break;
                }
            }
        }
        this.f1863a.m1718T0(m1790w);
        this.f1863a.m1757k1(m1790w2);
        return z7;
    }

    /* renamed from: j */
    public void m1846j() {
        this.f1864b = true;
    }

    /* renamed from: k */
    public void m1847k() {
        this.f1865c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1848m() {
        /*
            r12 = this;
            androidx.constraintlayout.core.widgets.d r0 = r12.f1863a
            java.util.ArrayList<androidx.constraintlayout.core.widgets.ConstraintWidget> r0 = r0.f13171V0
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc1
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r1
            boolean r2 = r1.f1761a
            if (r2 == 0) goto L19
            goto L8
        L19:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r2 = r1.f1764b0
            r3 = 0
            r8 = r2[r3]
            r9 = 1
            r10 = r2[r9]
            int r2 = r1.f1805w
            int r4 = r1.f1807x
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r8 == r6) goto L32
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r8 != r5) goto L30
            if (r2 != r9) goto L30
            goto L32
        L30:
            r2 = 0
            goto L33
        L32:
            r2 = 1
        L33:
            if (r10 == r6) goto L3b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r10 != r5) goto L3c
            if (r4 != r9) goto L3c
        L3b:
            r3 = 1
        L3c:
            androidx.constraintlayout.core.widgets.analyzer.j r4 = r1.f1769e
            androidx.constraintlayout.core.widgets.analyzer.e r4 = r4.f1837e
            boolean r5 = r4.f1829j
            androidx.constraintlayout.core.widgets.analyzer.l r7 = r1.f1771f
            androidx.constraintlayout.core.widgets.analyzer.e r7 = r7.f1837e
            boolean r11 = r7.f1829j
            if (r5 == 0) goto L5b
            if (r11 == 0) goto L5b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r5 = r4.f1826g
            int r7 = r7.f1826g
            r2 = r12
            r3 = r1
            r4 = r6
            r2.m1840l(r3, r4, r5, r6, r7)
        L58:
            r1.f1761a = r9
            goto Lae
        L5b:
            if (r5 == 0) goto L87
            if (r3 == 0) goto L87
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r8 = r4.f1826g
            int r7 = r7.f1826g
            r2 = r12
            r3 = r1
            r4 = r5
            r5 = r8
            r2.m1840l(r3, r4, r5, r6, r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r10 != r2) goto L7b
            androidx.constraintlayout.core.widgets.analyzer.l r2 = r1.f1771f
            androidx.constraintlayout.core.widgets.analyzer.e r2 = r2.f1837e
            int r3 = r1.m1796z()
        L78:
            r2.f1872m = r3
            goto Lae
        L7b:
            androidx.constraintlayout.core.widgets.analyzer.l r2 = r1.f1771f
            androidx.constraintlayout.core.widgets.analyzer.e r2 = r2.f1837e
            int r3 = r1.m1796z()
        L83:
            r2.mo1810d(r3)
            goto L58
        L87:
            if (r11 == 0) goto Lae
            if (r2 == 0) goto Lae
            int r5 = r4.f1826g
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r10 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r7 = r7.f1826g
            r2 = r12
            r3 = r1
            r4 = r6
            r6 = r10
            r2.m1840l(r3, r4, r5, r6, r7)
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r8 != r2) goto La5
            androidx.constraintlayout.core.widgets.analyzer.j r2 = r1.f1769e
            androidx.constraintlayout.core.widgets.analyzer.e r2 = r2.f1837e
            int r3 = r1.m1727Y()
            goto L78
        La5:
            androidx.constraintlayout.core.widgets.analyzer.j r2 = r1.f1769e
            androidx.constraintlayout.core.widgets.analyzer.e r2 = r2.f1837e
            int r3 = r1.m1727Y()
            goto L83
        Lae:
            boolean r2 = r1.f1761a
            if (r2 == 0) goto L8
            androidx.constraintlayout.core.widgets.analyzer.l r2 = r1.f1771f
            androidx.constraintlayout.core.widgets.analyzer.e r2 = r2.f1887l
            if (r2 == 0) goto L8
            int r1 = r1.m1776r()
            r2.mo1810d(r1)
            goto L8
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0384d.m1848m():void");
    }

    /* renamed from: n */
    public void m1849n(C0382b.b bVar) {
        this.f1869g = bVar;
    }
}
