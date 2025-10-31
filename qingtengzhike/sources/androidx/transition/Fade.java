package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.C0523n;
import androidx.core.view.C0664b1;

/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* renamed from: androidx.transition.Fade$a */
    class C1178a extends C1226q {

        /* renamed from: a */
        final /* synthetic */ View f5429a;

        C1178a(View view) {
            this.f5429a = view;
        }

        @Override // androidx.transition.Transition.InterfaceC1194f
        /* renamed from: e */
        public void mo6823e(Transition transition) {
            C1203b0.m6960h(this.f5429a, 1.0f);
            C1203b0.m6953a(this.f5429a);
            transition.mo6893U(this);
        }
    }

    /* renamed from: androidx.transition.Fade$b */
    private static class C1179b extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f5431a;

        /* renamed from: b */
        private boolean f5432b = false;

        C1179b(View view) {
            this.f5431a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1203b0.m6960h(this.f5431a, 1.0f);
            if (this.f5432b) {
                this.f5431a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C0664b1.m3589U(this.f5431a) && this.f5431a.getLayerType() == 0) {
                this.f5432b = true;
                this.f5431a.setLayerType(2, null);
            }
        }
    }

    public Fade() {
    }

    public Fade(int i6) {
        m6944p0(i6);
    }

    @SuppressLint({"RestrictedApi"})
    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1225p.f5577f);
        m6944p0(C0523n.m3032g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, m6941j0()));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: q0 */
    private Animator m6861q0(View view, float f6, float f7) {
        if (f6 == f7) {
            return null;
        }
        C1203b0.m6960h(view, f6);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C1203b0.f5519b, f7);
        ofFloat.addListener(new C1179b(view));
        mo6898a(new C1178a(view));
        return ofFloat;
    }

    /* renamed from: r0 */
    private static float m6862r0(C1229t c1229t, float f6) {
        Float f7;
        return (c1229t == null || (f7 = (Float) c1229t.f5596a.get("android:fade:transitionAlpha")) == null) ? f6 : f7.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        super.mo6806l(c1229t);
        c1229t.f5596a.put("android:fade:transitionAlpha", Float.valueOf(C1203b0.m6955c(c1229t.f5597b)));
    }

    @Override // androidx.transition.Visibility
    /* renamed from: l0 */
    public Animator mo6859l0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        float m6862r0 = m6862r0(c1229t, 0.0f);
        return m6861q0(view, m6862r0 != 1.0f ? m6862r0 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: n0 */
    public Animator mo6860n0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        C1203b0.m6957e(view);
        return m6861q0(view, m6862r0(c1229t, 1.0f), 0.0f);
    }
}
