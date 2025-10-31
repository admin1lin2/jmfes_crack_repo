package androidx.constraintlayout.core;

import androidx.constraintlayout.core.C0370b;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: androidx.constraintlayout.core.g */
/* loaded from: classes.dex */
public class C0375g extends C0370b {

    /* renamed from: g */
    private int f1679g;

    /* renamed from: h */
    private SolverVariable[] f1680h;

    /* renamed from: i */
    private SolverVariable[] f1681i;

    /* renamed from: j */
    private int f1682j;

    /* renamed from: k */
    b f1683k;

    /* renamed from: l */
    C0371c f1684l;

    /* renamed from: androidx.constraintlayout.core.g$a */
    class a implements Comparator<SolverVariable> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f1613g - solverVariable2.f1613g;
        }
    }

    /* renamed from: androidx.constraintlayout.core.g$b */
    class b {

        /* renamed from: a */
        SolverVariable f1686a;

        /* renamed from: b */
        C0375g f1687b;

        public b(C0375g c0375g) {
            this.f1687b = c0375g;
        }

        /* renamed from: a */
        public boolean m1643a(SolverVariable solverVariable, float f6) {
            boolean z5 = true;
            if (!this.f1686a.f1611c) {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f7 = solverVariable.f1619m[i6];
                    if (f7 != 0.0f) {
                        float f8 = f7 * f6;
                        if (Math.abs(f8) < 1.0E-4f) {
                            f8 = 0.0f;
                        }
                        this.f1686a.f1619m[i6] = f8;
                    } else {
                        this.f1686a.f1619m[i6] = 0.0f;
                    }
                }
                return true;
            }
            for (int i7 = 0; i7 < 9; i7++) {
                float[] fArr = this.f1686a.f1619m;
                float f9 = fArr[i7] + (solverVariable.f1619m[i7] * f6);
                fArr[i7] = f9;
                if (Math.abs(f9) < 1.0E-4f) {
                    this.f1686a.f1619m[i7] = 0.0f;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                C0375g.this.m1641G(this.f1686a);
            }
            return false;
        }

        /* renamed from: b */
        public void m1644b(SolverVariable solverVariable) {
            this.f1686a = solverVariable;
        }

        /* renamed from: c */
        public final boolean m1645c() {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = this.f1686a.f1619m[i6];
                if (f6 > 0.0f) {
                    return false;
                }
                if (f6 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public final boolean m1646d(SolverVariable solverVariable) {
            int i6 = 8;
            while (true) {
                if (i6 < 0) {
                    break;
                }
                float f6 = solverVariable.f1619m[i6];
                float f7 = this.f1686a.f1619m[i6];
                if (f7 == f6) {
                    i6--;
                } else if (f7 < f6) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m1647e() {
            Arrays.fill(this.f1686a.f1619m, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f1686a != null) {
                for (int i6 = 0; i6 < 9; i6++) {
                    str = str + this.f1686a.f1619m[i6] + " ";
                }
            }
            return str + "] " + this.f1686a;
        }
    }

    public C0375g(C0371c c0371c) {
        super(c0371c);
        this.f1679g = 128;
        this.f1680h = new SolverVariable[128];
        this.f1681i = new SolverVariable[128];
        this.f1682j = 0;
        this.f1683k = new b(this);
        this.f1684l = c0371c;
    }

    /* renamed from: F */
    private final void m1640F(SolverVariable solverVariable) {
        int i6;
        int i7 = this.f1682j + 1;
        SolverVariable[] solverVariableArr = this.f1680h;
        if (i7 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f1680h = solverVariableArr2;
            this.f1681i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f1680h;
        int i8 = this.f1682j;
        solverVariableArr3[i8] = solverVariable;
        int i9 = i8 + 1;
        this.f1682j = i9;
        if (i9 > 1 && solverVariableArr3[i9 - 1].f1613g > solverVariable.f1613g) {
            int i10 = 0;
            while (true) {
                i6 = this.f1682j;
                if (i10 >= i6) {
                    break;
                }
                this.f1681i[i10] = this.f1680h[i10];
                i10++;
            }
            Arrays.sort(this.f1681i, 0, i6, new a());
            for (int i11 = 0; i11 < this.f1682j; i11++) {
                this.f1680h[i11] = this.f1681i[i11];
            }
        }
        solverVariable.f1611c = true;
        solverVariable.m1558a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public final void m1641G(SolverVariable solverVariable) {
        int i6 = 0;
        while (i6 < this.f1682j) {
            if (this.f1680h[i6] == solverVariable) {
                while (true) {
                    int i7 = this.f1682j;
                    if (i6 >= i7 - 1) {
                        this.f1682j = i7 - 1;
                        solverVariable.f1611c = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f1680h;
                        int i8 = i6 + 1;
                        solverVariableArr[i6] = solverVariableArr[i8];
                        i6 = i8;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.C0370b
    /* renamed from: B */
    public void mo1579B(C0372d c0372d, C0370b c0370b, boolean z5) {
        SolverVariable solverVariable = c0370b.f1641a;
        if (solverVariable == null) {
            return;
        }
        C0370b.a aVar = c0370b.f1645e;
        int mo1567c = aVar.mo1567c();
        for (int i6 = 0; i6 < mo1567c; i6++) {
            SolverVariable mo1572h = aVar.mo1572h(i6);
            float mo1565a = aVar.mo1565a(i6);
            this.f1683k.m1644b(mo1572h);
            if (this.f1683k.m1643a(solverVariable, mo1565a)) {
                m1640F(mo1572h);
            }
            this.f1642b += c0370b.f1642b * mo1565a;
        }
        m1641G(solverVariable);
    }

    @Override // androidx.constraintlayout.core.C0370b, androidx.constraintlayout.core.C0372d.a
    /* renamed from: a */
    public SolverVariable mo1582a(C0372d c0372d, boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f1682j; i7++) {
            SolverVariable solverVariable = this.f1680h[i7];
            if (!zArr[solverVariable.f1613g]) {
                this.f1683k.m1644b(solverVariable);
                b bVar = this.f1683k;
                if (i6 == -1) {
                    if (!bVar.m1645c()) {
                    }
                    i6 = i7;
                } else {
                    if (!bVar.m1646d(this.f1680h[i6])) {
                    }
                    i6 = i7;
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f1680h[i6];
    }

    @Override // androidx.constraintlayout.core.C0370b, androidx.constraintlayout.core.C0372d.a
    /* renamed from: b */
    public void mo1583b(SolverVariable solverVariable) {
        this.f1683k.m1644b(solverVariable);
        this.f1683k.m1647e();
        solverVariable.f1619m[solverVariable.f1615i] = 1.0f;
        m1640F(solverVariable);
    }

    @Override // androidx.constraintlayout.core.C0370b, androidx.constraintlayout.core.C0372d.a
    public void clear() {
        this.f1682j = 0;
        this.f1642b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.C0370b, androidx.constraintlayout.core.C0372d.a
    public boolean isEmpty() {
        return this.f1682j == 0;
    }

    @Override // androidx.constraintlayout.core.C0370b
    public String toString() {
        String str = " goal -> (" + this.f1642b + ") : ";
        for (int i6 = 0; i6 < this.f1682j; i6++) {
            this.f1683k.m1644b(this.f1680h[i6]);
            str = str + this.f1683k + " ";
        }
        return str;
    }
}
