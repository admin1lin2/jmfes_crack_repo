package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import java.util.Arrays;
import p051h0.C2489b;
import p128s2.C3322a;

/* renamed from: com.google.android.material.progressindicator.j */
/* loaded from: classes.dex */
final class C1751j extends AbstractC1748g<ObjectAnimator> {

    /* renamed from: j */
    private static final Property<C1751j, Float> f8352j = new b(Float.class, "animationFraction");

    /* renamed from: d */
    private ObjectAnimator f8353d;

    /* renamed from: e */
    private C2489b f8354e;

    /* renamed from: f */
    private final AbstractC1742a f8355f;

    /* renamed from: g */
    private int f8356g;

    /* renamed from: h */
    private boolean f8357h;

    /* renamed from: i */
    private float f8358i;

    /* renamed from: com.google.android.material.progressindicator.j$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C1751j c1751j = C1751j.this;
            c1751j.f8356g = (c1751j.f8356g + 1) % C1751j.this.f8355f.f8296c.length;
            C1751j.this.f8357h = true;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.j$b */
    class b extends Property<C1751j, Float> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C1751j c1751j) {
            return Float.valueOf(c1751j.m10095n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C1751j c1751j, Float f6) {
            c1751j.m10100r(f6.floatValue());
        }
    }

    public C1751j(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f8356g = 1;
        this.f8355f = linearProgressIndicatorSpec;
        this.f8354e = new C2489b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m10095n() {
        return this.f8358i;
    }

    /* renamed from: o */
    private void m10096o() {
        if (this.f8353d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f8352j, 0.0f, 1.0f);
            this.f8353d = ofFloat;
            ofFloat.setDuration(333L);
            this.f8353d.setInterpolator(null);
            this.f8353d.setRepeatCount(-1);
            this.f8353d.addListener(new a());
        }
    }

    /* renamed from: p */
    private void m10097p() {
        if (!this.f8357h || this.f8345b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f8346c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = C3322a.m16666a(this.f8355f.f8296c[this.f8356g], this.f8344a.getAlpha());
        this.f8357h = false;
    }

    /* renamed from: s */
    private void m10098s(int i6) {
        this.f8345b[0] = 0.0f;
        float m10082b = m10082b(i6, 0, 667);
        float[] fArr = this.f8345b;
        float interpolation = this.f8354e.getInterpolation(m10082b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f8345b;
        float interpolation2 = this.f8354e.getInterpolation(m10082b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f8345b[5] = 1.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: a */
    public void mo10036a() {
        ObjectAnimator objectAnimator = this.f8353d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: c */
    public void mo10037c() {
        m10099q();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: d */
    public void mo10038d(AbstractC1237b abstractC1237b) {
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: f */
    public void mo10039f() {
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: g */
    public void mo10040g() {
        m10096o();
        m10099q();
        this.f8353d.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC1748g
    /* renamed from: h */
    public void mo10041h() {
    }

    /* renamed from: q */
    void m10099q() {
        this.f8357h = true;
        this.f8356g = 1;
        Arrays.fill(this.f8346c, C3322a.m16666a(this.f8355f.f8296c[0], this.f8344a.getAlpha()));
    }

    /* renamed from: r */
    void m10100r(float f6) {
        this.f8358i = f6;
        m10098s((int) (f6 * 333.0f));
        m10097p();
        this.f8344a.invalidateSelf();
    }
}
