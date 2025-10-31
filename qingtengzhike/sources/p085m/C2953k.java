package p085m;

/* renamed from: m.k */
/* loaded from: classes.dex */
public class C2953k implements InterfaceC2955m {

    /* renamed from: c */
    private double f12996c;

    /* renamed from: d */
    private double f12997d;

    /* renamed from: e */
    private double f12998e;

    /* renamed from: f */
    private float f12999f;

    /* renamed from: g */
    private float f13000g;

    /* renamed from: h */
    private float f13001h;

    /* renamed from: i */
    private float f13002i;

    /* renamed from: j */
    private float f13003j;

    /* renamed from: a */
    double f12994a = 0.5d;

    /* renamed from: b */
    private boolean f12995b = false;

    /* renamed from: k */
    private int f13004k = 0;

    /* renamed from: c */
    private void m15164c(double d6) {
        double d7 = this.f12996c;
        double d8 = this.f12994a;
        int sqrt = (int) ((9.0d / ((Math.sqrt(d7 / this.f13002i) * d6) * 4.0d)) + 1.0d);
        double d9 = d6 / sqrt;
        int i6 = 0;
        while (i6 < sqrt) {
            float f6 = this.f13000g;
            double d10 = this.f12997d;
            float f7 = this.f13001h;
            double d11 = d7;
            double d12 = ((-d7) * (f6 - d10)) - (f7 * d8);
            float f8 = this.f13002i;
            double d13 = d8;
            double d14 = f7 + (((d12 / f8) * d9) / 2.0d);
            double d15 = ((((-((f6 + ((d9 * d14) / 2.0d)) - d10)) * d11) - (d14 * d13)) / f8) * d9;
            float f9 = (float) (f7 + d15);
            this.f13001h = f9;
            float f10 = (float) (f6 + ((f7 + (d15 / 2.0d)) * d9));
            this.f13000g = f10;
            int i7 = this.f13004k;
            if (i7 > 0) {
                if (f10 < 0.0f && (i7 & 1) == 1) {
                    this.f13000g = -f10;
                    this.f13001h = -f9;
                }
                float f11 = this.f13000g;
                if (f11 > 1.0f && (i7 & 2) == 2) {
                    this.f13000g = 2.0f - f11;
                    this.f13001h = -this.f13001h;
                }
            }
            i6++;
            d7 = d11;
            d8 = d13;
        }
    }

    @Override // p085m.InterfaceC2955m
    /* renamed from: a */
    public boolean mo15165a() {
        double d6 = this.f13000g - this.f12997d;
        double d7 = this.f12996c;
        double d8 = this.f13001h;
        return Math.sqrt((((d8 * d8) * ((double) this.f13002i)) + ((d7 * d6) * d6)) / d7) <= ((double) this.f13003j);
    }

    @Override // p085m.InterfaceC2955m
    /* renamed from: b */
    public float mo15166b() {
        return 0.0f;
    }

    /* renamed from: d */
    public void m15167d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        this.f12997d = f7;
        this.f12994a = f11;
        this.f12995b = false;
        this.f13000g = f6;
        this.f12998e = f8;
        this.f12996c = f10;
        this.f13002i = f9;
        this.f13003j = f12;
        this.f13004k = i6;
        this.f12999f = 0.0f;
    }

    @Override // p085m.InterfaceC2955m
    public float getInterpolation(float f6) {
        m15164c(f6 - this.f12999f);
        this.f12999f = f6;
        return this.f13000g;
    }
}
