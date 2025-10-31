package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: androidx.core.view.v0 */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0773v0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: c */
    private final View f3500c;

    /* renamed from: f */
    private ViewTreeObserver f3501f;

    /* renamed from: g */
    private final Runnable f3502g;

    private ViewTreeObserverOnPreDrawListenerC0773v0(View view, Runnable runnable) {
        this.f3500c = view;
        this.f3501f = view.getViewTreeObserver();
        this.f3502g = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC0773v0 m4076a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC0773v0 viewTreeObserverOnPreDrawListenerC0773v0 = new ViewTreeObserverOnPreDrawListenerC0773v0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0773v0);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0773v0);
        return viewTreeObserverOnPreDrawListenerC0773v0;
    }

    /* renamed from: b */
    public void m4077b() {
        (this.f3501f.isAlive() ? this.f3501f : this.f3500c.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f3500c.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m4077b();
        this.f3502g.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3501f = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m4077b();
    }
}
