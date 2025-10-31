package com.jmfes.digitalpen;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.github.barteksc.pdfviewer.PDFView;
import p081l2.C2935a;

/* renamed from: com.jmfes.digitalpen.j0 */
/* loaded from: classes.dex */
class GestureDetectorOnGestureListenerC2275j0 implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* renamed from: c */
    private PDFView f10995c;

    /* renamed from: f */
    private C2273i0 f10996f;

    /* renamed from: g */
    private GestureDetector f10997g;

    /* renamed from: h */
    private ScaleGestureDetector f10998h;

    /* renamed from: i */
    private boolean f10999i = false;

    /* renamed from: j */
    private boolean f11000j = false;

    /* renamed from: k */
    private boolean f11001k = false;

    GestureDetectorOnGestureListenerC2275j0(PDFView pDFView, C2273i0 c2273i0) {
        this.f10995c = pDFView;
        this.f10996f = c2273i0;
        this.f10997g = new GestureDetector(pDFView.getContext(), this);
        this.f10998h = new ScaleGestureDetector(pDFView.getContext(), this);
        pDFView.setOnTouchListener(this);
    }

    /* renamed from: a */
    private boolean m12328a(float f6, float f7) {
        return false;
    }

    /* renamed from: c */
    private void m12329c() {
    }

    /* renamed from: d */
    private void m12330d(MotionEvent motionEvent) {
        this.f10995c.m8234M();
        m12329c();
        if (this.f10996f.m12325a()) {
            return;
        }
        this.f10995c.m8241T();
    }

    /* renamed from: b */
    void m12331b() {
        this.f11001k = true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        PDFView pDFView;
        float x5;
        float y5;
        float maxZoom;
        if (this.f10995c.getZoom() < this.f10995c.getMidZoom()) {
            pDFView = this.f10995c;
            x5 = motionEvent.getX();
            y5 = motionEvent.getY();
            maxZoom = this.f10995c.getMidZoom();
        } else {
            if (this.f10995c.getZoom() >= this.f10995c.getMaxZoom()) {
                this.f10995c.m8244W();
                return true;
            }
            pDFView = this.f10995c;
            x5 = motionEvent.getX();
            y5 = motionEvent.getY();
            maxZoom = this.f10995c.getMaxZoom();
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
        this.f10996f.m12326b();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float zoom = this.f10995c.getZoom() * scaleFactor;
        float min = Math.min(C2935a.b.f12866b, this.f10995c.getMinZoom());
        float min2 = Math.min(C2935a.b.f12865a, this.f10995c.getMaxZoom());
        if (zoom < min) {
            scaleFactor = min / this.f10995c.getZoom();
        } else if (zoom > min2) {
            scaleFactor = min2 / this.f10995c.getZoom();
        }
        this.f10995c.m8249b0(scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f11000j = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f10995c.m8234M();
        m12329c();
        this.f11000j = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        this.f10999i = true;
        if (this.f10995c.m8228E() || this.f10995c.m8226C()) {
            this.f10995c.m8235N(-f6, -f7);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        m12328a(motionEvent.getX(), motionEvent.getY());
        this.f10995c.performClick();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f11001k) {
            return false;
        }
        boolean z5 = this.f10997g.onTouchEvent(motionEvent) || this.f10998h.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && this.f10999i) {
            this.f10999i = false;
            m12330d(motionEvent);
        }
        return z5;
    }
}
