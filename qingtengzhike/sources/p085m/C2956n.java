package p085m;

/* renamed from: m.n */
/* loaded from: classes.dex */
public class C2956n implements InterfaceC2955m {

    /* renamed from: a */
    private float f13006a;

    /* renamed from: b */
    private float f13007b;

    /* renamed from: c */
    private float f13008c;

    /* renamed from: d */
    private float f13009d;

    /* renamed from: e */
    private float f13010e;

    /* renamed from: f */
    private float f13011f;

    /* renamed from: g */
    private float f13012g;

    /* renamed from: h */
    private float f13013h;

    /* renamed from: i */
    private float f13014i;

    /* renamed from: j */
    private int f13015j;

    /* renamed from: k */
    private String f13016k;

    /* renamed from: m */
    private float f13018m;

    /* renamed from: n */
    private float f13019n;

    /* renamed from: l */
    private boolean f13017l = false;

    /* renamed from: o */
    private boolean f13020o = false;

    /* renamed from: c */
    private float m15169c(float f6) {
        this.f13020o = false;
        float f7 = this.f13009d;
        if (f6 <= f7) {
            float f8 = this.f13006a;
            return (f8 * f6) + ((((this.f13007b - f8) * f6) * f6) / (f7 * 2.0f));
        }
        int i6 = this.f13015j;
        if (i6 == 1) {
            return this.f13012g;
        }
        float f9 = f6 - f7;
        float f10 = this.f13010e;
        if (f9 < f10) {
            float f11 = this.f13012g;
            float f12 = this.f13007b;
            return f11 + (f12 * f9) + ((((this.f13008c - f12) * f9) * f9) / (f10 * 2.0f));
        }
        if (i6 == 2) {
            return this.f13013h;
        }
        float f13 = f9 - f10;
        float f14 = this.f13011f;
        if (f13 > f14) {
            this.f13020o = true;
            return this.f13014i;
        }
        float f15 = this.f13013h;
        float f16 = this.f13008c;
        return (f15 + (f16 * f13)) - (((f16 * f13) * f13) / (f14 * 2.0f));
    }

    /* renamed from: f */
    private void m15170f(float f6, float f7, float f8, float f9, float f10) {
        this.f13020o = false;
        if (f6 == 0.0f) {
            f6 = 1.0E-4f;
        }
        this.f13006a = f6;
        float f11 = f6 / f8;
        float f12 = (f11 * f6) / 2.0f;
        if (f6 < 0.0f) {
            float sqrt = (float) Math.sqrt((f7 - ((((-f6) / f8) * f6) / 2.0f)) * f8);
            if (sqrt < f9) {
                this.f13016k = "backward accelerate, decelerate";
                this.f13015j = 2;
                this.f13006a = f6;
                this.f13007b = sqrt;
                this.f13008c = 0.0f;
                float f13 = (sqrt - f6) / f8;
                this.f13009d = f13;
                this.f13010e = sqrt / f8;
                this.f13012g = ((f6 + sqrt) * f13) / 2.0f;
                this.f13013h = f7;
                this.f13014i = f7;
                return;
            }
            this.f13016k = "backward accelerate cruse decelerate";
            this.f13015j = 3;
            this.f13006a = f6;
            this.f13007b = f9;
            this.f13008c = f9;
            float f14 = (f9 - f6) / f8;
            this.f13009d = f14;
            float f15 = f9 / f8;
            this.f13011f = f15;
            float f16 = ((f6 + f9) * f14) / 2.0f;
            float f17 = (f15 * f9) / 2.0f;
            this.f13010e = ((f7 - f16) - f17) / f9;
            this.f13012g = f16;
            this.f13013h = f7 - f17;
            this.f13014i = f7;
            return;
        }
        if (f12 >= f7) {
            this.f13016k = "hard stop";
            this.f13015j = 1;
            this.f13006a = f6;
            this.f13007b = 0.0f;
            this.f13012g = f7;
            this.f13009d = (2.0f * f7) / f6;
            return;
        }
        float f18 = f7 - f12;
        float f19 = f18 / f6;
        if (f19 + f11 < f10) {
            this.f13016k = "cruse decelerate";
            this.f13015j = 2;
            this.f13006a = f6;
            this.f13007b = f6;
            this.f13008c = 0.0f;
            this.f13012g = f18;
            this.f13013h = f7;
            this.f13009d = f19;
            this.f13010e = f11;
            return;
        }
        float sqrt2 = (float) Math.sqrt((f8 * f7) + ((f6 * f6) / 2.0f));
        float f20 = (sqrt2 - f6) / f8;
        this.f13009d = f20;
        float f21 = sqrt2 / f8;
        this.f13010e = f21;
        if (sqrt2 < f9) {
            this.f13016k = "accelerate decelerate";
            this.f13015j = 2;
            this.f13006a = f6;
            this.f13007b = sqrt2;
            this.f13008c = 0.0f;
            this.f13009d = f20;
            this.f13010e = f21;
            this.f13012g = ((f6 + sqrt2) * f20) / 2.0f;
            this.f13013h = f7;
            return;
        }
        this.f13016k = "accelerate cruse decelerate";
        this.f13015j = 3;
        this.f13006a = f6;
        this.f13007b = f9;
        this.f13008c = f9;
        float f22 = (f9 - f6) / f8;
        this.f13009d = f22;
        float f23 = f9 / f8;
        this.f13011f = f23;
        float f24 = ((f6 + f9) * f22) / 2.0f;
        float f25 = (f23 * f9) / 2.0f;
        this.f13010e = ((f7 - f24) - f25) / f9;
        this.f13012g = f24;
        this.f13013h = f7 - f25;
        this.f13014i = f7;
    }

