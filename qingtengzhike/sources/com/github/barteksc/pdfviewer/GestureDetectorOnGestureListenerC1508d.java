package com.github.barteksc.pdfviewer;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.shockwave.pdfium.C2335a;
import p060i2.C2536a;
import p067j2.InterfaceC2601a;
import p081l2.C2935a;
import p123r3.C3302a;

/* renamed from: com.github.barteksc.pdfviewer.d */
/* loaded from: classes.dex */
class GestureDetectorOnGestureListenerC1508d implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* renamed from: c */
    private PDFView f6854c;

    /* renamed from: f */
    private C1505a f6855f;

    /* renamed from: g */
    private GestureDetector f6856g;

    /* renamed from: h */
    private ScaleGestureDetector f6857h;

    /* renamed from: i */
    private boolean f6858i = false;

    /* renamed from: j */
    private boolean f6859j = false;

    /* renamed from: k */
    private boolean f6860k = false;

    GestureDetectorOnGestureListenerC1508d(PDFView pDFView, C1505a c1505a) {
        this.f6854c = pDFView;
        this.f6855f = c1505a;
        this.f6856g = new GestureDetector(pDFView.getContext(), this);
        this.f6857h = new ScaleGestureDetector(pDFView.getContext(), this);
        pDFView.setOnTouchListener(this);
    }

    /* renamed from: a */
    private boolean m8308a(float f6, float f7) {
        float abs = Math.abs(f6);
        float abs2 = Math.abs(f7);
        if (this.f6854c.m8227D()) {
            if (abs2 > abs) {
                return true;
            }
        } else if (abs > abs2) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private boolean m8309b(float f6, float f7) {
        int m8345r;
        int m8340m;
        PDFView pDFView = this.f6854c;
        C1510f c1510f = pDFView.f6791l;
        if (c1510f == null) {
            return false;
        }
        float f8 = (-pDFView.getCurrentXOffset()) + f6;
        float f9 = (-this.f6854c.getCurrentYOffset()) + f7;
        int m8337j = c1510f.m8337j(this.f6854c.m8227D() ? f9 : f8, this.f6854c.getZoom());
        C3302a m8344q = c1510f.m8344q(m8337j, this.f6854c.getZoom());
        if (this.f6854c.m8227D()) {
            m8340m = (int) c1510f.m8345r(m8337j, this.f6854c.getZoom());
            m8345r = (int) c1510f.m8340m(m8337j, this.f6854c.getZoom());
        } else {
            m8345r = (int) c1510f.m8345r(m8337j, this.f6854c.getZoom());
            m8340m = (int) c1510f.m8340m(m8337j, this.f6854c.getZoom());
        }
        int i6 = m8340m;
        int i7 = m8345r;
        for (C2335a.b bVar : c1510f.m8339l(m8337j)) {
            RectF m8346s = c1510f.m8346s(m8337j, i6, i7, (int) m8344q.m16623b(), (int) m8344q.m16622a(), bVar.m12470a());
            m8346s.sort();
            if (m8346s.contains(f8, f9)) {
                this.f6854c.f6802w.m13368a(new C2536a(f6, f7, f8, f9, m8346s, bVar));
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private void m8310e() {
        InterfaceC2601a scrollHandle = this.f6854c.getScrollHandle();
        if (scrollHandle == null || !scrollHandle.mo8362d()) {
            return;
        }
        scrollHandle.mo8360b();
    }

    /* renamed from: f */
    private void m8311f(float f6, float f7) {
        float f8;
        float f9;
        int currentXOffset = (int) this.f6854c.getCurrentXOffset();
        int currentYOffset = (int) this.f6854c.getCurrentYOffset();
        PDFView pDFView = this.f6854c;
        C1510f c1510f = pDFView.f6791l;
        float f10 = -c1510f.m8340m(pDFView.getCurrentPage(), this.f6854c.getZoom());
        float m8338k = f10 - c1510f.m8338k(this.f6854c.getCurrentPage(), this.f6854c.getZoom());
        float f11 = 0.0f;
        if (this.f6854c.m8227D()) {
            f9 = -(this.f6854c.m8248a0(c1510f.m8335h()) - this.f6854c.getWidth());
            f8 = m8338k + this.f6854c.getHeight();
            f11 = f10;
            f10 = 0.0f;
        } else {
            float width = m8338k + this.f6854c.getWidth();
            f8 = -(this.f6854c.m8248a0(c1510f.m8333f()) - this.f6854c.getHeight());
            f9 = width;
        }
        this.f6855f.m8286g(currentXOffset, currentYOffset, (int) f6, (int) f7, (int) f9, (int) f10, (int) f8, (int) f11);
    }

    /* renamed from: g */
    private void m8312g(MotionEvent motionEvent) {
        this.f6854c.m8234M();
        m8310e();
        if (this.f6855f.m8285f()) {
            return;
        }
        this.f6854c.m8241T();
    }

    /* renamed from: h */
    private void m8313h(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        float x5;
        float x6;
        if (m8308a(f6, f7)) {
            int i6 = -1;
            if (!this.f6854c.m8227D() ? f6 <= 0.0f : f7 <= 0.0f) {
                i6 = 1;
            }
            if (this.f6854c.m8227D()) {
                x5 = motionEvent2.getY();
                x6 = motionEvent.getY();
            } else {
                x5 = motionEvent2.getX();
                x6 = motionEvent.getX();
            }
            float f8 = x5 - x6;
            int max = Math.max(0, Math.min(this.f6854c.getPageCount() - 1, this.f6854c.m8259s(this.f6854c.getCurrentXOffset() - (this.f6854c.getZoom() * f8), this.f6854c.getCurrentYOffset() - (f8 * this.f6854c.getZoom())) + i6));
            this.f6855f.m8287h(-this.f6854c.m8246Y(max, this.f6854c.m8260t(max)));
        }
    }

    /* renamed from: c */
    void m8314c() {
        this.f6860k = false;
    }

    /* renamed from: d */
    void m8315d() {
        this.f6860k = true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        PDFView pDFView;
        float x5;
        float y5;
        float maxZoom;
        if (!this.f6854c.m8266z()) {
            return false;
        }
        if (this.f6854c.getZoom() < this.f6854c.getMidZoom()) {
            pDFView = this.f6854c;
            x5 = motionEvent.getX();
            y5 = motionEvent.getY();
            maxZoom = this.f6854c.getMidZoom();
        } else {
            if (this.f6854c.getZoom() >= this.f6854c.getMaxZoom()) {
                this.f6854c.m8244W();
                return true;
            }
            pDFView = this.f6854c;
            x5 = motionEvent.getX();
            y5 = motionEvent.getY();
            maxZoom = this.f6854c.getMaxZoom();
        }
        pDFView.m8253f0(x5, y5, maxZoom);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f6855f.m8292m();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        float f8;
        float m8248a0;
        if (!this.f6854c.m8226C()) {
            return false;
        }
        if (this.f6854c.m8225B()) {
            if (this.f6854c.m8240S()) {
                m8311f(f6, f7);
            } else {
                m8313h(motionEvent, motionEvent2, f6, f7);
            }
            return true;
        }
        int currentXOffset = (int) this.f6854c.getCurrentXOffset();
        int currentYOffset = (int) this.f6854c.getCurrentYOffset();
        PDFView pDFView = this.f6854c;
        C1510f c1510f = pDFView.f6791l;
        if (pDFView.m8227D()) {
            f8 = -(this.f6854c.m8248a0(c1510f.m8335h()) - this.f6854c.getWidth());
            m8248a0 = c1510f.m8332e(this.f6854c.getZoom());
        } else {
            f8 = -(c1510f.m8332e(this.f6854c.getZoom()) - this.f6854c.getWidth());
            m8248a0 = this.f6854c.m8248a0(c1510f.m8333f());
        }
        this.f6855f.m8286g(currentXOffset, currentYOffset, (int) f6, (int) f7, (int) f8, 0, (int) (-(m8248a0 - this.f6854c.getHeight())), 0);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.f6854c.f6802w.m13370c(motionEvent);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float zoom = this.f6854c.getZoom() * scaleFactor;
        float min = Math.min(C2935a.b.f12866b, this.f6854c.getMinZoom());
        float min2 = Math.min(C2935a.b.f12865a, this.f6854c.getMaxZoom());
        if (zoom < min) {
            scaleFactor = min / this.f6854c.getZoom();
        } else if (zoom > min2) {
            scaleFactor = min2 / this.f6854c.getZoom();
        }
        this.f6854c.m8249b0(scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f6859j = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f6854c.m8234M();
        m8310e();
        this.f6859j = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        this.f6858i = true;
        if (this.f6854c.m8228E() || this.f6854c.m8226C()) {
            this.f6854c.m8235N(-f6, -f7);
        }
        if (!this.f6859j || this.f6854c.m8254l()) {
            this.f6854c.m8233L();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        InterfaceC2601a scrollHandle;
        boolean m13375h = this.f6854c.f6802w.m13375h(motionEvent);
        boolean m8309b = m8309b(motionEvent.getX(), motionEvent.getY());
        if (!m13375h && !m8309b && (scrollHandle = this.f6854c.getScrollHandle()) != null && !this.f6854c.m8255m()) {
            if (scrollHandle.mo8362d()) {
                scrollHandle.mo8363e();
            } else {
                scrollHandle.mo8359a();
            }
        }
        this.f6854c.performClick();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f6860k) {
            return false;
        }
        boolean z5 = this.f6856g.onTouchEvent(motionEvent) || this.f6857h.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && this.f6858i) {
            this.f6858i = false;
            m8312g(motionEvent);
        }
        return z5;
    }
}
