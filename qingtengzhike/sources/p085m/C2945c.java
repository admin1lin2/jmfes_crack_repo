package p085m;

import java.util.Arrays;

/* renamed from: m.c */
/* loaded from: classes.dex */
public class C2945c {

    /* renamed from: b */
    static C2945c f12930b = new C2945c();

    /* renamed from: c */
    public static String[] f12931c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a */
    String f12932a = "identity";

    /* renamed from: m.c$a */
    static class a extends C2945c {

        /* renamed from: h */
        private static double f12933h = 0.01d;

        /* renamed from: i */
        private static double f12934i = 1.0E-4d;

        /* renamed from: d */
        double f12935d;

        /* renamed from: e */
        double f12936e;

        /* renamed from: f */
        double f12937f;

        /* renamed from: g */
        double f12938g;

        a(String str) {
            this.f12932a = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f12935d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i6 = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i6);
            this.f12936e = Double.parseDouble(str.substring(i6, indexOf3).trim());
            int i7 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i7);
            this.f12937f = Double.parseDouble(str.substring(i7, indexOf4).trim());
            int i8 = indexOf4 + 1;
            this.f12938g = Double.parseDouble(str.substring(i8, str.indexOf(41, i8)).trim());
        }

        /* renamed from: d */
        private double m15126d(double d6) {
            double d7 = 1.0d - d6;
            double d8 = 3.0d * d7;
            return (this.f12935d * d7 * d8 * d6) + (this.f12937f * d8 * d6 * d6) + (d6 * d6 * d6);
        }

        /* renamed from: e */
        private double m15127e(double d6) {
            double d7 = 1.0d - d6;
            double d8 = 3.0d * d7;
            return (this.f12936e * d7 * d8 * d6) + (this.f12938g * d8 * d6 * d6) + (d6 * d6 * d6);
        }

        @Override // p085m.C2945c
        /* renamed from: a */
        public double mo15124a(double d6) {
            if (d6 <= 0.0d) {
                return 0.0d;
            }
            if (d6 >= 1.0d) {
                return 1.0d;
            }
            double d7 = 0.5d;
            double d8 = 0.5d;
            while (d7 > f12933h) {
                d7 *= 0.5d;
                d8 = m15126d(d8) < d6 ? d8 + d7 : d8 - d7;
            }
            double d9 = d8 - d7;
            double m15126d = m15126d(d9);
            double d10 = d8 + d7;
            double m15126d2 = m15126d(d10);
            double m15127e = m15127e(d9);
            return (((m15127e(d10) - m15127e) * (d6 - m15126d)) / (m15126d2 - m15126d)) + m15127e;
        }

        @Override // p085m.C2945c
        /* renamed from: b */
        public double mo15125b(double d6) {
            double d7 = 0.5d;
            double d8 = 0.5d;
            while (d7 > f12934i) {
                d7 *= 0.5d;
                d8 = m15126d(d8) < d6 ? d8 + d7 : d8 - d7;
            }
            double d9 = d8 - d7;
            double d10 = d8 + d7;
            return (m15127e(d10) - m15127e(d9)) / (m15126d(d10) - m15126d(d9));
        }
    }

    /* renamed from: c */
    public static C2945c m15123c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new C2954l(str);
        }
        if (str.startsWith("Schlick")) {
            return new C2951i(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f12931c));
                return f12930b;
        }
    }

    /* renamed from: a */
    public double mo15124a(double d6) {
        return d6;
    }

    /* renamed from: b */
    public double mo15125b(double d6) {
        return 1.0d;
    }

    public String toString() {
        return this.f12932a;
    }
}
