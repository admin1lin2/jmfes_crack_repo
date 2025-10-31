package p085m;

/* renamed from: m.b */
/* loaded from: classes.dex */
public abstract class AbstractC2944b {

    /* renamed from: m.b$a */
    static class a extends AbstractC2944b {

        /* renamed from: a */
        double f12928a;

        /* renamed from: b */
        double[] f12929b;

        a(double d6, double[] dArr) {
            this.f12928a = d6;
            this.f12929b = dArr;
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: c */
        public double mo15104c(double d6, int i6) {
            return this.f12929b[i6];
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: d */
        public void mo15105d(double d6, double[] dArr) {
            double[] dArr2 = this.f12929b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: e */
        public void mo15106e(double d6, float[] fArr) {
            int i6 = 0;
            while (true) {
                double[] dArr = this.f12929b;
                if (i6 >= dArr.length) {
                    return;
                }
                fArr[i6] = (float) dArr[i6];
                i6++;
            }
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: f */
        public double mo15107f(double d6, int i6) {
            return 0.0d;
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: g */
        public void mo15108g(double d6, double[] dArr) {
            for (int i6 = 0; i6 < this.f12929b.length; i6++) {
                dArr[i6] = 0.0d;
            }
        }

        @Override // p085m.AbstractC2944b
        /* renamed from: h */
        public double[] mo15109h() {
            return new double[]{this.f12928a};
        }
    }

    /* renamed from: a */
    public static AbstractC2944b m15121a(int i6, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i6 = 2;
        }
        return i6 != 0 ? i6 != 2 ? new C2948f(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new C2949g(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC2944b m15122b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C2943a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo15104c(double d6, int i6);

    /* renamed from: d */
    public abstract void mo15105d(double d6, double[] dArr);

    /* renamed from: e */
    public abstract void mo15106e(double d6, float[] fArr);

    /* renamed from: f */
    public abstract double mo15107f(double d6, int i6);

    /* renamed from: g */
    public abstract void mo15108g(double d6, double[] dArr);

    /* renamed from: h */
    public abstract double[] mo15109h();
}
