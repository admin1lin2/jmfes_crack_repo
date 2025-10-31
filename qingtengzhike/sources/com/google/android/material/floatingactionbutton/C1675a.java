package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class C1675a {

    /* renamed from: a */
    private Animator f7804a;

    C1675a() {
    }

    /* renamed from: a */
    public void m9523a() {
        Animator animator = this.f7804a;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: b */
    public void m9524b() {
        this.f7804a = null;
    }

    /* renamed from: c */
    public void m9525c(Animator animator) {
        m9523a();
        this.f7804a = animator;
    }
}
