package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.widget.C0451e;

/* loaded from: classes.dex */
public class MotionEffect extends MotionHelper {

    /* renamed from: r */
    private float f2073r;

    /* renamed from: s */
    private int f2074s;

    /* renamed from: t */
    private int f2075t;

    /* renamed from: u */
    private int f2076u;

    /* renamed from: v */
    private int f2077v;

    /* renamed from: w */
    private boolean f2078w;

    /* renamed from: x */
    private int f2079x;

    /* renamed from: y */
    private int f2080y;

    public MotionEffect(Context context) {
        super(context);
        this.f2073r = 0.1f;
        this.f2074s = 49;
        this.f2075t = 50;
        this.f2076u = 0;
        this.f2077v = 0;
        this.f2078w = true;
        this.f2079x = -1;
        this.f2080y = -1;
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2073r = 0.1f;
        this.f2074s = 49;
        this.f2075t = 50;
        this.f2076u = 0;
        this.f2077v = 0;
        this.f2078w = true;
        this.f2079x = -1;
        this.f2080y = -1;
        m2032E(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2073r = 0.1f;
        this.f2074s = 49;
        this.f2075t = 50;
        this.f2076u = 0;
        this.f2077v = 0;
        this.f2078w = true;
        this.f2079x = -1;
        this.f2080y = -1;
        m2032E(context, attributeSet);
    }

    /* renamed from: E */
    private void m2032E(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.MotionEffect);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                if (index == C0451e.MotionEffect_motionEffect_start) {
                    int i7 = obtainStyledAttributes.getInt(index, this.f2074s);
                    this.f2074s = i7;
                    this.f2074s = Math.max(Math.min(i7, 99), 0);
                } else if (index == C0451e.MotionEffect_motionEffect_end) {
                    int i8 = obtainStyledAttributes.getInt(index, this.f2075t);
                    this.f2075t = i8;
                    this.f2075t = Math.max(Math.min(i8, 99), 0);
                } else if (index == C0451e.MotionEffect_motionEffect_translationX) {
                    this.f2076u = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2076u);
                } else if (index == C0451e.MotionEffect_motionEffect_translationY) {
                    this.f2077v = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2077v);
                } else if (index == C0451e.MotionEffect_motionEffect_alpha) {
                    this.f2073r = obtainStyledAttributes.getFloat(index, this.f2073r);
                } else if (index == C0451e.MotionEffect_motionEffect_move) {
                    this.f2080y = obtainStyledAttributes.getInt(index, this.f2080y);
                } else if (index == C0451e.MotionEffect_motionEffect_strict) {
                    this.f2078w = obtainStyledAttributes.getBoolean(index, this.f2078w);
                } else if (index == C0451e.MotionEffect_motionEffect_viewTransition) {
                    this.f2079x = obtainStyledAttributes.getResourceId(index, this.f2079x);
                }
            }
            int i9 = this.f2074s;
            int i10 = this.f2075t;
            if (i9 == i10) {
                if (i9 > 0) {
                    this.f2074s = i9 - 1;
                } else {
                    this.f2075t = i10 + 1;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bb, code lost:
    
        if (r15 == 0.0f) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0187, code lost:
    
        if (r14 == 0.0f) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019b, code lost:
    
        if (r14 == 0.0f) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ab, code lost:
    
        if (r15 == 0.0f) goto L55;
     */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo2033D(androidx.constraintlayout.motion.widget.MotionLayout r22, java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.C0426m> r23) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.mo2033D(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    /* renamed from: x */
    public boolean mo2034x() {
        return true;
    }
}
