package androidx.constraintlayout.core;

import androidx.constraintlayout.core.C0370b;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.core.h */
/* loaded from: classes.dex */
public class C0376h implements C0370b.a {

    /* renamed from: n */
    private static float f1689n = 0.001f;

    /* renamed from: a */
    private final int f1690a = -1;

    /* renamed from: b */
    private int f1691b = 16;

    /* renamed from: c */
    private int f1692c = 16;

    /* renamed from: d */
    int[] f1693d = new int[16];

    /* renamed from: e */
    int[] f1694e = new int[16];

    /* renamed from: f */
    int[] f1695f = new int[16];

    /* renamed from: g */
    float[] f1696g = new float[16];

    /* renamed from: h */
    int[] f1697h = new int[16];

    /* renamed from: i */
    int[] f1698i = new int[16];

    /* renamed from: j */
    int f1699j = 0;

    /* renamed from: k */
    int f1700k = -1;

    /* renamed from: l */
    private final C0370b f1701l;

    /* renamed from: m */
    protected final C0371c f1702m;

    C0376h(C0370b c0370b, C0371c c0371c) {
        this.f1701l = c0370b;
        this.f1702m = c0371c;
        clear();
    }

    /* renamed from: l */
    private void m1648l(SolverVariable solverVariable, int i6) {
        int[] iArr;
        int i7 = solverVariable.f1613g % this.f1692c;
        int[] iArr2 = this.f1693d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            iArr2[i7] = i6;
        } else {
            while (true) {
                iArr = this.f1694e;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            iArr[i8] = i6;
        }
        this.f1694e[i6] = -1;
    }

    /* renamed from: m */
    private void m1649m(int i6, SolverVariable solverVariable, float f6) {
        this.f1695f[i6] = solverVariable.f1613g;
        this.f1696g[i6] = f6;
        this.f1697h[i6] = -1;
        this.f1698i[i6] = -1;
        solverVariable.m1558a(this.f1701l);
        solverVariable.f1623q++;
        this.f1699j++;
    }

