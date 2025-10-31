package com.google.android.material.card;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import p004a3.C0014d;
import p011b3.C1343b;
import p026d3.C2361d;
import p026d3.C2362e;
import p026d3.C2365h;
import p026d3.C2369l;
import p026d3.C2370m;
import p088m2.C2969c;
import p088m2.C2973g;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3008b;
import p128s2.C3322a;
import p164y2.C3488a;

/* renamed from: com.google.android.material.card.c */
/* loaded from: classes.dex */
class C1588c {

    /* renamed from: A */
    private static final Drawable f7365A;

    /* renamed from: z */
    private static final double f7366z = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    private final MaterialCardView f7367a;

    /* renamed from: c */
    private final C2365h f7369c;

    /* renamed from: d */
    private final C2365h f7370d;

    /* renamed from: e */
    private int f7371e;

    /* renamed from: f */
    private int f7372f;

    /* renamed from: g */
    private int f7373g;

    /* renamed from: h */
    private int f7374h;

    /* renamed from: i */
    private Drawable f7375i;

    /* renamed from: j */
    private Drawable f7376j;

    /* renamed from: k */
    private ColorStateList f7377k;

    /* renamed from: l */
    private ColorStateList f7378l;

    /* renamed from: m */
    private C2370m f7379m;

    /* renamed from: n */
    private ColorStateList f7380n;

    /* renamed from: o */
    private Drawable f7381o;

    /* renamed from: p */
    private LayerDrawable f7382p;

    /* renamed from: q */
    private C2365h f7383q;

    /* renamed from: r */
    private C2365h f7384r;

    /* renamed from: t */
    private boolean f7386t;

    /* renamed from: u */
    private ValueAnimator f7387u;

    /* renamed from: v */
    private final TimeInterpolator f7388v;

    /* renamed from: w */
    private final int f7389w;

    /* renamed from: x */
    private final int f7390x;

    /* renamed from: b */
    private final Rect f7368b = new Rect();

    /* renamed from: s */
    private boolean f7385s = false;

    /* renamed from: y */
    private float f7391y = 0.0f;

