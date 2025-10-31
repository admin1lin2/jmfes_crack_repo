package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import p095n2.C3009c;
import p095n2.C3016j;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c */
    private final C3016j f9060c;

    /* renamed from: d */
    private final C3016j f9061d;

    /* renamed from: com.google.android.material.transformation.FabTransformationScrimBehavior$a */
    class C1895a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f9062a;

        /* renamed from: b */
        final /* synthetic */ View f9063b;

        C1895a(boolean z5, View view) {
            this.f9062a = z5;
            this.f9063b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f9062a) {
                return;
            }
            this.f9063b.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f9062a) {
                this.f9063b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f9060c = new C3016j(75L, 150L);
        this.f9061d = new C3016j(0L, 150L);
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9060c = new C3016j(75L, 150L);
        this.f9061d = new C3016j(0L, 150L);
    }

    /* renamed from: K */
    private void m11000K(View view, boolean z5, boolean z6, List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator ofFloat;
        C3016j c3016j = z5 ? this.f9060c : this.f9061d;
        if (z5) {
            if (!z6) {
                view.setAlpha(0.0f);
            }
            ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        c3016j.m15271a(ofFloat);
        list.add(ofFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: D */
    public boolean mo2727D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.mo2727D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /* renamed from: J */
    protected AnimatorSet mo10977J(View view, View view2, boolean z5, boolean z6) {
        ArrayList arrayList = new ArrayList();
        m11000K(view2, z5, z6, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        C3009c.m15247a(animatorSet, arrayList);
        animatorSet.addListener(new C1895a(z5, view2));
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: e */
    public boolean mo2732e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }
}
