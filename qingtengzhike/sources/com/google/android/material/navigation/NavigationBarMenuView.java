package com.google.android.material.navigation;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.core.util.C0621g;
import androidx.core.util.InterfaceC0619e;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.transition.AutoTransition;
import androidx.transition.C1227r;
import androidx.transition.TransitionSet;
import com.google.android.material.badge.C1541a;
import com.google.android.material.internal.C1718y;
import java.util.HashSet;
import p014c.C1358a;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2969c;
import p088m2.C2974h;
import p095n2.C3008b;
import p164y2.C3488a;

/* loaded from: classes.dex */
public abstract class NavigationBarMenuView extends ViewGroup implements InterfaceC0175n {

    /* renamed from: H */
    private static final int[] f8195H = {R.attr.state_checked};

    /* renamed from: I */
    private static final int[] f8196I = {-16842910};

    /* renamed from: A */
    private int f8197A;

    /* renamed from: B */
    private int f8198B;

    /* renamed from: C */
    private C2370m f8199C;

    /* renamed from: D */
    private boolean f8200D;

    /* renamed from: E */
    private ColorStateList f8201E;

    /* renamed from: F */
    private NavigationBarPresenter f8202F;

    /* renamed from: G */
    private C0168g f8203G;

    /* renamed from: c */
    private final TransitionSet f8204c;

    /* renamed from: f */
    private final View.OnClickListener f8205f;

    /* renamed from: g */
    private final InterfaceC0619e<NavigationBarItemView> f8206g;

    /* renamed from: h */
    private final SparseArray<View.OnTouchListener> f8207h;

    /* renamed from: i */
    private int f8208i;

    /* renamed from: j */
    private NavigationBarItemView[] f8209j;

    /* renamed from: k */
    private int f8210k;

    /* renamed from: l */
    private int f8211l;

    /* renamed from: m */
    private ColorStateList f8212m;

    /* renamed from: n */
    private int f8213n;

    /* renamed from: o */
    private ColorStateList f8214o;

    /* renamed from: p */
    private final ColorStateList f8215p;

    /* renamed from: q */
    private int f8216q;

    /* renamed from: r */
    private int f8217r;

    /* renamed from: s */
    private Drawable f8218s;

    /* renamed from: t */
    private ColorStateList f8219t;

    /* renamed from: u */
    private int f8220u;

    /* renamed from: v */
    private final SparseArray<C1541a> f8221v;

    /* renamed from: w */
    private int f8222w;

    /* renamed from: x */
    private int f8223x;

    /* renamed from: y */
    private boolean f8224y;

    /* renamed from: z */
    private int f8225z;

