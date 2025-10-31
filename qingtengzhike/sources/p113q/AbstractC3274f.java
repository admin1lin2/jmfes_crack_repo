package p113q;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p085m.AbstractC2944b;
import p085m.AbstractC2957o;
import p085m.C2946d;

/* renamed from: q.f */
/* loaded from: classes.dex */
public abstract class AbstractC3274f extends AbstractC2957o {

    /* renamed from: q.f$a */
    static class a extends AbstractC3274f {
        a() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setAlpha(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$b */
    public static class b extends AbstractC3274f {

        /* renamed from: l */
        String f14086l;

        /* renamed from: m */
        SparseArray<ConstraintAttribute> f14087m;

        /* renamed from: n */
        SparseArray<float[]> f14088n = new SparseArray<>();

        /* renamed from: o */
        float[] f14089o;

        /* renamed from: p */
        float[] f14090p;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f14086l = str.split(",")[1];
            this.f14087m = sparseArray;
        }

        @Override // p085m.AbstractC2957o
        /* renamed from: b */
        public void mo15174b(int i6, float f6, float f7, int i7, float f8) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // p085m.AbstractC2957o
        /* renamed from: e */
        public void mo15177e(int i6) {
            int size = this.f14087m.size();
            int m2553h = this.f14087m.valueAt(0).m2553h();
            double[] dArr = new double[size];
            int i7 = m2553h + 2;
            this.f14089o = new float[i7];
            this.f14090p = new float[m2553h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i7);
            for (int i8 = 0; i8 < size; i8++) {
                int keyAt = this.f14087m.keyAt(i8);
                ConstraintAttribute valueAt = this.f14087m.valueAt(i8);
                float[] valueAt2 = this.f14088n.valueAt(i8);
                dArr[i8] = keyAt * 0.01d;
                valueAt.m2551f(this.f14089o);
                int i9 = 0;
                while (true) {
                    if (i9 < this.f14089o.length) {
                        dArr2[i8][i9] = r8[i9];
                        i9++;
                    }
                }
                double[] dArr3 = dArr2[i8];
                dArr3[m2553h] = valueAt2[0];
                dArr3[m2553h + 1] = valueAt2[1];
            }
            this.f13022a = AbstractC2944b.m15121a(i6, dArr, dArr2);
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            this.f13022a.mo15106e(f6, this.f14089o);
            float[] fArr = this.f14089o;
            float f7 = fArr[fArr.length - 2];
            float f8 = fArr[fArr.length - 1];
            long j7 = j6 - this.f13030i;
            if (Float.isNaN(this.f13031j)) {
                float m15128a = c2946d.m15128a(view, this.f14086l, 0);
                this.f13031j = m15128a;
                if (Float.isNaN(m15128a)) {
                    this.f13031j = 0.0f;
                }
            }
            float f9 = (float) ((this.f13031j + ((j7 * 1.0E-9d) * f7)) % 1.0d);
            this.f13031j = f9;
            this.f13030i = j6;
            float m15173a = m15173a(f9);
            this.f13029h = false;
            int i6 = 0;
            while (true) {
                float[] fArr2 = this.f14090p;
                if (i6 >= fArr2.length) {
                    break;
                }
                boolean z5 = this.f13029h;
                float f10 = this.f14089o[i6];
                this.f13029h = z5 | (((double) f10) != 0.0d);
                fArr2[i6] = (f10 * m15173a) + f8;
                i6++;
            }
            C3269a.m16531b(this.f14087m.valueAt(0), view, this.f14090p);
            if (f7 != 0.0f) {
                this.f13029h = true;
            }
            return this.f13029h;
        }

        /* renamed from: j */
        public void m16549j(int i6, ConstraintAttribute constraintAttribute, float f6, int i7, float f7) {
            this.f14087m.append(i6, constraintAttribute);
            this.f14088n.append(i6, new float[]{f6, f7});
            this.f13023b = Math.max(this.f13023b, i7);
        }
    }

    /* renamed from: q.f$c */
    static class c extends AbstractC3274f {
        c() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setElevation(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$d */
    public static class d extends AbstractC3274f {
        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            return this.f13029h;
        }

        /* renamed from: j */
        public boolean m16550j(View view, C2946d c2946d, float f6, long j6, double d6, double d7) {
            view.setRotation(m16547f(f6, j6, view, c2946d) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$e */
    static class e extends AbstractC3274f {

        /* renamed from: l */
        boolean f14091l = false;

        e() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m16547f(f6, j6, view, c2946d));
            } else {
                if (this.f14091l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f14091l = true;
                    method = null;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(m16547f(f6, j6, view, c2946d)));
                    } catch (IllegalAccessException | InvocationTargetException e6) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e6);
                    }
                }
            }
            return this.f13029h;
        }
    }

    /* renamed from: q.f$f */
    static class f extends AbstractC3274f {
        f() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setRotation(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$g */
    static class g extends AbstractC3274f {
        g() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setRotationX(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$h */
    static class h extends AbstractC3274f {
        h() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setRotationY(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$i */
    static class i extends AbstractC3274f {
        i() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setScaleX(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$j */
    static class j extends AbstractC3274f {
        j() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setScaleY(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$k */
    static class k extends AbstractC3274f {
        k() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setTranslationX(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$l */
    static class l extends AbstractC3274f {
        l() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setTranslationY(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: q.f$m */
    static class m extends AbstractC3274f {
        m() {
        }

        @Override // p113q.AbstractC3274f
        /* renamed from: i */
        public boolean mo16548i(View view, float f6, long j6, C2946d c2946d) {
            view.setTranslationZ(m16547f(f6, j6, view, c2946d));
            return this.f13029h;
        }
    }

    /* renamed from: g */
    public static AbstractC3274f m16545g(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: h */
    public static AbstractC3274f m16546h(String str, long j6) {
        AbstractC3274f gVar;
        str.hashCode();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new k();
                break;
            case "translationY":
                gVar = new l();
                break;
            case "translationZ":
                gVar = new m();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.m15175c(j6);
        return gVar;
    }

    /* renamed from: f */
    public float m16547f(float f6, long j6, View view, C2946d c2946d) {
        this.f13022a.mo15106e(f6, this.f13028g);
        float[] fArr = this.f13028g;
        float f7 = fArr[1];
        if (f7 == 0.0f) {
            this.f13029h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f13031j)) {
            float m15128a = c2946d.m15128a(view, this.f13027f, 0);
            this.f13031j = m15128a;
            if (Float.isNaN(m15128a)) {
                this.f13031j = 0.0f;
            }
        }
        float f8 = (float) ((this.f13031j + (((j6 - this.f13030i) * 1.0E-9d) * f7)) % 1.0d);
        this.f13031j = f8;
        c2946d.m15129b(view, this.f13027f, 0, f8);
        this.f13030i = j6;
        float f9 = this.f13028g[0];
        float m15173a = (m15173a(this.f13031j) * f9) + this.f13028g[2];
        this.f13029h = (f9 == 0.0f && f7 == 0.0f) ? false : true;
        return m15173a;
    }

    /* renamed from: i */
    public abstract boolean mo16548i(View view, float f6, long j6, C2946d c2946d);
}
