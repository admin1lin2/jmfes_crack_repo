package p085m;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: m.l */
/* loaded from: classes.dex */
public class C2954l extends C2945c {

    /* renamed from: d */
    C2949g f13005d;

    C2954l(String str) {
        this.f12932a = str;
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
        this.f13005d = m15168d(Arrays.copyOf(dArr, i6 + 1));
    }

    /* renamed from: d */
    private static C2949g m15168d(double[] dArr) {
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
        C2949g c2949g = new C2949g(dArr3, dArr2);
        System.out.println(" 0 " + c2949g.mo15104c(0.0d, 0));
        System.out.println(" 1 " + c2949g.mo15104c(1.0d, 0));
        return c2949g;
    }

    @Override // p085m.C2945c
    /* renamed from: a */
    public double mo15124a(double d6) {
        return this.f13005d.mo15104c(d6, 0);
    }

    @Override // p085m.C2945c
    /* renamed from: b */
    public double mo15125b(double d6) {
        return this.f13005d.mo15107f(d6, 0);
    }
}
