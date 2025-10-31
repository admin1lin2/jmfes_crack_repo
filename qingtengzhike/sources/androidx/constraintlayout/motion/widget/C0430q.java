package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0451e;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.constraintlayout.motion.widget.q */
/* loaded from: classes.dex */
class C0430q {

    /* renamed from: G */
    private static final float[][] f2454G = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: H */
    private static final float[][] f2455H = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: r */
    private float f2479r;

    /* renamed from: s */
    private float f2480s;

    /* renamed from: t */
    private final MotionLayout f2481t;

    /* renamed from: a */
    private int f2462a = 0;

    /* renamed from: b */
    private int f2463b = 0;

    /* renamed from: c */
    private int f2464c = 0;

    /* renamed from: d */
    private int f2465d = -1;

    /* renamed from: e */
    private int f2466e = -1;

    /* renamed from: f */
    private int f2467f = -1;

    /* renamed from: g */
    private float f2468g = 0.5f;

    /* renamed from: h */
    private float f2469h = 0.5f;

    /* renamed from: i */
    float f2470i = 0.5f;

    /* renamed from: j */
    float f2471j = 0.5f;

    /* renamed from: k */
    private int f2472k = -1;

    /* renamed from: l */
    boolean f2473l = false;

    /* renamed from: m */
    private float f2474m = 0.0f;

    /* renamed from: n */
    private float f2475n = 1.0f;

    /* renamed from: o */
    private boolean f2476o = false;

    /* renamed from: p */
    private float[] f2477p = new float[2];

    /* renamed from: q */
    private int[] f2478q = new int[2];

    /* renamed from: u */
    private float f2482u = 4.0f;

    /* renamed from: v */
    private float f2483v = 1.2f;

    /* renamed from: w */
    private boolean f2484w = true;

    /* renamed from: x */
    private float f2485x = 1.0f;

    /* renamed from: y */
    private int f2486y = 0;

    /* renamed from: z */
    private float f2487z = 10.0f;

    /* renamed from: A */
    private float f2456A = 10.0f;

    /* renamed from: B */
    private float f2457B = 1.0f;

    /* renamed from: C */
    private float f2458C = Float.NaN;

    /* renamed from: D */
    private float f2459D = Float.NaN;

    /* renamed from: E */
    private int f2460E = 0;

    /* renamed from: F */
    private int f2461F = 0;

    /* renamed from: androidx.constraintlayout.motion.widget.q$a */
    class a implements View.OnTouchListener {
        a(C0430q c0430q) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.q$b */
    class b implements NestedScrollView.InterfaceC0800c {
        b(C0430q c0430q) {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0800c
        /* renamed from: a */
        public void mo304a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9) {
        }
    }

