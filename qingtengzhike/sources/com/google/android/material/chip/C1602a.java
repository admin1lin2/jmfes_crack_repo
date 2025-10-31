package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.C0525a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.text.C0597a;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.C1717x;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p004a3.C0015e;
import p011b3.C1343b;
import p022d.C2348a;
import p026d3.C2365h;
import p095n2.C3015i;
import p116q2.C3283a;
import p140u2.C3380d;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class C1602a extends C2365h implements Drawable.Callback, C1717x.b {

    /* renamed from: N0 */
    private static final int[] f7457N0 = {R.attr.state_enabled};

    /* renamed from: O0 */
    private static final ShapeDrawable f7458O0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A0 */
    private int f7459A0;

    /* renamed from: B0 */
    private ColorFilter f7460B0;

    /* renamed from: C0 */
    private PorterDuffColorFilter f7461C0;

    /* renamed from: D */
    private ColorStateList f7462D;

    /* renamed from: D0 */
    private ColorStateList f7463D0;

    /* renamed from: E */
    private ColorStateList f7464E;

    /* renamed from: E0 */
    private PorterDuff.Mode f7465E0;

    /* renamed from: F */
    private float f7466F;

    /* renamed from: F0 */
    private int[] f7467F0;

    /* renamed from: G */
    private float f7468G;

    /* renamed from: G0 */
    private boolean f7469G0;

    /* renamed from: H */
    private ColorStateList f7470H;

    /* renamed from: H0 */
    private ColorStateList f7471H0;

    /* renamed from: I */
    private float f7472I;

    /* renamed from: I0 */
    private WeakReference<a> f7473I0;

    /* renamed from: J */
    private ColorStateList f7474J;

    /* renamed from: J0 */
    private TextUtils.TruncateAt f7475J0;

    /* renamed from: K */
    private CharSequence f7476K;

    /* renamed from: K0 */
    private boolean f7477K0;

    /* renamed from: L */
    private boolean f7478L;

    /* renamed from: L0 */
    private int f7479L0;

    /* renamed from: M */
    private Drawable f7480M;

    /* renamed from: M0 */
    private boolean f7481M0;

    /* renamed from: N */
    private ColorStateList f7482N;

    /* renamed from: O */
    private float f7483O;

    /* renamed from: P */
    private boolean f7484P;

    /* renamed from: Q */
    private boolean f7485Q;

    /* renamed from: R */
    private Drawable f7486R;

    /* renamed from: S */
    private Drawable f7487S;

    /* renamed from: T */
    private ColorStateList f7488T;

    /* renamed from: U */
    private float f7489U;

    /* renamed from: V */
    private CharSequence f7490V;

    /* renamed from: W */
    private boolean f7491W;

    /* renamed from: X */
    private boolean f7492X;

    /* renamed from: Y */
    private Drawable f7493Y;

    /* renamed from: Z */
    private ColorStateList f7494Z;

    /* renamed from: a0 */
    private C3015i f7495a0;

    /* renamed from: b0 */
    private C3015i f7496b0;

    /* renamed from: c0 */
    private float f7497c0;

    /* renamed from: d0 */
    private float f7498d0;

    /* renamed from: e0 */
    private float f7499e0;

    /* renamed from: f0 */
    private float f7500f0;

    /* renamed from: g0 */
    private float f7501g0;

    /* renamed from: h0 */
    private float f7502h0;

    /* renamed from: i0 */
    private float f7503i0;

    /* renamed from: j0 */
    private float f7504j0;

    /* renamed from: k0 */
    private final Context f7505k0;

    /* renamed from: l0 */
    private final Paint f7506l0;

    /* renamed from: m0 */
    private final Paint f7507m0;

    /* renamed from: n0 */
    private final Paint.FontMetrics f7508n0;

    /* renamed from: o0 */
    private final RectF f7509o0;

    /* renamed from: p0 */
    private final PointF f7510p0;

    /* renamed from: q0 */
    private final Path f7511q0;

    /* renamed from: r0 */
    private final C1717x f7512r0;

    /* renamed from: s0 */
    private int f7513s0;

    /* renamed from: t0 */
    private int f7514t0;

    /* renamed from: u0 */
    private int f7515u0;

    /* renamed from: v0 */
    private int f7516v0;

    /* renamed from: w0 */
    private int f7517w0;

    /* renamed from: x0 */
    private int f7518x0;

    /* renamed from: y0 */
    private boolean f7519y0;

    /* renamed from: z0 */
    private int f7520z0;

    /* renamed from: com.google.android.material.chip.a$a */
    public interface a {
        /* renamed from: a */
        void mo9022a();
    }

    private C1602a(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f7468G = -1.0f;
        this.f7506l0 = new Paint(1);
        this.f7508n0 = new Paint.FontMetrics();
        this.f7509o0 = new RectF();
        this.f7510p0 = new PointF();
        this.f7511q0 = new Path();
        this.f7459A0 = 255;
        this.f7465E0 = PorterDuff.Mode.SRC_IN;
        this.f7473I0 = new WeakReference<>(null);
        m12776Q(context);
        this.f7505k0 = context;
        C1717x c1717x = new C1717x(this);
        this.f7512r0 = c1717x;
        this.f7476K = "";
        c1717x.m9897e().density = context.getResources().getDisplayMetrics().density;
        this.f7507m0 = null;
        int[] iArr = f7457N0;
        setState(iArr);
        m9166r2(iArr);
        this.f7477K0 = true;
        if (C1343b.f6035a) {
            f7458O0.setTint(-1);
        }
    }

    /* renamed from: A0 */
    private boolean m9043A0() {
        return this.f7492X && this.f7493Y != null && this.f7491W;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0181  */
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m9044A1(android.util.AttributeSet r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.C1602a.m9044A1(android.util.AttributeSet, int, int):void");
    }

    /* renamed from: B0 */
    public static C1602a m9045B0(Context context, AttributeSet attributeSet, int i6, int i7) {
        C1602a c1602a = new C1602a(context, attributeSet, i6, i7);
        c1602a.m9044A1(attributeSet, i6, i7);
        return c1602a;
    }

    /* renamed from: C0 */
    private void m9046C0(Canvas canvas, Rect rect) {
        if (m9056T2()) {
            m9066r0(rect, this.f7509o0);
            RectF rectF = this.f7509o0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.f7493Y.setBounds(0, 0, (int) this.f7509o0.width(), (int) this.f7509o0.height());
            this.f7493Y.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* renamed from: C1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m9047C1(int[] r7, int[] r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.C1602a.m9047C1(int[], int[]):boolean");
    }

    /* renamed from: D0 */
    private void m9048D0(Canvas canvas, Rect rect) {
        if (this.f7481M0) {
            return;
        }
        this.f7506l0.setColor(this.f7514t0);
        this.f7506l0.setStyle(Paint.Style.FILL);
        this.f7506l0.setColorFilter(m9067r1());
        this.f7509o0.set(rect);
        canvas.drawRoundRect(this.f7509o0, m9106O0(), m9106O0(), this.f7506l0);
    }

    /* renamed from: E0 */
    private void m9049E0(Canvas canvas, Rect rect) {
        if (m9057U2()) {
            m9066r0(rect, this.f7509o0);
            RectF rectF = this.f7509o0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.f7480M.setBounds(0, 0, (int) this.f7509o0.width(), (int) this.f7509o0.height());
            this.f7480M.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    /* renamed from: F0 */
    private void m9050F0(Canvas canvas, Rect rect) {
        if (this.f7472I <= 0.0f || this.f7481M0) {
            return;
        }
        this.f7506l0.setColor(this.f7516v0);
        this.f7506l0.setStyle(Paint.Style.STROKE);
        if (!this.f7481M0) {
            this.f7506l0.setColorFilter(m9067r1());
        }
        RectF rectF = this.f7509o0;
        float f6 = rect.left;
        float f7 = this.f7472I;
        rectF.set(f6 + (f7 / 2.0f), rect.top + (f7 / 2.0f), rect.right - (f7 / 2.0f), rect.bottom - (f7 / 2.0f));
        float f8 = this.f7468G - (this.f7472I / 2.0f);
        canvas.drawRoundRect(this.f7509o0, f8, f8, this.f7506l0);
    }

    /* renamed from: G0 */
    private void m9051G0(Canvas canvas, Rect rect) {
        if (this.f7481M0) {
            return;
        }
        this.f7506l0.setColor(this.f7513s0);
        this.f7506l0.setStyle(Paint.Style.FILL);
        this.f7509o0.set(rect);
        canvas.drawRoundRect(this.f7509o0, m9106O0(), m9106O0(), this.f7506l0);
    }

    /* renamed from: H0 */
    private void m9052H0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (m9058V2()) {
            m9070u0(rect, this.f7509o0);
            RectF rectF = this.f7509o0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.f7486R.setBounds(0, 0, (int) this.f7509o0.width(), (int) this.f7509o0.height());
            if (C1343b.f6035a) {
                this.f7487S.setBounds(this.f7486R.getBounds());
                this.f7487S.jumpToCurrentState();
                drawable = this.f7487S;
            } else {
                drawable = this.f7486R;
            }
            drawable.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    /* renamed from: I0 */
    private void m9053I0(Canvas canvas, Rect rect) {
        this.f7506l0.setColor(this.f7517w0);
        this.f7506l0.setStyle(Paint.Style.FILL);
        this.f7509o0.set(rect);
        if (!this.f7481M0) {
            canvas.drawRoundRect(this.f7509o0, m9106O0(), m9106O0(), this.f7506l0);
        } else {
            m12789h(new RectF(rect), this.f7511q0);
            super.m12797p(canvas, this.f7506l0, this.f7511q0, m12800u());
        }
    }

    /* renamed from: J0 */
    private void m9054J0(Canvas canvas, Rect rect) {
        Paint paint = this.f7507m0;
        if (paint != null) {
            paint.setColor(C0525a.m3059k(-16777216, 127));
            canvas.drawRect(rect, this.f7507m0);
            if (m9057U2() || m9056T2()) {
                m9066r0(rect, this.f7509o0);
                canvas.drawRect(this.f7509o0, this.f7507m0);
            }
            if (this.f7476K != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f7507m0);
            }
            if (m9058V2()) {
                m9070u0(rect, this.f7509o0);
                canvas.drawRect(this.f7509o0, this.f7507m0);
            }
            this.f7507m0.setColor(C0525a.m3059k(-65536, 127));
            m9068t0(rect, this.f7509o0);
            canvas.drawRect(this.f7509o0, this.f7507m0);
            this.f7507m0.setColor(C0525a.m3059k(-16711936, 127));
            m9071v0(rect, this.f7509o0);
            canvas.drawRect(this.f7509o0, this.f7507m0);
        }
    }

    /* renamed from: K0 */
    private void m9055K0(Canvas canvas, Rect rect) {
        if (this.f7476K != null) {
            Paint.Align m9180z0 = m9180z0(rect, this.f7510p0);
            m9072x0(rect, this.f7509o0);
            if (this.f7512r0.m9896d() != null) {
                this.f7512r0.m9897e().drawableState = getState();
                this.f7512r0.m9902j(this.f7505k0);
            }
            this.f7512r0.m9897e().setTextAlign(m9180z0);
            int i6 = 0;
            boolean z5 = Math.round(this.f7512r0.m9898f(m9158n1().toString())) > Math.round(this.f7509o0.width());
            if (z5) {
                i6 = canvas.save();
                canvas.clipRect(this.f7509o0);
            }
            CharSequence charSequence = this.f7476K;
            if (z5 && this.f7475J0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f7512r0.m9897e(), this.f7509o0.width(), this.f7475J0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f7510p0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f7512r0.m9897e());
            if (z5) {
                canvas.restoreToCount(i6);
            }
        }
    }

    /* renamed from: T2 */
    private boolean m9056T2() {
        return this.f7492X && this.f7493Y != null && this.f7519y0;
    }

    /* renamed from: U2 */
    private boolean m9057U2() {
        return this.f7478L && this.f7480M != null;
    }

    /* renamed from: V2 */
    private boolean m9058V2() {
        return this.f7485Q && this.f7486R != null;
    }

    /* renamed from: W2 */
    private void m9059W2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: X2 */
    private void m9060X2() {
        this.f7471H0 = this.f7469G0 ? C1343b.m7460e(this.f7474J) : null;
    }

    @TargetApi(21)
    /* renamed from: Y2 */
    private void m9061Y2() {
        this.f7487S = new RippleDrawable(C1343b.m7460e(m9154l1()), this.f7486R, f7458O0);
    }

    /* renamed from: f1 */
    private float m9062f1() {
        Drawable drawable = this.f7519y0 ? this.f7493Y : this.f7480M;
        float f6 = this.f7483O;
        if (f6 <= 0.0f && drawable != null) {
            f6 = (float) Math.ceil(C1698e0.m9797e(this.f7505k0, 24));
            if (drawable.getIntrinsicHeight() <= f6) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f6;
    }

    /* renamed from: g1 */
    private float m9063g1() {
        Drawable drawable = this.f7519y0 ? this.f7493Y : this.f7480M;
        float f6 = this.f7483O;
        return (f6 > 0.0f || drawable == null) ? f6 : drawable.getIntrinsicWidth();
    }

    /* renamed from: h2 */
    private void m9064h2(ColorStateList colorStateList) {
        if (this.f7462D != colorStateList) {
            this.f7462D = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: q0 */
    private void m9065q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C0537a.m3109m(drawable, C0537a.m3102f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f7486R) {
            if (drawable.isStateful()) {
                drawable.setState(m9139c1());
            }
            C0537a.m3111o(drawable, this.f7488T);
            return;
        }
        Drawable drawable2 = this.f7480M;
        if (drawable == drawable2 && this.f7484P) {
            C0537a.m3111o(drawable2, this.f7482N);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* renamed from: r0 */
    private void m9066r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9057U2() || m9056T2()) {
            float f6 = this.f7497c0 + this.f7498d0;
            float m9063g1 = m9063g1();
            if (C0537a.m3102f(this) == 0) {
                float f7 = rect.left + f6;
                rectF.left = f7;
                rectF.right = f7 + m9063g1;
            } else {
                float f8 = rect.right - f6;
                rectF.right = f8;
                rectF.left = f8 - m9063g1;
            }
            float m9062f1 = m9062f1();
            float exactCenterY = rect.exactCenterY() - (m9062f1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + m9062f1;
        }
    }

    /* renamed from: r1 */
    private ColorFilter m9067r1() {
        ColorFilter colorFilter = this.f7460B0;
        return colorFilter != null ? colorFilter : this.f7461C0;
    }

    /* renamed from: t0 */
    private void m9068t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m9058V2()) {
            float f6 = this.f7504j0 + this.f7503i0 + this.f7489U + this.f7502h0 + this.f7501g0;
            if (C0537a.m3102f(this) == 0) {
                rectF.right = rect.right - f6;
            } else {
                rectF.left = rect.left + f6;
            }
        }
    }

    /* renamed from: t1 */
    private static boolean m9069t1(int[] iArr, int i6) {
        if (iArr == null) {
            return false;
        }
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u0 */
    private void m9070u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9058V2()) {
            float f6 = this.f7504j0 + this.f7503i0;
            if (C0537a.m3102f(this) == 0) {
                float f7 = rect.right - f6;
                rectF.right = f7;
                rectF.left = f7 - this.f7489U;
            } else {
                float f8 = rect.left + f6;
                rectF.left = f8;
                rectF.right = f8 + this.f7489U;
            }
            float exactCenterY = rect.exactCenterY();
            float f9 = this.f7489U;
            float f10 = exactCenterY - (f9 / 2.0f);
            rectF.top = f10;
            rectF.bottom = f10 + f9;
        }
    }

    /* renamed from: v0 */
    private void m9071v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9058V2()) {
            float f6 = this.f7504j0 + this.f7503i0 + this.f7489U + this.f7502h0 + this.f7501g0;
            if (C0537a.m3102f(this) == 0) {
                float f7 = rect.right;
                rectF.right = f7;
                rectF.left = f7 - f6;
            } else {
                int i6 = rect.left;
                rectF.left = i6;
                rectF.right = i6 + f6;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x0 */
    private void m9072x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f7476K != null) {
            float m9167s0 = this.f7497c0 + m9167s0() + this.f7500f0;
            float m9175w0 = this.f7504j0 + m9175w0() + this.f7501g0;
            if (C0537a.m3102f(this) == 0) {
                rectF.left = rect.left + m9167s0;
                rectF.right = rect.right - m9175w0;
            } else {
                rectF.left = rect.left + m9175w0;
                rectF.right = rect.right - m9167s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x1 */
    private static boolean m9073x1(C0015e c0015e) {
        return (c0015e == null || c0015e.m121i() == null || !c0015e.m121i().isStateful()) ? false : true;
    }

    /* renamed from: y0 */
    private float m9074y0() {
        this.f7512r0.m9897e().getFontMetrics(this.f7508n0);
        Paint.FontMetrics fontMetrics = this.f7508n0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: y1 */
    private static boolean m9075y1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: z1 */
    private static boolean m9076z1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: A2 */
    public void m9077A2(int i6) {
        m9181z2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: B1 */
    protected void m9078B1() {
        a aVar = this.f7473I0.get();
        if (aVar != null) {
            aVar.mo9022a();
        }
    }

    /* renamed from: B2 */
    public void m9079B2(float f6) {
        if (this.f7498d0 != f6) {
            float m9167s0 = m9167s0();
            this.f7498d0 = f6;
            float m9167s02 = m9167s0();
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }

    /* renamed from: C2 */
    public void m9080C2(int i6) {
        m9079B2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: D1 */
    public void m9081D1(boolean z5) {
        if (this.f7491W != z5) {
            this.f7491W = z5;
            float m9167s0 = m9167s0();
            if (!z5 && this.f7519y0) {
                this.f7519y0 = false;
            }
            float m9167s02 = m9167s0();
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }

    /* renamed from: D2 */
    public void m9082D2(int i6) {
        this.f7479L0 = i6;
    }

    /* renamed from: E1 */
    public void m9083E1(int i6) {
        m9081D1(this.f7505k0.getResources().getBoolean(i6));
    }

    /* renamed from: E2 */
    public void m9084E2(ColorStateList colorStateList) {
        if (this.f7474J != colorStateList) {
            this.f7474J = colorStateList;
            m9060X2();
            onStateChange(getState());
        }
    }

    /* renamed from: F1 */
    public void m9085F1(Drawable drawable) {
        if (this.f7493Y != drawable) {
            float m9167s0 = m9167s0();
            this.f7493Y = drawable;
            float m9167s02 = m9167s0();
            m9059W2(this.f7493Y);
            m9065q0(this.f7493Y);
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }

    /* renamed from: F2 */
    public void m9086F2(int i6) {
        m9084E2(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: G1 */
    public void m9087G1(int i6) {
        m9085F1(C2348a.m12578b(this.f7505k0, i6));
    }

    /* renamed from: G2 */
    void m9088G2(boolean z5) {
        this.f7477K0 = z5;
    }

    /* renamed from: H1 */
    public void m9089H1(ColorStateList colorStateList) {
        if (this.f7494Z != colorStateList) {
            this.f7494Z = colorStateList;
            if (m9043A0()) {
                C0537a.m3111o(this.f7493Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: H2 */
    public void m9090H2(C3015i c3015i) {
        this.f7495a0 = c3015i;
    }

    /* renamed from: I1 */
    public void m9091I1(int i6) {
        m9089H1(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: I2 */
    public void m9092I2(int i6) {
        m9090H2(C3015i.m15259d(this.f7505k0, i6));
    }

    /* renamed from: J1 */
    public void m9093J1(int i6) {
        m9095K1(this.f7505k0.getResources().getBoolean(i6));
    }

    /* renamed from: J2 */
    public void m9094J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f7476K, charSequence)) {
            return;
        }
        this.f7476K = charSequence;
        this.f7512r0.m9901i(true);
        invalidateSelf();
        m9078B1();
    }

    /* renamed from: K1 */
    public void m9095K1(boolean z5) {
        if (this.f7492X != z5) {
            boolean m9056T2 = m9056T2();
            this.f7492X = z5;
            boolean m9056T22 = m9056T2();
            if (m9056T2 != m9056T22) {
                if (m9056T22) {
                    m9065q0(this.f7493Y);
                } else {
                    m9059W2(this.f7493Y);
                }
                invalidateSelf();
                m9078B1();
            }
        }
    }

    /* renamed from: K2 */
    public void m9096K2(C0015e c0015e) {
        this.f7512r0.m9900h(c0015e, this.f7505k0);
    }

    /* renamed from: L0 */
    public Drawable m9097L0() {
        return this.f7493Y;
    }

    /* renamed from: L1 */
    public void m9098L1(ColorStateList colorStateList) {
        if (this.f7464E != colorStateList) {
            this.f7464E = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: L2 */
    public void m9099L2(int i6) {
        m9096K2(new C0015e(this.f7505k0, i6));
    }

    /* renamed from: M0 */
    public ColorStateList m9100M0() {
        return this.f7494Z;
    }

    /* renamed from: M1 */
    public void m9101M1(int i6) {
        m9098L1(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: M2 */
    public void m9102M2(float f6) {
        if (this.f7501g0 != f6) {
            this.f7501g0 = f6;
            invalidateSelf();
            m9078B1();
        }
    }

    /* renamed from: N0 */
    public ColorStateList m9103N0() {
        return this.f7464E;
    }

    @Deprecated
    /* renamed from: N1 */
    public void m9104N1(float f6) {
        if (this.f7468G != f6) {
            this.f7468G = f6;
            setShapeAppearanceModel(m12768E().m12837w(f6));
        }
    }

    /* renamed from: N2 */
    public void m9105N2(int i6) {
        m9102M2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: O0 */
    public float m9106O0() {
        return this.f7481M0 ? m12772J() : this.f7468G;
    }

    @Deprecated
    /* renamed from: O1 */
    public void m9107O1(int i6) {
        m9104N1(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: O2 */
    public void m9108O2(float f6) {
        C0015e m9160o1 = m9160o1();
        if (m9160o1 != null) {
            m9160o1.m124l(f6);
            this.f7512r0.m9897e().setTextSize(f6);
            mo8600a();
        }
    }

    /* renamed from: P0 */
    public float m9109P0() {
        return this.f7504j0;
    }

    /* renamed from: P1 */
    public void m9110P1(float f6) {
        if (this.f7504j0 != f6) {
            this.f7504j0 = f6;
            invalidateSelf();
            m9078B1();
        }
    }

    /* renamed from: P2 */
    public void m9111P2(float f6) {
        if (this.f7500f0 != f6) {
            this.f7500f0 = f6;
            invalidateSelf();
            m9078B1();
        }
    }

    /* renamed from: Q0 */
    public Drawable m9112Q0() {
        Drawable drawable = this.f7480M;
        if (drawable != null) {
            return C0537a.m3113q(drawable);
        }
        return null;
    }

    /* renamed from: Q1 */
    public void m9113Q1(int i6) {
        m9110P1(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: Q2 */
    public void m9114Q2(int i6) {
        m9111P2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: R0 */
    public float m9115R0() {
        return this.f7483O;
    }

    /* renamed from: R1 */
    public void m9116R1(Drawable drawable) {
        Drawable m9112Q0 = m9112Q0();
        if (m9112Q0 != drawable) {
            float m9167s0 = m9167s0();
            this.f7480M = drawable != null ? C0537a.m3114r(drawable).mutate() : null;
            float m9167s02 = m9167s0();
            m9059W2(m9112Q0);
            if (m9057U2()) {
                m9065q0(this.f7480M);
            }
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }

    /* renamed from: R2 */
    public void m9117R2(boolean z5) {
        if (this.f7469G0 != z5) {
            this.f7469G0 = z5;
            m9060X2();
            onStateChange(getState());
        }
    }

    /* renamed from: S0 */
    public ColorStateList m9118S0() {
        return this.f7482N;
    }

    /* renamed from: S1 */
    public void m9119S1(int i6) {
        m9116R1(C2348a.m12578b(this.f7505k0, i6));
    }

    /* renamed from: S2 */
    boolean m9120S2() {
        return this.f7477K0;
    }

    /* renamed from: T0 */
    public float m9121T0() {
        return this.f7466F;
    }

    /* renamed from: T1 */
    public void m9122T1(float f6) {
        if (this.f7483O != f6) {
            float m9167s0 = m9167s0();
            this.f7483O = f6;
            float m9167s02 = m9167s0();
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }

    /* renamed from: U0 */
    public float m9123U0() {
        return this.f7497c0;
    }

    /* renamed from: U1 */
    public void m9124U1(int i6) {
        m9122T1(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: V0 */
    public ColorStateList m9125V0() {
        return this.f7470H;
    }

    /* renamed from: V1 */
    public void m9126V1(ColorStateList colorStateList) {
        this.f7484P = true;
        if (this.f7482N != colorStateList) {
            this.f7482N = colorStateList;
            if (m9057U2()) {
                C0537a.m3111o(this.f7480M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: W0 */
    public float m9127W0() {
        return this.f7472I;
    }

    /* renamed from: W1 */
    public void m9128W1(int i6) {
        m9126V1(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: X0 */
    public Drawable m9129X0() {
        Drawable drawable = this.f7486R;
        if (drawable != null) {
            return C0537a.m3113q(drawable);
        }
        return null;
    }

    /* renamed from: X1 */
    public void m9130X1(int i6) {
        m9132Y1(this.f7505k0.getResources().getBoolean(i6));
    }

    /* renamed from: Y0 */
    public CharSequence m9131Y0() {
        return this.f7490V;
    }

    /* renamed from: Y1 */
    public void m9132Y1(boolean z5) {
        if (this.f7478L != z5) {
            boolean m9057U2 = m9057U2();
            this.f7478L = z5;
            boolean m9057U22 = m9057U2();
            if (m9057U2 != m9057U22) {
                if (m9057U22) {
                    m9065q0(this.f7480M);
                } else {
                    m9059W2(this.f7480M);
                }
                invalidateSelf();
                m9078B1();
            }
        }
    }

    /* renamed from: Z0 */
    public float m9133Z0() {
        return this.f7503i0;
    }

    /* renamed from: Z1 */
    public void m9134Z1(float f6) {
        if (this.f7466F != f6) {
            this.f7466F = f6;
            invalidateSelf();
            m9078B1();
        }
    }

    @Override // com.google.android.material.internal.C1717x.b
    /* renamed from: a */
    public void mo8600a() {
        m9078B1();
        invalidateSelf();
    }

    /* renamed from: a1 */
    public float m9135a1() {
        return this.f7489U;
    }

    /* renamed from: a2 */
    public void m9136a2(int i6) {
        m9134Z1(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: b1 */
    public float m9137b1() {
        return this.f7502h0;
    }

    /* renamed from: b2 */
    public void m9138b2(float f6) {
        if (this.f7497c0 != f6) {
            this.f7497c0 = f6;
            invalidateSelf();
            m9078B1();
        }
    }

    /* renamed from: c1 */
    public int[] m9139c1() {
        return this.f7467F0;
    }

    /* renamed from: c2 */
    public void m9140c2(int i6) {
        m9138b2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: d1 */
    public ColorStateList m9141d1() {
        return this.f7488T;
    }

    /* renamed from: d2 */
    public void m9142d2(ColorStateList colorStateList) {
        if (this.f7470H != colorStateList) {
            this.f7470H = colorStateList;
            if (this.f7481M0) {
                m12795l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i6 = this.f7459A0;
        int m16569a = i6 < 255 ? C3283a.m16569a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i6) : 0;
        m9051G0(canvas, bounds);
        m9048D0(canvas, bounds);
        if (this.f7481M0) {
            super.draw(canvas);
        }
        m9050F0(canvas, bounds);
        m9053I0(canvas, bounds);
        m9049E0(canvas, bounds);
        m9046C0(canvas, bounds);
        if (this.f7477K0) {
            m9055K0(canvas, bounds);
        }
        m9052H0(canvas, bounds);
        m9054J0(canvas, bounds);
        if (this.f7459A0 < 255) {
            canvas.restoreToCount(m16569a);
        }
    }

    /* renamed from: e1 */
    public void m9143e1(RectF rectF) {
        m9071v0(getBounds(), rectF);
    }

    /* renamed from: e2 */
    public void m9144e2(int i6) {
        m9142d2(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: f2 */
    public void m9145f2(float f6) {
        if (this.f7472I != f6) {
            this.f7472I = f6;
            this.f7506l0.setStrokeWidth(f6);
            if (this.f7481M0) {
                super.m12796m0(f6);
            }
            invalidateSelf();
        }
    }

    /* renamed from: g2 */
    public void m9146g2(int i6) {
        m9145f2(this.f7505k0.getResources().getDimension(i6));
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7459A0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f7460B0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f7466F;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f7497c0 + m9167s0() + this.f7500f0 + this.f7512r0.m9898f(m9158n1().toString()) + this.f7501g0 + m9175w0() + this.f7504j0), this.f7479L0);
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f7481M0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f7468G);
        } else {
            outline.setRoundRect(bounds, this.f7468G);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h1 */
    public TextUtils.TruncateAt m9147h1() {
        return this.f7475J0;
    }

    /* renamed from: i1 */
    public C3015i m9148i1() {
        return this.f7496b0;
    }

    /* renamed from: i2 */
    public void m9149i2(Drawable drawable) {
        Drawable m9129X0 = m9129X0();
        if (m9129X0 != drawable) {
            float m9175w0 = m9175w0();
            this.f7486R = drawable != null ? C0537a.m3114r(drawable).mutate() : null;
            if (C1343b.f6035a) {
                m9061Y2();
            }
            float m9175w02 = m9175w0();
            m9059W2(m9129X0);
            if (m9058V2()) {
                m9065q0(this.f7486R);
            }
            invalidateSelf();
            if (m9175w0 != m9175w02) {
                m9078B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m9075y1(this.f7462D) || m9075y1(this.f7464E) || m9075y1(this.f7470H) || (this.f7469G0 && m9075y1(this.f7471H0)) || m9073x1(this.f7512r0.m9896d()) || m9043A0() || m9076z1(this.f7480M) || m9076z1(this.f7493Y) || m9075y1(this.f7463D0);
    }

    /* renamed from: j1 */
    public float m9150j1() {
        return this.f7499e0;
    }

    /* renamed from: j2 */
    public void m9151j2(CharSequence charSequence) {
        if (this.f7490V != charSequence) {
            this.f7490V = C0597a.m3296c().m3301h(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: k1 */
    public float m9152k1() {
        return this.f7498d0;
    }

    /* renamed from: k2 */
    public void m9153k2(float f6) {
        if (this.f7503i0 != f6) {
            this.f7503i0 = f6;
            invalidateSelf();
            if (m9058V2()) {
                m9078B1();
            }
        }
    }

    /* renamed from: l1 */
    public ColorStateList m9154l1() {
        return this.f7474J;
    }

    /* renamed from: l2 */
    public void m9155l2(int i6) {
        m9153k2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: m1 */
    public C3015i m9156m1() {
        return this.f7495a0;
    }

    /* renamed from: m2 */
    public void m9157m2(int i6) {
        m9149i2(C2348a.m12578b(this.f7505k0, i6));
    }

    /* renamed from: n1 */
    public CharSequence m9158n1() {
        return this.f7476K;
    }

    /* renamed from: n2 */
    public void m9159n2(float f6) {
        if (this.f7489U != f6) {
            this.f7489U = f6;
            invalidateSelf();
            if (m9058V2()) {
                m9078B1();
            }
        }
    }

    /* renamed from: o1 */
    public C0015e m9160o1() {
        return this.f7512r0.m9896d();
    }

    /* renamed from: o2 */
    public void m9161o2(int i6) {
        m9159n2(this.f7505k0.getResources().getDimension(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i6);
        if (m9057U2()) {
            onLayoutDirectionChanged |= C0537a.m3109m(this.f7480M, i6);
        }
        if (m9056T2()) {
            onLayoutDirectionChanged |= C0537a.m3109m(this.f7493Y, i6);
        }
        if (m9058V2()) {
            onLayoutDirectionChanged |= C0537a.m3109m(this.f7486R, i6);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        boolean onLevelChange = super.onLevelChange(i6);
        if (m9057U2()) {
            onLevelChange |= this.f7480M.setLevel(i6);
        }
        if (m9056T2()) {
            onLevelChange |= this.f7493Y.setLevel(i6);
        }
        if (m9058V2()) {
            onLevelChange |= this.f7486R.setLevel(i6);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable, com.google.android.material.internal.C1717x.b
    public boolean onStateChange(int[] iArr) {
        if (this.f7481M0) {
            super.onStateChange(iArr);
        }
        return m9047C1(iArr, m9139c1());
    }

    /* renamed from: p1 */
    public float m9162p1() {
        return this.f7501g0;
    }

    /* renamed from: p2 */
    public void m9163p2(float f6) {
        if (this.f7502h0 != f6) {
            this.f7502h0 = f6;
            invalidateSelf();
            if (m9058V2()) {
                m9078B1();
            }
        }
    }

    /* renamed from: q1 */
    public float m9164q1() {
        return this.f7500f0;
    }

    /* renamed from: q2 */
    public void m9165q2(int i6) {
        m9163p2(this.f7505k0.getResources().getDimension(i6));
    }

    /* renamed from: r2 */
    public boolean m9166r2(int[] iArr) {
        if (Arrays.equals(this.f7467F0, iArr)) {
            return false;
        }
        this.f7467F0 = iArr;
        if (m9058V2()) {
            return m9047C1(getState(), iArr);
        }
        return false;
    }

    /* renamed from: s0 */
    float m9167s0() {
        if (m9057U2() || m9056T2()) {
            return this.f7498d0 + m9063g1() + this.f7499e0;
        }
        return 0.0f;
    }

    /* renamed from: s1 */
    public boolean m9168s1() {
        return this.f7469G0;
    }

    /* renamed from: s2 */
    public void m9169s2(ColorStateList colorStateList) {
        if (this.f7488T != colorStateList) {
            this.f7488T = colorStateList;
            if (m9058V2()) {
                C0537a.m3111o(this.f7486R, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f7459A0 != i6) {
            this.f7459A0 = i6;
            invalidateSelf();
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f7460B0 != colorFilter) {
            this.f7460B0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f7463D0 != colorStateList) {
            this.f7463D0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p026d3.C2365h, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f7465E0 != mode) {
            this.f7465E0 = mode;
            this.f7461C0 = C3380d.m16906k(this, this.f7463D0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (m9057U2()) {
            visible |= this.f7480M.setVisible(z5, z6);
        }
        if (m9056T2()) {
            visible |= this.f7493Y.setVisible(z5, z6);
        }
        if (m9058V2()) {
            visible |= this.f7486R.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t2 */
    public void m9170t2(int i6) {
        m9169s2(C2348a.m12577a(this.f7505k0, i6));
    }

    /* renamed from: u1 */
    public boolean m9171u1() {
        return this.f7491W;
    }

    /* renamed from: u2 */
    public void m9172u2(boolean z5) {
        if (this.f7485Q != z5) {
            boolean m9058V2 = m9058V2();
            this.f7485Q = z5;
            boolean m9058V22 = m9058V2();
            if (m9058V2 != m9058V22) {
                if (m9058V22) {
                    m9065q0(this.f7486R);
                } else {
                    m9059W2(this.f7486R);
                }
                invalidateSelf();
                m9078B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v1 */
    public boolean m9173v1() {
        return m9076z1(this.f7486R);
    }

    /* renamed from: v2 */
    public void m9174v2(a aVar) {
        this.f7473I0 = new WeakReference<>(aVar);
    }

    /* renamed from: w0 */
    float m9175w0() {
        if (m9058V2()) {
            return this.f7502h0 + this.f7489U + this.f7503i0;
        }
        return 0.0f;
    }

    /* renamed from: w1 */
    public boolean m9176w1() {
        return this.f7485Q;
    }

    /* renamed from: w2 */
    public void m9177w2(TextUtils.TruncateAt truncateAt) {
        this.f7475J0 = truncateAt;
    }

    /* renamed from: x2 */
    public void m9178x2(C3015i c3015i) {
        this.f7496b0 = c3015i;
    }

    /* renamed from: y2 */
    public void m9179y2(int i6) {
        m9178x2(C3015i.m15259d(this.f7505k0, i6));
    }

    /* renamed from: z0 */
    Paint.Align m9180z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f7476K != null) {
            float m9167s0 = this.f7497c0 + m9167s0() + this.f7500f0;
            if (C0537a.m3102f(this) == 0) {
                pointF.x = rect.left + m9167s0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - m9167s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m9074y0();
        }
        return align;
    }

    /* renamed from: z2 */
    public void m9181z2(float f6) {
        if (this.f7499e0 != f6) {
            float m9167s0 = m9167s0();
            this.f7499e0 = f6;
            float m9167s02 = m9167s0();
            invalidateSelf();
            if (m9167s0 != m9167s02) {
                m9078B1();
            }
        }
    }
}
