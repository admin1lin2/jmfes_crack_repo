package p047g3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.C0525a;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.internal.C1717x;
import p004a3.C0014d;
import p004a3.C0015e;
import p026d3.C2363f;
import p026d3.C2364g;
import p026d3.C2365h;
import p026d3.C2367j;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3008b;
import p128s2.C3322a;

/* renamed from: g3.a */
/* loaded from: classes.dex */
public class C2476a extends C2365h implements C1717x.b {

    /* renamed from: U */
    private static final int f11868U = C2978l.Widget_MaterialComponents_Tooltip;

    /* renamed from: V */
    private static final int f11869V = C2969c.tooltipStyle;

    /* renamed from: D */
    private CharSequence f11870D;

    /* renamed from: E */
    private final Context f11871E;

    /* renamed from: F */
    private final Paint.FontMetrics f11872F;

    /* renamed from: G */
    private final C1717x f11873G;

    /* renamed from: H */
    private final View.OnLayoutChangeListener f11874H;

    /* renamed from: I */
    private final Rect f11875I;

    /* renamed from: J */
    private int f11876J;

    /* renamed from: K */
    private int f11877K;

    /* renamed from: L */
    private int f11878L;

    /* renamed from: M */
    private int f11879M;

    /* renamed from: N */
    private int f11880N;

    /* renamed from: O */
    private int f11881O;

    /* renamed from: P */
    private float f11882P;

    /* renamed from: Q */
    private float f11883Q;

    /* renamed from: R */
    private final float f11884R;

    /* renamed from: S */
    private float f11885S;

    /* renamed from: T */
    private float f11886T;

