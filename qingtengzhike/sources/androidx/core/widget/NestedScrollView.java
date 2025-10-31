package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0738o0;
import androidx.core.view.C0753r0;
import androidx.core.view.InterfaceC0733n0;
import androidx.core.view.InterfaceC0748q0;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.C0638e0;
import java.util.ArrayList;
import p125s.C3309a;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0748q0, InterfaceC0733n0 {

    /* renamed from: E */
    private static final C0798a f3516E = new C0798a();

    /* renamed from: F */
    private static final int[] f3517F = {R.attr.fillViewport};

    /* renamed from: A */
    private final C0753r0 f3518A;

    /* renamed from: B */
    private final C0738o0 f3519B;

    /* renamed from: C */
    private float f3520C;

    /* renamed from: D */
    private InterfaceC0800c f3521D;

    /* renamed from: c */
    private long f3522c;

    /* renamed from: f */
    private final Rect f3523f;

    /* renamed from: g */
    private OverScroller f3524g;

    /* renamed from: h */
    public EdgeEffect f3525h;

    /* renamed from: i */
    public EdgeEffect f3526i;

    /* renamed from: j */
    private int f3527j;

    /* renamed from: k */
    private boolean f3528k;

    /* renamed from: l */
    private boolean f3529l;

    /* renamed from: m */
    private View f3530m;

    /* renamed from: n */
    private boolean f3531n;

    /* renamed from: o */
    private VelocityTracker f3532o;

    /* renamed from: p */
    private boolean f3533p;

    /* renamed from: q */
    private boolean f3534q;

    /* renamed from: r */
    private int f3535r;

    /* renamed from: s */
    private int f3536s;

    /* renamed from: t */
    private int f3537t;

    /* renamed from: u */
    private int f3538u;

    /* renamed from: v */
    private final int[] f3539v;

    /* renamed from: w */
    private final int[] f3540w;

    /* renamed from: x */
    private int f3541x;

    /* renamed from: y */
    private int f3542y;

    /* renamed from: z */
    private SavedState f3543z;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0797a();

        /* renamed from: c */
        public int f3544c;

        /* renamed from: androidx.core.widget.NestedScrollView$SavedState$a */
        class C0797a implements Parcelable.Creator<SavedState> {
            C0797a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f3544c = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f3544c + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f3544c);
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$a */
    static class C0798a extends C0623a {
        C0798a() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: f */
        public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3370f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            C0638e0.m3509a(accessibilityEvent, nestedScrollView.getScrollX());
            C0638e0.m3510b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            int scrollRange;
            super.mo3371g(view, c0634c0);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c0634c0.m3455c0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c0634c0.m3491y0(true);
            if (nestedScrollView.getScrollY() > 0) {
                c0634c0.m3452b(C0634c0.a.f3380r);
                c0634c0.m3452b(C0634c0.a.f3352C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c0634c0.m3452b(C0634c0.a.f3379q);
                c0634c0.m3452b(C0634c0.a.f3354E);
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: j */
        public boolean mo3374j(View view, int i6, Bundle bundle) {
            if (super.mo3374j(view, i6, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i6 != 4096) {
                if (i6 == 8192 || i6 == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m4159Q(0, max, true);
                    return true;
                }
                if (i6 != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m4159Q(0, min, true);
            return true;
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$b */
    static class C0799b {
        /* renamed from: a */
        static boolean m4172a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* renamed from: androidx.core.widget.NestedScrollView$c */
    public interface InterfaceC0800c {
        /* renamed from: a */
        void mo304a(NestedScrollView nestedScrollView, int i6, int i7, int i8, int i9);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3309a.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f3523f = new Rect();
        this.f3528k = true;
        this.f3529l = false;
        this.f3530m = null;
        this.f3531n = false;
        this.f3534q = true;
        this.f3538u = -1;
        this.f3539v = new int[2];
        this.f3540w = new int[2];
        this.f3525h = C0815h.m4233a(context, attributeSet);
        this.f3526i = C0815h.m4233a(context, attributeSet);
        m4153y();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3517F, i6, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f3518A = new C0753r0(this);
        this.f3519B = new C0738o0(this);
        setNestedScrollingEnabled(true);
        C0664b1.m3638u0(this, f3516E);
    }

    /* renamed from: A */
    private boolean m4130A(View view) {
        return !m4132C(view, 0, getHeight());
    }

    /* renamed from: B */
    private static boolean m4131B(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m4131B((View) parent, view2);
    }

    /* renamed from: C */
    private boolean m4132C(View view, int i6, int i7) {
        view.getDrawingRect(this.f3523f);
        offsetDescendantRectToMyCoords(view, this.f3523f);
        return this.f3523f.bottom + i6 >= getScrollY() && this.f3523f.top - i6 <= getScrollY() + i7;
    }

    /* renamed from: D */
    private void m4133D(int i6, int i7, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i6);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3519B.m4003e(0, scrollY2, 0, i6 - scrollY2, null, i7, iArr);
    }

    /* renamed from: E */
    private void m4134E(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3538u) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.f3527j = (int) motionEvent.getY(i6);
            this.f3538u = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f3532o;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: H */
    private void m4135H() {
        VelocityTracker velocityTracker = this.f3532o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3532o = null;
        }
    }

    /* renamed from: I */
    private int m4136I(int i6, float f6) {
        float m4236d;
        EdgeEffect edgeEffect;
        float width = f6 / getWidth();
        float height = i6 / getHeight();
        float f7 = 0.0f;
        if (C0815h.m4234b(this.f3525h) != 0.0f) {
            m4236d = -C0815h.m4236d(this.f3525h, -height, width);
            if (C0815h.m4234b(this.f3525h) == 0.0f) {
                edgeEffect = this.f3525h;
                edgeEffect.onRelease();
            }
            f7 = m4236d;
        } else if (C0815h.m4234b(this.f3526i) != 0.0f) {
            m4236d = C0815h.m4236d(this.f3526i, height, 1.0f - width);
            if (C0815h.m4234b(this.f3526i) == 0.0f) {
                edgeEffect = this.f3526i;
                edgeEffect.onRelease();
            }
            f7 = m4236d;
        }
        int round = Math.round(f7 * getHeight());
        if (round != 0) {
            invalidate();
        }
        return round;
    }

    /* renamed from: J */
    private void m4137J(boolean z5) {
        if (z5) {
            m4160R(2, 1);
        } else {
            m4161T(1);
        }
        this.f3542y = getScrollY();
        C0664b1.m3620l0(this);
    }

    /* renamed from: K */
    private boolean m4138K(int i6, int i7, int i8) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = height + scrollY;
        boolean z5 = false;
        boolean z6 = i6 == 33;
        View m4150s = m4150s(z6, i7, i8);
        if (m4150s == null) {
            m4150s = this;
        }
        if (i7 < scrollY || i8 > i9) {
            m4147o(z6 ? i7 - scrollY : i8 - i9);
            z5 = true;
        }
        if (m4150s != findFocus()) {
            m4150s.requestFocus(i6);
        }
        return z5;
    }

    /* renamed from: L */
    private void m4139L(View view) {
        view.getDrawingRect(this.f3523f);
        offsetDescendantRectToMyCoords(view, this.f3523f);
        int m4163i = m4163i(this.f3523f);
        if (m4163i != 0) {
            scrollBy(0, m4163i);
        }
    }

    /* renamed from: M */
    private boolean m4140M(Rect rect, boolean z5) {
        int m4163i = m4163i(rect);
        boolean z6 = m4163i != 0;
        if (z6) {
            if (z5) {
                scrollBy(0, m4163i);
            } else {
                m4157N(0, m4163i);
            }
        }
        return z6;
    }

    /* renamed from: O */
    private void m4141O(int i6, int i7, int i8, boolean z5) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3522c > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3524g.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i7 + scrollY, Math.max(0, height - height2))) - scrollY, i8);
            m4137J(z5);
        } else {
            if (!this.f3524g.isFinished()) {
                m4143a();
            }
            scrollBy(i6, i7);
        }
        this.f3522c = AnimationUtils.currentAnimationTimeMillis();
    }

    /* renamed from: S */
    private boolean m4142S(MotionEvent motionEvent) {
        boolean z5;
        if (C0815h.m4234b(this.f3525h) != 0.0f) {
            C0815h.m4236d(this.f3525h, 0.0f, motionEvent.getX() / getWidth());
            z5 = true;
        } else {
            z5 = false;
        }
        if (C0815h.m4234b(this.f3526i) == 0.0f) {
            return z5;
        }
        C0815h.m4236d(this.f3526i, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* renamed from: a */
    private void m4143a() {
        this.f3524g.abortAnimation();
        m4161T(1);
    }

    /* renamed from: c */
    private boolean m4144c() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    /* renamed from: d */
    private boolean m4145d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* renamed from: e */
    private static int m4146e(int i6, int i7, int i8) {
        if (i7 >= i8 || i6 < 0) {
            return 0;
        }
        return i7 + i6 > i8 ? i8 - i7 : i6;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f3520C == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f3520C = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f3520C;
    }

    /* renamed from: o */
    private void m4147o(int i6) {
        if (i6 != 0) {
            if (this.f3534q) {
                m4157N(0, i6);
            } else {
                scrollBy(0, i6);
            }
        }
    }

    /* renamed from: p */
    private boolean m4148p(int i6) {
        EdgeEffect edgeEffect;
        if (C0815h.m4234b(this.f3525h) != 0.0f) {
            edgeEffect = this.f3525h;
        } else {
            if (C0815h.m4234b(this.f3526i) == 0.0f) {
                return false;
            }
            edgeEffect = this.f3526i;
            i6 = -i6;
        }
        edgeEffect.onAbsorb(i6);
        return true;
    }

    /* renamed from: q */
    private void m4149q() {
        this.f3531n = false;
        m4135H();
        m4161T(0);
        this.f3525h.onRelease();
        this.f3526i.onRelease();
    }

    /* renamed from: s */
    private View m4150s(boolean z5, int i6, int i7) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i6 < bottom && top < i7) {
                boolean z7 = i6 < top && bottom < i7;
                if (view == null) {
                    view = view2;
                    z6 = z7;
                } else {
                    boolean z8 = (z5 && top < view.getTop()) || (!z5 && bottom > view.getBottom());
                    if (z6) {
                        if (z7) {
                            if (!z8) {
                            }
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z6 = true;
                    } else {
                        if (!z8) {
                        }
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* renamed from: w */
    private boolean m4151w(int i6, int i7) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i7 >= childAt.getTop() - scrollY && i7 < childAt.getBottom() - scrollY && i6 >= childAt.getLeft() && i6 < childAt.getRight();
    }

    /* renamed from: x */
    private void m4152x() {
        VelocityTracker velocityTracker = this.f3532o;
        if (velocityTracker == null) {
            this.f3532o = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: y */
    private void m4153y() {
        this.f3524g = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3535r = viewConfiguration.getScaledTouchSlop();
        this.f3536s = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3537t = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* renamed from: z */
    private void m4154z() {
        if (this.f3532o == null) {
            this.f3532o = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005a  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m4155F(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r12 = this;
            r0 = r12
            int r1 = r12.getOverScrollMode()
            int r2 = r12.computeHorizontalScrollRange()
            int r3 = r12.computeHorizontalScrollExtent()
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            int r3 = r12.computeVerticalScrollRange()
            int r6 = r12.computeVerticalScrollExtent()
            if (r3 <= r6) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            if (r1 == 0) goto L2a
            if (r1 != r5) goto L28
            if (r2 == 0) goto L28
            goto L2a
        L28:
            r2 = 0
            goto L2b
        L2a:
            r2 = 1
        L2b:
            if (r1 == 0) goto L34
            if (r1 != r5) goto L32
            if (r3 == 0) goto L32
            goto L34
        L32:
            r1 = 0
            goto L35
        L34:
            r1 = 1
        L35:
            int r3 = r15 + r13
            if (r2 != 0) goto L3b
            r2 = 0
            goto L3d
        L3b:
            r2 = r19
        L3d:
            int r6 = r16 + r14
            if (r1 != 0) goto L43
            r1 = 0
            goto L45
        L43:
            r1 = r20
        L45:
            int r7 = -r2
            int r2 = r2 + r17
            int r8 = -r1
            int r1 = r1 + r18
            if (r3 <= r2) goto L50
            r3 = r2
        L4e:
            r2 = 1
            goto L55
        L50:
            if (r3 >= r7) goto L54
            r3 = r7
            goto L4e
        L54:
            r2 = 0
        L55:
            if (r6 <= r1) goto L5a
            r6 = r1
        L58:
            r1 = 1
            goto L5f
        L5a:
            if (r6 >= r8) goto L5e
            r6 = r8
            goto L58
        L5e:
            r1 = 0
        L5f:
            if (r1 == 0) goto L7e
            boolean r7 = r12.m4169v(r5)
            if (r7 != 0) goto L7e
            android.widget.OverScroller r7 = r0.f3524g
            r8 = 0
            r9 = 0
            r10 = 0
            int r11 = r12.getScrollRange()
            r13 = r7
            r14 = r3
            r15 = r6
            r16 = r8
            r17 = r9
            r18 = r10
            r19 = r11
            r13.springBack(r14, r15, r16, r17, r18, r19)
        L7e:
            r12.onOverScrolled(r3, r6, r2, r1)
            if (r2 != 0) goto L85
            if (r1 == 0) goto L86
        L85:
            r4 = 1
        L86:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m4155F(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    /* renamed from: G */
    public boolean m4156G(int i6) {
        boolean z5 = i6 == 130;
        int height = getHeight();
        if (z5) {
            this.f3523f.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f3523f;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f3523f.top = getScrollY() - height;
            Rect rect2 = this.f3523f;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f3523f;
        int i7 = rect3.top;
        int i8 = height + i7;
        rect3.bottom = i8;
        return m4138K(i6, i7, i8);
    }

    /* renamed from: N */
    public final void m4157N(int i6, int i7) {
        m4141O(i6, i7, 250, false);
    }

    /* renamed from: P */
    void m4158P(int i6, int i7, int i8, boolean z5) {
        m4141O(i6 - getScrollX(), i7 - getScrollY(), i8, z5);
    }

    /* renamed from: Q */
    void m4159Q(int i6, int i7, boolean z5) {
        m4158P(i6, i7, 250, z5);
    }

    /* renamed from: R */
    public boolean m4160R(int i6, int i7) {
        return this.f3519B.m4010p(i6, i7);
    }

    /* renamed from: T */
    public void m4161T(int i6) {
        this.f3519B.m4012r(i6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i6);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i6, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    /* renamed from: b */
    public boolean m4162b(int i6) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !m4132C(findNextFocus, maxScrollAmount, getHeight())) {
            if (i6 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i6 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i6 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m4147o(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f3523f);
            offsetDescendantRectToMyCoords(findNextFocus, this.f3523f);
            m4147o(m4163i(this.f3523f));
            findNextFocus.requestFocus(i6);
        }
        if (findFocus == null || !findFocus.isFocused() || !m4130A(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f3524g.isFinished()) {
            return;
        }
        this.f3524g.computeScrollOffset();
        int currY = this.f3524g.getCurrY();
        int i6 = currY - this.f3542y;
        this.f3542y = currY;
        int[] iArr = this.f3540w;
        boolean z5 = false;
        iArr[1] = 0;
        m4164j(0, i6, iArr, null, 1);
        int i7 = i6 - this.f3540w[1];
        int scrollRange = getScrollRange();
        if (i7 != 0) {
            int scrollY = getScrollY();
            m4155F(0, i7, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i8 = i7 - scrollY2;
            int[] iArr2 = this.f3540w;
            iArr2[1] = 0;
            m4165n(0, scrollY2, 0, i8, this.f3539v, 1, iArr2);
            i7 = i8 - this.f3540w[1];
        }
        if (i7 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z5 = true;
            }
            if (z5) {
                if (i7 < 0) {
                    if (this.f3525h.isFinished()) {
                        edgeEffect = this.f3525h;
                        edgeEffect.onAbsorb((int) this.f3524g.getCurrVelocity());
                    }
                } else if (this.f3526i.isFinished()) {
                    edgeEffect = this.f3526i;
                    edgeEffect.onAbsorb((int) this.f3524g.getCurrVelocity());
                }
            }
            m4143a();
        }
        if (this.f3524g.isFinished()) {
            m4161T(1);
        } else {
            C0664b1.m3620l0(this);
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m4166r(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return this.f3519B.m3999a(f6, f7, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f3519B.m4000b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return m4164j(i6, i7, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f3519B.m4004f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i7 = 0;
        if (!this.f3525h.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (C0799b.m4172a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i6 = getPaddingLeft() + 0;
            } else {
                i6 = 0;
            }
            if (C0799b.m4172a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate(i6, min);
            this.f3525h.setSize(width, height);
            if (this.f3525h.draw(canvas)) {
                C0664b1.m3620l0(this);
            }
            canvas.restoreToCount(save);
        }
        if (this.f3526i.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (C0799b.m4172a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            i7 = 0 + getPaddingLeft();
        }
        if (C0799b.m4172a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            max -= getPaddingBottom();
        }
        canvas.translate(i7 - width2, max);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f3526i.setSize(width2, height2);
        if (this.f3526i.draw(canvas)) {
            C0664b1.m3620l0(this);
        }
        canvas.restoreToCount(save2);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: f */
    public void mo831f(View view, View view2, int i6, int i7) {
        this.f3518A.m4041c(view, view2, i6, i7);
        m4160R(2, i7);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: g */
    public void mo832g(View view, int i6) {
        this.f3518A.m4043e(view, i6);
        m4161T(i6);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3518A.m4039a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: h */
    public void mo833h(View view, int i6, int i7, int[] iArr, int i8) {
        m4164j(i6, i7, iArr, null, i8);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m4169v(0);
    }

    /* renamed from: i */
    protected int m4163i(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i6 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i7 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i6 - verticalFadingEdgeLength : i6;
        int i8 = rect.bottom;
        if (i8 > i7 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i7) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i6);
        }
        if (rect.top >= scrollY || i8 >= i7) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i7 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f3519B.m4007l();
    }

    /* renamed from: j */
    public boolean m4164j(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return this.f3519B.m4002d(i6, i7, iArr, iArr2, i8);
    }

    @Override // androidx.core.view.InterfaceC0748q0
    /* renamed from: k */
    public void mo836k(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        m4133D(i9, i10, iArr);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: l */
    public void mo837l(View view, int i6, int i7, int i8, int i9, int i10) {
        m4133D(i9, i10, null);
    }

    @Override // androidx.core.view.InterfaceC0743p0
    /* renamed from: m */
    public boolean mo838m(View view, View view2, int i6, int i7) {
        return (i6 & 2) != 0;
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i6, int i7) {
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* renamed from: n */
    public void m4165n(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        this.f3519B.m4003e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3529l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getAction()
            r1 = 8
            r2 = 0
            if (r0 != r1) goto La5
            boolean r0 = r8.f3531n
            if (r0 != 0) goto La5
            r0 = 2
            boolean r0 = androidx.core.view.C0728m0.m3986a(r9, r0)
            r1 = 0
            if (r0 == 0) goto L1c
            r0 = 9
        L17:
            float r0 = r9.getAxisValue(r0)
            goto L28
        L1c:
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r0 = androidx.core.view.C0728m0.m3986a(r9, r0)
            if (r0 == 0) goto L27
            r0 = 26
            goto L17
        L27:
            r0 = 0
        L28:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto La5
            float r1 = r8.getVerticalScrollFactorCompat()
            float r0 = r0 * r1
            int r0 = (int) r0
            int r1 = r8.getScrollRange()
            int r3 = r8.getScrollY()
            int r0 = r3 - r0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 8194(0x2002, float:1.1482E-41)
            r6 = 1
            if (r0 >= 0) goto L6c
            boolean r1 = r8.m4144c()
            if (r1 == 0) goto L52
            boolean r9 = androidx.core.view.C0728m0.m3986a(r9, r5)
            if (r9 != 0) goto L52
            r9 = 1
            goto L53
        L52:
            r9 = 0
        L53:
            if (r9 == 0) goto L99
            android.widget.EdgeEffect r9 = r8.f3525h
            float r0 = (float) r0
            float r0 = -r0
            int r1 = r8.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            androidx.core.widget.C0815h.m4236d(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f3525h
            r9.onRelease()
            r8.invalidate()
            r9 = 1
            goto L9a
        L6c:
            if (r0 <= r1) goto L98
            boolean r7 = r8.m4144c()
            if (r7 == 0) goto L7c
            boolean r9 = androidx.core.view.C0728m0.m3986a(r9, r5)
            if (r9 != 0) goto L7c
            r9 = 1
            goto L7d
        L7c:
            r9 = 0
        L7d:
            if (r9 == 0) goto L95
            android.widget.EdgeEffect r9 = r8.f3526i
            int r0 = r0 - r1
            float r0 = (float) r0
            int r2 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            androidx.core.widget.C0815h.m4236d(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f3526i
            r9.onRelease()
            r8.invalidate()
            r2 = 1
        L95:
            r9 = r2
            r2 = r1
            goto L9a
        L98:
            r2 = r0
        L99:
            r9 = 0
        L9a:
            if (r2 == r3) goto La4
            int r9 = r8.getScrollX()
            super.scrollTo(r9, r2)
            return r6
        La4:
            return r9
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action == 2 && this.f3531n) {
            return true;
        }
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = this.f3538u;
                    if (i7 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i7);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i7 + " in onInterceptTouchEvent");
                        } else {
                            int y5 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y5 - this.f3527j) > this.f3535r && (2 & getNestedScrollAxes()) == 0) {
                                this.f3531n = true;
                                this.f3527j = y5;
                                m4154z();
                                this.f3532o.addMovement(motionEvent);
                                this.f3541x = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 6) {
                        m4134E(motionEvent);
                    }
                }
            }
            this.f3531n = false;
            this.f3538u = -1;
            m4135H();
            if (this.f3524g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                C0664b1.m3620l0(this);
            }
            m4161T(0);
        } else {
            int y6 = (int) motionEvent.getY();
            if (m4151w((int) motionEvent.getX(), y6)) {
                this.f3527j = y6;
                this.f3538u = motionEvent.getPointerId(0);
                m4152x();
                this.f3532o.addMovement(motionEvent);
                this.f3524g.computeScrollOffset();
                if (!m4142S(motionEvent) && this.f3524g.isFinished()) {
                    z5 = false;
                }
                this.f3531n = z5;
                m4160R(2, 0);
            } else {
                if (!m4142S(motionEvent) && this.f3524g.isFinished()) {
                    z5 = false;
                }
                this.f3531n = z5;
                m4135H();
            }
        }
        return this.f3531n;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        int i10 = 0;
        this.f3528k = false;
        View view = this.f3530m;
        if (view != null && m4131B(view, this)) {
            m4139L(this.f3530m);
        }
        this.f3530m = null;
        if (!this.f3529l) {
            if (this.f3543z != null) {
                scrollTo(getScrollX(), this.f3543z.f3544c);
                this.f3543z = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i10 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int m4146e = m4146e(scrollY, paddingTop, i10);
            if (m4146e != scrollY) {
                scrollTo(getScrollX(), m4146e);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3529l = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f3533p && View.MeasureSpec.getMode(i7) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z5) {
        if (z5) {
            return false;
        }
        dispatchNestedFling(0.0f, f7, true);
        m4167t((int) f7);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return dispatchNestedPreFling(f6, f7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        mo833h(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        m4133D(i9, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        mo831f(view, view2, i6, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i6, int i7, boolean z5, boolean z6) {
        super.scrollTo(i6, i7);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (i6 == 2) {
            i6 = 130;
        } else if (i6 == 1) {
            i6 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View findNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i6) : focusFinder.findNextFocusFromRect(this, rect, i6);
        if (findNextFocus == null || m4130A(findNextFocus)) {
            return false;
        }
        return findNextFocus.requestFocus(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f3543z = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f3544c = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
        InterfaceC0800c interfaceC0800c = this.f3521D;
        if (interfaceC0800c != null) {
            interfaceC0800c.mo304a(this, i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !m4132C(findFocus, 0, i9)) {
            return;
        }
        findFocus.getDrawingRect(this.f3523f);
        offsetDescendantRectToMyCoords(findFocus, this.f3523f);
        m4147o(m4163i(this.f3523f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return mo838m(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo832g(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r23.f3524g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        androidx.core.view.C0664b1.m3620l0(r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0220, code lost:
    
        if (r23.f3524g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange()) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: r */
    public boolean m4166r(KeyEvent keyEvent) {
        this.f3523f.setEmpty();
        if (!m4145d()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            return (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? m4162b(33) : m4168u(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? m4162b(130) : m4168u(130);
        }
        if (keyCode != 62) {
            return false;
        }
        m4156G(keyEvent.isShiftPressed() ? 33 : 130);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f3528k) {
            this.f3530m = view2;
        } else {
            m4139L(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m4140M(rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        if (z5) {
            m4135H();
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f3528k = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int m4146e = m4146e(i6, width, width2);
            int m4146e2 = m4146e(i7, height, height2);
            if (m4146e == getScrollX() && m4146e2 == getScrollY()) {
                return;
            }
            super.scrollTo(m4146e, m4146e2);
        }
    }

    public void setFillViewport(boolean z5) {
        if (z5 != this.f3533p) {
            this.f3533p = z5;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        this.f3519B.m4008m(z5);
    }

    public void setOnScrollChangeListener(InterfaceC0800c interfaceC0800c) {
        this.f3521D = interfaceC0800c;
    }

    public void setSmoothScrollingEnabled(boolean z5) {
        this.f3534q = z5;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return m4160R(i6, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m4161T(0);
    }

    /* renamed from: t */
    public void m4167t(int i6) {
        if (getChildCount() > 0) {
            this.f3524g.fling(getScrollX(), getScrollY(), 0, i6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m4137J(true);
        }
    }

    /* renamed from: u */
    public boolean m4168u(int i6) {
        int childCount;
        boolean z5 = i6 == 130;
        int height = getHeight();
        Rect rect = this.f3523f;
        rect.top = 0;
        rect.bottom = height;
        if (z5 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f3523f.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f3523f;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f3523f;
        return m4138K(i6, rect3.top, rect3.bottom);
    }

    /* renamed from: v */
    public boolean m4169v(int i6) {
        return this.f3519B.m4006k(i6);
    }
}
