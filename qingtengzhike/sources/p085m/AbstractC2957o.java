package p085m;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* renamed from: m.o */
/* loaded from: classes.dex */
public abstract class AbstractC2957o {

    /* renamed from: k */
    protected static float f13021k = 6.2831855f;

    /* renamed from: a */
    protected AbstractC2944b f13022a;

    /* renamed from: e */
    protected int f13026e;

    /* renamed from: f */
    protected String f13027f;

    /* renamed from: i */
    protected long f13030i;

    /* renamed from: b */
    protected int f13023b = 0;

    /* renamed from: c */
    protected int[] f13024c = new int[10];

    /* renamed from: d */
    protected float[][] f13025d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* renamed from: g */
    protected float[] f13028g = new float[3];

    /* renamed from: h */
    protected boolean f13029h = false;

    /* renamed from: j */
    protected float f13031j = Float.NaN;

    /* renamed from: m.o$a */
    protected static class a {
        /* renamed from: a */
        static void m15178a(int[] iArr, float[][] fArr, int i6, int i7) {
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
                    int m15179b = m15179b(iArr, fArr, i10, i11);
                    int i12 = i8 + 1;
                    iArr2[i8] = m15179b - 1;
                    int i13 = i12 + 1;
                    iArr2[i12] = i10;
                    int i14 = i13 + 1;
                    iArr2[i13] = i11;
                    i8 = i14 + 1;
                    iArr2[i14] = m15179b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m15179b(int[] iArr, float[][] fArr, int i6, int i7) {
            int i8 = iArr[i7];
            int i9 = i6;
            while (i6 < i7) {
                if (iArr[i6] <= i8) {
                    m15180c(iArr, fArr, i9, i6);
                    i9++;
                }
                i6++;
            }
            m15180c(iArr, fArr, i9, i7);
            return i9;
        }

        /* renamed from: c */
        private static void m15180c(int[] iArr, float[][] fArr, int i6, int i7) {
            int i8 = iArr[i6];
            iArr[i6] = iArr[i7];
            iArr[i7] = i8;
            float[] fArr2 = fArr[i6];
            fArr[i6] = fArr[i7];
            fArr[i7] = fArr2;
        }
    }

    /* renamed from: a */
    protected float m15173a(float f6) {
        float abs;
        switch (this.f13023b) {
            case 1:
                return Math.signum(f6 * f13021k);
            case 2:
                abs = Math.abs(f6);
                break;
            case 3:
                return (((f6 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f6 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f6 * f13021k);
            case 6:
                float abs2 = 1.0f - Math.abs(((f6 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f6 * f13021k);
        }
        return 1.0f - abs;
    }

    /* renamed from: b */
    public void mo15174b(int i6, float f6, float f7, int i7, float f8) {
        int[] iArr = this.f13024c;
        int i8 = this.f13026e;
        iArr[i8] = i6;
        float[] fArr = this.f13025d[i8];
        fArr[0] = f6;
        fArr[1] = f7;
        fArr[2] = f8;
        this.f13023b = Math.max(this.f13023b, i7);
        this.f13026e++;
    }

    /* renamed from: c */
    protected void m15175c(long j6) {
        this.f13030i = j6;
    }

    /* renamed from: d */
    public void m15176d(String str) {
        this.f13027f = str;
    }

    /* renamed from: e */
    public void mo15177e(int i6) {
        int i7;
        int i8 = this.f13026e;
        if (i8 == 0) {
            System.err.println("Error no points added to " + this.f13027f);
            return;
        }
        a.m15178a(this.f13024c, this.f13025d, 0, i8 - 1);
        int i9 = 1;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f13024c;
            if (i9 >= iArr.length) {
                break;
            }
            if (iArr[i9] != iArr[i9 - 1]) {
                i10++;
            }
            i9++;
        }
        if (i10 == 0) {
            i10 = 1;
        }
        double[] dArr = new double[i10];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i10, 3);
        int i11 = 0;
        while (i7 < this.f13026e) {
            if (i7 > 0) {
                int[] iArr2 = this.f13024c;
                i7 = iArr2[i7] == iArr2[i7 + (-1)] ? i7 + 1 : 0;
            }
            dArr[i11] = this.f13024c[i7] * 0.01d;
            double[] dArr3 = dArr2[i11];
            float[] fArr = this.f13025d[i7];
            dArr3[0] = fArr[0];
            dArr3[1] = fArr[1];
            dArr3[2] = fArr[2];
            i11++;
        }
        this.f13022a = AbstractC2944b.m15121a(i6, dArr, dArr2);
    }

    public String toString() {
        String str = this.f13027f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i6 = 0; i6 < this.f13026e; i6++) {
            str = str + "[" + this.f13024c[i6] + " , " + decimalFormat.format(this.f13025d[i6]) + "] ";
        }
        return str;
    }
}
