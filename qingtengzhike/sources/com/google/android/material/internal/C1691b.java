package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.text.C0613q;
import androidx.core.util.C0622h;
import androidx.core.view.C0664b1;
import androidx.core.view.C0752r;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import p004a3.C0011a;
import p004a3.C0015e;
import p004a3.C0020j;
import p095n2.C3008b;
import p128s2.C3322a;
import p143v.C3425a;

/* renamed from: com.google.android.material.internal.b */
/* loaded from: classes.dex */
public final class C1691b {

    /* renamed from: t0 */
    private static final boolean f7984t0 = false;

    /* renamed from: u0 */
    private static final Paint f7985u0 = null;

    /* renamed from: A */
    private Typeface f7986A;

    /* renamed from: B */
    private Typeface f7987B;

    /* renamed from: C */
    private Typeface f7988C;

    /* renamed from: D */
    private C0011a f7989D;

    /* renamed from: E */
    private C0011a f7990E;

    /* renamed from: G */
    private CharSequence f7992G;

    /* renamed from: H */
    private CharSequence f7993H;

    /* renamed from: I */
    private boolean f7994I;

    /* renamed from: K */
    private boolean f7996K;

    /* renamed from: L */
    private Bitmap f7997L;

    /* renamed from: M */
    private Paint f7998M;

    /* renamed from: N */
    private float f7999N;

    /* renamed from: O */
    private float f8000O;

    /* renamed from: P */
    private float f8001P;

    /* renamed from: Q */
    private float f8002Q;

    /* renamed from: R */
    private float f8003R;

    /* renamed from: S */
    private int f8004S;

    /* renamed from: T */
    private int[] f8005T;

    /* renamed from: U */
    private boolean f8006U;

    /* renamed from: V */
    private final TextPaint f8007V;

    /* renamed from: W */
    private final TextPaint f8008W;

    /* renamed from: X */
    private TimeInterpolator f8009X;

    /* renamed from: Y */
    private TimeInterpolator f8010Y;

    /* renamed from: Z */
    private float f8011Z;

    /* renamed from: a */
    private final View f8012a;

    /* renamed from: a0 */
    private float f8013a0;

    /* renamed from: b */
    private float f8014b;

    /* renamed from: b0 */
    private float f8015b0;

    /* renamed from: c */
    private boolean f8016c;

    /* renamed from: c0 */
    private ColorStateList f8017c0;

    /* renamed from: d */
    private float f8018d;

    /* renamed from: d0 */
    private float f8019d0;

    /* renamed from: e */
    private float f8020e;

    /* renamed from: e0 */
    private float f8021e0;

    /* renamed from: f */
    private int f8022f;

    /* renamed from: f0 */
    private float f8023f0;

    /* renamed from: g */
    private final Rect f8024g;

    /* renamed from: g0 */
    private ColorStateList f8025g0;

    /* renamed from: h */
    private final Rect f8026h;

    /* renamed from: h0 */
    private float f8027h0;

    /* renamed from: i */
    private final RectF f8028i;

    /* renamed from: i0 */
    private float f8029i0;

    /* renamed from: j0 */
    private float f8031j0;

    /* renamed from: k0 */
    private StaticLayout f8033k0;

    /* renamed from: l0 */
    private float f8035l0;

    /* renamed from: m0 */
    private float f8037m0;

    /* renamed from: n */
    private ColorStateList f8038n;

    /* renamed from: n0 */
    private float f8039n0;

    /* renamed from: o */
    private ColorStateList f8040o;

    /* renamed from: o0 */
    private CharSequence f8041o0;

    /* renamed from: p */
    private int f8042p;

    /* renamed from: q */
    private float f8044q;

    /* renamed from: r */
    private float f8046r;

    /* renamed from: s */
    private float f8048s;

    /* renamed from: t */
    private float f8050t;

    /* renamed from: u */
    private float f8051u;

    /* renamed from: v */
    private float f8052v;

    /* renamed from: w */
    private Typeface f8053w;

