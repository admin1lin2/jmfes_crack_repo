package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.view.C0153g;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.widget.C0312m2;
import androidx.core.content.C0502a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.C0752r;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.C1693c;
import com.google.android.material.internal.C1709p;
import com.google.android.material.internal.C1710q;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import p004a3.C0014d;
import p014c.C1358a;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2366i;
import p026d3.C2370m;
import p026d3.C2371n;
import p088m2.C2969c;
import p088m2.C2978l;
import p088m2.C2979m;

/* loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* renamed from: x */
    private static final int[] f8240x = {R.attr.state_checked};

    /* renamed from: y */
    private static final int[] f8241y = {-16842910};

    /* renamed from: z */
    private static final int f8242z = C2978l.Widget_Design_NavigationView;

    /* renamed from: l */
    private final C1709p f8243l;

    /* renamed from: m */
    private final C1710q f8244m;

    /* renamed from: n */
    private final int f8245n;

    /* renamed from: o */
    private final int[] f8246o;

    /* renamed from: p */
    private MenuInflater f8247p;

    /* renamed from: q */
    private ViewTreeObserver.OnGlobalLayoutListener f8248q;

    /* renamed from: r */
    private boolean f8249r;

    /* renamed from: s */
    private boolean f8250s;

    /* renamed from: t */
    private int f8251t;

    /* renamed from: u */
    private int f8252u;

    /* renamed from: v */
    private Path f8253v;

    /* renamed from: w */
    private final RectF f8254w;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1731a();

        /* renamed from: g */
        public Bundle f8255g;

        /* renamed from: com.google.android.material.navigation.NavigationView$SavedState$a */
        class C1731a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1731a() {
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
            this.f8255g = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeBundle(this.f8255g);
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$a */
    class C1732a implements C0168g.a {
        C1732a() {
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: a */
        public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
            NavigationView.this.getClass();
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: b */
        public void mo377b(C0168g c0168g) {
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$b */
    class ViewTreeObserverOnGlobalLayoutListenerC1733b implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC1733b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f8246o);
            boolean z5 = true;
            boolean z6 = NavigationView.this.f8246o[1] == 0;
            NavigationView.this.f8244m.m9835C(z6);
            NavigationView navigationView2 = NavigationView.this;
            navigationView2.setDrawTopInsetForeground(z6 && navigationView2.m9972k());
            NavigationView.this.setDrawLeftInsetForeground(NavigationView.this.f8246o[0] == 0 || NavigationView.this.f8246o[0] + NavigationView.this.getWidth() == 0);
            Activity m9781a = C1693c.m9781a(NavigationView.this.getContext());
            if (m9781a != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                m9781a.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                boolean z7 = displayMetrics.heightPixels - NavigationView.this.getHeight() == NavigationView.this.f8246o[1];
                boolean z8 = Color.alpha(m9781a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = NavigationView.this;
                navigationView3.setDrawBottomInsetForeground(z7 && z8 && navigationView3.m9971j());
                if (displayMetrics.widthPixels != NavigationView.this.f8246o[0] && displayMetrics.widthPixels - NavigationView.this.getWidth() != NavigationView.this.f8246o[0]) {
                    z5 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z5);
            }
        }
    }

    /* renamed from: com.google.android.material.navigation.NavigationView$c */
    public interface InterfaceC1734c {
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NavigationView(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigation.NavigationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: d */
    private ColorStateList m9963d(int i6) {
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
        int[] iArr = f8241y;
        return new ColorStateList(new int[][]{iArr, f8240x, FrameLayout.EMPTY_STATE_SET}, new int[]{m12577a.getColorForState(iArr, defaultColor), i7, defaultColor});
    }

    /* renamed from: e */
    private Drawable m9964e(C0312m2 c0312m2) {
        return m9965f(c0312m2, C0014d.m103b(getContext(), c0312m2, C2979m.NavigationView_itemShapeFillColor));
    }

    /* renamed from: f */
    private Drawable m9965f(C0312m2 c0312m2, ColorStateList colorStateList) {
        C2365h c2365h = new C2365h(C2370m.m12816b(getContext(), c0312m2.m1346n(C2979m.NavigationView_itemShapeAppearance, 0), c0312m2.m1346n(C2979m.NavigationView_itemShapeAppearanceOverlay, 0)).m12863m());
        c2365h.m12783b0(colorStateList);
        return new InsetDrawable((Drawable) c2365h, c0312m2.m1338f(C2979m.NavigationView_itemShapeInsetStart, 0), c0312m2.m1338f(C2979m.NavigationView_itemShapeInsetTop, 0), c0312m2.m1338f(C2979m.NavigationView_itemShapeInsetEnd, 0), c0312m2.m1338f(C2979m.NavigationView_itemShapeInsetBottom, 0));
    }

    /* renamed from: g */
    private boolean m9966g(C0312m2 c0312m2) {
        return c0312m2.m1351s(C2979m.NavigationView_itemShapeAppearance) || c0312m2.m1351s(C2979m.NavigationView_itemShapeAppearanceOverlay);
    }

    private MenuInflater getMenuInflater() {
        if (this.f8247p == null) {
            this.f8247p = new C0153g(getContext());
        }
        return this.f8247p;
    }

    /* renamed from: l */
    private void m9967l(int i6, int i7) {
        if (!(getParent() instanceof DrawerLayout) || this.f8252u <= 0 || !(getBackground() instanceof C2365h)) {
            this.f8253v = null;
            this.f8254w.setEmpty();
            return;
        }
        C2365h c2365h = (C2365h) getBackground();
        C2370m.b m12836v = c2365h.m12768E().m12836v();
        if (C0752r.m4035b(this.f8251t, C0664b1.m3557E(this)) == 3) {
            m12836v.m12861I(this.f8252u);
            m12836v.m12875z(this.f8252u);
        } else {
            m12836v.m12857E(this.f8252u);
            m12836v.m12871v(this.f8252u);
        }
        c2365h.setShapeAppearanceModel(m12836v.m12863m());
        if (this.f8253v == null) {
            this.f8253v = new Path();
        }
        this.f8253v.reset();
        this.f8254w.set(0.0f, 0.0f, i6, i7);
        C2371n.m12884k().m12888d(c2365h.m12768E(), c2365h.m12803y(), this.f8254w, this.f8253v);
        invalidate();
    }

    /* renamed from: m */
    private void m9968m() {
        this.f8248q = new ViewTreeObserverOnGlobalLayoutListenerC1733b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f8248q);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* renamed from: a */
    protected void mo9637a(C0708i3 c0708i3) {
        this.f8244m.m9857h(c0708i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f8253v == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f8253v);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public MenuItem getCheckedItem() {
        return this.f8244m.m9858n();
    }

    public int getDividerInsetEnd() {
        return this.f8244m.m9859o();
    }

    public int getDividerInsetStart() {
        return this.f8244m.m9860p();
    }

    public int getHeaderCount() {
        return this.f8244m.m9861q();
    }

    public Drawable getItemBackground() {
        return this.f8244m.m9862r();
    }

    public int getItemHorizontalPadding() {
        return this.f8244m.m9863s();
    }

    public int getItemIconPadding() {
        return this.f8244m.m9864t();
    }

    public ColorStateList getItemIconTintList() {
        return this.f8244m.m9867w();
    }

    public int getItemMaxLines() {
        return this.f8244m.m9865u();
    }

    public ColorStateList getItemTextColor() {
        return this.f8244m.m9866v();
    }

    public int getItemVerticalPadding() {
        return this.f8244m.m9868x();
    }

    public Menu getMenu() {
        return this.f8243l;
    }

    public int getSubheaderInsetEnd() {
        return this.f8244m.m9870z();
    }

    public int getSubheaderInsetStart() {
        return this.f8244m.m9833A();
    }

    /* renamed from: h */
    public View m9969h(int i6) {
        return this.f8244m.m9834B(i6);
    }

    /* renamed from: i */
    public void m9970i(int i6) {
        this.f8244m.m9855W(true);
        getMenuInflater().inflate(i6, this.f8243l);
        this.f8244m.m9855W(false);
        this.f8244m.mo636g(false);
    }

    /* renamed from: j */
    public boolean m9971j() {
        return this.f8250s;
    }

    /* renamed from: k */
    public boolean m9972k() {
        return this.f8249r;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f8248q);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int min;
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                min = this.f8245n;
            }
            super.onMeasure(i6, i7);
        }
        min = Math.min(View.MeasureSpec.getSize(i6), this.f8245n);
        i6 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        this.f8243l.m714S(savedState.f8255g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f8255g = bundle;
        this.f8243l.m716U(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        m9967l(i6, i7);
    }

    public void setBottomInsetScrimEnabled(boolean z5) {
        this.f8250s = z5;
    }

    public void setCheckedItem(int i6) {
        MenuItem findItem = this.f8243l.findItem(i6);
        if (findItem != null) {
            this.f8244m.m9836D((C0170i) findItem);
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem findItem = this.f8243l.findItem(menuItem.getItemId());
        if (findItem == null) {
            throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
        this.f8244m.m9836D((C0170i) findItem);
    }

    public void setDividerInsetEnd(int i6) {
        this.f8244m.m9837E(i6);
    }

    public void setDividerInsetStart(int i6) {
        this.f8244m.m9838F(i6);
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2366i.m12811d(this, f6);
    }

    public void setItemBackground(Drawable drawable) {
        this.f8244m.m9840H(drawable);
    }

    public void setItemBackgroundResource(int i6) {
        setItemBackground(C0502a.m2899d(getContext(), i6));
    }

    public void setItemHorizontalPadding(int i6) {
        this.f8244m.m9842J(i6);
    }

    public void setItemHorizontalPaddingResource(int i6) {
        this.f8244m.m9842J(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconPadding(int i6) {
        this.f8244m.m9843K(i6);
    }

    public void setItemIconPaddingResource(int i6) {
        this.f8244m.m9843K(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconSize(int i6) {
        this.f8244m.m9844L(i6);
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f8244m.m9845M(colorStateList);
    }

    public void setItemMaxLines(int i6) {
        this.f8244m.m9846N(i6);
    }

    public void setItemTextAppearance(int i6) {
        this.f8244m.m9847O(i6);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f8244m.m9848P(colorStateList);
    }

    public void setItemVerticalPadding(int i6) {
        this.f8244m.m9849Q(i6);
    }

    public void setItemVerticalPaddingResource(int i6) {
        this.f8244m.m9849Q(getResources().getDimensionPixelSize(i6));
    }

    public void setNavigationItemSelectedListener(InterfaceC1734c interfaceC1734c) {
    }

    @Override // android.view.View
    public void setOverScrollMode(int i6) {
        super.setOverScrollMode(i6);
        C1710q c1710q = this.f8244m;
        if (c1710q != null) {
            c1710q.m9850R(i6);
        }
    }

    public void setSubheaderInsetEnd(int i6) {
        this.f8244m.m9852T(i6);
    }

    public void setSubheaderInsetStart(int i6) {
        this.f8244m.m9853U(i6);
    }

    public void setTopInsetScrimEnabled(boolean z5) {
        this.f8249r = z5;
    }
}
