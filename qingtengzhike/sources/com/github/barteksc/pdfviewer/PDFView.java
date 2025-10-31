package com.github.barteksc.pdfviewer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.github.barteksc.pdfviewer.util.SnapEdge;
import com.shockwave.pdfium.C2335a;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p046g2.C2474a;
import p046g2.InterfaceC2475b;
import p053h2.C2497a;
import p053h2.InterfaceC2498b;
import p053h2.InterfaceC2500d;
import p053h2.InterfaceC2502f;
import p060i2.C2537b;
import p067j2.InterfaceC2601a;
import p074k2.C2620b;
import p074k2.InterfaceC2619a;
import p081l2.C2935a;
import p081l2.C2936b;
import p081l2.C2938d;
import p123r3.C3302a;

/* loaded from: classes.dex */
public class PDFView extends RelativeLayout {

    /* renamed from: V */
    private static final String f6762V = "PDFView";

    /* renamed from: A */
    private boolean f6763A;

    /* renamed from: B */
    private int f6764B;

    /* renamed from: C */
    private boolean f6765C;

    /* renamed from: D */
    private boolean f6766D;

    /* renamed from: E */
    private boolean f6767E;

    /* renamed from: F */
    private boolean f6768F;

    /* renamed from: G */
    private boolean f6769G;

    /* renamed from: H */
    private PdfiumCore f6770H;

    /* renamed from: I */
    private InterfaceC2601a f6771I;

    /* renamed from: J */
    private boolean f6772J;

    /* renamed from: K */
    private boolean f6773K;

    /* renamed from: L */
    private boolean f6774L;

    /* renamed from: M */
    private boolean f6775M;

    /* renamed from: N */
    private boolean f6776N;

    /* renamed from: O */
    private PaintFlagsDrawFilter f6777O;

    /* renamed from: P */
    private int f6778P;

    /* renamed from: Q */
    private boolean f6779Q;

    /* renamed from: R */
    private boolean f6780R;

    /* renamed from: S */
    private List<Integer> f6781S;

    /* renamed from: T */
    private boolean f6782T;

    /* renamed from: U */
    private C1504b f6783U;

    /* renamed from: c */
    private float f6784c;

    /* renamed from: f */
    private float f6785f;

    /* renamed from: g */
    private float f6786g;

    /* renamed from: h */
    private ScrollDir f6787h;

    /* renamed from: i */
    C1506b f6788i;

    /* renamed from: j */
    private C1505a f6789j;

    /* renamed from: k */
    private GestureDetectorOnGestureListenerC1508d f6790k;

    /* renamed from: l */
    C1510f f6791l;

    /* renamed from: m */
    private int f6792m;

    /* renamed from: n */
    private float f6793n;

    /* renamed from: o */
    private float f6794o;

    /* renamed from: p */
    private float f6795p;

    /* renamed from: q */
    private boolean f6796q;

    /* renamed from: r */
    private State f6797r;

    /* renamed from: s */
    private AsyncTaskC1507c f6798s;

    /* renamed from: t */
    private HandlerThread f6799t;

    /* renamed from: u */
    HandlerC1512h f6800u;

    /* renamed from: v */
    private C1509e f6801v;

    /* renamed from: w */
    C2497a f6802w;

    /* renamed from: x */
    private Paint f6803x;

    /* renamed from: y */
    private Paint f6804y;

    /* renamed from: z */
    private FitPolicy f6805z;

    enum ScrollDir {
        NONE,
        START,
        END
    }

    private enum State {
        DEFAULT,
        LOADED,
        SHOWN,
        ERROR
    }

    /* renamed from: com.github.barteksc.pdfviewer.PDFView$b */
    public class C1504b {

        /* renamed from: a */
        private final InterfaceC2619a f6808a;

        /* renamed from: b */
        private int[] f6809b;

        /* renamed from: c */
        private boolean f6810c;

        /* renamed from: d */
        private boolean f6811d;

        /* renamed from: e */
        private InterfaceC2498b f6812e;

        /* renamed from: f */
        private InterfaceC2498b f6813f;

        /* renamed from: g */
        private InterfaceC2500d f6814g;

        /* renamed from: h */
        private InterfaceC2502f f6815h;