    /* renamed from: com.google.android.material.card.c$a */
    class a extends InsetDrawable {
        a(Drawable drawable, int i6, int i7, int i8, int i9) {
            super(drawable, i6, i7, i8, i9);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f7365A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C1588c(MaterialCardView materialCardView, AttributeSet attributeSet, int i6, int i7) {
        this.f7367a = materialCardView;
        C2365h c2365h = new C2365h(materialCardView.getContext(), attributeSet, i6, i7);
        this.f7369c = c2365h;
        c2365h.m12776Q(materialCardView.getContext());
        c2365h.m12790h0(-12303292);
        C2370m.b m12836v = c2365h.m12768E().m12836v();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C2979m.CardView, i6, C2978l.CardView);
        int i8 = C2979m.CardView_cardCornerRadius;
        if (obtainStyledAttributes.hasValue(i8)) {
            m12836v.m12864o(obtainStyledAttributes.getDimension(i8, 0.0f));
        }
        this.f7370d = new C2365h();
        m8960Z(m12836v.m12863m());
        this.f7388v = C3488a.m17281g(materialCardView.getContext(), C2969c.motionEasingLinearInterpolator, C3008b.f13144a);
        this.f7389w = C3488a.m17280f(materialCardView.getContext(), C2969c.motionDurationShort2, 300);
        this.f7390x = C3488a.m17280f(materialCardView.getContext(), C2969c.motionDurationShort1, 300);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: D */
    private Drawable m8920D(Drawable drawable) {
        int i6;
        int i7;
        if (this.f7367a.getUseCompatPadding()) {
            i7 = (int) Math.ceil(m8930f());
            i6 = (int) Math.ceil(m8928e());
        } else {
            i6 = 0;
            i7 = 0;
        }
        return new a(drawable, i6, i7, i6, i7);
    }

    /* renamed from: G */
    private boolean m8921G() {
        return (this.f7373g & 80) == 80;
    }

    /* renamed from: H */
    private boolean m8922H() {
        return (this.f7373g & 8388613) == 8388613;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m8923I(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f7376j.setAlpha((int) (255.0f * floatValue));
        this.f7391y = floatValue;
    }

    /* renamed from: c */
    private float m8925c() {
        return Math.max(Math.max(m8926d(this.f7379m.m12831q(), this.f7369c.m12772J()), m8926d(this.f7379m.m12833s(), this.f7369c.m12773K())), Math.max(m8926d(this.f7379m.m12826k(), this.f7369c.m12799t()), m8926d(this.f7379m.m12824i(), this.f7369c.m12798s())));
    }

    /* renamed from: d */
    private float m8926d(C2361d c2361d, float f6) {
        if (c2361d instanceof C2369l) {
            return (float) ((1.0d - f7366z) * f6);
        }
        if (c2361d instanceof C2362e) {
            return f6 / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: d0 */
    private boolean m8927d0() {
        return this.f7367a.getPreventCornerOverlap() && !m8931g();
    }

    /* renamed from: e */
    private float m8928e() {
        return this.f7367a.getMaxCardElevation() + (m8929e0() ? m8925c() : 0.0f);
    }

    /* renamed from: e0 */
    private boolean m8929e0() {
        return this.f7367a.getPreventCornerOverlap() && m8931g() && this.f7367a.getUseCompatPadding();
    }

    /* renamed from: f */
    private float m8930f() {
        return (this.f7367a.getMaxCardElevation() * 1.5f) + (m8929e0() ? m8925c() : 0.0f);
    }

    /* renamed from: g */
    private boolean m8931g() {
        return this.f7369c.m12778T();
    }

    /* renamed from: h */
    private Drawable m8932h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C2365h m8935j = m8935j();
        this.f7383q = m8935j;
        m8935j.m12783b0(this.f7377k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f7383q);
        return stateListDrawable;
    }

    /* renamed from: i */
    private Drawable m8933i() {
        if (!C1343b.f6035a) {
            return m8932h();
        }
        this.f7384r = m8935j();
        return new RippleDrawable(this.f7377k, null, this.f7384r);
    }

    /* renamed from: i0 */
    private void m8934i0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f7367a.getForeground() instanceof InsetDrawable)) {
            this.f7367a.setForeground(m8920D(drawable));
        } else {
            ((InsetDrawable) this.f7367a.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: j */
    private C2365h m8935j() {
        return new C2365h(this.f7379m);
    }

    /* renamed from: k0 */
    private void m8936k0() {
        Drawable drawable;
        if (C1343b.f6035a && (drawable = this.f7381o) != null) {
            ((RippleDrawable) drawable).setColor(this.f7377k);
            return;
        }
        C2365h c2365h = this.f7383q;
        if (c2365h != null) {
            c2365h.m12783b0(this.f7377k);
        }
    }

    /* renamed from: t */
    private Drawable m8937t() {
        if (this.f7381o == null) {
            this.f7381o = m8933i();
        }
        if (this.f7382p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f7381o, this.f7370d, this.f7376j});
            this.f7382p = layerDrawable;
            layerDrawable.setId(2, C2973g.mtrl_card_checked_layer_id);
        }
        return this.f7382p;
    }

    /* renamed from: v */
    private float m8938v() {
        if (this.f7367a.getPreventCornerOverlap() && this.f7367a.getUseCompatPadding()) {
            return (float) ((1.0d - f7366z) * this.f7367a.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: A */
    ColorStateList m8939A() {
        return this.f7380n;
    }

    /* renamed from: B */
    int m8940B() {
        return this.f7374h;
    }

    /* renamed from: C */
    Rect m8941C() {
        return this.f7368b;
    }

    /* renamed from: E */
    boolean m8942E() {
        return this.f7385s;
    }

    /* renamed from: F */
    boolean m8943F() {
        return this.f7386t;
    }

    /* renamed from: J */
    void m8944J(TypedArray typedArray) {
        ColorStateList m102a = C0014d.m102a(this.f7367a.getContext(), typedArray, C2979m.MaterialCardView_strokeColor);
        this.f7380n = m102a;
        if (m102a == null) {
            this.f7380n = ColorStateList.valueOf(-1);
        }
        this.f7374h = typedArray.getDimensionPixelSize(C2979m.MaterialCardView_strokeWidth, 0);
        boolean z5 = typedArray.getBoolean(C2979m.MaterialCardView_android_checkable, false);
        this.f7386t = z5;
        this.f7367a.setLongClickable(z5);
        this.f7378l = C0014d.m102a(this.f7367a.getContext(), typedArray, C2979m.MaterialCardView_checkedIconTint);
        m8952R(C0014d.m106e(this.f7367a.getContext(), typedArray, C2979m.MaterialCardView_checkedIcon));
        m8955U(typedArray.getDimensionPixelSize(C2979m.MaterialCardView_checkedIconSize, 0));
        m8954T(typedArray.getDimensionPixelSize(C2979m.MaterialCardView_checkedIconMargin, 0));
        this.f7373g = typedArray.getInteger(C2979m.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList m102a2 = C0014d.m102a(this.f7367a.getContext(), typedArray, C2979m.MaterialCardView_rippleColor);
        this.f7377k = m102a2;
        if (m102a2 == null) {
            this.f7377k = ColorStateList.valueOf(C3322a.m16669d(this.f7367a, C2969c.colorControlHighlight));
        }
        m8948N(C0014d.m102a(this.f7367a.getContext(), typedArray, C2979m.MaterialCardView_cardForegroundColor));
        m8936k0();
        m8967h0();
        m8971l0();
        this.f7367a.setBackgroundInternal(m8920D(this.f7369c));
        Drawable m8937t = this.f7367a.isClickable() ? m8937t() : this.f7370d;
        this.f7375i = m8937t;
        this.f7367a.setForeground(m8920D(m8937t));
    }

    /* renamed from: K */
    void m8945K(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        if (this.f7382p != null) {
            if (this.f7367a.getUseCompatPadding()) {
                i8 = (int) Math.ceil(m8930f() * 2.0f);
                i9 = (int) Math.ceil(m8928e() * 2.0f);
            } else {
                i8 = 0;
                i9 = 0;
            }
            int i12 = m8922H() ? ((i6 - this.f7371e) - this.f7372f) - i9 : this.f7371e;
            int i13 = m8921G() ? this.f7371e : ((i7 - this.f7371e) - this.f7372f) - i8;
            int i14 = m8922H() ? this.f7371e : ((i6 - this.f7371e) - this.f7372f) - i9;
            int i15 = m8921G() ? ((i7 - this.f7371e) - this.f7372f) - i8 : this.f7371e;
            if (C0664b1.m3557E(this.f7367a) == 1) {
                i11 = i14;
                i10 = i12;
            } else {
                i10 = i14;
                i11 = i12;
            }
            this.f7382p.setLayerInset(2, i11, i15, i10, i13);
        }
    }

    /* renamed from: L */
    void m8946L(boolean z5) {
        this.f7385s = z5;
    }

    /* renamed from: M */
    void m8947M(ColorStateList colorStateList) {
        this.f7369c.m12783b0(colorStateList);
    }

    /* renamed from: N */
    void m8948N(ColorStateList colorStateList) {
        C2365h c2365h = this.f7370d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c2365h.m12783b0(colorStateList);
    }

    /* renamed from: O */
    void m8949O(boolean z5) {
        this.f7386t = z5;
    }

    /* renamed from: P */
    public void m8950P(boolean z5) {
        m8951Q(z5, false);
    }

    /* renamed from: Q */
    public void m8951Q(boolean z5, boolean z6) {
        Drawable drawable = this.f7376j;
        if (drawable != null) {
            if (z6) {
                m8962b(z5);
            } else {
                drawable.setAlpha(z5 ? 255 : 0);
                this.f7391y = z5 ? 1.0f : 0.0f;
            }
        }
    }

    /* renamed from: R */
    void m8952R(Drawable drawable) {
        if (drawable != null) {
            Drawable mutate = C0537a.m3114r(drawable).mutate();
            this.f7376j = mutate;
            C0537a.m3111o(mutate, this.f7378l);
            m8950P(this.f7367a.isChecked());
        } else {
            this.f7376j = f7365A;
        }
        LayerDrawable layerDrawable = this.f7382p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(C2973g.mtrl_card_checked_layer_id, this.f7376j);
        }
    }

    /* renamed from: S */
    void m8953S(int i6) {
        this.f7373g = i6;
        m8945K(this.f7367a.getMeasuredWidth(), this.f7367a.getMeasuredHeight());
    }

    /* renamed from: T */
    void m8954T(int i6) {
        this.f7371e = i6;
    }

    /* renamed from: U */
    void m8955U(int i6) {
        this.f7372f = i6;
    }

    /* renamed from: V */
    void m8956V(ColorStateList colorStateList) {
        this.f7378l = colorStateList;
        Drawable drawable = this.f7376j;
        if (drawable != null) {
            C0537a.m3111o(drawable, colorStateList);
        }
    }

    /* renamed from: W */
    void m8957W(float f6) {
        m8960Z(this.f7379m.m12837w(f6));
        this.f7375i.invalidateSelf();
        if (m8929e0() || m8927d0()) {
            m8966g0();
        }
        if (m8929e0()) {
            m8968j0();
        }
    }

    /* renamed from: X */
    void m8958X(float f6) {
        this.f7369c.m12784c0(f6);
        C2365h c2365h = this.f7370d;
        if (c2365h != null) {
            c2365h.m12784c0(f6);
        }
        C2365h c2365h2 = this.f7384r;
        if (c2365h2 != null) {
            c2365h2.m12784c0(f6);
        }
    }

    /* renamed from: Y */
    void m8959Y(ColorStateList colorStateList) {
        this.f7377k = colorStateList;
        m8936k0();
    }

    /* renamed from: Z */
    void m8960Z(C2370m c2370m) {
        this.f7379m = c2370m;
        this.f7369c.setShapeAppearanceModel(c2370m);
        this.f7369c.m12788g0(!r0.m12778T());
        C2365h c2365h = this.f7370d;
        if (c2365h != null) {
            c2365h.setShapeAppearanceModel(c2370m);
        }
        C2365h c2365h2 = this.f7384r;
        if (c2365h2 != null) {
            c2365h2.setShapeAppearanceModel(c2370m);
        }
        C2365h c2365h3 = this.f7383q;
        if (c2365h3 != null) {
            c2365h3.setShapeAppearanceModel(c2370m);
        }
    }

    /* renamed from: a0 */
    void m8961a0(ColorStateList colorStateList) {
        if (this.f7380n == colorStateList) {
            return;
        }
        this.f7380n = colorStateList;
        m8971l0();
    }

    /* renamed from: b */
    public void m8962b(boolean z5) {
        float f6 = z5 ? 1.0f : 0.0f;
        float f7 = z5 ? 1.0f - this.f7391y : this.f7391y;
        ValueAnimator valueAnimator = this.f7387u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f7387u = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f7391y, f6);
        this.f7387u = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.card.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C1588c.this.m8923I(valueAnimator2);
            }
        });
        this.f7387u.setInterpolator(this.f7388v);
        this.f7387u.setDuration((long) ((z5 ? this.f7389w : this.f7390x) * f7));
        this.f7387u.start();
    }

