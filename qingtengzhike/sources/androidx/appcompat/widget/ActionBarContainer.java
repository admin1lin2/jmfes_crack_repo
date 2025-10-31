package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C0664b1;
import p014c.C1363f;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: c */
    private boolean f856c;

    /* renamed from: f */
    private View f857f;

    /* renamed from: g */
    private View f858g;

    /* renamed from: h */
    private View f859h;

    /* renamed from: i */
    Drawable f860i;

    /* renamed from: j */
    Drawable f861j;

    /* renamed from: k */
    Drawable f862k;

    /* renamed from: l */
    boolean f863l;

    /* renamed from: m */
    boolean f864m;

    /* renamed from: n */
    private int f865n;

    /* renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    private static class C0181a {
        /* renamed from: a */
        public static void m810a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0664b1.m3646y0(this, new C0265b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.ActionBar);
        this.f860i = obtainStyledAttributes.getDrawable(C1367j.ActionBar_background);
        this.f861j = obtainStyledAttributes.getDrawable(C1367j.ActionBar_backgroundStacked);
        this.f865n = obtainStyledAttributes.getDimensionPixelSize(C1367j.ActionBar_height, -1);
        boolean z5 = true;
        if (getId() == C1363f.split_action_bar) {
            this.f863l = true;
            this.f862k = obtainStyledAttributes.getDrawable(C1367j.ActionBar_backgroundSplit);
        }
        obtainStyledAttributes.recycle();
        if (!this.f863l ? this.f860i != null || this.f861j != null : this.f862k != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
    }

    /* renamed from: a */
    private int m808a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    private boolean m809b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f860i;
        if (drawable != null && drawable.isStateful()) {
            this.f860i.setState(getDrawableState());
        }
        Drawable drawable2 = this.f861j;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f861j.setState(getDrawableState());
        }
        Drawable drawable3 = this.f862k;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f862k.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f857f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f860i;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f861j;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f862k;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f858g = findViewById(C1363f.action_bar);
        this.f859h = findViewById(C1363f.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f856c || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z5, i6, i7, i8, i9);
        View view2 = this.f857f;
        boolean z6 = true;
        boolean z7 = false;
        boolean z8 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i10 = layoutParams.bottomMargin;
            view2.layout(i6, measuredHeight2 - i10, i8, measuredHeight - i10);
        }
        if (this.f863l) {
            Drawable drawable3 = this.f862k;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = false;
            }
        } else {
            if (this.f860i != null) {
                if (this.f858g.getVisibility() == 0) {
                    drawable2 = this.f860i;
                    left = this.f858g.getLeft();
                    top = this.f858g.getTop();
                    right = this.f858g.getRight();
                    view = this.f858g;
                } else {
                    View view3 = this.f859h;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f860i.setBounds(0, 0, 0, 0);
                        z7 = true;
                    } else {
                        drawable2 = this.f860i;
                        left = this.f859h.getLeft();
                        top = this.f859h.getTop();
                        right = this.f859h.getRight();
                        view = this.f859h;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z7 = true;
            }
            this.f864m = z8;
            if (!z8 || (drawable = this.f861j) == null) {
                z6 = z7;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z6) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            android.view.View r0 = r3.f858g
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L1c
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r1) goto L1c
            int r0 = r3.f865n
            if (r0 < 0) goto L1c
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r5 = java.lang.Math.min(r0, r5)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r1)
        L1c:
            super.onMeasure(r4, r5)
            android.view.View r4 = r3.f858g
            if (r4 != 0) goto L24
            return
        L24:
            int r4 = android.view.View.MeasureSpec.getMode(r5)
            android.view.View r0 = r3.f857f
            if (r0 == 0) goto L6f
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto L6f
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == r0) goto L6f
            android.view.View r0 = r3.f858g
            boolean r0 = r3.m809b(r0)
            if (r0 != 0) goto L47
            android.view.View r0 = r3.f858g
        L42:
            int r0 = r3.m808a(r0)
            goto L53
        L47:
            android.view.View r0 = r3.f859h
            boolean r0 = r3.m809b(r0)
            if (r0 != 0) goto L52
            android.view.View r0 = r3.f859h
            goto L42
        L52:
            r0 = 0
        L53:
            if (r4 != r1) goto L5a
            int r4 = android.view.View.MeasureSpec.getSize(r5)
            goto L5d
        L5a:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L5d:
            int r5 = r3.getMeasuredWidth()
            android.view.View r1 = r3.f857f
            int r1 = r3.m808a(r1)
            int r0 = r0 + r1
            int r4 = java.lang.Math.min(r0, r4)
            r3.setMeasuredDimension(r5, r4)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f860i;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f860i);
        }
        this.f860i = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f858g;
            if (view != null) {
                this.f860i.setBounds(view.getLeft(), this.f858g.getTop(), this.f858g.getRight(), this.f858g.getBottom());
            }
        }
        boolean z5 = true;
        if (!this.f863l ? this.f860i != null || this.f861j != null : this.f862k != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
        invalidate();
        C0181a.m810a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f862k;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f862k);
        }
        this.f862k = drawable;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f863l && (drawable2 = this.f862k) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f863l ? !(this.f860i != null || this.f861j != null) : this.f862k == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        C0181a.m810a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f861j;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f861j);
        }
        this.f861j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f864m && (drawable2 = this.f861j) != null) {
                drawable2.setBounds(this.f857f.getLeft(), this.f857f.getTop(), this.f857f.getRight(), this.f857f.getBottom());
            }
        }
        boolean z5 = true;
        if (!this.f863l ? this.f860i != null || this.f861j != null : this.f862k != null) {
            z5 = false;
        }
        setWillNotDraw(z5);
        invalidate();
        C0181a.m810a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f857f;
        if (view != null) {
            removeView(view);
        }
        this.f857f = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z5) {
        this.f856c = z5;
        setDescendantFocusability(z5 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f860i;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
        Drawable drawable2 = this.f861j;
        if (drawable2 != null) {
            drawable2.setVisible(z5, false);
        }
        Drawable drawable3 = this.f862k;
        if (drawable3 != null) {
            drawable3.setVisible(z5, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i6) {
        if (i6 != 0) {
            return super.startActionModeForChild(view, callback, i6);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f860i && !this.f863l) || (drawable == this.f861j && this.f864m) || ((drawable == this.f862k && this.f863l) || super.verifyDrawable(drawable));
    }
}
