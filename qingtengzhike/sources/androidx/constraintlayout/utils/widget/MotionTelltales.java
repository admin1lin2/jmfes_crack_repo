package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0451e;

/* loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* renamed from: p */
    private Paint f2651p;

    /* renamed from: q */
    MotionLayout f2652q;

    /* renamed from: r */
    float[] f2653r;

    /* renamed from: s */
    Matrix f2654s;

    /* renamed from: t */
    int f2655t;

    /* renamed from: u */
    int f2656u;

    /* renamed from: v */
    float f2657v;

    public MotionTelltales(Context context) {
        super(context);
        this.f2651p = new Paint();
        this.f2653r = new float[2];
        this.f2654s = new Matrix();
        this.f2655t = 0;
        this.f2656u = -65281;
        this.f2657v = 0.25f;
        m2542a(context, null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2651p = new Paint();
        this.f2653r = new float[2];
        this.f2654s = new Matrix();
        this.f2655t = 0;
        this.f2656u = -65281;
        this.f2657v = 0.25f;
        m2542a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2651p = new Paint();
        this.f2653r = new float[2];
        this.f2654s = new Matrix();
        this.f2655t = 0;
        this.f2656u = -65281;
        this.f2657v = 0.25f;
        m2542a(context, attributeSet);
    }

    /* renamed from: a */
    private void m2542a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.MotionTelltales);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.MotionTelltales_telltales_tailColor) {
                    this.f2656u = obtainStyledAttributes.getColor(index, this.f2656u);
                } else if (index == C0451e.MotionTelltales_telltales_velocityMode) {
                    this.f2655t = obtainStyledAttributes.getInt(index, this.f2655t);
                } else if (index == C0451e.MotionTelltales_telltales_tailScale) {
                    this.f2657v = obtainStyledAttributes.getFloat(index, this.f2657v);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2651p.setColor(this.f2656u);
        this.f2651p.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f2654s);
        if (this.f2652q == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f2652q = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i6 = 0; i6 < 5; i6++) {
            float f6 = fArr[i6];
            for (int i7 = 0; i7 < 5; i7++) {
                float f7 = fArr[i7];
                this.f2652q.m2097o0(this, f7, f6, this.f2653r, this.f2655t);
                this.f2654s.mapVectors(this.f2653r);
                float f8 = width * f7;
                float f9 = height * f6;
                float[] fArr2 = this.f2653r;
                float f10 = fArr2[0];
                float f11 = this.f2657v;
                float f12 = f9 - (fArr2[1] * f11);
                this.f2654s.mapVectors(fArr2);
                canvas.drawLine(f8, f9, f8 - (f10 * f11), f12, this.f2651p);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f2588j = charSequence.toString();
        requestLayout();
    }
}
