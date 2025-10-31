package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0312m2;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.widget.C0828t;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.CheckableImageButton;
import p004a3.C0014d;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2975i;
import p088m2.C2979m;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.google.android.material.textfield.z */
/* loaded from: classes.dex */
class C1870z extends LinearLayout {

    /* renamed from: c */
    private final TextInputLayout f8956c;

    /* renamed from: f */
    private final TextView f8957f;

    /* renamed from: g */
    private CharSequence f8958g;

    /* renamed from: h */
    private final CheckableImageButton f8959h;

    /* renamed from: i */
    private ColorStateList f8960i;

    /* renamed from: j */
    private PorterDuff.Mode f8961j;

    /* renamed from: k */
    private int f8962k;

    /* renamed from: l */
    private ImageView.ScaleType f8963l;

    /* renamed from: m */
    private View.OnLongClickListener f8964m;

    /* renamed from: n */
    private boolean f8965n;

    C1870z(TextInputLayout textInputLayout, C0312m2 c0312m2) {
        super(textInputLayout.getContext());
        this.f8956c = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C2975i.design_text_input_start_icon, (ViewGroup) this, false);
        this.f8959h = checkableImageButton;
        C1865u.m10831e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f8957f = appCompatTextView;
        m10888i(c0312m2);
        m10887h(c0312m2);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* renamed from: B */
    private void m10886B() {
        int i6 = (this.f8958g == null || this.f8965n) ? 8 : 0;
        setVisibility(this.f8959h.getVisibility() == 0 || i6 == 0 ? 0 : 8);
        this.f8957f.setVisibility(i6);
        this.f8956c.m10664l0();
    }

    /* renamed from: h */
    private void m10887h(C0312m2 c0312m2) {
        this.f8957f.setVisibility(8);
        this.f8957f.setId(C2973g.textinput_prefix_text);
        this.f8957f.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C0664b1.m3642w0(this.f8957f, 1);
        m10901n(c0312m2.m1346n(C2979m.TextInputLayout_prefixTextAppearance, 0));
        int i6 = C2979m.TextInputLayout_prefixTextColor;
        if (c0312m2.m1351s(i6)) {
            m10902o(c0312m2.m1335c(i6));
        }
        m10900m(c0312m2.m1348p(C2979m.TextInputLayout_prefixText));
    }

    /* renamed from: i */
    private void m10888i(C0312m2 c0312m2) {
        if (C0014d.m110i(getContext())) {
            C0767u.m4063c((ViewGroup.MarginLayoutParams) this.f8959h.getLayoutParams(), 0);
        }
        m10907t(null);
        m10908u(null);
        int i6 = C2979m.TextInputLayout_startIconTint;
        if (c0312m2.m1351s(i6)) {
            this.f8960i = C0014d.m103b(getContext(), c0312m2, i6);
        }
        int i7 = C2979m.TextInputLayout_startIconTintMode;
        if (c0312m2.m1351s(i7)) {
            this.f8961j = C1698e0.m9807o(c0312m2.m1343k(i7, -1), null);
        }
        int i8 = C2979m.TextInputLayout_startIconDrawable;
        if (c0312m2.m1351s(i8)) {
            m10905r(c0312m2.m1339g(i8));
            int i9 = C2979m.TextInputLayout_startIconContentDescription;
            if (c0312m2.m1351s(i9)) {
                m10904q(c0312m2.m1348p(i9));
            }
            m10903p(c0312m2.m1333a(C2979m.TextInputLayout_startIconCheckable, true));
        }
        m10906s(c0312m2.m1338f(C2979m.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(C2971e.mtrl_min_touch_target_size)));
        int i10 = C2979m.TextInputLayout_startIconScaleType;
        if (c0312m2.m1351s(i10)) {
            m10909v(C1865u.m10828b(c0312m2.m1343k(i10, -1)));
        }
    }

