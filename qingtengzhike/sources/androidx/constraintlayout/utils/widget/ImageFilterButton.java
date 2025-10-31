package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.C0451e;
import p022d.C2348a;

/* loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* renamed from: h */
    private ImageFilterView.C0438c f2540h;

    /* renamed from: i */
    private float f2541i;

    /* renamed from: j */
    private float f2542j;

    /* renamed from: k */
    private float f2543k;

    /* renamed from: l */
    private Path f2544l;

    /* renamed from: m */
    ViewOutlineProvider f2545m;

    /* renamed from: n */
    RectF f2546n;

    /* renamed from: o */
    Drawable[] f2547o;

    /* renamed from: p */
    LayerDrawable f2548p;

    /* renamed from: q */
    private boolean f2549q;

    /* renamed from: r */
    private Drawable f2550r;

    /* renamed from: s */
    private Drawable f2551s;

    /* renamed from: t */
    private float f2552t;

    /* renamed from: u */
    private float f2553u;

    /* renamed from: v */
    private float f2554v;

    /* renamed from: w */
    private float f2555w;

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$a */
    class C0434a extends ViewOutlineProvider {
        C0434a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.f2542j) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.ImageFilterButton$b */
    class C0435b extends ViewOutlineProvider {
        C0435b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f2543k);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.f2540h = new ImageFilterView.C0438c();
        this.f2541i = 0.0f;
        this.f2542j = 0.0f;
        this.f2543k = Float.NaN;
        this.f2547o = new Drawable[2];
        this.f2549q = true;
        this.f2550r = null;
        this.f2551s = null;
        this.f2552t = Float.NaN;
        this.f2553u = Float.NaN;
        this.f2554v = Float.NaN;
        this.f2555w = Float.NaN;
        m2515c(context, null);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2540h = new ImageFilterView.C0438c();
        this.f2541i = 0.0f;
        this.f2542j = 0.0f;
        this.f2543k = Float.NaN;
        this.f2547o = new Drawable[2];
        this.f2549q = true;
        this.f2550r = null;
        this.f2551s = null;
        this.f2552t = Float.NaN;
        this.f2553u = Float.NaN;
        this.f2554v = Float.NaN;
        this.f2555w = Float.NaN;
        m2515c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2540h = new ImageFilterView.C0438c();
        this.f2541i = 0.0f;
        this.f2542j = 0.0f;
        this.f2543k = Float.NaN;
        this.f2547o = new Drawable[2];
        this.f2549q = true;
        this.f2550r = null;
        this.f2551s = null;
        this.f2552t = Float.NaN;
        this.f2553u = Float.NaN;
        this.f2554v = Float.NaN;
        this.f2555w = Float.NaN;
        m2515c(context, attributeSet);
    }

    /* renamed from: c */
    private void m2515c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            this.f2550r = obtainStyledAttributes.getDrawable(C0451e.ImageFilterView_altSrc);
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ImageFilterView_crossfade) {
                    this.f2541i = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == C0451e.ImageFilterView_warmth) {
                    setWarmth(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_saturation) {
                    setSaturation(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_contrast) {
                    setContrast(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_overlay) {
                    setOverlay(obtainStyledAttributes.getBoolean(index, this.f2549q));
                } else if (index == C0451e.ImageFilterView_imagePanX) {
                    setImagePanX(obtainStyledAttributes.getFloat(index, this.f2552t));
                } else if (index == C0451e.ImageFilterView_imagePanY) {
                    setImagePanY(obtainStyledAttributes.getFloat(index, this.f2553u));
                } else if (index == C0451e.ImageFilterView_imageRotate) {
                    setImageRotate(obtainStyledAttributes.getFloat(index, this.f2555w));
                } else if (index == C0451e.ImageFilterView_imageZoom) {
                    setImageZoom(obtainStyledAttributes.getFloat(index, this.f2554v));
                }
            }
            obtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f2551s = drawable;
            if (this.f2550r == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f2551s = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f2547o;
                    Drawable mutate = drawable2.mutate();
                    this.f2551s = mutate;
                    drawableArr[0] = mutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f2547o;
            Drawable mutate2 = getDrawable().mutate();
            this.f2551s = mutate2;
            drawableArr2[0] = mutate2;
            this.f2547o[1] = this.f2550r.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f2547o);
            this.f2548p = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f2541i * 255.0f));
            if (!this.f2549q) {
                this.f2548p.getDrawable(0).setAlpha((int) ((1.0f - this.f2541i) * 255.0f));
            }
            super.setImageDrawable(this.f2548p);
        }
    }

    /* renamed from: d */
    private void m2516d() {
        if (Float.isNaN(this.f2552t) && Float.isNaN(this.f2553u) && Float.isNaN(this.f2554v) && Float.isNaN(this.f2555w)) {
            return;
        }
        float f6 = Float.isNaN(this.f2552t) ? 0.0f : this.f2552t;
        float f7 = Float.isNaN(this.f2553u) ? 0.0f : this.f2553u;
        float f8 = Float.isNaN(this.f2554v) ? 1.0f : this.f2554v;
        float f9 = Float.isNaN(this.f2555w) ? 0.0f : this.f2555w;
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

    /* renamed from: e */
    private void m2517e() {
        if (Float.isNaN(this.f2552t) && Float.isNaN(this.f2553u) && Float.isNaN(this.f2554v) && Float.isNaN(this.f2555w)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m2516d();
        }
    }

    private void setOverlay(boolean z5) {
        this.f2549q = z5;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f2540h.f2581f;
    }

    public float getCrossfade() {
        return this.f2541i;
    }

    public float getImagePanX() {
        return this.f2552t;
    }

    public float getImagePanY() {
        return this.f2553u;
    }

    public float getImageRotate() {
        return this.f2555w;
    }

    public float getImageZoom() {
        return this.f2554v;
    }

    public float getRound() {
        return this.f2543k;
    }

    public float getRoundPercent() {
        return this.f2542j;
    }

    public float getSaturation() {
        return this.f2540h.f2580e;
    }

    public float getWarmth() {
        return this.f2540h.f2582g;
    }

    @Override // android.view.View
    public void layout(int i6, int i7, int i8, int i9) {
        super.layout(i6, i7, i8, i9);
        m2516d();
    }

    public void setAltImageResource(int i6) {
        Drawable mutate = C2348a.m12578b(getContext(), i6).mutate();
        this.f2550r = mutate;
        Drawable[] drawableArr = this.f2547o;
        drawableArr[0] = this.f2551s;
        drawableArr[1] = mutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2547o);
        this.f2548p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2541i);
    }

    public void setBrightness(float f6) {
        ImageFilterView.C0438c c0438c = this.f2540h;
        c0438c.f2579d = f6;
        c0438c.m2526c(this);
    }

    public void setContrast(float f6) {
        ImageFilterView.C0438c c0438c = this.f2540h;
        c0438c.f2581f = f6;
        c0438c.m2526c(this);
    }

    public void setCrossfade(float f6) {
        this.f2541i = f6;
        if (this.f2547o != null) {
            if (!this.f2549q) {
                this.f2548p.getDrawable(0).setAlpha((int) ((1.0f - this.f2541i) * 255.0f));
            }
            this.f2548p.getDrawable(1).setAlpha((int) (this.f2541i * 255.0f));
            super.setImageDrawable(this.f2548p);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f2550r == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable mutate = drawable.mutate();
        this.f2551s = mutate;
        Drawable[] drawableArr = this.f2547o;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f2550r;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2547o);
        this.f2548p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2541i);
    }

    public void setImagePanX(float f6) {
        this.f2552t = f6;
        m2517e();
    }

    public void setImagePanY(float f6) {
        this.f2553u = f6;
        m2517e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i6) {
        if (this.f2550r == null) {
            super.setImageResource(i6);
            return;
        }
        Drawable mutate = C2348a.m12578b(getContext(), i6).mutate();
        this.f2551s = mutate;
        Drawable[] drawableArr = this.f2547o;
        drawableArr[0] = mutate;
        drawableArr[1] = this.f2550r;
        LayerDrawable layerDrawable = new LayerDrawable(this.f2547o);
        this.f2548p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f2541i);
    }

    public void setImageRotate(float f6) {
        this.f2555w = f6;
        m2517e();
    }

    public void setImageZoom(float f6) {
        this.f2554v = f6;
        m2517e();
    }

    public void setRound(float f6) {
        if (Float.isNaN(f6)) {
            this.f2543k = f6;
            float f7 = this.f2542j;
            this.f2542j = -1.0f;
            setRoundPercent(f7);
            return;
        }
        boolean z5 = this.f2543k != f6;
        this.f2543k = f6;
        if (f6 != 0.0f) {
            if (this.f2544l == null) {
                this.f2544l = new Path();
            }
            if (this.f2546n == null) {
                this.f2546n = new RectF();
            }
            if (this.f2545m == null) {
                C0435b c0435b = new C0435b();
                this.f2545m = c0435b;
                setOutlineProvider(c0435b);
            }
            setClipToOutline(true);
            this.f2546n.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2544l.reset();
            Path path = this.f2544l;
            RectF rectF = this.f2546n;
            float f8 = this.f2543k;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5 = this.f2542j != f6;
        this.f2542j = f6;
        if (f6 != 0.0f) {
            if (this.f2544l == null) {
                this.f2544l = new Path();
            }
            if (this.f2546n == null) {
                this.f2546n = new RectF();
            }
            if (this.f2545m == null) {
                C0434a c0434a = new C0434a();
                this.f2545m = c0434a;
                setOutlineProvider(c0434a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2542j) / 2.0f;
            this.f2546n.set(0.0f, 0.0f, width, height);
            this.f2544l.reset();
            this.f2544l.addRoundRect(this.f2546n, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f6) {
        ImageFilterView.C0438c c0438c = this.f2540h;
        c0438c.f2580e = f6;
        c0438c.m2526c(this);
    }

    public void setWarmth(float f6) {
        ImageFilterView.C0438c c0438c = this.f2540h;
        c0438c.f2582g = f6;
        c0438c.m2526c(this);
    }
}
