package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.C0451e;
import p022d.C2348a;

/* loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* renamed from: h */
    private C0438c f2558h;

    /* renamed from: i */
    private boolean f2559i;

    /* renamed from: j */
    private Drawable f2560j;

    /* renamed from: k */
    private Drawable f2561k;

    /* renamed from: l */
    private float f2562l;

    /* renamed from: m */
    private float f2563m;

    /* renamed from: n */
    private float f2564n;

    /* renamed from: o */
    private Path f2565o;

    /* renamed from: p */
    ViewOutlineProvider f2566p;

    /* renamed from: q */
    RectF f2567q;

    /* renamed from: r */
    Drawable[] f2568r;

    /* renamed from: s */
    LayerDrawable f2569s;

    /* renamed from: t */
    float f2570t;

    /* renamed from: u */
    float f2571u;

    /* renamed from: v */
    float f2572v;

    /* renamed from: w */
    float f2573w;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$a */
    class C0436a extends ViewOutlineProvider {
        C0436a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.f2563m) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$b */
    class C0437b extends ViewOutlineProvider {
        C0437b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f2564n);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterView$c */
    static class C0438c {

        /* renamed from: a */
        float[] f2576a = new float[20];

        /* renamed from: b */
        ColorMatrix f2577b = new ColorMatrix();

        /* renamed from: c */
        ColorMatrix f2578c = new ColorMatrix();

        /* renamed from: d */
        float f2579d = 1.0f;

        /* renamed from: e */
        float f2580e = 1.0f;

        /* renamed from: f */
        float f2581f = 1.0f;

        /* renamed from: g */
        float f2582g = 1.0f;

        C0438c() {
        }

        /* renamed from: a */
        private void m2523a(float f6) {
            float[] fArr = this.f2576a;
            fArr[0] = f6;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f6;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: b */
        private void m2524b(float f6) {
            float f7 = 1.0f - f6;
            float f8 = 0.2999f * f7;
            float f9 = 0.587f * f7;
            float f10 = f7 * 0.114f;
            float[] fArr = this.f2576a;
            fArr[0] = f8 + f6;
            fArr[1] = f9;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f8;
            fArr[6] = f9 + f6;
            fArr[7] = f10;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f8;
            fArr[11] = f9;
            fArr[12] = f10 + f6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: d */
        private void m2525d(float f6) {
            float log;
            float f7;
            if (f6 <= 0.0f) {
                f6 = 0.01f;
            }
            float f8 = (5000.0f / f6) / 100.0f;
            if (f8 > 66.0f) {
                double d6 = f8 - 60.0f;
                f7 = ((float) Math.pow(d6, -0.13320475816726685d)) * 329.69873f;
                log = ((float) Math.pow(d6, 0.07551484555006027d)) * 288.12216f;
            } else {
                log = (((float) Math.log(f8)) * 99.4708f) - 161.11957f;
                f7 = 255.0f;
            }
            float log2 = f8 < 66.0f ? f8 > 19.0f ? (((float) Math.log(f8 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f7, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log2, 0.0f));
            float log3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float log4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float min4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float min5 = Math.min(255.0f, Math.max(log3, 0.0f));
            float min6 = min3 / Math.min(255.0f, Math.max(log4, 0.0f));
            float[] fArr = this.f2576a;
            fArr[0] = min / min4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / min5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = min6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* renamed from: c */
        void m2526c(ImageView imageView) {
            boolean z5;
            this.f2577b.reset();
            float f6 = this.f2580e;
            boolean z6 = true;
            if (f6 != 1.0f) {
                m2524b(f6);
                this.f2577b.set(this.f2576a);
                z5 = true;
            } else {
                z5 = false;
            }
            float f7 = this.f2581f;
            if (f7 != 1.0f) {
                this.f2578c.setScale(f7, f7, f7, 1.0f);
                this.f2577b.postConcat(this.f2578c);
                z5 = true;
            }
            float f8 = this.f2582g;
            if (f8 != 1.0f) {
                m2525d(f8);
                this.f2578c.set(this.f2576a);
                this.f2577b.postConcat(this.f2578c);
                z5 = true;
            }
            float f9 = this.f2579d;
            if (f9 != 1.0f) {
                m2523a(f9);
                this.f2578c.set(this.f2576a);
                this.f2577b.postConcat(this.f2578c);
            } else {
                z6 = z5;
            }
            if (z6) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f2577b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.f2558h = new C0438c();
        this.f2559i = true;
        this.f2560j = null;
        this.f2561k = null;
        this.f2562l = 0.0f;
        this.f2563m = 0.0f;
        this.f2564n = Float.NaN;
        this.f2568r = new Drawable[2];
        this.f2570t = Float.NaN;
        this.f2571u = Float.NaN;
        this.f2572v = Float.NaN;
        this.f2573w = Float.NaN;
        m2520e(context, null);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2558h = new C0438c();
        this.f2559i = true;
        this.f2560j = null;
        this.f2561k = null;
        this.f2562l = 0.0f;
        this.f2563m = 0.0f;
        this.f2564n = Float.NaN;
        this.f2568r = new Drawable[2];
        this.f2570t = Float.NaN;
        this.f2571u = Float.NaN;
        this.f2572v = Float.NaN;
        this.f2573w = Float.NaN;
        m2520e(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2558h = new C0438c();
        this.f2559i = true;
        this.f2560j = null;
        this.f2561k = null;
        this.f2562l = 0.0f;
        this.f2563m = 0.0f;
        this.f2564n = Float.NaN;
        this.f2568r = new Drawable[2];
        this.f2570t = Float.NaN;
        this.f2571u = Float.NaN;
        this.f2572v = Float.NaN;
        this.f2573w = Float.NaN;
        m2520e(context, attributeSet);
    }

    /* renamed from: e */
    private void m2520e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f2560j = obtainStyledAttributes.getDrawable(C0451e.ImageFilterView_altSrc);
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ImageFilterView_crossfade) {
                    this.f2562l = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == C0451e.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_brightness) {
                    setBrightness(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f2559i));
                } else if (index == C0451e.ImageFilterView_imagePanX) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f2570t));
                } else if (index == C0451e.ImageFilterView_imagePanY) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f2571u));
                } else if (index == C0451e.ImageFilterView_imageRotate) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f2573w));
                } else if (index == C0451e.ImageFilterView_imageZoom) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f2572v));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f2561k = drawable;
            if (this.f2560j == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f2561k = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f2568r;
                    Drawable mutate = drawable2.mutate();
                    this.f2561k = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f2568r;
            Drawable mutate2 = getDrawable().mutate();
            this.f2561k = mutate2;
            drawableArr2[0] = mutate2;
            this.f2568r[1] = this.f2560j.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f2568r);
            this.f2569s = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f2562l * 255.0f));
            if (!this.f2559i) {
                this.f2569s.getDrawable(0).setAlpha((int) ((1.0f - this.f2562l) * 255.0f));
            }
            super.setImageDrawable(this.f2569s);
        }
    }

    /* renamed from: f */
    private void m2521f() {
        if (Float.isNaN(this.f2570t) && Float.isNaN(this.f2571u) && Float.isNaN(this.f2572v) && Float.isNaN(this.f2573w)) {
            return;
        }
        float f6 = Float.isNaN(this.f2570t) ? 0.0f : this.f2570t;
        float f7 = Float.isNaN(this.f2571u) ? 0.0f : this.f2571u;
        float f8 = Float.isNaN(this.f2572v) ? 1.0f : this.f2572v;
        float f9 = Float.isNaN(this.f2573w) ? 0.0f : this.f2573w;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f10 = f8 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f10, f10);
        float f11 = intrinsicWidth * f10;
        float f12 = f10 * intrinsicHeight;
        matrix.postTranslate((((f6 * (width - f11)) + width) - f11) * 0.5f, (((f7 * (height - f12)) + height) - f12) * 0.5f);
        matrix.postRotate(f9, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: g */
    private void m2522g() {
        if (Float.isNaN(this.f2570t) && Float.isNaN(this.f2571u) && Float.isNaN(this.f2572v) && Float.isNaN(this.f2573w)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m2521f();
        }
    }

    private void setOverlay(boolean z5) {
        this.f2559i = z5;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f2558h.f2579d;
    }

    public float getContrast() {
        return this.f2558h.f2581f;
    }

    public float getCrossfade() {
        return this.f2562l;
    }

    public float getImagePanX() {
        return this.f2570t;
    }

    public float getImagePanY() {
        return this.f2571u;
    }

    public float getImageRotate() {
        return this.f2573w;
    }

    public float getImageZoom() {
        return this.f2572v;
    }

    public float getRound() {
        return this.f2564n;
    }

    public float getRoundPercent() {
        return this.f2563m;
    }

    public float getSaturation() {
        return this.f2558h.f2580e;
    }

    public float getWarmth() {
        return this.f2558h.f2582g;
    }

    @Override // android.view.View
    public void layout(int i6, int i7, int i8, int i9) {
        super.layout(i6, i7, i8, i9);
        m2521f();
    }

    public void setAltImageResource(int i6) {
        Drawable mutate = C2348a.m12578b(getContext(), i6).mutate();
        this.f2560j = mutate;
        Drawable[] drawableArr = this.f2568r;
        drawableArr[0] = this.f2561k;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2568r);
        this.f2569s = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2562l);
    }

    public void setBrightness(float f6) {
        C0438c c0438c = this.f2558h;
        c0438c.f2579d = f6;
        c0438c.m2526c(this);
    }

    public void setContrast(float f6) {
        C0438c c0438c = this.f2558h;
        c0438c.f2581f = f6;
        c0438c.m2526c(this);
    }

    public void setCrossfade(float f6) {
        this.f2562l = f6;
        if (this.f2568r != null) {
            if (!this.f2559i) {
                this.f2569s.getDrawable(0).setAlpha((int) ((1.0f - this.f2562l) * 255.0f));
            }
            this.f2569s.getDrawable(1).setAlpha((int) (this.f2562l * 255.0f));
            super.setImageDrawable(this.f2569s);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f2560j == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f2561k = mutate;
        Drawable[] drawableArr = this.f2568r;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f2560j;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2568r);
        this.f2569s = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2562l);
    }

    public void setImagePanX(float f6) {
        this.f2570t = f6;
        m2522g();
    }

    public void setImagePanY(float f6) {
        this.f2571u = f6;
        m2522g();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i6) {
        if (this.f2560j == null) {
            super.setImageResource(i6);
            return;
        }
        Drawable mutate = C2348a.m12578b(getContext(), i6).mutate();
        this.f2561k = mutate;
        Drawable[] drawableArr = this.f2568r;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f2560j;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2568r);
        this.f2569s = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2562l);
    }

    public void setImageRotate(float f6) {
        this.f2573w = f6;
        m2522g();
    }

    public void setImageZoom(float f6) {
        this.f2572v = f6;
        m2522g();
    }

    public void setRound(float f6) {
        if (Float.isNaN(f6)) {
            this.f2564n = f6;
            float f7 = this.f2563m;
            this.f2563m = -1.0f;
            setRoundPercent(f7);
            return;
        }
        boolean z5 = this.f2564n != f6;
        this.f2564n = f6;
        if (f6 != 0.0f) {
            if (this.f2565o == null) {
                this.f2565o = new Path();
            }
            if (this.f2567q == null) {
                this.f2567q = new RectF();
            }
            if (this.f2566p == null) {
                C0437b c0437b = new C0437b();
                this.f2566p = c0437b;
                setOutlineProvider(c0437b);
            }
            setClipToOutline(true);
            this.f2567q.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2565o.reset();
            Path path = this.f2565o;
            RectF rectF = this.f2567q;
            float f8 = this.f2564n;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5 = this.f2563m != f6;
        this.f2563m = f6;
        if (f6 != 0.0f) {
            if (this.f2565o == null) {
                this.f2565o = new Path();
            }
            if (this.f2567q == null) {
                this.f2567q = new RectF();
            }
            if (this.f2566p == null) {
                C0436a c0436a = new C0436a();
                this.f2566p = c0436a;
                setOutlineProvider(c0436a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2563m) / 2.0f;
            this.f2567q.set(0.0f, 0.0f, width, height);
            this.f2565o.reset();
            this.f2565o.addRoundRect(this.f2567q, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f6) {
        C0438c c0438c = this.f2558h;
        c0438c.f2580e = f6;
        c0438c.m2526c(this);
    }

    public void setWarmth(float f6) {
        C0438c c0438c = this.f2558h;
        c0438c.f2582g = f6;
        c0438c.m2526c(this);
    }
}
