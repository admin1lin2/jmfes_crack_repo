package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* renamed from: com.google.android.material.internal.u */
/* loaded from: classes.dex */
public final class C1714u {

    /* renamed from: a */
    private final ArrayList<b> f8127a = new ArrayList<>();

    /* renamed from: b */
    private b f8128b = null;

    /* renamed from: c */
    ValueAnimator f8129c = null;

    /* renamed from: d */
    private final Animator.AnimatorListener f8130d = new a();

    /* renamed from: com.google.android.material.internal.u$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1714u c1714u = C1714u.this;
            if (c1714u.f8129c == animator) {
                c1714u.f8129c = null;
            }
        }
    }

    /* renamed from: com.google.android.material.internal.u$b */
    static class b {

        /* renamed from: a */
        final int[] f8132a;

        /* renamed from: b */
        final ValueAnimator f8133b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f8132a = iArr;
            this.f8133b = valueAnimator;
        }
    }

    /* renamed from: a */
    public void m9891a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f8130d);
        this.f8127a.add(bVar);
    }
}
