package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.view.accessibility.C0633c;
import androidx.core.widget.C0828t;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C1692b0;
import p026d3.C2365h;
import p026d3.C2366i;
import p026d3.C2370m;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2978l;
import p128s2.C3322a;

/* loaded from: classes.dex */
public class SearchBar extends Toolbar {

    /* renamed from: m0 */
    private static final int f8377m0 = C2978l.Widget_Material3_SearchBar;

    /* renamed from: U */
    private final TextView f8378U;

    /* renamed from: V */
    private final boolean f8379V;

    /* renamed from: W */
    private final boolean f8380W;

    /* renamed from: a0 */
    private final C1759b f8381a0;

    /* renamed from: b0 */
    private final Drawable f8382b0;

    /* renamed from: c0 */
    private final boolean f8383c0;

    /* renamed from: d0 */
    private final boolean f8384d0;

    /* renamed from: e0 */
    private View f8385e0;

    /* renamed from: f0 */
    private Integer f8386f0;

    /* renamed from: g0 */
    private Drawable f8387g0;

    /* renamed from: h0 */
    private int f8388h0;

    /* renamed from: i0 */
    private boolean f8389i0;

    /* renamed from: j0 */
    private C2365h f8390j0;

    /* renamed from: k0 */
    private final AccessibilityManager f8391k0;

    /* renamed from: l0 */
    private final C0633c.b f8392l0;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1753a();

        /* renamed from: g */
        String f8393g;

        /* renamed from: com.google.android.material.search.SearchBar$SavedState$a */
        class C1753a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1753a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8393g = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeString(this.f8393g);
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: h */
        private boolean f8394h;

        public ScrollingViewBehavior() {
            this.f8394h = false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8394h = false;
        }

