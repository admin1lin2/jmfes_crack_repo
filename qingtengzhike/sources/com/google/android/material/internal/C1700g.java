package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: com.google.android.material.internal.g */
/* loaded from: classes.dex */
public class C1700g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private final View f8078a;

    /* renamed from: b */
    private final View f8079b;

    /* renamed from: c */
    private final float[] f8080c = new float[2];

    public C1700g(View view, View view2) {
        this.f8078a = view;
        this.f8079b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C1701h.m9813a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f8080c);
        View view = this.f8078a;
        if (view != null) {
            view.setAlpha(this.f8080c[0]);
        }
        View view2 = this.f8079b;
        if (view2 != null) {
            view2.setAlpha(this.f8080c[1]);
        }
    }
}
