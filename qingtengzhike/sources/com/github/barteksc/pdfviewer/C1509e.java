package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import java.util.Iterator;
import java.util.List;
import p081l2.C2935a;
import p081l2.C2936b;
import p081l2.C2938d;
import p123r3.C3302a;

/* renamed from: com.github.barteksc.pdfviewer.e */
/* loaded from: classes.dex */
class C1509e {

    /* renamed from: a */
    private PDFView f6861a;

    /* renamed from: b */
    private int f6862b;

    /* renamed from: c */
    private float f6863c;

    /* renamed from: d */
    private float f6864d;

    /* renamed from: e */
    private float f6865e;

    /* renamed from: f */
    private float f6866f;

    /* renamed from: g */
    private float f6867g;

    /* renamed from: h */
    private float f6868h;

    /* renamed from: i */
    private final RectF f6869i = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* renamed from: j */
    private final int f6870j;

    /* renamed from: com.github.barteksc.pdfviewer.e$b */
    private class b {

        /* renamed from: a */
        int f6871a;

        /* renamed from: b */
        int f6872b;

        private b() {
        }

        public String toString() {
            return "GridSize{rows=" + this.f6871a + ", cols=" + this.f6872b + '}';
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.e$c */
    private class c {

        /* renamed from: a */
        int f6874a;

        /* renamed from: b */
        int f6875b;

        private c() {
        }

        public String toString() {
            return "Holder{row=" + this.f6874a + ", col=" + this.f6875b + '}';
        }
    }

    /* renamed from: com.github.barteksc.pdfviewer.e$d */
    private class d {

        /* renamed from: a */
        int f6877a = 0;

        /* renamed from: b */
        b f6878b;

        /* renamed from: c */
        c f6879c;

        /* renamed from: d */
        c f6880d;

        d() {
            this.f6878b = new b();
            this.f6879c = new c();
            this.f6880d = new c();
        }

        public String toString() {
            return "RenderRange{page=" + this.f6877a + ", gridSize=" + this.f6878b + ", leftTop=" + this.f6879c + ", rightBottom=" + this.f6880d + '}';
        }
    }

    C1509e(PDFView pDFView) {
        this.f6861a = pDFView;
        this.f6870j = C2938d.m15063a(pDFView.getContext(), C2935a.f12862d);
    }

    /* renamed from: a */
    private void m8316a(b bVar) {
        float f6 = 1.0f / bVar.f6872b;
        this.f6865e = f6;
        float f7 = 1.0f / bVar.f6871a;
        this.f6866f = f7;
        float f8 = C2935a.f12861c;
        this.f6867g = f8 / f6;
        this.f6868h = f8 / f7;
    }

    /* renamed from: b */
    private void m8317b(b bVar, int i6) {
        C3302a m8341n = this.f6861a.f6791l.m8341n(i6);
        float m16623b = 1.0f / m8341n.m16623b();
        float m16622a = (C2935a.f12861c * (1.0f / m8341n.m16622a())) / this.f6861a.getZoom();
        float zoom = (C2935a.f12861c * m16623b) / this.f6861a.getZoom();
        bVar.f6871a = C2936b.m15051a(1.0f / m16622a);
        bVar.f6872b = C2936b.m15051a(1.0f / zoom);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0181  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.github.barteksc.pdfviewer.C1509e.d> m8318c(float r20, float r21, float r22, float r23) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.C1509e.m8318c(float, float, float, float):java.util.List");
    }

    /* renamed from: d */
    private boolean m8319d(int i6, int i7, int i8, float f6, float f7) {
        float f8 = i8 * f6;
        float f9 = i7 * f7;
        float f10 = this.f6867g;
        float f11 = this.f6868h;
        float f12 = f8 + f6 > 1.0f ? 1.0f - f8 : f6;
        float f13 = f9 + f7 > 1.0f ? 1.0f - f9 : f7;
        float f14 = f10 * f12;
        float f15 = f11 * f13;
        RectF rectF = new RectF(f8, f9, f12 + f8, f13 + f9);
        if (f14 <= 0.0f || f15 <= 0.0f) {
            return false;
        }
        if (!this.f6861a.f6788i.m8303k(i6, rectF, this.f6862b)) {
            PDFView pDFView = this.f6861a;
            pDFView.f6800u.m8354b(i6, f14, f15, rectF, false, this.f6862b, pDFView.m8265y(), this.f6861a.m8263w());
        }
        this.f6862b++;
        return true;
    }

    /* renamed from: e */
    private int m8320e(int i6, int i7, int i8, int i9, int i10, int i11) {
        int i12 = 0;
        while (i7 <= i8) {
            for (int i13 = i9; i13 <= i10; i13++) {
                if (m8319d(i6, i7, i13, this.f6865e, this.f6866f)) {
                    i12++;
                }
                if (i12 >= i11) {
                    return i12;
                }
            }
            i7++;
        }
        return i12;
    }

    /* renamed from: g */
    private void m8321g(int i6) {
        C3302a m8341n = this.f6861a.f6791l.m8341n(i6);
        float m16623b = m8341n.m16623b() * C2935a.f12860b;
        float m16622a = m8341n.m16622a() * C2935a.f12860b;
        if (this.f6861a.f6788i.m8298d(i6, this.f6869i)) {
            return;
        }
        PDFView pDFView = this.f6861a;
        pDFView.f6800u.m8354b(i6, m16623b, m16622a, this.f6869i, true, 0, pDFView.m8265y(), this.f6861a.m8263w());
    }

    /* renamed from: h */
    private void m8322h() {
        float f6 = this.f6870j;
        float f7 = this.f6863c;
        float f8 = this.f6864d;
        List<d> m8318c = m8318c((-f7) + f6, (-f8) + f6, ((-f7) - this.f6861a.getWidth()) - f6, ((-f8) - this.f6861a.getHeight()) - f6);
        Iterator<d> it = m8318c.iterator();
        while (it.hasNext()) {
            m8321g(it.next().f6877a);
        }
        int i6 = 0;
        for (d dVar : m8318c) {
            m8316a(dVar.f6878b);
            int i7 = dVar.f6877a;
            c cVar = dVar.f6879c;
            int i8 = cVar.f6874a;
            c cVar2 = dVar.f6880d;
            i6 += m8320e(i7, i8, cVar2.f6874a, cVar.f6875b, cVar2.f6875b, C2935a.a.f12863a - i6);
            if (i6 >= C2935a.a.f12863a) {
                return;
            }
        }
    }

    /* renamed from: f */
    void m8323f() {
        this.f6862b = 1;
        this.f6863c = -C2936b.m15054d(this.f6861a.getCurrentXOffset(), 0.0f);
        this.f6864d = -C2936b.m15054d(this.f6861a.getCurrentYOffset(), 0.0f);
        m8322h();
    }
}
