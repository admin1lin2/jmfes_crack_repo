package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.C0523n;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: g */
    private static final float f5344g = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: a */
    private float f5345a;

    /* renamed from: b */
    private float f5346b;

    /* renamed from: c */
    private float f5347c;

    /* renamed from: d */
    private float f5348d;

    /* renamed from: e */
    private float f5349e;

    /* renamed from: f */
    private float f5350f;

    public ArcMotion() {
        this.f5345a = 0.0f;
        this.f5346b = 0.0f;
        this.f5347c = 70.0f;
        this.f5348d = 0.0f;
        this.f5349e = 0.0f;
        this.f5350f = f5344g;
    }

    @SuppressLint({"RestrictedApi"})
    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5345a = 0.0f;
        this.f5346b = 0.0f;
        this.f5347c = 70.0f;
        this.f5348d = 0.0f;
        this.f5349e = 0.0f;
        this.f5350f = f5344g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5581j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        m6799d(C0523n.m3031f(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        m6798c(C0523n.m3031f(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        m6797b(C0523n.m3031f(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    private static float m6795e(float f6) {
        if (f6 < 0.0f || f6 > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f6 / 2.0f));
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo6796a(float f6, float f7, float f8, float f9) {
        float f10;
        float f11;
        float f12;
        Path path = new Path();
        path.moveTo(f6, f7);
        float f13 = f8 - f6;
        float f14 = f9 - f7;
        float f15 = (f13 * f13) + (f14 * f14);
        float f16 = (f6 + f8) / 2.0f;
        float f17 = (f7 + f9) / 2.0f;
        float f18 = 0.25f * f15;
        boolean z5 = f7 > f9;
        if (Math.abs(f13) < Math.abs(f14)) {
            float abs = Math.abs(f15 / (f14 * 2.0f));
            if (z5) {
                f11 = abs + f9;
                f10 = f8;
            } else {
                f11 = abs + f7;
                f10 = f6;
            }
            f12 = this.f5349e;
        } else {
            float f19 = f15 / (f13 * 2.0f);
            if (z5) {
                f11 = f7;
                f10 = f19 + f6;
            } else {
                f10 = f8 - f19;
                f11 = f9;
            }
            f12 = this.f5348d;
        }
        float f20 = f18 * f12 * f12;
        float f21 = f16 - f10;
        float f22 = f17 - f11;
        float f23 = (f21 * f21) + (f22 * f22);
        float f24 = this.f5350f;
        float f25 = f18 * f24 * f24;
        if (f23 >= f20) {
            f20 = f23 > f25 ? f25 : 0.0f;
        }
        if (f20 != 0.0f) {
            float sqrt = (float) Math.sqrt(f20 / f23);
            f10 = ((f10 - f16) * sqrt) + f16;
            f11 = f17 + (sqrt * (f11 - f17));
        }
        path.cubicTo((f6 + f10) / 2.0f, (f7 + f11) / 2.0f, (f10 + f8) / 2.0f, (f11 + f9) / 2.0f, f8, f9);
        return path;
    }

    /* renamed from: b */
    public void m6797b(float f6) {
        this.f5347c = f6;
        this.f5350f = m6795e(f6);
    }

    /* renamed from: c */
    public void m6798c(float f6) {
        this.f5345a = f6;
        this.f5348d = m6795e(f6);
    }

    /* renamed from: d */
    public void m6799d(float f6) {
        this.f5346b = f6;
        this.f5349e = m6795e(f6);
    }
}