        /* renamed from: U */
        private void m10136U(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT == 21) {
                appBarLayout.setOutlineProvider(null);
            } else {
                appBarLayout.setTargetElevation(0.0f);
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: P */
        protected boolean mo8498P() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: h */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean mo2735h = super.mo2735h(coordinatorLayout, view, view2);
            if (!this.f8394h && (view2 instanceof AppBarLayout)) {
                this.f8394h = true;
                m10136U((AppBarLayout) view2);
            }
            return mo2735h;
        }
    }

    /* renamed from: com.google.android.material.search.SearchBar$a */
    class ViewOnAttachStateChangeListenerC1754a implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC1754a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C0633c.m3402a(SearchBar.this.f8391k0, SearchBar.this.f8392l0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C0633c.m3403b(SearchBar.this.f8391k0, SearchBar.this.f8392l0);
        }
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialSearchBarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SearchBar(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int r6 = com.google.android.material.search.SearchBar.f8377m0
            android.content.Context r10 = p040f3.C2441a.m13271c(r10, r11, r12, r6)
            r9.<init>(r10, r11, r12)
            r10 = -1
            r9.f8388h0 = r10
            com.google.android.material.search.a r0 = new com.google.android.material.search.a
            r0.<init>()
            r9.f8392l0 = r0
            android.content.Context r7 = r9.getContext()
            r9.m10131e0(r11)
            int r0 = p088m2.C2972f.ic_search_black_24
            android.graphics.drawable.Drawable r0 = p022d.C2348a.m12578b(r7, r0)
            r9.f8382b0 = r0
            com.google.android.material.search.b r0 = new com.google.android.material.search.b
            r0.<init>()
            r9.f8381a0 = r0
            int[] r2 = p088m2.C2979m.SearchBar
            r8 = 0
            int[] r5 = new int[r8]
            r0 = r7
            r1 = r11
            r3 = r12
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            d3.m$b r11 = p026d3.C2370m.m12819e(r7, r11, r12, r6)
            d3.m r11 = r11.m12863m()
            int r12 = p088m2.C2979m.SearchBar_elevation
            r1 = 0
            float r12 = r0.getDimension(r12, r1)
            int r1 = p088m2.C2979m.SearchBar_defaultMarginsEnabled
            r2 = 1
            boolean r1 = r0.getBoolean(r1, r2)
            r9.f8380W = r1
            int r1 = p088m2.C2979m.SearchBar_defaultScrollFlagsEnabled
            boolean r1 = r0.getBoolean(r1, r2)
            r9.f8389i0 = r1
            int r1 = p088m2.C2979m.SearchBar_hideNavigationIcon
            boolean r1 = r0.getBoolean(r1, r8)
            int r3 = p088m2.C2979m.SearchBar_forceDefaultNavigationOnClickListener
            boolean r3 = r0.getBoolean(r3, r8)
            r9.f8384d0 = r3
            int r3 = p088m2.C2979m.SearchBar_tintNavigationIcon
            boolean r3 = r0.getBoolean(r3, r2)
            r9.f8383c0 = r3
            int r3 = p088m2.C2979m.SearchBar_navigationIconTint
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L7e
            int r3 = r0.getColor(r3, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r9.f8386f0 = r3
        L7e:
            int r3 = p088m2.C2979m.SearchBar_android_textAppearance
            int r10 = r0.getResourceId(r3, r10)
            int r3 = p088m2.C2979m.SearchBar_android_text
            java.lang.String r3 = r0.getString(r3)
            int r4 = p088m2.C2979m.SearchBar_android_hint
            java.lang.String r4 = r0.getString(r4)
            int r5 = p088m2.C2979m.SearchBar_strokeWidth
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r0.getDimension(r5, r6)
            int r6 = p088m2.C2979m.SearchBar_strokeColor
            int r6 = r0.getColor(r6, r8)
            r0.recycle()
            if (r1 != 0) goto La6
            r9.m10121T()
        La6:
            r9.setClickable(r2)
            r9.setFocusable(r2)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r7)
            int r1 = p088m2.C2975i.mtrl_search_bar
            r0.inflate(r1, r9)
            r9.f8379V = r2
            int r0 = p088m2.C2973g.search_bar_text_view
            android.view.View r0 = r9.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r9.f8378U = r0
            androidx.core.view.C0664b1.m3554C0(r9, r12)
            r9.m10122U(r10, r3, r4)
            r9.m10120S(r11, r12, r5, r6)
            android.content.Context r10 = r9.getContext()
            java.lang.String r11 = "accessibility"
            java.lang.Object r10 = r10.getSystemService(r11)
            android.view.accessibility.AccessibilityManager r10 = (android.view.accessibility.AccessibilityManager) r10
            r9.f8391k0 = r10
            r9.m10130c0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: R */
    private int m10119R(int i6, int i7) {
        return i6 == 0 ? i7 : i6;
    }

    /* renamed from: S */
    private void m10120S(C2370m c2370m, float f6, float f7, int i6) {
        C2365h c2365h = new C2365h(c2370m);
        this.f8390j0 = c2365h;
        c2365h.m12776Q(getContext());
        this.f8390j0.m12782a0(f6);
        if (f7 >= 0.0f) {
            this.f8390j0.m12792j0(f7, i6);
        }
        int m16669d = C3322a.m16669d(this, C2969c.colorSurface);
        int m16669d2 = C3322a.m16669d(this, C2969c.colorControlHighlight);
        this.f8390j0.m12783b0(ColorStateList.valueOf(m16669d));
        ColorStateList valueOf = ColorStateList.valueOf(m16669d2);
        C2365h c2365h2 = this.f8390j0;
        C0664b1.m3646y0(this, new RippleDrawable(valueOf, c2365h2, c2365h2));
    }

    /* renamed from: T */
    private void m10121T() {
        setNavigationIcon(getNavigationIcon() == null ? this.f8382b0 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    /* renamed from: U */
    private void m10122U(int i6, String str, String str2) {
        if (i6 != -1) {
            C0828t.m4282o(this.f8378U, i6);
        }
        setText(str);
        setHint(str2);
        if (getNavigationIcon() == null) {
            C0767u.m4064d((ViewGroup.MarginLayoutParams) this.f8378U.getLayoutParams(), getResources().getDimensionPixelSize(C2971e.m3_searchbar_text_margin_start_no_navigation_icon));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m10123V(boolean z5) {
        setFocusableInTouchMode(z5);
    }

    /* renamed from: W */
    private void m10124W() {
        View view = this.f8385e0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i6 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f8385e0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m10125X(this.f8385e0, measuredWidth2, measuredHeight2, i6, measuredHeight2 + measuredHeight);
    }

    /* renamed from: X */
    private void m10125X(View view, int i6, int i7, int i8, int i9) {
        if (C0664b1.m3557E(this) == 1) {
            view.layout(getMeasuredWidth() - i8, i7, getMeasuredWidth() - i6, i9);
        } else {
            view.layout(i6, i7, i8, i9);
        }
    }

    /* renamed from: Y */
    private Drawable m10126Y(Drawable drawable) {
        int m16669d;
        if (!this.f8383c0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f8386f0;
        if (num != null) {
            m16669d = num.intValue();
        } else {
            m16669d = C3322a.m16669d(this, drawable == this.f8382b0 ? C2969c.colorOnSurfaceVariant : C2969c.colorOnSurface);
        }
        Drawable m3114r = C0537a.m3114r(drawable.mutate());
        C0537a.m3110n(m3114r, m16669d);
        return m3114r;
    }

    /* renamed from: Z */
    private void m10127Z(int i6, int i7) {
        View view = this.f8385e0;
        if (view != null) {
            view.measure(i6, i7);
        }
    }

    /* renamed from: a0 */
    private void m10128a0() {
        if (this.f8380W && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C2971e.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C2971e.m3_searchbar_margin_vertical);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m10119R(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m10119R(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m10119R(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m10119R(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* renamed from: b0 */
    private void m10129b0() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.f8389i0) {
                if (layoutParams.m8448c() == 0) {
                    layoutParams.m8452g(53);
                }
            } else if (layoutParams.m8448c() == 53) {
                layoutParams.m8452g(0);
            }
        }
    }

    /* renamed from: c0 */
    private void m10130c0() {
        AccessibilityManager accessibilityManager = this.f8391k0;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.f8391k0.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1754a());
        }
    }

    /* renamed from: e0 */
    private void m10131e0(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    private void setNavigationIconDecorative(boolean z5) {
        ImageButton m9776d = C1692b0.m9776d(this);
        if (m9776d == null) {
            return;
        }
        m9776d.setClickable(!z5);
        m9776d.setFocusable(!z5);
        Drawable background = m9776d.getBackground();
        if (background != null) {
            this.f8387g0 = background;
        }
        m9776d.setBackgroundDrawable(z5 ? null : this.f8387g0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (this.f8379V && this.f8385e0 == null && !(view instanceof ActionMenuView)) {
            this.f8385e0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i6, layoutParams);
    }

    /* renamed from: d0 */
    public void m10132d0() {
        this.f8381a0.m10189b(this);
    }

    public View getCenterView() {
        return this.f8385e0;
    }

    float getCompatElevation() {
        C2365h c2365h = this.f8390j0;
        return c2365h != null ? c2365h.m12801w() : C0664b1.m3645y(this);
    }

    public float getCornerSize() {
        return this.f8390j0.m12772J();
    }

    public CharSequence getHint() {
        return this.f8378U.getHint();
    }

    int getMenuResId() {
        return this.f8388h0;
    }

    public int getStrokeColor() {
        return this.f8390j0.m12769F().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f8390j0.m12770H();
    }

    public CharSequence getText() {
        return this.f8378U.getText();
    }

    public TextView getTextView() {
        return this.f8378U;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12813f(this, this.f8390j0);
        m10128a0();
        m10129b0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        CharSequence text = getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        if (Build.VERSION.SDK_INT >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (isEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        m10124W();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        m10127Z(i6, i7);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        setText(savedState.f8393g);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f8393g = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(View view) {
        View view2 = this.f8385e0;
        if (view2 != null) {
            removeView(view2);
            this.f8385e0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z5) {
        this.f8389i0 = z5;
        m10129b0();
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2365h c2365h = this.f8390j0;
        if (c2365h != null) {
            c2365h.m12782a0(f6);
        }
    }

    public void setHint(int i6) {
        this.f8378U.setHint(i6);
    }

    public void setHint(CharSequence charSequence) {
        this.f8378U.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m10126Y(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f8384d0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z5) {
        this.f8381a0.m10188a(z5);
    }

    public void setStrokeColor(int i6) {
        if (getStrokeColor() != i6) {
            this.f8390j0.m12795l0(ColorStateList.valueOf(i6));
        }
    }

    public void setStrokeWidth(float f6) {
        if (getStrokeWidth() != f6) {
            this.f8390j0.m12796m0(f6);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(int i6) {
        this.f8378U.setText(i6);
    }

    public void setText(CharSequence charSequence) {
        this.f8378U.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* renamed from: z */
    public void mo1115z(int i6) {
        super.mo1115z(i6);
        this.f8388h0 = i6;
    }
}
