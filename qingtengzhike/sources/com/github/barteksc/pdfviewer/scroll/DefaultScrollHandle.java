package com.github.barteksc.pdfviewer.scroll;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.C0502a;
import com.github.barteksc.pdfviewer.C1511g;
import com.github.barteksc.pdfviewer.PDFView;
import p067j2.InterfaceC2601a;
import p081l2.C2938d;

/* loaded from: classes.dex */
public class DefaultScrollHandle extends RelativeLayout implements InterfaceC2601a {

    /* renamed from: c */
    private float f6921c;

    /* renamed from: f */
    protected TextView f6922f;

    /* renamed from: g */
    protected Context f6923g;

    /* renamed from: h */
    private boolean f6924h;

    /* renamed from: i */
    private PDFView f6925i;

    /* renamed from: j */
    private float f6926j;

    /* renamed from: k */
    private Handler f6927k;

    /* renamed from: l */
    private Runnable f6928l;

    /* renamed from: com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle$a */
    class RunnableC1513a implements Runnable {
        RunnableC1513a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultScrollHandle.this.mo8363e();
        }
    }

    public DefaultScrollHandle(Context context) {
        this(context, false);
    }

    public DefaultScrollHandle(Context context, boolean z5) {
        super(context);
        this.f6921c = 0.0f;
        this.f6927k = new Handler();
        this.f6928l = new RunnableC1513a();
        this.f6923g = context;
        this.f6924h = z5;
        this.f6922f = new TextView(context);
        setVisibility(4);
        setTextColor(-16777216);
        setTextSize(16);
    }

    /* renamed from: f */
    private void m8357f() {
        float x5;
        float width;
        int width2;
        if (this.f6925i.m8227D()) {
            x5 = getY();
            width = getHeight();
            width2 = this.f6925i.getHeight();
        } else {
            x5 = getX();
            width = getWidth();
            width2 = this.f6925i.getWidth();
        }
        this.f6921c = ((x5 + this.f6921c) / width2) * width;
    }

    /* renamed from: g */
    private boolean m8358g() {
        PDFView pDFView = this.f6925i;
        return (pDFView == null || pDFView.getPageCount() <= 0 || this.f6925i.m8255m()) ? false : true;
    }

    private void setPosition(float f6) {
        if (Float.isInfinite(f6) || Float.isNaN(f6)) {
            return;
        }
        float height = this.f6925i.m8227D() ? this.f6925i.getHeight() : this.f6925i.getWidth();
        float f7 = f6 - this.f6921c;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        } else if (f7 > height - C2938d.m15063a(this.f6923g, 40)) {
            f7 = height - C2938d.m15063a(this.f6923g, 40);
        }
        if (this.f6925i.m8227D()) {
            setY(f7);
        } else {
            setX(f7);
        }
        m8357f();
        invalidate();
    }

    @Override // p067j2.InterfaceC2601a
    /* renamed from: a */
    public void mo8359a() {
        setVisibility(0);
    }

    @Override // p067j2.InterfaceC2601a
    /* renamed from: b */
    public void mo8360b() {
        this.f6927k.postDelayed(this.f6928l, 1000L);
    }

    @Override // p067j2.InterfaceC2601a
    /* renamed from: c */
    public void mo8361c() {
        this.f6925i.removeView(this);
    }

    @Override // p067j2.InterfaceC2601a
    /* renamed from: d */
    public boolean mo8362d() {
        return getVisibility() == 0;
    }

    @Override // p067j2.InterfaceC2601a
    /* renamed from: e */
    public void mo8363e() {
        setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.m8358g()
            if (r0 != 0) goto Lb
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Lb:
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 == r1) goto L25
            r2 = 2
            if (r0 == r2) goto L56
            r2 = 3
            if (r0 == r2) goto L25
            r2 = 5
            if (r0 == r2) goto L2e
            r2 = 6
            if (r0 == r2) goto L25
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L25:
            r4.mo8360b()
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f6925i
            r5.m8241T()
            return r1
        L2e:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f6925i
            r0.m8247Z()
            android.os.Handler r0 = r4.f6927k
            java.lang.Runnable r2 = r4.f6928l
            r0.removeCallbacks(r2)
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f6925i
            boolean r0 = r0.m8227D()
            if (r0 == 0) goto L4b
            float r0 = r5.getRawY()
            float r2 = r4.getY()
            goto L53
        L4b:
            float r0 = r5.getRawX()
            float r2 = r4.getX()
        L53:
            float r0 = r0 - r2
            r4.f6926j = r0
        L56:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f6925i
            boolean r0 = r0.m8227D()
            r2 = 0
            if (r0 == 0) goto L75
            float r5 = r5.getRawY()
            float r0 = r4.f6926j
            float r5 = r5 - r0
            float r0 = r4.f6921c
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f6925i
            float r0 = r4.f6921c
            int r3 = r4.getHeight()
            goto L8a
        L75:
            float r5 = r5.getRawX()
            float r0 = r4.f6926j
            float r5 = r5 - r0
            float r0 = r4.f6921c
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f6925i
            float r0 = r4.f6921c
            int r3 = r4.getWidth()
        L8a:
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.setPositionOffset(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // p067j2.InterfaceC2601a
    public void setPageNum(int i6) {
        String valueOf = String.valueOf(i6);
        if (this.f6922f.getText().equals(valueOf)) {
            return;
        }
        this.f6922f.setText(valueOf);
    }

    @Override // p067j2.InterfaceC2601a
    public void setScroll(float f6) {
        if (mo8362d()) {
            this.f6927k.removeCallbacks(this.f6928l);
        } else {
            mo8359a();
        }
        PDFView pDFView = this.f6925i;
        if (pDFView != null) {
            setPosition((pDFView.m8227D() ? this.f6925i.getHeight() : this.f6925i.getWidth()) * f6);
        }
    }

    public void setTextColor(int i6) {
        this.f6922f.setTextColor(i6);
    }

    public void setTextSize(int i6) {
        this.f6922f.setTextSize(1, i6);
    }

    @Override // p067j2.InterfaceC2601a
    public void setupLayout(PDFView pDFView) {
        Drawable m2899d;
        int i6;
        int i7 = 65;
        int i8 = 40;
        if (!pDFView.m8227D()) {
            if (this.f6924h) {
                m2899d = C0502a.m2899d(this.f6923g, C1511g.default_scroll_handle_top);
                i6 = 10;
            } else {
                m2899d = C0502a.m2899d(this.f6923g, C1511g.default_scroll_handle_bottom);
                i6 = 12;
            }
            i7 = 40;
            i8 = 65;
        } else if (this.f6924h) {
            m2899d = C0502a.m2899d(this.f6923g, C1511g.default_scroll_handle_left);
            i6 = 9;
        } else {
            m2899d = C0502a.m2899d(this.f6923g, C1511g.default_scroll_handle_right);
            i6 = 11;
        }
        setBackground(m2899d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C2938d.m15063a(this.f6923g, i7), C2938d.m15063a(this.f6923g, i8));
        layoutParams.setMargins(0, 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        addView(this.f6922f, layoutParams2);
        layoutParams.addRule(i6);
        pDFView.addView(this, layoutParams);
        this.f6925i = pDFView;
    }
}
