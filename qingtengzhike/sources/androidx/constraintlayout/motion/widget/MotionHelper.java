package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.InterfaceC0413j {

    /* renamed from: n */
    private boolean f2082n;

    /* renamed from: o */
    private boolean f2083o;

    /* renamed from: p */
    private float f2084p;

    /* renamed from: q */
    protected View[] f2085q;

    public MotionHelper(Context context) {
        super(context);
        this.f2082n = false;
        this.f2083o = false;
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2082n = false;
        this.f2083o = false;
        mo2022o(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2082n = false;
        this.f2083o = false;
        mo2022o(attributeSet);
    }

    /* renamed from: A */
    public void m2036A(MotionLayout motionLayout) {
    }

    /* renamed from: B */
    public void m2037B(Canvas canvas) {
    }

    /* renamed from: C */
    public void m2038C(Canvas canvas) {
    }

    /* renamed from: D */
    public void mo2033D(MotionLayout motionLayout, HashMap<View, C0426m> hashMap) {
    }

    /* renamed from: a */
    public void mo2017a(MotionLayout motionLayout, int i6, int i7, float f6) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0413j
    /* renamed from: b */
    public void mo2039b(MotionLayout motionLayout, int i6, int i7) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0413j
    /* renamed from: c */
    public void mo2040c(MotionLayout motionLayout, int i6, boolean z5, float f6) {
    }

    /* renamed from: d */
    public void mo2018d(MotionLayout motionLayout, int i6) {
    }

    public float getProgress() {
        return this.f2084p;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    protected void mo2022o(AttributeSet attributeSet) {
        super.mo2022o(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.MotionHelper);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.MotionHelper_onShow) {
                    this.f2082n = obtainStyledAttributes.getBoolean(index, this.f2082n);
                } else if (index == C0451e.MotionHelper_onHide) {
                    this.f2083o = obtainStyledAttributes.getBoolean(index, this.f2083o);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f6) {
        this.f2084p = f6;
        int i6 = 0;
        if (this.f2672f > 0) {
            this.f2085q = m2564n((ConstraintLayout) getParent());
            while (i6 < this.f2672f) {
                setProgress(this.f2085q[i6], f6);
                i6++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i6 < childCount) {
            View childAt = viewGroup.getChildAt(i6);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f6);
            }
            i6++;
        }
    }

    public void setProgress(View view, float f6) {
    }

    /* renamed from: x */
    public boolean mo2034x() {
        return false;
    }

    /* renamed from: y */
    public boolean m2041y() {
        return this.f2083o;
    }

    /* renamed from: z */
    public boolean m2042z() {
        return this.f2082n;
    }
}
