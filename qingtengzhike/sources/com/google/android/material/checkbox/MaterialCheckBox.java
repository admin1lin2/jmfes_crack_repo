package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.C0312m2;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.widget.C0807d;
import androidx.vectordrawable.graphics.drawable.AbstractC1237b;
import androidx.vectordrawable.graphics.drawable.C1240e;
import com.google.android.material.internal.C1698e0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p022d.C2348a;
import p088m2.C2969c;
import p088m2.C2973g;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p128s2.C3322a;
import p140u2.C3380d;

/* loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: C */
    private static final int f7393C = C2978l.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* renamed from: D */
    private static final int[] f7394D = {C2969c.state_indeterminate};

    /* renamed from: E */
    private static final int[] f7395E;

    /* renamed from: F */
    private static final int[][] f7396F;

    /* renamed from: G */
    @SuppressLint({"DiscouragedApi"})
    private static final int f7397G;

    /* renamed from: A */
    private final C1240e f7398A;

    /* renamed from: B */
    private final AbstractC1237b f7399B;

    /* renamed from: i */
    private final LinkedHashSet<InterfaceC1592c> f7400i;

    /* renamed from: j */
    private final LinkedHashSet<InterfaceC1591b> f7401j;

    /* renamed from: k */
    private ColorStateList f7402k;

    /* renamed from: l */
    private boolean f7403l;

    /* renamed from: m */
    private boolean f7404m;

    /* renamed from: n */
    private boolean f7405n;

    /* renamed from: o */
    private CharSequence f7406o;

    /* renamed from: p */
    private Drawable f7407p;

    /* renamed from: q */
    private Drawable f7408q;

    /* renamed from: r */
    private boolean f7409r;

    /* renamed from: s */
    ColorStateList f7410s;

    /* renamed from: t */
    ColorStateList f7411t;

    /* renamed from: u */
    private PorterDuff.Mode f7412u;

    /* renamed from: v */
    private int f7413v;

    /* renamed from: w */
    private int[] f7414w;

    /* renamed from: x */
    private boolean f7415x;

    /* renamed from: y */
    private CharSequence f7416y;

    /* renamed from: z */
    private CompoundButton.OnCheckedChangeListener f7417z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1589a();

        /* renamed from: c */
        int f7418c;

        /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$SavedState$a */
        class C1589a implements Parcelable.Creator<SavedState> {
            C1589a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f7418c = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        /* synthetic */ SavedState(Parcel parcel, C1590a c1590a) {
            this(parcel);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: f */
        private String m8992f() {
            int i6 = this.f7418c;
            return i6 != 1 ? i6 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m8992f() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Integer.valueOf(this.f7418c));
        }
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$a */
    class C1590a extends AbstractC1237b {
        C1590a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1237b
        /* renamed from: b */
        public void mo7029b(Drawable drawable) {
            super.mo7029b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f7410s;
            if (colorStateList != null) {
                C0537a.m3111o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.AbstractC1237b
        /* renamed from: c */
        public void mo7030c(Drawable drawable) {
            super.mo7030c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f7410s;
            if (colorStateList != null) {
                C0537a.m3110n(drawable, colorStateList.getColorForState(materialCheckBox.f7414w, MaterialCheckBox.this.f7410s.getDefaultColor()));
            }
        }
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$b */
    public interface InterfaceC1591b {
        /* renamed from: a */
        void m8995a(MaterialCheckBox materialCheckBox, int i6);
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$c */
    public interface InterfaceC1592c {
        /* renamed from: a */
        void m8996a(MaterialCheckBox materialCheckBox, boolean z5);
    }

    static {
        int i6 = C2969c.state_error;
        f7395E = new int[]{i6};
        f7396F = new int[][]{new int[]{R.attr.state_enabled, i6}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f7397G = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.checkboxStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public MaterialCheckBox(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r4 = com.google.android.material.checkbox.MaterialCheckBox.f7393C
            android.content.Context r9 = p040f3.C2441a.m13271c(r9, r10, r11, r4)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f7400i = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f7401j = r9
            android.content.Context r9 = r8.getContext()
            int r0 = p088m2.C2972f.mtrl_checkbox_button_checked_unchecked
            androidx.vectordrawable.graphics.drawable.e r9 = androidx.vectordrawable.graphics.drawable.C1240e.m7033a(r9, r0)
            r8.f7398A = r9
            com.google.android.material.checkbox.MaterialCheckBox$a r9 = new com.google.android.material.checkbox.MaterialCheckBox$a
            r9.<init>()
            r8.f7399B = r9
            android.content.Context r9 = r8.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.widget.C0807d.m4217a(r8)
            r8.f7407p = r0
            android.content.res.ColorStateList r0 = r8.getSuperButtonTintList()
            r8.f7410s = r0
            r6 = 0
            r8.setSupportButtonTintList(r6)
            int[] r2 = p088m2.C2979m.MaterialCheckBox
            r7 = 0
            int[] r5 = new int[r7]
            r0 = r9
            r1 = r10
            r3 = r11
            androidx.appcompat.widget.m2 r10 = com.google.android.material.internal.C1690a0.m9679j(r0, r1, r2, r3, r4, r5)
            int r11 = p088m2.C2979m.MaterialCheckBox_buttonIcon
            android.graphics.drawable.Drawable r11 = r10.m1339g(r11)
            r8.f7408q = r11
            android.graphics.drawable.Drawable r11 = r8.f7407p
            r0 = 1
            if (r11 == 0) goto L7c
            boolean r11 = com.google.android.material.internal.C1690a0.m9676g(r9)
            if (r11 == 0) goto L7c
            boolean r11 = r8.m8985c(r10)
            if (r11 == 0) goto L7c
            super.setButtonDrawable(r6)
            int r11 = p088m2.C2972f.mtrl_checkbox_button
            android.graphics.drawable.Drawable r11 = p022d.C2348a.m12578b(r9, r11)
            r8.f7407p = r11
            r8.f7409r = r0
            android.graphics.drawable.Drawable r11 = r8.f7408q
            if (r11 != 0) goto L7c
            int r11 = p088m2.C2972f.mtrl_checkbox_button_icon
            android.graphics.drawable.Drawable r11 = p022d.C2348a.m12578b(r9, r11)
            r8.f7408q = r11
        L7c:
            int r11 = p088m2.C2979m.MaterialCheckBox_buttonIconTint
            android.content.res.ColorStateList r9 = p004a3.C0014d.m103b(r9, r10, r11)
            r8.f7411t = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_buttonIconTintMode
            r11 = -1
            int r9 = r10.m1343k(r9, r11)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.C1698e0.m9807o(r9, r11)
            r8.f7412u = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_useMaterialThemeColors
            boolean r9 = r10.m1333a(r9, r7)
            r8.f7403l = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_centerIfNoTextEnabled
            boolean r9 = r10.m1333a(r9, r0)
            r8.f7404m = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_errorShown
            boolean r9 = r10.m1333a(r9, r7)
            r8.f7405n = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_errorAccessibilityLabel
            java.lang.CharSequence r9 = r10.m1348p(r9)
            r8.f7406o = r9
            int r9 = p088m2.C2979m.MaterialCheckBox_checkedState
            boolean r11 = r10.m1351s(r9)
            if (r11 == 0) goto Lc2
            int r9 = r10.m1343k(r9, r7)
            r8.setCheckedState(r9)
        Lc2:
            r10.m1352w()
            r8.m8986e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: c */
    private boolean m8985c(C0312m2 c0312m2) {
        return c0312m2.m1346n(C2979m.MaterialCheckBox_android_button, 0) == f7397G && c0312m2.m1346n(C2979m.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* renamed from: e */
    private void m8986e() {
        this.f7407p = C3380d.m16898c(this.f7407p, this.f7410s, C0807d.m4219c(this));
        this.f7408q = C3380d.m16898c(this.f7408q, this.f7411t, this.f7412u);
        m8988g();
        m8989h();
        super.setButtonDrawable(C3380d.m16896a(this.f7407p, this.f7408q));
        refreshDrawableState();
    }

    /* renamed from: f */
    private void m8987f() {
        if (Build.VERSION.SDK_INT < 30 || this.f7416y != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* renamed from: g */
    private void m8988g() {
        C1240e c1240e;
        if (this.f7409r) {
            C1240e c1240e2 = this.f7398A;
            if (c1240e2 != null) {
                c1240e2.m7040g(this.f7399B);
                this.f7398A.m7039c(this.f7399B);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f7407p;
                if (!(drawable instanceof AnimatedStateListDrawable) || (c1240e = this.f7398A) == null) {
                    return;
                }
                int i6 = C2973g.checked;
                int i7 = C2973g.unchecked;
                ((AnimatedStateListDrawable) drawable).addTransition(i6, i7, c1240e, false);
                ((AnimatedStateListDrawable) this.f7407p).addTransition(C2973g.indeterminate, i7, this.f7398A, false);
            }
        }
    }

    private String getButtonStateDescription() {
        Resources resources;
        int i6;
        int i7 = this.f7413v;
        if (i7 == 1) {
            resources = getResources();
            i6 = C2977k.mtrl_checkbox_state_description_checked;
        } else if (i7 == 0) {
            resources = getResources();
            i6 = C2977k.mtrl_checkbox_state_description_unchecked;
        } else {
            resources = getResources();
            i6 = C2977k.mtrl_checkbox_state_description_indeterminate;
        }
        return resources.getString(i6);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f7402k == null) {
            int[][] iArr = f7396F;
            int[] iArr2 = new int[iArr.length];
            int m16669d = C3322a.m16669d(this, C2969c.colorControlActivated);
            int m16669d2 = C3322a.m16669d(this, C2969c.colorError);
            int m16669d3 = C3322a.m16669d(this, C2969c.colorSurface);
            int m16669d4 = C3322a.m16669d(this, C2969c.colorOnSurface);
            iArr2[0] = C3322a.m16675j(m16669d3, m16669d2, 1.0f);
            iArr2[1] = C3322a.m16675j(m16669d3, m16669d, 1.0f);
            iArr2[2] = C3322a.m16675j(m16669d3, m16669d4, 0.54f);
            iArr2[3] = C3322a.m16675j(m16669d3, m16669d4, 0.38f);
            iArr2[4] = C3322a.m16675j(m16669d3, m16669d4, 0.38f);
            this.f7402k = new ColorStateList(iArr, iArr2);
        }
        return this.f7402k;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f7410s;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: h */
    private void m8989h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f7407p;
        if (drawable != null && (colorStateList2 = this.f7410s) != null) {
            C0537a.m3111o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f7408q;
        if (drawable2 == null || (colorStateList = this.f7411t) == null) {
            return;
        }
        C0537a.m3111o(drawable2, colorStateList);
    }

    /* renamed from: i */
    private void m8990i() {
    }

    /* renamed from: d */
    public boolean m8991d() {
        return this.f7405n;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f7407p;
    }

    public Drawable getButtonIconDrawable() {
        return this.f7408q;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f7411t;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f7412u;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f7410s;
    }

    public int getCheckedState() {
        return this.f7413v;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f7406o;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f7413v == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7403l && this.f7410s == null && this.f7411t == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f7394D);
        }
        if (m8991d()) {
            View.mergeDrawableStates(onCreateDrawableState, f7395E);
        }
        this.f7414w = C3380d.m16900e(onCreateDrawableState);
        m8990i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable m4217a;
        if (!this.f7404m || !TextUtils.isEmpty(getText()) || (m4217a = C0807d.m4217a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - m4217a.getIntrinsicWidth()) / 2) * (C1698e0.m9806n(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = m4217a.getBounds();
            C0537a.m3108l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m8991d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f7406o));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f7418c);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f7418c = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i6) {
        setButtonDrawable(C2348a.m12578b(getContext(), i6));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f7407p = drawable;
        this.f7409r = false;
        m8986e();
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f7408q = drawable;
        m8986e();
    }

    public void setButtonIconDrawableResource(int i6) {
        setButtonIconDrawable(C2348a.m12578b(getContext(), i6));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f7411t == colorStateList) {
            return;
        }
        this.f7411t = colorStateList;
        m8986e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f7412u == mode) {
            return;
        }
        this.f7412u = mode;
        m8986e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f7410s == colorStateList) {
            return;
        }
        this.f7410s = colorStateList;
        m8986e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m8986e();
    }

    public void setCenterIfNoTextEnabled(boolean z5) {
        this.f7404m = z5;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        setCheckedState(z5 ? 1 : 0);
    }

    public void setCheckedState(int i6) {
        Object systemService;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f7413v != i6) {
            this.f7413v = i6;
            super.setChecked(i6 == 1);
            refreshDrawableState();
            m8987f();
            if (this.f7415x) {
                return;
            }
            this.f7415x = true;
            LinkedHashSet<InterfaceC1591b> linkedHashSet = this.f7401j;
            if (linkedHashSet != null) {
                Iterator<InterfaceC1591b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().m8995a(this, this.f7413v);
                }
            }
            if (this.f7413v != 2 && (onCheckedChangeListener = this.f7417z) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = getContext().getSystemService((Class<Object>) AutofillManager.class);
                AutofillManager autofillManager = (AutofillManager) systemService;
                if (autofillManager != null) {
                    autofillManager.notifyValueChanged(this);
                }
            }
            this.f7415x = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        m8990i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f7406o = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i6) {
        setErrorAccessibilityLabel(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setErrorShown(boolean z5) {
        if (this.f7405n == z5) {
            return;
        }
        this.f7405n = z5;
        refreshDrawableState();
        Iterator<InterfaceC1592c> it = this.f7400i.iterator();
        while (it.hasNext()) {
            it.next().m8996a(this, this.f7405n);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f7417z = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f7416y = charSequence;
        if (charSequence == null) {
            m8987f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f7403l = z5;
        C0807d.m4220d(this, z5 ? getMaterialThemeColorsTintList() : null);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }
}
