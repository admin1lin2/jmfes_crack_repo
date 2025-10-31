package p085m;

import java.util.Arrays;

/* renamed from: m.h */
/* loaded from: classes.dex */
public class C2950h {

    /* renamed from: c */
    double[] f12981c;

    /* renamed from: d */
    String f12982d;

    /* renamed from: e */
    C2949g f12983e;

    /* renamed from: f */
    int f12984f;

    /* renamed from: a */
    float[] f12979a = new float[0];

    /* renamed from: b */
    double[] f12980b = new double[0];

    /* renamed from: g */
    double f12985g = 6.283185307179586d;

    /* renamed from: h */
    private boolean f12986h = false;

    /* renamed from: a */
    public void m15147a(double d6, float f6) {
        int length = this.f12979a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f12980b, d6);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f12980b = Arrays.copyOf(this.f12980b, length);
        this.f12979a = Arrays.copyOf(this.f12979a, length);
        this.f12981c = new double[length];
        double[] dArr = this.f12980b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f12980b[binarySearch] = d6;
        this.f12979a[binarySearch] = f6;
        this.f12986h = false;
    }

    /* renamed from: b */
    double m15148b(double d6) {
        if (d6 <= 0.0d) {
            d6 = 1.0E-5d;
        } else if (d6 >= 1.0d) {
            d6 = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f12980b, d6);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i6 = (-binarySearch) - 1;
        float[] fArr = this.f12979a;
        float f6 = fArr[i6];
        int i7 = i6 - 1;
        float f7 = fArr[i7];
        double d7 = f6 - f7;
        double[] dArr = this.f12980b;
        double d8 = dArr[i6];
        double d9 = dArr[i7];
        double d10 = d7 / (d8 - d9);
        return (f7 - (d10 * d9)) + (d6 * d10);
    }

    /* renamed from: c */
    double m15149c(double d6) {
        if (d6 < 0.0d) {
            d6 = 0.0d;
        } else if (d6 > 1.0d) {
            d6 = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f12980b, d6);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i6 = (-binarySearch) - 1;
        float[] fArr = this.f12979a;
        float f6 = fArr[i6];
        int i7 = i6 - 1;
        float f7 = fArr[i7];
        double d7 = f6 - f7;
        double[] dArr = this.f12980b;
        double d8 = dArr[i6];
        double d9 = dArr[i7];
        double d10 = d7 / (d8 - d9);
        return this.f12981c[i7] + ((f7 - (d10 * d9)) * (d6 - d9)) + ((d10 * ((d6 * d6) - (d9 * d9))) / 2.0d);
    }

    /* renamed from: d */
    public double m15150d(double d6, double d7, double d8) {
        double m15149c = d7 + m15149c(d6);
        double m15148b = m15148b(d6) + d8;
        switch (this.f12984f) {
            case 1:
                return 0.0d;
            case 2:
                return m15148b * 4.0d * Math.signum((((m15149c * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return m15148b * 2.0d;
            case 4:
                return (-m15148b) * 2.0d;
            case 5:
                double d9 = this.f12985g;
                return (-d9) * m15148b * Math.sin(d9 * m15149c);
            case 6:
                return m15148b * 4.0d * ((((m15149c * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f12983e.mo15107f(m15149c % 1.0d, 0);
            default:
                double d10 = this.f12985g;
                return m15148b * d10 * Math.cos(d10 * m15149c);
        }
    }

    /* renamed from: e */
    public double m15151e(double d6, double d7) {
        double abs;
        double m15149c = m15149c(d6) + d7;
        switch (this.f12984f) {
            case 1:
                return Math.signum(0.5d - (m15149c % 1.0d));
            case 2:
                abs = Math.abs((((m15149c * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m15149c * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((m15149c * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f12985g * (d7 + m15149c));
            case 6:
                double abs2 = 1.0d - Math.abs(((m15149c * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return this.f12983e.mo15104c(m15149c % 1.0d, 0);
            default:
                return Math.sin(this.f12985g * m15149c);
        }
        return 1.0d - abs;
    }

    /* renamed from: f */
    public void m15152f() {
        double d6 = 0.0d;
        int i6 = 0;
        while (true) {
            if (i6 >= this.f12979a.length) {
                break;
            }
            d6 += r7[i6];
            i6++;
        }
        double d7 = 0.0d;
        int i7 = 1;
        while (true) {
            float[] fArr = this.f12979a;
            if (i7 >= fArr.length) {
                break;
            }
            int i8 = i7 - 1;
            float f6 = (fArr[i8] + fArr[i7]) / 2.0f;
            double[] dArr = this.f12980b;
            d7 += (dArr[i7] - dArr[i8]) * f6;
            i7++;
        }
        int i9 = 0;
        while (true) {
            float[] fArr2 = this.f12979a;
            if (i9 >= fArr2.length) {
                break;
            }
            fArr2[i9] = (float) (fArr2[i9] * (d6 / d7));
            i9++;
        }
        this.f12981c[0] = 0.0d;
        int i10 = 1;
        while (true) {
            float[] fArr3 = this.f12979a;
            if (i10 >= fArr3.length) {
                this.f12986h = true;
                return;
            }
            int i11 = i10 - 1;
            float f7 = (fArr3[i11] + fArr3[i10]) / 2.0f;
            double[] dArr2 = this.f12980b;
            double d8 = dArr2[i10] - dArr2[i11];
            double[] dArr3 = this.f12981c;
            dArr3[i10] = dArr3[i11] + (d8 * f7);
            i10++;
        }
    }

    /* renamed from: g */
    public void m15153g(int i6, String str) {
        this.f12984f = i6;
        this.f12982d = str;
        if (str != null) {
            this.f12983e = C2949g.m15143i(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f12980b) + " period=" + Arrays.toString(this.f12979a);
    }
}
