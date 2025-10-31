package p085m;

import java.util.Arrays;

/* renamed from: m.a */
/* loaded from: classes.dex */
public class C2943a extends AbstractC2944b {

    /* renamed from: a */
    private final double[] f12906a;

    /* renamed from: b */
    a[] f12907b;

    /* renamed from: c */
    private boolean f12908c = true;

    /* renamed from: m.a$a */
    private static class a {

        /* renamed from: s */
        private static double[] f12909s = new double[91];

        /* renamed from: a */
        double[] f12910a;

        /* renamed from: b */
        double f12911b;

        /* renamed from: c */
        double f12912c;

        /* renamed from: d */
        double f12913d;

        /* renamed from: e */
        double f12914e;

        /* renamed from: f */
        double f12915f;

        /* renamed from: g */
        double f12916g;

        /* renamed from: h */
        double f12917h;

        /* renamed from: i */
        double f12918i;

        /* renamed from: j */
        double f12919j;

        /* renamed from: k */
        double f12920k;

        /* renamed from: l */
        double f12921l;

        /* renamed from: m */
        double f12922m;

        /* renamed from: n */
        double f12923n;

        /* renamed from: o */
        double f12924o;

        /* renamed from: p */
        double f12925p;

        /* renamed from: q */
        boolean f12926q;

        /* renamed from: r */
        boolean f12927r;

        a(int i6, double d6, double d7, double d8, double d9, double d10, double d11) {
            this.f12927r = false;
            this.f12926q = i6 == 1;
            this.f12912c = d6;
            this.f12913d = d7;
            this.f12918i = 1.0d / (d7 - d6);
            if (3 == i6) {
                this.f12927r = true;
            }
            double d12 = d10 - d8;
            double d13 = d11 - d9;
            if (!this.f12927r && Math.abs(d12) >= 0.001d && Math.abs(d13) >= 0.001d) {
                this.f12910a = new double[101];
                boolean z5 = this.f12926q;
                this.f12919j = d12 * (z5 ? -1 : 1);
                this.f12920k = d13 * (z5 ? 1 : -1);
                this.f12921l = z5 ? d10 : d8;
                this.f12922m = z5 ? d9 : d11;
                m15110a(d8, d9, d10, d11);
                this.f12923n = this.f12911b * this.f12918i;
                return;
            }
            this.f12927r = true;
            this.f12914e = d8;
            this.f12915f = d10;
            this.f12916g = d9;
            this.f12917h = d11;
            double hypot = Math.hypot(d13, d12);
            this.f12911b = hypot;
            this.f12923n = hypot * this.f12918i;
            double d14 = this.f12913d;
            double d15 = this.f12912c;
            this.f12921l = d12 / (d14 - d15);
            this.f12922m = d13 / (d14 - d15);
        }

        /* renamed from: a */
        private void m15110a(double d6, double d7, double d8, double d9) {
            double d10;
            double d11 = d8 - d6;
            double d12 = d7 - d9;
            int i6 = 0;
            double d13 = 0.0d;
            double d14 = 0.0d;
            double d15 = 0.0d;
            while (true) {
                if (i6 >= f12909s.length) {
                    break;
                }
                double d16 = d13;
                double radians = Math.toRadians((i6 * 90.0d) / (r15.length - 1));
                double sin = Math.sin(radians) * d11;
                double cos = Math.cos(radians) * d12;
                if (i6 > 0) {
                    d10 = Math.hypot(sin - d14, cos - d15) + d16;
                    f12909s[i6] = d10;
                } else {
                    d10 = d16;
                }
                i6++;
                d15 = cos;
                d13 = d10;
                d14 = sin;
            }
            double d17 = d13;
            this.f12911b = d17;
            int i7 = 0;
            while (true) {
                double[] dArr = f12909s;
                if (i7 >= dArr.length) {
                    break;
                }
                dArr[i7] = dArr[i7] / d17;
                i7++;
            }
            int i8 = 0;
            while (true) {
                if (i8 >= this.f12910a.length) {
                    return;
                }
                double length = i8 / (r1.length - 1);
                int binarySearch = Arrays.binarySearch(f12909s, length);
                if (binarySearch >= 0) {
                    this.f12910a[i8] = binarySearch / (f12909s.length - 1);
                } else if (binarySearch == -1) {
                    this.f12910a[i8] = 0.0d;
                } else {
                    int i9 = -binarySearch;
                    int i10 = i9 - 2;
                    double[] dArr2 = f12909s;
                    double d18 = dArr2[i10];
                    this.f12910a[i8] = (i10 + ((length - d18) / (dArr2[i9 - 1] - d18))) / (dArr2.length - 1);
                }
                i8++;
            }
        }

