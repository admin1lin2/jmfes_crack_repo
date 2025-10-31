package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0382b;
import java.util.HashSet;
import p099o.C3045b;

/* renamed from: androidx.constraintlayout.core.widgets.i */
/* loaded from: classes.dex */
public class C0401i extends C3045b {

    /* renamed from: X0 */
    private int f2009X0 = 0;

    /* renamed from: Y0 */
    private int f2010Y0 = 0;

    /* renamed from: Z0 */
    private int f2011Z0 = 0;

    /* renamed from: a1 */
    private int f2012a1 = 0;

    /* renamed from: b1 */
    private int f2013b1 = 0;

    /* renamed from: c1 */
    private int f2014c1 = 0;

    /* renamed from: d1 */
    private int f2015d1 = 0;

    /* renamed from: e1 */
    private int f2016e1 = 0;

    /* renamed from: f1 */
    private boolean f2017f1 = false;

    /* renamed from: g1 */
    private int f2018g1 = 0;

    /* renamed from: h1 */
    private int f2019h1 = 0;

    /* renamed from: i1 */
    protected C0382b.a f2020i1 = new C0382b.a();

    /* renamed from: j1 */
    C0382b.b f2021j1 = null;

    /* renamed from: A1 */
    public int m1989A1() {
        return this.f2019h1;
    }

    /* renamed from: B1 */
    public int m1990B1() {
        return this.f2018g1;
    }

    /* renamed from: C1 */
    public int m1991C1() {
        return this.f2010Y0;
    }

    /* renamed from: D1 */
    public int m1992D1() {
        return this.f2015d1;
    }

    /* renamed from: E1 */
    public int m1993E1() {
        return this.f2016e1;
    }

    /* renamed from: F1 */
    public int m1994F1() {
        return this.f2009X0;
    }

    /* renamed from: G1 */
    public void mo1953G1(int i6, int i7, int i8, int i9) {
    }

    /* renamed from: H1 */
    protected void m1995H1(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i6, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i7) {
        while (this.f2021j1 == null && m1705M() != null) {
            this.f2021j1 = ((C0396d) m1705M()).m1901M1();
        }
        C0382b.a aVar = this.f2020i1;
        aVar.f1851a = dimensionBehaviour;
        aVar.f1852b = dimensionBehaviour2;
        aVar.f1853c = i6;
        aVar.f1854d = i7;
        this.f2021j1.mo1832b(constraintWidget, aVar);
        constraintWidget.m1769o1(this.f2020i1.f1855e);
        constraintWidget.m1712P0(this.f2020i1.f1856f);
        constraintWidget.m1710O0(this.f2020i1.f1858h);
        constraintWidget.m1690E0(this.f2020i1.f1857g);
    }

    /* renamed from: I1 */
    protected boolean m1996I1() {
        ConstraintWidget constraintWidget = this.f1766c0;
        C0382b.b m1901M1 = constraintWidget != null ? ((C0396d) constraintWidget).m1901M1() : null;
        if (m1901M1 == null) {
            return false;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= this.f13170W0) {
                return true;
            }
            ConstraintWidget constraintWidget2 = this.f13169V0[i6];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof C0398f)) {
                ConstraintWidget.DimensionBehaviour m1790w = constraintWidget2.m1790w(0);
                ConstraintWidget.DimensionBehaviour m1790w2 = constraintWidget2.m1790w(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (!(m1790w == dimensionBehaviour && constraintWidget2.f1805w != 1 && m1790w2 == dimensionBehaviour && constraintWidget2.f1807x != 1)) {
                    if (m1790w == dimensionBehaviour) {
                        m1790w = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (m1790w2 == dimensionBehaviour) {
                        m1790w2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    C0382b.a aVar = this.f2020i1;
                    aVar.f1851a = m1790w;
                    aVar.f1852b = m1790w2;
                    aVar.f1853c = constraintWidget2.m1727Y();
                    this.f2020i1.f1854d = constraintWidget2.m1796z();
                    m1901M1.mo1832b(constraintWidget2, this.f2020i1);
                    constraintWidget2.m1769o1(this.f2020i1.f1855e);
                    constraintWidget2.m1712P0(this.f2020i1.f1856f);
                    constraintWidget2.m1690E0(this.f2020i1.f1857g);
                }
            }
            i6++;
        }
    }

    /* renamed from: J1 */
    public boolean m1997J1() {
        return this.f2017f1;
    }

    /* renamed from: K1 */
    protected void m1998K1(boolean z5) {
        this.f2017f1 = z5;
    }

    /* renamed from: L1 */
    public void m1999L1(int i6, int i7) {
        this.f2018g1 = i6;
        this.f2019h1 = i7;
    }

    /* renamed from: M1 */
    public void m2000M1(int i6) {
        this.f2011Z0 = i6;
        this.f2009X0 = i6;
        this.f2012a1 = i6;
        this.f2010Y0 = i6;
        this.f2013b1 = i6;
        this.f2014c1 = i6;
    }

    /* renamed from: N1 */
    public void m2001N1(int i6) {
        this.f2010Y0 = i6;
    }

    /* renamed from: O1 */
    public void m2002O1(int i6) {
        this.f2014c1 = i6;
    }

    /* renamed from: P1 */
    public void m2003P1(int i6) {
        this.f2011Z0 = i6;
        this.f2015d1 = i6;
    }

    /* renamed from: Q1 */
    public void m2004Q1(int i6) {
        this.f2012a1 = i6;
        this.f2016e1 = i6;
    }

    /* renamed from: R1 */
    public void m2005R1(int i6) {
        this.f2013b1 = i6;
        this.f2015d1 = i6;
        this.f2016e1 = i6;
    }

    /* renamed from: S1 */
    public void m2006S1(int i6) {
        this.f2009X0 = i6;
    }

    @Override // p099o.C3045b, p099o.InterfaceC3044a
    /* renamed from: a */
    public void mo2007a(C0396d c0396d) {
        m2009y1();
    }

    /* renamed from: x1 */
    public void m2008x1(boolean z5) {
        int i6 = this.f2013b1;
        if (i6 > 0 || this.f2014c1 > 0) {
            if (z5) {
                this.f2015d1 = this.f2014c1;
                this.f2016e1 = i6;
            } else {
                this.f2015d1 = i6;
                this.f2016e1 = this.f2014c1;
            }
        }
    }

    /* renamed from: y1 */
    public void m2009y1() {
        for (int i6 = 0; i6 < this.f13170W0; i6++) {
            ConstraintWidget constraintWidget = this.f13169V0[i6];
            if (constraintWidget != null) {
                constraintWidget.m1728Y0(true);
            }
        }
    }

    /* renamed from: z1 */
    public boolean m2010z1(HashSet<ConstraintWidget> hashSet) {
        for (int i6 = 0; i6 < this.f13170W0; i6++) {
            if (hashSet.contains(this.f13169V0[i6])) {
                return true;
            }
        }
        return false;
    }
}
