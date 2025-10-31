package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import p088m2.C2969c;
import p088m2.C2972f;
import p088m2.C2977k;
import p095n2.C3008b;
import p164y2.C3488a;

/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes.dex */
class C1848f extends AbstractC1864t {

    /* renamed from: e */
    private final int f8849e;

    /* renamed from: f */
    private final int f8850f;

    /* renamed from: g */
    private final TimeInterpolator f8851g;

    /* renamed from: h */
    private final TimeInterpolator f8852h;

    /* renamed from: i */
    private EditText f8853i;

    /* renamed from: j */
    private final View.OnClickListener f8854j;

    /* renamed from: k */
    private final View.OnFocusChangeListener f8855k;

    /* renamed from: l */
    private AnimatorSet f8856l;

    /* renamed from: m */
    private ValueAnimator f8857m;

    /* renamed from: com.google.android.material.textfield.f$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1848f.this.f8915b.m10788Z(true);
        }
    }

    /* renamed from: com.google.android.material.textfield.f$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1848f.this.f8915b.m10788Z(false);
        }
    }

    C1848f(C1863s c1863s) {
        super(c1863s);
        this.f8854j = new View.OnClickListener() { // from class: com.google.android.material.textfield.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1848f.this.m10686G(view);
            }
        };
        this.f8855k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                C1848f.this.m10687H(view, z5);
            }
        };
        Context context = c1863s.getContext();
        int i6 = C2969c.motionDurationShort3;
        this.f8849e = C3488a.m17280f(context, i6, 100);
        this.f8850f = C3488a.m17280f(c1863s.getContext(), i6, 150);
        this.f8851g = C3488a.m17281g(c1863s.getContext(), C2969c.motionEasingLinearInterpolator, C3008b.f13144a);
        this.f8852h = C3488a.m17281g(c1863s.getContext(), C2969c.motionEasingEmphasizedInterpolator, C3008b.f13147d);
    }

    /* renamed from: A */
    private void m10680A(boolean z5) {
        boolean z6 = this.f8915b.m10768E() == z5;
        if (z5 && !this.f8856l.isRunning()) {
            this.f8857m.cancel();
            this.f8856l.start();
            if (z6) {
                this.f8856l.end();
                return;
            }
            return;
        }
        if (z5) {
            return;
        }
        this.f8856l.cancel();
        this.f8857m.start();
        if (z6) {
            this.f8857m.end();
        }
    }

    /* renamed from: B */
    private ValueAnimator m10681B(float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f8851g);
        ofFloat.setDuration(this.f8849e);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1848f.this.m10684E(valueAnimator);
            }
        });
        return ofFloat;
    }

    /* renamed from: C */
    private ValueAnimator m10682C() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        ofFloat.setInterpolator(this.f8852h);
        ofFloat.setDuration(this.f8850f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1848f.this.m10685F(valueAnimator);
            }
        });
        return ofFloat;
    }

    /* renamed from: D */
    private void m10683D() {
        ValueAnimator m10682C = m10682C();
        ValueAnimator m10681B = m10681B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f8856l = animatorSet;
        animatorSet.playTogether(m10682C, m10681B);
        this.f8856l.addListener(new a());
        ValueAnimator m10681B2 = m10681B(1.0f, 0.0f);
        this.f8857m = m10681B2;
        m10681B2.addListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public /* synthetic */ void m10684E(ValueAnimator valueAnimator) {
        this.f8917d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public /* synthetic */ void m10685F(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f8917d.setScaleX(floatValue);
        this.f8917d.setScaleY(floatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public /* synthetic */ void m10686G(View view) {
        EditText editText = this.f8853i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        m10826r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m10687H(View view, boolean z5) {
        m10680A(m10689J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m10688I() {
        m10680A(true);
    }

    /* renamed from: J */
    private boolean m10689J() {
        EditText editText = this.f8853i;
        return editText != null && (editText.hasFocus() || this.f8917d.hasFocus()) && this.f8853i.getText().length() > 0;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: a */
    void mo10695a(Editable editable) {
        if (this.f8915b.m10817w() != null) {
            return;
        }
        m10680A(m10689J());
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: c */
    int mo10696c() {
        return C2977k.clear_text_end_icon_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: d */
    int mo10697d() {
        return C2972f.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: e */
    View.OnFocusChangeListener mo10698e() {
        return this.f8855k;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: f */
    View.OnClickListener mo10699f() {
        return this.f8854j;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: g */
    View.OnFocusChangeListener mo10700g() {
        return this.f8855k;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: n */
    public void mo10701n(EditText editText) {
        this.f8853i = editText;
        this.f8914a.setEndIconVisible(m10689J());
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: q */
    void mo10702q(boolean z5) {
        if (this.f8915b.m10817w() == null) {
            return;
        }
        m10680A(z5);
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: s */
    void mo10703s() {
        m10683D();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: u */
    void mo10704u() {
        EditText editText = this.f8853i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.a
                @Override // java.lang.Runnable
                public final void run() {
                    C1848f.this.m10688I();
                }
            });
        }
    }
}
