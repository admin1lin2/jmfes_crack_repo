package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.core.content.res.C0523n;
import androidx.core.graphics.C0560f;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: a */
    private Path f5433a;

    /* renamed from: b */
    private final Path f5434b;

    /* renamed from: c */
    private final Matrix f5435c;

    public PatternPathMotion() {
        Path path = new Path();
        this.f5434b = path;
        this.f5435c = new Matrix();
        path.lineTo(1.0f, 0.0f);
        this.f5433a = path;
    }

    @SuppressLint({"RestrictedApi"})
    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f5434b = new Path();
        this.f5435c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5582k);
        try {
            String m3034i = C0523n.m3034i(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (m3034i == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            m6864c(C0560f.m3167e(m3034i));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    private static float m6863b(float f6, float f7) {
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo6796a(float f6, float f7, float f8, float f9) {
        float f10 = f8 - f6;
        float f11 = f9 - f7;
        float m6863b = m6863b(f10, f11);
        double atan2 = Math.atan2(f11, f10);
        this.f5435c.setScale(m6863b, m6863b);
        this.f5435c.postRotate((float) Math.toDegrees(atan2));
        this.f5435c.postTranslate(f6, f7);
        Path path = new Path();
        this.f5434b.transform(this.f5435c, path);
        return path;
    }

    /* renamed from: c */
    public void m6864c(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f6 = fArr[0];
        float f7 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f8 = fArr[0];
        float f9 = fArr[1];
        if (f8 == f6 && f9 == f7) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f5435c.setTranslate(-f8, -f9);
        float f10 = f6 - f8;
        float f11 = f7 - f9;
        float m6863b = 1.0f / m6863b(f10, f11);
        this.f5435c.postScale(m6863b, m6863b);
        this.f5435c.postRotate((float) Math.toDegrees(-Math.atan2(f11, f10)));
        path.transform(this.f5435c, this.f5434b);
        this.f5433a = path;
    }
}
