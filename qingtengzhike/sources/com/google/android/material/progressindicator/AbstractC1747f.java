package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.google.android.material.progressindicator.AbstractC1742a;

/* renamed from: com.google.android.material.progressindicator.f */
/* loaded from: classes.dex */
abstract class AbstractC1747f<S extends AbstractC1742a> {

    /* renamed from: a */
    S f8342a;

    /* renamed from: b */
    protected AbstractC1746e f8343b;

    public AbstractC1747f(S s5) {
        this.f8342a = s5;
    }

    /* renamed from: a */
    abstract void mo10019a(Canvas canvas, Rect rect, float f6);

    /* renamed from: b */
    abstract void mo10020b(Canvas canvas, Paint paint, float f6, float f7, int i6);

    /* renamed from: c */
    abstract void mo10021c(Canvas canvas, Paint paint);

    /* renamed from: d */
    abstract int mo10022d();

    /* renamed from: e */
    abstract int mo10023e();

    /* renamed from: f */
    protected void m10080f(AbstractC1746e abstractC1746e) {
        this.f8343b = abstractC1746e;
    }

    /* renamed from: g */
    void m10081g(Canvas canvas, Rect rect, float f6) {
        this.f8342a.mo10010e();
        mo10019a(canvas, rect, f6);
    }
}
