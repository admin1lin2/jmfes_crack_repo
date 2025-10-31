package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.AbstractC0148b;
import androidx.core.view.C0664b1;
import androidx.core.view.C0672c3;
import p014c.C1358a;
import p014c.C1363f;
import p014c.C1364g;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbstractC0261a {

    /* renamed from: m */
    private CharSequence f866m;

    /* renamed from: n */
    private CharSequence f867n;

    /* renamed from: o */
    private View f868o;

    /* renamed from: p */
    private View f869p;

    /* renamed from: q */
    private View f870q;

    /* renamed from: r */
    private LinearLayout f871r;

    /* renamed from: s */
    private TextView f872s;

    /* renamed from: t */
    private TextView f873t;

    /* renamed from: u */
    private int f874u;

    /* renamed from: v */
    private int f875v;

    /* renamed from: w */
    private boolean f876w;

    /* renamed from: x */
    private int f877x;

    /* renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    class ViewOnClickListenerC0182a implements View.OnClickListener {

        /* renamed from: c */
        final /* synthetic */ AbstractC0148b f878c;

        ViewOnClickListenerC0182a(AbstractC0148b abstractC0148b) {
            this.f878c = abstractC0148b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f878c.mo544c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, C1367j.ActionMode, i6, 0);
        C0664b1.m3646y0(this, m1332v.m1339g(C1367j.ActionMode_background));
        this.f874u = m1332v.m1346n(C1367j.ActionMode_titleTextStyle, 0);
        this.f875v = m1332v.m1346n(C1367j.ActionMode_subtitleTextStyle, 0);
        this.f1348i = m1332v.m1345m(C1367j.ActionMode_height, 0);
        this.f877x = m1332v.m1346n(C1367j.ActionMode_closeItemLayout, C1364g.abc_action_mode_close_item_material);
        m1332v.m1352w();
    }

    /* renamed from: i */
    private void m811i() {
        if (this.f871r == null) {
            LayoutInflater.from(getContext()).inflate(C1364g.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f871r = linearLayout;
            this.f872s = (TextView) linearLayout.findViewById(C1363f.action_bar_title);
            this.f873t = (TextView) this.f871r.findViewById(C1363f.action_bar_subtitle);
            if (this.f874u != 0) {
                this.f872s.setTextAppearance(getContext(), this.f874u);
            }
            if (this.f875v != 0) {
                this.f873t.setTextAppearance(getContext(), this.f875v);
            }
        }
        this.f872s.setText(this.f866m);
        this.f873t.setText(this.f867n);
        boolean z5 = !TextUtils.isEmpty(this.f866m);
        boolean z6 = !TextUtils.isEmpty(this.f867n);
        int i6 = 0;
        this.f873t.setVisibility(z6 ? 0 : 8);
        LinearLayout linearLayout2 = this.f871r;
        if (!z5 && !z6) {
            i6 = 8;
        }
        linearLayout2.setVisibility(i6);
        if (this.f871r.getParent() == null) {
            addView(this.f871r);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0261a
    /* renamed from: f */
    public /* bridge */ /* synthetic */ C0672c3 mo812f(int i6, long j6) {
        return super.mo812f(i6, j6);
    }

    /* renamed from: g */
    public void m813g() {
        if (this.f868o == null) {
            m816k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC0261a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC0261a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f867n;
    }

    public CharSequence getTitle() {
        return this.f866m;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m814h(androidx.appcompat.view.AbstractC0148b r4) {
        /*
            r3 = this;
            android.view.View r0 = r3.f868o
            if (r0 != 0) goto L19
            android.content.Context r0 = r3.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r3.f877x
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r3, r2)
            r3.f868o = r0
        L15:
            r3.addView(r0)
            goto L22
        L19:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L22
            android.view.View r0 = r3.f868o
            goto L15
        L22:
            android.view.View r0 = r3.f868o
            int r1 = p014c.C1363f.action_mode_close_button
            android.view.View r0 = r0.findViewById(r1)
            r3.f869p = r0
            androidx.appcompat.widget.ActionBarContextView$a r1 = new androidx.appcompat.widget.ActionBarContextView$a
            r1.<init>(r4)
            r0.setOnClickListener(r1)
            android.view.Menu r4 = r4.mo546e()
            androidx.appcompat.view.menu.g r4 = (androidx.appcompat.view.menu.C0168g) r4
            androidx.appcompat.widget.ActionMenuPresenter r0 = r3.f1347h
            if (r0 == 0) goto L41
            r0.m852B()
        L41:
            androidx.appcompat.widget.ActionMenuPresenter r0 = new androidx.appcompat.widget.ActionMenuPresenter
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r3.f1347h = r0
            r1 = 1
            r0.m862M(r1)
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r2 = -1
            r0.<init>(r1, r2)
            androidx.appcompat.widget.ActionMenuPresenter r1 = r3.f1347h
            android.content.Context r2 = r3.f1345f
            r4.m725c(r1, r2)
            androidx.appcompat.widget.ActionMenuPresenter r4 = r3.f1347h
            androidx.appcompat.view.menu.n r4 = r4.mo645r(r3)
            androidx.appcompat.widget.ActionMenuView r4 = (androidx.appcompat.widget.ActionMenuView) r4
            r3.f1346g = r4
            r1 = 0
            androidx.core.view.C0664b1.m3646y0(r4, r1)
            androidx.appcompat.widget.ActionMenuView r4 = r3.f1346g
            r3.addView(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContextView.m814h(androidx.appcompat.view.b):void");
    }

    /* renamed from: j */
    public boolean m815j() {
        return this.f876w;
    }

    /* renamed from: k */
    public void m816k() {
        removeAllViews();
        this.f870q = null;
        this.f1346g = null;
        this.f1347h = null;
        View view = this.f869p;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* renamed from: l */
    public boolean m817l() {
        ActionMenuPresenter actionMenuPresenter = this.f1347h;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m863N();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f1347h;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m854E();
            this.f1347h.m855F();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0261a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean m1512b = C0352w2.m1512b(this);
        int paddingRight = m1512b ? (i8 - i6) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f868o;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f868o.getLayoutParams();
            int i10 = m1512b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i11 = m1512b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int m1123d = AbstractC0261a.m1123d(paddingRight, i10, m1512b);
            paddingRight = AbstractC0261a.m1123d(m1123d + m1125e(this.f868o, m1123d, paddingTop, paddingTop2, m1512b), i11, m1512b);
        }
        int i12 = paddingRight;
        LinearLayout linearLayout = this.f871r;
        if (linearLayout != null && this.f870q == null && linearLayout.getVisibility() != 8) {
            i12 += m1125e(this.f871r, i12, paddingTop, paddingTop2, m1512b);
        }
        int i13 = i12;
        View view2 = this.f870q;
        if (view2 != null) {
            m1125e(view2, i13, paddingTop, paddingTop2, m1512b);
        }
        int paddingLeft = m1512b ? getPaddingLeft() : (i8 - i6) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1346g;
        if (actionMenuView != null) {
            m1125e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !m1512b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i7) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i6);
        int i8 = this.f1348i;
        if (i8 <= 0) {
            i8 = View.MeasureSpec.getSize(i7);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i9 = i8 - paddingTop;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE);
        View view = this.f868o;
        if (view != null) {
            int m1124c = m1124c(view, paddingLeft, makeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f868o.getLayoutParams();
            paddingLeft = m1124c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1346g;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m1124c(this.f1346g, paddingLeft, makeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f871r;
        if (linearLayout != null && this.f870q == null) {
            if (this.f876w) {
                this.f871r.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f871r.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.f871r.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = m1124c(linearLayout, paddingLeft, makeMeasureSpec, 0);
            }
        }
        View view2 = this.f870q;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i10 = layoutParams.width;
            int i11 = i10 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i10 >= 0) {
                paddingLeft = Math.min(i10, paddingLeft);
            }
            int i12 = layoutParams.height;
            int i13 = i12 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i12 >= 0) {
                i9 = Math.min(i12, i9);
            }
            this.f870q.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i11), View.MeasureSpec.makeMeasureSpec(i9, i13));
        }
        if (this.f1348i > 0) {
            setMeasuredDimension(size, i8);
            return;
        }
        int childCount = getChildCount();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            int measuredHeight = getChildAt(i15).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i14) {
                i14 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i14);
    }

    @Override // androidx.appcompat.widget.AbstractC0261a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC0261a
    public void setContentHeight(int i6) {
        this.f1348i = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f870q;
        if (view2 != null) {
            removeView(view2);
        }
        this.f870q = view;
        if (view != null && (linearLayout = this.f871r) != null) {
            removeView(linearLayout);
            this.f871r = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f867n = charSequence;
        m811i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f866m = charSequence;
        m811i();
        C0664b1.m3644x0(this, charSequence);
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f876w) {
            requestLayout();
        }
        this.f876w = z5;
    }

    @Override // androidx.appcompat.widget.AbstractC0261a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
