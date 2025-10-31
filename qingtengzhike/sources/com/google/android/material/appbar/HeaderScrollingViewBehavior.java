package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.C0752r;
import java.util.List;
import p143v.C3425a;

/* loaded from: classes.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: d */
    final Rect f7033d;

    /* renamed from: e */
    final Rect f7034e;

    /* renamed from: f */
    private int f7035f;

    /* renamed from: g */
    private int f7036g;

    public HeaderScrollingViewBehavior() {
        this.f7033d = new Rect();
        this.f7034e = new Rect();
        this.f7035f = 0;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7033d = new Rect();
        this.f7034e = new Rect();
        this.f7035f = 0;
    }

    /* renamed from: N */
    private static int m8492N(int i6) {
        if (i6 == 0) {
            return 8388659;
        }
        return i6;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    /* renamed from: F */
    protected void mo8493F(CoordinatorLayout coordinatorLayout, View view, int i6) {
        int i7;
        View mo8456H = mo8456H(coordinatorLayout.m2720v(view));
        if (mo8456H != null) {
            CoordinatorLayout.C0459e c0459e = (CoordinatorLayout.C0459e) view.getLayoutParams();
            Rect rect = this.f7033d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0459e).leftMargin, mo8456H.getBottom() + ((ViewGroup.MarginLayoutParams) c0459e).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin, ((coordinatorLayout.getHeight() + mo8456H.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin);
            C0708i3 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && C0664b1.m3551B(coordinatorLayout) && !C0664b1.m3551B(view)) {
                rect.left += lastWindowInsets.m3893j();
                rect.right -= lastWindowInsets.m3894k();
            }
            Rect rect2 = this.f7034e;
            C0752r.m4034a(m8492N(c0459e.f3015c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i6);
            int m8494I = m8494I(mo8456H);
            view.layout(rect2.left, rect2.top - m8494I, rect2.right, rect2.bottom - m8494I);
            i7 = rect2.top - mo8456H.getBottom();
        } else {
            super.mo8493F(coordinatorLayout, view, i6);
            i7 = 0;
        }
        this.f7035f = i7;
    }

    /* renamed from: H */
    abstract View mo8456H(List<View> list);

    /* renamed from: I */
    final int m8494I(View view) {
        if (this.f7036g == 0) {
            return 0;
        }
        float mo8457J = mo8457J(view);
        int i6 = this.f7036g;
        return C3425a.m16976b((int) (mo8457J * i6), 0, i6);
    }

    /* renamed from: J */
    float mo8457J(View view) {
        return 1.0f;
    }

    /* renamed from: K */
    public final int m8495K() {
        return this.f7036g;
    }

    /* renamed from: L */
    int mo8458L(View view) {
        return view.getMeasuredHeight();
    }

    /* renamed from: M */
    final int m8496M() {
        return this.f7035f;
    }

    /* renamed from: O */
    public final void m8497O(int i6) {
        this.f7036g = i6;
    }

    /* renamed from: P */
    protected boolean mo8498P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: m */
    public boolean mo2740m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
        View mo8456H;
        C0708i3 lastWindowInsets;
        int i10 = view.getLayoutParams().height;
        if ((i10 != -1 && i10 != -2) || (mo8456H = mo8456H(coordinatorLayout.m2720v(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i8);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C0664b1.m3551B(mo8456H) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m3895l() + lastWindowInsets.m3892i();
        }
        int mo8458L = size + mo8458L(mo8456H);
        int measuredHeight = mo8456H.getMeasuredHeight();
        if (mo8498P()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            mo8458L -= measuredHeight;
        }
        coordinatorLayout.m2709N(view, i6, i7, View.MeasureSpec.makeMeasureSpec(mo8458L, i10 == -1 ? 1073741824 : Integer.MIN_VALUE), i9);
        return true;
    }
}
