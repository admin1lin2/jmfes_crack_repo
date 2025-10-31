package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.core.widgets.analyzer.c */
/* loaded from: classes.dex */
public class C0383c extends WidgetRun {

    /* renamed from: k */
    ArrayList<WidgetRun> f1861k;

    /* renamed from: l */
    private int f1862l;

    public C0383c(ConstraintWidget constraintWidget, int i6) {
        super(constraintWidget);
        this.f1861k = new ArrayList<>();
        this.f1838f = i6;
        m1833q();
    }

    /* renamed from: q */
    private void m1833q() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f1834b;
        do {
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget2.m1707N(this.f1838f);
        } while (constraintWidget2 != null);
        this.f1834b = constraintWidget;
        this.f1861k.add(constraintWidget.m1711P(this.f1838f));
        ConstraintWidget m1703L = constraintWidget.m1703L(this.f1838f);
        while (m1703L != null) {
            this.f1861k.add(m1703L.m1711P(this.f1838f));
            m1703L = m1703L.m1703L(this.f1838f);
        }
        Iterator<WidgetRun> it = this.f1861k.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            int i6 = this.f1838f;
            if (i6 == 0) {
                next.f1834b.f1765c = this;
            } else if (i6 == 1) {
                next.f1834b.f1767d = this;
            }
        }
        if ((this.f1838f == 0 && ((C0396d) this.f1834b.m1705M()).m1908T1()) && this.f1861k.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.f1861k;
            this.f1834b = arrayList.get(arrayList.size() - 1).f1834b;
        }
        this.f1862l = this.f1838f == 0 ? this.f1834b.m1685B() : this.f1834b.m1719U();
    }

    /* renamed from: r */
    private ConstraintWidget m1834r() {
        for (int i6 = 0; i6 < this.f1861k.size(); i6++) {
            WidgetRun widgetRun = this.f1861k.get(i6);
            if (widgetRun.f1834b.m1725X() != 8) {
                return widgetRun.f1834b;
            }
        }
        return null;
    }

    /* renamed from: s */
    private ConstraintWidget m1835s() {
        for (int size = this.f1861k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.f1861k.get(size);
            if (widgetRun.f1834b.m1725X() != 8) {
                return widgetRun.f1834b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x03d3, code lost:
    
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, p106p.InterfaceC3253a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1807a(p106p.InterfaceC3253a r27) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0383c.mo1807a(p.a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r1 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        m1812b(r5.f1841i, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r1 != null) goto L30;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void mo1814d() {
        /*
            r5 = this;
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r0 = r5.f1861k
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r1 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r1
            r1.mo1814d()
            goto L6
        L16:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r0 = r5.f1861k
            int r0 = r0.size()
            r1 = 1
            if (r0 >= r1) goto L20
            return
        L20:
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r2 = r5.f1861k
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r2 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r2
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r2.f1834b
            java.util.ArrayList<androidx.constraintlayout.core.widgets.analyzer.WidgetRun> r4 = r5.f1861k
            int r0 = r0 - r1
            java.lang.Object r0 = r4.get(r0)
            androidx.constraintlayout.core.widgets.analyzer.WidgetRun r0 = (androidx.constraintlayout.core.widgets.analyzer.WidgetRun) r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.f1834b
            int r4 = r5.f1838f
            if (r4 != 0) goto L70
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r2.f1747Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f1751S
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r5.m1819i(r1, r3)
            int r1 = r1.m1660f()
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r5.m1834r()
            if (r4 == 0) goto L52
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r4.f1747Q
            int r1 = r1.m1660f()
        L52:
            if (r2 == 0) goto L59
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.f1840h
            r5.m1812b(r4, r2, r1)
        L59:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r5.m1819i(r0, r3)
            int r0 = r0.m1660f()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r5.m1835s()
            if (r2 == 0) goto L6d
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r2.f1751S
            int r0 = r0.m1660f()
        L6d:
            if (r1 == 0) goto Lab
            goto La5
        L70:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f1749R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f1753T
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r3 = r5.m1819i(r2, r1)
            int r2 = r2.m1660f()
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r5.m1834r()
            if (r4 == 0) goto L88
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r4.f1749R
            int r2 = r2.m1660f()
        L88:
            if (r3 == 0) goto L8f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r4 = r5.f1840h
            r5.m1812b(r4, r3, r2)
        L8f:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r5.m1819i(r0, r1)
            int r0 = r0.m1660f()
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r5.m1835s()
            if (r2 == 0) goto La3
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r2.f1753T
            int r0 = r0.m1660f()
        La3:
            if (r1 == 0) goto Lab
        La5:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r2 = r5.f1841i
            int r0 = -r0
            r5.m1812b(r2, r1, r0)
        Lab:
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.f1840h
            r0.f1820a = r5
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r5.f1841i
            r0.f1820a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C0383c.mo1814d():void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo1815e() {
        for (int i6 = 0; i6 < this.f1861k.size(); i6++) {
            this.f1861k.get(i6).mo1815e();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: f */
    void mo1816f() {
        this.f1835c = null;
        Iterator<WidgetRun> it = this.f1861k.iterator();
        while (it.hasNext()) {
            it.next().mo1816f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: j */
    public long mo1820j() {
        int size = this.f1861k.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            j6 = j6 + r4.f1840h.f1825f + this.f1861k.get(i6).mo1820j() + r4.f1841i.f1825f;
        }
        return j6;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* renamed from: m */
    boolean mo1822m() {
        int size = this.f1861k.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!this.f1861k.get(i6).mo1822m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f1838f == 0 ? "horizontal : " : "vertical : ");
        Iterator<WidgetRun> it = this.f1861k.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            sb.append("<");
            sb.append(next);
            sb.append("> ");
        }
        return sb.toString();
    }
}