        /* renamed from: b */
        double m15111b() {
            double d6 = this.f12919j * this.f12925p;
            double hypot = this.f12923n / Math.hypot(d6, (-this.f12920k) * this.f12924o);
            if (this.f12926q) {
                d6 = -d6;
            }
            return d6 * hypot;
        }

        /* renamed from: c */
        double m15112c() {
            double d6 = this.f12919j * this.f12925p;
            double d7 = (-this.f12920k) * this.f12924o;
            double hypot = this.f12923n / Math.hypot(d6, d7);
            return this.f12926q ? (-d7) * hypot : d7 * hypot;
        }

        /* renamed from: d */
        public double m15113d(double d6) {
            return this.f12921l;
        }

        /* renamed from: e */
        public double m15114e(double d6) {
            return this.f12922m;
        }

        /* renamed from: f */
        public double m15115f(double d6) {
            double d7 = (d6 - this.f12912c) * this.f12918i;
            double d8 = this.f12914e;
            return d8 + (d7 * (this.f12915f - d8));
        }

        /* renamed from: g */
        public double m15116g(double d6) {
            double d7 = (d6 - this.f12912c) * this.f12918i;
            double d8 = this.f12916g;
            return d8 + (d7 * (this.f12917h - d8));
        }

        /* renamed from: h */
        double m15117h() {
            return this.f12921l + (this.f12919j * this.f12924o);
        }

        /* renamed from: i */
        double m15118i() {
            return this.f12922m + (this.f12920k * this.f12925p);
        }

        /* renamed from: j */
        double m15119j(double d6) {
            if (d6 <= 0.0d) {
                return 0.0d;
            }
            if (d6 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f12910a;
            double length = d6 * (dArr.length - 1);
            int i6 = (int) length;
            double d7 = length - i6;
            double d8 = dArr[i6];
            return d8 + (d7 * (dArr[i6 + 1] - d8));
        }

        /* renamed from: k */
        void m15120k(double d6) {
            double m15119j = m15119j((this.f12926q ? this.f12913d - d6 : d6 - this.f12912c) * this.f12918i) * 1.5707963267948966d;
            this.f12924o = Math.sin(m15119j);
            this.f12925p = Math.cos(m15119j);
        }
    }

