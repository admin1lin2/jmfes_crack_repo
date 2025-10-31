package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0312m2;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.view.accessibility.C0633c;
import androidx.core.widget.C0828t;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.C1719z;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p004a3.C0014d;
import p022d.C2348a;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2977k;
import p088m2.C2979m;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.google.android.material.textfield.s */
/* loaded from: classes.dex */
class C1863s extends LinearLayout {

    /* renamed from: A */
    private final TextInputLayout.InterfaceC1836g f8884A;

    /* renamed from: c */
    final TextInputLayout f8885c;

    /* renamed from: f */
    private final FrameLayout f8886f;

    /* renamed from: g */
    private final CheckableImageButton f8887g;

    /* renamed from: h */
    private ColorStateList f8888h;

    /* renamed from: i */
    private PorterDuff.Mode f8889i;

    /* renamed from: j */
    private View.OnLongClickListener f8890j;

    /* renamed from: k */
    private final CheckableImageButton f8891k;

    /* renamed from: l */
    private final d f8892l;

    /* renamed from: m */
    private int f8893m;

    /* renamed from: n */
    private final LinkedHashSet<TextInputLayout.InterfaceC1837h> f8894n;

    /* renamed from: o */
    private ColorStateList f8895o;

    /* renamed from: p */
    private PorterDuff.Mode f8896p;

    /* renamed from: q */
    private int f8897q;

    /* renamed from: r */
    private ImageView.ScaleType f8898r;

    /* renamed from: s */
    private View.OnLongClickListener f8899s;

    /* renamed from: t */
    private CharSequence f8900t;

    /* renamed from: u */
    private final TextView f8901u;

    /* renamed from: v */
    private boolean f8902v;

    /* renamed from: w */
    private EditText f8903w;

    /* renamed from: x */
    private final AccessibilityManager f8904x;

    /* renamed from: y */
    private C0633c.b f8905y;

    /* renamed from: z */
    private final TextWatcher f8906z;

    /* renamed from: com.google.android.material.textfield.s$a */
    class a extends C1719z {
        a() {
        }

        @Override // com.google.android.material.internal.C1719z, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C1863s.this.m10803m().mo10695a(editable);
        }

