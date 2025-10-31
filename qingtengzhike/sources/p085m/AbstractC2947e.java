package p085m;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: m.e */
/* loaded from: classes.dex */
public abstract class AbstractC2947e {

    /* renamed from: a */
    private AbstractC2944b f12940a;

    /* renamed from: b */
    private b f12941b;

    /* renamed from: c */
    private String f12942c;

    /* renamed from: d */
    private int f12943d = 0;

    /* renamed from: e */
    private String f12944e = null;

    /* renamed from: f */
    public int f12945f = 0;

    /* renamed from: g */
    ArrayList<c> f12946g = new ArrayList<>();

    /* renamed from: m.e$a */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f12964a, cVar2.f12964a);
        }
    }

    /* renamed from: m.e$b */
    static class b {

        /* renamed from: a */
        private final int f12948a;

        /* renamed from: b */
        C2950h f12949b;

        /* renamed from: c */
        private final int f12950c;

        /* renamed from: d */
        private final int f12951d;

        /* renamed from: e */
        private final int f12952e;

        /* renamed from: f */
        float[] f12953f;

        /* renamed from: g */
        double[] f12954g;

        /* renamed from: h */
        float[] f12955h;

        /* renamed from: i */
        float[] f12956i;

        /* renamed from: j */
        float[] f12957j;

        /* renamed from: k */
        float[] f12958k;

        /* renamed from: l */
        int f12959l;

        /* renamed from: m */
        AbstractC2944b f12960m;

        /* renamed from: n */
        double[] f12961n;

        /* renamed from: o */
        double[] f12962o;

        /* renamed from: p */
        float f12963p;

        b(int i6, String str, int i7, int i8) {
            C2950h c2950h = new C2950h();
            this.f12949b = c2950h;
            this.f12950c = 0;
            this.f12951d = 1;
            this.f12952e = 2;
            this.f12959l = i6;
            this.f12948a = i7;
            c2950h.m15153g(i6, str);
            this.f12953f = new float[i8];
            this.f12954g = new double[i8];
            this.f12955h = new float[i8];
            this.f12956i = new float[i8];
            this.f12957j = new float[i8];
            this.f12958k = new float[i8];
        }

        /* renamed from: a */
        public double m15139a(float f6) {
            AbstractC2944b abstractC2944b = this.f12960m;
            if (abstractC2944b != null) {
                double d6 = f6;
                abstractC2944b.mo15108g(d6, this.f12962o);
                this.f12960m.mo15105d(d6, this.f12961n);
            } else {
                double[] dArr = this.f12962o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d7 = f6;
            double m15151e = this.f12949b.m15151e(d7, this.f12961n[1]);
            double m15150d = this.f12949b.m15150d(d7, this.f12961n[1], this.f12962o[1]);
            double[] dArr2 = this.f12962o;
            return dArr2[0] + (m15151e * dArr2[2]) + (m15150d * this.f12961n[2]);
        }

        /* renamed from: b */
        public double m15140b(float f6) {
            AbstractC2944b abstractC2944b = this.f12960m;
            if (abstractC2944b != null) {
                abstractC2944b.mo15105d(f6, this.f12961n);
            } else {
                double[] dArr = this.f12961n;
                dArr[0] = this.f12956i[0];
                dArr[1] = this.f12957j[0];
                dArr[2] = this.f12953f[0];
            }
            double[] dArr2 = this.f12961n;
            return dArr2[0] + (this.f12949b.m15151e(f6, dArr2[1]) * this.f12961n[2]);
        }

        /* renamed from: c */
        public void m15141c(int i6, int i7, float f6, float f7, float f8, float f9) {
            this.f12954g[i6] = i7 / 100.0d;
            this.f12955h[i6] = f6;
            this.f12956i[i6] = f7;
            this.f12957j[i6] = f8;
            this.f12953f[i6] = f9;
        }

        /* renamed from: d */
        public void m15142d(float f6) {
            this.f12963p = f6;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f12954g.length, 3);
            float[] fArr = this.f12953f;
            this.f12961n = new double[fArr.length + 2];
            this.f12962o = new double[fArr.length + 2];
            if (this.f12954g[0] > 0.0d) {
                this.f12949b.m15147a(0.0d, this.f12955h[0]);
            }
            double[] dArr2 = this.f12954g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f12949b.m15147a(1.0d, this.f12955h[length]);
            }
            for (int i6 = 0; i6 < dArr.length; i6++) {
                double[] dArr3 = dArr[i6];
                dArr3[0] = this.f12956i[i6];
                dArr3[1] = this.f12957j[i6];
                dArr3[2] = this.f12953f[i6];
                this.f12949b.m15147a(this.f12954g[i6], this.f12955h[i6]);
            }
            this.f12949b.m15152f();
            double[] dArr4 = this.f12954g;
            this.f12960m = dArr4.length > 1 ? AbstractC2944b.m15121a(0, dArr4, dArr) : null;
        }
    }

    /* renamed from: m.e$c */
    static class c {

        /* renamed from: a */
        int f12964a;

        /* renamed from: b */
        float f12965b;

        /* renamed from: c */
        float f12966c;

        /* renamed from: d */
        float f12967d;

        /* renamed from: e */
        float f12968e;

        public c(int i6, float f6, float f7, float f8, float f9) {
            this.f12964a = i6;
            this.f12965b = f9;
            this.f12966c = f7;
            this.f12967d = f6;
            this.f12968e = f8;
        }
    }

    /* renamed from: a */
    public float m15130a(float f6) {
        return (float) this.f12941b.m15140b(f6);
    }

    /* renamed from: b */
    public float m15131b(float f6) {
        return (float) this.f12941b.m15139a(f6);
    }

    /* renamed from: c */
    protected void mo15132c(Object obj) {
    }

    /* renamed from: d */
    public void m15133d(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9) {
        this.f12946g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f12945f = i8;
        }
        this.f12943d = i7;
        this.f12944e = str;
    }

    /* renamed from: e */
    public void m15134e(int i6, int i7, String str, int i8, float f6, float f7, float f8, float f9, Object obj) {
        this.f12946g.add(new c(i6, f6, f7, f8, f9));
        if (i8 != -1) {
            this.f12945f = i8;
        }
        this.f12943d = i7;
        mo15132c(obj);
        this.f12944e = str;
    }

    /* renamed from: f */
    public void m15135f(String str) {
        this.f12942c = str;
    }

    /* renamed from: g */
    public void m15136g(float f6) {
        int size = this.f12946g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f12946g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f12941b = new b(this.f12943d, this.f12944e, this.f12945f, size);
        Iterator<c> it = this.f12946g.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            c next = it.next();
            float f7 = next.f12967d;
            dArr[i6] = f7 * 0.01d;
            double[] dArr3 = dArr2[i6];
            float f8 = next.f12965b;
            dArr3[0] = f8;
            float f9 = next.f12966c;
            dArr3[1] = f9;
            float f10 = next.f12968e;
            dArr3[2] = f10;
            this.f12941b.m15141c(i6, next.f12964a, f7, f9, f10, f8);
            i6++;
            dArr2 = dArr2;
        }
        this.f12941b.m15142d(f6);
        this.f12940a = AbstractC2944b.m15121a(0, dArr, dArr2);
    }

    /* renamed from: h */
    public boolean m15137h() {
        return this.f12945f == 1;
    }

    public String toString() {
        String str = this.f12942c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<c> it = this.f12946g.iterator();
        while (it.hasNext()) {
            str = str + "[" + it.next().f12964a + " , " + decimalFormat.format(r3.f12965b) + "] ";
        }
        return str;
    }
}
