package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.content.C0502a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0738o0;
import androidx.core.view.C0753r0;
import androidx.core.view.InterfaceC0733n0;
import androidx.core.widget.C0821m;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements InterfaceC0733n0 {

    /* renamed from: Q */
    private static final String f5255Q = "SwipeRefreshLayout";

    /* renamed from: R */
    private static final int[] f5256R = {R.attr.enabled};

    /* renamed from: A */
    float f5257A;

    /* renamed from: B */
    protected int f5258B;

    /* renamed from: C */
    int f5259C;

    /* renamed from: D */
    int f5260D;

    /* renamed from: E */
    C1156b f5261E;

    /* renamed from: F */
    private Animation f5262F;

    /* renamed from: G */
    private Animation f5263G;

    /* renamed from: H */
    private Animation f5264H;

    /* renamed from: I */
    private Animation f5265I;

    /* renamed from: J */
    private Animation f5266J;

    /* renamed from: K */
    boolean f5267K;

    /* renamed from: L */
    private int f5268L;

    /* renamed from: M */
    boolean f5269M;

    /* renamed from: N */
    private Animation.AnimationListener f5270N;

    /* renamed from: O */
    private final Animation f5271O;

    /* renamed from: P */
    private final Animation f5272P;

    /* renamed from: c */
    private View f5273c;

    /* renamed from: f */
    boolean f5274f;

    /* renamed from: g */
    private int f5275g;

    /* renamed from: h */
    private float f5276h;

    /* renamed from: i */
    private float f5277i;

    /* renamed from: j */
    private final C0753r0 f5278j;

    /* renamed from: k */
    private final C0738o0 f5279k;

    /* renamed from: l */
    private final int[] f5280l;

    /* renamed from: m */
    private final int[] f5281m;

    /* renamed from: n */
    private boolean f5282n;

    /* renamed from: o */
    private int f5283o;

    /* renamed from: p */
    int f5284p;

    /* renamed from: q */
    private float f5285q;

    /* renamed from: r */
    private float f5286r;

    /* renamed from: s */
    private boolean f5287s;

    /* renamed from: t */
    private int f5288t;

    /* renamed from: u */
    boolean f5289u;

    /* renamed from: v */
    private boolean f5290v;

    /* renamed from: w */
    private final DecelerateInterpolator f5291w;

    /* renamed from: x */
    C1155a f5292x;

    /* renamed from: y */
    private int f5293y;

    /* renamed from: z */
    protected int f5294z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    class AnimationAnimationListenerC1145a implements Animation.AnimationListener {
        AnimationAnimationListenerC1145a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f5274f) {
                swipeRefreshLayout.m6749k();
                return;
            }
            swipeRefreshLayout.f5261E.setAlpha(255);
            SwipeRefreshLayout.this.f5261E.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f5267K) {
                swipeRefreshLayout2.getClass();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f5284p = swipeRefreshLayout3.f5292x.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    class C1146b extends Animation {
        C1146b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f6);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    class C1147c extends Animation {
        C1147c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f6);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    class C1148d extends Animation {

        /* renamed from: c */
        final /* synthetic */ int f5298c;

        /* renamed from: f */
        final /* synthetic */ int f5299f;

        C1148d(int i6, int i7) {
            this.f5298c = i6;
            this.f5299f = i7;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.f5261E.setAlpha((int) (this.f5298c + ((this.f5299f - r0) * f6)));
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e */
    class AnimationAnimationListenerC1149e implements Animation.AnimationListener {
        AnimationAnimationListenerC1149e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f5289u) {
                return;
            }
            swipeRefreshLayout.m6750q(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    class C1150f extends Animation {
        C1150f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.f5269M ? swipeRefreshLayout.f5259C - Math.abs(swipeRefreshLayout.f5258B) : swipeRefreshLayout.f5259C;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.f5294z + ((int) ((abs - r1) * f6))) - swipeRefreshLayout2.f5292x.getTop());
            SwipeRefreshLayout.this.f5261E.m6761e(1.0f - f6);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    class C1151g extends Animation {
        C1151g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.m6748i(f6);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    class C1152h extends Animation {
        C1152h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f7 = swipeRefreshLayout.f5257A;
            swipeRefreshLayout.setAnimationProgress(f7 + ((-f7) * f6));
            SwipeRefreshLayout.this.m6748i(f6);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    public interface InterfaceC1153i {
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    public interface InterfaceC1154j {
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5274f = false;
        this.f5276h = -1.0f;
        this.f5280l = new int[2];
        this.f5281m = new int[2];
        this.f5288t = -1;
        this.f5293y = -1;
        this.f5270N = new AnimationAnimationListenerC1145a();
        this.f5271O = new C1150f();
        this.f5272P = new C1151g();
        this.f5275g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f5283o = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f5291w = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f5268L = (int) (displayMetrics.density * 40.0f);
        m6734d();
        setChildrenDrawingOrderEnabled(true);
        int i6 = (int) (displayMetrics.density * 64.0f);
        this.f5259C = i6;
        this.f5276h = i6;
        this.f5278j = new C0753r0(this);
        this.f5279k = new C0738o0(this);
        setNestedScrollingEnabled(true);
        int i7 = -this.f5268L;
        this.f5284p = i7;
        this.f5258B = i7;
        m6748i(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5256R);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m6732a(int i6, Animation.AnimationListener animationListener) {
        this.f5294z = i6;
        this.f5271O.reset();
        this.f5271O.setDuration(200L);
        this.f5271O.setInterpolator(this.f5291w);
        if (animationListener != null) {
            this.f5292x.m6752b(animationListener);
        }
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(this.f5271O);
    }

    /* renamed from: b */
    private void m6733b(int i6, Animation.AnimationListener animationListener) {
        if (this.f5289u) {
            m6745r(i6, animationListener);
            return;
        }
        this.f5294z = i6;
        this.f5272P.reset();
        this.f5272P.setDuration(200L);
        this.f5272P.setInterpolator(this.f5291w);
        if (animationListener != null) {
            this.f5292x.m6752b(animationListener);
        }
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(this.f5272P);
    }

    /* renamed from: d */
    private void m6734d() {
        this.f5292x = new C1155a(getContext(), -328966);
        C1156b c1156b = new C1156b(getContext());
        this.f5261E = c1156b;
        c1156b.m6766l(1);
        this.f5292x.setImageDrawable(this.f5261E);
        this.f5292x.setVisibility(8);
        addView(this.f5292x);
    }

    /* renamed from: e */
    private void m6735e() {
        if (this.f5273c == null) {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                View childAt = getChildAt(i6);
                if (!childAt.equals(this.f5292x)) {
                    this.f5273c = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: f */
    private void m6736f(float f6) {
        if (f6 > this.f5276h) {
            m6740l(true, true);
            return;
        }
        this.f5274f = false;
        this.f5261E.m6764j(0.0f, 0.0f);
        m6733b(this.f5284p, !this.f5289u ? new AnimationAnimationListenerC1149e() : null);
        this.f5261E.m6760d(false);
    }

    /* renamed from: g */
    private boolean m6737g(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    /* renamed from: h */
    private void m6738h(float f6) {
        this.f5261E.m6760d(true);
        float min = Math.min(1.0f, Math.abs(f6 / this.f5276h));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f6) - this.f5276h;
        int i6 = this.f5260D;
        if (i6 <= 0) {
            i6 = this.f5269M ? this.f5259C - this.f5258B : this.f5259C;
        }
        float f7 = i6;
        double max2 = Math.max(0.0f, Math.min(abs, f7 * 2.0f) / f7) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i7 = this.f5258B + ((int) ((f7 * min) + (f7 * pow * 2.0f)));
        if (this.f5292x.getVisibility() != 0) {
            this.f5292x.setVisibility(0);
        }
        if (!this.f5289u) {
            this.f5292x.setScaleX(1.0f);
            this.f5292x.setScaleY(1.0f);
        }
        if (this.f5289u) {
            setAnimationProgress(Math.min(1.0f, f6 / this.f5276h));
        }
        if (f6 < this.f5276h) {
            if (this.f5261E.getAlpha() > 76 && !m6737g(this.f5264H)) {
                m6744p();
            }
        } else if (this.f5261E.getAlpha() < 255 && !m6737g(this.f5265I)) {
            m6743o();
        }
        this.f5261E.m6764j(0.0f, Math.min(0.8f, max * 0.8f));
        this.f5261E.m6761e(Math.min(1.0f, max));
        this.f5261E.m6763g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i7 - this.f5284p);
    }

    /* renamed from: j */
    private void m6739j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5288t) {
            this.f5288t = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: l */
    private void m6740l(boolean z5, boolean z6) {
        if (this.f5274f != z5) {
            this.f5267K = z6;
            m6735e();
            this.f5274f = z5;
            if (z5) {
                m6732a(this.f5284p, this.f5270N);
            } else {
                m6750q(this.f5270N);
            }
        }
    }

    /* renamed from: m */
    private Animation m6741m(int i6, int i7) {
        C1148d c1148d = new C1148d(i6, i7);
        c1148d.setDuration(300L);
        this.f5292x.m6752b(null);
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(c1148d);
        return c1148d;
    }

    /* renamed from: n */
    private void m6742n(float f6) {
        float f7 = this.f5286r;
        float f8 = f6 - f7;
        int i6 = this.f5275g;
        if (f8 <= i6 || this.f5287s) {
            return;
        }
        this.f5285q = f7 + i6;
        this.f5287s = true;
        this.f5261E.setAlpha(76);
    }

    /* renamed from: o */
    private void m6743o() {
        this.f5265I = m6741m(this.f5261E.getAlpha(), 255);
    }

    /* renamed from: p */
    private void m6744p() {
        this.f5264H = m6741m(this.f5261E.getAlpha(), 76);
    }

    /* renamed from: r */
    private void m6745r(int i6, Animation.AnimationListener animationListener) {
        this.f5294z = i6;
        this.f5257A = this.f5292x.getScaleX();
        C1152h c1152h = new C1152h();
        this.f5266J = c1152h;
        c1152h.setDuration(150L);
        if (animationListener != null) {
            this.f5292x.m6752b(animationListener);
        }
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(this.f5266J);
    }

    /* renamed from: s */
    private void m6746s(Animation.AnimationListener animationListener) {
        this.f5292x.setVisibility(0);
        this.f5261E.setAlpha(255);
        C1146b c1146b = new C1146b();
        this.f5262F = c1146b;
        c1146b.setDuration(this.f5283o);
        if (animationListener != null) {
            this.f5292x.m6752b(animationListener);
        }
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(this.f5262F);
    }

    private void setColorViewAlpha(int i6) {
        this.f5292x.getBackground().setAlpha(i6);
        this.f5261E.setAlpha(i6);
    }

    /* renamed from: c */
    public boolean m6747c() {
        View view = this.f5273c;
        return view instanceof ListView ? C0821m.m4251a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return this.f5279k.m3999a(f6, f7, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f5279k.m4000b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return this.f5279k.m4001c(i6, i7, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f5279k.m4004f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        int i8 = this.f5293y;
        return i8 < 0 ? i7 : i7 == i6 + (-1) ? i8 : i7 >= i8 ? i7 + 1 : i7;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f5278j.m4039a();
    }

    public int getProgressCircleDiameter() {
        return this.f5268L;
    }

    public int getProgressViewEndOffset() {
        return this.f5259C;
    }

    public int getProgressViewStartOffset() {
        return this.f5258B;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f5279k.m4005j();
    }

    /* renamed from: i */
    void m6748i(float f6) {
        setTargetOffsetTopAndBottom((this.f5294z + ((int) ((this.f5258B - r0) * f6))) - this.f5292x.getTop());
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f5279k.m4007l();
    }

    /* renamed from: k */
    void m6749k() {
        this.f5292x.clearAnimation();
        this.f5261E.stop();
        this.f5292x.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f5289u) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f5258B - this.f5284p);
        }
        this.f5284p = this.f5292x.getTop();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6749k();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m6735e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5290v && actionMasked == 0) {
            this.f5290v = false;
        }
        if (!isEnabled() || this.f5290v || m6747c() || this.f5274f || this.f5282n) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i6 = this.f5288t;
                    if (i6 == -1) {
                        Log.e(f5255Q, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i6);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m6742n(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m6739j(motionEvent);
                    }
                }
            }
            this.f5287s = false;
            this.f5288t = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f5258B - this.f5292x.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f5288t = pointerId;
            this.f5287s = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f5286r = motionEvent.getY(findPointerIndex2);
        }
        return this.f5287s;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f5273c == null) {
            m6735e();
        }
        View view = this.f5273c;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f5292x.getMeasuredWidth();
        int measuredHeight2 = this.f5292x.getMeasuredHeight();
        int i10 = measuredWidth / 2;
        int i11 = measuredWidth2 / 2;
        int i12 = this.f5284p;
        this.f5292x.layout(i10 - i11, i12, i10 + i11, measuredHeight2 + i12);
    }

    @Override // android.view.View
    public void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f5273c == null) {
            m6735e();
        }
        View view = this.f5273c;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f5292x.measure(View.MeasureSpec.makeMeasureSpec(this.f5268L, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f5268L, 1073741824));
        this.f5293y = -1;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            if (getChildAt(i8) == this.f5292x) {
                this.f5293y = i8;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        return dispatchNestedFling(f6, f7, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return dispatchNestedPreFling(f6, f7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        if (i7 > 0) {
            float f6 = this.f5277i;
            if (f6 > 0.0f) {
                float f7 = i7;
                if (f7 > f6) {
                    iArr[1] = i7 - ((int) f6);
                    this.f5277i = 0.0f;
                } else {
                    this.f5277i = f6 - f7;
                    iArr[1] = i7;
                }
                m6738h(this.f5277i);
            }
        }
        if (this.f5269M && i7 > 0 && this.f5277i == 0.0f && Math.abs(i7 - iArr[1]) > 0) {
            this.f5292x.setVisibility(8);
        }
        int[] iArr2 = this.f5280l;
        if (dispatchNestedPreScroll(i6 - iArr[0], i7 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        dispatchNestedScroll(i6, i7, i8, i9, this.f5281m);
        if (i9 + this.f5281m[1] >= 0 || m6747c()) {
            return;
        }
        float abs = this.f5277i + Math.abs(r11);
        this.f5277i = abs;
        m6738h(abs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.f5278j.m4040b(view, view2, i6);
        startNestedScroll(i6 & 2);
        this.f5277i = 0.0f;
        this.f5282n = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return (!isEnabled() || this.f5290v || this.f5274f || (i6 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f5278j.m4042d(view);
        this.f5282n = false;
        float f6 = this.f5277i;
        if (f6 > 0.0f) {
            m6736f(f6);
            this.f5277i = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f5290v && actionMasked == 0) {
            this.f5290v = false;
        }
        if (!isEnabled() || this.f5290v || m6747c() || this.f5274f || this.f5282n) {
            return false;
        }
        if (actionMasked == 0) {
            this.f5288t = motionEvent.getPointerId(0);
            this.f5287s = false;
        } else {
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f5288t);
                if (findPointerIndex < 0) {
                    Log.e(f5255Q, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f5287s) {
                    float y5 = (motionEvent.getY(findPointerIndex) - this.f5285q) * 0.5f;
                    this.f5287s = false;
                    m6736f(y5);
                }
                this.f5288t = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f5288t);
                if (findPointerIndex2 < 0) {
                    Log.e(f5255Q, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y6 = motionEvent.getY(findPointerIndex2);
                m6742n(y6);
                if (this.f5287s) {
                    float f6 = (y6 - this.f5285q) * 0.5f;
                    if (f6 <= 0.0f) {
                        return false;
                    }
                    m6738h(f6);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f5255Q, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f5288t = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m6739j(motionEvent);
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    void m6750q(Animation.AnimationListener animationListener) {
        C1147c c1147c = new C1147c();
        this.f5263G = c1147c;
        c1147c.setDuration(150L);
        this.f5292x.m6752b(animationListener);
        this.f5292x.clearAnimation();
        this.f5292x.startAnimation(this.f5263G);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        View view = this.f5273c;
        if (view == null || C0664b1.m3596Z(view)) {
            super.requestDisallowInterceptTouchEvent(z5);
        }
    }

    void setAnimationProgress(float f6) {
        this.f5292x.setScaleX(f6);
        this.f5292x.setScaleY(f6);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m6735e();
        this.f5261E.m6762f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            iArr2[i6] = C0502a.m2897b(context, iArr[i6]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i6) {
        this.f5276h = i6;
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        if (z5) {
            return;
        }
        m6749k();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        this.f5279k.m4008m(z5);
    }

    public void setOnChildScrollUpCallback(InterfaceC1153i interfaceC1153i) {
    }

    public void setOnRefreshListener(InterfaceC1154j interfaceC1154j) {
    }

    @Deprecated
    public void setProgressBackgroundColor(int i6) {
        setProgressBackgroundColorSchemeResource(i6);
    }

    public void setProgressBackgroundColorSchemeColor(int i6) {
        this.f5292x.setBackgroundColor(i6);
    }

    public void setProgressBackgroundColorSchemeResource(int i6) {
        setProgressBackgroundColorSchemeColor(C0502a.m2897b(getContext(), i6));
    }

    public void setProgressViewEndTarget(boolean z5, int i6) {
        this.f5259C = i6;
        this.f5289u = z5;
        this.f5292x.invalidate();
    }

    public void setProgressViewOffset(boolean z5, int i6, int i7) {
        this.f5289u = z5;
        this.f5258B = i6;
        this.f5259C = i7;
        this.f5269M = true;
        m6749k();
        this.f5274f = false;
    }

    public void setRefreshing(boolean z5) {
        if (!z5 || this.f5274f == z5) {
            m6740l(z5, false);
            return;
        }
        this.f5274f = z5;
        setTargetOffsetTopAndBottom((!this.f5269M ? this.f5259C + this.f5258B : this.f5259C) - this.f5284p);
        this.f5267K = false;
        m6746s(this.f5270N);
    }

    public void setSize(int i6) {
        if (i6 == 0 || i6 == 1) {
            this.f5268L = (int) (getResources().getDisplayMetrics().density * (i6 == 0 ? 56.0f : 40.0f));
            this.f5292x.setImageDrawable(null);
            this.f5261E.m6766l(i6);
            this.f5292x.setImageDrawable(this.f5261E);
        }
    }

    public void setSlingshotDistance(int i6) {
        this.f5260D = i6;
    }

    void setTargetOffsetTopAndBottom(int i6) {
        this.f5292x.bringToFront();
        C0664b1.m3608f0(this.f5292x, i6);
        this.f5284p = this.f5292x.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return this.f5279k.m4009o(i6);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f5279k.m4011q();
    }
}
