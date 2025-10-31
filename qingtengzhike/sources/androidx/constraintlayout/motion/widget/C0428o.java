package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p085m.C2945c;

/* renamed from: androidx.constraintlayout.motion.widget.o */
/* loaded from: classes.dex */
class C0428o implements Comparable<C0428o> {

    /* renamed from: x */
    static String[] f2391x = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: c */
    C2945c f2392c;

    /* renamed from: g */
    float f2394g;

    /* renamed from: h */
    float f2395h;

    /* renamed from: i */
    float f2396i;

    /* renamed from: j */
    float f2397j;

    /* renamed from: k */
    float f2398k;

    /* renamed from: l */
    float f2399l;

    /* renamed from: o */
    int f2402o;

    /* renamed from: p */
    int f2403p;

    /* renamed from: q */
    float f2404q;

    /* renamed from: r */
    C0426m f2405r;

    /* renamed from: s */
    LinkedHashMap<String, ConstraintAttribute> f2406s;

    /* renamed from: t */
    int f2407t;

    /* renamed from: u */
    int f2408u;

    /* renamed from: v */
    double[] f2409v;

    /* renamed from: w */
    double[] f2410w;

    /* renamed from: f */
    int f2393f = 0;

    /* renamed from: m */
    float f2400m = Float.NaN;

    /* renamed from: n */
    float f2401n = Float.NaN;

    public C0428o() {
        int i6 = AbstractC0417d.f2220f;
        this.f2402o = i6;
        this.f2403p = i6;
        this.f2404q = Float.NaN;
        this.f2405r = null;
        this.f2406s = new LinkedHashMap<>();
        this.f2407t = 0;
        this.f2409v = new double[18];
        this.f2410w = new double[18];
    }

    public C0428o(int i6, int i7, C0421h c0421h, C0428o c0428o, C0428o c0428o2) {
        int i8 = AbstractC0417d.f2220f;
        this.f2402o = i8;
        this.f2403p = i8;
        this.f2404q = Float.NaN;
        this.f2405r = null;
        this.f2406s = new LinkedHashMap<>();
        this.f2407t = 0;
        this.f2409v = new double[18];
        this.f2410w = new double[18];
        if (c0428o.f2403p != AbstractC0417d.f2220f) {
            m2359n(i6, i7, c0421h, c0428o, c0428o2);
            return;
        }
        int i9 = c0421h.f2276q;
        if (i9 == 1) {
            m2358m(c0421h, c0428o, c0428o2);
        } else if (i9 != 2) {
            m2357l(c0421h, c0428o, c0428o2);
        } else {
            m2360o(i6, i7, c0421h, c0428o, c0428o2);
        }
    }

    /* renamed from: c */
    private boolean m2346c(float f6, float f7) {
        return (Float.isNaN(f6) || Float.isNaN(f7)) ? Float.isNaN(f6) != Float.isNaN(f7) : Math.abs(f6 - f7) > 1.0E-6f;
    }

