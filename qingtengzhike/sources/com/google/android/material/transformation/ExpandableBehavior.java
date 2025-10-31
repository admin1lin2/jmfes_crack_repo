package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import java.util.List;
import p152w2.InterfaceC3456a;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    private int f9034a;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    class ViewTreeObserverOnPreDrawListenerC1888a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: c */
        final /* synthetic */ View f9035c;

        /* renamed from: f */
        final /* synthetic */ int f9036f;

        /* renamed from: g */
        final /* synthetic */ InterfaceC3456a f9037g;

        ViewTreeObserverOnPreDrawListenerC1888a(View view, int i6, InterfaceC3456a interfaceC3456a) {
            this.f9035c = view;
            this.f9036f = i6;
            this.f9037g = interfaceC3456a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f9035c.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f9034a == this.f9036f) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC3456a interfaceC3456a = this.f9037g;
                expandableBehavior.mo10975H((View) interfaceC3456a, this.f9035c, interfaceC3456a.mo9499a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f9034a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9034a = 0;
    }

    /* renamed from: F */
    private boolean m10973F(boolean z5) {
        if (!z5) {
            return this.f9034a == 1;
        }
        int i6 = this.f9034a;
        return i6 == 0 || i6 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    protected InterfaceC3456a m10974G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> m2720v = coordinatorLayout.m2720v(view);
        int size = m2720v.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view2 = m2720v.get(i6);
            if (mo2732e(coordinatorLayout, view, view2)) {
                return (InterfaceC3456a) view2;
            }
        }
        return null;
    }

    /* renamed from: H */
    protected abstract boolean mo10975H(View view, View view2, boolean z5, boolean z6);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: e */
    public abstract boolean mo2732e(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: h */
    public boolean mo2735h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC3456a interfaceC3456a = (InterfaceC3456a) view2;
        if (!m10973F(interfaceC3456a.mo9499a())) {
            return false;
        }
        this.f9034a = interfaceC3456a.mo9499a() ? 1 : 2;
        return mo10975H((View) interfaceC3456a, view, interfaceC3456a.mo9499a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    public boolean mo2739l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        InterfaceC3456a m10974G;
        if (C0664b1.m3595Y(view) || (m10974G = m10974G(coordinatorLayout, view)) == null || !m10973F(m10974G.mo9499a())) {
            return false;
        }
        int i7 = m10974G.mo9499a() ? 1 : 2;
        this.f9034a = i7;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC1888a(view, i7, m10974G));
        return false;
    }
}
