package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: com.google.android.material.internal.o */
/* loaded from: classes.dex */
public class C1708o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private final a f8081a;

    /* renamed from: b */
    private final View[] f8082b;

    /* renamed from: com.google.android.material.internal.o$a */
    interface a {
        /* renamed from: a */
        void mo9818a(ValueAnimator valueAnimator, View view);
    }

    @SuppressLint({"LambdaLast"})
    public C1708o(a aVar, View... viewArr) {
        this.f8081a = aVar;
        this.f8082b = viewArr;
    }

    /* renamed from: e */
    public static C1708o m9823e(View... viewArr) {
        return new C1708o(new a() { // from class: com.google.android.material.internal.n
            @Override // com.google.android.material.internal.C1708o.a
            /* renamed from: a */
            public final void mo9818a(ValueAnimator valueAnimator, View view) {
                C1708o.m9825g(valueAnimator, view);
            }
        }, viewArr);
    }

    /* renamed from: f */
    public static C1708o m9824f(View... viewArr) {
        return new C1708o(new a() { // from class: com.google.android.material.internal.k
            @Override // com.google.android.material.internal.C1708o.a
            /* renamed from: a */
            public final void mo9818a(ValueAnimator valueAnimator, View view) {
                C1708o.m9826h(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m9825g(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static void m9826h(ValueAnimator valueAnimator, View view) {
        Float f6 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f6.floatValue());
        view.setScaleY(f6.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m9827i(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static void m9828j(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: k */
    public static C1708o m9829k(View... viewArr) {
        return new C1708o(new a() { // from class: com.google.android.material.internal.l
            @Override // com.google.android.material.internal.C1708o.a
            /* renamed from: a */
            public final void mo9818a(ValueAnimator valueAnimator, View view) {
                C1708o.m9827i(valueAnimator, view);
            }
        }, viewArr);
    }

    /* renamed from: l */
    public static C1708o m9830l(View... viewArr) {
        return new C1708o(new a() { // from class: com.google.android.material.internal.m
            @Override // com.google.android.material.internal.C1708o.a
            /* renamed from: a */
            public final void mo9818a(ValueAnimator valueAnimator, View view) {
                C1708o.m9828j(valueAnimator, view);
            }
        }, viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f8082b) {
            this.f8081a.mo9818a(valueAnimator, view);
        }
    }
}