    public C2943a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f12906a = dArr;
        this.f12907b = new a[dArr.length - 1];
        int i6 = 0;
        int i7 = 1;
        int i8 = 1;
        while (true) {
            a[] aVarArr = this.f12907b;
            if (i6 >= aVarArr.length) {
                return;
            }
            int i9 = iArr[i6];
            if (i9 == 0) {
                i8 = 3;
            } else if (i9 == 1) {
                i7 = 1;
                i8 = 1;
            } else if (i9 == 2) {
                i7 = 2;
                i8 = 2;
            } else if (i9 == 3) {
                i7 = i7 == 1 ? 2 : 1;
                i8 = i7;
            }
            double d6 = dArr[i6];
            int i10 = i6 + 1;
            double d7 = dArr[i10];
            double[] dArr3 = dArr2[i6];
            double d8 = dArr3[0];
            double d9 = dArr3[1];
            double[] dArr4 = dArr2[i10];
            aVarArr[i6] = new a(i8, d6, d7, d8, d9, dArr4[0], dArr4[1]);
            i6 = i10;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: c */
    public double mo15104c(double d6, int i6) {
        double m15116g;
        double m15114e;
        double m15118i;
        double m15112c;
        double m15116g2;
        double m15114e2;
        int i7 = 0;
        if (this.f12908c) {
            a[] aVarArr = this.f12907b;
            a aVar = aVarArr[0];
            double d7 = aVar.f12912c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (aVar.f12927r) {
                    if (i6 == 0) {
                        m15116g2 = aVar.m15115f(d7);
                        m15114e2 = this.f12907b[0].m15113d(d7);
                    } else {
                        m15116g2 = aVar.m15116g(d7);
                        m15114e2 = this.f12907b[0].m15114e(d7);
                    }
                    return m15116g2 + (d8 * m15114e2);
                }
                aVar.m15120k(d7);
                if (i6 == 0) {
                    m15118i = this.f12907b[0].m15117h();
                    m15112c = this.f12907b[0].m15111b();
                } else {
                    m15118i = this.f12907b[0].m15118i();
                    m15112c = this.f12907b[0].m15112c();
                }
                return m15118i + (d8 * m15112c);
            }
            if (d6 > aVarArr[aVarArr.length - 1].f12913d) {
                double d9 = aVarArr[aVarArr.length - 1].f12913d;
                double d10 = d6 - d9;
                int length = aVarArr.length - 1;
                if (i6 == 0) {
                    m15116g = aVarArr[length].m15115f(d9);
                    m15114e = this.f12907b[length].m15113d(d9);
                } else {
                    m15116g = aVarArr[length].m15116g(d9);
                    m15114e = this.f12907b[length].m15114e(d9);
                }
                return m15116g + (d10 * m15114e);
            }
        } else {
            a[] aVarArr2 = this.f12907b;
            double d11 = aVarArr2[0].f12912c;
            if (d6 < d11) {
                d6 = d11;
            } else if (d6 > aVarArr2[aVarArr2.length - 1].f12913d) {
                d6 = aVarArr2[aVarArr2.length - 1].f12913d;
            }
        }
        while (true) {
            a[] aVarArr3 = this.f12907b;
            if (i7 >= aVarArr3.length) {
                return Double.NaN;
            }
            a aVar2 = aVarArr3[i7];
            if (d6 <= aVar2.f12913d) {
                if (aVar2.f12927r) {
                    return i6 == 0 ? aVar2.m15115f(d6) : aVar2.m15116g(d6);
                }
                aVar2.m15120k(d6);
                a[] aVarArr4 = this.f12907b;
                return i6 == 0 ? aVarArr4[i7].m15117h() : aVarArr4[i7].m15118i();
            }
            i7++;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: d */
    public void mo15105d(double d6, double[] dArr) {
        if (this.f12908c) {
            a[] aVarArr = this.f12907b;
            a aVar = aVarArr[0];
            double d7 = aVar.f12912c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (aVar.f12927r) {
                    dArr[0] = aVar.m15115f(d7) + (this.f12907b[0].m15113d(d7) * d8);
                    dArr[1] = this.f12907b[0].m15116g(d7) + (d8 * this.f12907b[0].m15114e(d7));
                    return;
                } else {
                    aVar.m15120k(d7);
                    dArr[0] = this.f12907b[0].m15117h() + (this.f12907b[0].m15111b() * d8);
                    dArr[1] = this.f12907b[0].m15118i() + (d8 * this.f12907b[0].m15112c());
                    return;
                }
            }
            if (d6 > aVarArr[aVarArr.length - 1].f12913d) {
                double d9 = aVarArr[aVarArr.length - 1].f12913d;
                double d10 = d6 - d9;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f12927r) {
                    dArr[0] = aVar2.m15115f(d9) + (this.f12907b[length].m15113d(d9) * d10);
                    dArr[1] = this.f12907b[length].m15116g(d9) + (d10 * this.f12907b[length].m15114e(d9));
                    return;
                } else {
                    aVar2.m15120k(d6);
                    dArr[0] = this.f12907b[length].m15117h() + (this.f12907b[length].m15111b() * d10);
                    dArr[1] = this.f12907b[length].m15118i() + (d10 * this.f12907b[length].m15112c());
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.f12907b;
            double d11 = aVarArr2[0].f12912c;
            if (d6 < d11) {
                d6 = d11;
            }
            if (d6 > aVarArr2[aVarArr2.length - 1].f12913d) {
                d6 = aVarArr2[aVarArr2.length - 1].f12913d;
            }
        }
        int i6 = 0;
        while (true) {
            a[] aVarArr3 = this.f12907b;
            if (i6 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i6];
            if (d6 <= aVar3.f12913d) {
                if (aVar3.f12927r) {
                    dArr[0] = aVar3.m15115f(d6);
                    dArr[1] = this.f12907b[i6].m15116g(d6);
                    return;
                } else {
                    aVar3.m15120k(d6);
                    dArr[0] = this.f12907b[i6].m15117h();
                    dArr[1] = this.f12907b[i6].m15118i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: e */
    public void mo15106e(double d6, float[] fArr) {
        if (this.f12908c) {
            a[] aVarArr = this.f12907b;
            a aVar = aVarArr[0];
            double d7 = aVar.f12912c;
            if (d6 < d7) {
                double d8 = d6 - d7;
                if (aVar.f12927r) {
                    fArr[0] = (float) (aVar.m15115f(d7) + (this.f12907b[0].m15113d(d7) * d8));
                    fArr[1] = (float) (this.f12907b[0].m15116g(d7) + (d8 * this.f12907b[0].m15114e(d7)));
                    return;
                } else {
                    aVar.m15120k(d7);
                    fArr[0] = (float) (this.f12907b[0].m15117h() + (this.f12907b[0].m15111b() * d8));
                    fArr[1] = (float) (this.f12907b[0].m15118i() + (d8 * this.f12907b[0].m15112c()));
                    return;
                }
            }
            if (d6 > aVarArr[aVarArr.length - 1].f12913d) {
                double d9 = aVarArr[aVarArr.length - 1].f12913d;
                double d10 = d6 - d9;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f12927r) {
                    fArr[0] = (float) (aVar2.m15115f(d9) + (this.f12907b[length].m15113d(d9) * d10));
                    fArr[1] = (float) (this.f12907b[length].m15116g(d9) + (d10 * this.f12907b[length].m15114e(d9)));
                    return;
                } else {
                    aVar2.m15120k(d6);
                    fArr[0] = (float) this.f12907b[length].m15117h();
                    fArr[1] = (float) this.f12907b[length].m15118i();
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.f12907b;
            double d11 = aVarArr2[0].f12912c;
            if (d6 < d11) {
                d6 = d11;
            } else if (d6 > aVarArr2[aVarArr2.length - 1].f12913d) {
                d6 = aVarArr2[aVarArr2.length - 1].f12913d;
            }
        }
        int i6 = 0;
        while (true) {
            a[] aVarArr3 = this.f12907b;
            if (i6 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i6];
            if (d6 <= aVar3.f12913d) {
                if (aVar3.f12927r) {
                    fArr[0] = (float) aVar3.m15115f(d6);
                    fArr[1] = (float) this.f12907b[i6].m15116g(d6);
                    return;
                } else {
                    aVar3.m15120k(d6);
                    fArr[0] = (float) this.f12907b[i6].m15117h();
                    fArr[1] = (float) this.f12907b[i6].m15118i();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: f */
    public double mo15107f(double d6, int i6) {
        a[] aVarArr = this.f12907b;
        int i7 = 0;
        double d7 = aVarArr[0].f12912c;
        if (d6 < d7) {
            d6 = d7;
        }
        if (d6 > aVarArr[aVarArr.length - 1].f12913d) {
            d6 = aVarArr[aVarArr.length - 1].f12913d;
        }
        while (true) {
            a[] aVarArr2 = this.f12907b;
            if (i7 >= aVarArr2.length) {
                return Double.NaN;
            }
            a aVar = aVarArr2[i7];
            if (d6 <= aVar.f12913d) {
                if (aVar.f12927r) {
                    return i6 == 0 ? aVar.m15113d(d6) : aVar.m15114e(d6);
                }
                aVar.m15120k(d6);
                a[] aVarArr3 = this.f12907b;
                return i6 == 0 ? aVarArr3[i7].m15111b() : aVarArr3[i7].m15112c();
            }
            i7++;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: g */
    public void mo15108g(double d6, double[] dArr) {
        a[] aVarArr = this.f12907b;
        double d7 = aVarArr[0].f12912c;
        if (d6 < d7) {
            d6 = d7;
        } else if (d6 > aVarArr[aVarArr.length - 1].f12913d) {
            d6 = aVarArr[aVarArr.length - 1].f12913d;
        }
        int i6 = 0;
        while (true) {
            a[] aVarArr2 = this.f12907b;
            if (i6 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i6];
            if (d6 <= aVar.f12913d) {
                if (aVar.f12927r) {
                    dArr[0] = aVar.m15113d(d6);
                    dArr[1] = this.f12907b[i6].m15114e(d6);
                    return;
                } else {
                    aVar.m15120k(d6);
                    dArr[0] = this.f12907b[i6].m15111b();
                    dArr[1] = this.f12907b[i6].m15112c();
                    return;
                }
            }
            i6++;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: h */
    public double[] mo15109h() {
        return this.f12906a;
    }
}
