package p026d3;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.graphics.drawable.InterfaceC0553q;
import androidx.core.util.C0617c;
import java.util.BitSet;
import p018c3.C1380a;
import p026d3.C2370m;
import p026d3.C2371n;
import p026d3.C2372o;
import p088m2.C2969c;
import p128s2.C3322a;
import p140u2.C3380d;
import p146v2.C3433a;

/* renamed from: d3.h */
/* loaded from: classes.dex */
public class C2365h extends Drawable implements InterfaceC0553q, InterfaceC2373p {

    /* renamed from: B */
    private static final String f11416B = "h";

    /* renamed from: C */
    private static final Paint f11417C;

    /* renamed from: A */
    private boolean f11418A;

    /* renamed from: c */
    private c f11419c;

    /* renamed from: f */
    private final C2372o.g[] f11420f;

    /* renamed from: g */
    private final C2372o.g[] f11421g;

    /* renamed from: h */
    private final BitSet f11422h;

    /* renamed from: i */
    private boolean f11423i;

    /* renamed from: j */
    private final Matrix f11424j;

    /* renamed from: k */
    private final Path f11425k;

    /* renamed from: l */
    private final Path f11426l;

    /* renamed from: m */
    private final RectF f11427m;

    /* renamed from: n */
    private final RectF f11428n;

    /* renamed from: o */
    private final Region f11429o;

    /* renamed from: p */
    private final Region f11430p;

    /* renamed from: q */
    private C2370m f11431q;

    /* renamed from: r */
    private final Paint f11432r;

    /* renamed from: s */
    private final Paint f11433s;

    /* renamed from: t */
    private final C1380a f11434t;

    /* renamed from: u */
    private final C2371n.b f11435u;

    /* renamed from: v */
    private final C2371n f11436v;

    /* renamed from: w */
    private PorterDuffColorFilter f11437w;

    /* renamed from: x */
    private PorterDuffColorFilter f11438x;

    /* renamed from: y */
    private int f11439y;

    /* renamed from: z */
    private final RectF f11440z;

    /* renamed from: d3.h$a */
    class a implements C2371n.b {
        a() {
        }

        @Override // p026d3.C2371n.b
        /* renamed from: a */
        public void mo12805a(C2372o c2372o, Matrix matrix, int i6) {
            C2365h.this.f11422h.set(i6 + 4, c2372o.m12902e());
            C2365h.this.f11421g[i6] = c2372o.m12903f(matrix);
        }

        @Override // p026d3.C2371n.b
        /* renamed from: b */
        public void mo12806b(C2372o c2372o, Matrix matrix, int i6) {
            C2365h.this.f11422h.set(i6, c2372o.m12902e());
            C2365h.this.f11420f[i6] = c2372o.m12903f(matrix);
        }
    }

    /* renamed from: d3.h$b */
    class b implements C2370m.c {

        /* renamed from: a */
        final /* synthetic */ float f11442a;

        b(float f6) {
            this.f11442a = f6;
        }

        @Override // p026d3.C2370m.c
        /* renamed from: a */
        public InterfaceC2360c mo12807a(InterfaceC2360c interfaceC2360c) {
            return interfaceC2360c instanceof C2368k ? interfaceC2360c : new C2359b(this.f11442a, interfaceC2360c);
        }
    }

    /* renamed from: d3.h$c */
    static final class c extends Drawable.ConstantState {

        /* renamed from: a */
        public C2370m f11444a;

        /* renamed from: b */
        public C3433a f11445b;

        /* renamed from: c */
        public ColorFilter f11446c;

        /* renamed from: d */
        public ColorStateList f11447d;

        /* renamed from: e */
        public ColorStateList f11448e;

        /* renamed from: f */
        public ColorStateList f11449f;

        /* renamed from: g */
        public ColorStateList f11450g;

        /* renamed from: h */
        public PorterDuff.Mode f11451h;

        /* renamed from: i */
        public Rect f11452i;

        /* renamed from: j */
        public float f11453j;

        /* renamed from: k */
        public float f11454k;

