package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* renamed from: com.google.android.material.internal.s */
/* loaded from: classes.dex */
public class C1712s implements TypeEvaluator<Rect> {

    /* renamed from: a */
    private final Rect f8125a;

    public C1712s(Rect rect) {
        this.f8125a = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f6, Rect rect, Rect rect2) {
        this.f8125a.set(rect.left + ((int) ((rect2.left - r0) * f6)), rect.top + ((int) ((rect2.top - r1) * f6)), rect.right + ((int) ((rect2.right - r2) * f6)), rect.bottom + ((int) ((rect2.bottom - r6) * f6)));
        return this.f8125a;
    }
}