    /* renamed from: g3.a$a */
    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            C2476a.this.m13324E0(view);
        }
    }

    private C2476a(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f11872F = new Paint.FontMetrics();
        C1717x c1717x = new C1717x(this);
        this.f11873G = c1717x;
        this.f11874H = new a();
        this.f11875I = new Rect();
        this.f11882P = 1.0f;
        this.f11883Q = 1.0f;
        this.f11884R = 0.5f;
        this.f11885S = 0.5f;
        this.f11886T = 1.0f;
        this.f11871E = context;
        c1717x.m9897e().density = context.getResources().getDisplayMetrics().density;
        c1717x.m9897e().setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E0 */
    public void m13324E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f11881O = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f11875I);
    }

    /* renamed from: r0 */
    private float m13326r0() {
        int i6;
        if (((this.f11875I.right - getBounds().right) - this.f11881O) - this.f11879M < 0) {
            i6 = ((this.f11875I.right - getBounds().right) - this.f11881O) - this.f11879M;
        } else {
            if (((this.f11875I.left - getBounds().left) - this.f11881O) + this.f11879M <= 0) {
                return 0.0f;
            }
            i6 = ((this.f11875I.left - getBounds().left) - this.f11881O) + this.f11879M;
        }
        return i6;
    }

    /* renamed from: s0 */
    private float m13327s0() {
        this.f11873G.m9897e().getFontMetrics(this.f11872F);
        Paint.FontMetrics fontMetrics = this.f11872F;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: t0 */
    private float m13328t0(Rect rect) {
        return rect.centerY() - m13327s0();
    }

    /* renamed from: u0 */
    public static C2476a m13329u0(Context context, AttributeSet attributeSet, int i6, int i7) {
        C2476a c2476a = new C2476a(context, attributeSet, i6, i7);
        c2476a.m13333z0(attributeSet, i6, i7);
        return c2476a;
    }

    /* renamed from: v0 */
    private C2363f m13330v0() {
        float f6 = -m13326r0();
        float width = ((float) (getBounds().width() - (this.f11880N * Math.sqrt(2.0d)))) / 2.0f;
        return new C2367j(new C2364g(this.f11880N), Math.min(Math.max(f6, -width), width));
    }

    /* renamed from: x0 */
    private void m13331x0(Canvas canvas) {
        if (this.f11870D == null) {
            return;
        }
        int m13328t0 = (int) m13328t0(getBounds());
        if (this.f11873G.m9896d() != null) {
            this.f11873G.m9897e().drawableState = getState();
            this.f11873G.m9902j(this.f11871E);
            this.f11873G.m9897e().setAlpha((int) (this.f11886T * 255.0f));
        }
        CharSequence charSequence = this.f11870D;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), m13328t0, this.f11873G.m9897e());
    }

    /* renamed from: y0 */
    private float m13332y0() {
        CharSequence charSequence = this.f11870D;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f11873G.m9898f(charSequence.toString());
    }

    /* renamed from: z0 */
    private void m13333z0(AttributeSet attributeSet, int i6, int i7) {
        TypedArray m9678i = C1690a0.m9678i(this.f11871E, attributeSet, C2979m.Tooltip, i6, i7, new int[0]);
        this.f11880N = this.f11871E.getResources().getDimensionPixelSize(C2971e.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(m12768E().m12836v().m12868s(m13330v0()).m12863m());
        m13336C0(m9678i.getText(C2979m.Tooltip_android_text));
        C0015e m108g = C0014d.m108g(this.f11871E, m9678i, C2979m.Tooltip_android_textAppearance);
        if (m108g != null) {
            int i8 = C2979m.Tooltip_android_textColor;
            if (m9678i.hasValue(i8)) {
                m108g.m123k(C0014d.m102a(this.f11871E, m9678i, i8));
            }
        }
        m13337D0(m108g);
        m12783b0(ColorStateList.valueOf(m9678i.getColor(C2979m.Tooltip_backgroundTint, C3322a.m16674i(C0525a.m3059k(C3322a.m16668c(this.f11871E, R.attr.colorBackground, C2476a.class.getCanonicalName()), 229), C0525a.m3059k(C3322a.m16668c(this.f11871E, C2969c.colorOnBackground, C2476a.class.getCanonicalName()), 153)))));
        m12795l0(ColorStateList.valueOf(C3322a.m16668c(this.f11871E, C2969c.colorSurface, C2476a.class.getCanonicalName())));
        this.f11876J = m9678i.getDimensionPixelSize(C2979m.Tooltip_android_padding, 0);
        this.f11877K = m9678i.getDimensionPixelSize(C2979m.Tooltip_android_minWidth, 0);
        this.f11878L = m9678i.getDimensionPixelSize(C2979m.Tooltip_android_minHeight, 0);
        this.f11879M = m9678i.getDimensionPixelSize(C2979m.Tooltip_android_layout_margin, 0);
        m9678i.recycle();
    }

    /* renamed from: A0 */
    public void m13334A0(View view) {
        if (view == null) {
            return;
        }
        m13324E0(view);
        view.addOnLayoutChangeListener(this.f11874H);
    }

    /* renamed from: B0 */
    public void m13335B0(float f6) {
        this.f11885S = 1.2f;
        this.f11882P = f6;
        this.f11883Q = f6;
        this.f11886T = C3008b.m15245b(0.0f, 1.0f, 0.19f, 1.0f, f6);
        invalidateSelf();
    }

    /* renamed from: C0 */
    public void m13336C0(CharSequence charSequence) {
        if (TextUtils.equals(this.f11870D, charSequence)) {
            return;
        }
        this.f11870D = charSequence;
        this.f11873G.m9901i(true);
        invalidateSelf();
    }

    /* renamed from: D0 */
    public void m13337D0(C0015e c0015e) {
        this.f11873G.m9900h(c0015e, this.f11871E);
    }

    @Override // com.google.android.material.internal.C1717x.b
    /* renamed from: a */
    public void mo8600a() {
        invalidateSelf();
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float m13326r0 = m13326r0();
        float f6 = (float) (-((this.f11880N * Math.sqrt(2.0d)) - this.f11880N));
        canvas.scale(this.f11882P, this.f11883Q, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f11885S));
        canvas.translate(m13326r0, f6);
        super.draw(canvas);
        m13331x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f11873G.m9897e().getTextSize(), this.f11878L);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f11876J * 2) + m13332y0(), this.f11877K);
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(m12768E().m12836v().m12868s(m13330v0()).m12863m());
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable, com.google.android.material.internal.C1717x.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: w0 */
    public void m13338w0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f11874H);
    }
}
