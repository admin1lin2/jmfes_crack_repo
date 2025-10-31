package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: androidx.transition.a */
/* loaded from: classes.dex */
class C1200a {
    /* renamed from: a */
    static void m6947a(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    /* renamed from: b */
    static void m6948b(Animator animator) {
        animator.pause();
    }

    /* renamed from: c */
    static void m6949c(Animator animator) {
        animator.resume();
    }
}
