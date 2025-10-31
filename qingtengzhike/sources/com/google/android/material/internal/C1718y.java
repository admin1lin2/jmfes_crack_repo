package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.C1229t;
import androidx.transition.Transition;
import java.util.Map;

/* renamed from: com.google.android.material.internal.y */
/* loaded from: classes.dex */
public class C1718y extends Transition {

    /* renamed from: com.google.android.material.internal.y$a */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ TextView f8141a;

        a(TextView textView) {
            this.f8141a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f8141a.setScaleX(floatValue);
            this.f8141a.setScaleY(floatValue);
        }
    }

    /* renamed from: i0 */
    private void m9903i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        if (view instanceof TextView) {
            c1229t.f5596a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m9903i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m9903i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        if (c1229t == null || c1229t2 == null || !(c1229t.f5597b instanceof TextView)) {
            return null;
        }
        View view = c1229t2.f5597b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = c1229t.f5596a;
        Map<String, Object> map2 = c1229t2.f5596a;
        float floatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float floatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (floatValue == floatValue2) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, floatValue2);
        ofFloat.addUpdateListener(new a(textView));
        return ofFloat;
    }
}
