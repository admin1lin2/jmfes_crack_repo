package com.google.android.material.appbar;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.internal.C1690a0;
import p088m2.C2969c;
import p088m2.C2974h;

/* renamed from: com.google.android.material.appbar.j */
/* loaded from: classes.dex */
class C1539j {

    /* renamed from: a */
    private static final int[] f7064a = {R.attr.stateListAnimator};

    /* renamed from: a */
    static void m8515a(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    /* renamed from: b */
    static void m8516b(View view, float f6) {
        int integer = view.getResources().getInteger(C2974h.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j6 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, C2969c.state_liftable, -C2969c.state_lifted}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j6));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f6).setDuration(j6));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    /* renamed from: c */
    static void m8517c(View view, AttributeSet attributeSet, int i6, int i7) {
        Context context = view.getContext();
        TypedArray m9678i = C1690a0.m9678i(context, attributeSet, f7064a, i6, i7, new int[0]);
        try {
            if (m9678i.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, m9678i.getResourceId(0, 0)));
            }
        } finally {
            m9678i.recycle();
        }
    }
}
