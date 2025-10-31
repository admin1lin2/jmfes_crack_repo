package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0396d;
import java.util.ArrayList;
import p106p.InterfaceC3253a;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.k */
/* loaded from: classes.dex */
class C0391k {

    /* renamed from: h */
    public static int f1878h;

    /* renamed from: c */
    WidgetRun f1881c;

    /* renamed from: d */
    WidgetRun f1882d;

    /* renamed from: f */
    int f1884f;

    /* renamed from: g */
    int f1885g;

    /* renamed from: a */
    public int f1879a = 0;

    /* renamed from: b */
    public boolean f1880b = false;

    /* renamed from: e */
    ArrayList<WidgetRun> f1883e = new ArrayList<>();

    public C0391k(WidgetRun widgetRun, int i6) {
        this.f1881c = null;
        this.f1882d = null;
        int i7 = f1878h;
        this.f1884f = i7;
        f1878h = i7 + 1;
        this.f1881c = widgetRun;
        this.f1882d = widgetRun;
        this.f1885g = i6;
    }

    /* renamed from: c */
    private long m1867c(DependencyNode dependencyNode, long j6) {
        WidgetRun widgetRun = dependencyNode.f1823d;
        if (widgetRun instanceof C0389i) {
            return j6;
        }
        int size = dependencyNode.f1830k.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC3253a interfaceC3253a = dependencyNode.f1830k.get(i6);
            if (interfaceC3253a instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) interfaceC3253a;
                if (dependencyNode2.f1823d != widgetRun) {
                    j7 = Math.min(j7, m1867c(dependencyNode2, dependencyNode2.f1825f + j6));
                }
            }
        }
        if (dependencyNode != widgetRun.f1841i) {
            return j7;
        }
        long mo1820j = j6 - widgetRun.mo1820j();
        return Math.min(Math.min(j7, m1867c(widgetRun.f1840h, mo1820j)), mo1820j - widgetRun.f1840h.f1825f);
    }

    /* renamed from: d */
    private long m1868d(DependencyNode dependencyNode, long j6) {
        WidgetRun widgetRun = dependencyNode.f1823d;
        if (widgetRun instanceof C0389i) {
            return j6;
        }
        int size = dependencyNode.f1830k.size();
        long j7 = j6;
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC3253a interfaceC3253a = dependencyNode.f1830k.get(i6);
            if (interfaceC3253a instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) interfaceC3253a;
                if (dependencyNode2.f1823d != widgetRun) {
                    j7 = Math.max(j7, m1868d(dependencyNode2, dependencyNode2.f1825f + j6));
                }
            }
        }
        if (dependencyNode != widgetRun.f1840h) {
            return j7;
        }
        long mo1820j = j6 + widgetRun.mo1820j();
        return Math.max(Math.max(j7, m1868d(widgetRun.f1841i, mo1820j)), mo1820j - widgetRun.f1841i.f1825f);
    }

    /* renamed from: a */
    public void m1869a(WidgetRun widgetRun) {
        this.f1883e.add(widgetRun);
        this.f1882d = widgetRun;
    }

    /* renamed from: b */
    public long m1870b(C0396d c0396d, int i6) {
        long mo1820j;
        WidgetRun widgetRun;
        long j6;
        long j7;
        WidgetRun widgetRun2 = this.f1881c;
        if (widgetRun2 instanceof C0383c) {
            if (((C0383c) widgetRun2).f1838f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(widgetRun2 instanceof C0390j)) {
                return 0L;
            }
        } else if (!(widgetRun2 instanceof C0392l)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i6 == 0 ? c0396d.f1769e : c0396d.f1771f).f1840h;
        DependencyNode dependencyNode2 = (i6 == 0 ? c0396d.f1769e : c0396d.f1771f).f1841i;
        boolean contains = widgetRun2.f1840h.f1831l.contains(dependencyNode);
        boolean contains2 = this.f1881c.f1841i.f1831l.contains(dependencyNode2);
        long mo1820j2 = this.f1881c.mo1820j();
        if (!contains || !contains2) {
            if (contains) {
                j7 = m1868d(this.f1881c.f1840h, r13.f1825f);
                j6 = this.f1881c.f1840h.f1825f + mo1820j2;
            } else if (contains2) {
                j6 = (-this.f1881c.f1841i.f1825f) + mo1820j2;
                j7 = -m1867c(this.f1881c.f1841i, r13.f1825f);
            } else {
                mo1820j = r13.f1840h.f1825f + this.f1881c.mo1820j();
                widgetRun = this.f1881c;
            }
            return Math.max(j7, j6);
        }
        long m1868d = m1868d(this.f1881c.f1840h, 0L);
        long m1867c = m1867c(this.f1881c.f1841i, 0L);
        long j8 = m1868d - mo1820j2;
        WidgetRun widgetRun3 = this.f1881c;
        int i7 = widgetRun3.f1841i.f1825f;
        if (j8 >= (-i7)) {
            j8 += i7;
        }
        int i8 = widgetRun3.f1840h.f1825f;
        long j9 = ((-m1867c) - mo1820j2) - i8;
        if (j9 >= i8) {
            j9 -= i8;
        }
        float m1779s = widgetRun3.f1834b.m1779s(i6);
        float f6 = m1779s > 0.0f ? (long) ((j9 / m1779s) + (j8 / (1.0f - m1779s))) : 0L;
        long j10 = ((long) ((f6 * m1779s) + 0.5f)) + mo1820j2 + ((long) ((f6 * (1.0f - m1779s)) + 0.5f));
        widgetRun = this.f1881c;
        mo1820j = widgetRun.f1840h.f1825f + j10;
        return mo1820j - widgetRun.f1841i.f1825f;
    }
}
