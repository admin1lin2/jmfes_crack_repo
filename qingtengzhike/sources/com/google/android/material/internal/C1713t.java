package com.google.android.material.internal;

import android.animation.TimeInterpolator;

/* renamed from: com.google.android.material.internal.t */
/* loaded from: classes.dex */
public class C1713t implements TimeInterpolator {

    /* renamed from: a */
    private final TimeInterpolator f8126a;

    public C1713t(TimeInterpolator timeInterpolator) {
        this.f8126a = timeInterpolator;
    }

    /* renamed from: a */
    public static TimeInterpolator m9890a(boolean z5, TimeInterpolator timeInterpolator) {
        return z5 ? timeInterpolator : new C1713t(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        return 1.0f - this.f8126a.getInterpolation(f6);
    }
}
