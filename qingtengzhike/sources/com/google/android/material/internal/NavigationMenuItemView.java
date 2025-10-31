package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.C0328q2;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.res.C0517h;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.widget.C0828t;
import p014c.C1358a;
import p088m2.C2971e;
import p088m2.C2972f;
import p088m2.C2973g;
import p088m2.C2975i;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements InterfaceC0175n.a {

    /* renamed from: J */
    private static final int[] f7937J = {R.attr.state_checked};

    /* renamed from: A */
    private boolean f7938A;

    /* renamed from: B */
    boolean f7939B;

    /* renamed from: C */
    private final CheckedTextView f7940C;

    /* renamed from: D */
    private FrameLayout f7941D;

    /* renamed from: E */
    private C0170i f7942E;

    /* renamed from: F */
    private ColorStateList f7943F;

    /* renamed from: G */
    private boolean f7944G;

    /* renamed from: H */
    private Drawable f7945H;

    /* renamed from: I */
    private final C0623a f7946I;

    /* renamed from: z */
    private int f7947z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    class C1684a extends C0623a {
        C1684a() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3451a0(NavigationMenuItemView.this.f7939B);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        C1684a c1684a = new C1684a();
        this.f7946I = c1684a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C2975i.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C2971e.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C2973g.design_menu_item_text);
        this.f7940C = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C0664b1.m3638u0(checkedTextView, c1684a);
    }

    /* renamed from: A */
    private StateListDrawable m9626A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C1358a.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f7937J, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* renamed from: C */
    private boolean m9627C() {
        return this.f7942E.getTitle() == null && this.f7942E.getIcon() == null && this.f7942E.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f7941D == null) {
                this.f7941D = (FrameLayout) ((ViewStub) findViewById(C2973g.design_menu_item_action_area_stub)).inflate();
            }
            this.f7941D.removeAllViews();
            this.f7941D.addView(view);
        }
    }

    /* renamed from: z */
    private void m9628z() {
        LinearLayoutCompat.LayoutParams layoutParams;
        int i6;
        if (m9627C()) {
            this.f7940C.setVisibility(8);
            FrameLayout frameLayout = this.f7941D;
            if (frameLayout == null) {
                return;
            }
            layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
            i6 = -1;
        } else {
            this.f7940C.setVisibility(0);
            FrameLayout frameLayout2 = this.f7941D;
            if (frameLayout2 == null) {
                return;
            }
            layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            i6 = -2;
        }
        ((LinearLayout.LayoutParams) layoutParams).width = i6;
        this.f7941D.setLayoutParams(layoutParams);
    }

    /* renamed from: B */
    public void m9629B() {
        FrameLayout frameLayout = this.f7941D;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f7940C.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: c */
    public boolean mo613c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: d */
    public void mo614d(C0170i c0170i, int i6) {
        this.f7942E = c0170i;
        if (c0170i.getItemId() > 0) {
            setId(c0170i.getItemId());
        }
        setVisibility(c0170i.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C0664b1.m3646y0(this, m9626A());
        }
        setCheckable(c0170i.isCheckable());
        setChecked(c0170i.isChecked());
        setEnabled(c0170i.isEnabled());
        setTitle(c0170i.getTitle());
        setIcon(c0170i.getIcon());
        setActionView(c0170i.getActionView());
        setContentDescription(c0170i.getContentDescription());
        C0328q2.m1423a(this, c0170i.getTooltipText());
        m9628z();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    public C0170i getItemData() {
        return this.f7942E;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        C0170i c0170i = this.f7942E;
        if (c0170i != null && c0170i.isCheckable() && this.f7942E.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7937J);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
        if (this.f7939B != z5) {
            this.f7939B = z5;
            this.f7946I.mo3375l(this.f7940C, 2048);
        }
    }

    public void setChecked(boolean z5) {
        refreshDrawableState();
        this.f7940C.setChecked(z5);
        CheckedTextView checkedTextView = this.f7940C;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z5 ? 1 : 0);
    }

    public void setHorizontalPadding(int i6) {
        setPadding(i6, getPaddingTop(), i6, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f7944G) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C0537a.m3114r(drawable).mutate();
                C0537a.m3111o(drawable, this.f7943F);
            }
            int i6 = this.f7947z;
            drawable.setBounds(0, 0, i6, i6);
        } else if (this.f7938A) {
            if (this.f7945H == null) {
                Drawable m2999e = C0517h.m2999e(getResources(), C2972f.navigation_empty_icon, getContext().getTheme());
                this.f7945H = m2999e;
                if (m2999e != null) {
                    int i7 = this.f7947z;
                    m2999e.setBounds(0, 0, i7, i7);
                }
            }
            drawable = this.f7945H;
        }
        C0828t.m4277j(this.f7940C, drawable, null, null, null);
    }

    public void setIconPadding(int i6) {
        this.f7940C.setCompoundDrawablePadding(i6);
    }

    public void setIconSize(int i6) {
        this.f7947z = i6;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f7943F = colorStateList;
        this.f7944G = colorStateList != null;
        C0170i c0170i = this.f7942E;
        if (c0170i != null) {
            setIcon(c0170i.getIcon());
        }
    }

    public void setMaxLines(int i6) {
        this.f7940C.setMaxLines(i6);
    }

    public void setNeedsEmptyIcon(boolean z5) {
        this.f7938A = z5;
    }

    public void setShortcut(boolean z5, char c6) {
    }

    public void setTextAppearance(int i6) {
        C0828t.m4282o(this.f7940C, i6);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f7940C.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f7940C.setText(charSequence);
    }
}
