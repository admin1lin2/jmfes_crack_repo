package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private C1538i f7044a;

    /* renamed from: b */
    private int f7045b;

    /* renamed from: c */
    private int f7046c;

    public ViewOffsetBehavior() {
        this.f7045b = 0;
        this.f7046c = 0;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7045b = 0;
        this.f7046c = 0;
    }

    /* renamed from: E */
    public int mo8444E() {
        C1538i c1538i = this.f7044a;
        if (c1538i != null) {
            return c1538i.m8511c();
        }
        return 0;
    }

    /* renamed from: F */
    protected void mo8493F(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        coordinatorLayout.m2708M(v5, i6);
    }

    /* renamed from: G */
    public boolean mo8445G(int i6) {
        C1538i c1538i = this.f7044a;
        if (c1538i != null) {
            return c1538i.m8514f(i6);
        }
        this.f7045b = i6;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    public boolean mo2739l(CoordinatorLayout coordinatorLayout, V v5, int i6) {
        mo8493F(coordinatorLayout, v5, i6);
        if (this.f7044a == null) {
            this.f7044a = new C1538i(v5);
        }
        this.f7044a.m8512d();
        this.f7044a.m8509a();
        int i7 = this.f7045b;
        if (i7 != 0) {
            this.f7044a.m8514f(i7);
            this.f7045b = 0;
        }
        int i8 = this.f7046c;
        if (i8 == 0) {
            return true;
        }
        this.f7044a.m8513e(i8);
        this.f7046c = 0;
        return true;
    }
}
