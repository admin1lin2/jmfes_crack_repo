package p085m;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: m.g */
/* loaded from: classes.dex */
public class C2949g extends AbstractC2944b {

    /* renamed from: a */
    private double[] f12974a;

    /* renamed from: b */
    private double[][] f12975b;

    /* renamed from: c */
    private double[][] f12976c;

    /* renamed from: d */
    private boolean f12977d = true;

    /* renamed from: e */
    double[] f12978e;

    public C2949g(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f12978e = new double[length2];
        int i6 = length - 1;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i6, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        for (int i7 = 0; i7 < length2; i7++) {
            int i8 = 0;
            while (i8 < i6) {
                int i9 = i8 + 1;
                double d6 = dArr[i9] - dArr[i8];
                double[] dArr5 = dArr3[i8];
                double d7 = (dArr2[i9][i7] - dArr2[i8][i7]) / d6;
                dArr5[i7] = d7;
                if (i8 == 0) {
                    dArr4[i8][i7] = d7;
                } else {
                    dArr4[i8][i7] = (dArr3[i8 - 1][i7] + d7) * 0.5d;
                }
                i8 = i9;
            }
            dArr4[i6][i7] = dArr3[length - 2][i7];
        }
        for (int i10 = 0; i10 < i6; i10++) {
            for (int i11 = 0; i11 < length2; i11++) {
                double d8 = dArr3[i10][i11];
                if (d8 == 0.0d) {
                    dArr4[i10][i11] = 0.0d;
                    dArr4[i10 + 1][i11] = 0.0d;
                } else {
                    double d9 = dArr4[i10][i11] / d8;
                    int i12 = i10 + 1;
                    double d10 = dArr4[i12][i11] / d8;
                    double hypot = Math.hypot(d9, d10);
                    if (hypot > 9.0d) {
                        double d11 = 3.0d / hypot;
                        double[] dArr6 = dArr4[i10];
                        double[] dArr7 = dArr3[i10];
                        dArr6[i11] = d9 * d11 * dArr7[i11];
                        dArr4[i12][i11] = d11 * d10 * dArr7[i11];
                    }
                }
            }
        }
        this.f12974a = dArr;
        this.f12975b = dArr2;
        this.f12976c = dArr4;
    }

    /* renamed from: i */
    public static C2949g m15143i(String str) {
        double[] dArr = new double[str.length() / 2];
        int indexOf = str.indexOf(40) + 1;
        int indexOf2 = str.indexOf(44, indexOf);
        int i6 = 0;
        while (indexOf2 != -1) {
            dArr[i6] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
            indexOf = indexOf2 + 1;
            indexOf2 = str.indexOf(44, indexOf);
            i6++;
        }
        dArr[i6] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
        return m15144j(Arrays.copyOf(dArr, i6 + 1));
    }

