package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.motion.widget.C0414a;
import androidx.constraintlayout.motion.widget.InterfaceC0416c;
import androidx.constraintlayout.widget.C0451e;
import p014c.C1358a;

/* loaded from: classes.dex */
public class MotionLabel extends View implements InterfaceC0416c {

    /* renamed from: c0 */
    static String f2601c0 = "MotionLabel";

    /* renamed from: A */
    private Layout f2602A;

    /* renamed from: B */
    private int f2603B;

    /* renamed from: C */
    private int f2604C;

    /* renamed from: D */
    private boolean f2605D;

    /* renamed from: E */
    private float f2606E;

    /* renamed from: F */
    private float f2607F;

    /* renamed from: G */
    private float f2608G;

    /* renamed from: H */
    private Drawable f2609H;

    /* renamed from: I */
    Matrix f2610I;

    /* renamed from: J */
    private Bitmap f2611J;

    /* renamed from: K */
    private BitmapShader f2612K;

    /* renamed from: L */
    private Matrix f2613L;

    /* renamed from: M */
    private float f2614M;

    /* renamed from: N */
    private float f2615N;

    /* renamed from: O */
    private float f2616O;

    /* renamed from: P */
    private float f2617P;

    /* renamed from: Q */
    Paint f2618Q;

    /* renamed from: R */
    private int f2619R;

    /* renamed from: S */
    Rect f2620S;

    /* renamed from: T */
    Paint f2621T;

    /* renamed from: U */
    float f2622U;

    /* renamed from: V */
    float f2623V;

    /* renamed from: W */
    float f2624W;

    /* renamed from: a0 */
    float f2625a0;

    /* renamed from: b0 */
    float f2626b0;

    /* renamed from: c */
    TextPaint f2627c;

    /* renamed from: f */
    Path f2628f;

    /* renamed from: g */
    private int f2629g;

    /* renamed from: h */
    private int f2630h;

    /* renamed from: i */
    private boolean f2631i;

    /* renamed from: j */
    private float f2632j;

    /* renamed from: k */
    private float f2633k;

    /* renamed from: l */
    ViewOutlineProvider f2634l;

    /* renamed from: m */
    RectF f2635m;

    /* renamed from: n */
    private float f2636n;

    /* renamed from: o */
    private float f2637o;

    /* renamed from: p */
    private int f2638p;

    /* renamed from: q */
    private int f2639q;

    /* renamed from: r */
    private float f2640r;

    /* renamed from: s */
    private String f2641s;

    /* renamed from: t */
    boolean f2642t;

    /* renamed from: u */
    private Rect f2643u;

    /* renamed from: v */
    private int f2644v;

    /* renamed from: w */
    private int f2645w;

    /* renamed from: x */
    private int f2646x;

    /* renamed from: y */
    private int f2647y;

    /* renamed from: z */
    private String f2648z;

