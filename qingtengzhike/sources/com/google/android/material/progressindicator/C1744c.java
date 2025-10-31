package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import p051h0.C2489b;
import p095n2.C3010d;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.c */
/* loaded from: classes.dex */
final class C1744c extends AbstractC1748g<ObjectAnimator> {

    /* renamed from: l */
    private static final int[] f8304l = {0, 1350, 2700, 4050};

    /* renamed from: m */
    private static final int[] f8305m = {667, 2017, 3367, 4717};

    /* renamed from: n */
    private static final int[] f8306n = {1000, 2350, 3700, 5050};

    /* renamed from: o */
    private static final Property<C1744c, Float> f8307o = new c(Float.class, "animationFraction");

    /* renamed from: p */
    private static final Property<C1744c, Float> f8308p = new d(Float.class, "completeEndFraction");

    /* renamed from: d */
    private ObjectAnimator f8309d;

    /* renamed from: e */
    private ObjectAnimator f8310e;

    /* renamed from: f */
    private final C2489b f8311f;

    /* renamed from: g */
    private final AbstractC1742a f8312g;

    /* renamed from: h */
    private int f8313h;

    /* renamed from: i */
    private float f8314i;

    /* renamed from: j */
    private float f8315j;

    /* renamed from: k */
    AbstractC1237b f8316k;

    /* renamed from: com.google.android.material.progressindicator.c$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C1744c c1744c = C1744c.this;
            c1744c.f8313h = (c1744c.f8313h + 4) % C1744c.this.f8312g.f8296c.length;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.c$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C1744c.this.mo10036a();
            C1744c c1744c = C1744c.this;
            AbstractC1237b abstractC1237b = c1744c.f8316k;
            if (abstractC1237b != null) {
                abstractC1237b.mo7029b(c1744c.f8344a);
            }
        }
    }

    /* renamed from: com.google.android.material.progressindicator.c$c */
    class c extends Property<C1744c, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C1744c c1744c) {
            return Float.valueOf(c1744c.m10030o());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1744c c1744c, Float f6) {
            c1744c.m10043t(f6.floatValue());
        }
    }

    /* renamed from: com.google.android.material.progressindicator.c$d */
    class d extends Property<C1744c, Float> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C1744c c1744c) {
            return Float.valueOf(c1744c.m10031p());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1744c c1744c, Float f6) {
            c1744c.m10034u(f6.floatValue());
        }
    }

    public C1744c(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f8313h = 0;
        this.f8316k = null;
        this.f8312g = circularProgressIndicatorSpec;
        this.f8311f = new C2489b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public float m10030o() {
        return this.f8314i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public float m10031p() {
        return this.f8315j;
    }

    /* renamed from: q */
    private void m10032q() {
        if (this.f8309d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f8307o, 0.0f, 1.0f);
            this.f8309d = ofFloat;
            ofFloat.setDuration(5400L);
            this.f8309d.setInterpolator(null);
            this.f8309d.setRepeatCount(-1);
            this.f8309d.addListener(new a());
        }
        if (this.f8310e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f8308p, 0.0f, 1.0f);
            this.f8310e = ofFloat2;
            ofFloat2.setDuration(333L);
            this.f8310e.setInterpolator(this.f8311f);
            this.f8310e.addListener(new b());
        }
    }

    /* renamed from: r */
    private void m10033r(int i6) {
        for (int i7 = 0; i7 < 4; i7++) {
            float m10082b = m10082b(i6, f8306n[i7], 333);
            if (m10082b >= 0.0f && m10082b <= 1.0f) {
                int i8 = i7 + this.f8313h;
                int[] iArr = this.f8312g.f8296c;
                int length = i8 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int m16666a = C3322a.m16666a(iArr[length], this.f8344a.getAlpha());
                int m16666a2 = C3322a.m16666a(this.f8312g.f8296c[length2], this.f8344a.getAlpha());
                this.f8346c[0] = C3010d.m15248b().evaluate(this.f8311f.getInterpolation(m10082b), Integer.valueOf(m16666a), Integer.valueOf(m16666a2)).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m10034u(float f6) {
        this.f8315j = f6;
    }

    /* renamed from: v */
    private void m10035v(int i6) {
        float[] fArr = this.f8345b;
        float f6 = this.f8314i;
        fArr[0] = (f6 * 1520.0f) - 20.0f;
        fArr[1] = f6 * 1520.0f;
        for (int i7 = 0; i7 < 4; i7++) {
            float m10082b = m10082b(i6, f8304l[i7], 667);
            float[] fArr2 = this.f8345b;
            fArr2[1] = fArr2[1] + (this.f8311f.getInterpolation(m10082b) * 250.0f);
            float m10082b2 = m10082b(i6, f8305m[i7], 667);
            float[] fArr3 = this.f8345b;
            fArr3[0] = fArr3[0] + (this.f8311f.getInterpolation(m10082b2) * 250.0f);
        }
        float[] fArr4 = this.f8345b;
        float f7 = fArr4[0];
        float f8 = fArr4[1];
        float f9 = f7 + ((f8 - f7) * this.f8315j);
        fArr4[0] = f9;
        fArr4[0] = f9 / 360.0f;
        fArr4[1] = f8 / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: a */
    void mo10036a() {
        ObjectAnimator objectAnimator = this.f8309d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: c */
    public void mo10037c() {
        m10042s();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: d */
    public void mo10038d(AbstractC1237b abstractC1237b) {
        this.f8316k = abstractC1237b;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: f */
    void mo10039f() {
        ObjectAnimator objectAnimator = this.f8310e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f8344a.isVisible()) {
            this.f8310e.start();
        } else {
            mo10036a();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: g */
    void mo10040g() {
        m10032q();
        m10042s();
        this.f8309d.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: h */
    public void mo10041h() {
        this.f8316k = null;
    }

    /* renamed from: s */
    void m10042s() {
        this.f8313h = 0;
        this.f8346c[0] = C3322a.m16666a(this.f8312g.f8296c[0], this.f8344a.getAlpha());
        this.f8315j = 0.0f;
    }

    /* renamed from: t */
    void m10043t(float f6) {
        this.f8314i = f6;
        int i6 = (int) (f6 * 5400.0f);
        m10035v(i6);
        m10033r(i6);
        this.f8344a.invalidateSelf();
    }
}
