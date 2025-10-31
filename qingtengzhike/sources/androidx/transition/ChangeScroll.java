package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class ChangeScroll extends Transition {

    /* renamed from: N */
    private static final String[] f5395N = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: i0 */
    private void m6837i0(C1229t c1229t) {
        c1229t.f5596a.put("android:changeScroll:x", Integer.valueOf(c1229t.f5597b.getScrollX()));
        c1229t.f5596a.put("android:changeScroll:y", Integer.valueOf(c1229t.f5597b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    /* renamed from: G */
    public String[] mo6803G() {
        return f5395N;
    }

    @Override // androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        m6837i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        m6837i0(c1229t);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p */
    public Animator mo6807p(ViewGroup viewGroup, C1229t c1229t, C1229t c1229t2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (c1229t == null || c1229t2 == null) {
            return null;
        }
        View view = c1229t2.f5597b;
        int intValue = ((Integer) c1229t.f5596a.get("android:changeScroll:x")).intValue();
        int intValue2 = ((Integer) c1229t2.f5596a.get("android:changeScroll:x")).intValue();
        int intValue3 = ((Integer) c1229t.f5596a.get("android:changeScroll:y")).intValue();
        int intValue4 = ((Integer) c1229t2.f5596a.get("android:changeScroll:y")).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        return C1228s.m7019c(objectAnimator, objectAnimator2);
    }
}
