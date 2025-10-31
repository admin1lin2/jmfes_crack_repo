package p085m;

/* renamed from: m.f */
/* loaded from: classes.dex */
public class C2948f extends AbstractC2944b {

    /* renamed from: a */
    private double[] f12969a;

    /* renamed from: b */
    private double[][] f12970b;

    /* renamed from: c */
    private double f12971c;

    /* renamed from: d */
    private boolean f12972d = true;

    /* renamed from: e */
    double[] f12973e;

    public C2948f(double[] dArr, double[][] dArr2) {
        this.f12971c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f12973e = new double[length2];
        this.f12969a = dArr;
        this.f12970b = dArr2;
        if (length2 > 2) {
            double d6 = 0.0d;
            double d7 = 0.0d;
            int i6 = 0;
            while (i6 < dArr.length) {
                double d8 = dArr2[i6][0];
                if (i6 > 0) {
                    Math.hypot(d8 - d6, d8 - d7);
                }
                i6++;
                d6 = d8;
                d7 = d6;
            }
            this.f12971c = 0.0d;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: c */
    public double mo15104c(double d6, int i6) {
        double d7;
        double[] dArr = this.f12969a;
        int length = dArr.length;
        int i7 = 0;
        if (this.f12972d) {
            double d8 = dArr[0];
            if (d6 <= d8) {
                d7 = this.f12970b[0][i6];
            } else {
                int i8 = length - 1;
                d8 = dArr[i8];
                if (d6 >= d8) {
                    d7 = this.f12970b[i8][i6];
                }
            }
            return d7 + ((d6 - d8) * mo15107f(d8, i6));
        }
        if (d6 <= dArr[0]) {
            return this.f12970b[0][i6];
        }
        int i9 = length - 1;
        if (d6 >= dArr[i9]) {
            return this.f12970b[i9][i6];
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f12969a;
            double d9 = dArr2[i7];
            if (d6 == d9) {
                return this.f12970b[i7][i6];
            }
            int i10 = i7 + 1;
            double d10 = dArr2[i10];
            if (d6 < d10) {
                double d11 = (d6 - d9) / (d10 - d9);
                double[][] dArr3 = this.f12970b;
                return (dArr3[i7][i6] * (1.0d - d11)) + (dArr3[i10][i6] * d11);
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: d */
    public void mo15105d(double d6, double[] dArr) {
        double[] dArr2 = this.f12969a;
        int length = dArr2.length;
        int i6 = 0;
        int length2 = this.f12970b[0].length;
        if (this.f12972d) {
            double d7 = dArr2[0];
            if (d6 <= d7) {
                mo15108g(d7, this.f12973e);
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f12970b[0][i7] + ((d6 - this.f12969a[0]) * this.f12973e[i7]);
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr2[i8];
            if (d6 >= d8) {
                mo15108g(d8, this.f12973e);
                while (i6 < length2) {
                    dArr[i6] = this.f12970b[i8][i6] + ((d6 - this.f12969a[i8]) * this.f12973e[i6]);
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr2[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f12970b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr2[i10]) {
                while (i6 < length2) {
                    dArr[i6] = this.f12970b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f12969a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f12970b[i11][i12];
                }
            }
            double[] dArr3 = this.f12969a;
            int i13 = i11 + 1;
            double d9 = dArr3[i13];
            if (d6 < d9) {
                double d10 = dArr3[i11];
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    double[][] dArr4 = this.f12970b;
                    dArr[i6] = (dArr4[i11][i6] * (1.0d - d11)) + (dArr4[i13][i6] * d11);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: e */
    public void mo15106e(double d6, float[] fArr) {
        double[] dArr = this.f12969a;
        int length = dArr.length;
        int i6 = 0;
        int length2 = this.f12970b[0].length;
        if (this.f12972d) {
            double d7 = dArr[0];
            if (d6 <= d7) {
                mo15108g(d7, this.f12973e);
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) (this.f12970b[0][i7] + ((d6 - this.f12969a[0]) * this.f12973e[i7]));
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr[i8];
            if (d6 >= d8) {
                mo15108g(d8, this.f12973e);
                while (i6 < length2) {
                    fArr[i6] = (float) (this.f12970b[i8][i6] + ((d6 - this.f12969a[i8]) * this.f12973e[i6]));
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f12970b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr[i10]) {
                while (i6 < length2) {
                    fArr[i6] = (float) this.f12970b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f12969a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f12970b[i11][i12];
                }
            }
            double[] dArr2 = this.f12969a;
            int i13 = i11 + 1;
            double d9 = dArr2[i13];
            if (d6 < d9) {
                double d10 = dArr2[i11];
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    double[][] dArr3 = this.f12970b;
                    fArr[i6] = (float) ((dArr3[i11][i6] * (1.0d - d11)) + (dArr3[i13][i6] * d11));
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0012, code lost:
    
        if (r8 >= r3) goto L4;
     */
    @Override // p085m.AbstractC2944b
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double mo15107f(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.f12969a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.f12969a
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.f12970b
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L33:
            r2 = r3
            goto L15
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p085m.C2948f.mo15107f(double, int):double");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0017, code lost:
    
        if (r13 >= r4) goto L4;
     */
    @Override // p085m.AbstractC2944b
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo15108g(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.f12969a
            int r1 = r0.length
            double[][] r2 = r12.f12970b
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = 0
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r12.f12969a
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r13 = r4[r0]
            double r6 = r6 - r13
        L2c:
            if (r3 >= r2) goto L41
            double[][] r13 = r12.f12970b
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p085m.C2948f.mo15108g(double, double[]):void");
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: h */
    public double[] mo15109h() {
        return this.f12969a;
    }
}