    /* renamed from: j */
    private static C2949g m15144j(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d6 = 1.0d / length2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i6 = 0; i6 < dArr.length; i6++) {
            double d7 = dArr[i6];
            int i7 = i6 + length2;
            dArr2[i7][0] = d7;
            double d8 = i6 * d6;
            dArr3[i7] = d8;
            if (i6 > 0) {
                int i8 = (length2 * 2) + i6;
                dArr2[i8][0] = d7 + 1.0d;
                dArr3[i8] = d8 + 1.0d;
                int i9 = i6 - 1;
                dArr2[i9][0] = (d7 - 1.0d) - d6;
                dArr3[i9] = (d8 - 1.0d) - d6;
            }
        }
        return new C2949g(dArr3, dArr2);
    }

    /* renamed from: k */
    private static double m15145k(double d6, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d7 * 6.0d;
        double d14 = 3.0d * d6;
        return ((((((((((-6.0d) * d12) * d9) + (d13 * d9)) + ((6.0d * d12) * d8)) - (d13 * d8)) + ((d14 * d11) * d12)) + ((d14 * d10) * d12)) - (((2.0d * d6) * d11) * d7)) - (((4.0d * d6) * d10) * d7)) + (d6 * d10);
    }

    /* renamed from: l */
    private static double m15146l(double d6, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d12 * d7;
        double d14 = 3.0d * d12;
        double d15 = ((((((-2.0d) * d13) * d9) + (d14 * d9)) + ((d13 * 2.0d) * d8)) - (d14 * d8)) + d8;
        double d16 = d6 * d11;
        double d17 = d6 * d10;
        return ((((d15 + (d16 * d13)) + (d13 * d17)) - (d16 * d12)) - (((d6 * 2.0d) * d10) * d12)) + (d17 * d7);
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: c */
    public double mo15104c(double d6, int i6) {
        double d7;
        double[] dArr = this.f12974a;
        int length = dArr.length;
        int i7 = 0;
        if (this.f12977d) {
            double d8 = dArr[0];
            if (d6 <= d8) {
                d7 = this.f12975b[0][i6];
            } else {
                int i8 = length - 1;
                d8 = dArr[i8];
                if (d6 >= d8) {
                    d7 = this.f12975b[i8][i6];
                }
            }
            return d7 + ((d6 - d8) * mo15107f(d8, i6));
        }
        if (d6 <= dArr[0]) {
            return this.f12975b[0][i6];
        }
        int i9 = length - 1;
        if (d6 >= dArr[i9]) {
            return this.f12975b[i9][i6];
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f12974a;
            double d9 = dArr2[i7];
            if (d6 == d9) {
                return this.f12975b[i7][i6];
            }
            int i10 = i7 + 1;
            double d10 = dArr2[i10];
            if (d6 < d10) {
                double d11 = d10 - d9;
                double d12 = (d6 - d9) / d11;
                double[][] dArr3 = this.f12975b;
                double d13 = dArr3[i7][i6];
                double d14 = dArr3[i10][i6];
                double[][] dArr4 = this.f12976c;
                return m15146l(d11, d12, d13, d14, dArr4[i7][i6], dArr4[i10][i6]);
            }
            i7 = i10;
        }
        return 0.0d;
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: d */
    public void mo15105d(double d6, double[] dArr) {
        double[] dArr2 = this.f12974a;
        int length = dArr2.length;
        int i6 = 0;
        int length2 = this.f12975b[0].length;
        if (this.f12977d) {
            double d7 = dArr2[0];
            if (d6 <= d7) {
                mo15108g(d7, this.f12978e);
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f12975b[0][i7] + ((d6 - this.f12974a[0]) * this.f12978e[i7]);
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr2[i8];
            if (d6 >= d8) {
                mo15108g(d8, this.f12978e);
                while (i6 < length2) {
                    dArr[i6] = this.f12975b[i8][i6] + ((d6 - this.f12974a[i8]) * this.f12978e[i6]);
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr2[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f12975b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr2[i10]) {
                while (i6 < length2) {
                    dArr[i6] = this.f12975b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f12974a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = this.f12975b[i11][i12];
                }
            }
            double[] dArr3 = this.f12974a;
            int i13 = i11 + 1;
            double d9 = dArr3[i13];
            if (d6 < d9) {
                double d10 = dArr3[i11];
                double d11 = d9 - d10;
                double d12 = (d6 - d10) / d11;
                while (i6 < length2) {
                    double[][] dArr4 = this.f12975b;
                    double d13 = dArr4[i11][i6];
                    double d14 = dArr4[i13][i6];
                    double[][] dArr5 = this.f12976c;
                    dArr[i6] = m15146l(d11, d12, d13, d14, dArr5[i11][i6], dArr5[i13][i6]);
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
        double[] dArr = this.f12974a;
        int length = dArr.length;
        int i6 = 0;
        int length2 = this.f12975b[0].length;
        if (this.f12977d) {
            double d7 = dArr[0];
            if (d6 <= d7) {
                mo15108g(d7, this.f12978e);
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) (this.f12975b[0][i7] + ((d6 - this.f12974a[0]) * this.f12978e[i7]));
                }
                return;
            }
            int i8 = length - 1;
            double d8 = dArr[i8];
            if (d6 >= d8) {
                mo15108g(d8, this.f12978e);
                while (i6 < length2) {
                    fArr[i6] = (float) (this.f12975b[i8][i6] + ((d6 - this.f12974a[i8]) * this.f12978e[i6]));
                    i6++;
                }
                return;
            }
        } else {
            if (d6 <= dArr[0]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f12975b[0][i9];
                }
                return;
            }
            int i10 = length - 1;
            if (d6 >= dArr[i10]) {
                while (i6 < length2) {
                    fArr[i6] = (float) this.f12975b[i10][i6];
                    i6++;
                }
                return;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            if (d6 == this.f12974a[i11]) {
                for (int i12 = 0; i12 < length2; i12++) {
                    fArr[i12] = (float) this.f12975b[i11][i12];
                }
            }
            double[] dArr2 = this.f12974a;
            int i13 = i11 + 1;
            double d9 = dArr2[i13];
            if (d6 < d9) {
                double d10 = dArr2[i11];
                double d11 = d9 - d10;
                double d12 = (d6 - d10) / d11;
                while (i6 < length2) {
                    double[][] dArr3 = this.f12975b;
                    double d13 = dArr3[i11][i6];
                    double d14 = dArr3[i13][i6];
                    double[][] dArr4 = this.f12976c;
                    fArr[i6] = (float) m15146l(d11, d12, d13, d14, dArr4[i11][i6], dArr4[i13][i6]);
                    i6++;
                }
                return;
            }
            i11 = i13;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: f */
    public double mo15107f(double d6, int i6) {
        double[] dArr = this.f12974a;
        int length = dArr.length;
        int i7 = 0;
        double d7 = dArr[0];
        if (d6 >= d7) {
            d7 = dArr[length - 1];
            if (d6 < d7) {
                d7 = d6;
            }
        }
        while (i7 < length - 1) {
            double[] dArr2 = this.f12974a;
            int i8 = i7 + 1;
            double d8 = dArr2[i8];
            if (d7 <= d8) {
                double d9 = dArr2[i7];
                double d10 = d8 - d9;
                double[][] dArr3 = this.f12975b;
                double d11 = dArr3[i7][i6];
                double d12 = dArr3[i8][i6];
                double[][] dArr4 = this.f12976c;
                return m15145k(d10, (d7 - d9) / d10, d11, d12, dArr4[i7][i6], dArr4[i8][i6]) / d10;
            }
            i7 = i8;
        }
        return 0.0d;
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: g */
    public void mo15108g(double d6, double[] dArr) {
        double[] dArr2 = this.f12974a;
        int length = dArr2.length;
        int length2 = this.f12975b[0].length;
        double d7 = dArr2[0];
        if (d6 > d7) {
            d7 = dArr2[length - 1];
            if (d6 < d7) {
                d7 = d6;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            double[] dArr3 = this.f12974a;
            int i7 = i6 + 1;
            double d8 = dArr3[i7];
            if (d7 <= d8) {
                double d9 = dArr3[i6];
                double d10 = d8 - d9;
                double d11 = (d7 - d9) / d10;
                for (int i8 = 0; i8 < length2; i8++) {
                    double[][] dArr4 = this.f12975b;
                    double d12 = dArr4[i6][i8];
                    double d13 = dArr4[i7][i8];
                    double[][] dArr5 = this.f12976c;
                    dArr[i8] = m15145k(d10, d11, d12, d13, dArr5[i6][i8], dArr5[i7][i8]) / d10;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // p085m.AbstractC2944b
    /* renamed from: h */
    public double[] mo15109h() {
        return this.f12974a;
    }
}