    /* renamed from: A */
    void m10889A() {
        EditText editText = this.f8956c.f8799h;
        if (editText == null) {
            return;
        }
        C0664b1.m3570K0(this.f8957f, m10897j() ? 0 : C0664b1.m3567J(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C2971e.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* renamed from: a */
    CharSequence m10890a() {
        return this.f8958g;
    }

    /* renamed from: b */
    ColorStateList m10891b() {
        return this.f8957f.getTextColors();
    }

    /* renamed from: c */
    TextView m10892c() {
        return this.f8957f;
    }

    /* renamed from: d */
    CharSequence m10893d() {
        return this.f8959h.getContentDescription();
    }

    /* renamed from: e */
    Drawable m10894e() {
        return this.f8959h.getDrawable();
    }

    /* renamed from: f */
    int m10895f() {
        return this.f8962k;
    }

    /* renamed from: g */
    ImageView.ScaleType m10896g() {
        return this.f8963l;
    }

    /* renamed from: j */
    boolean m10897j() {
        return this.f8959h.getVisibility() == 0;
    }

    /* renamed from: k */
    void m10898k(boolean z5) {
        this.f8965n = z5;
        m10886B();
    }

    /* renamed from: l */
    void m10899l() {
        C1865u.m10830d(this.f8956c, this.f8959h, this.f8960i);
    }

    /* renamed from: m */
    void m10900m(CharSequence charSequence) {
        this.f8958g = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f8957f.setText(charSequence);
        m10886B();
    }

    /* renamed from: n */
    void m10901n(int i6) {
        C0828t.m4282o(this.f8957f, i6);
    }

    /* renamed from: o */
    void m10902o(ColorStateList colorStateList) {
        this.f8957f.setTextColor(colorStateList);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        m10889A();
    }

    /* renamed from: p */
    void m10903p(boolean z5) {
        this.f8959h.setCheckable(z5);
    }

    /* renamed from: q */
    void m10904q(CharSequence charSequence) {
        if (m10893d() != charSequence) {
            this.f8959h.setContentDescription(charSequence);
        }
    }

    /* renamed from: r */
    void m10905r(Drawable drawable) {
        this.f8959h.setImageDrawable(drawable);
        if (drawable != null) {
            C1865u.m10827a(this.f8956c, this.f8959h, this.f8960i, this.f8961j);
            m10912y(true);
            m10899l();
        } else {
            m10912y(false);
            m10907t(null);
            m10908u(null);
            m10904q(null);
        }
    }

    /* renamed from: s */
    void m10906s(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i6 != this.f8962k) {
            this.f8962k = i6;
            C1865u.m10833g(this.f8959h, i6);
        }
    }

    /* renamed from: t */
    void m10907t(View.OnClickListener onClickListener) {
        C1865u.m10834h(this.f8959h, onClickListener, this.f8964m);
    }

    /* renamed from: u */
    void m10908u(View.OnLongClickListener onLongClickListener) {
        this.f8964m = onLongClickListener;
        C1865u.m10835i(this.f8959h, onLongClickListener);
    }

    /* renamed from: v */
    void m10909v(ImageView.ScaleType scaleType) {
        this.f8963l = scaleType;
        C1865u.m10836j(this.f8959h, scaleType);
    }

    /* renamed from: w */
    void m10910w(ColorStateList colorStateList) {
        if (this.f8960i != colorStateList) {
            this.f8960i = colorStateList;
            C1865u.m10827a(this.f8956c, this.f8959h, colorStateList, this.f8961j);
        }
    }

    /* renamed from: x */
    void m10911x(PorterDuff.Mode mode) {
        if (this.f8961j != mode) {
            this.f8961j = mode;
            C1865u.m10827a(this.f8956c, this.f8959h, this.f8960i, mode);
        }
    }

    /* renamed from: y */
    void m10912y(boolean z5) {
        if (m10897j() != z5) {
            this.f8959h.setVisibility(z5 ? 0 : 8);
            m10889A();
            m10886B();
        }
    }

    /* renamed from: z */
    void m10913z(C0634c0 c0634c0) {
        View view;
        if (this.f8957f.getVisibility() == 0) {
            c0634c0.m3472n0(this.f8957f);
            view = this.f8957f;
        } else {
            view = this.f8959h;
        }
        c0634c0.m3432F0(view);
    }
}
