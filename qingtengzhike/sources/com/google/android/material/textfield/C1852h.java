package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import p026d3.C2365h;
import p026d3.C2370m;

/* renamed from: com.google.android.material.textfield.h */
/* loaded from: classes.dex */
class C1852h extends C2365h {

    /* renamed from: D */
    protected final RectF f8860D;

    @TargetApi(18)
    /* renamed from: com.google.android.material.textfield.h$b */
    private static class b extends C1852h {
        b(C2370m c2370m) {
            super(c2370m);
        }

        @Override // p026d3.C2365h
        /* renamed from: r */
        protected void mo10711r(Canvas canvas) {
            if (this.f8860D.isEmpty()) {
                super.mo10711r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f8860D);
            } else {
                canvas.clipRect(this.f8860D, Region.Op.DIFFERENCE);
            }
            super.mo10711r(canvas);
            canvas.restore();
        }
    }

    private C1852h(C2370m c2370m) {
        super(c2370m == null ? new C2370m() : c2370m);
        this.f8860D = new RectF();
    }

    /* renamed from: q0 */
    static C1852h m10706q0(C2370m c2370m) {
        return new b(c2370m);
    }

    /* renamed from: r0 */
    boolean m10707r0() {
        return !this.f8860D.isEmpty();
    }

    /* renamed from: s0 */
    void m10708s0() {
        m10709t0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: t0 */
    void m10709t0(float f6, float f7, float f8, float f9) {
        RectF rectF = this.f8860D;
        if (f6 == rectF.left && f7 == rectF.top && f8 == rectF.right && f9 == rectF.bottom) {
            return;
        }
        rectF.set(f6, f7, f8, f9);
        invalidateSelf();
    }

    /* renamed from: u0 */
    void m10710u0(RectF rectF) {
        m10709t0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
