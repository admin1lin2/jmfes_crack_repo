package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0328q2;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC0175n.a, View.OnClickListener, ActionMenuView.InterfaceC0194a {

    /* renamed from: k */
    C0170i f621k;

    /* renamed from: l */
    private CharSequence f622l;

    /* renamed from: m */
    private Drawable f623m;

    /* renamed from: n */
    C0168g.b f624n;

    /* renamed from: o */
    private AbstractViewOnTouchListenerC0343u1 f625o;

    /* renamed from: p */
    AbstractC0161b f626p;

    /* renamed from: q */
    private boolean f627q;

    /* renamed from: r */
    private boolean f628r;

    /* renamed from: s */
    private int f629s;

    /* renamed from: t */
    private int f630t;

    /* renamed from: u */
    private int f631u;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    private class C0160a extends AbstractViewOnTouchListenerC0343u1 {
        public C0160a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: b */
        public InterfaceC0177p mo616b() {
            AbstractC0161b abstractC0161b = ActionMenuItemView.this.f626p;
            if (abstractC0161b != null) {
                return abstractC0161b.mo618a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
        /* renamed from: c */
        protected boolean mo617c() {
            InterfaceC0177p mo616b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0168g.b bVar = actionMenuItemView.f624n;
            return bVar != null && bVar.mo619a(actionMenuItemView.f621k) && (mo616b = mo616b()) != null && mo616b.mo661c();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    public static abstract class AbstractC0161b {
        /* renamed from: a */
        public abstract InterfaceC0177p mo618a();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Resources resources = context.getResources();
        this.f627q = m609g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.ActionMenuItemView, i6, 0);
        this.f629s = obtainStyledAttributes.getDimensionPixelSize(C1367j.ActionMenuItemView_android_minWidth, 0);
        obtainStyledAttributes.recycle();
        this.f631u = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f630t = -1;
        setSaveEnabled(false);
    }

    /* renamed from: g */
    private boolean m609g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        return i6 >= 480 || (i6 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    /* renamed from: h */
    private void m610h() {
        boolean z5 = true;
        boolean z6 = !TextUtils.isEmpty(this.f622l);
        if (this.f623m != null && (!this.f621k.m753B() || (!this.f627q && !this.f628r))) {
            z5 = false;
        }
        boolean z7 = z6 & z5;
        setText(z7 ? this.f622l : null);
        CharSequence contentDescription = this.f621k.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z7 ? null : this.f621k.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.f621k.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C0328q2.m1423a(this, z7 ? null : this.f621k.getTitle());
        } else {
            C0328q2.m1423a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0194a
    /* renamed from: a */
    public boolean mo611a() {
        return m615f();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0194a
    /* renamed from: b */
    public boolean mo612b() {
        return m615f() && this.f621k.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: c */
    public boolean mo613c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    /* renamed from: d */
    public void mo614d(C0170i c0170i, int i6) {
        this.f621k = c0170i;
        setIcon(c0170i.getIcon());
        setTitle(c0170i.m758i(this));
        setId(c0170i.getItemId());
        setVisibility(c0170i.isVisible() ? 0 : 8);
        setEnabled(c0170i.isEnabled());
        if (c0170i.hasSubMenu() && this.f625o == null) {
            this.f625o = new C0160a();
        }
    }

    /* renamed from: f */
    public boolean m615f() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n.a
    public C0170i getItemData() {
        return this.f621k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0168g.b bVar = this.f624n;
        if (bVar != null) {
            bVar.mo619a(this.f621k);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f627q = m609g();
        m610h();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean m615f = m615f();
        if (m615f && (i8 = this.f630t) >= 0) {
            super.setPadding(i8, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f629s) : this.f629s;
        if (mode != 1073741824 && this.f629s > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i7);
        }
        if (m615f || this.f623m == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f623m.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0343u1 abstractViewOnTouchListenerC0343u1;
        if (this.f621k.hasSubMenu() && (abstractViewOnTouchListenerC0343u1 = this.f625o) != null && abstractViewOnTouchListenerC0343u1.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setExpandedFormat(boolean z5) {
        if (this.f628r != z5) {
            this.f628r = z5;
            C0170i c0170i = this.f621k;
            if (c0170i != null) {
                c0170i.m754c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f623m = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f631u;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (intrinsicHeight * (i6 / intrinsicWidth));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (intrinsicWidth * (i6 / intrinsicHeight));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, null, null, null);
        m610h();
    }

    public void setItemInvoker(C0168g.b bVar) {
        this.f624n = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        this.f630t = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(AbstractC0161b abstractC0161b) {
        this.f626p = abstractC0161b;
    }

    public void setShortcut(boolean z5, char c6) {
    }

    public void setTitle(CharSequence charSequence) {
        this.f622l = charSequence;
        m610h();
    }
}