    /* renamed from: com.google.android.material.navigation.NavigationBarMenuView$a */
    class ViewOnClickListenerC1725a implements View.OnClickListener {
        ViewOnClickListenerC1725a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0170i itemData = ((NavigationBarItemView) view).getItemData();
            if (NavigationBarMenuView.this.f8203G.m711O(itemData, NavigationBarMenuView.this.f8202F, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public NavigationBarMenuView(Context context) {
        super(context);
        this.f8206g = new C0621g(5);
        this.f8207h = new SparseArray<>(5);
        this.f8210k = 0;
        this.f8211l = 0;
        this.f8221v = new SparseArray<>(5);
        this.f8222w = -1;
        this.f8223x = -1;
        this.f8200D = false;
        this.f8215p = m9942e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f8204c = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.f8204c = autoTransition;
            autoTransition.m6937s0(0);
            autoTransition.mo6897Z(C3488a.m17280f(getContext(), C2969c.motionDurationMedium4, getResources().getInteger(C2974h.material_motion_duration_long_1)));
            autoTransition.mo6901b0(C3488a.m17281g(getContext(), C2969c.motionEasingStandard, C3008b.f13145b));
            autoTransition.m6930k0(new C1718y());
        }
        this.f8205f = new ViewOnClickListenerC1725a();
        C0664b1.m3560F0(this, 1);
    }

    /* renamed from: f */
    private Drawable m9938f() {
        if (this.f8199C == null || this.f8201E == null) {
            return null;
        }
        C2365h c2365h = new C2365h(this.f8199C);
        c2365h.m12783b0(this.f8201E);
        return c2365h;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView mo81b = this.f8206g.mo81b();
        return mo81b == null ? mo8729g(getContext()) : mo81b;
    }

    /* renamed from: i */
    private boolean m9939i(int i6) {
        return i6 != -1;
    }

    /* renamed from: j */
    private void m9940j() {
        HashSet hashSet = new HashSet();
        for (int i6 = 0; i6 < this.f8203G.size(); i6++) {
            hashSet.add(Integer.valueOf(this.f8203G.getItem(i6).getItemId()));
        }
        for (int i7 = 0; i7 < this.f8221v.size(); i7++) {
            int keyAt = this.f8221v.keyAt(i7);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f8221v.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(NavigationBarItemView navigationBarItemView) {
        C1541a c1541a;
        int id = navigationBarItemView.getId();
        if (m9939i(id) && (c1541a = this.f8221v.get(id)) != null) {
            navigationBarItemView.setBadge(c1541a);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n
    /* renamed from: b */
    public void mo620b(C0168g c0168g) {
        this.f8203G = c0168g;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: d */
    public void m9941d() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f8206g.mo80a(navigationBarItemView);
                    navigationBarItemView.m9930h();
                }
            }
        }
        if (this.f8203G.size() == 0) {
            this.f8210k = 0;
            this.f8211l = 0;
            this.f8209j = null;
            return;
        }
        m9940j();
        this.f8209j = new NavigationBarItemView[this.f8203G.size()];
        boolean m9943h = m9943h(this.f8208i, this.f8203G.m703G().size());
        for (int i6 = 0; i6 < this.f8203G.size(); i6++) {
            this.f8202F.m9949h(true);
            this.f8203G.getItem(i6).setCheckable(true);
            this.f8202F.m9949h(false);
            NavigationBarItemView newItem = getNewItem();
            this.f8209j[i6] = newItem;
            newItem.setIconTintList(this.f8212m);
            newItem.setIconSize(this.f8213n);
            newItem.setTextColor(this.f8215p);
            newItem.setTextAppearanceInactive(this.f8216q);
            newItem.setTextAppearanceActive(this.f8217r);
            newItem.setTextColor(this.f8214o);
            int i7 = this.f8222w;
            if (i7 != -1) {
                newItem.setItemPaddingTop(i7);
            }
            int i8 = this.f8223x;
            if (i8 != -1) {
                newItem.setItemPaddingBottom(i8);
            }
            newItem.setActiveIndicatorWidth(this.f8225z);
            newItem.setActiveIndicatorHeight(this.f8197A);
            newItem.setActiveIndicatorMarginHorizontal(this.f8198B);
            newItem.setActiveIndicatorDrawable(m9938f());
            newItem.setActiveIndicatorResizeable(this.f8200D);
            newItem.setActiveIndicatorEnabled(this.f8224y);
            Drawable drawable = this.f8218s;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f8220u);
            }
            newItem.setItemRippleColor(this.f8219t);
            newItem.setShifting(m9943h);
            newItem.setLabelVisibilityMode(this.f8208i);
            C0170i c0170i = (C0170i) this.f8203G.getItem(i6);
            newItem.mo614d(c0170i, 0);
            newItem.setItemPosition(i6);
            int itemId = c0170i.getItemId();
            newItem.setOnTouchListener(this.f8207h.get(itemId));
            newItem.setOnClickListener(this.f8205f);
            int i9 = this.f8210k;
            if (i9 != 0 && itemId == i9) {
                this.f8211l = i6;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.f8203G.size() - 1, this.f8211l);
        this.f8211l = min;
        this.f8203G.getItem(min).setChecked(true);
    }

    /* renamed from: e */
    public ColorStateList m9942e(int i6) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i6, typedValue, true)) {
            return null;
        }
        ColorStateList m12577a = C2348a.m12577a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(C1358a.colorPrimary, typedValue, true)) {
            return null;
        }
        int i7 = typedValue.data;
        int defaultColor = m12577a.getDefaultColor();
        int[] iArr = f8196I;
        return new ColorStateList(new int[][]{iArr, f8195H, ViewGroup.EMPTY_STATE_SET}, new int[]{m12577a.getColorForState(iArr, defaultColor), i7, defaultColor});
    }

    /* renamed from: g */
    protected abstract NavigationBarItemView mo8729g(Context context);

    SparseArray<C1541a> getBadgeDrawables() {
        return this.f8221v;
    }

    public ColorStateList getIconTintList() {
        return this.f8212m;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f8201E;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f8224y;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f8197A;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f8198B;
    }

    public C2370m getItemActiveIndicatorShapeAppearance() {
        return this.f8199C;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f8225z;
    }

    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f8218s : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f8220u;
    }

    public int getItemIconSize() {
        return this.f8213n;
    }

    public int getItemPaddingBottom() {
        return this.f8223x;
    }

    public int getItemPaddingTop() {
        return this.f8222w;
    }

    public ColorStateList getItemRippleColor() {
        return this.f8219t;
    }

    public int getItemTextAppearanceActive() {
        return this.f8217r;
    }

    public int getItemTextAppearanceInactive() {
        return this.f8216q;
    }

    public ColorStateList getItemTextColor() {
        return this.f8214o;
    }

    public int getLabelVisibilityMode() {
        return this.f8208i;
    }

    protected C0168g getMenu() {
        return this.f8203G;
    }

    public int getSelectedItemId() {
        return this.f8210k;
    }

    protected int getSelectedItemPosition() {
        return this.f8211l;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* renamed from: h */
    protected boolean m9943h(int i6, int i7) {
        if (i6 == -1) {
            if (i7 > 3) {
                return true;
            }
        } else if (i6 == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    void m9944k(SparseArray<C1541a> sparseArray) {
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            int keyAt = sparseArray.keyAt(i6);
            if (this.f8221v.indexOfKey(keyAt) < 0) {
                this.f8221v.append(keyAt, sparseArray.get(keyAt));
            }
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(this.f8221v.get(navigationBarItemView.getId()));
            }
        }
    }

    /* renamed from: l */
    void m9945l(int i6) {
        int size = this.f8203G.size();
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = this.f8203G.getItem(i7);
            if (i6 == item.getItemId()) {
                this.f8210k = i6;
                this.f8211l = i7;
                item.setChecked(true);
                return;
            }
        }
    }

    /* renamed from: m */
    public void m9946m() {
        TransitionSet transitionSet;
        C0168g c0168g = this.f8203G;
        if (c0168g == null || this.f8209j == null) {
            return;
        }
        int size = c0168g.size();
        if (size != this.f8209j.length) {
            m9941d();
            return;
        }
        int i6 = this.f8210k;
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = this.f8203G.getItem(i7);
            if (item.isChecked()) {
                this.f8210k = item.getItemId();
                this.f8211l = i7;
            }
        }
        if (i6 != this.f8210k && (transitionSet = this.f8204c) != null) {
            C1227r.m7012a(this, transitionSet);
        }
        boolean m9943h = m9943h(this.f8208i, this.f8203G.m703G().size());
        for (int i8 = 0; i8 < size; i8++) {
            this.f8202F.m9949h(true);
            this.f8209j[i8].setLabelVisibilityMode(this.f8208i);
            this.f8209j[i8].setShifting(m9943h);
            this.f8209j[i8].mo614d((C0170i) this.f8203G.getItem(i8), 0);
            this.f8202F.m9949h(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(1, this.f8203G.m703G().size(), false, 1));
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f8212m = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f8201E = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m9938f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z5) {
        this.f8224y = z5;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z5);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i6) {
        this.f8197A = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i6);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i6) {
        this.f8198B = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i6);
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z5) {
        this.f8200D = z5;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z5);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(C2370m c2370m) {
        this.f8199C = c2370m;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m9938f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i6) {
        this.f8225z = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i6);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f8218s = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i6) {
        this.f8220u = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i6);
            }
        }
    }

    public void setItemIconSize(int i6) {
        this.f8213n = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i6);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setItemOnTouchListener(int i6, View.OnTouchListener onTouchListener) {
        SparseArray<View.OnTouchListener> sparseArray = this.f8207h;
        if (onTouchListener == null) {
            sparseArray.remove(i6);
        } else {
            sparseArray.put(i6, onTouchListener);
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView.getItemData().getItemId() == i6) {
                    navigationBarItemView.setOnTouchListener(onTouchListener);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i6) {
        this.f8223x = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i6);
            }
        }
    }

    public void setItemPaddingTop(int i6) {
        this.f8222w = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i6);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f8219t = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i6) {
        this.f8217r = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i6);
                ColorStateList colorStateList = this.f8214o;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i6) {
        this.f8216q = i6;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i6);
                ColorStateList colorStateList = this.f8214o;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f8214o = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f8209j;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i6) {
        this.f8208i = i6;
    }

    public void setPresenter(NavigationBarPresenter navigationBarPresenter) {
        this.f8202F = navigationBarPresenter;
    }
}