        /* renamed from: l */
        public float f11455l;

        /* renamed from: m */
        public int f11456m;

        /* renamed from: n */
        public float f11457n;

        /* renamed from: o */
        public float f11458o;

        /* renamed from: p */
        public float f11459p;

        /* renamed from: q */
        public int f11460q;

        /* renamed from: r */
        public int f11461r;

        /* renamed from: s */
        public int f11462s;

        /* renamed from: t */
        public int f11463t;

        /* renamed from: u */
        public boolean f11464u;

        /* renamed from: v */
        public Paint.Style f11465v;

        public c(c cVar) {
            this.f11447d = null;
            this.f11448e = null;
            this.f11449f = null;
            this.f11450g = null;
            this.f11451h = PorterDuff.Mode.SRC_IN;
            this.f11452i = null;
            this.f11453j = 1.0f;
            this.f11454k = 1.0f;
            this.f11456m = 255;
            this.f11457n = 0.0f;
            this.f11458o = 0.0f;
            this.f11459p = 0.0f;
            this.f11460q = 0;
            this.f11461r = 0;
            this.f11462s = 0;
            this.f11463t = 0;
            this.f11464u = false;
            this.f11465v = Paint.Style.FILL_AND_STROKE;
            this.f11444a = cVar.f11444a;
            this.f11445b = cVar.f11445b;
            this.f11455l = cVar.f11455l;
            this.f11446c = cVar.f11446c;
            this.f11447d = cVar.f11447d;
            this.f11448e = cVar.f11448e;
            this.f11451h = cVar.f11451h;
            this.f11450g = cVar.f11450g;
            this.f11456m = cVar.f11456m;
            this.f11453j = cVar.f11453j;
            this.f11462s = cVar.f11462s;
            this.f11460q = cVar.f11460q;
            this.f11464u = cVar.f11464u;
            this.f11454k = cVar.f11454k;
            this.f11457n = cVar.f11457n;
            this.f11458o = cVar.f11458o;
            this.f11459p = cVar.f11459p;
            this.f11461r = cVar.f11461r;
            this.f11463t = cVar.f11463t;
            this.f11449f = cVar.f11449f;
            this.f11465v = cVar.f11465v;
            if (cVar.f11452i != null) {
                this.f11452i = new Rect(cVar.f11452i);
            }
        }

        public c(C2370m c2370m, C3433a c3433a) {
            this.f11447d = null;
            this.f11448e = null;
            this.f11449f = null;
            this.f11450g = null;
            this.f11451h = PorterDuff.Mode.SRC_IN;
            this.f11452i = null;
            this.f11453j = 1.0f;
            this.f11454k = 1.0f;
            this.f11456m = 255;
            this.f11457n = 0.0f;
            this.f11458o = 0.0f;
            this.f11459p = 0.0f;
            this.f11460q = 0;
            this.f11461r = 0;
            this.f11462s = 0;
            this.f11463t = 0;
            this.f11464u = false;
            this.f11465v = Paint.Style.FILL_AND_STROKE;
            this.f11444a = c2370m;
            this.f11445b = c3433a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2365h c2365h = new C2365h(this, null);
            c2365h.f11423i = true;
            return c2365h;
        }
    }

