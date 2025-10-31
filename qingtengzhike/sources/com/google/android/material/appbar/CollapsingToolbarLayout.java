package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0617c;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C1691b;
import com.google.android.material.internal.C1695d;
import com.google.android.material.internal.InterfaceC1716w;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2973g;
import p088m2.C2978l;
import p088m2.C2979m;
import p143v.C3425a;
import p146v2.C3433a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: J */
    private static final int f6986J = C2978l.Widget_Design_CollapsingToolbar;

    /* renamed from: A */
    private int f6987A;

    /* renamed from: B */
    private AppBarLayout.InterfaceC1524f f6988B;

    /* renamed from: C */
    int f6989C;

    /* renamed from: D */
    private int f6990D;

    /* renamed from: E */
    C0708i3 f6991E;

    /* renamed from: F */
    private int f6992F;

    /* renamed from: G */
    private boolean f6993G;

    /* renamed from: H */
    private int f6994H;

    /* renamed from: I */
    private boolean f6995I;

    /* renamed from: c */
    private boolean f6996c;

    /* renamed from: f */
    private int f6997f;

    /* renamed from: g */
    private ViewGroup f6998g;

    /* renamed from: h */
    private View f6999h;

    /* renamed from: i */
    private View f7000i;

    /* renamed from: j */
    private int f7001j;

    /* renamed from: k */
    private int f7002k;

    /* renamed from: l */
    private int f7003l;

    /* renamed from: m */
    private int f7004m;

    /* renamed from: n */
    private final Rect f7005n;

    /* renamed from: o */
    final C1691b f7006o;

    /* renamed from: p */
    final C3433a f7007p;

    /* renamed from: q */
    private boolean f7008q;

    /* renamed from: r */
    private boolean f7009r;

    /* renamed from: s */
    private Drawable f7010s;

    /* renamed from: t */
    Drawable f7011t;

    /* renamed from: u */
    private int f7012u;

    /* renamed from: v */
    private boolean f7013v;

    /* renamed from: w */
    private ValueAnimator f7014w;

    /* renamed from: x */
    private long f7015x;

    /* renamed from: y */
    private final TimeInterpolator f7016y;

    /* renamed from: z */
    private final TimeInterpolator f7017z;

    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: a */
        int f7018a;

        /* renamed from: b */
        float f7019b;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f7018a = 0;
            this.f7019b = 0.5f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7018a = 0;
            this.f7019b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.CollapsingToolbarLayout_Layout);
            this.f7018a = obtainStyledAttributes.getInt(C2979m.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m8487a(obtainStyledAttributes.getFloat(C2979m.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7018a = 0;
            this.f7019b = 0.5f;
        }

        /* renamed from: a */
        public void m8487a(float f6) {
            this.f7019b = f6;
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    class C1525a implements InterfaceC0758s0 {
        C1525a() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            return CollapsingToolbarLayout.this.m8485o(c0708i3);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    class C1526b implements ValueAnimator.AnimatorUpdateListener {
        C1526b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    private class C1527c implements AppBarLayout.InterfaceC1524f {
        C1527c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC1520b
        /* renamed from: a */
        public void mo8460a(AppBarLayout appBarLayout, int i6) {
            int m16976b;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f6989C = i6;
            C0708i3 c0708i3 = collapsingToolbarLayout.f6991E;
            int m3895l = c0708i3 != null ? c0708i3.m3895l() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i7);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                C1538i m8471k = CollapsingToolbarLayout.m8471k(childAt);
                int i8 = layoutParams.f7018a;
                if (i8 == 1) {
                    m16976b = C3425a.m16976b(-i6, 0, CollapsingToolbarLayout.this.m8484i(childAt));
                } else if (i8 == 2) {
                    m16976b = Math.round((-i6) * layoutParams.f7019b);
                }
                m8471k.m8514f(m16976b);
            }
            CollapsingToolbarLayout.this.m8486u();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f7011t != null && m3895l > 0) {
                C0664b1.m3620l0(collapsingToolbarLayout2);
            }
            int height = (CollapsingToolbarLayout.this.getHeight() - C0664b1.m3559F(CollapsingToolbarLayout.this)) - m3895l;
            float f6 = height;
            CollapsingToolbarLayout.this.f7006o.m9714A0(Math.min(1.0f, (r0 - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f6));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f7006o.m9754n0(collapsingToolbarLayout3.f6989C + height);
            CollapsingToolbarLayout.this.f7006o.m9770y0(Math.abs(i6) / f6);
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    public interface InterfaceC1528d extends InterfaceC1716w {
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.collapsingToolbarLayoutStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CollapsingToolbarLayout(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: a */
    private void m8464a(int i6) {
        m8467d();
        ValueAnimator valueAnimator = this.f7014w;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f7014w = valueAnimator2;
            valueAnimator2.setInterpolator(i6 > this.f7012u ? this.f7016y : this.f7017z);
            this.f7014w.addUpdateListener(new C1526b());
        } else if (valueAnimator.isRunning()) {
            this.f7014w.cancel();
        }
        this.f7014w.setDuration(this.f7015x);
        this.f7014w.setIntValues(this.f7012u, i6);
        this.f7014w.start();
    }

    /* renamed from: b */
    private TextUtils.TruncateAt m8465b(int i6) {
        return i6 != 0 ? i6 != 1 ? i6 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START;
    }

    /* renamed from: c */
    private void m8466c(AppBarLayout appBarLayout) {
        if (m8472l()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    /* renamed from: d */
    private void m8467d() {
        if (this.f6996c) {
            ViewGroup viewGroup = null;
            this.f6998g = null;
            this.f6999h = null;
            int i6 = this.f6997f;
            if (i6 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i6);
                this.f6998g = viewGroup2;
                if (viewGroup2 != null) {
                    this.f6999h = m8468e(viewGroup2);
                }
            }
            if (this.f6998g == null) {
                int childCount = getChildCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i7);
                    if (m8473m(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i7++;
                }
                this.f6998g = viewGroup;
            }
            m8479t();
            this.f6996c = false;
        }
    }

    /* renamed from: e */
    private View m8468e(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    /* renamed from: h */
    private static int m8469h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: j */
    private static CharSequence m8470j(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* renamed from: k */
    static C1538i m8471k(View view) {
        int i6 = C2973g.view_offset_helper;
        C1538i c1538i = (C1538i) view.getTag(i6);
        if (c1538i != null) {
            return c1538i;
        }
        C1538i c1538i2 = new C1538i(view);
        view.setTag(i6, c1538i2);
        return c1538i2;
    }

    /* renamed from: l */
    private boolean m8472l() {
        return this.f6990D == 1;
    }

    /* renamed from: m */
    private static boolean m8473m(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    /* renamed from: n */
    private boolean m8474n(View view) {
        View view2 = this.f6999h;
        if (view2 == null || view2 == this) {
            if (view == this.f6998g) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    private void m8475p(boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        View view = this.f6999h;
        if (view == null) {
            view = this.f6998g;
        }
        int m8484i = m8484i(view);
        C1695d.m9784a(this, this.f7000i, this.f7005n);
        ViewGroup viewGroup = this.f6998g;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            i6 = toolbar.getTitleMarginStart();
            i8 = toolbar.getTitleMarginEnd();
            i9 = toolbar.getTitleMarginTop();
            i7 = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            i6 = toolbar2.getTitleMarginStart();
            i8 = toolbar2.getTitleMarginEnd();
            i9 = toolbar2.getTitleMarginTop();
            i7 = toolbar2.getTitleMarginBottom();
        }
        C1691b c1691b = this.f7006o;
        Rect rect = this.f7005n;
        int i10 = rect.left + (z5 ? i8 : i6);
        int i11 = rect.top + m8484i + i9;
        int i12 = rect.right;
        if (!z5) {
            i6 = i8;
        }
        c1691b.m9746e0(i10, i11, i12 - i6, (rect.bottom + m8484i) - i7);
    }

    /* renamed from: q */
    private void m8476q() {
        setContentDescription(getTitle());
    }

    /* renamed from: r */
    private void m8477r(Drawable drawable, int i6, int i7) {
        m8478s(drawable, this.f6998g, i6, i7);
    }

    /* renamed from: s */
    private void m8478s(Drawable drawable, View view, int i6, int i7) {
        if (m8472l() && view != null && this.f7008q) {
            i7 = view.getBottom();
        }
        drawable.setBounds(0, 0, i6, i7);
    }

    /* renamed from: t */
    private void m8479t() {
        View view;
        if (!this.f7008q && (view = this.f7000i) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f7000i);
            }
        }
        if (!this.f7008q || this.f6998g == null) {
            return;
        }
        if (this.f7000i == null) {
            this.f7000i = new View(getContext());
        }
        if (this.f7000i.getParent() == null) {
            this.f6998g.addView(this.f7000i, -1, -1);
        }
    }

    /* renamed from: v */
    private void m8480v(int i6, int i7, int i8, int i9, boolean z5) {
        View view;
        if (!this.f7008q || (view = this.f7000i) == null) {
            return;
        }
        boolean z6 = C0664b1.m3594X(view) && this.f7000i.getVisibility() == 0;
        this.f7009r = z6;
        if (z6 || z5) {
            boolean z7 = C0664b1.m3557E(this) == 1;
            m8475p(z7);
            this.f7006o.m9756o0(z7 ? this.f7003l : this.f7001j, this.f7005n.top + this.f7002k, (i8 - i6) - (z7 ? this.f7001j : this.f7003l), (i9 - i7) - this.f7004m);
            this.f7006o.m9744b0(z5);
        }
    }

    /* renamed from: w */
    private void m8481w() {
        if (this.f6998g != null && this.f7008q && TextUtils.isEmpty(this.f7006o.m9739O())) {
            setTitle(m8470j(this.f6998g));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m8467d();
        if (this.f6998g == null && (drawable = this.f7010s) != null && this.f7012u > 0) {
            drawable.mutate().setAlpha(this.f7012u);
            this.f7010s.draw(canvas);
        }
        if (this.f7008q && this.f7009r) {
            if (this.f6998g == null || this.f7010s == null || this.f7012u <= 0 || !m8472l() || this.f7006o.m9722F() >= this.f7006o.m9724G()) {
                this.f7006o.m9752l(canvas);
            } else {
                int save = canvas.save();
                canvas.clipRect(this.f7010s.getBounds(), Region.Op.DIFFERENCE);
                this.f7006o.m9752l(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.f7011t == null || this.f7012u <= 0) {
            return;
        }
        C0708i3 c0708i3 = this.f6991E;
        int m3895l = c0708i3 != null ? c0708i3.m3895l() : 0;
        if (m3895l > 0) {
            this.f7011t.setBounds(0, -this.f6989C, getWidth(), m3895l - this.f6989C);
            this.f7011t.mutate().setAlpha(this.f7012u);
            this.f7011t.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        boolean z5;
        if (this.f7010s == null || this.f7012u <= 0 || !m8474n(view)) {
            z5 = false;
        } else {
            m8478s(this.f7010s, view, getWidth(), getHeight());
            this.f7010s.mutate().setAlpha(this.f7012u);
            this.f7010s.draw(canvas);
            z5 = true;
        }
        return super.drawChild(canvas, view, j6) || z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7011t;
        boolean z5 = false;
        if (drawable != null && drawable.isStateful()) {
            z5 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f7010s;
        if (drawable2 != null && drawable2.isStateful()) {
            z5 |= drawable2.setState(drawableState);
        }
        C1691b c1691b = this.f7006o;
        if (c1691b != null) {
            z5 |= c1691b.m9729I0(drawableState);
        }
        if (z5) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f7006o.m9759q();
    }

    public float getCollapsedTitleTextSize() {
        return this.f7006o.m9764u();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.f7006o.m9766v();
    }

    public Drawable getContentScrim() {
        return this.f7010s;
    }

    public int getExpandedTitleGravity() {
        return this.f7006o.m9715B();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f7004m;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f7003l;
    }

    public int getExpandedTitleMarginStart() {
        return this.f7001j;
    }

    public int getExpandedTitleMarginTop() {
        return this.f7002k;
    }

    public float getExpandedTitleTextSize() {
        return this.f7006o.m9718D();
    }

    public Typeface getExpandedTitleTypeface() {
        return this.f7006o.m9720E();
    }

    public int getHyphenationFrequency() {
        return this.f7006o.m9726H();
    }

    public int getLineCount() {
        return this.f7006o.m9728I();
    }

    public float getLineSpacingAdd() {
        return this.f7006o.m9730J();
    }

    public float getLineSpacingMultiplier() {
        return this.f7006o.m9732K();
    }

    public int getMaxLines() {
        return this.f7006o.m9734L();
    }

    int getScrimAlpha() {
        return this.f7012u;
    }

    public long getScrimAnimationDuration() {
        return this.f7015x;
    }

    public int getScrimVisibleHeightTrigger() {
        int i6 = this.f6987A;
        if (i6 >= 0) {
            return i6 + this.f6992F + this.f6994H;
        }
        C0708i3 c0708i3 = this.f6991E;
        int m3895l = c0708i3 != null ? c0708i3.m3895l() : 0;
        int m3559F = C0664b1.m3559F(this);
        return m3559F > 0 ? Math.min((m3559F * 2) + m3895l, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f7011t;
    }

    public CharSequence getTitle() {
        if (this.f7008q) {
            return this.f7006o.m9739O();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f6990D;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f7006o.m9737N();
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f7006o.m9740R();
    }

    /* renamed from: i */
    final int m8484i(View view) {
        return ((getHeight() - m8471k(view).m8510b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: o */
    C0708i3 m8485o(C0708i3 c0708i3) {
        C0708i3 c0708i32 = C0664b1.m3551B(this) ? c0708i3 : null;
        if (!C0617c.m3349a(this.f6991E, c0708i32)) {
            this.f6991E = c0708i32;
            requestLayout();
        }
        return c0708i3.m3886c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            m8466c(appBarLayout);
            C0664b1.m3556D0(this, C0664b1.m3551B(appBarLayout));
            if (this.f6988B == null) {
                this.f6988B = new C1527c();
            }
            appBarLayout.m8383d(this.f6988B);
            C0664b1.m3632r0(this);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f7006o.m9742Y(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.InterfaceC1524f interfaceC1524f = this.f6988B;
        if (interfaceC1524f != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m8393v(interfaceC1524f);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        C0708i3 c0708i3 = this.f6991E;
        if (c0708i3 != null) {
            int m3895l = c0708i3.m3895l();
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (!C0664b1.m3551B(childAt) && childAt.getTop() < m3895l) {
                    C0664b1.m3608f0(childAt, m3895l);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            m8471k(getChildAt(i11)).m8512d();
        }
        m8480v(i6, i7, i8, i9, false);
        m8481w();
        m8486u();
        int childCount3 = getChildCount();
        for (int i12 = 0; i12 < childCount3; i12++) {
            m8471k(getChildAt(i12)).m8509a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        m8467d();
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i7);
        C0708i3 c0708i3 = this.f6991E;
        int m3895l = c0708i3 != null ? c0708i3.m3895l() : 0;
        if ((mode == 0 || this.f6993G) && m3895l > 0) {
            this.f6992F = m3895l;
            super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + m3895l, 1073741824));
        }
        if (this.f6995I && this.f7006o.m9734L() > 1) {
            m8481w();
            m8480v(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int m9771z = this.f7006o.m9771z();
            if (m9771z > 1) {
                this.f6994H = Math.round(this.f7006o.m9713A()) * (m9771z - 1);
                super.onMeasure(i6, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.f6994H, 1073741824));
            }
        }
        ViewGroup viewGroup = this.f6998g;
        if (viewGroup != null) {
            View view = this.f6999h;
            setMinimumHeight((view == null || view == this) ? m8469h(viewGroup) : m8469h(view));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        Drawable drawable = this.f7010s;
        if (drawable != null) {
            m8477r(drawable, i6, i7);
        }
    }

    public void setCollapsedTitleGravity(int i6) {
        this.f7006o.m9750j0(i6);
    }

    public void setCollapsedTitleTextAppearance(int i6) {
        this.f7006o.m9748g0(i6);
    }

    public void setCollapsedTitleTextColor(int i6) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f7006o.m9749i0(colorStateList);
    }

    public void setCollapsedTitleTextSize(float f6) {
        this.f7006o.m9751k0(f6);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f7006o.m9753l0(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f7010s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f7010s = mutate;
            if (mutate != null) {
                m8477r(mutate, getWidth(), getHeight());
                this.f7010s.setCallback(this);
                this.f7010s.setAlpha(this.f7012u);
            }
            C0664b1.m3620l0(this);
        }
    }

    public void setContentScrimColor(int i6) {
        setContentScrim(new ColorDrawable(i6));
    }

    public void setContentScrimResource(int i6) {
        setContentScrim(C0502a.m2899d(getContext(), i6));
    }

    public void setExpandedTitleColor(int i6) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setExpandedTitleGravity(int i6) {
        this.f7006o.m9765u0(i6);
    }

    public void setExpandedTitleMargin(int i6, int i7, int i8, int i9) {
        this.f7001j = i6;
        this.f7002k = i7;
        this.f7003l = i8;
        this.f7004m = i9;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i6) {
        this.f7004m = i6;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i6) {
        this.f7003l = i6;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i6) {
        this.f7001j = i6;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i6) {
        this.f7002k = i6;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i6) {
        this.f7006o.m9762r0(i6);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.f7006o.m9763t0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f6) {
        this.f7006o.m9767v0(f6);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f7006o.m9769w0(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z5) {
        this.f6995I = z5;
    }

    public void setForceApplySystemWindowInsetTop(boolean z5) {
        this.f6993G = z5;
    }

    public void setHyphenationFrequency(int i6) {
        this.f7006o.m9716B0(i6);
    }

    public void setLineSpacingAdd(float f6) {
        this.f7006o.m9719D0(f6);
    }

    public void setLineSpacingMultiplier(float f6) {
        this.f7006o.m9721E0(f6);
    }

    public void setMaxLines(int i6) {
        this.f7006o.m9723F0(i6);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z5) {
        this.f7006o.m9727H0(z5);
    }

    void setScrimAlpha(int i6) {
        ViewGroup viewGroup;
        if (i6 != this.f7012u) {
            if (this.f7010s != null && (viewGroup = this.f6998g) != null) {
                C0664b1.m3620l0(viewGroup);
            }
            this.f7012u = i6;
            C0664b1.m3620l0(this);
        }
    }

    public void setScrimAnimationDuration(long j6) {
        this.f7015x = j6;
    }

    public void setScrimVisibleHeightTrigger(int i6) {
        if (this.f6987A != i6) {
            this.f6987A = i6;
            m8486u();
        }
    }

    public void setScrimsShown(boolean z5) {
        setScrimsShown(z5, C0664b1.m3595Y(this) && !isInEditMode());
    }

    public void setScrimsShown(boolean z5, boolean z6) {
        if (this.f7013v != z5) {
            if (z6) {
                m8464a(z5 ? 255 : 0);
            } else {
                setScrimAlpha(z5 ? 255 : 0);
            }
            this.f7013v = z5;
        }
    }

    public void setStaticLayoutBuilderConfigurer(InterfaceC1528d interfaceC1528d) {
        this.f7006o.m9731J0(interfaceC1528d);
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f7011t;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f7011t = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f7011t.setState(getDrawableState());
                }
                C0537a.m3109m(this.f7011t, C0664b1.m3557E(this));
                this.f7011t.setVisible(getVisibility() == 0, false);
                this.f7011t.setCallback(this);
                this.f7011t.setAlpha(this.f7012u);
            }
            C0664b1.m3620l0(this);
        }
    }

    public void setStatusBarScrimColor(int i6) {
        setStatusBarScrim(new ColorDrawable(i6));
    }

    public void setStatusBarScrimResource(int i6) {
        setStatusBarScrim(C0502a.m2899d(getContext(), i6));
    }

    public void setTitle(CharSequence charSequence) {
        this.f7006o.m9733K0(charSequence);
        m8476q();
    }

    public void setTitleCollapseMode(int i6) {
        this.f6990D = i6;
        boolean m8472l = m8472l();
        this.f7006o.m9772z0(m8472l);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            m8466c((AppBarLayout) parent);
        }
        if (m8472l && this.f7010s == null) {
            setContentScrimColor(this.f7007p.m17003d(getResources().getDimension(C2971e.design_appbar_elevation)));
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f7006o.m9736M0(truncateAt);
    }

    public void setTitleEnabled(boolean z5) {
        if (z5 != this.f7008q) {
            this.f7008q = z5;
            m8476q();
            m8479t();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.f7006o.m9725G0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f7011t;
        if (drawable != null && drawable.isVisible() != z5) {
            this.f7011t.setVisible(z5, false);
        }
        Drawable drawable2 = this.f7010s;
        if (drawable2 == null || drawable2.isVisible() == z5) {
            return;
        }
        this.f7010s.setVisible(z5, false);
    }

    /* renamed from: u */
    final void m8486u() {
        if (this.f7010s == null && this.f7011t == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f6989C < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f7010s || drawable == this.f7011t;
    }
}
