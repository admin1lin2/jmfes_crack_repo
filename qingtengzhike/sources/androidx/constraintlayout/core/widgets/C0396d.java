package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.C0372d;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.C0382b;
import androidx.constraintlayout.core.widgets.analyzer.C0384d;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p099o.C3046c;

/* renamed from: androidx.constraintlayout.core.widgets.d */
/* loaded from: classes.dex */
public class C0396d extends C3046c {

    /* renamed from: Y0 */
    private int f1928Y0;

    /* renamed from: c1 */
    int f1932c1;

    /* renamed from: d1 */
    int f1933d1;

    /* renamed from: e1 */
    int f1934e1;

    /* renamed from: f1 */
    int f1935f1;

    /* renamed from: W0 */
    C0382b f1926W0 = new C0382b(this);

    /* renamed from: X0 */
    public C0384d f1927X0 = new C0384d(this);

    /* renamed from: Z0 */
    protected C0382b.b f1929Z0 = null;

    /* renamed from: a1 */
    private boolean f1930a1 = false;

    /* renamed from: b1 */
    protected C0372d f1931b1 = new C0372d();

    /* renamed from: g1 */
    public int f1936g1 = 0;

    /* renamed from: h1 */
    public int f1937h1 = 0;

    /* renamed from: i1 */
    C0395c[] f1938i1 = new C0395c[4];

    /* renamed from: j1 */
    C0395c[] f1939j1 = new C0395c[4];

    /* renamed from: k1 */
    public boolean f1940k1 = false;

    /* renamed from: l1 */
    public boolean f1941l1 = false;

    /* renamed from: m1 */
    public boolean f1942m1 = false;

    /* renamed from: n1 */
    public int f1943n1 = 0;

    /* renamed from: o1 */
    public int f1944o1 = 0;

    /* renamed from: p1 */
    private int f1945p1 = 257;

    /* renamed from: q1 */
    public boolean f1946q1 = false;

    /* renamed from: r1 */
    private boolean f1947r1 = false;

    /* renamed from: s1 */
    private boolean f1948s1 = false;

    /* renamed from: t1 */
    int f1949t1 = 0;

    /* renamed from: u1 */
    private WeakReference<ConstraintAnchor> f1950u1 = null;

    /* renamed from: v1 */
    private WeakReference<ConstraintAnchor> f1951v1 = null;

    /* renamed from: w1 */
    private WeakReference<ConstraintAnchor> f1952w1 = null;

    /* renamed from: x1 */
    private WeakReference<ConstraintAnchor> f1953x1 = null;

    /* renamed from: y1 */
    HashSet<ConstraintWidget> f1954y1 = new HashSet<>();

    /* renamed from: z1 */
    public C0382b.a f1955z1 = new C0382b.a();

    /* renamed from: B1 */
    private void m1887B1(ConstraintWidget constraintWidget) {
        int i6 = this.f1936g1 + 1;
        C0395c[] c0395cArr = this.f1939j1;
        if (i6 >= c0395cArr.length) {
            this.f1939j1 = (C0395c[]) Arrays.copyOf(c0395cArr, c0395cArr.length * 2);
        }
        this.f1939j1[this.f1936g1] = new C0395c(constraintWidget, 0, m1908T1());
        this.f1936g1++;
    }

