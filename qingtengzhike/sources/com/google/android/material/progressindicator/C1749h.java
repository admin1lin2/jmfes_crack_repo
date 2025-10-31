package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import com.google.android.material.progressindicator.AbstractC1742a;

/* renamed from: com.google.android.material.progressindicator.h */
/* loaded from: classes.dex */
public final class C1749h<S extends AbstractC1742a> extends AbstractC1746e {

    /* renamed from: t */
    private AbstractC1747f<S> f8347t;

    /* renamed from: u */
    private AbstractC1748g<ObjectAnimator> f8348u;

    C1749h(Context context, AbstractC1742a abstractC1742a, AbstractC1747f<S> abstractC1747f, AbstractC1748g<ObjectAnimator> abstractC1748g) {
        super(context, abstractC1742a);
        m10089y(abstractC1747f);
        m10088x(abstractC1748g);
    }

    /* renamed from: t */
    public static C1749h<CircularProgressIndicatorSpec> m10084t(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new C1749h<>(context, circularProgressIndicatorSpec, new C1743b(circularProgressIndicatorSpec), new C1744c(circularProgressIndicatorSpec));
    }

    /* renamed from: u */
    public static C1749h<LinearProgressIndicatorSpec> m10085u(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new C1749h<>(context, linearProgressIndicatorSpec, new C1750i(linearProgressIndicatorSpec), linearProgressIndicatorSpec.f8291g == 0 ? new C1751j(linearProgressIndicatorSpec) : new C1752k(context, linearProgressIndicatorSpec));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f8347t.m10081g(canvas, getBounds(), m10076h());
        this.f8347t.mo10021c(canvas, this.f8338q);
        int i6 = 0;
        while (true) {
            AbstractC1748g<ObjectAnimator> abstractC1748g = this.f8348u;
            int[] iArr = abstractC1748g.f8346c;
            if (i6 >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC1747f<S> abstractC1747f = this.f8347t;
            Paint paint = this.f8338q;
            float[] fArr = abstractC1748g.f8345b;
            int i7 = i6 * 2;
            abstractC1747f.mo10020b(canvas, paint, fArr[i7], fArr[i7 + 1], iArr[i6]);
            i6++;
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f8347t.mo10022d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f8347t.mo10023e();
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

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo10059q(boolean z5, boolean z6, boolean z7) {
        return super.mo10059q(z5, z6, z7);
    }

    @Override // com.google.android.material.progressindicator.AbstractC1746e
    /* renamed from: r */
    boolean mo10060r(boolean z5, boolean z6, boolean z7) {
        boolean mo10060r = super.mo10060r(z5, z6, z7);
        if (!isRunning()) {
            this.f8348u.mo10036a();
        }
        float m17361a = this.f8328g.m17361a(this.f8326c.getContentResolver());
        if (z5 && (z7 || (Build.VERSION.SDK_INT <= 22 && m17361a > 0.0f))) {
            this.f8348u.mo10040g();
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

    /* renamed from: v */
    AbstractC1748g<ObjectAnimator> m10086v() {
        return this.f8348u;
    }

    /* renamed from: w */
    AbstractC1747f<S> m10087w() {
        return this.f8347t;
    }

    /* renamed from: x */
    void m10088x(AbstractC1748g<ObjectAnimator> abstractC1748g) {
        this.f8348u = abstractC1748g;
        abstractC1748g.m10083e(this);
    }

    /* renamed from: y */
    void m10089y(AbstractC1747f<S> abstractC1747f) {
        this.f8347t = abstractC1747f;
        abstractC1747f.m10080f(this);
    }
}
