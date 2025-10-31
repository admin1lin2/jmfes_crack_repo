package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.C0153g;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.C0312m2;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.C1690a0;
import p004a3.C0014d;
import p026d3.C2365h;
import p026d3.C2366i;
import p026d3.C2370m;
import p040f3.C2441a;
import p088m2.C2971e;
import p088m2.C2979m;

/* loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* renamed from: c */
    private final C1735a f8233c;

    /* renamed from: f */
    private final NavigationBarMenuView f8234f;

    /* renamed from: g */
    private final NavigationBarPresenter f8235g;

    /* renamed from: h */
    private MenuInflater f8236h;

    /* renamed from: i */
    private InterfaceC1730c f8237i;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1727a();

        /* renamed from: g */
        Bundle f8238g;

        /* renamed from: com.google.android.material.navigation.NavigationBarView$SavedState$a */
        class C1727a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1727a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m9956m(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: m */
        private void m9956m(Parcel parcel, ClassLoader classLoader) {
            this.f8238g = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeBundle(this.f8238g);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$a */
    class C1728a implements C0168g.a {
        C1728a() {
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: a */
        public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
            NavigationBarView.m9952a(NavigationBarView.this);
            return (NavigationBarView.this.f8237i == null || NavigationBarView.this.f8237i.mo9960a(menuItem)) ? false : true;
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: b */
        public void mo377b(C0168g c0168g) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$b */
    public interface InterfaceC1729b {
    }

    /* renamed from: com.google.android.material.navigation.NavigationBarView$c */
    public interface InterfaceC1730c {
        /* renamed from: a */
        boolean mo9960a(MenuItem menuItem);
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(C2441a.m13271c(context, attributeSet, i6, i7), attributeSet, i6);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f8235g = navigationBarPresenter;
        Context context2 = getContext();
        int[] iArr = C2979m.NavigationBarView;
        int i8 = C2979m.NavigationBarView_itemTextAppearanceInactive;
        int i9 = C2979m.NavigationBarView_itemTextAppearanceActive;
        C0312m2 m9679j = C1690a0.m9679j(context2, attributeSet, iArr, i6, i7, i8, i9);
        C1735a c1735a = new C1735a(context2, getClass(), getMaxItemCount());
        this.f8233c = c1735a;
        NavigationBarMenuView mo8735d = mo8735d(context2);
        this.f8234f = mo8735d;
        navigationBarPresenter.m9948c(mo8735d);
        navigationBarPresenter.m9947a(1);
        mo8735d.setPresenter(navigationBarPresenter);
        c1735a.m723b(navigationBarPresenter);
        navigationBarPresenter.mo634d(getContext(), c1735a);
        int i10 = C2979m.NavigationBarView_itemIconTint;
        mo8735d.setIconTintList(m9679j.m1351s(i10) ? m9679j.m1335c(i10) : mo8735d.m9942e(R.attr.textColorSecondary));
        setItemIconSize(m9679j.m1338f(C2979m.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(C2971e.mtrl_navigation_bar_item_default_icon_size)));
        if (m9679j.m1351s(i8)) {
            setItemTextAppearanceInactive(m9679j.m1346n(i8, 0));
        }
        if (m9679j.m1351s(i9)) {
            setItemTextAppearanceActive(m9679j.m1346n(i9, 0));
        }
        int i11 = C2979m.NavigationBarView_itemTextColor;
        if (m9679j.m1351s(i11)) {
            setItemTextColor(m9679j.m1335c(i11));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            C0664b1.m3646y0(this, m9954c(context2));
        }
        int i12 = C2979m.NavigationBarView_itemPaddingTop;
        if (m9679j.m1351s(i12)) {
            setItemPaddingTop(m9679j.m1338f(i12, 0));
        }
        int i13 = C2979m.NavigationBarView_itemPaddingBottom;
        if (m9679j.m1351s(i13)) {
            setItemPaddingBottom(m9679j.m1338f(i13, 0));
        }
        if (m9679j.m1351s(C2979m.NavigationBarView_elevation)) {
            setElevation(m9679j.m1338f(r12, 0));
        }
        C0537a.m3111o(getBackground().mutate(), C0014d.m103b(context2, m9679j, C2979m.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(m9679j.m1344l(C2979m.NavigationBarView_labelVisibilityMode, -1));
        int m1346n = m9679j.m1346n(C2979m.NavigationBarView_itemBackground, 0);
        if (m1346n != 0) {
            mo8735d.setItemBackgroundRes(m1346n);
        } else {
            setItemRippleColor(C0014d.m103b(context2, m9679j, C2979m.NavigationBarView_itemRippleColor));
        }
        int m1346n2 = m9679j.m1346n(C2979m.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (m1346n2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(m1346n2, C2979m.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(obtainStyledAttributes.getDimensionPixelSize(C2979m.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(obtainStyledAttributes.getDimensionPixelSize(C2979m.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(obtainStyledAttributes.getDimensionPixelOffset(C2979m.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(C0014d.m102a(context2, obtainStyledAttributes, C2979m.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(C2370m.m12816b(context2, obtainStyledAttributes.getResourceId(C2979m.NavigationBarActiveIndicator_shapeAppearance, 0), 0).m12863m());
            obtainStyledAttributes.recycle();
        }
        int i14 = C2979m.NavigationBarView_menu;
        if (m9679j.m1351s(i14)) {
            m9955e(m9679j.m1346n(i14, 0));
        }
        m9679j.m1352w();
        addView(mo8735d);
        c1735a.mo717V(new C1728a());
    }

    /* renamed from: a */
    static /* synthetic */ InterfaceC1729b m9952a(NavigationBarView navigationBarView) {
        navigationBarView.getClass();
        return null;
    }

    /* renamed from: c */
    private C2365h m9954c(Context context) {
        C2365h c2365h = new C2365h();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            c2365h.m12783b0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        c2365h.m12776Q(context);
        return c2365h;
    }

    private MenuInflater getMenuInflater() {
        if (this.f8236h == null) {
            this.f8236h = new C0153g(getContext());
        }
        return this.f8236h;
    }

    /* renamed from: d */
    protected abstract NavigationBarMenuView mo8735d(Context context);

    /* renamed from: e */
    public void m9955e(int i6) {
        this.f8235g.m9949h(true);
        getMenuInflater().inflate(i6, this.f8233c);
        this.f8235g.m9949h(false);
        this.f8235g.mo636g(true);
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f8234f.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f8234f.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f8234f.getItemActiveIndicatorMarginHorizontal();
    }

    public C2370m getItemActiveIndicatorShapeAppearance() {
        return this.f8234f.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f8234f.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f8234f.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f8234f.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f8234f.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f8234f.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f8234f.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f8234f.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f8234f.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f8234f.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f8234f.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f8234f.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f8234f.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f8233c;
    }

    public InterfaceC0175n getMenuView() {
        return this.f8234f;
    }

    public NavigationBarPresenter getPresenter() {
        return this.f8235g;
    }

    public int getSelectedItemId() {
        return this.f8234f.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        this.f8233c.m714S(savedState.f8238g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f8238g = bundle;
        this.f8233c.m716U(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2366i.m12811d(this, f6);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f8234f.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z5) {
        this.f8234f.setItemActiveIndicatorEnabled(z5);
    }

    public void setItemActiveIndicatorHeight(int i6) {
        this.f8234f.setItemActiveIndicatorHeight(i6);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i6) {
        this.f8234f.setItemActiveIndicatorMarginHorizontal(i6);
    }

    public void setItemActiveIndicatorShapeAppearance(C2370m c2370m) {
        this.f8234f.setItemActiveIndicatorShapeAppearance(c2370m);
    }

    public void setItemActiveIndicatorWidth(int i6) {
        this.f8234f.setItemActiveIndicatorWidth(i6);
    }

    public void setItemBackground(Drawable drawable) {
        this.f8234f.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i6) {
        this.f8234f.setItemBackgroundRes(i6);
    }

    public void setItemIconSize(int i6) {
        this.f8234f.setItemIconSize(i6);
    }

    public void setItemIconSizeRes(int i6) {
        setItemIconSize(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f8234f.setIconTintList(colorStateList);
    }

    public void setItemOnTouchListener(int i6, View.OnTouchListener onTouchListener) {
        this.f8234f.setItemOnTouchListener(i6, onTouchListener);
    }

    public void setItemPaddingBottom(int i6) {
        this.f8234f.setItemPaddingBottom(i6);
    }

    public void setItemPaddingTop(int i6) {
        this.f8234f.setItemPaddingTop(i6);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f8234f.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i6) {
        this.f8234f.setItemTextAppearanceActive(i6);
    }

    public void setItemTextAppearanceInactive(int i6) {
        this.f8234f.setItemTextAppearanceInactive(i6);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f8234f.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i6) {
        if (this.f8234f.getLabelVisibilityMode() != i6) {
            this.f8234f.setLabelVisibilityMode(i6);
            this.f8235g.mo636g(false);
        }
    }

    public void setOnItemReselectedListener(InterfaceC1729b interfaceC1729b) {
    }

    public void setOnItemSelectedListener(InterfaceC1730c interfaceC1730c) {
        this.f8237i = interfaceC1730c;
    }

    public void setSelectedItemId(int i6) {
        MenuItem findItem = this.f8233c.findItem(i6);
        if (findItem == null || this.f8233c.m711O(findItem, this.f8235g, 0)) {
            return;
        }
        findItem.setChecked(true);
    }
}
