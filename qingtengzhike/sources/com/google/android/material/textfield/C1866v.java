package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.C0664b1;
import androidx.core.widget.C0828t;
import java.util.ArrayList;
import java.util.List;
import p004a3.C0014d;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2973g;
import p095n2.C3008b;
import p095n2.C3009c;
import p164y2.C3488a;

/* renamed from: com.google.android.material.textfield.v */
/* loaded from: classes.dex */
final class C1866v {

    /* renamed from: A */
    private ColorStateList f8918A;

    /* renamed from: B */
    private Typeface f8919B;

    /* renamed from: a */
    private final int f8920a;

    /* renamed from: b */
    private final int f8921b;

    /* renamed from: c */
    private final int f8922c;

    /* renamed from: d */
    private final TimeInterpolator f8923d;

    /* renamed from: e */
    private final TimeInterpolator f8924e;

    /* renamed from: f */
    private final TimeInterpolator f8925f;

    /* renamed from: g */
    private final Context f8926g;

    /* renamed from: h */
    private final TextInputLayout f8927h;

    /* renamed from: i */
    private LinearLayout f8928i;

    /* renamed from: j */
    private int f8929j;

    /* renamed from: k */
    private FrameLayout f8930k;

    /* renamed from: l */
    private Animator f8931l;

    /* renamed from: m */
    private final float f8932m;

    /* renamed from: n */
    private int f8933n;

    /* renamed from: o */
    private int f8934o;

    /* renamed from: p */
    private CharSequence f8935p;

    /* renamed from: q */
    private boolean f8936q;

    /* renamed from: r */
    private TextView f8937r;

    /* renamed from: s */
    private CharSequence f8938s;

    /* renamed from: t */
    private int f8939t;

    /* renamed from: u */
    private int f8940u;

    /* renamed from: v */
    private ColorStateList f8941v;

    /* renamed from: w */
    private CharSequence f8942w;

    /* renamed from: x */
    private boolean f8943x;

    /* renamed from: y */
    private TextView f8944y;

    /* renamed from: z */
    private int f8945z;

    /* renamed from: com.google.android.material.textfield.v$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ int f8946a;

        /* renamed from: b */
        final /* synthetic */ TextView f8947b;

        /* renamed from: c */
        final /* synthetic */ int f8948c;

        /* renamed from: d */
        final /* synthetic */ TextView f8949d;

        a(int i6, TextView textView, int i7, TextView textView2) {
            this.f8946a = i6;
            this.f8947b = textView;
            this.f8948c = i7;
            this.f8949d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1866v.this.f8933n = this.f8946a;
            C1866v.this.f8931l = null;
            TextView textView = this.f8947b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f8948c == 1 && C1866v.this.f8937r != null) {
                    C1866v.this.f8937r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f8949d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f8949d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f8949d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f8949d.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.v$b */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C1866v.this.f8927h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C1866v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f8926g = context;
        this.f8927h = textInputLayout;
        this.f8932m = context.getResources().getDimensionPixelSize(C2971e.design_textinput_caption_translate_y);
        int i6 = C2969c.motionDurationShort4;
        this.f8920a = C3488a.m17280f(context, i6, 217);
        this.f8921b = C3488a.m17280f(context, C2969c.motionDurationMedium4, 167);
        this.f8922c = C3488a.m17280f(context, i6, 167);
        int i7 = C2969c.motionEasingEmphasizedDecelerateInterpolator;
        this.f8923d = C3488a.m17281g(context, i7, C3008b.f13147d);
        TimeInterpolator timeInterpolator = C3008b.f13144a;
        this.f8924e = C3488a.m17281g(context, i7, timeInterpolator);
        this.f8925f = C3488a.m17281g(context, C2969c.motionEasingLinearInterpolator, timeInterpolator);
    }

    /* renamed from: D */
    private void m10837D(int i6, int i7) {
        TextView m10850m;
        TextView m10850m2;
        if (i6 == i7) {
            return;
        }
        if (i7 != 0 && (m10850m2 = m10850m(i7)) != null) {
            m10850m2.setVisibility(0);
            m10850m2.setAlpha(1.0f);
        }
        if (i6 != 0 && (m10850m = m10850m(i6)) != null) {
            m10850m.setVisibility(4);
            if (i6 == 1) {
                m10850m.setText((CharSequence) null);
            }
        }
        this.f8933n = i7;
    }

