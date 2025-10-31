package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.C0664b1;

/* renamed from: androidx.core.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0801a implements View.OnTouchListener {

    /* renamed from: v */
    private static final int f3545v = ViewConfiguration.getTapTimeout();

    /* renamed from: g */
    final View f3548g;

    /* renamed from: h */
    private Runnable f3549h;

    /* renamed from: k */
    private int f3552k;

    /* renamed from: l */
    private int f3553l;

    /* renamed from: p */
    private boolean f3557p;

    /* renamed from: q */
    boolean f3558q;

    /* renamed from: r */
    boolean f3559r;

    /* renamed from: s */
    boolean f3560s;

    /* renamed from: t */
    private boolean f3561t;

    /* renamed from: u */
    private boolean f3562u;

    /* renamed from: c */
    final a f3546c = new a();

    /* renamed from: f */
    private final Interpolator f3547f = new AccelerateInterpolator();

    /* renamed from: i */
    private float[] f3550i = {0.0f, 0.0f};

    /* renamed from: j */
    private float[] f3551j = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: m */
    private float[] f3554m = {0.0f, 0.0f};

    /* renamed from: n */
    private float[] f3555n = {0.0f, 0.0f};

    /* renamed from: o */
    private float[] f3556o = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a */
    private static class a {

        /* renamed from: a */
        private int f3563a;

        /* renamed from: b */
        private int f3564b;

        /* renamed from: c */
        private float f3565c;

        /* renamed from: d */
        private float f3566d;

        /* renamed from: j */
        private float f3572j;

        /* renamed from: k */
        private int f3573k;

        /* renamed from: e */
        private long f3567e = Long.MIN_VALUE;

        /* renamed from: i */
        private long f3571i = -1;

        /* renamed from: f */
        private long f3568f = 0;

        /* renamed from: g */
        private int f3569g = 0;

        /* renamed from: h */
        private int f3570h = 0;

        a() {
        }

        /* renamed from: e */
        private float m4195e(long j6) {
            if (j6 < this.f3567e) {
                return 0.0f;
            }
            long j7 = this.f3571i;
            if (j7 < 0 || j6 < j7) {
                return AbstractViewOnTouchListenerC0801a.m4174e((j6 - r0) / this.f3563a, 0.0f, 1.0f) * 0.5f;
            }
            float f6 = this.f3572j;
            return (1.0f - f6) + (f6 * AbstractViewOnTouchListenerC0801a.m4174e((j6 - j7) / this.f3573k, 0.0f, 1.0f));
        }

        /* renamed from: g */
        private float m4196g(float f6) {
            return ((-4.0f) * f6 * f6) + (f6 * 4.0f);
        }

        /* renamed from: a */
        public void m4197a() {
            if (this.f3568f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float m4196g = m4196g(m4195e(currentAnimationTimeMillis));
            long j6 = currentAnimationTimeMillis - this.f3568f;
            this.f3568f = currentAnimationTimeMillis;
            float f6 = j6 * m4196g;
            this.f3569g = (int) (this.f3565c * f6);
            this.f3570h = (int) (f6 * this.f3566d);
        }

        /* renamed from: b */
        public int m4198b() {
            return this.f3569g;
        }

        /* renamed from: c */
        public int m4199c() {
            return this.f3570h;
        }

        /* renamed from: d */
        public int m4200d() {
            float f6 = this.f3565c;
            return (int) (f6 / Math.abs(f6));
        }

        /* renamed from: f */
        public int m4201f() {
            float f6 = this.f3566d;
            return (int) (f6 / Math.abs(f6));
        }

        /* renamed from: h */
        public boolean m4202h() {
            return this.f3571i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3571i + ((long) this.f3573k);
        }

        /* renamed from: i */
        public void m4203i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3573k = AbstractViewOnTouchListenerC0801a.m4175f((int) (currentAnimationTimeMillis - this.f3567e), 0, this.f3564b);
            this.f3572j = m4195e(currentAnimationTimeMillis);
            this.f3571i = currentAnimationTimeMillis;
        }

        /* renamed from: j */
        public void m4204j(int i6) {
            this.f3564b = i6;
        }

        /* renamed from: k */
        public void m4205k(int i6) {
            this.f3563a = i6;
        }

        /* renamed from: l */
        public void m4206l(float f6, float f7) {
            this.f3565c = f6;
            this.f3566d = f7;
        }

        /* renamed from: m */
        public void m4207m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3567e = currentAnimationTimeMillis;
            this.f3571i = -1L;
            this.f3568f = currentAnimationTimeMillis;
            this.f3572j = 0.5f;
            this.f3569g = 0;
            this.f3570h = 0;
        }
    }

    /* renamed from: androidx.core.widget.a$b */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0801a abstractViewOnTouchListenerC0801a = AbstractViewOnTouchListenerC0801a.this;
            if (abstractViewOnTouchListenerC0801a.f3560s) {
                if (abstractViewOnTouchListenerC0801a.f3558q) {
                    abstractViewOnTouchListenerC0801a.f3558q = false;
                    abstractViewOnTouchListenerC0801a.f3546c.m4207m();
                }
                a aVar = AbstractViewOnTouchListenerC0801a.this.f3546c;
                if (aVar.m4202h() || !AbstractViewOnTouchListenerC0801a.this.m4194u()) {
                    AbstractViewOnTouchListenerC0801a.this.f3560s = false;
                    return;
                }
                AbstractViewOnTouchListenerC0801a abstractViewOnTouchListenerC0801a2 = AbstractViewOnTouchListenerC0801a.this;
                if (abstractViewOnTouchListenerC0801a2.f3559r) {
                    abstractViewOnTouchListenerC0801a2.f3559r = false;
                    abstractViewOnTouchListenerC0801a2.m4182c();
                }
                aVar.m4197a();
                AbstractViewOnTouchListenerC0801a.this.mo4183j(aVar.m4198b(), aVar.m4199c());
                C0664b1.m3622m0(AbstractViewOnTouchListenerC0801a.this.f3548g, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC0801a(View view) {
        this.f3548g = view;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = (int) ((1575.0f * f6) + 0.5f);
        m4188o(f7, f7);
        float f8 = (int) ((f6 * 315.0f) + 0.5f);
        m4189p(f8, f8);
        m4185l(1);
        m4187n(Float.MAX_VALUE, Float.MAX_VALUE);
        m4192s(0.2f, 0.2f);
        m4193t(1.0f, 1.0f);
        m4184k(f3545v);
        m4191r(500);
        m4190q(500);
    }

    /* renamed from: d */
    private float m4173d(int i6, float f6, float f7, float f8) {
        float m4177h = m4177h(this.f3550i[i6], f7, this.f3551j[i6], f6);
        if (m4177h == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f3554m[i6];
        float f10 = this.f3555n[i6];
        float f11 = this.f3556o[i6];
        float f12 = f9 * f8;
        return m4177h > 0.0f ? m4174e(m4177h * f12, f10, f11) : -m4174e((-m4177h) * f12, f10, f11);
    }

    /* renamed from: e */
    static float m4174e(float f6, float f7, float f8) {
        return f6 > f8 ? f8 : f6 < f7 ? f7 : f6;
    }

    /* renamed from: f */
    static int m4175f(int i6, int i7, int i8) {
        return i6 > i8 ? i8 : i6 < i7 ? i7 : i6;
    }

    /* renamed from: g */
    private float m4176g(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        int i6 = this.f3552k;
        if (i6 == 0 || i6 == 1) {
            if (f6 < f7) {
                if (f6 >= 0.0f) {
                    return 1.0f - (f6 / f7);
                }
                if (this.f3560s && i6 == 1) {
                    return 1.0f;
                }
            }
        } else if (i6 == 2 && f6 < 0.0f) {
            return f6 / (-f7);
        }
        return 0.0f;
    }

    /* renamed from: h */
    private float m4177h(float f6, float f7, float f8, float f9) {
        float interpolation;
        float m4174e = m4174e(f6 * f7, 0.0f, f8);
        float m4176g = m4176g(f7 - f9, m4174e) - m4176g(f9, m4174e);
        if (m4176g < 0.0f) {
            interpolation = -this.f3547f.getInterpolation(-m4176g);
        } else {
            if (m4176g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f3547f.getInterpolation(m4176g);
        }
        return m4174e(interpolation, -1.0f, 1.0f);
    }

    /* renamed from: i */
    private void m4178i() {
        if (this.f3558q) {
            this.f3560s = false;
        } else {
            this.f3546c.m4203i();
        }
    }

    /* renamed from: v */
    private void m4179v() {
        int i6;
        if (this.f3549h == null) {
            this.f3549h = new b();
        }
        this.f3560s = true;
        this.f3558q = true;
        if (this.f3557p || (i6 = this.f3553l) <= 0) {
            this.f3549h.run();
        } else {
            C0664b1.m3624n0(this.f3548g, this.f3549h, i6);
        }
        this.f3557p = true;
    }

    /* renamed from: a */
    public abstract boolean mo4180a(int i6);

    /* renamed from: b */
    public abstract boolean mo4181b(int i6);

    /* renamed from: c */
    void m4182c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3548g.onTouchEvent(obtain);
        obtain.recycle();
    }

    /* renamed from: j */
    public abstract void mo4183j(int i6, int i7);

    /* renamed from: k */
    public AbstractViewOnTouchListenerC0801a m4184k(int i6) {
        this.f3553l = i6;
        return this;
    }

    /* renamed from: l */
    public AbstractViewOnTouchListenerC0801a m4185l(int i6) {
        this.f3552k = i6;
        return this;
    }

    /* renamed from: m */
    public AbstractViewOnTouchListenerC0801a m4186m(boolean z5) {
        if (this.f3561t && !z5) {
            m4178i();
        }
        this.f3561t = z5;
        return this;
    }

    /* renamed from: n */
    public AbstractViewOnTouchListenerC0801a m4187n(float f6, float f7) {
        float[] fArr = this.f3551j;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    /* renamed from: o */
    public AbstractViewOnTouchListenerC0801a m4188o(float f6, float f7) {
        float[] fArr = this.f3556o;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f3561t
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m4178i()
            goto L58
        L1a:
            r5.f3559r = r2
            r5.f3557p = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f3548g
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m4173d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f3548g
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m4173d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f3546c
            r7.m4206l(r0, r6)
            boolean r6 = r5.f3560s
            if (r6 != 0) goto L58
            boolean r6 = r5.m4194u()
            if (r6 == 0) goto L58
            r5.m4179v()
        L58:
            boolean r6 = r5.f3562u
            if (r6 == 0) goto L61
            boolean r6 = r5.f3560s
            if (r6 == 0) goto L61
            r1 = 1
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AbstractViewOnTouchListenerC0801a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public AbstractViewOnTouchListenerC0801a m4189p(float f6, float f7) {
        float[] fArr = this.f3555n;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* renamed from: q */
    public AbstractViewOnTouchListenerC0801a m4190q(int i6) {
        this.f3546c.m4204j(i6);
        return this;
    }

    /* renamed from: r */
    public AbstractViewOnTouchListenerC0801a m4191r(int i6) {
        this.f3546c.m4205k(i6);
        return this;
    }

    /* renamed from: s */
    public AbstractViewOnTouchListenerC0801a m4192s(float f6, float f7) {
        float[] fArr = this.f3550i;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    /* renamed from: t */
    public AbstractViewOnTouchListenerC0801a m4193t(float f6, float f7) {
        float[] fArr = this.f3554m;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* renamed from: u */
    boolean m4194u() {
        a aVar = this.f3546c;
        int m4201f = aVar.m4201f();
        int m4200d = aVar.m4200d();
        return (m4201f != 0 && mo4181b(m4201f)) || (m4200d != 0 && mo4180a(m4200d));
    }
}
