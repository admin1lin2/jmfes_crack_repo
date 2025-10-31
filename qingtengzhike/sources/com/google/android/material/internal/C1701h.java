package com.google.android.material.internal;

/* renamed from: com.google.android.material.internal.h */
/* loaded from: classes.dex */
final class C1701h {
    /* renamed from: a */
    static void m9813a(float f6, float[] fArr) {
        if (f6 <= 0.5f) {
            fArr[0] = 1.0f - (f6 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f6 * 2.0f) - 1.0f;
        }
    }
}
