package com.github.barteksc.pdfviewer;

import android.os.AsyncTask;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import java.lang.ref.WeakReference;
import p074k2.InterfaceC2619a;

/* renamed from: com.github.barteksc.pdfviewer.c */
/* loaded from: classes.dex */
class AsyncTaskC1507c extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a */
    private boolean f6847a = false;

    /* renamed from: b */
    private WeakReference<PDFView> f6848b;

    /* renamed from: c */
    private PdfiumCore f6849c;

    /* renamed from: d */
    private String f6850d;

    /* renamed from: e */
    private InterfaceC2619a f6851e;

    /* renamed from: f */
    private int[] f6852f;

    /* renamed from: g */
    private C1510f f6853g;

    AsyncTaskC1507c(InterfaceC2619a interfaceC2619a, String str, int[] iArr, PDFView pDFView, PdfiumCore pdfiumCore) {
        this.f6851e = interfaceC2619a;
        this.f6852f = iArr;
        this.f6848b = new WeakReference<>(pDFView);
        this.f6850d = str;
        this.f6849c = pdfiumCore;
    }

    /* renamed from: b */
    private Size m8305b(PDFView pDFView) {
        return new Size(pDFView.getWidth(), pDFView.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        try {
            PDFView pDFView = this.f6848b.get();
            if (pDFView == null) {
                return new NullPointerException("pdfView == null");
            }
            this.f6853g = new C1510f(this.f6849c, this.f6851e.mo13917a(pDFView.getContext(), this.f6849c, this.f6850d), pDFView.getPageFitPolicy(), m8305b(pDFView), this.f6852f, pDFView.m8227D(), pDFView.getSpacingPx(), pDFView.m8264x(), pDFView.m8224A());
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        PDFView pDFView = this.f6848b.get();
        if (pDFView != null) {
            if (th != null) {
                pDFView.m8232K(th);
            } else {
                if (this.f6847a) {
                    return;
                }
                pDFView.m8231J(this.f6853g);
            }
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        this.f6847a = true;
    }
}
