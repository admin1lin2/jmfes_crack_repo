package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0617c;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0733n0;
import androidx.core.view.InterfaceC0758s0;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p022d.C2348a;
import p026d3.C2365h;
import p026d3.C2366i;
import p088m2.C2969c;
import p088m2.C2978l;
import p088m2.C2979m;
import p095n2.C3008b;
import p143v.C3425a;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.InterfaceC0456b {

    /* renamed from: C */
    private static final int f6932C = C2978l.Widget_Design_AppBarLayout;

    /* renamed from: A */
    private final float f6933A;

    /* renamed from: B */
    private Behavior f6934B;

    /* renamed from: c */
    private int f6935c;

    /* renamed from: f */
    private int f6936f;

    /* renamed from: g */
    private int f6937g;

    /* renamed from: h */
    private int f6938h;

    /* renamed from: i */
    private boolean f6939i;

    /* renamed from: j */
    private int f6940j;

    /* renamed from: k */
    private C0708i3 f6941k;

    /* renamed from: l */
    private List<InterfaceC1520b> f6942l;

    /* renamed from: m */
    private boolean f6943m;

    /* renamed from: n */
    private boolean f6944n;

    /* renamed from: o */
    private boolean f6945o;

    /* renamed from: p */
    private boolean f6946p;

    /* renamed from: q */
    private int f6947q;

    /* renamed from: r */
    private WeakReference<View> f6948r;

    /* renamed from: s */
    private final ColorStateList f6949s;

    /* renamed from: t */
    private ValueAnimator f6950t;

    /* renamed from: u */
    private ValueAnimator.AnimatorUpdateListener f6951u;

    /* renamed from: v */
    private final List<InterfaceC1523e> f6952v;

    /* renamed from: w */
    private final long f6953w;

    /* renamed from: x */
    private final TimeInterpolator f6954x;

    /* renamed from: y */
    private int[] f6955y;

    /* renamed from: z */
    private Drawable f6956z;

    protected static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* renamed from: k */
        private int f6957k;

        /* renamed from: l */
        private int f6958l;

        /* renamed from: m */
        private ValueAnimator f6959m;

        /* renamed from: n */
        private SavedState f6960n;

        /* renamed from: o */
        private WeakReference<View> f6961o;

        /* renamed from: p */
        private boolean f6962p;

        protected static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new C1514a();

            /* renamed from: g */
            boolean f6963g;

            /* renamed from: h */
            boolean f6964h;

            /* renamed from: i */
            int f6965i;

            /* renamed from: j */
            float f6966j;

            /* renamed from: k */
            boolean f6967k;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$SavedState$a */
            class C1514a implements Parcelable.ClassLoaderCreator<SavedState> {
                C1514a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i6) {
                    return new SavedState[i6];
                }
            }

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f6963g = parcel.readByte() != 0;
                this.f6964h = parcel.readByte() != 0;
                this.f6965i = parcel.readInt();
                this.f6966j = parcel.readFloat();
                this.f6967k = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                super.writeToParcel(parcel, i6);
                parcel.writeByte(this.f6963g ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f6964h ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f6965i);
                parcel.writeFloat(this.f6966j);
                parcel.writeByte(this.f6967k ? (byte) 1 : (byte) 0);
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        class C1515a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f6968a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f6969b;

            C1515a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f6968a = coordinatorLayout;
                this.f6969b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m8491P(this.f6968a, this.f6969b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        class C1516b extends C0623a {
            C1516b() {
            }

            @Override // androidx.core.view.C0623a
            /* renamed from: g */
            public void mo3371g(View view, C0634c0 c0634c0) {
                super.mo3371g(view, c0634c0);
                c0634c0.m3491y0(BaseBehavior.this.f6962p);
                c0634c0.m3455c0(ScrollView.class.getName());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        class C1517c implements InterfaceC0640f0 {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f6972a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f6973b;

            /* renamed from: c */
            final /* synthetic */ View f6974c;

            /* renamed from: d */
            final /* synthetic */ int f6975d;

            C1517c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6) {
                this.f6972a = coordinatorLayout;
                this.f6973b = appBarLayout;
                this.f6974c = view;
                this.f6975d = i6;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.view.accessibility.InterfaceC0640f0
            /* renamed from: a */
            public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
                BaseBehavior.this.mo2744q(this.f6972a, this.f6973b, this.f6974c, 0, this.f6975d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        class C1518d implements InterfaceC0640f0 {

            /* renamed from: a */
            final /* synthetic */ AppBarLayout f6977a;

            /* renamed from: b */
            final /* synthetic */ boolean f6978b;

            C1518d(AppBarLayout appBarLayout, boolean z5) {
                this.f6977a = appBarLayout;
                this.f6978b = z5;
            }

            @Override // androidx.core.view.accessibility.InterfaceC0640f0
            /* renamed from: a */
            public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
                this.f6977a.setExpanded(this.f6978b);
                return true;
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: A0 */
        private boolean m8396A0(CoordinatorLayout coordinatorLayout, T t5) {
            List<View> m2721w = coordinatorLayout.m2721w(t5);
            int size = m2721w.size();
            for (int i6 = 0; i6 < size; i6++) {
                CoordinatorLayout.Behavior m2765f = ((CoordinatorLayout.C0459e) m2721w.get(i6).getLayoutParams()).m2765f();
                if (m2765f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) m2765f).m8495K() != 0;
                }
            }
            return false;
        }

        /* renamed from: B0 */
        private void m8397B0(CoordinatorLayout coordinatorLayout, T t5) {
            int topInset = t5.getTopInset() + t5.getPaddingTop();
            int mo8423M = mo8423M() - topInset;
            int m8415h0 = m8415h0(t5, mo8423M);
            if (m8415h0 >= 0) {
                View childAt = t5.getChildAt(m8415h0);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int m8448c = layoutParams.m8448c();
                if ((m8448c & 17) == 17) {
                    int i6 = -childAt.getTop();
                    int i7 = -childAt.getBottom();
                    if (m8415h0 == 0 && C0664b1.m3551B(t5) && C0664b1.m3551B(childAt)) {
                        i6 -= t5.getTopInset();
                    }
                    if (m8410c0(m8448c, 2)) {
                        i7 += C0664b1.m3559F(childAt);
                    } else if (m8410c0(m8448c, 5)) {
                        int m3559F = C0664b1.m3559F(childAt) + i7;
                        if (mo8423M < m3559F) {
                            i6 = m3559F;
                        } else {
                            i7 = m3559F;
                        }
                    }
                    if (m8410c0(m8448c, 32)) {
                        i6 += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        i7 -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    m8406X(coordinatorLayout, t5, C3425a.m16976b(m8408Z(mo8423M, i7, i6) + topInset, -t5.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: C0 */
        private void m8398C0(CoordinatorLayout coordinatorLayout, T t5) {
            View m8416i0;
            C0664b1.m3626o0(coordinatorLayout, C0634c0.a.f3379q.m3494b());
            C0664b1.m3626o0(coordinatorLayout, C0634c0.a.f3380r.m3494b());
            if (t5.getTotalScrollRange() == 0 || (m8416i0 = m8416i0(coordinatorLayout)) == null || !m8411d0(t5)) {
                return;
            }
            if (!C0664b1.m3585S(coordinatorLayout)) {
                C0664b1.m3638u0(coordinatorLayout, new C1516b());
            }
            this.f6962p = m8404V(coordinatorLayout, t5, m8416i0);
        }

        /* renamed from: D0 */
        private void m8399D0(CoordinatorLayout coordinatorLayout, T t5, int i6, int i7, boolean z5) {
            View m8414g0 = m8414g0(t5, i6);
            boolean z6 = false;
            if (m8414g0 != null) {
                int m8448c = ((LayoutParams) m8414g0.getLayoutParams()).m8448c();
                if ((m8448c & 1) != 0) {
                    int m3559F = C0664b1.m3559F(m8414g0);
                    if (i7 <= 0 || (m8448c & 12) == 0 ? !((m8448c & 2) == 0 || (-i6) < (m8414g0.getBottom() - m3559F) - t5.getTopInset()) : (-i6) >= (m8414g0.getBottom() - m3559F) - t5.getTopInset()) {
                        z6 = true;
                    }
                }
            }
            if (t5.m8389p()) {
                z6 = t5.m8381C(m8413f0(coordinatorLayout));
            }
            boolean m8395z = t5.m8395z(z6);
            if (z5 || (m8395z && m8396A0(coordinatorLayout, t5))) {
                t5.jumpDrawablesToCurrentState();
            }
        }

        /* renamed from: V */
        private boolean m8404V(CoordinatorLayout coordinatorLayout, T t5, View view) {
            boolean z5 = false;
            if (mo8423M() != (-t5.getTotalScrollRange())) {
                m8405W(coordinatorLayout, t5, C0634c0.a.f3379q, false);
                z5 = true;
            }
            if (mo8423M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m8405W(coordinatorLayout, t5, C0634c0.a.f3380r, true);
                    return true;
                }
                int i6 = -t5.getDownNestedPreScrollRange();
                if (i6 != 0) {
                    C0664b1.m3630q0(coordinatorLayout, C0634c0.a.f3380r, null, new C1517c(coordinatorLayout, t5, view, i6));
                    return true;
                }
            }
            return z5;
        }

        /* renamed from: W */
        private void m8405W(CoordinatorLayout coordinatorLayout, T t5, C0634c0.a aVar, boolean z5) {
            C0664b1.m3630q0(coordinatorLayout, aVar, null, new C1518d(t5, z5));
        }

        /* renamed from: X */
        private void m8406X(CoordinatorLayout coordinatorLayout, T t5, int i6, float f6) {
            int abs = Math.abs(mo8423M() - i6);
            float abs2 = Math.abs(f6);
            m8407Y(coordinatorLayout, t5, i6, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t5.getHeight()) + 1.0f) * 150.0f));
        }

        /* renamed from: Y */
        private void m8407Y(CoordinatorLayout coordinatorLayout, T t5, int i6, int i7) {
            int mo8423M = mo8423M();
            if (mo8423M == i6) {
                ValueAnimator valueAnimator = this.f6959m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f6959m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f6959m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f6959m = valueAnimator3;
                valueAnimator3.setInterpolator(C3008b.f13148e);
                this.f6959m.addUpdateListener(new C1515a(coordinatorLayout, t5));
            } else {
                valueAnimator2.cancel();
            }
            this.f6959m.setDuration(Math.min(i7, 600));
            this.f6959m.setIntValues(mo8423M, i6);
            this.f6959m.start();
        }

        /* renamed from: Z */
        private int m8408Z(int i6, int i7, int i8) {
            return i6 < (i7 + i8) / 2 ? i7 : i8;
        }

        /* renamed from: b0 */
        private boolean m8409b0(CoordinatorLayout coordinatorLayout, T t5, View view) {
            return t5.m8388l() && coordinatorLayout.getHeight() - view.getHeight() <= t5.getHeight();
        }

        /* renamed from: c0 */
        private static boolean m8410c0(int i6, int i7) {
            return (i6 & i7) == i7;
        }

        /* renamed from: d0 */
        private boolean m8411d0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (((LayoutParams) appBarLayout.getChildAt(i6).getLayoutParams()).f6980a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e0 */
        private void m8412e0(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (view.getScrollY() < view.getMeasuredHeight() * 0.1d) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        /* renamed from: f0 */
        private View m8413f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if ((childAt instanceof InterfaceC0733n0) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: g0 */
        private static View m8414g0(AppBarLayout appBarLayout, int i6) {
            int abs = Math.abs(i6);
            int childCount = appBarLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = appBarLayout.getChildAt(i7);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: h0 */
        private int m8415h0(T t5, int i6) {
            int childCount = t5.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = t5.getChildAt(i7);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m8410c0(layoutParams.m8448c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i8 = -i6;
                if (top <= i8 && bottom >= i8) {
                    return i7;
                }
            }
            return -1;
        }

        /* renamed from: i0 */
        private View m8416i0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if (((CoordinatorLayout.C0459e) childAt.getLayoutParams()).m2765f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: l0 */
        private int m8417l0(T t5, int i6) {
            int abs = Math.abs(i6);
            int childCount = t5.getChildCount();
            int i7 = 0;
            int i8 = 0;
            while (true) {
                if (i8 >= childCount) {
                    break;
                }
                View childAt = t5.getChildAt(i8);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator m8449d = layoutParams.m8449d();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i8++;
                } else if (m8449d != null) {
                    int m8448c = layoutParams.m8448c();
                    if ((m8448c & 1) != 0) {
                        i7 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((m8448c & 2) != 0) {
                            i7 -= C0664b1.m3559F(childAt);
                        }
                    }
                    if (C0664b1.m3551B(childAt)) {
                        i7 -= t5.getTopInset();
                    }
                    if (i7 > 0) {
                        float f6 = i7;
                        return Integer.signum(i6) * (childAt.getTop() + Math.round(f6 * m8449d.getInterpolation((abs - childAt.getTop()) / f6)));
                    }
                }
            }
            return i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: m0 */
        public /* synthetic */ boolean m8418m0(View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            m8412e0(keyEvent, view, appBarLayout);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n0 */
        public /* synthetic */ boolean m8419n0(View view, AppBarLayout appBarLayout, View view2, int i6, KeyEvent keyEvent) {
            m8412e0(keyEvent, view, appBarLayout);
            return false;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: M */
        int mo8423M() {
            return mo8444E() + this.f6957k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean mo8420H(T t5) {
            WeakReference<View> weakReference = this.f6961o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: j0, reason: merged with bridge method [inline-methods] */
        public int mo8421K(T t5) {
            return -t5.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int mo8422L(T t5) {
            return t5.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: o0, reason: merged with bridge method [inline-methods] */
        public void mo8424N(CoordinatorLayout coordinatorLayout, T t5) {
            m8397B0(coordinatorLayout, t5);
            if (t5.m8389p()) {
                t5.m8395z(t5.m8381C(m8413f0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: p0, reason: merged with bridge method [inline-methods] */
        public boolean mo2739l(CoordinatorLayout coordinatorLayout, final T t5, int i6) {
            int i7;
            boolean mo2739l = super.mo2739l(coordinatorLayout, t5, i6);
            int pendingAction = t5.getPendingAction();
            SavedState savedState = this.f6960n;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z5 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        i7 = -t5.getUpNestedPreScrollRange();
                        if (z5) {
                            m8406X(coordinatorLayout, t5, i7, 0.0f);
                        }
                        m8491P(coordinatorLayout, t5, i7);
                    } else if ((pendingAction & 1) != 0) {
                        if (z5) {
                            m8406X(coordinatorLayout, t5, 0, 0.0f);
                        }
                        m8491P(coordinatorLayout, t5, 0);
                    }
                }
            } else if (savedState.f6963g) {
                i7 = -t5.getTotalScrollRange();
                m8491P(coordinatorLayout, t5, i7);
            } else {
                if (!savedState.f6964h) {
                    View childAt = t5.getChildAt(savedState.f6965i);
                    m8491P(coordinatorLayout, t5, (-childAt.getBottom()) + (this.f6960n.f6967k ? C0664b1.m3559F(childAt) + t5.getTopInset() : Math.round(childAt.getHeight() * this.f6960n.f6966j)));
                }
                m8491P(coordinatorLayout, t5, 0);
            }
            t5.m8394w();
            this.f6960n = null;
            mo8445G(C3425a.m16976b(mo8444E(), -t5.getTotalScrollRange(), 0));
            m8399D0(coordinatorLayout, t5, mo8444E(), 0, true);
            t5.m8390s(mo8444E());
            m8398C0(coordinatorLayout, t5);
            final View m8413f0 = m8413f0(coordinatorLayout);
            if (m8413f0 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    m8413f0.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: com.google.android.material.appbar.c
                        @Override // android.view.View.OnUnhandledKeyEventListener
                        public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                            boolean m8418m0;
                            m8418m0 = AppBarLayout.BaseBehavior.this.m8418m0(m8413f0, t5, view, keyEvent);
                            return m8418m0;
                        }
                    });
                } else {
                    m8413f0.setOnKeyListener(new View.OnKeyListener() { // from class: com.google.android.material.appbar.d
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
                            boolean m8419n0;
                            m8419n0 = AppBarLayout.BaseBehavior.this.m8419n0(m8413f0, t5, view, i8, keyEvent);
                            return m8419n0;
                        }
                    });
                }
            }
            return mo2739l;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: q0, reason: merged with bridge method [inline-methods] */
        public boolean mo2740m(CoordinatorLayout coordinatorLayout, T t5, int i6, int i7, int i8, int i9) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0459e) t5.getLayoutParams())).height != -2) {
                return super.mo2740m(coordinatorLayout, t5, i6, i7, i8, i9);
            }
            coordinatorLayout.m2709N(t5, i6, i7, View.MeasureSpec.makeMeasureSpec(0, 0), i9);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void mo2744q(CoordinatorLayout coordinatorLayout, T t5, View view, int i6, int i7, int[] iArr, int i8) {
            int i9;
            int i10;
            if (i7 != 0) {
                if (i7 < 0) {
                    int i11 = -t5.getTotalScrollRange();
                    i9 = i11;
                    i10 = t5.getDownNestedPreScrollRange() + i11;
                } else {
                    i9 = -t5.getUpNestedPreScrollRange();
                    i10 = 0;
                }
                if (i9 != i10) {
                    iArr[1] = m8490O(coordinatorLayout, t5, i7, i9, i10);
                }
            }
            if (t5.m8389p()) {
                t5.m8395z(t5.m8381C(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void mo2747t(CoordinatorLayout coordinatorLayout, T t5, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            if (i9 < 0) {
                iArr[1] = m8490O(coordinatorLayout, t5, i9, -t5.getDownNestedScrollRange(), 0);
            }
            if (i9 == 0) {
                m8398C0(coordinatorLayout, t5);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public void mo2751x(CoordinatorLayout coordinatorLayout, T t5, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                m8438x0((SavedState) parcelable, true);
                super.mo2751x(coordinatorLayout, t5, this.f6960n.m4322f());
            } else {
                super.mo2751x(coordinatorLayout, t5, parcelable);
                this.f6960n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Parcelable mo2752y(CoordinatorLayout coordinatorLayout, T t5) {
            Parcelable mo2752y = super.mo2752y(coordinatorLayout, t5);
            SavedState m8439y0 = m8439y0(mo2752y, t5);
            return m8439y0 == null ? mo2752y : m8439y0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public boolean mo2724A(CoordinatorLayout coordinatorLayout, T t5, View view, View view2, int i6, int i7) {
            ValueAnimator valueAnimator;
            boolean z5 = (i6 & 2) != 0 && (t5.m8389p() || m8409b0(coordinatorLayout, t5, view));
            if (z5 && (valueAnimator = this.f6959m) != null) {
                valueAnimator.cancel();
            }
            this.f6961o = null;
            this.f6958l = i7;
            return z5;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: w0, reason: merged with bridge method [inline-methods] */
        public void mo2726C(CoordinatorLayout coordinatorLayout, T t5, View view, int i6) {
            if (this.f6958l == 0 || i6 == 1) {
                m8397B0(coordinatorLayout, t5);
                if (t5.m8389p()) {
                    t5.m8395z(t5.m8381C(view));
                }
            }
            this.f6961o = new WeakReference<>(view);
        }

        /* renamed from: x0 */
        void m8438x0(SavedState savedState, boolean z5) {
            if (this.f6960n == null || z5) {
                this.f6960n = savedState;
            }
        }

        /* renamed from: y0 */
        SavedState m8439y0(Parcelable parcelable, T t5) {
            int mo8444E = mo8444E();
            int childCount = t5.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = t5.getChildAt(i6);
                int bottom = childAt.getBottom() + mo8444E;
                if (childAt.getTop() + mo8444E <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f3591f;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z5 = mo8444E == 0;
                    savedState.f6964h = z5;
                    savedState.f6963g = !z5 && (-mo8444E) >= t5.getTotalScrollRange();
                    savedState.f6965i = i6;
                    savedState.f6967k = bottom == C0664b1.m3559F(childAt) + t5.getTopInset();
                    savedState.f6966j = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public int mo8425Q(CoordinatorLayout coordinatorLayout, T t5, int i6, int i7, int i8) {
            int mo8423M = mo8423M();
            int i9 = 0;
            if (i7 == 0 || mo8423M < i7 || mo8423M > i8) {
                this.f6957k = 0;
            } else {
                int m16976b = C3425a.m16976b(i6, i7, i8);
                if (mo8423M != m16976b) {
                    int m8417l0 = t5.m8387j() ? m8417l0(t5, m16976b) : m16976b;
                    boolean mo8445G = mo8445G(m8417l0);
                    int i10 = mo8423M - m16976b;
                    this.f6957k = m16976b - m8417l0;
                    if (mo8445G) {
                        while (i9 < t5.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) t5.getChildAt(i9).getLayoutParams();
                            AbstractC1521c m8447b = layoutParams.m8447b();
                            if (m8447b != null && (layoutParams.m8448c() & 1) != 0) {
                                m8447b.mo8461a(t5, t5.getChildAt(i9), mo8444E());
                            }
                            i9++;
                        }
                    }
                    if (!mo8445G && t5.m8387j()) {
                        coordinatorLayout.m2714p(t5);
                    }
                    t5.m8390s(mo8444E());
                    m8399D0(coordinatorLayout, t5, m16976b, m16976b < mo8423M ? -1 : 1, false);
                    i9 = i10;
                }
            }
            m8398C0(coordinatorLayout, t5);
            return i9;
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: D */
        public /* bridge */ /* synthetic */ boolean mo2727D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo2727D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: E */
        public /* bridge */ /* synthetic */ int mo8444E() {
            return super.mo8444E();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: G */
        public /* bridge */ /* synthetic */ boolean mo8445G(int i6) {
            return super.mo8445G(i6);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: k */
        public /* bridge */ /* synthetic */ boolean mo2738k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo2738k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: p0 */
        public /* bridge */ /* synthetic */ boolean mo2739l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6) {
            return super.mo2739l(coordinatorLayout, appBarLayout, i6);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: q0 */
        public /* bridge */ /* synthetic */ boolean mo2740m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7, int i8, int i9) {
            return super.mo2740m(coordinatorLayout, appBarLayout, i6, i7, i8, i9);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: r0 */
        public /* bridge */ /* synthetic */ void mo2744q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int[] iArr, int i8) {
            super.mo2744q(coordinatorLayout, appBarLayout, view, i6, i7, iArr, i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: s0 */
        public /* bridge */ /* synthetic */ void mo2747t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            super.mo2747t(coordinatorLayout, appBarLayout, view, i6, i7, i8, i9, i10, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: t0 */
        public /* bridge */ /* synthetic */ void mo2751x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo2751x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: u0 */
        public /* bridge */ /* synthetic */ Parcelable mo2752y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo2752y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: v0 */
        public /* bridge */ /* synthetic */ boolean mo2724A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i6, int i7) {
            return super.mo2724A(coordinatorLayout, appBarLayout, view, view2, i6, i7);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: w0 */
        public /* bridge */ /* synthetic */ void mo2726C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6) {
            super.mo2726C(coordinatorLayout, appBarLayout, view, i6);
        }
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f6980a;

        /* renamed from: b */
        private AbstractC1521c f6981b;

        /* renamed from: c */
        Interpolator f6982c;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f6980a = 1;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6980a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.AppBarLayout_Layout);
            this.f6980a = obtainStyledAttributes.getInt(C2979m.AppBarLayout_Layout_layout_scrollFlags, 0);
            m8451f(obtainStyledAttributes.getInt(C2979m.AppBarLayout_Layout_layout_scrollEffect, 0));
            int i6 = C2979m.AppBarLayout_Layout_layout_scrollInterpolator;
            if (obtainStyledAttributes.hasValue(i6)) {
                this.f6982c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i6, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6980a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6980a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6980a = 1;
        }

        /* renamed from: a */
        private AbstractC1521c m8446a(int i6) {
            if (i6 != 1) {
                return null;
            }
            return new C1522d();
        }

        /* renamed from: b */
        public AbstractC1521c m8447b() {
            return this.f6981b;
        }

        /* renamed from: c */
        public int m8448c() {
            return this.f6980a;
        }

        /* renamed from: d */
        public Interpolator m8449d() {
            return this.f6982c;
        }

        /* renamed from: e */
        boolean m8450e() {
            int i6 = this.f6980a;
            return (i6 & 1) == 1 && (i6 & 10) != 0;
        }

        /* renamed from: f */
        public void m8451f(int i6) {
            this.f6981b = m8446a(i6);
        }

        /* renamed from: g */
        public void m8452g(int i6) {
            this.f6980a = i6;
        }
    }

    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.ScrollingViewBehavior_Layout);
            m8497O(obtainStyledAttributes.getDimensionPixelSize(C2979m.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        /* renamed from: R */
        private static int m8453R(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior m2765f = ((CoordinatorLayout.C0459e) appBarLayout.getLayoutParams()).m2765f();
            if (m2765f instanceof BaseBehavior) {
                return ((BaseBehavior) m2765f).mo8423M();
            }
            return 0;
        }

        /* renamed from: S */
        private void m8454S(View view, View view2) {
            CoordinatorLayout.Behavior m2765f = ((CoordinatorLayout.C0459e) view2.getLayoutParams()).m2765f();
            if (m2765f instanceof BaseBehavior) {
                C0664b1.m3608f0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) m2765f).f6957k) + m8496M()) - m8494I(view2));
            }
        }

        /* renamed from: T */
        private void m8455T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m8389p()) {
                    appBarLayout.m8395z(appBarLayout.m8381C(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: J */
        float mo8457J(View view) {
            int i6;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int m8453R = m8453R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + m8453R > downNestedPreScrollRange) && (i6 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (m8453R / i6) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: L */
        int mo8458L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo8458L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo8456H(List<View> list) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = list.get(i6);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: e */
        public boolean mo2732e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: h */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m8454S(view, view2);
            m8455T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: i */
        public void mo2736i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C0664b1.m3626o0(coordinatorLayout, C0634c0.a.f3379q.m3494b());
                C0664b1.m3626o0(coordinatorLayout, C0634c0.a.f3380r.m3494b());
                C0664b1.m3638u0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo2739l(CoordinatorLayout coordinatorLayout, View view, int i6) {
            return super.mo2739l(coordinatorLayout, view, i6);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo2740m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
            return super.mo2740m(coordinatorLayout, view, i6, i7, i8, i9);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: w */
        public boolean mo2750w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z5) {
            AppBarLayout mo8456H = mo8456H(coordinatorLayout.m2720v(view));
            if (mo8456H != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f7033d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    mo8456H.setExpanded(false, !z5);
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    class C1519a implements InterfaceC0758s0 {
        C1519a() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            return AppBarLayout.this.m8391t(c0708i3);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    public interface InterfaceC1520b<T extends AppBarLayout> {
        /* renamed from: a */
        void mo8460a(T t5, int i6);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    public static abstract class AbstractC1521c {
        /* renamed from: a */
        public abstract void mo8461a(AppBarLayout appBarLayout, View view, float f6);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    public static class C1522d extends AbstractC1521c {

        /* renamed from: a */
        private final Rect f6984a = new Rect();

        /* renamed from: b */
        private final Rect f6985b = new Rect();

        /* renamed from: b */
        private static void m8462b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC1521c
        /* renamed from: a */
        public void mo8461a(AppBarLayout appBarLayout, View view, float f6) {
            m8462b(this.f6984a, appBarLayout, view);
            float abs = this.f6984a.top - Math.abs(f6);
            if (abs > 0.0f) {
                C0664b1.m3552B0(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float m16975a = 1.0f - C3425a.m16975a(Math.abs(abs / this.f6984a.height()), 0.0f, 1.0f);
            float height = (-abs) - ((this.f6984a.height() * 0.3f) * (1.0f - (m16975a * m16975a)));
            view.setTranslationY(height);
            view.getDrawingRect(this.f6985b);
            this.f6985b.offset(0, (int) (-height));
            C0664b1.m3552B0(view, this.f6985b);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    public interface InterfaceC1523e {
        /* renamed from: a */
        void m8463a(float f6, int i6);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$f */
    public interface InterfaceC1524f extends InterfaceC1520b<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.appBarLayoutStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppBarLayout(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int r4 = com.google.android.material.appbar.AppBarLayout.f6932C
            android.content.Context r10 = p040f3.C2441a.m13271c(r10, r11, r12, r4)
            r9.<init>(r10, r11, r12)
            r10 = -1
            r9.f6936f = r10
            r9.f6937g = r10
            r9.f6938h = r10
            r6 = 0
            r9.f6940j = r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.f6952v = r0
            android.content.Context r7 = r9.getContext()
            r0 = 1
            r9.setOrientation(r0)
            int r8 = android.os.Build.VERSION.SDK_INT
            android.view.ViewOutlineProvider r0 = r9.getOutlineProvider()
            android.view.ViewOutlineProvider r1 = android.view.ViewOutlineProvider.BACKGROUND
            if (r0 != r1) goto L2f
            com.google.android.material.appbar.C1539j.m8515a(r9)
        L2f:
            com.google.android.material.appbar.C1539j.m8517c(r9, r11, r12, r4)
            int[] r2 = p088m2.C2979m.AppBarLayout
            int[] r5 = new int[r6]
            r0 = r7
            r1 = r11
            r3 = r12
            android.content.res.TypedArray r11 = com.google.android.material.internal.C1690a0.m9678i(r0, r1, r2, r3, r4, r5)
            int r12 = p088m2.C2979m.AppBarLayout_android_background
            android.graphics.drawable.Drawable r12 = r11.getDrawable(r12)
            androidx.core.view.C0664b1.m3646y0(r9, r12)
            int r12 = p088m2.C2979m.AppBarLayout_liftOnScrollColor
            android.content.res.ColorStateList r12 = p004a3.C0014d.m102a(r7, r11, r12)
            r9.f6949s = r12
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.ColorDrawable
            if (r0 == 0) goto L78
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            android.graphics.drawable.ColorDrawable r0 = (android.graphics.drawable.ColorDrawable) r0
            d3.h r1 = new d3.h
            r1.<init>()
            int r0 = r0.getColor()
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.m12783b0(r0)
            if (r12 == 0) goto L72
            r9.m8373m(r1)
            goto L75
        L72:
            r9.m8374n(r7, r1)
        L75:
            androidx.core.view.C0664b1.m3646y0(r9, r1)
        L78:
            int r12 = p088m2.C2969c.motionDurationMedium2
            android.content.res.Resources r0 = r9.getResources()
            int r1 = p088m2.C2974h.app_bar_elevation_anim_duration
            int r0 = r0.getInteger(r1)
            int r12 = p164y2.C3488a.m17280f(r7, r12, r0)
            long r0 = (long) r12
            r9.f6953w = r0
            int r12 = p088m2.C2969c.motionEasingStandardInterpolator
            android.animation.TimeInterpolator r0 = p095n2.C3008b.f13144a
            android.animation.TimeInterpolator r12 = p164y2.C3488a.m17281g(r7, r12, r0)
            r9.f6954x = r12
            int r12 = p088m2.C2979m.AppBarLayout_expanded
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto La4
            boolean r12 = r11.getBoolean(r12, r6)
            r9.m8378x(r12, r6, r6)
        La4:
            int r12 = p088m2.C2979m.AppBarLayout_elevation
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Lb4
            int r12 = r11.getDimensionPixelSize(r12, r6)
            float r12 = (float) r12
            com.google.android.material.appbar.C1539j.m8516b(r9, r12)
        Lb4:
            r12 = 26
            if (r8 < r12) goto Ld6
            int r12 = p088m2.C2979m.AppBarLayout_android_keyboardNavigationCluster
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Lc7
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setKeyboardNavigationCluster(r12)
        Lc7:
            int r12 = p088m2.C2979m.AppBarLayout_android_touchscreenBlocksFocus
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Ld6
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setTouchscreenBlocksFocus(r12)
        Ld6:
            android.content.res.Resources r12 = r9.getResources()
            int r0 = p088m2.C2971e.design_appbar_elevation
            float r12 = r12.getDimension(r0)
            r9.f6933A = r12
            int r12 = p088m2.C2979m.AppBarLayout_liftOnScroll
            boolean r12 = r11.getBoolean(r12, r6)
            r9.f6946p = r12
            int r12 = p088m2.C2979m.AppBarLayout_liftOnScrollTargetViewId
            int r10 = r11.getResourceId(r12, r10)
            r9.f6947q = r10
            int r10 = p088m2.C2979m.AppBarLayout_statusBarForeground
            android.graphics.drawable.Drawable r10 = r11.getDrawable(r10)
            r9.setStatusBarForeground(r10)
            r11.recycle()
            com.google.android.material.appbar.AppBarLayout$a r10 = new com.google.android.material.appbar.AppBarLayout$a
            r10.<init>()
            androidx.core.view.C0664b1.m3568J0(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: B */
    private boolean m8364B() {
        return this.f6956z != null && getTopInset() > 0;
    }

    /* renamed from: D */
    private boolean m8365D() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || C0664b1.m3551B(childAt)) ? false : true;
    }

    /* renamed from: E */
    private void m8366E(float f6, float f7) {
        ValueAnimator valueAnimator = this.f6950t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f6, f7);
        this.f6950t = ofFloat;
        ofFloat.setDuration(this.f6953w);
        this.f6950t.setInterpolator(this.f6954x);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f6951u;
        if (animatorUpdateListener != null) {
            this.f6950t.addUpdateListener(animatorUpdateListener);
        }
        this.f6950t.start();
    }

    /* renamed from: F */
    private void m8367F() {
        setWillNotDraw(!m8364B());
    }

    /* renamed from: e */
    private void m8370e() {
        WeakReference<View> weakReference = this.f6948r;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f6948r = null;
    }

    /* renamed from: f */
    private View m8371f(View view) {
        int i6;
        if (this.f6948r == null && (i6 = this.f6947q) != -1) {
            View findViewById = view != null ? view.findViewById(i6) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f6947q);
            }
            if (findViewById != null) {
                this.f6948r = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f6948r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: k */
    private boolean m8372k() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((LayoutParams) getChildAt(i6).getLayoutParams()).m8450e()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    private void m8373m(final C2365h c2365h) {
        c2365h.setAlpha(this.f6945o ? 255 : 0);
        c2365h.m12783b0(this.f6949s);
        this.f6951u = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.this.m8376q(c2365h, valueAnimator);
            }
        };
    }

    /* renamed from: n */
    private void m8374n(Context context, final C2365h c2365h) {
        c2365h.m12776Q(context);
        this.f6951u = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.this.m8377r(c2365h, valueAnimator);
            }
        };
    }

    /* renamed from: o */
    private void m8375o() {
        Behavior behavior = this.f6934B;
        BaseBehavior.SavedState m8439y0 = (behavior == null || this.f6936f == -1 || this.f6940j != 0) ? null : behavior.m8439y0(AbsSavedState.f3591f, this);
        this.f6936f = -1;
        this.f6937g = -1;
        this.f6938h = -1;
        if (m8439y0 != null) {
            this.f6934B.m8438x0(m8439y0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void m8376q(C2365h c2365h, ValueAnimator valueAnimator) {
        int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c2365h.setAlpha(floatValue);
        for (InterfaceC1523e interfaceC1523e : this.f6952v) {
            if (c2365h.m12802x() != null) {
                interfaceC1523e.m8463a(0.0f, c2365h.m12802x().withAlpha(floatValue).getDefaultColor());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m8377r(C2365h c2365h, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c2365h.m12782a0(floatValue);
        Drawable drawable = this.f6956z;
        if (drawable instanceof C2365h) {
            ((C2365h) drawable).m12782a0(floatValue);
        }
        Iterator<InterfaceC1523e> it = this.f6952v.iterator();
        while (it.hasNext()) {
            it.next().m8463a(floatValue, c2365h.m12764A());
        }
    }

    /* renamed from: x */
    private void m8378x(boolean z5, boolean z6, boolean z7) {
        this.f6940j = (z5 ? 1 : 2) | (z6 ? 4 : 0) | (z7 ? 8 : 0);
        requestLayout();
    }

    /* renamed from: y */
    private boolean m8379y(boolean z5) {
        if (this.f6944n == z5) {
            return false;
        }
        this.f6944n = z5;
        refreshDrawableState();
        return true;
    }

    /* renamed from: A */
    boolean m8380A(boolean z5, boolean z6) {
        if (!z6 || this.f6945o == z5) {
            return false;
        }
        this.f6945o = z5;
        refreshDrawableState();
        if (!this.f6946p || !(getBackground() instanceof C2365h)) {
            return true;
        }
        if (this.f6949s != null) {
            m8366E(z5 ? 0.0f : 255.0f, z5 ? 255.0f : 0.0f);
            return true;
        }
        m8366E(z5 ? 0.0f : this.f6933A, z5 ? this.f6933A : 0.0f);
        return true;
    }

    /* renamed from: C */
    boolean m8381C(View view) {
        View m8371f = m8371f(view);
        if (m8371f != null) {
            view = m8371f;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    /* renamed from: c */
    public void m8382c(InterfaceC1520b interfaceC1520b) {
        if (this.f6942l == null) {
            this.f6942l = new ArrayList();
        }
        if (interfaceC1520b == null || this.f6942l.contains(interfaceC1520b)) {
            return;
        }
        this.f6942l.add(interfaceC1520b);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public void m8383d(InterfaceC1524f interfaceC1524f) {
        m8382c(interfaceC1524f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m8364B()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f6935c);
            this.f6956z.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f6956z;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC0456b
    public CoordinatorLayout.Behavior<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f6934B = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int i6;
        int m3559F;
        int i7 = this.f6937g;
        if (i7 != -1) {
            return i7;
        }
        int i8 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = layoutParams.f6980a;
                if ((i9 & 5) != 5) {
                    if (i8 > 0) {
                        break;
                    }
                } else {
                    int i10 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i9 & 8) != 0) {
                        m3559F = C0664b1.m3559F(childAt);
                    } else if ((i9 & 2) != 0) {
                        m3559F = measuredHeight - C0664b1.m3559F(childAt);
                    } else {
                        i6 = i10 + measuredHeight;
                        if (childCount == 0 && C0664b1.m3551B(childAt)) {
                            i6 = Math.min(i6, measuredHeight - getTopInset());
                        }
                        i8 += i6;
                    }
                    i6 = i10 + m3559F;
                    if (childCount == 0) {
                        i6 = Math.min(i6, measuredHeight - getTopInset());
                    }
                    i8 += i6;
                }
            }
        }
        int max = Math.max(0, i8);
        this.f6937g = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i6 = this.f6938h;
        if (i6 != -1) {
            return i6;
        }
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int i9 = layoutParams.f6980a;
                if ((i9 & 1) == 0) {
                    break;
                }
                i8 += measuredHeight;
                if ((i9 & 2) != 0) {
                    i8 -= C0664b1.m3559F(childAt);
                    break;
                }
            }
            i7++;
        }
        int max = Math.max(0, i8);
        this.f6938h = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f6947q;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int m3559F = C0664b1.m3559F(this);
        if (m3559F == 0) {
            int childCount = getChildCount();
            m3559F = childCount >= 1 ? C0664b1.m3559F(getChildAt(childCount - 1)) : 0;
            if (m3559F == 0) {
                return getHeight() / 3;
            }
        }
        return (m3559F * 2) + topInset;
    }

    int getPendingAction() {
        return this.f6940j;
    }

    public Drawable getStatusBarForeground() {
        return this.f6956z;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C0708i3 c0708i3 = this.f6941k;
        if (c0708i3 != null) {
            return c0708i3.m3895l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i6 = this.f6936f;
        if (i6 != -1) {
            return i6;
        }
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = layoutParams.f6980a;
                if ((i9 & 1) == 0) {
                    break;
                }
                i8 += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if (i7 == 0 && C0664b1.m3551B(childAt)) {
                    i8 -= getTopInset();
                }
                if ((i9 & 2) != 0) {
                    i8 -= C0664b1.m3559F(childAt);
                    break;
                }
            }
            i7++;
        }
        int max = Math.max(0, i8);
        this.f6936f = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* renamed from: j */
    boolean m8387j() {
        return this.f6939i;
    }

    /* renamed from: l */
    boolean m8388l() {
        return getTotalScrollRange() != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        if (this.f6955y == null) {
            this.f6955y = new int[4];
        }
        int[] iArr = this.f6955y;
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + iArr.length);
        boolean z5 = this.f6944n;
        int i7 = C2969c.state_liftable;
        if (!z5) {
            i7 = -i7;
        }
        iArr[0] = i7;
        iArr[1] = (z5 && this.f6945o) ? C2969c.state_lifted : -C2969c.state_lifted;
        int i8 = C2969c.state_collapsible;
        if (!z5) {
            i8 = -i8;
        }
        iArr[2] = i8;
        iArr[3] = (z5 && this.f6945o) ? C2969c.state_collapsed : -C2969c.state_collapsed;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m8370e();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        boolean z6 = true;
        if (C0664b1.m3551B(this) && m8365D()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C0664b1.m3608f0(getChildAt(childCount), topInset);
            }
        }
        m8375o();
        this.f6939i = false;
        int childCount2 = getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount2) {
                break;
            }
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).m8449d() != null) {
                this.f6939i = true;
                break;
            }
            i10++;
        }
        Drawable drawable = this.f6956z;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f6943m) {
            return;
        }
        if (!this.f6946p && !m8372k()) {
            z6 = false;
        }
        m8379y(z6);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i7);
        if (mode != 1073741824 && C0664b1.m3551B(this) && m8365D()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C3425a.m16976b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i7));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m8375o();
    }

    /* renamed from: p */
    public boolean m8389p() {
        return this.f6946p;
    }

    /* renamed from: s */
    void m8390s(int i6) {
        this.f6935c = i6;
        if (!willNotDraw()) {
            C0664b1.m3620l0(this);
        }
        List<InterfaceC1520b> list = this.f6942l;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                InterfaceC1520b interfaceC1520b = this.f6942l.get(i7);
                if (interfaceC1520b != null) {
                    interfaceC1520b.mo8460a(this, i6);
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2366i.m12811d(this, f6);
    }

    public void setExpanded(boolean z5) {
        setExpanded(z5, C0664b1.m3595Y(this));
    }

    public void setExpanded(boolean z5, boolean z6) {
        m8378x(z5, z6, true);
    }

    public void setLiftOnScroll(boolean z5) {
        this.f6946p = z5;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f6947q = -1;
        if (view == null) {
            m8370e();
        } else {
            this.f6948r = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i6) {
        this.f6947q = i6;
        m8370e();
    }

    public void setLiftableOverrideEnabled(boolean z5) {
        this.f6943m = z5;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i6) {
        if (i6 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i6);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f6956z;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f6956z = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f6956z.setState(getDrawableState());
                }
                C0537a.m3109m(this.f6956z, C0664b1.m3557E(this));
                this.f6956z.setVisible(getVisibility() == 0, false);
                this.f6956z.setCallback(this);
            }
            m8367F();
            C0664b1.m3620l0(this);
        }
    }

    public void setStatusBarForegroundColor(int i6) {
        setStatusBarForeground(new ColorDrawable(i6));
    }

    public void setStatusBarForegroundResource(int i6) {
        setStatusBarForeground(C2348a.m12578b(getContext(), i6));
    }

    @Deprecated
    public void setTargetElevation(float f6) {
        C1539j.m8516b(this, f6);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f6956z;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
    }

    /* renamed from: t */
    C0708i3 m8391t(C0708i3 c0708i3) {
        C0708i3 c0708i32 = C0664b1.m3551B(this) ? c0708i3 : null;
        if (!C0617c.m3349a(this.f6941k, c0708i32)) {
            this.f6941k = c0708i32;
            m8367F();
            requestLayout();
        }
        return c0708i3;
    }

    /* renamed from: u */
    public void m8392u(InterfaceC1520b interfaceC1520b) {
        List<InterfaceC1520b> list = this.f6942l;
        if (list == null || interfaceC1520b == null) {
            return;
        }
        list.remove(interfaceC1520b);
    }

    /* renamed from: v */
    public void m8393v(InterfaceC1524f interfaceC1524f) {
        m8392u(interfaceC1524f);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f6956z;
    }

    /* renamed from: w */
    void m8394w() {
        this.f6940j = 0;
    }

    /* renamed from: z */
    boolean m8395z(boolean z5) {
        return m8380A(z5, !this.f6943m);
    }
}
