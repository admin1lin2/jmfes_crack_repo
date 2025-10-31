package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p095n2.C3008b;
import p170z2.C3507a;

/* renamed from: com.google.android.material.progressindicator.e */
/* loaded from: classes.dex */
abstract class AbstractC1746e extends Drawable implements Animatable {

    /* renamed from: s */
    private static final Property<AbstractC1746e, Float> f8325s = new c(Float.class, "growFraction");

    /* renamed from: c */
    final Context f8326c;

    /* renamed from: f */
    final AbstractC1742a f8327f;

    /* renamed from: h */
    private ValueAnimator f8329h;

    /* renamed from: i */
    private ValueAnimator f8330i;

    /* renamed from: j */
    private boolean f8331j;

    /* renamed from: k */
    private boolean f8332k;

    /* renamed from: l */
    private float f8333l;

    /* renamed from: m */
    private List<AbstractC1237b> f8334m;

    /* renamed from: n */
    private AbstractC1237b f8335n;

    /* renamed from: o */
    private boolean f8336o;

    /* renamed from: p */
    private float f8337p;

    /* renamed from: r */
    private int f8339r;

    /* renamed from: q */
    final Paint f8338q = new Paint();

    /* renamed from: g */
    C3507a f8328g = new C3507a();

    /* renamed from: com.google.android.material.progressindicator.e$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            AbstractC1746e.this.m10071f();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.e$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC1746e.super.setVisible(false, false);
            AbstractC1746e.this.m10070e();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.e$c */
    class c extends Property<AbstractC1746e, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(AbstractC1746e abstractC1746e) {
            return Float.valueOf(abstractC1746e.m10076h());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC1746e abstractC1746e, Float f6) {
            abstractC1746e.m10077n(f6.floatValue());
        }
    }

    AbstractC1746e(Context context, AbstractC1742a abstractC1742a) {
        this.f8326c = context;
        this.f8327f = abstractC1742a;
        setAlpha(255);
    }

    /* renamed from: d */
    private void m10069d(ValueAnimator... valueAnimatorArr) {
        boolean z5 = this.f8336o;
        this.f8336o = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f8336o = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m10070e() {
        AbstractC1237b abstractC1237b = this.f8335n;
        if (abstractC1237b != null) {
            abstractC1237b.mo7029b(this);
        }
        List<AbstractC1237b> list = this.f8334m;
        if (list == null || this.f8336o) {
            return;
        }
        Iterator<AbstractC1237b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo7029b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m10071f() {
        AbstractC1237b abstractC1237b = this.f8335n;
        if (abstractC1237b != null) {
            abstractC1237b.mo7030c(this);
        }
        List<AbstractC1237b> list = this.f8334m;
        if (list == null || this.f8336o) {
            return;
        }
        Iterator<AbstractC1237b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo7030c(this);
        }
    }

    /* renamed from: g */
    private void m10072g(ValueAnimator... valueAnimatorArr) {
        boolean z5 = this.f8336o;
        this.f8336o = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f8336o = z5;
    }

    /* renamed from: l */
    private void m10073l() {
        if (this.f8329h == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f8325s, 0.0f, 1.0f);
            this.f8329h = ofFloat;
            ofFloat.setDuration(500L);
            this.f8329h.setInterpolator(C3008b.f13145b);
            m10075p(this.f8329h);
        }
        if (this.f8330i == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f8325s, 1.0f, 0.0f);
            this.f8330i = ofFloat2;
            ofFloat2.setDuration(500L);
            this.f8330i.setInterpolator(C3008b.f13145b);
            m10074o(this.f8330i);
        }
    }

    /* renamed from: o */
    private void m10074o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f8330i;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f8330i = valueAnimator;
        valueAnimator.addListener(new b());
    }

    /* renamed from: p */
    private void m10075p(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f8329h;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f8329h = valueAnimator;
        valueAnimator.addListener(new a());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8339r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    float m10076h() {
        if (this.f8327f.m10016b() || this.f8327f.m10015a()) {
            return (this.f8332k || this.f8331j) ? this.f8333l : this.f8337p;
        }
        return 1.0f;
    }

    /* renamed from: i */
    public boolean mo10055i() {
        return mo10059q(false, false, false);
    }

    public boolean isRunning() {
        return mo10057k() || mo10056j();
    }

    /* renamed from: j */
    public boolean mo10056j() {
        ValueAnimator valueAnimator = this.f8330i;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f8332k;
    }

    /* renamed from: k */
    public boolean mo10057k() {
        ValueAnimator valueAnimator = this.f8329h;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f8331j;
    }

    /* renamed from: m */
    public void mo10058m(AbstractC1237b abstractC1237b) {
        if (this.f8334m == null) {
            this.f8334m = new ArrayList();
        }
        if (this.f8334m.contains(abstractC1237b)) {
            return;
        }
        this.f8334m.add(abstractC1237b);
    }

    /* renamed from: n */
    void m10077n(float f6) {
        if (this.f8337p != f6) {
            this.f8337p = f6;
            invalidateSelf();
        }
    }

    /* renamed from: q */
    public boolean mo10059q(boolean z5, boolean z6, boolean z7) {
        return mo10060r(z5, z6, z7 && this.f8328g.m17361a(this.f8326c.getContentResolver()) > 0.0f);
    }

    /* renamed from: r */
    boolean mo10060r(boolean z5, boolean z6, boolean z7) {
        m10073l();
        if (!isVisible() && !z5) {
            return false;
        }
        ValueAnimator valueAnimator = z5 ? this.f8329h : this.f8330i;
        ValueAnimator valueAnimator2 = z5 ? this.f8330i : this.f8329h;
        if (!z7) {
            if (valueAnimator2.isRunning()) {
                m10069d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m10072g(valueAnimator);
            }
            return super.setVisible(z5, false);
        }
        if (z7 && valueAnimator.isRunning()) {
            return false;
        }
        boolean z8 = !z5 || super.setVisible(z5, false);
        if (!(z5 ? this.f8327f.m10016b() : this.f8327f.m10015a())) {
            m10072g(valueAnimator);
            return z8;
        }
        if (z6 || !valueAnimator.isPaused()) {
            valueAnimator.start();
        } else {
            valueAnimator.resume();
        }
        return z8;
    }

    /* renamed from: s */
    public boolean mo10061s(AbstractC1237b abstractC1237b) {
        List<AbstractC1237b> list = this.f8334m;
        if (list == null || !list.contains(abstractC1237b)) {
            return false;
        }
        this.f8334m.remove(abstractC1237b);
        if (!this.f8334m.isEmpty()) {
            return true;
        }
        this.f8334m = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f8339r = i6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8338q.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        return mo10059q(z5, z6, true);
    }

    public void start() {
        mo10060r(true, true, false);
    }

    public void stop() {
        mo10060r(false, true, false);
    }
}
