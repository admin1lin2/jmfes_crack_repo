package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import p132t0.C3337c;
import p132t0.C3339e;

/* loaded from: classes.dex */
public class Explode extends Visibility {

    /* renamed from: Q */
    private static final TimeInterpolator f5426Q = new DecelerateInterpolator();

    /* renamed from: R */
    private static final TimeInterpolator f5427R = new AccelerateInterpolator();

    /* renamed from: P */
    private int[] f5428P;

    public Explode() {
        this.f5428P = new int[2];
        mo6904e0(new C3337c());
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5428P = new int[2];
        mo6904e0(new C3337c());
    }

    /* renamed from: i0 */
    private void m6855i0(C1229t c1229t) {
        View view = c1229t.f5597b;
        view.getLocationOnScreen(this.f5428P);
        int[] iArr = this.f5428P;
        int i6 = iArr[0];
        int i7 = iArr[1];
        c1229t.f5596a.put("android:explode:screenBounds", new Rect(i6, i7, view.getWidth() + i6, view.getHeight() + i7));
    }

    /* renamed from: q0 */
    private static float m6856q0(float f6, float f7) {
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    /* renamed from: r0 */
    private static float m6857r0(View view, int i6, int i7) {
        return m6856q0(Math.max(i6, view.getWidth() - i6), Math.max(i7, view.getHeight() - i7));
    }

    /* renamed from: s0 */
    private void m6858s0(View view, Rect rect, int[] iArr) {
        int centerY;
        int i6;
        view.getLocationOnScreen(this.f5428P);
        int[] iArr2 = this.f5428P;
        int i7 = iArr2[0];
        int i8 = iArr2[1];
        Rect m6917t = m6917t();
        if (m6917t == null) {
            i6 = (view.getWidth() / 2) + i7 + Math.round(view.getTranslationX());
            centerY = (view.getHeight() / 2) + i8 + Math.round(view.getTranslationY());
        } else {
            int centerX = m6917t.centerX();
            centerY = m6917t.centerY();
            i6 = centerX;
        }
        float centerX2 = rect.centerX() - i6;
        float centerY2 = rect.centerY() - centerY;
        if (centerX2 == 0.0f && centerY2 == 0.0f) {
            centerX2 = ((float) (Math.random() * 2.0d)) - 1.0f;
            centerY2 = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float m6856q0 = m6856q0(centerX2, centerY2);
        float m6857r0 = m6857r0(view, i6 - i7, centerY - i8);
        iArr[0] = Math.round((centerX2 / m6856q0) * m6857r0);
        iArr[1] = Math.round(m6857r0 * (centerY2 / m6856q0));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: i */
    public void mo6804i(C1229t c1229t) {
        super.mo6804i(c1229t);
        m6855i0(c1229t);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: l */
    public void mo6806l(C1229t c1229t) {
        super.mo6806l(c1229t);
        m6855i0(c1229t);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: l0 */
    public Animator mo6859l0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        if (c1229t2 == null) {
            return null;
        }
        Rect rect = (Rect) c1229t2.f5596a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m6858s0(viewGroup, rect, this.f5428P);
        int[] iArr = this.f5428P;
        return C1231v.m7021a(view, c1229t2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f5426Q, this);
    }

    @Override // androidx.transition.Visibility
    /* renamed from: n0 */
    public Animator mo6860n0(ViewGroup viewGroup, View view, C1229t c1229t, C1229t c1229t2) {
        float f6;
        float f7;
        if (c1229t == null) {
            return null;
        }
        Rect rect = (Rect) c1229t.f5596a.get("android:explode:screenBounds");
        int i6 = rect.left;
        int i7 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) c1229t.f5597b.getTag(C3339e.transition_position);
        if (iArr != null) {
            f6 = (r7 - rect.left) + translationX;
            f7 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f6 = translationX;
            f7 = translationY;
        }
        m6858s0(viewGroup, rect, this.f5428P);
        int[] iArr2 = this.f5428P;
        return C1231v.m7021a(view, c1229t, i6, i7, translationX, translationY, f6 + iArr2[0], f7 + iArr2[1], f5427R, this);
    }
}