    /* renamed from: n */
    private int m1650n() {
        for (int i6 = 0; i6 < this.f1691b; i6++) {
            if (this.f1695f[i6] == -1) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: o */
    private void m1651o() {
        int i6 = this.f1691b * 2;
        this.f1695f = Arrays.copyOf(this.f1695f, i6);
        this.f1696g = Arrays.copyOf(this.f1696g, i6);
        this.f1697h = Arrays.copyOf(this.f1697h, i6);
        this.f1698i = Arrays.copyOf(this.f1698i, i6);
        this.f1694e = Arrays.copyOf(this.f1694e, i6);
        for (int i7 = this.f1691b; i7 < i6; i7++) {
            this.f1695f[i7] = -1;
            this.f1694e[i7] = -1;
        }
        this.f1691b = i6;
    }

    /* renamed from: q */
    private void m1652q(int i6, SolverVariable solverVariable, float f6) {
        int m1650n = m1650n();
        m1649m(m1650n, solverVariable, f6);
        if (i6 != -1) {
            this.f1697h[m1650n] = i6;
            int[] iArr = this.f1698i;
            iArr[m1650n] = iArr[i6];
            iArr[i6] = m1650n;
        } else {
            this.f1697h[m1650n] = -1;
            if (this.f1699j > 0) {
                this.f1698i[m1650n] = this.f1700k;
                this.f1700k = m1650n;
            } else {
                this.f1698i[m1650n] = -1;
            }
        }
        int i7 = this.f1698i[m1650n];
        if (i7 != -1) {
            this.f1697h[i7] = m1650n;
        }
        m1648l(solverVariable, m1650n);
    }

    /* renamed from: r */
    private void m1653r(SolverVariable solverVariable) {
        int[] iArr;
        int i6;
        int i7 = solverVariable.f1613g;
        int i8 = i7 % this.f1692c;
        int[] iArr2 = this.f1693d;
        int i9 = iArr2[i8];
        if (i9 == -1) {
            return;
        }
        if (this.f1695f[i9] == i7) {
            int[] iArr3 = this.f1694e;
            iArr2[i8] = iArr3[i9];
            iArr3[i9] = -1;
            return;
        }
        while (true) {
            iArr = this.f1694e;
            i6 = iArr[i9];
            if (i6 == -1 || this.f1695f[i6] == i7) {
                break;
            } else {
                i9 = i6;
            }
        }
        if (i6 == -1 || this.f1695f[i6] != i7) {
            return;
        }
        iArr[i9] = iArr[i6];
        iArr[i6] = -1;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: a */
    public float mo1565a(int i6) {
        int i7 = this.f1699j;
        int i8 = this.f1700k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6) {
                return this.f1696g[i8];
            }
            i8 = this.f1698i[i8];
            if (i8 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: b */
    public float mo1566b(SolverVariable solverVariable, boolean z5) {
        int m1654p = m1654p(solverVariable);
        if (m1654p == -1) {
            return 0.0f;
        }
        m1653r(solverVariable);
        float f6 = this.f1696g[m1654p];
        if (this.f1700k == m1654p) {
            this.f1700k = this.f1698i[m1654p];
        }
        this.f1695f[m1654p] = -1;
        int[] iArr = this.f1697h;
        int i6 = iArr[m1654p];
        if (i6 != -1) {
            int[] iArr2 = this.f1698i;
            iArr2[i6] = iArr2[m1654p];
        }
        int i7 = this.f1698i[m1654p];
        if (i7 != -1) {
            iArr[i7] = iArr[m1654p];
        }
        this.f1699j--;
        solverVariable.f1623q--;
        if (z5) {
            solverVariable.m1560d(this.f1701l);
        }
        return f6;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: c */
    public int mo1567c() {
        return this.f1699j;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    public void clear() {
        int i6 = this.f1699j;
        for (int i7 = 0; i7 < i6; i7++) {
            SolverVariable mo1572h = mo1572h(i7);
            if (mo1572h != null) {
                mo1572h.m1560d(this.f1701l);
            }
        }
        for (int i8 = 0; i8 < this.f1691b; i8++) {
            this.f1695f[i8] = -1;
            this.f1694e[i8] = -1;
        }
        for (int i9 = 0; i9 < this.f1692c; i9++) {
            this.f1693d[i9] = -1;
        }
        this.f1699j = 0;
        this.f1700k = -1;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: d */
    public float mo1568d(SolverVariable solverVariable) {
        int m1654p = m1654p(solverVariable);
        if (m1654p != -1) {
            return this.f1696g[m1654p];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: e */
    public boolean mo1569e(SolverVariable solverVariable) {
        return m1654p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: f */
    public float mo1570f(C0370b c0370b, boolean z5) {
        float mo1568d = mo1568d(c0370b.f1641a);
        mo1566b(c0370b.f1641a, z5);
        C0376h c0376h = (C0376h) c0370b.f1645e;
        int mo1567c = c0376h.mo1567c();
        int i6 = 0;
        int i7 = 0;
        while (i6 < mo1567c) {
            int i8 = c0376h.f1695f[i7];
            if (i8 != -1) {
                mo1573i(this.f1702m.f1650d[i8], c0376h.f1696g[i7] * mo1568d, z5);
                i6++;
            }
            i7++;
        }
        return mo1568d;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: g */
    public void mo1571g(SolverVariable solverVariable, float f6) {
        float f7 = f1689n;
        if (f6 > (-f7) && f6 < f7) {
            mo1566b(solverVariable, true);
            return;
        }
        if (this.f1699j == 0) {
            m1649m(0, solverVariable, f6);
            m1648l(solverVariable, 0);
            this.f1700k = 0;
            return;
        }
        int m1654p = m1654p(solverVariable);
        if (m1654p != -1) {
            this.f1696g[m1654p] = f6;
            return;
        }
        if (this.f1699j + 1 >= this.f1691b) {
            m1651o();
        }
        int i6 = this.f1699j;
        int i7 = this.f1700k;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f1695f[i7];
            int i11 = solverVariable.f1613g;
            if (i10 == i11) {
                this.f1696g[i7] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.f1698i[i7];
            if (i7 == -1) {
                break;
            }
        }
        m1652q(i8, solverVariable, f6);
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: h */
    public SolverVariable mo1572h(int i6) {
        int i7 = this.f1699j;
        if (i7 == 0) {
            return null;
        }
        int i8 = this.f1700k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6 && i8 != -1) {
                return this.f1702m.f1650d[this.f1695f[i8]];
            }
            i8 = this.f1698i[i8];
            if (i8 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: i */
    public void mo1573i(SolverVariable solverVariable, float f6, boolean z5) {
        float f7 = f1689n;
        if (f6 <= (-f7) || f6 >= f7) {
            int m1654p = m1654p(solverVariable);
            if (m1654p == -1) {
                mo1571g(solverVariable, f6);
                return;
            }
            float[] fArr = this.f1696g;
            float f8 = fArr[m1654p] + f6;
            fArr[m1654p] = f8;
            float f9 = f1689n;
            if (f8 <= (-f9) || f8 >= f9) {
                return;
            }
            fArr[m1654p] = 0.0f;
            mo1566b(solverVariable, z5);
        }
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: j */
    public void mo1574j(float f6) {
        int i6 = this.f1699j;
        int i7 = this.f1700k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f1696g;
            fArr[i7] = fArr[i7] / f6;
            i7 = this.f1698i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: k */
    public void mo1575k() {
        int i6 = this.f1699j;
        int i7 = this.f1700k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f1696g;
            fArr[i7] = fArr[i7] * (-1.0f);
            i7 = this.f1698i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    /* renamed from: p */
    public int m1654p(SolverVariable solverVariable) {
        if (this.f1699j != 0 && solverVariable != null) {
            int i6 = solverVariable.f1613g;
            int i7 = this.f1693d[i6 % this.f1692c];
            if (i7 == -1) {
                return -1;
            }
            if (this.f1695f[i7] == i6) {
                return i7;
            }
            do {
                i7 = this.f1694e[i7];
                if (i7 == -1) {
                    break;
                }
            } while (this.f1695f[i7] != i6);
            if (i7 != -1 && this.f1695f[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i6 = this.f1699j;
        for (int i7 = 0; i7 < i6; i7++) {
            SolverVariable mo1572h = mo1572h(i7);
            if (mo1572h != null) {
                String str2 = str + mo1572h + " = " + mo1565a(i7) + " ";
                int m1654p = m1654p(mo1572h);
                String str3 = str2 + "[p: ";
                if (this.f1697h[m1654p] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f1702m.f1650d[this.f1695f[this.f1697h[m1654p]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("none");
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f1698i[m1654p] != -1 ? str4 + this.f1702m.f1650d[this.f1695f[this.f1698i[m1654p]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
