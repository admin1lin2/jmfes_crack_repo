package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import androidx.core.widget.C0828t;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.C1692b0;
import com.google.android.material.internal.C1693c;
import com.google.android.material.internal.C1698e0;
import com.google.android.material.internal.C1699f;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p022d.C2348a;
import p026d3.C2366i;
import p029e.C2400d;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2972f;
import p088m2.C2978l;
import p128s2.C3322a;
import p146v2.C3433a;

/* loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC0456b {

    /* renamed from: E */
    private static final int f8396E = C2978l.Widget_Material3_SearchView;

    /* renamed from: A */
    private boolean f8397A;

    /* renamed from: B */
    private boolean f8398B;

    /* renamed from: C */
    private TransitionState f8399C;

    /* renamed from: D */
    private Map<View, Integer> f8400D;

    /* renamed from: c */
    final View f8401c;

    /* renamed from: f */
    final ClippableRoundedCornerLayout f8402f;

    /* renamed from: g */
    final View f8403g;

    /* renamed from: h */
    final View f8404h;

    /* renamed from: i */
    final FrameLayout f8405i;

    /* renamed from: j */
    final FrameLayout f8406j;

    /* renamed from: k */
    final MaterialToolbar f8407k;

    /* renamed from: l */
    final Toolbar f8408l;

    /* renamed from: m */
    final TextView f8409m;

    /* renamed from: n */
    final EditText f8410n;

    /* renamed from: o */
    final ImageButton f8411o;

    /* renamed from: p */
    final View f8412p;

    /* renamed from: q */
    final TouchObserverFrameLayout f8413q;

    /* renamed from: r */
    private final boolean f8414r;

    /* renamed from: s */
    private final C1776s f8415s;

    /* renamed from: t */
    private final C3433a f8416t;

    /* renamed from: u */
    private final Set<InterfaceC1757b> f8417u;

    /* renamed from: v */
    private SearchBar f8418v;

    /* renamed from: w */
    private int f8419w;

    /* renamed from: x */
    private boolean f8420x;

    /* renamed from: y */
    private boolean f8421y;

    /* renamed from: z */
    private boolean f8422z;

    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.m10182s() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1755a();

        /* renamed from: g */
        String f8423g;

        /* renamed from: h */
        int f8424h;

        /* renamed from: com.google.android.material.search.SearchView$SavedState$a */
        class C1755a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1755a() {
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
            this.f8423g = parcel.readString();
            this.f8424h = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeString(this.f8423g);
            parcel.writeInt(this.f8424h);
        }
    }

    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    /* renamed from: com.google.android.material.search.SearchView$a */
    class C1756a implements TextWatcher {
        C1756a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            SearchView.this.f8411o.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    /* renamed from: com.google.android.material.search.SearchView$b */
    public interface InterfaceC1757b {
        /* renamed from: a */
        void m10187a(SearchView searchView, TransitionState transitionState, TransitionState transitionState2);
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialSearchViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SearchView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public /* synthetic */ C0708i3 m10137A(View view, C0708i3 c0708i3) {
        int m3895l = c0708i3.m3895l();
        setUpStatusBarSpacer(m3895l);
        if (!this.f8398B) {
            setStatusBarSpacerEnabledInternal(m3895l > 0);
        }
        return c0708i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public /* synthetic */ C0708i3 m10138B(View view, C0708i3 c0708i3, C1698e0.f fVar) {
        boolean m9806n = C1698e0.m9806n(this.f8407k);
        this.f8407k.setPadding((m9806n ? fVar.f8072c : fVar.f8070a) + c0708i3.m3893j(), fVar.f8071b, (m9806n ? fVar.f8070a : fVar.f8072c) + c0708i3.m3894k(), fVar.f8073d);
        return c0708i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public /* synthetic */ void m10139C(View view) {
        m10173P();
    }

    /* renamed from: F */
    private void m10140F(boolean z5, boolean z6) {
        if (z6) {
            this.f8407k.setNavigationIcon((Drawable) null);
            return;
        }
        this.f8407k.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.this.m10166v(view);
            }
        });
        if (z5) {
            C2400d c2400d = new C2400d(getContext());
            c2400d.m13102d(C3322a.m16669d(this, C2969c.colorOnSurface));
            this.f8407k.setNavigationIcon(c2400d);
        }
    }

    /* renamed from: G */
    private void m10141G() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    /* renamed from: H */
    private void m10142H() {
        this.f8411o.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.this.m10167w(view);
            }
        });
        this.f8410n.addTextChangedListener(new C1756a());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: I */
    private void m10143I() {
        this.f8413q.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m10168x;
                m10168x = SearchView.this.m10168x(view, motionEvent);
                return m10168x;
            }
        });
    }

    /* renamed from: J */
    private void m10144J() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f8412p.getLayoutParams();
        final int i6 = marginLayoutParams.leftMargin;
        final int i7 = marginLayoutParams.rightMargin;
        C0664b1.m3568J0(this.f8412p, new InterfaceC0758s0() { // from class: com.google.android.material.search.f
            @Override // androidx.core.view.InterfaceC0758s0
            /* renamed from: a */
            public final C0708i3 mo417a(View view, C0708i3 c0708i3) {
                C0708i3 m10169y;
                m10169y = SearchView.m10169y(marginLayoutParams, i6, i7, view, c0708i3);
                return m10169y;
            }
        });
    }

    /* renamed from: K */
    private void m10145K(int i6, String str, String str2) {
        if (i6 != -1) {
            C0828t.m4282o(this.f8410n, i6);
        }
        this.f8410n.setText(str);
        this.f8410n.setHint(str2);
    }

    /* renamed from: L */
    private void m10146L() {
        m10149O();
        m10144J();
        m10148N();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: M */
    private void m10147M() {
        this.f8402f.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean m10170z;
                m10170z = SearchView.m10170z(view, motionEvent);
                return m10170z;
            }
        });
    }

    /* renamed from: N */
    private void m10148N() {
        setUpStatusBarSpacer(getStatusBarHeight());
        C0664b1.m3568J0(this.f8404h, new InterfaceC0758s0() { // from class: com.google.android.material.search.g
            @Override // androidx.core.view.InterfaceC0758s0
            /* renamed from: a */
            public final C0708i3 mo417a(View view, C0708i3 c0708i3) {
                C0708i3 m10137A;
                m10137A = SearchView.this.m10137A(view, c0708i3);
                return m10137A;
            }
        });
    }

    /* renamed from: O */
    private void m10149O() {
        C1698e0.m9796d(this.f8407k, new C1698e0.e() { // from class: com.google.android.material.search.j
            @Override // com.google.android.material.internal.C1698e0.e
            /* renamed from: a */
            public final C0708i3 mo8711a(View view, C0708i3 c0708i3, C1698e0.f fVar) {
                C0708i3 m10138B;
                m10138B = SearchView.this.m10138B(view, c0708i3, fVar);
                return m10138B;
            }
        });
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: Q */
    private void m10150Q(ViewGroup viewGroup, boolean z5) {
        int intValue;
        for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt != this) {
                if (childAt.findViewById(this.f8402f.getId()) != null) {
                    m10150Q((ViewGroup) childAt, z5);
                } else {
                    Map<View, Integer> map = this.f8400D;
                    if (z5) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    } else {
                        intValue = (map != null && map.containsKey(childAt)) ? this.f8400D.get(childAt).intValue() : 4;
                    }
                    C0664b1.m3560F0(childAt, intValue);
                }
            }
        }
    }

    /* renamed from: R */
    private void m10151R() {
        MaterialToolbar materialToolbar = this.f8407k;
        if (materialToolbar == null || m10163r(materialToolbar)) {
            return;
        }
        int i6 = C2972f.ic_arrow_back_black_24;
        if (this.f8418v == null) {
            this.f8407k.setNavigationIcon(i6);
            return;
        }
        Drawable m3114r = C0537a.m3114r(C2348a.m12578b(getContext(), i6).mutate());
        if (this.f8407k.getNavigationIconTint() != null) {
            C0537a.m3110n(m3114r, this.f8407k.getNavigationIconTint().intValue());
        }
        this.f8407k.setNavigationIcon(new C1699f(this.f8418v.getNavigationIcon(), m3114r));
        m10152S();
    }

    /* renamed from: S */
    private void m10152S() {
        ImageButton m9776d = C1692b0.m9776d(this.f8407k);
        if (m9776d == null) {
            return;
        }
        int i6 = this.f8402f.getVisibility() == 0 ? 1 : 0;
        Drawable m3113q = C0537a.m3113q(m9776d.getDrawable());
        if (m3113q instanceof C2400d) {
            ((C2400d) m3113q).setProgress(i6);
        }
        if (m3113q instanceof C1699f) {
            ((C1699f) m3113q).m9812a(i6);
        }
    }

    private Window getActivityWindow() {
        Activity m9781a = C1693c.m9781a(getContext());
        if (m9781a == null) {
            return null;
        }
        return m9781a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f8418v;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(C2971e.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: r */
    private boolean m10163r(Toolbar toolbar) {
        return C0537a.m3113q(toolbar.getNavigationIcon()) instanceof C2400d;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z5) {
        this.f8404h.setVisibility(z5 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f6) {
        C3433a c3433a = this.f8416t;
        if (c3433a == null || this.f8403g == null) {
            return;
        }
        this.f8403g.setBackgroundColor(c3433a.m17003d(f6));
    }

    private void setUpHeaderLayout(int i6) {
        if (i6 != -1) {
            m10175k(LayoutInflater.from(getContext()).inflate(i6, (ViewGroup) this.f8405i, false));
        }
    }

    private void setUpStatusBarSpacer(int i6) {
        if (this.f8404h.getLayoutParams().height != i6) {
            this.f8404h.getLayoutParams().height = i6;
            this.f8404h.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public /* synthetic */ void m10164t() {
        this.f8410n.clearFocus();
        SearchBar searchBar = this.f8418v;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        C1698e0.m9805m(this.f8410n, this.f8397A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m10165u() {
        if (this.f8410n.requestFocus()) {
            this.f8410n.sendAccessibilityEvent(8);
        }
        C1698e0.m9810r(this.f8410n, this.f8397A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public /* synthetic */ void m10166v(View view) {
        m10178n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public /* synthetic */ void m10167w(View view) {
        m10177m();
        m10172E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public /* synthetic */ boolean m10168x(View view, MotionEvent motionEvent) {
        if (!m10179o()) {
            return false;
        }
        m10176l();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public static /* synthetic */ C0708i3 m10169y(ViewGroup.MarginLayoutParams marginLayoutParams, int i6, int i7, View view, C0708i3 c0708i3) {
        marginLayoutParams.leftMargin = i6 + c0708i3.m3893j();
        marginLayoutParams.rightMargin = i7 + c0708i3.m3894k();
        return c0708i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public static /* synthetic */ boolean m10170z(View view, MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: D */
    public void m10171D() {
        this.f8410n.postDelayed(new Runnable() { // from class: com.google.android.material.search.k
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.this.m10165u();
            }
        }, 100L);
    }

    /* renamed from: E */
    void m10172E() {
        if (this.f8422z) {
            m10171D();
        }
    }

    /* renamed from: P */
    public void m10173P() {
        if (this.f8399C.equals(TransitionState.SHOWN) || this.f8399C.equals(TransitionState.SHOWING)) {
            return;
        }
        this.f8415s.m10241V();
        setModalForAccessibility(true);
    }

    /* renamed from: T */
    public void m10174T() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f8419w = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (this.f8414r) {
            this.f8413q.addView(view, i6, layoutParams);
        } else {
            super.addView(view, i6, layoutParams);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0456b
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    public TransitionState getCurrentTransitionState() {
        return this.f8399C;
    }

    public EditText getEditText() {
        return this.f8410n;
    }

    public CharSequence getHint() {
        return this.f8410n.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f8409m;
    }

    public CharSequence getSearchPrefixText() {
        return this.f8409m.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f8419w;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f8410n.getText();
    }

    public Toolbar getToolbar() {
        return this.f8407k;
    }

    /* renamed from: k */
    public void m10175k(View view) {
        this.f8405i.addView(view);
        this.f8405i.setVisibility(0);
    }

    /* renamed from: l */
    public void m10176l() {
        this.f8410n.post(new Runnable() { // from class: com.google.android.material.search.l
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.this.m10164t();
            }
        });
    }

    /* renamed from: m */
    public void m10177m() {
        this.f8410n.setText("");
    }

    /* renamed from: n */
    public void m10178n() {
        if (this.f8399C.equals(TransitionState.HIDDEN) || this.f8399C.equals(TransitionState.HIDING)) {
            return;
        }
        this.f8415s.m10239J();
        setModalForAccessibility(false);
    }

    /* renamed from: o */
    boolean m10179o() {
        return this.f8419w == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m10174T();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        setText(savedState.f8423g);
        setVisible(savedState.f8424h == 0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f8423g = text == null ? null : text.toString();
        savedState.f8424h = this.f8402f.getVisibility();
        return savedState;
    }

    /* renamed from: p */
    public boolean m10180p() {
        return this.f8420x;
    }

    /* renamed from: q */
    public boolean m10181q() {
        return this.f8421y;
    }

    /* renamed from: s */
    public boolean m10182s() {
        return this.f8418v != null;
    }

    public void setAnimatedNavigationIcon(boolean z5) {
        this.f8420x = z5;
    }

    public void setAutoShowKeyboard(boolean z5) {
        this.f8422z = z5;
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        setUpBackgroundViewElevationOverlay(f6);
    }

    public void setHint(int i6) {
        this.f8410n.setHint(i6);
    }

    public void setHint(CharSequence charSequence) {
        this.f8410n.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z5) {
        this.f8421y = z5;
    }

    public void setModalForAccessibility(boolean z5) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z5) {
            this.f8400D = new HashMap(viewGroup.getChildCount());
        }
        m10150Q(viewGroup, z5);
        if (z5) {
            return;
        }
        this.f8400D = null;
    }

    public void setOnMenuItemClickListener(Toolbar.InterfaceC0259e interfaceC0259e) {
        this.f8407k.setOnMenuItemClickListener(interfaceC0259e);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f8409m.setText(charSequence);
        this.f8409m.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z5) {
        this.f8398B = true;
        setStatusBarSpacerEnabledInternal(z5);
    }

    public void setText(int i6) {
        this.f8410n.setText(i6);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f8410n.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z5) {
        this.f8407k.setTouchscreenBlocksFocus(z5);
    }

    void setTransitionState(TransitionState transitionState) {
        if (this.f8399C.equals(transitionState)) {
            return;
        }
        TransitionState transitionState2 = this.f8399C;
        this.f8399C = transitionState;
        Iterator it = new LinkedHashSet(this.f8417u).iterator();
        while (it.hasNext()) {
            ((InterfaceC1757b) it.next()).m10187a(this, transitionState2, transitionState);
        }
    }

    public void setUseWindowInsetsController(boolean z5) {
        this.f8397A = z5;
    }

    public void setVisible(boolean z5) {
        boolean z6 = this.f8402f.getVisibility() == 0;
        this.f8402f.setVisibility(z5 ? 0 : 8);
        m10152S();
        if (z6 != z5) {
            setModalForAccessibility(z5);
        }
        setTransitionState(z5 ? TransitionState.SHOWN : TransitionState.HIDDEN);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f8418v = searchBar;
        this.f8415s.m10240T(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchView.this.m10139C(view);
                }
            });
        }
        m10151R();
        m10141G();
    }
}
