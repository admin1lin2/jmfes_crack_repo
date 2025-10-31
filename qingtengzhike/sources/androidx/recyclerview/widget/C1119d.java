package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.C0664b1;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes.dex */
class C1119d extends RecyclerView.AbstractC1098n implements RecyclerView.InterfaceC1102r {

    /* renamed from: D */
    private static final int[] f5102D = {R.attr.state_pressed};

    /* renamed from: E */
    private static final int[] f5103E = new int[0];

    /* renamed from: A */
    int f5104A;

    /* renamed from: B */
    private final Runnable f5105B;

    /* renamed from: C */
    private final RecyclerView.AbstractC1103s f5106C;

    /* renamed from: a */
    private final int f5107a;

    /* renamed from: b */
    private final int f5108b;

    /* renamed from: c */
    final StateListDrawable f5109c;

    /* renamed from: d */
    final Drawable f5110d;

    /* renamed from: e */
    private final int f5111e;

    /* renamed from: f */
    private final int f5112f;

    /* renamed from: g */
    private final StateListDrawable f5113g;

    /* renamed from: h */
    private final Drawable f5114h;

    /* renamed from: i */
    private final int f5115i;

    /* renamed from: j */
    private final int f5116j;

    /* renamed from: k */
    int f5117k;

    /* renamed from: l */
    int f5118l;

    /* renamed from: m */
    float f5119m;

    /* renamed from: n */
    int f5120n;

    /* renamed from: o */
    int f5121o;

    /* renamed from: p */
    float f5122p;

    /* renamed from: s */
    private RecyclerView f5125s;

    /* renamed from: z */
    final ValueAnimator f5132z;

    /* renamed from: q */
    private int f5123q = 0;

    /* renamed from: r */
    private int f5124r = 0;

    /* renamed from: t */
    private boolean f5126t = false;

    /* renamed from: u */
    private boolean f5127u = false;

    /* renamed from: v */
    private int f5128v = 0;

    /* renamed from: w */
    private int f5129w = 0;

    /* renamed from: x */
    private final int[] f5130x = new int[2];

    /* renamed from: y */
    private final int[] f5131y = new int[2];

    /* renamed from: androidx.recyclerview.widget.d$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1119d.this.m6554q(500);
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$b */
    class b extends RecyclerView.AbstractC1103s {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1103s
        /* renamed from: b */
        public void mo6280b(RecyclerView recyclerView, int i6, int i7) {
            C1119d.this.m6552B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$c */
    private class c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f5135a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5135a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5135a) {
                this.f5135a = false;
                return;
            }
            if (((Float) C1119d.this.f5132z.getAnimatedValue()).floatValue() == 0.0f) {
                C1119d c1119d = C1119d.this;
                c1119d.f5104A = 0;
                c1119d.m6558y(0);
            } else {
                C1119d c1119d2 = C1119d.this;
                c1119d2.f5104A = 2;
                c1119d2.m6557v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.d$d */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C1119d.this.f5109c.setAlpha(floatValue);
            C1119d.this.f5110d.setAlpha(floatValue);
            C1119d.this.m6557v();
        }
    }

