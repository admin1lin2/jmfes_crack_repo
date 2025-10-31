package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes.dex */
public class C1699f extends Drawable {

    /* renamed from: a */
    private final Drawable f8074a;

    /* renamed from: b */
    private final Drawable f8075b;

    /* renamed from: c */
    private final float[] f8076c;

    /* renamed from: d */
    private float f8077d;

    public C1699f(Drawable drawable, Drawable drawable2) {
        this.f8074a = drawable.getConstantState().newDrawable().mutate();
        Drawable mutate = drawable2.getConstantState().newDrawable().mutate();
        this.f8075b = mutate;
        mutate.setAlpha(0);
        this.f8076c = new float[2];
    }

    /* renamed from: a */
    public void m9812a(float f6) {
        if (this.f8077d != f6) {
            this.f8077d = f6;
            C1701h.m9813a(f6, this.f8076c);
            this.f8074a.setAlpha((int) (this.f8076c[0] * 255.0f));
            this.f8075b.setAlpha((int) (this.f8076c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f8074a.draw(canvas);
        this.f8075b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f8074a.getIntrinsicHeight(), this.f8075b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f8074a.getIntrinsicWidth(), this.f8075b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f8074a.getMinimumHeight(), this.f8075b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f8074a.getMinimumWidth(), this.f8075b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f8074a.isStateful() || this.f8075b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f8077d <= 0.5f) {
            this.f8074a.setAlpha(i6);
            this.f8075b.setAlpha(0);
        } else {
            this.f8074a.setAlpha(0);
            this.f8075b.setAlpha(i6);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i6, int i7, int i8, int i9) {
        super.setBounds(i6, i7, i8, i9);
        this.f8074a.setBounds(i6, i7, i8, i9);
        this.f8075b.setBounds(i6, i7, i8, i9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8074a.setColorFilter(colorFilter);
        this.f8075b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f8074a.setState(iArr) || this.f8075b.setState(iArr);
    }
}
