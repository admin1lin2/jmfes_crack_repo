package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p030e0.C2404c;

/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: c */
    private final List<View> f3852c;

    /* renamed from: f */
    private final List<View> f3853f;

    /* renamed from: g */
    private View.OnApplyWindowInsetsListener f3854g;

    /* renamed from: h */
    private boolean f3855h;

    /* renamed from: androidx.fragment.app.FragmentContainerView$a */
    public static final class C0879a {

        /* renamed from: a */
        public static final C0879a f3856a = new C0879a();

        private C0879a() {
        }

        /* renamed from: a */
        public final WindowInsets m4703a(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View v5, WindowInsets insets) {
            C2706h.m14205f(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
            C2706h.m14205f(v5, "v");
            C2706h.m14205f(insets, "insets");
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(v5, insets);
            C2706h.m14204e(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            return onApplyWindowInsets;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        C2706h.m14205f(context, "context");
        this.f3852c = new ArrayList();
        this.f3853f = new ArrayList();
        this.f3855h = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C2706h.m14205f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        String str;
        C2706h.m14205f(context, "context");
        this.f3852c = new ArrayList();
        this.f3853f = new ArrayList();
        this.f3855h = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] FragmentContainerView = C2404c.FragmentContainerView;
            C2706h.m14204e(FragmentContainerView, "FragmentContainerView");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, FragmentContainerView, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(C2404c.FragmentContainerView_android_name);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i6, int i7, C2704f c2704f) {
        this(context, attributeSet, (i7 & 4) != 0 ? 0 : i6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attrs, FragmentManager fm) {
        super(context, attrs);
        String str;
        C2706h.m14205f(context, "context");
        C2706h.m14205f(attrs, "attrs");
        C2706h.m14205f(fm, "fm");
        this.f3852c = new ArrayList();
        this.f3853f = new ArrayList();
        this.f3855h = true;
        String classAttribute = attrs.getClassAttribute();
        int[] FragmentContainerView = C2404c.FragmentContainerView;
        C2706h.m14204e(FragmentContainerView, "FragmentContainerView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, FragmentContainerView, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(C2404c.FragmentContainerView_android_name) : classAttribute;
        String string = obtainStyledAttributes.getString(C2404c.FragmentContainerView_android_tag);
        obtainStyledAttributes.recycle();
        int id = getId();
        Fragment m4796h0 = fm.m4796h0(id);
        if (classAttribute != null && m4796h0 == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment mo4836a = fm.m4819t0().mo4836a(context.getClassLoader(), classAttribute);
            C2706h.m14204e(mo4836a, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            mo4836a.mo4555B0(context, attrs, null);
            fm.m4809o().m5102u(true).m5092c(this, mo4836a, string).mo4894l();
        }
        fm.m4784Y0(this);
    }

    /* renamed from: a */
    private final void m4702a(View view) {
        if (this.f3853f.contains(view)) {
            this.f3852c.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int i6, ViewGroup.LayoutParams layoutParams) {
        C2706h.m14205f(child, "child");
        if (FragmentManager.m4704D0(child) != null) {
            super.addView(child, i6, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        C0708i3 m3610g0;
        C2706h.m14205f(insets, "insets");
        C0708i3 m3882w = C0708i3.m3882w(insets);
        C2706h.m14204e(m3882w, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f3854g;
        if (onApplyWindowInsetsListener != null) {
            C0879a c0879a = C0879a.f3856a;
            C2706h.m14202c(onApplyWindowInsetsListener);
            m3610g0 = C0708i3.m3882w(c0879a.m4703a(onApplyWindowInsetsListener, this, insets));
        } else {
            m3610g0 = C0664b1.m3610g0(this, m3882w);
        }
        C2706h.m14204e(m3610g0, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!m3610g0.m3898p()) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                C0664b1.m3613i(getChildAt(i6), m3610g0);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        C2706h.m14205f(canvas, "canvas");
        if (this.f3855h) {
            Iterator<T> it = this.f3852c.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long j6) {
        C2706h.m14205f(canvas, "canvas");
        C2706h.m14205f(child, "child");
        if (this.f3855h && (!this.f3852c.isEmpty()) && this.f3852c.contains(child)) {
            return false;
        }
        return super.drawChild(canvas, child, j6);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        C2706h.m14205f(view, "view");
        this.f3853f.remove(view);
        if (this.f3852c.remove(view)) {
            this.f3855h = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        return (F) FragmentManager.m4732k0(this).m4796h0(getId());
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets insets) {
        C2706h.m14205f(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View view = getChildAt(childCount);
                C2706h.m14204e(view, "view");
                m4702a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        C2706h.m14205f(view, "view");
        m4702a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i6) {
        View view = getChildAt(i6);
        C2706h.m14204e(view, "view");
        m4702a(view);
        super.removeViewAt(i6);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        C2706h.m14205f(view, "view");
        m4702a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i6, int i7) {
        int i8 = i6 + i7;
        for (int i9 = i6; i9 < i8; i9++) {
            View view = getChildAt(i9);
            C2706h.m14204e(view, "view");
            m4702a(view);
        }
        super.removeViews(i6, i7);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i6, int i7) {
        int i8 = i6 + i7;
        for (int i9 = i6; i9 < i8; i9++) {
            View view = getChildAt(i9);
            C2706h.m14204e(view, "view");
            m4702a(view);
        }
        super.removeViewsInLayout(i6, i7);
    }

    public final void setDrawDisappearingViewsLast(boolean z5) {
        this.f3855h = z5;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        C2706h.m14205f(listener, "listener");
        this.f3854g = listener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        C2706h.m14205f(view, "view");
        if (view.getParent() == this) {
            this.f3853f.add(view);
        }
        super.startViewTransition(view);
    }
}
