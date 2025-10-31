package p161y;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.C0664b1;
import java.util.Arrays;

/* renamed from: y.d */
/* loaded from: classes.dex */
public class C3483d {

    /* renamed from: x */
    private static final Interpolator f14500x = new a();

    /* renamed from: a */
    private int f14501a;

    /* renamed from: b */
    private int f14502b;

    /* renamed from: d */
    private float[] f14504d;

    /* renamed from: e */
    private float[] f14505e;

    /* renamed from: f */
    private float[] f14506f;

    /* renamed from: g */
    private float[] f14507g;

    /* renamed from: h */
    private int[] f14508h;

    /* renamed from: i */
    private int[] f14509i;

    /* renamed from: j */
    private int[] f14510j;

    /* renamed from: k */
    private int f14511k;

    /* renamed from: l */
    private VelocityTracker f14512l;

    /* renamed from: m */
    private float f14513m;

    /* renamed from: n */
    private float f14514n;

    /* renamed from: o */
    private int f14515o;

    /* renamed from: p */
    private final int f14516p;

    /* renamed from: q */
    private int f14517q;

    /* renamed from: r */
    private OverScroller f14518r;

    /* renamed from: s */
    private final c f14519s;

    /* renamed from: t */
    private View f14520t;

    /* renamed from: u */
    private boolean f14521u;

    /* renamed from: v */
    private final ViewGroup f14522v;

    /* renamed from: c */
    private int f14503c = -1;

    /* renamed from: w */
    private final Runnable f14523w = new b();

