package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.core.graphics.C0529c;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.C0753r0;
import androidx.core.view.InterfaceC0743p0;
import androidx.core.view.InterfaceC0748q0;
import p014c.C1358a;
import p014c.C1363f;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0303k1, InterfaceC0743p0, InterfaceC0748q0 {

    /* renamed from: J */
    static final int[] f880J = {C1358a.actionBarSize, R.attr.windowContentOverlay};

    /* renamed from: A */
    private C0708i3 f881A;

    /* renamed from: B */
    private C0708i3 f882B;

    /* renamed from: C */
    private InterfaceC0186d f883C;

    /* renamed from: D */
    private OverScroller f884D;

    /* renamed from: E */
    ViewPropertyAnimator f885E;

    /* renamed from: F */
    final AnimatorListenerAdapter f886F;

    /* renamed from: G */
    private final Runnable f887G;

    /* renamed from: H */
    private final Runnable f888H;

    /* renamed from: I */
    private final C0753r0 f889I;

    /* renamed from: c */
    private int f890c;

    /* renamed from: f */
    private int f891f;

    /* renamed from: g */
    private ContentFrameLayout f892g;

    /* renamed from: h */
    ActionBarContainer f893h;

    /* renamed from: i */
    private InterfaceC0307l1 f894i;

    /* renamed from: j */
    private Drawable f895j;

    /* renamed from: k */
    private boolean f896k;

    /* renamed from: l */
    private boolean f897l;

    /* renamed from: m */
    private boolean f898m;

    /* renamed from: n */
    private boolean f899n;

    /* renamed from: o */
    boolean f900o;

    /* renamed from: p */
    private int f901p;

    /* renamed from: q */
    private int f902q;

    /* renamed from: r */
    private final Rect f903r;

    /* renamed from: s */
    private final Rect f904s;

    /* renamed from: t */
    private final Rect f905t;

    /* renamed from: u */
    private final Rect f906u;

    /* renamed from: v */
    private final Rect f907v;

    /* renamed from: w */
    private final Rect f908w;

    /* renamed from: x */
    private final Rect f909x;

    /* renamed from: y */
    private C0708i3 f910y;

    /* renamed from: z */
    private C0708i3 f911z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int i6, int i7) {
            super(i6, i7);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    class C0183a extends AnimatorListenerAdapter {
        C0183a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f885E = null;
            actionBarOverlayLayout.f900o = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f885E = null;
            actionBarOverlayLayout.f900o = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    class RunnableC0184b implements Runnable {
        RunnableC0184b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m841s();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f885E = actionBarOverlayLayout.f893h.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f886F);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    class RunnableC0185c implements Runnable {
        RunnableC0185c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m841s();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f885E = actionBarOverlayLayout.f893h.animate().translationY(-ActionBarOverlayLayout.this.f893h.getHeight()).setListener(ActionBarOverlayLayout.this.f886F);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    public interface InterfaceC0186d {
        /* renamed from: a */
        void mo536a();

        /* renamed from: b */
        void mo537b();

        /* renamed from: c */
        void mo538c(int i6);

        /* renamed from: d */
        void mo539d();

        /* renamed from: e */
        void mo540e(boolean z5);

        /* renamed from: f */
        void mo541f();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f891f = 0;
        this.f903r = new Rect();
        this.f904s = new Rect();
        this.f905t = new Rect();
        this.f906u = new Rect();
        this.f907v = new Rect();
        this.f908w = new Rect();
        this.f909x = new Rect();
        C0708i3 c0708i3 = C0708i3.f3454b;
        this.f910y = c0708i3;
        this.f911z = c0708i3;
        this.f881A = c0708i3;
        this.f882B = c0708i3;
        this.f886F = new C0183a();
        this.f887G = new RunnableC0184b();
        this.f888H = new RunnableC0185c();
        m821t(context);
        this.f889I = new C0753r0(this);
    }

    /* renamed from: n */
    private void m818n() {
        m841s();
        this.f888H.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m819o(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.LayoutParams) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m819o(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    private InterfaceC0307l1 m820r(View view) {
        if (view instanceof InterfaceC0307l1) {
            return (InterfaceC0307l1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* renamed from: t */
    private void m821t(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f880J);
        this.f890c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f895j = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f896k = context.getApplicationInfo().targetSdkVersion < 19;
        this.f884D = new OverScroller(context);
    }

    /* renamed from: v */
    private void m822v() {
        m841s();
        postDelayed(this.f888H, 600L);
    }

    /* renamed from: w */
    private void m823w() {
        m841s();
        postDelayed(this.f887G, 600L);
    }

    /* renamed from: y */
    private void m824y() {
        m841s();
        this.f887G.run();
    }

    /* renamed from: z */
    private boolean m825z(float f6) {
        this.f884D.fling(0, 0, 0, (int) f6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f884D.getFinalY() > this.f893h.getHeight();
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: a */
    public boolean mo826a() {
        m843x();
        return this.f894i.mo1308a();
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: b */
    public boolean mo827b() {
        m843x();
        return this.f894i.mo1309b();
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: c */
    public boolean mo828c() {
        m843x();
        return this.f894i.mo1310c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: d */
    public boolean mo829d() {
        m843x();
        return this.f894i.mo1311d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f895j == null || this.f896k) {
            return;
        }
        int bottom = this.f893h.getVisibility() == 0 ? (int) (this.f893h.getBottom() + this.f893h.getTranslationY() + 0.5f) : 0;
        this.f895j.setBounds(0, bottom, getWidth(), this.f895j.getIntrinsicHeight() + bottom);
        this.f895j.draw(canvas);
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: e */
    public boolean mo830e() {
        m843x();
        return this.f894i.mo1312e();
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: f */
    public void mo831f(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: g */
    public void mo832g(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f893h;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f889I.m4039a();
    }

    public CharSequence getTitle() {
        m843x();
        return this.f894i.getTitle();
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: h */
    public void mo833h(View view, int i6, int i7, int[] iArr, int i8) {
        if (i8 == 0) {
            onNestedPreScroll(view, i6, i7, iArr);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: i */
    public void mo834i(int i6) {
        m843x();
        if (i6 == 2) {
            this.f894i.mo1323p();
        } else if (i6 == 5) {
            this.f894i.mo1324q();
        } else {
            if (i6 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    /* renamed from: j */
    public void mo835j() {
        m843x();
        this.f894i.mo1313f();
    }

    @Override // androidx.core.view.InterfaceC0748q0
    /* renamed from: k */
    public void mo836k(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        mo837l(view, i6, i7, i8, i9, i10);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: l */
    public void mo837l(View view, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(view, i6, i7, i8, i9);
        }
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: m */
    public boolean mo838m(View view, View view2, int i6, int i7) {
        return i7 == 0 && onStartNestedScroll(view, view2, i6);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m843x();
        C0708i3 m3883x = C0708i3.m3883x(windowInsets, this);
        boolean m819o = m819o(this.f893h, new Rect(m3883x.m3893j(), m3883x.m3895l(), m3883x.m3894k(), m3883x.m3892i()), true, true, false, true);
        C0664b1.m3611h(this, m3883x, this.f903r);
        Rect rect = this.f903r;
        C0708i3 m3897n = m3883x.m3897n(rect.left, rect.top, rect.right, rect.bottom);
        this.f910y = m3897n;
        boolean z5 = true;
        if (!this.f911z.equals(m3897n)) {
            this.f911z = this.f910y;
            m819o = true;
        }
        if (this.f904s.equals(this.f903r)) {
            z5 = m819o;
        } else {
            this.f904s.set(this.f903r);
        }
        if (z5) {
            requestLayout();
        }
        return m3883x.m3884a().m3886c().m3885b().m3904v();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m821t(getContext());
        C0664b1.m3632r0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m841s();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredHeight;
        C0708i3 m3906a;
        m843x();
        measureChildWithMargins(this.f893h, i6, 0, i7, 0);
        LayoutParams layoutParams = (LayoutParams) this.f893h.getLayoutParams();
        int max = Math.max(0, this.f893h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int max2 = Math.max(0, this.f893h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f893h.getMeasuredState());
        boolean z5 = (C0664b1.m3581Q(this) & 256) != 0;
        if (z5) {
            measuredHeight = this.f890c;
            if (this.f898m && this.f893h.getTabContainer() != null) {
                measuredHeight += this.f890c;
            }
        } else {
            measuredHeight = this.f893h.getVisibility() != 8 ? this.f893h.getMeasuredHeight() : 0;
        }
        this.f905t.set(this.f903r);
        C0708i3 c0708i3 = this.f910y;
        this.f881A = c0708i3;
        if (this.f897l || z5) {
            m3906a = new C0708i3.b(this.f881A).m3908c(C0529c.m3064b(c0708i3.m3893j(), this.f881A.m3895l() + measuredHeight, this.f881A.m3894k(), this.f881A.m3892i() + 0)).m3906a();
        } else {
            Rect rect = this.f905t;
            rect.top += measuredHeight;
            rect.bottom += 0;
            m3906a = c0708i3.m3897n(0, measuredHeight, 0, 0);
        }
        this.f881A = m3906a;
        m819o(this.f892g, this.f905t, true, true, true, true);
        if (!this.f882B.equals(this.f881A)) {
            C0708i3 c0708i32 = this.f881A;
            this.f882B = c0708i32;
            C0664b1.m3613i(this.f892g, c0708i32);
        }
        measureChildWithMargins(this.f892g, i6, 0, i7, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f892g.getLayoutParams();
        int max3 = Math.max(max, this.f892g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int max4 = Math.max(max2, this.f892g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f892g.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        if (!this.f899n || !z5) {
            return false;
        }
        if (m825z(f7)) {
            m818n();
        } else {
            m824y();
        }
        this.f900o = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f901p + i7;
        this.f901p = i10;
        setActionBarHideOffset(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.f889I.m4040b(view, view2, i6);
        this.f901p = getActionBarHideOffset();
        m841s();
        InterfaceC0186d interfaceC0186d = this.f883C;
        if (interfaceC0186d != null) {
            interfaceC0186d.mo537b();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) == 0 || this.f893h.getVisibility() != 0) {
            return false;
        }
        return this.f899n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f899n && !this.f900o) {
            if (this.f901p <= this.f893h.getHeight()) {
                m823w();
            } else {
                m822v();
            }
        }
        InterfaceC0186d interfaceC0186d = this.f883C;
        if (interfaceC0186d != null) {
            interfaceC0186d.mo539d();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i6) {
        super.onWindowSystemUiVisibilityChanged(i6);
        m843x();
        int i7 = this.f902q ^ i6;
        this.f902q = i6;
        boolean z5 = (i6 & 4) == 0;
        boolean z6 = (i6 & 256) != 0;
        InterfaceC0186d interfaceC0186d = this.f883C;
        if (interfaceC0186d != null) {
            interfaceC0186d.mo540e(!z6);
            if (z5 || !z6) {
                this.f883C.mo536a();
            } else {
                this.f883C.mo541f();
            }
        }
        if ((i7 & 256) == 0 || this.f883C == null) {
            return;
        }
        C0664b1.m3632r0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f891f = i6;
        InterfaceC0186d interfaceC0186d = this.f883C;
        if (interfaceC0186d != null) {
            interfaceC0186d.mo538c(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: s */
    void m841s() {
        removeCallbacks(this.f887G);
        removeCallbacks(this.f888H);
        ViewPropertyAnimator viewPropertyAnimator = this.f885E;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void setActionBarHideOffset(int i6) {
        m841s();
        this.f893h.setTranslationY(-Math.max(0, Math.min(i6, this.f893h.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0186d interfaceC0186d) {
        this.f883C = interfaceC0186d;
        if (getWindowToken() != null) {
            this.f883C.mo538c(this.f891f);
            int i6 = this.f902q;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                C0664b1.m3632r0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f898m = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f899n) {
            this.f899n = z5;
            if (z5) {
                return;
            }
            m841s();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i6) {
        m843x();
        this.f894i.setIcon(i6);
    }

    public void setIcon(Drawable drawable) {
        m843x();
        this.f894i.setIcon(drawable);
    }

    public void setLogo(int i6) {
        m843x();
        this.f894i.mo1319l(i6);
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    public void setMenu(Menu menu, InterfaceC0174m.a aVar) {
        m843x();
        this.f894i.setMenu(menu, aVar);
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    public void setMenuPrepared() {
        m843x();
        this.f894i.setMenuPrepared();
    }

    public void setOverlayMode(boolean z5) {
        this.f897l = z5;
        this.f896k = z5 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i6) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    public void setWindowCallback(Window.Callback callback) {
        m843x();
        this.f894i.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC0303k1
    public void setWindowTitle(CharSequence charSequence) {
        m843x();
        this.f894i.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: u */
    public boolean m842u() {
        return this.f897l;
    }

    /* renamed from: x */
    void m843x() {
        if (this.f892g == null) {
            this.f892g = (ContentFrameLayout) findViewById(C1363f.action_bar_activity_content);
            this.f893h = (ActionBarContainer) findViewById(C1363f.action_bar_container);
            this.f894i = m820r(findViewById(C1363f.action_bar));
        }
    }
}
