package p001a0;

import p001a0.AbstractC0003b;

/* renamed from: a0.e */
/* loaded from: classes.dex */
public final class C0006e {

    /* renamed from: a */
    double f46a;

    /* renamed from: b */
    double f47b;

    /* renamed from: c */
    private boolean f48c;

    /* renamed from: d */
    private double f49d;

    /* renamed from: e */
    private double f50e;

    /* renamed from: f */
    private double f51f;

    /* renamed from: g */
    private double f52g;

    /* renamed from: h */
    private double f53h;

    /* renamed from: i */
    private double f54i;

    /* renamed from: j */
    private final AbstractC0003b.o f55j;

    public C0006e() {
        this.f46a = Math.sqrt(1500.0d);
        this.f47b = 0.5d;
        this.f48c = false;
        this.f54i = Double.MAX_VALUE;
        this.f55j = new AbstractC0003b.o();
    }

    public C0006e(float f6) {
        this.f46a = Math.sqrt(1500.0d);
        this.f47b = 0.5d;
        this.f48c = false;
        this.f54i = Double.MAX_VALUE;
        this.f55j = new AbstractC0003b.o();
        this.f54i = f6;
    }

    /* renamed from: b */
    private void m62b() {
        if (this.f48c) {
            return;
        }
        if (this.f54i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d6 = this.f47b;
        if (d6 > 1.0d) {
            double d7 = this.f46a;
            this.f51f = ((-d6) * d7) + (d7 * Math.sqrt((d6 * d6) - 1.0d));
            double d8 = this.f47b;
            double d9 = this.f46a;
            this.f52g = ((-d8) * d9) - (d9 * Math.sqrt((d8 * d8) - 1.0d));
        } else if (d6 >= 0.0d && d6 < 1.0d) {
            this.f53h = this.f46a * Math.sqrt(1.0d - (d6 * d6));
        }
        this.f48c = true;
    }

    /* renamed from: a */
    public float m63a() {
        return (float) this.f54i;
    }

    /* renamed from: c */
    public boolean m64c(float f6, float f7) {
        return ((double) Math.abs(f7)) < this.f50e && ((double) Math.abs(f6 - m63a())) < this.f49d;
    }

    /* renamed from: d */
    public C0006e m65d(float f6) {
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f47b = f6;
        this.f48c = false;
        return this;
    }

    /* renamed from: e */
    public C0006e m66e(float f6) {
        this.f54i = f6;
        return this;
    }

    /* renamed from: f */
    public C0006e m67f(float f6) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f46a = Math.sqrt(f6);
        this.f48c = false;
        return this;
    }

    /* renamed from: g */
    void m68g(double d6) {
        double abs = Math.abs(d6);
        this.f49d = abs;
        this.f50e = abs * 62.5d;
    }

    /* renamed from: h */
    AbstractC0003b.o m69h(double d6, double d7, long j6) {
        double cos;
        double d8;
        m62b();
        double d9 = j6 / 1000.0d;
        double d10 = d6 - this.f54i;
        double d11 = this.f47b;
        if (d11 > 1.0d) {
            double d12 = this.f52g;
            double d13 = this.f51f;
            double d14 = d10 - (((d12 * d10) - d7) / (d12 - d13));
            double d15 = ((d10 * d12) - d7) / (d12 - d13);
            d8 = (Math.pow(2.718281828459045d, d12 * d9) * d14) + (Math.pow(2.718281828459045d, this.f51f * d9) * d15);
            double d16 = this.f52g;
            double pow = d14 * d16 * Math.pow(2.718281828459045d, d16 * d9);
            double d17 = this.f51f;
            cos = pow + (d15 * d17 * Math.pow(2.718281828459045d, d17 * d9));
        } else if (d11 == 1.0d) {
            double d18 = this.f46a;
            double d19 = d7 + (d18 * d10);
            double d20 = d10 + (d19 * d9);
            d8 = Math.pow(2.718281828459045d, (-d18) * d9) * d20;
            double pow2 = d20 * Math.pow(2.718281828459045d, (-this.f46a) * d9);
            double d21 = this.f46a;
            cos = (d19 * Math.pow(2.718281828459045d, (-d21) * d9)) + (pow2 * (-d21));
        } else {
            double d22 = 1.0d / this.f53h;
            double d23 = this.f46a;
            double d24 = d22 * ((d11 * d23 * d10) + d7);
            double pow3 = Math.pow(2.718281828459045d, (-d11) * d23 * d9) * ((Math.cos(this.f53h * d9) * d10) + (Math.sin(this.f53h * d9) * d24));
            double d25 = this.f46a;
            double d26 = this.f47b;
            double d27 = (-d25) * pow3 * d26;
            double pow4 = Math.pow(2.718281828459045d, (-d26) * d25 * d9);
            double d28 = this.f53h;
            double sin = (-d28) * d10 * Math.sin(d28 * d9);
            double d29 = this.f53h;
            cos = d27 + (pow4 * (sin + (d24 * d29 * Math.cos(d29 * d9))));
            d8 = pow3;
        }
        AbstractC0003b.o oVar = this.f55j;
        oVar.f40a = (float) (d8 + this.f54i);
        oVar.f41b = (float) cos;
        return oVar;
    }
}
