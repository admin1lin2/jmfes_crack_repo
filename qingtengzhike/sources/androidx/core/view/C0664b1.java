package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p071k.C2613g;
import p125s.C3310b;

@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: androidx.core.view.b1 */
/* loaded from: classes.dex */
public class C0664b1 {

    /* renamed from: c */
    private static Field f3404c;

    /* renamed from: e */
    private static ThreadLocal<Rect> f3406e;

    /* renamed from: a */
    private static final AtomicInteger f3402a = new AtomicInteger(1);

    /* renamed from: b */
    private static WeakHashMap<View, C0672c3> f3403b = null;

    /* renamed from: d */
    private static boolean f3405d = false;

    /* renamed from: f */
    private static final int[] f3407f = {C3310b.accessibility_custom_action_0, C3310b.accessibility_custom_action_1, C3310b.accessibility_custom_action_2, C3310b.accessibility_custom_action_3, C3310b.accessibility_custom_action_4, C3310b.accessibility_custom_action_5, C3310b.accessibility_custom_action_6, C3310b.accessibility_custom_action_7, C3310b.accessibility_custom_action_8, C3310b.accessibility_custom_action_9, C3310b.accessibility_custom_action_10, C3310b.accessibility_custom_action_11, C3310b.accessibility_custom_action_12, C3310b.accessibility_custom_action_13, C3310b.accessibility_custom_action_14, C3310b.accessibility_custom_action_15, C3310b.accessibility_custom_action_16, C3310b.accessibility_custom_action_17, C3310b.accessibility_custom_action_18, C3310b.accessibility_custom_action_19, C3310b.accessibility_custom_action_20, C3310b.accessibility_custom_action_21, C3310b.accessibility_custom_action_22, C3310b.accessibility_custom_action_23, C3310b.accessibility_custom_action_24, C3310b.accessibility_custom_action_25, C3310b.accessibility_custom_action_26, C3310b.accessibility_custom_action_27, C3310b.accessibility_custom_action_28, C3310b.accessibility_custom_action_29, C3310b.accessibility_custom_action_30, C3310b.accessibility_custom_action_31};

    /* renamed from: g */
    private static final InterfaceC0768u0 f3408g = new InterfaceC0768u0() { // from class: androidx.core.view.a1
        @Override // androidx.core.view.InterfaceC0768u0
        /* renamed from: a */
        public final C0668c mo902a(C0668c c0668c) {
            C0668c m3602c0;
            m3602c0 = C0664b1.m3602c0(c0668c);
            return m3602c0;
        }
    };

    /* renamed from: h */
    private static final e f3409h = new e();

