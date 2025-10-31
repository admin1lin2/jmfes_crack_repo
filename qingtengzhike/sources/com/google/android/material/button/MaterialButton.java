package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0664b1;
import androidx.core.widget.C0828t;
import androidx.customview.view.AbsSavedState;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p022d.C2348a;
import p026d3.C2366i;
import p026d3.C2370m;
import p026d3.InterfaceC2373p;
import p088m2.C2969c;
import p088m2.C2978l;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC2373p {

    /* renamed from: u */
    private static final int[] f7298u = {R.attr.state_checkable};

    /* renamed from: v */
    private static final int[] f7299v = {R.attr.state_checked};

    /* renamed from: w */
    private static final int f7300w = C2978l.Widget_MaterialComponents_Button;

    /* renamed from: h */
    private final C1584a f7301h;

    /* renamed from: i */
    private final LinkedHashSet<InterfaceC1577a> f7302i;

    /* renamed from: j */
    private InterfaceC1578b f7303j;

    /* renamed from: k */
    private PorterDuff.Mode f7304k;

    /* renamed from: l */
    private ColorStateList f7305l;

    /* renamed from: m */
    private Drawable f7306m;

    /* renamed from: n */
    private int f7307n;

    /* renamed from: o */
    private int f7308o;

    /* renamed from: p */
    private int f7309p;

    /* renamed from: q */
    private int f7310q;

    /* renamed from: r */
    private boolean f7311r;

    /* renamed from: s */
    private boolean f7312s;

    /* renamed from: t */
    private int f7313t;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1576a();

        /* renamed from: g */
        boolean f7314g;

        /* renamed from: com.google.android.material.button.MaterialButton$SavedState$a */
        class C1576a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1576a() {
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
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m8843m(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: m */
        private void m8843m(Parcel parcel) {
            this.f7314g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f7314g ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    public interface InterfaceC1577a {
        /* renamed from: a */
        void m8847a(MaterialButton materialButton, boolean z5);
    }

    /* renamed from: com.google.android.material.button.MaterialButton$b */
    interface InterfaceC1578b {
        /* renamed from: a */
        void mo8848a(MaterialButton materialButton, boolean z5);
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialButton(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r6 = com.google.android.material.button.MaterialButton.f7300w
            android.content.Context r9 = p040f3.C2441a.m13271c(r9, r10, r11, r6)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f7302i = r9
            r9 = 0
            r8.f7311r = r9
            r8.f7312s = r9
            android.content.Context r7 = r8.getContext()
            int[] r2 = p088m2.C2979m.MaterialButton
            int[] r5 = new int[r9]
            r0 = r7
            r1 = r10
            r3 = r11
            r4 = r6
            android.content.res.TypedArray r0 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r1 = p088m2.C2979m.MaterialButton_iconPadding
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f7310q = r1
            int r1 = p088m2.C2979m.MaterialButton_iconTintMode
            r2 = -1
            int r1 = r0.getInt(r1, r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r1 = com.google.android.material.internal.C1698e0.m9807o(r1, r2)
            r8.f7304k = r1
            android.content.Context r1 = r8.getContext()
            int r2 = p088m2.C2979m.MaterialButton_iconTint
            android.content.res.ColorStateList r1 = p004a3.C0014d.m102a(r1, r0, r2)
            r8.f7305l = r1
            android.content.Context r1 = r8.getContext()
            int r2 = p088m2.C2979m.MaterialButton_icon
            android.graphics.drawable.Drawable r1 = p004a3.C0014d.m106e(r1, r0, r2)
            r8.f7306m = r1
            int r1 = p088m2.C2979m.MaterialButton_iconGravity
            r2 = 1
            int r1 = r0.getInteger(r1, r2)
            r8.f7313t = r1
            int r1 = p088m2.C2979m.MaterialButton_iconSize
            int r1 = r0.getDimensionPixelSize(r1, r9)
            r8.f7307n = r1
            d3.m$b r10 = p026d3.C2370m.m12819e(r7, r10, r11, r6)
            d3.m r10 = r10.m12863m()
            com.google.android.material.button.a r11 = new com.google.android.material.button.a
            r11.<init>(r8, r10)
            r8.f7301h = r11
            r11.m8905r(r0)
            r0.recycle()
            int r10 = r8.f7310q
            r8.setCompoundDrawablePadding(r10)
            android.graphics.drawable.Drawable r10 = r8.f7306m
            if (r10 == 0) goto L84
            r9 = 1
        L84:
            r8.m8840h(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: b */
    private boolean m8834b() {
        int i6 = this.f7313t;
        return i6 == 3 || i6 == 4;
    }

    /* renamed from: c */
    private boolean m8835c() {
        int i6 = this.f7313t;
        return i6 == 1 || i6 == 2;
    }

    /* renamed from: d */
    private boolean m8836d() {
        int i6 = this.f7313t;
        return i6 == 16 || i6 == 32;
    }

    /* renamed from: e */
    private boolean m8837e() {
        return C0664b1.m3557E(this) == 1;
    }

    /* renamed from: f */
    private boolean m8838f() {
        C1584a c1584a = this.f7301h;
        return (c1584a == null || c1584a.m8902o()) ? false : true;
    }

    /* renamed from: g */
    private void m8839g() {
        if (m8835c()) {
            C0828t.m4277j(this, this.f7306m, null, null, null);
        } else if (m8834b()) {
            C0828t.m4277j(this, null, null, this.f7306m, null);
        } else if (m8836d()) {
            C0828t.m4277j(this, null, this.f7306m, null, null);
        }
    }

    private String getA11yClassName() {
        return (m8842a() ? CompoundButton.class : Button.class).getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < lineCount; i6++) {
            f6 = Math.max(f6, getLayout().getLineWidth(i6));
        }
        return (int) Math.ceil(f6);
    }

    /* renamed from: h */
    private void m8840h(boolean z5) {
        Drawable drawable = this.f7306m;
        boolean z6 = true;
        if (drawable != null) {
            Drawable mutate = C0537a.m3114r(drawable).mutate();
            this.f7306m = mutate;
            C0537a.m3111o(mutate, this.f7305l);
            PorterDuff.Mode mode = this.f7304k;
            if (mode != null) {
                C0537a.m3112p(this.f7306m, mode);
            }
            int i6 = this.f7307n;
            if (i6 == 0) {
                i6 = this.f7306m.getIntrinsicWidth();
            }
            int i7 = this.f7307n;
            if (i7 == 0) {
                i7 = this.f7306m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f7306m;
            int i8 = this.f7308o;
            int i9 = this.f7309p;
            drawable2.setBounds(i8, i9, i6 + i8, i7 + i9);
            this.f7306m.setVisible(true, z5);
        }
        if (z5) {
            m8839g();
            return;
        }
        Drawable[] m4268a = C0828t.m4268a(this);
        Drawable drawable3 = m4268a[0];
        Drawable drawable4 = m4268a[1];
        Drawable drawable5 = m4268a[2];
        if ((!m8835c() || drawable3 == this.f7306m) && ((!m8834b() || drawable5 == this.f7306m) && (!m8836d() || drawable4 == this.f7306m))) {
            z6 = false;
        }
        if (z6) {
            m8839g();
        }
    }

    /* renamed from: i */
    private void m8841i(int i6, int i7) {
        if (this.f7306m == null || getLayout() == null) {
            return;
        }
        if (!m8835c() && !m8834b()) {
            if (m8836d()) {
                this.f7308o = 0;
                if (this.f7313t == 16) {
                    this.f7309p = 0;
                    m8840h(false);
                    return;
                }
                int i8 = this.f7307n;
                if (i8 == 0) {
                    i8 = this.f7306m.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i7 - getTextHeight()) - getPaddingTop()) - i8) - this.f7310q) - getPaddingBottom()) / 2);
                if (this.f7309p != max) {
                    this.f7309p = max;
                    m8840h(false);
                }
                return;
            }
            return;
        }
        this.f7309p = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i9 = this.f7313t;
        if (i9 == 1 || i9 == 3 || ((i9 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i9 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f7308o = 0;
            m8840h(false);
            return;
        }
        int i10 = this.f7307n;
        if (i10 == 0) {
            i10 = this.f7306m.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i6 - getTextLayoutWidth()) - C0664b1.m3565I(this)) - i10) - this.f7310q) - C0664b1.m3567J(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m8837e() != (this.f7313t == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f7308o != textLayoutWidth) {
            this.f7308o = textLayoutWidth;
            m8840h(false);
        }
    }

    /* renamed from: a */
    public boolean m8842a() {
        C1584a c1584a = this.f7301h;
        return c1584a != null && c1584a.m8903p();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m8838f()) {
            return this.f7301h.m8891b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f7306m;
    }

    public int getIconGravity() {
        return this.f7313t;
    }

    public int getIconPadding() {
        return this.f7310q;
    }

    public int getIconSize() {
        return this.f7307n;
    }

    public ColorStateList getIconTint() {
        return this.f7305l;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f7304k;
    }

    public int getInsetBottom() {
        return this.f7301h.m8892c();
    }

    public int getInsetTop() {
        return this.f7301h.m8893d();
    }

    public ColorStateList getRippleColor() {
        if (m8838f()) {
            return this.f7301h.m8896h();
        }
        return null;
    }

    public C2370m getShapeAppearanceModel() {
        if (m8838f()) {
            return this.f7301h.m8897i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m8838f()) {
            return this.f7301h.m8898j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m8838f()) {
            return this.f7301h.m8899k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m8838f() ? this.f7301h.m8900l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m8838f() ? this.f7301h.m8901m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f7311r;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m8838f()) {
            C2366i.m12813f(this, this.f7301h.m8895f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (m8842a()) {
            View.mergeDrawableStates(onCreateDrawableState, f7298u);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7299v);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m8842a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        C1584a c1584a;
        super.onLayout(z5, i6, i7, i8, i9);
        if (Build.VERSION.SDK_INT == 21 && (c1584a = this.f7301h) != null) {
            c1584a.m8890J(i9 - i7, i8 - i6);
        }
        m8841i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        setChecked(savedState.f7314g);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f7314g = this.f7311r;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        m8841i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f7301h.m8904q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f7306m != null) {
            if (this.f7306m.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        if (m8838f()) {
            this.f7301h.m8906s(i6);
        } else {
            super.setBackgroundColor(i6);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (m8838f()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f7301h.m8907t();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i6) {
        setBackgroundDrawable(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z5) {
        if (m8838f()) {
            this.f7301h.m8908u(z5);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (m8842a() && isEnabled() && this.f7311r != z5) {
            this.f7311r = z5;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m8866m(this, this.f7311r);
            }
            if (this.f7312s) {
                return;
            }
            this.f7312s = true;
            Iterator<InterfaceC1577a> it = this.f7302i.iterator();
            while (it.hasNext()) {
                it.next().m8847a(this, this.f7311r);
            }
            this.f7312s = false;
        }
    }

    public void setCornerRadius(int i6) {
        if (m8838f()) {
            this.f7301h.m8909v(i6);
        }
    }

    public void setCornerRadiusResource(int i6) {
        if (m8838f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        if (m8838f()) {
            this.f7301h.m8895f().m12782a0(f6);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f7306m != drawable) {
            this.f7306m = drawable;
            m8840h(true);
            m8841i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i6) {
        if (this.f7313t != i6) {
            this.f7313t = i6;
            m8841i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i6) {
        if (this.f7310q != i6) {
            this.f7310q = i6;
            setCompoundDrawablePadding(i6);
        }
    }

    public void setIconResource(int i6) {
        setIcon(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    public void setIconSize(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f7307n != i6) {
            this.f7307n = i6;
            m8840h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f7305l != colorStateList) {
            this.f7305l = colorStateList;
            m8840h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f7304k != mode) {
            this.f7304k = mode;
            m8840h(false);
        }
    }

    public void setIconTintResource(int i6) {
        setIconTint(C2348a.m12577a(getContext(), i6));
    }

    public void setInsetBottom(int i6) {
        this.f7301h.m8910w(i6);
    }

    public void setInsetTop(int i6) {
        this.f7301h.m8911x(i6);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(InterfaceC1578b interfaceC1578b) {
        this.f7303j = interfaceC1578b;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        InterfaceC1578b interfaceC1578b = this.f7303j;
        if (interfaceC1578b != null) {
            interfaceC1578b.mo8848a(this, z5);
        }
        super.setPressed(z5);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m8838f()) {
            this.f7301h.m8912y(colorStateList);
        }
    }

    public void setRippleColorResource(int i6) {
        if (m8838f()) {
            setRippleColor(C2348a.m12577a(getContext(), i6));
        }
    }

    @Override // p026d3.InterfaceC2373p
    public void setShapeAppearanceModel(C2370m c2370m) {
        if (!m8838f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f7301h.m8913z(c2370m);
    }

    void setShouldDrawSurfaceColorStroke(boolean z5) {
        if (m8838f()) {
            this.f7301h.m8884A(z5);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m8838f()) {
            this.f7301h.m8885B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i6) {
        if (m8838f()) {
            setStrokeColor(C2348a.m12577a(getContext(), i6));
        }
    }

    public void setStrokeWidth(int i6) {
        if (m8838f()) {
            this.f7301h.m8886C(i6);
        }
    }

    public void setStrokeWidthResource(int i6) {
        if (m8838f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m8838f()) {
            this.f7301h.m8887D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m8838f()) {
            this.f7301h.m8888E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i6) {
        super.setTextAlignment(i6);
        m8841i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z5) {
        this.f7301h.m8889F(z5);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f7311r);
    }
}
