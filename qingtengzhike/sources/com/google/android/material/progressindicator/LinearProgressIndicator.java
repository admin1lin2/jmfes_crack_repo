package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.C0664b1;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {

    /* renamed from: t */
    public static final int f8290t = C2978l.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6, f8290t);
        m10011r();
    }

    /* renamed from: r */
    private void m10011r() {
        setIndeterminateDrawable(C1749h.m10085u(getContext(), (LinearProgressIndicatorSpec) this.f8268c));
        setProgressDrawable(C1745d.m10052w(getContext(), (LinearProgressIndicatorSpec) this.f8268c));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f8268c).f8291g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f8268c).f8292h;
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        S s5 = this.f8268c;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s5;
        boolean z6 = true;
        if (((LinearProgressIndicatorSpec) s5).f8292h != 1 && ((C0664b1.m3557E(this) != 1 || ((LinearProgressIndicatorSpec) this.f8268c).f8292h != 2) && (C0664b1.m3557E(this) != 0 || ((LinearProgressIndicatorSpec) this.f8268c).f8292h != 3))) {
            z6 = false;
        }
        linearProgressIndicatorSpec.f8293i = z6;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        int paddingLeft = i6 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i7 - (getPaddingTop() + getPaddingBottom());
        C1749h<LinearProgressIndicatorSpec> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C1745d<LinearProgressIndicatorSpec> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec mo10005i(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i6) {
        C1749h<LinearProgressIndicatorSpec> indeterminateDrawable;
        AbstractC1748g<ObjectAnimator> c1752k;
        if (((LinearProgressIndicatorSpec) this.f8268c).f8291g == i6) {
            return;
        }
        if (m10007p() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s5 = this.f8268c;
        ((LinearProgressIndicatorSpec) s5).f8291g = i6;
        ((LinearProgressIndicatorSpec) s5).mo10010e();
        if (i6 == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            c1752k = new C1751j((LinearProgressIndicatorSpec) this.f8268c);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            c1752k = new C1752k(getContext(), (LinearProgressIndicatorSpec) this.f8268c);
        }
        indeterminateDrawable.m10088x(c1752k);
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f8268c).mo10010e();
    }

    public void setIndicatorDirection(int i6) {
        S s5 = this.f8268c;
        ((LinearProgressIndicatorSpec) s5).f8292h = i6;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s5;
        boolean z5 = true;
        if (i6 != 1 && ((C0664b1.m3557E(this) != 1 || ((LinearProgressIndicatorSpec) this.f8268c).f8292h != 2) && (C0664b1.m3557E(this) != 0 || i6 != 3))) {
            z5 = false;
        }
        linearProgressIndicatorSpec.f8293i = z5;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int i6, boolean z5) {
        S s5 = this.f8268c;
        if (s5 != 0 && ((LinearProgressIndicatorSpec) s5).f8291g == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i6, z5);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i6) {
        super.setTrackCornerRadius(i6);
        ((LinearProgressIndicatorSpec) this.f8268c).mo10010e();
        invalidate();
    }
}