    /* renamed from: E1 */
    private void m1888E1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f1931b1.m1623h(solverVariable, this.f1931b1.m1630q(constraintAnchor), 0, 5);
    }

    /* renamed from: F1 */
    private void m1889F1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f1931b1.m1623h(this.f1931b1.m1630q(constraintAnchor), solverVariable, 0, 5);
    }

    /* renamed from: G1 */
    private void m1890G1(ConstraintWidget constraintWidget) {
        int i6 = this.f1937h1 + 1;
        C0395c[] c0395cArr = this.f1938i1;
        if (i6 >= c0395cArr.length) {
            this.f1938i1 = (C0395c[]) Arrays.copyOf(c0395cArr, c0395cArr.length * 2);
        }
        this.f1938i1[this.f1937h1] = new C0395c(constraintWidget, 1, m1908T1());
        this.f1937h1++;
    }

    /* renamed from: W1 */
    public static boolean m1891W1(int i6, ConstraintWidget constraintWidget, C0382b.b bVar, C0382b.a aVar, int i7) {
        int i8;
        int i9;
        if (bVar == null) {
            return false;
        }
        if (constraintWidget.m1725X() == 8 || (constraintWidget instanceof C0398f) || (constraintWidget instanceof C0379a)) {
            aVar.f1855e = 0;
            aVar.f1856f = 0;
            return false;
        }
        aVar.f1851a = constraintWidget.m1686C();
        aVar.f1852b = constraintWidget.m1721V();
        aVar.f1853c = constraintWidget.m1727Y();
        aVar.f1854d = constraintWidget.m1796z();
        aVar.f1859i = false;
        aVar.f1860j = i7;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f1851a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z5 = dimensionBehaviour == dimensionBehaviour2;
        boolean z6 = aVar.f1852b == dimensionBehaviour2;
        boolean z7 = z5 && constraintWidget.f1772f0 > 0.0f;
        boolean z8 = z6 && constraintWidget.f1772f0 > 0.0f;
        if (z5 && constraintWidget.m1735c0(0) && constraintWidget.f1805w == 0 && !z7) {
            aVar.f1851a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z6 && constraintWidget.f1807x == 0) {
                aVar.f1851a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z5 = false;
        }
        if (z6 && constraintWidget.m1735c0(1) && constraintWidget.f1807x == 0 && !z8) {
            aVar.f1852b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z5 && constraintWidget.f1805w == 0) {
                aVar.f1852b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z6 = false;
        }
        if (constraintWidget.mo1771p0()) {
            aVar.f1851a = ConstraintWidget.DimensionBehaviour.FIXED;
            z5 = false;
        }
        if (constraintWidget.mo1774q0()) {
            aVar.f1852b = ConstraintWidget.DimensionBehaviour.FIXED;
            z6 = false;
        }
        if (z7) {
            if (constraintWidget.f1809y[0] == 4) {
                aVar.f1851a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z6) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f1852b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i9 = aVar.f1854d;
                } else {
                    aVar.f1851a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo1832b(constraintWidget, aVar);
                    i9 = aVar.f1856f;
                }
                aVar.f1851a = dimensionBehaviour4;
                aVar.f1853c = (int) (constraintWidget.m1792x() * i9);
            }
        }
        if (z8) {
            if (constraintWidget.f1809y[1] == 4) {
                aVar.f1852b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z5) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f1851a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i8 = aVar.f1853c;
                } else {
                    aVar.f1852b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo1832b(constraintWidget, aVar);
                    i8 = aVar.f1855e;
                }
                aVar.f1852b = dimensionBehaviour6;
                aVar.f1854d = constraintWidget.m1794y() == -1 ? (int) (i8 / constraintWidget.m1792x()) : (int) (constraintWidget.m1792x() * i8);
            }
        }
        bVar.mo1832b(constraintWidget, aVar);
        constraintWidget.m1769o1(aVar.f1855e);
        constraintWidget.m1712P0(aVar.f1856f);
        constraintWidget.m1710O0(aVar.f1858h);
        constraintWidget.m1690E0(aVar.f1857g);
        aVar.f1860j = C0382b.a.f1848k;
        return aVar.f1859i;
    }

    /* renamed from: Y1 */
    private void m1892Y1() {
        this.f1936g1 = 0;
        this.f1937h1 = 0;
    }

    /* renamed from: A1 */
    public boolean m1893A1(C0372d c0372d) {
        boolean m1911X1 = m1911X1(64);
        mo1745g(c0372d, m1911X1);
        int size = this.f13171V0.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget = this.f13171V0.get(i6);
            constraintWidget.m1724W0(0, false);
            constraintWidget.m1724W0(1, false);
            if (constraintWidget instanceof C0379a) {
                z5 = true;
            }
        }
        if (z5) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget2 = this.f13171V0.get(i7);
                if (constraintWidget2 instanceof C0379a) {
                    ((C0379a) constraintWidget2).m1800C1();
                }
            }
        }
        this.f1954y1.clear();
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget3 = this.f13171V0.get(i8);
            if (constraintWidget3.m1742f()) {
                if (constraintWidget3 instanceof C0401i) {
                    this.f1954y1.add(constraintWidget3);
                } else {
                    constraintWidget3.mo1745g(c0372d, m1911X1);
                }
            }
        }
        while (this.f1954y1.size() > 0) {
            int size2 = this.f1954y1.size();
            Iterator<ConstraintWidget> it = this.f1954y1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0401i c0401i = (C0401i) it.next();
                if (c0401i.m2010z1(this.f1954y1)) {
                    c0401i.mo1745g(c0372d, m1911X1);
                    this.f1954y1.remove(c0401i);
                    break;
                }
            }
            if (size2 == this.f1954y1.size()) {
                Iterator<ConstraintWidget> it2 = this.f1954y1.iterator();
                while (it2.hasNext()) {
                    it2.next().mo1745g(c0372d, m1911X1);
                }
                this.f1954y1.clear();
            }
        }
        if (C0372d.f1651r) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget4 = this.f13171V0.get(i9);
                if (!constraintWidget4.m1742f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            m1739e(this, c0372d, hashSet, m1686C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator<ConstraintWidget> it3 = hashSet.iterator();
            while (it3.hasNext()) {
                ConstraintWidget next = it3.next();
                C0399g.m1987a(this, c0372d, next);
                next.mo1745g(c0372d, m1911X1);
            }
        } else {
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget5 = this.f13171V0.get(i10);
                if (constraintWidget5 instanceof C0396d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.f1764b0;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget5.m1718T0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget5.m1757k1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget5.mo1745g(c0372d, m1911X1);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget5.m1718T0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget5.m1757k1(dimensionBehaviour2);
                    }
                } else {
                    C0399g.m1987a(this, c0372d, constraintWidget5);
                    if (!constraintWidget5.m1742f()) {
                        constraintWidget5.mo1745g(c0372d, m1911X1);
                    }
                }
            }
        }
        if (this.f1936g1 > 0) {
            C0394b.m1883b(this, c0372d, null, 0);
        }
        if (this.f1937h1 > 0) {
            C0394b.m1883b(this, c0372d, null, 1);
        }
        return true;
    }

    /* renamed from: C1 */
    public void m1894C1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f1953x1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m1659e() > this.f1953x1.get().m1659e()) {
            this.f1953x1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: D1 */
    public void m1895D1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f1951v1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m1659e() > this.f1951v1.get().m1659e()) {
            this.f1951v1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: H1 */
    void m1896H1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f1952w1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m1659e() > this.f1952w1.get().m1659e()) {
            this.f1952w1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: I1 */
    void m1897I1(ConstraintAnchor constraintAnchor) {
        WeakReference<ConstraintAnchor> weakReference = this.f1950u1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m1659e() > this.f1950u1.get().m1659e()) {
            this.f1950u1 = new WeakReference<>(constraintAnchor);
        }
    }

    /* renamed from: J1 */
    public boolean m1898J1(boolean z5) {
        return this.f1927X0.m1843f(z5);
    }

    /* renamed from: K1 */
    public boolean m1899K1(boolean z5) {
        return this.f1927X0.m1844g(z5);
    }

    /* renamed from: L1 */
    public boolean m1900L1(boolean z5, int i6) {
        return this.f1927X0.m1845h(z5, i6);
    }

    /* renamed from: M1 */
    public C0382b.b m1901M1() {
        return this.f1929Z0;
    }

    /* renamed from: N1 */
    public int m1902N1() {
        return this.f1945p1;
    }

    /* renamed from: O1 */
    public C0372d m1903O1() {
        return this.f1931b1;
    }

    /* renamed from: P1 */
    public boolean m1904P1() {
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: Q */
    public void mo1713Q(StringBuilder sb) {
        sb.append(this.f1789o + ":{\n");
        sb.append("  actualWidth:" + this.f1768d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f1770e0);
        sb.append("\n");
        Iterator<ConstraintWidget> it = m15284v1().iterator();
        while (it.hasNext()) {
            it.next().mo1713Q(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    /* renamed from: Q1 */
    public void m1905Q1() {
        this.f1927X0.m1846j();
    }

    /* renamed from: R1 */
    public void m1906R1() {
        this.f1927X0.m1847k();
    }

    /* renamed from: S1 */
    public boolean m1907S1() {
        return this.f1948s1;
    }

    /* renamed from: T1 */
    public boolean m1908T1() {
        return this.f1930a1;
    }

    /* renamed from: U1 */
    public boolean m1909U1() {
        return this.f1947r1;
    }

    /* renamed from: V1 */
    public long m1910V1(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f1932c1 = i13;
        this.f1933d1 = i14;
        return this.f1926W0.m1829d(this, i6, i13, i14, i7, i8, i9, i10, i11, i12);
    }

    /* renamed from: X1 */
    public boolean m1911X1(int i6) {
        return (this.f1945p1 & i6) == i6;
    }

    /* renamed from: Z1 */
    public void m1912Z1(C0382b.b bVar) {
        this.f1929Z0 = bVar;
        this.f1927X0.m1849n(bVar);
    }

    /* renamed from: a2 */
    public void m1913a2(int i6) {
        this.f1945p1 = i6;
        C0372d.f1651r = m1911X1(512);
    }

    /* renamed from: b2 */
    public void m1914b2(int i6) {
        this.f1928Y0 = i6;
    }

    /* renamed from: c2 */
    public void m1915c2(boolean z5) {
        this.f1930a1 = z5;
    }

    /* renamed from: d2 */
    public boolean m1916d2(C0372d c0372d, boolean[] zArr) {
        zArr[2] = false;
        boolean m1911X1 = m1911X1(64);
        mo1787u1(c0372d, m1911X1);
        int size = this.f13171V0.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            ConstraintWidget constraintWidget = this.f13171V0.get(i6);
            constraintWidget.mo1787u1(c0372d, m1911X1);
            if (constraintWidget.m1740e0()) {
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: e2 */
    public void m1917e2() {
        this.f1926W0.m1830e(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: t1 */
    public void mo1784t1(boolean z5, boolean z6) {
        super.mo1784t1(z5, z6);
        int size = this.f13171V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f13171V0.get(i6).mo1784t1(z5, z6);
        }
    }

    @Override // p099o.C3046c, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* renamed from: v0 */
    public void mo1789v0() {
        this.f1931b1.m1616D();
        this.f1932c1 = 0;
        this.f1934e1 = 0;
        this.f1933d1 = 0;
        this.f1935f1 = 0;
        this.f1946q1 = false;
        super.mo1789v0();
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0310  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // p099o.C3046c
    /* renamed from: w1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1918w1() {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.C0396d.mo1918w1():void");
    }

    /* renamed from: z1 */
    void m1919z1(ConstraintWidget constraintWidget, int i6) {
        if (i6 == 0) {
            m1887B1(constraintWidget);
        } else if (i6 == 1) {
            m1890G1(constraintWidget);
        }
    }
}