    /* renamed from: y.d$a */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* renamed from: y.d$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3483d.this.m17255L(0);
        }
    }

    /* renamed from: y.d$c */
    public static abstract class c {
        /* renamed from: a */
        public abstract int mo4378a(View view, int i6, int i7);

        /* renamed from: b */
        public abstract int mo4379b(View view, int i6, int i7);

        /* renamed from: c */
        public int m17273c(int i6) {
            return i6;
        }

        /* renamed from: d */
        public int mo4380d(View view) {
            return 0;
        }

        /* renamed from: e */
        public int mo8817e(View view) {
            return 0;
        }

        /* renamed from: f */
        public void mo4381f(int i6, int i7) {
        }

        /* renamed from: g */
        public boolean mo4382g(int i6) {
            return false;
        }

        /* renamed from: h */
        public void mo4383h(int i6, int i7) {
        }

        /* renamed from: i */
        public void mo4384i(View view, int i6) {
        }

        /* renamed from: j */
        public abstract void mo4385j(int i6);

        /* renamed from: k */
        public abstract void mo4386k(View view, int i6, int i7, int i8, int i9);

        /* renamed from: l */
        public abstract void mo4387l(View view, float f6, float f7);

        /* renamed from: m */
        public abstract boolean mo4388m(View view, int i6);
    }

    private C3483d(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f14522v = viewGroup;
        this.f14519s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f14516p = i6;
        this.f14515o = i6;
        this.f14502b = viewConfiguration.getScaledTouchSlop();
        this.f14513m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f14514n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14518r = new OverScroller(context, f14500x);
    }

    /* renamed from: E */
    private boolean m17228E(int i6) {
        if (m17252D(i6)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i6 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: H */
    private void m17229H() {
        this.f14512l.computeCurrentVelocity(1000, this.f14513m);
        m17243q(m17235h(this.f14512l.getXVelocity(this.f14503c), this.f14514n, this.f14513m), m17235h(this.f14512l.getYVelocity(this.f14503c), this.f14514n, this.f14513m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [y.d$c] */
    /* renamed from: I */
    private void m17230I(float f6, float f7, int i6) {
        boolean m17233d = m17233d(f6, f7, i6, 1);
        boolean z5 = m17233d;
        if (m17233d(f7, f6, i6, 4)) {
            z5 = (m17233d ? 1 : 0) | 4;
        }
        boolean z6 = z5;
        if (m17233d(f6, f7, i6, 2)) {
            z6 = (z5 ? 1 : 0) | 2;
        }
        ?? r02 = z6;
        if (m17233d(f7, f6, i6, 8)) {
            r02 = (z6 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f14509i;
            iArr[i6] = iArr[i6] | r02;
            this.f14519s.mo4381f(r02, i6);
        }
    }

    /* renamed from: J */
    private void m17231J(float f6, float f7, int i6) {
        m17246t(i6);
        float[] fArr = this.f14504d;
        this.f14506f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f14505e;
        this.f14507g[i6] = f7;
        fArr2[i6] = f7;
        this.f14508h[i6] = m17248z((int) f6, (int) f7);
        this.f14511k |= 1 << i6;
    }

    /* renamed from: K */
    private void m17232K(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (m17228E(pointerId)) {
                float x5 = motionEvent.getX(i6);
                float y5 = motionEvent.getY(i6);
                this.f14506f[pointerId] = x5;
                this.f14507g[pointerId] = y5;
            }
        }
    }

    /* renamed from: d */
    private boolean m17233d(float f6, float f7, int i6, int i7) {
        float abs = Math.abs(f6);
        float abs2 = Math.abs(f7);
        if ((this.f14508h[i6] & i7) != i7 || (this.f14517q & i7) == 0 || (this.f14510j[i6] & i7) == i7 || (this.f14509i[i6] & i7) == i7) {
            return false;
        }
        int i8 = this.f14502b;
        if (abs <= i8 && abs2 <= i8) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f14519s.mo4382g(i7)) {
            return (this.f14509i[i6] & i7) == 0 && abs > ((float) this.f14502b);
        }
        int[] iArr = this.f14510j;
        iArr[i6] = iArr[i6] | i7;
        return false;
    }

    /* renamed from: g */
    private boolean m17234g(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z5 = this.f14519s.mo4380d(view) > 0;
        boolean z6 = this.f14519s.mo8817e(view) > 0;
        if (!z5 || !z6) {
            return z5 ? Math.abs(f6) > ((float) this.f14502b) : z6 && Math.abs(f7) > ((float) this.f14502b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i6 = this.f14502b;
        return f8 > ((float) (i6 * i6));
    }

    /* renamed from: h */
    private float m17235h(float f6, float f7, float f8) {
        float abs = Math.abs(f6);
        if (abs < f7) {
            return 0.0f;
        }
        return abs > f8 ? f6 > 0.0f ? f8 : -f8 : f6;
    }

    /* renamed from: i */
    private int m17236i(int i6, int i7, int i8) {
        int abs = Math.abs(i6);
        if (abs < i7) {
            return 0;
        }
        return abs > i8 ? i6 > 0 ? i8 : -i8 : i6;
    }

    /* renamed from: j */
    private void m17237j() {
        float[] fArr = this.f14504d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f14505e, 0.0f);
        Arrays.fill(this.f14506f, 0.0f);
        Arrays.fill(this.f14507g, 0.0f);
        Arrays.fill(this.f14508h, 0);
        Arrays.fill(this.f14509i, 0);
        Arrays.fill(this.f14510j, 0);
        this.f14511k = 0;
    }

    /* renamed from: k */
    private void m17238k(int i6) {
        if (this.f14504d == null || !m17252D(i6)) {
            return;
        }
        this.f14504d[i6] = 0.0f;
        this.f14505e[i6] = 0.0f;
        this.f14506f[i6] = 0.0f;
        this.f14507g[i6] = 0.0f;
        this.f14508h[i6] = 0;
        this.f14509i[i6] = 0;
        this.f14510j[i6] = 0;
        this.f14511k = (~(1 << i6)) & this.f14511k;
    }

    /* renamed from: l */
    private int m17239l(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f14522v.getWidth();
        float f6 = width / 2;
        float m17244r = f6 + (m17244r(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int abs = Math.abs(i7);
        return Math.min(abs > 0 ? Math.round(Math.abs(m17244r / abs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: m */
    private int m17240m(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int m17236i = m17236i(i8, (int) this.f14514n, (int) this.f14513m);
        int m17236i2 = m17236i(i9, (int) this.f14514n, (int) this.f14513m);
        int abs = Math.abs(i6);
        int abs2 = Math.abs(i7);
        int abs3 = Math.abs(m17236i);
        int abs4 = Math.abs(m17236i2);
        int i10 = abs3 + abs4;
        int i11 = abs + abs2;
        if (m17236i != 0) {
            f6 = abs3;
            f7 = i10;
        } else {
            f6 = abs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (m17236i2 != 0) {
            f8 = abs4;
            f9 = i10;
        } else {
            f8 = abs2;
            f9 = i11;
        }
        return (int) ((m17239l(i6, m17236i, this.f14519s.mo4380d(view)) * f10) + (m17239l(i7, m17236i2, this.f14519s.mo8817e(view)) * (f8 / f9)));
    }

    /* renamed from: o */
    public static C3483d m17241o(ViewGroup viewGroup, float f6, c cVar) {
        C3483d m17242p = m17242p(viewGroup, cVar);
        m17242p.f14502b = (int) (m17242p.f14502b * (1.0f / f6));
        return m17242p;
    }

    /* renamed from: p */
    public static C3483d m17242p(ViewGroup viewGroup, c cVar) {
        return new C3483d(viewGroup.getContext(), viewGroup, cVar);
    }

    /* renamed from: q */
    private void m17243q(float f6, float f7) {
        this.f14521u = true;
        this.f14519s.mo4387l(this.f14520t, f6, f7);
        this.f14521u = false;
        if (this.f14501a == 1) {
            m17255L(0);
        }
    }

    /* renamed from: r */
    private float m17244r(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    /* renamed from: s */
    private void m17245s(int i6, int i7, int i8, int i9) {
        int left = this.f14520t.getLeft();
        int top = this.f14520t.getTop();
        if (i8 != 0) {
            i6 = this.f14519s.mo4378a(this.f14520t, i6, i8);
            C0664b1.m3606e0(this.f14520t, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f14519s.mo4379b(this.f14520t, i7, i9);
            C0664b1.m3608f0(this.f14520t, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f14519s.mo4386k(this.f14520t, i10, i11, i10 - left, i11 - top);
    }

    /* renamed from: t */
    private void m17246t(int i6) {
        float[] fArr = this.f14504d;
        if (fArr == null || fArr.length <= i6) {
            int i7 = i6 + 1;
            float[] fArr2 = new float[i7];
            float[] fArr3 = new float[i7];
            float[] fArr4 = new float[i7];
            float[] fArr5 = new float[i7];
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f14505e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f14506f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f14507g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f14508h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f14509i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f14510j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f14504d = fArr2;
            this.f14505e = fArr3;
            this.f14506f = fArr4;
            this.f14507g = fArr5;
            this.f14508h = iArr;
            this.f14509i = iArr2;
            this.f14510j = iArr3;
        }
    }

    /* renamed from: v */
    private boolean m17247v(int i6, int i7, int i8, int i9) {
        int left = this.f14520t.getLeft();
        int top = this.f14520t.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f14518r.abortAnimation();
            m17255L(0);
            return false;
        }
        this.f14518r.startScroll(left, top, i10, i11, m17240m(this.f14520t, i10, i11, i8, i9));
        m17255L(2);
        return true;
    }

    /* renamed from: z */
    private int m17248z(int i6, int i7) {
        int i8 = i6 < this.f14522v.getLeft() + this.f14515o ? 1 : 0;
        if (i7 < this.f14522v.getTop() + this.f14515o) {
            i8 |= 4;
        }
        if (i6 > this.f14522v.getRight() - this.f14515o) {
            i8 |= 2;
        }
        return i7 > this.f14522v.getBottom() - this.f14515o ? i8 | 8 : i8;
    }

    /* renamed from: A */
    public int m17249A() {
        return this.f14502b;
    }

    /* renamed from: B */
    public int m17250B() {
        return this.f14501a;
    }

    /* renamed from: C */
    public boolean m17251C(int i6, int i7) {
        return m17253F(this.f14520t, i6, i7);
    }

    /* renamed from: D */
    public boolean m17252D(int i6) {
        return ((1 << i6) & this.f14511k) != 0;
    }

    /* renamed from: F */
    public boolean m17253F(View view, int i6, int i7) {
        return view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom();
    }

    /* renamed from: G */
    public void m17254G(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m17264b();
        }
        if (this.f14512l == null) {
            this.f14512l = VelocityTracker.obtain();
        }
        this.f14512l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m17269u = m17269u((int) x5, (int) y5);
            m17231J(x5, y5, pointerId);
            m17262S(m17269u, pointerId);
            int i8 = this.f14508h[pointerId];
            int i9 = this.f14517q;
            if ((i8 & i9) != 0) {
                this.f14519s.mo4383h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f14501a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i7 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i7);
                        if (m17228E(pointerId2)) {
                            float x6 = motionEvent.getX(i7);
                            float y6 = motionEvent.getY(i7);
                            float f6 = x6 - this.f14504d[pointerId2];
                            float f7 = y6 - this.f14505e[pointerId2];
                            m17230I(f6, f7, pointerId2);
                            if (this.f14501a != 1) {
                                View m17269u2 = m17269u((int) x6, (int) y6);
                                if (m17234g(m17269u2, f6, f7) && m17262S(m17269u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i7++;
                    }
                } else {
                    if (!m17228E(this.f14503c)) {
                        return;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(this.f14503c);
                    float x7 = motionEvent.getX(findPointerIndex);
                    float y7 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f14506f;
                    int i10 = this.f14503c;
                    int i11 = (int) (x7 - fArr[i10]);
                    int i12 = (int) (y7 - this.f14507g[i10]);
                    m17245s(this.f14520t.getLeft() + i11, this.f14520t.getTop() + i12, i11, i12);
                }
                m17232K(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x8 = motionEvent.getX(actionIndex);
                    float y8 = motionEvent.getY(actionIndex);
                    m17231J(x8, y8, pointerId3);
                    if (this.f14501a != 0) {
                        if (m17251C((int) x8, (int) y8)) {
                            m17262S(this.f14520t, pointerId3);
                            return;
                        }
                        return;
                    } else {
                        m17262S(m17269u((int) x8, (int) y8), pointerId3);
                        int i13 = this.f14508h[pointerId3];
                        int i14 = this.f14517q;
                        if ((i13 & i14) != 0) {
                            this.f14519s.mo4383h(i13 & i14, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f14501a == 1 && pointerId4 == this.f14503c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i7 >= pointerCount2) {
                            i6 = -1;
                            break;
                        }
                        int pointerId5 = motionEvent.getPointerId(i7);
                        if (pointerId5 != this.f14503c) {
                            View m17269u3 = m17269u((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                            View view = this.f14520t;
                            if (m17269u3 == view && m17262S(view, pointerId5)) {
                                i6 = this.f14503c;
                                break;
                            }
                        }
                        i7++;
                    }
                    if (i6 == -1) {
                        m17229H();
                    }
                }
                m17238k(pointerId4);
                return;
            }
            if (this.f14501a == 1) {
                m17243q(0.0f, 0.0f);
            }
        } else if (this.f14501a == 1) {
            m17229H();
        }
        m17264b();
    }

    /* renamed from: L */
    void m17255L(int i6) {
        this.f14522v.removeCallbacks(this.f14523w);
        if (this.f14501a != i6) {
            this.f14501a = i6;
            this.f14519s.mo4385j(i6);
            if (this.f14501a == 0) {
                this.f14520t = null;
            }
        }
    }

    /* renamed from: M */
    public void m17256M(int i6) {
        this.f14515o = i6;
    }

    /* renamed from: N */
    public void m17257N(int i6) {
        this.f14517q = i6;
    }

    /* renamed from: O */
    public void m17258O(float f6) {
        this.f14514n = f6;
    }

    /* renamed from: P */
    public boolean m17259P(int i6, int i7) {
        if (this.f14521u) {
            return m17247v(i6, i7, (int) this.f14512l.getXVelocity(this.f14503c), (int) this.f14512l.getYVelocity(this.f14503c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
    
        if (r12 != r11) goto L54;
     */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m17260Q(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p161y.C3483d.m17260Q(android.view.MotionEvent):boolean");
    }

    /* renamed from: R */
    public boolean m17261R(View view, int i6, int i7) {
        this.f14520t = view;
        this.f14503c = -1;
        boolean m17247v = m17247v(i6, i7, 0, 0);
        if (!m17247v && this.f14501a == 0 && this.f14520t != null) {
            this.f14520t = null;
        }
        return m17247v;
    }

    /* renamed from: S */
    boolean m17262S(View view, int i6) {
        if (view == this.f14520t && this.f14503c == i6) {
            return true;
        }
        if (view == null || !this.f14519s.mo4388m(view, i6)) {
            return false;
        }
        this.f14503c = i6;
        m17265c(view, i6);
        return true;
    }

    /* renamed from: a */
    public void m17263a() {
        m17264b();
        if (this.f14501a == 2) {
            int currX = this.f14518r.getCurrX();
            int currY = this.f14518r.getCurrY();
            this.f14518r.abortAnimation();
            int currX2 = this.f14518r.getCurrX();
            int currY2 = this.f14518r.getCurrY();
            this.f14519s.mo4386k(this.f14520t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m17255L(0);
    }

    /* renamed from: b */
    public void m17264b() {
        this.f14503c = -1;
        m17237j();
        VelocityTracker velocityTracker = this.f14512l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14512l = null;
        }
    }

    /* renamed from: c */
    public void m17265c(View view, int i6) {
        if (view.getParent() == this.f14522v) {
            this.f14520t = view;
            this.f14503c = i6;
            this.f14519s.mo4384i(view, i6);
            m17255L(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f14522v + ")");
    }

    /* renamed from: e */
    public boolean m17266e(int i6) {
        int length = this.f14504d.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (m17267f(i6, i7)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m17267f(int i6, int i7) {
        if (!m17252D(i7)) {
            return false;
        }
        boolean z5 = (i6 & 1) == 1;
        boolean z6 = (i6 & 2) == 2;
        float f6 = this.f14506f[i7] - this.f14504d[i7];
        float f7 = this.f14507g[i7] - this.f14505e[i7];
        if (!z5 || !z6) {
            return z5 ? Math.abs(f6) > ((float) this.f14502b) : z6 && Math.abs(f7) > ((float) this.f14502b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i8 = this.f14502b;
        return f8 > ((float) (i8 * i8));
    }

    /* renamed from: n */
    public boolean m17268n(boolean z5) {
        if (this.f14501a == 2) {
            boolean computeScrollOffset = this.f14518r.computeScrollOffset();
            int currX = this.f14518r.getCurrX();
            int currY = this.f14518r.getCurrY();
            int left = currX - this.f14520t.getLeft();
            int top = currY - this.f14520t.getTop();
            if (left != 0) {
                C0664b1.m3606e0(this.f14520t, left);
            }
            if (top != 0) {
                C0664b1.m3608f0(this.f14520t, top);
            }
            if (left != 0 || top != 0) {
                this.f14519s.mo4386k(this.f14520t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f14518r.getFinalX() && currY == this.f14518r.getFinalY()) {
                this.f14518r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z5) {
                    this.f14522v.post(this.f14523w);
                } else {
                    m17255L(0);
                }
            }
        }
        return this.f14501a == 2;
    }

    /* renamed from: u */
    public View m17269u(int i6, int i7) {
        for (int childCount = this.f14522v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f14522v.getChildAt(this.f14519s.m17273c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public View m17270w() {
        return this.f14520t;
    }

    /* renamed from: x */
    public int m17271x() {
        return this.f14516p;
    }

    /* renamed from: y */
    public int m17272y() {
        return this.f14515o;
    }
}
