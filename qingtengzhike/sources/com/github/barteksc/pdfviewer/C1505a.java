package com.github.barteksc.pdfviewer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;

/* renamed from: com.github.barteksc.pdfviewer.a */
/* loaded from: classes.dex */
class C1505a {

    /* renamed from: a */
    private PDFView f6831a;

    /* renamed from: b */
    private ValueAnimator f6832b;

    /* renamed from: c */
    private OverScroller f6833c;

    /* renamed from: d */
    private boolean f6834d = false;

    /* renamed from: e */
    private boolean f6835e = false;

    /* renamed from: com.github.barteksc.pdfviewer.a$a */
    class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.f6835e = false;
            C1505a.this.m8283e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.f6835e = false;
            C1505a.this.m8283e();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1505a.this.f6831a.m8236O(((Float) valueAnimator.getAnimatedValue()).floatValue(), C1505a.this.f6831a.getCurrentYOffset());
            C1505a.this.f6831a.m8233L();
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.a$b */
    class b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.f6835e = false;
            C1505a.this.m8283e();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.f6835e = false;
            C1505a.this.m8283e();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1505a.this.f6831a.m8236O(C1505a.this.f6831a.getCurrentXOffset(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
            C1505a.this.f6831a.m8233L();
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.a$c */
    class c implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

        /* renamed from: a */
        private final float f6838a;

        /* renamed from: b */
        private final float f6839b;

        public c(float f6, float f7) {
            this.f6838a = f6;
            this.f6839b = f7;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.m8283e();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1505a.this.f6831a.m8234M();
            C1505a.this.f6831a.m8241T();
            C1505a.this.m8283e();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C1505a.this.f6831a.m8250c0(((Float) valueAnimator.getAnimatedValue()).floatValue(), new PointF(this.f6838a, this.f6839b));
        }
    }

    public C1505a(PDFView pDFView) {
        this.f6831a = pDFView;
        this.f6833c = new OverScroller(pDFView.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m8283e() {
        if (this.f6831a.getScrollHandle() != null) {
            this.f6831a.getScrollHandle().mo8360b();
        }
    }

    /* renamed from: d */
    void m8284d() {
        if (this.f6833c.computeScrollOffset()) {
            this.f6831a.m8236O(this.f6833c.getCurrX(), this.f6833c.getCurrY());
            this.f6831a.m8233L();
        } else if (this.f6834d) {
            this.f6834d = false;
            this.f6831a.m8234M();
            m8283e();
            this.f6831a.m8241T();
        }
    }

    /* renamed from: f */
    public boolean m8285f() {
        return this.f6834d || this.f6835e;
    }

    /* renamed from: g */
    public void m8286g(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        m8291l();
        this.f6834d = true;
        this.f6833c.fling(i6, i7, i8, i9, i10, i11, i12, i13);
    }

    /* renamed from: h */
    public void m8287h(float f6) {
        if (this.f6831a.m8227D()) {
            m8289j(this.f6831a.getCurrentYOffset(), f6);
        } else {
            m8288i(this.f6831a.getCurrentXOffset(), f6);
        }
        this.f6835e = true;
    }

    /* renamed from: i */
    public void m8288i(float f6, float f7) {
        m8291l();
        this.f6832b = ValueAnimator.ofFloat(f6, f7);
        a aVar = new a();
        this.f6832b.setInterpolator(new DecelerateInterpolator());
        this.f6832b.addUpdateListener(aVar);
        this.f6832b.addListener(aVar);
        this.f6832b.setDuration(400L);
        this.f6832b.start();
    }

    /* renamed from: j */
    public void m8289j(float f6, float f7) {
        m8291l();
        this.f6832b = ValueAnimator.ofFloat(f6, f7);
        b bVar = new b();
        this.f6832b.setInterpolator(new DecelerateInterpolator());
        this.f6832b.addUpdateListener(bVar);
        this.f6832b.addListener(bVar);
        this.f6832b.setDuration(400L);
        this.f6832b.start();
    }

    /* renamed from: k */
    public void m8290k(float f6, float f7, float f8, float f9) {
        m8291l();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f8, f9);
        this.f6832b = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        c cVar = new c(f6, f7);
        this.f6832b.addUpdateListener(cVar);
        this.f6832b.addListener(cVar);
        this.f6832b.setDuration(400L);
        this.f6832b.start();
    }

    /* renamed from: l */
    public void m8291l() {
        ValueAnimator valueAnimator = this.f6832b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f6832b = null;
        }
        m8292m();
    }

    /* renamed from: m */
    public void m8292m() {
        this.f6834d = false;
        this.f6833c.forceFinished(true);
    }
}