    /* renamed from: a */
    public void m2347a(C0448b.a aVar) {
        this.f2392c = C2945c.m15123c(aVar.f2842d.f2933d);
        C0448b.c cVar = aVar.f2842d;
        this.f2402o = cVar.f2934e;
        this.f2403p = cVar.f2931b;
        this.f2400m = cVar.f2938i;
        this.f2393f = cVar.f2935f;
        this.f2408u = cVar.f2932c;
        this.f2401n = aVar.f2841c.f2948e;
        this.f2404q = aVar.f2843e.f2863D;
        for (String str : aVar.f2845g.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f2845g.get(str);
            if (constraintAttribute != null && constraintAttribute.m2552g()) {
                this.f2406s.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0428o c0428o) {
        return Float.compare(this.f2395h, c0428o.f2395h);
    }

    /* renamed from: d */
    void m2349d(C0428o c0428o, boolean[] zArr, String[] strArr, boolean z5) {
        boolean m2346c = m2346c(this.f2396i, c0428o.f2396i);
        boolean m2346c2 = m2346c(this.f2397j, c0428o.f2397j);
        zArr[0] = zArr[0] | m2346c(this.f2395h, c0428o.f2395h);
        boolean z6 = m2346c | m2346c2 | z5;
        zArr[1] = zArr[1] | z6;
        zArr[2] = z6 | zArr[2];
        zArr[3] = zArr[3] | m2346c(this.f2398k, c0428o.f2398k);
        zArr[4] = m2346c(this.f2399l, c0428o.f2399l) | zArr[4];
    }

    /* renamed from: e */
    void m2350e(double[] dArr, int[] iArr) {
        float[] fArr = {this.f2395h, this.f2396i, this.f2397j, this.f2398k, this.f2399l, this.f2400m};
        int i6 = 0;
        for (int i7 : iArr) {
            if (i7 < 6) {
                dArr[i6] = fArr[r4];
                i6++;
            }
        }
    }

    /* renamed from: f */
    void m2351f(double d6, int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f2396i;
        float f7 = this.f2397j;
        float f8 = this.f2398k;
        float f9 = this.f2399l;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f10 = (float) dArr[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f6 = f10;
            } else if (i8 == 2) {
                f7 = f10;
            } else if (i8 == 3) {
                f8 = f10;
            } else if (i8 == 4) {
                f9 = f10;
            }
        }
        C0426m c0426m = this.f2405r;
        if (c0426m != null) {
            float[] fArr2 = new float[2];
            c0426m.m2332i(d6, fArr2, new float[2]);
            float f11 = fArr2[0];
            float f12 = fArr2[1];
            double d7 = f11;
            double d8 = f6;
            double d9 = f7;
            f6 = (float) ((d7 + (Math.sin(d9) * d8)) - (f8 / 2.0f));
            f7 = (float) ((f12 - (d8 * Math.cos(d9))) - (f9 / 2.0f));
        }
        fArr[i6] = f6 + (f8 / 2.0f) + 0.0f;
        fArr[i6 + 1] = f7 + (f9 / 2.0f) + 0.0f;
    }

    /* renamed from: g */
    void m2352g(double d6, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f6;
        float f7 = this.f2396i;
        float f8 = this.f2397j;
        float f9 = this.f2398k;
        float f10 = this.f2399l;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f15 = (float) dArr[i6];
            float f16 = (float) dArr2[i6];
            int i7 = iArr[i6];
            if (i7 == 1) {
                f7 = f15;
                f11 = f16;
            } else if (i7 == 2) {
                f8 = f15;
                f13 = f16;
            } else if (i7 == 3) {
                f9 = f15;
                f12 = f16;
            } else if (i7 == 4) {
                f10 = f15;
                f14 = f16;
            }
        }
        float f17 = 2.0f;
        float f18 = (f12 / 2.0f) + f11;
        float f19 = (f14 / 2.0f) + f13;
        C0426m c0426m = this.f2405r;
        if (c0426m != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            c0426m.m2332i(d6, fArr3, fArr4);
            float f20 = fArr3[0];
            float f21 = fArr3[1];
            float f22 = fArr4[0];
            float f23 = fArr4[1];
            double d7 = f7;
            double d8 = f8;
            f6 = f9;
            float sin = (float) ((f20 + (Math.sin(d8) * d7)) - (f9 / 2.0f));
            float cos = (float) ((f21 - (d7 * Math.cos(d8))) - (f10 / 2.0f));
            double d9 = f11;
            double d10 = f13;
            float sin2 = (float) (f22 + (Math.sin(d8) * d9) + (Math.cos(d8) * d10));
            f19 = (float) ((f23 - (d9 * Math.cos(d8))) + (Math.sin(d8) * d10));
            f18 = sin2;
            f7 = sin;
            f8 = cos;
            f17 = 2.0f;
        } else {
            f6 = f9;
        }
        fArr[0] = f7 + (f6 / f17) + 0.0f;
        fArr[1] = f8 + (f10 / f17) + 0.0f;
        fArr2[0] = f18;
        fArr2[1] = f19;
    }

