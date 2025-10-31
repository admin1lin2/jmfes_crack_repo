package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import com.google.android.material.internal.C1698e0;
import p004a3.C0014d;
import p011b3.C1342a;
import p011b3.C1343b;
import p026d3.C2365h;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2979m;
import p128s2.C3322a;

/* renamed from: com.google.android.material.button.a */
/* loaded from: classes.dex */
class C1584a {

    /* renamed from: u */
    private static final boolean f7334u;

    /* renamed from: v */
    private static final boolean f7335v;

    /* renamed from: a */
    private final MaterialButton f7336a;

    /* renamed from: b */
    private C2370m f7337b;

    /* renamed from: c */
    private int f7338c;

    /* renamed from: d */
    private int f7339d;

    /* renamed from: e */
    private int f7340e;

    /* renamed from: f */
    private int f7341f;

    /* renamed from: g */
    private int f7342g;

    /* renamed from: h */
    private int f7343h;

    /* renamed from: i */
    private PorterDuff.Mode f7344i;

    /* renamed from: j */
    private ColorStateList f7345j;

    /* renamed from: k */
    private ColorStateList f7346k;

    /* renamed from: l */
    private ColorStateList f7347l;

    /* renamed from: m */
    private Drawable f7348m;

    /* renamed from: q */
    private boolean f7352q;

    /* renamed from: s */
    private LayerDrawable f7354s;

    /* renamed from: t */
    private int f7355t;

    /* renamed from: n */
    private boolean f7349n = false;

    /* renamed from: o */
    private boolean f7350o = false;

    /* renamed from: p */
    private boolean f7351p = false;

    /* renamed from: r */
    private boolean f7353r = true;

    static {
        int i6 = Build.VERSION.SDK_INT;
        f7334u = true;
        f7335v = i6 <= 22;
    }

    C1584a(MaterialButton materialButton, C2370m c2370m) {
        this.f7336a = materialButton;
        this.f7337b = c2370m;
    }

    /* renamed from: G */
    private void m8876G(int i6, int i7) {
        int m3567J = C0664b1.m3567J(this.f7336a);
        int paddingTop = this.f7336a.getPaddingTop();
        int m3565I = C0664b1.m3565I(this.f7336a);
        int paddingBottom = this.f7336a.getPaddingBottom();
        int i8 = this.f7340e;
        int i9 = this.f7341f;
        this.f7341f = i7;
        this.f7340e = i6;
        if (!this.f7350o) {
            m8877H();
        }
        C0664b1.m3570K0(this.f7336a, m3567J, (paddingTop + i6) - i8, m3565I, (paddingBottom + i7) - i9);
    }

    /* renamed from: H */
    private void m8877H() {
        this.f7336a.setInternalBackground(m8881a());
        C2365h m8895f = m8895f();
        if (m8895f != null) {
            m8895f.m12782a0(this.f7355t);
            m8895f.setState(this.f7336a.getDrawableState());
        }
    }

    /* renamed from: I */
    private void m8878I(C2370m c2370m) {
        if (f7335v && !this.f7350o) {
            int m3567J = C0664b1.m3567J(this.f7336a);
            int paddingTop = this.f7336a.getPaddingTop();
            int m3565I = C0664b1.m3565I(this.f7336a);
            int paddingBottom = this.f7336a.getPaddingBottom();
            m8877H();
            C0664b1.m3570K0(this.f7336a, m3567J, paddingTop, m3565I, paddingBottom);
            return;
        }
        if (m8895f() != null) {
            m8895f().setShapeAppearanceModel(c2370m);
        }
        if (m8883n() != null) {
            m8883n().setShapeAppearanceModel(c2370m);
        }
        if (m8894e() != null) {
            m8894e().setShapeAppearanceModel(c2370m);
        }
    }

    /* renamed from: K */
    private void m8879K() {
        C2365h m8895f = m8895f();
        C2365h m8883n = m8883n();
        if (m8895f != null) {
            m8895f.m12793k0(this.f7343h, this.f7346k);
            if (m8883n != null) {
                m8883n.m12792j0(this.f7343h, this.f7349n ? C3322a.m16669d(this.f7336a, C2969c.colorSurface) : 0);
            }
        }
    }

