package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* renamed from: androidx.core.view.c3 */
/* loaded from: classes.dex */
public final class C0672c3 {

    /* renamed from: a */
    private final WeakReference<View> f3439a;

    /* renamed from: b */
    Runnable f3440b = null;

    /* renamed from: c */
    Runnable f3441c = null;

    /* renamed from: d */
    int f3442d = -1;

    /* renamed from: androidx.core.view.c3$a */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ InterfaceC0678d3 f3443a;

        /* renamed from: b */
        final /* synthetic */ View f3444b;

        a(InterfaceC0678d3 interfaceC0678d3, View view) {
            this.f3443a = interfaceC0678d3;
            this.f3444b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3443a.mo1126a(this.f3444b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3443a.mo419b(this.f3444b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3443a.mo420c(this.f3444b);
        }
    }

    /* renamed from: androidx.core.view.c3$b */
    static class b {
        /* renamed from: a */
        static ViewPropertyAnimator m3828a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    C0672c3(View view) {
        this.f3439a = new WeakReference<>(view);
    }

    /* renamed from: i */
    private void m3817i(View view, InterfaceC0678d3 interfaceC0678d3) {
        if (interfaceC0678d3 != null) {
            view.animate().setListener(new a(interfaceC0678d3, view));
        } else {
            view.animate().setListener(null);
        }
    }

    /* renamed from: b */
    public C0672c3 m3818b(float f6) {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    /* renamed from: c */
    public void m3819c() {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: d */
    public long m3820d() {
        View view = this.f3439a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* renamed from: f */
    public C0672c3 m3821f(long j6) {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    /* renamed from: g */
    public C0672c3 m3822g(Interpolator interpolator) {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* renamed from: h */
    public C0672c3 m3823h(InterfaceC0678d3 interfaceC0678d3) {
        View view = this.f3439a.get();
        if (view != null) {
            m3817i(view, interfaceC0678d3);
        }
        return this;
    }

    /* renamed from: j */
    public C0672c3 m3824j(long j6) {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    /* renamed from: k */
    public C0672c3 m3825k(final InterfaceC0690f3 interfaceC0690f3) {
        final View view = this.f3439a.get();
        if (view != null) {
            b.m3828a(view.animate(), interfaceC0690f3 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.b3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    InterfaceC0690f3.this.mo543a(view);
                }
            } : null);
        }
        return this;
    }

    /* renamed from: l */
    public void m3826l() {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* renamed from: m */
    public C0672c3 m3827m(float f6) {
        View view = this.f3439a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
