package androidx.constraintlayout.core;

import androidx.constraintlayout.core.C0370b;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.core.a */
/* loaded from: classes.dex */
public class C0369a implements C0370b.a {

    /* renamed from: l */
    private static float f1629l = 0.001f;

    /* renamed from: b */
    private final C0370b f1631b;

    /* renamed from: c */
    protected final C0371c f1632c;

    /* renamed from: a */
    int f1630a = 0;

    /* renamed from: d */
    private int f1633d = 8;

    /* renamed from: e */
    private SolverVariable f1634e = null;

    /* renamed from: f */
    private int[] f1635f = new int[8];

    /* renamed from: g */
    private int[] f1636g = new int[8];

    /* renamed from: h */
    private float[] f1637h = new float[8];

    /* renamed from: i */
    private int f1638i = -1;

    /* renamed from: j */
    private int f1639j = -1;

    /* renamed from: k */
    private boolean f1640k = false;

    C0369a(C0370b c0370b, C0371c c0371c) {
        this.f1631b = c0370b;
        this.f1632c = c0371c;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: a */
    public float mo1565a(int i6) {
        int i7 = this.f1638i;
        for (int i8 = 0; i7 != -1 && i8 < this.f1630a; i8++) {
            if (i8 == i6) {
                return this.f1637h[i7];
            }
            i7 = this.f1636g[i7];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: b */
    public final float mo1566b(SolverVariable solverVariable, boolean z5) {
        if (this.f1634e == solverVariable) {
            this.f1634e = null;
        }
        int i6 = this.f1638i;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f1630a) {
            if (this.f1635f[i6] == solverVariable.f1613g) {
                if (i6 == this.f1638i) {
                    this.f1638i = this.f1636g[i6];
                } else {
                    int[] iArr = this.f1636g;
                    iArr[i8] = iArr[i6];
                }
                if (z5) {
                    solverVariable.m1560d(this.f1631b);
                }
                solverVariable.f1623q--;
                this.f1630a--;
                this.f1635f[i6] = -1;
                if (this.f1640k) {
                    this.f1639j = i6;
                }
                return this.f1637h[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f1636g[i6];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: c */
    public int mo1567c() {
        return this.f1630a;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    public final void clear() {
        int i6 = this.f1638i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            SolverVariable solverVariable = this.f1632c.f1650d[this.f1635f[i6]];
            if (solverVariable != null) {
                solverVariable.m1560d(this.f1631b);
            }
            i6 = this.f1636g[i6];
        }
        this.f1638i = -1;
        this.f1639j = -1;
        this.f1640k = false;
        this.f1630a = 0;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: d */
    public final float mo1568d(SolverVariable solverVariable) {
        int i6 = this.f1638i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            if (this.f1635f[i6] == solverVariable.f1613g) {
                return this.f1637h[i6];
            }
            i6 = this.f1636g[i6];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: e */
    public boolean mo1569e(SolverVariable solverVariable) {
        int i6 = this.f1638i;
        if (i6 == -1) {
            return false;
        }
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            if (this.f1635f[i6] == solverVariable.f1613g) {
                return true;
            }
            i6 = this.f1636g[i6];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: f */
    public float mo1570f(C0370b c0370b, boolean z5) {
        float mo1568d = mo1568d(c0370b.f1641a);
        mo1566b(c0370b.f1641a, z5);
        C0370b.a aVar = c0370b.f1645e;
        int mo1567c = aVar.mo1567c();
        for (int i6 = 0; i6 < mo1567c; i6++) {
            SolverVariable mo1572h = aVar.mo1572h(i6);
            mo1573i(mo1572h, aVar.mo1568d(mo1572h) * mo1568d, z5);
        }
        return mo1568d;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: g */
    public final void mo1571g(SolverVariable solverVariable, float f6) {
        if (f6 == 0.0f) {
            mo1566b(solverVariable, true);
            return;
        }
        int i6 = this.f1638i;
        if (i6 == -1) {
            this.f1638i = 0;
            this.f1637h[0] = f6;
            this.f1635f[0] = solverVariable.f1613g;
            this.f1636g[0] = -1;
            solverVariable.f1623q++;
            solverVariable.m1558a(this.f1631b);
            this.f1630a++;
            if (this.f1640k) {
                return;
            }
            int i7 = this.f1639j + 1;
            this.f1639j = i7;
            int[] iArr = this.f1635f;
            if (i7 >= iArr.length) {
                this.f1640k = true;
                this.f1639j = iArr.length - 1;
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f1630a; i9++) {
            int i10 = this.f1635f[i6];
            int i11 = solverVariable.f1613g;
            if (i10 == i11) {
                this.f1637h[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f1636g[i6];
        }
        int i12 = this.f1639j;
        int i13 = i12 + 1;
        if (this.f1640k) {
            int[] iArr2 = this.f1635f;
            if (iArr2[i12] != -1) {
                i12 = iArr2.length;
            }
        } else {
            i12 = i13;
        }
        int[] iArr3 = this.f1635f;
        if (i12 >= iArr3.length && this.f1630a < iArr3.length) {
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.f1635f;
                if (i14 >= iArr4.length) {
                    break;
                }
                if (iArr4[i14] == -1) {
                    i12 = i14;
                    break;
                }
                i14++;
            }
        }
        int[] iArr5 = this.f1635f;
        if (i12 >= iArr5.length) {
            i12 = iArr5.length;
            int i15 = this.f1633d * 2;
            this.f1633d = i15;
            this.f1640k = false;
            this.f1639j = i12 - 1;
            this.f1637h = Arrays.copyOf(this.f1637h, i15);
            this.f1635f = Arrays.copyOf(this.f1635f, this.f1633d);
            this.f1636g = Arrays.copyOf(this.f1636g, this.f1633d);
        }
        this.f1635f[i12] = solverVariable.f1613g;
        this.f1637h[i12] = f6;
        int[] iArr6 = this.f1636g;
        if (i8 != -1) {
            iArr6[i12] = iArr6[i8];
            iArr6[i8] = i12;
        } else {
            iArr6[i12] = this.f1638i;
            this.f1638i = i12;
        }
        solverVariable.f1623q++;
        solverVariable.m1558a(this.f1631b);
        int i16 = this.f1630a + 1;
        this.f1630a = i16;
        if (!this.f1640k) {
            this.f1639j++;
        }
        int[] iArr7 = this.f1635f;
        if (i16 >= iArr7.length) {
            this.f1640k = true;
        }
        if (this.f1639j >= iArr7.length) {
            this.f1640k = true;
            this.f1639j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: h */
    public SolverVariable mo1572h(int i6) {
        int i7 = this.f1638i;
        for (int i8 = 0; i7 != -1 && i8 < this.f1630a; i8++) {
            if (i8 == i6) {
                return this.f1632c.f1650d[this.f1635f[i7]];
            }
            i7 = this.f1636g[i7];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: i */
    public void mo1573i(SolverVariable solverVariable, float f6, boolean z5) {
        float f7 = f1629l;
        if (f6 <= (-f7) || f6 >= f7) {
            int i6 = this.f1638i;
            if (i6 == -1) {
                this.f1638i = 0;
                this.f1637h[0] = f6;
                this.f1635f[0] = solverVariable.f1613g;
                this.f1636g[0] = -1;
                solverVariable.f1623q++;
                solverVariable.m1558a(this.f1631b);
                this.f1630a++;
                if (this.f1640k) {
                    return;
                }
                int i7 = this.f1639j + 1;
                this.f1639j = i7;
                int[] iArr = this.f1635f;
                if (i7 >= iArr.length) {
                    this.f1640k = true;
                    this.f1639j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f1630a; i9++) {
                int i10 = this.f1635f[i6];
                int i11 = solverVariable.f1613g;
                if (i10 == i11) {
                    float[] fArr = this.f1637h;
                    float f8 = fArr[i6] + f6;
                    float f9 = f1629l;
                    if (f8 > (-f9) && f8 < f9) {
                        f8 = 0.0f;
                    }
                    fArr[i6] = f8;
                    if (f8 == 0.0f) {
                        if (i6 == this.f1638i) {
                            this.f1638i = this.f1636g[i6];
                        } else {
                            int[] iArr2 = this.f1636g;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z5) {
                            solverVariable.m1560d(this.f1631b);
                        }
                        if (this.f1640k) {
                            this.f1639j = i6;
                        }
                        solverVariable.f1623q--;
                        this.f1630a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f1636g[i6];
            }
            int i12 = this.f1639j;
            int i13 = i12 + 1;
            if (this.f1640k) {
                int[] iArr3 = this.f1635f;
                if (iArr3[i12] != -1) {
                    i12 = iArr3.length;
                }
            } else {
                i12 = i13;
            }
            int[] iArr4 = this.f1635f;
            if (i12 >= iArr4.length && this.f1630a < iArr4.length) {
                int i14 = 0;
                while (true) {
                    int[] iArr5 = this.f1635f;
                    if (i14 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i14] == -1) {
                        i12 = i14;
                        break;
                    }
                    i14++;
                }
            }
            int[] iArr6 = this.f1635f;
            if (i12 >= iArr6.length) {
                i12 = iArr6.length;
                int i15 = this.f1633d * 2;
                this.f1633d = i15;
                this.f1640k = false;
                this.f1639j = i12 - 1;
                this.f1637h = Arrays.copyOf(this.f1637h, i15);
                this.f1635f = Arrays.copyOf(this.f1635f, this.f1633d);
                this.f1636g = Arrays.copyOf(this.f1636g, this.f1633d);
            }
            this.f1635f[i12] = solverVariable.f1613g;
            this.f1637h[i12] = f6;
            int[] iArr7 = this.f1636g;
            if (i8 != -1) {
                iArr7[i12] = iArr7[i8];
                iArr7[i8] = i12;
            } else {
                iArr7[i12] = this.f1638i;
                this.f1638i = i12;
            }
            solverVariable.f1623q++;
            solverVariable.m1558a(this.f1631b);
            this.f1630a++;
            if (!this.f1640k) {
                this.f1639j++;
            }
            int i16 = this.f1639j;
            int[] iArr8 = this.f1635f;
            if (i16 >= iArr8.length) {
                this.f1640k = true;
                this.f1639j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: j */
    public void mo1574j(float f6) {
        int i6 = this.f1638i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            float[] fArr = this.f1637h;
            fArr[i6] = fArr[i6] / f6;
            i6 = this.f1636g[i6];
        }
    }

    @Override // androidx.constraintlayout.core.C0370b.a
    /* renamed from: k */
    public void mo1575k() {
        int i6 = this.f1638i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            float[] fArr = this.f1637h;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f1636g[i6];
        }
    }

    public String toString() {
        int i6 = this.f1638i;
        String str = "";
        for (int i7 = 0; i6 != -1 && i7 < this.f1630a; i7++) {
            str = ((str + " -> ") + this.f1637h[i6] + " : ") + this.f1632c.f1650d[this.f1635f[i6]];
            i6 = this.f1636g[i6];
        }
        return str;
    }
}
