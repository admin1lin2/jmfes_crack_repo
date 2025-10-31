package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: c */
    C0448b f2789c;

    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* renamed from: A0 */
        public float f2790A0;

        /* renamed from: B0 */
        public float f2791B0;

        /* renamed from: C0 */
        public float f2792C0;

        /* renamed from: D0 */
        public float f2793D0;

        /* renamed from: E0 */
        public float f2794E0;

        /* renamed from: F0 */
        public float f2795F0;

        /* renamed from: G0 */
        public float f2796G0;

        /* renamed from: H0 */
        public float f2797H0;

        /* renamed from: I0 */
        public float f2798I0;

        /* renamed from: J0 */
        public float f2799J0;

        /* renamed from: x0 */
        public float f2800x0;

        /* renamed from: y0 */
        public boolean f2801y0;

        /* renamed from: z0 */
        public float f2802z0;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f2800x0 = 1.0f;
            this.f2801y0 = false;
            this.f2802z0 = 0.0f;
            this.f2790A0 = 0.0f;
            this.f2791B0 = 0.0f;
            this.f2792C0 = 0.0f;
            this.f2793D0 = 1.0f;
            this.f2794E0 = 1.0f;
            this.f2795F0 = 0.0f;
            this.f2796G0 = 0.0f;
            this.f2797H0 = 0.0f;
            this.f2798I0 = 0.0f;
            this.f2799J0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2800x0 = 1.0f;
            this.f2801y0 = false;
            this.f2802z0 = 0.0f;
            this.f2790A0 = 0.0f;
            this.f2791B0 = 0.0f;
            this.f2792C0 = 0.0f;
            this.f2793D0 = 1.0f;
            this.f2794E0 = 1.0f;
            this.f2795F0 = 0.0f;
            this.f2796G0 = 0.0f;
            this.f2797H0 = 0.0f;
            this.f2798I0 = 0.0f;
            this.f2799J0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.ConstraintSet);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.ConstraintSet_android_alpha) {
                    this.f2800x0 = obtainStyledAttributes.getFloat(index, this.f2800x0);
                } else if (index == C0451e.ConstraintSet_android_elevation) {
                    this.f2802z0 = obtainStyledAttributes.getFloat(index, this.f2802z0);
                    this.f2801y0 = true;
                } else if (index == C0451e.ConstraintSet_android_rotationX) {
                    this.f2791B0 = obtainStyledAttributes.getFloat(index, this.f2791B0);
                } else if (index == C0451e.ConstraintSet_android_rotationY) {
                    this.f2792C0 = obtainStyledAttributes.getFloat(index, this.f2792C0);
                } else if (index == C0451e.ConstraintSet_android_rotation) {
                    this.f2790A0 = obtainStyledAttributes.getFloat(index, this.f2790A0);
                } else if (index == C0451e.ConstraintSet_android_scaleX) {
                    this.f2793D0 = obtainStyledAttributes.getFloat(index, this.f2793D0);
                } else if (index == C0451e.ConstraintSet_android_scaleY) {
                    this.f2794E0 = obtainStyledAttributes.getFloat(index, this.f2794E0);
                } else if (index == C0451e.ConstraintSet_android_transformPivotX) {
                    this.f2795F0 = obtainStyledAttributes.getFloat(index, this.f2795F0);
                } else if (index == C0451e.ConstraintSet_android_transformPivotY) {
                    this.f2796G0 = obtainStyledAttributes.getFloat(index, this.f2796G0);
                } else if (index == C0451e.ConstraintSet_android_translationX) {
                    this.f2797H0 = obtainStyledAttributes.getFloat(index, this.f2797H0);
                } else if (index == C0451e.ConstraintSet_android_translationY) {
                    this.f2798I0 = obtainStyledAttributes.getFloat(index, this.f2798I0);
                } else if (index == C0451e.ConstraintSet_android_translationZ) {
                    this.f2799J0 = obtainStyledAttributes.getFloat(index, this.f2799J0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m2591c(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        m2591c(attributeSet);
        super.setVisibility(8);
    }

    /* renamed from: c */
    private void m2591c(AttributeSet attributeSet) {
        Log.v("Constraints", " ################# init");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public C0448b getConstraintSet() {
        if (this.f2789c == null) {
            this.f2789c = new C0448b();
        }
        this.f2789c.m2642q(this);
        return this.f2789c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
    }
}
