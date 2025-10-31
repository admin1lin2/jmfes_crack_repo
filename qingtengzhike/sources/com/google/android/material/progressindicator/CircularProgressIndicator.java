package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {

    /* renamed from: t */
    public static final int f8286t = C2978l.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6, f8286t);
        m10008r();
    }

    /* renamed from: r */
    private void m10008r() {
        setIndeterminateDrawable(C1749h.m10084t(getContext(), (CircularProgressIndicatorSpec) this.f8268c));
        setProgressDrawable(C1745d.m10051v(getContext(), (CircularProgressIndicatorSpec) this.f8268c));
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f8268c).f8289i;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f8268c).f8288h;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f8268c).f8287g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec mo10005i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndicatorDirection(int i6) {
        ((CircularProgressIndicatorSpec) this.f8268c).f8289i = i6;
        invalidate();
    }

    public void setIndicatorInset(int i6) {
        S s5 = this.f8268c;
        if (((CircularProgressIndicatorSpec) s5).f8288h != i6) {
            ((CircularProgressIndicatorSpec) s5).f8288h = i6;
            invalidate();
        }
    }

    public void setIndicatorSize(int i6) {
        int max = Math.max(i6, getTrackThickness() * 2);
        S s5 = this.f8268c;
        if (((CircularProgressIndicatorSpec) s5).f8287g != max) {
            ((CircularProgressIndicatorSpec) s5).f8287g = max;
            ((CircularProgressIndicatorSpec) s5).mo10010e();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i6) {
        super.setTrackThickness(i6);
        ((CircularProgressIndicatorSpec) this.f8268c).mo10010e();
    }
}
