package p113q;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p085m.AbstractC2947e;

/* renamed from: q.c */
/* loaded from: classes.dex */
public abstract class AbstractC3271c extends AbstractC2947e {

    /* renamed from: q.c$a */
    static class a extends AbstractC3271c {
        a() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setAlpha(m15130a(f6));
        }
    }

    /* renamed from: q.c$b */
    static class b extends AbstractC3271c {

        /* renamed from: h */
        float[] f14074h = new float[1];

        /* renamed from: i */
        protected ConstraintAttribute f14075i;

        b() {
        }

        @Override // p085m.AbstractC2947e
        /* renamed from: c */
        protected void mo15132c(Object obj) {
            this.f14075i = (ConstraintAttribute) obj;
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            this.f14074h[0] = m15130a(f6);
            C3269a.m16531b(this.f14075i, view, this.f14074h);
        }
    }

    /* renamed from: q.c$c */
    static class c extends AbstractC3271c {
        c() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setElevation(m15130a(f6));
        }
    }

    /* renamed from: q.c$d */
    public static class d extends AbstractC3271c {
        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
        }

        /* renamed from: k */
        public void m16537k(View view, float f6, double d6, double d7) {
            view.setRotation(m15130a(f6) + ((float) Math.toDegrees(Math.atan2(d7, d6))));
        }
    }

    /* renamed from: q.c$e */
    static class e extends AbstractC3271c {

        /* renamed from: h */
        boolean f14076h = false;

        e() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m15130a(f6));
                return;
            }
            if (this.f14076h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f14076h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m15130a(f6)));
                } catch (IllegalAccessException | InvocationTargetException e6) {
                    Log.e("ViewOscillator", "unable to setProgress", e6);
                }
            }
        }
    }

    /* renamed from: q.c$f */
    static class f extends AbstractC3271c {
        f() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setRotation(m15130a(f6));
        }
    }

    /* renamed from: q.c$g */
    static class g extends AbstractC3271c {
        g() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setRotationX(m15130a(f6));
        }
    }

    /* renamed from: q.c$h */
    static class h extends AbstractC3271c {
        h() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setRotationY(m15130a(f6));
        }
    }

    /* renamed from: q.c$i */
    static class i extends AbstractC3271c {
        i() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setScaleX(m15130a(f6));
        }
    }

    /* renamed from: q.c$j */
    static class j extends AbstractC3271c {
        j() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setScaleY(m15130a(f6));
        }
    }

    /* renamed from: q.c$k */
    static class k extends AbstractC3271c {
        k() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setTranslationX(m15130a(f6));
        }
    }

    /* renamed from: q.c$l */
    static class l extends AbstractC3271c {
        l() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setTranslationY(m15130a(f6));
        }
    }

    /* renamed from: q.c$m */
    static class m extends AbstractC3271c {
        m() {
        }

        @Override // p113q.AbstractC3271c
        /* renamed from: j */
        public void mo16536j(View view, float f6) {
            view.setTranslationZ(m15130a(f6));
        }
    }

    /* renamed from: i */
    public static AbstractC3271c m16535i(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    /* renamed from: j */
    public abstract void mo16536j(View view, float f6);
}