    C0430q(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f2481t = motionLayout;
        m2458c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: b */
    private void m2457b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = typedArray.getIndex(i6);
            if (index == C0451e.OnSwipe_touchAnchorId) {
                this.f2465d = typedArray.getResourceId(index, this.f2465d);
            } else if (index == C0451e.OnSwipe_touchAnchorSide) {
                int i7 = typedArray.getInt(index, this.f2462a);
                this.f2462a = i7;
                float[] fArr = f2454G[i7];
                this.f2469h = fArr[0];
                this.f2468g = fArr[1];
            } else if (index == C0451e.OnSwipe_dragDirection) {
                int i8 = typedArray.getInt(index, this.f2463b);
                this.f2463b = i8;
                float[][] fArr2 = f2455H;
                if (i8 < fArr2.length) {
                    float[] fArr3 = fArr2[i8];
                    this.f2474m = fArr3[0];
                    this.f2475n = fArr3[1];
                } else {
                    this.f2475n = Float.NaN;
                    this.f2474m = Float.NaN;
                    this.f2473l = true;
                }
            } else if (index == C0451e.OnSwipe_maxVelocity) {
                this.f2482u = typedArray.getFloat(index, this.f2482u);
            } else if (index == C0451e.OnSwipe_maxAcceleration) {
                this.f2483v = typedArray.getFloat(index, this.f2483v);
            } else if (index == C0451e.OnSwipe_moveWhenScrollAtTop) {
                this.f2484w = typedArray.getBoolean(index, this.f2484w);
            } else if (index == C0451e.OnSwipe_dragScale) {
                this.f2485x = typedArray.getFloat(index, this.f2485x);
            } else if (index == C0451e.OnSwipe_dragThreshold) {
                this.f2487z = typedArray.getFloat(index, this.f2487z);
            } else if (index == C0451e.OnSwipe_touchRegionId) {
                this.f2466e = typedArray.getResourceId(index, this.f2466e);
            } else if (index == C0451e.OnSwipe_onTouchUp) {
                this.f2464c = typedArray.getInt(index, this.f2464c);
            } else if (index == C0451e.OnSwipe_nestedScrollFlags) {
                this.f2486y = typedArray.getInteger(index, 0);
            } else if (index == C0451e.OnSwipe_limitBoundsTo) {
                this.f2467f = typedArray.getResourceId(index, 0);
            } else if (index == C0451e.OnSwipe_rotationCenterId) {
                this.f2472k = typedArray.getResourceId(index, this.f2472k);
            } else if (index == C0451e.OnSwipe_springDamping) {
                this.f2456A = typedArray.getFloat(index, this.f2456A);
            } else if (index == C0451e.OnSwipe_springMass) {
                this.f2457B = typedArray.getFloat(index, this.f2457B);
            } else if (index == C0451e.OnSwipe_springStiffness) {
                this.f2458C = typedArray.getFloat(index, this.f2458C);
            } else if (index == C0451e.OnSwipe_springStopThreshold) {
                this.f2459D = typedArray.getFloat(index, this.f2459D);
            } else if (index == C0451e.OnSwipe_springBoundary) {
                this.f2460E = typedArray.getInt(index, this.f2460E);
            } else if (index == C0451e.OnSwipe_autoCompleteMode) {
                this.f2461F = typedArray.getInt(index, this.f2461F);
            }
        }
    }

