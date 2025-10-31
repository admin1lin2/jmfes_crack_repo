package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;

/* renamed from: com.google.android.material.progressindicator.g */
/* loaded from: classes.dex */
abstract class AbstractC1748g<T extends Animator> {

    /* renamed from: a */
    protected C1749h f8344a;

    /* renamed from: b */
    protected final float[] f8345b;

    /* renamed from: c */
    protected final int[] f8346c;

    protected AbstractC1748g(int i6) {
        this.f8345b = new float[i6 * 2];
        this.f8346c = new int[i6];
    }

    /* renamed from: a */
    abstract void mo10036a();

    /* renamed from: b */
    protected float m10082b(int i6, int i7, int i8) {
        return (i6 - i7) / i8;
    }

    /* renamed from: c */
    public abstract void mo10037c();

    /* renamed from: d */
    public abstract void mo10038d(AbstractC1237b abstractC1237b);

    /* renamed from: e */
    protected void m10083e(C1749h c1749h) {
        this.f8344a = c1749h;
    }

    /* renamed from: f */
    abstract void mo10039f();

    /* renamed from: g */
    abstract void mo10040g();

    /* renamed from: h */
    public abstract void mo10041h();
}
