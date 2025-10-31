package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C0328q2;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0621g;
import androidx.core.util.InterfaceC0619e;
import androidx.core.view.C0664b1;
import androidx.core.view.C0767u;
import androidx.core.view.C0793z0;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.widget.C0828t;
import androidx.viewpager.widget.AbstractC1266a;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.badge.C1541a;
import com.google.android.material.badge.C1542b;
import com.google.android.material.internal.C1698e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p011b3.C1343b;
import p022d.C2348a;
import p026d3.C2366i;
import p088m2.C2969c;
import p088m2.C2975i;
import p088m2.C2977k;
import p088m2.C2978l;
import p140u2.C3380d;

@ViewPager.InterfaceC1258e
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: e0 */
    private static final int f8661e0 = C2978l.Widget_Design_TabLayout;

    /* renamed from: f0 */
    private static final InterfaceC0619e<C1821g> f8662f0 = new C0621g(16);

    /* renamed from: A */
    private final int f8663A;

    /* renamed from: B */
    private final int f8664B;

    /* renamed from: C */
    private final int f8665C;

    /* renamed from: D */
    private int f8666D;

    /* renamed from: E */
    int f8667E;

    /* renamed from: F */
    int f8668F;

    /* renamed from: G */
    int f8669G;

    /* renamed from: H */
    int f8670H;

    /* renamed from: I */
    boolean f8671I;

    /* renamed from: J */
    boolean f8672J;

    /* renamed from: K */
    int f8673K;

    /* renamed from: L */
    int f8674L;

    /* renamed from: M */
    boolean f8675M;

    /* renamed from: N */
    private C1826c f8676N;

    /* renamed from: O */
    private final TimeInterpolator f8677O;

    /* renamed from: P */
    private InterfaceC1817c f8678P;

    /* renamed from: Q */
    private final ArrayList<InterfaceC1817c> f8679Q;

    /* renamed from: R */
    private InterfaceC1817c f8680R;

    /* renamed from: S */
    private ValueAnimator f8681S;

    /* renamed from: T */
    ViewPager f8682T;

    /* renamed from: U */
    private AbstractC1266a f8683U;

    /* renamed from: V */
    private DataSetObserver f8684V;

    /* renamed from: W */
    private C1822h f8685W;

    /* renamed from: a0 */
    private C1816b f8686a0;

    /* renamed from: b0 */
    private boolean f8687b0;

    /* renamed from: c */
    int f8688c;

    /* renamed from: c0 */
    private int f8689c0;

    /* renamed from: d0 */
    private final InterfaceC0619e<TabView> f8690d0;

    /* renamed from: f */
    private final ArrayList<C1821g> f8691f;

    /* renamed from: g */
    private C1821g f8692g;

    /* renamed from: h */
    final C1820f f8693h;

    /* renamed from: i */
    int f8694i;

    /* renamed from: j */
    int f8695j;

    /* renamed from: k */
    int f8696k;

    /* renamed from: l */
    int f8697l;

    /* renamed from: m */
    private final int f8698m;

    /* renamed from: n */
    private final int f8699n;

    /* renamed from: o */
    private int f8700o;

    /* renamed from: p */
    ColorStateList f8701p;

    /* renamed from: q */
    ColorStateList f8702q;

    /* renamed from: r */
    ColorStateList f8703r;

    /* renamed from: s */
    Drawable f8704s;

    /* renamed from: t */
    private int f8705t;

    /* renamed from: u */
    PorterDuff.Mode f8706u;

    /* renamed from: v */
    float f8707v;

    /* renamed from: w */
    float f8708w;

    /* renamed from: x */
    float f8709x;

    /* renamed from: y */
    final int f8710y;

    /* renamed from: z */
    int f8711z;

    public final class TabView extends LinearLayout {

        /* renamed from: c */
        private C1821g f8712c;

        /* renamed from: f */
        private TextView f8713f;

        /* renamed from: g */
        private ImageView f8714g;

        /* renamed from: h */
        private View f8715h;

        /* renamed from: i */
        private C1541a f8716i;

        /* renamed from: j */
        private View f8717j;

        /* renamed from: k */
        private TextView f8718k;

        /* renamed from: l */
        private ImageView f8719l;

        /* renamed from: m */
        private Drawable f8720m;

        /* renamed from: n */
        private int f8721n;

        /* renamed from: com.google.android.material.tabs.TabLayout$TabView$a */
        class ViewOnLayoutChangeListenerC1814a implements View.OnLayoutChangeListener {

            /* renamed from: a */
            final /* synthetic */ View f8723a;

            ViewOnLayoutChangeListenerC1814a(View view) {
                this.f8723a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                if (this.f8723a.getVisibility() == 0) {
                    TabView.this.m10529s(this.f8723a);
                }
            }
        }

        public TabView(Context context) {
            super(context);
            this.f8721n = 2;
            m10530u(context);
            C0664b1.m3570K0(this, TabLayout.this.f8694i, TabLayout.this.f8695j, TabLayout.this.f8696k, TabLayout.this.f8697l);
            setGravity(17);
            setOrientation(!TabLayout.this.f8671I ? 1 : 0);
            setClickable(true);
            C0664b1.m3572L0(this, C0793z0.m4111b(getContext(), 1002));
        }

        /* renamed from: f */
        private void m10517f(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1814a(view));
        }

        /* renamed from: g */
        private float m10518g(Layout layout, int i6, float f6) {
            return layout.getLineWidth(i6) * (f6 / layout.getPaint().getTextSize());
        }

        private C1541a getBadge() {
            return this.f8716i;
        }

        private C1541a getOrCreateBadge() {
            if (this.f8716i == null) {
                this.f8716i = C1541a.m8582c(getContext());
            }
            m10528r();
            C1541a c1541a = this.f8716i;
            if (c1541a != null) {
                return c1541a;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* renamed from: h */
        private void m10519h(boolean z5) {
            setClipChildren(z5);
            setClipToPadding(z5);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z5);
                viewGroup.setClipToPadding(z5);
            }
        }

        /* renamed from: i */
        private FrameLayout m10520i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m10521j(Canvas canvas) {
            Drawable drawable = this.f8720m;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f8720m.draw(canvas);
            }
        }

        /* renamed from: k */
        private FrameLayout m10522k(View view) {
            if ((view == this.f8714g || view == this.f8713f) && C1542b.f7106a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public boolean m10523l() {
            return this.f8716i != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: m */
        private void m10524m() {
            FrameLayout frameLayout;
            if (C1542b.f7106a) {
                frameLayout = m10520i();
                addView(frameLayout, 0);
            } else {
                frameLayout = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(C2975i.design_layout_tab_icon, (ViewGroup) frameLayout, false);
            this.f8714g = imageView;
            frameLayout.addView(imageView, 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: n */
        private void m10525n() {
            FrameLayout frameLayout;
            if (C1542b.f7106a) {
                frameLayout = m10520i();
                addView(frameLayout);
            } else {
                frameLayout = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C2975i.design_layout_tab_text, (ViewGroup) frameLayout, false);
            this.f8713f = textView;
            frameLayout.addView(textView);
        }

        /* renamed from: p */
        private void m10526p(View view) {
            if (m10523l() && view != null) {
                m10519h(false);
                C1542b.m8608a(this.f8716i, view, m10522k(view));
                this.f8715h = view;
            }
        }

        /* renamed from: q */
        private void m10527q() {
            if (m10523l()) {
                m10519h(true);
                View view = this.f8715h;
                if (view != null) {
                    C1542b.m8611d(this.f8716i, view);
                    this.f8715h = null;
                }
            }
        }

        /* renamed from: r */
        private void m10528r() {
            C1821g c1821g;
            View view;
            View view2;
            C1821g c1821g2;
            if (m10523l()) {
                if (this.f8717j == null) {
                    if (this.f8714g != null && (c1821g2 = this.f8712c) != null && c1821g2.m10556f() != null) {
                        View view3 = this.f8715h;
                        view = this.f8714g;
                        if (view3 != view) {
                            m10527q();
                            view2 = this.f8714g;
                            m10526p(view2);
                            return;
                        }
                        m10529s(view);
                        return;
                    }
                    if (this.f8713f != null && (c1821g = this.f8712c) != null && c1821g.m10558h() == 1) {
                        View view4 = this.f8715h;
                        view = this.f8713f;
                        if (view4 != view) {
                            m10527q();
                            view2 = this.f8713f;
                            m10526p(view2);
                            return;
                        }
                        m10529s(view);
                        return;
                    }
                }
                m10527q();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: s */
        public void m10529s(View view) {
            if (m10523l() && view == this.f8715h) {
                C1542b.m8612e(this.f8716i, view, m10522k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.drawable.RippleDrawable] */
        /* renamed from: u */
        public void m10530u(Context context) {
            int i6 = TabLayout.this.f8710y;
            if (i6 != 0) {
                Drawable m12578b = C2348a.m12578b(context, i6);
                this.f8720m = m12578b;
                if (m12578b != null && m12578b.isStateful()) {
                    this.f8720m.setState(getDrawableState());
                }
            } else {
                this.f8720m = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            if (TabLayout.this.f8703r != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList m7456a = C1343b.m7456a(TabLayout.this.f8703r);
                boolean z5 = TabLayout.this.f8675M;
                if (z5) {
                    gradientDrawable = null;
                }
                gradientDrawable = new RippleDrawable(m7456a, gradientDrawable, z5 ? null : gradientDrawable2);
            }
            C0664b1.m3646y0(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* renamed from: x */
        private void m10531x(TextView textView, ImageView imageView, boolean z5) {
            boolean z6;
            C1821g c1821g = this.f8712c;
            Drawable mutate = (c1821g == null || c1821g.m10556f() == null) ? null : C0537a.m3114r(this.f8712c.m10556f()).mutate();
            if (mutate != null) {
                C0537a.m3111o(mutate, TabLayout.this.f8702q);
                PorterDuff.Mode mode = TabLayout.this.f8706u;
                if (mode != null) {
                    C0537a.m3112p(mutate, mode);
                }
            }
            C1821g c1821g2 = this.f8712c;
            CharSequence m10559i = c1821g2 != null ? c1821g2.m10559i() : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z7 = !TextUtils.isEmpty(m10559i);
            if (textView != null) {
                z6 = z7 && this.f8712c.f8741g == 1;
                textView.setText(z7 ? m10559i : null);
                textView.setVisibility(z6 ? 0 : 8);
                if (z7) {
                    setVisibility(0);
                }
            } else {
                z6 = false;
            }
            if (z5 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int m9797e = (z6 && imageView.getVisibility() == 0) ? (int) C1698e0.m9797e(getContext(), 8) : 0;
                if (TabLayout.this.f8671I) {
                    if (m9797e != C0767u.m4061a(marginLayoutParams)) {
                        C0767u.m4063c(marginLayoutParams, m9797e);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (m9797e != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = m9797e;
                    C0767u.m4063c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C1821g c1821g3 = this.f8712c;
            CharSequence charSequence = c1821g3 != null ? c1821g3.f8738d : null;
            if (Build.VERSION.SDK_INT > 23) {
                if (!z7) {
                    m10559i = charSequence;
                }
                C0328q2.m1423a(this, m10559i);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f8720m;
            boolean z5 = false;
            if (drawable != null && drawable.isStateful()) {
                z5 = false | this.f8720m.setState(drawableState);
            }
            if (z5) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int getContentHeight() {
            View[] viewArr = {this.f8713f, this.f8714g, this.f8717j};
            int i6 = 0;
            int i7 = 0;
            boolean z5 = false;
            for (int i8 = 0; i8 < 3; i8++) {
                View view = viewArr[i8];
                if (view != null && view.getVisibility() == 0) {
                    i7 = z5 ? Math.min(i7, view.getTop()) : view.getTop();
                    i6 = z5 ? Math.max(i6, view.getBottom()) : view.getBottom();
                    z5 = true;
                }
            }
            return i6 - i7;
        }

        int getContentWidth() {
            View[] viewArr = {this.f8713f, this.f8714g, this.f8717j};
            int i6 = 0;
            int i7 = 0;
            boolean z5 = false;
            for (int i8 = 0; i8 < 3; i8++) {
                View view = viewArr[i8];
                if (view != null && view.getVisibility() == 0) {
                    i7 = z5 ? Math.min(i7, view.getLeft()) : view.getLeft();
                    i6 = z5 ? Math.max(i6, view.getRight()) : view.getRight();
                    z5 = true;
                }
            }
            return i6 - i7;
        }

        public C1821g getTab() {
            return this.f8712c;
        }

        /* renamed from: o */
        void m10532o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            C1541a c1541a = this.f8716i;
            if (c1541a != null && c1541a.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f8716i.m8601g()));
            }
            C0634c0 m3407I0 = C0634c0.m3407I0(accessibilityNodeInfo);
            m3407I0.m3460f0(C0634c0.c.m3499a(0, 1, this.f8712c.m10557g(), 1, false, isSelected()));
            if (isSelected()) {
                m3407I0.m3457d0(false);
                m3407I0.m3445T(C0634c0.a.f3371i);
            }
            m3407I0.m3487w0(getResources().getString(C2977k.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i6, int i7) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i6);
            int mode = View.MeasureSpec.getMode(i6);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i6 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f8711z, Integer.MIN_VALUE);
            }
            super.onMeasure(i6, i7);
            if (this.f8713f != null) {
                float f6 = TabLayout.this.f8707v;
                int i8 = this.f8721n;
                ImageView imageView = this.f8714g;
                boolean z5 = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f8713f;
                    if (textView != null && textView.getLineCount() > 1) {
                        f6 = TabLayout.this.f8709x;
                    }
                } else {
                    i8 = 1;
                }
                float textSize = this.f8713f.getTextSize();
                int lineCount = this.f8713f.getLineCount();
                int m4271d = C0828t.m4271d(this.f8713f);
                if (f6 != textSize || (m4271d >= 0 && i8 != m4271d)) {
                    if (TabLayout.this.f8670H == 1 && f6 > textSize && lineCount == 1 && ((layout = this.f8713f.getLayout()) == null || m10518g(layout, 0, f6) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z5 = false;
                    }
                    if (z5) {
                        this.f8713f.setTextSize(0, f6);
                        this.f8713f.setMaxLines(i8);
                        super.onMeasure(i6, i7);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f8712c == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f8712c.m10562l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z5) {
            if (isSelected() != z5) {
            }
            super.setSelected(z5);
            TextView textView = this.f8713f;
            if (textView != null) {
                textView.setSelected(z5);
            }
            ImageView imageView = this.f8714g;
            if (imageView != null) {
                imageView.setSelected(z5);
            }
            View view = this.f8717j;
            if (view != null) {
                view.setSelected(z5);
            }
        }

        void setTab(C1821g c1821g) {
            if (c1821g != this.f8712c) {
                this.f8712c = c1821g;
                m10533t();
            }
        }

        /* renamed from: t */
        final void m10533t() {
            m10535w();
            C1821g c1821g = this.f8712c;
            setSelected(c1821g != null && c1821g.m10560j());
        }

        /* renamed from: v */
        final void m10534v() {
            setOrientation(!TabLayout.this.f8671I ? 1 : 0);
            TextView textView = this.f8718k;
            if (textView == null && this.f8719l == null) {
                m10531x(this.f8713f, this.f8714g, true);
            } else {
                m10531x(textView, this.f8719l, false);
            }
        }

        /* renamed from: w */
        final void m10535w() {
            TextView textView;
            int i6;
            ViewParent parent;
            C1821g c1821g = this.f8712c;
            ImageView imageView = null;
            View m10555e = c1821g != null ? c1821g.m10555e() : null;
            if (m10555e != null) {
                ViewParent parent2 = m10555e.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(m10555e);
                    }
                    View view = this.f8717j;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f8717j);
                    }
                    addView(m10555e);
                }
                this.f8717j = m10555e;
                TextView textView2 = this.f8713f;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView2 = this.f8714g;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f8714g.setImageDrawable(null);
                }
                TextView textView3 = (TextView) m10555e.findViewById(R.id.text1);
                this.f8718k = textView3;
                if (textView3 != null) {
                    this.f8721n = C0828t.m4271d(textView3);
                }
                imageView = (ImageView) m10555e.findViewById(R.id.icon);
            } else {
                View view2 = this.f8717j;
                if (view2 != null) {
                    removeView(view2);
                    this.f8717j = null;
                }
                this.f8718k = null;
            }
            this.f8719l = imageView;
            if (this.f8717j == null) {
                if (this.f8714g == null) {
                    m10524m();
                }
                if (this.f8713f == null) {
                    m10525n();
                    this.f8721n = C0828t.m4271d(this.f8713f);
                }
                C0828t.m4282o(this.f8713f, TabLayout.this.f8698m);
                if (!isSelected() || TabLayout.this.f8700o == -1) {
                    textView = this.f8713f;
                    i6 = TabLayout.this.f8699n;
                } else {
                    textView = this.f8713f;
                    i6 = TabLayout.this.f8700o;
                }
                C0828t.m4282o(textView, i6);
                ColorStateList colorStateList = TabLayout.this.f8701p;
                if (colorStateList != null) {
                    this.f8713f.setTextColor(colorStateList);
                }
                m10531x(this.f8713f, this.f8714g, true);
                m10528r();
                m10517f(this.f8714g);
                m10517f(this.f8713f);
            } else {
                TextView textView4 = this.f8718k;
                if (textView4 != null || this.f8719l != null) {
                    m10531x(textView4, this.f8719l, false);
                }
            }
            if (c1821g == null || TextUtils.isEmpty(c1821g.f8738d)) {
                return;
            }
            setContentDescription(c1821g.f8738d);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    class C1815a implements ValueAnimator.AnimatorUpdateListener {
        C1815a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    private class C1816b implements ViewPager.InterfaceC1261h {

        /* renamed from: a */
        private boolean f8726a;

        C1816b() {
        }

        /* renamed from: a */
        void m10536a(boolean z5) {
            this.f8726a = z5;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1261h
        /* renamed from: d */
        public void mo7152d(ViewPager viewPager, AbstractC1266a abstractC1266a, AbstractC1266a abstractC1266a2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f8682T == viewPager) {
                tabLayout.m10504L(abstractC1266a2, this.f8726a);
            }
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    public interface InterfaceC1817c<T extends C1821g> {
        /* renamed from: a */
        void mo10537a(T t5);

        /* renamed from: b */
        void mo10538b(T t5);

        /* renamed from: c */
        void mo10539c(T t5);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    public interface InterfaceC1818d extends InterfaceC1817c<C1821g> {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    private class C1819e extends DataSetObserver {
        C1819e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m10498E();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m10498E();
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    class C1820f extends LinearLayout {

        /* renamed from: c */
        ValueAnimator f8729c;

        /* renamed from: f */
        private int f8730f;

        /* renamed from: com.google.android.material.tabs.TabLayout$f$a */
        class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ View f8732a;

            /* renamed from: b */
            final /* synthetic */ View f8733b;

            a(View view, View view2) {
                this.f8732a = view;
                this.f8733b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1820f.this.m10545j(this.f8732a, this.f8733b, valueAnimator.getAnimatedFraction());
            }
        }

        C1820f(Context context) {
            super(context);
            this.f8730f = -1;
            setWillNotDraw(false);
        }

        /* renamed from: e */
        private void m10542e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f8688c == -1) {
                tabLayout.f8688c = tabLayout.getSelectedTabPosition();
            }
            m10543f(TabLayout.this.f8688c);
        }

        /* renamed from: f */
        private void m10543f(int i6) {
            if (TabLayout.this.f8689c0 != 0) {
                return;
            }
            View childAt = getChildAt(i6);
            C1826c c1826c = TabLayout.this.f8676N;
            TabLayout tabLayout = TabLayout.this;
            c1826c.m10576c(tabLayout, childAt, tabLayout.f8704s);
            TabLayout.this.f8688c = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void m10544g() {
            m10543f(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m10545j(View view, View view2, float f6) {
            if (view != null && view.getWidth() > 0) {
                C1826c c1826c = TabLayout.this.f8676N;
                TabLayout tabLayout = TabLayout.this;
                c1826c.mo10573d(tabLayout, view, view2, f6, tabLayout.f8704s);
            } else {
                Drawable drawable = TabLayout.this.f8704s;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f8704s.getBounds().bottom);
            }
            C0664b1.m3620l0(this);
        }

        /* renamed from: k */
        private void m10546k(boolean z5, int i6, int i7) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f8688c == i6) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i6);
            if (childAt2 == null) {
                m10544g();
                return;
            }
            TabLayout.this.f8688c = i6;
            a aVar = new a(childAt, childAt2);
            if (!z5) {
                this.f8729c.removeAllUpdateListeners();
                this.f8729c.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f8729c = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f8677O);
            valueAnimator.setDuration(i7);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        /* renamed from: c */
        void m10547c(int i6, int i7) {
            ValueAnimator valueAnimator = this.f8729c;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f8688c != i6) {
                this.f8729c.cancel();
            }
            m10546k(true, i6, i7);
        }

        /* renamed from: d */
        boolean m10548d() {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (getChildAt(i6).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void draw(android.graphics.Canvas r6) {
            /*
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f8704s
                android.graphics.Rect r0 = r0.getBounds()
                int r0 = r0.height()
                if (r0 >= 0) goto L16
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f8704s
                int r0 = r0.getIntrinsicHeight()
            L16:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                int r1 = r1.f8669G
                if (r1 == 0) goto L37
                r2 = 1
                r3 = 2
                if (r1 == r2) goto L28
                r2 = 0
                if (r1 == r3) goto L41
                r0 = 3
                if (r1 == r0) goto L3d
                r0 = 0
                goto L41
            L28:
                int r1 = r5.getHeight()
                int r1 = r1 - r0
                int r2 = r1 / 2
                int r1 = r5.getHeight()
                int r1 = r1 + r0
                int r0 = r1 / 2
                goto L41
            L37:
                int r1 = r5.getHeight()
                int r2 = r1 - r0
            L3d:
                int r0 = r5.getHeight()
            L41:
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f8704s
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.width()
                if (r1 <= 0) goto L69
                com.google.android.material.tabs.TabLayout r1 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r1 = r1.f8704s
                android.graphics.Rect r1 = r1.getBounds()
                com.google.android.material.tabs.TabLayout r3 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r3 = r3.f8704s
                int r4 = r1.left
                int r1 = r1.right
                r3.setBounds(r4, r2, r1, r0)
                com.google.android.material.tabs.TabLayout r0 = com.google.android.material.tabs.TabLayout.this
                android.graphics.drawable.Drawable r0 = r0.f8704s
                r0.draw(r6)
            L69:
                super.draw(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.C1820f.draw(android.graphics.Canvas):void");
        }

        /* renamed from: h */
        void m10549h(int i6, float f6) {
            TabLayout.this.f8688c = Math.round(i6 + f6);
            ValueAnimator valueAnimator = this.f8729c;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f8729c.cancel();
            }
            m10545j(getChildAt(i6), getChildAt(i6 + 1), f6);
        }

        /* renamed from: i */
        void m10550i(int i6) {
            Rect bounds = TabLayout.this.f8704s.getBounds();
            TabLayout.this.f8704s.setBounds(bounds.left, 0, bounds.right, i6);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
            super.onLayout(z5, i6, i7, i8, i9);
            ValueAnimator valueAnimator = this.f8729c;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m10542e();
            } else {
                m10546k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i6, int i7) {
            super.onMeasure(i6, i7);
            if (View.MeasureSpec.getMode(i6) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z5 = true;
            if (tabLayout.f8667E == 1 || tabLayout.f8670H == 2) {
                int childCount = getChildCount();
                int i8 = 0;
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = getChildAt(i9);
                    if (childAt.getVisibility() == 0) {
                        i8 = Math.max(i8, childAt.getMeasuredWidth());
                    }
                }
                if (i8 <= 0) {
                    return;
                }
                if (i8 * childCount <= getMeasuredWidth() - (((int) C1698e0.m9797e(getContext(), 16)) * 2)) {
                    boolean z6 = false;
                    for (int i10 = 0; i10 < childCount; i10++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i10).getLayoutParams();
                        if (layoutParams.width != i8 || layoutParams.weight != 0.0f) {
                            layoutParams.width = i8;
                            layoutParams.weight = 0.0f;
                            z6 = true;
                        }
                    }
                    z5 = z6;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f8667E = 0;
                    tabLayout2.m10505P(false);
                }
                if (z5) {
                    super.onMeasure(i6, i7);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i6) {
            super.onRtlPropertiesChanged(i6);
            if (Build.VERSION.SDK_INT >= 23 || this.f8730f == i6) {
                return;
            }
            requestLayout();
            this.f8730f = i6;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    public static class C1821g {

        /* renamed from: a */
        private Object f8735a;

        /* renamed from: b */
        private Drawable f8736b;

        /* renamed from: c */
        private CharSequence f8737c;

        /* renamed from: d */
        private CharSequence f8738d;

        /* renamed from: f */
        private View f8740f;

        /* renamed from: h */
        public TabLayout f8742h;

        /* renamed from: i */
        public TabView f8743i;

        /* renamed from: e */
        private int f8739e = -1;

        /* renamed from: g */
        private int f8741g = 1;

        /* renamed from: j */
        private int f8744j = -1;

        /* renamed from: e */
        public View m10555e() {
            return this.f8740f;
        }

        /* renamed from: f */
        public Drawable m10556f() {
            return this.f8736b;
        }

        /* renamed from: g */
        public int m10557g() {
            return this.f8739e;
        }

        /* renamed from: h */
        public int m10558h() {
            return this.f8741g;
        }

        /* renamed from: i */
        public CharSequence m10559i() {
            return this.f8737c;
        }

        /* renamed from: j */
        public boolean m10560j() {
            TabLayout tabLayout = this.f8742h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.f8739e;
        }

        /* renamed from: k */
        void m10561k() {
            this.f8742h = null;
            this.f8743i = null;
            this.f8735a = null;
            this.f8736b = null;
            this.f8744j = -1;
            this.f8737c = null;
            this.f8738d = null;
            this.f8739e = -1;
            this.f8740f = null;
        }

        /* renamed from: l */
        public void m10562l() {
            TabLayout tabLayout = this.f8742h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m10502J(this);
        }

        /* renamed from: m */
        public C1821g m10563m(CharSequence charSequence) {
            this.f8738d = charSequence;
            m10569s();
            return this;
        }

        /* renamed from: n */
        public C1821g m10564n(int i6) {
            return m10565o(LayoutInflater.from(this.f8743i.getContext()).inflate(i6, (ViewGroup) this.f8743i, false));
        }

        /* renamed from: o */
        public C1821g m10565o(View view) {
            this.f8740f = view;
            m10569s();
            return this;
        }

        /* renamed from: p */
        public C1821g m10566p(Drawable drawable) {
            this.f8736b = drawable;
            TabLayout tabLayout = this.f8742h;
            if (tabLayout.f8667E == 1 || tabLayout.f8670H == 2) {
                tabLayout.m10505P(true);
            }
            m10569s();
            if (C1542b.f7106a && this.f8743i.m10523l() && this.f8743i.f8716i.isVisible()) {
                this.f8743i.invalidate();
            }
            return this;
        }

        /* renamed from: q */
        void m10567q(int i6) {
            this.f8739e = i6;
        }

        /* renamed from: r */
        public C1821g m10568r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f8738d) && !TextUtils.isEmpty(charSequence)) {
                this.f8743i.setContentDescription(charSequence);
            }
            this.f8737c = charSequence;
            m10569s();
            return this;
        }

        /* renamed from: s */
        void m10569s() {
            TabView tabView = this.f8743i;
            if (tabView != null) {
                tabView.m10533t();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    public static class C1822h implements ViewPager.InterfaceC1262i {

        /* renamed from: a */
        private final WeakReference<TabLayout> f8745a;

        /* renamed from: b */
        private int f8746b;

        /* renamed from: c */
        private int f8747c;

        public C1822h(TabLayout tabLayout) {
            this.f8745a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: a */
        public void mo7149a(int i6, float f6, int i7) {
            TabLayout tabLayout = this.f8745a.get();
            if (tabLayout != null) {
                int i8 = this.f8747c;
                tabLayout.setScrollPosition(i6, f6, i8 != 2 || this.f8746b == 1, (i8 == 2 && this.f8746b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: b */
        public void mo7150b(int i6) {
            this.f8746b = this.f8747c;
            this.f8747c = i6;
            TabLayout tabLayout = this.f8745a.get();
            if (tabLayout != null) {
                tabLayout.m10506Q(this.f8747c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1262i
        /* renamed from: c */
        public void mo7151c(int i6) {
            TabLayout tabLayout = this.f8745a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i6 || i6 >= tabLayout.getTabCount()) {
                return;
            }
            int i7 = this.f8747c;
            tabLayout.m10503K(tabLayout.m10495A(i6), i7 == 0 || (i7 == 2 && this.f8746b == 0));
        }

        /* renamed from: d */
        void m10570d() {
            this.f8747c = 0;
            this.f8746b = 0;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    public static class C1823i implements InterfaceC1818d {

        /* renamed from: a */
        private final ViewPager f8748a;

        public C1823i(ViewPager viewPager) {
            this.f8748a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC1817c
        /* renamed from: a */
        public void mo10537a(C1821g c1821g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC1817c
        /* renamed from: b */
        public void mo10538b(C1821g c1821g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC1817c
        /* renamed from: c */
        public void mo10539c(C1821g c1821g) {
            this.f8748a.setCurrentItem(c1821g.m10557g());
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2969c.tabStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TabLayout(android.content.Context r12, android.util.AttributeSet r13, int r14) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: B */
    private boolean m10469B() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    /* renamed from: I */
    private void m10470I(int i6) {
        TabView tabView = (TabView) this.f8693h.getChildAt(i6);
        this.f8693h.removeViewAt(i6);
        if (tabView != null) {
            tabView.m10532o();
            this.f8690d0.mo80a(tabView);
        }
        requestLayout();
    }

    /* renamed from: M */
    private void m10471M(ViewPager viewPager, boolean z5, boolean z6) {
        ViewPager viewPager2 = this.f8682T;
        if (viewPager2 != null) {
            C1822h c1822h = this.f8685W;
            if (c1822h != null) {
                viewPager2.m7177I(c1822h);
            }
            C1816b c1816b = this.f8686a0;
            if (c1816b != null) {
                this.f8682T.m7176H(c1816b);
            }
        }
        InterfaceC1817c interfaceC1817c = this.f8680R;
        if (interfaceC1817c != null) {
            m10501H(interfaceC1817c);
            this.f8680R = null;
        }
        if (viewPager != null) {
            this.f8682T = viewPager;
            if (this.f8685W == null) {
                this.f8685W = new C1822h(this);
            }
            this.f8685W.m10570d();
            viewPager.m7184c(this.f8685W);
            C1823i c1823i = new C1823i(viewPager);
            this.f8680R = c1823i;
            m10507g(c1823i);
            AbstractC1266a adapter = viewPager.getAdapter();
            if (adapter != null) {
                m10504L(adapter, z5);
            }
            if (this.f8686a0 == null) {
                this.f8686a0 = new C1816b();
            }
            this.f8686a0.m10536a(z5);
            viewPager.m7183b(this.f8686a0);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f8682T = null;
            m10504L(null, false);
        }
        this.f8687b0 = z6;
    }

    /* renamed from: N */
    private void m10472N() {
        int size = this.f8691f.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f8691f.get(i6).m10569s();
        }
    }

    /* renamed from: O */
    private void m10473O(LinearLayout.LayoutParams layoutParams) {
        float f6;
        if (this.f8670H == 1 && this.f8667E == 0) {
            layoutParams.width = 0;
            f6 = 1.0f;
        } else {
            layoutParams.width = -2;
            f6 = 0.0f;
        }
        layoutParams.weight = f6;
    }

    private int getDefaultHeight() {
        int size = this.f8691f.size();
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                C1821g c1821g = this.f8691f.get(i6);
                if (c1821g != null && c1821g.m10556f() != null && !TextUtils.isEmpty(c1821g.m10559i())) {
                    z5 = true;
                    break;
                }
                i6++;
            } else {
                break;
            }
        }
        return (!z5 || this.f8671I) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i6 = this.f8663A;
        if (i6 != -1) {
            return i6;
        }
        int i7 = this.f8670H;
        if (i7 == 0 || i7 == 2) {
            return this.f8665C;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f8693h.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: k */
    private void m10480k(TabItem tabItem) {
        C1821g m10497D = m10497D();
        CharSequence charSequence = tabItem.f8658c;
        if (charSequence != null) {
            m10497D.m10568r(charSequence);
        }
        Drawable drawable = tabItem.f8659f;
        if (drawable != null) {
            m10497D.m10566p(drawable);
        }
        int i6 = tabItem.f8660g;
        if (i6 != 0) {
            m10497D.m10564n(i6);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            m10497D.m10563m(tabItem.getContentDescription());
        }
        m10508h(m10497D);
    }

    /* renamed from: l */
    private void m10481l(C1821g c1821g) {
        TabView tabView = c1821g.f8743i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f8693h.addView(tabView, c1821g.m10557g(), m10489t());
    }

    /* renamed from: m */
    private void m10482m(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        m10480k((TabItem) view);
    }

    /* renamed from: n */
    private void m10483n(int i6) {
        if (i6 == -1) {
            return;
        }
        if (getWindowToken() == null || !C0664b1.m3595Y(this) || this.f8693h.m10548d()) {
            setScrollPosition(i6, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int m10486q = m10486q(i6, 0.0f);
        if (scrollX != m10486q) {
            m10494z();
            this.f8681S.setIntValues(scrollX, m10486q);
            this.f8681S.start();
        }
        this.f8693h.m10547c(i6, this.f8668F);
    }

    /* renamed from: o */
    private void m10484o(int i6) {
        C1820f c1820f;
        int i7;
        if (i6 != 0) {
            i7 = 1;
            if (i6 == 1) {
                c1820f = this.f8693h;
                c1820f.setGravity(i7);
            } else if (i6 != 2) {
                return;
            }
        } else {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        }
        c1820f = this.f8693h;
        i7 = 8388611;
        c1820f.setGravity(i7);
    }

    /* renamed from: p */
    private void m10485p() {
        int i6 = this.f8670H;
        C0664b1.m3570K0(this.f8693h, (i6 == 0 || i6 == 2) ? Math.max(0, this.f8666D - this.f8694i) : 0, 0, 0, 0);
        int i7 = this.f8670H;
        if (i7 == 0) {
            m10484o(this.f8667E);
        } else if (i7 == 1 || i7 == 2) {
            if (this.f8667E == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f8693h.setGravity(1);
        }
        m10505P(true);
    }

    /* renamed from: q */
    private int m10486q(int i6, float f6) {
        View childAt;
        int i7 = this.f8670H;
        if ((i7 != 0 && i7 != 2) || (childAt = this.f8693h.getChildAt(i6)) == null) {
            return 0;
        }
        int i8 = i6 + 1;
        View childAt2 = i8 < this.f8693h.getChildCount() ? this.f8693h.getChildAt(i8) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i9 = (int) ((width + width2) * 0.5f * f6);
        return C0664b1.m3557E(this) == 0 ? left + i9 : left - i9;
    }

    /* renamed from: r */
    private void m10487r(C1821g c1821g, int i6) {
        c1821g.m10567q(i6);
        this.f8691f.add(i6, c1821g);
        int size = this.f8691f.size();
        int i7 = -1;
        for (int i8 = i6 + 1; i8 < size; i8++) {
            if (this.f8691f.get(i8).m10557g() == this.f8688c) {
                i7 = i8;
            }
            this.f8691f.get(i8).m10567q(i8);
        }
        this.f8688c = i7;
    }

    /* renamed from: s */
    private static ColorStateList m10488s(int i6, int i7) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i7, i6});
    }

    private void setSelectedTabView(int i6) {
        int childCount = this.f8693h.getChildCount();
        if (i6 < childCount) {
            int i7 = 0;
            while (i7 < childCount) {
                View childAt = this.f8693h.getChildAt(i7);
                if ((i7 != i6 || childAt.isSelected()) && (i7 == i6 || !childAt.isSelected())) {
                    childAt.setSelected(i7 == i6);
                    childAt.setActivated(i7 == i6);
                } else {
                    childAt.setSelected(i7 == i6);
                    childAt.setActivated(i7 == i6);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).m10535w();
                    }
                }
                i7++;
            }
        }
    }

    /* renamed from: t */
    private LinearLayout.LayoutParams m10489t() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m10473O(layoutParams);
        return layoutParams;
    }

    /* renamed from: v */
    private TabView m10490v(C1821g c1821g) {
        InterfaceC0619e<TabView> interfaceC0619e = this.f8690d0;
        TabView mo81b = interfaceC0619e != null ? interfaceC0619e.mo81b() : null;
        if (mo81b == null) {
            mo81b = new TabView(getContext());
        }
        mo81b.setTab(c1821g);
        mo81b.setFocusable(true);
        mo81b.setMinimumWidth(getTabMinWidth());
        mo81b.setContentDescription(TextUtils.isEmpty(c1821g.f8738d) ? c1821g.f8737c : c1821g.f8738d);
        return mo81b;
    }

    /* renamed from: w */
    private void m10491w(C1821g c1821g) {
        for (int size = this.f8679Q.size() - 1; size >= 0; size--) {
            this.f8679Q.get(size).mo10537a(c1821g);
        }
    }

    /* renamed from: x */
    private void m10492x(C1821g c1821g) {
        for (int size = this.f8679Q.size() - 1; size >= 0; size--) {
            this.f8679Q.get(size).mo10539c(c1821g);
        }
    }

    /* renamed from: y */
    private void m10493y(C1821g c1821g) {
        for (int size = this.f8679Q.size() - 1; size >= 0; size--) {
            this.f8679Q.get(size).mo10538b(c1821g);
        }
    }

    /* renamed from: z */
    private void m10494z() {
        if (this.f8681S == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f8681S = valueAnimator;
            valueAnimator.setInterpolator(this.f8677O);
            this.f8681S.setDuration(this.f8668F);
            this.f8681S.addUpdateListener(new C1815a());
        }
    }

    /* renamed from: A */
    public C1821g m10495A(int i6) {
        if (i6 < 0 || i6 >= getTabCount()) {
            return null;
        }
        return this.f8691f.get(i6);
    }

    /* renamed from: C */
    public boolean m10496C() {
        return this.f8672J;
    }

    /* renamed from: D */
    public C1821g m10497D() {
        C1821g m10511u = m10511u();
        m10511u.f8742h = this;
        m10511u.f8743i = m10490v(m10511u);
        if (m10511u.f8744j != -1) {
            m10511u.f8743i.setId(m10511u.f8744j);
        }
        return m10511u;
    }

    /* renamed from: E */
    void m10498E() {
        int currentItem;
        m10500G();
        AbstractC1266a abstractC1266a = this.f8683U;
        if (abstractC1266a != null) {
            int mo7206e = abstractC1266a.mo7206e();
            for (int i6 = 0; i6 < mo7206e; i6++) {
                m10510j(m10497D().m10568r(this.f8683U.m7208g(i6)), false);
            }
            ViewPager viewPager = this.f8682T;
            if (viewPager == null || mo7206e <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m10502J(m10495A(currentItem));
        }
    }

    /* renamed from: F */
    protected boolean m10499F(C1821g c1821g) {
        return f8662f0.mo80a(c1821g);
    }

    /* renamed from: G */
    public void m10500G() {
        for (int childCount = this.f8693h.getChildCount() - 1; childCount >= 0; childCount--) {
            m10470I(childCount);
        }
        Iterator<C1821g> it = this.f8691f.iterator();
        while (it.hasNext()) {
            C1821g next = it.next();
            it.remove();
            next.m10561k();
            m10499F(next);
        }
        this.f8692g = null;
    }

    @Deprecated
    /* renamed from: H */
    public void m10501H(InterfaceC1817c interfaceC1817c) {
        this.f8679Q.remove(interfaceC1817c);
    }

    /* renamed from: J */
    public void m10502J(C1821g c1821g) {
        m10503K(c1821g, true);
    }

    /* renamed from: K */
    public void m10503K(C1821g c1821g, boolean z5) {
        C1821g c1821g2 = this.f8692g;
        if (c1821g2 == c1821g) {
            if (c1821g2 != null) {
                m10491w(c1821g);
                m10483n(c1821g.m10557g());
                return;
            }
            return;
        }
        int m10557g = c1821g != null ? c1821g.m10557g() : -1;
        if (z5) {
            if ((c1821g2 == null || c1821g2.m10557g() == -1) && m10557g != -1) {
                setScrollPosition(m10557g, 0.0f, true);
            } else {
                m10483n(m10557g);
            }
            if (m10557g != -1) {
                setSelectedTabView(m10557g);
            }
        }
        this.f8692g = c1821g;
        if (c1821g2 != null && c1821g2.f8742h != null) {
            m10493y(c1821g2);
        }
        if (c1821g != null) {
            m10492x(c1821g);
        }
    }

    /* renamed from: L */
    void m10504L(AbstractC1266a abstractC1266a, boolean z5) {
        DataSetObserver dataSetObserver;
        AbstractC1266a abstractC1266a2 = this.f8683U;
        if (abstractC1266a2 != null && (dataSetObserver = this.f8684V) != null) {
            abstractC1266a2.m7222u(dataSetObserver);
        }
        this.f8683U = abstractC1266a;
        if (z5 && abstractC1266a != null) {
            if (this.f8684V == null) {
                this.f8684V = new C1819e();
            }
            abstractC1266a.m7214m(this.f8684V);
        }
        m10498E();
    }

    /* renamed from: P */
    void m10505P(boolean z5) {
        for (int i6 = 0; i6 < this.f8693h.getChildCount(); i6++) {
            View childAt = this.f8693h.getChildAt(i6);
            childAt.setMinimumWidth(getTabMinWidth());
            m10473O((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z5) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: Q */
    void m10506Q(int i6) {
        this.f8689c0 = i6;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m10482m(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i6) {
        m10482m(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        m10482m(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m10482m(view);
    }

    @Deprecated
    /* renamed from: g */
    public void m10507g(InterfaceC1817c interfaceC1817c) {
        if (this.f8679Q.contains(interfaceC1817c)) {
            return;
        }
        this.f8679Q.add(interfaceC1817c);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        C1821g c1821g = this.f8692g;
        if (c1821g != null) {
            return c1821g.m10557g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f8691f.size();
    }

    public int getTabGravity() {
        return this.f8667E;
    }

    public ColorStateList getTabIconTint() {
        return this.f8702q;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f8674L;
    }

    public int getTabIndicatorGravity() {
        return this.f8669G;
    }

    int getTabMaxWidth() {
        return this.f8711z;
    }

    public int getTabMode() {
        return this.f8670H;
    }

    public ColorStateList getTabRippleColor() {
        return this.f8703r;
    }

    public Drawable getTabSelectedIndicator() {
        return this.f8704s;
    }

    public ColorStateList getTabTextColors() {
        return this.f8701p;
    }

    /* renamed from: h */
    public void m10508h(C1821g c1821g) {
        m10510j(c1821g, this.f8691f.isEmpty());
    }

    /* renamed from: i */
    public void m10509i(C1821g c1821g, int i6, boolean z5) {
        if (c1821g.f8742h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        m10487r(c1821g, i6);
        m10481l(c1821g);
        if (z5) {
            c1821g.m10562l();
        }
    }

    /* renamed from: j */
    public void m10510j(C1821g c1821g, boolean z5) {
        m10509i(c1821g, this.f8691f.size(), z5);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2366i.m12812e(this);
        if (this.f8682T == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m10471M((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f8687b0) {
            setupWithViewPager(null);
            this.f8687b0 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i6 = 0; i6 < this.f8693h.getChildCount(); i6++) {
            View childAt = this.f8693h.getChildAt(i6);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m10521j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m10469B() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r0 != 2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L29;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = com.google.android.material.internal.C1698e0.m9797e(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r0 = r0 + r8
            int r8 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r4)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f8664B
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = com.google.android.material.internal.C1698e0.m9797e(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f8711z = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Lad
            android.view.View r7 = r6.getChildAt(r4)
            int r0 = r6.f8670H
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto L8d
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L8d
        L80:
            r4 = 1
            goto L8d
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto L8d
            goto L80
        L8d:
            if (r4 == 0) goto Lad
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r7.getLayoutParams()
            int r1 = r1.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r0, r1)
            int r0 = r6.getMeasuredWidth()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            r7.measure(r0, r8)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.tabs.TabLayout.onMeasure(int, int):void");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m10469B()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        C2366i.m12811d(this, f6);
    }

    public void setInlineLabel(boolean z5) {
        if (this.f8671I != z5) {
            this.f8671I = z5;
            for (int i6 = 0; i6 < this.f8693h.getChildCount(); i6++) {
                View childAt = this.f8693h.getChildAt(i6);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m10534v();
                }
            }
            m10485p();
        }
    }

    public void setInlineLabelResource(int i6) {
        setInlineLabel(getResources().getBoolean(i6));
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC1817c interfaceC1817c) {
        InterfaceC1817c interfaceC1817c2 = this.f8678P;
        if (interfaceC1817c2 != null) {
            m10501H(interfaceC1817c2);
        }
        this.f8678P = interfaceC1817c;
        if (interfaceC1817c != null) {
            m10507g(interfaceC1817c);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(InterfaceC1818d interfaceC1818d) {
        setOnTabSelectedListener((InterfaceC1817c) interfaceC1818d);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m10494z();
        this.f8681S.addListener(animatorListener);
    }

    public void setScrollPosition(int i6, float f6, boolean z5) {
        setScrollPosition(i6, f6, z5, true);
    }

    public void setScrollPosition(int i6, float f6, boolean z5, boolean z6) {
        int round = Math.round(i6 + f6);
        if (round < 0 || round >= this.f8693h.getChildCount()) {
            return;
        }
        if (z6) {
            this.f8693h.m10549h(i6, f6);
        }
        ValueAnimator valueAnimator = this.f8681S;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f8681S.cancel();
        }
        scrollTo(i6 < 0 ? 0 : m10486q(i6, f6), 0);
        if (z5) {
            setSelectedTabView(round);
        }
    }

    public void setSelectedTabIndicator(int i6) {
        setSelectedTabIndicator(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = C0537a.m3114r(drawable).mutate();
        this.f8704s = mutate;
        C3380d.m16905j(mutate, this.f8705t);
        int i6 = this.f8673K;
        if (i6 == -1) {
            i6 = this.f8704s.getIntrinsicHeight();
        }
        this.f8693h.m10550i(i6);
    }

    public void setSelectedTabIndicatorColor(int i6) {
        this.f8705t = i6;
        C3380d.m16905j(this.f8704s, i6);
        m10505P(false);
    }

    public void setSelectedTabIndicatorGravity(int i6) {
        if (this.f8669G != i6) {
            this.f8669G = i6;
            C0664b1.m3620l0(this.f8693h);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i6) {
        this.f8673K = i6;
        this.f8693h.m10550i(i6);
    }

    public void setTabGravity(int i6) {
        if (this.f8667E != i6) {
            this.f8667E = i6;
            m10485p();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f8702q != colorStateList) {
            this.f8702q = colorStateList;
            m10472N();
        }
    }

    public void setTabIconTintResource(int i6) {
        setTabIconTint(C2348a.m12577a(getContext(), i6));
    }

    public void setTabIndicatorAnimationMode(int i6) {
        C1826c c1826c;
        this.f8674L = i6;
        if (i6 == 0) {
            c1826c = new C1826c();
        } else if (i6 == 1) {
            c1826c = new C1824a();
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException(i6 + " is not a valid TabIndicatorAnimationMode");
            }
            c1826c = new C1825b();
        }
        this.f8676N = c1826c;
    }

    public void setTabIndicatorFullWidth(boolean z5) {
        this.f8672J = z5;
        this.f8693h.m10544g();
        C0664b1.m3620l0(this.f8693h);
    }

    public void setTabMode(int i6) {
        if (i6 != this.f8670H) {
            this.f8670H = i6;
            m10485p();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f8703r != colorStateList) {
            this.f8703r = colorStateList;
            for (int i6 = 0; i6 < this.f8693h.getChildCount(); i6++) {
                View childAt = this.f8693h.getChildAt(i6);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m10530u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i6) {
        setTabRippleColor(C2348a.m12577a(getContext(), i6));
    }

    public void setTabTextColors(int i6, int i7) {
        setTabTextColors(m10488s(i6, i7));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f8701p != colorStateList) {
            this.f8701p = colorStateList;
            m10472N();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(AbstractC1266a abstractC1266a) {
        m10504L(abstractC1266a, false);
    }

    public void setUnboundedRipple(boolean z5) {
        if (this.f8675M != z5) {
            this.f8675M = z5;
            for (int i6 = 0; i6 < this.f8693h.getChildCount(); i6++) {
                View childAt = this.f8693h.getChildAt(i6);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m10530u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i6) {
        setUnboundedRipple(getResources().getBoolean(i6));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z5) {
        m10471M(viewPager, z5, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* renamed from: u */
    protected C1821g m10511u() {
        C1821g mo81b = f8662f0.mo81b();
        return mo81b == null ? new C1821g() : mo81b;
    }
}
