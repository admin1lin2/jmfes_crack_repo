package com.contrarywind.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p010b2.InterfaceC1341a;
import p017c2.InterfaceC1379a;
import p025d2.C2356a;
import p025d2.InterfaceC2357b;
import p032e2.C2409a;
import p032e2.C2411c;
import p032e2.HandlerC2410b;

/* loaded from: classes.dex */
public class WheelView extends View {

    /* renamed from: b0 */
    private static final String[] f6712b0 = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};

    /* renamed from: A */
    private int f6713A;

    /* renamed from: B */
    private int f6714B;

    /* renamed from: C */
    private float f6715C;

    /* renamed from: D */
    private boolean f6716D;

    /* renamed from: E */
    private float f6717E;

    /* renamed from: F */
    private float f6718F;

    /* renamed from: G */
    private float f6719G;

    /* renamed from: H */
    private float f6720H;

    /* renamed from: I */
    private int f6721I;

    /* renamed from: J */
    private int f6722J;

    /* renamed from: K */
    private int f6723K;

    /* renamed from: L */
    private int f6724L;

    /* renamed from: M */
    private int f6725M;

    /* renamed from: N */
    private int f6726N;

    /* renamed from: O */
    private int f6727O;

    /* renamed from: P */
    private int f6728P;

    /* renamed from: Q */
    private float f6729Q;

    /* renamed from: R */
    private long f6730R;

    /* renamed from: S */
    private int f6731S;

    /* renamed from: T */
    private int f6732T;

    /* renamed from: U */
    private int f6733U;

    /* renamed from: V */
    private int f6734V;

    /* renamed from: W */
    private float f6735W;

    /* renamed from: a0 */
    private boolean f6736a0;

    /* renamed from: c */
    private DividerType f6737c;

    /* renamed from: f */
    private Context f6738f;

    /* renamed from: g */
    private Handler f6739g;

    /* renamed from: h */
    private GestureDetector f6740h;

    /* renamed from: i */
    private InterfaceC2357b f6741i;

    /* renamed from: j */
    private boolean f6742j;

    /* renamed from: k */
    private boolean f6743k;

    /* renamed from: l */
    private ScheduledExecutorService f6744l;

    /* renamed from: m */
    private ScheduledFuture<?> f6745m;

    /* renamed from: n */
    private Paint f6746n;

    /* renamed from: o */
    private Paint f6747o;

    /* renamed from: p */
    private Paint f6748p;

    /* renamed from: q */
    private InterfaceC1341a f6749q;

    /* renamed from: r */
    private String f6750r;

    /* renamed from: s */
    private int f6751s;

    /* renamed from: t */
    private int f6752t;

    /* renamed from: u */
    private int f6753u;

    /* renamed from: v */
    private int f6754v;

    /* renamed from: w */
    private float f6755w;

    /* renamed from: x */
    private Typeface f6756x;

    /* renamed from: y */
    private int f6757y;

    /* renamed from: z */
    private int f6758z;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    /* renamed from: com.contrarywind.view.WheelView$a */
    class RunnableC1502a implements Runnable {
        RunnableC1502a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.f6741i.mo12698a(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public WheelView(android.content.Context r6, android.util.AttributeSet r7) {
        /*
            r5 = this;
            r5.<init>(r6, r7)
            r0 = 0
            r5.f6742j = r0
            r1 = 1
            r5.f6743k = r1
            java.util.concurrent.ScheduledExecutorService r1 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()
            r5.f6744l = r1
            android.graphics.Typeface r1 = android.graphics.Typeface.MONOSPACE
            r5.f6756x = r1
            r1 = 1070386381(0x3fcccccd, float:1.6)
            r5.f6715C = r1
            r1 = 11
            r5.f6724L = r1
            r5.f6728P = r0
            r1 = 0
            r5.f6729Q = r1
            r1 = 0
            r5.f6730R = r1
            r1 = 17
            r5.f6732T = r1
            r5.f6733U = r0
            r5.f6734V = r0
            r5.f6736a0 = r0
            android.content.res.Resources r2 = r5.getResources()
            int r3 = p039f2.C2439a.pickerview_textsize
            int r2 = r2.getDimensionPixelSize(r3)
            r5.f6751s = r2
            android.content.res.Resources r2 = r5.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 >= 0) goto L51
            r2 = 1075419546(0x4019999a, float:2.4)
        L4e:
            r5.f6735W = r2
            goto L74
        L51:
            r4 = 1073741824(0x40000000, float:2.0)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 > 0) goto L5e
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 >= 0) goto L5e
            r2 = 1082130432(0x40800000, float:4.0)
            goto L4e
        L5e:
            r3 = 1077936128(0x40400000, float:3.0)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L6b
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 >= 0) goto L6b
            r2 = 1086324736(0x40c00000, float:6.0)
            goto L4e
        L6b:
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L74
            r3 = 1075838976(0x40200000, float:2.5)
            float r2 = r2 * r3
            goto L4e
        L74:
            if (r7 == 0) goto Lc5
            int[] r2 = p039f2.C2440b.pickerview
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r2, r0, r0)
            int r0 = p039f2.C2440b.pickerview_wheelview_gravity
            int r0 = r7.getInt(r0, r1)
            r5.f6732T = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_textColorOut
            r1 = -5723992(0xffffffffffa8a8a8, float:NaN)
            int r0 = r7.getColor(r0, r1)
            r5.f6757y = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_textColorCenter
            r1 = -14013910(0xffffffffff2a2a2a, float:-2.2618769E38)
            int r0 = r7.getColor(r0, r1)
            r5.f6758z = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_dividerColor
            r1 = -2763307(0xffffffffffd5d5d5, float:NaN)
            int r0 = r7.getColor(r0, r1)
            r5.f6713A = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_dividerWidth
            r1 = 2
            int r0 = r7.getDimensionPixelSize(r0, r1)
            r5.f6714B = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_textSize
            int r1 = r5.f6751s
            int r0 = r7.getDimensionPixelOffset(r0, r1)
            r5.f6751s = r0
            int r0 = p039f2.C2440b.pickerview_wheelview_lineSpacingMultiplier
            float r1 = r5.f6715C
            float r0 = r7.getFloat(r0, r1)
            r5.f6715C = r0
            r7.recycle()
        Lc5:
            r5.m8195k()
            r5.m8193g(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.contrarywind.view.WheelView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* renamed from: c */
    private String m8190c(Object obj) {
        return obj == null ? "" : obj instanceof InterfaceC1379a ? ((InterfaceC1379a) obj).m7573a() : obj instanceof Integer ? m8191d(((Integer) obj).intValue()) : obj.toString();
    }

    /* renamed from: d */
    private String m8191d(int i6) {
        return (i6 < 0 || i6 >= 10) ? String.valueOf(i6) : f6712b0[i6];
    }

    /* renamed from: e */
    private int m8192e(int i6) {
        int mo7453a;
        int mo7453a2 = this.f6749q.mo7453a();
        if (i6 < 0) {
            mo7453a = i6 + mo7453a2;
        } else {
            if (i6 <= mo7453a2 - 1) {
                return i6;
            }
            mo7453a = i6 - this.f6749q.mo7453a();
        }
        return m8192e(mo7453a);
    }

    /* renamed from: g */
    private void m8193g(Context context) {
        this.f6738f = context;
        this.f6739g = new HandlerC2410b(this);
        GestureDetector gestureDetector = new GestureDetector(context, new C2356a(this));
        this.f6740h = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f6716D = true;
        this.f6720H = 0.0f;
        this.f6721I = -1;
        m8194h();
    }

    /* renamed from: h */
    private void m8194h() {
        Paint paint = new Paint();
        this.f6746n = paint;
        paint.setColor(this.f6757y);
        this.f6746n.setAntiAlias(true);
        this.f6746n.setTypeface(this.f6756x);
        this.f6746n.setTextSize(this.f6751s);
        Paint paint2 = new Paint();
        this.f6747o = paint2;
        paint2.setColor(this.f6758z);
        this.f6747o.setAntiAlias(true);
        this.f6747o.setTextScaleX(1.1f);
        this.f6747o.setTypeface(this.f6756x);
        this.f6747o.setTextSize(this.f6751s);
        Paint paint3 = new Paint();
        this.f6748p = paint3;
        paint3.setColor(this.f6713A);
        this.f6748p.setAntiAlias(true);
        setLayerType(1, null);
    }

    /* renamed from: k */
    private void m8195k() {
        float f6 = this.f6715C;
        float f7 = 1.0f;
        if (f6 >= 1.0f) {
            f7 = 4.0f;
            if (f6 <= 4.0f) {
                return;
            }
        }
        this.f6715C = f7;
    }

    /* renamed from: l */
    private void m8196l() {
        Rect rect = new Rect();
        for (int i6 = 0; i6 < this.f6749q.mo7453a(); i6++) {
            String m8190c = m8190c(this.f6749q.getItem(i6));
            this.f6747o.getTextBounds(m8190c, 0, m8190c.length(), rect);
            int width = rect.width();
            if (width > this.f6752t) {
                this.f6752t = width;
            }
        }
        this.f6747o.getTextBounds("星期", 0, 2, rect);
        int height = rect.height() + 2;
        this.f6753u = height;
        this.f6755w = this.f6715C * height;
    }

    /* renamed from: m */
    private void m8197m(String str) {
        int width;
        double width2;
        double d6;
        String str2;
        Rect rect = new Rect();
        this.f6747o.getTextBounds(str, 0, str.length(), rect);
        int i6 = this.f6732T;
        if (i6 == 3) {
            this.f6733U = 0;
            return;
        }
        if (i6 == 5) {
            width = (this.f6726N - rect.width()) - ((int) this.f6735W);
        } else {
            if (i6 != 17) {
                return;
            }
            if (this.f6742j || (str2 = this.f6750r) == null || str2.equals("") || !this.f6743k) {
                width2 = this.f6726N - rect.width();
                d6 = 0.5d;
            } else {
                width2 = this.f6726N - rect.width();
                d6 = 0.25d;
            }
            width = (int) (width2 * d6);
        }
        this.f6733U = width;
    }

    /* renamed from: n */
    private void m8198n(String str) {
        int width;
        double width2;
        double d6;
        String str2;
        Rect rect = new Rect();
        this.f6746n.getTextBounds(str, 0, str.length(), rect);
        int i6 = this.f6732T;
        if (i6 == 3) {
            this.f6734V = 0;
            return;
        }
        if (i6 == 5) {
            width = (this.f6726N - rect.width()) - ((int) this.f6735W);
        } else {
            if (i6 != 17) {
                return;
            }
            if (this.f6742j || (str2 = this.f6750r) == null || str2.equals("") || !this.f6743k) {
                width2 = this.f6726N - rect.width();
                d6 = 0.5d;
            } else {
                width2 = this.f6726N - rect.width();
                d6 = 0.25d;
            }
            width = (int) (width2 * d6);
        }
        this.f6734V = width;
    }

    /* renamed from: p */
    private void m8199p() {
        if (this.f6749q == null) {
            return;
        }
        m8196l();
        int i6 = (int) (this.f6755w * (this.f6724L - 1));
        this.f6725M = (int) ((i6 * 2) / 3.141592653589793d);
        this.f6727O = (int) (i6 / 3.141592653589793d);
        this.f6726N = View.MeasureSpec.getSize(this.f6731S);
        int i7 = this.f6725M;
        float f6 = this.f6755w;
        this.f6717E = (i7 - f6) / 2.0f;
        float f7 = (i7 + f6) / 2.0f;
        this.f6718F = f7;
        this.f6719G = (f7 - ((f6 - this.f6753u) / 2.0f)) - this.f6735W;
        if (this.f6721I == -1) {
            this.f6721I = this.f6716D ? (this.f6749q.mo7453a() + 1) / 2 : 0;
        }
        this.f6723K = this.f6721I;
    }

    /* renamed from: q */
    private void m8200q(String str) {
        Rect rect = new Rect();
        this.f6747o.getTextBounds(str, 0, str.length(), rect);
        int i6 = this.f6751s;
        for (int width = rect.width(); width > this.f6726N; width = rect.width()) {
            i6--;
            this.f6747o.setTextSize(i6);
            this.f6747o.getTextBounds(str, 0, str.length(), rect);
        }
        this.f6746n.setTextSize(i6);
    }

    /* renamed from: s */
    private void m8201s(float f6, float f7) {
        int i6 = this.f6754v;
        this.f6746n.setTextSkewX((i6 > 0 ? 1 : i6 < 0 ? -1 : 0) * (f7 <= 0.0f ? 1 : -1) * 0.5f * f6);
        this.f6746n.setAlpha(this.f6736a0 ? (int) (((90.0f - Math.abs(f7)) / 90.0f) * 255.0f) : 255);
    }

    /* renamed from: b */
    public void m8202b() {
        ScheduledFuture<?> scheduledFuture = this.f6745m;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f6745m.cancel(true);
        this.f6745m = null;
    }

    /* renamed from: f */
    public int m8203f(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            i6 += (int) Math.ceil(r2[i7]);
        }
        return i6;
    }

    public final InterfaceC1341a getAdapter() {
        return this.f6749q;
    }

    public final int getCurrentItem() {
        int i6;
        InterfaceC1341a interfaceC1341a = this.f6749q;
        if (interfaceC1341a == null) {
            return 0;
        }
        return Math.max(0, Math.min((!this.f6716D || ((i6 = this.f6722J) >= 0 && i6 < interfaceC1341a.mo7453a())) ? this.f6722J : Math.abs(Math.abs(this.f6722J) - this.f6749q.mo7453a()), this.f6749q.mo7453a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f6739g;
    }

    public int getInitPosition() {
        return this.f6721I;
    }

    public float getItemHeight() {
        return this.f6755w;
    }

    public int getItemsCount() {
        InterfaceC1341a interfaceC1341a = this.f6749q;
        if (interfaceC1341a != null) {
            return interfaceC1341a.mo7453a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.f6720H;
    }

    /* renamed from: i */
    public void m8204i(boolean z5) {
        this.f6743k = z5;
    }

    /* renamed from: j */
    public boolean m8205j() {
        return this.f6716D;
    }

    /* renamed from: o */
    public final void m8206o() {
        if (this.f6741i != null) {
            postDelayed(new RunnableC1502a(), 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x034c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.contrarywind.view.WheelView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        this.f6731S = i6;
        m8199p();
        setMeasuredDimension(this.f6726N, this.f6725M);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = this.f6740h.onTouchEvent(motionEvent);
        float f6 = (-this.f6721I) * this.f6755w;
        float mo7453a = ((this.f6749q.mo7453a() - 1) - this.f6721I) * this.f6755w;
        int action = motionEvent.getAction();
        boolean z5 = false;
        if (action == 0) {
            this.f6730R = System.currentTimeMillis();
            m8202b();
            this.f6729Q = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.f6729Q - motionEvent.getRawY();
            this.f6729Q = motionEvent.getRawY();
            float f7 = this.f6720H + rawY;
            this.f6720H = f7;
            if (!this.f6716D) {
                float f8 = this.f6755w;
                if ((f7 - (f8 * 0.25f) < f6 && rawY < 0.0f) || ((f8 * 0.25f) + f7 > mo7453a && rawY > 0.0f)) {
                    this.f6720H = f7 - rawY;
                    z5 = true;
                }
            }
        } else if (!onTouchEvent) {
            float y5 = motionEvent.getY();
            int i6 = this.f6727O;
            double acos = Math.acos((i6 - y5) / i6) * this.f6727O;
            float f9 = this.f6755w;
            this.f6728P = (int) (((((int) ((acos + (f9 / 2.0f)) / f9)) - (this.f6724L / 2)) * f9) - (((this.f6720H % f9) + f9) % f9));
            m8208t(System.currentTimeMillis() - this.f6730R > 120 ? ACTION.DAGGLE : ACTION.CLICK);
        }
        if (!z5 && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    /* renamed from: r */
    public final void m8207r(float f6) {
        m8202b();
        this.f6745m = this.f6744l.scheduleWithFixedDelay(new C2409a(this, f6), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public final void setAdapter(InterfaceC1341a interfaceC1341a) {
        this.f6749q = interfaceC1341a;
        m8199p();
        invalidate();
    }

    public void setAlphaGradient(boolean z5) {
        this.f6736a0 = z5;
    }

    public final void setCurrentItem(int i6) {
        this.f6722J = i6;
        this.f6721I = i6;
        this.f6720H = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z5) {
        this.f6716D = z5;
    }

    public void setDividerColor(int i6) {
        this.f6713A = i6;
        this.f6748p.setColor(i6);
    }

    public void setDividerType(DividerType dividerType) {
        this.f6737c = dividerType;
    }

    public void setDividerWidth(int i6) {
        this.f6714B = i6;
        this.f6748p.setStrokeWidth(i6);
    }

    public void setGravity(int i6) {
        this.f6732T = i6;
    }

    public void setIsOptions(boolean z5) {
        this.f6742j = z5;
    }

    public void setItemsVisibleCount(int i6) {
        if (i6 % 2 == 0) {
            i6++;
        }
        this.f6724L = i6 + 2;
    }

    public void setLabel(String str) {
        this.f6750r = str;
    }

    public void setLineSpacingMultiplier(float f6) {
        if (f6 != 0.0f) {
            this.f6715C = f6;
            m8195k();
        }
    }

    public final void setOnItemSelectedListener(InterfaceC2357b interfaceC2357b) {
        this.f6741i = interfaceC2357b;
    }

    public void setTextColorCenter(int i6) {
        this.f6758z = i6;
        this.f6747o.setColor(i6);
    }

    public void setTextColorOut(int i6) {
        this.f6757y = i6;
        this.f6746n.setColor(i6);
    }

    public final void setTextSize(float f6) {
        if (f6 > 0.0f) {
            int i6 = (int) (this.f6738f.getResources().getDisplayMetrics().density * f6);
            this.f6751s = i6;
            this.f6746n.setTextSize(i6);
            this.f6747o.setTextSize(this.f6751s);
        }
    }

    public void setTextXOffset(int i6) {
        this.f6754v = i6;
        if (i6 != 0) {
            this.f6747o.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f6) {
        this.f6720H = f6;
    }

    public final void setTypeface(Typeface typeface) {
        this.f6756x = typeface;
        this.f6746n.setTypeface(typeface);
        this.f6747o.setTypeface(this.f6756x);
    }

    /* renamed from: t */
    public void m8208t(ACTION action) {
        m8202b();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f6 = this.f6720H;
            float f7 = this.f6755w;
            int i6 = (int) (((f6 % f7) + f7) % f7);
            this.f6728P = i6;
            this.f6728P = ((float) i6) > f7 / 2.0f ? (int) (f7 - i6) : -i6;
        }
        this.f6745m = this.f6744l.scheduleWithFixedDelay(new C2411c(this, this.f6728P), 0L, 10L, TimeUnit.MILLISECONDS);
    }
}