    @Override // p085m.InterfaceC2955m
    /* renamed from: a */
    public boolean mo15165a() {
        return mo15166b() < 1.0E-5f && Math.abs(this.f13014i - this.f13019n) < 1.0E-5f;
    }

    @Override // p085m.InterfaceC2955m
    /* renamed from: b */
    public float mo15166b() {
        return this.f13017l ? -m15172e(this.f13019n) : m15172e(this.f13019n);
    }

    /* renamed from: d */
    public void m15171d(float f6, float f7, float f8, float f9, float f10, float f11) {
        float f12;
        C2956n c2956n;
        float f13;
        this.f13020o = false;
        this.f13018m = f6;
        boolean z5 = f6 > f7;
        this.f13017l = z5;
        if (z5) {
            f13 = -f8;
            f12 = f6 - f7;
            c2956n = this;
        } else {
            f12 = f7 - f6;
            c2956n = this;
            f13 = f8;
        }
        c2956n.m15170f(f13, f12, f10, f11, f9);
    }

    /* renamed from: e */
    public float m15172e(float f6) {
        float f7 = this.f13009d;
        if (f6 <= f7) {
            float f8 = this.f13006a;
            return f8 + (((this.f13007b - f8) * f6) / f7);
        }
        int i6 = this.f13015j;
        if (i6 == 1) {
            return 0.0f;
        }
        float f9 = f6 - f7;
        float f10 = this.f13010e;
        if (f9 < f10) {
            float f11 = this.f13007b;
            return f11 + (((this.f13008c - f11) * f9) / f10);
        }
        if (i6 == 2) {
            return this.f13013h;
        }
        float f12 = f9 - f10;
        float f13 = this.f13011f;
        if (f12 >= f13) {
            return this.f13014i;
        }
        float f14 = this.f13008c;
        return f14 - ((f12 * f14) / f13);
    }

    @Override // p085m.InterfaceC2955m
    public float getInterpolation(float f6) {
        float m15169c = m15169c(f6);
        this.f13019n = f6;
        return this.f13017l ? this.f13018m - m15169c : this.f13018m + m15169c;
    }
}
