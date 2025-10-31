package p029e;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import androidx.core.graphics.drawable.C0537a;

/* renamed from: e.b */
/* loaded from: classes.dex */
class C2398b extends Drawable implements Drawable.Callback {

    /* renamed from: c */
    private d f11623c;

    /* renamed from: f */
    private Rect f11624f;

    /* renamed from: g */
    private Drawable f11625g;

    /* renamed from: h */
    private Drawable f11626h;

    /* renamed from: j */
    private boolean f11628j;

    /* renamed from: l */
    private boolean f11630l;

    /* renamed from: m */
    private Runnable f11631m;

    /* renamed from: n */
    private long f11632n;

    /* renamed from: o */
    private long f11633o;

    /* renamed from: p */
    private c f11634p;

    /* renamed from: i */
    private int f11627i = 255;

    /* renamed from: k */
    private int f11629k = -1;

    /* renamed from: e.b$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2398b.this.m13065a(true);
            C2398b.this.invalidateSelf();
        }
    }

    /* renamed from: e.b$b */
    private static class b {
        /* renamed from: a */
        public static boolean m13069a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        /* renamed from: b */
        public static void m13070b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        /* renamed from: c */
        public static Resources m13071c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* renamed from: e.b$c */
    static class c implements Drawable.Callback {

        /* renamed from: c */
        private Drawable.Callback f11636c;

        c() {
        }

        /* renamed from: a */
        public Drawable.Callback m13072a() {
            Drawable.Callback callback = this.f11636c;
            this.f11636c = null;
            return callback;
        }

        /* renamed from: b */
        public c m13073b(Drawable.Callback callback) {
            this.f11636c = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            Drawable.Callback callback = this.f11636c;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j6);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f11636c;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* renamed from: e.b$d */
    static abstract class d extends Drawable.ConstantState {

        /* renamed from: A */
        int f11637A;

        /* renamed from: B */
        int f11638B;

        /* renamed from: C */
        boolean f11639C;

        /* renamed from: D */
        ColorFilter f11640D;

        /* renamed from: E */
        boolean f11641E;

        /* renamed from: F */
        ColorStateList f11642F;

        /* renamed from: G */
        PorterDuff.Mode f11643G;

        /* renamed from: H */
        boolean f11644H;

        /* renamed from: I */
        boolean f11645I;

        /* renamed from: a */
        final C2398b f11646a;

        /* renamed from: b */
        Resources f11647b;

        /* renamed from: c */
        int f11648c;

        /* renamed from: d */
        int f11649d;

        /* renamed from: e */
        int f11650e;

        /* renamed from: f */
        SparseArray<Drawable.ConstantState> f11651f;

        /* renamed from: g */
        Drawable[] f11652g;

        /* renamed from: h */
        int f11653h;

        /* renamed from: i */
        boolean f11654i;

        /* renamed from: j */
        boolean f11655j;

        /* renamed from: k */
        Rect f11656k;

        /* renamed from: l */
        boolean f11657l;

        /* renamed from: m */
        boolean f11658m;

        /* renamed from: n */
        int f11659n;

        /* renamed from: o */
        int f11660o;

        /* renamed from: p */
        int f11661p;

        /* renamed from: q */
        int f11662q;

        /* renamed from: r */
        boolean f11663r;

        /* renamed from: s */
        int f11664s;

        /* renamed from: t */
        boolean f11665t;

        /* renamed from: u */
        boolean f11666u;

        /* renamed from: v */
        boolean f11667v;

        /* renamed from: w */
        boolean f11668w;

        /* renamed from: x */
        boolean f11669x;

        /* renamed from: y */
        boolean f11670y;

        /* renamed from: z */
        int f11671z;

