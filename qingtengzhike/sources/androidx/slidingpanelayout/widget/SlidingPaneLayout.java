package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.core.content.C0502a;
import androidx.core.graphics.C0529c;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.animation.C0661a;
import androidx.customview.view.AbsSavedState;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import androidx.transition.C1227r;
import androidx.transition.ChangeBounds;
import androidx.window.layout.C1319r;
import androidx.window.layout.InterfaceC1314m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p161y.C3483d;
import p161y.InterfaceC3482c;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup implements InterfaceC3482c {

    /* renamed from: C */
    private static boolean f5212C;

    /* renamed from: A */
    private FoldingFeatureObserver.InterfaceC1135a f5213A;

    /* renamed from: B */
    private FoldingFeatureObserver f5214B;

    /* renamed from: c */
    private int f5215c;

    /* renamed from: f */
    private int f5216f;

    /* renamed from: g */
    private Drawable f5217g;

    /* renamed from: h */
    private Drawable f5218h;

    /* renamed from: i */
    private boolean f5219i;

    /* renamed from: j */
    View f5220j;

    /* renamed from: k */
    float f5221k;

    /* renamed from: l */
    private float f5222l;

    /* renamed from: m */
    int f5223m;

    /* renamed from: n */
    boolean f5224n;

    /* renamed from: o */
    private int f5225o;

    /* renamed from: p */
    private float f5226p;

    /* renamed from: q */
    private float f5227q;

    /* renamed from: r */
    private final List<InterfaceC1142e> f5228r;

    /* renamed from: s */
    private InterfaceC1142e f5229s;

    /* renamed from: t */
    final C3483d f5230t;

    /* renamed from: u */
    boolean f5231u;

    /* renamed from: v */
    private boolean f5232v;

    /* renamed from: w */
    private final Rect f5233w;

    /* renamed from: x */
    final ArrayList<RunnableC1140c> f5234x;

    /* renamed from: y */
    private int f5235y;

    /* renamed from: z */
    InterfaceC1314m f5236z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        private static final int[] f5237e = {R.attr.layout_weight};

        /* renamed from: a */
        public float f5238a;

        /* renamed from: b */
        boolean f5239b;

        /* renamed from: c */
        boolean f5240c;

        /* renamed from: d */
        Paint f5241d;

        public LayoutParams() {
            super(-1, -1);
            this.f5238a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5238a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5237e);
            this.f5238a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5238a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5238a = 0.0f;
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1137a();

        /* renamed from: g */
        boolean f5242g;

        /* renamed from: h */
        int f5243h;

        /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$SavedState$a */
        class C1137a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1137a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5242g = parcel.readInt() != 0;
            this.f5243h = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f5242g ? 1 : 0);
            parcel.writeInt(this.f5243h);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    class C1138a implements FoldingFeatureObserver.InterfaceC1135a {
        C1138a() {
        }

        @Override // androidx.slidingpanelayout.widget.FoldingFeatureObserver.InterfaceC1135a
        /* renamed from: a */
        public void mo6690a(InterfaceC1314m interfaceC1314m) {
            SlidingPaneLayout.this.f5236z = interfaceC1314m;
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.mo6897Z(300L);
            changeBounds.mo6901b0(C0661a.m3540a(0.2f, 0.0f, 0.0f, 1.0f));
            C1227r.m7012a(SlidingPaneLayout.this, changeBounds);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    class C1139b extends C0623a {

        /* renamed from: d */
        private final Rect f5245d = new Rect();

        C1139b() {
        }

        /* renamed from: n */
        private void m6719n(C0634c0 c0634c0, C0634c0 c0634c02) {
            Rect rect = this.f5245d;
            c0634c02.m3471n(rect);
            c0634c0.m3448Y(rect);
            c0634c0.m3434G0(c0634c02.m3442N());
            c0634c0.m3479r0(c0634c02.m3485v());
            c0634c0.m3455c0(c0634c02.m3475p());
            c0634c0.m3461g0(c0634c02.m3478r());
            c0634c0.m3462h0(c0634c02.m3431F());
            c0634c0.m3457d0(c0634c02.m3429E());
            c0634c0.m3465j0(c0634c02.m3433G());
            c0634c0.m3467k0(c0634c02.m3435H());
            c0634c0.m3446V(c0634c02.m3423B());
            c0634c0.m3492z0(c0634c02.m3440L());
            c0634c0.m3474o0(c0634c02.m3437I());
            c0634c0.m3450a(c0634c02.m3466k());
            c0634c0.m3477q0(c0634c02.m3482t());
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: f */
        public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3370f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            C0634c0 m3410Q = C0634c0.m3410Q(c0634c0);
            super.mo3371g(view, m3410Q);
            m6719n(c0634c0, m3410Q);
            m3410Q.m3444S();
            c0634c0.m3455c0("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            c0634c0.m3424B0(view);
            Object m3569K = C0664b1.m3569K(view);
            if (m3569K instanceof View) {
                c0634c0.m3483t0((View) m3569K);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i6);
                if (!m6720o(childAt) && childAt.getVisibility() == 0) {
                    C0664b1.m3560F0(childAt, 1);
                    c0634c0.m3454c(childAt);
                }
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: i */
        public boolean mo3373i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (m6720o(view)) {
                return false;
            }
            return super.mo3373i(viewGroup, view, accessibilityEvent);
        }

        /* renamed from: o */
        public boolean m6720o(View view) {
            return SlidingPaneLayout.this.m6706k(view);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    private class RunnableC1140c implements Runnable {

        /* renamed from: c */
        final View f5247c;

        /* renamed from: f */
        final /* synthetic */ SlidingPaneLayout f5248f;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5247c.getParent() == this.f5248f) {
                this.f5247c.setLayerType(0, null);
                this.f5248f.m6705j(this.f5247c);
            }
            this.f5248f.f5234x.remove(this);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    private class C1141d extends C3483d.c {
        C1141d() {
        }

        /* renamed from: n */
        private boolean m6721n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f5224n || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.m6708m() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.m6708m() || SlidingPaneLayout.this.getLockMode() != 2;
        }

        @Override // p161y.C3483d.c
        /* renamed from: a */
        public int mo4378a(View view, int i6, int i7) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f5220j.getLayoutParams();
            if (SlidingPaneLayout.this.m6707l()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.f5220j.getWidth());
                return Math.max(Math.min(i6, width), width - SlidingPaneLayout.this.f5223m);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i6, paddingLeft), SlidingPaneLayout.this.f5223m + paddingLeft);
        }

        @Override // p161y.C3483d.c
        /* renamed from: b */
        public int mo4379b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // p161y.C3483d.c
        /* renamed from: d */
        public int mo4380d(View view) {
            return SlidingPaneLayout.this.f5223m;
        }

        @Override // p161y.C3483d.c
        /* renamed from: f */
        public void mo4381f(int i6, int i7) {
            if (m6721n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f5230t.m17265c(slidingPaneLayout.f5220j, i7);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: h */
        public void mo4383h(int i6, int i7) {
            if (m6721n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f5230t.m17265c(slidingPaneLayout.f5220j, i7);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: i */
        public void mo4384i(View view, int i6) {
            SlidingPaneLayout.this.m6713u();
        }

        @Override // p161y.C3483d.c
        /* renamed from: j */
        public void mo4385j(int i6) {
            SlidingPaneLayout slidingPaneLayout;
            boolean z5;
            if (SlidingPaneLayout.this.f5230t.m17250B() == 0) {
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                if (slidingPaneLayout2.f5221k == 1.0f) {
                    slidingPaneLayout2.m6715x(slidingPaneLayout2.f5220j);
                    SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                    slidingPaneLayout3.m6702d(slidingPaneLayout3.f5220j);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z5 = false;
                } else {
                    slidingPaneLayout2.m6703e(slidingPaneLayout2.f5220j);
                    slidingPaneLayout = SlidingPaneLayout.this;
                    z5 = true;
                }
                slidingPaneLayout.f5231u = z5;
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: k */
        public void mo4386k(View view, int i6, int i7, int i8, int i9) {
            SlidingPaneLayout.this.m6710p(i6);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p161y.C3483d.c
        /* renamed from: l */
        public void mo4387l(View view, float f6, float f7) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.m6707l()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f6 < 0.0f || (f6 == 0.0f && SlidingPaneLayout.this.f5221k > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f5223m;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f5220j.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f6 > 0.0f || (f6 == 0.0f && SlidingPaneLayout.this.f5221k > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f5223m;
                }
            }
            SlidingPaneLayout.this.f5230t.m17259P(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // p161y.C3483d.c
        /* renamed from: m */
        public boolean mo4388m(View view, int i6) {
            if (m6721n()) {
                return ((LayoutParams) view.getLayoutParams()).f5239b;
            }
            return false;
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    public interface InterfaceC1142e {
        /* renamed from: a */
        void m6722a(View view, float f6);

        /* renamed from: b */
        void m6723b(View view);

        /* renamed from: c */
        void m6724c(View view);
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$f */
    private static class C1143f extends FrameLayout {
        C1143f(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    static {
        f5212C = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5215c = 0;
        this.f5221k = 1.0f;
        this.f5228r = new CopyOnWriteArrayList();
        this.f5232v = true;
        this.f5233w = new Rect();
        this.f5234x = new ArrayList<>();
        this.f5213A = new C1138a();
        float f6 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        C0664b1.m3638u0(this, new C1139b());
        C0664b1.m3560F0(this, 1);
        C3483d m17241o = C3483d.m17241o(this, 0.5f, new C1141d());
        this.f5230t = m17241o;
        m17241o.m17258O(f6 * 400.0f);
        setFoldingFeatureObserver(new FoldingFeatureObserver(C1319r.m7412a(context), C0502a.m2902g(context)));
    }

    /* renamed from: c */
    private boolean m6691c(int i6) {
        if (!this.f5219i) {
            this.f5231u = false;
        }
        if (!this.f5232v && !m6714v(1.0f, i6)) {
            return false;
        }
        this.f5231u = false;
        return true;
    }

    /* renamed from: g */
    private static Activity m6692g(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private C0529c getSystemGestureInsets() {
        C0708i3 m3571L;
        if (!f5212C || (m3571L = C0664b1.m3571L(this)) == null) {
            return null;
        }
        return m3571L.m3891h();
    }

    /* renamed from: h */
    private static Rect m6693h(InterfaceC1314m interfaceC1314m, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i6 = iArr[0];
        Rect rect = new Rect(i6, iArr[1], view.getWidth() + i6, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(interfaceC1314m.getBounds());
        boolean intersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !intersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    /* renamed from: i */
    private static int m6694i(View view) {
        return view instanceof C1143f ? C0664b1.m3561G(((C1143f) view).getChildAt(0)) : C0664b1.m3561G(view);
    }

    /* renamed from: o */
    private static int m6695o(View view, int i6, int i7) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        return ((ViewGroup.MarginLayoutParams) layoutParams).width == 0 && (layoutParams.f5238a > 0.0f ? 1 : (layoutParams.f5238a == 0.0f ? 0 : -1)) > 0 ? ViewGroup.getChildMeasureSpec(i6, i7, ((ViewGroup.MarginLayoutParams) layoutParams).height) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824);
    }

    /* renamed from: r */
    private boolean m6696r(int i6) {
        if (!this.f5219i) {
            this.f5231u = true;
        }
        if (!this.f5232v && !m6714v(0.0f, i6)) {
            return false;
        }
        this.f5231u = true;
        return true;
    }

    /* renamed from: s */
    private void m6697s(float f6) {
        boolean m6707l = m6707l();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != this.f5220j) {
                float f7 = 1.0f - this.f5222l;
                int i7 = this.f5225o;
                this.f5222l = f6;
                int i8 = ((int) (f7 * i7)) - ((int) ((1.0f - f6) * i7));
                if (m6707l) {
                    i8 = -i8;
                }
                childAt.offsetLeftAndRight(i8);
            }
        }
    }

    private void setFoldingFeatureObserver(FoldingFeatureObserver foldingFeatureObserver) {
        this.f5214B = foldingFeatureObserver;
        foldingFeatureObserver.m6687f(this.f5213A);
    }

    /* renamed from: w */
    private ArrayList<Rect> m6698w() {
        Rect m6693h;
        InterfaceC1314m interfaceC1314m = this.f5236z;
        if (interfaceC1314m == null || !interfaceC1314m.mo7389b() || this.f5236z.getBounds().left == 0 || this.f5236z.getBounds().top != 0 || (m6693h = m6693h(this.f5236z, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), m6693h.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList<>(Arrays.asList(rect, new Rect(Math.min(width, m6693h.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    /* renamed from: y */
    private static boolean m6699y(View view) {
        return view.isOpaque();
    }

    /* renamed from: a */
    public void m6700a(InterfaceC1142e interfaceC1142e) {
        this.f5228r.add(interfaceC1142e);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new C1143f(view), i6, layoutParams);
        } else {
            super.addView(view, i6, layoutParams);
        }
    }

    /* renamed from: b */
    public boolean m6701b() {
        return m6691c(0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f5230t.m17268n(true)) {
            if (this.f5219i) {
                C0664b1.m3620l0(this);
            } else {
                this.f5230t.m17263a();
            }
        }
    }

    /* renamed from: d */
    void m6702d(View view) {
        Iterator<InterfaceC1142e> it = this.f5228r.iterator();
        while (it.hasNext()) {
            it.next().m6724c(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        int i7;
        super.draw(canvas);
        Drawable drawable = m6707l() ? this.f5218h : this.f5217g;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m6707l()) {
            i7 = childAt.getRight();
            i6 = intrinsicWidth + i7;
        } else {
            int left = childAt.getLeft();
            int i8 = left - intrinsicWidth;
            i6 = left;
            i7 = i8;
        }
        drawable.setBounds(i7, top, i6, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        C3483d c3483d;
        int m17271x;
        int i6;
        if (m6707l() ^ m6708m()) {
            this.f5230t.m17257N(1);
            C0529c systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                c3483d = this.f5230t;
                m17271x = c3483d.m17271x();
                i6 = systemGestureInsets.f3174a;
                c3483d.m17256M(Math.max(m17271x, i6));
            }
        } else {
            this.f5230t.m17257N(2);
            C0529c systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                c3483d = this.f5230t;
                m17271x = c3483d.m17271x();
                i6 = systemGestureInsets2.f3176c;
                c3483d.m17256M(Math.max(m17271x, i6));
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.f5219i && !layoutParams.f5239b && this.f5220j != null) {
            canvas.getClipBounds(this.f5233w);
            if (m6707l()) {
                Rect rect = this.f5233w;
                rect.left = Math.max(rect.left, this.f5220j.getRight());
            } else {
                Rect rect2 = this.f5233w;
                rect2.right = Math.min(rect2.right, this.f5220j.getLeft());
            }
            canvas.clipRect(this.f5233w);
        }
        boolean drawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    void m6703e(View view) {
        Iterator<InterfaceC1142e> it = this.f5228r.iterator();
        while (it.hasNext()) {
            it.next().m6723b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: f */
    void m6704f(View view) {
        Iterator<InterfaceC1142e> it = this.f5228r.iterator();
        while (it.hasNext()) {
            it.next().m6722a(view, this.f5221k);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Deprecated
    public int getCoveredFadeColor() {
        return this.f5216f;
    }

    public final int getLockMode() {
        return this.f5235y;
    }

    public int getParallaxDistance() {
        return this.f5225o;
    }

    @Deprecated
    public int getSliderFadeColor() {
        return this.f5215c;
    }

    /* renamed from: j */
    void m6705j(View view) {
        C0664b1.m3566I0(view, ((LayoutParams) view.getLayoutParams()).f5241d);
    }

    /* renamed from: k */
    boolean m6706k(View view) {
        if (view == null) {
            return false;
        }
        return this.f5219i && ((LayoutParams) view.getLayoutParams()).f5240c && this.f5221k > 0.0f;
    }

    /* renamed from: l */
    boolean m6707l() {
        return C0664b1.m3557E(this) == 1;
    }

    /* renamed from: m */
    public boolean m6708m() {
        return !this.f5219i || this.f5221k == 0.0f;
    }

    /* renamed from: n */
    public boolean m6709n() {
        return this.f5219i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Activity m6692g;
        super.onAttachedToWindow();
        this.f5232v = true;
        if (this.f5214B == null || (m6692g = m6692g(getContext())) == null) {
            return;
        }
        this.f5214B.m6686e(m6692g);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5232v = true;
        FoldingFeatureObserver foldingFeatureObserver = this.f5214B;
        if (foldingFeatureObserver != null) {
            foldingFeatureObserver.m6688g();
        }
        int size = this.f5234x.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f5234x.get(i6).run();
        }
        this.f5234x.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f5219i && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f5231u = this.f5230t.m17253F(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f5219i || (this.f5224n && actionMasked != 0)) {
            this.f5230t.m17264b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.f5230t.m17264b();
            return false;
        }
        if (actionMasked == 0) {
            this.f5224n = false;
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f5226p = x5;
            this.f5227q = y5;
            if (this.f5230t.m17253F(this.f5220j, (int) x5, (int) y5) && m6706k(this.f5220j)) {
                z5 = true;
                return this.f5230t.m17260Q(motionEvent) || z5;
            }
        } else if (actionMasked == 2) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            float abs = Math.abs(x6 - this.f5226p);
            float abs2 = Math.abs(y6 - this.f5227q);
            if (abs > this.f5230t.m17249A() && abs2 > abs) {
                this.f5230t.m17264b();
                this.f5224n = true;
                return false;
            }
        }
        z5 = false;
        if (this.f5230t.m17260Q(motionEvent)) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean m6707l = m6707l();
        int i15 = i8 - i6;
        int paddingRight = m6707l ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = m6707l ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f5232v) {
            this.f5221k = (this.f5219i && this.f5231u) ? 0.0f : 1.0f;
        }
        int i16 = paddingRight;
        int i17 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() == 8) {
                i10 = i16;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f5239b) {
                    int i18 = i15 - paddingLeft;
                    int min = (Math.min(paddingRight, i18) - i16) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f5223m = min;
                    int i19 = m6707l ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f5240c = ((i16 + i19) + min) + (measuredWidth / 2) > i18;
                    int i20 = (int) (min * this.f5221k);
                    this.f5221k = i20 / min;
                    i10 = i16 + i19 + i20;
                    i11 = 0;
                } else if (!this.f5219i || (i12 = this.f5225o) == 0) {
                    i10 = paddingRight;
                    i11 = 0;
                } else {
                    i11 = (int) ((1.0f - this.f5221k) * i12);
                    i10 = paddingRight;
                }
                if (m6707l) {
                    i14 = (i15 - i10) + i11;
                    i13 = i14 - measuredWidth;
                } else {
                    i13 = i10 - i11;
                    i14 = i13 + measuredWidth;
                }
                childAt.layout(i13, paddingTop, i14, childAt.getMeasuredHeight() + paddingTop);
                InterfaceC1314m interfaceC1314m = this.f5236z;
                paddingRight += childAt.getWidth() + Math.abs((interfaceC1314m != null && interfaceC1314m.mo7388a() == InterfaceC1314m.a.f5987c && this.f5236z.mo7389b()) ? this.f5236z.getBounds().width() : 0);
            }
            i17++;
            i16 = i10;
        }
        if (this.f5232v) {
            if (this.f5219i && this.f5225o != 0) {
                m6697s(this.f5221k);
            }
            m6715x(this.f5220j);
        }
        this.f5232v = false;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        ?? r8 = 0;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            i8 = 0;
        } else if (mode2 != 1073741824) {
            i8 = 0;
            paddingTop = 0;
        } else {
            i8 = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = i8;
        }
        int max = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f5220j = null;
        int i12 = max;
        int i13 = 0;
        boolean z5 = false;
        float f6 = 0.0f;
        while (true) {
            i9 = 8;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i14 = size;
            if (childAt.getVisibility() == 8) {
                layoutParams.f5240c = r8;
            } else {
                float f7 = layoutParams.f5238a;
                if (f7 > 0.0f) {
                    f6 += f7;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width == 0) {
                    }
                }
                int max2 = Math.max(max - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), (int) r8);
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                childAt.measure(i15 == -2 ? View.MeasureSpec.makeMeasureSpec(max2, mode == 0 ? mode : Integer.MIN_VALUE) : i15 == -1 ? View.MeasureSpec.makeMeasureSpec(max2, mode) : View.MeasureSpec.makeMeasureSpec(i15, 1073741824), ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i8) {
                    if (mode2 == Integer.MIN_VALUE) {
                        i8 = Math.min(measuredHeight, paddingTop);
                    } else if (mode2 == 0) {
                        i8 = measuredHeight;
                    }
                }
                i12 -= measuredWidth;
                if (i13 != 0) {
                    boolean z6 = i12 < 0;
                    layoutParams.f5239b = z6;
                    z5 |= z6;
                    if (z6) {
                        this.f5220j = childAt;
                    }
                }
            }
            i13++;
            size = i14;
            r8 = 0;
        }
        int i16 = size;
        int i17 = i12;
        if (z5 || f6 > 0.0f) {
            int i18 = 0;
            while (i18 < childCount) {
                View childAt2 = getChildAt(i18);
                if (childAt2.getVisibility() != i9) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    int measuredWidth2 = ((ViewGroup.MarginLayoutParams) layoutParams2).width == 0 && (layoutParams2.f5238a > 0.0f ? 1 : (layoutParams2.f5238a == 0.0f ? 0 : -1)) > 0 ? 0 : childAt2.getMeasuredWidth();
                    if (z5) {
                        i10 = max - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        i11 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    } else if (layoutParams2.f5238a > 0.0f) {
                        i10 = measuredWidth2 + ((int) ((layoutParams2.f5238a * Math.max(0, i17)) / f6));
                        i11 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    } else {
                        i10 = measuredWidth2;
                        i11 = 0;
                    }
                    int m6695o = m6695o(childAt2, i7, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth2 != i10) {
                        childAt2.measure(i11, m6695o);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > i8) {
                            if (mode2 == Integer.MIN_VALUE) {
                                measuredHeight2 = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 != 0) {
                            }
                            i8 = measuredHeight2;
                        }
                    }
                }
                i18++;
                i9 = 8;
            }
        }
        ArrayList<Rect> m6698w = m6698w();
        if (m6698w != null && !z5) {
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = m6698w.get(i19);
                    LayoutParams layoutParams3 = (LayoutParams) childAt3.getLayoutParams();
                    int i20 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), makeMeasureSpec);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) == 1 || (m6694i(childAt3) != 0 && rect.width() < m6694i(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(max - i20, 1073741824), makeMeasureSpec);
                        if (i19 != 0) {
                            layoutParams3.f5239b = true;
                            this.f5220j = childAt3;
                            z5 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), makeMeasureSpec);
                    }
                }
            }
        }
        setMeasuredDimension(i16, i8 + getPaddingTop() + getPaddingBottom());
        this.f5219i = z5;
        if (this.f5230t.m17250B() == 0 || z5) {
            return;
        }
        this.f5230t.m17263a();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        if (savedState.f5242g) {
            m6711q();
        } else {
            m6701b();
        }
        this.f5231u = savedState.f5242g;
        setLockMode(savedState.f5243h);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5242g = m6709n() ? m6708m() : this.f5231u;
        savedState.f5243h = this.f5235y;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8) {
            this.f5232v = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f5219i) {
            return super.onTouchEvent(motionEvent);
        }
        this.f5230t.m17254G(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f5226p = x5;
            this.f5227q = y5;
        } else if (actionMasked == 1 && m6706k(this.f5220j)) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            float f6 = x6 - this.f5226p;
            float f7 = y6 - this.f5227q;
            int m17249A = this.f5230t.m17249A();
            if ((f6 * f6) + (f7 * f7) < m17249A * m17249A && this.f5230t.m17253F(this.f5220j, (int) x6, (int) y6)) {
                m6691c(0);
            }
        }
        return true;
    }

    /* renamed from: p */
    void m6710p(int i6) {
        if (this.f5220j == null) {
            this.f5221k = 0.0f;
            return;
        }
        boolean m6707l = m6707l();
        LayoutParams layoutParams = (LayoutParams) this.f5220j.getLayoutParams();
        int width = this.f5220j.getWidth();
        if (m6707l) {
            i6 = (getWidth() - i6) - width;
        }
        float paddingRight = (i6 - ((m6707l ? getPaddingRight() : getPaddingLeft()) + (m6707l ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.f5223m;
        this.f5221k = paddingRight;
        if (this.f5225o != 0) {
            m6697s(paddingRight);
        }
        m6704f(this.f5220j);
    }

    /* renamed from: q */
    public boolean m6711q() {
        return m6696r(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof C1143f) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f5219i) {
            return;
        }
        this.f5231u = view == this.f5220j;
    }

    @Deprecated
    public void setCoveredFadeColor(int i6) {
        this.f5216f = i6;
    }

    public final void setLockMode(int i6) {
        this.f5235y = i6;
    }

    @Deprecated
    public void setPanelSlideListener(InterfaceC1142e interfaceC1142e) {
        InterfaceC1142e interfaceC1142e2 = this.f5229s;
        if (interfaceC1142e2 != null) {
            m6712t(interfaceC1142e2);
        }
        if (interfaceC1142e != null) {
            m6700a(interfaceC1142e);
        }
        this.f5229s = interfaceC1142e;
    }

    public void setParallaxDistance(int i6) {
        this.f5225o = i6;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f5217g = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.f5218h = drawable;
    }

    @Deprecated
    public void setShadowResource(int i6) {
        setShadowDrawableLeft(getResources().getDrawable(i6));
    }

    public void setShadowResourceLeft(int i6) {
        setShadowDrawableLeft(C0502a.m2899d(getContext(), i6));
    }

    public void setShadowResourceRight(int i6) {
        setShadowDrawableRight(C0502a.m2899d(getContext(), i6));
    }

    @Deprecated
    public void setSliderFadeColor(int i6) {
        this.f5215c = i6;
    }

    /* renamed from: t */
    public void m6712t(InterfaceC1142e interfaceC1142e) {
        this.f5228r.remove(interfaceC1142e);
    }

    /* renamed from: u */
    void m6713u() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: v */
    boolean m6714v(float f6, int i6) {
        int paddingLeft;
        if (!this.f5219i) {
            return false;
        }
        boolean m6707l = m6707l();
        LayoutParams layoutParams = (LayoutParams) this.f5220j.getLayoutParams();
        if (m6707l) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f6 * this.f5223m)) + this.f5220j.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f6 * this.f5223m));
        }
        C3483d c3483d = this.f5230t;
        View view = this.f5220j;
        if (!c3483d.m17261R(view, paddingLeft, view.getTop())) {
            return false;
        }
        m6713u();
        C0664b1.m3620l0(this);
        return true;
    }

    /* renamed from: x */
    void m6715x(View view) {
        int i6;
        int i7;
        int i8;
        int i9;
        View childAt;
        boolean z5;
        View view2 = view;
        boolean m6707l = m6707l();
        int width = m6707l ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = m6707l ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m6699y(view)) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        } else {
            i6 = view.getLeft();
            i7 = view.getRight();
            i8 = view.getTop();
            i9 = view.getBottom();
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount && (childAt = getChildAt(i10)) != view2) {
            if (childAt.getVisibility() == 8) {
                z5 = m6707l;
            } else {
                z5 = m6707l;
                childAt.setVisibility((Math.max(m6707l ? paddingLeft : width, childAt.getLeft()) < i6 || Math.max(paddingTop, childAt.getTop()) < i8 || Math.min(m6707l ? width : paddingLeft, childAt.getRight()) > i7 || Math.min(height, childAt.getBottom()) > i9) ? 0 : 4);
            }
            i10++;
            view2 = view;
            m6707l = z5;
        }
    }
}