    static {
        Paint paint = new Paint(1);
        f11417C = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C2365h() {
        this(new C2370m());
    }

    public C2365h(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(C2370m.m12819e(context, attributeSet, i6, i7).m12863m());
    }

    private C2365h(c cVar) {
        this.f11420f = new C2372o.g[4];
        this.f11421g = new C2372o.g[4];
        this.f11422h = new BitSet(8);
        this.f11424j = new Matrix();
        this.f11425k = new Path();
        this.f11426l = new Path();
        this.f11427m = new RectF();
        this.f11428n = new RectF();
        this.f11429o = new Region();
        this.f11430p = new Region();
        Paint paint = new Paint(1);
        this.f11432r = paint;
        Paint paint2 = new Paint(1);
        this.f11433s = paint2;
        this.f11434t = new C1380a();
        this.f11436v = Looper.getMainLooper().getThread() == Thread.currentThread() ? C2371n.m12884k() : new C2371n();
        this.f11440z = new RectF();
        this.f11418A = true;
        this.f11419c = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m12760o0();
        m12758n0(getState());
        this.f11435u = new a();
    }

    /* synthetic */ C2365h(c cVar, a aVar) {
        this(cVar);
    }

    public C2365h(C2370m c2370m) {
        this(new c(c2370m, null));
    }

    /* renamed from: G */
    private float m12739G() {
        if (m12742P()) {
            return this.f11433s.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: N */
    private boolean m12740N() {
        c cVar = this.f11419c;
        int i6 = cVar.f11460q;
        return i6 != 1 && cVar.f11461r > 0 && (i6 == 2 || m12779X());
    }

    /* renamed from: O */
    private boolean m12741O() {
        Paint.Style style = this.f11419c.f11465v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: P */
    private boolean m12742P() {
        Paint.Style style = this.f11419c.f11465v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f11433s.getStrokeWidth() > 0.0f;
    }

    /* renamed from: R */
    private void m12743R() {
        super.invalidateSelf();
    }

    /* renamed from: U */
    private void m12744U(Canvas canvas) {
        if (m12740N()) {
            canvas.save();
            m12746W(canvas);
            if (this.f11418A) {
                int width = (int) (this.f11440z.width() - getBounds().width());
                int height = (int) (this.f11440z.height() - getBounds().height());
                if (width < 0 || height < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap createBitmap = Bitmap.createBitmap(((int) this.f11440z.width()) + (this.f11419c.f11461r * 2) + width, ((int) this.f11440z.height()) + (this.f11419c.f11461r * 2) + height, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f6 = (getBounds().left - this.f11419c.f11461r) - width;
                float f7 = (getBounds().top - this.f11419c.f11461r) - height;
                canvas2.translate(-f6, -f7);
                m12757n(canvas2);
                canvas.drawBitmap(createBitmap, f6, f7, (Paint) null);
                createBitmap.recycle();
            } else {
                m12757n(canvas);
            }
            canvas.restore();
        }
    }

    /* renamed from: V */
    private static int m12745V(int i6, int i7) {
        return (i6 * (i7 + (i7 >>> 7))) >>> 8;
    }

    /* renamed from: W */
    private void m12746W(Canvas canvas) {
        canvas.translate(m12765B(), m12766C());
    }

    /* renamed from: f */
    private PorterDuffColorFilter m12751f(Paint paint, boolean z5) {
        if (!z5) {
            return null;
        }
        int color = paint.getColor();
        int m12794l = m12794l(color);
        this.f11439y = m12794l;
        if (m12794l != color) {
            return new PorterDuffColorFilter(m12794l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* renamed from: g */
    private void m12752g(RectF rectF, Path path) {
        m12789h(rectF, path);
        if (this.f11419c.f11453j != 1.0f) {
            this.f11424j.reset();
            Matrix matrix = this.f11424j;
            float f6 = this.f11419c.f11453j;
            matrix.setScale(f6, f6, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f11424j);
        }
        path.computeBounds(this.f11440z, true);
    }

    /* renamed from: i */
    private void m12753i() {
        C2370m m12839y = m12768E().m12839y(new b(-m12739G()));
        this.f11431q = m12839y;
        this.f11436v.m12888d(m12839y, this.f11419c.f11454k, m12763v(), this.f11426l);
    }

    /* renamed from: j */
    private PorterDuffColorFilter m12754j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z5) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z5) {
            colorForState = m12794l(colorForState);
        }
        this.f11439y = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: k */
    private PorterDuffColorFilter m12755k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z5) {
        return (colorStateList == null || mode == null) ? m12751f(paint, z5) : m12754j(colorStateList, mode, z5);
    }

    /* renamed from: m */
    public static C2365h m12756m(Context context, float f6) {
        int m16668c = C3322a.m16668c(context, C2969c.colorSurface, C2365h.class.getSimpleName());
        C2365h c2365h = new C2365h();
        c2365h.m12776Q(context);
        c2365h.m12783b0(ColorStateList.valueOf(m16668c));
        c2365h.m12782a0(f6);
        return c2365h;
    }

    /* renamed from: n */
    private void m12757n(Canvas canvas) {
        if (this.f11422h.cardinality() > 0) {
            Log.w(f11416B, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f11419c.f11462s != 0) {
            canvas.drawPath(this.f11425k, this.f11434t.m7576c());
        }
        for (int i6 = 0; i6 < 4; i6++) {
            this.f11420f[i6].m12938b(this.f11434t, this.f11419c.f11461r, canvas);
            this.f11421g[i6].m12938b(this.f11434t, this.f11419c.f11461r, canvas);
        }
        if (this.f11418A) {
            int m12765B = m12765B();
            int m12766C = m12766C();
            canvas.translate(-m12765B, -m12766C);
            canvas.drawPath(this.f11425k, f11417C);
            canvas.translate(m12765B, m12766C);
        }
    }

    /* renamed from: n0 */
    private boolean m12758n0(int[] iArr) {
        boolean z5;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f11419c.f11447d == null || color2 == (colorForState2 = this.f11419c.f11447d.getColorForState(iArr, (color2 = this.f11432r.getColor())))) {
            z5 = false;
        } else {
            this.f11432r.setColor(colorForState2);
            z5 = true;
        }
        if (this.f11419c.f11448e == null || color == (colorForState = this.f11419c.f11448e.getColorForState(iArr, (color = this.f11433s.getColor())))) {
            return z5;
        }
        this.f11433s.setColor(colorForState);
        return true;
    }

    /* renamed from: o */
    private void m12759o(Canvas canvas) {
        m12762q(canvas, this.f11432r, this.f11425k, this.f11419c.f11444a, m12800u());
    }

    /* renamed from: o0 */
    private boolean m12760o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f11437w;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f11438x;
        c cVar = this.f11419c;
        this.f11437w = m12755k(cVar.f11450g, cVar.f11451h, this.f11432r, true);
        c cVar2 = this.f11419c;
        this.f11438x = m12755k(cVar2.f11449f, cVar2.f11451h, this.f11433s, false);
        c cVar3 = this.f11419c;
        if (cVar3.f11464u) {
            this.f11434t.m7577d(cVar3.f11450g.getColorForState(getState(), 0));
        }
        return (C0617c.m3349a(porterDuffColorFilter, this.f11437w) && C0617c.m3349a(porterDuffColorFilter2, this.f11438x)) ? false : true;
    }

    /* renamed from: p0 */
    private void m12761p0() {
        float m12775M = m12775M();
        this.f11419c.f11461r = (int) Math.ceil(0.75f * m12775M);
        this.f11419c.f11462s = (int) Math.ceil(m12775M * 0.25f);
        m12760o0();
        m12743R();
    }

    /* renamed from: q */
    private void m12762q(Canvas canvas, Paint paint, Path path, C2370m c2370m, RectF rectF) {
        if (!c2370m.m12835u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float mo12735a = c2370m.m12834t().mo12735a(rectF) * this.f11419c.f11454k;
            canvas.drawRoundRect(rectF, mo12735a, mo12735a, paint);
        }
    }

    /* renamed from: v */
    private RectF m12763v() {
        this.f11428n.set(m12800u());
        float m12739G = m12739G();
        this.f11428n.inset(m12739G, m12739G);
        return this.f11428n;
    }

    /* renamed from: A */
    public int m12764A() {
        return this.f11439y;
    }

    /* renamed from: B */
    public int m12765B() {
        c cVar = this.f11419c;
        return (int) (cVar.f11462s * Math.sin(Math.toRadians(cVar.f11463t)));
    }

    /* renamed from: C */
    public int m12766C() {
        c cVar = this.f11419c;
        return (int) (cVar.f11462s * Math.cos(Math.toRadians(cVar.f11463t)));
    }

    /* renamed from: D */
    public int m12767D() {
        return this.f11419c.f11461r;
    }

    /* renamed from: E */
    public C2370m m12768E() {
        return this.f11419c.f11444a;
    }

    /* renamed from: F */
    public ColorStateList m12769F() {
        return this.f11419c.f11448e;
    }

    /* renamed from: H */
    public float m12770H() {
        return this.f11419c.f11455l;
    }

    /* renamed from: I */
    public ColorStateList m12771I() {
        return this.f11419c.f11450g;
    }

    /* renamed from: J */
    public float m12772J() {
        return this.f11419c.f11444a.m12832r().mo12735a(m12800u());
    }

    /* renamed from: K */
    public float m12773K() {
        return this.f11419c.f11444a.m12834t().mo12735a(m12800u());
    }

    /* renamed from: L */
    public float m12774L() {
        return this.f11419c.f11459p;
    }

    /* renamed from: M */
    public float m12775M() {
        return m12801w() + m12774L();
    }

    /* renamed from: Q */
    public void m12776Q(Context context) {
        this.f11419c.f11445b = new C3433a(context);
        m12761p0();
    }

    /* renamed from: S */
    public boolean m12777S() {
        C3433a c3433a = this.f11419c.f11445b;
        return c3433a != null && c3433a.m17004e();
    }

    /* renamed from: T */
    public boolean m12778T() {
        return this.f11419c.f11444a.m12835u(m12800u());
    }

    /* renamed from: X */
    public boolean m12779X() {
        return (m12778T() || this.f11425k.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* renamed from: Y */
    public void m12780Y(float f6) {
        setShapeAppearanceModel(this.f11419c.f11444a.m12837w(f6));
    }

    /* renamed from: Z */
    public void m12781Z(InterfaceC2360c interfaceC2360c) {
        setShapeAppearanceModel(this.f11419c.f11444a.m12838x(interfaceC2360c));
    }

    /* renamed from: a0 */
    public void m12782a0(float f6) {
        c cVar = this.f11419c;
        if (cVar.f11458o != f6) {
            cVar.f11458o = f6;
            m12761p0();
        }
    }

    /* renamed from: b0 */
    public void m12783b0(ColorStateList colorStateList) {
        c cVar = this.f11419c;
        if (cVar.f11447d != colorStateList) {
            cVar.f11447d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: c0 */
    public void m12784c0(float f6) {
        c cVar = this.f11419c;
        if (cVar.f11454k != f6) {
            cVar.f11454k = f6;
            this.f11423i = true;
            invalidateSelf();
        }
    }

    /* renamed from: d0 */
    public void m12785d0(int i6, int i7, int i8, int i9) {
        c cVar = this.f11419c;
        if (cVar.f11452i == null) {
            cVar.f11452i = new Rect();
        }
        this.f11419c.f11452i.set(i6, i7, i8, i9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f11432r.setColorFilter(this.f11437w);
        int alpha = this.f11432r.getAlpha();
        this.f11432r.setAlpha(m12745V(alpha, this.f11419c.f11456m));
        this.f11433s.setColorFilter(this.f11438x);
        this.f11433s.setStrokeWidth(this.f11419c.f11455l);
        int alpha2 = this.f11433s.getAlpha();
        this.f11433s.setAlpha(m12745V(alpha2, this.f11419c.f11456m));
        if (this.f11423i) {
            m12753i();
            m12752g(m12800u(), this.f11425k);
            this.f11423i = false;
        }
        m12744U(canvas);
        if (m12741O()) {
            m12759o(canvas);
        }
        if (m12742P()) {
            mo10711r(canvas);
        }
        this.f11432r.setAlpha(alpha);
        this.f11433s.setAlpha(alpha2);
    }

    /* renamed from: e0 */
    public void m12786e0(Paint.Style style) {
        this.f11419c.f11465v = style;
        m12743R();
    }

    /* renamed from: f0 */
    public void m12787f0(float f6) {
        c cVar = this.f11419c;
        if (cVar.f11457n != f6) {
            cVar.f11457n = f6;
            m12761p0();
        }
    }

    /* renamed from: g0 */
    public void m12788g0(boolean z5) {
        this.f11418A = z5;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11419c.f11456m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11419c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f11419c.f11460q == 2) {
            return;
        }
        if (m12778T()) {
            outline.setRoundRect(getBounds(), m12772J() * this.f11419c.f11454k);
        } else {
            m12752g(m12800u(), this.f11425k);
            C3380d.m16903h(outline, this.f11425k);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f11419c.f11452i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f11429o.set(getBounds());
        m12752g(m12800u(), this.f11425k);
        this.f11430p.setPath(this.f11425k, this.f11429o);
        this.f11429o.op(this.f11430p, Region.Op.DIFFERENCE);
        return this.f11429o;
    }

    /* renamed from: h */
    protected final void m12789h(RectF rectF, Path path) {
        C2371n c2371n = this.f11436v;
        c cVar = this.f11419c;
        c2371n.m12889e(cVar.f11444a, cVar.f11454k, rectF, this.f11435u, path);
    }

    /* renamed from: h0 */
    public void m12790h0(int i6) {
        this.f11434t.m7577d(i6);
        this.f11419c.f11464u = false;
        m12743R();
    }

    /* renamed from: i0 */
    public void m12791i0(int i6) {
        c cVar = this.f11419c;
        if (cVar.f11460q != i6) {
            cVar.f11460q = i6;
            m12743R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f11423i = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f11419c.f11450g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f11419c.f11449f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f11419c.f11448e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f11419c.f11447d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j0 */
    public void m12792j0(float f6, int i6) {
        m12796m0(f6);
        m12795l0(ColorStateList.valueOf(i6));
    }

    /* renamed from: k0 */
    public void m12793k0(float f6, ColorStateList colorStateList) {
        m12796m0(f6);
        m12795l0(colorStateList);
    }

    /* renamed from: l */
    protected int m12794l(int i6) {
        float m12775M = m12775M() + m12804z();
        C3433a c3433a = this.f11419c.f11445b;
        return c3433a != null ? c3433a.m17002c(i6, m12775M) : i6;
    }

    /* renamed from: l0 */
    public void m12795l0(ColorStateList colorStateList) {
        c cVar = this.f11419c;
        if (cVar.f11448e != colorStateList) {
            cVar.f11448e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: m0 */
    public void m12796m0(float f6) {
        this.f11419c.f11455l = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f11419c = new c(this.f11419c);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f11423i = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C1717x.b
    protected boolean onStateChange(int[] iArr) {
        boolean z5 = m12758n0(iArr) || m12760o0();
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    /* renamed from: p */
    protected void m12797p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m12762q(canvas, paint, path, this.f11419c.f11444a, rectF);
    }

    /* renamed from: r */
    protected void mo10711r(Canvas canvas) {
        m12762q(canvas, this.f11433s, this.f11426l, this.f11431q, m12763v());
    }

    /* renamed from: s */
    public float m12798s() {
        return this.f11419c.f11444a.m12825j().mo12735a(m12800u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        c cVar = this.f11419c;
        if (cVar.f11456m != i6) {
            cVar.f11456m = i6;
            m12743R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11419c.f11446c = colorFilter;
        m12743R();
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        this.f11419c.f11444a = c2370m;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f11419c.f11450g = colorStateList;
        m12760o0();
        m12743R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f11419c;
        if (cVar.f11451h != mode) {
            cVar.f11451h = mode;
            m12760o0();
            m12743R();
        }
    }

    /* renamed from: t */
    public float m12799t() {
        return this.f11419c.f11444a.m12827l().mo12735a(m12800u());
    }

    /* renamed from: u */
    protected RectF m12800u() {
        this.f11427m.set(getBounds());
        return this.f11427m;
    }

    /* renamed from: w */
    public float m12801w() {
        return this.f11419c.f11458o;
    }

    /* renamed from: x */
    public ColorStateList m12802x() {
        return this.f11419c.f11447d;
    }

    /* renamed from: y */
    public float m12803y() {
        return this.f11419c.f11454k;
    }

    /* renamed from: z */
    public float m12804z() {
        return this.f11419c.f11457n;
    }
}
