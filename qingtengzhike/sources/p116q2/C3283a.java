package p116q2;

import android.graphics.Canvas;
import android.os.Build;

/* renamed from: q2.a */
/* loaded from: classes.dex */
public class C3283a {
    /* renamed from: a */
    public static int m16569a(Canvas canvas, float f6, float f7, float f8, float f9, int i6) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f6, f7, f8, f9, i6) : canvas.saveLayerAlpha(f6, f7, f8, f9, i6, 31);
    }
}
