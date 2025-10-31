package p085m;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* renamed from: m.j */
/* loaded from: classes.dex */
public abstract class AbstractC2952j {

    /* renamed from: a */
    protected AbstractC2944b f12989a;

    /* renamed from: b */
    protected int[] f12990b = new int[10];

    /* renamed from: c */
    protected float[] f12991c = new float[10];

    /* renamed from: d */
    private int f12992d;

    /* renamed from: e */
    private String f12993e;

    /* renamed from: m.j$a */
    private static class a {
        /* renamed from: a */
        static void m15161a(int[] iArr, float[] fArr, int i6, int i7) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i7;
            iArr2[1] = i6;
            int i8 = 2;
            while (i8 > 0) {
                int i9 = i8 - 1;
                int i10 = iArr2[i9];
                i8 = i9 - 1;
                int i11 = iArr2[i8];
                if (i10 < i11) {
                    int m15162b = m15162b(iArr, fArr, i10, i11);
                    int i12 = i8 + 1;
                    iArr2[i8] = m15162b - 1;
                    int i13 = i12 + 1;
                    iArr2[i12] = i10;
                    int i14 = i13 + 1;
                    iArr2[i13] = i11;
                    i8 = i14 + 1;
                    iArr2[i14] = m15162b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m15162b(int[] iArr, float[] fArr, int i6, int i7) {
            int i8 = iArr[i7];
            int i9 = i6;
            while (i6 < i7) {
                if (iArr[i6] <= i8) {
                    m15163c(iArr, fArr, i9, i6);
                    i9++;
                }
                i6++;
            }
            m15163c(iArr, fArr, i9, i7);
            return i9;
        }

        /* renamed from: c */
        private static void m15163c(int[] iArr, float[] fArr, int i6, int i7) {
            int i8 = iArr[i6];
            iArr[i6] = iArr[i7];
            iArr[i7] = i8;
            float f6 = fArr[i6];
            fArr[i6] = fArr[i7];
            fArr[i7] = f6;
        }
    }

    /* renamed from: a */
    public float m15156a(float f6) {
        return (float) this.f12989a.mo15104c(f6, 0);
    }

    /* renamed from: b */
    public float m15157b(float f6) {
        return (float) this.f12989a.mo15107f(f6, 0);
    }

    /* renamed from: c */
    public void mo15158c(int i6, float f6) {
        int[] iArr = this.f12990b;
        if (iArr.length < this.f12992d + 1) {
            this.f12990b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f12991c;
            this.f12991c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f12990b;
        int i7 = this.f12992d;
        iArr2[i7] = i6;
        this.f12991c[i7] = f6;
        this.f12992d = i7 + 1;
    }

    /* renamed from: d */
    public void m15159d(String str) {
        this.f12993e = str;
    }

    /* renamed from: e */
    public void mo15160e(int i6) {
        int i7;
        int i8 = this.f12992d;
        if (i8 == 0) {
            return;
        }
        a.m15161a(this.f12990b, this.f12991c, 0, i8 - 1);
        int i9 = 1;
        for (int i10 = 1; i10 < this.f12992d; i10++) {
            int[] iArr = this.f12990b;
            if (iArr[i10 - 1] != iArr[i10]) {
                i9++;
            }
        }
        double[] dArr = new double[i9];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i9, 1);
        int i11 = 0;
        while (i7 < this.f12992d) {
            if (i7 > 0) {
                int[] iArr2 = this.f12990b;
                i7 = iArr2[i7] == iArr2[i7 + (-1)] ? i7 + 1 : 0;
            }
            dArr[i11] = this.f12990b[i7] * 0.01d;
            dArr2[i11][0] = this.f12991c[i7];
            i11++;
        }
        this.f12989a = AbstractC2944b.m15121a(i6, dArr, dArr2);
    }

    public String toString() {
        String str = this.f12993e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.f12992d; i6++) {
            str = str + "[" + this.f12990b[i6] + " , " + decimalFormat.format(this.f12991c[i6]) + "] ";
        }
        return str;
    }
}