    /* renamed from: M */
    private void m10838M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: O */
    private void m10839O(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: P */
    private boolean m10840P(TextView textView, CharSequence charSequence) {
        return C0664b1.m3595Y(this.f8927h) && this.f8927h.isEnabled() && !(this.f8934o == this.f8933n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    /* renamed from: S */
    private void m10841S(int i6, int i7, boolean z5) {
        if (i6 == i7) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f8931l = animatorSet;
            ArrayList arrayList = new ArrayList();
            m10847i(arrayList, this.f8943x, this.f8944y, 2, i6, i7);
            m10847i(arrayList, this.f8936q, this.f8937r, 1, i6, i7);
            C3009c.m15247a(animatorSet, arrayList);
            animatorSet.addListener(new a(i7, m10850m(i6), i6, m10850m(i7)));
            animatorSet.start();
        } else {
            m10837D(i6, i7);
        }
        this.f8927h.m10665m0();
        this.f8927h.m10667q0(z5);
        this.f8927h.m10668w0();
    }

    /* renamed from: g */
    private boolean m10846g() {
        return (this.f8928i == null || this.f8927h.getEditText() == null) ? false : true;
    }

    /* renamed from: i */
    private void m10847i(List<Animator> list, boolean z5, TextView textView, int i6, int i7, int i8) {
        if (textView == null || !z5) {
            return;
        }
        boolean z6 = false;
        if (i6 == i8 || i6 == i7) {
            ObjectAnimator m10848j = m10848j(textView, i8 == i6);
            if (i6 == i8 && i7 != 0) {
                z6 = true;
            }
            if (z6) {
                m10848j.setStartDelay(this.f8922c);
            }
            list.add(m10848j);
            if (i8 != i6 || i7 == 0) {
                return;
            }
            ObjectAnimator m10849k = m10849k(textView);
            m10849k.setStartDelay(this.f8922c);
            list.add(m10849k);
        }
    }

    /* renamed from: j */
    private ObjectAnimator m10848j(TextView textView, boolean z5) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z5 ? 1.0f : 0.0f);
        ofFloat.setDuration(z5 ? this.f8921b : this.f8922c);
        ofFloat.setInterpolator(z5 ? this.f8924e : this.f8925f);
        return ofFloat;
    }

