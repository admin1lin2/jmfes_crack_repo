package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0773v0;
import p030e0.C2402a;
import p030e0.C2403b;

/* renamed from: androidx.fragment.app.h */
/* loaded from: classes.dex */
class C0918h {

    /* renamed from: androidx.fragment.app.h$a */
    static class a {

        /* renamed from: a */
        public final Animation f4086a;

        /* renamed from: b */
        public final Animator f4087b;

        a(Animator animator) {
            this.f4086a = null;
            this.f4087b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        a(Animation animation) {
            this.f4086a = animation;
            this.f4087b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* renamed from: androidx.fragment.app.h$b */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: c */
        private final ViewGroup f4088c;

        /* renamed from: f */
        private final View f4089f;

        /* renamed from: g */
        private boolean f4090g;

        /* renamed from: h */
        private boolean f4091h;

        /* renamed from: i */
        private boolean f4092i;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f4092i = true;
            this.f4088c = viewGroup;
            this.f4089f = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation) {
            this.f4092i = true;
            if (this.f4090g) {
                return !this.f4091h;
            }
            if (!super.getTransformation(j6, transformation)) {
                this.f4090g = true;
                ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(this.f4088c, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation, float f6) {
            this.f4092i = true;
            if (this.f4090g) {
                return !this.f4091h;
            }
            if (!super.getTransformation(j6, transformation, f6)) {
                this.f4090g = true;
                ViewTreeObserverOnPreDrawListenerC0773v0.m4076a(this.f4088c, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4090g || !this.f4092i) {
                this.f4088c.endViewTransition(this.f4089f);
                this.f4091h = true;
            } else {
                this.f4092i = false;
                this.f4088c.post(this);
            }
        }
    }

    /* renamed from: a */
    private static int m4970a(Fragment fragment, boolean z5, boolean z6) {
        return z6 ? z5 ? fragment.m4571I() : fragment.m4573J() : z5 ? fragment.m4648r() : fragment.m4658v();
    }

    /* renamed from: b */
    static a m4971b(Context context, Fragment fragment, boolean z5, boolean z6) {
        int m4562E = fragment.m4562E();
        int m4970a = m4970a(fragment, z5, z6);
        boolean z7 = false;
        fragment.m4660v1(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f3776L;
        if (viewGroup != null) {
            int i6 = C2403b.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i6) != null) {
                fragment.f3776L.setTag(i6, null);
            }
        }
        ViewGroup viewGroup2 = fragment.f3776L;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation m4646q0 = fragment.m4646q0(m4562E, z5, m4970a);
        if (m4646q0 != null) {
            return new a(m4646q0);
        }
        Animator m4649r0 = fragment.m4649r0(m4562E, z5, m4970a);
        if (m4649r0 != null) {
            return new a(m4649r0);
        }
        if (m4970a == 0 && m4562E != 0) {
            m4970a = m4973d(context, m4562E, z5);
        }
        if (m4970a != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(m4970a));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, m4970a);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                    z7 = true;
                } catch (Resources.NotFoundException e6) {
                    throw e6;
                } catch (RuntimeException unused) {
                }
            }
            if (!z7) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, m4970a);
                    if (loadAnimator != null) {
                        return new a(loadAnimator);
                    }
                } catch (RuntimeException e7) {
                    if (equals) {
                        throw e7;
                    }
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, m4970a);
                    if (loadAnimation2 != null) {
                        return new a(loadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    private static int m4972c(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i6});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: d */
    private static int m4973d(Context context, int i6, boolean z5) {
        int i7;
        if (i6 == 4097) {
            return z5 ? C2402a.fragment_open_enter : C2402a.fragment_open_exit;
        }
        if (i6 == 8194) {
            return z5 ? C2402a.fragment_close_enter : C2402a.fragment_close_exit;
        }
        if (i6 == 8197) {
            i7 = z5 ? R.attr.activityCloseEnterAnimation : R.attr.activityCloseExitAnimation;
        } else {
            if (i6 == 4099) {
                return z5 ? C2402a.fragment_fade_enter : C2402a.fragment_fade_exit;
            }
            if (i6 != 4100) {
                return -1;
            }
            i7 = z5 ? R.attr.activityOpenEnterAnimation : R.attr.activityOpenExitAnimation;
        }
        return m4972c(context, i7);
    }
}
