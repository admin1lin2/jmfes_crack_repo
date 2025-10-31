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
import p085m.AbstractC2952j;

/* renamed from: q.d */
/* loaded from: classes.dex */
public abstract class AbstractC3272d extends AbstractC2952j {

    /* renamed from: q.d$a */
    static class a extends AbstractC3272d {
        a() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setAlpha(m15156a(f6));
        }
    }

    /* renamed from: q.d$b */
    public static class b extends AbstractC3272d {

        /* renamed from: f */
        String f14077f;

        /* renamed from: g */
        SparseArray<ConstraintAttribute> f14078g;

        /* renamed from: h */
        float[] f14079h;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f14077f = str.split(",")[1];
            this.f14078g = sparseArray;
        }

        @Override // p085m.AbstractC2952j
        /* renamed from: c */
        public void mo15158c(int i6, float f6) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // p085m.AbstractC2952j
        /* renamed from: e */
        public void mo15160e(int i6) {
            int size = this.f14078g.size();
            int m2553h = this.f14078g.valueAt(0).m2553h();
            double[] dArr = new double[size];
            this.f14079h = new float[m2553h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, m2553h);
            for (int i7 = 0; i7 < size; i7++) {
                int keyAt = this.f14078g.keyAt(i7);
                ConstraintAttribute valueAt = this.f14078g.valueAt(i7);
                dArr[i7] = keyAt * 0.01d;
                valueAt.m2551f(this.f14079h);
                int i8 = 0;
                while (true) {
                    if (i8 < this.f14079h.length) {
                        dArr2[i7][i8] = r6[i8];
                        i8++;
                    }
                }
            }
            this.f12989a = AbstractC2944b.m15121a(i6, dArr, dArr2);
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            this.f12989a.mo15106e(f6, this.f14079h);
            C3269a.m16531b(this.f14078g.valueAt(0), view, this.f14079h);
        }

        /* renamed from: i */
        public void m16541i(int i6, ConstraintAttribute constraintAttribute) {
            this.f14078g.append(i6, constraintAttribute);
        }
    }

    /* renamed from: q.d$c */
    static class c extends AbstractC3272d {
        c() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setElevation(m15156a(f6));
        }
    }

    /* renamed from: q.d$d */
    public static class d extends AbstractC3272d {
        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
        }

        /* renamed from: i */
        public void m16542i(View view, float f6, double d6, double d7) {
            view.setRotation(m15156a(f6) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
        }
    }

    /* renamed from: q.d$e */
    static class e extends AbstractC3272d {
        e() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setPivotX(m15156a(f6));
        }
    }

    /* renamed from: q.d$f */
    static class f extends AbstractC3272d {
        f() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setPivotY(m15156a(f6));
        }
    }

    /* renamed from: q.d$g */
    static class g extends AbstractC3272d {

        /* renamed from: f */
        boolean f14080f = false;

        g() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m15156a(f6));
                return;
            }
            if (this.f14080f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f14080f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m15156a(f6)));
                } catch (IllegalAccessException | InvocationTargetException e6) {
                    Log.e("ViewSpline", "unable to setProgress", e6);
                }
            }
        }
    }

    /* renamed from: q.d$h */
    static class h extends AbstractC3272d {
        h() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setRotation(m15156a(f6));
        }
    }

    /* renamed from: q.d$i */
    static class i extends AbstractC3272d {
        i() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setRotationX(m15156a(f6));
        }
    }

    /* renamed from: q.d$j */
    static class j extends AbstractC3272d {
        j() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setRotationY(m15156a(f6));
        }
    }

    /* renamed from: q.d$k */
    static class k extends AbstractC3272d {
        k() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setScaleX(m15156a(f6));
        }
    }

    /* renamed from: q.d$l */
    static class l extends AbstractC3272d {
        l() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setScaleY(m15156a(f6));
        }
    }

    /* renamed from: q.d$m */
    static class m extends AbstractC3272d {
        m() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setTranslationX(m15156a(f6));
        }
    }

    /* renamed from: q.d$n */
    static class n extends AbstractC3272d {
        n() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setTranslationY(m15156a(f6));
        }
    }

    /* renamed from: q.d$o */
    static class o extends AbstractC3272d {
        o() {
        }

        @Override // p113q.AbstractC3272d
        /* renamed from: h */
        public void mo16540h(View view, float f6) {
            view.setTranslationZ(m15156a(f6));
        }
    }

    /* renamed from: f */
    public static AbstractC3272d m16538f(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: g */
    public static AbstractC3272d m16539g(String str) {
        str.hashCode();
        switch (str) {
        }
        return new a();
    }

    /* renamed from: h */
    public abstract void mo16540h(View view, float f6);
}
