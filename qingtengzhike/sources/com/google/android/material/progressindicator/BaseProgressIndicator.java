package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.view.C0664b1;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import com.google.android.material.internal.C1690a0;
import com.google.android.material.progressindicator.AbstractC1742a;
import java.util.Arrays;
import p040f3.C2441a;
import p088m2.C2969c;
import p088m2.C2978l;
import p088m2.C2979m;
import p128s2.C3322a;
import p170z2.C3507a;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends AbstractC1742a> extends ProgressBar {

    /* renamed from: s */
    static final int f8267s = C2978l.Widget_MaterialComponents_ProgressIndicator;

    /* renamed from: c */
    S f8268c;

    /* renamed from: f */
    private int f8269f;

    /* renamed from: g */
    private boolean f8270g;

    /* renamed from: h */
    private boolean f8271h;

    /* renamed from: i */
    private final int f8272i;

    /* renamed from: j */
    private final int f8273j;

    /* renamed from: k */
    private long f8274k;

    /* renamed from: l */
    C3507a f8275l;

    /* renamed from: m */
    private boolean f8276m;

    /* renamed from: n */
    private int f8277n;

    /* renamed from: o */
    private final Runnable f8278o;

    /* renamed from: p */
    private final Runnable f8279p;

    /* renamed from: q */
    private final AbstractC1237b f8280q;

    /* renamed from: r */
    private final AbstractC1237b f8281r;

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$a */
    class RunnableC1738a implements Runnable {
        RunnableC1738a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m10000k();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$b */
    class RunnableC1739b implements Runnable {
        RunnableC1739b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.m9999j();
            BaseProgressIndicator.this.f8274k = -1L;
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$c */
    class C1740c extends AbstractC1237b {
        C1740c() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1237b
        /* renamed from: b */
        public void mo7029b(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setProgressCompat(baseProgressIndicator.f8269f, BaseProgressIndicator.this.f8270g);
        }
    }

    /* renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$d */
    class C1741d extends AbstractC1237b {
        C1741d() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1237b
        /* renamed from: b */
        public void mo7029b(Drawable drawable) {
            super.mo7029b(drawable);
            if (BaseProgressIndicator.this.f8276m) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f8277n);
        }
    }

    protected BaseProgressIndicator(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(C2441a.m13271c(context, attributeSet, i6, f8267s), attributeSet, i6);
        this.f8274k = -1L;
        this.f8276m = false;
        this.f8277n = 4;
        this.f8278o = new RunnableC1738a();
        this.f8279p = new RunnableC1739b();
        this.f8280q = new C1740c();
        this.f8281r = new C1741d();
        Context context2 = getContext();
        this.f8268c = mo10005i(context2, attributeSet);
        TypedArray m9678i = C1690a0.m9678i(context2, attributeSet, C2979m.BaseProgressIndicator, i6, i7, new int[0]);
        this.f8272i = m9678i.getInt(C2979m.BaseProgressIndicator_showDelay, -1);
        this.f8273j = Math.min(m9678i.getInt(C2979m.BaseProgressIndicator_minHideDelay, -1), 1000);
        m9678i.recycle();
        this.f8275l = new C3507a();
        this.f8271h = true;
    }

    private AbstractC1747f<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().m10087w();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().m10062x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m9999j() {
        ((AbstractC1746e) getCurrentDrawable()).mo10059q(false, false, true);
        if (m10001m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m10000k() {
        if (this.f8273j > 0) {
            this.f8274k = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* renamed from: m */
    private boolean m10001m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* renamed from: n */
    private void m10002n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m10086v().mo10038d(this.f8280q);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo10058m(this.f8281r);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo10058m(this.f8281r);
        }
    }

    /* renamed from: o */
    private void m10003o() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo10061s(this.f8281r);
            getIndeterminateDrawable().m10086v().mo10041h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo10061s(this.f8281r);
        }
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f8268c.f8299f;
    }

    @Override // android.widget.ProgressBar
    public C1749h<S> getIndeterminateDrawable() {
        return (C1749h) super.getIndeterminateDrawable();
    }

    public int[] getIndicatorColor() {
        return this.f8268c.f8296c;
    }

    @Override // android.widget.ProgressBar
    public C1745d<S> getProgressDrawable() {
        return (C1745d) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f8268c.f8298e;
    }

    public int getTrackColor() {
        return this.f8268c.f8297d;
    }

    public int getTrackCornerRadius() {
        return this.f8268c.f8295b;
    }

    public int getTrackThickness() {
        return this.f8268c.f8294a;
    }

    /* renamed from: h */
    protected void m10004h(boolean z5) {
        if (this.f8271h) {
            ((AbstractC1746e) getCurrentDrawable()).mo10059q(m10007p(), false, z5);
        }
    }

    /* renamed from: i */
    abstract S mo10005i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* renamed from: l */
    boolean m10006l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m10002n();
        if (m10007p()) {
            m10000k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f8279p);
        removeCallbacks(this.f8278o);
        ((AbstractC1746e) getCurrentDrawable()).mo10055i();
        m10003o();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        int save = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i6, int i7) {
        AbstractC1747f<S> currentDrawingDelegate = getCurrentDrawingDelegate();
        if (currentDrawingDelegate == null) {
            return;
        }
        setMeasuredDimension(currentDrawingDelegate.mo10023e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i6) : currentDrawingDelegate.mo10023e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo10022d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i7) : currentDrawingDelegate.mo10022d() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        m10004h(i6 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        m10004h(false);
    }

    /* renamed from: p */
    boolean m10007p() {
        return C0664b1.m3594X(this) && getWindowVisibility() == 0 && m10006l();
    }

    public void setAnimatorDurationScaleProvider(C3507a c3507a) {
        this.f8275l = c3507a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f8328g = c3507a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f8328g = c3507a;
        }
    }

    public void setHideAnimationBehavior(int i6) {
        this.f8268c.f8299f = i6;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z5) {
        if (z5 == isIndeterminate()) {
            return;
        }
        AbstractC1746e abstractC1746e = (AbstractC1746e) getCurrentDrawable();
        if (abstractC1746e != null) {
            abstractC1746e.mo10055i();
        }
        super.setIndeterminate(z5);
        AbstractC1746e abstractC1746e2 = (AbstractC1746e) getCurrentDrawable();
        if (abstractC1746e2 != null) {
            abstractC1746e2.mo10059q(m10007p(), false, false);
        }
        if ((abstractC1746e2 instanceof C1749h) && m10007p()) {
            ((C1749h) abstractC1746e2).m10086v().mo10040g();
        }
        this.f8276m = false;
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C1749h)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC1746e) drawable).mo10055i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{C3322a.m16667b(getContext(), C2969c.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f8268c.f8296c = iArr;
        getIndeterminateDrawable().m10086v().mo10037c();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i6) {
        if (isIndeterminate()) {
            return;
        }
        setProgressCompat(i6, false);
    }

    public void setProgressCompat(int i6, boolean z5) {
        if (!isIndeterminate()) {
            super.setProgress(i6);
            if (getProgressDrawable() == null || z5) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f8269f = i6;
            this.f8270g = z5;
            this.f8276m = true;
            if (!getIndeterminateDrawable().isVisible() || this.f8275l.m17361a(getContext().getContentResolver()) == 0.0f) {
                this.f8280q.mo7029b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m10086v().mo10039f();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C1745d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C1745d c1745d = (C1745d) drawable;
            c1745d.mo10055i();
            super.setProgressDrawable(c1745d);
            c1745d.m10054B(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i6) {
        this.f8268c.f8298e = i6;
        invalidate();
    }

    public void setTrackColor(int i6) {
        S s5 = this.f8268c;
        if (s5.f8297d != i6) {
            s5.f8297d = i6;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i6) {
        S s5 = this.f8268c;
        if (s5.f8295b != i6) {
            s5.f8295b = Math.min(i6, s5.f8294a / 2);
        }
    }

    public void setTrackThickness(int i6) {
        S s5 = this.f8268c;
        if (s5.f8294a != i6) {
            s5.f8294a = i6;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i6) {
        if (i6 != 0 && i6 != 4 && i6 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f8277n = i6;
    }
}
