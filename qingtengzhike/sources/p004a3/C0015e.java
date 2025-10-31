package p004a3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.C0517h;
import p088m2.C2979m;

/* renamed from: a3.e */
/* loaded from: classes.dex */
public class C0015e {

    /* renamed from: a */
    public final ColorStateList f127a;

    /* renamed from: b */
    public final ColorStateList f128b;

    /* renamed from: c */
    public final ColorStateList f129c;

    /* renamed from: d */
    public final String f130d;

    /* renamed from: e */
    public final int f131e;

    /* renamed from: f */
    public final int f132f;

    /* renamed from: g */
    public final boolean f133g;

    /* renamed from: h */
    public final float f134h;

    /* renamed from: i */
    public final float f135i;

    /* renamed from: j */
    public final float f136j;

    /* renamed from: k */
    public final boolean f137k;

    /* renamed from: l */
    public final float f138l;

    /* renamed from: m */
    private ColorStateList f139m;

    /* renamed from: n */
    private float f140n;

    /* renamed from: o */
    private final int f141o;

    /* renamed from: p */
    private boolean f142p = false;

    /* renamed from: q */
    private Typeface f143q;

    /* renamed from: a3.e$a */
    class a extends C0517h.e {

        /* renamed from: a */
        final /* synthetic */ AbstractC0017g f144a;

        a(AbstractC0017g abstractC0017g) {
            this.f144a = abstractC0017g;
        }

        @Override // androidx.core.content.res.C0517h.e
        /* renamed from: h */
        public void m3016f(int i6) {
            C0015e.this.f142p = true;
            this.f144a.mo91a(i6);
        }

        @Override // androidx.core.content.res.C0517h.e
        /* renamed from: i */
        public void m3017g(Typeface typeface) {
            C0015e c0015e = C0015e.this;
            c0015e.f143q = Typeface.create(typeface, c0015e.f131e);
            C0015e.this.f142p = true;
            this.f144a.mo92b(C0015e.this.f143q, false);
        }
    }

    /* renamed from: a3.e$b */
    class b extends AbstractC0017g {

        /* renamed from: a */
        final /* synthetic */ Context f146a;

        /* renamed from: b */
        final /* synthetic */ TextPaint f147b;

        /* renamed from: c */
        final /* synthetic */ AbstractC0017g f148c;

        b(Context context, TextPaint textPaint, AbstractC0017g abstractC0017g) {
            this.f146a = context;
            this.f147b = textPaint;
            this.f148c = abstractC0017g;
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: a */
        public void mo91a(int i6) {
            this.f148c.mo91a(i6);
        }

        @Override // p004a3.AbstractC0017g
        /* renamed from: b */
        public void mo92b(Typeface typeface, boolean z5) {
            C0015e.this.m127p(this.f146a, this.f147b, typeface);
            this.f148c.mo92b(typeface, z5);
        }
    }