        @Override // com.google.android.material.internal.C1719z, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            C1863s.this.m10803m().mo10825b(charSequence, i6, i7, i8);
        }
    }

    /* renamed from: com.google.android.material.textfield.s$b */
    class b implements TextInputLayout.InterfaceC1836g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC1836g
        /* renamed from: a */
        public void mo10673a(TextInputLayout textInputLayout) {
            if (C1863s.this.f8903w == textInputLayout.getEditText()) {
                return;
            }
            if (C1863s.this.f8903w != null) {
                C1863s.this.f8903w.removeTextChangedListener(C1863s.this.f8906z);
                if (C1863s.this.f8903w.getOnFocusChangeListener() == C1863s.this.m10803m().mo10698e()) {
                    C1863s.this.f8903w.setOnFocusChangeListener(null);
                }
            }
            C1863s.this.f8903w = textInputLayout.getEditText();
            if (C1863s.this.f8903w != null) {
                C1863s.this.f8903w.addTextChangedListener(C1863s.this.f8906z);
            }
            C1863s.this.m10803m().mo10701n(C1863s.this.f8903w);
            C1863s c1863s = C1863s.this;
            c1863s.m10757g0(c1863s.m10803m());
        }
    }

    /* renamed from: com.google.android.material.textfield.s$c */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C1863s.this.m10756g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C1863s.this.m10749L();
        }
    }

    /* renamed from: com.google.android.material.textfield.s$d */
    private static class d {

        /* renamed from: a */
        private final SparseArray<AbstractC1864t> f8910a = new SparseArray<>();

        /* renamed from: b */
        private final C1863s f8911b;

        /* renamed from: c */
        private final int f8912c;

        /* renamed from: d */
        private final int f8913d;

        d(C1863s c1863s, C0312m2 c0312m2) {
            this.f8911b = c1863s;
            this.f8912c = c0312m2.m1346n(C2979m.TextInputLayout_endIconDrawable, 0);
            this.f8913d = c0312m2.m1346n(C2979m.TextInputLayout_passwordToggleDrawable, 0);
        }

        /* renamed from: b */
        private AbstractC1864t m10823b(int i6) {
            if (i6 == -1) {
                return new C1850g(this.f8911b);
            }
            if (i6 == 0) {
                return new C1867w(this.f8911b);
            }
            if (i6 == 1) {
                return new C1869y(this.f8911b, this.f8913d);
            }
            if (i6 == 2) {
                return new C1848f(this.f8911b);
            }
            if (i6 == 3) {
                return new C1861q(this.f8911b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i6);
        }

        /* renamed from: c */
        AbstractC1864t m10824c(int i6) {
            AbstractC1864t abstractC1864t = this.f8910a.get(i6);
            if (abstractC1864t != null) {
                return abstractC1864t;
            }
            AbstractC1864t m10823b = m10823b(i6);
            this.f8910a.append(i6, m10823b);
            return m10823b;
        }
    }

    C1863s(TextInputLayout textInputLayout, C0312m2 c0312m2) {
        super(textInputLayout.getContext());
        this.f8893m = 0;
        this.f8894n = new LinkedHashSet<>();
        this.f8906z = new a();
        b bVar = new b();
        this.f8884A = bVar;
        this.f8904x = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f8885c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f8886f = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton m10758i = m10758i(this, from, C2973g.text_input_error_icon);
        this.f8887g = m10758i;
        CheckableImageButton m10758i2 = m10758i(frameLayout, from, C2973g.text_input_end_icon);
        this.f8891k = m10758i2;
        this.f8892l = new d(this, c0312m2);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f8901u = appCompatTextView;
        m10747B(c0312m2);
        m10746A(c0312m2);
        m10748C(c0312m2);
        frameLayout.addView(m10758i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(m10758i);
        textInputLayout.m10661h(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* renamed from: A */
    private void m10746A(C0312m2 c0312m2) {
        int i6 = C2979m.TextInputLayout_passwordToggleEnabled;
        if (!c0312m2.m1351s(i6)) {
            int i7 = C2979m.TextInputLayout_endIconTint;
            if (c0312m2.m1351s(i7)) {
                this.f8895o = C0014d.m103b(getContext(), c0312m2, i7);
            }
            int i8 = C2979m.TextInputLayout_endIconTintMode;
            if (c0312m2.m1351s(i8)) {
                this.f8896p = C1698e0.m9807o(c0312m2.m1343k(i8, -1), null);
            }
        }
        int i9 = C2979m.TextInputLayout_endIconMode;
        if (c0312m2.m1351s(i9)) {
            m10782T(c0312m2.m1343k(i9, 0));
            int i10 = C2979m.TextInputLayout_endIconContentDescription;
            if (c0312m2.m1351s(i10)) {
                m10778P(c0312m2.m1348p(i10));
            }
            m10776N(c0312m2.m1333a(C2979m.TextInputLayout_endIconCheckable, true));
        } else if (c0312m2.m1351s(i6)) {
            int i11 = C2979m.TextInputLayout_passwordToggleTint;
            if (c0312m2.m1351s(i11)) {
                this.f8895o = C0014d.m103b(getContext(), c0312m2, i11);
            }
            int i12 = C2979m.TextInputLayout_passwordToggleTintMode;
            if (c0312m2.m1351s(i12)) {
                this.f8896p = C1698e0.m9807o(c0312m2.m1343k(i12, -1), null);
            }
            m10782T(c0312m2.m1333a(i6, false) ? 1 : 0);
            m10778P(c0312m2.m1348p(C2979m.TextInputLayout_passwordToggleContentDescription));
        }
        m10781S(c0312m2.m1338f(C2979m.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(C2971e.mtrl_min_touch_target_size)));
        int i13 = C2979m.TextInputLayout_endIconScaleType;
        if (c0312m2.m1351s(i13)) {
            m10785W(C1865u.m10828b(c0312m2.m1343k(i13, -1)));
        }
    }

    /* renamed from: B */
    private void m10747B(C0312m2 c0312m2) {
        int i6 = C2979m.TextInputLayout_errorIconTint;
        if (c0312m2.m1351s(i6)) {
            this.f8888h = C0014d.m103b(getContext(), c0312m2, i6);
        }
        int i7 = C2979m.TextInputLayout_errorIconTintMode;
        if (c0312m2.m1351s(i7)) {
            this.f8889i = C1698e0.m9807o(c0312m2.m1343k(i7, -1), null);
        }
        int i8 = C2979m.TextInputLayout_errorIconDrawable;
        if (c0312m2.m1351s(i8)) {
            m10790b0(c0312m2.m1339g(i8));
        }
        this.f8887g.setContentDescription(getResources().getText(C2977k.error_icon_content_description));
        C0664b1.m3560F0(this.f8887g, 2);
        this.f8887g.setClickable(false);
        this.f8887g.setPressable(false);
        this.f8887g.setFocusable(false);
    }

    /* renamed from: C */
    private void m10748C(C0312m2 c0312m2) {
        this.f8901u.setVisibility(8);
        this.f8901u.setId(C2973g.textinput_suffix_text);
        this.f8901u.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C0664b1.m3642w0(this.f8901u, 1);
        m10810p0(c0312m2.m1346n(C2979m.TextInputLayout_suffixTextAppearance, 0));
        int i6 = C2979m.TextInputLayout_suffixTextColor;
        if (c0312m2.m1351s(i6)) {
            m10812q0(c0312m2.m1335c(i6));
        }
        m10808o0(c0312m2.m1348p(C2979m.TextInputLayout_suffixText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m10749L() {
        AccessibilityManager accessibilityManager;
        C0633c.b bVar = this.f8905y;
        if (bVar == null || (accessibilityManager = this.f8904x) == null) {
            return;
        }
        C0633c.m3403b(accessibilityManager, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m10756g() {
        if (this.f8905y == null || this.f8904x == null || !C0664b1.m3594X(this)) {
            return;
        }
        C0633c.m3402a(this.f8904x, this.f8905y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public void m10757g0(AbstractC1864t abstractC1864t) {
        if (this.f8903w == null) {
            return;
        }
        if (abstractC1864t.mo10698e() != null) {
            this.f8903w.setOnFocusChangeListener(abstractC1864t.mo10698e());
        }
        if (abstractC1864t.mo10700g() != null) {
            this.f8891k.setOnFocusChangeListener(abstractC1864t.mo10700g());
        }
    }

    /* renamed from: i */
    private CheckableImageButton m10758i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i6) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(C2975i.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i6);
        C1865u.m10831e(checkableImageButton);
        if (C0014d.m110i(getContext())) {
            C0767u.m4064d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* renamed from: j */
    private void m10759j(int i6) {
        Iterator<TextInputLayout.InterfaceC1837h> it = this.f8894n.iterator();
        while (it.hasNext()) {
            it.next().m10674a(this.f8885c, i6);
        }
    }

    /* renamed from: r0 */
    private void m10760r0(AbstractC1864t abstractC1864t) {
        abstractC1864t.mo10703s();
        this.f8905y = abstractC1864t.mo10736h();
        m10756g();
    }

    /* renamed from: s0 */
    private void m10761s0(AbstractC1864t abstractC1864t) {
        m10749L();
        this.f8905y = null;
        abstractC1864t.mo10704u();
    }

    /* renamed from: t */
    private int m10762t(AbstractC1864t abstractC1864t) {
        int i6 = this.f8892l.f8912c;
        return i6 == 0 ? abstractC1864t.mo10697d() : i6;
    }

    /* renamed from: t0 */
    private void m10763t0(boolean z5) {
        if (!z5 || m10805n() == null) {
            C1865u.m10827a(this.f8885c, this.f8891k, this.f8895o, this.f8896p);
            return;
        }
        Drawable mutate = C0537a.m3114r(m10805n()).mutate();
        C0537a.m3110n(mutate, this.f8885c.getErrorCurrentTextColors());
        this.f8891k.setImageDrawable(mutate);
    }

    /* renamed from: u0 */
    private void m10764u0() {
        this.f8886f.setVisibility((this.f8891k.getVisibility() != 0 || m10769F()) ? 8 : 0);
        setVisibility(m10768E() || m10769F() || ((this.f8900t == null || this.f8902v) ? '\b' : (char) 0) == 0 ? 0 : 8);
    }

    /* renamed from: v0 */
    private void m10765v0() {
        this.f8887g.setVisibility(m10814s() != null && this.f8885c.m10654M() && this.f8885c.m10660a0() ? 0 : 8);
        m10764u0();
        m10818w0();
        if (m10821z()) {
            return;
        }
        this.f8885c.m10664l0();
    }

    /* renamed from: x0 */
    private void m10766x0() {
        int visibility = this.f8901u.getVisibility();
        int i6 = (this.f8900t == null || this.f8902v) ? 8 : 0;
        if (visibility != i6) {
            m10803m().mo10702q(i6 == 0);
        }
        m10764u0();
        this.f8901u.setVisibility(i6);
        this.f8885c.m10664l0();
    }

    /* renamed from: D */
    boolean m10767D() {
        return m10821z() && this.f8891k.isChecked();
    }

    /* renamed from: E */
    boolean m10768E() {
        return this.f8886f.getVisibility() == 0 && this.f8891k.getVisibility() == 0;
    }

    /* renamed from: F */
    boolean m10769F() {
        return this.f8887g.getVisibility() == 0;
    }

    /* renamed from: G */
    void m10770G(boolean z5) {
        this.f8902v = z5;
        m10766x0();
    }

    /* renamed from: H */
    void m10771H() {
        m10765v0();
        m10773J();
        m10772I();
        if (m10803m().mo10744t()) {
            m10763t0(this.f8885c.m10660a0());
        }
    }

    /* renamed from: I */
    void m10772I() {
        C1865u.m10830d(this.f8885c, this.f8891k, this.f8895o);
    }

    /* renamed from: J */
    void m10773J() {
        C1865u.m10830d(this.f8885c, this.f8887g, this.f8888h);
    }

    /* renamed from: K */
    void m10774K(boolean z5) {
        boolean z6;
        boolean isActivated;
        boolean isChecked;
        AbstractC1864t m10803m = m10803m();
        boolean z7 = true;
        if (!m10803m.mo10740l() || (isChecked = this.f8891k.isChecked()) == m10803m.mo10741m()) {
            z6 = false;
        } else {
            this.f8891k.setChecked(!isChecked);
            z6 = true;
        }
        if (!m10803m.mo10738j() || (isActivated = this.f8891k.isActivated()) == m10803m.mo10739k()) {
            z7 = z6;
        } else {
            m10775M(!isActivated);
        }
        if (z5 || z7) {
            m10772I();
        }
    }

    /* renamed from: M */
    void m10775M(boolean z5) {
        this.f8891k.setActivated(z5);
    }

    /* renamed from: N */
    void m10776N(boolean z5) {
        this.f8891k.setCheckable(z5);
    }

    /* renamed from: O */
    void m10777O(int i6) {
        m10778P(i6 != 0 ? getResources().getText(i6) : null);
    }

    /* renamed from: P */
    void m10778P(CharSequence charSequence) {
        if (m10801l() != charSequence) {
            this.f8891k.setContentDescription(charSequence);
        }
    }

    /* renamed from: Q */
    void m10779Q(int i6) {
        m10780R(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    /* renamed from: R */
    void m10780R(Drawable drawable) {
        this.f8891k.setImageDrawable(drawable);
        if (drawable != null) {
            C1865u.m10827a(this.f8885c, this.f8891k, this.f8895o, this.f8896p);
            m10772I();
        }
    }

    /* renamed from: S */
    void m10781S(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i6 != this.f8897q) {
            this.f8897q = i6;
            C1865u.m10833g(this.f8891k, i6);
            C1865u.m10833g(this.f8887g, i6);
        }
    }

    /* renamed from: T */
    void m10782T(int i6) {
        if (this.f8893m == i6) {
            return;
        }
        m10761s0(m10803m());
        int i7 = this.f8893m;
        this.f8893m = i6;
        m10759j(i7);
        m10788Z(i6 != 0);
        AbstractC1864t m10803m = m10803m();
        m10779Q(m10762t(m10803m));
        m10777O(m10803m.mo10696c());
        m10776N(m10803m.mo10740l());
        if (!m10803m.mo10737i(this.f8885c.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f8885c.getBoxBackgroundMode() + " is not supported by the end icon mode " + i6);
        }
        m10760r0(m10803m);
        m10783U(m10803m.mo10699f());
        EditText editText = this.f8903w;
        if (editText != null) {
            m10803m.mo10701n(editText);
            m10757g0(m10803m);
        }
        C1865u.m10827a(this.f8885c, this.f8891k, this.f8895o, this.f8896p);
        m10774K(true);
    }

    /* renamed from: U */
    void m10783U(View.OnClickListener onClickListener) {
        C1865u.m10834h(this.f8891k, onClickListener, this.f8899s);
    }

    /* renamed from: V */
    void m10784V(View.OnLongClickListener onLongClickListener) {
        this.f8899s = onLongClickListener;
        C1865u.m10835i(this.f8891k, onLongClickListener);
    }

    /* renamed from: W */
    void m10785W(ImageView.ScaleType scaleType) {
        this.f8898r = scaleType;
        C1865u.m10836j(this.f8891k, scaleType);
        C1865u.m10836j(this.f8887g, scaleType);
    }

    /* renamed from: X */
    void m10786X(ColorStateList colorStateList) {
        if (this.f8895o != colorStateList) {
            this.f8895o = colorStateList;
            C1865u.m10827a(this.f8885c, this.f8891k, colorStateList, this.f8896p);
        }
    }

    /* renamed from: Y */
    void m10787Y(PorterDuff.Mode mode) {
        if (this.f8896p != mode) {
            this.f8896p = mode;
            C1865u.m10827a(this.f8885c, this.f8891k, this.f8895o, mode);
        }
    }

    /* renamed from: Z */
    void m10788Z(boolean z5) {
        if (m10768E() != z5) {
            this.f8891k.setVisibility(z5 ? 0 : 8);
            m10764u0();
            m10818w0();
            this.f8885c.m10664l0();
        }
    }

    /* renamed from: a0 */
    void m10789a0(int i6) {
        m10790b0(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
        m10773J();
    }

    /* renamed from: b0 */
    void m10790b0(Drawable drawable) {
        this.f8887g.setImageDrawable(drawable);
        m10765v0();
        C1865u.m10827a(this.f8885c, this.f8887g, this.f8888h, this.f8889i);
    }

    /* renamed from: c0 */
    void m10791c0(View.OnClickListener onClickListener) {
        C1865u.m10834h(this.f8887g, onClickListener, this.f8890j);
    }

    /* renamed from: d0 */
    void m10792d0(View.OnLongClickListener onLongClickListener) {
        this.f8890j = onLongClickListener;
        C1865u.m10835i(this.f8887g, onLongClickListener);
    }

    /* renamed from: e0 */
    void m10793e0(ColorStateList colorStateList) {
        if (this.f8888h != colorStateList) {
            this.f8888h = colorStateList;
            C1865u.m10827a(this.f8885c, this.f8887g, colorStateList, this.f8889i);
        }
    }

    /* renamed from: f0 */
    void m10794f0(PorterDuff.Mode mode) {
        if (this.f8889i != mode) {
            this.f8889i = mode;
            C1865u.m10827a(this.f8885c, this.f8887g, this.f8888h, mode);
        }
    }

    /* renamed from: h */
    void m10795h() {
        this.f8891k.performClick();
        this.f8891k.jumpDrawablesToCurrentState();
    }

    /* renamed from: h0 */
    void m10796h0(int i6) {
        m10797i0(i6 != 0 ? getResources().getText(i6) : null);
    }

    /* renamed from: i0 */
    void m10797i0(CharSequence charSequence) {
        this.f8891k.setContentDescription(charSequence);
    }

    /* renamed from: j0 */
    void m10798j0(int i6) {
        m10800k0(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    /* renamed from: k */
    CheckableImageButton m10799k() {
        if (m10769F()) {
            return this.f8887g;
        }
        if (m10821z() && m10768E()) {
            return this.f8891k;
        }
        return null;
    }

    /* renamed from: k0 */
    void m10800k0(Drawable drawable) {
        this.f8891k.setImageDrawable(drawable);
    }

    /* renamed from: l */
    CharSequence m10801l() {
        return this.f8891k.getContentDescription();
    }

    /* renamed from: l0 */
    void m10802l0(boolean z5) {
        if (z5 && this.f8893m != 1) {
            m10782T(1);
        } else {
            if (z5) {
                return;
            }
            m10782T(0);
        }
    }

    /* renamed from: m */
    AbstractC1864t m10803m() {
        return this.f8892l.m10824c(this.f8893m);
    }

    /* renamed from: m0 */
    void m10804m0(ColorStateList colorStateList) {
        this.f8895o = colorStateList;
        C1865u.m10827a(this.f8885c, this.f8891k, colorStateList, this.f8896p);
    }

    /* renamed from: n */
    Drawable m10805n() {
        return this.f8891k.getDrawable();
    }

    /* renamed from: n0 */
    void m10806n0(PorterDuff.Mode mode) {
        this.f8896p = mode;
        C1865u.m10827a(this.f8885c, this.f8891k, this.f8895o, mode);
    }

    /* renamed from: o */
    int m10807o() {
        return this.f8897q;
    }

    /* renamed from: o0 */
    void m10808o0(CharSequence charSequence) {
        this.f8900t = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f8901u.setText(charSequence);
        m10766x0();
    }

    /* renamed from: p */
    int m10809p() {
        return this.f8893m;
    }

    /* renamed from: p0 */
    void m10810p0(int i6) {
        C0828t.m4282o(this.f8901u, i6);
    }

    /* renamed from: q */
    ImageView.ScaleType m10811q() {
        return this.f8898r;
    }

    /* renamed from: q0 */
    void m10812q0(ColorStateList colorStateList) {
        this.f8901u.setTextColor(colorStateList);
    }

    /* renamed from: r */
    CheckableImageButton m10813r() {
        return this.f8891k;
    }

    /* renamed from: s */
    Drawable m10814s() {
        return this.f8887g.getDrawable();
    }

    /* renamed from: u */
    CharSequence m10815u() {
        return this.f8891k.getContentDescription();
    }

    /* renamed from: v */
    Drawable m10816v() {
        return this.f8891k.getDrawable();
    }

    /* renamed from: w */
    CharSequence m10817w() {
        return this.f8900t;
    }

    /* renamed from: w0 */
    void m10818w0() {
        if (this.f8885c.f8799h == null) {
            return;
        }
        C0664b1.m3570K0(this.f8901u, getContext().getResources().getDimensionPixelSize(C2971e.material_input_text_to_prefix_suffix_padding), this.f8885c.f8799h.getPaddingTop(), (m10768E() || m10769F()) ? 0 : C0664b1.m3565I(this.f8885c.f8799h), this.f8885c.f8799h.getPaddingBottom());
    }

    /* renamed from: x */
    ColorStateList m10819x() {
        return this.f8901u.getTextColors();
    }

    /* renamed from: y */
    TextView m10820y() {
        return this.f8901u;
    }

    /* renamed from: z */
    boolean m10821z() {
        return this.f8893m != 0;
    }
}
