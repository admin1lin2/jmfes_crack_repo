package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0633c;
import androidx.core.view.accessibility.C0634c0;
import p088m2.C2969c;
import p088m2.C2972f;
import p088m2.C2977k;
import p095n2.C3008b;
import p164y2.C3488a;

/* renamed from: com.google.android.material.textfield.q */
/* loaded from: classes.dex */
class C1861q extends AbstractC1864t {

    /* renamed from: s */
    private static final boolean f8868s = true;

    /* renamed from: e */
    private final int f8869e;

    /* renamed from: f */
    private final int f8870f;

    /* renamed from: g */
    private final TimeInterpolator f8871g;

    /* renamed from: h */
    private AutoCompleteTextView f8872h;

    /* renamed from: i */
    private final View.OnClickListener f8873i;

    /* renamed from: j */
    private final View.OnFocusChangeListener f8874j;

    /* renamed from: k */
    private final C0633c.b f8875k;

    /* renamed from: l */
    private boolean f8876l;

    /* renamed from: m */
    private boolean f8877m;

    /* renamed from: n */
    private boolean f8878n;

    /* renamed from: o */
    private long f8879o;

    /* renamed from: p */
    private AccessibilityManager f8880p;

    /* renamed from: q */
    private ValueAnimator f8881q;

    /* renamed from: r */
    private ValueAnimator f8882r;

