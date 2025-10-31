package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.LinkedHashSet;
import java.util.Set;
import p095n2.InterfaceC3007a;

/* renamed from: com.google.android.material.search.b */
/* loaded from: classes.dex */
class C1759b {

    /* renamed from: d */
    private Animator f8431d;

    /* renamed from: e */
    private Animator f8432e;

    /* renamed from: a */
    private final Set<Object> f8428a = new LinkedHashSet();

    /* renamed from: b */
    private final Set<AnimatorListenerAdapter> f8429b = new LinkedHashSet();

    /* renamed from: c */
    private final Set<AnimatorListenerAdapter> f8430c = new LinkedHashSet();

    /* renamed from: f */
    private boolean f8433f = true;

    /* renamed from: g */
    private Animator f8434g = null;

    C1759b() {
    }

    /* renamed from: a */
    void m10188a(boolean z5) {
        this.f8433f = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    void m10189b(SearchBar searchBar) {
        Animator animator = this.f8431d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f8432e;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView instanceof InterfaceC3007a) {
            ((InterfaceC3007a) centerView).m15243a();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
