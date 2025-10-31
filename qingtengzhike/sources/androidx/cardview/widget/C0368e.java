package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* renamed from: androidx.cardview.widget.e */
/* loaded from: classes.dex */
class C0368e extends Drawable {

    /* renamed from: a */
    private static final double f1609a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    static float m1555a(float f6, float f7, boolean z5) {
        return z5 ? (float) (f6 + ((1.0d - f1609a) * f7)) : f6;
    }

    /* renamed from: b */
    static float m1556b(float f6, float f7, boolean z5) {
        float f8 = f6 * 1.5f;
        return z5 ? (float) (f8 + ((1.0d - f1609a) * f7)) : f8;
    }
}