    public C0015e(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, C2979m.TextAppearance);
        m124l(obtainStyledAttributes.getDimension(C2979m.TextAppearance_android_textSize, 0.0f));
        m123k(C0014d.m102a(context, obtainStyledAttributes, C2979m.TextAppearance_android_textColor));
        this.f127a = C0014d.m102a(context, obtainStyledAttributes, C2979m.TextAppearance_android_textColorHint);
        this.f128b = C0014d.m102a(context, obtainStyledAttributes, C2979m.TextAppearance_android_textColorLink);
        this.f131e = obtainStyledAttributes.getInt(C2979m.TextAppearance_android_textStyle, 0);
        this.f132f = obtainStyledAttributes.getInt(C2979m.TextAppearance_android_typeface, 1);
        int m107f = C0014d.m107f(obtainStyledAttributes, C2979m.TextAppearance_fontFamily, C2979m.TextAppearance_android_fontFamily);
        this.f141o = obtainStyledAttributes.getResourceId(m107f, 0);
        this.f130d = obtainStyledAttributes.getString(m107f);
        this.f133g = obtainStyledAttributes.getBoolean(C2979m.TextAppearance_textAllCaps, false);
        this.f129c = C0014d.m102a(context, obtainStyledAttributes, C2979m.TextAppearance_android_shadowColor);
        this.f134h = obtainStyledAttributes.getFloat(C2979m.TextAppearance_android_shadowDx, 0.0f);
        this.f135i = obtainStyledAttributes.getFloat(C2979m.TextAppearance_android_shadowDy, 0.0f);
        this.f136j = obtainStyledAttributes.getFloat(C2979m.TextAppearance_android_shadowRadius, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i6, C2979m.MaterialTextAppearance);
        int i7 = C2979m.MaterialTextAppearance_android_letterSpacing;
        this.f137k = obtainStyledAttributes2.hasValue(i7);
        this.f138l = obtainStyledAttributes2.getFloat(i7, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    private void m115d() {
        String str;
        if (this.f143q == null && (str = this.f130d) != null) {
            this.f143q = Typeface.create(str, this.f131e);
        }
        if (this.f143q == null) {
            int i6 = this.f132f;
            this.f143q = i6 != 1 ? i6 != 2 ? i6 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f143q = Typeface.create(this.f143q, this.f131e);
        }
    }

    /* renamed from: m */
    private boolean m116m(Context context) {
        if (C0016f.m130a()) {
            return true;
        }
        int i6 = this.f141o;
        return (i6 != 0 ? C0517h.m2997c(context, i6) : null) != null;
    }

    /* renamed from: e */
    public Typeface m117e() {
        m115d();
        return this.f143q;
    }

    /* renamed from: f */
    public Typeface m118f(Context context) {
        if (this.f142p) {
            return this.f143q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface m3001g = C0517h.m3001g(context, this.f141o);
                this.f143q = m3001g;
                if (m3001g != null) {
                    this.f143q = Typeface.create(m3001g, this.f131e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e6) {
                Log.d("TextAppearance", "Error loading font " + this.f130d, e6);
            }
        }
        m115d();
        this.f142p = true;
        return this.f143q;
    }

    /* renamed from: g */
    public void m119g(Context context, AbstractC0017g abstractC0017g) {
        if (m116m(context)) {
            m118f(context);
        } else {
            m115d();
        }
        int i6 = this.f141o;
        if (i6 == 0) {
            this.f142p = true;
        }
        if (this.f142p) {
            abstractC0017g.mo92b(this.f143q, true);
            return;
        }
        try {
            C0517h.m3003i(context, i6, new a(abstractC0017g), null);
        } catch (Resources.NotFoundException unused) {
            this.f142p = true;
            abstractC0017g.mo91a(1);
        } catch (Exception e6) {
            Log.d("TextAppearance", "Error loading font " + this.f130d, e6);
            this.f142p = true;
            abstractC0017g.mo91a(-3);
        }
    }

    /* renamed from: h */
    public void m120h(Context context, TextPaint textPaint, AbstractC0017g abstractC0017g) {
        m127p(context, textPaint, m117e());
        m119g(context, new b(context, textPaint, abstractC0017g));
    }

    /* renamed from: i */
    public ColorStateList m121i() {
        return this.f139m;
    }

    /* renamed from: j */
    public float m122j() {
        return this.f140n;
    }

    /* renamed from: k */
    public void m123k(ColorStateList colorStateList) {
        this.f139m = colorStateList;
    }

    /* renamed from: l */
    public void m124l(float f6) {
        this.f140n = f6;
    }

    /* renamed from: n */
    public void m125n(Context context, TextPaint textPaint, AbstractC0017g abstractC0017g) {
        m126o(context, textPaint, abstractC0017g);
        ColorStateList colorStateList = this.f139m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f6 = this.f136j;
        float f7 = this.f134h;
        float f8 = this.f135i;
        ColorStateList colorStateList2 = this.f129c;
        textPaint.setShadowLayer(f6, f7, f8, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: o */
    public void m126o(Context context, TextPaint textPaint, AbstractC0017g abstractC0017g) {
        if (m116m(context)) {
            m127p(context, textPaint, m118f(context));
        } else {
            m120h(context, textPaint, abstractC0017g);
        }
    }

    /* renamed from: p */
    public void m127p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface m133a = C0020j.m133a(context, typeface);
        if (m133a != null) {
            typeface = m133a;
        }
        textPaint.setTypeface(typeface);
        int i6 = this.f131e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i6 & 1) != 0);
        textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f140n);
        if (this.f137k) {
            textPaint.setLetterSpacing(this.f138l);
        }
    }
}