    /* renamed from: L */
    private InsetDrawable m8880L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f7338c, this.f7340e, this.f7339d, this.f7341f);
    }

    /* renamed from: a */
    private Drawable m8881a() {
        C2365h c2365h = new C2365h(this.f7337b);
        c2365h.m12776Q(this.f7336a.getContext());
        C0537a.m3111o(c2365h, this.f7345j);
        PorterDuff.Mode mode = this.f7344i;
        if (mode != null) {
            C0537a.m3112p(c2365h, mode);
        }
        c2365h.m12793k0(this.f7343h, this.f7346k);
        C2365h c2365h2 = new C2365h(this.f7337b);
        c2365h2.setTint(0);
        c2365h2.m12792j0(this.f7343h, this.f7349n ? C3322a.m16669d(this.f7336a, C2969c.colorSurface) : 0);
        if (f7334u) {
            C2365h c2365h3 = new C2365h(this.f7337b);
            this.f7348m = c2365h3;
            C0537a.m3110n(c2365h3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C1343b.m7460e(this.f7347l), m8880L(new LayerDrawable(new Drawable[]{c2365h2, c2365h})), this.f7348m);
            this.f7354s = rippleDrawable;
            return rippleDrawable;
        }
        C1342a c1342a = new C1342a(this.f7337b);
        this.f7348m = c1342a;
        C0537a.m3111o(c1342a, C1343b.m7460e(this.f7347l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c2365h2, c2365h, this.f7348m});
        this.f7354s = layerDrawable;
        return m8880L(layerDrawable);
    }

    /* renamed from: g */
    private C2365h m8882g(boolean z5) {
        LayerDrawable layerDrawable = this.f7354s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C2365h) (f7334u ? (LayerDrawable) ((InsetDrawable) this.f7354s.getDrawable(0)).getDrawable() : this.f7354s).getDrawable(!z5 ? 1 : 0);
    }

    /* renamed from: n */
    private C2365h m8883n() {
        return m8882g(true);
    }

    /* renamed from: A */
    void m8884A(boolean z5) {
        this.f7349n = z5;
        m8879K();
    }

    /* renamed from: B */
    void m8885B(ColorStateList colorStateList) {
        if (this.f7346k != colorStateList) {
            this.f7346k = colorStateList;
            m8879K();
        }
    }

    /* renamed from: C */
    void m8886C(int i6) {
        if (this.f7343h != i6) {
            this.f7343h = i6;
            m8879K();
        }
    }

    /* renamed from: D */
    void m8887D(ColorStateList colorStateList) {
        if (this.f7345j != colorStateList) {
            this.f7345j = colorStateList;
            if (m8895f() != null) {
                C0537a.m3111o(m8895f(), this.f7345j);
            }
        }
    }

    /* renamed from: E */
    void m8888E(PorterDuff.Mode mode) {
        if (this.f7344i != mode) {
            this.f7344i = mode;
            if (m8895f() == null || this.f7344i == null) {
                return;
            }
            C0537a.m3112p(m8895f(), this.f7344i);
        }
    }

    /* renamed from: F */
    void m8889F(boolean z5) {
        this.f7353r = z5;
    }

    /* renamed from: J */
    void m8890J(int i6, int i7) {
        Drawable drawable = this.f7348m;
        if (drawable != null) {
            drawable.setBounds(this.f7338c, this.f7340e, i7 - this.f7339d, i6 - this.f7341f);
        }
    }

    /* renamed from: b */
    int m8891b() {
        return this.f7342g;
    }

    /* renamed from: c */
    public int m8892c() {
        return this.f7341f;
    }

    /* renamed from: d */
    public int m8893d() {
        return this.f7340e;
    }

    /* renamed from: e */
    public InterfaceC2373p m8894e() {
        LayerDrawable layerDrawable = this.f7354s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (InterfaceC2373p) (this.f7354s.getNumberOfLayers() > 2 ? this.f7354s.getDrawable(2) : this.f7354s.getDrawable(1));
    }

    /* renamed from: f */
    C2365h m8895f() {
        return m8882g(false);
    }

    /* renamed from: h */
    ColorStateList m8896h() {
        return this.f7347l;
    }

    /* renamed from: i */
    C2370m m8897i() {
        return this.f7337b;
    }

    /* renamed from: j */
    ColorStateList m8898j() {
        return this.f7346k;
    }

    /* renamed from: k */
    int m8899k() {
        return this.f7343h;
    }

    /* renamed from: l */
    ColorStateList m8900l() {
        return this.f7345j;
    }

    /* renamed from: m */
    PorterDuff.Mode m8901m() {
        return this.f7344i;
    }

    /* renamed from: o */
    boolean m8902o() {
        return this.f7350o;
    }

    /* renamed from: p */
    boolean m8903p() {
        return this.f7352q;
    }

    /* renamed from: q */
    boolean m8904q() {
        return this.f7353r;
    }

    /* renamed from: r */
    void m8905r(TypedArray typedArray) {
        this.f7338c = typedArray.getDimensionPixelOffset(C2979m.MaterialButton_android_insetLeft, 0);
        this.f7339d = typedArray.getDimensionPixelOffset(C2979m.MaterialButton_android_insetRight, 0);
        this.f7340e = typedArray.getDimensionPixelOffset(C2979m.MaterialButton_android_insetTop, 0);
        this.f7341f = typedArray.getDimensionPixelOffset(C2979m.MaterialButton_android_insetBottom, 0);
        int i6 = C2979m.MaterialButton_cornerRadius;
        if (typedArray.hasValue(i6)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i6, -1);
            this.f7342g = dimensionPixelSize;
            m8913z(this.f7337b.m12837w(dimensionPixelSize));
            this.f7351p = true;
        }
        this.f7343h = typedArray.getDimensionPixelSize(C2979m.MaterialButton_strokeWidth, 0);
        this.f7344i = C1698e0.m9807o(typedArray.getInt(C2979m.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f7345j = C0014d.m102a(this.f7336a.getContext(), typedArray, C2979m.MaterialButton_backgroundTint);
        this.f7346k = C0014d.m102a(this.f7336a.getContext(), typedArray, C2979m.MaterialButton_strokeColor);
        this.f7347l = C0014d.m102a(this.f7336a.getContext(), typedArray, C2979m.MaterialButton_rippleColor);
        this.f7352q = typedArray.getBoolean(C2979m.MaterialButton_android_checkable, false);
        this.f7355t = typedArray.getDimensionPixelSize(C2979m.MaterialButton_elevation, 0);
        this.f7353r = typedArray.getBoolean(C2979m.MaterialButton_toggleCheckedStateOnClick, true);
        int m3567J = C0664b1.m3567J(this.f7336a);
        int paddingTop = this.f7336a.getPaddingTop();
        int m3565I = C0664b1.m3565I(this.f7336a);
        int paddingBottom = this.f7336a.getPaddingBottom();
        if (typedArray.hasValue(C2979m.MaterialButton_android_background)) {
            m8907t();
        } else {
            m8877H();
        }
        C0664b1.m3570K0(this.f7336a, m3567J + this.f7338c, paddingTop + this.f7340e, m3565I + this.f7339d, paddingBottom + this.f7341f);
    }

    /* renamed from: s */
    void m8906s(int i6) {
        if (m8895f() != null) {
            m8895f().setTint(i6);
        }
    }

    /* renamed from: t */
    void m8907t() {
        this.f7350o = true;
        this.f7336a.setSupportBackgroundTintList(this.f7345j);
        this.f7336a.setSupportBackgroundTintMode(this.f7344i);
    }

    /* renamed from: u */
    void m8908u(boolean z5) {
        this.f7352q = z5;
    }

    /* renamed from: v */
    void m8909v(int i6) {
        if (this.f7351p && this.f7342g == i6) {
            return;
        }
        this.f7342g = i6;
        this.f7351p = true;
        m8913z(this.f7337b.m12837w(i6));
    }

    /* renamed from: w */
    public void m8910w(int i6) {
        m8876G(this.f7340e, i6);
    }

    /* renamed from: x */
    public void m8911x(int i6) {
        m8876G(i6, this.f7341f);
    }

    /* renamed from: y */
    void m8912y(ColorStateList colorStateList) {
        if (this.f7347l != colorStateList) {
            this.f7347l = colorStateList;
            boolean z5 = f7334u;
            if (z5 && (this.f7336a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f7336a.getBackground()).setColor(C1343b.m7460e(colorStateList));
            } else {
                if (z5 || !(this.f7336a.getBackground() instanceof C1342a)) {
                    return;
                }
                ((C1342a) this.f7336a.getBackground()).setTintList(C1343b.m7460e(colorStateList));
            }
        }
    }

    /* renamed from: z */
    void m8913z(C2370m c2370m) {
        this.f7337b = c2370m;
        m8878I(c2370m);
    }
}
