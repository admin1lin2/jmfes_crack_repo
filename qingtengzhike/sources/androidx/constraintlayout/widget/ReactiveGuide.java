package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0452f;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class ReactiveGuide extends View implements C0452f.a {

    /* renamed from: c */
    private int f2807c;

    /* renamed from: f */
    private boolean f2808f;

    /* renamed from: g */
    private int f2809g;

    /* renamed from: h */
    private boolean f2810h;

    public ReactiveGuide(Context context) {
        super(context);
        this.f2807c = -1;
        this.f2808f = false;
        this.f2809g = 0;
        this.f2810h = true;
        super.setVisibility(8);
        m2597a(null);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2807c = -1;
        this.f2808f = false;
        this.f2809g = 0;
        this.f2810h = true;
        super.setVisibility(8);
        m2597a(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2807c = -1;
        this.f2808f = false;
        this.f2809g = 0;
        this.f2810h = true;
        super.setVisibility(8);
        m2597a(attributeSet);
    }

    /* renamed from: a */
    private void m2597a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.ConstraintLayout_ReactiveGuide);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
                    this.f2807c = obtainStyledAttributes.getResourceId(index, this.f2807c);
                } else if (index == C0451e.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
                    this.f2808f = obtainStyledAttributes.getBoolean(index, this.f2808f);
                } else if (index == C0451e.f2967x2694048c) {
                    this.f2809g = obtainStyledAttributes.getResourceId(index, this.f2809g);
                } else if (index == C0451e.f2966xfdeff96) {
                    this.f2810h = obtainStyledAttributes.getBoolean(index, this.f2810h);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f2807c != -1) {
            ConstraintLayout.getSharedValues().m2671a(this.f2807c, this);
        }
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f2809g;
    }

    public int getAttributeId() {
        return this.f2807c;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z5) {
        this.f2808f = z5;
    }

    public void setApplyToConstraintSetId(int i6) {
        this.f2809g = i6;
    }

    public void setAttributeId(int i6) {
        C0452f sharedValues = ConstraintLayout.getSharedValues();
        int i7 = this.f2807c;
        if (i7 != -1) {
            sharedValues.m2672b(i7, this);
        }
        this.f2807c = i6;
        if (i6 != -1) {
            sharedValues.m2671a(i6, this);
        }
    }

    public void setGuidelineBegin(int i6) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f2730a = i6;
        setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int i6) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f2732b = i6;
        setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float f6) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f2734c = f6;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
    }
}