        d(d dVar, C2398b c2398b, Resources resources) {
            this.f11654i = false;
            this.f11657l = false;
            this.f11669x = true;
            this.f11637A = 0;
            this.f11638B = 0;
            this.f11646a = c2398b;
            this.f11647b = resources != null ? resources : dVar != null ? dVar.f11647b : null;
            int m13064f = C2398b.m13064f(resources, dVar != null ? dVar.f11648c : 0);
            this.f11648c = m13064f;
            if (dVar == null) {
                this.f11652g = new Drawable[10];
                this.f11653h = 0;
                return;
            }
            this.f11649d = dVar.f11649d;
            this.f11650e = dVar.f11650e;
            this.f11667v = true;
            this.f11668w = true;
            this.f11654i = dVar.f11654i;
            this.f11657l = dVar.f11657l;
            this.f11669x = dVar.f11669x;
            this.f11670y = dVar.f11670y;
            this.f11671z = dVar.f11671z;
            this.f11637A = dVar.f11637A;
            this.f11638B = dVar.f11638B;
            this.f11639C = dVar.f11639C;
            this.f11640D = dVar.f11640D;
            this.f11641E = dVar.f11641E;
            this.f11642F = dVar.f11642F;
            this.f11643G = dVar.f11643G;
            this.f11644H = dVar.f11644H;
            this.f11645I = dVar.f11645I;
            if (dVar.f11648c == m13064f) {
                if (dVar.f11655j) {
                    this.f11656k = dVar.f11656k != null ? new Rect(dVar.f11656k) : null;
                    this.f11655j = true;
                }
                if (dVar.f11658m) {
                    this.f11659n = dVar.f11659n;
                    this.f11660o = dVar.f11660o;
                    this.f11661p = dVar.f11661p;
                    this.f11662q = dVar.f11662q;
                    this.f11658m = true;
                }
            }
            if (dVar.f11663r) {
                this.f11664s = dVar.f11664s;
                this.f11663r = true;
            }
            if (dVar.f11665t) {
                this.f11666u = dVar.f11666u;
                this.f11665t = true;
            }
            Drawable[] drawableArr = dVar.f11652g;
            this.f11652g = new Drawable[drawableArr.length];
            this.f11653h = dVar.f11653h;
            SparseArray<Drawable.ConstantState> sparseArray = dVar.f11651f;
            this.f11651f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f11653h);
            int i6 = this.f11653h;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f11651f.put(i7, constantState);
                    } else {
                        this.f11652g[i7] = drawableArr[i7];
                    }
                }
            }
        }

        /* renamed from: e */
        private void m13074e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f11651f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i6 = 0; i6 < size; i6++) {
                    this.f11652g[this.f11651f.keyAt(i6)] = m13075s(this.f11651f.valueAt(i6).newDrawable(this.f11647b));
                }
                this.f11651f = null;
            }
        }

        /* renamed from: s */
        private Drawable m13075s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                C0537a.m3109m(drawable, this.f11671z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f11646a);
            return mutate;
        }

        /* renamed from: a */
        public final int m13076a(Drawable drawable) {
            int i6 = this.f11653h;
            if (i6 >= this.f11652g.length) {
                mo13089o(i6, i6 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f11646a);
            this.f11652g[i6] = drawable;
            this.f11653h++;
            this.f11650e = drawable.getChangingConfigurations() | this.f11650e;
            m13090p();
            this.f11656k = null;
            this.f11655j = false;
            this.f11658m = false;
            this.f11667v = false;
            return i6;
        }

        /* renamed from: b */
        final void m13077b(Resources.Theme theme) {
            if (theme != null) {
                m13074e();
                int i6 = this.f11653h;
                Drawable[] drawableArr = this.f11652g;
                for (int i7 = 0; i7 < i6; i7++) {
                    Drawable drawable = drawableArr[i7];
                    if (drawable != null && C0537a.m3098b(drawable)) {
                        C0537a.m3097a(drawableArr[i7], theme);
                        this.f11650e |= drawableArr[i7].getChangingConfigurations();
                    }
                }
                m13097y(b.m13071c(theme));
            }
        }

        /* renamed from: c */
        public boolean m13078c() {
            if (this.f11667v) {
                return this.f11668w;
            }
            m13074e();
            this.f11667v = true;
            int i6 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getConstantState() == null) {
                    this.f11668w = false;
                    return false;
                }
            }
            this.f11668w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i6 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f11651f.get(i7);
                    if (constantState != null && b.m13069a(constantState)) {
                        return true;
                    }
                } else if (C0537a.m3098b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        protected void m13079d() {
            this.f11658m = true;
            m13074e();
            int i6 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            this.f11660o = -1;
            this.f11659n = -1;
            this.f11662q = 0;
            this.f11661p = 0;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f11659n) {
                    this.f11659n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f11660o) {
                    this.f11660o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f11661p) {
                    this.f11661p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f11662q) {
                    this.f11662q = minimumHeight;
                }
            }
        }

        /* renamed from: f */
        final int m13080f() {
            return this.f11652g.length;
        }

        /* renamed from: g */
        public final Drawable m13081g(int i6) {
            int indexOfKey;
            Drawable drawable = this.f11652g[i6];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f11651f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i6)) < 0) {
                return null;
            }
            Drawable m13075s = m13075s(this.f11651f.valueAt(indexOfKey).newDrawable(this.f11647b));
            this.f11652g[i6] = m13075s;
            this.f11651f.removeAt(indexOfKey);
            if (this.f11651f.size() == 0) {
                this.f11651f = null;
            }
            return m13075s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11649d | this.f11650e;
        }

        /* renamed from: h */
        public final int m13082h() {
            return this.f11653h;
        }

        /* renamed from: i */
        public final int m13083i() {
            if (!this.f11658m) {
                m13079d();
            }
            return this.f11660o;
        }

        /* renamed from: j */
        public final int m13084j() {
            if (!this.f11658m) {
                m13079d();
            }
            return this.f11662q;
        }

        /* renamed from: k */
        public final int m13085k() {
            if (!this.f11658m) {
                m13079d();
            }
            return this.f11661p;
        }

        /* renamed from: l */
        public final Rect m13086l() {
            Rect rect = null;
            if (this.f11654i) {
                return null;
            }
            Rect rect2 = this.f11656k;
            if (rect2 != null || this.f11655j) {
                return rect2;
            }
            m13074e();
            Rect rect3 = new Rect();
            int i6 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i8 = rect3.left;
                    if (i8 > rect.left) {
                        rect.left = i8;
                    }
                    int i9 = rect3.top;
                    if (i9 > rect.top) {
                        rect.top = i9;
                    }
                    int i10 = rect3.right;
                    if (i10 > rect.right) {
                        rect.right = i10;
                    }
                    int i11 = rect3.bottom;
                    if (i11 > rect.bottom) {
                        rect.bottom = i11;
                    }
                }
            }
            this.f11655j = true;
            this.f11656k = rect;
            return rect;
        }

        /* renamed from: m */
        public final int m13087m() {
            if (!this.f11658m) {
                m13079d();
            }
            return this.f11659n;
        }

        /* renamed from: n */
        public final int m13088n() {
            if (this.f11663r) {
                return this.f11664s;
            }
            m13074e();
            int i6 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            int opacity = i6 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i7 = 1; i7 < i6; i7++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i7].getOpacity());
            }
            this.f11664s = opacity;
            this.f11663r = true;
            return opacity;
        }

        /* renamed from: o */
        public void mo13089o(int i6, int i7) {
            Drawable[] drawableArr = new Drawable[i7];
            Drawable[] drawableArr2 = this.f11652g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i6);
            }
            this.f11652g = drawableArr;
        }

        /* renamed from: p */
        void m13090p() {
            this.f11663r = false;
            this.f11665t = false;
        }

        /* renamed from: q */
        public final boolean m13091q() {
            return this.f11657l;
        }

        /* renamed from: r */
        abstract void mo13057r();

        /* renamed from: t */
        public final void m13092t(boolean z5) {
            this.f11657l = z5;
        }

        /* renamed from: u */
        public final void m13093u(int i6) {
            this.f11637A = i6;
        }

        /* renamed from: v */
        public final void m13094v(int i6) {
            this.f11638B = i6;
        }

        /* renamed from: w */
        final boolean m13095w(int i6, int i7) {
            int i8 = this.f11653h;
            Drawable[] drawableArr = this.f11652g;
            boolean z5 = false;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null) {
                    boolean m3109m = Build.VERSION.SDK_INT >= 23 ? C0537a.m3109m(drawable, i6) : false;
                    if (i9 == i7) {
                        z5 = m3109m;
                    }
                }
            }
            this.f11671z = i6;
            return z5;
        }

        /* renamed from: x */
        public final void m13096x(boolean z5) {
            this.f11654i = z5;
        }

        /* renamed from: y */
        final void m13097y(Resources resources) {
            if (resources != null) {
                this.f11647b = resources;
                int m13064f = C2398b.m13064f(resources, this.f11648c);
                int i6 = this.f11648c;
                this.f11648c = m13064f;
                if (i6 != m13064f) {
                    this.f11658m = false;
                    this.f11655j = false;
                }
            }
        }
    }

    C2398b() {
    }

    /* renamed from: d */
    private void m13062d(Drawable drawable) {
        if (this.f11634p == null) {
            this.f11634p = new c();
        }
        drawable.setCallback(this.f11634p.m13073b(drawable.getCallback()));
        try {
            if (this.f11623c.f11637A <= 0 && this.f11628j) {
                drawable.setAlpha(this.f11627i);
            }
            d dVar = this.f11623c;
            if (dVar.f11641E) {
                drawable.setColorFilter(dVar.f11640D);
            } else {
                if (dVar.f11644H) {
                    C0537a.m3111o(drawable, dVar.f11642F);
                }
                d dVar2 = this.f11623c;
                if (dVar2.f11645I) {
                    C0537a.m3112p(drawable, dVar2.f11643G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11623c.f11669x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                C0537a.m3109m(drawable, C0537a.m3102f(this));
            }
            C0537a.m3106j(drawable, this.f11623c.f11639C);
            Rect rect = this.f11624f;
            if (rect != null) {
                C0537a.m3108l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f11634p.m13072a());
        }
    }

    /* renamed from: e */
    private boolean m13063e() {
        return isAutoMirrored() && C0537a.m3102f(this) == 1;
    }

    /* renamed from: f */
    static int m13064f(Resources resources, int i6) {
        if (resources != null) {
            i6 = resources.getDisplayMetrics().densityDpi;
        }
        if (i6 == 0) {
            return 160;
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m13065a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f11628j = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f11625g
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L36
            long r9 = r13.f11632n
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L38
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L20
            int r9 = r13.f11627i
            r3.setAlpha(r9)
            goto L36
        L20:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            e.b$d r9 = r13.f11623c
            int r9 = r9.f11637A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f11627i
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L39
        L36:
            r13.f11632n = r6
        L38:
            r3 = 0
        L39:
            android.graphics.drawable.Drawable r9 = r13.f11626h
            if (r9 == 0) goto L61
            long r10 = r13.f11633o
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L63
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L4e
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f11626h = r0
            goto L61
        L4e:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            e.b$d r4 = r13.f11623c
            int r4 = r4.f11638B
            int r3 = r3 / r4
            int r4 = r13.f11627i
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L64
        L61:
            r13.f11633o = r6
        L63:
            r0 = r3
        L64:
            if (r14 == 0) goto L70
            if (r0 == 0) goto L70
            java.lang.Runnable r14 = r13.f11631m
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p029e.C2398b.m13065a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f11623c.m13077b(theme);
    }

    /* renamed from: b */
    d mo13042b() {
        throw null;
    }

    /* renamed from: c */
    int m13066c() {
        return this.f11629k;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f11623c.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11626h;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m13067g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f11629k
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            e.b$d r0 = r9.f11623c
            int r0 = r0.f11638B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f11626h
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f11625g
            if (r0 == 0) goto L29
            r9.f11626h = r0
            e.b$d r0 = r9.f11623c
            int r0 = r0.f11638B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f11633o = r0
            goto L35
        L29:
            r9.f11626h = r4
            r9.f11633o = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f11625g
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            e.b$d r0 = r9.f11623c
            int r1 = r0.f11653h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.m13081g(r10)
            r9.f11625g = r0
            r9.f11629k = r10
            if (r0 == 0) goto L5a
            e.b$d r10 = r9.f11623c
            int r10 = r10.f11637A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f11632n = r2
        L51:
            r9.m13062d(r0)
            goto L5a
        L55:
            r9.f11625g = r4
            r10 = -1
            r9.f11629k = r10
        L5a:
            long r0 = r9.f11632n
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f11633o
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f11631m
            if (r0 != 0) goto L73
            e.b$a r0 = new e.b$a
            r0.<init>()
            r9.f11631m = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.m13065a(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p029e.C2398b.m13067g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11627i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f11623c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f11623c.m13078c()) {
            return null;
        }
        this.f11623c.f11649d = getChangingConfigurations();
        return this.f11623c;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f11625g;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f11624f;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f11623c.m13091q()) {
            return this.f11623c.m13083i();
        }
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f11623c.m13091q()) {
            return this.f11623c.m13087m();
        }
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f11623c.m13091q()) {
            return this.f11623c.m13084j();
        }
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f11623c.m13091q()) {
            return this.f11623c.m13085k();
        }
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f11625g;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f11623c.m13088n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            b.m13070b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect m13086l = this.f11623c.m13086l();
        if (m13086l != null) {
            rect.set(m13086l);
            padding = (m13086l.right | ((m13086l.left | m13086l.top) | m13086l.bottom)) != 0;
        } else {
            Drawable drawable = this.f11625g;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m13063e()) {
            int i6 = rect.left;
            rect.left = rect.right;
            rect.right = i6;
        }
        return padding;
    }

    /* renamed from: h */
    void mo13043h(d dVar) {
        this.f11623c = dVar;
        int i6 = this.f11629k;
        if (i6 >= 0) {
            Drawable m13081g = dVar.m13081g(i6);
            this.f11625g = m13081g;
            if (m13081g != null) {
                m13062d(m13081g);
            }
        }
        this.f11626h = null;
    }

    /* renamed from: i */
    final void m13068i(Resources resources) {
        this.f11623c.m13097y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f11623c;
        if (dVar != null) {
            dVar.m13090p();
        }
        if (drawable != this.f11625g || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f11623c.f11639C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z5;
        Drawable drawable = this.f11626h;
        boolean z6 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11626h = null;
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f11625g;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11628j) {
                this.f11625g.setAlpha(this.f11627i);
            }
        }
        if (this.f11633o != 0) {
            this.f11633o = 0L;
            z5 = true;
        }
        if (this.f11632n != 0) {
            this.f11632n = 0L;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11630l && super.mutate() == this) {
            d mo13042b = mo13042b();
            mo13042b.mo13057r();
            mo13043h(mo13042b);
            this.f11630l = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11626h;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11625g;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        return this.f11623c.m13095w(i6, m13066c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f11626h;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f11625g;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f11626h;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f11625g;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        if (drawable != this.f11625g || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f11628j && this.f11627i == i6) {
            return;
        }
        this.f11628j = true;
        this.f11627i = i6;
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            if (this.f11632n == 0) {
                drawable.setAlpha(i6);
            } else {
                m13065a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        d dVar = this.f11623c;
        if (dVar.f11639C != z5) {
            dVar.f11639C = z5;
            Drawable drawable = this.f11625g;
            if (drawable != null) {
                C0537a.m3106j(drawable, z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f11623c;
        dVar.f11641E = true;
        if (dVar.f11640D != colorFilter) {
            dVar.f11640D = colorFilter;
            Drawable drawable = this.f11625g;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        d dVar = this.f11623c;
        if (dVar.f11669x != z5) {
            dVar.f11669x = z5;
            Drawable drawable = this.f11625g;
            if (drawable != null) {
                drawable.setDither(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            C0537a.m3107k(drawable, f6, f7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i6, int i7, int i8, int i9) {
        Rect rect = this.f11624f;
        if (rect == null) {
            this.f11624f = new Rect(i6, i7, i8, i9);
        } else {
            rect.set(i6, i7, i8, i9);
        }
        Drawable drawable = this.f11625g;
        if (drawable != null) {
            C0537a.m3108l(drawable, i6, i7, i8, i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f11623c;
        dVar.f11644H = true;
        if (dVar.f11642F != colorStateList) {
            dVar.f11642F = colorStateList;
            C0537a.m3111o(this.f11625g, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f11623c;
        dVar.f11645I = true;
        if (dVar.f11643G != mode) {
            dVar.f11643G = mode;
            C0537a.m3112p(this.f11625g, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        Drawable drawable = this.f11626h;
        if (drawable != null) {
            drawable.setVisible(z5, z6);
        }
        Drawable drawable2 = this.f11625g;
        if (drawable2 != null) {
            drawable2.setVisible(z5, z6);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f11625g || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
