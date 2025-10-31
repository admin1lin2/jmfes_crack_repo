package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b */
    private AnimatorSet f9039b;

    /* renamed from: com.google.android.material.transformation.ExpandableTransformationBehavior$a */
    class C1889a extends AnimatorListenerAdapter {
        C1889a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.f9039b = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior
    /* renamed from: H */
    protected boolean mo10975H(View view, View view2, boolean z5, boolean z6) {
        AnimatorSet animatorSet = this.f9039b;
        boolean z7 = animatorSet != null;
        if (z7) {
            animatorSet.cancel();
        }
        AnimatorSet mo10977J = mo10977J(view, view2, z5, z7);
        this.f9039b = mo10977J;
        mo10977J.addListener(new C1889a());
        this.f9039b.start();
        if (!z6) {
            this.f9039b.end();
        }
        return true;
    }

    /* renamed from: J */
    protected abstract AnimatorSet mo10977J(View view, View view2, boolean z5, boolean z6);
}
