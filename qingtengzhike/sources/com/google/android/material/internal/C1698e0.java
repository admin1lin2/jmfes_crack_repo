package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.C0502a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0697g4;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import p088m2.C2979m;

/* renamed from: com.google.android.material.internal.e0 */
/* loaded from: classes.dex */
public class C1698e0 {

    /* renamed from: com.google.android.material.internal.e0$a */
    class a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f8063c;

        a(View view) {
            this.f8063c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f8063c.getContext().getSystemService("input_method")).showSoftInput(this.f8063c, 1);
        }
    }

    /* renamed from: com.google.android.material.internal.e0$b */
    class b implements e {

        /* renamed from: a */
        final /* synthetic */ boolean f8064a;

        /* renamed from: b */
        final /* synthetic */ boolean f8065b;

        /* renamed from: c */
        final /* synthetic */ boolean f8066c;

        /* renamed from: d */
        final /* synthetic */ e f8067d;

        b(boolean z5, boolean z6, boolean z7, e eVar) {
            this.f8064a = z5;
            this.f8065b = z6;
            this.f8066c = z7;
            this.f8067d = eVar;
        }

        @Override // com.google.android.material.internal.C1698e0.e
        /* renamed from: a */
        public C0708i3 mo8711a(View view, C0708i3 c0708i3, f fVar) {
            if (this.f8064a) {
                fVar.f8073d += c0708i3.m3892i();
            }
            boolean m9806n = C1698e0.m9806n(view);
            if (this.f8065b) {
                if (m9806n) {
                    fVar.f8072c += c0708i3.m3893j();
                } else {
                    fVar.f8070a += c0708i3.m3893j();
                }
            }
            if (this.f8066c) {
                if (m9806n) {
                    fVar.f8070a += c0708i3.m3894k();
                } else {
                    fVar.f8072c += c0708i3.m3894k();
                }
            }
            fVar.m9811a(view);
            e eVar = this.f8067d;
            return eVar != null ? eVar.mo8711a(view, c0708i3, fVar) : c0708i3;
        }
    }

    /* renamed from: com.google.android.material.internal.e0$c */
    class c implements InterfaceC0758s0 {

        /* renamed from: a */
        final /* synthetic */ e f8068a;

        /* renamed from: b */
        final /* synthetic */ f f8069b;

        c(e eVar, f fVar) {
            this.f8068a = eVar;
            this.f8069b = fVar;
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            return this.f8068a.mo8711a(view, c0708i3, new f(this.f8069b));
        }
    }

    /* renamed from: com.google.android.material.internal.e0$d */
    class d implements View.OnAttachStateChangeListener {
        d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            C0664b1.m3632r0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: com.google.android.material.internal.e0$e */
    public interface e {
        /* renamed from: a */
        C0708i3 mo8711a(View view, C0708i3 c0708i3, f fVar);
    }

    /* renamed from: com.google.android.material.internal.e0$f */
    public static class f {

        /* renamed from: a */
        public int f8070a;

        /* renamed from: b */
        public int f8071b;

        /* renamed from: c */
        public int f8072c;

        /* renamed from: d */
        public int f8073d;

        public f(int i6, int i7, int i8, int i9) {
            this.f8070a = i6;
            this.f8071b = i7;
            this.f8072c = i8;
            this.f8073d = i9;
        }

        public f(f fVar) {
            this.f8070a = fVar.f8070a;
            this.f8071b = fVar.f8071b;
            this.f8072c = fVar.f8072c;
            this.f8073d = fVar.f8073d;
        }

        /* renamed from: a */
        public void m9811a(View view) {
            C0664b1.m3570K0(view, this.f8070a, this.f8071b, this.f8072c, this.f8073d);
        }
    }

    /* renamed from: a */
    public static Rect m9793a(View view) {
        return m9794b(view, 0);
    }

    /* renamed from: b */
    public static Rect m9794b(View view, int i6) {
        return new Rect(view.getLeft(), view.getTop() + i6, view.getRight(), view.getBottom() + i6);
    }

    /* renamed from: c */
    public static void m9795c(View view, AttributeSet attributeSet, int i6, int i7, e eVar) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C2979m.Insets, i6, i7);
        boolean z5 = obtainStyledAttributes.getBoolean(C2979m.Insets_paddingBottomSystemWindowInsets, false);
        boolean z6 = obtainStyledAttributes.getBoolean(C2979m.Insets_paddingLeftSystemWindowInsets, false);
        boolean z7 = obtainStyledAttributes.getBoolean(C2979m.Insets_paddingRightSystemWindowInsets, false);
        obtainStyledAttributes.recycle();
        m9796d(view, new b(z5, z6, z7, eVar));
    }

    /* renamed from: d */
    public static void m9796d(View view, e eVar) {
        C0664b1.m3568J0(view, new c(eVar, new f(C0664b1.m3567J(view), view.getPaddingTop(), C0664b1.m3565I(view), view.getPaddingBottom())));
        m9808p(view);
    }

    /* renamed from: e */
    public static float m9797e(Context context, int i6) {
        return TypedValue.applyDimension(1, i6, context.getResources().getDisplayMetrics());
    }

    /* renamed from: f */
    public static Integer m9798f(View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    /* renamed from: g */
    public static ViewGroup m9799g(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    /* renamed from: h */
    public static InterfaceC1696d0 m9800h(View view) {
        return m9802j(m9799g(view));
    }

    /* renamed from: i */
    private static InputMethodManager m9801i(View view) {
        return (InputMethodManager) C0502a.m2903h(view.getContext(), InputMethodManager.class);
    }

    /* renamed from: j */
    public static InterfaceC1696d0 m9802j(View view) {
        if (view == null) {
            return null;
        }
        return new C1694c0(view);
    }

    /* renamed from: k */
    public static float m9803k(View view) {
        float f6 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f6 += C0664b1.m3645y((View) parent);
        }
        return f6;
    }

    /* renamed from: l */
    public static void m9804l(View view) {
        m9805m(view, true);
    }

    /* renamed from: m */
    public static void m9805m(View view, boolean z5) {
        C0697g4 m3579P;
        if (z5 && (m3579P = C0664b1.m3579P(view)) != null) {
            m3579P.m3853a(C0708i3.m.m3941a());
            return;
        }
        InputMethodManager m9801i = m9801i(view);
        if (m9801i != null) {
            m9801i.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: n */
    public static boolean m9806n(View view) {
        return C0664b1.m3557E(view) == 1;
    }

    /* renamed from: o */
    public static PorterDuff.Mode m9807o(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* renamed from: p */
    public static void m9808p(View view) {
        if (C0664b1.m3594X(view)) {
            C0664b1.m3632r0(view);
        } else {
            view.addOnAttachStateChangeListener(new d());
        }
    }

    /* renamed from: q */
    public static void m9809q(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* renamed from: r */
    public static void m9810r(View view, boolean z5) {
        C0697g4 m3579P;
        if (!z5 || (m3579P = C0664b1.m3579P(view)) == null) {
            m9801i(view).showSoftInput(view, 1);
        } else {
            m3579P.m3856d(C0708i3.m.m3941a());
        }
    }
}
