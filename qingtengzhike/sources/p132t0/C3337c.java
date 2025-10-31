package p132t0;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.C1229t;
import androidx.transition.Transition;

/* renamed from: t0.c */
/* loaded from: classes.dex */
public class C3337c extends AbstractC3352r {

    /* renamed from: b */
    private float f14276b = 3.0f;

    /* renamed from: h */
    private static float m16831h(float f6, float f7, float f8, float f9) {
        float f10 = f8 - f6;
        float f11 = f9 - f7;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    @Override // p132t0.AbstractC3341g
    /* renamed from: c */
    public long mo16832c(ViewGroup viewGroup, Transition transition, C1229t c1229t, C1229t c1229t2) {
        int i6;
        int round;
        int i7;
        if (c1229t == null && c1229t2 == null) {
            return 0L;
        }
        if (c1229t2 == null || m16850e(c1229t) == 0) {
            i6 = -1;
        } else {
            c1229t = c1229t2;
            i6 = 1;
        }
        int m16851f = m16851f(c1229t);
        int m16852g = m16852g(c1229t);
        Rect m6917t = transition.m6917t();
        if (m6917t != null) {
            i7 = m6917t.centerX();
            round = m6917t.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int round2 = Math.round(r5[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            round = Math.round(r5[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i7 = round2;
        }
        float m16831h = m16831h(m16851f, m16852g, i7, round) / m16831h(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long m6916s = transition.m6916s();
        if (m6916s < 0) {
            m6916s = 300;
        }
        return Math.round(((m6916s * i6) / this.f14276b) * m16831h);
    }
}
