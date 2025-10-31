package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.C0328q2;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0793z0;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.widget.C0828t;
import com.google.android.material.badge.C1541a;
import com.google.android.material.badge.C1542b;
import p004a3.C0014d;
import p011b3.C1343b;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2972f;
import p088m2.C2973g;
import p088m2.C2974h;
import p088m2.C2977k;
import p095n2.C3008b;
import p164y2.C3488a;

/* loaded from: classes.dex */
public abstract class NavigationBarItemView extends FrameLayout implements InterfaceC0175n.a {

    /* renamed from: I */
    private static final int[] f8157I = {R.attr.state_checked};

    /* renamed from: J */
    private static final C1723d f8158J;

    /* renamed from: K */
    private static final C1723d f8159K;

    /* renamed from: A */
    private C1723d f8160A;

    /* renamed from: B */
    private float f8161B;

    /* renamed from: C */
    private boolean f8162C;

    /* renamed from: D */
    private int f8163D;

    /* renamed from: E */
    private int f8164E;

    /* renamed from: F */
    private boolean f8165F;

    /* renamed from: G */
    private int f8166G;

    /* renamed from: H */
    private C1541a f8167H;

    /* renamed from: c */
    private boolean f8168c;

    /* renamed from: f */
    private ColorStateList f8169f;

    /* renamed from: g */
    Drawable f8170g;

    /* renamed from: h */
    private int f8171h;

    /* renamed from: i */
    private int f8172i;

    /* renamed from: j */
    private float f8173j;

    /* renamed from: k */
    private float f8174k;

    /* renamed from: l */
    private float f8175l;

    /* renamed from: m */
    private int f8176m;

    /* renamed from: n */
    private boolean f8177n;

    /* renamed from: o */
    private final FrameLayout f8178o;

    /* renamed from: p */
    private final View f8179p;

    /* renamed from: q */
    private final ImageView f8180q;

    /* renamed from: r */
    private final ViewGroup f8181r;

    /* renamed from: s */
    private final TextView f8182s;

    /* renamed from: t */
    private final TextView f8183t;

    /* renamed from: u */
    private int f8184u;

    /* renamed from: v */
    private C0170i f8185v;

    /* renamed from: w */
    private ColorStateList f8186w;

    /* renamed from: x */
    private Drawable f8187x;

    /* renamed from: y */
    private Drawable f8188y;