    /* renamed from: k */
    private ObjectAnimator m10849k(TextView textView) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f8932m, 0.0f);
        ofFloat.setDuration(this.f8920a);
        ofFloat.setInterpolator(this.f8923d);
        return ofFloat;
    }

    /* renamed from: m */
    private TextView m10850m(int i6) {
        if (i6 == 1) {
            return this.f8937r;
        }
        if (i6 != 2) {
            return null;
        }
        return this.f8944y;
    }

    /* renamed from: v */
    private int m10851v(boolean z5, int i6, int i7) {
        return z5 ? this.f8926g.getResources().getDimensionPixelSize(i6) : i7;
    }

    /* renamed from: y */
    private boolean m10852y(int i6) {
        return (i6 != 1 || this.f8937r == null || TextUtils.isEmpty(this.f8935p)) ? false : true;
    }

    /* renamed from: A */
    boolean m10853A() {
        return this.f8936q;
    }

    /* renamed from: B */
    boolean m10854B() {
        return this.f8943x;
    }

    /* renamed from: C */
    void m10855C(TextView textView, int i6) {
        ViewGroup viewGroup;
        if (this.f8928i == null) {
            return;
        }
        if (!m10881z(i6) || (viewGroup = this.f8930k) == null) {
            viewGroup = this.f8928i;
        }
        viewGroup.removeView(textView);
        int i7 = this.f8929j - 1;
        this.f8929j = i7;
        m10839O(this.f8928i, i7);
    }

    /* renamed from: E */
    void m10856E(int i6) {
        this.f8939t = i6;
        TextView textView = this.f8937r;
        if (textView != null) {
            C0664b1.m3642w0(textView, i6);
        }
    }

    /* renamed from: F */
    void m10857F(CharSequence charSequence) {
        this.f8938s = charSequence;
        TextView textView = this.f8937r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* renamed from: G */
    void m10858G(boolean z5) {
        if (this.f8936q == z5) {
            return;
        }
        m10869h();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f8926g);
            this.f8937r = appCompatTextView;
            appCompatTextView.setId(C2973g.textinput_error);
            this.f8937r.setTextAlignment(5);
            Typeface typeface = this.f8919B;
            if (typeface != null) {
                this.f8937r.setTypeface(typeface);
            }
            m10859H(this.f8940u);
            m10860I(this.f8941v);
            m10857F(this.f8938s);
            m10856E(this.f8939t);
            this.f8937r.setVisibility(4);
            m10867e(this.f8937r, 0);
        } else {
            m10879w();
            m10855C(this.f8937r, 0);
            this.f8937r = null;
            this.f8927h.m10665m0();
            this.f8927h.m10668w0();
        }
        this.f8936q = z5;
    }

    /* renamed from: H */
    void m10859H(int i6) {
        this.f8940u = i6;
        TextView textView = this.f8937r;
        if (textView != null) {
            this.f8927h.m10659Z(textView, i6);
        }
    }

    /* renamed from: I */
    void m10860I(ColorStateList colorStateList) {
        this.f8941v = colorStateList;
        TextView textView = this.f8937r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: J */
    void m10861J(int i6) {
        this.f8945z = i6;
        TextView textView = this.f8944y;
        if (textView != null) {
            C0828t.m4282o(textView, i6);
        }
    }

    /* renamed from: K */
    void m10862K(boolean z5) {
        if (this.f8943x == z5) {
            return;
        }
        m10869h();
        if (z5) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f8926g);
            this.f8944y = appCompatTextView;
            appCompatTextView.setId(C2973g.textinput_helper_text);
            this.f8944y.setTextAlignment(5);
            Typeface typeface = this.f8919B;
            if (typeface != null) {
                this.f8944y.setTypeface(typeface);
            }
            this.f8944y.setVisibility(4);
            C0664b1.m3642w0(this.f8944y, 1);
            m10861J(this.f8945z);
            m10863L(this.f8918A);
            m10867e(this.f8944y, 1);
            this.f8944y.setAccessibilityDelegate(new b());
        } else {
            m10880x();
            m10855C(this.f8944y, 1);
            this.f8944y = null;
            this.f8927h.m10665m0();
            this.f8927h.m10668w0();
        }
        this.f8943x = z5;
    }

    /* renamed from: L */
    void m10863L(ColorStateList colorStateList) {
        this.f8918A = colorStateList;
        TextView textView = this.f8944y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: N */
    void m10864N(Typeface typeface) {
        if (typeface != this.f8919B) {
            this.f8919B = typeface;
            m10838M(this.f8937r, typeface);
            m10838M(this.f8944y, typeface);
        }
    }

    /* renamed from: Q */
    void m10865Q(CharSequence charSequence) {
        m10869h();
        this.f8935p = charSequence;
        this.f8937r.setText(charSequence);
        int i6 = this.f8933n;
        if (i6 != 1) {
            this.f8934o = 1;
        }
        m10841S(i6, this.f8934o, m10840P(this.f8937r, charSequence));
    }

    /* renamed from: R */
    void m10866R(CharSequence charSequence) {
        m10869h();
        this.f8942w = charSequence;
        this.f8944y.setText(charSequence);
        int i6 = this.f8933n;
        if (i6 != 2) {
            this.f8934o = 2;
        }
        m10841S(i6, this.f8934o, m10840P(this.f8944y, charSequence));
    }

    /* renamed from: e */
    void m10867e(TextView textView, int i6) {
        if (this.f8928i == null && this.f8930k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f8926g);
            this.f8928i = linearLayout;
            linearLayout.setOrientation(0);
            this.f8927h.addView(this.f8928i, -1, -2);
            this.f8930k = new FrameLayout(this.f8926g);
            this.f8928i.addView(this.f8930k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f8927h.getEditText() != null) {
                m10868f();
            }
        }
        if (m10881z(i6)) {
            this.f8930k.setVisibility(0);
            this.f8930k.addView(textView);
        } else {
            this.f8928i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f8928i.setVisibility(0);
        this.f8929j++;
    }

    /* renamed from: f */
    void m10868f() {
        if (m10846g()) {
            EditText editText = this.f8927h.getEditText();
            boolean m110i = C0014d.m110i(this.f8926g);
            LinearLayout linearLayout = this.f8928i;
            int i6 = C2971e.material_helper_text_font_1_3_padding_horizontal;
            C0664b1.m3570K0(linearLayout, m10851v(m110i, i6, C0664b1.m3567J(editText)), m10851v(m110i, C2971e.material_helper_text_font_1_3_padding_top, this.f8926g.getResources().getDimensionPixelSize(C2971e.material_helper_text_default_padding_top)), m10851v(m110i, i6, C0664b1.m3565I(editText)), 0);
        }
    }

    /* renamed from: h */
    void m10869h() {
        Animator animator = this.f8931l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: l */
    boolean m10870l() {
        return m10852y(this.f8934o);
    }

    /* renamed from: n */
    int m10871n() {
        return this.f8939t;
    }

    /* renamed from: o */
    CharSequence m10872o() {
        return this.f8938s;
    }

    /* renamed from: p */
    CharSequence m10873p() {
        return this.f8935p;
    }

    /* renamed from: q */
    int m10874q() {
        TextView textView = this.f8937r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: r */
    ColorStateList m10875r() {
        TextView textView = this.f8937r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* renamed from: s */
    CharSequence m10876s() {
        return this.f8942w;
    }

    /* renamed from: t */
    View m10877t() {
        return this.f8944y;
    }

    /* renamed from: u */
    int m10878u() {
        TextView textView = this.f8944y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: w */
    void m10879w() {
        this.f8935p = null;
        m10869h();
        if (this.f8933n == 1) {
            this.f8934o = (!this.f8943x || TextUtils.isEmpty(this.f8942w)) ? 0 : 2;
        }
        m10841S(this.f8933n, this.f8934o, m10840P(this.f8937r, ""));
    }

    /* renamed from: x */
    void m10880x() {
        m10869h();
        int i6 = this.f8933n;
        if (i6 == 2) {
            this.f8934o = 0;
        }
        m10841S(i6, this.f8934o, m10840P(this.f8944y, ""));
    }

    /* renamed from: z */
    boolean m10881z(int i6) {
        return i6 == 0 || i6 == 1;
    }
}
