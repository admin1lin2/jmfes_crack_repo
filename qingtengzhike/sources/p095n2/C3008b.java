package p095n2;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p051h0.C2488a;
import p051h0.C2489b;
import p051h0.C2490c;

/* renamed from: n2.b */
/* loaded from: classes.dex */
public class C3008b {

    /* renamed from: a */
    public static final TimeInterpolator f13144a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f13145b = new C2489b();

    /* renamed from: c */
    public static final TimeInterpolator f13146c = new C2488a();

    /* renamed from: d */
    public static final TimeInterpolator f13147d = new C2490c();

    /* renamed from: e */
    public static final TimeInterpolator f13148e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m15244a(float f6, float f7, float f8) {
        return f6 + (f8 * (f7 - f6));
    }

    /* renamed from: b */
    public static float m15245b(float f6, float f7, float f8, float f9, float f10) {
        return f10 <= f8 ? f6 : f10 >= f9 ? f7 : m15244a(f6, f7, (f10 - f8) / (f9 - f8));
    }

    /* renamed from: c */
    public static int m15246c(int i6, int i7, float f6) {
        return i6 + Math.round(f6 * (i7 - i6));
    }
}
