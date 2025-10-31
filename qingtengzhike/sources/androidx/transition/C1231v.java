package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;
import p132t0.C3339e;

/* renamed from: androidx.transition.v */
/* loaded from: classes.dex */
class C1231v {

    /* renamed from: androidx.transition.v$a */
    private static class a extends AnimatorListenerAdapter implements Transition.InterfaceC1194f {

        /* renamed from: a */
        private final View f5603a;

        /* renamed from: b */
        private final View f5604b;

        /* renamed from: c */
        private final int f5605c;

        /* renamed from: d */
        private final int f5606d;

        /* renamed from: e */
        private int[] f5607e;

        /* renamed from: f */
        private float f5608f;

        /* renamed from: g */
        private float f5609g;

        /* renamed from: h */
        private final float f5610h;

        /* renamed from: i */
        private final float f5611i;

        a(View view, View view2, int i6, int i7, float f6, float f7) {
            this.f5604b = view;
            this.f5603a = view2;
            this.f5605c = i6 - Math.round(view.getTranslationX());
            this.f5606d = i7 - Math.round(view.getTranslationY());
            this.f5610h = f6;
            this.f5611i = f7;
            int i8 = C3339e.transition_position;
            int[] iArr = (int[]) view2.getTag(i8);
            this.f5607e = iArr;
            if (iArr != null) {
                view2.setTag(i8, null);
            }
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: a */
        public void mo6925a(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: b */
        public void mo6820b(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: c */
        public void mo6821c(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: d */
        public void mo6822d(Transition transition) {
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            this.f5604b.setTranslationX(this.f5610h);
            this.f5604b.setTranslationY(this.f5611i);
            transition.mo6893U(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5607e == null) {
                this.f5607e = new int[2];
            }
            this.f5607e[0] = Math.round(this.f5605c + this.f5604b.getTranslationX());
            this.f5607e[1] = Math.round(this.f5606d + this.f5604b.getTranslationY());
            this.f5603a.setTag(C3339e.transition_position, this.f5607e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f5608f = this.f5604b.getTranslationX();
            this.f5609g = this.f5604b.getTranslationY();
            this.f5604b.setTranslationX(this.f5610h);
            this.f5604b.setTranslationY(this.f5611i);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.f5604b.setTranslationX(this.f5608f);
            this.f5604b.setTranslationY(this.f5609g);
        }
    }

    /* renamed from: a */
    static Animator m7021a(View view, C1229t c1229t, int i6, int i7, float f6, float f7, float f8, float f9, TimeInterpolator timeInterpolator, Transition transition) {
        float f10;
        float f11;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) c1229t.f5597b.getTag(C3339e.transition_position)) != null) {
            f10 = (r4[0] - i6) + translationX;
            f11 = (r4[1] - i7) + translationY;
        } else {
            f10 = f6;
            f11 = f7;
        }
        int round = i6 + Math.round(f10 - translationX);
        int round2 = i7 + Math.round(f11 - translationY);
        view.setTranslationX(f10);
        view.setTranslationY(f11);
        if (f10 == f8 && f11 == f9) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f8), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f11, f9));
        a aVar = new a(view, c1229t.f5597b, round, round2, translationX, translationY);
        transition.mo6898a(aVar);
        ofPropertyValuesHolder.addListener(aVar);
        C1200a.m6947a(ofPropertyValuesHolder, aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }
}