    /* renamed from: x */
    private Typeface f8054x;

    /* renamed from: y */
    private Typeface f8055y;

    /* renamed from: z */
    private Typeface f8056z;

    /* renamed from: j */
    private int f8030j = 16;

    /* renamed from: k */
    private int f8032k = 16;

    /* renamed from: l */
    private float f8034l = 15.0f;

    /* renamed from: m */
    private float f8036m = 15.0f;

    /* renamed from: F */
    private TextUtils.TruncateAt f7991F = TextUtils.TruncateAt.END;

    /* renamed from: J */
    private boolean f7995J = true;

    /* renamed from: p0 */
    private int f8043p0 = 1;

    /* renamed from: q0 */
    private float f8045q0 = 0.0f;

    /* renamed from: r0 */
    private float f8047r0 = 1.0f;

    /* renamed from: s0 */
    private int f8049s0 = StaticLayoutBuilderCompat.f7957n;

    /* renamed from: com.google.android.material.internal.b$a */
    class a implements C0011a.a {
        a() {
        }

        @Override // p004a3.C0011a.a
        /* renamed from: a */
        public void mo94a(Typeface typeface) {
            C1691b.this.m9753l0(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.b$b */
    class b implements C0011a.a {
        b() {
        }

        @Override // p004a3.C0011a.a
        /* renamed from: a */
        public void mo94a(Typeface typeface) {
            C1691b.this.m9769w0(typeface);
        }
    }

    public C1691b(View view) {
        this.f8012a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f8007V = textPaint;
        this.f8008W = new TextPaint(textPaint);
        this.f8026h = new Rect();
        this.f8024g = new Rect();
        this.f8028i = new RectF();
        this.f8020e = m9696e();
        m9742Y(view.getContext().getResources().getConfiguration());
    }

    /* renamed from: C0 */
    private void m9680C0(float f6) {
        m9699h(f6);
        boolean z5 = f7984t0 && this.f7999N != 1.0f;
        this.f7996K = z5;
        if (z5) {
            m9706n();
        }
        C0664b1.m3620l0(this.f8012a);
    }

    /* renamed from: M */
    private Layout.Alignment m9681M() {
        int m4035b = C0752r.m4035b(this.f8030j, this.f7994I ? 1 : 0) & 7;
        return m4035b != 1 ? m4035b != 5 ? this.f7994I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f7994I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    /* renamed from: O0 */
    private boolean m9682O0() {
        return this.f8043p0 > 1 && (!this.f7994I || this.f8016c) && !this.f7996K;
    }

    /* renamed from: P */
    private void m9683P(TextPaint textPaint) {
        textPaint.setTextSize(this.f8036m);
        textPaint.setTypeface(this.f8053w);
        textPaint.setLetterSpacing(this.f8027h0);
    }

    /* renamed from: Q */
    private void m9684Q(TextPaint textPaint) {
        textPaint.setTextSize(this.f8034l);
        textPaint.setTypeface(this.f8056z);
        textPaint.setLetterSpacing(this.f8029i0);
    }

    /* renamed from: S */
    private void m9685S(float f6) {
        if (this.f8016c) {
            this.f8028i.set(f6 < this.f8020e ? this.f8024g : this.f8026h);
            return;
        }
        this.f8028i.left = m9689X(this.f8024g.left, this.f8026h.left, f6, this.f8009X);
        this.f8028i.top = m9689X(this.f8044q, this.f8046r, f6, this.f8009X);
        this.f8028i.right = m9689X(this.f8024g.right, this.f8026h.right, f6, this.f8009X);
        this.f8028i.bottom = m9689X(this.f8024g.bottom, this.f8026h.bottom, f6, this.f8009X);
    }

    /* renamed from: T */
    private static boolean m9686T(float f6, float f7) {
        return Math.abs(f6 - f7) < 1.0E-5f;
    }

    /* renamed from: U */
    private boolean m9687U() {
        return C0664b1.m3557E(this.f8012a) == 1;
    }

    /* renamed from: W */
    private boolean m9688W(CharSequence charSequence, boolean z5) {
        return (z5 ? C0613q.f3323d : C0613q.f3322c).isRtl(charSequence, 0, charSequence.length());
    }

    /* renamed from: X */
    private static float m9689X(float f6, float f7, float f8, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f8 = timeInterpolator.getInterpolation(f8);
        }
        return C3008b.m15244a(f6, f7, f8);
    }

    /* renamed from: Z */
    private float m9690Z(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: a */
    private static int m9691a(int i6, int i7, float f6) {
        float f7 = 1.0f - f6;
        return Color.argb(Math.round((Color.alpha(i6) * f7) + (Color.alpha(i7) * f6)), Math.round((Color.red(i6) * f7) + (Color.red(i7) * f6)), Math.round((Color.green(i6) * f7) + (Color.green(i7) * f6)), Math.round((Color.blue(i6) * f7) + (Color.blue(i7) * f6)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m9692b(boolean r10) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.C1691b.m9692b(boolean):void");
    }

    /* renamed from: c */
    private void m9693c() {
        m9698g(this.f8014b);
    }

    /* renamed from: c0 */
    private static boolean m9694c0(Rect rect, int i6, int i7, int i8, int i9) {
        return rect.left == i6 && rect.top == i7 && rect.right == i8 && rect.bottom == i9;
    }

    /* renamed from: d */
    private float m9695d(float f6) {
        float f7 = this.f8020e;
        return f6 <= f7 ? C3008b.m15245b(1.0f, 0.0f, this.f8018d, f7, f6) : C3008b.m15245b(0.0f, 1.0f, f7, 1.0f, f6);
    }

    /* renamed from: e */
    private float m9696e() {
        float f6 = this.f8018d;
        return f6 + ((1.0f - f6) * 0.5f);
    }

    /* renamed from: f */
    private boolean m9697f(CharSequence charSequence) {
        boolean m9687U = m9687U();
        return this.f7995J ? m9688W(charSequence, m9687U) : m9687U;
    }

    /* renamed from: g */
    private void m9698g(float f6) {
        float f7;
        m9685S(f6);
        if (!this.f8016c) {
            this.f8051u = m9689X(this.f8048s, this.f8050t, f6, this.f8009X);
            this.f8052v = m9689X(this.f8044q, this.f8046r, f6, this.f8009X);
            m9680C0(f6);
            f7 = f6;
        } else if (f6 < this.f8020e) {
            this.f8051u = this.f8048s;
            this.f8052v = this.f8044q;
            m9680C0(0.0f);
            f7 = 0.0f;
        } else {
            this.f8051u = this.f8050t;
            this.f8052v = this.f8046r - Math.max(0, this.f8022f);
            m9680C0(1.0f);
            f7 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C3008b.f13145b;
        m9700h0(1.0f - m9689X(0.0f, 1.0f, 1.0f - f6, timeInterpolator));
        m9708s0(m9689X(1.0f, 0.0f, f6, timeInterpolator));
        if (this.f8040o != this.f8038n) {
            this.f8007V.setColor(m9691a(m9712y(), m9768w(), f7));
        } else {
            this.f8007V.setColor(m9768w());
        }
        float f8 = this.f8027h0;
        float f9 = this.f8029i0;
        if (f8 != f9) {
            this.f8007V.setLetterSpacing(m9689X(f9, f8, f6, timeInterpolator));
        } else {
            this.f8007V.setLetterSpacing(f8);
        }
        this.f8001P = m9689X(this.f8019d0, this.f8011Z, f6, null);
        this.f8002Q = m9689X(this.f8021e0, this.f8013a0, f6, null);
        this.f8003R = m9689X(this.f8023f0, this.f8015b0, f6, null);
        int m9691a = m9691a(m9710x(this.f8025g0), m9710x(this.f8017c0), f6);
        this.f8004S = m9691a;
        this.f8007V.setShadowLayer(this.f8001P, this.f8002Q, this.f8003R, m9691a);
        if (this.f8016c) {
            this.f8007V.setAlpha((int) (m9695d(f6) * this.f8007V.getAlpha()));
        }
        C0664b1.m3620l0(this.f8012a);
    }

    /* renamed from: h */
    private void m9699h(float f6) {
        m9701i(f6, false);
    }

    /* renamed from: h0 */
    private void m9700h0(float f6) {
        this.f8037m0 = f6;
        C0664b1.m3620l0(this.f8012a);
    }

    /* renamed from: i */
    private void m9701i(float f6, boolean z5) {
        float f7;
        float f8;
        Typeface typeface;
        if (this.f7992G == null) {
            return;
        }
        float width = this.f8026h.width();
        float width2 = this.f8024g.width();
        if (m9686T(f6, 1.0f)) {
            f7 = this.f8036m;
            f8 = this.f8027h0;
            this.f7999N = 1.0f;
            typeface = this.f8053w;
        } else {
            float f9 = this.f8034l;
            float f10 = this.f8029i0;
            Typeface typeface2 = this.f8056z;
            if (m9686T(f6, 0.0f)) {
                this.f7999N = 1.0f;
            } else {
                this.f7999N = m9689X(this.f8034l, this.f8036m, f6, this.f8010Y) / this.f8034l;
            }
            float f11 = this.f8036m / this.f8034l;
            width = (!z5 && width2 * f11 > width) ? Math.min(width / f11, width2) : width2;
            f7 = f9;
            f8 = f10;
            typeface = typeface2;
        }
        if (width > 0.0f) {
            boolean z6 = this.f8000O != f7;
            boolean z7 = this.f8031j0 != f8;
            boolean z8 = this.f7988C != typeface;
            StaticLayout staticLayout = this.f8033k0;
            boolean z9 = z6 || z7 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z8 || this.f8006U;
            this.f8000O = f7;
            this.f8031j0 = f8;
            this.f7988C = typeface;
            this.f8006U = false;
            this.f8007V.setLinearText(this.f7999N != 1.0f);
            r5 = z9;
        }
        if (this.f7993H == null || r5) {
            this.f8007V.setTextSize(this.f8000O);
            this.f8007V.setTypeface(this.f7988C);
            this.f8007V.setLetterSpacing(this.f8031j0);
            this.f7994I = m9697f(this.f7992G);
            StaticLayout m9703k = m9703k(m9682O0() ? this.f8043p0 : 1, width, this.f7994I);
            this.f8033k0 = m9703k;
            this.f7993H = m9703k.getText();
        }
    }

    /* renamed from: j */
    private void m9702j() {
        Bitmap bitmap = this.f7997L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f7997L = null;
        }
    }

    /* renamed from: k */
    private StaticLayout m9703k(int i6, float f6, boolean z5) {
        StaticLayout staticLayout = null;
        try {
            staticLayout = StaticLayoutBuilderCompat.m9639c(this.f7992G, this.f8007V, (int) f6).m9642e(this.f7991F).m9645h(z5).m9641d(i6 == 1 ? Layout.Alignment.ALIGN_NORMAL : m9681M()).m9644g(false).m9647j(i6).m9646i(this.f8045q0, this.f8047r0).m9643f(this.f8049s0).m9648k(null).m9640a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e6) {
            Log.e("CollapsingTextHelper", e6.getCause().getMessage(), e6);
        }
        return (StaticLayout) C0622h.m3361f(staticLayout);
    }

    /* renamed from: m */
    private void m9704m(Canvas canvas, float f6, float f7) {
        int alpha = this.f8007V.getAlpha();
        canvas.translate(f6, f7);
        float f8 = alpha;
        this.f8007V.setAlpha((int) (this.f8039n0 * f8));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            TextPaint textPaint = this.f8007V;
            textPaint.setShadowLayer(this.f8001P, this.f8002Q, this.f8003R, C3322a.m16666a(this.f8004S, textPaint.getAlpha()));
        }
        this.f8033k0.draw(canvas);
        this.f8007V.setAlpha((int) (this.f8037m0 * f8));
        if (i6 >= 31) {
            TextPaint textPaint2 = this.f8007V;
            textPaint2.setShadowLayer(this.f8001P, this.f8002Q, this.f8003R, C3322a.m16666a(this.f8004S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f8033k0.getLineBaseline(0);
        CharSequence charSequence = this.f8041o0;
        float f9 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f9, this.f8007V);
        if (i6 >= 31) {
            this.f8007V.setShadowLayer(this.f8001P, this.f8002Q, this.f8003R, this.f8004S);
        }
        if (this.f8016c) {
            return;
        }
        String trim = this.f8041o0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.f8007V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f8033k0.getLineEnd(0), str.length()), 0.0f, f9, (Paint) this.f8007V);
    }

    /* renamed from: m0 */
    private boolean m9705m0(Typeface typeface) {
        C0011a c0011a = this.f7990E;
        if (c0011a != null) {
            c0011a.m93c();
        }
        if (this.f8055y == typeface) {
            return false;
        }
        this.f8055y = typeface;
        Typeface m134b = C0020j.m134b(this.f8012a.getContext().getResources().getConfiguration(), typeface);
        this.f8054x = m134b;
        if (m134b == null) {
            m134b = this.f8055y;
        }
        this.f8053w = m134b;
        return true;
    }

    /* renamed from: n */
    private void m9706n() {
        if (this.f7997L != null || this.f8024g.isEmpty() || TextUtils.isEmpty(this.f7993H)) {
            return;
        }
        m9698g(0.0f);
        int width = this.f8033k0.getWidth();
        int height = this.f8033k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f7997L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f8033k0.draw(new Canvas(this.f7997L));
        if (this.f7998M == null) {
            this.f7998M = new Paint(3);
        }
    }

    /* renamed from: s */
    private float m9707s(int i6, int i7) {
        return (i7 == 17 || (i7 & 7) == 1) ? (i6 / 2.0f) - (this.f8035l0 / 2.0f) : ((i7 & 8388613) == 8388613 || (i7 & 5) == 5) ? this.f7994I ? this.f8026h.left : this.f8026h.right - this.f8035l0 : this.f7994I ? this.f8026h.right - this.f8035l0 : this.f8026h.left;
    }

    /* renamed from: s0 */
    private void m9708s0(float f6) {
        this.f8039n0 = f6;
        C0664b1.m3620l0(this.f8012a);
    }

    /* renamed from: t */
    private float m9709t(RectF rectF, int i6, int i7) {
        return (i7 == 17 || (i7 & 7) == 1) ? (i6 / 2.0f) + (this.f8035l0 / 2.0f) : ((i7 & 8388613) == 8388613 || (i7 & 5) == 5) ? this.f7994I ? rectF.left + this.f8035l0 : this.f8026h.right : this.f7994I ? this.f8026h.right : rectF.left + this.f8035l0;
    }

    /* renamed from: x */
    private int m9710x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f8005T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: x0 */
    private boolean m9711x0(Typeface typeface) {
        C0011a c0011a = this.f7989D;
        if (c0011a != null) {
            c0011a.m93c();
        }
        if (this.f7987B == typeface) {
            return false;
        }
        this.f7987B = typeface;
        Typeface m134b = C0020j.m134b(this.f8012a.getContext().getResources().getConfiguration(), typeface);
        this.f7986A = m134b;
        if (m134b == null) {
            m134b = this.f7987B;
        }
        this.f8056z = m134b;
        return true;
    }

    /* renamed from: y */
    private int m9712y() {
        return m9710x(this.f8038n);
    }

    /* renamed from: A */
    public float m9713A() {
        m9684Q(this.f8008W);
        return (-this.f8008W.ascent()) + this.f8008W.descent();
    }

    /* renamed from: A0 */
    public void m9714A0(float f6) {
        this.f8018d = f6;
        this.f8020e = m9696e();
    }

    /* renamed from: B */
    public int m9715B() {
        return this.f8030j;
    }

    /* renamed from: B0 */
    public void m9716B0(int i6) {
        this.f8049s0 = i6;
    }

    /* renamed from: C */
    public float m9717C() {
        m9684Q(this.f8008W);
        return -this.f8008W.ascent();
    }

    /* renamed from: D */
    public float m9718D() {
        return this.f8034l;
    }

    /* renamed from: D0 */
    public void m9719D0(float f6) {
        this.f8045q0 = f6;
    }

    /* renamed from: E */
    public Typeface m9720E() {
        Typeface typeface = this.f8056z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: E0 */
    public void m9721E0(float f6) {
        this.f8047r0 = f6;
    }

    /* renamed from: F */
    public float m9722F() {
        return this.f8014b;
    }

    /* renamed from: F0 */
    public void m9723F0(int i6) {
        if (i6 != this.f8043p0) {
            this.f8043p0 = i6;
            m9702j();
            m9743a0();
        }
    }

    /* renamed from: G */
    public float m9724G() {
        return this.f8020e;
    }

    /* renamed from: G0 */
    public void m9725G0(TimeInterpolator timeInterpolator) {
        this.f8009X = timeInterpolator;
        m9743a0();
    }

    /* renamed from: H */
    public int m9726H() {
        return this.f8049s0;
    }

    /* renamed from: H0 */
    public void m9727H0(boolean z5) {
        this.f7995J = z5;
    }

    /* renamed from: I */
    public int m9728I() {
        StaticLayout staticLayout = this.f8033k0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    /* renamed from: I0 */
    public final boolean m9729I0(int[] iArr) {
        this.f8005T = iArr;
        if (!m9741V()) {
            return false;
        }
        m9743a0();
        return true;
    }

    /* renamed from: J */
    public float m9730J() {
        return this.f8033k0.getSpacingAdd();
    }

    /* renamed from: J0 */
    public void m9731J0(InterfaceC1716w interfaceC1716w) {
        if (interfaceC1716w != null) {
            m9744b0(true);
        }
    }

    /* renamed from: K */
    public float m9732K() {
        return this.f8033k0.getSpacingMultiplier();
    }

    /* renamed from: K0 */
    public void m9733K0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f7992G, charSequence)) {
            this.f7992G = charSequence;
            this.f7993H = null;
            m9702j();
            m9743a0();
        }
    }

    /* renamed from: L */
    public int m9734L() {
        return this.f8043p0;
    }

    /* renamed from: L0 */
    public void m9735L0(TimeInterpolator timeInterpolator) {
        this.f8010Y = timeInterpolator;
        m9743a0();
    }

    /* renamed from: M0 */
    public void m9736M0(TextUtils.TruncateAt truncateAt) {
        this.f7991F = truncateAt;
        m9743a0();
    }

    /* renamed from: N */
    public TimeInterpolator m9737N() {
        return this.f8009X;
    }

    /* renamed from: N0 */
    public void m9738N0(Typeface typeface) {
        boolean m9705m0 = m9705m0(typeface);
        boolean m9711x0 = m9711x0(typeface);
        if (m9705m0 || m9711x0) {
            m9743a0();
        }
    }

    /* renamed from: O */
    public CharSequence m9739O() {
        return this.f7992G;
    }

    /* renamed from: R */
    public TextUtils.TruncateAt m9740R() {
        return this.f7991F;
    }

    /* renamed from: V */
    public final boolean m9741V() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f8040o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f8038n) != null && colorStateList.isStateful());
    }

