package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0664b1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p026d3.C2365h;
import p026d3.C2368k;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2979m;

/* loaded from: classes.dex */
class RadialViewGroup extends ConstraintLayout {

    /* renamed from: C */
    private final Runnable f9010C;

    /* renamed from: D */
    private int f9011D;

    /* renamed from: E */
    private C2365h f9012E;

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater.from(context).inflate(C2975i.material_radial_view_group, this);
        C0664b1.m3646y0(this, m10955B());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.RadialViewGroup, i6, 0);
        this.f9011D = obtainStyledAttributes.getDimensionPixelSize(C2979m.RadialViewGroup_materialCircleRadius, 0);
        this.f9010C = new Runnable() { // from class: com.google.android.material.timepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                RadialViewGroup.this.mo10934G();
            }
        };
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    private void m10954A(List<View> list, C0448b c0448b, int i6) {
        Iterator<View> it = list.iterator();
        float f6 = 0.0f;
        while (it.hasNext()) {
            c0448b.m2643r(it.next().getId(), C2973g.circle_center, i6, f6);
            f6 += 360.0f / list.size();
        }
    }

    /* renamed from: B */
    private Drawable m10955B() {
        C2365h c2365h = new C2365h();
        this.f9012E = c2365h;
        c2365h.m12781Z(new C2368k(0.5f));
        this.f9012E.m12783b0(ColorStateList.valueOf(-1));
        return this.f9012E;
    }

    /* renamed from: F */
    private static boolean m10956F(View view) {
        return "skip".equals(view.getTag());
    }

    /* renamed from: H */
    private void m10957H() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f9010C);
            handler.post(this.f9010C);
        }
    }

    /* renamed from: C */
    int m10958C(int i6) {
        return i6 == 2 ? Math.round(this.f9011D * 0.66f) : this.f9011D;
    }

    /* renamed from: D */
    public int m10959D() {
        return this.f9011D;
    }

    /* renamed from: E */
    public void mo10933E(int i6) {
        this.f9011D = i6;
        mo10934G();
    }

    /* renamed from: G */
    protected void mo10934G() {
        C0448b c0448b = new C0448b();
        c0448b.m2640o(this);
        HashMap hashMap = new HashMap();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getId() != C2973g.circle_center && !m10956F(childAt)) {
                int i7 = (Integer) childAt.getTag(C2973g.material_clock_level);
                if (i7 == null) {
                    i7 = 1;
                }
                if (!hashMap.containsKey(i7)) {
                    hashMap.put(i7, new ArrayList());
                }
                ((List) hashMap.get(i7)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            m10954A((List) entry.getValue(), c0448b, m10958C(((Integer) entry.getKey()).intValue()));
        }
        c0448b.m2635i(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (view.getId() == -1) {
            view.setId(C0664b1.m3621m());
        }
        m10957H();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        mo10934G();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m10957H();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        this.f9012E.m12783b0(ColorStateList.valueOf(i6));
    }
}
