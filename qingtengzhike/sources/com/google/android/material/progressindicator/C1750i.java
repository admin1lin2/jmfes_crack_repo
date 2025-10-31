package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.i */
/* loaded from: classes.dex */
final class C1750i extends AbstractC1747f<LinearProgressIndicatorSpec> {

    /* renamed from: c */
    private float f8349c;

    /* renamed from: d */
    private float f8350d;

    /* renamed from: e */
    private float f8351e;

    public C1750i(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.f8349c = 300.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: a */
    public void mo10019a(Canvas canvas, Rect rect, float f6) {
        this.f8349c = rect.width();
        float f7 = ((LinearProgressIndicatorSpec) this.f8342a).f8294a;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - ((LinearProgressIndicatorSpec) this.f8342a).f8294a) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f8342a).f8293i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f8343b.mo10057k() && ((LinearProgressIndicatorSpec) this.f8342a).f8298e == 1) || (this.f8343b.mo10056j() && ((LinearProgressIndicatorSpec) this.f8342a).f8299f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f8343b.mo10057k() || this.f8343b.mo10056j()) {
            canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.f8342a).f8294a * (f6 - 1.0f)) / 2.0f);
        }
        float f8 = this.f8349c;
        canvas.clipRect((-f8) / 2.0f, (-f7) / 2.0f, f8 / 2.0f, f7 / 2.0f);
        S s5 = this.f8342a;
        this.f8350d = ((LinearProgressIndicatorSpec) s5).f8294a * f6;
        this.f8351e = ((LinearProgressIndicatorSpec) s5).f8295b * f6;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: b */
    public void mo10020b(Canvas canvas, Paint paint, float f6, float f7, int i6) {
        if (f6 == f7) {
            return;
        }
        float f8 = this.f8349c;
        float f9 = this.f8351e;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i6);
        float f10 = this.f8350d;
        RectF rectF = new RectF(((-f8) / 2.0f) + (f6 * (f8 - (f9 * 2.0f))), (-f10) / 2.0f, ((-f8) / 2.0f) + (f7 * (f8 - (f9 * 2.0f))) + (f9 * 2.0f), f10 / 2.0f);
        float f11 = this.f8351e;
        canvas.drawRoundRect(rectF, f11, f11, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: c */
    void mo10021c(Canvas canvas, Paint paint) {
        int m16666a = C3322a.m16666a(((LinearProgressIndicatorSpec) this.f8342a).f8297d, this.f8343b.getAlpha());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(m16666a);
        float f6 = this.f8349c;
        float f7 = this.f8350d;
        RectF rectF = new RectF((-f6) / 2.0f, (-f7) / 2.0f, f6 / 2.0f, f7 / 2.0f);
        float f8 = this.f8351e;
        canvas.drawRoundRect(rectF, f8, f8, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: d */
    public int mo10022d() {
        return ((LinearProgressIndicatorSpec) this.f8342a).f8294a;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: e */
    public int mo10023e() {
        return -1;
    }
}