    C1119d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i7, int i8) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5132z = ofFloat;
        this.f5104A = 0;
        this.f5105B = new a();
        this.f5106C = new b();
        this.f5109c = stateListDrawable;
        this.f5110d = drawable;
        this.f5113g = stateListDrawable2;
        this.f5114h = drawable2;
        this.f5111e = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f5112f = Math.max(i6, drawable.getIntrinsicWidth());
        this.f5115i = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.f5116j = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f5107a = i7;
        this.f5108b = i8;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        m6553j(recyclerView);
    }

    /* renamed from: C */
    private void m6539C(float f6) {
        int[] m6545p = m6545p();
        float max = Math.max(m6545p[0], Math.min(m6545p[1], f6));
        if (Math.abs(this.f5118l - max) < 2.0f) {
            return;
        }
        int m6549x = m6549x(this.f5119m, max, m6545p, this.f5125s.computeVerticalScrollRange(), this.f5125s.computeVerticalScrollOffset(), this.f5124r);
        if (m6549x != 0) {
            this.f5125s.scrollBy(0, m6549x);
        }
        this.f5119m = max;
    }

    /* renamed from: k */
    private void m6540k() {
        this.f5125s.removeCallbacks(this.f5105B);
    }

    /* renamed from: l */
    private void m6541l() {
        this.f5125s.m5958X0(this);
        this.f5125s.m5960Y0(this);
        this.f5125s.m5962Z0(this.f5106C);
        m6540k();
    }

    /* renamed from: m */
    private void m6542m(Canvas canvas) {
        int i6 = this.f5124r;
        int i7 = this.f5115i;
        int i8 = this.f5121o;
        int i9 = this.f5120n;
        this.f5113g.setBounds(0, 0, i9, i7);
        this.f5114h.setBounds(0, 0, this.f5123q, this.f5116j);
        canvas.translate(0.0f, i6 - i7);
        this.f5114h.draw(canvas);
        canvas.translate(i8 - (i9 / 2), 0.0f);
        this.f5113g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    /* renamed from: n */
    private void m6543n(Canvas canvas) {
        int i6 = this.f5123q;
        int i7 = this.f5111e;
        int i8 = i6 - i7;
        int i9 = this.f5118l;
        int i10 = this.f5117k;
        int i11 = i9 - (i10 / 2);
        this.f5109c.setBounds(0, 0, i7, i10);
        this.f5110d.setBounds(0, 0, this.f5112f, this.f5124r);
        if (m6547s()) {
            this.f5110d.draw(canvas);
            canvas.translate(this.f5111e, i11);
            canvas.scale(-1.0f, 1.0f);
            this.f5109c.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i8 = this.f5111e;
        } else {
            canvas.translate(i8, 0.0f);
            this.f5110d.draw(canvas);
            canvas.translate(0.0f, i11);
            this.f5109c.draw(canvas);
        }
        canvas.translate(-i8, -i11);
    }

    /* renamed from: o */
    private int[] m6544o() {
        int[] iArr = this.f5131y;
        int i6 = this.f5108b;
        iArr[0] = i6;
        iArr[1] = this.f5123q - i6;
        return iArr;
    }

    /* renamed from: p */
    private int[] m6545p() {
        int[] iArr = this.f5130x;
        int i6 = this.f5108b;
        iArr[0] = i6;
        iArr[1] = this.f5124r - i6;
        return iArr;
    }

    /* renamed from: r */
    private void m6546r(float f6) {
        int[] m6544o = m6544o();
        float max = Math.max(m6544o[0], Math.min(m6544o[1], f6));
        if (Math.abs(this.f5121o - max) < 2.0f) {
            return;
        }
        int m6549x = m6549x(this.f5122p, max, m6544o, this.f5125s.computeHorizontalScrollRange(), this.f5125s.computeHorizontalScrollOffset(), this.f5123q);
        if (m6549x != 0) {
            this.f5125s.scrollBy(m6549x, 0);
        }
        this.f5122p = max;
    }

    /* renamed from: s */
    private boolean m6547s() {
        return C0664b1.m3557E(this.f5125s) == 1;
    }

    /* renamed from: w */
    private void m6548w(int i6) {
        m6540k();
        this.f5125s.postDelayed(this.f5105B, i6);
    }

    /* renamed from: x */
    private int m6549x(float f6, float f7, int[] iArr, int i6, int i7, int i8) {
        int i9 = iArr[1] - iArr[0];
        if (i9 == 0) {
            return 0;
        }
        int i10 = i6 - i8;
        int i11 = (int) (((f7 - f6) / i9) * i10);
        int i12 = i7 + i11;
        if (i12 >= i10 || i12 < 0) {
            return 0;
        }
        return i11;
    }

    /* renamed from: z */
    private void m6550z() {
        this.f5125s.m5973h(this);
        this.f5125s.m5978k(this);
        this.f5125s.m5981l(this.f5106C);
    }

    /* renamed from: A */
    public void m6551A() {
        int i6 = this.f5104A;
        if (i6 != 0) {
            if (i6 != 3) {
                return;
            } else {
                this.f5132z.cancel();
            }
        }
        this.f5104A = 1;
        ValueAnimator valueAnimator = this.f5132z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f5132z.setDuration(500L);
        this.f5132z.setStartDelay(0L);
        this.f5132z.start();
    }

    /* renamed from: B */
    void m6552B(int i6, int i7) {
        int computeVerticalScrollRange = this.f5125s.computeVerticalScrollRange();
        int i8 = this.f5124r;
        this.f5126t = computeVerticalScrollRange - i8 > 0 && i8 >= this.f5107a;
        int computeHorizontalScrollRange = this.f5125s.computeHorizontalScrollRange();
        int i9 = this.f5123q;
        boolean z5 = computeHorizontalScrollRange - i9 > 0 && i9 >= this.f5107a;
        this.f5127u = z5;
        boolean z6 = this.f5126t;
        if (!z6 && !z5) {
            if (this.f5128v != 0) {
                m6558y(0);
                return;
            }
            return;
        }
        if (z6) {
            float f6 = i8;
            this.f5118l = (int) ((f6 * (i7 + (f6 / 2.0f))) / computeVerticalScrollRange);
            this.f5117k = Math.min(i8, (i8 * i8) / computeVerticalScrollRange);
        }
        if (this.f5127u) {
            float f7 = i9;
            this.f5121o = (int) ((f7 * (i6 + (f7 / 2.0f))) / computeHorizontalScrollRange);
            this.f5120n = Math.min(i9, (i9 * i9) / computeHorizontalScrollRange);
        }
        int i10 = this.f5128v;
        if (i10 == 0 || i10 == 1) {
            m6558y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1102r
    /* renamed from: a */
    public boolean mo6276a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i6 = this.f5128v;
        if (i6 == 1) {
            boolean m6556u = m6556u(motionEvent.getX(), motionEvent.getY());
            boolean m6555t = m6555t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!m6556u && !m6555t) {
                return false;
            }
            if (m6555t) {
                this.f5129w = 1;
                this.f5122p = (int) motionEvent.getX();
            } else if (m6556u) {
                this.f5129w = 2;
                this.f5119m = (int) motionEvent.getY();
            }
            m6558y(2);
        } else if (i6 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1102r
    /* renamed from: b */
    public void mo6277b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f5128v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean m6556u = m6556u(motionEvent.getX(), motionEvent.getY());
            boolean m6555t = m6555t(motionEvent.getX(), motionEvent.getY());
            if (m6556u || m6555t) {
                if (m6555t) {
                    this.f5129w = 1;
                    this.f5122p = (int) motionEvent.getX();
                } else if (m6556u) {
                    this.f5129w = 2;
                    this.f5119m = (int) motionEvent.getY();
                }
                m6558y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f5128v == 2) {
            this.f5119m = 0.0f;
            this.f5122p = 0.0f;
            m6558y(1);
            this.f5129w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f5128v == 2) {
            m6551A();
            if (this.f5129w == 1) {
                m6546r(motionEvent.getX());
            }
            if (this.f5129w == 2) {
                m6539C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1102r
    /* renamed from: c */
    public void mo6278c(boolean z5) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1098n
    /* renamed from: i */
    public void mo6164i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1109y c1109y) {
        if (this.f5123q != this.f5125s.getWidth() || this.f5124r != this.f5125s.getHeight()) {
            this.f5123q = this.f5125s.getWidth();
            this.f5124r = this.f5125s.getHeight();
            m6558y(0);
        } else if (this.f5104A != 0) {
            if (this.f5126t) {
                m6543n(canvas);
            }
            if (this.f5127u) {
                m6542m(canvas);
            }
        }
    }

    /* renamed from: j */
    public void m6553j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5125s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m6541l();
        }
        this.f5125s = recyclerView;
        if (recyclerView != null) {
            m6550z();
        }
    }

    /* renamed from: q */
    void m6554q(int i6) {
        int i7 = this.f5104A;
        if (i7 == 1) {
            this.f5132z.cancel();
        } else if (i7 != 2) {
            return;
        }
        this.f5104A = 3;
        ValueAnimator valueAnimator = this.f5132z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f5132z.setDuration(i6);
        this.f5132z.start();
    }

    /* renamed from: t */
    boolean m6555t(float f6, float f7) {
        if (f7 >= this.f5124r - this.f5115i) {
            int i6 = this.f5121o;
            int i7 = this.f5120n;
            if (f6 >= i6 - (i7 / 2) && f6 <= i6 + (i7 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    boolean m6556u(float f6, float f7) {
        if (!m6547s() ? f6 >= this.f5123q - this.f5111e : f6 <= this.f5111e) {
            int i6 = this.f5118l;
            int i7 = this.f5117k;
            if (f7 >= i6 - (i7 / 2) && f7 <= i6 + (i7 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    void m6557v() {
        this.f5125s.invalidate();
    }

    /* renamed from: y */
    void m6558y(int i6) {
        int i7;
        if (i6 == 2 && this.f5128v != 2) {
            this.f5109c.setState(f5102D);
            m6540k();
        }
        if (i6 == 0) {
            m6557v();
        } else {
            m6551A();
        }
        if (this.f5128v != 2 || i6 == 2) {
            i7 = i6 == 1 ? 1500 : 1200;
            this.f5128v = i6;
        }
        this.f5109c.setState(f5103E);
        m6548w(i7);
        this.f5128v = i6;
    }
}