        /* renamed from: i */
        private InterfaceC2475b f6816i;

        /* renamed from: j */
        private int f6817j;

        /* renamed from: k */
        private boolean f6818k;

        /* renamed from: l */
        private boolean f6819l;

        /* renamed from: m */
        private String f6820m;

        /* renamed from: n */
        private InterfaceC2601a f6821n;

        /* renamed from: o */
        private boolean f6822o;

        /* renamed from: p */
        private int f6823p;

        /* renamed from: q */
        private boolean f6824q;

        /* renamed from: r */
        private FitPolicy f6825r;

        /* renamed from: s */
        private boolean f6826s;

        /* renamed from: t */
        private boolean f6827t;

        /* renamed from: u */
        private boolean f6828u;

        /* renamed from: v */
        private boolean f6829v;

        private C1504b(InterfaceC2619a interfaceC2619a) {
            this.f6809b = null;
            this.f6810c = true;
            this.f6811d = true;
            this.f6816i = new C2474a(PDFView.this);
            this.f6817j = 0;
            this.f6818k = false;
            this.f6819l = false;
            this.f6820m = null;
            this.f6821n = null;
            this.f6822o = true;
            this.f6823p = 0;
            this.f6824q = false;
            this.f6825r = FitPolicy.WIDTH;
            this.f6826s = false;
            this.f6827t = false;
            this.f6828u = false;
            this.f6829v = false;
            this.f6808a = interfaceC2619a;
        }

        /* renamed from: a */
        public C1504b m8267a(boolean z5) {
            this.f6824q = z5;
            return this;
        }

        /* renamed from: b */
        public C1504b m8268b(int i6) {
            this.f6817j = i6;
            return this;
        }

        /* renamed from: c */
        public C1504b m8269c(boolean z5) {
            this.f6819l = z5;
            return this;
        }

        /* renamed from: d */
        public C1504b m8270d(boolean z5) {
            this.f6811d = z5;
            return this;
        }

        /* renamed from: e */
        public C1504b m8271e(boolean z5) {
            this.f6810c = z5;
            return this;
        }

        /* renamed from: f */
        public C1504b m8272f(boolean z5) {
            this.f6826s = z5;
            return this;
        }

        /* renamed from: g */
        public void m8273g() {
            if (!PDFView.this.f6782T) {
                PDFView.this.f6783U = this;
                return;
            }
            PDFView.this.m8242U();
            PDFView.this.f6802w.m13383p(this.f6814g);
            PDFView.this.f6802w.m13382o(null);
            PDFView.this.f6802w.m13380m(this.f6812e);
            PDFView.this.f6802w.m13381n(this.f6813f);
            PDFView.this.f6802w.m13385r(this.f6815h);
            PDFView.this.f6802w.m13387t(null);
            PDFView.this.f6802w.m13388u(null);
            PDFView.this.f6802w.m13389v(null);
            PDFView.this.f6802w.m13384q(null);
            PDFView.this.f6802w.m13386s(null);
            PDFView.this.f6802w.m13379l(this.f6816i);
            PDFView.this.setSwipeEnabled(this.f6810c);
            PDFView.this.setNightMode(this.f6829v);
            PDFView.this.m8258r(this.f6811d);
            PDFView.this.setDefaultPage(this.f6817j);
            PDFView.this.setSwipeVertical(!this.f6818k);
            PDFView.this.m8256p(this.f6819l);
            PDFView.this.setScrollHandle(this.f6821n);
            PDFView.this.m8257q(this.f6822o);
            PDFView.this.setSpacing(this.f6823p);
            PDFView.this.setAutoSpacing(this.f6824q);
            PDFView.this.setPageFitPolicy(this.f6825r);
            PDFView.this.setFitEachPage(this.f6826s);
            PDFView.this.setPageSnap(this.f6828u);
            PDFView.this.setPageFling(this.f6827t);
            int[] iArr = this.f6809b;
            if (iArr != null) {
                PDFView.this.m8210I(this.f6808a, this.f6820m, iArr);
            } else {
                PDFView.this.m8209H(this.f6808a, this.f6820m);
            }
        }

        /* renamed from: h */
        public C1504b m8274h(InterfaceC2498b interfaceC2498b) {
            this.f6813f = interfaceC2498b;
            return this;
        }

