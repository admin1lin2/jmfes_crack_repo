package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.util.C0622h;
import p051h0.C2489b;

/* renamed from: androidx.swiperefreshlayout.widget.b */
/* loaded from: classes.dex */
public class C1156b extends Drawable implements Animatable {

    /* renamed from: k */
    private static final Interpolator f5310k = new LinearInterpolator();

    /* renamed from: l */
    private static final Interpolator f5311l = new C2489b();

    /* renamed from: m */
    private static final int[] f5312m = {-16777216};

    /* renamed from: c */
    private final c f5313c;

    /* renamed from: f */
    private float f5314f;

    /* renamed from: g */
    private Resources f5315g;

    /* renamed from: h */
    private Animator f5316h;

    /* renamed from: i */
    float f5317i;

    /* renamed from: j */
    boolean f5318j;

    /* renamed from: androidx.swiperefreshlayout.widget.b$a */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ c f5319a;

        a(c cVar) {
            this.f5319a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C1156b.this.m6767n(floatValue, this.f5319a);
            C1156b.this.m6759b(floatValue, this.f5319a, false);
            C1156b.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$b */
    class b implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ c f5321a;

        b(c cVar) {
            this.f5321a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C1156b.this.m6759b(1.0f, this.f5321a, true);
            this.f5321a.m6768A();
            this.f5321a.m6780l();
            C1156b c1156b = C1156b.this;
            if (!c1156b.f5318j) {
                c1156b.f5317i += 1.0f;
                return;
            }
            c1156b.f5318j = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f5321a.m6792x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1156b.this.f5317i = 0.0f;
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$c */
    private static class c {

        /* renamed from: a */
        final RectF f5323a = new RectF();

        /* renamed from: b */
        final Paint f5324b;

        /* renamed from: c */
        final Paint f5325c;

        /* renamed from: d */
        final Paint f5326d;

        /* renamed from: e */
        float f5327e;

        /* renamed from: f */
        float f5328f;

        /* renamed from: g */
        float f5329g;

        /* renamed from: h */
        float f5330h;

        /* renamed from: i */
        int[] f5331i;

        /* renamed from: j */
        int f5332j;

        /* renamed from: k */
        float f5333k;

        /* renamed from: l */
        float f5334l;

        /* renamed from: m */
        float f5335m;

        /* renamed from: n */
        boolean f5336n;

        /* renamed from: o */
        Path f5337o;

        /* renamed from: p */
        float f5338p;

        /* renamed from: q */
        float f5339q;

        /* renamed from: r */
        int f5340r;

        /* renamed from: s */
        int f5341s;

        /* renamed from: t */
        int f5342t;

        /* renamed from: u */
        int f5343u;

        c() {
            Paint paint = new Paint();
            this.f5324b = paint;
            Paint paint2 = new Paint();
            this.f5325c = paint2;
            Paint paint3 = new Paint();
            this.f5326d = paint3;
            this.f5327e = 0.0f;
            this.f5328f = 0.0f;
            this.f5329g = 0.0f;
            this.f5330h = 5.0f;
            this.f5338p = 1.0f;
            this.f5342t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        void m6768A() {
            this.f5333k = this.f5327e;
            this.f5334l = this.f5328f;
            this.f5335m = this.f5329g;
        }

        /* renamed from: a */
        void m6769a(Canvas canvas, Rect rect) {
            RectF rectF = this.f5323a;
            float f6 = this.f5339q;
            float f7 = (this.f5330h / 2.0f) + f6;
            if (f6 <= 0.0f) {
                f7 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f5340r * this.f5338p) / 2.0f, this.f5330h / 2.0f);
            }
            rectF.set(rect.centerX() - f7, rect.centerY() - f7, rect.centerX() + f7, rect.centerY() + f7);
            float f8 = this.f5327e;
            float f9 = this.f5329g;
            float f10 = (f8 + f9) * 360.0f;
            float f11 = ((this.f5328f + f9) * 360.0f) - f10;
            this.f5324b.setColor(this.f5343u);
            this.f5324b.setAlpha(this.f5342t);
            float f12 = this.f5330h / 2.0f;
            rectF.inset(f12, f12);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f5326d);
            float f13 = -f12;
            rectF.inset(f13, f13);
            canvas.drawArc(rectF, f10, f11, false, this.f5324b);
            m6770b(canvas, f10, f11, rectF);
        }

        /* renamed from: b */
        void m6770b(Canvas canvas, float f6, float f7, RectF rectF) {
            if (this.f5336n) {
                Path path = this.f5337o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f5337o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f8 = (this.f5340r * this.f5338p) / 2.0f;
                this.f5337o.moveTo(0.0f, 0.0f);
                this.f5337o.lineTo(this.f5340r * this.f5338p, 0.0f);
                Path path3 = this.f5337o;
                float f9 = this.f5340r;
                float f10 = this.f5338p;
                path3.lineTo((f9 * f10) / 2.0f, this.f5341s * f10);
                this.f5337o.offset((min + rectF.centerX()) - f8, rectF.centerY() + (this.f5330h / 2.0f));
                this.f5337o.close();
                this.f5325c.setColor(this.f5343u);
                this.f5325c.setAlpha(this.f5342t);
                canvas.save();
                canvas.rotate(f6 + f7, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f5337o, this.f5325c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        int m6771c() {
            return this.f5342t;
        }

        /* renamed from: d */
        float m6772d() {
            return this.f5328f;
        }

        /* renamed from: e */
        int m6773e() {
            return this.f5331i[m6774f()];
        }

        /* renamed from: f */
        int m6774f() {
            return (this.f5332j + 1) % this.f5331i.length;
        }

        /* renamed from: g */
        float m6775g() {
            return this.f5327e;
        }

        /* renamed from: h */
        int m6776h() {
            return this.f5331i[this.f5332j];
        }

        /* renamed from: i */
        float m6777i() {
            return this.f5334l;
        }

        /* renamed from: j */
        float m6778j() {
            return this.f5335m;
        }

        /* renamed from: k */
        float m6779k() {
            return this.f5333k;
        }

        /* renamed from: l */
        void m6780l() {
            m6788t(m6774f());
        }

        /* renamed from: m */
        void m6781m() {
            this.f5333k = 0.0f;
            this.f5334l = 0.0f;
            this.f5335m = 0.0f;
            m6793y(0.0f);
            m6790v(0.0f);
            m6791w(0.0f);
        }

        /* renamed from: n */
        void m6782n(int i6) {
            this.f5342t = i6;
        }

        /* renamed from: o */
        void m6783o(float f6, float f7) {
            this.f5340r = (int) f6;
            this.f5341s = (int) f7;
        }

        /* renamed from: p */
        void m6784p(float f6) {
            if (f6 != this.f5338p) {
                this.f5338p = f6;
            }
        }

        /* renamed from: q */
        void m6785q(float f6) {
            this.f5339q = f6;
        }

        /* renamed from: r */
        void m6786r(int i6) {
            this.f5343u = i6;
        }

        /* renamed from: s */
        void m6787s(ColorFilter colorFilter) {
            this.f5324b.setColorFilter(colorFilter);
        }

        /* renamed from: t */
        void m6788t(int i6) {
            this.f5332j = i6;
            this.f5343u = this.f5331i[i6];
        }

        /* renamed from: u */
        void m6789u(int[] iArr) {
            this.f5331i = iArr;
            m6788t(0);
        }

        /* renamed from: v */
        void m6790v(float f6) {
            this.f5328f = f6;
        }

        /* renamed from: w */
        void m6791w(float f6) {
            this.f5329g = f6;
        }

        /* renamed from: x */
        void m6792x(boolean z5) {
            if (this.f5336n != z5) {
                this.f5336n = z5;
            }
        }

        /* renamed from: y */
        void m6793y(float f6) {
            this.f5327e = f6;
        }

        /* renamed from: z */
        void m6794z(float f6) {
            this.f5330h = f6;
            this.f5324b.setStrokeWidth(f6);
        }
    }

    public C1156b(Context context) {
        this.f5315g = ((Context) C0622h.m3361f(context)).getResources();
        c cVar = new c();
        this.f5313c = cVar;
        cVar.m6789u(f5312m);
        m6765k(2.5f);
        m6758m();
    }

    /* renamed from: a */
    private void m6754a(float f6, c cVar) {
        m6767n(f6, cVar);
        float floor = (float) (Math.floor(cVar.m6778j() / 0.8f) + 1.0d);
        cVar.m6793y(cVar.m6779k() + (((cVar.m6777i() - 0.01f) - cVar.m6779k()) * f6));
        cVar.m6790v(cVar.m6777i());
        cVar.m6791w(cVar.m6778j() + ((floor - cVar.m6778j()) * f6));
    }

    /* renamed from: c */
    private int m6755c(float f6, int i6, int i7) {
        return ((((i6 >> 24) & 255) + ((int) ((((i7 >> 24) & 255) - r0) * f6))) << 24) | ((((i6 >> 16) & 255) + ((int) ((((i7 >> 16) & 255) - r1) * f6))) << 16) | ((((i6 >> 8) & 255) + ((int) ((((i7 >> 8) & 255) - r2) * f6))) << 8) | ((i6 & 255) + ((int) (f6 * ((i7 & 255) - r8))));
    }

    /* renamed from: h */
    private void m6756h(float f6) {
        this.f5314f = f6;
    }

    /* renamed from: i */
    private void m6757i(float f6, float f7, float f8, float f9) {
        c cVar = this.f5313c;
        float f10 = this.f5315g.getDisplayMetrics().density;
        cVar.m6794z(f7 * f10);
        cVar.m6785q(f6 * f10);
        cVar.m6788t(0);
        cVar.m6783o(f8 * f10, f9 * f10);
    }

    /* renamed from: m */
    private void m6758m() {
        c cVar = this.f5313c;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f5310k);
        ofFloat.addListener(new b(cVar));
        this.f5316h = ofFloat;
    }

    /* renamed from: b */
    void m6759b(float f6, c cVar, boolean z5) {
        float interpolation;
        float f7;
        if (this.f5318j) {
            m6754a(f6, cVar);
            return;
        }
        if (f6 != 1.0f || z5) {
            float m6778j = cVar.m6778j();
            if (f6 < 0.5f) {
                interpolation = cVar.m6779k();
                f7 = (f5311l.getInterpolation(f6 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float m6779k = cVar.m6779k() + 0.79f;
                interpolation = m6779k - (((1.0f - f5311l.getInterpolation((f6 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f7 = m6779k;
            }
            float f8 = m6778j + (0.20999998f * f6);
            float f9 = (f6 + this.f5317i) * 216.0f;
            cVar.m6793y(interpolation);
            cVar.m6790v(f7);
            cVar.m6791w(f8);
            m6756h(f9);
        }
    }

    /* renamed from: d */
    public void m6760d(boolean z5) {
        this.f5313c.m6792x(z5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f5314f, bounds.exactCenterX(), bounds.exactCenterY());
        this.f5313c.m6769a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void m6761e(float f6) {
        this.f5313c.m6784p(f6);
        invalidateSelf();
    }

    /* renamed from: f */
    public void m6762f(int... iArr) {
        this.f5313c.m6789u(iArr);
        this.f5313c.m6788t(0);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m6763g(float f6) {
        this.f5313c.m6791w(f6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5313c.m6771c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f5316h.isRunning();
    }

    /* renamed from: j */
    public void m6764j(float f6, float f7) {
        this.f5313c.m6793y(f6);
        this.f5313c.m6790v(f7);
        invalidateSelf();
    }

    /* renamed from: k */
    public void m6765k(float f6) {
        this.f5313c.m6794z(f6);
        invalidateSelf();
    }

    /* renamed from: l */
    public void m6766l(int i6) {
        float f6;
        float f7;
        float f8;
        float f9;
        if (i6 == 0) {
            f6 = 12.0f;
            f7 = 6.0f;
            f8 = 11.0f;
            f9 = 3.0f;
        } else {
            f6 = 10.0f;
            f7 = 5.0f;
            f8 = 7.5f;
            f9 = 2.5f;
        }
        m6757i(f8, f9, f6, f7);
        invalidateSelf();
    }

    /* renamed from: n */
    void m6767n(float f6, c cVar) {
        cVar.m6786r(f6 > 0.75f ? m6755c((f6 - 0.75f) / 0.25f, cVar.m6776h(), cVar.m6773e()) : cVar.m6776h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f5313c.m6782n(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f5313c.m6787s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j6;
        this.f5316h.cancel();
        this.f5313c.m6768A();
        if (this.f5313c.m6772d() != this.f5313c.m6775g()) {
            this.f5318j = true;
            animator = this.f5316h;
            j6 = 666;
        } else {
            this.f5313c.m6788t(0);
            this.f5313c.m6781m();
            animator = this.f5316h;
            j6 = 1332;
        }
        animator.setDuration(j6);
        this.f5316h.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f5316h.cancel();
        m6756h(0.0f);
        this.f5313c.m6792x(false);
        this.f5313c.m6788t(0);
        this.f5313c.m6781m();
        invalidateSelf();
    }
}
