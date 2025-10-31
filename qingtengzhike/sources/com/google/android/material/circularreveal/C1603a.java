package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import com.google.android.material.circularreveal.InterfaceC1605c;

/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes.dex */
public final class C1603a {

    /* renamed from: com.google.android.material.circularreveal.a$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ InterfaceC1605c f7525a;

        a(InterfaceC1605c interfaceC1605c) {
            this.f7525a = interfaceC1605c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7525a.mo9182a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f7525a.mo9184c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static Animator m9186a(InterfaceC1605c interfaceC1605c, float f6, float f7, float f8) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(interfaceC1605c, (Property<InterfaceC1605c, V>) InterfaceC1605c.c.f7538a, (TypeEvaluator) InterfaceC1605c.b.f7536b, (Object[]) new InterfaceC1605c.e[]{new InterfaceC1605c.e(f6, f7, f8)});
        InterfaceC1605c.e revealInfo = interfaceC1605c.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC1605c, (int) f6, (int) f7, revealInfo.f7542c, f8);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofObject, createCircularReveal);
        return animatorSet;
    }

    /* renamed from: b */
    public static Animator.AnimatorListener m9187b(InterfaceC1605c interfaceC1605c) {
        return new a(interfaceC1605c);
    }
}
