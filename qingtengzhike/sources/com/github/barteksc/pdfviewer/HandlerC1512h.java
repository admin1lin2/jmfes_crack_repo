package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import p060i2.C2537b;

/* renamed from: com.github.barteksc.pdfviewer.h */
/* loaded from: classes.dex */
class HandlerC1512h extends Handler {

    /* renamed from: f */
    private static final String f6902f = "com.github.barteksc.pdfviewer.h";

    /* renamed from: a */
    private PDFView f6903a;

    /* renamed from: b */
    private RectF f6904b;

    /* renamed from: c */
    private Rect f6905c;

    /* renamed from: d */
    private Matrix f6906d;

    /* renamed from: e */
    private boolean f6907e;

    /* renamed from: com.github.barteksc.pdfviewer.h$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ C2537b f6908c;

        a(C2537b c2537b) {
            this.f6908c = c2537b;
        }

        @Override // java.lang.Runnable
        public void run() {
            HandlerC1512h.this.f6903a.m8238Q(this.f6908c);
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.h$b */
    class b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ PageRenderingException f6910c;

        b(PageRenderingException pageRenderingException) {
            this.f6910c = pageRenderingException;
        }

        @Override // java.lang.Runnable
        public void run() {
            HandlerC1512h.this.f6903a.m8239R(this.f6910c);
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.h$c */
    private class c {

        /* renamed from: a */
        float f6912a;

        /* renamed from: b */
        float f6913b;

        /* renamed from: c */
        RectF f6914c;

        /* renamed from: d */
        int f6915d;

        /* renamed from: e */
        boolean f6916e;

        /* renamed from: f */
        int f6917f;

        /* renamed from: g */
        boolean f6918g;

        /* renamed from: h */
        boolean f6919h;

        c(float f6, float f7, RectF rectF, int i6, boolean z5, int i7, boolean z6, boolean z7) {
            this.f6915d = i6;
            this.f6912a = f6;
            this.f6913b = f7;
            this.f6914c = rectF;
            this.f6916e = z5;
            this.f6917f = i7;
            this.f6918g = z6;
            this.f6919h = z7;
        }
    }

    HandlerC1512h(Looper looper, PDFView pDFView) {
        super(looper);
        this.f6904b = new RectF();
        this.f6905c = new Rect();
        this.f6906d = new Matrix();
        this.f6907e = false;
        this.f6903a = pDFView;
    }

    /* renamed from: c */
    private void m8352c(int i6, int i7, RectF rectF) {
        this.f6906d.reset();
        float f6 = i6;
        float f7 = i7;
        this.f6906d.postTranslate((-rectF.left) * f6, (-rectF.top) * f7);
        this.f6906d.postScale(1.0f / rectF.width(), 1.0f / rectF.height());
        this.f6904b.set(0.0f, 0.0f, f6, f7);
        this.f6906d.mapRect(this.f6904b);
        this.f6904b.round(this.f6905c);
    }

    /* renamed from: d */
    private C2537b m8353d(c cVar) {
        C1510f c1510f = this.f6903a.f6791l;
        c1510f.m8347t(cVar.f6915d);
        int round = Math.round(cVar.f6912a);
        int round2 = Math.round(cVar.f6913b);
        if (round != 0 && round2 != 0 && !c1510f.m8348u(cVar.f6915d)) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(round, round2, cVar.f6918g ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                m8352c(round, round2, cVar.f6914c);
                c1510f.m8350z(createBitmap, cVar.f6915d, this.f6905c, cVar.f6919h);
                return new C2537b(cVar.f6915d, createBitmap, cVar.f6914c, cVar.f6916e, cVar.f6917f);
            } catch (IllegalArgumentException e6) {
                Log.e(f6902f, "Cannot create bitmap", e6);
            }
        }
        return null;
    }

    /* renamed from: b */
    void m8354b(int i6, float f6, float f7, RectF rectF, boolean z5, int i7, boolean z6, boolean z7) {
        sendMessage(obtainMessage(1, new c(f6, f7, rectF, i6, z5, i7, z6, z7)));
    }

    /* renamed from: e */
    void m8355e() {
        this.f6907e = true;
    }

    /* renamed from: f */
    void m8356f() {
        this.f6907e = false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            C2537b m8353d = m8353d((c) message.obj);
            if (m8353d != null) {
                if (this.f6907e) {
                    this.f6903a.post(new a(m8353d));
                } else {
                    m8353d.m13489d().recycle();
                }
            }
        } catch (PageRenderingException e6) {
            this.f6903a.post(new b(e6));
        }
    }
}
