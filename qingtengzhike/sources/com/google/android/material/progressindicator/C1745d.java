package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import com.google.android.material.progressindicator.AbstractC1742a;
import p001a0.AbstractC0004c;
import p001a0.C0005d;
import p001a0.C0006e;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.d */
/* loaded from: classes.dex */
public final class C1745d<S extends AbstractC1742a> extends AbstractC1746e {

    /* renamed from: y */
    private static final AbstractC0004c<C1745d> f8319y = new a("indicatorLevel");

    /* renamed from: t */
    private AbstractC1747f<S> f8320t;

    /* renamed from: u */
    private final C0006e f8321u;

    /* renamed from: v */
    private final C0005d f8322v;

    /* renamed from: w */
    private float f8323w;

    /* renamed from: x */
    private boolean f8324x;

    /* renamed from: com.google.android.material.progressindicator.d$a */
    class a extends AbstractC0004c<C1745d> {
        a(String str) {
            super(str);
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo24a(C1745d c1745d) {
            return c1745d.m10053y() * 10000.0f;
        }

        @Override // p001a0.AbstractC0004c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo25b(C1745d c1745d, float f6) {
            c1745d.m10048A(f6 / 10000.0f);
        }
    }

    C1745d(Context context, AbstractC1742a abstractC1742a, AbstractC1747f<S> abstractC1747f) {
        super(context, abstractC1742a);
        this.f8324x = false;
        m10063z(abstractC1747f);
        C0006e c0006e = new C0006e();
        this.f8321u = c0006e;
        c0006e.m65d(1.0f);
        c0006e.m67f(50.0f);
        C0005d c0005d = new C0005d(this, f8319y);
        this.f8322v = c0005d;
        c0005d.m60p(c0006e);
        m10077n(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m10048A(float f6) {
        this.f8323w = f6;
        invalidateSelf();
    }

    /* renamed from: v */
    public static C1745d<CircularProgressIndicatorSpec> m10051v(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new C1745d<>(context, circularProgressIndicatorSpec, new C1743b(circularProgressIndicatorSpec));
    }

    /* renamed from: w */
    public static C1745d<LinearProgressIndicatorSpec> m10052w(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new C1745d<>(context, linearProgressIndicatorSpec, new C1750i(linearProgressIndicatorSpec));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public float m10053y() {
        return this.f8323w;
    }

    /* renamed from: B */
    void m10054B(float f6) {
        setLevel((int) (f6 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f8320t.m10081g(canvas, getBounds(), m10076h());
            this.f8320t.mo10021c(canvas, this.f8338q);
            this.f8320t.mo10020b(canvas, this.f8338q, 0.0f, m10053y(), C3322a.m16666a(this.f8327f.f8296c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f8320t.mo10022d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f8320t.mo10023e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo10055i() {
        return super.mo10055i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo10056j() {
        return super.mo10056j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f8322v.m61q();
        m10048A(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: k */
    public /* bridge */ /* synthetic */ boolean mo10057k() {
        return super.mo10057k();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: m */
    public /* bridge */ /* synthetic */ void mo10058m(AbstractC1237b abstractC1237b) {
        super.mo10058m(abstractC1237b);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        if (this.f8324x) {
            this.f8322v.m61q();
            m10048A(i6 / 10000.0f);
            return true;
        }
        this.f8322v.m21h(m10053y() * 10000.0f);
        this.f8322v.m57l(i6);
        return true;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo10059q(boolean z5, boolean z6, boolean z7) {
        return super.mo10059q(z5, z6, z7);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: r */
    boolean mo10060r(boolean z5, boolean z6, boolean z7) {
        boolean mo10060r = super.mo10060r(z5, z6, z7);
        float m17361a = this.f8328g.m17361a(this.f8326c.getContentResolver());
        if (m17361a == 0.0f) {
            this.f8324x = true;
        } else {
            this.f8324x = false;
            this.f8321u.m67f(50.0f / m17361a);
        }
        return mo10060r;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo10061s(AbstractC1237b abstractC1237b) {
        return super.mo10061s(abstractC1237b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i6) {
        super.setAlpha(i6);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z5, boolean z6) {
        return super.setVisible(z5, z6);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    /* renamed from: x */
    AbstractC1747f<S> m10062x() {
        return this.f8320t;
    }

    /* renamed from: z */
    void m10063z(AbstractC1747f<S> abstractC1747f) {
        this.f8320t = abstractC1747f;
        abstractC1747f.m10080f(this);
    }
}