    /* renamed from: c */
    private void m2458c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0451e.OnSwipe);
        m2457b(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    void m2459A() {
        View view;
        int i6 = this.f2465d;
        if (i6 != -1) {
            view = this.f2481t.findViewById(i6);
            if (view == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + C0414a.m2146c(this.f2481t.getContext(), this.f2465d));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new a(this));
            nestedScrollView.setOnScrollChangeListener(new b(this));
        }
    }

    /* renamed from: a */
    float m2460a(float f6, float f7) {
        return (f6 * this.f2474m) + (f7 * this.f2475n);
    }

    /* renamed from: d */
    public int m2461d() {
        return this.f2461F;
    }

    /* renamed from: e */
    public int m2462e() {
        return this.f2486y;
    }

    /* renamed from: f */
    RectF m2463f(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i6 = this.f2467f;
        if (i6 == -1 || (findViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: g */
    float m2464g() {
        return this.f2483v;
    }

    /* renamed from: h */
    public float m2465h() {
        return this.f2482u;
    }

    /* renamed from: i */
    boolean m2466i() {
        return this.f2484w;
    }

    /* renamed from: j */
    float m2467j(float f6, float f7) {
        this.f2481t.m2093k0(this.f2465d, this.f2481t.getProgress(), this.f2469h, this.f2468g, this.f2477p);
        float f8 = this.f2474m;
        if (f8 != 0.0f) {
            float[] fArr = this.f2477p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f6 * f8) / fArr[0];
        }
        float[] fArr2 = this.f2477p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f7 * this.f2475n) / fArr2[1];
    }

    /* renamed from: k */
    public int m2468k() {
        return this.f2460E;
    }

    /* renamed from: l */
    public float m2469l() {
        return this.f2456A;
    }

    /* renamed from: m */
    public float m2470m() {
        return this.f2457B;
    }

    /* renamed from: n */
    public float m2471n() {
        return this.f2458C;
    }

    /* renamed from: o */
    public float m2472o() {
        return this.f2459D;
    }

    /* renamed from: p */
    RectF m2473p(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i6 = this.f2466e;
        if (i6 == -1 || (findViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: q */
    int m2474q() {
        return this.f2466e;
    }

    /* renamed from: r */
    boolean m2475r() {
        return this.f2476o;
    }

    /* renamed from: s */
    void m2476s(MotionEvent motionEvent, MotionLayout.InterfaceC0410g interfaceC0410g, int i6, C0429p c0429p) {
        int i7;
        if (this.f2473l) {
            m2477t(motionEvent, interfaceC0410g, i6, c0429p);
            return;
        }
        interfaceC0410g.mo2131b(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2479r = motionEvent.getRawX();
            this.f2480s = motionEvent.getRawY();
            this.f2476o = false;
            return;
        }
        if (action == 1) {
            this.f2476o = false;
            interfaceC0410g.mo2134e(1000);
            float mo2133d = interfaceC0410g.mo2133d();
            float mo2132c = interfaceC0410g.mo2132c();
            float progress = this.f2481t.getProgress();
            int i8 = this.f2465d;
            if (i8 != -1) {
                this.f2481t.m2093k0(i8, progress, this.f2469h, this.f2468g, this.f2477p);
            } else {
                float min = Math.min(this.f2481t.getWidth(), this.f2481t.getHeight());
                float[] fArr = this.f2477p;
                fArr[1] = this.f2475n * min;
                fArr[0] = min * this.f2474m;
            }
            float f6 = this.f2474m;
            float[] fArr2 = this.f2477p;
            float f7 = f6 != 0.0f ? mo2133d / fArr2[0] : mo2132c / fArr2[1];
            float f8 = !Float.isNaN(f7) ? (f7 / 3.0f) + progress : progress;
            if (f8 != 0.0f && f8 != 1.0f && (i7 = this.f2464c) != 3) {
                float f9 = ((double) f8) < 0.5d ? 0.0f : 1.0f;
                if (i7 == 6) {
                    if (progress + f7 < 0.0f) {
                        f7 = Math.abs(f7);
                    }
                    f9 = 1.0f;
                }
                if (this.f2464c == 7) {
                    if (progress + f7 > 1.0f) {
                        f7 = -Math.abs(f7);
                    }
                    f9 = 0.0f;
                }
                this.f2481t.m2103y0(this.f2464c, f9, f7);
                if (0.0f < progress && 1.0f > progress) {
                    return;
                }
            } else if (0.0f < f8 && 1.0f > f8) {
                return;
            }
            this.f2481t.setState(MotionLayout.TransitionState.FINISHED);
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f2480s;
        float rawX = motionEvent.getRawX() - this.f2479r;
        if (Math.abs((this.f2474m * rawX) + (this.f2475n * rawY)) > this.f2487z || this.f2476o) {
            float progress2 = this.f2481t.getProgress();
            if (!this.f2476o) {
                this.f2476o = true;
                this.f2481t.setProgress(progress2);
            }
            int i9 = this.f2465d;
            if (i9 != -1) {
                this.f2481t.m2093k0(i9, progress2, this.f2469h, this.f2468g, this.f2477p);
            } else {
                float min2 = Math.min(this.f2481t.getWidth(), this.f2481t.getHeight());
                float[] fArr3 = this.f2477p;
                fArr3[1] = this.f2475n * min2;
                fArr3[0] = min2 * this.f2474m;
            }
            float f10 = this.f2474m;
            float[] fArr4 = this.f2477p;
            if (Math.abs(((f10 * fArr4[0]) + (this.f2475n * fArr4[1])) * this.f2485x) < 0.01d) {
                float[] fArr5 = this.f2477p;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float max = Math.max(Math.min(progress2 + (this.f2474m != 0.0f ? rawX / this.f2477p[0] : rawY / this.f2477p[1]), 1.0f), 0.0f);
            if (this.f2464c == 6) {
                max = Math.max(max, 0.01f);
            }
            if (this.f2464c == 7) {
                max = Math.min(max, 0.99f);
            }
            float progress3 = this.f2481t.getProgress();
            if (max != progress3) {
                if (progress3 == 0.0f || progress3 == 1.0f) {
                    this.f2481t.m2089e0(progress3 == 0.0f);
                }
                this.f2481t.setProgress(max);
                interfaceC0410g.mo2134e(1000);
                this.f2481t.f2095F = this.f2474m != 0.0f ? interfaceC0410g.mo2133d() / this.f2477p[0] : interfaceC0410g.mo2132c() / this.f2477p[1];
            } else {
                this.f2481t.f2095F = 0.0f;
            }
            this.f2479r = motionEvent.getRawX();
            this.f2480s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x028e  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m2477t(android.view.MotionEvent r24, androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC0410g r25, int r26, androidx.constraintlayout.motion.widget.C0429p r27) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C0430q.m2477t(android.view.MotionEvent, androidx.constraintlayout.motion.widget.MotionLayout$g, int, androidx.constraintlayout.motion.widget.p):void");
    }

    public String toString() {
        if (Float.isNaN(this.f2474m)) {
            return "rotation";
        }
        return this.f2474m + " , " + this.f2475n;
    }

    /* renamed from: u */
    void m2478u(float f6, float f7) {
        float progress = this.f2481t.getProgress();
        if (!this.f2476o) {
            this.f2476o = true;
            this.f2481t.setProgress(progress);
        }
        this.f2481t.m2093k0(this.f2465d, progress, this.f2469h, this.f2468g, this.f2477p);
        float f8 = this.f2474m;
        float[] fArr = this.f2477p;
        if (Math.abs((f8 * fArr[0]) + (this.f2475n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f2477p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f9 = this.f2474m;
        float max = Math.max(Math.min(progress + (f9 != 0.0f ? (f6 * f9) / this.f2477p[0] : (f7 * this.f2475n) / this.f2477p[1]), 1.0f), 0.0f);
        if (max != this.f2481t.getProgress()) {
            this.f2481t.setProgress(max);
        }
    }

    /* renamed from: v */
    void m2479v(float f6, float f7) {
        this.f2476o = false;
        float progress = this.f2481t.getProgress();
        this.f2481t.m2093k0(this.f2465d, progress, this.f2469h, this.f2468g, this.f2477p);
        float f8 = this.f2474m;
        float[] fArr = this.f2477p;
        float f9 = f8 != 0.0f ? (f6 * f8) / fArr[0] : (f7 * this.f2475n) / fArr[1];
        if (!Float.isNaN(f9)) {
            progress += f9 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z5 = progress != 1.0f;
            int i6 = this.f2464c;
            if ((i6 != 3) && z5) {
                this.f2481t.m2103y0(i6, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f9);
            }
        }
    }

    /* renamed from: w */
    void m2480w(float f6, float f7) {
        this.f2479r = f6;
        this.f2480s = f7;
    }

    /* renamed from: x */
    public void m2481x(boolean z5) {
        if (z5) {
            float[][] fArr = f2455H;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f2454G;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f2455H;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f2454G;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = f2454G[this.f2462a];
        this.f2469h = fArr5[0];
        this.f2468g = fArr5[1];
        int i6 = this.f2463b;
        float[][] fArr6 = f2455H;
        if (i6 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i6];
        this.f2474m = fArr7[0];
        this.f2475n = fArr7[1];
    }

    /* renamed from: y */
    public void m2482y(int i6) {
        this.f2464c = i6;
    }

    /* renamed from: z */
    void m2483z(float f6, float f7) {
        this.f2479r = f6;
        this.f2480s = f7;
        this.f2476o = false;
    }
}
