package com.google.android.material.progressindicator;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.C1690a0;
import p004a3.C0014d;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2979m;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.a */
/* loaded from: classes.dex */
public abstract class AbstractC1742a {

    /* renamed from: a */
    public int f8294a;

    /* renamed from: b */
    public int f8295b;

    /* renamed from: c */
    public int[] f8296c = new int[0];

    /* renamed from: d */
    public int f8297d;

    /* renamed from: e */
    public int f8298e;

    /* renamed from: f */
    public int f8299f;

    protected AbstractC1742a(Context context, AttributeSet attributeSet, int i6, int i7) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C2971e.mtrl_progress_track_thickness);
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, C2979m.BaseProgressIndicator, i6, i7, new int[0]);
        this.f8294a = C0014d.m105d(context, m9678i, C2979m.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.f8295b = Math.min(C0014d.m105d(context, m9678i, C2979m.BaseProgressIndicator_trackCornerRadius, 0), this.f8294a / 2);
        this.f8298e = m9678i.getInt(C2979m.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f8299f = m9678i.getInt(C2979m.BaseProgressIndicator_hideAnimationBehavior, 0);
        m10013c(context, m9678i);
        m10014d(context, m9678i);
        m9678i.recycle();
    }

    /* renamed from: c */
    private void m10013c(Context context, TypedArray typedArray) {
        int i6 = C2979m.BaseProgressIndicator_indicatorColor;
        if (!typedArray.hasValue(i6)) {
            this.f8296c = new int[]{C3322a.m16667b(context, C2969c.colorPrimary, -1)};
            return;
        }
        if (typedArray.peekValue(i6).type != 1) {
            this.f8296c = new int[]{typedArray.getColor(i6, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(i6, -1));
        this.f8296c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    /* renamed from: d */
    private void m10014d(Context context, TypedArray typedArray) {
        int m16666a;
        int i6 = C2979m.BaseProgressIndicator_trackColor;
        if (typedArray.hasValue(i6)) {
            m16666a = typedArray.getColor(i6, -1);
        } else {
            this.f8297d = this.f8296c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
            float f6 = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            m16666a = C3322a.m16666a(this.f8297d, (int) (f6 * 255.0f));
        }
        this.f8297d = m16666a;
    }

    /* renamed from: a */
    public boolean m10015a() {
        return this.f8299f != 0;
    }

    /* renamed from: b */
    public boolean m10016b() {
        return this.f8298e != 0;
    }

    /* renamed from: e */
    abstract void mo10010e();
}