    /* renamed from: androidx.core.view.b1$a */
    class a extends f<Boolean> {
        a(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean mo3649d(View view) {
            return Boolean.valueOf(q.m3772d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3650e(View view, Boolean bool) {
            q.m3777i(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo3651h(Boolean bool, Boolean bool2) {
            return !m3671a(bool, bool2);
        }
    }

    /* renamed from: androidx.core.view.b1$b */
    class b extends f<CharSequence> {
        b(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence mo3649d(View view) {
            return q.m3770b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3650e(View view, CharSequence charSequence) {
            q.m3776h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo3651h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: androidx.core.view.b1$c */
    class c extends f<CharSequence> {
        c(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence mo3649d(View view) {
            return s.m3782a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3650e(View view, CharSequence charSequence) {
            s.m3784c(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo3651h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* renamed from: androidx.core.view.b1$d */
    class d extends f<Boolean> {
        d(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean mo3649d(View view) {
            return Boolean.valueOf(q.m3771c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo3650e(View view, Boolean bool) {
            q.m3775g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C0664b1.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean mo3651h(Boolean bool, Boolean bool2) {
            return !m3671a(bool, bool2);
        }
    }

    /* renamed from: androidx.core.view.b1$e */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: c */
        private final WeakHashMap<View, Boolean> f3410c = new WeakHashMap<>();

        e() {
        }

        /* renamed from: b */
        private void m3664b(View view, boolean z5) {
            boolean z6 = view.isShown() && view.getWindowVisibility() == 0;
            if (z5 != z6) {
                C0664b1.m3604d0(view, z6 ? 16 : 32);
                this.f3410c.put(view, Boolean.valueOf(z6));
            }
        }

        /* renamed from: c */
        private void m3665c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* renamed from: e */
        private void m3666e(View view) {
            h.m3689o(view.getViewTreeObserver(), this);
        }

        /* renamed from: a */
        void m3667a(View view) {
            this.f3410c.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (k.m3709b(view)) {
                m3665c(view);
            }
        }

        /* renamed from: d */
        void m3668d(View view) {
            this.f3410c.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m3666e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f3410c.entrySet()) {
                    m3664b(entry.getKey(), entry.getValue().booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m3665c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: androidx.core.view.b1$f */
    static abstract class f<T> {

        /* renamed from: a */
        private final int f3411a;

        /* renamed from: b */
        private final Class<T> f3412b;

        /* renamed from: c */
        private final int f3413c;

        /* renamed from: d */
        private final int f3414d;

        f(int i6, Class<T> cls, int i7) {
            this(i6, cls, 0, i7);
        }

        f(int i6, Class<T> cls, int i7, int i8) {
            this.f3411a = i6;
            this.f3412b = cls;
            this.f3414d = i7;
            this.f3413c = i8;
        }

        /* renamed from: b */
        private boolean m3669b() {
            return true;
        }

        /* renamed from: c */
        private boolean m3670c() {
            return Build.VERSION.SDK_INT >= this.f3413c;
        }

        /* renamed from: a */
        boolean m3671a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* renamed from: d */
        abstract T mo3649d(View view);

        /* renamed from: e */
        abstract void mo3650e(View view, T t5);

        /* renamed from: f */
        T m3672f(View view) {
            if (m3670c()) {
                return mo3649d(view);
            }
            if (!m3669b()) {
                return null;
            }
            T t5 = (T) view.getTag(this.f3411a);
            if (this.f3412b.isInstance(t5)) {
                return t5;
            }
            return null;
        }

        /* renamed from: g */
        void m3673g(View view, T t5) {
            if (m3670c()) {
                mo3650e(view, t5);
            } else if (m3669b() && mo3651h(m3672f(view), t5)) {
                C0664b1.m3619l(view);
                view.setTag(this.f3411a, t5);
                C0664b1.m3604d0(view, this.f3414d);
            }
        }

        /* renamed from: h */
        abstract boolean mo3651h(T t5, T t6);
    }

    /* renamed from: androidx.core.view.b1$g */
    static class g {
        /* renamed from: a */
        static boolean m3674a(View view) {
            return view.hasOnClickListeners();
        }
    }

    /* renamed from: androidx.core.view.b1$h */
    static class h {
        /* renamed from: a */
        static AccessibilityNodeProvider m3675a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        /* renamed from: b */
        static boolean m3676b(View view) {
            return view.getFitsSystemWindows();
        }

        /* renamed from: c */
        static int m3677c(View view) {
            return view.getImportantForAccessibility();
        }

        /* renamed from: d */
        static int m3678d(View view) {
            return view.getMinimumHeight();
        }

        /* renamed from: e */
        static int m3679e(View view) {
            return view.getMinimumWidth();
        }

        /* renamed from: f */
        static ViewParent m3680f(View view) {
            return view.getParentForAccessibility();
        }

        /* renamed from: g */
        static int m3681g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        /* renamed from: h */
        static boolean m3682h(View view) {
            return view.hasOverlappingRendering();
        }

        /* renamed from: i */
        static boolean m3683i(View view) {
            return view.hasTransientState();
        }

        /* renamed from: j */
        static boolean m3684j(View view, int i6, Bundle bundle) {
            return view.performAccessibilityAction(i6, bundle);
        }

        /* renamed from: k */
        static void m3685k(View view) {
            view.postInvalidateOnAnimation();
        }

        /* renamed from: l */
        static void m3686l(View view, int i6, int i7, int i8, int i9) {
            view.postInvalidateOnAnimation(i6, i7, i8, i9);
        }

        /* renamed from: m */
        static void m3687m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        /* renamed from: n */
        static void m3688n(View view, Runnable runnable, long j6) {
            view.postOnAnimationDelayed(runnable, j6);
        }

        /* renamed from: o */
        static void m3689o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        /* renamed from: p */
        static void m3690p(View view) {
            view.requestFitSystemWindows();
        }

        /* renamed from: q */
        static void m3691q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        /* renamed from: r */
        static void m3692r(View view, boolean z5) {
            view.setHasTransientState(z5);
        }

        /* renamed from: s */
        static void m3693s(View view, int i6) {
            view.setImportantForAccessibility(i6);
        }
    }

    /* renamed from: androidx.core.view.b1$i */
    static class i {
        /* renamed from: a */
        static int m3694a() {
            return View.generateViewId();
        }

        /* renamed from: b */
        static Display m3695b(View view) {
            return view.getDisplay();
        }

        /* renamed from: c */
        static int m3696c(View view) {
            return view.getLabelFor();
        }

        /* renamed from: d */
        static int m3697d(View view) {
            return view.getLayoutDirection();
        }

        /* renamed from: e */
        static int m3698e(View view) {
            return view.getPaddingEnd();
        }

        /* renamed from: f */
        static int m3699f(View view) {
            return view.getPaddingStart();
        }

        /* renamed from: g */
        static boolean m3700g(View view) {
            return view.isPaddingRelative();
        }

        /* renamed from: h */
        static void m3701h(View view, int i6) {
            view.setLabelFor(i6);
        }

        /* renamed from: i */
        static void m3702i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        /* renamed from: j */
        static void m3703j(View view, int i6) {
            view.setLayoutDirection(i6);
        }

        /* renamed from: k */
        static void m3704k(View view, int i6, int i7, int i8, int i9) {
            view.setPaddingRelative(i6, i7, i8, i9);
        }
    }

    /* renamed from: androidx.core.view.b1$j */
    static class j {
        /* renamed from: a */
        static Rect m3705a(View view) {
            return view.getClipBounds();
        }

        /* renamed from: b */
        static boolean m3706b(View view) {
            return view.isInLayout();
        }

        /* renamed from: c */
        static void m3707c(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* renamed from: androidx.core.view.b1$k */
    static class k {
        /* renamed from: a */
        static int m3708a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        /* renamed from: b */
        static boolean m3709b(View view) {
            return view.isAttachedToWindow();
        }

        /* renamed from: c */
        static boolean m3710c(View view) {
            return view.isLaidOut();
        }

        /* renamed from: d */
        static boolean m3711d(View view) {
            return view.isLayoutDirectionResolved();
        }

        /* renamed from: e */
        static void m3712e(ViewParent viewParent, View view, View view2, int i6) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i6);
        }

        /* renamed from: f */
        static void m3713f(View view, int i6) {
            view.setAccessibilityLiveRegion(i6);
        }

        /* renamed from: g */
        static void m3714g(AccessibilityEvent accessibilityEvent, int i6) {
            accessibilityEvent.setContentChangeTypes(i6);
        }
    }

    /* renamed from: androidx.core.view.b1$l */
    static class l {
        /* renamed from: a */
        static WindowInsets m3715a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* renamed from: b */
        static WindowInsets m3716b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* renamed from: c */
        static void m3717c(View view) {
            view.requestApplyInsets();
        }
    }

    /* renamed from: androidx.core.view.b1$m */
    private static class m {

        /* renamed from: androidx.core.view.b1$m$a */
        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a */
            C0708i3 f3415a = null;

            /* renamed from: b */
            final /* synthetic */ View f3416b;

            /* renamed from: c */
            final /* synthetic */ InterfaceC0758s0 f3417c;

            a(View view, InterfaceC0758s0 interfaceC0758s0) {
                this.f3416b = view;
                this.f3417c = interfaceC0758s0;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C0708i3 m3883x = C0708i3.m3883x(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    m.m3718a(windowInsets, this.f3416b);
                    if (m3883x.equals(this.f3415a)) {
                        return this.f3417c.mo417a(view, m3883x).m3904v();
                    }
                }
                this.f3415a = m3883x;
                C0708i3 mo417a = this.f3417c.mo417a(view, m3883x);
                if (i6 >= 30) {
                    return mo417a.m3904v();
                }
                C0664b1.m3632r0(view);
                return mo417a.m3904v();
            }
        }

        /* renamed from: a */
        static void m3718a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C3310b.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* renamed from: b */
        static C0708i3 m3719b(View view, C0708i3 c0708i3, Rect rect) {
            WindowInsets m3904v = c0708i3.m3904v();
            if (m3904v != null) {
                return C0708i3.m3883x(view.computeSystemWindowInsets(m3904v, rect), view);
            }
            rect.setEmpty();
            return c0708i3;
        }

        /* renamed from: c */
        static boolean m3720c(View view, float f6, float f7, boolean z5) {
            return view.dispatchNestedFling(f6, f7, z5);
        }

        /* renamed from: d */
        static boolean m3721d(View view, float f6, float f7) {
            return view.dispatchNestedPreFling(f6, f7);
        }

        /* renamed from: e */
        static boolean m3722e(View view, int i6, int i7, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i6, i7, iArr, iArr2);
        }

        /* renamed from: f */
        static boolean m3723f(View view, int i6, int i7, int i8, int i9, int[] iArr) {
            return view.dispatchNestedScroll(i6, i7, i8, i9, iArr);
        }

        /* renamed from: g */
        static ColorStateList m3724g(View view) {
            return view.getBackgroundTintList();
        }

        /* renamed from: h */
        static PorterDuff.Mode m3725h(View view) {
            return view.getBackgroundTintMode();
        }

        /* renamed from: i */
        static float m3726i(View view) {
            return view.getElevation();
        }

        /* renamed from: j */
        public static C0708i3 m3727j(View view) {
            return C0708i3.a.m3905a(view);
        }

        /* renamed from: k */
        static String m3728k(View view) {
            return view.getTransitionName();
        }

        /* renamed from: l */
        static float m3729l(View view) {
            return view.getTranslationZ();
        }

        /* renamed from: m */
        static float m3730m(View view) {
            return view.getZ();
        }

        /* renamed from: n */
        static boolean m3731n(View view) {
            return view.hasNestedScrollingParent();
        }

        /* renamed from: o */
        static boolean m3732o(View view) {
            return view.isImportantForAccessibility();
        }

        /* renamed from: p */
        static boolean m3733p(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* renamed from: q */
        static void m3734q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* renamed from: r */
        static void m3735r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* renamed from: s */
        static void m3736s(View view, float f6) {
            view.setElevation(f6);
        }

        /* renamed from: t */
        static void m3737t(View view, boolean z5) {
            view.setNestedScrollingEnabled(z5);
        }

        /* renamed from: u */
        static void m3738u(View view, InterfaceC0758s0 interfaceC0758s0) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C3310b.tag_on_apply_window_listener, interfaceC0758s0);
            }
            if (interfaceC0758s0 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C3310b.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, interfaceC0758s0));
            }
        }

        /* renamed from: v */
        static void m3739v(View view, String str) {
            view.setTransitionName(str);
        }

        /* renamed from: w */
        static void m3740w(View view, float f6) {
            view.setTranslationZ(f6);
        }

        /* renamed from: x */
        static void m3741x(View view, float f6) {
            view.setZ(f6);
        }

        /* renamed from: y */
        static boolean m3742y(View view, int i6) {
            return view.startNestedScroll(i6);
        }

        /* renamed from: z */
        static void m3743z(View view) {
            view.stopNestedScroll();
        }
    }

    /* renamed from: androidx.core.view.b1$n */
    private static class n {
        /* renamed from: a */
        public static C0708i3 m3744a(View view) {
            WindowInsets rootWindowInsets;
            rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C0708i3 m3882w = C0708i3.m3882w(rootWindowInsets);
            m3882w.m3902t(m3882w);
            m3882w.m3887d(view.getRootView());
            return m3882w;
        }

        /* renamed from: b */
        static int m3745b(View view) {
            int scrollIndicators;
            scrollIndicators = view.getScrollIndicators();
            return scrollIndicators;
        }

        /* renamed from: c */
        static void m3746c(View view, int i6) {
            view.setScrollIndicators(i6);
        }

        /* renamed from: d */
        static void m3747d(View view, int i6, int i7) {
            view.setScrollIndicators(i6, i7);
        }
    }

    /* renamed from: androidx.core.view.b1$o */
    static class o {
        /* renamed from: a */
        static void m3748a(View view) {
            view.cancelDragAndDrop();
        }

        /* renamed from: b */
        static void m3749b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        /* renamed from: c */
        static void m3750c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        /* renamed from: d */
        static void m3751d(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        /* renamed from: e */
        static boolean m3752e(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i6) {
            boolean startDragAndDrop;
            startDragAndDrop = view.startDragAndDrop(clipData, dragShadowBuilder, obj, i6);
            return startDragAndDrop;
        }

        /* renamed from: f */
        static void m3753f(View view, View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* renamed from: androidx.core.view.b1$p */
    static class p {
        /* renamed from: a */
        static void m3754a(View view, Collection<View> collection, int i6) {
            view.addKeyboardNavigationClusters(collection, i6);
        }

        /* renamed from: b */
        static int m3755b(View view) {
            int importantForAutofill;
            importantForAutofill = view.getImportantForAutofill();
            return importantForAutofill;
        }

        /* renamed from: c */
        static int m3756c(View view) {
            int nextClusterForwardId;
            nextClusterForwardId = view.getNextClusterForwardId();
            return nextClusterForwardId;
        }

        /* renamed from: d */
        static boolean m3757d(View view) {
            boolean hasExplicitFocusable;
            hasExplicitFocusable = view.hasExplicitFocusable();
            return hasExplicitFocusable;
        }

        /* renamed from: e */
        static boolean m3758e(View view) {
            boolean isFocusedByDefault;
            isFocusedByDefault = view.isFocusedByDefault();
            return isFocusedByDefault;
        }

        /* renamed from: f */
        static boolean m3759f(View view) {
            boolean isImportantForAutofill;
            isImportantForAutofill = view.isImportantForAutofill();
            return isImportantForAutofill;
        }

        /* renamed from: g */
        static boolean m3760g(View view) {
            boolean isKeyboardNavigationCluster;
            isKeyboardNavigationCluster = view.isKeyboardNavigationCluster();
            return isKeyboardNavigationCluster;
        }

        /* renamed from: h */
        static View m3761h(View view, View view2, int i6) {
            View keyboardNavigationClusterSearch;
            keyboardNavigationClusterSearch = view.keyboardNavigationClusterSearch(view2, i6);
            return keyboardNavigationClusterSearch;
        }

        /* renamed from: i */
        static boolean m3762i(View view) {
            boolean restoreDefaultFocus;
            restoreDefaultFocus = view.restoreDefaultFocus();
            return restoreDefaultFocus;
        }

        /* renamed from: j */
        static void m3763j(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        /* renamed from: k */
        static void m3764k(View view, boolean z5) {
            view.setFocusedByDefault(z5);
        }

        /* renamed from: l */
        static void m3765l(View view, int i6) {
            view.setImportantForAutofill(i6);
        }

        /* renamed from: m */
        static void m3766m(View view, boolean z5) {
            view.setKeyboardNavigationCluster(z5);
        }

        /* renamed from: n */
        static void m3767n(View view, int i6) {
            view.setNextClusterForwardId(i6);
        }

        /* renamed from: o */
        static void m3768o(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* renamed from: androidx.core.view.b1$q */
    static class q {
        /* renamed from: a */
        static void m3769a(View view, final v vVar) {
            int i6 = C3310b.tag_unhandled_key_listeners;
            C2613g c2613g = (C2613g) view.getTag(i6);
            if (c2613g == null) {
                c2613g = new C2613g();
                view.setTag(i6, c2613g);
            }
            Objects.requireNonNull(vVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.j2
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return C0664b1.v.this.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            c2613g.put(vVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        /* renamed from: b */
        static CharSequence m3770b(View view) {
            CharSequence accessibilityPaneTitle;
            accessibilityPaneTitle = view.getAccessibilityPaneTitle();
            return accessibilityPaneTitle;
        }

        /* renamed from: c */
        static boolean m3771c(View view) {
            boolean isAccessibilityHeading;
            isAccessibilityHeading = view.isAccessibilityHeading();
            return isAccessibilityHeading;
        }

        /* renamed from: d */
        static boolean m3772d(View view) {
            boolean isScreenReaderFocusable;
            isScreenReaderFocusable = view.isScreenReaderFocusable();
            return isScreenReaderFocusable;
        }

        /* renamed from: e */
        static void m3773e(View view, v vVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            C2613g c2613g = (C2613g) view.getTag(C3310b.tag_unhandled_key_listeners);
            if (c2613g == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c2613g.get(vVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        /* renamed from: f */
        static <T> T m3774f(View view, int i6) {
            KeyEvent.Callback requireViewById;
            requireViewById = view.requireViewById(i6);
            return (T) requireViewById;
        }

        /* renamed from: g */
        static void m3775g(View view, boolean z5) {
            view.setAccessibilityHeading(z5);
        }

        /* renamed from: h */
        static void m3776h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* renamed from: i */
        static void m3777i(View view, boolean z5) {
            view.setScreenReaderFocusable(z5);
        }
    }

    /* renamed from: androidx.core.view.b1$r */
    private static class r {
        /* renamed from: a */
        static View.AccessibilityDelegate m3778a(View view) {
            View.AccessibilityDelegate accessibilityDelegate;
            accessibilityDelegate = view.getAccessibilityDelegate();
            return accessibilityDelegate;
        }

        /* renamed from: b */
        static List<Rect> m3779b(View view) {
            List<Rect> systemGestureExclusionRects;
            systemGestureExclusionRects = view.getSystemGestureExclusionRects();
            return systemGestureExclusionRects;
        }

        /* renamed from: c */
        static void m3780c(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i6, i7);
        }

        /* renamed from: d */
        static void m3781d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* renamed from: androidx.core.view.b1$s */
    private static class s {
        /* renamed from: a */
        static CharSequence m3782a(View view) {
            CharSequence stateDescription;
            stateDescription = view.getStateDescription();
            return stateDescription;
        }

        /* renamed from: b */
        public static C0697g4 m3783b(View view) {
            WindowInsetsController windowInsetsController;
            windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C0697g4.m3852e(windowInsetsController);
            }
            return null;
        }

        /* renamed from: c */
        static void m3784c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* renamed from: androidx.core.view.b1$t */
    private static final class t {
        /* renamed from: a */
        public static String[] m3785a(View view) {
            String[] receiveContentMimeTypes;
            receiveContentMimeTypes = view.getReceiveContentMimeTypes();
            return receiveContentMimeTypes;
        }

        /* renamed from: b */
        public static C0668c m3786b(View view, C0668c c0668c) {
            ContentInfo performReceiveContent;
            ContentInfo m3803f = c0668c.m3803f();
            performReceiveContent = view.performReceiveContent(m3803f);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == m3803f ? c0668c : C0668c.m3799g(performReceiveContent);
        }

        /* renamed from: c */
        public static void m3787c(View view, String[] strArr, InterfaceC0763t0 interfaceC0763t0) {
            if (interfaceC0763t0 == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new u(interfaceC0763t0));
            }
        }
    }

    /* renamed from: androidx.core.view.b1$u */
    private static final class u implements OnReceiveContentListener {

        /* renamed from: a */
        private final InterfaceC0763t0 f3418a;

        u(InterfaceC0763t0 interfaceC0763t0) {
            this.f3418a = interfaceC0763t0;
        }

        @Override // android.view.OnReceiveContentListener
        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            C0668c m3799g = C0668c.m3799g(contentInfo);
            C0668c mo4057a = this.f3418a.mo4057a(view, m3799g);
            if (mo4057a == null) {
                return null;
            }
            return mo4057a == m3799g ? contentInfo : mo4057a.m3803f();
        }
    }

    /* renamed from: androidx.core.view.b1$v */
    public interface v {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* renamed from: androidx.core.view.b1$w */
    static class w {

        /* renamed from: d */
        private static final ArrayList<WeakReference<View>> f3419d = new ArrayList<>();

        /* renamed from: a */
        private WeakHashMap<View, Boolean> f3420a = null;

        /* renamed from: b */
        private SparseArray<WeakReference<View>> f3421b = null;

        /* renamed from: c */
        private WeakReference<KeyEvent> f3422c = null;

        w() {
        }

        /* renamed from: a */
        static w m3788a(View view) {
            int i6 = C3310b.tag_unhandled_key_event_manager;
            w wVar = (w) view.getTag(i6);
            if (wVar != null) {
                return wVar;
            }
            w wVar2 = new w();
            view.setTag(i6, wVar2);
            return wVar2;
        }

        /* renamed from: c */
        private View m3789c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f3420a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View m3789c = m3789c(viewGroup.getChildAt(childCount), keyEvent);
                        if (m3789c != null) {
                            return m3789c;
                        }
                    }
                }
                if (m3791e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* renamed from: d */
        private SparseArray<WeakReference<View>> m3790d() {
            if (this.f3421b == null) {
                this.f3421b = new SparseArray<>();
            }
            return this.f3421b;
        }

        /* renamed from: e */
        private boolean m3791e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C3310b.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((v) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        private void m3792g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f3420a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f3419d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f3420a == null) {
                    this.f3420a = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f3419d;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f3420a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f3420a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        boolean m3793b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m3792g();
            }
            View m3789c = m3789c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (m3789c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m3790d().put(keyCode, new WeakReference<>(m3789c));
                }
            }
            return m3789c != null;
        }

        /* renamed from: f */
        boolean m3794f(KeyEvent keyEvent) {
            WeakReference<View> weakReference;
            int indexOfKey;
            WeakReference<KeyEvent> weakReference2 = this.f3422c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f3422c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> m3790d = m3790d();
            if (keyEvent.getAction() != 1 || (indexOfKey = m3790d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = m3790d.valueAt(indexOfKey);
                m3790d.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = m3790d.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = weakReference.get();
            if (view != null && C0664b1.m3594X(view)) {
                m3791e(view, keyEvent);
            }
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    private static InterfaceC0768u0 m3549A(View view) {
        return view instanceof InterfaceC0768u0 ? (InterfaceC0768u0) view : f3408g;
    }

    /* renamed from: A0 */
    public static void m3550A0(View view, PorterDuff.Mode mode) {
        int i6 = Build.VERSION.SDK_INT;
        m.m3735r(view, mode);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (m.m3724g(view) == null && m.m3725h(view) == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            h.m3691q(view, background);
        }
    }

    /* renamed from: B */
    public static boolean m3551B(View view) {
        return h.m3676b(view);
    }

    /* renamed from: B0 */
    public static void m3552B0(View view, Rect rect) {
        j.m3707c(view, rect);
    }

    /* renamed from: C */
    public static int m3553C(View view) {
        return h.m3677c(view);
    }

    /* renamed from: C0 */
    public static void m3554C0(View view, float f6) {
        m.m3736s(view, f6);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: D */
    public static int m3555D(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.m3755b(view);
        }
        return 0;
    }

    @Deprecated
    /* renamed from: D0 */
    public static void m3556D0(View view, boolean z5) {
        view.setFitsSystemWindows(z5);
    }

    /* renamed from: E */
    public static int m3557E(View view) {
        return i.m3697d(view);
    }

    /* renamed from: E0 */
    public static void m3558E0(View view, boolean z5) {
        h.m3692r(view, z5);
    }

    /* renamed from: F */
    public static int m3559F(View view) {
        return h.m3678d(view);
    }

    /* renamed from: F0 */
    public static void m3560F0(View view, int i6) {
        h.m3693s(view, i6);
    }

    /* renamed from: G */
    public static int m3561G(View view) {
        return h.m3679e(view);
    }

    /* renamed from: G0 */
    public static void m3562G0(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.m3765l(view, i6);
        }
    }

    /* renamed from: H */
    public static String[] m3563H(View view) {
        return Build.VERSION.SDK_INT >= 31 ? t.m3785a(view) : (String[]) view.getTag(C3310b.tag_on_receive_content_mime_types);
    }

    /* renamed from: H0 */
    public static void m3564H0(View view, int i6) {
        i.m3701h(view, i6);
    }

    /* renamed from: I */
    public static int m3565I(View view) {
        return i.m3698e(view);
    }

    /* renamed from: I0 */
    public static void m3566I0(View view, Paint paint) {
        i.m3702i(view, paint);
    }

    /* renamed from: J */
    public static int m3567J(View view) {
        return i.m3699f(view);
    }

    /* renamed from: J0 */
    public static void m3568J0(View view, InterfaceC0758s0 interfaceC0758s0) {
        m.m3738u(view, interfaceC0758s0);
    }

    /* renamed from: K */
    public static ViewParent m3569K(View view) {
        return h.m3680f(view);
    }

    /* renamed from: K0 */
    public static void m3570K0(View view, int i6, int i7, int i8, int i9) {
        i.m3704k(view, i6, i7, i8, i9);
    }

    /* renamed from: L */
    public static C0708i3 m3571L(View view) {
        return Build.VERSION.SDK_INT >= 23 ? n.m3744a(view) : m.m3727j(view);
    }

    /* renamed from: L0 */
    public static void m3572L0(View view, C0793z0 c0793z0) {
        if (Build.VERSION.SDK_INT >= 24) {
            o.m3751d(view, (PointerIcon) (c0793z0 != null ? c0793z0.m4112a() : null));
        }
    }

    /* renamed from: M */
    public static CharSequence m3573M(View view) {
        return m3588T0().m3672f(view);
    }

    /* renamed from: M0 */
    public static void m3574M0(View view, boolean z5) {
        m3636t0().m3673g(view, Boolean.valueOf(z5));
    }

    /* renamed from: N */
    public static String m3575N(View view) {
        return m.m3728k(view);
    }

    /* renamed from: N0 */
    public static void m3576N0(View view, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 23) {
            n.m3747d(view, i6, i7);
        }
    }

    /* renamed from: O */
    public static float m3577O(View view) {
        return m.m3729l(view);
    }

    /* renamed from: O0 */
    public static void m3578O0(View view, CharSequence charSequence) {
        m3588T0().m3673g(view, charSequence);
    }

    @Deprecated
    /* renamed from: P */
    public static C0697g4 m3579P(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return s.m3783b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return C0696g3.m3848a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: P0 */
    public static void m3580P0(View view, String str) {
        m.m3739v(view, str);
    }

    @Deprecated
    /* renamed from: Q */
    public static int m3581Q(View view) {
        return h.m3681g(view);
    }

    /* renamed from: Q0 */
    public static void m3582Q0(View view, float f6) {
        m.m3740w(view, f6);
    }

    /* renamed from: R */
    public static float m3583R(View view) {
        return m.m3730m(view);
    }

    /* renamed from: R0 */
    private static void m3584R0(View view) {
        if (m3553C(view) == 0) {
            m3560F0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (m3553C((View) parent) == 4) {
                m3560F0(view, 2);
                return;
            }
        }
    }

    /* renamed from: S */
    public static boolean m3585S(View view) {
        return m3625o(view) != null;
    }

    /* renamed from: S0 */
    public static void m3586S0(View view, float f6) {
        m.m3741x(view, f6);
    }

    /* renamed from: T */
    public static boolean m3587T(View view) {
        return g.m3674a(view);
    }

    /* renamed from: T0 */
    private static f<CharSequence> m3588T0() {
        return new c(C3310b.tag_state_description, CharSequence.class, 64, 30);
    }

    /* renamed from: U */
    public static boolean m3589U(View view) {
        return h.m3682h(view);
    }

    /* renamed from: U0 */
    public static void m3590U0(View view) {
        m.m3743z(view);
    }

    /* renamed from: V */
    public static boolean m3591V(View view) {
        return h.m3683i(view);
    }

    /* renamed from: V0 */
    private static void m3592V0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    /* renamed from: W */
    public static boolean m3593W(View view) {
        Boolean m3672f = m3599b().m3672f(view);
        return m3672f != null && m3672f.booleanValue();
    }

    /* renamed from: X */
    public static boolean m3594X(View view) {
        return k.m3709b(view);
    }

    /* renamed from: Y */
    public static boolean m3595Y(View view) {
        return k.m3710c(view);
    }

    /* renamed from: Z */
    public static boolean m3596Z(View view) {
        return m.m3733p(view);
    }

    /* renamed from: a0 */
    public static boolean m3598a0(View view) {
        return i.m3700g(view);
    }

    /* renamed from: b */
    private static f<Boolean> m3599b() {
        return new d(C3310b.tag_accessibility_heading, Boolean.class, 28);
    }

    /* renamed from: b0 */
    public static boolean m3600b0(View view) {
        Boolean m3672f = m3636t0().m3672f(view);
        return m3672f != null && m3672f.booleanValue();
    }

    /* renamed from: c */
    public static int m3601c(View view, CharSequence charSequence, InterfaceC0640f0 interfaceC0640f0) {
        int m3635t = m3635t(view, charSequence);
        if (m3635t != -1) {
            m3603d(view, new C0634c0.a(m3635t, charSequence, interfaceC0640f0));
        }
        return m3635t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public static /* synthetic */ C0668c m3602c0(C0668c c0668c) {
        return c0668c;
    }

    /* renamed from: d */
    private static void m3603d(View view, C0634c0.a aVar) {
        m3619l(view);
        m3628p0(aVar.m3494b(), view);
        m3633s(view).add(aVar);
        m3604d0(view, 0);
    }

    /* renamed from: d0 */
    static void m3604d0(View view, int i6) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = m3631r(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (m3629q(view) != 0 || z5) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z5 ? 32 : 2048);
                k.m3714g(obtain, i6);
                if (z5) {
                    obtain.getText().add(m3631r(view));
                    m3584R0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i6 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                k.m3714g(obtain2, i6);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(m3631r(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    k.m3712e(view.getParent(), view, view, i6);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e6);
                }
            }
        }
    }

    /* renamed from: e */
    public static C0672c3 m3605e(View view) {
        if (f3403b == null) {
            f3403b = new WeakHashMap<>();
        }
        C0672c3 c0672c3 = f3403b.get(view);
        if (c0672c3 != null) {
            return c0672c3;
        }
        C0672c3 c0672c32 = new C0672c3(view);
        f3403b.put(view, c0672c32);
        return c0672c32;
    }

    /* renamed from: e0 */
    public static void m3606e0(View view, int i6) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i6);
            return;
        }
        Rect m3647z = m3647z();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            m3647z.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !m3647z.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        m3607f(view, i6);
        if (z5 && m3647z.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(m3647z);
        }
    }

    /* renamed from: f */
    private static void m3607f(View view, int i6) {
        view.offsetLeftAndRight(i6);
        if (view.getVisibility() == 0) {
            m3592V0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m3592V0((View) parent);
            }
        }
    }

    /* renamed from: f0 */
    public static void m3608f0(View view, int i6) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i6);
            return;
        }
        Rect m3647z = m3647z();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            m3647z.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !m3647z.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        m3609g(view, i6);
        if (z5 && m3647z.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(m3647z);
        }
    }

    /* renamed from: g */
    private static void m3609g(View view, int i6) {
        view.offsetTopAndBottom(i6);
        if (view.getVisibility() == 0) {
            m3592V0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                m3592V0((View) parent);
            }
        }
    }

    /* renamed from: g0 */
    public static C0708i3 m3610g0(View view, C0708i3 c0708i3) {
        WindowInsets m3904v = c0708i3.m3904v();
        if (m3904v != null) {
            WindowInsets m3716b = l.m3716b(view, m3904v);
            if (!m3716b.equals(m3904v)) {
                return C0708i3.m3883x(m3716b, view);
            }
        }
        return c0708i3;
    }

    /* renamed from: h */
    public static C0708i3 m3611h(View view, C0708i3 c0708i3, Rect rect) {
        return m.m3719b(view, c0708i3, rect);
    }

    /* renamed from: h0 */
    public static void m3612h0(View view, C0634c0 c0634c0) {
        view.onInitializeAccessibilityNodeInfo(c0634c0.m3436H0());
    }

    /* renamed from: i */
    public static C0708i3 m3613i(View view, C0708i3 c0708i3) {
        WindowInsets m3904v = c0708i3.m3904v();
        if (m3904v != null) {
            WindowInsets m3715a = l.m3715a(view, m3904v);
            if (!m3715a.equals(m3904v)) {
                return C0708i3.m3883x(m3715a, view);
            }
        }
        return c0708i3;
    }

    /* renamed from: i0 */
    private static f<CharSequence> m3614i0() {
        return new b(C3310b.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    /* renamed from: j */
    static boolean m3615j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.m3788a(view).m3793b(view, keyEvent);
    }

    /* renamed from: j0 */
    public static boolean m3616j0(View view, int i6, Bundle bundle) {
        return h.m3684j(view, i6, bundle);
    }

    /* renamed from: k */
    static boolean m3617k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.m3788a(view).m3794f(keyEvent);
    }

    /* renamed from: k0 */
    public static C0668c m3618k0(View view, C0668c c0668c) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0668c + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return t.m3786b(view, c0668c);
        }
        InterfaceC0763t0 interfaceC0763t0 = (InterfaceC0763t0) view.getTag(C3310b.tag_on_receive_content_listener);
        if (interfaceC0763t0 == null) {
            return m3549A(view).mo902a(c0668c);
        }
        C0668c mo4057a = interfaceC0763t0.mo4057a(view, c0668c);
        if (mo4057a == null) {
            return null;
        }
        return m3549A(view).mo902a(mo4057a);
    }

    /* renamed from: l */
    static void m3619l(View view) {
        C0623a m3623n = m3623n(view);
        if (m3623n == null) {
            m3623n = new C0623a();
        }
        m3638u0(view, m3623n);
    }

    /* renamed from: l0 */
    public static void m3620l0(View view) {
        h.m3685k(view);
    }

    /* renamed from: m */
    public static int m3621m() {
        return i.m3694a();
    }

    /* renamed from: m0 */
    public static void m3622m0(View view, Runnable runnable) {
        h.m3687m(view, runnable);
    }

    /* renamed from: n */
    public static C0623a m3623n(View view) {
        View.AccessibilityDelegate m3625o = m3625o(view);
        if (m3625o == null) {
            return null;
        }
        return m3625o instanceof C0623a.a ? ((C0623a.a) m3625o).f3341a : new C0623a(m3625o);
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: n0 */
    public static void m3624n0(View view, Runnable runnable, long j6) {
        h.m3688n(view, runnable, j6);
    }

    /* renamed from: o */
    private static View.AccessibilityDelegate m3625o(View view) {
        return Build.VERSION.SDK_INT >= 29 ? r.m3778a(view) : m3627p(view);
    }

    /* renamed from: o0 */
    public static void m3626o0(View view, int i6) {
        m3628p0(i6, view);
        m3604d0(view, 0);
    }

    /* renamed from: p */
    private static View.AccessibilityDelegate m3627p(View view) {
        if (f3405d) {
            return null;
        }
        if (f3404c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3404c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3405d = true;
                return null;
            }
        }
        try {
            Object obj = f3404c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3405d = true;
            return null;
        }
    }

    /* renamed from: p0 */
    private static void m3628p0(int i6, View view) {
        List<C0634c0.a> m3633s = m3633s(view);
        for (int i7 = 0; i7 < m3633s.size(); i7++) {
            if (m3633s.get(i7).m3494b() == i6) {
                m3633s.remove(i7);
                return;
            }
        }
    }

    /* renamed from: q */
    public static int m3629q(View view) {
        return k.m3708a(view);
    }

    /* renamed from: q0 */
    public static void m3630q0(View view, C0634c0.a aVar, CharSequence charSequence, InterfaceC0640f0 interfaceC0640f0) {
        if (interfaceC0640f0 == null && charSequence == null) {
            m3626o0(view, aVar.m3494b());
        } else {
            m3603d(view, aVar.m3493a(charSequence, interfaceC0640f0));
        }
    }

    /* renamed from: r */
    public static CharSequence m3631r(View view) {
        return m3614i0().m3672f(view);
    }

    /* renamed from: r0 */
    public static void m3632r0(View view) {
        l.m3717c(view);
    }

    /* renamed from: s */
    private static List<C0634c0.a> m3633s(View view) {
        int i6 = C3310b.tag_accessibility_actions;
        ArrayList arrayList = (ArrayList) view.getTag(i6);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i6, arrayList2);
        return arrayList2;
    }

    /* renamed from: s0 */
    public static void m3634s0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            r.m3780c(view, context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    /* renamed from: t */
    private static int m3635t(View view, CharSequence charSequence) {
        List<C0634c0.a> m3633s = m3633s(view);
        for (int i6 = 0; i6 < m3633s.size(); i6++) {
            if (TextUtils.equals(charSequence, m3633s.get(i6).m3495c())) {
                return m3633s.get(i6).m3494b();
            }
        }
        int i7 = 0;
        int i8 = -1;
        while (true) {
            int[] iArr = f3407f;
            if (i7 >= iArr.length || i8 != -1) {
                break;
            }
            int i9 = iArr[i7];
            boolean z5 = true;
            for (int i10 = 0; i10 < m3633s.size(); i10++) {
                z5 &= m3633s.get(i10).m3494b() != i9;
            }
            if (z5) {
                i8 = i9;
            }
            i7++;
        }
        return i8;
    }

    /* renamed from: t0 */
    private static f<Boolean> m3636t0() {
        return new a(C3310b.tag_screen_reader_focusable, Boolean.class, 28);
    }

    /* renamed from: u */
    public static ColorStateList m3637u(View view) {
        return m.m3724g(view);
    }

    /* renamed from: u0 */
    public static void m3638u0(View view, C0623a c0623a) {
        if (c0623a == null && (m3625o(view) instanceof C0623a.a)) {
            c0623a = new C0623a();
        }
        view.setAccessibilityDelegate(c0623a == null ? null : c0623a.m3369d());
    }

    /* renamed from: v */
    public static PorterDuff.Mode m3639v(View view) {
        return m.m3725h(view);
    }

    /* renamed from: v0 */
    public static void m3640v0(View view, boolean z5) {
        m3599b().m3673g(view, Boolean.valueOf(z5));
    }

    /* renamed from: w */
    public static Rect m3641w(View view) {
        return j.m3705a(view);
    }

    /* renamed from: w0 */
    public static void m3642w0(View view, int i6) {
        k.m3713f(view, i6);
    }

    /* renamed from: x */
    public static Display m3643x(View view) {
        return i.m3695b(view);
    }

    /* renamed from: x0 */
    public static void m3644x0(View view, CharSequence charSequence) {
        m3614i0().m3673g(view, charSequence);
        if (charSequence != null) {
            f3409h.m3667a(view);
        } else {
            f3409h.m3668d(view);
        }
    }

    /* renamed from: y */
    public static float m3645y(View view) {
        return m.m3726i(view);
    }

    /* renamed from: y0 */
    public static void m3646y0(View view, Drawable drawable) {
        h.m3691q(view, drawable);
    }

    /* renamed from: z */
    private static Rect m3647z() {
        if (f3406e == null) {
            f3406e = new ThreadLocal<>();
        }
        Rect rect = f3406e.get();
        if (rect == null) {
            rect = new Rect();
            f3406e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* renamed from: z0 */
    public static void m3648z0(View view, ColorStateList colorStateList) {
        int i6 = Build.VERSION.SDK_INT;
        m.m3734q(view, colorStateList);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (m.m3724g(view) == null && m.m3725h(view) == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            h.m3691q(view, background);
        }
    }
}
