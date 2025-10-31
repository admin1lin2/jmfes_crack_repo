package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import androidx.vectordrawable.graphics.drawable.C1241f;
import java.util.Arrays;
import p088m2.C2967a;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.k */
/* loaded from: classes.dex */
final class C1752k extends AbstractC1748g<ObjectAnimator> {

    /* renamed from: l */
    private static final int[] f8360l = {533, 567, 850, 750};

    /* renamed from: m */
    private static final int[] f8361m = {1267, 1000, 333, 0};

    /* renamed from: n */
    private static final Property<C1752k, Float> f8362n = new c(Float.class, "animationFraction");

    /* renamed from: d */
    private ObjectAnimator f8363d;

    /* renamed from: e */
    private ObjectAnimator f8364e;

    /* renamed from: f */
    private final Interpolator[] f8365f;

    /* renamed from: g */
    private final AbstractC1742a f8366g;

    /* renamed from: h */
    private int f8367h;

    /* renamed from: i */
    private boolean f8368i;

    /* renamed from: j */
    private float f8369j;

    /* renamed from: k */
    AbstractC1237b f8370k;

    /* renamed from: com.google.android.material.progressindicator.k$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C1752k c1752k = C1752k.this;
            c1752k.f8367h = (c1752k.f8367h + 1) % C1752k.this.f8366g.f8296c.length;
            C1752k.this.f8368i = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.k$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C1752k.this.mo10036a();
            C1752k c1752k = C1752k.this;
            AbstractC1237b abstractC1237b = c1752k.f8370k;
            if (abstractC1237b != null) {
                abstractC1237b.mo7029b(c1752k.f8344a);
            }
        }
    }

    /* renamed from: com.google.android.material.progressindicator.k$c */
    class c extends Property<C1752k, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C1752k c1752k) {
            return Float.valueOf(c1752k.m10108n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1752k c1752k, Float f6) {
            c1752k.m10113r(f6.floatValue());
        }
    }

    public C1752k(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f8367h = 0;
        this.f8370k = null;
        this.f8366g = linearProgressIndicatorSpec;
        this.f8365f = new Interpolator[]{C1241f.m7042a(context, C2967a.linear_indeterminate_line1_head_interpolator), C1241f.m7042a(context, C2967a.linear_indeterminate_line1_tail_interpolator), C1241f.m7042a(context, C2967a.linear_indeterminate_line2_head_interpolator), C1241f.m7042a(context, C2967a.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m10108n() {
        return this.f8369j;
    }

    /* renamed from: o */
    private void m10109o() {
        if (this.f8363d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f8362n, 0.0f, 1.0f);
            this.f8363d = ofFloat;
            ofFloat.setDuration(1800L);
            this.f8363d.setInterpolator(null);
            this.f8363d.setRepeatCount(-1);
            this.f8363d.addListener(new a());
        }
        if (this.f8364e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f8362n, 1.0f);
            this.f8364e = ofFloat2;
            ofFloat2.setDuration(1800L);
            this.f8364e.setInterpolator(null);
            this.f8364e.addListener(new b());
        }
    }

    /* renamed from: p */
    private void m10110p() {
        if (this.f8368i) {
            Arrays.fill(this.f8346c, C3322a.m16666a(this.f8366g.f8296c[this.f8367h], this.f8344a.getAlpha()));
            this.f8368i = false;
        }
    }

    /* renamed from: s */
    private void m10111s(int i6) {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f8345b[i7] = Math.max(0.0f, Math.min(1.0f, this.f8365f[i7].getInterpolation(m10082b(i6, f8361m[i7], f8360l[i7]))));
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: a */
    public void mo10036a() {
        ObjectAnimator objectAnimator = this.f8363d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: c */
    public void mo10037c() {
        m10112q();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: d */
    public void mo10038d(AbstractC1237b abstractC1237b) {
        this.f8370k = abstractC1237b;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: f */
    public void mo10039f() {
        ObjectAnimator objectAnimator = this.f8364e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo10036a();
        if (this.f8344a.isVisible()) {
            this.f8364e.setFloatValues(this.f8369j, 1.0f);
            this.f8364e.setDuration((long) ((1.0f - this.f8369j) * 1800.0f));
            this.f8364e.start();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: g */
    public void mo10040g() {
        m10109o();
        m10112q();
        this.f8363d.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: h */
    public void mo10041h() {
        this.f8370k = null;
    }

    /* renamed from: q */
    void m10112q() {
        this.f8367h = 0;
        int m16666a = C3322a.m16666a(this.f8366g.f8296c[0], this.f8344a.getAlpha());
        int[] iArr = this.f8346c;
        iArr[0] = m16666a;
        iArr[1] = m16666a;
    }

    /* renamed from: r */
    void m10113r(float f6) {
        this.f8369j = f6;
        m10111s((int) (f6 * 1800.0f));
        m10110p();
        this.f8344a.invalidateSelf();
    }
}