    /* renamed from: h */
    int m2353h(String str, double[] dArr, int i6) {
        ConstraintAttribute constraintAttribute = this.f2406s.get(str);
        int i7 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.m2553h() == 1) {
            dArr[i6] = constraintAttribute.m2550e();
            return 1;
        }
        int m2553h = constraintAttribute.m2553h();
        constraintAttribute.m2551f(new float[m2553h]);
        while (i7 < m2553h) {
            dArr[i6] = r2[i7];
            i7++;
            i6++;
        }
        return m2553h;
    }

    /* renamed from: i */
    int m2354i(String str) {
        ConstraintAttribute constraintAttribute = this.f2406s.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.m2553h();
    }

    /* renamed from: j */
    void m2355j(int[] iArr, double[] dArr, float[] fArr, int i6) {
        float f6 = this.f2396i;
        float f7 = this.f2397j;
        float f8 = this.f2398k;
        float f9 = this.f2399l;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f10 = (float) dArr[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f6 = f10;
            } else if (i8 == 2) {
                f7 = f10;
            } else if (i8 == 3) {
                f8 = f10;
            } else if (i8 == 4) {
                f9 = f10;
            }
        }
        C0426m c0426m = this.f2405r;
        if (c0426m != null) {
            float m2333j = c0426m.m2333j();
            float m2334k = this.f2405r.m2334k();
            double d6 = f6;
            double d7 = f7;
            float sin = (float) ((m2333j + (Math.sin(d7) * d6)) - (f8 / 2.0f));
            f7 = (float) ((m2334k - (d6 * Math.cos(d7))) - (f9 / 2.0f));
            f6 = sin;
        }
        float f11 = f8 + f6;
        float f12 = f9 + f7;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i9 = i6 + 1;
        fArr[i6] = f6 + 0.0f;
        int i10 = i9 + 1;
        fArr[i9] = f7 + 0.0f;
        int i11 = i10 + 1;
        fArr[i10] = f11 + 0.0f;
        int i12 = i11 + 1;
        fArr[i11] = f7 + 0.0f;
        int i13 = i12 + 1;
        fArr[i12] = f11 + 0.0f;
        int i14 = i13 + 1;
        fArr[i13] = f12 + 0.0f;
        fArr[i14] = f6 + 0.0f;
        fArr[i14 + 1] = f12 + 0.0f;
    }

    /* renamed from: k */
    boolean m2356k(String str) {
        return this.f2406s.containsKey(str);
    }

    /* renamed from: l */
    void m2357l(C0421h c0421h, C0428o c0428o, C0428o c0428o2) {
        float f6 = c0421h.f2221a / 100.0f;
        this.f2394g = f6;
        this.f2393f = c0421h.f2269j;
        float f7 = Float.isNaN(c0421h.f2270k) ? f6 : c0421h.f2270k;
        float f8 = Float.isNaN(c0421h.f2271l) ? f6 : c0421h.f2271l;
        float f9 = c0428o2.f2398k;
        float f10 = c0428o.f2398k;
        float f11 = c0428o2.f2399l;
        float f12 = c0428o.f2399l;
        this.f2395h = this.f2394g;
        float f13 = c0428o.f2396i;
        float f14 = c0428o.f2397j;
        float f15 = (c0428o2.f2396i + (f9 / 2.0f)) - ((f10 / 2.0f) + f13);
        float f16 = (c0428o2.f2397j + (f11 / 2.0f)) - (f14 + (f12 / 2.0f));
        float f17 = ((f9 - f10) * f7) / 2.0f;
        this.f2396i = (int) ((f13 + (f15 * f6)) - f17);
        float f18 = ((f11 - f12) * f8) / 2.0f;
        this.f2397j = (int) ((f14 + (f16 * f6)) - f18);
        this.f2398k = (int) (f10 + r9);
        this.f2399l = (int) (f12 + r12);
        float f19 = Float.isNaN(c0421h.f2272m) ? f6 : c0421h.f2272m;
        float f20 = Float.isNaN(c0421h.f2275p) ? 0.0f : c0421h.f2275p;
        if (!Float.isNaN(c0421h.f2273n)) {
            f6 = c0421h.f2273n;
        }
        float f21 = Float.isNaN(c0421h.f2274o) ? 0.0f : c0421h.f2274o;
        this.f2407t = 0;
        this.f2396i = (int) (((c0428o.f2396i + (f19 * f15)) + (f21 * f16)) - f17);
        this.f2397j = (int) (((c0428o.f2397j + (f15 * f20)) + (f16 * f6)) - f18);
        this.f2392c = C2945c.m15123c(c0421h.f2267h);
        this.f2402o = c0421h.f2268i;
    }

    /* renamed from: m */
    void m2358m(C0421h c0421h, C0428o c0428o, C0428o c0428o2) {
        float f6 = c0421h.f2221a / 100.0f;
        this.f2394g = f6;
        this.f2393f = c0421h.f2269j;
        float f7 = Float.isNaN(c0421h.f2270k) ? f6 : c0421h.f2270k;
        float f8 = Float.isNaN(c0421h.f2271l) ? f6 : c0421h.f2271l;
        float f9 = c0428o2.f2398k - c0428o.f2398k;
        float f10 = c0428o2.f2399l - c0428o.f2399l;
        this.f2395h = this.f2394g;
        if (!Float.isNaN(c0421h.f2272m)) {
            f6 = c0421h.f2272m;
        }
        float f11 = c0428o.f2396i;
        float f12 = c0428o.f2398k;
        float f13 = c0428o.f2397j;
        float f14 = c0428o.f2399l;
        float f15 = (c0428o2.f2396i + (c0428o2.f2398k / 2.0f)) - ((f12 / 2.0f) + f11);
        float f16 = (c0428o2.f2397j + (c0428o2.f2399l / 2.0f)) - ((f14 / 2.0f) + f13);
        float f17 = f15 * f6;
        float f18 = (f9 * f7) / 2.0f;
        this.f2396i = (int) ((f11 + f17) - f18);
        float f19 = f6 * f16;
        float f20 = (f10 * f8) / 2.0f;
        this.f2397j = (int) ((f13 + f19) - f20);
        this.f2398k = (int) (f12 + r7);
        this.f2399l = (int) (f14 + r8);
        float f21 = Float.isNaN(c0421h.f2273n) ? 0.0f : c0421h.f2273n;
        this.f2407t = 1;
        float f22 = (int) ((c0428o.f2396i + f17) - f18);
        float f23 = (int) ((c0428o.f2397j + f19) - f20);
        this.f2396i = f22 + ((-f16) * f21);
        this.f2397j = f23 + (f15 * f21);
        this.f2403p = this.f2403p;
        this.f2392c = C2945c.m15123c(c0421h.f2267h);
        this.f2402o = c0421h.f2268i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (java.lang.Float.isNaN(r9.f2273n) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        r7 = r9.f2273n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bb, code lost:
    
        if (java.lang.Float.isNaN(r9.f2273n) != false) goto L22;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m2359n(int r7, int r8, androidx.constraintlayout.motion.widget.C0421h r9, androidx.constraintlayout.motion.widget.C0428o r10, androidx.constraintlayout.motion.widget.C0428o r11) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0428o.m2359n(int, int, androidx.constraintlayout.motion.widget.h, androidx.constraintlayout.motion.widget.o, androidx.constraintlayout.motion.widget.o):void");
    }

    /* renamed from: o */
    void m2360o(int i6, int i7, C0421h c0421h, C0428o c0428o, C0428o c0428o2) {
        float f6 = c0421h.f2221a / 100.0f;
        this.f2394g = f6;
        this.f2393f = c0421h.f2269j;
        float f7 = Float.isNaN(c0421h.f2270k) ? f6 : c0421h.f2270k;
        float f8 = Float.isNaN(c0421h.f2271l) ? f6 : c0421h.f2271l;
        float f9 = c0428o2.f2398k;
        float f10 = c0428o.f2398k;
        float f11 = c0428o2.f2399l;
        float f12 = c0428o.f2399l;
        this.f2395h = this.f2394g;
        float f13 = c0428o.f2396i;
        float f14 = c0428o.f2397j;
        float f15 = c0428o2.f2396i + (f9 / 2.0f);
        float f16 = c0428o2.f2397j + (f11 / 2.0f);
        float f17 = (f9 - f10) * f7;
        this.f2396i = (int) ((f13 + ((f15 - ((f10 / 2.0f) + f13)) * f6)) - (f17 / 2.0f));
        float f18 = (f11 - f12) * f8;
        this.f2397j = (int) ((f14 + ((f16 - (f14 + (f12 / 2.0f))) * f6)) - (f18 / 2.0f));
        this.f2398k = (int) (f10 + f17);
        this.f2399l = (int) (f12 + f18);
        this.f2407t = 2;
        if (!Float.isNaN(c0421h.f2272m)) {
            this.f2396i = (int) (c0421h.f2272m * ((int) (i6 - this.f2398k)));
        }
        if (!Float.isNaN(c0421h.f2273n)) {
            this.f2397j = (int) (c0421h.f2273n * ((int) (i7 - this.f2399l)));
        }
        this.f2403p = this.f2403p;
        this.f2392c = C2945c.m15123c(c0421h.f2267h);
        this.f2402o = c0421h.f2268i;
    }

    /* renamed from: p */
    void m2361p(float f6, float f7, float f8, float f9) {
        this.f2396i = f6;
        this.f2397j = f7;
        this.f2398k = f8;
        this.f2399l = f9;
    }

    /* renamed from: q */
    void m2362q(float f6, float f7, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            float f12 = (float) dArr[i6];
            double d6 = dArr2[i6];
            int i7 = iArr[i6];
            if (i7 == 1) {
                f8 = f12;
            } else if (i7 == 2) {
                f10 = f12;
            } else if (i7 == 3) {
                f9 = f12;
            } else if (i7 == 4) {
                f11 = f12;
            }
        }
        float f13 = f8 - ((0.0f * f9) / 2.0f);
        float f14 = f10 - ((0.0f * f11) / 2.0f);
        fArr[0] = (f13 * (1.0f - f6)) + (((f9 * 1.0f) + f13) * f6) + 0.0f;
        fArr[1] = (f14 * (1.0f - f7)) + (((f11 * 1.0f) + f14) * f7) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    void m2363r(float f6, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z5) {
        float f7;
        boolean z6;
        float f8;
        float f9 = this.f2396i;
        float f10 = this.f2397j;
        float f11 = this.f2398k;
        float f12 = this.f2399l;
        if (iArr.length != 0 && this.f2409v.length <= iArr[iArr.length - 1]) {
            int i6 = iArr[iArr.length - 1] + 1;
            this.f2409v = new double[i6];
            this.f2410w = new double[i6];
        }
        Arrays.fill(this.f2409v, Double.NaN);
        for (int i7 = 0; i7 < iArr.length; i7++) {
            double[] dArr4 = this.f2409v;
            int i8 = iArr[i7];
            dArr4[i8] = dArr[i7];
            this.f2410w[i8] = dArr2[i7];
        }
        float f13 = Float.NaN;
        int i9 = 0;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (true) {
            double[] dArr5 = this.f2409v;
            if (i9 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i9]) && (dArr3 == null || dArr3[i9] == 0.0d)) {
                f8 = f13;
            } else {
                double d6 = dArr3 != null ? dArr3[i9] : 0.0d;
                if (!Double.isNaN(this.f2409v[i9])) {
                    d6 = this.f2409v[i9] + d6;
                }
                f8 = f13;
                float f18 = (float) d6;
                float f19 = (float) this.f2410w[i9];
                if (i9 == 1) {
                    f13 = f8;
                    f14 = f19;
                    f9 = f18;
                } else if (i9 == 2) {
                    f13 = f8;
                    f15 = f19;
                    f10 = f18;
                } else if (i9 == 3) {
                    f13 = f8;
                    f16 = f19;
                    f11 = f18;
                } else if (i9 == 4) {
                    f13 = f8;
                    f17 = f19;
                    f12 = f18;
                } else if (i9 == 5) {
                    f13 = f18;
                }
                i9++;
            }
            f13 = f8;
            i9++;
        }
        float f20 = f13;
        C0426m c0426m = this.f2405r;
        if (c0426m != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            c0426m.m2332i(f6, fArr, fArr2);
            float f21 = fArr[0];
            float f22 = fArr[1];
            float f23 = fArr2[0];
            float f24 = fArr2[1];
            double d7 = f9;
            double d8 = f10;
            float sin = (float) ((f21 + (Math.sin(d8) * d7)) - (f11 / 2.0f));
            f7 = f12;
            float cos = (float) ((f22 - (Math.cos(d8) * d7)) - (f12 / 2.0f));
            double d9 = f14;
            double d10 = f15;
            float sin2 = (float) (f23 + (Math.sin(d8) * d9) + (Math.cos(d8) * d7 * d10));
            float cos2 = (float) ((f24 - (d9 * Math.cos(d8))) + (d7 * Math.sin(d8) * d10));
            if (dArr2.length >= 2) {
                z6 = false;
                dArr2[0] = sin2;
                dArr2[1] = cos2;
            } else {
                z6 = false;
            }
            if (!Float.isNaN(f20)) {
                view.setRotation((float) (f20 + Math.toDegrees(Math.atan2(cos2, sin2))));
            }
            f9 = sin;
            f10 = cos;
        } else {
            f7 = f12;
            z6 = false;
            if (!Float.isNaN(f20)) {
                view.setRotation((float) (0.0f + f20 + Math.toDegrees(Math.atan2(f15 + (f17 / 2.0f), f14 + (f16 / 2.0f)))));
            }
        }
        if (view instanceof InterfaceC0416c) {
            ((InterfaceC0416c) view).mo2151a(f9, f10, f11 + f9, f10 + f7);
            return;
        }
        float f25 = f9 + 0.5f;
        int i10 = (int) f25;
        float f26 = f10 + 0.5f;
        int i11 = (int) f26;
        int i12 = (int) (f25 + f11);
        int i13 = (int) (f26 + f7);
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != view.getMeasuredWidth() || i15 != view.getMeasuredHeight()) {
            z6 = true;
        }
        if (z6 || z5) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
        }
        view.layout(i10, i11, i12, i13);
    }

    /* renamed from: s */
    public void m2364s(C0426m c0426m, C0428o c0428o) {
        double d6 = ((this.f2396i + (this.f2398k / 2.0f)) - c0428o.f2396i) - (c0428o.f2398k / 2.0f);
        double d7 = ((this.f2397j + (this.f2399l / 2.0f)) - c0428o.f2397j) - (c0428o.f2399l / 2.0f);
        this.f2405r = c0426m;
        this.f2396i = (float) Math.hypot(d7, d6);
        this.f2397j = (float) (Float.isNaN(this.f2404q) ? Math.atan2(d7, d6) + 1.5707963267948966d : Math.toRadians(this.f2404q));
    }
}