        /* renamed from: i */
        public C1504b m8275i(InterfaceC2500d interfaceC2500d) {
            this.f6814g = interfaceC2500d;
            return this;
        }

        /* renamed from: j */
        public C1504b m8276j(InterfaceC2502f interfaceC2502f) {
            this.f6815h = interfaceC2502f;
            return this;
        }

        /* renamed from: k */
        public C1504b m8277k(boolean z5) {
            this.f6827t = z5;
            return this;
        }

        /* renamed from: l */
        public C1504b m8278l(boolean z5) {
            this.f6828u = z5;
            return this;
        }

        /* renamed from: m */
        public C1504b m8279m(boolean z5) {
            this.f6818k = z5;
            return this;
        }
    }

    public PDFView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6784c = 1.0f;
        this.f6785f = 1.75f;
        this.f6786g = 3.0f;
        this.f6787h = ScrollDir.NONE;
        this.f6793n = 0.0f;
        this.f6794o = 0.0f;
        this.f6795p = 1.0f;
        this.f6796q = true;
        this.f6797r = State.DEFAULT;
        this.f6802w = new C2497a();
        this.f6805z = FitPolicy.WIDTH;
        this.f6763A = false;
        this.f6764B = 0;
        this.f6765C = true;
        this.f6766D = true;
        this.f6767E = true;
        this.f6768F = false;
        this.f6769G = true;
        this.f6772J = false;
        this.f6773K = false;
        this.f6774L = false;
        this.f6775M = false;
        this.f6776N = true;
        this.f6777O = new PaintFlagsDrawFilter(0, 3);
        this.f6778P = 0;
        this.f6779Q = false;
        this.f6780R = true;
        this.f6781S = new ArrayList(10);
        this.f6782T = false;
        this.f6799t = new HandlerThread("PDF renderer");
        if (isInEditMode()) {
            return;
        }
        this.f6788i = new C1506b();
        C1505a c1505a = new C1505a(this);
        this.f6789j = c1505a;
        this.f6790k = new GestureDetectorOnGestureListenerC1508d(this, c1505a);
        this.f6801v = new C1509e(this);
        this.f6803x = new Paint();
        Paint paint = new Paint();
        this.f6804y = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f6770H = new PdfiumCore(context);
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m8209H(InterfaceC2619a interfaceC2619a, String str) {
        m8210I(interfaceC2619a, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m8210I(InterfaceC2619a interfaceC2619a, String str, int[] iArr) {
        if (!this.f6796q) {
            throw new IllegalStateException("Don't call load on a PDF View without recycling it first.");
        }
        this.f6796q = false;
        AsyncTaskC1507c asyncTaskC1507c = new AsyncTaskC1507c(interfaceC2619a, str, iArr, this, this.f6770H);
        this.f6798s = asyncTaskC1507c;
        asyncTaskC1507c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* renamed from: n */
    private void m8222n(Canvas canvas, C2537b c2537b) {
        float m8340m;
        float m8248a0;
        RectF m13488c = c2537b.m13488c();
        Bitmap m13489d = c2537b.m13489d();
        if (m13489d.isRecycled()) {
            return;
        }
        C3302a m8341n = this.f6791l.m8341n(c2537b.m13487b());
        if (this.f6765C) {
            m8248a0 = this.f6791l.m8340m(c2537b.m13487b(), this.f6795p);
            m8340m = m8248a0(this.f6791l.m8335h() - m8341n.m16623b()) / 2.0f;
        } else {
            m8340m = this.f6791l.m8340m(c2537b.m13487b(), this.f6795p);
            m8248a0 = m8248a0(this.f6791l.m8333f() - m8341n.m16622a()) / 2.0f;
        }
        canvas.translate(m8340m, m8248a0);
        Rect rect = new Rect(0, 0, m13489d.getWidth(), m13489d.getHeight());
        float m8248a02 = m8248a0(m13488c.left * m8341n.m16623b());
        float m8248a03 = m8248a0(m13488c.top * m8341n.m16622a());
        RectF rectF = new RectF((int) m8248a02, (int) m8248a03, (int) (m8248a02 + m8248a0(m13488c.width() * m8341n.m16623b())), (int) (m8248a03 + m8248a0(m13488c.height() * m8341n.m16622a())));
        float f6 = this.f6793n + m8340m;
        float f7 = this.f6794o + m8248a0;
        if (rectF.left + f6 < getWidth() && f6 + rectF.right > 0.0f && rectF.top + f7 < getHeight() && f7 + rectF.bottom > 0.0f) {
            canvas.drawBitmap(m13489d, rect, rectF, this.f6803x);
            if (C2935a.f12859a) {
                this.f6804y.setColor(c2537b.m13487b() % 2 == 0 ? -65536 : -16776961);
                canvas.drawRect(rectF, this.f6804y);
            }
        }
        canvas.translate(-m8340m, -m8248a0);
    }

    /* renamed from: o */
    private void m8223o(Canvas canvas, int i6, InterfaceC2498b interfaceC2498b) {
        float f6;
        if (interfaceC2498b != null) {
            float f7 = 0.0f;
            if (this.f6765C) {
                f6 = this.f6791l.m8340m(i6, this.f6795p);
            } else {
                f7 = this.f6791l.m8340m(i6, this.f6795p);
                f6 = 0.0f;
            }
            canvas.translate(f7, f6);
            C3302a m8341n = this.f6791l.m8341n(i6);
            interfaceC2498b.mo11981a(canvas, m8248a0(m8341n.m16623b()), m8248a0(m8341n.m16622a()), i6);
            canvas.translate(-f7, -f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoSpacing(boolean z5) {
        this.f6779Q = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPage(int i6) {
        this.f6764B = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFitEachPage(boolean z5) {
        this.f6763A = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageFitPolicy(FitPolicy fitPolicy) {
        this.f6805z = fitPolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollHandle(InterfaceC2601a interfaceC2601a) {
        this.f6771I = interfaceC2601a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpacing(int i6) {
        this.f6778P = C2938d.m15063a(getContext(), i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwipeVertical(boolean z5) {
        this.f6765C = z5;
    }

    /* renamed from: A */
    public boolean m8224A() {
        return this.f6763A;
    }

    /* renamed from: B */
    public boolean m8225B() {
        return this.f6780R;
    }

    /* renamed from: C */
    public boolean m8226C() {
        return this.f6766D;
    }

    /* renamed from: D */
    public boolean m8227D() {
        return this.f6765C;
    }

    /* renamed from: E */
    public boolean m8228E() {
        return this.f6795p != this.f6784c;
    }

    /* renamed from: F */
    public void m8229F(int i6) {
        m8230G(i6, false);
    }

    /* renamed from: G */
    public void m8230G(int i6, boolean z5) {
        C1510f c1510f = this.f6791l;
        if (c1510f == null) {
            return;
        }
        int m8328a = c1510f.m8328a(i6);
        float f6 = m8328a == 0 ? 0.0f : -this.f6791l.m8340m(m8328a, this.f6795p);
        if (this.f6765C) {
            if (z5) {
                this.f6789j.m8289j(this.f6794o, f6);
            } else {
                m8236O(this.f6793n, f6);
            }
        } else if (z5) {
            this.f6789j.m8288i(this.f6793n, f6);
        } else {
            m8236O(f6, this.f6794o);
        }
        m8245X(m8328a);
    }

    /* renamed from: J */
    void m8231J(C1510f c1510f) {
        this.f6797r = State.LOADED;
        this.f6791l = c1510f;
        if (!this.f6799t.isAlive()) {
            this.f6799t.start();
        }
        HandlerC1512h handlerC1512h = new HandlerC1512h(this.f6799t.getLooper(), this);
        this.f6800u = handlerC1512h;
        handlerC1512h.m8355e();
        InterfaceC2601a interfaceC2601a = this.f6771I;
        if (interfaceC2601a != null) {
            interfaceC2601a.setupLayout(this);
            this.f6772J = true;
        }
        this.f6790k.m8315d();
        this.f6802w.m13369b(c1510f.m8343p());
        m8230G(this.f6764B, false);
    }

    /* renamed from: K */
    void m8232K(Throwable th) {
        this.f6797r = State.ERROR;
        this.f6802w.m13378k();
        m8242U();
        invalidate();
        Log.e(f6762V, "load pdf error", th);
    }

    /* renamed from: L */
    void m8233L() {
        float f6;
        int width;
        if (this.f6791l.m8343p() == 0) {
            return;
        }
        if (this.f6765C) {
            f6 = this.f6794o;
            width = getHeight();
        } else {
            f6 = this.f6793n;
            width = getWidth();
        }
        int m8337j = this.f6791l.m8337j(-(f6 - (width / 2.0f)), this.f6795p);
        if (m8337j < 0 || m8337j > this.f6791l.m8343p() - 1 || m8337j == getCurrentPage()) {
            m8234M();
        } else {
            m8245X(m8337j);
        }
    }

    /* renamed from: M */
    public void m8234M() {
        HandlerC1512h handlerC1512h;
        if (this.f6791l == null || (handlerC1512h = this.f6800u) == null) {
            return;
        }
        handlerC1512h.removeMessages(1);
        this.f6788i.m8301i();
        this.f6801v.m8323f();
        m8243V();
    }

    /* renamed from: N */
    public void m8235N(float f6, float f7) {
        m8236O(this.f6793n + f6, this.f6794o + f7);
    }

    /* renamed from: O */
    public void m8236O(float f6, float f7) {
        m8237P(f6, f7, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r7 > r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        r0 = com.github.barteksc.pdfviewer.PDFView.ScrollDir.START;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        r0 = com.github.barteksc.pdfviewer.PDFView.ScrollDir.NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f0, code lost:
    
        if (r6 > r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004c  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8237P(float r6, float r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.PDFView.m8237P(float, float, boolean):void");
    }

    /* renamed from: Q */
    public void m8238Q(C2537b c2537b) {
        if (this.f6797r == State.LOADED) {
            this.f6797r = State.SHOWN;
            this.f6802w.m13374g(this.f6791l.m8343p());
        }
        if (c2537b.m13490e()) {
            this.f6788i.m8297c(c2537b);
        } else {
            this.f6788i.m8296b(c2537b);
        }
        m8243V();
    }

    /* renamed from: R */
    void m8239R(PageRenderingException pageRenderingException) {
        if (this.f6802w.m13372e(pageRenderingException.getPage(), pageRenderingException.getCause())) {
            return;
        }
        Log.e(f6762V, "Cannot open page " + pageRenderingException.getPage(), pageRenderingException.getCause());
    }

    /* renamed from: S */
    public boolean m8240S() {
        float f6 = -this.f6791l.m8340m(this.f6792m, this.f6795p);
        float m8338k = f6 - this.f6791l.m8338k(this.f6792m, this.f6795p);
        if (m8227D()) {
            float f7 = this.f6794o;
            return f6 > f7 && m8338k < f7 - ((float) getHeight());
        }
        float f8 = this.f6793n;
        return f6 > f8 && m8338k < f8 - ((float) getWidth());
    }

    /* renamed from: T */
    public void m8241T() {
        C1510f c1510f;
        int m8259s;
        SnapEdge m8260t;
        if (!this.f6769G || (c1510f = this.f6791l) == null || c1510f.m8343p() == 0 || (m8260t = m8260t((m8259s = m8259s(this.f6793n, this.f6794o)))) == SnapEdge.NONE) {
            return;
        }
        float m8246Y = m8246Y(m8259s, m8260t);
        if (this.f6765C) {
            this.f6789j.m8289j(this.f6794o, -m8246Y);
        } else {
            this.f6789j.m8288i(this.f6793n, -m8246Y);
        }
    }

    /* renamed from: U */
    public void m8242U() {
        this.f6783U = null;
        this.f6789j.m8291l();
        this.f6790k.m8314c();
        HandlerC1512h handlerC1512h = this.f6800u;
        if (handlerC1512h != null) {
            handlerC1512h.m8356f();
            this.f6800u.removeMessages(1);
        }
        AsyncTaskC1507c asyncTaskC1507c = this.f6798s;
        if (asyncTaskC1507c != null) {
            asyncTaskC1507c.cancel(true);
        }
        this.f6788i.m8302j();
        InterfaceC2601a interfaceC2601a = this.f6771I;
        if (interfaceC2601a != null && this.f6772J) {
            interfaceC2601a.mo8361c();
        }
        C1510f c1510f = this.f6791l;
        if (c1510f != null) {
            c1510f.m8329b();
            this.f6791l = null;
        }
        this.f6800u = null;
        this.f6771I = null;
        this.f6772J = false;
        this.f6794o = 0.0f;
        this.f6793n = 0.0f;
        this.f6795p = 1.0f;
        this.f6796q = true;
        this.f6802w = new C2497a();
        this.f6797r = State.DEFAULT;
    }

    /* renamed from: V */
    void m8243V() {
        invalidate();
    }

    /* renamed from: W */
    public void m8244W() {
        m8252e0(this.f6784c);
    }

    /* renamed from: X */
    void m8245X(int i6) {
        if (this.f6796q) {
            return;
        }
        this.f6792m = this.f6791l.m8328a(i6);
        m8234M();
        if (this.f6771I != null && !m8255m()) {
            this.f6771I.setPageNum(this.f6792m + 1);
        }
        this.f6802w.m13371d(this.f6792m, this.f6791l.m8343p());
    }

    /* renamed from: Y */
    float m8246Y(int i6, SnapEdge snapEdge) {
        float f6;
        float m8340m = this.f6791l.m8340m(i6, this.f6795p);
        float height = this.f6765C ? getHeight() : getWidth();
        float m8338k = this.f6791l.m8338k(i6, this.f6795p);
        if (snapEdge == SnapEdge.CENTER) {
            f6 = m8340m - (height / 2.0f);
            m8338k /= 2.0f;
        } else {
            if (snapEdge != SnapEdge.END) {
                return m8340m;
            }
            f6 = m8340m - height;
        }
        return f6 + m8338k;
    }

    /* renamed from: Z */
    public void m8247Z() {
        this.f6789j.m8292m();
    }

    /* renamed from: a0 */
    public float m8248a0(float f6) {
        return f6 * this.f6795p;
    }

    /* renamed from: b0 */
    public void m8249b0(float f6, PointF pointF) {
        m8250c0(this.f6795p * f6, pointF);
    }

    /* renamed from: c0 */
    public void m8250c0(float f6, PointF pointF) {
        float f7 = f6 / this.f6795p;
        m8251d0(f6);
        float f8 = this.f6793n * f7;
        float f9 = this.f6794o * f7;
        float f10 = pointF.x;
        float f11 = pointF.y;
        m8236O(f8 + (f10 - (f10 * f7)), f9 + (f11 - (f7 * f11)));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i6) {
        C1510f c1510f = this.f6791l;
        if (c1510f == null) {
            return true;
        }
        if (this.f6765C) {
            if (i6 >= 0 || this.f6793n >= 0.0f) {
                return i6 > 0 && this.f6793n + m8248a0(c1510f.m8335h()) > ((float) getWidth());
            }
            return true;
        }
        if (i6 >= 0 || this.f6793n >= 0.0f) {
            return i6 > 0 && this.f6793n + c1510f.m8332e(this.f6795p) > ((float) getWidth());
        }
        return true;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i6) {
        C1510f c1510f = this.f6791l;
        if (c1510f == null) {
            return true;
        }
        if (this.f6765C) {
            if (i6 >= 0 || this.f6794o >= 0.0f) {
                return i6 > 0 && this.f6794o + c1510f.m8332e(this.f6795p) > ((float) getHeight());
            }
            return true;
        }
        if (i6 >= 0 || this.f6794o >= 0.0f) {
            return i6 > 0 && this.f6794o + m8248a0(c1510f.m8333f()) > ((float) getHeight());
        }
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (isInEditMode()) {
            return;
        }
        this.f6789j.m8284d();
    }

    /* renamed from: d0 */
    public void m8251d0(float f6) {
        this.f6795p = f6;
    }

    /* renamed from: e0 */
    public void m8252e0(float f6) {
        this.f6789j.m8290k(getWidth() / 2, getHeight() / 2, this.f6795p, f6);
    }

    /* renamed from: f0 */
    public void m8253f0(float f6, float f7, float f8) {
        this.f6789j.m8290k(f6, f7, this.f6795p, f8);
    }

    public int getCurrentPage() {
        return this.f6792m;
    }

    public float getCurrentXOffset() {
        return this.f6793n;
    }

    public float getCurrentYOffset() {
        return this.f6794o;
    }

    public C2335a.c getDocumentMeta() {
        C1510f c1510f = this.f6791l;
        if (c1510f == null) {
            return null;
        }
        return c1510f.m8336i();
    }

    public float getMaxZoom() {
        return this.f6786g;
    }

    public float getMidZoom() {
        return this.f6785f;
    }

    public float getMinZoom() {
        return this.f6784c;
    }

    public int getPageCount() {
        C1510f c1510f = this.f6791l;
        if (c1510f == null) {
            return 0;
        }
        return c1510f.m8343p();
    }

    public FitPolicy getPageFitPolicy() {
        return this.f6805z;
    }

    public float getPositionOffset() {
        float f6;
        float m8332e;
        int width;
        if (this.f6765C) {
            f6 = -this.f6794o;
            m8332e = this.f6791l.m8332e(this.f6795p);
            width = getHeight();
        } else {
            f6 = -this.f6793n;
            m8332e = this.f6791l.m8332e(this.f6795p);
            width = getWidth();
        }
        return C2936b.m15053c(f6 / (m8332e - width), 0.0f, 1.0f);
    }

    InterfaceC2601a getScrollHandle() {
        return this.f6771I;
    }

    public int getSpacingPx() {
        return this.f6778P;
    }

    public List<C2335a.a> getTableOfContents() {
        C1510f c1510f = this.f6791l;
        return c1510f == null ? Collections.emptyList() : c1510f.m8331d();
    }

    public float getZoom() {
        return this.f6795p;
    }

    /* renamed from: l */
    public boolean m8254l() {
        return this.f6775M;
    }

    /* renamed from: m */
    public boolean m8255m() {
        float m8332e = this.f6791l.m8332e(1.0f);
        return this.f6765C ? m8332e < ((float) getHeight()) : m8332e < ((float) getWidth());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m8242U();
        HandlerThread handlerThread = this.f6799t;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f6799t = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            return;
        }
        if (this.f6776N) {
            canvas.setDrawFilter(this.f6777O);
        }
        Drawable background = getBackground();
        if (background == null) {
            canvas.drawColor(this.f6768F ? -16777216 : -1);
        } else {
            background.draw(canvas);
        }
        if (!this.f6796q && this.f6797r == State.SHOWN) {
            float f6 = this.f6793n;
            float f7 = this.f6794o;
            canvas.translate(f6, f7);
            Iterator<C2537b> it = this.f6788i.m8300g().iterator();
            while (it.hasNext()) {
                m8222n(canvas, it.next());
            }
            for (C2537b c2537b : this.f6788i.m8299f()) {
                m8222n(canvas, c2537b);
                if (this.f6802w.m13377j() != null && !this.f6781S.contains(Integer.valueOf(c2537b.m13487b()))) {
                    this.f6781S.add(Integer.valueOf(c2537b.m13487b()));
                }
            }
            Iterator<Integer> it2 = this.f6781S.iterator();
            while (it2.hasNext()) {
                m8223o(canvas, it2.next().intValue(), this.f6802w.m13377j());
            }
            this.f6781S.clear();
            m8223o(canvas, this.f6792m, this.f6802w.m13376i());
            canvas.translate(-f6, -f7);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        float m8332e;
        float m8333f;
        float f6;
        float m8333f2;
        this.f6782T = true;
        C1504b c1504b = this.f6783U;
        if (c1504b != null) {
            c1504b.m8273g();
        }
        if (isInEditMode() || this.f6797r != State.SHOWN) {
            return;
        }
        float f7 = (-this.f6793n) + (i8 * 0.5f);
        float f8 = (-this.f6794o) + (i9 * 0.5f);
        if (this.f6765C) {
            m8332e = f7 / this.f6791l.m8335h();
            m8333f = this.f6791l.m8332e(this.f6795p);
        } else {
            m8332e = f7 / this.f6791l.m8332e(this.f6795p);
            m8333f = this.f6791l.m8333f();
        }
        float f9 = f8 / m8333f;
        this.f6789j.m8291l();
        this.f6791l.m8349y(new Size(i6, i7));
        if (this.f6765C) {
            this.f6793n = ((-m8332e) * this.f6791l.m8335h()) + (i6 * 0.5f);
            f6 = -f9;
            m8333f2 = this.f6791l.m8332e(this.f6795p);
        } else {
            this.f6793n = ((-m8332e) * this.f6791l.m8332e(this.f6795p)) + (i6 * 0.5f);
            f6 = -f9;
            m8333f2 = this.f6791l.m8333f();
        }
        this.f6794o = (f6 * m8333f2) + (i7 * 0.5f);
        m8236O(this.f6793n, this.f6794o);
        m8233L();
    }

    /* renamed from: p */
    public void m8256p(boolean z5) {
        this.f6774L = z5;
    }

    /* renamed from: q */
    public void m8257q(boolean z5) {
        this.f6776N = z5;
    }

    /* renamed from: r */
    void m8258r(boolean z5) {
        this.f6767E = z5;
    }

    /* renamed from: s */
    int m8259s(float f6, float f7) {
        boolean z5 = this.f6765C;
        if (z5) {
            f6 = f7;
        }
        float height = z5 ? getHeight() : getWidth();
        if (f6 > -1.0f) {
            return 0;
        }
        if (f6 < (-this.f6791l.m8332e(this.f6795p)) + height + 1.0f) {
            return this.f6791l.m8343p() - 1;
        }
        return this.f6791l.m8337j(-(f6 - (height / 2.0f)), this.f6795p);
    }

    public void setMaxZoom(float f6) {
        this.f6786g = f6;
    }

    public void setMidZoom(float f6) {
        this.f6785f = f6;
    }

    public void setMinZoom(float f6) {
        this.f6784c = f6;
    }

    public void setNightMode(boolean z5) {
        Paint paint;
        ColorMatrixColorFilter colorMatrixColorFilter;
        this.f6768F = z5;
        if (z5) {
            colorMatrixColorFilter = new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
            paint = this.f6803x;
        } else {
            paint = this.f6803x;
            colorMatrixColorFilter = null;
        }
        paint.setColorFilter(colorMatrixColorFilter);
    }

    public void setPageFling(boolean z5) {
        this.f6780R = z5;
    }

    public void setPageSnap(boolean z5) {
        this.f6769G = z5;
    }

    public void setPositionOffset(float f6) {
        setPositionOffset(f6, true);
    }

    public void setPositionOffset(float f6, boolean z5) {
        if (this.f6765C) {
            m8237P(this.f6793n, ((-this.f6791l.m8332e(this.f6795p)) + getHeight()) * f6, z5);
        } else {
            m8237P(((-this.f6791l.m8332e(this.f6795p)) + getWidth()) * f6, this.f6794o, z5);
        }
        m8233L();
    }

    public void setSwipeEnabled(boolean z5) {
        this.f6766D = z5;
    }

    /* renamed from: t */
    SnapEdge m8260t(int i6) {
        if (!this.f6769G || i6 < 0) {
            return SnapEdge.NONE;
        }
        float f6 = this.f6765C ? this.f6794o : this.f6793n;
        float f7 = -this.f6791l.m8340m(i6, this.f6795p);
        int height = this.f6765C ? getHeight() : getWidth();
        float m8338k = this.f6791l.m8338k(i6, this.f6795p);
        float f8 = height;
        return f8 >= m8338k ? SnapEdge.CENTER : f6 >= f7 ? SnapEdge.START : f7 - m8338k > f6 - f8 ? SnapEdge.END : SnapEdge.NONE;
    }

    /* renamed from: u */
    public C1504b m8261u(File file) {
        return new C1504b(new C2620b(file));
    }

    /* renamed from: v */
    public C3302a m8262v(int i6) {
        C1510f c1510f = this.f6791l;
        return c1510f == null ? new C3302a(0.0f, 0.0f) : c1510f.m8341n(i6);
    }

    /* renamed from: w */
    public boolean m8263w() {
        return this.f6774L;
    }

    /* renamed from: x */
    public boolean m8264x() {
        return this.f6779Q;
    }

    /* renamed from: y */
    public boolean m8265y() {
        return this.f6773K;
    }

    /* renamed from: z */
    boolean m8266z() {
        return this.f6767E;
    }
}