    /* renamed from: com.google.android.material.textfield.q$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1861q.this.m10826r();
            C1861q.this.f8882r.start();
        }
    }

    C1861q(C1863s c1863s) {
        super(c1863s);
        this.f8873i = new View.OnClickListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1861q.this.m10722J(view);
            }
        };
        this.f8874j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                C1861q.this.m10723K(view, z5);
            }
        };
        this.f8875k = new C0633c.b() { // from class: com.google.android.material.textfield.l
            @Override // androidx.core.view.accessibility.C0633c.b
            public final void onTouchExplorationStateChanged(boolean z5) {
                C1861q.this.m10724L(z5);
            }
        };
        this.f8879o = Long.MAX_VALUE;
        Context context = c1863s.getContext();
        int i6 = C2969c.motionDurationShort3;
        this.f8870f = C3488a.m17280f(context, i6, 67);
        this.f8869e = C3488a.m17280f(c1863s.getContext(), i6, 50);
        this.f8871g = C3488a.m17281g(c1863s.getContext(), C2969c.motionEasingLinearInterpolator, C3008b.f13144a);
    }

    /* renamed from: D */
    private static AutoCompleteTextView m10716D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: E */
    private ValueAnimator m10717E(int i6, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f8871g);
        ofFloat.setDuration(i6);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1861q.this.m10721I(valueAnimator);
            }
        });
        return ofFloat;
    }

    /* renamed from: F */
    private void m10718F() {
        this.f8882r = m10717E(this.f8870f, 0.0f, 1.0f);
        ValueAnimator m10717E = m10717E(this.f8869e, 1.0f, 0.0f);
        this.f8881q = m10717E;
        m10717E.addListener(new a());
    }

    /* renamed from: G */
    private boolean m10719G() {
        long currentTimeMillis = System.currentTimeMillis() - this.f8879o;
        return currentTimeMillis < 0 || currentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m10720H() {
        boolean isPopupShowing = this.f8872h.isPopupShowing();
        m10727O(isPopupShowing);
        this.f8877m = isPopupShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m10721I(ValueAnimator valueAnimator) {
        this.f8917d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void m10722J(View view) {
        m10729Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void m10723K(View view, boolean z5) {
        this.f8876l = z5;
        m10826r();
        if (z5) {
            return;
        }
        m10727O(false);
        this.f8877m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ void m10724L(boolean z5) {
        AutoCompleteTextView autoCompleteTextView = this.f8872h;
        if (autoCompleteTextView == null || C1862r.m10745a(autoCompleteTextView)) {
            return;
        }
        C0664b1.m3560F0(this.f8917d, z5 ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public /* synthetic */ boolean m10725M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (m10719G()) {
                this.f8877m = false;
            }
            m10729Q();
            m10730R();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void m10726N() {
        m10730R();
        m10727O(false);
    }

    /* renamed from: O */
    private void m10727O(boolean z5) {
        if (this.f8878n != z5) {
            this.f8878n = z5;
            this.f8882r.cancel();
            this.f8881q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: P */
    private void m10728P() {
        this.f8872h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.o
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m10725M;
                m10725M = C1861q.this.m10725M(view, motionEvent);
                return m10725M;
            }
        });
        if (f8868s) {
            this.f8872h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.p
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    C1861q.this.m10726N();
                }
            });
        }
        this.f8872h.setThreshold(0);
    }

    /* renamed from: Q */
    private void m10729Q() {
        if (this.f8872h == null) {
            return;
        }
        if (m10719G()) {
            this.f8877m = false;
        }
        if (this.f8877m) {
            this.f8877m = false;
            return;
        }
        if (f8868s) {
            m10727O(!this.f8878n);
        } else {
            this.f8878n = !this.f8878n;
            m10826r();
        }
        if (!this.f8878n) {
            this.f8872h.dismissDropDown();
        } else {
            this.f8872h.requestFocus();
            this.f8872h.showDropDown();
        }
    }

    /* renamed from: R */
    private void m10730R() {
        this.f8877m = true;
        this.f8879o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: a */
    public void mo10695a(Editable editable) {
        if (this.f8880p.isTouchExplorationEnabled() && C1862r.m10745a(this.f8872h) && !this.f8917d.hasFocus()) {
            this.f8872h.dismissDropDown();
        }
        this.f8872h.post(new Runnable() { // from class: com.google.android.material.textfield.n
            @Override // java.lang.Runnable
            public final void run() {
                C1861q.this.m10720H();
            }
        });
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: c */
    int mo10696c() {
        return C2977k.exposed_dropdown_menu_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: d */
    int mo10697d() {
        return f8868s ? C2972f.mtrl_dropdown_arrow : C2972f.mtrl_ic_arrow_drop_down;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: e */
    View.OnFocusChangeListener mo10698e() {
        return this.f8874j;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: f */
    View.OnClickListener mo10699f() {
        return this.f8873i;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: h */
    public C0633c.b mo10736h() {
        return this.f8875k;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: i */
    boolean mo10737i(int i6) {
        return i6 != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: j */
    boolean mo10738j() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: k */
    boolean mo10739k() {
        return this.f8876l;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: l */
    boolean mo10740l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: m */
    boolean mo10741m() {
        return this.f8878n;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: n */
    public void mo10701n(EditText editText) {
        this.f8872h = m10716D(editText);
        m10728P();
        this.f8914a.setErrorIconDrawable((Drawable) null);
        if (!C1862r.m10745a(editText) && this.f8880p.isTouchExplorationEnabled()) {
            C0664b1.m3560F0(this.f8917d, 2);
        }
        this.f8914a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: o */
    public void mo10742o(View view, C0634c0 c0634c0) {
        if (!C1862r.m10745a(this.f8872h)) {
            c0634c0.m3455c0(Spinner.class.getName());
        }
        if (c0634c0.m3441M()) {
            c0634c0.m3470m0(null);
        }
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: p */
    public void mo10743p(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 1 && this.f8880p.isEnabled() && !C1862r.m10745a(this.f8872h)) {
            m10729Q();
            m10730R();
        }
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: s */
    void mo10703s() {
        m10718F();
        this.f8880p = (AccessibilityManager) this.f8916c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    /* renamed from: t */
    boolean mo10744t() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC1864t
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: u */
    void mo10704u() {
        AutoCompleteTextView autoCompleteTextView = this.f8872h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f8868s) {
                this.f8872h.setOnDismissListener(null);
            }
        }
    }
}