    /* renamed from: Y */
    public void m9742Y(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f8055y;
            if (typeface != null) {
                this.f8054x = C0020j.m134b(configuration, typeface);
            }
            Typeface typeface2 = this.f7987B;
            if (typeface2 != null) {
                this.f7986A = C0020j.m134b(configuration, typeface2);
            }
            Typeface typeface3 = this.f8054x;
            if (typeface3 == null) {
                typeface3 = this.f8055y;
            }
            this.f8053w = typeface3;
            Typeface typeface4 = this.f7986A;
            if (typeface4 == null) {
                typeface4 = this.f7987B;
            }
            this.f8056z = typeface4;
            m9744b0(true);
        }
    }

    /* renamed from: a0 */
    public void m9743a0() {
        m9744b0(false);
    }

    /* renamed from: b0 */
    public void m9744b0(boolean z5) {
        if ((this.f8012a.getHeight() <= 0 || this.f8012a.getWidth() <= 0) && !z5) {
            return;
        }
        m9692b(z5);
        m9693c();
    }

    /* renamed from: d0 */
    public void m9745d0(ColorStateList colorStateList) {
        if (this.f8040o == colorStateList && this.f8038n == colorStateList) {
            return;
        }
        this.f8040o = colorStateList;
        this.f8038n = colorStateList;
        m9743a0();
    }

