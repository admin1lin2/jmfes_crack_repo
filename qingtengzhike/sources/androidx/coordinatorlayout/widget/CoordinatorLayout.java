package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.util.C0617c;
import androidx.core.util.C0621g;
import androidx.core.util.InterfaceC0619e;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.C0752r;
import androidx.core.view.C0753r0;
import androidx.core.view.InterfaceC0743p0;
import androidx.core.view.InterfaceC0748q0;
import androidx.core.view.InterfaceC0758s0;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p119r.C3286a;
import p119r.C3287b;
import p119r.C3288c;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0743p0, InterfaceC0748q0 {

    /* renamed from: A */
    static final ThreadLocal<Map<String, Constructor<Behavior>>> f2985A;

    /* renamed from: B */
    static final Comparator<View> f2986B;

    /* renamed from: C */
    private static final InterfaceC0619e<Rect> f2987C;

    /* renamed from: y */
    static final String f2988y;

    /* renamed from: z */
    static final Class<?>[] f2989z;

    /* renamed from: c */
    private final List<View> f2990c;

    /* renamed from: f */
    private final C0462a<View> f2991f;

    /* renamed from: g */
    private final List<View> f2992g;

    /* renamed from: h */
    private final List<View> f2993h;

    /* renamed from: i */
    private Paint f2994i;

    /* renamed from: j */
    private final int[] f2995j;

    /* renamed from: k */
    private final int[] f2996k;

    /* renamed from: l */
    private boolean f2997l;

    /* renamed from: m */
    private boolean f2998m;

    /* renamed from: n */
    private int[] f2999n;

    /* renamed from: o */
    private View f3000o;

    /* renamed from: p */
    private View f3001p;

    /* renamed from: q */
    private ViewTreeObserverOnPreDrawListenerC0460f f3002q;

    /* renamed from: r */
    private boolean f3003r;

    /* renamed from: s */
    private C0708i3 f3004s;

    /* renamed from: t */
    private boolean f3005t;

    /* renamed from: u */
    private Drawable f3006u;

    /* renamed from: v */
    ViewGroup.OnHierarchyChangeListener f3007v;

    /* renamed from: w */
    private InterfaceC0758s0 f3008w;

    /* renamed from: x */
    private final C0753r0 f3009x;

    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: A */
        public boolean mo2724A(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                return m2753z(coordinatorLayout, v5, view, view2, i6);
            }
            return false;
        }

        @Deprecated
        /* renamed from: B */
        public void m2725B(CoordinatorLayout coordinatorLayout, V v5, View view) {
        }

        /* renamed from: C */
        public void mo2726C(CoordinatorLayout coordinatorLayout, V v5, View view, int i6) {
            if (i6 == 0) {
                m2725B(coordinatorLayout, v5, view);
            }
        }

        /* renamed from: D */
        public boolean mo2727D(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean m2728a(CoordinatorLayout coordinatorLayout, V v5) {
            return m2731d(coordinatorLayout, v5) > 0.0f;
        }

        /* renamed from: b */
        public boolean mo2729b(CoordinatorLayout coordinatorLayout, V v5, Rect rect) {
            return false;
        }

        /* renamed from: c */
        public int m2730c(CoordinatorLayout coordinatorLayout, V v5) {
            return -16777216;
        }

        /* renamed from: d */
        public float m2731d(CoordinatorLayout coordinatorLayout, V v5) {
            return 0.0f;
        }

        /* renamed from: e */
        public boolean mo2732e(CoordinatorLayout coordinatorLayout, V v5, View view) {
            return false;
        }

        /* renamed from: f */
        public C0708i3 m2733f(CoordinatorLayout coordinatorLayout, V v5, C0708i3 c0708i3) {
            return c0708i3;
        }

        /* renamed from: g */
        public void mo2734g(C0459e c0459e) {
        }

        /* renamed from: h */
        public boolean mo2735h(CoordinatorLayout coordinatorLayout, V v5, View view) {
            return false;
        }

        /* renamed from: i */
        public void mo2736i(CoordinatorLayout coordinatorLayout, V v5, View view) {
        }

        /* renamed from: j */
        public void mo2737j() {
        }

        /* renamed from: k */
        public boolean mo2738k(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: l */
        public boolean mo2739l(CoordinatorLayout coordinatorLayout, V v5, int i6) {
            return false;
        }

        /* renamed from: m */
        public boolean mo2740m(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8, int i9) {
            return false;
        }

        /* renamed from: n */
        public boolean m2741n(CoordinatorLayout coordinatorLayout, V v5, View view, float f6, float f7, boolean z5) {
            return false;
        }

        /* renamed from: o */
        public boolean mo2742o(CoordinatorLayout coordinatorLayout, V v5, View view, float f6, float f7) {
            return false;
        }

        @Deprecated
        /* renamed from: p */
        public void m2743p(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int[] iArr) {
        }

        /* renamed from: q */
        public void mo2744q(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int[] iArr, int i8) {
            if (i8 == 0) {
                m2743p(coordinatorLayout, v5, view, i6, i7, iArr);
            }
        }

        @Deprecated
        /* renamed from: r */
        public void m2745r(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9) {
        }

        @Deprecated
        /* renamed from: s */
        public void m2746s(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10) {
            if (i10 == 0) {
                m2745r(coordinatorLayout, v5, view, i6, i7, i8, i9);
            }
        }

        /* renamed from: t */
        public void mo2747t(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
            m2746s(coordinatorLayout, v5, view, i6, i7, i8, i9, i10);
        }

        @Deprecated
        /* renamed from: u */
        public void m2748u(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6) {
        }

        /* renamed from: v */
        public void m2749v(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
            if (i7 == 0) {
                m2748u(coordinatorLayout, v5, view, view2, i6);
            }
        }

        /* renamed from: w */
        public boolean mo2750w(CoordinatorLayout coordinatorLayout, V v5, Rect rect, boolean z5) {
            return false;
        }

        /* renamed from: x */
        public void mo2751x(CoordinatorLayout coordinatorLayout, V v5, Parcelable parcelable) {
        }

        /* renamed from: y */
        public Parcelable mo2752y(CoordinatorLayout coordinatorLayout, V v5) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* renamed from: z */
        public boolean m2753z(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6) {
            return false;
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0454a();

        /* renamed from: g */
        SparseArray<Parcelable> f3010g;

        /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState$a */
        static class C0454a implements Parcelable.ClassLoaderCreator<SavedState> {
            C0454a() {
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
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f3010g = new SparseArray<>(readInt);
            for (int i6 = 0; i6 < readInt; i6++) {
                this.f3010g.append(iArr[i6], readParcelableArray[i6]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            SparseArray<Parcelable> sparseArray = this.f3010g;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = this.f3010g.keyAt(i7);
                parcelableArr[i7] = this.f3010g.valueAt(i7);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i6);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    class C0455a implements InterfaceC0758s0 {
        C0455a() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            return CoordinatorLayout.this.m2712a0(c0708i3);
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    public interface InterfaceC0456b {
        Behavior getBehavior();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    public @interface InterfaceC0457c {
        Class<? extends Behavior> value();
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    private class ViewGroupOnHierarchyChangeListenerC0458d implements ViewGroup.OnHierarchyChangeListener {
        ViewGroupOnHierarchyChangeListenerC0458d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3007v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m2707L(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3007v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    public static class C0459e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        Behavior f3013a;

        /* renamed from: b */
        boolean f3014b;

        /* renamed from: c */
        public int f3015c;

        /* renamed from: d */
        public int f3016d;

        /* renamed from: e */
        public int f3017e;

        /* renamed from: f */
        int f3018f;

        /* renamed from: g */
        public int f3019g;

        /* renamed from: h */
        public int f3020h;

        /* renamed from: i */
        int f3021i;

        /* renamed from: j */
        int f3022j;

        /* renamed from: k */
        View f3023k;

        /* renamed from: l */
        View f3024l;

        /* renamed from: m */
        private boolean f3025m;

        /* renamed from: n */
        private boolean f3026n;

        /* renamed from: o */
        private boolean f3027o;

        /* renamed from: p */
        private boolean f3028p;

        /* renamed from: q */
        final Rect f3029q;

        /* renamed from: r */
        Object f3030r;

        public C0459e(int i6, int i7) {
            super(i6, i7);
            this.f3014b = false;
            this.f3015c = 0;
            this.f3016d = 0;
            this.f3017e = -1;
            this.f3018f = -1;
            this.f3019g = 0;
            this.f3020h = 0;
            this.f3029q = new Rect();
        }

        C0459e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3014b = false;
            this.f3015c = 0;
            this.f3016d = 0;
            this.f3017e = -1;
            this.f3018f = -1;
            this.f3019g = 0;
            this.f3020h = 0;
            this.f3029q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3288c.CoordinatorLayout_Layout);
            this.f3015c = obtainStyledAttributes.getInteger(C3288c.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f3018f = obtainStyledAttributes.getResourceId(C3288c.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f3016d = obtainStyledAttributes.getInteger(C3288c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f3017e = obtainStyledAttributes.getInteger(C3288c.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f3019g = obtainStyledAttributes.getInt(C3288c.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f3020h = obtainStyledAttributes.getInt(C3288c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            int i6 = C3288c.CoordinatorLayout_Layout_layout_behavior;
            boolean hasValue = obtainStyledAttributes.hasValue(i6);
            this.f3014b = hasValue;
            if (hasValue) {
                this.f3013a = CoordinatorLayout.m2687O(context, attributeSet, obtainStyledAttributes.getString(i6));
            }
            obtainStyledAttributes.recycle();
            Behavior behavior = this.f3013a;
            if (behavior != null) {
                behavior.mo2734g(this);
            }
        }

        public C0459e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3014b = false;
            this.f3015c = 0;
            this.f3016d = 0;
            this.f3017e = -1;
            this.f3018f = -1;
            this.f3019g = 0;
            this.f3020h = 0;
            this.f3029q = new Rect();
        }

        public C0459e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3014b = false;
            this.f3015c = 0;
            this.f3016d = 0;
            this.f3017e = -1;
            this.f3018f = -1;
            this.f3019g = 0;
            this.f3020h = 0;
            this.f3029q = new Rect();
        }

        public C0459e(C0459e c0459e) {
            super((ViewGroup.MarginLayoutParams) c0459e);
            this.f3014b = false;
            this.f3015c = 0;
            this.f3016d = 0;
            this.f3017e = -1;
            this.f3018f = -1;
            this.f3019g = 0;
            this.f3020h = 0;
            this.f3029q = new Rect();
        }

        /* renamed from: n */
        private void m2757n(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f3018f);
            this.f3023k = findViewById;
            if (findViewById != null) {
                if (findViewById != coordinatorLayout) {
                    for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                findViewById = parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f3024l = findViewById;
                    return;
                }
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f3018f) + " to anchor view " + view);
            }
            this.f3024l = null;
            this.f3023k = null;
        }

        /* renamed from: s */
        private boolean m2758s(View view, int i6) {
            int m4035b = C0752r.m4035b(((C0459e) view.getLayoutParams()).f3019g, i6);
            return m4035b != 0 && (C0752r.m4035b(this.f3020h, i6) & m4035b) == m4035b;
        }

        /* renamed from: t */
        private boolean m2759t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f3023k.getId() != this.f3018f) {
                return false;
            }
            View view2 = this.f3023k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f3024l = null;
                    this.f3023k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f3024l = view2;
            return true;
        }

        /* renamed from: a */
        boolean m2760a() {
            return this.f3023k == null && this.f3018f != -1;
        }

        /* renamed from: b */
        boolean m2761b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f3024l || m2758s(view2, C0664b1.m3557E(coordinatorLayout)) || ((behavior = this.f3013a) != null && behavior.mo2732e(coordinatorLayout, view, view2));
        }

        /* renamed from: c */
        boolean m2762c() {
            if (this.f3013a == null) {
                this.f3025m = false;
            }
            return this.f3025m;
        }

        /* renamed from: d */
        View m2763d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f3018f == -1) {
                this.f3024l = null;
                this.f3023k = null;
                return null;
            }
            if (this.f3023k == null || !m2759t(view, coordinatorLayout)) {
                m2757n(view, coordinatorLayout);
            }
            return this.f3023k;
        }

        /* renamed from: e */
        public int m2764e() {
            return this.f3018f;
        }

        /* renamed from: f */
        public Behavior m2765f() {
            return this.f3013a;
        }

        /* renamed from: g */
        boolean m2766g() {
            return this.f3028p;
        }

        /* renamed from: h */
        Rect m2767h() {
            return this.f3029q;
        }

        /* renamed from: i */
        boolean m2768i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z5 = this.f3025m;
            if (z5) {
                return true;
            }
            Behavior behavior = this.f3013a;
            boolean m2728a = (behavior != null ? behavior.m2728a(coordinatorLayout, view) : false) | z5;
            this.f3025m = m2728a;
            return m2728a;
        }

        /* renamed from: j */
        boolean m2769j(int i6) {
            if (i6 == 0) {
                return this.f3026n;
            }
            if (i6 != 1) {
                return false;
            }
            return this.f3027o;
        }

        /* renamed from: k */
        void m2770k() {
            this.f3028p = false;
        }

        /* renamed from: l */
        void m2771l(int i6) {
            m2776r(i6, false);
        }

        /* renamed from: m */
        void m2772m() {
            this.f3025m = false;
        }

        /* renamed from: o */
        public void m2773o(Behavior behavior) {
            Behavior behavior2 = this.f3013a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.mo2737j();
                }
                this.f3013a = behavior;
                this.f3030r = null;
                this.f3014b = true;
                if (behavior != null) {
                    behavior.mo2734g(this);
                }
            }
        }

        /* renamed from: p */
        void m2774p(boolean z5) {
            this.f3028p = z5;
        }

        /* renamed from: q */
        void m2775q(Rect rect) {
            this.f3029q.set(rect);
        }

        /* renamed from: r */
        void m2776r(int i6, boolean z5) {
            if (i6 == 0) {
                this.f3026n = z5;
            } else {
                if (i6 != 1) {
                    return;
                }
                this.f3027o = z5;
            }
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    class ViewTreeObserverOnPreDrawListenerC0460f implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC0460f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m2707L(0);
            return true;
        }
    }

    /* renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    static class C0461g implements Comparator<View> {
        C0461g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float m3583R = C0664b1.m3583R(view);
            float m3583R2 = C0664b1.m3583R(view2);
            if (m3583R > m3583R2) {
                return -1;
            }
            return m3583R < m3583R2 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f2988y = r02 != null ? r02.getName() : null;
        f2986B = new C0461g();
        f2989z = new Class[]{Context.class, AttributeSet.class};
        f2985A = new ThreadLocal<>();
        f2987C = new C0621g(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3286a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2990c = new ArrayList();
        this.f2991f = new C0462a<>();
        this.f2992g = new ArrayList();
        this.f2993h = new ArrayList();
        this.f2995j = new int[2];
        this.f2996k = new int[2];
        this.f3009x = new C0753r0(this);
        int[] iArr = C3288c.CoordinatorLayout;
        TypedArray obtainStyledAttributes = i6 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, C3287b.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = C3288c.CoordinatorLayout;
            if (i6 == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, C3287b.Widget_Support_CoordinatorLayout);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i6, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(C3288c.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f2999n = resources.getIntArray(resourceId);
            float f6 = resources.getDisplayMetrics().density;
            int length = this.f2999n.length;
            for (int i7 = 0; i7 < length; i7++) {
                this.f2999n[i7] = (int) (r12[i7] * f6);
            }
        }
        this.f3006u = obtainStyledAttributes.getDrawable(C3288c.CoordinatorLayout_statusBarBackground);
        obtainStyledAttributes.recycle();
        m2697b0();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0458d());
        if (C0664b1.m3553C(this) == 0) {
            C0664b1.m3560F0(this, 1);
        }
    }

    /* renamed from: A */
    private int m2680A(int i6) {
        StringBuilder sb;
        int[] iArr = this.f2999n;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i6);
        } else {
            if (i6 >= 0 && i6 < iArr.length) {
                return iArr[i6];
            }
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i6);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    /* renamed from: D */
    private void m2681D(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i6) : i6));
        }
        Comparator<View> comparator = f2986B;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: E */
    private boolean m2682E(View view) {
        return this.f2991f.m2788j(view);
    }

    /* renamed from: G */
    private void m2683G(View view, int i6) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        Rect m2698e = m2698e();
        m2698e.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0459e).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0459e).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin);
        if (this.f3004s != null && C0664b1.m3551B(this) && !C0664b1.m3551B(view)) {
            m2698e.left += this.f3004s.m3893j();
            m2698e.top += this.f3004s.m3895l();
            m2698e.right -= this.f3004s.m3894k();
            m2698e.bottom -= this.f3004s.m3892i();
        }
        Rect m2698e2 = m2698e();
        C0752r.m4034a(m2693W(c0459e.f3015c), view.getMeasuredWidth(), view.getMeasuredHeight(), m2698e, m2698e2, i6);
        view.layout(m2698e2.left, m2698e2.top, m2698e2.right, m2698e2.bottom);
        m2690S(m2698e);
        m2690S(m2698e2);
    }

    /* renamed from: H */
    private void m2684H(View view, View view2, int i6) {
        Rect m2698e = m2698e();
        Rect m2698e2 = m2698e();
        try {
            m2722x(view2, m2698e);
            m2723y(view, i6, m2698e, m2698e2);
            view.layout(m2698e2.left, m2698e2.top, m2698e2.right, m2698e2.bottom);
        } finally {
            m2690S(m2698e);
            m2690S(m2698e2);
        }
    }

    /* renamed from: I */
    private void m2685I(View view, int i6, int i7) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        int m4035b = C0752r.m4035b(m2694X(c0459e.f3015c), i7);
        int i8 = m4035b & 7;
        int i9 = m4035b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i7 == 1) {
            i6 = width - i6;
        }
        int m2680A = m2680A(i6) - measuredWidth;
        if (i8 == 1) {
            m2680A += measuredWidth / 2;
        } else if (i8 == 5) {
            m2680A += measuredWidth;
        }
        int i10 = 0;
        if (i9 == 16) {
            i10 = 0 + (measuredHeight / 2);
        } else if (i9 == 80) {
            i10 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0459e).leftMargin, Math.min(m2680A, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0459e).topMargin, Math.min(i10, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: J */
    private void m2686J(View view, Rect rect, int i6) {
        boolean z5;
        boolean z6;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        if (C0664b1.m3595Y(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0459e c0459e = (C0459e) view.getLayoutParams();
            Behavior m2765f = c0459e.m2765f();
            Rect m2698e = m2698e();
            Rect m2698e2 = m2698e();
            m2698e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (m2765f == null || !m2765f.mo2729b(this, view, m2698e)) {
                m2698e.set(m2698e2);
            } else if (!m2698e2.contains(m2698e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + m2698e.toShortString() + " | Bounds:" + m2698e2.toShortString());
            }
            m2690S(m2698e2);
            if (m2698e.isEmpty()) {
                m2690S(m2698e);
                return;
            }
            int m4035b = C0752r.m4035b(c0459e.f3020h, i6);
            boolean z7 = true;
            if ((m4035b & 48) != 48 || (i11 = (m2698e.top - ((ViewGroup.MarginLayoutParams) c0459e).topMargin) - c0459e.f3022j) >= (i12 = rect.top)) {
                z5 = false;
            } else {
                m2696Z(view, i12 - i11);
                z5 = true;
            }
            if ((m4035b & 80) == 80 && (height = ((getHeight() - m2698e.bottom) - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin) + c0459e.f3022j) < (i10 = rect.bottom)) {
                m2696Z(view, height - i10);
                z5 = true;
            }
            if (!z5) {
                m2696Z(view, 0);
            }
            if ((m4035b & 3) != 3 || (i8 = (m2698e.left - ((ViewGroup.MarginLayoutParams) c0459e).leftMargin) - c0459e.f3021i) >= (i9 = rect.left)) {
                z6 = false;
            } else {
                m2695Y(view, i9 - i8);
                z6 = true;
            }
            if ((m4035b & 5) != 5 || (width = ((getWidth() - m2698e.right) - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin) + c0459e.f3021i) >= (i7 = rect.right)) {
                z7 = z6;
            } else {
                m2695Y(view, width - i7);
            }
            if (!z7) {
                m2695Y(view, 0);
            }
            m2690S(m2698e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    static Behavior m2687O(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f2988y;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<Behavior>>> threadLocal = f2985A;
            Map<String, Constructor<Behavior>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f2989z);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e6) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e6);
        }
    }

    /* renamed from: P */
    private boolean m2688P(MotionEvent motionEvent, int i6) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f2992g;
        m2681D(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z5 = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = list.get(i7);
            C0459e c0459e = (C0459e) view.getLayoutParams();
            Behavior m2765f = c0459e.m2765f();
            if (!(z5 || z6) || actionMasked == 0) {
                if (!z5 && m2765f != null) {
                    if (i6 == 0) {
                        z5 = m2765f.mo2738k(this, view, motionEvent);
                    } else if (i6 == 1) {
                        z5 = m2765f.mo2727D(this, view, motionEvent);
                    }
                    if (z5) {
                        this.f3000o = view;
                    }
                }
                boolean m2762c = c0459e.m2762c();
                boolean m2768i = c0459e.m2768i(this, view);
                z6 = m2768i && !m2762c;
                if (m2768i && !z6) {
                    break;
                }
            } else if (m2765f != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i6 == 0) {
                    m2765f.mo2738k(this, view, motionEvent2);
                } else if (i6 == 1) {
                    m2765f.mo2727D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z5;
    }

    /* renamed from: Q */
    private void m2689Q() {
        this.f2990c.clear();
        this.f2991f.m2783c();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C0459e m2704C = m2704C(childAt);
            m2704C.m2763d(this, childAt);
            this.f2991f.m2782b(childAt);
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 != i6) {
                    View childAt2 = getChildAt(i7);
                    if (m2704C.m2761b(this, childAt, childAt2)) {
                        if (!this.f2991f.m2784d(childAt2)) {
                            this.f2991f.m2782b(childAt2);
                        }
                        this.f2991f.m2781a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2990c.addAll(this.f2991f.m2787i());
        Collections.reverse(this.f2990c);
    }

    /* renamed from: S */
    private static void m2690S(Rect rect) {
        rect.setEmpty();
        f2987C.mo80a(rect);
    }

    /* renamed from: U */
    private void m2691U(boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            Behavior m2765f = ((C0459e) childAt.getLayoutParams()).m2765f();
            if (m2765f != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z5) {
                    m2765f.mo2738k(this, childAt, obtain);
                } else {
                    m2765f.mo2727D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ((C0459e) getChildAt(i7).getLayoutParams()).m2772m();
        }
        this.f3000o = null;
        this.f2997l = false;
    }

    /* renamed from: V */
    private static int m2692V(int i6) {
        if (i6 == 0) {
            return 17;
        }
        return i6;
    }

    /* renamed from: W */
    private static int m2693W(int i6) {
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        return (i6 & 112) == 0 ? i6 | 48 : i6;
    }

    /* renamed from: X */
    private static int m2694X(int i6) {
        if (i6 == 0) {
            return 8388661;
        }
        return i6;
    }

    /* renamed from: Y */
    private void m2695Y(View view, int i6) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        int i7 = c0459e.f3021i;
        if (i7 != i6) {
            C0664b1.m3606e0(view, i6 - i7);
            c0459e.f3021i = i6;
        }
    }

    /* renamed from: Z */
    private void m2696Z(View view, int i6) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        int i7 = c0459e.f3022j;
        if (i7 != i6) {
            C0664b1.m3608f0(view, i6 - i7);
            c0459e.f3022j = i6;
        }
    }

    /* renamed from: b0 */
    private void m2697b0() {
        if (!C0664b1.m3551B(this)) {
            C0664b1.m3568J0(this, null);
            return;
        }
        if (this.f3008w == null) {
            this.f3008w = new C0455a();
        }
        C0664b1.m3568J0(this, this.f3008w);
        setSystemUiVisibility(1280);
    }

    /* renamed from: e */
    private static Rect m2698e() {
        Rect mo81b = f2987C.mo81b();
        return mo81b == null ? new Rect() : mo81b;
    }

    /* renamed from: j */
    private static int m2699j(int i6, int i7, int i8) {
        return i6 < i7 ? i7 : i6 > i8 ? i8 : i6;
    }

    /* renamed from: n */
    private void m2700n(C0459e c0459e, Rect rect, int i6, int i7) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0459e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - ((ViewGroup.MarginLayoutParams) c0459e).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0459e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i7) - ((ViewGroup.MarginLayoutParams) c0459e).bottomMargin));
        rect.set(max, max2, i6 + max, i7 + max2);
    }

    /* renamed from: o */
    private C0708i3 m2701o(C0708i3 c0708i3) {
        Behavior m2765f;
        if (c0708i3.m3898p()) {
            return c0708i3;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (C0664b1.m3551B(childAt) && (m2765f = ((C0459e) childAt.getLayoutParams()).m2765f()) != null) {
                c0708i3 = m2765f.m2733f(this, childAt, c0708i3);
                if (c0708i3.m3898p()) {
                    break;
                }
            }
        }
        return c0708i3;
    }

    /* renamed from: z */
    private void m2702z(View view, int i6, Rect rect, Rect rect2, C0459e c0459e, int i7, int i8) {
        int m4035b = C0752r.m4035b(m2692V(c0459e.f3015c), i6);
        int m4035b2 = C0752r.m4035b(m2693W(c0459e.f3016d), i6);
        int i9 = m4035b & 7;
        int i10 = m4035b & 112;
        int i11 = m4035b2 & 7;
        int i12 = m4035b2 & 112;
        int width = i11 != 1 ? i11 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i12 != 16 ? i12 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i9 == 1) {
            width -= i7 / 2;
        } else if (i9 != 5) {
            width -= i7;
        }
        if (i10 == 16) {
            height -= i8 / 2;
        } else if (i10 != 80) {
            height -= i8;
        }
        rect2.set(width, height, i7 + width, i8 + height);
    }

    /* renamed from: B */
    void m2703B(View view, Rect rect) {
        rect.set(((C0459e) view.getLayoutParams()).m2767h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    C0459e m2704C(View view) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        if (!c0459e.f3014b) {
            if (view instanceof InterfaceC0456b) {
                Behavior behavior = ((InterfaceC0456b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0459e.m2773o(behavior);
            } else {
                InterfaceC0457c interfaceC0457c = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    interfaceC0457c = (InterfaceC0457c) cls.getAnnotation(InterfaceC0457c.class);
                    if (interfaceC0457c != null) {
                        break;
                    }
                }
                if (interfaceC0457c != null) {
                    try {
                        c0459e.m2773o(interfaceC0457c.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e6) {
                        Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0457c.value().getName() + " could not be instantiated. Did you forget a default constructor?", e6);
                    }
                }
            }
            c0459e.f3014b = true;
        }
        return c0459e;
    }

    /* renamed from: F */
    public boolean m2705F(View view, int i6, int i7) {
        Rect m2698e = m2698e();
        m2722x(view, m2698e);
        try {
            return m2698e.contains(i6, i7);
        } finally {
            m2690S(m2698e);
        }
    }

    /* renamed from: K */
    void m2706K(View view, int i6) {
        Behavior m2765f;
        C0459e c0459e = (C0459e) view.getLayoutParams();
        if (c0459e.f3023k != null) {
            Rect m2698e = m2698e();
            Rect m2698e2 = m2698e();
            Rect m2698e3 = m2698e();
            m2722x(c0459e.f3023k, m2698e);
            m2719u(view, false, m2698e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m2702z(view, i6, m2698e, m2698e3, c0459e, measuredWidth, measuredHeight);
            boolean z5 = (m2698e3.left == m2698e2.left && m2698e3.top == m2698e2.top) ? false : true;
            m2700n(c0459e, m2698e3, measuredWidth, measuredHeight);
            int i7 = m2698e3.left - m2698e2.left;
            int i8 = m2698e3.top - m2698e2.top;
            if (i7 != 0) {
                C0664b1.m3606e0(view, i7);
            }
            if (i8 != 0) {
                C0664b1.m3608f0(view, i8);
            }
            if (z5 && (m2765f = c0459e.m2765f()) != null) {
                m2765f.mo2735h(this, view, c0459e.f3023k);
            }
            m2690S(m2698e);
            m2690S(m2698e2);
            m2690S(m2698e3);
        }
    }

    /* renamed from: L */
    final void m2707L(int i6) {
        boolean z5;
        int m3557E = C0664b1.m3557E(this);
        int size = this.f2990c.size();
        Rect m2698e = m2698e();
        Rect m2698e2 = m2698e();
        Rect m2698e3 = m2698e();
        for (int i7 = 0; i7 < size; i7++) {
            View view = this.f2990c.get(i7);
            C0459e c0459e = (C0459e) view.getLayoutParams();
            if (i6 != 0 || view.getVisibility() != 8) {
                for (int i8 = 0; i8 < i7; i8++) {
                    if (c0459e.f3024l == this.f2990c.get(i8)) {
                        m2706K(view, m3557E);
                    }
                }
                m2719u(view, true, m2698e2);
                if (c0459e.f3019g != 0 && !m2698e2.isEmpty()) {
                    int m4035b = C0752r.m4035b(c0459e.f3019g, m3557E);
                    int i9 = m4035b & 112;
                    if (i9 == 48) {
                        m2698e.top = Math.max(m2698e.top, m2698e2.bottom);
                    } else if (i9 == 80) {
                        m2698e.bottom = Math.max(m2698e.bottom, getHeight() - m2698e2.top);
                    }
                    int i10 = m4035b & 7;
                    if (i10 == 3) {
                        m2698e.left = Math.max(m2698e.left, m2698e2.right);
                    } else if (i10 == 5) {
                        m2698e.right = Math.max(m2698e.right, getWidth() - m2698e2.left);
                    }
                }
                if (c0459e.f3020h != 0 && view.getVisibility() == 0) {
                    m2686J(view, m2698e, m3557E);
                }
                if (i6 != 2) {
                    m2703B(view, m2698e3);
                    if (!m2698e3.equals(m2698e2)) {
                        m2710R(view, m2698e2);
                    }
                }
                for (int i11 = i7 + 1; i11 < size; i11++) {
                    View view2 = this.f2990c.get(i11);
                    C0459e c0459e2 = (C0459e) view2.getLayoutParams();
                    Behavior m2765f = c0459e2.m2765f();
                    if (m2765f != null && m2765f.mo2732e(this, view2, view)) {
                        if (i6 == 0 && c0459e2.m2766g()) {
                            c0459e2.m2770k();
                        } else {
                            if (i6 != 2) {
                                z5 = m2765f.mo2735h(this, view2, view);
                            } else {
                                m2765f.mo2736i(this, view2, view);
                                z5 = true;
                            }
                            if (i6 == 1) {
                                c0459e2.m2774p(z5);
                            }
                        }
                    }
                }
            }
        }
        m2690S(m2698e);
        m2690S(m2698e2);
        m2690S(m2698e3);
    }

    /* renamed from: M */
    public void m2708M(View view, int i6) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        if (c0459e.m2760a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c0459e.f3023k;
        if (view2 != null) {
            m2684H(view, view2, i6);
            return;
        }
        int i7 = c0459e.f3017e;
        if (i7 >= 0) {
            m2685I(view, i7, i6);
        } else {
            m2683G(view, i6);
        }
    }

    /* renamed from: N */
    public void m2709N(View view, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
    }

    /* renamed from: R */
    void m2710R(View view, Rect rect) {
        ((C0459e) view.getLayoutParams()).m2775q(rect);
    }

    /* renamed from: T */
    void m2711T() {
        if (this.f2998m && this.f3002q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3002q);
        }
        this.f3003r = false;
    }

    /* renamed from: a0 */
    final C0708i3 m2712a0(C0708i3 c0708i3) {
        if (C0617c.m3349a(this.f3004s, c0708i3)) {
            return c0708i3;
        }
        this.f3004s = c0708i3;
        boolean z5 = c0708i3 != null && c0708i3.m3895l() > 0;
        this.f3005t = z5;
        setWillNotDraw(!z5 && getBackground() == null);
        C0708i3 m2701o = m2701o(c0708i3);
        requestLayout();
        return m2701o;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0459e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        Behavior behavior = c0459e.f3013a;
        if (behavior != null) {
            float m2731d = behavior.m2731d(this, view);
            if (m2731d > 0.0f) {
                if (this.f2994i == null) {
                    this.f2994i = new Paint();
                }
                this.f2994i.setColor(c0459e.f3013a.m2730c(this, view));
                this.f2994i.setAlpha(m2699j(Math.round(m2731d * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f2994i);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3006u;
        boolean z5 = false;
        if (drawable != null && drawable.isStateful()) {
            z5 = false | drawable.setState(drawableState);
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: f */
    public void mo831f(View view, View view2, int i6, int i7) {
        Behavior m2765f;
        this.f3009x.m4041c(view, view2, i6, i7);
        this.f3001p = view2;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            C0459e c0459e = (C0459e) childAt.getLayoutParams();
            if (c0459e.m2769j(i7) && (m2765f = c0459e.m2765f()) != null) {
                m2765f.m2749v(this, childAt, view, view2, i6, i7);
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: g */
    public void mo832g(View view, int i6) {
        this.f3009x.m4043e(view, i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            C0459e c0459e = (C0459e) childAt.getLayoutParams();
            if (c0459e.m2769j(i6)) {
                Behavior m2765f = c0459e.m2765f();
                if (m2765f != null) {
                    m2765f.mo2726C(this, childAt, view, i6);
                }
                c0459e.m2771l(i6);
                c0459e.m2770k();
            }
        }
        this.f3001p = null;
    }

    final List<View> getDependencySortedChildren() {
        m2689Q();
        return Collections.unmodifiableList(this.f2990c);
    }

    public final C0708i3 getLastWindowInsets() {
        return this.f3004s;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3009x.m4039a();
    }

    public Drawable getStatusBarBackground() {
        return this.f3006u;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: h */
    public void mo833h(View view, int i6, int i7, int[] iArr, int i8) {
        Behavior m2765f;
        int childCount = getChildCount();
        boolean z5 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0459e c0459e = (C0459e) childAt.getLayoutParams();
                if (c0459e.m2769j(i8) && (m2765f = c0459e.m2765f()) != null) {
                    int[] iArr2 = this.f2995j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    m2765f.mo2744q(this, childAt, view, i6, i7, iArr2, i8);
                    int[] iArr3 = this.f2995j;
                    i9 = i6 > 0 ? Math.max(i9, iArr3[0]) : Math.min(i9, iArr3[0]);
                    int[] iArr4 = this.f2995j;
                    i10 = i7 > 0 ? Math.max(i10, iArr4[1]) : Math.min(i10, iArr4[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
        if (z5) {
            m2707L(1);
        }
    }

    /* renamed from: i */
    void m2713i() {
        if (this.f2998m) {
            if (this.f3002q == null) {
                this.f3002q = new ViewTreeObserverOnPreDrawListenerC0460f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3002q);
        }
        this.f3003r = true;
    }

    @Override // androidx.core.view.InterfaceC0748q0
    /* renamed from: k */
    public void mo836k(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        Behavior m2765f;
        int childCount = getChildCount();
        boolean z5 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0459e c0459e = (C0459e) childAt.getLayoutParams();
                if (c0459e.m2769j(i10) && (m2765f = c0459e.m2765f()) != null) {
                    int[] iArr2 = this.f2995j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    m2765f.mo2747t(this, childAt, view, i6, i7, i8, i9, i10, iArr2);
                    int[] iArr3 = this.f2995j;
                    i11 = i8 > 0 ? Math.max(i11, iArr3[0]) : Math.min(i11, iArr3[0]);
                    i12 = i9 > 0 ? Math.max(i12, this.f2995j[1]) : Math.min(i12, this.f2995j[1]);
                    z5 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i11;
        iArr[1] = iArr[1] + i12;
        if (z5) {
            m2707L(1);
        }
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: l */
    public void mo837l(View view, int i6, int i7, int i8, int i9, int i10) {
        mo836k(view, i6, i7, i8, i9, 0, this.f2996k);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: m */
    public boolean mo838m(View view, View view2, int i6, int i7) {
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0459e c0459e = (C0459e) childAt.getLayoutParams();
                Behavior m2765f = c0459e.m2765f();
                if (m2765f != null) {
                    boolean mo2724A = m2765f.mo2724A(this, childAt, view, view2, i6, i7);
                    z5 |= mo2724A;
                    c0459e.m2776r(i7, mo2724A);
                } else {
                    c0459e.m2776r(i7, false);
                }
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2691U(false);
        if (this.f3003r) {
            if (this.f3002q == null) {
                this.f3002q = new ViewTreeObserverOnPreDrawListenerC0460f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3002q);
        }
        if (this.f3004s == null && C0664b1.m3551B(this)) {
            C0664b1.m3632r0(this);
        }
        this.f2998m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2691U(false);
        if (this.f3003r && this.f3002q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3002q);
        }
        View view = this.f3001p;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2998m = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3005t || this.f3006u == null) {
            return;
        }
        C0708i3 c0708i3 = this.f3004s;
        int m3895l = c0708i3 != null ? c0708i3.m3895l() : 0;
        if (m3895l > 0) {
            this.f3006u.setBounds(0, 0, getWidth(), m3895l);
            this.f3006u.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m2691U(true);
        }
        boolean m2688P = m2688P(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m2691U(true);
        }
        return m2688P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Behavior m2765f;
        int m3557E = C0664b1.m3557E(this);
        int size = this.f2990c.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.f2990c.get(i10);
            if (view.getVisibility() != 8 && ((m2765f = ((C0459e) view.getLayoutParams()).m2765f()) == null || !m2765f.mo2739l(this, view, m3557E))) {
                m2708M(view, m3557E);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x011a, code lost:
    
        if (r0.mo2740m(r30, r20, r11, r21, r23, 0) == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        Behavior m2765f;
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0459e c0459e = (C0459e) childAt.getLayoutParams();
                if (c0459e.m2769j(0) && (m2765f = c0459e.m2765f()) != null) {
                    z6 |= m2765f.m2741n(this, childAt, view, f6, f7, z5);
                }
            }
        }
        if (z6) {
            m2707L(1);
        }
        return z6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        Behavior m2765f;
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0459e c0459e = (C0459e) childAt.getLayoutParams();
                if (c0459e.m2769j(0) && (m2765f = c0459e.m2765f()) != null) {
                    z5 |= m2765f.mo2742o(this, childAt, view, f6, f7);
                }
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        mo833h(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        mo837l(view, i6, i7, i8, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        mo831f(view, view2, i6, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        SparseArray<Parcelable> sparseArray = savedState.f3010g;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            Behavior m2765f = m2704C(childAt).m2765f();
            if (id != -1 && m2765f != null && (parcelable2 = sparseArray.get(id)) != null) {
                m2765f.mo2751x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable mo2752y;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            Behavior m2765f = ((C0459e) childAt.getLayoutParams()).m2765f();
            if (id != -1 && m2765f != null && (mo2752y = m2765f.mo2752y(this, childAt)) != null) {
                sparseArray.append(id, mo2752y);
            }
        }
        savedState.f3010g = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return mo838m(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo832g(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f3000o
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.m2688P(r1, r4)
            if (r3 == 0) goto L2b
            goto L16
        L15:
            r3 = 0
        L16:
            android.view.View r6 = r0.f3000o
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0459e) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r6 = r6.m2765f()
            if (r6 == 0) goto L2b
            android.view.View r7 = r0.f3000o
            boolean r6 = r6.mo2727D(r0, r7, r1)
            goto L2c
        L2b:
            r6 = 0
        L2c:
            android.view.View r7 = r0.f3000o
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L57
        L54:
            r0.m2691U(r5)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public void m2714p(View view) {
        List m2785g = this.f2991f.m2785g(view);
        if (m2785g == null || m2785g.isEmpty()) {
            return;
        }
        for (int i6 = 0; i6 < m2785g.size(); i6++) {
            View view2 = (View) m2785g.get(i6);
            Behavior m2765f = ((C0459e) view2.getLayoutParams()).m2765f();
            if (m2765f != null) {
                m2765f.mo2735h(this, view2, view);
            }
        }
    }

    /* renamed from: q */
    void m2715q() {
        int childCount = getChildCount();
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            if (m2682E(getChildAt(i6))) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5 != this.f3003r) {
            if (z5) {
                m2713i();
            } else {
                m2711T();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C0459e generateDefaultLayoutParams() {
        return new C0459e(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        Behavior m2765f = ((C0459e) view.getLayoutParams()).m2765f();
        if (m2765f == null || !m2765f.mo2750w(this, view, rect, z5)) {
            return super.requestChildRectangleOnScreen(view, rect, z5);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (!z5 || this.f2997l) {
            return;
        }
        m2691U(false);
        this.f2997l = true;
    }

    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0459e generateLayoutParams(AttributeSet attributeSet) {
        return new C0459e(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z5) {
        super.setFitsSystemWindows(z5);
        m2697b0();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3007v = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f3006u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f3006u = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f3006u.setState(getDrawableState());
                }
                C0537a.m3109m(this.f3006u, C0664b1.m3557E(this));
                this.f3006u.setVisible(getVisibility() == 0, false);
                this.f3006u.setCallback(this);
            }
            C0664b1.m3620l0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i6) {
        setStatusBarBackground(new ColorDrawable(i6));
    }

    public void setStatusBarBackgroundResource(int i6) {
        setStatusBarBackground(i6 != 0 ? C0502a.m2899d(getContext(), i6) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
        boolean z5 = i6 == 0;
        Drawable drawable = this.f3006u;
        if (drawable == null || drawable.isVisible() == z5) {
            return;
        }
        this.f3006u.setVisible(z5, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C0459e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0459e ? new C0459e((C0459e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0459e((ViewGroup.MarginLayoutParams) layoutParams) : new C0459e(layoutParams);
    }

    /* renamed from: u */
    void m2719u(View view, boolean z5, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z5) {
            m2722x(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: v */
    public List<View> m2720v(View view) {
        List<View> m2786h = this.f2991f.m2786h(view);
        this.f2993h.clear();
        if (m2786h != null) {
            this.f2993h.addAll(m2786h);
        }
        return this.f2993h;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3006u;
    }

    /* renamed from: w */
    public List<View> m2721w(View view) {
        List m2785g = this.f2991f.m2785g(view);
        this.f2993h.clear();
        if (m2785g != null) {
            this.f2993h.addAll(m2785g);
        }
        return this.f2993h;
    }

    /* renamed from: x */
    void m2722x(View view, Rect rect) {
        C0463b.m2789a(this, view, rect);
    }

    /* renamed from: y */
    void m2723y(View view, int i6, Rect rect, Rect rect2) {
        C0459e c0459e = (C0459e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m2702z(view, i6, rect, rect2, c0459e, measuredWidth, measuredHeight);
        m2700n(c0459e, rect2, measuredWidth, measuredHeight);
    }
}
