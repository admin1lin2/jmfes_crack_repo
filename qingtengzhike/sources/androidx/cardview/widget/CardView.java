package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p064j.C2581a;
import p064j.C2582b;
import p064j.C2583c;
import p064j.C2584d;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: l */
    private static final int[] f1587l = {R.attr.colorBackground};

    /* renamed from: m */
    private static final InterfaceC0366c f1588m;

    /* renamed from: c */
    private boolean f1589c;

    /* renamed from: f */
    private boolean f1590f;

    /* renamed from: g */
    int f1591g;

    /* renamed from: h */
    int f1592h;

    /* renamed from: i */
    final Rect f1593i;

    /* renamed from: j */
    final Rect f1594j;

    /* renamed from: k */
    private final InterfaceC0365b f1595k;

    /* renamed from: androidx.cardview.widget.CardView$a */
    class C0363a implements InterfaceC0365b {

        /* renamed from: a */
        private Drawable f1596a;

        C0363a() {
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: a */
        public void mo1524a(int i6, int i7, int i8, int i9) {
            CardView.this.f1594j.set(i6, i7, i8, i9);
            CardView cardView = CardView.this;
            Rect rect = cardView.f1593i;
            CardView.super.setPadding(i6 + rect.left, i7 + rect.top, i8 + rect.right, i9 + rect.bottom);
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: b */
        public View mo1525b() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: c */
        public void mo1526c(Drawable drawable) {
            this.f1596a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: d */
        public boolean mo1527d() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: e */
        public boolean mo1528e() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.InterfaceC0365b
        /* renamed from: f */
        public Drawable mo1529f() {
            return this.f1596a;
        }
    }

    static {
        C0364a c0364a = new C0364a();
        f1588m = c0364a;
        c0364a.mo1537g();
    }

    public CardView(Context context) {
        this(context, null);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2581a.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Resources resources;
        int i7;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f1593i = rect;
        this.f1594j = new Rect();
        C0363a c0363a = new C0363a();
        this.f1595k = c0363a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2584d.CardView, i6, C2583c.CardView);
        int i8 = C2584d.CardView_cardBackgroundColor;
        if (obtainStyledAttributes.hasValue(i8)) {
            valueOf = obtainStyledAttributes.getColorStateList(i8);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1587l);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i7 = C2582b.cardview_light_background;
            } else {
                resources = getResources();
                i7 = C2582b.cardview_dark_background;
            }
            valueOf = ColorStateList.valueOf(resources.getColor(i7));
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(C2584d.CardView_cardCornerRadius, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(C2584d.CardView_cardElevation, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(C2584d.CardView_cardMaxElevation, 0.0f);
        this.f1589c = obtainStyledAttributes.getBoolean(C2584d.CardView_cardUseCompatPadding, false);
        this.f1590f = obtainStyledAttributes.getBoolean(C2584d.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_contentPadding, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_contentPaddingBottom, dimensionPixelSize);
        float f6 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1591g = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_android_minWidth, 0);
        this.f1592h = obtainStyledAttributes.getDimensionPixelSize(C2584d.CardView_android_minHeight, 0);
        obtainStyledAttributes.recycle();
        f1588m.mo1533c(c0363a, context, colorStateList, dimension, dimension2, f6);
    }

    public ColorStateList getCardBackgroundColor() {
        return f1588m.mo1532b(this.f1595k);
    }

    public float getCardElevation() {
        return f1588m.mo1535e(this.f1595k);
    }

    public int getContentPaddingBottom() {
        return this.f1593i.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f1593i.left;
    }

    public int getContentPaddingRight() {
        return this.f1593i.right;
    }

    public int getContentPaddingTop() {
        return this.f1593i.top;
    }

    public float getMaxCardElevation() {
        return f1588m.mo1531a(this.f1595k);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1590f;
    }

    public float getRadius() {
        return f1588m.mo1538h(this.f1595k);
    }

    public boolean getUseCompatPadding() {
        return this.f1589c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (!(f1588m instanceof C0364a)) {
            int mode = View.MeasureSpec.getMode(i6);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i6 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo1540j(this.f1595k)), View.MeasureSpec.getSize(i6)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i7);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i7 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.mo1539i(this.f1595k)), View.MeasureSpec.getSize(i7)), mode2);
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCardBackgroundColor(int i6) {
        f1588m.mo1544n(this.f1595k, ColorStateList.valueOf(i6));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f1588m.mo1544n(this.f1595k, colorStateList);
    }

    public void setCardElevation(float f6) {
        f1588m.mo1542l(this.f1595k, f6);
    }

    public void setContentPadding(int i6, int i7, int i8, int i9) {
        this.f1593i.set(i6, i7, i8, i9);
        f1588m.mo1536f(this.f1595k);
    }

    public void setMaxCardElevation(float f6) {
        f1588m.mo1545o(this.f1595k, f6);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i6) {
        this.f1592h = i6;
        super.setMinimumHeight(i6);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i6) {
        this.f1591g = i6;
        super.setMinimumWidth(i6);
    }

    @Override // android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i6, int i7, int i8, int i9) {
    }

    public void setPreventCornerOverlap(boolean z5) {
        if (z5 != this.f1590f) {
            this.f1590f = z5;
            f1588m.mo1543m(this.f1595k);
        }
    }

    public void setRadius(float f6) {
        f1588m.mo1534d(this.f1595k, f6);
    }

    public void setUseCompatPadding(boolean z5) {
        if (this.f1589c != z5) {
            this.f1589c = z5;
            f1588m.mo1541k(this.f1595k);
        }
    }
}