    /* renamed from: b0 */
    void m8963b0(int i6) {
        if (i6 == this.f7374h) {
            return;
        }
        this.f7374h = i6;
        m8971l0();
    }

    /* renamed from: c0 */
    void m8964c0(int i6, int i7, int i8, int i9) {
        this.f7368b.set(i6, i7, i8, i9);
        m8966g0();
    }

    /* renamed from: f0 */
    void m8965f0() {
        Drawable drawable = this.f7375i;
        Drawable m8937t = this.f7367a.isClickable() ? m8937t() : this.f7370d;
        this.f7375i = m8937t;
        if (drawable != m8937t) {
            m8934i0(m8937t);
        }
    }

    /* renamed from: g0 */
    void m8966g0() {
        int m8925c = (int) ((m8927d0() || m8929e0() ? m8925c() : 0.0f) - m8938v());
        MaterialCardView materialCardView = this.f7367a;
        Rect rect = this.f7368b;
        materialCardView.m8918j(rect.left + m8925c, rect.top + m8925c, rect.right + m8925c, rect.bottom + m8925c);
    }

    /* renamed from: h0 */
    void m8967h0() {
        this.f7369c.m12782a0(this.f7367a.getCardElevation());
    }

    /* renamed from: j0 */
    void m8968j0() {
        if (!m8942E()) {
            this.f7367a.setBackgroundInternal(m8920D(this.f7369c));
        }
        this.f7367a.setForeground(m8920D(this.f7375i));
    }

