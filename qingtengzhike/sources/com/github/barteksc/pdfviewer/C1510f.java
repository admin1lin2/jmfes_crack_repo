package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseBooleanArray;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.shockwave.pdfium.C2335a;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p081l2.C2937c;
import p123r3.C3302a;

/* renamed from: com.github.barteksc.pdfviewer.f */
/* loaded from: classes.dex */
class C1510f {

    /* renamed from: t */
    private static final Object f6882t = new Object();

    /* renamed from: a */
    private C2335a f6883a;

    /* renamed from: b */
    private PdfiumCore f6884b;

    /* renamed from: k */
    private boolean f6893k;

    /* renamed from: l */
    private int f6894l;

    /* renamed from: m */
    private boolean f6895m;

    /* renamed from: q */
    private final FitPolicy f6899q;

    /* renamed from: r */
    private final boolean f6900r;

    /* renamed from: s */
    private int[] f6901s;

    /* renamed from: c */
    private int f6885c = 0;

    /* renamed from: d */
    private List<Size> f6886d = new ArrayList();

    /* renamed from: e */
    private List<C3302a> f6887e = new ArrayList();

    /* renamed from: f */
    private SparseBooleanArray f6888f = new SparseBooleanArray();

    /* renamed from: g */
    private Size f6889g = new Size(0, 0);

    /* renamed from: h */
    private Size f6890h = new Size(0, 0);

    /* renamed from: i */
    private C3302a f6891i = new C3302a(0.0f, 0.0f);

    /* renamed from: j */
    private C3302a f6892j = new C3302a(0.0f, 0.0f);

    /* renamed from: n */
    private List<Float> f6896n = new ArrayList();

    /* renamed from: o */
    private List<Float> f6897o = new ArrayList();

    /* renamed from: p */
    private float f6898p = 0.0f;

    C1510f(PdfiumCore pdfiumCore, C2335a c2335a, FitPolicy fitPolicy, Size size, int[] iArr, boolean z5, int i6, boolean z6, boolean z7) {
        this.f6884b = pdfiumCore;
        this.f6883a = c2335a;
        this.f6899q = fitPolicy;
        this.f6901s = iArr;
        this.f6893k = z5;
        this.f6894l = i6;
        this.f6895m = z6;
        this.f6900r = z7;
        m8324A(size);
    }

    /* renamed from: A */
    private void m8324A(Size size) {
        int[] iArr = this.f6901s;
        this.f6885c = iArr != null ? iArr.length : this.f6884b.m12460d(this.f6883a);
        for (int i6 = 0; i6 < this.f6885c; i6++) {
            Size m12462f = this.f6884b.m12462f(this.f6883a, m8330c(i6));
            if (m12462f.m12474b() > this.f6889g.m12474b()) {
                this.f6889g = m12462f;
            }
            if (m12462f.m12473a() > this.f6890h.m12473a()) {
                this.f6890h = m12462f;
            }
            this.f6886d.add(m12462f);
        }
        m8349y(size);
    }

    /* renamed from: v */
    private void m8325v(Size size) {
        float m12474b;
        float m16623b;
        this.f6897o.clear();
        for (int i6 = 0; i6 < m8343p(); i6++) {
            C3302a c3302a = this.f6887e.get(i6);
            if (this.f6893k) {
                m12474b = size.m12473a();
                m16623b = c3302a.m16622a();
            } else {
                m12474b = size.m12474b();
                m16623b = c3302a.m16623b();
            }
            float max = Math.max(0.0f, m12474b - m16623b);
            if (i6 < m8343p() - 1) {
                max += this.f6894l;
            }
            this.f6897o.add(Float.valueOf(max));
        }
    }

    /* renamed from: w */
    private void m8326w() {
        float f6;
        float f7 = 0.0f;
        for (int i6 = 0; i6 < m8343p(); i6++) {
            C3302a c3302a = this.f6887e.get(i6);
            f7 += this.f6893k ? c3302a.m16622a() : c3302a.m16623b();
            if (this.f6895m) {
                f6 = this.f6897o.get(i6).floatValue();
            } else if (i6 < m8343p() - 1) {
                f6 = this.f6894l;
            }
            f7 += f6;
        }
        this.f6898p = f7;
    }

    /* renamed from: x */
    private void m8327x() {
        float f6;
        this.f6896n.clear();
        float f7 = 0.0f;
        for (int i6 = 0; i6 < m8343p(); i6++) {
            C3302a c3302a = this.f6887e.get(i6);
            float m16622a = this.f6893k ? c3302a.m16622a() : c3302a.m16623b();
            if (this.f6895m) {
                f7 += this.f6897o.get(i6).floatValue() / 2.0f;
                if (i6 == 0) {
                    f7 -= this.f6894l / 2.0f;
                } else if (i6 == m8343p() - 1) {
                    f7 += this.f6894l / 2.0f;
                }
                this.f6896n.add(Float.valueOf(f7));
                f6 = this.f6897o.get(i6).floatValue() / 2.0f;
            } else {
                this.f6896n.add(Float.valueOf(f7));
                f6 = this.f6894l;
            }
            f7 += m16622a + f6;
        }
    }

    /* renamed from: a */
    public int m8328a(int i6) {
        int m8343p;
        if (i6 <= 0) {
            return 0;
        }
        int[] iArr = this.f6901s;
        if (iArr != null) {
            if (i6 >= iArr.length) {
                m8343p = iArr.length;
                return m8343p - 1;
            }
            return i6;
        }
        if (i6 >= m8343p()) {
            m8343p = m8343p();
            return m8343p - 1;
        }
        return i6;
    }

