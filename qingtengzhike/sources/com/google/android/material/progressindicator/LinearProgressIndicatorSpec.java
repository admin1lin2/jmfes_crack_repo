package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C1690a0;
import p088m2.C2969c;
import p088m2.C2979m;

/* loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends AbstractC1742a {

    /* renamed from: g */
    public int f8291g;

    /* renamed from: h */
    public int f8292h;

    /* renamed from: i */
    boolean f8293i;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, LinearProgressIndicator.f8290t);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.LinearProgressIndicator, C2969c.linearProgressIndicatorStyle, LinearProgressIndicator.f8290t, new int[0]);
        this.f8291g = m9678i.getInt(C2979m.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.f8292h = m9678i.getInt(C2979m.LinearProgressIndicator_indicatorDirectionLinear, 0);
        m9678i.recycle();
        mo10010e();
        this.f8293i = this.f8292h == 1;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1742a
    /* renamed from: e */
    void mo10010e() {
        if (this.f8291g == 0) {
            if (this.f8295b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f8296c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