    /* renamed from: k */
    void m8969k() {
        Drawable drawable = this.f7381o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i6 = bounds.bottom;
            this.f7381o.setBounds(bounds.left, bounds.top, bounds.right, i6 - 1);
            this.f7381o.setBounds(bounds.left, bounds.top, bounds.right, i6);
        }
    }

    /* renamed from: l */
    C2365h m8970l() {
        return this.f7369c;
    }

    /* renamed from: l0 */
    void m8971l0() {
        this.f7370d.m12793k0(this.f7374h, this.f7380n);
    }

    /* renamed from: m */
    ColorStateList m8972m() {
        return this.f7369c.m12802x();
    }

    /* renamed from: n */
    ColorStateList m8973n() {
        return this.f7370d.m12802x();
    }

    /* renamed from: o */
    Drawable m8974o() {
        return this.f7376j;
    }

    /* renamed from: p */
    int m8975p() {
        return this.f7373g;
    }

    /* renamed from: q */
    int m8976q() {
        return this.f7371e;
    }

    /* renamed from: r */
    int m8977r() {
        return this.f7372f;
    }

    /* renamed from: s */
    ColorStateList m8978s() {
        return this.f7378l;
    }

    /* renamed from: u */
    float m8979u() {
        return this.f7369c.m12772J();
    }

    /* renamed from: w */
    float m8980w() {
        return this.f7369c.m12803y();
    }

    /* renamed from: x */
    ColorStateList m8981x() {
        return this.f7377k;
    }

    /* renamed from: y */
    C2370m m8982y() {
        return this.f7379m;
    }

    /* renamed from: z */
    int m8983z() {
        ColorStateList colorStateList = this.f7380n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
