package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m6800v0();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6800v0();
    }

    /* renamed from: v0 */
    private void m6800v0() {
        m6937s0(1);
        m6930k0(new Fade(2)).m6930k0(new ChangeBounds()).m6930k0(new Fade(1));
    }
}
