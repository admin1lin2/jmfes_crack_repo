package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.C0451e;

/* loaded from: classes.dex */
public class MotionButton extends AppCompatButton {

    /* renamed from: h */
    private float f2594h;

    /* renamed from: i */
    private float f2595i;

    /* renamed from: j */
    private Path f2596j;

    /* renamed from: k */
    ViewOutlineProvider f2597k;

    /* renamed from: l */
    RectF f2598l;

    /* renamed from: androidx.constraintlayout.utils.widget.MotionButton$a */
    class C0439a extends ViewOutlineProvider {
        C0439a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), (Math.min(r3, r4) * MotionButton.this.f2594h) / 2.0f);
        }
    }

    /* renamed from: androidx.constraintlayout.utils.widget.MotionButton$b */
    class C0440b extends ViewOutlineProvider {
        C0440b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f2595i);
        }
    }

    public MotionButton(Context context) {
        super(context);
        this.f2594h = 0.0f;
        this.f2595i = Float.NaN;
        m2530c(context, null);
    }

    public MotionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2594h = 0.0f;
        this.f2595i = Float.NaN;
        m2530c(context, attributeSet);
    }

    public MotionButton(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2594h = 0.0f;
        this.f2595i = Float.NaN;
        m2530c(context, attributeSet);
    }

    /* renamed from: c */
    private void m2530c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ImageFilterView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ImageFilterView_round) {
                    setRound(obtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C0451e.ImageFilterView_roundPercent) {
                    setRoundPercent(obtainStyledAttributes.getFloat(index, 0.0f));
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f2595i;
    }

    public float getRoundPercent() {
        return this.f2594h;
    }

    public void setRound(float f6) {
        if (Float.isNaN(f6)) {
            this.f2595i = f6;
            float f7 = this.f2594h;
            this.f2594h = -1.0f;
            setRoundPercent(f7);
            return;
        }
        boolean z5 = this.f2595i != f6;
        this.f2595i = f6;
        if (f6 != 0.0f) {
            if (this.f2596j == null) {
                this.f2596j = new Path();
            }
            if (this.f2598l == null) {
                this.f2598l = new RectF();
            }
            if (this.f2597k == null) {
                C0440b c0440b = new C0440b();
                this.f2597k = c0440b;
                setOutlineProvider(c0440b);
            }
            setClipToOutline(true);
            this.f2598l.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f2596j.reset();
            Path path = this.f2596j;
            RectF rectF = this.f2598l;
            float f8 = this.f2595i;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5 = this.f2594h != f6;
        this.f2594h = f6;
        if (f6 != 0.0f) {
            if (this.f2596j == null) {
                this.f2596j = new Path();
            }
            if (this.f2598l == null) {
                this.f2598l = new RectF();
            }
            if (this.f2597k == null) {
                C0439a c0439a = new C0439a();
                this.f2597k = c0439a;
                setOutlineProvider(c0439a);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.f2594h) / 2.0f;
            this.f2598l.set(0.0f, 0.0f, width, height);
            this.f2596j.reset();
            this.f2596j.addRoundRect(this.f2598l, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }
}
