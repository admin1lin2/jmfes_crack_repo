package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C1690a0;
import p004a3.C0014d;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2979m;

/* loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends AbstractC1742a {

    /* renamed from: g */
    public int f8287g;

    /* renamed from: h */
    public int f8288h;

    /* renamed from: i */
    public int f8289i;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, CircularProgressIndicator.f8286t);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2971e.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C2971e.mtrl_progress_circular_inset_medium);
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.CircularProgressIndicator, i6, i7, new int[0]);
        this.f8287g = Math.max(C0014d.m105d(context, m9678i, C2979m.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.f8294a * 2);
        this.f8288h = C0014d.m105d(context, m9678i, C2979m.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.f8289i = m9678i.getInt(C2979m.CircularProgressIndicator_indicatorDirectionCircular, 0);
        m9678i.recycle();
        mo10010e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1742a
    /* renamed from: e */
    void mo10010e() {
    }
}
