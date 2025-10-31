package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.b */
/* loaded from: classes.dex */
final class C1743b extends AbstractC1747f<CircularProgressIndicatorSpec> {

    /* renamed from: c */
    private int f8300c;

    /* renamed from: d */
    private float f8301d;

    /* renamed from: e */
    private float f8302e;

    /* renamed from: f */
    private float f8303f;

    public C1743b(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.f8300c = 1;
    }

    /* renamed from: h */
    private void m10017h(Canvas canvas, Paint paint, float f6, float f7, float f8) {
        canvas.save();
        canvas.rotate(f8);
        float f9 = this.f8303f;
        float f10 = f6 / 2.0f;
        canvas.drawRoundRect(new RectF(f9 - f10, f7, f9 + f10, -f7), f7, f7, paint);
        canvas.restore();
    }

    /* renamed from: i */
    private int m10018i() {
        S s5 = this.f8342a;
        return ((CircularProgressIndicatorSpec) s5).f8287g + (((CircularProgressIndicatorSpec) s5).f8288h * 2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: a */
    public void mo10019a(Canvas canvas, Rect rect, float f6) {
        float f7;
        float width = rect.width() / mo10023e();
        float height = rect.height() / mo10022d();
        S s5 = this.f8342a;
        float f8 = (((CircularProgressIndicatorSpec) s5).f8287g / 2.0f) + ((CircularProgressIndicatorSpec) s5).f8288h;
        canvas.translate((f8 * width) + rect.left, (f8 * height) + rect.top);
        canvas.scale(width, height);
        canvas.rotate(-90.0f);
        float f9 = -f8;
        canvas.clipRect(f9, f9, f8, f8);
        this.f8300c = ((CircularProgressIndicatorSpec) this.f8342a).f8289i == 0 ? 1 : -1;
        this.f8301d = ((CircularProgressIndicatorSpec) r8).f8294a * f6;
        this.f8302e = ((CircularProgressIndicatorSpec) r8).f8295b * f6;
        this.f8303f = (((CircularProgressIndicatorSpec) r8).f8287g - ((CircularProgressIndicatorSpec) r8).f8294a) / 2.0f;
        if ((this.f8343b.mo10057k() && ((CircularProgressIndicatorSpec) this.f8342a).f8298e == 2) || (this.f8343b.mo10056j() && ((CircularProgressIndicatorSpec) this.f8342a).f8299f == 1)) {
            f7 = this.f8303f + (((1.0f - f6) * ((CircularProgressIndicatorSpec) this.f8342a).f8294a) / 2.0f);
        } else if ((!this.f8343b.mo10057k() || ((CircularProgressIndicatorSpec) this.f8342a).f8298e != 1) && (!this.f8343b.mo10056j() || ((CircularProgressIndicatorSpec) this.f8342a).f8299f != 2)) {
            return;
        } else {
            f7 = this.f8303f - (((1.0f - f6) * ((CircularProgressIndicatorSpec) this.f8342a).f8294a) / 2.0f);
        }
        this.f8303f = f7;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: b */
    void mo10020b(Canvas canvas, Paint paint, float f6, float f7, int i6) {
        if (f6 == f7) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i6);
        paint.setStrokeWidth(this.f8301d);
        int i7 = this.f8300c;
        float f8 = f6 * 360.0f * i7;
        float f9 = (f7 >= f6 ? f7 - f6 : (1.0f + f7) - f6) * 360.0f * i7;
        float f10 = this.f8303f;
        canvas.drawArc(new RectF(-f10, -f10, f10, f10), f8, f9, false, paint);
        if (this.f8302e <= 0.0f || Math.abs(f9) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m10017h(canvas, paint, this.f8301d, this.f8302e, f8);
        m10017h(canvas, paint, this.f8301d, this.f8302e, f8 + f9);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: c */
    void mo10021c(Canvas canvas, Paint paint) {
        int m16666a = C3322a.m16666a(((CircularProgressIndicatorSpec) this.f8342a).f8297d, this.f8343b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(m16666a);
        paint.setStrokeWidth(this.f8301d);
        float f6 = this.f8303f;
        canvas.drawArc(new RectF(-f6, -f6, f6, f6), 0.0f, 360.0f, false, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: d */
    public int mo10022d() {
        return m10018i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1747f
    /* renamed from: e */
    public int mo10023e() {
        return m10018i();
    }
}
