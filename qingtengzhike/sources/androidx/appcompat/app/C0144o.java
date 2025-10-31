package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.o */
/* loaded from: classes.dex */
class C0144o {

    /* renamed from: d */
    private static C0144o f494d;

    /* renamed from: a */
    public long f495a;

    /* renamed from: b */
    public long f496b;

    /* renamed from: c */
    public int f497c;

    C0144o() {
    }

    /* renamed from: b */
    static C0144o m512b() {
        if (f494d == null) {
            f494d = new C0144o();
        }
        return f494d;
    }

    /* renamed from: a */
    public void m513a(long j6, double d6, double d7) {
        double d8 = (0.01720197f * ((j6 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(d8) * 0.03341960161924362d) + d8 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double round = Math.round((r3 - 9.0E-4f) - r7) + 9.0E-4f + ((-d7) / 360.0d) + (Math.sin(d8) * 0.0053d) + (Math.sin(2.0d * sin) * (-0.0069d));
        double asin = Math.asin(Math.sin(sin) * Math.sin(0.4092797040939331d));
        double d9 = 0.01745329238474369d * d6;
        double sin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d9) * Math.sin(asin))) / (Math.cos(d9) * Math.cos(asin));
        if (sin2 >= 1.0d) {
            this.f497c = 1;
        } else {
            if (sin2 > -1.0d) {
                double acos = (float) (Math.acos(sin2) / 6.283185307179586d);
                this.f495a = Math.round((round + acos) * 8.64E7d) + 946728000000L;
                long round2 = Math.round((round - acos) * 8.64E7d) + 946728000000L;
                this.f496b = round2;
                if (round2 >= j6 || this.f495a <= j6) {
                    this.f497c = 1;
                    return;
                } else {
                    this.f497c = 0;
                    return;
                }
            }
            this.f497c = 0;
        }
        this.f495a = -1L;
        this.f496b = -1L;
    }
}
