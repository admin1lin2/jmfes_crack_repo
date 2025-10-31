package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0664b1;

/* loaded from: classes.dex */
public class ChangeClipBounds extends Transition {

    /* renamed from: N */
    private static final String[] f5388N = {"android:clipBounds:clip"};

    /* renamed from: androidx.transition.ChangeClipBounds$a */
    class C1168a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ View f5389a;

        C1168a(View view) {
            this.f5389a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0664b1.m3552B0(this.f5389a, null);
        }
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: i0 */
    private void m6827i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect m3641w = C0664b1.m3641w(view);
        c1229t.f5596a.put("android:clipBounds:clip", m3641w);
        if (m3641w == null) {
            c1229t.f5596a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5388N;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6827i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6827i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        ObjectAnimator objectAnimator = null;
        if (c1229t != null && c1229t2 != null && c1229t.f5596a.containsKey("android:clipBounds:clip") && c1229t2.f5596a.containsKey("android:clipBounds:clip")) {
            Rect rect = (Rect) c1229t.f5596a.get("android:clipBounds:clip");
            Rect rect2 = (Rect) c1229t2.f5596a.get("android:clipBounds:clip");
            boolean z5 = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) c1229t.f5596a.get("android:clipBounds:bounds");
            } else if (rect2 == null) {
                rect2 = (Rect) c1229t2.f5596a.get("android:clipBounds:bounds");
            }
            if (rect.equals(rect2)) {
                return null;
            }
            C0664b1.m3552B0(c1229t2.f5597b, rect);
            objectAnimator = ObjectAnimator.ofObject(c1229t2.f5597b, (Property<View, V>) C1203b0.f5520c, (TypeEvaluator) new C1223n(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z5) {
                objectAnimator.addListener(new C1168a(c1229t2.f5597b));
            }
        }
        return objectAnimator;
    }
}