    /* renamed from: androidx.constraintlayout.utils.widget.MotionLabel$a */
    class C0441a extends ViewOutlineProvider {
        C0441a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), (Math.min(r3, r4) * MotionLabel.this.f2632j) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.MotionLabel$b */
    class C0442b extends ViewOutlineProvider {
        C0442b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f2633k);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.f2627c = new TextPaint();
        this.f2628f = new Path();
        this.f2629g = 65535;
        this.f2630h = 65535;
        this.f2631i = false;
        this.f2632j = 0.0f;
        this.f2633k = Float.NaN;
        this.f2636n = 48.0f;
        this.f2637o = Float.NaN;
        this.f2640r = 0.0f;
        this.f2641s = "Hello World";
        this.f2642t = true;
        this.f2643u = new Rect();
        this.f2644v = 1;
        this.f2645w = 1;
        this.f2646x = 1;
        this.f2647y = 1;
        this.f2603B = 8388659;
        this.f2604C = 0;
        this.f2605D = false;
        this.f2614M = Float.NaN;
        this.f2615N = Float.NaN;
        this.f2616O = 0.0f;
        this.f2617P = 0.0f;
        this.f2618Q = new Paint();
        this.f2619R = 0;
        this.f2623V = Float.NaN;
        this.f2624W = Float.NaN;
        this.f2625a0 = Float.NaN;
        this.f2626b0 = Float.NaN;
        m2534g(context, null);
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2627c = new TextPaint();
        this.f2628f = new Path();
        this.f2629g = 65535;
        this.f2630h = 65535;
        this.f2631i = false;
        this.f2632j = 0.0f;
        this.f2633k = Float.NaN;
        this.f2636n = 48.0f;
        this.f2637o = Float.NaN;
        this.f2640r = 0.0f;
        this.f2641s = "Hello World";
        this.f2642t = true;
        this.f2643u = new Rect();
        this.f2644v = 1;
        this.f2645w = 1;
        this.f2646x = 1;
        this.f2647y = 1;
        this.f2603B = 8388659;
        this.f2604C = 0;
        this.f2605D = false;
        this.f2614M = Float.NaN;
        this.f2615N = Float.NaN;
        this.f2616O = 0.0f;
        this.f2617P = 0.0f;
        this.f2618Q = new Paint();
        this.f2619R = 0;
        this.f2623V = Float.NaN;
        this.f2624W = Float.NaN;
        this.f2625a0 = Float.NaN;
        this.f2626b0 = Float.NaN;
        m2534g(context, attributeSet);
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2627c = new TextPaint();
        this.f2628f = new Path();
        this.f2629g = 65535;
        this.f2630h = 65535;
        this.f2631i = false;
        this.f2632j = 0.0f;
        this.f2633k = Float.NaN;
        this.f2636n = 48.0f;
        this.f2637o = Float.NaN;
        this.f2640r = 0.0f;
        this.f2641s = "Hello World";
        this.f2642t = true;
        this.f2643u = new Rect();
        this.f2644v = 1;
        this.f2645w = 1;
        this.f2646x = 1;
        this.f2647y = 1;
        this.f2603B = 8388659;
        this.f2604C = 0;
        this.f2605D = false;
        this.f2614M = Float.NaN;
        this.f2615N = Float.NaN;
        this.f2616O = 0.0f;
        this.f2617P = 0.0f;
        this.f2618Q = new Paint();
        this.f2619R = 0;
        this.f2623V = Float.NaN;
        this.f2624W = Float.NaN;
        this.f2625a0 = Float.NaN;
        this.f2626b0 = Float.NaN;
        m2534g(context, attributeSet);
    }

    /* renamed from: d */
    private void m2533d(float f6, float f7, float f8, float f9) {
        if (this.f2613L == null) {
            return;
        }
        this.f2607F = f8 - f6;
        this.f2608G = f9 - f7;
        m2538l();
    }

    /* renamed from: g */
    private void m2534g(Context context, AttributeSet attributeSet) {
        m2536i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.MotionLabel);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.MotionLabel_android_text) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == C0451e.MotionLabel_android_fontFamily) {
                    this.f2648z = obtainStyledAttributes.getString(index);
                } else if (index == C0451e.MotionLabel_scaleFromTextSize) {
                    this.f2637o = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f2637o);
                } else if (index == C0451e.MotionLabel_android_textSize) {
                    this.f2636n = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f2636n);
                } else if (index == C0451e.MotionLabel_android_textStyle) {
                    this.f2638p = obtainStyledAttributes.getInt(index, this.f2638p);
                } else if (index == C0451e.MotionLabel_android_typeface) {
                    this.f2639q = obtainStyledAttributes.getInt(index, this.f2639q);
                } else if (index == C0451e.MotionLabel_android_textColor) {
                    this.f2629g = obtainStyledAttributes.getColor(index, this.f2629g);
                } else if (index == C0451e.MotionLabel_borderRound) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.f2633k);
                    this.f2633k = dimension;
                    setRound(dimension);
                } else if (index == C0451e.MotionLabel_borderRoundPercent) {
                    float f6 = obtainStyledAttributes.getFloat(index, this.f2632j);
                    this.f2632j = f6;
                    setRoundPercent(f6);
                } else if (index == C0451e.MotionLabel_android_gravity) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == C0451e.MotionLabel_android_autoSizeTextType) {
                    this.f2604C = obtainStyledAttributes.getInt(index, 0);
                } else {
                    if (index == C0451e.MotionLabel_textOutlineColor) {
                        this.f2630h = obtainStyledAttributes.getInt(index, this.f2630h);
                    } else if (index == C0451e.MotionLabel_textOutlineThickness) {
                        this.f2640r = obtainStyledAttributes.getDimension(index, this.f2640r);
                    } else if (index == C0451e.MotionLabel_textBackground) {
                        this.f2609H = obtainStyledAttributes.getDrawable(index);
                    } else if (index == C0451e.MotionLabel_textBackgroundPanX) {
                        this.f2623V = obtainStyledAttributes.getFloat(index, this.f2623V);
                    } else if (index == C0451e.MotionLabel_textBackgroundPanY) {
                        this.f2624W = obtainStyledAttributes.getFloat(index, this.f2624W);
                    } else if (index == C0451e.MotionLabel_textPanX) {
                        this.f2616O = obtainStyledAttributes.getFloat(index, this.f2616O);
                    } else if (index == C0451e.MotionLabel_textPanY) {
                        this.f2617P = obtainStyledAttributes.getFloat(index, this.f2617P);
                    } else if (index == C0451e.MotionLabel_textBackgroundRotate) {
                        this.f2626b0 = obtainStyledAttributes.getFloat(index, this.f2626b0);
                    } else if (index == C0451e.MotionLabel_textBackgroundZoom) {
                        this.f2625a0 = obtainStyledAttributes.getFloat(index, this.f2625a0);
                    } else if (index == C0451e.MotionLabel_textureHeight) {
                        this.f2614M = obtainStyledAttributes.getDimension(index, this.f2614M);
                    } else if (index == C0451e.MotionLabel_textureWidth) {
                        this.f2615N = obtainStyledAttributes.getDimension(index, this.f2615N);
                    } else if (index == C0451e.MotionLabel_textureEffect) {
                        this.f2619R = obtainStyledAttributes.getInt(index, this.f2619R);
                    }
                    this.f2631i = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
        m2537k();
        m2541j();
    }

    private float getHorizontalOffset() {
        float f6 = Float.isNaN(this.f2637o) ? 1.0f : this.f2636n / this.f2637o;
        TextPaint textPaint = this.f2627c;
        String str = this.f2641s;
        return (((((Float.isNaN(this.f2607F) ? getMeasuredWidth() : this.f2607F) - getPaddingLeft()) - getPaddingRight()) - (f6 * textPaint.measureText(str, 0, str.length()))) * (this.f2616O + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f6 = Float.isNaN(this.f2637o) ? 1.0f : this.f2636n / this.f2637o;
        Paint.FontMetrics fontMetrics = this.f2627c.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.f2608G) ? getMeasuredHeight() : this.f2608G) - getPaddingTop()) - getPaddingBottom();
        float f7 = fontMetrics.descent;
        float f8 = fontMetrics.ascent;
        return (((measuredHeight - ((f7 - f8) * f6)) * (1.0f - this.f2617P)) / 2.0f) - (f6 * f8);
    }

    /* renamed from: h */
    private void m2535h(String str, int i6, int i7) {
        Typeface typeface;
        if (str != null) {
            typeface = Typeface.create(str, i7);
            if (typeface != null) {
                setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        if (i6 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i6 == 2) {
            typeface = Typeface.SERIF;
        } else if (i6 == 3) {
            typeface = Typeface.MONOSPACE;
        }
        if (i7 <= 0) {
            this.f2627c.setFakeBoldText(false);
            this.f2627c.setTextSkewX(0.0f);
            setTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i7) : Typeface.create(typeface, i7);
            setTypeface(defaultFromStyle);
            int i8 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i7;
            this.f2627c.setFakeBoldText((i8 & 1) != 0);
            this.f2627c.setTextSkewX((i8 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* renamed from: i */
    private void m2536i(Context context, AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1358a.colorPrimary, typedValue, true);
        TextPaint textPaint = this.f2627c;
        int i6 = typedValue.data;
        this.f2629g = i6;
        textPaint.setColor(i6);
    }

    /* renamed from: k */
    private void m2537k() {
        if (this.f2609H != null) {
            this.f2613L = new Matrix();
            int intrinsicWidth = this.f2609H.getIntrinsicWidth();
            int intrinsicHeight = this.f2609H.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.f2615N) ? 128 : (int) this.f2615N;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.f2614M) ? 128 : (int) this.f2614M;
            }
            if (this.f2619R != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.f2611J = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f2611J);
            this.f2609H.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.f2609H.setFilterBitmap(true);
            this.f2609H.draw(canvas);
            if (this.f2619R != 0) {
                this.f2611J = m2539e(this.f2611J, 4);
            }
            Bitmap bitmap = this.f2611J;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.f2612K = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    /* renamed from: l */
    private void m2538l() {
        float f6 = Float.isNaN(this.f2623V) ? 0.0f : this.f2623V;
        float f7 = Float.isNaN(this.f2624W) ? 0.0f : this.f2624W;
        float f8 = Float.isNaN(this.f2625a0) ? 1.0f : this.f2625a0;
        float f9 = Float.isNaN(this.f2626b0) ? 0.0f : this.f2626b0;
        this.f2613L.reset();
        float width = this.f2611J.getWidth();
        float height = this.f2611J.getHeight();
        float f10 = Float.isNaN(this.f2615N) ? this.f2607F : this.f2615N;
        float f11 = Float.isNaN(this.f2614M) ? this.f2608G : this.f2614M;
        float f12 = f8 * (width * f11 < height * f10 ? f10 / width : f11 / height);
        this.f2613L.postScale(f12, f12);
        float f13 = width * f12;
        float f14 = f10 - f13;
        float f15 = f12 * height;
        float f16 = f11 - f15;
        if (!Float.isNaN(this.f2614M)) {
            f16 = this.f2614M / 2.0f;
        }
        if (!Float.isNaN(this.f2615N)) {
            f14 = this.f2615N / 2.0f;
        }
        this.f2613L.postTranslate((((f6 * f14) + f10) - f13) * 0.5f, (((f7 * f16) + f11) - f15) * 0.5f);
        this.f2613L.postRotate(f9, f10 / 2.0f, f11 / 2.0f);
        this.f2612K.setLocalMatrix(this.f2613L);
    }

    @Override // androidx.constraintlayout.motion.widget.InterfaceC0416c
    /* renamed from: a */
    public void mo2151a(float f6, float f7, float f8, float f9) {
        int i6 = (int) (f6 + 0.5f);
        this.f2606E = f6 - i6;
        int i7 = (int) (f8 + 0.5f);
        int i8 = i7 - i6;
        int i9 = (int) (f9 + 0.5f);
        int i10 = (int) (0.5f + f7);
        int i11 = i9 - i10;
        float f10 = f8 - f6;
        this.f2607F = f10;
        float f11 = f9 - f7;
        this.f2608G = f11;
        m2533d(f6, f7, f8, f9);
        if (getMeasuredHeight() != i11 || getMeasuredWidth() != i8) {
            measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
        }
        super.layout(i6, i10, i7, i9);
        if (this.f2605D) {
            if (this.f2620S == null) {
                this.f2621T = new Paint();
                this.f2620S = new Rect();
                this.f2621T.set(this.f2627c);
                this.f2622U = this.f2621T.getTextSize();
            }
            this.f2607F = f10;
            this.f2608G = f11;
            Paint paint = this.f2621T;
            String str = this.f2641s;
            paint.getTextBounds(str, 0, str.length(), this.f2620S);
            float height = this.f2620S.height() * 1.3f;
            float f12 = (f10 - this.f2645w) - this.f2644v;
            float f13 = (f11 - this.f2647y) - this.f2646x;
            float width = this.f2620S.width();
            if (width * f13 > height * f12) {
                this.f2627c.setTextSize((this.f2622U * f12) / width);
            } else {
                this.f2627c.setTextSize((this.f2622U * f13) / height);
            }
            if (this.f2631i || !Float.isNaN(this.f2637o)) {
                m2540f(Float.isNaN(this.f2637o) ? 1.0f : this.f2636n / this.f2637o);
            }
        }
    }

    /* renamed from: e */
    Bitmap m2539e(Bitmap bitmap, int i6) {
        System.nanoTime();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i7 = 0; i7 < i6 && width >= 32 && height >= 32; i7++) {
            width /= 2;
            height /= 2;
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
        }
        return createScaledBitmap;
    }

    /* renamed from: f */
    void m2540f(float f6) {
        if (this.f2631i || f6 != 1.0f) {
            this.f2628f.reset();
            String str = this.f2641s;
            int length = str.length();
            this.f2627c.getTextBounds(str, 0, length, this.f2643u);
            this.f2627c.getTextPath(str, 0, length, 0.0f, 0.0f, this.f2628f);
            if (f6 != 1.0f) {
                Log.v(f2601c0, C0414a.m2144a() + " scale " + f6);
                Matrix matrix = new Matrix();
                matrix.postScale(f6, f6);
                this.f2628f.transform(matrix);
            }
            Rect rect = this.f2643u;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f2642t = false;
        }
    }

    public float getRound() {
        return this.f2633k;
    }

    public float getRoundPercent() {
        return this.f2632j;
    }

    public float getScaleFromTextSize() {
        return this.f2637o;
    }

    public float getTextBackgroundPanX() {
        return this.f2623V;
    }

    public float getTextBackgroundPanY() {
        return this.f2624W;
    }

    public float getTextBackgroundRotate() {
        return this.f2626b0;
    }

    public float getTextBackgroundZoom() {
        return this.f2625a0;
    }

    public int getTextOutlineColor() {
        return this.f2630h;
    }

    public float getTextPanX() {
        return this.f2616O;
    }

    public float getTextPanY() {
        return this.f2617P;
    }

    public float getTextureHeight() {
        return this.f2614M;
    }

    public float getTextureWidth() {
        return this.f2615N;
    }

    public Typeface getTypeface() {
        return this.f2627c.getTypeface();
    }

    /* renamed from: j */
    void m2541j() {
        this.f2644v = getPaddingLeft();
        this.f2645w = getPaddingRight();
        this.f2646x = getPaddingTop();
        this.f2647y = getPaddingBottom();
        m2535h(this.f2648z, this.f2639q, this.f2638p);
        this.f2627c.setColor(this.f2629g);
        this.f2627c.setStrokeWidth(this.f2640r);
        this.f2627c.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2627c.setFlags(128);
        setTextSize(this.f2636n);
        this.f2627c.setAntiAlias(true);
    }

    @Override // android.view.View
    public void layout(int i6, int i7, int i8, int i9) {
        super.layout(i6, i7, i8, i9);
        boolean isNaN = Float.isNaN(this.f2637o);
        float f6 = isNaN ? 1.0f : this.f2636n / this.f2637o;
        this.f2607F = i8 - i6;
        this.f2608G = i9 - i7;
        if (this.f2605D) {
            if (this.f2620S == null) {
                this.f2621T = new Paint();
                this.f2620S = new Rect();
                this.f2621T.set(this.f2627c);
                this.f2622U = this.f2621T.getTextSize();
            }
            Paint paint = this.f2621T;
            String str = this.f2641s;
            paint.getTextBounds(str, 0, str.length(), this.f2620S);
            int width = this.f2620S.width();
            int height = (int) (this.f2620S.height() * 1.3f);
            float f7 = (this.f2607F - this.f2645w) - this.f2644v;
            float f8 = (this.f2608G - this.f2647y) - this.f2646x;
            if (isNaN) {
                float f9 = width;
                float f10 = height;
                if (f9 * f8 > f10 * f7) {
                    this.f2627c.setTextSize((this.f2622U * f7) / f9);
                } else {
                    this.f2627c.setTextSize((this.f2622U * f8) / f10);
                }
            } else {
                float f11 = width;
                float f12 = height;
                f6 = f11 * f8 > f12 * f7 ? f7 / f11 : f8 / f12;
            }
        }
        if (this.f2631i || !isNaN) {
            m2533d(i6, i7, i8, i9);
            m2540f(f6);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f6 = Float.isNaN(this.f2637o) ? 1.0f : this.f2636n / this.f2637o;
        super.onDraw(canvas);
        if (!this.f2631i && f6 == 1.0f) {
            canvas.drawText(this.f2641s, this.f2606E + this.f2644v + getHorizontalOffset(), this.f2646x + getVerticalOffset(), this.f2627c);
            return;
        }
        if (this.f2642t) {
            m2540f(f6);
        }
        if (this.f2610I == null) {
            this.f2610I = new Matrix();
        }
        if (!this.f2631i) {
            float horizontalOffset = this.f2644v + getHorizontalOffset();
            float verticalOffset = this.f2646x + getVerticalOffset();
            this.f2610I.reset();
            this.f2610I.preTranslate(horizontalOffset, verticalOffset);
            this.f2628f.transform(this.f2610I);
            this.f2627c.setColor(this.f2629g);
            this.f2627c.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f2627c.setStrokeWidth(this.f2640r);
            canvas.drawPath(this.f2628f, this.f2627c);
            this.f2610I.reset();
            this.f2610I.preTranslate(-horizontalOffset, -verticalOffset);
            this.f2628f.transform(this.f2610I);
            return;
        }
        this.f2618Q.set(this.f2627c);
        this.f2610I.reset();
        float horizontalOffset2 = this.f2644v + getHorizontalOffset();
        float verticalOffset2 = this.f2646x + getVerticalOffset();
        this.f2610I.postTranslate(horizontalOffset2, verticalOffset2);
        this.f2610I.preScale(f6, f6);
        this.f2628f.transform(this.f2610I);
        if (this.f2612K != null) {
            this.f2627c.setFilterBitmap(true);
            this.f2627c.setShader(this.f2612K);
        } else {
            this.f2627c.setColor(this.f2629g);
        }
        this.f2627c.setStyle(Paint.Style.FILL);
        this.f2627c.setStrokeWidth(this.f2640r);
        canvas.drawPath(this.f2628f, this.f2627c);
        if (this.f2612K != null) {
            this.f2627c.setShader(null);
        }
        this.f2627c.setColor(this.f2630h);
        this.f2627c.setStyle(Paint.Style.STROKE);
        this.f2627c.setStrokeWidth(this.f2640r);
        canvas.drawPath(this.f2628f, this.f2627c);
        this.f2610I.reset();
        this.f2610I.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f2628f.transform(this.f2610I);
        this.f2627c.set(this.f2618Q);
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        this.f2605D = false;
        this.f2644v = getPaddingLeft();
        this.f2645w = getPaddingRight();
        this.f2646x = getPaddingTop();
        this.f2647y = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f2627c;
            String str = this.f2641s;
            textPaint.getTextBounds(str, 0, str.length(), this.f2643u);
            if (mode != 1073741824) {
                size = (int) (this.f2643u.width() + 0.99999f);
            }
            size += this.f2644v + this.f2645w;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.f2627c.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f2646x + this.f2647y + fontMetricsInt;
            }
        } else if (this.f2604C != 0) {
            this.f2605D = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i6) {
        if ((i6 & 8388615) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            i6 |= 48;
        }
        if (i6 != this.f2603B) {
            invalidate();
        }
        this.f2603B = i6;
        int i7 = i6 & 112;
        if (i7 == 48) {
            this.f2617P = -1.0f;
        } else if (i7 != 80) {
            this.f2617P = 0.0f;
        } else {
            this.f2617P = 1.0f;
        }
        int i8 = i6 & 8388615;
        if (i8 != 3) {
            if (i8 != 5) {
                if (i8 != 8388611) {
                    if (i8 != 8388613) {
                        this.f2616O = 0.0f;
                        return;
                    }
                }
            }
            this.f2616O = 1.0f;
            return;
        }
        this.f2616O = -1.0f;
    }

    public void setRound(float f6) {
        if (Float.isNaN(f6)) {
            this.f2633k = f6;
            float f7 = this.f2632j;
            this.f2632j = -1.0f;
            setRoundPercent(f7);
            return;
        }
        boolean z5 = this.f2633k != f6;
        this.f2633k = f6;
        if (f6 != 0.0f) {
            if (this.f2628f == null) {
                this.f2628f = new Path();
            }
            if (this.f2635m == null) {
                this.f2635m = new RectF();
            }
            if (this.f2634l == null) {
                C0442b c0442b = new C0442b();
                this.f2634l = c0442b;
                setOutlineProvider(c0442b);
            }
            setClipToOutline(true);
            this.f2635m.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2628f.reset();
            Path path = this.f2628f;
            RectF rectF = this.f2635m;
            float f8 = this.f2633k;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5 = this.f2632j != f6;
        this.f2632j = f6;
        if (f6 != 0.0f) {
            if (this.f2628f == null) {
                this.f2628f = new Path();
            }
            if (this.f2635m == null) {
                this.f2635m = new RectF();
            }
            if (this.f2634l == null) {
                C0441a c0441a = new C0441a();
                this.f2634l = c0441a;
                setOutlineProvider(c0441a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2632j) / 2.0f;
            this.f2635m.set(0.0f, 0.0f, width, height);
            this.f2628f.reset();
            this.f2628f.addRoundRect(this.f2635m, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f6) {
        this.f2637o = f6;
    }

    public void setText(CharSequence charSequence) {
        this.f2641s = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f6) {
        this.f2623V = f6;
        m2538l();
        invalidate();
    }

    public void setTextBackgroundPanY(float f6) {
        this.f2624W = f6;
        m2538l();
        invalidate();
    }

    public void setTextBackgroundRotate(float f6) {
        this.f2626b0 = f6;
        m2538l();
        invalidate();
    }

    public void setTextBackgroundZoom(float f6) {
        this.f2625a0 = f6;
        m2538l();
        invalidate();
    }

    public void setTextFillColor(int i6) {
        this.f2629g = i6;
        invalidate();
    }

    public void setTextOutlineColor(int i6) {
        this.f2630h = i6;
        this.f2631i = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f6) {
        this.f2640r = f6;
        this.f2631i = true;
        if (Float.isNaN(f6)) {
            this.f2640r = 1.0f;
            this.f2631i = false;
        }
        invalidate();
    }

    public void setTextPanX(float f6) {
        this.f2616O = f6;
        invalidate();
    }

    public void setTextPanY(float f6) {
        this.f2617P = f6;
        invalidate();
    }

    public void setTextSize(float f6) {
        this.f2636n = f6;
        Log.v(f2601c0, C0414a.m2144a() + "  " + f6 + " / " + this.f2637o);
        TextPaint textPaint = this.f2627c;
        if (!Float.isNaN(this.f2637o)) {
            f6 = this.f2637o;
        }
        textPaint.setTextSize(f6);
        m2540f(Float.isNaN(this.f2637o) ? 1.0f : this.f2636n / this.f2637o);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f6) {
        this.f2614M = f6;
        m2538l();
        invalidate();
    }

    public void setTextureWidth(float f6) {
        this.f2615N = f6;
        m2538l();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.f2627c.getTypeface() != typeface) {
            this.f2627c.setTypeface(typeface);
            if (this.f2602A != null) {
                this.f2602A = null;
                requestLayout();
                invalidate();
            }
        }
    }
}
