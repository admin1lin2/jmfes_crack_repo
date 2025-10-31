package p085m;

/* renamed from: m.i */
/* loaded from: classes.dex */
public class C2951i extends C2945c {

    /* renamed from: d */
    double f12987d;

    /* renamed from: e */
    double f12988e;

    C2951i(String str) {
        this.f12932a = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f12987d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i6 = indexOf2 + 1;
        this.f12988e = Double.parseDouble(str.substring(i6, str.indexOf(44, i6)).trim());
    }

    /* renamed from: d */
    private double m15154d(double d6) {
        double d7 = this.f12988e;
        if (d6 < d7) {
            double d8 = this.f12987d;
            return ((d8 * d7) * d7) / ((((d7 - d6) * d8) + d6) * ((d8 * (d7 - d6)) + d6));
        }
        double d9 = this.f12987d;
        return (((d7 - 1.0d) * d9) * (d7 - 1.0d)) / (((((-d9) * (d7 - d6)) - d6) + 1.0d) * ((((-d9) * (d7 - d6)) - d6) + 1.0d));
    }

    /* renamed from: e */
    private double m15155e(double d6) {
        double d7 = this.f12988e;
        return d6 < d7 ? (d7 * d6) / (d6 + (this.f12987d * (d7 - d6))) : ((1.0d - d7) * (d6 - 1.0d)) / ((1.0d - d6) - (this.f12987d * (d7 - d6)));
    }

    @Override // p085m.C2945c
    /* renamed from: a */
    public double mo15124a(double d6) {
        return m15155e(d6);
    }

    @Override // p085m.C2945c
    /* renamed from: b */
    public double mo15125b(double d6) {
        return m15154d(d6);
    }
}