    /* renamed from: b */
    public void m8329b() {
        C2335a c2335a;
        PdfiumCore pdfiumCore = this.f6884b;
        if (pdfiumCore != null && (c2335a = this.f6883a) != null) {
            pdfiumCore.m12458a(c2335a);
        }
        this.f6883a = null;
        this.f6901s = null;
    }

    /* renamed from: c */
    public int m8330c(int i6) {
        int i7;
        int[] iArr = this.f6901s;
        if (iArr == null) {
            i7 = i6;
        } else {
            if (i6 < 0 || i6 >= iArr.length) {
                return -1;
            }
            i7 = iArr[i6];
        }
        if (i7 < 0 || i6 >= m8343p()) {
            return -1;
        }
        return i7;
    }

    /* renamed from: d */
    public List<C2335a.a> m8331d() {
        C2335a c2335a = this.f6883a;
        return c2335a == null ? new ArrayList() : this.f6884b.m12463g(c2335a);
    }

    /* renamed from: e */
    public float m8332e(float f6) {
        return this.f6898p * f6;
    }

    /* renamed from: f */
    public float m8333f() {
        return m8334g().m16622a();
    }

    /* renamed from: g */
    public C3302a m8334g() {
        return this.f6893k ? this.f6892j : this.f6891i;
    }

    /* renamed from: h */
    public float m8335h() {
        return m8334g().m16623b();
    }

    /* renamed from: i */
    public C2335a.c m8336i() {
        C2335a c2335a = this.f6883a;
        if (c2335a == null) {
            return null;
        }
        return this.f6884b.m12459b(c2335a);
    }

    /* renamed from: j */
    public int m8337j(float f6, float f7) {
        int i6 = 0;
        for (int i7 = 0; i7 < m8343p() && (this.f6896n.get(i7).floatValue() * f7) - (m8342o(i7, f7) / 2.0f) < f6; i7++) {
            i6++;
        }
        int i8 = i6 - 1;
        if (i8 >= 0) {
            return i8;
        }
        return 0;
    }

    /* renamed from: k */
    public float m8338k(int i6, float f6) {
        C3302a m8341n = m8341n(i6);
        return (this.f6893k ? m8341n.m16622a() : m8341n.m16623b()) * f6;
    }

    /* renamed from: l */
    public List<C2335a.b> m8339l(int i6) {
        return this.f6884b.m12461e(this.f6883a, m8330c(i6));
    }

    /* renamed from: m */
    public float m8340m(int i6, float f6) {
        if (m8330c(i6) < 0) {
            return 0.0f;
        }
        return this.f6896n.get(i6).floatValue() * f6;
    }

    /* renamed from: n */
    public C3302a m8341n(int i6) {
        return m8330c(i6) < 0 ? new C3302a(0.0f, 0.0f) : this.f6887e.get(i6);
    }

    /* renamed from: o */
    public float m8342o(int i6, float f6) {
        return (this.f6895m ? this.f6897o.get(i6).floatValue() : this.f6894l) * f6;
    }

    /* renamed from: p */
    public int m8343p() {
        return this.f6885c;
    }

    /* renamed from: q */
    public C3302a m8344q(int i6, float f6) {
        C3302a m8341n = m8341n(i6);
        return new C3302a(m8341n.m16623b() * f6, m8341n.m16622a() * f6);
    }

    /* renamed from: r */
    public float m8345r(int i6, float f6) {
        float m8333f;
        float m16622a;
        C3302a m8341n = m8341n(i6);
        if (this.f6893k) {
            m8333f = m8335h();
            m16622a = m8341n.m16623b();
        } else {
            m8333f = m8333f();
            m16622a = m8341n.m16622a();
        }
        return (f6 * (m8333f - m16622a)) / 2.0f;
    }

    /* renamed from: s */
    public RectF m8346s(int i6, int i7, int i8, int i9, int i10, RectF rectF) {
        return this.f6884b.m12465i(this.f6883a, m8330c(i6), i7, i8, i9, i10, 0, rectF);
    }

    /* renamed from: t */
    public boolean m8347t(int i6) {
        int m8330c = m8330c(i6);
        if (m8330c < 0) {
            return false;
        }
        synchronized (f6882t) {
            if (this.f6888f.indexOfKey(m8330c) >= 0) {
                return false;
            }
            try {
                this.f6884b.m12467k(this.f6883a, m8330c);
                this.f6888f.put(m8330c, true);
                return true;
            } catch (Exception e6) {
                this.f6888f.put(m8330c, false);
                throw new PageRenderingException(i6, e6);
            }
        }
    }

    /* renamed from: u */
    public boolean m8348u(int i6) {
        return !this.f6888f.get(m8330c(i6), false);
    }

    /* renamed from: y */
    public void m8349y(Size size) {
        this.f6887e.clear();
        C2937c c2937c = new C2937c(this.f6899q, this.f6889g, this.f6890h, size, this.f6900r);
        this.f6892j = c2937c.m15062g();
        this.f6891i = c2937c.m15061f();
        Iterator<Size> it = this.f6886d.iterator();
        while (it.hasNext()) {
            this.f6887e.add(c2937c.m15060a(it.next()));
        }
        if (this.f6895m) {
            m8325v(size);
        }
        m8326w();
        m8327x();
    }

    /* renamed from: z */
    public void m8350z(Bitmap bitmap, int i6, Rect rect, boolean z5) {
        this.f6884b.m12468m(this.f6883a, bitmap, m8330c(i6), rect.left, rect.top, rect.width(), rect.height(), z5);
    }
}