    /* renamed from: z */
    private ValueAnimator f8189z;

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$a */
    class ViewOnLayoutChangeListenerC1720a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC1720a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            if (NavigationBarItemView.this.f8180q.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                navigationBarItemView.m9926w(navigationBarItemView.f8180q);
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$b */
    class RunnableC1721b implements Runnable {

        /* renamed from: c */
        final /* synthetic */ int f8191c;

        RunnableC1721b(int i6) {
            this.f8191c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigationBarItemView.this.m9927x(this.f8191c);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$c */
    class C1722c implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ float f8193a;

        C1722c(float f6) {
            this.f8193a = f6;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.m9920q(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f8193a);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$d */
    private static class C1723d {
        private C1723d() {
        }

        /* synthetic */ C1723d(ViewOnLayoutChangeListenerC1720a viewOnLayoutChangeListenerC1720a) {
            this();
        }

        /* renamed from: a */
        protected float m9932a(float f6, float f7) {
            return C3008b.m15245b(0.0f, 1.0f, f7 == 0.0f ? 0.8f : 0.0f, f7 == 0.0f ? 1.0f : 0.2f, f6);
        }

        /* renamed from: b */
        protected float m9933b(float f6, float f7) {
            return C3008b.m15244a(0.4f, 1.0f, f6);
        }

        /* renamed from: c */
        protected float mo9934c(float f6, float f7) {
            return 1.0f;
        }

        /* renamed from: d */
        public void m9935d(float f6, float f7, View view) {
            view.setScaleX(m9933b(f6, f7));
            view.setScaleY(mo9934c(f6, f7));
            view.setAlpha(m9932a(f6, f7));
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarItemView$e */
    private static class C1724e extends C1723d {
        private C1724e() {
            super(null);
        }

        /* synthetic */ C1724e(ViewOnLayoutChangeListenerC1720a viewOnLayoutChangeListenerC1720a) {
            this();
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.C1723d
        /* renamed from: c */
        protected float mo9934c(float f6, float f7) {
            return m9933b(f6, f7);
        }
    }

    static {
        ViewOnLayoutChangeListenerC1720a viewOnLayoutChangeListenerC1720a = null;
        f8158J = new C1723d(viewOnLayoutChangeListenerC1720a);
        f8159K = new C1724e(viewOnLayoutChangeListenerC1720a);
    }

    public NavigationBarItemView(Context context) {
        super(context);
        this.f8168c = false;
        this.f8184u = -1;
        this.f8160A = f8158J;
        this.f8161B = 0.0f;
        this.f8162C = false;
        this.f8163D = 0;
        this.f8164E = 0;
        this.f8165F = false;
        this.f8166G = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f8178o = (FrameLayout) findViewById(C2973g.navigation_bar_item_icon_container);
        this.f8179p = findViewById(C2973g.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(C2973g.navigation_bar_item_icon_view);
        this.f8180q = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(C2973g.navigation_bar_item_labels_group);
        this.f8181r = viewGroup;
        TextView textView = (TextView) findViewById(C2973g.navigation_bar_item_small_label_view);
        this.f8182s = textView;
        TextView textView2 = (TextView) findViewById(C2973g.navigation_bar_item_large_label_view);
        this.f8183t = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f8171h = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f8172i = viewGroup.getPaddingBottom();
        C0664b1.m3560F0(textView, 2);
        C0664b1.m3560F0(textView2, 2);
        setFocusable(true);
        m9912g(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1720a());
        }
    }

    /* renamed from: g */
    private void m9912g(float f6, float f7) {
        this.f8173j = f6 - f7;
        this.f8174k = (f7 * 1.0f) / f6;
        this.f8175l = (f6 * 1.0f) / f7;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f8178o;
        return frameLayout != null ? frameLayout : this.f8180q;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i6 = 0;
        for (int i7 = 0; i7 < indexOfChild; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i6++;
            }
        }
        return i6;
    }

    private int getSuggestedIconHeight() {
        C1541a c1541a = this.f8167H;
        int minimumHeight = c1541a != null ? c1541a.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + this.f8180q.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        C1541a c1541a = this.f8167H;
        int minimumWidth = c1541a == null ? 0 : c1541a.getMinimumWidth() - this.f8167H.m8603i();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f8180q.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    /* renamed from: i */
    private static Drawable m9913i(ColorStateList colorStateList) {
        return new RippleDrawable(C1343b.m7456a(colorStateList), null, null);
    }

    /* renamed from: j */
    private FrameLayout m9914j(View view) {
        ImageView imageView = this.f8180q;
        if (view == imageView && C1542b.f7106a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    /* renamed from: k */
    private boolean m9915k() {
        return this.f8167H != null;
    }

    /* renamed from: l */
    private boolean m9916l() {
        return this.f8165F && this.f8176m == 2;
    }

    /* renamed from: m */
    private void m9917m(float f6) {
        if (!this.f8162C || !this.f8168c || !C0664b1.m3594X(this)) {
            m9920q(f6, f6);
            return;
        }
        ValueAnimator valueAnimator = this.f8189z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8189z = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f8161B, f6);
        this.f8189z = ofFloat;
        ofFloat.addUpdateListener(new C1722c(f6));
        this.f8189z.setInterpolator(C3488a.m17281g(getContext(), C2969c.motionEasingEmphasizedInterpolator, C3008b.f13145b));
        this.f8189z.setDuration(C3488a.m17280f(getContext(), C2969c.motionDurationLong2, getResources().getInteger(C2974h.material_motion_duration_long_1)));
        this.f8189z.start();
    }

    /* renamed from: n */
    private void m9918n() {
        C0170i c0170i = this.f8185v;
        if (c0170i != null) {
            setChecked(c0170i.isChecked());
        }
    }

    /* renamed from: o */
    private void m9919o() {
        Drawable drawable = this.f8170g;
        RippleDrawable rippleDrawable = null;
        boolean z5 = true;
        if (this.f8169f != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f8162C && getActiveIndicatorDrawable() != null && this.f8178o != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(C1343b.m7460e(this.f8169f), null, activeIndicatorDrawable);
                z5 = false;
            } else if (drawable == null) {
                drawable = m9913i(this.f8169f);
            }
        }
        FrameLayout frameLayout = this.f8178o;
        if (frameLayout != null) {
            C0664b1.m3646y0(frameLayout, rippleDrawable);
        }
        C0664b1.m3646y0(this, drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m9920q(float f6, float f7) {
        View view = this.f8179p;
        if (view != null) {
            this.f8160A.m9935d(f6, f7, view);
        }
        this.f8161B = f6;
    }

    /* renamed from: r */
    private static void m9921r(TextView textView, int i6) {
        C0828t.m4282o(textView, i6);
        int m109h = C0014d.m109h(textView.getContext(), i6, 0);
        if (m109h != 0) {
            textView.setTextSize(0, m109h);
        }
    }

    /* renamed from: s */
    private static void m9922s(View view, float f6, float f7, int i6) {
        view.setScaleX(f6);
        view.setScaleY(f7);
        view.setVisibility(i6);
    }

    /* renamed from: t */
    private static void m9923t(View view, int i6, int i7) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i6;
        layoutParams.bottomMargin = i6;
        layoutParams.gravity = i7;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: u */
    private void m9924u(View view) {
        if (m9915k() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            C1542b.m8608a(this.f8167H, view, m9914j(view));
        }
    }

    /* renamed from: v */
    private void m9925v(View view) {
        if (m9915k()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                C1542b.m8611d(this.f8167H, view);
            }
            this.f8167H = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m9926w(View view) {
        if (m9915k()) {
            C1542b.m8612e(this.f8167H, view, m9914j(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m9927x(int i6) {
        if (this.f8179p == null) {
            return;
        }
        int min = Math.min(this.f8163D, i6 - (this.f8166G * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8179p.getLayoutParams();
        layoutParams.height = m9916l() ? min : this.f8164E;
        layoutParams.width = min;
        this.f8179p.setLayoutParams(layoutParams);
    }

    /* renamed from: y */
    private void m9928y() {
        this.f8160A = m9916l() ? f8159K : f8158J;
    }

    /* renamed from: z */
    private static void m9929z(View view, int i6) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i6);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: c */
    public boolean mo613c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: d */
    public void mo614d(C0170i c0170i, int i6) {
        this.f8185v = c0170i;
        setCheckable(c0170i.isCheckable());
        setChecked(c0170i.isChecked());
        setEnabled(c0170i.isEnabled());
        setIcon(c0170i.getIcon());
        setTitle(c0170i.getTitle());
        setId(c0170i.getItemId());
        if (!TextUtils.isEmpty(c0170i.getContentDescription())) {
            setContentDescription(c0170i.getContentDescription());
        }
        CharSequence tooltipText = !TextUtils.isEmpty(c0170i.getTooltipText()) ? c0170i.getTooltipText() : c0170i.getTitle();
        if (Build.VERSION.SDK_INT > 23) {
            C0328q2.m1423a(this, tooltipText);
        }
        setVisibility(c0170i.isVisible() ? 0 : 8);
        this.f8168c = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f8178o;
        if (frameLayout != null && this.f8162C) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.f8179p;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public C1541a getBadge() {
        return this.f8167H;
    }

    protected int getItemBackgroundResId() {
        return C2972f.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    public C0170i getItemData() {
        return this.f8185v;
    }

    protected int getItemDefaultMarginResId() {
        return C2971e.mtrl_navigation_bar_item_default_margin;
    }

    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f8184u;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8181r.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f8181r.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8181r.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f8181r.getMeasuredWidth() + layoutParams.rightMargin);
    }

    /* renamed from: h */
    void m9930h() {
        m9931p();
        this.f8185v = null;
        this.f8161B = 0.0f;
        this.f8168c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        C0170i c0170i = this.f8185v;
        if (c0170i != null && c0170i.isCheckable() && this.f8185v.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f8157I);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1541a c1541a = this.f8167H;
        if (c1541a != null && c1541a.isVisible()) {
            CharSequence title = this.f8185v.getTitle();
            if (!TextUtils.isEmpty(this.f8185v.getContentDescription())) {
                title = this.f8185v.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f8167H.m8601g()));
        }
        C0634c0 m3407I0 = C0634c0.m3407I0(accessibilityNodeInfo);
        m3407I0.m3460f0(C0634c0.c.m3499a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            m3407I0.m3457d0(false);
            m3407I0.m3445T(C0634c0.a.f3371i);
        }
        m3407I0.m3487w0(getResources().getString(C2977k.item_view_role_description));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        post(new RunnableC1721b(i6));
    }

    /* renamed from: p */
    void m9931p() {
        m9925v(this.f8180q);
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.f8179p;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m9919o();
    }

    public void setActiveIndicatorEnabled(boolean z5) {
        this.f8162C = z5;
        m9919o();
        View view = this.f8179p;
        if (view != null) {
            view.setVisibility(z5 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i6) {
        this.f8164E = i6;
        m9927x(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i6) {
        this.f8166G = i6;
        m9927x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z5) {
        this.f8165F = z5;
    }

    public void setActiveIndicatorWidth(int i6) {
        this.f8163D = i6;
        m9927x(getWidth());
    }

    void setBadge(C1541a c1541a) {
        if (this.f8167H == c1541a) {
            return;
        }
        if (m9915k() && this.f8180q != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m9925v(this.f8180q);
        }
        this.f8167H = c1541a;
        ImageView imageView = this.f8180q;
        if (imageView != null) {
            m9924u(imageView);
        }
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (r9 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        m9923t(getIconOrContainer(), (int) (r8.f8171h + r8.f8173j), 49);
        m9922s(r8.f8183t, 1.0f, 1.0f, 0);
        r0 = r8.f8182s;
        r1 = r8.f8174k;
        m9922s(r0, r1, r1, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0085, code lost:
    
        m9923t(getIconOrContainer(), r8.f8171h, 49);
        r1 = r8.f8183t;
        r2 = r8.f8175l;
        m9922s(r1, r2, r2, 4);
        m9922s(r8.f8182s, 1.0f, 1.0f, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a1, code lost:
    
        if (r9 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        m9923t(r0, r1, 49);
        m9929z(r8.f8181r, r8.f8172i);
        r8.f8183t.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c0, code lost:
    
        r8.f8182s.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b3, code lost:
    
        m9923t(r0, r1, 17);
        m9929z(r8.f8181r, 0);
        r8.f8183t.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d0, code lost:
    
        if (r9 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00da, code lost:
    
        if (r9 != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setChecked(boolean r9) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationBarItemView.setChecked(boolean):void");
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        this.f8182s.setEnabled(z5);
        this.f8183t.setEnabled(z5);
        this.f8180q.setEnabled(z5);
        C0664b1.m3572L0(this, z5 ? C0793z0.m4111b(getContext(), 1002) : null);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f8187x) {
            return;
        }
        this.f8187x = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = C0537a.m3114r(drawable).mutate();
            this.f8188y = drawable;
            ColorStateList colorStateList = this.f8186w;
            if (colorStateList != null) {
                C0537a.m3111o(drawable, colorStateList);
            }
        }
        this.f8180q.setImageDrawable(drawable);
    }

    public void setIconSize(int i6) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8180q.getLayoutParams();
        layoutParams.width = i6;
        layoutParams.height = i6;
        this.f8180q.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f8186w = colorStateList;
        if (this.f8185v == null || (drawable = this.f8188y) == null) {
            return;
        }
        C0537a.m3111o(drawable, colorStateList);
        this.f8188y.invalidateSelf();
    }

    public void setItemBackground(int i6) {
        setItemBackground(i6 == 0 ? null : C0502a.m2899d(getContext(), i6));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f8170g = drawable;
        m9919o();
    }

    public void setItemPaddingBottom(int i6) {
        if (this.f8172i != i6) {
            this.f8172i = i6;
            m9918n();
        }
    }

    public void setItemPaddingTop(int i6) {
        if (this.f8171h != i6) {
            this.f8171h = i6;
            m9918n();
        }
    }

    public void setItemPosition(int i6) {
        this.f8184u = i6;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f8169f = colorStateList;
        m9919o();
    }

    public void setLabelVisibilityMode(int i6) {
        if (this.f8176m != i6) {
            this.f8176m = i6;
            m9928y();
            m9927x(getWidth());
            m9918n();
        }
    }

    public void setShifting(boolean z5) {
        if (this.f8177n != z5) {
            this.f8177n = z5;
            m9918n();
        }
    }

    public void setShortcut(boolean z5, char c6) {
    }

    public void setTextAppearanceActive(int i6) {
        m9921r(this.f8183t, i6);
        m9912g(this.f8182s.getTextSize(), this.f8183t.getTextSize());
        TextView textView = this.f8183t;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(int i6) {
        m9921r(this.f8182s, i6);
        m9912g(this.f8182s.getTextSize(), this.f8183t.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f8182s.setTextColor(colorStateList);
            this.f8183t.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f8182s.setText(charSequence);
        this.f8183t.setText(charSequence);
        C0170i c0170i = this.f8185v;
        if (c0170i == null || TextUtils.isEmpty(c0170i.getContentDescription())) {
            setContentDescription(charSequence);
        }
        C0170i c0170i2 = this.f8185v;
        if (c0170i2 != null && !TextUtils.isEmpty(c0170i2.getTooltipText())) {
            charSequence = this.f8185v.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            C0328q2.m1423a(this, charSequence);
        }
    }
}
