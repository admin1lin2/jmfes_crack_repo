package com.jmfes.digitalpen;

import android.widget.OverScroller;
import com.github.barteksc.pdfviewer.PDFView;

/* renamed from: com.jmfes.digitalpen.i0 */
/* loaded from: classes.dex */
class C2273i0 {

    /* renamed from: a */
    private PDFView f10991a;

    /* renamed from: b */
    private OverScroller f10992b;

    /* renamed from: c */
    private boolean f10993c = false;

    /* renamed from: d */
    private boolean f10994d = false;

    public C2273i0(PDFView pDFView) {
        this.f10991a = pDFView;
        this.f10992b = new OverScroller(pDFView.getContext());
    }

    /* renamed from: a */
    public boolean m12325a() {
        return this.f10993c || this.f10994d;
    }

    /* renamed from: b */
    public void m12326b() {
        this.f10993c = false;
        this.f10992b.forceFinished(true);
    }
}
