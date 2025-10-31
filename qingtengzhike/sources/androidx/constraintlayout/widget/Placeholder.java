package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: c */
    private int f2804c;

    /* renamed from: f */
    private View f2805f;

    /* renamed from: g */
    private int f2806g;

    public Placeholder(Context context) {
        super(context);
        this.f2804c = -1;
        this.f2805f = null;
        this.f2806g = 4;
        m2594a(null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2804c = -1;
        this.f2805f = null;
        this.f2806g = 4;
        m2594a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2804c = -1;
        this.f2805f = null;
        this.f2806g = 4;
        m2594a(attributeSet);
    }

    /* renamed from: a */
    private void m2594a(AttributeSet attributeSet) {
        super.setVisibility(this.f2806g);
        this.f2804c = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_placeholder_content) {
                    this.f2804c = obtainStyledAttributes.getResourceId(index, this.f2804c);
                } else if (index == C0451e.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f2806g = obtainStyledAttributes.getInt(index, this.f2806g);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public void m2595b(ConstraintLayout constraintLayout) {
        if (this.f2805f == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f2805f.getLayoutParams();
        layoutParams2.f2773v0.m1766n1(0);
        ConstraintWidget.DimensionBehaviour m1686C = layoutParams.f2773v0.m1686C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (m1686C != dimensionBehaviour) {
            layoutParams.f2773v0.m1769o1(layoutParams2.f2773v0.m1727Y());
        }
        if (layoutParams.f2773v0.m1721V() != dimensionBehaviour) {
            layoutParams.f2773v0.m1712P0(layoutParams2.f2773v0.m1796z());
        }
        layoutParams2.f2773v0.m1766n1(8);
    }

    /* renamed from: c */
    public void m2596c(ConstraintLayout constraintLayout) {
        if (this.f2804c == -1 && !isInEditMode()) {
            setVisibility(this.f2806g);
        }
        View findViewById = constraintLayout.findViewById(this.f2804c);
        this.f2805f = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.LayoutParams) findViewById.getLayoutParams()).f2749j0 = true;
            this.f2805f.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f2805f;
    }

    public int getEmptyVisibility() {
        return this.f2806g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i6) {
        View findViewById;
        if (this.f2804c == i6) {
            return;
        }
        View view = this.f2805f;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f2805f.getLayoutParams()).f2749j0 = false;
            this.f2805f = null;
        }
        this.f2804c = i6;
        if (i6 == -1 || (findViewById = ((View) getParent()).findViewById(i6)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i6) {
        this.f2806g = i6;
    }
}
