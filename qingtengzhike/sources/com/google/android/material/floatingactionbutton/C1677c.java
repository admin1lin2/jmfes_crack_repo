package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.C0525a;
import p026d3.C2370m;
import p026d3.C2371n;
import p140u2.C3380d;

/* renamed from: com.google.android.material.floatingactionbutton.c */
/* loaded from: classes.dex */
class C1677c extends Drawable {

    /* renamed from: b */
    private final Paint f7813b;

    /* renamed from: h */
    float f7819h;

    /* renamed from: i */
    private int f7820i;

    /* renamed from: j */
    private int f7821j;

    /* renamed from: k */
    private int f7822k;

    /* renamed from: l */
    private int f7823l;

    /* renamed from: m */
    private int f7824m;

    /* renamed from: o */
    private C2370m f7826o;

    /* renamed from: p */
    private ColorStateList f7827p;

    /* renamed from: a */
    private final C2371n f7812a = C2371n.m12884k();

    /* renamed from: c */
    private final Path f7814c = new Path();

    /* renamed from: d */
    private final Rect f7815d = new Rect();

    /* renamed from: e */
    private final RectF f7816e = new RectF();

    /* renamed from: f */
    private final RectF f7817f = new RectF();

    /* renamed from: g */
    private final b f7818g = new b();

    /* renamed from: n */
    private boolean f7825n = true;

    /* renamed from: com.google.android.material.floatingactionbutton.c$b */
    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C1677c.this;
        }
    }

    C1677c(C2370m c2370m) {
        this.f7826o = c2370m;
        Paint paint = new Paint(1);
        this.f7813b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private Shader m9534a() {
        copyBounds(this.f7815d);
        float height = this.f7819h / r0.height();
        return new LinearGradient(0.0f, r0.top, 0.0f, r0.bottom, new int[]{C0525a.m3055g(this.f7820i, this.f7824m), C0525a.m3055g(this.f7821j, this.f7824m), C0525a.m3055g(C0525a.m3059k(this.f7821j, 0), this.f7824m), C0525a.m3055g(C0525a.m3059k(this.f7823l, 0), this.f7824m), C0525a.m3055g(this.f7823l, this.f7824m), C0525a.m3055g(this.f7822k, this.f7824m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* renamed from: b */
    protected RectF m9535b() {
        this.f7817f.set(getBounds());
        return this.f7817f;
    }

    /* renamed from: c */
    void m9536c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f7824m = colorStateList.getColorForState(getState(), this.f7824m);
        }
        this.f7827p = colorStateList;
        this.f7825n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void m9537d(float f6) {
        if (this.f7819h != f6) {
            this.f7819h = f6;
            this.f7813b.setStrokeWidth(f6 * 1.3333f);
            this.f7825n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7825n) {
            this.f7813b.setShader(m9534a());
            this.f7825n = false;
        }
        float strokeWidth = this.f7813b.getStrokeWidth() / 2.0f;
        copyBounds(this.f7815d);
        this.f7816e.set(this.f7815d);
        float min = Math.min(this.f7826o.m12832r().mo12735a(m9535b()), this.f7816e.width() / 2.0f);
        if (this.f7826o.m12835u(m9535b())) {
            this.f7816e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f7816e, min, min, this.f7813b);
        }
    }

    /* renamed from: e */
    void m9538e(int i6, int i7, int i8, int i9) {
        this.f7820i = i6;
        this.f7821j = i7;
        this.f7822k = i8;
        this.f7823l = i9;
    }

    /* renamed from: f */
    public void m9539f(C2370m c2370m) {
        this.f7826o = c2370m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f7818g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f7819h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f7826o.m12835u(m9535b())) {
            outline.setRoundRect(getBounds(), this.f7826o.m12832r().mo12735a(m9535b()));
        } else {
            copyBounds(this.f7815d);
            this.f7816e.set(this.f7815d);
            this.f7812a.m12888d(this.f7826o, 1.0f, this.f7816e, this.f7814c);
            C3380d.m16903h(outline, this.f7814c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f7826o.m12835u(m9535b())) {
            return true;
        }
        int round = Math.round(this.f7819h);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f7827p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f7825n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f7827p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f7824m)) != this.f7824m) {
            this.f7825n = true;
            this.f7824m = colorForState;
        }
        if (this.f7825n) {
            invalidateSelf();
        }
        return this.f7825n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f7813b.setAlpha(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7813b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