    /* renamed from: e0 */
    public void m9746e0(int i6, int i7, int i8, int i9) {
        if (m9694c0(this.f8026h, i6, i7, i8, i9)) {
            return;
        }
        this.f8026h.set(i6, i7, i8, i9);
        this.f8006U = true;
    }

    /* renamed from: f0 */
    public void m9747f0(Rect rect) {
        m9746e0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g0 */
    public void m9748g0(int i6) {
        C0015e c0015e = new C0015e(this.f8012a.getContext(), i6);
        if (c0015e.m121i() != null) {
            this.f8040o = c0015e.m121i();
        }
        if (c0015e.m122j() != 0.0f) {
            this.f8036m = c0015e.m122j();
        }
        ColorStateList colorStateList = c0015e.f129c;
        if (colorStateList != null) {
            this.f8017c0 = colorStateList;
        }
        this.f8013a0 = c0015e.f134h;
        this.f8015b0 = c0015e.f135i;
        this.f8011Z = c0015e.f136j;
        this.f8027h0 = c0015e.f138l;
        C0011a c0011a = this.f7990E;
        if (c0011a != null) {
            c0011a.m93c();
        }
        this.f7990E = new C0011a(new a(), c0015e.m117e());
        c0015e.m119g(this.f8012a.getContext(), this.f7990E);
        m9743a0();
    }

    /* renamed from: i0 */
    public void m9749i0(ColorStateList colorStateList) {
        if (this.f8040o != colorStateList) {
            this.f8040o = colorStateList;
            m9743a0();
        }
    }

    /* renamed from: j0 */
    public void m9750j0(int i6) {
        if (this.f8032k != i6) {
            this.f8032k = i6;
            m9743a0();
        }
    }

    /* renamed from: k0 */
    public void m9751k0(float f6) {
        if (this.f8036m != f6) {
            this.f8036m = f6;
            m9743a0();
        }
    }

    /* renamed from: l */
    public void m9752l(Canvas canvas) {
        int save = canvas.save();
        if (this.f7993H == null || this.f8028i.width() <= 0.0f || this.f8028i.height() <= 0.0f) {
            return;
        }
        this.f8007V.setTextSize(this.f8000O);
        float f6 = this.f8051u;
        float f7 = this.f8052v;
        boolean z5 = this.f7996K && this.f7997L != null;
        float f8 = this.f7999N;
        if (f8 != 1.0f && !this.f8016c) {
            canvas.scale(f8, f8, f6, f7);
        }
        if (z5) {
            canvas.drawBitmap(this.f7997L, f6, f7, this.f7998M);
            canvas.restoreToCount(save);
            return;
        }
        if (!m9682O0() || (this.f8016c && this.f8014b <= this.f8020e)) {
            canvas.translate(f6, f7);
            this.f8033k0.draw(canvas);
        } else {
            m9704m(canvas, this.f8051u - this.f8033k0.getLineStart(0), f7);
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: l0 */
    public void m9753l0(Typeface typeface) {
        if (m9705m0(typeface)) {
            m9743a0();
        }
    }

    /* renamed from: n0 */
    public void m9754n0(int i6) {
        this.f8022f = i6;
    }

    /* renamed from: o */
    public void m9755o(RectF rectF, int i6, int i7) {
        this.f7994I = m9697f(this.f7992G);
        rectF.left = Math.max(m9707s(i6, i7), this.f8026h.left);
        rectF.top = this.f8026h.top;
        rectF.right = Math.min(m9709t(rectF, i6, i7), this.f8026h.right);
        rectF.bottom = this.f8026h.top + m9761r();
    }

    /* renamed from: o0 */
    public void m9756o0(int i6, int i7, int i8, int i9) {
        if (m9694c0(this.f8024g, i6, i7, i8, i9)) {
            return;
        }
        this.f8024g.set(i6, i7, i8, i9);
        this.f8006U = true;
    }

    /* renamed from: p */
    public ColorStateList m9757p() {
        return this.f8040o;
    }

    /* renamed from: p0 */
    public void m9758p0(Rect rect) {
        m9756o0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: q */
    public int m9759q() {
        return this.f8032k;
    }

    /* renamed from: q0 */
    public void m9760q0(float f6) {
        if (this.f8029i0 != f6) {
            this.f8029i0 = f6;
            m9743a0();
        }
    }

    /* renamed from: r */
    public float m9761r() {
        m9683P(this.f8008W);
        return -this.f8008W.ascent();
    }

    /* renamed from: r0 */
    public void m9762r0(int i6) {
        C0015e c0015e = new C0015e(this.f8012a.getContext(), i6);
        if (c0015e.m121i() != null) {
            this.f8038n = c0015e.m121i();
        }
        if (c0015e.m122j() != 0.0f) {
            this.f8034l = c0015e.m122j();
        }
        ColorStateList colorStateList = c0015e.f129c;
        if (colorStateList != null) {
            this.f8025g0 = colorStateList;
        }
        this.f8021e0 = c0015e.f134h;
        this.f8023f0 = c0015e.f135i;
        this.f8019d0 = c0015e.f136j;
        this.f8029i0 = c0015e.f138l;
        C0011a c0011a = this.f7989D;
        if (c0011a != null) {
            c0011a.m93c();
        }
        this.f7989D = new C0011a(new b(), c0015e.m117e());
        c0015e.m119g(this.f8012a.getContext(), this.f7989D);
        m9743a0();
    }

    /* renamed from: t0 */
    public void m9763t0(ColorStateList colorStateList) {
        if (this.f8038n != colorStateList) {
            this.f8038n = colorStateList;
            m9743a0();
        }
    }

    /* renamed from: u */
    public float m9764u() {
        return this.f8036m;
    }

    /* renamed from: u0 */
    public void m9765u0(int i6) {
        if (this.f8030j != i6) {
            this.f8030j = i6;
            m9743a0();
        }
    }

    /* renamed from: v */
    public Typeface m9766v() {
        Typeface typeface = this.f8053w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: v0 */
    public void m9767v0(float f6) {
        if (this.f8034l != f6) {
            this.f8034l = f6;
            m9743a0();
        }
    }

    /* renamed from: w */
    public int m9768w() {
        return m9710x(this.f8040o);
    }

    /* renamed from: w0 */
    public void m9769w0(Typeface typeface) {
        if (m9711x0(typeface)) {
            m9743a0();
        }
    }

    /* renamed from: y0 */
    public void m9770y0(float f6) {
        float m16975a = C3425a.m16975a(f6, 0.0f, 1.0f);
        if (m16975a != this.f8014b) {
            this.f8014b = m16975a;
            m9693c();
        }
    }

    /* renamed from: z */
    public int m9771z() {
        return this.f8042p;
    }

    /* renamed from: z0 */
    public void m9772z0(boolean z5) {
        this.f8016c = z5;
    }
}
