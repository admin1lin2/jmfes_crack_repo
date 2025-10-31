package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.widgets.C0379a;
import androidx.constraintlayout.core.widgets.C0396d;
import androidx.constraintlayout.core.widgets.C0397e;
import androidx.constraintlayout.core.widgets.C0398f;
import androidx.constraintlayout.core.widgets.C0400h;
import androidx.constraintlayout.core.widgets.C0401i;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.C0429p;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C0447a;
import androidx.constraintlayout.widget.C0448b;
import androidx.constraintlayout.widget.C0451e;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.InterfaceC0748q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p085m.C2946d;
import p099o.C3045b;
import p099o.InterfaceC3044a;
import p113q.C3270b;
import p113q.C3273e;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC0748q0 {

    /* renamed from: g1 */
    public static boolean f2086g1;

    /* renamed from: A0 */
    private int f2087A0;

    /* renamed from: B0 */
    private float f2088B0;

    /* renamed from: C */
    C0429p f2089C;

    /* renamed from: C0 */
    boolean f2090C0;

    /* renamed from: D */
    Interpolator f2091D;

    /* renamed from: D0 */
    protected boolean f2092D0;

    /* renamed from: E */
    Interpolator f2093E;

    /* renamed from: E0 */
    int f2094E0;

    /* renamed from: F */
    float f2095F;

    /* renamed from: F0 */
    int f2096F0;

    /* renamed from: G */
    private int f2097G;

    /* renamed from: G0 */
    int f2098G0;

    /* renamed from: H */
    int f2099H;

    /* renamed from: H0 */
    int f2100H0;

    /* renamed from: I */
    private int f2101I;

    /* renamed from: I0 */
    int f2102I0;

    /* renamed from: J */
    private int f2103J;

    /* renamed from: J0 */
    int f2104J0;

    /* renamed from: K */
    private int f2105K;

    /* renamed from: K0 */
    float f2106K0;

    /* renamed from: L */
    private boolean f2107L;

    /* renamed from: L0 */
    private C2946d f2108L0;

    /* renamed from: M */
    HashMap<View, C0426m> f2109M;

    /* renamed from: M0 */
    private boolean f2110M0;

    /* renamed from: N */
    private long f2111N;

    /* renamed from: N0 */
    private C0412i f2112N0;

    /* renamed from: O */
    private float f2113O;

    /* renamed from: O0 */
    private Runnable f2114O0;

    /* renamed from: P */
    float f2115P;

    /* renamed from: P0 */
    private int[] f2116P0;

    /* renamed from: Q */
    float f2117Q;

    /* renamed from: Q0 */
    int f2118Q0;

    /* renamed from: R */
    private long f2119R;

    /* renamed from: R0 */
    private boolean f2120R0;

    /* renamed from: S */
    float f2121S;

    /* renamed from: S0 */
    int f2122S0;

    /* renamed from: T */
    private boolean f2123T;

    /* renamed from: T0 */
    HashMap<View, C3273e> f2124T0;

    /* renamed from: U */
    boolean f2125U;

    /* renamed from: U0 */
    private int f2126U0;

    /* renamed from: V */
    boolean f2127V;

    /* renamed from: V0 */
    private int f2128V0;

    /* renamed from: W */
    private InterfaceC0413j f2129W;

    /* renamed from: W0 */
    private int f2130W0;

    /* renamed from: X0 */
    Rect f2131X0;

    /* renamed from: Y0 */
    private boolean f2132Y0;

    /* renamed from: Z0 */
    TransitionState f2133Z0;

    /* renamed from: a0 */
    private float f2134a0;

    /* renamed from: a1 */
    C0409f f2135a1;

    /* renamed from: b0 */
    private float f2136b0;

    /* renamed from: b1 */
    private boolean f2137b1;

    /* renamed from: c0 */
    int f2138c0;

    /* renamed from: c1 */
    private RectF f2139c1;

    /* renamed from: d0 */
    C0408e f2140d0;

    /* renamed from: d1 */
    private View f2141d1;

    /* renamed from: e0 */
    private boolean f2142e0;

    /* renamed from: e1 */
    private Matrix f2143e1;

    /* renamed from: f0 */
    private C3270b f2144f0;

    /* renamed from: f1 */
    ArrayList<Integer> f2145f1;

    /* renamed from: g0 */
    private C0407d f2146g0;

    /* renamed from: h0 */
    private C0415b f2147h0;

    /* renamed from: i0 */
    boolean f2148i0;

    /* renamed from: j0 */
    int f2149j0;

    /* renamed from: k0 */
    int f2150k0;

    /* renamed from: l0 */
    int f2151l0;

    /* renamed from: m0 */
    int f2152m0;

    /* renamed from: n0 */
    boolean f2153n0;

    /* renamed from: o0 */
    float f2154o0;

    /* renamed from: p0 */
    float f2155p0;

    /* renamed from: q0 */
    long f2156q0;

    /* renamed from: r0 */
    float f2157r0;

    /* renamed from: s0 */
    private boolean f2158s0;

    /* renamed from: t0 */
    private ArrayList<MotionHelper> f2159t0;

    /* renamed from: u0 */
    private ArrayList<MotionHelper> f2160u0;

    /* renamed from: v0 */
    private ArrayList<MotionHelper> f2161v0;

    /* renamed from: w0 */
    private CopyOnWriteArrayList<InterfaceC0413j> f2162w0;

    /* renamed from: x0 */
    private int f2163x0;

    /* renamed from: y0 */
    private long f2164y0;

    /* renamed from: z0 */
    private float f2165z0;

    enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    class RunnableC0404a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f2167c;

        RunnableC0404a(MotionLayout motionLayout, View view) {
            this.f2167c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2167c.setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    class RunnableC0405b implements Runnable {
        RunnableC0405b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f2112N0.m2136a();
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    static /* synthetic */ class C0406c {

        /* renamed from: a */
        static final /* synthetic */ int[] f2169a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f2169a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2169a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2169a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2169a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    class C0407d extends AbstractInterpolatorC0427n {

        /* renamed from: a */
        float f2170a = 0.0f;

        /* renamed from: b */
        float f2171b = 0.0f;

        /* renamed from: c */
        float f2172c;

        C0407d() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractInterpolatorC0427n
        /* renamed from: a */
        public float mo2106a() {
            return MotionLayout.this.f2095F;
        }

        /* renamed from: b */
        public void m2107b(float f6, float f7, float f8) {
            this.f2170a = f6;
            this.f2171b = f7;
            this.f2172c = f8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7;
            float f8 = this.f2170a;
            if (f8 > 0.0f) {
                float f9 = this.f2172c;
                if (f8 / f9 < f6) {
                    f6 = f8 / f9;
                }
                MotionLayout.this.f2095F = f8 - (f9 * f6);
                f7 = (f8 * f6) - (((f9 * f6) * f6) / 2.0f);
            } else {
                float f10 = this.f2172c;
                if ((-f8) / f10 < f6) {
                    f6 = (-f8) / f10;
                }
                MotionLayout.this.f2095F = (f10 * f6) + f8;
                f7 = (f8 * f6) + (((f10 * f6) * f6) / 2.0f);
            }
            return f7 + this.f2171b;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    private class C0408e {

        /* renamed from: a */
        float[] f2174a;

        /* renamed from: b */
        int[] f2175b;

        /* renamed from: c */
        float[] f2176c;

        /* renamed from: d */
        Path f2177d;

        /* renamed from: e */
        Paint f2178e;

        /* renamed from: f */
        Paint f2179f;

        /* renamed from: g */
        Paint f2180g;

        /* renamed from: h */
        Paint f2181h;

        /* renamed from: i */
        Paint f2182i;

        /* renamed from: j */
        private float[] f2183j;

        /* renamed from: p */
        DashPathEffect f2189p;

        /* renamed from: q */
        int f2190q;

        /* renamed from: t */
        int f2193t;

        /* renamed from: k */
        final int f2184k = -21965;

        /* renamed from: l */
        final int f2185l = -2067046;

        /* renamed from: m */
        final int f2186m = -13391360;

        /* renamed from: n */
        final int f2187n = 1996488704;

        /* renamed from: o */
        final int f2188o = 10;

        /* renamed from: r */
        Rect f2191r = new Rect();

        /* renamed from: s */
        boolean f2192s = false;

        public C0408e() {
            this.f2193t = 1;
            Paint paint = new Paint();
            this.f2178e = paint;
            paint.setAntiAlias(true);
            this.f2178e.setColor(-21965);
            this.f2178e.setStrokeWidth(2.0f);
            this.f2178e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f2179f = paint2;
            paint2.setAntiAlias(true);
            this.f2179f.setColor(-2067046);
            this.f2179f.setStrokeWidth(2.0f);
            this.f2179f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f2180g = paint3;
            paint3.setAntiAlias(true);
            this.f2180g.setColor(-13391360);
            this.f2180g.setStrokeWidth(2.0f);
            this.f2180g.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f2181h = paint4;
            paint4.setAntiAlias(true);
            this.f2181h.setColor(-13391360);
            this.f2181h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f2183j = new float[8];
            Paint paint5 = new Paint();
            this.f2182i = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f2189p = dashPathEffect;
            this.f2180g.setPathEffect(dashPathEffect);
            this.f2176c = new float[100];
            this.f2175b = new int[50];
            if (this.f2192s) {
                this.f2178e.setStrokeWidth(8.0f);
                this.f2182i.setStrokeWidth(8.0f);
                this.f2179f.setStrokeWidth(8.0f);
                this.f2193t = 4;
            }
        }

        /* renamed from: c */
        private void m2108c(Canvas canvas) {
            canvas.drawLines(this.f2174a, this.f2178e);
        }

        /* renamed from: d */
        private void m2109d(Canvas canvas) {
            boolean z5 = false;
            boolean z6 = false;
            for (int i6 = 0; i6 < this.f2190q; i6++) {
                int i7 = this.f2175b[i6];
                if (i7 == 1) {
                    z5 = true;
                }
                if (i7 == 0) {
                    z6 = true;
                }
            }
            if (z5) {
                m2112g(canvas);
            }
            if (z6) {
                m2110e(canvas);
            }
        }

        /* renamed from: e */
        private void m2110e(Canvas canvas) {
            float[] fArr = this.f2174a;
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f6, f8), Math.max(f7, f9), Math.max(f6, f8), Math.max(f7, f9), this.f2180g);
            canvas.drawLine(Math.min(f6, f8), Math.min(f7, f9), Math.min(f6, f8), Math.max(f7, f9), this.f2180g);
        }

        /* renamed from: f */
        private void m2111f(Canvas canvas, float f6, float f7) {
            float[] fArr = this.f2174a;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            float min = Math.min(f8, f10);
            float max = Math.max(f9, f11);
            float min2 = f6 - Math.min(f8, f10);
            float max2 = Math.max(f9, f11) - f7;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f10 - f8)) + 0.5d)) / 100.0f);
            m2119l(str, this.f2181h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.f2191r.width() / 2)) + min, f7 - 20.0f, this.f2181h);
            canvas.drawLine(f6, f7, Math.min(f8, f10), f7, this.f2180g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f11 - f9)) + 0.5d)) / 100.0f);
            m2119l(str2, this.f2181h);
            canvas.drawText(str2, f6 + 5.0f, max - ((max2 / 2.0f) - (this.f2191r.height() / 2)), this.f2181h);
            canvas.drawLine(f6, f7, f6, Math.max(f9, f11), this.f2180g);
        }

        /* renamed from: g */
        private void m2112g(Canvas canvas) {
            float[] fArr = this.f2174a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f2180g);
        }

        /* renamed from: h */
        private void m2113h(Canvas canvas, float f6, float f7) {
            float[] fArr = this.f2174a;
            float f8 = fArr[0];
            float f9 = fArr[1];
            float f10 = fArr[fArr.length - 2];
            float f11 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f8 - f10, f9 - f11);
            float f12 = f10 - f8;
            float f13 = f11 - f9;
            float f14 = (((f6 - f8) * f12) + ((f7 - f9) * f13)) / (hypot * hypot);
            float f15 = f8 + (f12 * f14);
            float f16 = f9 + (f14 * f13);
            Path path = new Path();
            path.moveTo(f6, f7);
            path.lineTo(f15, f16);
            float hypot2 = (float) Math.hypot(f15 - f6, f16 - f7);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            m2119l(str, this.f2181h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f2191r.width() / 2), -20.0f, this.f2181h);
            canvas.drawLine(f6, f7, f15, f16, this.f2180g);
        }

        /* renamed from: i */
        private void m2114i(Canvas canvas, float f6, float f7, int i6, int i7) {
            String str = "" + (((int) ((((f6 - (i6 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i6)) + 0.5d)) / 100.0f);
            m2119l(str, this.f2181h);
            canvas.drawText(str, ((f6 / 2.0f) - (this.f2191r.width() / 2)) + 0.0f, f7 - 20.0f, this.f2181h);
            canvas.drawLine(f6, f7, Math.min(0.0f, 1.0f), f7, this.f2180g);
            String str2 = "" + (((int) ((((f7 - (i7 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i7)) + 0.5d)) / 100.0f);
            m2119l(str2, this.f2181h);
            canvas.drawText(str2, f6 + 5.0f, 0.0f - ((f7 / 2.0f) - (this.f2191r.height() / 2)), this.f2181h);
            canvas.drawLine(f6, f7, f6, Math.max(0.0f, 1.0f), this.f2180g);
        }

        /* renamed from: j */
        private void m2115j(Canvas canvas, C0426m c0426m) {
            this.f2177d.reset();
            for (int i6 = 0; i6 <= 50; i6++) {
                c0426m.m2329e(i6 / 50, this.f2183j, 0);
                Path path = this.f2177d;
                float[] fArr = this.f2183j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f2177d;
                float[] fArr2 = this.f2183j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f2177d;
                float[] fArr3 = this.f2183j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f2177d;
                float[] fArr4 = this.f2183j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f2177d.close();
            }
            this.f2178e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f2177d, this.f2178e);
            canvas.translate(-2.0f, -2.0f);
            this.f2178e.setColor(-65536);
            canvas.drawPath(this.f2177d, this.f2178e);
        }

        /* renamed from: k */
        private void m2116k(Canvas canvas, int i6, int i7, C0426m c0426m) {
            int i8;
            int i9;
            float f6;
            float f7;
            View view = c0426m.f2365b;
            if (view != null) {
                i8 = view.getWidth();
                i9 = c0426m.f2365b.getHeight();
            } else {
                i8 = 0;
                i9 = 0;
            }
            for (int i10 = 1; i10 < i7 - 1; i10++) {
                if (i6 != 4 || this.f2175b[i10 - 1] != 0) {
                    float[] fArr = this.f2176c;
                    int i11 = i10 * 2;
                    float f8 = fArr[i11];
                    float f9 = fArr[i11 + 1];
                    this.f2177d.reset();
                    this.f2177d.moveTo(f8, f9 + 10.0f);
                    this.f2177d.lineTo(f8 + 10.0f, f9);
                    this.f2177d.lineTo(f8, f9 - 10.0f);
                    this.f2177d.lineTo(f8 - 10.0f, f9);
                    this.f2177d.close();
                    int i12 = i10 - 1;
                    c0426m.m2339q(i12);
                    if (i6 == 4) {
                        int i13 = this.f2175b[i12];
                        if (i13 == 1) {
                            m2113h(canvas, f8 - 0.0f, f9 - 0.0f);
                        } else if (i13 == 0) {
                            m2111f(canvas, f8 - 0.0f, f9 - 0.0f);
                        } else if (i13 == 2) {
                            f6 = f9;
                            f7 = f8;
                            m2114i(canvas, f8 - 0.0f, f9 - 0.0f, i8, i9);
                            canvas.drawPath(this.f2177d, this.f2182i);
                        }
                        f6 = f9;
                        f7 = f8;
                        canvas.drawPath(this.f2177d, this.f2182i);
                    } else {
                        f6 = f9;
                        f7 = f8;
                    }
                    if (i6 == 2) {
                        m2113h(canvas, f7 - 0.0f, f6 - 0.0f);
                    }
                    if (i6 == 3) {
                        m2111f(canvas, f7 - 0.0f, f6 - 0.0f);
                    }
                    if (i6 == 6) {
                        m2114i(canvas, f7 - 0.0f, f6 - 0.0f, i8, i9);
                    }
                    canvas.drawPath(this.f2177d, this.f2182i);
                }
            }
            float[] fArr2 = this.f2174a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f2179f);
                float[] fArr3 = this.f2174a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f2179f);
            }
        }

        /* renamed from: a */
        public void m2117a(Canvas canvas, HashMap<View, C0426m> hashMap, int i6, int i7) {
            if (hashMap == null || hashMap.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i7 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f2101I) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f2181h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f2178e);
            }
            for (C0426m c0426m : hashMap.values()) {
                int m2336m = c0426m.m2336m();
                if (i7 > 0 && m2336m == 0) {
                    m2336m = 1;
                }
                if (m2336m != 0) {
                    this.f2190q = c0426m.m2327c(this.f2176c, this.f2175b);
                    if (m2336m >= 1) {
                        int i8 = i6 / 16;
                        float[] fArr = this.f2174a;
                        if (fArr == null || fArr.length != i8 * 2) {
                            this.f2174a = new float[i8 * 2];
                            this.f2177d = new Path();
                        }
                        int i9 = this.f2193t;
                        canvas.translate(i9, i9);
                        this.f2178e.setColor(1996488704);
                        this.f2182i.setColor(1996488704);
                        this.f2179f.setColor(1996488704);
                        this.f2180g.setColor(1996488704);
                        c0426m.m2328d(this.f2174a, i8);
                        m2118b(canvas, m2336m, this.f2190q, c0426m);
                        this.f2178e.setColor(-21965);
                        this.f2179f.setColor(-2067046);
                        this.f2182i.setColor(-2067046);
                        this.f2180g.setColor(-13391360);
                        int i10 = this.f2193t;
                        canvas.translate(-i10, -i10);
                        m2118b(canvas, m2336m, this.f2190q, c0426m);
                        if (m2336m == 5) {
                            m2115j(canvas, c0426m);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* renamed from: b */
        public void m2118b(Canvas canvas, int i6, int i7, C0426m c0426m) {
            if (i6 == 4) {
                m2109d(canvas);
            }
            if (i6 == 2) {
                m2112g(canvas);
            }
            if (i6 == 3) {
                m2110e(canvas);
            }
            m2108c(canvas);
            m2116k(canvas, i6, i7, c0426m);
        }

        /* renamed from: l */
        void m2119l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f2191r);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    class C0409f {

        /* renamed from: a */
        C0396d f2195a = new C0396d();

        /* renamed from: b */
        C0396d f2196b = new C0396d();

        /* renamed from: c */
        C0448b f2197c = null;

        /* renamed from: d */
        C0448b f2198d = null;

        /* renamed from: e */
        int f2199e;

        /* renamed from: f */
        int f2200f;

        C0409f() {
        }

        /* renamed from: b */
        private void m2120b(int i6, int i7) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f2099H == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                C0396d c0396d = this.f2196b;
                C0448b c0448b = this.f2198d;
                motionLayout2.m2584v(c0396d, optimizationLevel, (c0448b == null || c0448b.f2835d == 0) ? i6 : i7, (c0448b == null || c0448b.f2835d == 0) ? i7 : i6);
                C0448b c0448b2 = this.f2197c;
                if (c0448b2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    C0396d c0396d2 = this.f2195a;
                    int i8 = c0448b2.f2835d;
                    int i9 = i8 == 0 ? i6 : i7;
                    if (i8 == 0) {
                        i6 = i7;
                    }
                    motionLayout3.m2584v(c0396d2, optimizationLevel, i9, i6);
                    return;
                }
                return;
            }
            C0448b c0448b3 = this.f2197c;
            if (c0448b3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                C0396d c0396d3 = this.f2195a;
                int i10 = c0448b3.f2835d;
                motionLayout4.m2584v(c0396d3, optimizationLevel, i10 == 0 ? i6 : i7, i10 == 0 ? i7 : i6);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            C0396d c0396d4 = this.f2196b;
            C0448b c0448b4 = this.f2198d;
            int i11 = (c0448b4 == null || c0448b4.f2835d == 0) ? i6 : i7;
            if (c0448b4 == null || c0448b4.f2835d == 0) {
                i6 = i7;
            }
            motionLayout5.m2584v(c0396d4, optimizationLevel, i11, i6);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: j */
        private void m2121j(C0396d c0396d, C0448b c0448b) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, c0396d);
            sparseArray.put(MotionLayout.this.getId(), c0396d);
            if (c0448b != null && c0448b.f2835d != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.m2584v(this.f2196b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            Iterator<ConstraintWidget> it = c0396d.m15284v1().iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                next.m1688D0(true);
                sparseArray.put(((View) next.m1785u()).getId(), next);
            }
            Iterator<ConstraintWidget> it2 = c0396d.m15284v1().iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                View view = (View) next2.m1785u();
                c0448b.m2638l(view.getId(), layoutParams);
                next2.m1769o1(c0448b.m2626B(view.getId()));
                next2.m1712P0(c0448b.m2645w(view.getId()));
                if (view instanceof ConstraintHelper) {
                    c0448b.m2636j((ConstraintHelper) view, next2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).m2567w();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.m2576d(false, view, next2, layoutParams, sparseArray);
                next2.m1766n1(c0448b.m2625A(view.getId()) == 1 ? view.getVisibility() : c0448b.m2648z(view.getId()));
            }
            Iterator<ConstraintWidget> it3 = c0396d.m15284v1().iterator();
            while (it3.hasNext()) {
                ConstraintWidget next3 = it3.next();
                if (next3 instanceof C0401i) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) next3.m1785u();
                    InterfaceC3044a interfaceC3044a = (InterfaceC3044a) next3;
                    constraintHelper.mo2035u(c0396d, interfaceC3044a, sparseArray);
                    ((C0401i) interfaceC3044a).m2009y1();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00e9  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x013d A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m2122a() {
            /*
                Method dump skipped, instructions count: 360
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.C0409f.m2122a():void");
        }

        /* renamed from: c */
        void m2123c(C0396d c0396d, C0396d c0396d2) {
            ArrayList<ConstraintWidget> m15284v1 = c0396d.m15284v1();
            HashMap<ConstraintWidget, ConstraintWidget> hashMap = new HashMap<>();
            hashMap.put(c0396d, c0396d2);
            c0396d2.m15284v1().clear();
            c0396d2.mo1764n(c0396d, hashMap);
            Iterator<ConstraintWidget> it = m15284v1.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                ConstraintWidget c0379a = next instanceof C0379a ? new C0379a() : next instanceof C0398f ? new C0398f() : next instanceof C0397e ? new C0397e() : next instanceof C0400h ? new C0400h() : next instanceof InterfaceC3044a ? new C3045b() : new ConstraintWidget();
                c0396d2.m15283c(c0379a);
                hashMap.put(next, c0379a);
            }
            Iterator<ConstraintWidget> it2 = m15284v1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                hashMap.get(next2).mo1764n(next2, hashMap);
            }
        }

        /* renamed from: d */
        ConstraintWidget m2124d(C0396d c0396d, View view) {
            if (c0396d.m1785u() == view) {
                return c0396d;
            }
            ArrayList<ConstraintWidget> m15284v1 = c0396d.m15284v1();
            int size = m15284v1.size();
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget = m15284v1.get(i6);
                if (constraintWidget.m1785u() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* renamed from: e */
        void m2125e(C0396d c0396d, C0448b c0448b, C0448b c0448b2) {
            this.f2197c = c0448b;
            this.f2198d = c0448b2;
            this.f2195a = new C0396d();
            this.f2196b = new C0396d();
            this.f2195a.m1912Z1(((ConstraintLayout) MotionLayout.this).f2684g.m1901M1());
            this.f2196b.m1912Z1(((ConstraintLayout) MotionLayout.this).f2684g.m1901M1());
            this.f2195a.m15286y1();
            this.f2196b.m15286y1();
            m2123c(((ConstraintLayout) MotionLayout.this).f2684g, this.f2195a);
            m2123c(((ConstraintLayout) MotionLayout.this).f2684g, this.f2196b);
            if (MotionLayout.this.f2117Q > 0.5d) {
                if (c0448b != null) {
                    m2121j(this.f2195a, c0448b);
                }
                m2121j(this.f2196b, c0448b2);
            } else {
                m2121j(this.f2196b, c0448b2);
                if (c0448b != null) {
                    m2121j(this.f2195a, c0448b);
                }
            }
            this.f2195a.m1915c2(MotionLayout.this.m2582r());
            this.f2195a.m1917e2();
            this.f2196b.m1915c2(MotionLayout.this.m2582r());
            this.f2196b.m1917e2();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C0396d c0396d2 = this.f2195a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    c0396d2.m1718T0(dimensionBehaviour);
                    this.f2196b.m1718T0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    C0396d c0396d3 = this.f2195a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    c0396d3.m1757k1(dimensionBehaviour2);
                    this.f2196b.m1757k1(dimensionBehaviour2);
                }
            }
        }

        /* renamed from: f */
        public boolean m2126f(int i6, int i7) {
            return (i6 == this.f2199e && i7 == this.f2200f) ? false : true;
        }

        /* renamed from: g */
        public void m2127g(int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f2102I0 = mode;
            motionLayout.f2104J0 = mode2;
            motionLayout.getOptimizationLevel();
            m2120b(i6, i7);
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                m2120b(i6, i7);
                MotionLayout.this.f2094E0 = this.f2195a.m1727Y();
                MotionLayout.this.f2096F0 = this.f2195a.m1796z();
                MotionLayout.this.f2098G0 = this.f2196b.m1727Y();
                MotionLayout.this.f2100H0 = this.f2196b.m1796z();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f2092D0 = (motionLayout2.f2094E0 == motionLayout2.f2098G0 && motionLayout2.f2096F0 == motionLayout2.f2100H0) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i8 = motionLayout3.f2094E0;
            int i9 = motionLayout3.f2096F0;
            int i10 = motionLayout3.f2102I0;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                i8 = (int) (i8 + (motionLayout3.f2106K0 * (motionLayout3.f2098G0 - i8)));
            }
            int i11 = i8;
            int i12 = motionLayout3.f2104J0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                i9 = (int) (i9 + (motionLayout3.f2106K0 * (motionLayout3.f2100H0 - i9)));
            }
            MotionLayout.this.m2583u(i6, i7, i11, i9, this.f2195a.m1909U1() || this.f2196b.m1909U1(), this.f2195a.m1907S1() || this.f2196b.m1907S1());
        }

        /* renamed from: h */
        public void m2128h() {
            m2127g(MotionLayout.this.f2103J, MotionLayout.this.f2105K);
            MotionLayout.this.m2077w0();
        }

        /* renamed from: i */
        public void m2129i(int i6, int i7) {
            this.f2199e = i6;
            this.f2200f = i7;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    protected interface InterfaceC0410g {
        /* renamed from: a */
        void mo2130a();

        /* renamed from: b */
        void mo2131b(MotionEvent motionEvent);

        /* renamed from: c */
        float mo2132c();

        /* renamed from: d */
        float mo2133d();

        /* renamed from: e */
        void mo2134e(int i6);
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    private static class C0411h implements InterfaceC0410g {

        /* renamed from: b */
        private static C0411h f2202b = new C0411h();

        /* renamed from: a */
        VelocityTracker f2203a;

        private C0411h() {
        }

        /* renamed from: f */
        public static C0411h m2135f() {
            f2202b.f2203a = VelocityTracker.obtain();
            return f2202b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g
        /* renamed from: a */
        public void mo2130a() {
            VelocityTracker velocityTracker = this.f2203a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2203a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g
        /* renamed from: b */
        public void mo2131b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f2203a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g
        /* renamed from: c */
        public float mo2132c() {
            VelocityTracker velocityTracker = this.f2203a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g
        /* renamed from: d */
        public float mo2133d() {
            VelocityTracker velocityTracker = this.f2203a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g
        /* renamed from: e */
        public void mo2134e(int i6) {
            VelocityTracker velocityTracker = this.f2203a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i6);
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    class C0412i {

        /* renamed from: a */
        float f2204a = Float.NaN;

        /* renamed from: b */
        float f2205b = Float.NaN;

        /* renamed from: c */
        int f2206c = -1;

        /* renamed from: d */
        int f2207d = -1;

        /* renamed from: e */
        final String f2208e = "motion.progress";

        /* renamed from: f */
        final String f2209f = "motion.velocity";

        /* renamed from: g */
        final String f2210g = "motion.StartState";

        /* renamed from: h */
        final String f2211h = "motion.EndState";

        C0412i() {
        }

        /* renamed from: a */
        void m2136a() {
            int i6 = this.f2206c;
            if (i6 != -1 || this.f2207d != -1) {
                if (i6 == -1) {
                    MotionLayout.this.m2081C0(this.f2207d);
                } else {
                    int i7 = this.f2207d;
                    if (i7 == -1) {
                        MotionLayout.this.setState(i6, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i6, i7);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f2205b)) {
                if (Float.isNaN(this.f2204a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f2204a);
            } else {
                MotionLayout.this.setProgress(this.f2204a, this.f2205b);
                this.f2204a = Float.NaN;
                this.f2205b = Float.NaN;
                this.f2206c = -1;
                this.f2207d = -1;
            }
        }

        /* renamed from: b */
        public Bundle m2137b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f2204a);
            bundle.putFloat("motion.velocity", this.f2205b);
            bundle.putInt("motion.StartState", this.f2206c);
            bundle.putInt("motion.EndState", this.f2207d);
            return bundle;
        }

        /* renamed from: c */
        public void m2138c() {
            this.f2207d = MotionLayout.this.f2101I;
            this.f2206c = MotionLayout.this.f2097G;
            this.f2205b = MotionLayout.this.getVelocity();
            this.f2204a = MotionLayout.this.getProgress();
        }

        /* renamed from: d */
        public void m2139d(int i6) {
            this.f2207d = i6;
        }

        /* renamed from: e */
        public void m2140e(float f6) {
            this.f2204a = f6;
        }

        /* renamed from: f */
        public void m2141f(int i6) {
            this.f2206c = i6;
        }

        /* renamed from: g */
        public void m2142g(Bundle bundle) {
            this.f2204a = bundle.getFloat("motion.progress");
            this.f2205b = bundle.getFloat("motion.velocity");
            this.f2206c = bundle.getInt("motion.StartState");
            this.f2207d = bundle.getInt("motion.EndState");
        }

        /* renamed from: h */
        public void m2143h(float f6) {
            this.f2205b = f6;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$j */
    public interface InterfaceC0413j {
        /* renamed from: a */
        void mo2017a(MotionLayout motionLayout, int i6, int i7, float f6);

        /* renamed from: b */
        void mo2039b(MotionLayout motionLayout, int i6, int i7);

        /* renamed from: c */
        void mo2040c(MotionLayout motionLayout, int i6, boolean z5, float f6);

        /* renamed from: d */
        void mo2018d(MotionLayout motionLayout, int i6);
    }

    public MotionLayout(Context context) {
        super(context);
        this.f2093E = null;
        this.f2095F = 0.0f;
        this.f2097G = -1;
        this.f2099H = -1;
        this.f2101I = -1;
        this.f2103J = 0;
        this.f2105K = 0;
        this.f2107L = true;
        this.f2109M = new HashMap<>();
        this.f2111N = 0L;
        this.f2113O = 1.0f;
        this.f2115P = 0.0f;
        this.f2117Q = 0.0f;
        this.f2121S = 0.0f;
        this.f2125U = false;
        this.f2127V = false;
        this.f2138c0 = 0;
        this.f2142e0 = false;
        this.f2144f0 = new C3270b();
        this.f2146g0 = new C0407d();
        this.f2148i0 = true;
        this.f2153n0 = false;
        this.f2158s0 = false;
        this.f2159t0 = null;
        this.f2160u0 = null;
        this.f2161v0 = null;
        this.f2162w0 = null;
        this.f2163x0 = 0;
        this.f2164y0 = -1L;
        this.f2165z0 = 0.0f;
        this.f2087A0 = 0;
        this.f2088B0 = 0.0f;
        this.f2090C0 = false;
        this.f2092D0 = false;
        this.f2108L0 = new C2946d();
        this.f2110M0 = false;
        this.f2114O0 = null;
        this.f2116P0 = null;
        this.f2118Q0 = 0;
        this.f2120R0 = false;
        this.f2122S0 = 0;
        this.f2124T0 = new HashMap<>();
        this.f2131X0 = new Rect();
        this.f2132Y0 = false;
        this.f2133Z0 = TransitionState.UNDEFINED;
        this.f2135a1 = new C0409f();
        this.f2137b1 = false;
        this.f2139c1 = new RectF();
        this.f2141d1 = null;
        this.f2143e1 = null;
        this.f2145f1 = new ArrayList<>();
        m2075q0(null);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2093E = null;
        this.f2095F = 0.0f;
        this.f2097G = -1;
        this.f2099H = -1;
        this.f2101I = -1;
        this.f2103J = 0;
        this.f2105K = 0;
        this.f2107L = true;
        this.f2109M = new HashMap<>();
        this.f2111N = 0L;
        this.f2113O = 1.0f;
        this.f2115P = 0.0f;
        this.f2117Q = 0.0f;
        this.f2121S = 0.0f;
        this.f2125U = false;
        this.f2127V = false;
        this.f2138c0 = 0;
        this.f2142e0 = false;
        this.f2144f0 = new C3270b();
        this.f2146g0 = new C0407d();
        this.f2148i0 = true;
        this.f2153n0 = false;
        this.f2158s0 = false;
        this.f2159t0 = null;
        this.f2160u0 = null;
        this.f2161v0 = null;
        this.f2162w0 = null;
        this.f2163x0 = 0;
        this.f2164y0 = -1L;
        this.f2165z0 = 0.0f;
        this.f2087A0 = 0;
        this.f2088B0 = 0.0f;
        this.f2090C0 = false;
        this.f2092D0 = false;
        this.f2108L0 = new C2946d();
        this.f2110M0 = false;
        this.f2114O0 = null;
        this.f2116P0 = null;
        this.f2118Q0 = 0;
        this.f2120R0 = false;
        this.f2122S0 = 0;
        this.f2124T0 = new HashMap<>();
        this.f2131X0 = new Rect();
        this.f2132Y0 = false;
        this.f2133Z0 = TransitionState.UNDEFINED;
        this.f2135a1 = new C0409f();
        this.f2137b1 = false;
        this.f2139c1 = new RectF();
        this.f2141d1 = null;
        this.f2143e1 = null;
        this.f2145f1 = new ArrayList<>();
        m2075q0(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2093E = null;
        this.f2095F = 0.0f;
        this.f2097G = -1;
        this.f2099H = -1;
        this.f2101I = -1;
        this.f2103J = 0;
        this.f2105K = 0;
        this.f2107L = true;
        this.f2109M = new HashMap<>();
        this.f2111N = 0L;
        this.f2113O = 1.0f;
        this.f2115P = 0.0f;
        this.f2117Q = 0.0f;
        this.f2121S = 0.0f;
        this.f2125U = false;
        this.f2127V = false;
        this.f2138c0 = 0;
        this.f2142e0 = false;
        this.f2144f0 = new C3270b();
        this.f2146g0 = new C0407d();
        this.f2148i0 = true;
        this.f2153n0 = false;
        this.f2158s0 = false;
        this.f2159t0 = null;
        this.f2160u0 = null;
        this.f2161v0 = null;
        this.f2162w0 = null;
        this.f2163x0 = 0;
        this.f2164y0 = -1L;
        this.f2165z0 = 0.0f;
        this.f2087A0 = 0;
        this.f2088B0 = 0.0f;
        this.f2090C0 = false;
        this.f2092D0 = false;
        this.f2108L0 = new C2946d();
        this.f2110M0 = false;
        this.f2114O0 = null;
        this.f2116P0 = null;
        this.f2118Q0 = 0;
        this.f2120R0 = false;
        this.f2122S0 = 0;
        this.f2124T0 = new HashMap<>();
        this.f2131X0 = new Rect();
        this.f2132Y0 = false;
        this.f2133Z0 = TransitionState.UNDEFINED;
        this.f2135a1 = new C0409f();
        this.f2137b1 = false;
        this.f2139c1 = new RectF();
        this.f2141d1 = null;
        this.f2143e1 = null;
        this.f2145f1 = new ArrayList<>();
        m2075q0(attributeSet);
    }

    /* renamed from: I0 */
    private static boolean m2052I0(float f6, float f7, float f8) {
        if (f6 > 0.0f) {
            float f9 = f6 / f8;
            return f7 + ((f6 * f9) - (((f8 * f9) * f9) / 2.0f)) > 1.0f;
        }
        float f10 = (-f6) / f8;
        return f7 + ((f6 * f10) + (((f8 * f10) * f10) / 2.0f)) < 0.0f;
    }

    /* renamed from: Z */
    private boolean m2067Z(View view, MotionEvent motionEvent, float f6, float f7) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f6, f7);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f6, -f7);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f6, f7);
        if (this.f2143e1 == null) {
            this.f2143e1 = new Matrix();
        }
        matrix.invert(this.f2143e1);
        obtain.transform(this.f2143e1);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    /* renamed from: a0 */
    private void m2068a0() {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int m2386F = c0429p.m2386F();
        C0429p c0429p2 = this.f2089C;
        m2069b0(m2386F, c0429p2.m2407l(c0429p2.m2386F()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<C0429p.b> it = this.f2089C.m2410o().iterator();
        while (it.hasNext()) {
            C0429p.b next = it.next();
            if (next == this.f2089C.f2413c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            m2070c0(next);
            int m2441A = next.m2441A();
            int m2452y = next.m2452y();
            String m2146c = C0414a.m2146c(getContext(), m2441A);
            String m2146c2 = C0414a.m2146c(getContext(), m2452y);
            if (sparseIntArray.get(m2441A) == m2452y) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + m2146c + "->" + m2146c2);
            }
            if (sparseIntArray2.get(m2452y) == m2441A) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + m2146c + "->" + m2146c2);
            }
            sparseIntArray.put(m2441A, m2452y);
            sparseIntArray2.put(m2452y, m2441A);
            if (this.f2089C.m2407l(m2441A) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + m2146c);
            }
            if (this.f2089C.m2407l(m2452y) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + m2146c);
            }
        }
    }

    /* renamed from: b0 */
    private void m2069b0(int i6, C0448b c0448b) {
        String m2146c = C0414a.m2146c(getContext(), i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + m2146c + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (c0448b.m2644v(id) == null) {
                Log.w("MotionLayout", "CHECK: " + m2146c + " NO CONSTRAINTS for " + C0414a.m2147d(childAt));
            }
        }
        int[] m2646x = c0448b.m2646x();
        for (int i8 = 0; i8 < m2646x.length; i8++) {
            int i9 = m2646x[i8];
            String m2146c2 = C0414a.m2146c(getContext(), i9);
            if (findViewById(m2646x[i8]) == null) {
                Log.w("MotionLayout", "CHECK: " + m2146c + " NO View matches id " + m2146c2);
            }
            if (c0448b.m2645w(i9) == -1) {
                Log.w("MotionLayout", "CHECK: " + m2146c + "(" + m2146c2 + ") no LAYOUT_HEIGHT");
            }
            if (c0448b.m2626B(i9) == -1) {
                Log.w("MotionLayout", "CHECK: " + m2146c + "(" + m2146c2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    /* renamed from: c0 */
    private void m2070c0(C0429p.b bVar) {
        if (bVar.m2441A() == bVar.m2452y()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    /* renamed from: d0 */
    private void m2071d0() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C0426m c0426m = this.f2109M.get(childAt);
            if (c0426m != null) {
                c0426m.m2319E(childAt);
            }
        }
    }

    /* renamed from: g0 */
    private void m2072g0() {
        boolean z5;
        float signum = Math.signum(this.f2121S - this.f2117Q);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f2091D;
        float f6 = this.f2117Q + (!(interpolator instanceof C3270b) ? (((nanoTime - this.f2119R) * signum) * 1.0E-9f) / this.f2113O : 0.0f);
        if (this.f2123T) {
            f6 = this.f2121S;
        }
        if ((signum <= 0.0f || f6 < this.f2121S) && (signum > 0.0f || f6 > this.f2121S)) {
            z5 = false;
        } else {
            f6 = this.f2121S;
            z5 = true;
        }
        if (interpolator != null && !z5) {
            f6 = this.f2142e0 ? interpolator.getInterpolation((nanoTime - this.f2111N) * 1.0E-9f) : interpolator.getInterpolation(f6);
        }
        if ((signum > 0.0f && f6 >= this.f2121S) || (signum <= 0.0f && f6 <= this.f2121S)) {
            f6 = this.f2121S;
        }
        this.f2106K0 = f6;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f2093E;
        if (interpolator2 != null) {
            f6 = interpolator2.getInterpolation(f6);
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C0426m c0426m = this.f2109M.get(childAt);
            if (c0426m != null) {
                c0426m.m2344x(childAt, f6, nanoTime2, this.f2108L0);
            }
        }
        if (this.f2092D0) {
            requestLayout();
        }
    }

    /* renamed from: h0 */
    private void m2073h0() {
        CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList;
        if ((this.f2129W == null && ((copyOnWriteArrayList = this.f2162w0) == null || copyOnWriteArrayList.isEmpty())) || this.f2088B0 == this.f2115P) {
            return;
        }
        if (this.f2087A0 != -1) {
            InterfaceC0413j interfaceC0413j = this.f2129W;
            if (interfaceC0413j != null) {
                interfaceC0413j.mo2039b(this, this.f2097G, this.f2101I);
            }
            CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList2 = this.f2162w0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<InterfaceC0413j> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().mo2039b(this, this.f2097G, this.f2101I);
                }
            }
            this.f2090C0 = true;
        }
        this.f2087A0 = -1;
        float f6 = this.f2115P;
        this.f2088B0 = f6;
        InterfaceC0413j interfaceC0413j2 = this.f2129W;
        if (interfaceC0413j2 != null) {
            interfaceC0413j2.mo2017a(this, this.f2097G, this.f2101I, f6);
        }
        CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList3 = this.f2162w0;
        if (copyOnWriteArrayList3 != null) {
            Iterator<InterfaceC0413j> it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                it2.next().mo2017a(this, this.f2097G, this.f2101I, this.f2115P);
            }
        }
        this.f2090C0 = true;
    }

    /* renamed from: p0 */
    private boolean m2074p0(float f6, float f7, View view, MotionEvent motionEvent) {
        boolean z5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (m2074p0((r3.getLeft() + f6) - view.getScrollX(), (r3.getTop() + f7) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z5 = true;
                    break;
                }
            }
        }
        z5 = false;
        if (!z5) {
            this.f2139c1.set(f6, f7, (view.getRight() + f6) - view.getLeft(), (view.getBottom() + f7) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.f2139c1.contains(motionEvent.getX(), motionEvent.getY())) && m2067Z(view, motionEvent, -f6, -f7)) {
                return true;
            }
        }
        return z5;
    }

    /* renamed from: q0 */
    private void m2075q0(AttributeSet attributeSet) {
        C0429p c0429p;
        int i6;
        f2086g1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0451e.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z5 = true;
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = obtainStyledAttributes.getIndex(i7);
                if (index == C0451e.MotionLayout_layoutDescription) {
                    this.f2089C = new C0429p(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == C0451e.MotionLayout_currentState) {
                    this.f2099H = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == C0451e.MotionLayout_motionProgress) {
                    this.f2121S = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f2125U = true;
                } else if (index == C0451e.MotionLayout_applyMotionScene) {
                    z5 = obtainStyledAttributes.getBoolean(index, z5);
                } else if (index == C0451e.MotionLayout_showPaths) {
                    if (this.f2138c0 == 0) {
                        i6 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                        this.f2138c0 = i6;
                    }
                } else if (index == C0451e.MotionLayout_motionDebug) {
                    i6 = obtainStyledAttributes.getInt(index, 0);
                    this.f2138c0 = i6;
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f2089C == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z5) {
                this.f2089C = null;
            }
        }
        if (this.f2138c0 != 0) {
            m2068a0();
        }
        if (this.f2099H != -1 || (c0429p = this.f2089C) == null) {
            return;
        }
        this.f2099H = c0429p.m2386F();
        this.f2097G = this.f2089C.m2386F();
        this.f2101I = this.f2089C.m2412q();
    }

    /* renamed from: u0 */
    private void m2076u0() {
        CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList;
        if (this.f2129W == null && ((copyOnWriteArrayList = this.f2162w0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f2090C0 = false;
        Iterator<Integer> it = this.f2145f1.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            InterfaceC0413j interfaceC0413j = this.f2129W;
            if (interfaceC0413j != null) {
                interfaceC0413j.mo2018d(this, next.intValue());
            }
            CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList2 = this.f2162w0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<InterfaceC0413j> it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().mo2018d(this, next.intValue());
                }
            }
        }
        this.f2145f1.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m2077w0() {
        int childCount = getChildCount();
        this.f2135a1.m2122a();
        boolean z5 = true;
        this.f2125U = true;
        SparseArray sparseArray = new SparseArray();
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            sparseArray.put(childAt.getId(), this.f2109M.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int m2405j = this.f2089C.m2405j();
        if (m2405j != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                C0426m c0426m = this.f2109M.get(getChildAt(i8));
                if (c0426m != null) {
                    c0426m.m2318D(m2405j);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f2109M.size()];
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            C0426m c0426m2 = this.f2109M.get(getChildAt(i10));
            if (c0426m2.m2331h() != -1) {
                sparseBooleanArray.put(c0426m2.m2331h(), true);
                iArr[i9] = c0426m2.m2331h();
                i9++;
            }
        }
        if (this.f2161v0 != null) {
            for (int i11 = 0; i11 < i9; i11++) {
                C0426m c0426m3 = this.f2109M.get(findViewById(iArr[i11]));
                if (c0426m3 != null) {
                    this.f2089C.m2414t(c0426m3);
                }
            }
            Iterator<MotionHelper> it = this.f2161v0.iterator();
            while (it.hasNext()) {
                it.next().mo2033D(this, this.f2109M);
            }
            for (int i12 = 0; i12 < i9; i12++) {
                C0426m c0426m4 = this.f2109M.get(findViewById(iArr[i12]));
                if (c0426m4 != null) {
                    c0426m4.m2323I(width, height, this.f2113O, getNanoTime());
                }
            }
        } else {
            for (int i13 = 0; i13 < i9; i13++) {
                C0426m c0426m5 = this.f2109M.get(findViewById(iArr[i13]));
                if (c0426m5 != null) {
                    this.f2089C.m2414t(c0426m5);
                    c0426m5.m2323I(width, height, this.f2113O, getNanoTime());
                }
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt2 = getChildAt(i14);
            C0426m c0426m6 = this.f2109M.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && c0426m6 != null) {
                this.f2089C.m2414t(c0426m6);
                c0426m6.m2323I(width, height, this.f2113O, getNanoTime());
            }
        }
        float m2385E = this.f2089C.m2385E();
        if (m2385E != 0.0f) {
            boolean z6 = ((double) m2385E) < 0.0d;
            float abs = Math.abs(m2385E);
            float f6 = -3.4028235E38f;
            float f7 = Float.MAX_VALUE;
            int i15 = 0;
            float f8 = Float.MAX_VALUE;
            float f9 = -3.4028235E38f;
            while (true) {
                if (i15 >= childCount) {
                    z5 = false;
                    break;
                }
                C0426m c0426m7 = this.f2109M.get(getChildAt(i15));
                if (!Float.isNaN(c0426m7.f2376m)) {
                    break;
                }
                float m2337n = c0426m7.m2337n();
                float m2338o = c0426m7.m2338o();
                float f10 = z6 ? m2338o - m2337n : m2338o + m2337n;
                f8 = Math.min(f8, f10);
                f9 = Math.max(f9, f10);
                i15++;
            }
            if (!z5) {
                while (i6 < childCount) {
                    C0426m c0426m8 = this.f2109M.get(getChildAt(i6));
                    float m2337n2 = c0426m8.m2337n();
                    float m2338o2 = c0426m8.m2338o();
                    float f11 = z6 ? m2338o2 - m2337n2 : m2338o2 + m2337n2;
                    c0426m8.f2378o = 1.0f / (1.0f - abs);
                    c0426m8.f2377n = abs - (((f11 - f8) * abs) / (f9 - f8));
                    i6++;
                }
                return;
            }
            for (int i16 = 0; i16 < childCount; i16++) {
                C0426m c0426m9 = this.f2109M.get(getChildAt(i16));
                if (!Float.isNaN(c0426m9.f2376m)) {
                    f7 = Math.min(f7, c0426m9.f2376m);
                    f6 = Math.max(f6, c0426m9.f2376m);
                }
            }
            while (i6 < childCount) {
                C0426m c0426m10 = this.f2109M.get(getChildAt(i6));
                if (!Float.isNaN(c0426m10.f2376m)) {
                    c0426m10.f2378o = 1.0f / (1.0f - abs);
                    float f12 = c0426m10.f2376m;
                    c0426m10.f2377n = abs - (z6 ? ((f6 - f12) / (f6 - f7)) * abs : ((f12 - f7) * abs) / (f6 - f7));
                }
                i6++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public Rect m2078x0(ConstraintWidget constraintWidget) {
        this.f2131X0.top = constraintWidget.m1731a0();
        this.f2131X0.left = constraintWidget.m1729Z();
        Rect rect = this.f2131X0;
        int m1727Y = constraintWidget.m1727Y();
        Rect rect2 = this.f2131X0;
        rect.right = m1727Y + rect2.left;
        int m1796z = constraintWidget.m1796z();
        Rect rect3 = this.f2131X0;
        rect2.bottom = m1796z + rect3.top;
        return rect3;
    }

    /* renamed from: A0 */
    public void m2079A0(Runnable runnable) {
        m2087X(1.0f);
        this.f2114O0 = runnable;
    }

    /* renamed from: B0 */
    public void m2080B0() {
        m2087X(0.0f);
    }

    /* renamed from: C0 */
    public void m2081C0(int i6) {
        if (isAttachedToWindow()) {
            m2082D0(i6, -1, -1);
            return;
        }
        if (this.f2112N0 == null) {
            this.f2112N0 = new C0412i();
        }
        this.f2112N0.m2139d(i6);
    }

    /* renamed from: D0 */
    public void m2082D0(int i6, int i7, int i8) {
        m2083E0(i6, i7, i8, -1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0091, code lost:
    
        if (r14 > 0) goto L36;
     */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2083E0(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m2083E0(int, int, int, int):void");
    }

    /* renamed from: F0 */
    public void m2084F0() {
        this.f2135a1.m2125e(this.f2684g, this.f2089C.m2407l(this.f2097G), this.f2089C.m2407l(this.f2101I));
        m2102v0();
    }

    /* renamed from: G0 */
    public void m2085G0(int i6, C0448b c0448b) {
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            c0429p.m2393U(i6, c0448b);
        }
        m2084F0();
        if (this.f2099H == i6) {
            c0448b.m2635i(this);
        }
    }

    /* renamed from: H0 */
    public void m2086H0(int i6, View... viewArr) {
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            c0429p.m2400c0(i6, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    /* renamed from: X */
    void m2087X(float f6) {
        if (this.f2089C == null) {
            return;
        }
        float f7 = this.f2117Q;
        float f8 = this.f2115P;
        if (f7 != f8 && this.f2123T) {
            this.f2117Q = f8;
        }
        float f9 = this.f2117Q;
        if (f9 == f6) {
            return;
        }
        this.f2142e0 = false;
        this.f2121S = f6;
        this.f2113O = r0.m2411p() / 1000.0f;
        setProgress(this.f2121S);
        this.f2091D = null;
        this.f2093E = this.f2089C.m2413s();
        this.f2123T = false;
        this.f2111N = getNanoTime();
        this.f2125U = true;
        this.f2115P = f9;
        this.f2117Q = f9;
        invalidate();
    }

    /* renamed from: Y */
    public boolean m2088Y(int i6, C0426m c0426m) {
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            return c0429p.m2402g(i6, c0426m);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void dispatchDraw(android.graphics.Canvas r10) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    /* renamed from: e0 */
    void m2089e0(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            C0426m c0426m = this.f2109M.get(getChildAt(i6));
            if (c0426m != null) {
                c0426m.m2330f(z5);
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: f */
    public void mo831f(View view, View view2, int i6, int i7) {
        this.f2156q0 = getNanoTime();
        this.f2157r0 = 0.0f;
        this.f2154o0 = 0.0f;
        this.f2155p0 = 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x024e, code lost:
    
        if (r1 != r2) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0251, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0252, code lost:
    
        r22.f2099H = r2;
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x025e, code lost:
    
        if (r1 != r2) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m2090f0(boolean r23) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m2090f0(boolean):void");
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: g */
    public void mo832g(View view, int i6) {
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            float f6 = this.f2157r0;
            if (f6 == 0.0f) {
                return;
            }
            c0429p.m2390Q(this.f2154o0 / f6, this.f2155p0 / f6);
        }
    }

    public int[] getConstraintSetIds() {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            return null;
        }
        return c0429p.m2409n();
    }

    public int getCurrentState() {
        return this.f2099H;
    }

    public ArrayList<C0429p.b> getDefinedTransitions() {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            return null;
        }
        return c0429p.m2410o();
    }

    public C0415b getDesignTool() {
        if (this.f2147h0 == null) {
            this.f2147h0 = new C0415b(this);
        }
        return this.f2147h0;
    }

    public int getEndState() {
        return this.f2101I;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f2117Q;
    }

    public C0429p getScene() {
        return this.f2089C;
    }

    public int getStartState() {
        return this.f2097G;
    }

    public float getTargetPosition() {
        return this.f2121S;
    }

    public Bundle getTransitionState() {
        if (this.f2112N0 == null) {
            this.f2112N0 = new C0412i();
        }
        this.f2112N0.m2138c();
        return this.f2112N0.m2137b();
    }

    public long getTransitionTimeMs() {
        if (this.f2089C != null) {
            this.f2113O = r0.m2411p() / 1000.0f;
        }
        return (long) (this.f2113O * 1000.0f);
    }

    public float getVelocity() {
        return this.f2095F;
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: h */
    public void mo833h(View view, int i6, int i7, int[] iArr, int i8) {
        C0429p.b bVar;
        C0430q m2442B;
        int m2474q;
        C0429p c0429p = this.f2089C;
        if (c0429p == null || (bVar = c0429p.f2413c) == null || !bVar.m2443C()) {
            return;
        }
        int i9 = -1;
        if (!bVar.m2443C() || (m2442B = bVar.m2442B()) == null || (m2474q = m2442B.m2474q()) == -1 || view.getId() == m2474q) {
            if (c0429p.m2417w()) {
                C0430q m2442B2 = bVar.m2442B();
                if (m2442B2 != null && (m2442B2.m2462e() & 4) != 0) {
                    i9 = i7;
                }
                float f6 = this.f2115P;
                if ((f6 == 1.0f || f6 == 0.0f) && view.canScrollVertically(i9)) {
                    return;
                }
            }
            if (bVar.m2442B() != null && (bVar.m2442B().m2462e() & 1) != 0) {
                float m2418x = c0429p.m2418x(i6, i7);
                float f7 = this.f2117Q;
                if ((f7 <= 0.0f && m2418x < 0.0f) || (f7 >= 1.0f && m2418x > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new RunnableC0404a(this, view));
                    return;
                }
            }
            float f8 = this.f2115P;
            long nanoTime = getNanoTime();
            float f9 = i6;
            this.f2154o0 = f9;
            float f10 = i7;
            this.f2155p0 = f10;
            this.f2157r0 = (float) ((nanoTime - this.f2156q0) * 1.0E-9d);
            this.f2156q0 = nanoTime;
            c0429p.m2389P(f9, f10);
            if (f8 != this.f2115P) {
                iArr[0] = i6;
                iArr[1] = i7;
            }
            m2090f0(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f2153n0 = true;
        }
    }

    /* renamed from: i0 */
    protected void m2091i0() {
        int i6;
        CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList;
        if ((this.f2129W != null || ((copyOnWriteArrayList = this.f2162w0) != null && !copyOnWriteArrayList.isEmpty())) && this.f2087A0 == -1) {
            this.f2087A0 = this.f2099H;
            if (this.f2145f1.isEmpty()) {
                i6 = -1;
            } else {
                ArrayList<Integer> arrayList = this.f2145f1;
                i6 = arrayList.get(arrayList.size() - 1).intValue();
            }
            int i7 = this.f2099H;
            if (i6 != i7 && i7 != -1) {
                this.f2145f1.add(Integer.valueOf(i7));
            }
        }
        m2076u0();
        Runnable runnable = this.f2114O0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f2116P0;
        if (iArr == null || this.f2118Q0 <= 0) {
            return;
        }
        m2081C0(iArr[0]);
        int[] iArr2 = this.f2116P0;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f2118Q0--;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    /* renamed from: j0 */
    public void m2092j0(int i6, boolean z5, float f6) {
        InterfaceC0413j interfaceC0413j = this.f2129W;
        if (interfaceC0413j != null) {
            interfaceC0413j.mo2040c(this, i6, z5, f6);
        }
        CopyOnWriteArrayList<InterfaceC0413j> copyOnWriteArrayList = this.f2162w0;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC0413j> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().mo2040c(this, i6, z5, f6);
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0748q0
    /* renamed from: k */
    public void mo836k(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (this.f2153n0 || i6 != 0 || i7 != 0) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
        }
        this.f2153n0 = false;
    }

    /* renamed from: k0 */
    void m2093k0(int i6, float f6, float f7, float f8, float[] fArr) {
        String resourceName;
        HashMap<View, C0426m> hashMap = this.f2109M;
        View m2580o = m2580o(i6);
        C0426m c0426m = hashMap.get(m2580o);
        if (c0426m != null) {
            c0426m.m2335l(f6, f7, f8, fArr);
            float y5 = m2580o.getY();
            this.f2134a0 = f6;
            this.f2136b0 = y5;
            return;
        }
        if (m2580o == null) {
            resourceName = "" + i6;
        } else {
            resourceName = m2580o.getContext().getResources().getResourceName(i6);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: l */
    public void mo837l(View view, int i6, int i7, int i8, int i9, int i10) {
    }

    /* renamed from: l0 */
    public C0448b m2094l0(int i6) {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            return null;
        }
        return c0429p.m2407l(i6);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: m */
    public boolean mo838m(View view, View view2, int i6, int i7) {
        C0429p.b bVar;
        C0429p c0429p = this.f2089C;
        return (c0429p == null || (bVar = c0429p.f2413c) == null || bVar.m2442B() == null || (this.f2089C.f2413c.m2442B().m2462e() & 2) != 0) ? false : true;
    }

    /* renamed from: m0 */
    C0426m m2095m0(int i6) {
        return this.f2109M.get(findViewById(i6));
    }

    /* renamed from: n0 */
    public C0429p.b m2096n0(int i6) {
        return this.f2089C.m2387G(i6);
    }

    /* renamed from: o0 */
    public void m2097o0(View view, float f6, float f7, float[] fArr, int i6) {
        float f8;
        float f9 = this.f2095F;
        float f10 = this.f2117Q;
        if (this.f2091D != null) {
            float signum = Math.signum(this.f2121S - f10);
            float interpolation = this.f2091D.getInterpolation(this.f2117Q + 1.0E-5f);
            f8 = this.f2091D.getInterpolation(this.f2117Q);
            f9 = (signum * ((interpolation - f8) / 1.0E-5f)) / this.f2113O;
        } else {
            f8 = f10;
        }
        Interpolator interpolator = this.f2091D;
        if (interpolator instanceof AbstractInterpolatorC0427n) {
            f9 = ((AbstractInterpolatorC0427n) interpolator).mo2106a();
        }
        C0426m c0426m = this.f2109M.get(view);
        if ((i6 & 1) == 0) {
            c0426m.m2340r(f8, view.getWidth(), view.getHeight(), f6, f7, fArr);
        } else {
            c0426m.m2335l(f8, f6, f7, fArr);
        }
        if (i6 < 2) {
            fArr[0] = fArr[0] * f9;
            fArr[1] = fArr[1] * f9;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        C0429p.b bVar;
        int i6;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f2130W0 = display.getRotation();
        }
        C0429p c0429p = this.f2089C;
        if (c0429p != null && (i6 = this.f2099H) != -1) {
            C0448b m2407l = c0429p.m2407l(i6);
            this.f2089C.m2392T(this);
            ArrayList<MotionHelper> arrayList = this.f2161v0;
            if (arrayList != null) {
                Iterator<MotionHelper> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().m2036A(this);
                }
            }
            if (m2407l != null) {
                m2407l.m2635i(this);
            }
            this.f2097G = this.f2099H;
        }
        m2101t0();
        C0412i c0412i = this.f2112N0;
        if (c0412i != null) {
            if (this.f2132Y0) {
                post(new RunnableC0405b());
                return;
            } else {
                c0412i.m2136a();
                return;
            }
        }
        C0429p c0429p2 = this.f2089C;
        if (c0429p2 == null || (bVar = c0429p2.f2413c) == null || bVar.m2451x() != 4) {
            return;
        }
        m2104z0();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C0430q m2442B;
        int m2474q;
        RectF m2473p;
        C0429p c0429p = this.f2089C;
        if (c0429p != null && this.f2107L) {
            C0433t c0433t = c0429p.f2429s;
            if (c0433t != null) {
                c0433t.m2511h(motionEvent);
            }
            C0429p.b bVar = this.f2089C.f2413c;
            if (bVar != null && bVar.m2443C() && (m2442B = bVar.m2442B()) != null && ((motionEvent.getAction() != 0 || (m2473p = m2442B.m2473p(this, new RectF())) == null || m2473p.contains(motionEvent.getX(), motionEvent.getY())) && (m2474q = m2442B.m2474q()) != -1)) {
                View view = this.f2141d1;
                if (view == null || view.getId() != m2474q) {
                    this.f2141d1 = findViewById(m2474q);
                }
                if (this.f2141d1 != null) {
                    this.f2139c1.set(r0.getLeft(), this.f2141d1.getTop(), this.f2141d1.getRight(), this.f2141d1.getBottom());
                    if (this.f2139c1.contains(motionEvent.getX(), motionEvent.getY()) && !m2074p0(this.f2141d1.getLeft(), this.f2141d1.getTop(), this.f2141d1, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f2110M0 = true;
        try {
            if (this.f2089C == null) {
                super.onLayout(z5, i6, i7, i8, i9);
                return;
            }
            int i10 = i8 - i6;
            int i11 = i9 - i7;
            if (this.f2151l0 != i10 || this.f2152m0 != i11) {
                m2102v0();
                m2090f0(true);
            }
            this.f2151l0 = i10;
            this.f2152m0 = i11;
            this.f2149j0 = i10;
            this.f2150k0 = i11;
        } finally {
            this.f2110M0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f2089C == null) {
            super.onMeasure(i6, i7);
            return;
        }
        boolean z5 = false;
        boolean z6 = (this.f2103J == i6 && this.f2105K == i7) ? false : true;
        if (this.f2137b1) {
            this.f2137b1 = false;
            m2101t0();
            m2076u0();
            z6 = true;
        }
        if (this.f2689l) {
            z6 = true;
        }
        this.f2103J = i6;
        this.f2105K = i7;
        int m2386F = this.f2089C.m2386F();
        int m2412q = this.f2089C.m2412q();
        if ((z6 || this.f2135a1.m2126f(m2386F, m2412q)) && this.f2097G != -1) {
            super.onMeasure(i6, i7);
            this.f2135a1.m2125e(this.f2684g, this.f2089C.m2407l(m2386F), this.f2089C.m2407l(m2412q));
            this.f2135a1.m2128h();
            this.f2135a1.m2129i(m2386F, m2412q);
        } else {
            if (z6) {
                super.onMeasure(i6, i7);
            }
            z5 = true;
        }
        if (this.f2092D0 || z5) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int m1727Y = this.f2684g.m1727Y() + getPaddingLeft() + getPaddingRight();
            int m1796z = this.f2684g.m1796z() + paddingTop;
            int i8 = this.f2102I0;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                m1727Y = (int) (this.f2094E0 + (this.f2106K0 * (this.f2098G0 - r8)));
                requestLayout();
            }
            int i9 = this.f2104J0;
            if (i9 == Integer.MIN_VALUE || i9 == 0) {
                m1796z = (int) (this.f2096F0 + (this.f2106K0 * (this.f2100H0 - r8)));
                requestLayout();
            }
            setMeasuredDimension(m1727Y, m1796z);
        }
        m2072g0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            c0429p.m2395W(m2582r());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0429p c0429p = this.f2089C;
        if (c0429p == null || !this.f2107L || !c0429p.m2399b0()) {
            return super.onTouchEvent(motionEvent);
        }
        C0429p.b bVar = this.f2089C.f2413c;
        if (bVar != null && !bVar.m2443C()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f2089C.m2391R(motionEvent, getCurrentState(), this);
        if (this.f2089C.f2413c.m2444D(4)) {
            return this.f2089C.f2413c.m2442B().m2475r();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f2162w0 == null) {
                this.f2162w0 = new CopyOnWriteArrayList<>();
            }
            this.f2162w0.add(motionHelper);
            if (motionHelper.m2042z()) {
                if (this.f2159t0 == null) {
                    this.f2159t0 = new ArrayList<>();
                }
                this.f2159t0.add(motionHelper);
            }
            if (motionHelper.m2041y()) {
                if (this.f2160u0 == null) {
                    this.f2160u0 = new ArrayList<>();
                }
                this.f2160u0.add(motionHelper);
            }
            if (motionHelper.mo2034x()) {
                if (this.f2161v0 == null) {
                    this.f2161v0 = new ArrayList<>();
                }
                this.f2161v0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f2159t0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f2160u0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: r0 */
    public boolean m2098r0() {
        return this.f2107L;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C0429p c0429p;
        C0429p.b bVar;
        if (!this.f2092D0 && this.f2099H == -1 && (c0429p = this.f2089C) != null && (bVar = c0429p.f2413c) != null) {
            int m2453z = bVar.m2453z();
            if (m2453z == 0) {
                return;
            }
            if (m2453z == 2) {
                int childCount = getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    this.f2109M.get(getChildAt(i6)).m2345z();
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* renamed from: s0 */
    protected InterfaceC0410g m2099s0() {
        return C0411h.m2135f();
    }

    public void setDebugMode(int i6) {
        this.f2138c0 = i6;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z5) {
        this.f2132Y0 = z5;
    }

    public void setInteractionEnabled(boolean z5) {
        this.f2107L = z5;
    }

    public void setInterpolatedProgress(float f6) {
        if (this.f2089C != null) {
            setState(TransitionState.MOVING);
            Interpolator m2413s = this.f2089C.m2413s();
            if (m2413s != null) {
                setProgress(m2413s.getInterpolation(f6));
                return;
            }
        }
        setProgress(f6);
    }

    public void setOnHide(float f6) {
        ArrayList<MotionHelper> arrayList = this.f2160u0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f2160u0.get(i6).setProgress(f6);
            }
        }
    }

    public void setOnShow(float f6) {
        ArrayList<MotionHelper> arrayList = this.f2159t0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f2159t0.get(i6).setProgress(f6);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r5.f2117Q == 0.0f) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
    
        if (r5.f2117Q == 1.0f) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setProgress(float r6) {
        /*
            r5 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 < 0) goto Lb
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 <= 0) goto L12
        Lb:
            java.lang.String r3 = "MotionLayout"
            java.lang.String r4 = "Warning! Progress is defined for values between 0.0 and 1.0 inclusive"
            android.util.Log.w(r3, r4)
        L12:
            boolean r3 = r5.isAttachedToWindow()
            if (r3 != 0) goto L29
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = r5.f2112N0
            if (r0 != 0) goto L23
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = new androidx.constraintlayout.motion.widget.MotionLayout$i
            r0.<init>()
            r5.f2112N0 = r0
        L23:
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = r5.f2112N0
            r0.m2140e(r6)
            return
        L29:
            if (r2 > 0) goto L49
            float r2 = r5.f2117Q
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L3c
            int r0 = r5.f2099H
            int r2 = r5.f2101I
            if (r0 != r2) goto L3c
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r5.setState(r0)
        L3c:
            int r0 = r5.f2097G
            r5.f2099H = r0
            float r0 = r5.f2117Q
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L71
        L46:
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            goto L6e
        L49:
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L69
            float r2 = r5.f2117Q
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L5e
            int r1 = r5.f2099H
            int r2 = r5.f2097G
            if (r1 != r2) goto L5e
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r5.setState(r1)
        L5e:
            int r1 = r5.f2101I
            r5.f2099H = r1
            float r1 = r5.f2117Q
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L71
            goto L46
        L69:
            r0 = -1
            r5.f2099H = r0
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
        L6e:
            r5.setState(r0)
        L71:
            androidx.constraintlayout.motion.widget.p r0 = r5.f2089C
            if (r0 != 0) goto L76
            return
        L76:
            r0 = 1
            r5.f2123T = r0
            r5.f2121S = r6
            r5.f2115P = r6
            r1 = -1
            r5.f2119R = r1
            r5.f2111N = r1
            r6 = 0
            r5.f2091D = r6
            r5.f2125U = r0
            r5.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.setProgress(float):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if (r4 > 0.0f) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        m2087X(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r3 > 0.5f) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setProgress(float r3, float r4) {
        /*
            r2 = this;
            boolean r0 = r2.isAttachedToWindow()
            if (r0 != 0) goto L1c
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = r2.f2112N0
            if (r0 != 0) goto L11
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = new androidx.constraintlayout.motion.widget.MotionLayout$i
            r0.<init>()
            r2.f2112N0 = r0
        L11:
            androidx.constraintlayout.motion.widget.MotionLayout$i r0 = r2.f2112N0
            r0.m2140e(r3)
            androidx.constraintlayout.motion.widget.MotionLayout$i r3 = r2.f2112N0
            r3.m2143h(r4)
            return
        L1c:
            r2.setProgress(r3)
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r2.setState(r0)
            r2.f2095F = r4
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 == 0) goto L35
            if (r4 <= 0) goto L30
            goto L31
        L30:
            r0 = 0
        L31:
            r2.m2087X(r0)
            goto L44
        L35:
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 == 0) goto L44
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 == 0) goto L44
            r4 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L30
            goto L31
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.setProgress(float, float):void");
    }

    public void setScene(C0429p c0429p) {
        this.f2089C = c0429p;
        c0429p.m2395W(m2582r());
        m2102v0();
    }

    void setStartState(int i6) {
        if (isAttachedToWindow()) {
            this.f2099H = i6;
            return;
        }
        if (this.f2112N0 == null) {
            this.f2112N0 = new C0412i();
        }
        this.f2112N0.m2141f(i6);
        this.f2112N0.m2139d(i6);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i6, int i7, int i8) {
        setState(TransitionState.SETUP);
        this.f2099H = i6;
        this.f2097G = -1;
        this.f2101I = -1;
        C0447a c0447a = this.f2692o;
        if (c0447a != null) {
            c0447a.m2601d(i6, i7, i8);
            return;
        }
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            c0429p.m2407l(i6).m2635i(this);
        }
    }

    void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f2099H == -1) {
            return;
        }
        TransitionState transitionState3 = this.f2133Z0;
        this.f2133Z0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            m2073h0();
        }
        int i6 = C0406c.f2169a[transitionState3.ordinal()];
        if (i6 == 1 || i6 == 2) {
            if (transitionState == transitionState4) {
                m2073h0();
            }
            if (transitionState != transitionState2) {
                return;
            }
        } else if (i6 != 3 || transitionState != transitionState2) {
            return;
        }
        m2091i0();
    }

    public void setTransition(int i6) {
        C0429p c0429p;
        int i7;
        if (this.f2089C != null) {
            C0429p.b m2096n0 = m2096n0(i6);
            this.f2097G = m2096n0.m2441A();
            this.f2101I = m2096n0.m2452y();
            if (!isAttachedToWindow()) {
                if (this.f2112N0 == null) {
                    this.f2112N0 = new C0412i();
                }
                this.f2112N0.m2141f(this.f2097G);
                this.f2112N0.m2139d(this.f2101I);
                return;
            }
            int i8 = this.f2099H;
            float f6 = i8 == this.f2097G ? 0.0f : i8 == this.f2101I ? 1.0f : Float.NaN;
            this.f2089C.m2397Y(m2096n0);
            this.f2135a1.m2125e(this.f2684g, this.f2089C.m2407l(this.f2097G), this.f2089C.m2407l(this.f2101I));
            m2102v0();
            if (this.f2117Q != f6) {
                if (f6 == 0.0f) {
                    m2089e0(true);
                    c0429p = this.f2089C;
                    i7 = this.f2097G;
                } else if (f6 == 1.0f) {
                    m2089e0(false);
                    c0429p = this.f2089C;
                    i7 = this.f2101I;
                }
                c0429p.m2407l(i7).m2635i(this);
            }
            this.f2117Q = Float.isNaN(f6) ? 0.0f : f6;
            if (!Float.isNaN(f6)) {
                setProgress(f6);
                return;
            }
            Log.v("MotionLayout", C0414a.m2145b() + " transitionToStart ");
            m2080B0();
        }
    }

    public void setTransition(int i6, int i7) {
        if (!isAttachedToWindow()) {
            if (this.f2112N0 == null) {
                this.f2112N0 = new C0412i();
            }
            this.f2112N0.m2141f(i6);
            this.f2112N0.m2139d(i7);
            return;
        }
        C0429p c0429p = this.f2089C;
        if (c0429p != null) {
            this.f2097G = i6;
            this.f2101I = i7;
            c0429p.m2396X(i6, i7);
            this.f2135a1.m2125e(this.f2684g, this.f2089C.m2407l(i6), this.f2089C.m2407l(i7));
            m2102v0();
            this.f2117Q = 0.0f;
            m2080B0();
        }
    }

    protected void setTransition(C0429p.b bVar) {
        this.f2089C.m2397Y(bVar);
        setState(TransitionState.SETUP);
        float f6 = this.f2099H == this.f2089C.m2412q() ? 1.0f : 0.0f;
        this.f2117Q = f6;
        this.f2115P = f6;
        this.f2121S = f6;
        this.f2119R = bVar.m2444D(1) ? -1L : getNanoTime();
        int m2386F = this.f2089C.m2386F();
        int m2412q = this.f2089C.m2412q();
        if (m2386F == this.f2097G && m2412q == this.f2101I) {
            return;
        }
        this.f2097G = m2386F;
        this.f2101I = m2412q;
        this.f2089C.m2396X(m2386F, m2412q);
        this.f2135a1.m2125e(this.f2684g, this.f2089C.m2407l(this.f2097G), this.f2089C.m2407l(this.f2101I));
        this.f2135a1.m2129i(this.f2097G, this.f2101I);
        this.f2135a1.m2128h();
        m2102v0();
    }

    public void setTransitionDuration(int i6) {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            c0429p.m2394V(i6);
        }
    }

    public void setTransitionListener(InterfaceC0413j interfaceC0413j) {
        this.f2129W = interfaceC0413j;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f2112N0 == null) {
            this.f2112N0 = new C0412i();
        }
        this.f2112N0.m2142g(bundle);
        if (isAttachedToWindow()) {
            this.f2112N0.m2136a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: t */
    protected void mo2100t(int i6) {
        this.f2692o = null;
    }

    /* renamed from: t0 */
    void m2101t0() {
        C0429p c0429p = this.f2089C;
        if (c0429p == null) {
            return;
        }
        if (c0429p.m2403h(this, this.f2099H)) {
            requestLayout();
            return;
        }
        int i6 = this.f2099H;
        if (i6 != -1) {
            this.f2089C.m2401f(this, i6);
        }
        if (this.f2089C.m2399b0()) {
            this.f2089C.m2398Z();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C0414a.m2146c(context, this.f2097G) + "->" + C0414a.m2146c(context, this.f2101I) + " (pos:" + this.f2117Q + " Dpos/Dt:" + this.f2095F;
    }

    /* renamed from: v0 */
    public void m2102v0() {
        this.f2135a1.m2128h();
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r10 != 7) goto L37;
     */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2103y0(int r10, float r11, float r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m2103y0(int, float, float):void");
    }

    /* renamed from: z0 */
    public void m2104z0() {
        m2087X(1.0f);
        this.f2114O0 = null;
    }
}
