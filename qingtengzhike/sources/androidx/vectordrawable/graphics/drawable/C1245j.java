package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.core.content.res.C0513d;
import androidx.core.content.res.C0517h;
import androidx.core.content.res.C0523n;
import androidx.core.graphics.C0560f;
import androidx.core.graphics.drawable.C0537a;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p071k.C2607a;

/* renamed from: androidx.vectordrawable.graphics.drawable.j */
/* loaded from: classes.dex */
public class C1245j extends AbstractC1244i {

    /* renamed from: o */
    static final PorterDuff.Mode f5649o = PorterDuff.Mode.SRC_IN;

    /* renamed from: f */
    private h f5650f;

    /* renamed from: g */
    private PorterDuffColorFilter f5651g;

    /* renamed from: h */
    private ColorFilter f5652h;

    /* renamed from: i */
    private boolean f5653i;

    /* renamed from: j */
    private boolean f5654j;

    /* renamed from: k */
    private Drawable.ConstantState f5655k;

    /* renamed from: l */
    private final float[] f5656l;

    /* renamed from: m */
    private final Matrix f5657m;

    /* renamed from: n */
    private final Rect f5658n;

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$b */
    private static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        /* renamed from: f */
        private void m7074f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5685b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5684a = C0560f.m3166d(string2);
            }
            this.f5686c = C0523n.m3032g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1245j.f
        /* renamed from: c */
        public boolean mo7075c() {
            return true;
        }

        /* renamed from: e */
        public void m7076e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C0523n.m3035j(xmlPullParser, "pathData")) {
                TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5620d);
                m7074f(m3036k, xmlPullParser);
                m3036k.recycle();
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$c */
    private static class c extends f {

        /* renamed from: e */
        private int[] f5659e;

        /* renamed from: f */
        C0513d f5660f;

        /* renamed from: g */
        float f5661g;

        /* renamed from: h */
        C0513d f5662h;

        /* renamed from: i */
        float f5663i;

        /* renamed from: j */
        float f5664j;

        /* renamed from: k */
        float f5665k;

        /* renamed from: l */
        float f5666l;

        /* renamed from: m */
        float f5667m;

        /* renamed from: n */
        Paint.Cap f5668n;

        /* renamed from: o */
        Paint.Join f5669o;

        /* renamed from: p */
        float f5670p;

        c() {
            this.f5661g = 0.0f;
            this.f5663i = 1.0f;
            this.f5664j = 1.0f;
            this.f5665k = 0.0f;
            this.f5666l = 1.0f;
            this.f5667m = 0.0f;
            this.f5668n = Paint.Cap.BUTT;
            this.f5669o = Paint.Join.MITER;
            this.f5670p = 4.0f;
        }

        c(c cVar) {
            super(cVar);
            this.f5661g = 0.0f;
            this.f5663i = 1.0f;
            this.f5664j = 1.0f;
            this.f5665k = 0.0f;
            this.f5666l = 1.0f;
            this.f5667m = 0.0f;
            this.f5668n = Paint.Cap.BUTT;
            this.f5669o = Paint.Join.MITER;
            this.f5670p = 4.0f;
            this.f5659e = cVar.f5659e;
            this.f5660f = cVar.f5660f;
            this.f5661g = cVar.f5661g;
            this.f5663i = cVar.f5663i;
            this.f5662h = cVar.f5662h;
            this.f5686c = cVar.f5686c;
            this.f5664j = cVar.f5664j;
            this.f5665k = cVar.f5665k;
            this.f5666l = cVar.f5666l;
            this.f5667m = cVar.f5667m;
            this.f5668n = cVar.f5668n;
            this.f5669o = cVar.f5669o;
            this.f5670p = cVar.f5670p;
        }

        /* renamed from: e */
        private Paint.Cap m7077e(int i6, Paint.Cap cap) {
            return i6 != 0 ? i6 != 1 ? i6 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        /* renamed from: f */
        private Paint.Join m7078f(int i6, Paint.Join join) {
            return i6 != 0 ? i6 != 1 ? i6 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        /* renamed from: h */
        private void m7079h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f5659e = null;
            if (C0523n.m3035j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5685b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5684a = C0560f.m3166d(string2);
                }
                this.f5662h = C0523n.m3030e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5664j = C0523n.m3031f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5664j);
                this.f5668n = m7077e(C0523n.m3032g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5668n);
                this.f5669o = m7078f(C0523n.m3032g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5669o);
                this.f5670p = C0523n.m3031f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5670p);
                this.f5660f = C0523n.m3030e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5663i = C0523n.m3031f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5663i);
                this.f5661g = C0523n.m3031f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5661g);
                this.f5666l = C0523n.m3031f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5666l);
                this.f5667m = C0523n.m3031f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5667m);
                this.f5665k = C0523n.m3031f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5665k);
                this.f5686c = C0523n.m3032g(typedArray, xmlPullParser, "fillType", 13, this.f5686c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1245j.e
        /* renamed from: a */
        public boolean mo7080a() {
            return this.f5662h.m2964i() || this.f5660f.m2964i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1245j.e
        /* renamed from: b */
        public boolean mo7081b(int[] iArr) {
            return this.f5660f.m2965j(iArr) | this.f5662h.m2965j(iArr);
        }

        /* renamed from: g */
        public void m7082g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5619c);
            m7079h(m3036k, xmlPullParser, theme);
            m3036k.recycle();
        }

        float getFillAlpha() {
            return this.f5664j;
        }

        int getFillColor() {
            return this.f5662h.m2961e();
        }

        float getStrokeAlpha() {
            return this.f5663i;
        }

        int getStrokeColor() {
            return this.f5660f.m2961e();
        }

        float getStrokeWidth() {
            return this.f5661g;
        }

        float getTrimPathEnd() {
            return this.f5666l;
        }

        float getTrimPathOffset() {
            return this.f5667m;
        }

        float getTrimPathStart() {
            return this.f5665k;
        }

        void setFillAlpha(float f6) {
            this.f5664j = f6;
        }

        void setFillColor(int i6) {
            this.f5662h.m2966k(i6);
        }

        void setStrokeAlpha(float f6) {
            this.f5663i = f6;
        }

        void setStrokeColor(int i6) {
            this.f5660f.m2966k(i6);
        }

        void setStrokeWidth(float f6) {
            this.f5661g = f6;
        }

        void setTrimPathEnd(float f6) {
            this.f5666l = f6;
        }

        void setTrimPathOffset(float f6) {
            this.f5667m = f6;
        }

        void setTrimPathStart(float f6) {
            this.f5665k = f6;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$d */
    private static class d extends e {

        /* renamed from: a */
        final Matrix f5671a;

        /* renamed from: b */
        final ArrayList<e> f5672b;

        /* renamed from: c */
        float f5673c;

        /* renamed from: d */
        private float f5674d;

        /* renamed from: e */
        private float f5675e;

        /* renamed from: f */
        private float f5676f;

        /* renamed from: g */
        private float f5677g;

        /* renamed from: h */
        private float f5678h;

        /* renamed from: i */
        private float f5679i;

        /* renamed from: j */
        final Matrix f5680j;

        /* renamed from: k */
        int f5681k;

        /* renamed from: l */
        private int[] f5682l;

        /* renamed from: m */
        private String f5683m;

        public d() {
            super();
            this.f5671a = new Matrix();
            this.f5672b = new ArrayList<>();
            this.f5673c = 0.0f;
            this.f5674d = 0.0f;
            this.f5675e = 0.0f;
            this.f5676f = 1.0f;
            this.f5677g = 1.0f;
            this.f5678h = 0.0f;
            this.f5679i = 0.0f;
            this.f5680j = new Matrix();
            this.f5683m = null;
        }

        public d(d dVar, C2607a<String, Object> c2607a) {
            super();
            f bVar;
            this.f5671a = new Matrix();
            this.f5672b = new ArrayList<>();
            this.f5673c = 0.0f;
            this.f5674d = 0.0f;
            this.f5675e = 0.0f;
            this.f5676f = 1.0f;
            this.f5677g = 1.0f;
            this.f5678h = 0.0f;
            this.f5679i = 0.0f;
            Matrix matrix = new Matrix();
            this.f5680j = matrix;
            this.f5683m = null;
            this.f5673c = dVar.f5673c;
            this.f5674d = dVar.f5674d;
            this.f5675e = dVar.f5675e;
            this.f5676f = dVar.f5676f;
            this.f5677g = dVar.f5677g;
            this.f5678h = dVar.f5678h;
            this.f5679i = dVar.f5679i;
            this.f5682l = dVar.f5682l;
            String str = dVar.f5683m;
            this.f5683m = str;
            this.f5681k = dVar.f5681k;
            if (str != null) {
                c2607a.put(str, this);
            }
            matrix.set(dVar.f5680j);
            ArrayList<e> arrayList = dVar.f5672b;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                e eVar = arrayList.get(i6);
                if (eVar instanceof d) {
                    this.f5672b.add(new d((d) eVar, c2607a));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f5672b.add(bVar);
                    String str2 = bVar.f5685b;
                    if (str2 != null) {
                        c2607a.put(str2, bVar);
                    }
                }
            }
        }

        /* renamed from: d */
        private void m7083d() {
            this.f5680j.reset();
            this.f5680j.postTranslate(-this.f5674d, -this.f5675e);
            this.f5680j.postScale(this.f5676f, this.f5677g);
            this.f5680j.postRotate(this.f5673c, 0.0f, 0.0f);
            this.f5680j.postTranslate(this.f5678h + this.f5674d, this.f5679i + this.f5675e);
        }

        /* renamed from: e */
        private void m7084e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5682l = null;
            this.f5673c = C0523n.m3031f(typedArray, xmlPullParser, "rotation", 5, this.f5673c);
            this.f5674d = typedArray.getFloat(1, this.f5674d);
            this.f5675e = typedArray.getFloat(2, this.f5675e);
            this.f5676f = C0523n.m3031f(typedArray, xmlPullParser, "scaleX", 3, this.f5676f);
            this.f5677g = C0523n.m3031f(typedArray, xmlPullParser, "scaleY", 4, this.f5677g);
            this.f5678h = C0523n.m3031f(typedArray, xmlPullParser, "translateX", 6, this.f5678h);
            this.f5679i = C0523n.m3031f(typedArray, xmlPullParser, "translateY", 7, this.f5679i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5683m = string;
            }
            m7083d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1245j.e
        /* renamed from: a */
        public boolean mo7080a() {
            for (int i6 = 0; i6 < this.f5672b.size(); i6++) {
                if (this.f5672b.get(i6).mo7080a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1245j.e
        /* renamed from: b */
        public boolean mo7081b(int[] iArr) {
            boolean z5 = false;
            for (int i6 = 0; i6 < this.f5672b.size(); i6++) {
                z5 |= this.f5672b.get(i6).mo7081b(iArr);
            }
            return z5;
        }

        /* renamed from: c */
        public void m7085c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5618b);
            m7084e(m3036k, xmlPullParser);
            m3036k.recycle();
        }

        public String getGroupName() {
            return this.f5683m;
        }

        public Matrix getLocalMatrix() {
            return this.f5680j;
        }

        public float getPivotX() {
            return this.f5674d;
        }

        public float getPivotY() {
            return this.f5675e;
        }

        public float getRotation() {
            return this.f5673c;
        }

        public float getScaleX() {
            return this.f5676f;
        }

        public float getScaleY() {
            return this.f5677g;
        }

        public float getTranslateX() {
            return this.f5678h;
        }

        public float getTranslateY() {
            return this.f5679i;
        }

        public void setPivotX(float f6) {
            if (f6 != this.f5674d) {
                this.f5674d = f6;
                m7083d();
            }
        }

        public void setPivotY(float f6) {
            if (f6 != this.f5675e) {
                this.f5675e = f6;
                m7083d();
            }
        }

        public void setRotation(float f6) {
            if (f6 != this.f5673c) {
                this.f5673c = f6;
                m7083d();
            }
        }

        public void setScaleX(float f6) {
            if (f6 != this.f5676f) {
                this.f5676f = f6;
                m7083d();
            }
        }

        public void setScaleY(float f6) {
            if (f6 != this.f5677g) {
                this.f5677g = f6;
                m7083d();
            }
        }

        public void setTranslateX(float f6) {
            if (f6 != this.f5678h) {
                this.f5678h = f6;
                m7083d();
            }
        }

        public void setTranslateY(float f6) {
            if (f6 != this.f5679i) {
                this.f5679i = f6;
                m7083d();
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$e */
    private static abstract class e {
        private e() {
        }

        /* renamed from: a */
        public boolean mo7080a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo7081b(int[] iArr) {
            return false;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$f */
    private static abstract class f extends e {

        /* renamed from: a */
        protected C0560f.b[] f5684a;

        /* renamed from: b */
        String f5685b;

        /* renamed from: c */
        int f5686c;

        /* renamed from: d */
        int f5687d;

        public f() {
            super();
            this.f5684a = null;
            this.f5686c = 0;
        }

        public f(f fVar) {
            super();
            this.f5684a = null;
            this.f5686c = 0;
            this.f5685b = fVar.f5685b;
            this.f5687d = fVar.f5687d;
            this.f5684a = C0560f.m3168f(fVar.f5684a);
        }

        /* renamed from: c */
        public boolean mo7075c() {
            return false;
        }

        /* renamed from: d */
        public void m7086d(Path path) {
            path.reset();
            C0560f.b[] bVarArr = this.f5684a;
            if (bVarArr != null) {
                C0560f.b.m3176e(bVarArr, path);
            }
        }

        public C0560f.b[] getPathData() {
            return this.f5684a;
        }

        public String getPathName() {
            return this.f5685b;
        }

        public void setPathData(C0560f.b[] bVarArr) {
            if (C0560f.m3164b(this.f5684a, bVarArr)) {
                C0560f.m3172j(this.f5684a, bVarArr);
            } else {
                this.f5684a = C0560f.m3168f(bVarArr);
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$g */
    private static class g {

        /* renamed from: q */
        private static final Matrix f5688q = new Matrix();

        /* renamed from: a */
        private final Path f5689a;

        /* renamed from: b */
        private final Path f5690b;

        /* renamed from: c */
        private final Matrix f5691c;

        /* renamed from: d */
        Paint f5692d;

        /* renamed from: e */
        Paint f5693e;

        /* renamed from: f */
        private PathMeasure f5694f;

        /* renamed from: g */
        private int f5695g;

        /* renamed from: h */
        final d f5696h;

        /* renamed from: i */
        float f5697i;

        /* renamed from: j */
        float f5698j;

        /* renamed from: k */
        float f5699k;

        /* renamed from: l */
        float f5700l;

        /* renamed from: m */
        int f5701m;

        /* renamed from: n */
        String f5702n;

        /* renamed from: o */
        Boolean f5703o;

        /* renamed from: p */
        final C2607a<String, Object> f5704p;

        public g() {
            this.f5691c = new Matrix();
            this.f5697i = 0.0f;
            this.f5698j = 0.0f;
            this.f5699k = 0.0f;
            this.f5700l = 0.0f;
            this.f5701m = 255;
            this.f5702n = null;
            this.f5703o = null;
            this.f5704p = new C2607a<>();
            this.f5696h = new d();
            this.f5689a = new Path();
            this.f5690b = new Path();
        }

        public g(g gVar) {
            this.f5691c = new Matrix();
            this.f5697i = 0.0f;
            this.f5698j = 0.0f;
            this.f5699k = 0.0f;
            this.f5700l = 0.0f;
            this.f5701m = 255;
            this.f5702n = null;
            this.f5703o = null;
            C2607a<String, Object> c2607a = new C2607a<>();
            this.f5704p = c2607a;
            this.f5696h = new d(gVar.f5696h, c2607a);
            this.f5689a = new Path(gVar.f5689a);
            this.f5690b = new Path(gVar.f5690b);
            this.f5697i = gVar.f5697i;
            this.f5698j = gVar.f5698j;
            this.f5699k = gVar.f5699k;
            this.f5700l = gVar.f5700l;
            this.f5695g = gVar.f5695g;
            this.f5701m = gVar.f5701m;
            this.f5702n = gVar.f5702n;
            String str = gVar.f5702n;
            if (str != null) {
                c2607a.put(str, this);
            }
            this.f5703o = gVar.f5703o;
        }

        /* renamed from: a */
        private static float m7087a(float f6, float f7, float f8, float f9) {
            return (f6 * f9) - (f7 * f8);
        }

        /* renamed from: c */
        private void m7088c(d dVar, Matrix matrix, Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            dVar.f5671a.set(matrix);
            dVar.f5671a.preConcat(dVar.f5680j);
            canvas.save();
            for (int i8 = 0; i8 < dVar.f5672b.size(); i8++) {
                e eVar = dVar.f5672b.get(i8);
                if (eVar instanceof d) {
                    m7088c((d) eVar, dVar.f5671a, canvas, i6, i7, colorFilter);
                } else if (eVar instanceof f) {
                    m7089d(dVar, (f) eVar, canvas, i6, i7, colorFilter);
                }
            }
            canvas.restore();
        }

        /* renamed from: d */
        private void m7089d(d dVar, f fVar, Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            float f6 = i6 / this.f5699k;
            float f7 = i7 / this.f5700l;
            float min = Math.min(f6, f7);
            Matrix matrix = dVar.f5671a;
            this.f5691c.set(matrix);
            this.f5691c.postScale(f6, f7);
            float m7090e = m7090e(matrix);
            if (m7090e == 0.0f) {
                return;
            }
            fVar.m7086d(this.f5689a);
            Path path = this.f5689a;
            this.f5690b.reset();
            if (fVar.mo7075c()) {
                this.f5690b.setFillType(fVar.f5686c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5690b.addPath(path, this.f5691c);
                canvas.clipPath(this.f5690b);
                return;
            }
            c cVar = (c) fVar;
            float f8 = cVar.f5665k;
            if (f8 != 0.0f || cVar.f5666l != 1.0f) {
                float f9 = cVar.f5667m;
                float f10 = (f8 + f9) % 1.0f;
                float f11 = (cVar.f5666l + f9) % 1.0f;
                if (this.f5694f == null) {
                    this.f5694f = new PathMeasure();
                }
                this.f5694f.setPath(this.f5689a, false);
                float length = this.f5694f.getLength();
                float f12 = f10 * length;
                float f13 = f11 * length;
                path.reset();
                if (f12 > f13) {
                    this.f5694f.getSegment(f12, length, path, true);
                    this.f5694f.getSegment(0.0f, f13, path, true);
                } else {
                    this.f5694f.getSegment(f12, f13, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f5690b.addPath(path, this.f5691c);
            if (cVar.f5662h.m2967l()) {
                C0513d c0513d = cVar.f5662h;
                if (this.f5693e == null) {
                    Paint paint = new Paint(1);
                    this.f5693e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5693e;
                if (c0513d.m2963h()) {
                    Shader m2962f = c0513d.m2962f();
                    m2962f.setLocalMatrix(this.f5691c);
                    paint2.setShader(m2962f);
                    paint2.setAlpha(Math.round(cVar.f5664j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C1245j.m7064a(c0513d.m2961e(), cVar.f5664j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5690b.setFillType(cVar.f5686c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5690b, paint2);
            }
            if (cVar.f5660f.m2967l()) {
                C0513d c0513d2 = cVar.f5660f;
                if (this.f5692d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5692d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5692d;
                Paint.Join join = cVar.f5669o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5668n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5670p);
                if (c0513d2.m2963h()) {
                    Shader m2962f2 = c0513d2.m2962f();
                    m2962f2.setLocalMatrix(this.f5691c);
                    paint4.setShader(m2962f2);
                    paint4.setAlpha(Math.round(cVar.f5663i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(C1245j.m7064a(c0513d2.m2961e(), cVar.f5663i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5661g * min * m7090e);
                canvas.drawPath(this.f5690b, paint4);
            }
        }

        /* renamed from: e */
        private float m7090e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float m7087a = m7087a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max(hypot, hypot2);
            if (max > 0.0f) {
                return Math.abs(m7087a) / max;
            }
            return 0.0f;
        }

        /* renamed from: b */
        public void m7091b(Canvas canvas, int i6, int i7, ColorFilter colorFilter) {
            m7088c(this.f5696h, f5688q, canvas, i6, i7, colorFilter);
        }

        /* renamed from: f */
        public boolean m7092f() {
            if (this.f5703o == null) {
                this.f5703o = Boolean.valueOf(this.f5696h.mo7080a());
            }
            return this.f5703o.booleanValue();
        }

        /* renamed from: g */
        public boolean m7093g(int[] iArr) {
            return this.f5696h.mo7081b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5701m;
        }

        public void setAlpha(float f6) {
            setRootAlpha((int) (f6 * 255.0f));
        }

        public void setRootAlpha(int i6) {
            this.f5701m = i6;
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$h */
    private static class h extends Drawable.ConstantState {

        /* renamed from: a */
        int f5705a;

        /* renamed from: b */
        g f5706b;

        /* renamed from: c */
        ColorStateList f5707c;

        /* renamed from: d */
        PorterDuff.Mode f5708d;

        /* renamed from: e */
        boolean f5709e;

        /* renamed from: f */
        Bitmap f5710f;

        /* renamed from: g */
        ColorStateList f5711g;

        /* renamed from: h */
        PorterDuff.Mode f5712h;

        /* renamed from: i */
        int f5713i;

        /* renamed from: j */
        boolean f5714j;

        /* renamed from: k */
        boolean f5715k;

        /* renamed from: l */
        Paint f5716l;

        public h() {
            this.f5707c = null;
            this.f5708d = C1245j.f5649o;
            this.f5706b = new g();
        }

        public h(h hVar) {
            this.f5707c = null;
            this.f5708d = C1245j.f5649o;
            if (hVar != null) {
                this.f5705a = hVar.f5705a;
                g gVar = new g(hVar.f5706b);
                this.f5706b = gVar;
                if (hVar.f5706b.f5693e != null) {
                    gVar.f5693e = new Paint(hVar.f5706b.f5693e);
                }
                if (hVar.f5706b.f5692d != null) {
                    this.f5706b.f5692d = new Paint(hVar.f5706b.f5692d);
                }
                this.f5707c = hVar.f5707c;
                this.f5708d = hVar.f5708d;
                this.f5709e = hVar.f5709e;
            }
        }

        /* renamed from: a */
        public boolean m7094a(int i6, int i7) {
            return i6 == this.f5710f.getWidth() && i7 == this.f5710f.getHeight();
        }

        /* renamed from: b */
        public boolean m7095b() {
            return !this.f5715k && this.f5711g == this.f5707c && this.f5712h == this.f5708d && this.f5714j == this.f5709e && this.f5713i == this.f5706b.getRootAlpha();
        }

        /* renamed from: c */
        public void m7096c(int i6, int i7) {
            if (this.f5710f == null || !m7094a(i6, i7)) {
                this.f5710f = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                this.f5715k = true;
            }
        }

        /* renamed from: d */
        public void m7097d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5710f, (Rect) null, rect, m7098e(colorFilter));
        }

        /* renamed from: e */
        public Paint m7098e(ColorFilter colorFilter) {
            if (!m7099f() && colorFilter == null) {
                return null;
            }
            if (this.f5716l == null) {
                Paint paint = new Paint();
                this.f5716l = paint;
                paint.setFilterBitmap(true);
            }
            this.f5716l.setAlpha(this.f5706b.getRootAlpha());
            this.f5716l.setColorFilter(colorFilter);
            return this.f5716l;
        }

        /* renamed from: f */
        public boolean m7099f() {
            return this.f5706b.getRootAlpha() < 255;
        }

        /* renamed from: g */
        public boolean m7100g() {
            return this.f5706b.m7092f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5705a;
        }

        /* renamed from: h */
        public boolean m7101h(int[] iArr) {
            boolean m7093g = this.f5706b.m7093g(iArr);
            this.f5715k |= m7093g;
            return m7093g;
        }

        /* renamed from: i */
        public void m7102i() {
            this.f5711g = this.f5707c;
            this.f5712h = this.f5708d;
            this.f5713i = this.f5706b.getRootAlpha();
            this.f5714j = this.f5709e;
            this.f5715k = false;
        }

        /* renamed from: j */
        public void m7103j(int i6, int i7) {
            this.f5710f.eraseColor(0);
            this.f5706b.m7091b(new Canvas(this.f5710f), i6, i7, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C1245j(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C1245j(this);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.j$i */
    private static class i extends Drawable.ConstantState {

        /* renamed from: a */
        private final Drawable.ConstantState f5717a;

        public i(Drawable.ConstantState constantState) {
            this.f5717a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5717a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5717a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1245j c1245j = new C1245j();
            c1245j.f5648c = (VectorDrawable) this.f5717a.newDrawable();
            return c1245j;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1245j c1245j = new C1245j();
            c1245j.f5648c = (VectorDrawable) this.f5717a.newDrawable(resources);
            return c1245j;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1245j c1245j = new C1245j();
            c1245j.f5648c = (VectorDrawable) this.f5717a.newDrawable(resources, theme);
            return c1245j;
        }
    }

    C1245j() {
        this.f5654j = true;
        this.f5656l = new float[9];
        this.f5657m = new Matrix();
        this.f5658n = new Rect();
        this.f5650f = new h();
    }

    C1245j(h hVar) {
        this.f5654j = true;
        this.f5656l = new float[9];
        this.f5657m = new Matrix();
        this.f5658n = new Rect();
        this.f5650f = hVar;
        this.f5651g = m7073j(this.f5651g, hVar.f5707c, hVar.f5708d);
    }

    /* renamed from: a */
    static int m7064a(int i6, float f6) {
        return (i6 & 16777215) | (((int) (Color.alpha(i6) * f6)) << 24);
    }

    /* renamed from: b */
    public static C1245j m7065b(Resources resources, int i6, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C1245j c1245j = new C1245j();
            c1245j.f5648c = C0517h.m2999e(resources, i6, theme);
            c1245j.f5655k = new i(c1245j.f5648c.getConstantState());
            return c1245j;
        }
        try {
            XmlResourceParser xml = resources.getXml(i6);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m7066c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e6) {
            Log.e("VectorDrawableCompat", "parser error", e6);
            return null;
        }
    }

    /* renamed from: c */
    public static C1245j m7066c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        C1245j c1245j = new C1245j();
        c1245j.inflate(resources, xmlPullParser, attributeSet, theme);
        return c1245j;
    }

    /* renamed from: e */
    private void m7067e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i6;
        int i7;
        h hVar = this.f5650f;
        g gVar = hVar.f5706b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f5696h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z5 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.m7082g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f5672b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f5704p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f5705a = cVar.f5687d | hVar.f5705a;
                    z5 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        bVar.m7076e(resources, attributeSet, theme, xmlPullParser);
                        dVar.f5672b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f5704p.put(bVar.getPathName(), bVar);
                        }
                        i6 = hVar.f5705a;
                        i7 = bVar.f5687d;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        dVar2.m7085c(resources, attributeSet, theme, xmlPullParser);
                        dVar.f5672b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.f5704p.put(dVar2.getGroupName(), dVar2);
                        }
                        i6 = hVar.f5705a;
                        i7 = dVar2.f5681k;
                    }
                    hVar.f5705a = i7 | i6;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* renamed from: f */
    private boolean m7068f() {
        return isAutoMirrored() && C0537a.m3102f(this) == 1;
    }

    /* renamed from: g */
    private static PorterDuff.Mode m7069g(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* renamed from: i */
    private void m7070i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        h hVar = this.f5650f;
        g gVar = hVar.f5706b;
        hVar.f5708d = m7069g(C0523n.m3032g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList m3028c = C0523n.m3028c(typedArray, xmlPullParser, theme, "tint", 1);
        if (m3028c != null) {
            hVar.f5707c = m3028c;
        }
        hVar.f5709e = C0523n.m3026a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5709e);
        gVar.f5699k = C0523n.m3031f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f5699k);
        float m3031f = C0523n.m3031f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f5700l);
        gVar.f5700l = m3031f;
        if (gVar.f5699k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (m3031f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f5697i = typedArray.getDimension(3, gVar.f5697i);
        float dimension = typedArray.getDimension(2, gVar.f5698j);
        gVar.f5698j = dimension;
        if (gVar.f5697i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(C0523n.m3031f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f5702n = string;
            gVar.f5704p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5648c;
        if (drawable == null) {
            return false;
        }
        C0537a.m3098b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    Object m7071d(String str) {
        return this.f5650f.f5706b.f5704p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5658n);
        if (this.f5658n.width() <= 0 || this.f5658n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5652h;
        if (colorFilter == null) {
            colorFilter = this.f5651g;
        }
        canvas.getMatrix(this.f5657m);
        this.f5657m.getValues(this.f5656l);
        float abs = Math.abs(this.f5656l[0]);
        float abs2 = Math.abs(this.f5656l[4]);
        float abs3 = Math.abs(this.f5656l[1]);
        float abs4 = Math.abs(this.f5656l[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = Math.min(2048, (int) (this.f5658n.width() * abs));
        int min2 = Math.min(2048, (int) (this.f5658n.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        Rect rect = this.f5658n;
        canvas.translate(rect.left, rect.top);
        if (m7068f()) {
            canvas.translate(this.f5658n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5658n.offsetTo(0, 0);
        this.f5650f.m7096c(min, min2);
        if (!this.f5654j) {
            this.f5650f.m7103j(min, min2);
        } else if (!this.f5650f.m7095b()) {
            this.f5650f.m7103j(min, min2);
            this.f5650f.m7102i();
        }
        this.f5650f.m7097d(canvas, colorFilter, this.f5658n);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3100d(drawable) : this.f5650f.f5706b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5650f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3101e(drawable) : this.f5652h;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5648c != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f5648c.getConstantState());
        }
        this.f5650f.f5705a = getChangingConfigurations();
        return this.f5650f;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5650f.f5706b.f5698j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5650f.f5706b.f5697i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* renamed from: h */
    void m7072h(boolean z5) {
        this.f5654j = z5;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3103g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5650f;
        hVar.f5706b = new g();
        TypedArray m3036k = C0523n.m3036k(resources, theme, attributeSet, C1236a.f5617a);
        m7070i(m3036k, xmlPullParser, theme);
        m3036k.recycle();
        hVar.f5705a = getChangingConfigurations();
        hVar.f5715k = true;
        m7067e(resources, xmlPullParser, attributeSet, theme);
        this.f5651g = m7073j(this.f5651g, hVar.f5707c, hVar.f5708d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5648c;
        return drawable != null ? C0537a.m3104h(drawable) : this.f5650f.f5709e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f5650f) != null && (hVar.m7100g() || ((colorStateList = this.f5650f.f5707c) != null && colorStateList.isStateful())));
    }

    /* renamed from: j */
    PorterDuffColorFilter m7073j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5653i && super.mutate() == this) {
            this.f5650f = new h(this.f5650f);
            this.f5653i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f5650f;
        ColorStateList colorStateList = hVar.f5707c;
        if (colorStateList == null || (mode = hVar.f5708d) == null) {
            z5 = false;
        } else {
            this.f5651g = m7073j(this.f5651g, colorStateList, mode);
            invalidateSelf();
            z5 = true;
        }
        if (!hVar.m7100g() || !hVar.m7101h(iArr)) {
            return z5;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j6);
        } else {
            super.scheduleSelf(runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else if (this.f5650f.f5706b.getRootAlpha() != i6) {
            this.f5650f.f5706b.setRootAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3106j(drawable, z5);
        } else {
            this.f5650f.f5709e = z5;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i6) {
        super.setChangingConfigurations(i6);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i6, PorterDuff.Mode mode) {
        super.setColorFilter(i6, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5652h = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z5) {
        super.setFilterBitmap(z5);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f6, float f7) {
        super.setHotspot(f6, f7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i6, int i7, int i8, int i9) {
        super.setHotspotBounds(i6, i7, i8, i9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1244i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3110n(drawable, i6);
        } else {
            setTintList(ColorStateList.valueOf(i6));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3111o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5650f;
        if (hVar.f5707c != colorStateList) {
            hVar.f5707c = colorStateList;
            this.f5651g = m7073j(this.f5651g, colorStateList, hVar.f5708d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            C0537a.m3112p(drawable, mode);
            return;
        }
        h hVar = this.f5650f;
        if (hVar.f5708d != mode) {
            hVar.f5708d = mode;
            this.f5651g = m7073j(this.f5651g, hVar.f5707c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f5648c;
        return drawable != null ? drawable.setVisible(z5, z6) : super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5648c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
