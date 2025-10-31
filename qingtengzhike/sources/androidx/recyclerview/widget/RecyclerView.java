package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.os.C0588g;
import androidx.core.util.C0622h;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0728m0;
import androidx.core.view.C0738o0;
import androidx.core.view.C0780w2;
import androidx.core.view.InterfaceC0733n0;
import androidx.core.view.accessibility.C0631b;
import androidx.core.view.accessibility.C0634c0;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.C1116a;
import androidx.recyclerview.widget.C1117b;
import androidx.recyclerview.widget.C1126k;
import androidx.recyclerview.widget.C1130o;
import androidx.recyclerview.widget.C1131p;
import androidx.recyclerview.widget.RunnableC1120e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p107p0.C3254a;
import p107p0.C3255b;
import p107p0.C3256c;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0733n0 {

    /* renamed from: F0 */
    private static final int[] f4769F0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: G0 */
    static final boolean f4770G0;

    /* renamed from: H0 */
    static final boolean f4771H0;

    /* renamed from: I0 */
    static final boolean f4772I0;

    /* renamed from: J0 */
    static final boolean f4773J0;

    /* renamed from: K0 */
    private static final boolean f4774K0;

    /* renamed from: L0 */
    private static final boolean f4775L0;

    /* renamed from: M0 */
    private static final Class<?>[] f4776M0;

    /* renamed from: N0 */
    static final Interpolator f4777N0;

    /* renamed from: A */
    private int f4778A;

    /* renamed from: A0 */
    private Runnable f4779A0;

    /* renamed from: B */
    boolean f4780B;

    /* renamed from: B0 */
    private boolean f4781B0;

    /* renamed from: C */
    boolean f4782C;

    /* renamed from: C0 */
    private int f4783C0;

    /* renamed from: D */
    private boolean f4784D;

    /* renamed from: D0 */
    private int f4785D0;

    /* renamed from: E */
    private int f4786E;

    /* renamed from: E0 */
    private final C1131p.b f4787E0;

    /* renamed from: F */
    boolean f4788F;

    /* renamed from: G */
    private final AccessibilityManager f4789G;

    /* renamed from: H */
    private List<InterfaceC1100p> f4790H;

    /* renamed from: I */
    boolean f4791I;

    /* renamed from: J */
    boolean f4792J;

    /* renamed from: K */
    private int f4793K;

    /* renamed from: L */
    private int f4794L;

    /* renamed from: M */
    private C1095k f4795M;

    /* renamed from: N */
    private EdgeEffect f4796N;

    /* renamed from: O */
    private EdgeEffect f4797O;

    /* renamed from: P */
    private EdgeEffect f4798P;

    /* renamed from: Q */
    private EdgeEffect f4799Q;

    /* renamed from: R */
    AbstractC1096l f4800R;

    /* renamed from: S */
    private int f4801S;

    /* renamed from: T */
    private int f4802T;

    /* renamed from: U */
    private VelocityTracker f4803U;

    /* renamed from: V */
    private int f4804V;

    /* renamed from: W */
    private int f4805W;

    /* renamed from: a0 */
    private int f4806a0;

    /* renamed from: b0 */
    private int f4807b0;

    /* renamed from: c */
    private final C1107w f4808c;

    /* renamed from: c0 */
    private int f4809c0;

    /* renamed from: d0 */
    private AbstractC1101q f4810d0;

    /* renamed from: e0 */
    private final int f4811e0;

    /* renamed from: f */
    final C1105u f4812f;

    /* renamed from: f0 */
    private final int f4813f0;

    /* renamed from: g */
    SavedState f4814g;

    /* renamed from: g0 */
    private float f4815g0;

    /* renamed from: h */
    C1116a f4816h;

    /* renamed from: h0 */
    private float f4817h0;

    /* renamed from: i */
    C1117b f4818i;

    /* renamed from: i0 */
    private boolean f4819i0;

    /* renamed from: j */
    final C1131p f4820j;

    /* renamed from: j0 */
    final RunnableC1084a0 f4821j0;

    /* renamed from: k */
    boolean f4822k;

    /* renamed from: k0 */
    RunnableC1120e f4823k0;

    /* renamed from: l */
    final Runnable f4824l;

    /* renamed from: l0 */
    RunnableC1120e.b f4825l0;

    /* renamed from: m */
    final Rect f4826m;

    /* renamed from: m0 */
    final C1109y f4827m0;

    /* renamed from: n */
    private final Rect f4828n;

    /* renamed from: n0 */
    private AbstractC1103s f4829n0;

    /* renamed from: o */
    final RectF f4830o;

    /* renamed from: o0 */
    private List<AbstractC1103s> f4831o0;

    /* renamed from: p */
    Adapter f4832p;

    /* renamed from: p0 */
    boolean f4833p0;

    /* renamed from: q */
    AbstractC1099o f4834q;

    /* renamed from: q0 */
    boolean f4835q0;

    /* renamed from: r */
    InterfaceC1106v f4836r;

    /* renamed from: r0 */
    private AbstractC1096l.b f4837r0;

    /* renamed from: s */
    final List<InterfaceC1106v> f4838s;

    /* renamed from: s0 */
    boolean f4839s0;

    /* renamed from: t */
    final ArrayList<AbstractC1098n> f4840t;

    /* renamed from: t0 */
    C1126k f4841t0;

    /* renamed from: u */
    private final ArrayList<InterfaceC1102r> f4842u;

    /* renamed from: u0 */
    private final int[] f4843u0;

    /* renamed from: v */
    private InterfaceC1102r f4844v;

    /* renamed from: v0 */
    private C0738o0 f4845v0;

    /* renamed from: w */
    boolean f4846w;

    /* renamed from: w0 */
    private final int[] f4847w0;

    /* renamed from: x */
    boolean f4848x;

    /* renamed from: x0 */
    private final int[] f4849x0;

    /* renamed from: y */
    boolean f4850y;

    /* renamed from: y0 */
    final int[] f4851y0;

    /* renamed from: z */
    boolean f4852z;

    /* renamed from: z0 */
    final List<AbstractC1086b0> f4853z0;

    public static abstract class Adapter<VH extends AbstractC1086b0> {

        /* renamed from: a */
        private final C1092h f4854a = new C1092h();

        /* renamed from: b */
        private boolean f4855b = false;

        /* renamed from: c */
        private StateRestorationPolicy f4856c = StateRestorationPolicy.ALLOW;

        public enum StateRestorationPolicy {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* renamed from: A */
        public void m6012A(AbstractC1093i abstractC1093i) {
            this.f4854a.unregisterObserver(abstractC1093i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m6013a(VH vh, int i6) {
            boolean z5 = vh.f4891s == null;
            if (z5) {
                vh.f4875c = i6;
                if (m6021i()) {
                    vh.f4877e = mo6018f(i6);
                }
                vh.m6061H(1, 519);
                C0588g.m3245a("RV OnBindView");
            }
            vh.f4891s = this;
            m6030r(vh, i6, vh.m6083q());
            if (z5) {
                vh.m6071d();
                ViewGroup.LayoutParams layoutParams = vh.f4873a.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).f4860c = true;
                }
                C0588g.m3246b();
            }
        }

        /* renamed from: b */
        boolean m6014b() {
            int i6 = C1091g.f4895a[this.f4856c.ordinal()];
            if (i6 != 1) {
                return i6 != 2 || mo6017e() > 0;
            }
            return false;
        }

        /* renamed from: c */
        public final VH m6015c(ViewGroup viewGroup, int i6) {
            try {
                C0588g.m3245a("RV CreateView");
                VH mo6031s = mo6031s(viewGroup, i6);
                if (mo6031s.f4873a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                mo6031s.f4878f = i6;
                return mo6031s;
            } finally {
                C0588g.m3246b();
            }
        }

        /* renamed from: d */
        public int m6016d(Adapter<? extends AbstractC1086b0> adapter, AbstractC1086b0 abstractC1086b0, int i6) {
            if (adapter == this) {
                return i6;
            }
            return -1;
        }

        /* renamed from: e */
        public abstract int mo6017e();

        /* renamed from: f */
        public long mo6018f(int i6) {
            return -1L;
        }

        /* renamed from: g */
        public int mo6019g(int i6) {
            return 0;
        }

        /* renamed from: h */
        public final boolean m6020h() {
            return this.f4854a.m6117a();
        }

        /* renamed from: i */
        public final boolean m6021i() {
            return this.f4855b;
        }

        /* renamed from: j */
        public final void m6022j() {
            this.f4854a.m6118b();
        }

        /* renamed from: k */
        public final void m6023k(int i6) {
            this.f4854a.m6119c(i6, 1);
        }

        /* renamed from: l */
        public final void m6024l(int i6) {
            this.f4854a.m6121e(i6, 1);
        }

        /* renamed from: m */
        public final void m6025m(int i6, int i7) {
            this.f4854a.m6119c(i6, i7);
        }

        /* renamed from: n */
        public final void m6026n(int i6, int i7) {
            this.f4854a.m6122f(i6, i7);
        }

        /* renamed from: o */
        public final void m6027o(int i6) {
            this.f4854a.m6122f(i6, 1);
        }

        /* renamed from: p */
        public void m6028p(RecyclerView recyclerView) {
        }

        /* renamed from: q */
        public abstract void mo6029q(VH vh, int i6);

        /* renamed from: r */
        public void m6030r(VH vh, int i6, List<Object> list) {
            mo6029q(vh, i6);
        }

        /* renamed from: s */
        public abstract VH mo6031s(ViewGroup viewGroup, int i6);

        /* renamed from: t */
        public void m6032t(RecyclerView recyclerView) {
        }

        /* renamed from: u */
        public boolean m6033u(VH vh) {
            return false;
        }

        /* renamed from: v */
        public void m6034v(VH vh) {
        }

        /* renamed from: w */
        public void m6035w(VH vh) {
        }

        /* renamed from: x */
        public void mo6036x(VH vh) {
        }

        /* renamed from: y */
        public void m6037y(AbstractC1093i abstractC1093i) {
            this.f4854a.registerObserver(abstractC1093i);
        }

        /* renamed from: z */
        public void m6038z(boolean z5) {
            if (m6020h()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f4855b = z5;
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        AbstractC1086b0 f4858a;

        /* renamed from: b */
        final Rect f4859b;

        /* renamed from: c */
        boolean f4860c;

        /* renamed from: d */
        boolean f4861d;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f4859b = new Rect();
            this.f4860c = true;
            this.f4861d = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4859b = new Rect();
            this.f4860c = true;
            this.f4861d = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4859b = new Rect();
            this.f4860c = true;
            this.f4861d = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4859b = new Rect();
            this.f4860c = true;
            this.f4861d = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f4859b = new Rect();
            this.f4860c = true;
            this.f4861d = false;
        }

        /* renamed from: a */
        public int m6039a() {
            return this.f4858a.m6081o();
        }

        /* renamed from: b */
        public boolean m6040b() {
            return this.f4858a.m6054A();
        }

        /* renamed from: c */
        public boolean m6041c() {
            return this.f4858a.m6090x();
        }

        /* renamed from: d */
        public boolean m6042d() {
            return this.f4858a.m6088v();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1082a();

        /* renamed from: g */
        Parcelable f4862g;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$SavedState$a */
        class C1082a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1082a() {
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

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4862g = parcel.readParcelable(classLoader == null ? AbstractC1099o.class.getClassLoader() : classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: m */
        void m6043m(SavedState savedState) {
            this.f4862g = savedState.f4862g;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeParcelable(this.f4862g, 0);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    class RunnableC1083a implements Runnable {
        RunnableC1083a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f4852z || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f4846w) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f4782C) {
                recyclerView2.f4780B = true;
            } else {
                recyclerView2.m6004v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    class RunnableC1084a0 implements Runnable {

        /* renamed from: c */
        private int f4864c;

        /* renamed from: f */
        private int f4865f;

        /* renamed from: g */
        OverScroller f4866g;

        /* renamed from: h */
        Interpolator f4867h;

        /* renamed from: i */
        private boolean f4868i;

        /* renamed from: j */
        private boolean f4869j;

        RunnableC1084a0() {
            Interpolator interpolator = RecyclerView.f4777N0;
            this.f4867h = interpolator;
            this.f4868i = false;
            this.f4869j = false;
            this.f4866g = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* renamed from: a */
        private int m6047a(int i6, int i7) {
            int abs = Math.abs(i6);
            int abs2 = Math.abs(i7);
            boolean z5 = abs > abs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z5 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z5) {
                abs = abs2;
            }
            return Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }

        /* renamed from: c */
        private void m6048c() {
            RecyclerView.this.removeCallbacks(this);
            C0664b1.m3622m0(RecyclerView.this, this);
        }

        /* renamed from: b */
        public void m6049b(int i6, int i7) {
            RecyclerView.this.setScrollState(2);
            this.f4865f = 0;
            this.f4864c = 0;
            Interpolator interpolator = this.f4867h;
            Interpolator interpolator2 = RecyclerView.f4777N0;
            if (interpolator != interpolator2) {
                this.f4867h = interpolator2;
                this.f4866g = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f4866g.fling(0, 0, i6, i7, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m6050d();
        }

        /* renamed from: d */
        void m6050d() {
            if (this.f4868i) {
                this.f4869j = true;
            } else {
                m6048c();
            }
        }

        /* renamed from: e */
        public void m6051e(int i6, int i7, int i8, Interpolator interpolator) {
            if (i8 == Integer.MIN_VALUE) {
                i8 = m6047a(i6, i7);
            }
            int i9 = i8;
            if (interpolator == null) {
                interpolator = RecyclerView.f4777N0;
            }
            if (this.f4867h != interpolator) {
                this.f4867h = interpolator;
                this.f4866g = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f4865f = 0;
            this.f4864c = 0;
            RecyclerView.this.setScrollState(2);
            this.f4866g.startScroll(0, 0, i6, i7, i9);
            if (Build.VERSION.SDK_INT < 23) {
                this.f4866g.computeScrollOffset();
            }
            m6050d();
        }

        /* renamed from: f */
        public void m6052f() {
            RecyclerView.this.removeCallbacks(this);
            this.f4866g.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6;
            int i7;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4834q == null) {
                m6052f();
                return;
            }
            this.f4869j = false;
            this.f4868i = true;
            recyclerView.m6004v();
            OverScroller overScroller = this.f4866g;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i8 = currX - this.f4864c;
                int i9 = currY - this.f4865f;
                this.f4864c = currX;
                this.f4865f = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f4851y0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m5934G(i8, i9, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f4851y0;
                    i8 -= iArr2[0];
                    i9 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m6001u(i8, i9);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f4832p != null) {
                    int[] iArr3 = recyclerView3.f4851y0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m5974h1(i8, i9, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f4851y0;
                    i7 = iArr4[0];
                    i6 = iArr4[1];
                    i8 -= i7;
                    i9 -= i6;
                    AbstractC1108x abstractC1108x = recyclerView4.f4834q.f4913g;
                    if (abstractC1108x != null && !abstractC1108x.m6340g() && abstractC1108x.m6341h()) {
                        int m6358b = RecyclerView.this.f4827m0.m6358b();
                        if (m6358b == 0) {
                            abstractC1108x.m6351r();
                        } else {
                            if (abstractC1108x.m6339f() >= m6358b) {
                                abstractC1108x.m6349p(m6358b - 1);
                            }
                            abstractC1108x.m6343j(i7, i6);
                        }
                    }
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (!RecyclerView.this.f4840t.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f4851y0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m5936H(i7, i6, i8, i9, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f4851y0;
                int i10 = i8 - iArr6[0];
                int i11 = i9 - iArr6[1];
                if (i7 != 0 || i6 != 0) {
                    recyclerView6.m5940J(i7, i6);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z5 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i10 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i11 != 0));
                AbstractC1108x abstractC1108x2 = RecyclerView.this.f4834q.f4913g;
                if ((abstractC1108x2 != null && abstractC1108x2.m6340g()) || !z5) {
                    m6050d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC1120e runnableC1120e = recyclerView7.f4823k0;
                    if (runnableC1120e != null) {
                        runnableC1120e.m6566f(recyclerView7, i7, i6);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i12 = i10 < 0 ? -currVelocity : i10 > 0 ? currVelocity : 0;
                        if (i11 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i11 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m5963a(i12, currVelocity);
                    }
                    if (RecyclerView.f4773J0) {
                        RecyclerView.this.f4825l0.m6570b();
                    }
                }
            }
            AbstractC1108x abstractC1108x3 = RecyclerView.this.f4834q.f4913g;
            if (abstractC1108x3 != null && abstractC1108x3.m6340g()) {
                abstractC1108x3.m6343j(0, 0);
            }
            this.f4868i = false;
            if (this.f4869j) {
                m6048c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m6003u1(1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    class RunnableC1085b implements Runnable {
        RunnableC1085b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1096l abstractC1096l = RecyclerView.this.f4800R;
            if (abstractC1096l != null) {
                abstractC1096l.mo6149u();
            }
            RecyclerView.this.f4839s0 = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    public static abstract class AbstractC1086b0 {

        /* renamed from: t */
        private static final List<Object> f4872t = Collections.emptyList();

        /* renamed from: a */
        public final View f4873a;

        /* renamed from: b */
        WeakReference<RecyclerView> f4874b;

        /* renamed from: j */
        int f4882j;

        /* renamed from: r */
        RecyclerView f4890r;

        /* renamed from: s */
        Adapter<? extends AbstractC1086b0> f4891s;

        /* renamed from: c */
        int f4875c = -1;

        /* renamed from: d */
        int f4876d = -1;

        /* renamed from: e */
        long f4877e = -1;

        /* renamed from: f */
        int f4878f = -1;

        /* renamed from: g */
        int f4879g = -1;

        /* renamed from: h */
        AbstractC1086b0 f4880h = null;

        /* renamed from: i */
        AbstractC1086b0 f4881i = null;

        /* renamed from: k */
        List<Object> f4883k = null;

        /* renamed from: l */
        List<Object> f4884l = null;

        /* renamed from: m */
        private int f4885m = 0;

        /* renamed from: n */
        C1105u f4886n = null;

        /* renamed from: o */
        boolean f4887o = false;

        /* renamed from: p */
        private int f4888p = 0;

        /* renamed from: q */
        int f4889q = -1;

        public AbstractC1086b0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f4873a = view;
        }

        /* renamed from: g */
        private void m6053g() {
            if (this.f4883k == null) {
                ArrayList arrayList = new ArrayList();
                this.f4883k = arrayList;
                this.f4884l = Collections.unmodifiableList(arrayList);
            }
        }

        /* renamed from: A */
        boolean m6054A() {
            return (this.f4882j & 2) != 0;
        }

        /* renamed from: B */
        boolean m6055B() {
            return (this.f4882j & 2) != 0;
        }

        /* renamed from: C */
        void m6056C(int i6, boolean z5) {
            if (this.f4876d == -1) {
                this.f4876d = this.f4875c;
            }
            if (this.f4879g == -1) {
                this.f4879g = this.f4875c;
            }
            if (z5) {
                this.f4879g += i6;
            }
            this.f4875c += i6;
            if (this.f4873a.getLayoutParams() != null) {
                ((LayoutParams) this.f4873a.getLayoutParams()).f4860c = true;
            }
        }

        /* renamed from: D */
        void m6057D(RecyclerView recyclerView) {
            int i6 = this.f4889q;
            if (i6 == -1) {
                i6 = C0664b1.m3553C(this.f4873a);
            }
            this.f4888p = i6;
            recyclerView.m5980k1(this, 4);
        }

        /* renamed from: E */
        void m6058E(RecyclerView recyclerView) {
            recyclerView.m5980k1(this, this.f4888p);
            this.f4888p = 0;
        }

        /* renamed from: F */
        void m6059F() {
            this.f4882j = 0;
            this.f4875c = -1;
            this.f4876d = -1;
            this.f4877e = -1L;
            this.f4879g = -1;
            this.f4885m = 0;
            this.f4880h = null;
            this.f4881i = null;
            m6071d();
            this.f4888p = 0;
            this.f4889q = -1;
            RecyclerView.m5920s(this);
        }

        /* renamed from: G */
        void m6060G() {
            if (this.f4876d == -1) {
                this.f4876d = this.f4875c;
            }
        }

        /* renamed from: H */
        void m6061H(int i6, int i7) {
            this.f4882j = (i6 & i7) | (this.f4882j & (~i7));
        }

        /* renamed from: I */
        public final void m6062I(boolean z5) {
            int i6;
            int i7 = this.f4885m;
            int i8 = z5 ? i7 - 1 : i7 + 1;
            this.f4885m = i8;
            if (i8 < 0) {
                this.f4885m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z5 && i8 == 1) {
                i6 = this.f4882j | 16;
            } else if (!z5 || i8 != 0) {
                return;
            } else {
                i6 = this.f4882j & (-17);
            }
            this.f4882j = i6;
        }

        /* renamed from: J */
        void m6063J(C1105u c1105u, boolean z5) {
            this.f4886n = c1105u;
            this.f4887o = z5;
        }

        /* renamed from: K */
        boolean m6064K() {
            return (this.f4882j & 16) != 0;
        }

        /* renamed from: L */
        boolean m6065L() {
            return (this.f4882j & 128) != 0;
        }

        /* renamed from: M */
        void m6066M() {
            this.f4886n.m6305J(this);
        }

        /* renamed from: N */
        boolean m6067N() {
            return (this.f4882j & 32) != 0;
        }

        /* renamed from: a */
        void m6068a(Object obj) {
            if (obj == null) {
                m6069b(1024);
            } else if ((1024 & this.f4882j) == 0) {
                m6053g();
                this.f4883k.add(obj);
            }
        }

        /* renamed from: b */
        void m6069b(int i6) {
            this.f4882j = i6 | this.f4882j;
        }

        /* renamed from: c */
        void m6070c() {
            this.f4876d = -1;
            this.f4879g = -1;
        }

        /* renamed from: d */
        void m6071d() {
            List<Object> list = this.f4883k;
            if (list != null) {
                list.clear();
            }
            this.f4882j &= -1025;
        }

        /* renamed from: e */
        void m6072e() {
            this.f4882j &= -33;
        }

        /* renamed from: f */
        void m6073f() {
            this.f4882j &= -257;
        }

        /* renamed from: h */
        boolean m6074h() {
            return (this.f4882j & 16) == 0 && C0664b1.m3591V(this.f4873a);
        }

        /* renamed from: i */
        void m6075i(int i6, int i7, boolean z5) {
            m6069b(8);
            m6056C(i7, z5);
            this.f4875c = i6;
        }

        /* renamed from: j */
        public final int m6076j() {
            RecyclerView recyclerView = this.f4890r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m5967c0(this);
        }

        @Deprecated
        /* renamed from: k */
        public final int m6077k() {
            return m6078l();
        }

        /* renamed from: l */
        public final int m6078l() {
            RecyclerView recyclerView;
            Adapter adapter;
            int m5967c0;
            if (this.f4891s == null || (recyclerView = this.f4890r) == null || (adapter = recyclerView.getAdapter()) == null || (m5967c0 = this.f4890r.m5967c0(this)) == -1) {
                return -1;
            }
            return adapter.m6016d(this.f4891s, this, m5967c0);
        }

        /* renamed from: m */
        public final long m6079m() {
            return this.f4877e;
        }

        /* renamed from: n */
        public final int m6080n() {
            return this.f4878f;
        }

        /* renamed from: o */
        public final int m6081o() {
            int i6 = this.f4879g;
            return i6 == -1 ? this.f4875c : i6;
        }

        /* renamed from: p */
        public final int m6082p() {
            return this.f4876d;
        }

        /* renamed from: q */
        List<Object> m6083q() {
            if ((this.f4882j & 1024) != 0) {
                return f4872t;
            }
            List<Object> list = this.f4883k;
            return (list == null || list.size() == 0) ? f4872t : this.f4884l;
        }

        /* renamed from: r */
        boolean m6084r(int i6) {
            return (i6 & this.f4882j) != 0;
        }

        /* renamed from: s */
        boolean m6085s() {
            return (this.f4882j & 512) != 0 || m6088v();
        }

        /* renamed from: t */
        boolean m6086t() {
            return (this.f4873a.getParent() == null || this.f4873a.getParent() == this.f4890r) ? false : true;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f4875c + " id=" + this.f4877e + ", oldPos=" + this.f4876d + ", pLpos:" + this.f4879g);
            if (m6091y()) {
                sb.append(" scrap ");
                sb.append(this.f4887o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m6088v()) {
                sb.append(" invalid");
            }
            if (!m6087u()) {
                sb.append(" unbound");
            }
            if (m6055B()) {
                sb.append(" update");
            }
            if (m6090x()) {
                sb.append(" removed");
            }
            if (m6065L()) {
                sb.append(" ignored");
            }
            if (m6092z()) {
                sb.append(" tmpDetached");
            }
            if (!m6089w()) {
                sb.append(" not recyclable(" + this.f4885m + ")");
            }
            if (m6085s()) {
                sb.append(" undefined adapter position");
            }
            if (this.f4873a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        /* renamed from: u */
        boolean m6087u() {
            return (this.f4882j & 1) != 0;
        }

        /* renamed from: v */
        boolean m6088v() {
            return (this.f4882j & 4) != 0;
        }

        /* renamed from: w */
        public final boolean m6089w() {
            return (this.f4882j & 16) == 0 && !C0664b1.m3591V(this.f4873a);
        }

        /* renamed from: x */
        boolean m6090x() {
            return (this.f4882j & 8) != 0;
        }

        /* renamed from: y */
        boolean m6091y() {
            return this.f4886n != null;
        }

        /* renamed from: z */
        boolean m6092z() {
            return (this.f4882j & 256) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    class InterpolatorC1087c implements Interpolator {
        InterpolatorC1087c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    class C1088d implements C1131p.b {
        C1088d() {
        }

        @Override // androidx.recyclerview.widget.C1131p.b
        /* renamed from: a */
        public void mo6093a(AbstractC1086b0 abstractC1086b0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4834q.m6244m1(abstractC1086b0.f4873a, recyclerView.f4812f);
        }

        @Override // androidx.recyclerview.widget.C1131p.b
        /* renamed from: b */
        public void mo6094b(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar, AbstractC1096l.c cVar2) {
            RecyclerView.this.m5983m(abstractC1086b0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C1131p.b
        /* renamed from: c */
        public void mo6095c(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar, AbstractC1096l.c cVar2) {
            RecyclerView.this.f4812f.m6305J(abstractC1086b0);
            RecyclerView.this.m5987o(abstractC1086b0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C1131p.b
        /* renamed from: d */
        public void mo6096d(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar, AbstractC1096l.c cVar2) {
            abstractC1086b0.m6062I(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z5 = recyclerView.f4791I;
            AbstractC1096l abstractC1096l = recyclerView.f4800R;
            if (z5) {
                if (!abstractC1096l.mo6131b(abstractC1086b0, abstractC1086b0, cVar, cVar2)) {
                    return;
                }
            } else if (!abstractC1096l.mo6133d(abstractC1086b0, cVar, cVar2)) {
                return;
            }
            RecyclerView.this.m5947N0();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    class C1089e implements C1117b.b {
        C1089e() {
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: a */
        public View mo6097a(int i6) {
            return RecyclerView.this.getChildAt(i6);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: b */
        public void mo6098b(View view) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0 != null) {
                m5909g0.m6057D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: c */
        public AbstractC1086b0 mo6099c(View view) {
            return RecyclerView.m5909g0(view);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: d */
        public void mo6100d(int i6) {
            AbstractC1086b0 m5909g0;
            View mo6097a = mo6097a(i6);
            if (mo6097a != null && (m5909g0 = RecyclerView.m5909g0(mo6097a)) != null) {
                if (m5909g0.m6092z() && !m5909g0.m6065L()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + m5909g0 + RecyclerView.this.m5950Q());
                }
                m5909g0.m6069b(256);
            }
            RecyclerView.this.detachViewFromParent(i6);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: e */
        public void mo6101e(View view) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0 != null) {
                m5909g0.m6058E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: f */
        public void mo6102f(View view, int i6) {
            RecyclerView.this.addView(view, i6);
            RecyclerView.this.m6011z(view);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: g */
        public int mo6103g() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: h */
        public void mo6104h(int i6) {
            View childAt = RecyclerView.this.getChildAt(i6);
            if (childAt != null) {
                RecyclerView.this.m5926A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i6);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: i */
        public void mo6105i() {
            int mo6103g = mo6103g();
            for (int i6 = 0; i6 < mo6103g; i6++) {
                View mo6097a = mo6097a(i6);
                RecyclerView.this.m5926A(mo6097a);
                mo6097a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: j */
        public void mo6106j(View view, int i6, ViewGroup.LayoutParams layoutParams) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0 != null) {
                if (!m5909g0.m6092z() && !m5909g0.m6065L()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + m5909g0 + RecyclerView.this.m5950Q());
                }
                m5909g0.m6073f();
            }
            RecyclerView.this.attachViewToParent(view, i6, layoutParams);
        }

        @Override // androidx.recyclerview.widget.C1117b.b
        /* renamed from: k */
        public int mo6107k(View view) {
            return RecyclerView.this.indexOfChild(view);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    class C1090f implements C1116a.a {
        C1090f() {
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: a */
        public void mo6108a(int i6, int i7) {
            RecyclerView.this.m5931D0(i6, i7);
            RecyclerView.this.f4833p0 = true;
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: b */
        public void mo6109b(C1116a.b bVar) {
            m6116i(bVar);
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: c */
        public AbstractC1086b0 mo6110c(int i6) {
            AbstractC1086b0 m5964a0 = RecyclerView.this.m5964a0(i6, true);
            if (m5964a0 == null || RecyclerView.this.f4818i.m6511n(m5964a0.f4873a)) {
                return null;
            }
            return m5964a0;
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: d */
        public void mo6111d(int i6, int i7) {
            RecyclerView.this.m5932E0(i6, i7, false);
            RecyclerView.this.f4833p0 = true;
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: e */
        public void mo6112e(int i6, int i7) {
            RecyclerView.this.m5930C0(i6, i7);
            RecyclerView.this.f4833p0 = true;
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: f */
        public void mo6113f(int i6, int i7) {
            RecyclerView.this.m5932E0(i6, i7, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4833p0 = true;
            recyclerView.f4827m0.f4964d += i7;
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: g */
        public void mo6114g(C1116a.b bVar) {
            m6116i(bVar);
        }

        @Override // androidx.recyclerview.widget.C1116a.a
        /* renamed from: h */
        public void mo6115h(int i6, int i7, Object obj) {
            RecyclerView.this.m6009x1(i6, i7, obj);
            RecyclerView.this.f4835q0 = true;
        }

        /* renamed from: i */
        void m6116i(C1116a.b bVar) {
            int i6 = bVar.f5042a;
            if (i6 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f4834q.mo5777R0(recyclerView, bVar.f5043b, bVar.f5045d);
                return;
            }
            if (i6 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f4834q.mo5782U0(recyclerView2, bVar.f5043b, bVar.f5045d);
            } else if (i6 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f4834q.mo5783W0(recyclerView3, bVar.f5043b, bVar.f5045d, bVar.f5044c);
            } else {
                if (i6 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f4834q.mo5780T0(recyclerView4, bVar.f5043b, bVar.f5045d, 1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    static /* synthetic */ class C1091g {

        /* renamed from: a */
        static final /* synthetic */ int[] f4895a;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            f4895a = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4895a[Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    static class C1092h extends Observable<AbstractC1093i> {
        C1092h() {
        }

        /* renamed from: a */
        public boolean m6117a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m6118b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1093i) ((Observable) this).mObservers.get(size)).mo6123a();
            }
        }

        /* renamed from: c */
        public void m6119c(int i6, int i7) {
            m6120d(i6, i7, null);
        }

        /* renamed from: d */
        public void m6120d(int i6, int i7, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1093i) ((Observable) this).mObservers.get(size)).mo6125c(i6, i7, obj);
            }
        }

        /* renamed from: e */
        public void m6121e(int i6, int i7) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1093i) ((Observable) this).mObservers.get(size)).mo6126d(i6, i7);
            }
        }

        /* renamed from: f */
        public void m6122f(int i6, int i7) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1093i) ((Observable) this).mObservers.get(size)).mo6127e(i6, i7);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    public static abstract class AbstractC1093i {
        /* renamed from: a */
        public void mo6123a() {
        }

        /* renamed from: b */
        public void mo6124b(int i6, int i7) {
        }

        /* renamed from: c */
        public void mo6125c(int i6, int i7, Object obj) {
            mo6124b(i6, i7);
        }

        /* renamed from: d */
        public void mo6126d(int i6, int i7) {
        }

        /* renamed from: e */
        public void mo6127e(int i6, int i7) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    public interface InterfaceC1094j {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    public static class C1095k {
        /* renamed from: a */
        protected EdgeEffect m6128a(RecyclerView recyclerView, int i6) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    public static abstract class AbstractC1096l {

        /* renamed from: a */
        private b f4896a = null;

        /* renamed from: b */
        private ArrayList<a> f4897b = new ArrayList<>();

        /* renamed from: c */
        private long f4898c = 120;

        /* renamed from: d */
        private long f4899d = 120;

        /* renamed from: e */
        private long f4900e = 250;

        /* renamed from: f */
        private long f4901f = 250;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$l$a */
        public interface a {
            /* renamed from: a */
            void m6155a();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$l$b */
        interface b {
            /* renamed from: a */
            void mo6156a(AbstractC1086b0 abstractC1086b0);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$l$c */
        public static class c {

            /* renamed from: a */
            public int f4902a;

            /* renamed from: b */
            public int f4903b;

            /* renamed from: c */
            public int f4904c;

            /* renamed from: d */
            public int f4905d;

            /* renamed from: a */
            public c m6157a(AbstractC1086b0 abstractC1086b0) {
                return m6158b(abstractC1086b0, 0);
            }

            /* renamed from: b */
            public c m6158b(AbstractC1086b0 abstractC1086b0, int i6) {
                View view = abstractC1086b0.f4873a;
                this.f4902a = view.getLeft();
                this.f4903b = view.getTop();
                this.f4904c = view.getRight();
                this.f4905d = view.getBottom();
                return this;
            }
        }

        /* renamed from: e */
        static int m6129e(AbstractC1086b0 abstractC1086b0) {
            int i6 = abstractC1086b0.f4882j & 14;
            if (abstractC1086b0.m6088v()) {
                return 4;
            }
            if ((i6 & 4) != 0) {
                return i6;
            }
            int m6082p = abstractC1086b0.m6082p();
            int m6076j = abstractC1086b0.m6076j();
            return (m6082p == -1 || m6076j == -1 || m6082p == m6076j) ? i6 : i6 | 2048;
        }

        /* renamed from: a */
        public abstract boolean mo6130a(AbstractC1086b0 abstractC1086b0, c cVar, c cVar2);

        /* renamed from: b */
        public abstract boolean mo6131b(AbstractC1086b0 abstractC1086b0, AbstractC1086b0 abstractC1086b02, c cVar, c cVar2);

        /* renamed from: c */
        public abstract boolean mo6132c(AbstractC1086b0 abstractC1086b0, c cVar, c cVar2);

        /* renamed from: d */
        public abstract boolean mo6133d(AbstractC1086b0 abstractC1086b0, c cVar, c cVar2);

        /* renamed from: f */
        public abstract boolean mo6134f(AbstractC1086b0 abstractC1086b0);

        /* renamed from: g */
        public boolean mo6135g(AbstractC1086b0 abstractC1086b0, List<Object> list) {
            return mo6134f(abstractC1086b0);
        }

        /* renamed from: h */
        public final void m6136h(AbstractC1086b0 abstractC1086b0) {
            m6146r(abstractC1086b0);
            b bVar = this.f4896a;
            if (bVar != null) {
                bVar.mo6156a(abstractC1086b0);
            }
        }

        /* renamed from: i */
        public final void m6137i() {
            int size = this.f4897b.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f4897b.get(i6).m6155a();
            }
            this.f4897b.clear();
        }

        /* renamed from: j */
        public abstract void mo6138j(AbstractC1086b0 abstractC1086b0);

        /* renamed from: k */
        public abstract void mo6139k();

        /* renamed from: l */
        public long m6140l() {
            return this.f4898c;
        }

        /* renamed from: m */
        public long m6141m() {
            return this.f4901f;
        }

        /* renamed from: n */
        public long m6142n() {
            return this.f4900e;
        }

        /* renamed from: o */
        public long m6143o() {
            return this.f4899d;
        }

        /* renamed from: p */
        public abstract boolean mo6144p();

        /* renamed from: q */
        public c m6145q() {
            return new c();
        }

        /* renamed from: r */
        public void m6146r(AbstractC1086b0 abstractC1086b0) {
        }

        /* renamed from: s */
        public c m6147s(C1109y c1109y, AbstractC1086b0 abstractC1086b0) {
            return m6145q().m6157a(abstractC1086b0);
        }

        /* renamed from: t */
        public c m6148t(C1109y c1109y, AbstractC1086b0 abstractC1086b0, int i6, List<Object> list) {
            return m6145q().m6157a(abstractC1086b0);
        }

        /* renamed from: u */
        public abstract void mo6149u();

        /* renamed from: v */
        public void m6150v(long j6) {
            this.f4898c = j6;
        }

        /* renamed from: w */
        public void m6151w(long j6) {
            this.f4901f = j6;
        }

        /* renamed from: x */
        void m6152x(b bVar) {
            this.f4896a = bVar;
        }

        /* renamed from: y */
        public void m6153y(long j6) {
            this.f4900e = j6;
        }

        /* renamed from: z */
        public void m6154z(long j6) {
            this.f4899d = j6;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    private class C1097m implements AbstractC1096l.b {
        C1097m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1096l.b
        /* renamed from: a */
        public void mo6156a(AbstractC1086b0 abstractC1086b0) {
            abstractC1086b0.m6062I(true);
            if (abstractC1086b0.f4880h != null && abstractC1086b0.f4881i == null) {
                abstractC1086b0.f4880h = null;
            }
            abstractC1086b0.f4881i = null;
            if (abstractC1086b0.m6064K() || RecyclerView.this.m5957W0(abstractC1086b0.f4873a) || !abstractC1086b0.m6092z()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC1086b0.f4873a, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    public static abstract class AbstractC1098n {
        @Deprecated
        /* renamed from: d */
        public void m6159d(Rect rect, int i6, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: e */
        public void m6160e(Rect rect, View view, RecyclerView recyclerView, C1109y c1109y) {
            m6159d(rect, ((LayoutParams) view.getLayoutParams()).m6039a(), recyclerView);
        }

        @Deprecated
        /* renamed from: f */
        public void m6161f(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: g */
        public void mo6162g(Canvas canvas, RecyclerView recyclerView, C1109y c1109y) {
            m6161f(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: h */
        public void m6163h(Canvas canvas, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        public void mo6164i(Canvas canvas, RecyclerView recyclerView, C1109y c1109y) {
            m6163h(canvas, recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    public static abstract class AbstractC1099o {

        /* renamed from: a */
        C1117b f4907a;

        /* renamed from: b */
        RecyclerView f4908b;

        /* renamed from: c */
        private final C1130o.b f4909c;

        /* renamed from: d */
        private final C1130o.b f4910d;

        /* renamed from: e */
        C1130o f4911e;

        /* renamed from: f */
        C1130o f4912f;

        /* renamed from: g */
        AbstractC1108x f4913g;

        /* renamed from: h */
        boolean f4914h;

        /* renamed from: i */
        boolean f4915i;

        /* renamed from: j */
        boolean f4916j;

        /* renamed from: k */
        private boolean f4917k;

        /* renamed from: l */
        private boolean f4918l;

        /* renamed from: m */
        int f4919m;

        /* renamed from: n */
        boolean f4920n;

        /* renamed from: o */
        private int f4921o;

        /* renamed from: p */
        private int f4922p;

        /* renamed from: q */
        private int f4923q;

        /* renamed from: r */
        private int f4924r;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$o$a */
        class a implements C1130o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: a */
            public View mo6267a(int i6) {
                return AbstractC1099o.this.m6192I(i6);
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: b */
            public int mo6268b() {
                return AbstractC1099o.this.m6247o0() - AbstractC1099o.this.m6228f0();
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: c */
            public int mo6269c(View view) {
                return AbstractC1099o.this.m6203Q(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: d */
            public int mo6270d() {
                return AbstractC1099o.this.m6226e0();
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: e */
            public int mo6271e(View view) {
                return AbstractC1099o.this.m6207T(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$o$b */
        class b implements C1130o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: a */
            public View mo6267a(int i6) {
                return AbstractC1099o.this.m6192I(i6);
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: b */
            public int mo6268b() {
                return AbstractC1099o.this.m6211W() - AbstractC1099o.this.m6224d0();
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: c */
            public int mo6269c(View view) {
                return AbstractC1099o.this.m6208U(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: d */
            public int mo6270d() {
                return AbstractC1099o.this.m6230g0();
            }

            @Override // androidx.recyclerview.widget.C1130o.b
            /* renamed from: e */
            public int mo6271e(View view) {
                return AbstractC1099o.this.m6200O(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$o$c */
        public interface c {
            /* renamed from: a */
            void mo6272a(int i6, int i7);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$o$d */
        public static class d {

            /* renamed from: a */
            public int f4927a;

            /* renamed from: b */
            public int f4928b;

            /* renamed from: c */
            public boolean f4929c;

            /* renamed from: d */
            public boolean f4930d;
        }

        public AbstractC1099o() {
            a aVar = new a();
            this.f4909c = aVar;
            b bVar = new b();
            this.f4910d = bVar;
            this.f4911e = new C1130o(aVar);
            this.f4912f = new C1130o(bVar);
            this.f4914h = false;
            this.f4915i = false;
            this.f4916j = false;
            this.f4917k = true;
            this.f4918l = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m6165K(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1a
                if (r7 < 0) goto L11
                goto L1c
            L11:
                if (r7 != r1) goto L2f
                if (r5 == r2) goto L21
                if (r5 == 0) goto L2f
                if (r5 == r3) goto L21
                goto L2f
            L1a:
                if (r7 < 0) goto L1f
            L1c:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L31
            L1f:
                if (r7 != r1) goto L23
            L21:
                r7 = r4
                goto L31
            L23:
                if (r7 != r0) goto L2f
                if (r5 == r2) goto L2c
                if (r5 != r3) goto L2a
                goto L2c
            L2a:
                r5 = 0
                goto L21
            L2c:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L21
            L2f:
                r5 = 0
                r7 = 0
            L31:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.AbstractC1099o.m6165K(int, int, int, int, boolean):int");
        }

        /* renamed from: L */
        private int[] m6166L(View view, Rect rect) {
            int[] iArr = new int[2];
            int m6226e0 = m6226e0();
            int m6230g0 = m6230g0();
            int m6247o0 = m6247o0() - m6228f0();
            int m6211W = m6211W() - m6224d0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i6 = left - m6226e0;
            int min = Math.min(0, i6);
            int i7 = top - m6230g0;
            int min2 = Math.min(0, i7);
            int i8 = width - m6247o0;
            int max = Math.max(0, i8);
            int max2 = Math.max(0, height - m6211W);
            if (m6214Z() != 1) {
                if (min == 0) {
                    min = Math.min(i6, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i8);
            }
            if (min2 == 0) {
                min2 = Math.min(i7, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        /* renamed from: f */
        private void m6167f(View view, int i6, boolean z5) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (z5 || m5909g0.m6090x()) {
                this.f4908b.f4820j.m6662b(m5909g0);
            } else {
                this.f4908b.f4820j.m6675p(m5909g0);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (m5909g0.m6067N() || m5909g0.m6091y()) {
                if (m5909g0.m6091y()) {
                    m5909g0.m6066M();
                } else {
                    m5909g0.m6072e();
                }
                this.f4907a.m6502c(view, i6, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f4908b) {
                int m6510m = this.f4907a.m6510m(view);
                if (i6 == -1) {
                    i6 = this.f4907a.m6506g();
                }
                if (m6510m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f4908b.indexOfChild(view) + this.f4908b.m5950Q());
                }
                if (m6510m != i6) {
                    this.f4908b.f4834q.m6178B0(m6510m, i6);
                }
            } else {
                this.f4907a.m6500a(view, i6, false);
                layoutParams.f4860c = true;
                AbstractC1108x abstractC1108x = this.f4913g;
                if (abstractC1108x != null && abstractC1108x.m6341h()) {
                    this.f4913g.m6344k(view);
                }
            }
            if (layoutParams.f4861d) {
                m5909g0.f4873a.invalidate();
                layoutParams.f4861d = false;
            }
        }

        /* renamed from: i0 */
        public static d m6168i0(Context context, AttributeSet attributeSet, int i6, int i7) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3256c.RecyclerView, i6, i7);
            dVar.f4927a = obtainStyledAttributes.getInt(C3256c.RecyclerView_android_orientation, 1);
            dVar.f4928b = obtainStyledAttributes.getInt(C3256c.RecyclerView_spanCount, 1);
            dVar.f4929c = obtainStyledAttributes.getBoolean(C3256c.RecyclerView_reverseLayout, false);
            dVar.f4930d = obtainStyledAttributes.getBoolean(C3256c.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        /* renamed from: n */
        public static int m6169n(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i7, i8) : size : Math.min(size, Math.max(i7, i8));
        }

        /* renamed from: t0 */
        private boolean m6170t0(RecyclerView recyclerView, int i6, int i7) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int m6226e0 = m6226e0();
            int m6230g0 = m6230g0();
            int m6247o0 = m6247o0() - m6228f0();
            int m6211W = m6211W() - m6224d0();
            Rect rect = this.f4908b.f4826m;
            m6202P(focusedChild, rect);
            return rect.left - i6 < m6247o0 && rect.right - i6 > m6226e0 && rect.top - i7 < m6211W && rect.bottom - i7 > m6230g0;
        }

        /* renamed from: v1 */
        private void m6171v1(C1105u c1105u, int i6, View view) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0.m6065L()) {
                return;
            }
            if (m5909g0.m6088v() && !m5909g0.m6090x() && !this.f4908b.f4832p.m6021i()) {
                m6252q1(i6);
                c1105u.m6299C(m5909g0);
            } else {
                m6261x(i6);
                c1105u.m6300D(view);
                this.f4908b.f4820j.m6671k(m5909g0);
            }
        }

        /* renamed from: w0 */
        private static boolean m6172w0(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (i8 > 0 && i6 != i8) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i6;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i6;
            }
            return true;
        }

        /* renamed from: y */
        private void m6173y(int i6, View view) {
            this.f4907a.m6503d(i6);
        }

        /* renamed from: A */
        void m6174A(RecyclerView recyclerView, C1105u c1105u) {
            this.f4915i = false;
            mo5835I0(recyclerView, c1105u);
        }

        /* renamed from: A0 */
        public void m6175A0(View view, int i6, int i7) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect m5979k0 = this.f4908b.m5979k0(view);
            int i8 = i6 + m5979k0.left + m5979k0.right;
            int i9 = i7 + m5979k0.top + m5979k0.bottom;
            int m6165K = m6165K(m6247o0(), m6249p0(), m6226e0() + m6228f0() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i8, ((ViewGroup.MarginLayoutParams) layoutParams).width, mo5853k());
            int m6165K2 = m6165K(m6211W(), m6212X(), m6230g0() + m6224d0() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) layoutParams).height, mo5855l());
            if (m6186F1(view, m6165K, m6165K2, layoutParams)) {
                view.measure(m6165K, m6165K2);
            }
        }

        /* renamed from: A1 */
        void m6176A1(int i6, int i7) {
            this.f4923q = View.MeasureSpec.getSize(i6);
            int mode = View.MeasureSpec.getMode(i6);
            this.f4921o = mode;
            if (mode == 0 && !RecyclerView.f4771H0) {
                this.f4923q = 0;
            }
            this.f4924r = View.MeasureSpec.getSize(i7);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f4922p = mode2;
            if (mode2 != 0 || RecyclerView.f4771H0) {
                return;
            }
            this.f4924r = 0;
        }

        /* renamed from: B */
        public View m6177B(View view) {
            View m5953S;
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView == null || (m5953S = recyclerView.m5953S(view)) == null || this.f4907a.m6511n(m5953S)) {
                return null;
            }
            return m5953S;
        }

        /* renamed from: B0 */
        public void m6178B0(int i6, int i7) {
            View m6192I = m6192I(i6);
            if (m6192I != null) {
                m6261x(i6);
                m6232h(m6192I, i7);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i6 + this.f4908b.toString());
            }
        }

        /* renamed from: B1 */
        public void m6179B1(int i6, int i7) {
            this.f4908b.setMeasuredDimension(i6, i7);
        }

        /* renamed from: C */
        public View mo5833C(int i6) {
            int m6193J = m6193J();
            for (int i7 = 0; i7 < m6193J; i7++) {
                View m6192I = m6192I(i7);
                AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(m6192I);
                if (m5909g0 != null && m5909g0.m6081o() == i6 && !m5909g0.m6065L() && (this.f4908b.f4827m0.m6361e() || !m5909g0.m6090x())) {
                    return m6192I;
                }
            }
            return null;
        }

        /* renamed from: C0 */
        public void mo6180C0(int i6) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                recyclerView.m5927A0(i6);
            }
        }

        /* renamed from: C1 */
        public void mo5768C1(Rect rect, int i6, int i7) {
            m6179B1(m6169n(i6, rect.width() + m6226e0() + m6228f0(), m6222c0()), m6169n(i7, rect.height() + m6230g0() + m6224d0(), m6219b0()));
        }

        /* renamed from: D */
        public abstract LayoutParams mo5769D();

        /* renamed from: D0 */
        public void mo6181D0(int i6) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                recyclerView.m5928B0(i6);
            }
        }

        /* renamed from: D1 */
        void m6182D1(int i6, int i7) {
            int m6193J = m6193J();
            if (m6193J == 0) {
                this.f4908b.m6007x(i6, i7);
                return;
            }
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < m6193J; i12++) {
                View m6192I = m6192I(i12);
                Rect rect = this.f4908b.f4826m;
                m6202P(m6192I, rect);
                int i13 = rect.left;
                if (i13 < i10) {
                    i10 = i13;
                }
                int i14 = rect.right;
                if (i14 > i8) {
                    i8 = i14;
                }
                int i15 = rect.top;
                if (i15 < i11) {
                    i11 = i15;
                }
                int i16 = rect.bottom;
                if (i16 > i9) {
                    i9 = i16;
                }
            }
            this.f4908b.f4826m.set(i10, i11, i8, i9);
            mo5768C1(this.f4908b.f4826m, i6, i7);
        }

        /* renamed from: E */
        public LayoutParams mo5770E(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        /* renamed from: E0 */
        public void mo6183E0(Adapter adapter, Adapter adapter2) {
        }

        /* renamed from: E1 */
        void m6184E1(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f4908b = null;
                this.f4907a = null;
                height = 0;
                this.f4923q = 0;
            } else {
                this.f4908b = recyclerView;
                this.f4907a = recyclerView.f4818i;
                this.f4923q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.f4924r = height;
            this.f4921o = 1073741824;
            this.f4922p = 1073741824;
        }

        /* renamed from: F */
        public LayoutParams mo5771F(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        /* renamed from: F0 */
        public boolean m6185F0(RecyclerView recyclerView, ArrayList<View> arrayList, int i6, int i7) {
            return false;
        }

        /* renamed from: F1 */
        boolean m6186F1(View view, int i6, int i7, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.f4917k && m6172w0(view.getWidth(), i6, ((ViewGroup.MarginLayoutParams) layoutParams).width) && m6172w0(view.getHeight(), i7, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        /* renamed from: G */
        public int m6187G() {
            return -1;
        }

        /* renamed from: G0 */
        public void m6188G0(RecyclerView recyclerView) {
        }

        /* renamed from: G1 */
        boolean mo5834G1() {
            return false;
        }

        /* renamed from: H */
        public int m6189H(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4859b.bottom;
        }

        @Deprecated
        /* renamed from: H0 */
        public void m6190H0(RecyclerView recyclerView) {
        }

        /* renamed from: H1 */
        boolean m6191H1(View view, int i6, int i7, LayoutParams layoutParams) {
            return (this.f4917k && m6172w0(view.getMeasuredWidth(), i6, ((ViewGroup.MarginLayoutParams) layoutParams).width) && m6172w0(view.getMeasuredHeight(), i7, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        /* renamed from: I */
        public View m6192I(int i6) {
            C1117b c1117b = this.f4907a;
            if (c1117b != null) {
                return c1117b.m6505f(i6);
            }
            return null;
        }

        /* renamed from: I0 */
        public void mo5835I0(RecyclerView recyclerView, C1105u c1105u) {
            m6190H0(recyclerView);
        }

        /* renamed from: I1 */
        public void mo5836I1(RecyclerView recyclerView, C1109y c1109y, int i6) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* renamed from: J */
        public int m6193J() {
            C1117b c1117b = this.f4907a;
            if (c1117b != null) {
                return c1117b.m6506g();
            }
            return 0;
        }

        /* renamed from: J0 */
        public View mo5772J0(View view, int i6, C1105u c1105u, C1109y c1109y) {
            return null;
        }

        /* renamed from: J1 */
        public void m6194J1(AbstractC1108x abstractC1108x) {
            AbstractC1108x abstractC1108x2 = this.f4913g;
            if (abstractC1108x2 != null && abstractC1108x != abstractC1108x2 && abstractC1108x2.m6341h()) {
                this.f4913g.m6351r();
            }
            this.f4913g = abstractC1108x;
            abstractC1108x.m6350q(this.f4908b, this);
        }

        /* renamed from: K0 */
        public void mo5837K0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4908b;
            m6196L0(recyclerView.f4812f, recyclerView.f4827m0, accessibilityEvent);
        }

        /* renamed from: K1 */
        void m6195K1() {
            AbstractC1108x abstractC1108x = this.f4913g;
            if (abstractC1108x != null) {
                abstractC1108x.m6351r();
            }
        }

        /* renamed from: L0 */
        public void m6196L0(C1105u c1105u, C1109y c1109y, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z5 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f4908b.canScrollVertically(-1) && !this.f4908b.canScrollHorizontally(-1) && !this.f4908b.canScrollHorizontally(1)) {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            Adapter adapter = this.f4908b.f4832p;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.mo6017e());
            }
        }

        /* renamed from: L1 */
        public boolean mo5773L1() {
            return false;
        }

        /* renamed from: M */
        public boolean m6197M() {
            RecyclerView recyclerView = this.f4908b;
            return recyclerView != null && recyclerView.f4822k;
        }

        /* renamed from: M0 */
        void m6198M0(C0634c0 c0634c0) {
            RecyclerView recyclerView = this.f4908b;
            mo6199N0(recyclerView.f4812f, recyclerView.f4827m0, c0634c0);
        }

        /* renamed from: N */
        public int mo5774N(C1105u c1105u, C1109y c1109y) {
            return -1;
        }

        /* renamed from: N0 */
        public void mo6199N0(C1105u c1105u, C1109y c1109y, C0634c0 c0634c0) {
            if (this.f4908b.canScrollVertically(-1) || this.f4908b.canScrollHorizontally(-1)) {
                c0634c0.m3450a(8192);
                c0634c0.m3491y0(true);
            }
            if (this.f4908b.canScrollVertically(1) || this.f4908b.canScrollHorizontally(1)) {
                c0634c0.m3450a(4096);
                c0634c0.m3491y0(true);
            }
            c0634c0.m3458e0(C0634c0.b.m3498b(mo5788k0(c1105u, c1109y), mo5774N(c1105u, c1109y), m6259v0(c1105u, c1109y), m6241l0(c1105u, c1109y)));
        }

        /* renamed from: O */
        public int m6200O(View view) {
            return view.getBottom() + m6189H(view);
        }

        /* renamed from: O0 */
        void m6201O0(View view, C0634c0 c0634c0) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0 == null || m5909g0.m6090x() || this.f4907a.m6511n(m5909g0.f4873a)) {
                return;
            }
            RecyclerView recyclerView = this.f4908b;
            mo5776P0(recyclerView.f4812f, recyclerView.f4827m0, view, c0634c0);
        }

        /* renamed from: P */
        public void m6202P(View view, Rect rect) {
            RecyclerView.m5910h0(view, rect);
        }

        /* renamed from: P0 */
        public void mo5776P0(C1105u c1105u, C1109y c1109y, View view, C0634c0 c0634c0) {
        }

        /* renamed from: Q */
        public int m6203Q(View view) {
            return view.getLeft() - m6216a0(view);
        }

        /* renamed from: Q0 */
        public View m6204Q0(View view, int i6) {
            return null;
        }

        /* renamed from: R */
        public int m6205R(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f4859b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* renamed from: R0 */
        public void mo5777R0(RecyclerView recyclerView, int i6, int i7) {
        }

        /* renamed from: S */
        public int m6206S(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f4859b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* renamed from: S0 */
        public void mo5778S0(RecyclerView recyclerView) {
        }

        /* renamed from: T */
        public int m6207T(View view) {
            return view.getRight() + m6238j0(view);
        }

        /* renamed from: T0 */
        public void mo5780T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        }

        /* renamed from: U */
        public int m6208U(View view) {
            return view.getTop() - m6243m0(view);
        }

        /* renamed from: U0 */
        public void mo5782U0(RecyclerView recyclerView, int i6, int i7) {
        }

        /* renamed from: V */
        public View m6209V() {
            View focusedChild;
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f4907a.m6511n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* renamed from: V0 */
        public void m6210V0(RecyclerView recyclerView, int i6, int i7) {
        }

        /* renamed from: W */
        public int m6211W() {
            return this.f4924r;
        }

        /* renamed from: W0 */
        public void mo5783W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
            m6210V0(recyclerView, i6, i7);
        }

        /* renamed from: X */
        public int m6212X() {
            return this.f4922p;
        }

        /* renamed from: X0 */
        public void mo5784X0(C1105u c1105u, C1109y c1109y) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* renamed from: Y */
        public int m6213Y() {
            RecyclerView recyclerView = this.f4908b;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo6017e();
            }
            return 0;
        }

        /* renamed from: Y0 */
        public void mo5785Y0(C1109y c1109y) {
        }

        /* renamed from: Z */
        public int m6214Z() {
            return C0664b1.m3557E(this.f4908b);
        }

        /* renamed from: Z0 */
        public void m6215Z0(C1105u c1105u, C1109y c1109y, int i6, int i7) {
            this.f4908b.m6007x(i6, i7);
        }

        /* renamed from: a0 */
        public int m6216a0(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4859b.left;
        }

        @Deprecated
        /* renamed from: a1 */
        public boolean m6217a1(RecyclerView recyclerView, View view, View view2) {
            return m6262x0() || recyclerView.m6002u0();
        }

        /* renamed from: b */
        public void m6218b(View view) {
            m6221c(view, -1);
        }

        /* renamed from: b0 */
        public int m6219b0() {
            return C0664b1.m3559F(this.f4908b);
        }

        /* renamed from: b1 */
        public boolean m6220b1(RecyclerView recyclerView, C1109y c1109y, View view, View view2) {
            return m6217a1(recyclerView, view, view2);
        }

        /* renamed from: c */
        public void m6221c(View view, int i6) {
            m6167f(view, i6, true);
        }

        /* renamed from: c0 */
        public int m6222c0() {
            return C0664b1.m3561G(this.f4908b);
        }

        /* renamed from: c1 */
        public void mo5849c1(Parcelable parcelable) {
        }

        /* renamed from: d */
        public void m6223d(View view) {
            m6225e(view, -1);
        }

        /* renamed from: d0 */
        public int m6224d0() {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* renamed from: d1 */
        public Parcelable mo5851d1() {
            return null;
        }

        /* renamed from: e */
        public void m6225e(View view, int i6) {
            m6167f(view, i6, false);
        }

        /* renamed from: e0 */
        public int m6226e0() {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* renamed from: e1 */
        public void mo6227e1(int i6) {
        }

        /* renamed from: f0 */
        public int m6228f0() {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* renamed from: f1 */
        void m6229f1(AbstractC1108x abstractC1108x) {
            if (this.f4913g == abstractC1108x) {
                this.f4913g = null;
            }
        }

        /* renamed from: g */
        public void mo5852g(String str) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                recyclerView.m5990p(str);
            }
        }

        /* renamed from: g0 */
        public int m6230g0() {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* renamed from: g1 */
        boolean m6231g1(int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f4908b;
            return mo6234h1(recyclerView.f4812f, recyclerView.f4827m0, i6, bundle);
        }

        /* renamed from: h */
        public void m6232h(View view, int i6) {
            m6235i(view, i6, (LayoutParams) view.getLayoutParams());
        }

        /* renamed from: h0 */
        public int m6233h0(View view) {
            return ((LayoutParams) view.getLayoutParams()).m6039a();
        }

        /* renamed from: h1 */
        public boolean mo6234h1(C1105u c1105u, C1109y c1109y, int i6, Bundle bundle) {
            int m6211W;
            int m6247o0;
            int i7;
            int i8;
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView == null) {
                return false;
            }
            if (i6 == 4096) {
                m6211W = recyclerView.canScrollVertically(1) ? (m6211W() - m6230g0()) - m6224d0() : 0;
                if (this.f4908b.canScrollHorizontally(1)) {
                    m6247o0 = (m6247o0() - m6226e0()) - m6228f0();
                    i7 = m6211W;
                    i8 = m6247o0;
                }
                i7 = m6211W;
                i8 = 0;
            } else if (i6 != 8192) {
                i8 = 0;
                i7 = 0;
            } else {
                m6211W = recyclerView.canScrollVertically(-1) ? -((m6211W() - m6230g0()) - m6224d0()) : 0;
                if (this.f4908b.canScrollHorizontally(-1)) {
                    m6247o0 = -((m6247o0() - m6226e0()) - m6228f0());
                    i7 = m6211W;
                    i8 = m6247o0;
                }
                i7 = m6211W;
                i8 = 0;
            }
            if (i7 == 0 && i8 == 0) {
                return false;
            }
            this.f4908b.m5991p1(i8, i7, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* renamed from: i */
        public void m6235i(View view, int i6, LayoutParams layoutParams) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0.m6090x()) {
                this.f4908b.f4820j.m6662b(m5909g0);
            } else {
                this.f4908b.f4820j.m6675p(m5909g0);
            }
            this.f4907a.m6502c(view, i6, layoutParams, m5909g0.m6090x());
        }

        /* renamed from: i1 */
        boolean m6236i1(View view, int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f4908b;
            return m6239j1(recyclerView.f4812f, recyclerView.f4827m0, view, i6, bundle);
        }

        /* renamed from: j */
        public void m6237j(View view, Rect rect) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m5979k0(view));
            }
        }

        /* renamed from: j0 */
        public int m6238j0(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4859b.right;
        }

        /* renamed from: j1 */
        public boolean m6239j1(C1105u c1105u, C1109y c1109y, View view, int i6, Bundle bundle) {
            return false;
        }

        /* renamed from: k */
        public boolean mo5853k() {
            return false;
        }

        /* renamed from: k0 */
        public int mo5788k0(C1105u c1105u, C1109y c1109y) {
            return -1;
        }

        /* renamed from: k1 */
        public void m6240k1(C1105u c1105u) {
            for (int m6193J = m6193J() - 1; m6193J >= 0; m6193J--) {
                if (!RecyclerView.m5909g0(m6192I(m6193J)).m6065L()) {
                    m6246n1(m6193J, c1105u);
                }
            }
        }

        /* renamed from: l */
        public boolean mo5855l() {
            return false;
        }

        /* renamed from: l0 */
        public int m6241l0(C1105u c1105u, C1109y c1109y) {
            return 0;
        }

        /* renamed from: l1 */
        void m6242l1(C1105u c1105u) {
            int m6317j = c1105u.m6317j();
            for (int i6 = m6317j - 1; i6 >= 0; i6--) {
                View m6321n = c1105u.m6321n(i6);
                AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(m6321n);
                if (!m5909g0.m6065L()) {
                    m5909g0.m6062I(false);
                    if (m5909g0.m6092z()) {
                        this.f4908b.removeDetachedView(m6321n, false);
                    }
                    AbstractC1096l abstractC1096l = this.f4908b.f4800R;
                    if (abstractC1096l != null) {
                        abstractC1096l.mo6138j(m5909g0);
                    }
                    m5909g0.m6062I(true);
                    c1105u.m6330y(m6321n);
                }
            }
            c1105u.m6312e();
            if (m6317j > 0) {
                this.f4908b.invalidate();
            }
        }

        /* renamed from: m */
        public boolean mo5789m(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        /* renamed from: m0 */
        public int m6243m0(View view) {
            return ((LayoutParams) view.getLayoutParams()).f4859b.top;
        }

        /* renamed from: m1 */
        public void m6244m1(View view, C1105u c1105u) {
            m6250p1(view);
            c1105u.m6298B(view);
        }

        /* renamed from: n0 */
        public void m6245n0(View view, boolean z5, Rect rect) {
            Matrix matrix;
            if (z5) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f4859b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f4908b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f4908b.f4830o;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* renamed from: n1 */
        public void m6246n1(int i6, C1105u c1105u) {
            View m6192I = m6192I(i6);
            m6252q1(i6);
            c1105u.m6298B(m6192I);
        }

        /* renamed from: o */
        public void mo5859o(int i6, int i7, C1109y c1109y, c cVar) {
        }

        /* renamed from: o0 */
        public int m6247o0() {
            return this.f4923q;
        }

        /* renamed from: o1 */
        public boolean m6248o1(Runnable runnable) {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* renamed from: p */
        public void mo5860p(int i6, c cVar) {
        }

        /* renamed from: p0 */
        public int m6249p0() {
            return this.f4921o;
        }

        /* renamed from: p1 */
        public void m6250p1(View view) {
            this.f4907a.m6513p(view);
        }

        /* renamed from: q */
        public int mo5861q(C1109y c1109y) {
            return 0;
        }

        /* renamed from: q0 */
        boolean m6251q0() {
            int m6193J = m6193J();
            for (int i6 = 0; i6 < m6193J; i6++) {
                ViewGroup.LayoutParams layoutParams = m6192I(i6).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: q1 */
        public void m6252q1(int i6) {
            if (m6192I(i6) != null) {
                this.f4907a.m6514q(i6);
            }
        }

        /* renamed from: r */
        public int mo5792r(C1109y c1109y) {
            return 0;
        }

        /* renamed from: r0 */
        public boolean m6253r0() {
            return this.f4915i;
        }

        /* renamed from: r1 */
        public boolean m6254r1(RecyclerView recyclerView, View view, Rect rect, boolean z5) {
            return mo6255s1(recyclerView, view, rect, z5, false);
        }

        /* renamed from: s */
        public int mo5793s(C1109y c1109y) {
            return 0;
        }

        /* renamed from: s0 */
        public boolean mo5862s0() {
            return this.f4916j;
        }

        /* renamed from: s1 */
        public boolean mo6255s1(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
            int[] m6166L = m6166L(view, rect);
            int i6 = m6166L[0];
            int i7 = m6166L[1];
            if ((z6 && !m6170t0(recyclerView, i6, i7)) || (i6 == 0 && i7 == 0)) {
                return false;
            }
            if (z5) {
                recyclerView.scrollBy(i6, i7);
            } else {
                recyclerView.m5985m1(i6, i7);
            }
            return true;
        }

        /* renamed from: t */
        public int mo5863t(C1109y c1109y) {
            return 0;
        }

        /* renamed from: t1 */
        public void m6256t1() {
            RecyclerView recyclerView = this.f4908b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* renamed from: u */
        public int mo5794u(C1109y c1109y) {
            return 0;
        }

        /* renamed from: u0 */
        public final boolean m6257u0() {
            return this.f4918l;
        }

        /* renamed from: u1 */
        public void m6258u1() {
            this.f4914h = true;
        }

        /* renamed from: v */
        public int mo5795v(C1109y c1109y) {
            return 0;
        }

        /* renamed from: v0 */
        public boolean m6259v0(C1105u c1105u, C1109y c1109y) {
            return false;
        }

        /* renamed from: w */
        public void m6260w(C1105u c1105u) {
            for (int m6193J = m6193J() - 1; m6193J >= 0; m6193J--) {
                m6171v1(c1105u, m6193J, m6192I(m6193J));
            }
        }

        /* renamed from: w1 */
        public int mo5796w1(int i6, C1105u c1105u, C1109y c1109y) {
            return 0;
        }

        /* renamed from: x */
        public void m6261x(int i6) {
            m6173y(i6, m6192I(i6));
        }

        /* renamed from: x0 */
        public boolean m6262x0() {
            AbstractC1108x abstractC1108x = this.f4913g;
            return abstractC1108x != null && abstractC1108x.m6341h();
        }

        /* renamed from: x1 */
        public void mo5865x1(int i6) {
        }

        /* renamed from: y0 */
        public boolean m6263y0(View view, boolean z5, boolean z6) {
            boolean z7 = this.f4911e.m6654b(view, 24579) && this.f4912f.m6654b(view, 24579);
            return z5 ? z7 : !z7;
        }

        /* renamed from: y1 */
        public int mo5797y1(int i6, C1105u c1105u, C1109y c1109y) {
            return 0;
        }

        /* renamed from: z */
        void m6264z(RecyclerView recyclerView) {
            this.f4915i = true;
            m6188G0(recyclerView);
        }

        /* renamed from: z0 */
        public void m6265z0(View view, int i6, int i7, int i8, int i9) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f4859b;
            view.layout(i6 + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i7 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i8 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i9 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        /* renamed from: z1 */
        void m6266z1(RecyclerView recyclerView) {
            m6176A1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    public interface InterfaceC1100p {
        /* renamed from: a */
        void mo6273a(View view);

        /* renamed from: b */
        void mo6274b(View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    public static abstract class AbstractC1101q {
        /* renamed from: a */
        public abstract boolean mo6275a(int i6, int i7);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    public interface InterfaceC1102r {
        /* renamed from: a */
        boolean mo6276a(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: b */
        void mo6277b(RecyclerView recyclerView, MotionEvent motionEvent);

        /* renamed from: c */
        void mo6278c(boolean z5);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    public static abstract class AbstractC1103s {
        /* renamed from: a */
        public void mo6279a(RecyclerView recyclerView, int i6) {
        }

        /* renamed from: b */
        public void mo6280b(RecyclerView recyclerView, int i6, int i7) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    public static class C1104t {

        /* renamed from: a */
        SparseArray<a> f4931a = new SparseArray<>();

        /* renamed from: b */
        private int f4932b = 0;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$t$a */
        static class a {

            /* renamed from: a */
            final ArrayList<AbstractC1086b0> f4933a = new ArrayList<>();

            /* renamed from: b */
            int f4934b = 5;

            /* renamed from: c */
            long f4935c = 0;

            /* renamed from: d */
            long f4936d = 0;

            a() {
            }
        }

        /* renamed from: g */
        private a m6281g(int i6) {
            a aVar = this.f4931a.get(i6);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f4931a.put(i6, aVar2);
            return aVar2;
        }

        /* renamed from: a */
        void m6282a() {
            this.f4932b++;
        }

        /* renamed from: b */
        public void m6283b() {
            for (int i6 = 0; i6 < this.f4931a.size(); i6++) {
                this.f4931a.valueAt(i6).f4933a.clear();
            }
        }

        /* renamed from: c */
        void m6284c() {
            this.f4932b--;
        }

        /* renamed from: d */
        void m6285d(int i6, long j6) {
            a m6281g = m6281g(i6);
            m6281g.f4936d = m6290j(m6281g.f4936d, j6);
        }

        /* renamed from: e */
        void m6286e(int i6, long j6) {
            a m6281g = m6281g(i6);
            m6281g.f4935c = m6290j(m6281g.f4935c, j6);
        }

        /* renamed from: f */
        public AbstractC1086b0 m6287f(int i6) {
            a aVar = this.f4931a.get(i6);
            if (aVar == null || aVar.f4933a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC1086b0> arrayList = aVar.f4933a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).m6086t()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: h */
        void m6288h(Adapter adapter, Adapter adapter2, boolean z5) {
            if (adapter != null) {
                m6284c();
            }
            if (!z5 && this.f4932b == 0) {
                m6283b();
            }
            if (adapter2 != null) {
                m6282a();
            }
        }

        /* renamed from: i */
        public void m6289i(AbstractC1086b0 abstractC1086b0) {
            int m6080n = abstractC1086b0.m6080n();
            ArrayList<AbstractC1086b0> arrayList = m6281g(m6080n).f4933a;
            if (this.f4931a.get(m6080n).f4934b <= arrayList.size()) {
                return;
            }
            abstractC1086b0.m6059F();
            arrayList.add(abstractC1086b0);
        }

        /* renamed from: j */
        long m6290j(long j6, long j7) {
            return j6 == 0 ? j7 : ((j6 / 4) * 3) + (j7 / 4);
        }

        /* renamed from: k */
        boolean m6291k(int i6, long j6, long j7) {
            long j8 = m6281g(i6).f4936d;
            return j8 == 0 || j6 + j8 < j7;
        }

        /* renamed from: l */
        boolean m6292l(int i6, long j6, long j7) {
            long j8 = m6281g(i6).f4935c;
            return j8 == 0 || j6 + j8 < j7;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    public final class C1105u {

        /* renamed from: a */
        final ArrayList<AbstractC1086b0> f4937a;

        /* renamed from: b */
        ArrayList<AbstractC1086b0> f4938b;

        /* renamed from: c */
        final ArrayList<AbstractC1086b0> f4939c;

        /* renamed from: d */
        private final List<AbstractC1086b0> f4940d;

        /* renamed from: e */
        private int f4941e;

        /* renamed from: f */
        int f4942f;

        /* renamed from: g */
        C1104t f4943g;

        public C1105u() {
            ArrayList<AbstractC1086b0> arrayList = new ArrayList<>();
            this.f4937a = arrayList;
            this.f4938b = null;
            this.f4939c = new ArrayList<>();
            this.f4940d = Collections.unmodifiableList(arrayList);
            this.f4941e = 2;
            this.f4942f = 2;
        }

        /* renamed from: H */
        private boolean m6293H(AbstractC1086b0 abstractC1086b0, int i6, int i7, long j6) {
            abstractC1086b0.f4891s = null;
            abstractC1086b0.f4890r = RecyclerView.this;
            int m6080n = abstractC1086b0.m6080n();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j6 != Long.MAX_VALUE && !this.f4943g.m6291k(m6080n, nanoTime, j6)) {
                return false;
            }
            RecyclerView.this.f4832p.m6013a(abstractC1086b0, i6);
            this.f4943g.m6285d(abstractC1086b0.m6080n(), RecyclerView.this.getNanoTime() - nanoTime);
            m6294b(abstractC1086b0);
            if (!RecyclerView.this.f4827m0.m6361e()) {
                return true;
            }
            abstractC1086b0.f4879g = i7;
            return true;
        }

        /* renamed from: b */
        private void m6294b(AbstractC1086b0 abstractC1086b0) {
            if (RecyclerView.this.m5999t0()) {
                View view = abstractC1086b0.f4873a;
                if (C0664b1.m3553C(view) == 0) {
                    C0664b1.m3560F0(view, 1);
                }
                C1126k c1126k = RecyclerView.this.f4841t0;
                if (c1126k == null) {
                    return;
                }
                C0623a m6624n = c1126k.m6624n();
                if (m6624n instanceof C1126k.a) {
                    ((C1126k.a) m6624n).m6627o(view);
                }
                C0664b1.m3638u0(view, m6624n);
            }
        }

        /* renamed from: q */
        private void m6295q(ViewGroup viewGroup, boolean z5) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m6295q((ViewGroup) childAt, true);
                }
            }
            if (z5) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* renamed from: r */
        private void m6296r(AbstractC1086b0 abstractC1086b0) {
            View view = abstractC1086b0.f4873a;
            if (view instanceof ViewGroup) {
                m6295q((ViewGroup) view, false);
            }
        }

        /* renamed from: A */
        void m6297A(int i6) {
            m6309a(this.f4939c.get(i6), true);
            this.f4939c.remove(i6);
        }

        /* renamed from: B */
        public void m6298B(View view) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (m5909g0.m6092z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (m5909g0.m6091y()) {
                m5909g0.m6066M();
            } else if (m5909g0.m6067N()) {
                m5909g0.m6072e();
            }
            m6299C(m5909g0);
            if (RecyclerView.this.f4800R == null || m5909g0.m6089w()) {
                return;
            }
            RecyclerView.this.f4800R.mo6138j(m5909g0);
        }

        /* renamed from: C */
        void m6299C(AbstractC1086b0 abstractC1086b0) {
            boolean z5;
            boolean z6 = true;
            if (abstractC1086b0.m6091y() || abstractC1086b0.f4873a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC1086b0.m6091y());
                sb.append(" isAttached:");
                sb.append(abstractC1086b0.f4873a.getParent() != null);
                sb.append(RecyclerView.this.m5950Q());
                throw new IllegalArgumentException(sb.toString());
            }
            if (abstractC1086b0.m6092z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC1086b0 + RecyclerView.this.m5950Q());
            }
            if (abstractC1086b0.m6065L()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m5950Q());
            }
            boolean m6074h = abstractC1086b0.m6074h();
            Adapter adapter = RecyclerView.this.f4832p;
            if ((adapter != null && m6074h && adapter.m6033u(abstractC1086b0)) || abstractC1086b0.m6089w()) {
                if (this.f4942f <= 0 || abstractC1086b0.m6084r(526)) {
                    z5 = false;
                } else {
                    int size = this.f4939c.size();
                    if (size >= this.f4942f && size > 0) {
                        m6297A(0);
                        size--;
                    }
                    if (RecyclerView.f4773J0 && size > 0 && !RecyclerView.this.f4825l0.m6572d(abstractC1086b0.f4875c)) {
                        int i6 = size - 1;
                        while (i6 >= 0) {
                            if (!RecyclerView.this.f4825l0.m6572d(this.f4939c.get(i6).f4875c)) {
                                break;
                            } else {
                                i6--;
                            }
                        }
                        size = i6 + 1;
                    }
                    this.f4939c.add(size, abstractC1086b0);
                    z5 = true;
                }
                if (!z5) {
                    m6309a(abstractC1086b0, true);
                    r1 = z5;
                    RecyclerView.this.f4820j.m6676q(abstractC1086b0);
                    if (r1 && !z6 && m6074h) {
                        abstractC1086b0.f4891s = null;
                        abstractC1086b0.f4890r = null;
                        return;
                    }
                    return;
                }
                r1 = z5;
            }
            z6 = false;
            RecyclerView.this.f4820j.m6676q(abstractC1086b0);
            if (r1) {
            }
        }

        /* renamed from: D */
        void m6300D(View view) {
            ArrayList<AbstractC1086b0> arrayList;
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            if (!m5909g0.m6084r(12) && m5909g0.m6054A() && !RecyclerView.this.m5992q(m5909g0)) {
                if (this.f4938b == null) {
                    this.f4938b = new ArrayList<>();
                }
                m5909g0.m6063J(this, true);
                arrayList = this.f4938b;
            } else {
                if (m5909g0.m6088v() && !m5909g0.m6090x() && !RecyclerView.this.f4832p.m6021i()) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m5950Q());
                }
                m5909g0.m6063J(this, false);
                arrayList = this.f4937a;
            }
            arrayList.add(m5909g0);
        }

        /* renamed from: E */
        void m6301E(C1104t c1104t) {
            C1104t c1104t2 = this.f4943g;
            if (c1104t2 != null) {
                c1104t2.m6284c();
            }
            this.f4943g = c1104t;
            if (c1104t == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f4943g.m6282a();
        }

        /* renamed from: F */
        void m6302F(AbstractC1110z abstractC1110z) {
        }

        /* renamed from: G */
        public void m6303G(int i6) {
            this.f4941e = i6;
            m6306K();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01cc A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x017f  */
        /* renamed from: I */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        androidx.recyclerview.widget.RecyclerView.AbstractC1086b0 m6304I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 523
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C1105u.m6304I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$b0");
        }

        /* renamed from: J */
        void m6305J(AbstractC1086b0 abstractC1086b0) {
            (abstractC1086b0.f4887o ? this.f4938b : this.f4937a).remove(abstractC1086b0);
            abstractC1086b0.f4886n = null;
            abstractC1086b0.f4887o = false;
            abstractC1086b0.m6072e();
        }

        /* renamed from: K */
        void m6306K() {
            AbstractC1099o abstractC1099o = RecyclerView.this.f4834q;
            this.f4942f = this.f4941e + (abstractC1099o != null ? abstractC1099o.f4919m : 0);
            for (int size = this.f4939c.size() - 1; size >= 0 && this.f4939c.size() > this.f4942f; size--) {
                m6297A(size);
            }
        }

        /* renamed from: L */
        boolean m6307L(AbstractC1086b0 abstractC1086b0) {
            if (abstractC1086b0.m6090x()) {
                return RecyclerView.this.f4827m0.m6361e();
            }
            int i6 = abstractC1086b0.f4875c;
            if (i6 >= 0 && i6 < RecyclerView.this.f4832p.mo6017e()) {
                if (RecyclerView.this.f4827m0.m6361e() || RecyclerView.this.f4832p.mo6019g(abstractC1086b0.f4875c) == abstractC1086b0.m6080n()) {
                    return !RecyclerView.this.f4832p.m6021i() || abstractC1086b0.m6079m() == RecyclerView.this.f4832p.mo6018f(abstractC1086b0.f4875c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC1086b0 + RecyclerView.this.m5950Q());
        }

        /* renamed from: M */
        void m6308M(int i6, int i7) {
            int i8;
            int i9 = i7 + i6;
            for (int size = this.f4939c.size() - 1; size >= 0; size--) {
                AbstractC1086b0 abstractC1086b0 = this.f4939c.get(size);
                if (abstractC1086b0 != null && (i8 = abstractC1086b0.f4875c) >= i6 && i8 < i9) {
                    abstractC1086b0.m6069b(2);
                    m6297A(size);
                }
            }
        }

        /* renamed from: a */
        void m6309a(AbstractC1086b0 abstractC1086b0, boolean z5) {
            RecyclerView.m5920s(abstractC1086b0);
            View view = abstractC1086b0.f4873a;
            C1126k c1126k = RecyclerView.this.f4841t0;
            if (c1126k != null) {
                C0623a m6624n = c1126k.m6624n();
                C0664b1.m3638u0(view, m6624n instanceof C1126k.a ? ((C1126k.a) m6624n).m6626n(view) : null);
            }
            if (z5) {
                m6314g(abstractC1086b0);
            }
            abstractC1086b0.f4891s = null;
            abstractC1086b0.f4890r = null;
            m6316i().m6289i(abstractC1086b0);
        }

        /* renamed from: c */
        public void m6310c() {
            this.f4937a.clear();
            m6331z();
        }

        /* renamed from: d */
        void m6311d() {
            int size = this.f4939c.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.f4939c.get(i6).m6070c();
            }
            int size2 = this.f4937a.size();
            for (int i7 = 0; i7 < size2; i7++) {
                this.f4937a.get(i7).m6070c();
            }
            ArrayList<AbstractC1086b0> arrayList = this.f4938b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    this.f4938b.get(i8).m6070c();
                }
            }
        }

        /* renamed from: e */
        void m6312e() {
            this.f4937a.clear();
            ArrayList<AbstractC1086b0> arrayList = this.f4938b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        public int m6313f(int i6) {
            if (i6 >= 0 && i6 < RecyclerView.this.f4827m0.m6358b()) {
                return !RecyclerView.this.f4827m0.m6361e() ? i6 : RecyclerView.this.f4816h.m6485m(i6);
            }
            throw new IndexOutOfBoundsException("invalid position " + i6 + ". State item count is " + RecyclerView.this.f4827m0.m6358b() + RecyclerView.this.m5950Q());
        }

        /* renamed from: g */
        void m6314g(AbstractC1086b0 abstractC1086b0) {
            InterfaceC1106v interfaceC1106v = RecyclerView.this.f4836r;
            if (interfaceC1106v != null) {
                interfaceC1106v.m6332a(abstractC1086b0);
            }
            int size = RecyclerView.this.f4838s.size();
            for (int i6 = 0; i6 < size; i6++) {
                RecyclerView.this.f4838s.get(i6).m6332a(abstractC1086b0);
            }
            Adapter adapter = RecyclerView.this.f4832p;
            if (adapter != null) {
                adapter.mo6036x(abstractC1086b0);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4827m0 != null) {
                recyclerView.f4820j.m6676q(abstractC1086b0);
            }
        }

        /* renamed from: h */
        AbstractC1086b0 m6315h(int i6) {
            int size;
            int m6485m;
            ArrayList<AbstractC1086b0> arrayList = this.f4938b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    AbstractC1086b0 abstractC1086b0 = this.f4938b.get(i7);
                    if (!abstractC1086b0.m6067N() && abstractC1086b0.m6081o() == i6) {
                        abstractC1086b0.m6069b(32);
                        return abstractC1086b0;
                    }
                }
                if (RecyclerView.this.f4832p.m6021i() && (m6485m = RecyclerView.this.f4816h.m6485m(i6)) > 0 && m6485m < RecyclerView.this.f4832p.mo6017e()) {
                    long mo6018f = RecyclerView.this.f4832p.mo6018f(m6485m);
                    for (int i8 = 0; i8 < size; i8++) {
                        AbstractC1086b0 abstractC1086b02 = this.f4938b.get(i8);
                        if (!abstractC1086b02.m6067N() && abstractC1086b02.m6079m() == mo6018f) {
                            abstractC1086b02.m6069b(32);
                            return abstractC1086b02;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: i */
        C1104t m6316i() {
            if (this.f4943g == null) {
                this.f4943g = new C1104t();
            }
            return this.f4943g;
        }

        /* renamed from: j */
        int m6317j() {
            return this.f4937a.size();
        }

        /* renamed from: k */
        public List<AbstractC1086b0> m6318k() {
            return this.f4940d;
        }

        /* renamed from: l */
        AbstractC1086b0 m6319l(long j6, int i6, boolean z5) {
            for (int size = this.f4937a.size() - 1; size >= 0; size--) {
                AbstractC1086b0 abstractC1086b0 = this.f4937a.get(size);
                if (abstractC1086b0.m6079m() == j6 && !abstractC1086b0.m6067N()) {
                    if (i6 == abstractC1086b0.m6080n()) {
                        abstractC1086b0.m6069b(32);
                        if (abstractC1086b0.m6090x() && !RecyclerView.this.f4827m0.m6361e()) {
                            abstractC1086b0.m6061H(2, 14);
                        }
                        return abstractC1086b0;
                    }
                    if (!z5) {
                        this.f4937a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC1086b0.f4873a, false);
                        m6330y(abstractC1086b0.f4873a);
                    }
                }
            }
            int size2 = this.f4939c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC1086b0 abstractC1086b02 = this.f4939c.get(size2);
                if (abstractC1086b02.m6079m() == j6 && !abstractC1086b02.m6086t()) {
                    if (i6 == abstractC1086b02.m6080n()) {
                        if (!z5) {
                            this.f4939c.remove(size2);
                        }
                        return abstractC1086b02;
                    }
                    if (!z5) {
                        m6297A(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: m */
        AbstractC1086b0 m6320m(int i6, boolean z5) {
            View m6504e;
            int size = this.f4937a.size();
            for (int i7 = 0; i7 < size; i7++) {
                AbstractC1086b0 abstractC1086b0 = this.f4937a.get(i7);
                if (!abstractC1086b0.m6067N() && abstractC1086b0.m6081o() == i6 && !abstractC1086b0.m6088v() && (RecyclerView.this.f4827m0.f4968h || !abstractC1086b0.m6090x())) {
                    abstractC1086b0.m6069b(32);
                    return abstractC1086b0;
                }
            }
            if (z5 || (m6504e = RecyclerView.this.f4818i.m6504e(i6)) == null) {
                int size2 = this.f4939c.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    AbstractC1086b0 abstractC1086b02 = this.f4939c.get(i8);
                    if (!abstractC1086b02.m6088v() && abstractC1086b02.m6081o() == i6 && !abstractC1086b02.m6086t()) {
                        if (!z5) {
                            this.f4939c.remove(i8);
                        }
                        return abstractC1086b02;
                    }
                }
                return null;
            }
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(m6504e);
            RecyclerView.this.f4818i.m6516s(m6504e);
            int m6510m = RecyclerView.this.f4818i.m6510m(m6504e);
            if (m6510m != -1) {
                RecyclerView.this.f4818i.m6503d(m6510m);
                m6300D(m6504e);
                m5909g0.m6069b(8224);
                return m5909g0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + m5909g0 + RecyclerView.this.m5950Q());
        }

        /* renamed from: n */
        View m6321n(int i6) {
            return this.f4937a.get(i6).f4873a;
        }

        /* renamed from: o */
        public View m6322o(int i6) {
            return m6323p(i6, false);
        }

        /* renamed from: p */
        View m6323p(int i6, boolean z5) {
            return m6304I(i6, z5, Long.MAX_VALUE).f4873a;
        }

        /* renamed from: s */
        void m6324s() {
            int size = this.f4939c.size();
            for (int i6 = 0; i6 < size; i6++) {
                LayoutParams layoutParams = (LayoutParams) this.f4939c.get(i6).f4873a.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f4860c = true;
                }
            }
        }

        /* renamed from: t */
        void m6325t() {
            int size = this.f4939c.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC1086b0 abstractC1086b0 = this.f4939c.get(i6);
                if (abstractC1086b0 != null) {
                    abstractC1086b0.m6069b(6);
                    abstractC1086b0.m6068a(null);
                }
            }
            Adapter adapter = RecyclerView.this.f4832p;
            if (adapter == null || !adapter.m6021i()) {
                m6331z();
            }
        }

        /* renamed from: u */
        void m6326u(int i6, int i7) {
            int size = this.f4939c.size();
            for (int i8 = 0; i8 < size; i8++) {
                AbstractC1086b0 abstractC1086b0 = this.f4939c.get(i8);
                if (abstractC1086b0 != null && abstractC1086b0.f4875c >= i6) {
                    abstractC1086b0.m6056C(i7, false);
                }
            }
        }

        /* renamed from: v */
        void m6327v(int i6, int i7) {
            int i8;
            int i9;
            int i10;
            int i11;
            if (i6 < i7) {
                i8 = -1;
                i10 = i6;
                i9 = i7;
            } else {
                i8 = 1;
                i9 = i6;
                i10 = i7;
            }
            int size = this.f4939c.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC1086b0 abstractC1086b0 = this.f4939c.get(i12);
                if (abstractC1086b0 != null && (i11 = abstractC1086b0.f4875c) >= i10 && i11 <= i9) {
                    if (i11 == i6) {
                        abstractC1086b0.m6056C(i7 - i6, false);
                    } else {
                        abstractC1086b0.m6056C(i8, false);
                    }
                }
            }
        }

        /* renamed from: w */
        void m6328w(int i6, int i7, boolean z5) {
            int i8 = i6 + i7;
            for (int size = this.f4939c.size() - 1; size >= 0; size--) {
                AbstractC1086b0 abstractC1086b0 = this.f4939c.get(size);
                if (abstractC1086b0 != null) {
                    int i9 = abstractC1086b0.f4875c;
                    if (i9 >= i8) {
                        abstractC1086b0.m6056C(-i7, z5);
                    } else if (i9 >= i6) {
                        abstractC1086b0.m6069b(8);
                        m6297A(size);
                    }
                }
            }
        }

        /* renamed from: x */
        void m6329x(Adapter adapter, Adapter adapter2, boolean z5) {
            m6310c();
            m6316i().m6288h(adapter, adapter2, z5);
        }

        /* renamed from: y */
        void m6330y(View view) {
            AbstractC1086b0 m5909g0 = RecyclerView.m5909g0(view);
            m5909g0.f4886n = null;
            m5909g0.f4887o = false;
            m5909g0.m6072e();
            m6299C(m5909g0);
        }

        /* renamed from: z */
        void m6331z() {
            for (int size = this.f4939c.size() - 1; size >= 0; size--) {
                m6297A(size);
            }
            this.f4939c.clear();
            if (RecyclerView.f4773J0) {
                RecyclerView.this.f4825l0.m6570b();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$v */
    public interface InterfaceC1106v {
        /* renamed from: a */
        void m6332a(AbstractC1086b0 abstractC1086b0);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$w */
    private class C1107w extends AbstractC1093i {
        C1107w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: a */
        public void mo6123a() {
            RecyclerView.this.m5990p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4827m0.f4967g = true;
            recyclerView.m5951Q0(true);
            if (RecyclerView.this.f4816h.m6488p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: c */
        public void mo6125c(int i6, int i7, Object obj) {
            RecyclerView.this.m5990p(null);
            if (RecyclerView.this.f4816h.m6490r(i6, i7, obj)) {
                m6333f();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: d */
        public void mo6126d(int i6, int i7) {
            RecyclerView.this.m5990p(null);
            if (RecyclerView.this.f4816h.m6491s(i6, i7)) {
                m6333f();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: e */
        public void mo6127e(int i6, int i7) {
            RecyclerView.this.m5990p(null);
            if (RecyclerView.this.f4816h.m6492t(i6, i7)) {
                m6333f();
            }
        }

        /* renamed from: f */
        void m6333f() {
            if (RecyclerView.f4772I0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f4848x && recyclerView.f4846w) {
                    C0664b1.m3622m0(recyclerView, recyclerView.f4824l);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f4788F = true;
            recyclerView2.requestLayout();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$x */
    public static abstract class AbstractC1108x {

        /* renamed from: b */
        private RecyclerView f4947b;

        /* renamed from: c */
        private AbstractC1099o f4948c;

        /* renamed from: d */
        private boolean f4949d;

        /* renamed from: e */
        private boolean f4950e;

        /* renamed from: f */
        private View f4951f;

        /* renamed from: h */
        private boolean f4953h;

        /* renamed from: a */
        private int f4946a = -1;

        /* renamed from: g */
        private final a f4952g = new a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$x$a */
        public static class a {

            /* renamed from: a */
            private int f4954a;

            /* renamed from: b */
            private int f4955b;

            /* renamed from: c */
            private int f4956c;

            /* renamed from: d */
            private int f4957d;

            /* renamed from: e */
            private Interpolator f4958e;

            /* renamed from: f */
            private boolean f4959f;

            /* renamed from: g */
            private int f4960g;

            public a(int i6, int i7) {
                this(i6, i7, Integer.MIN_VALUE, null);
            }

            public a(int i6, int i7, int i8, Interpolator interpolator) {
                this.f4957d = -1;
                this.f4959f = false;
                this.f4960g = 0;
                this.f4954a = i6;
                this.f4955b = i7;
                this.f4956c = i8;
                this.f4958e = interpolator;
            }

            /* renamed from: e */
            private void m6352e() {
                if (this.f4958e != null && this.f4956c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f4956c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* renamed from: a */
            boolean m6353a() {
                return this.f4957d >= 0;
            }

            /* renamed from: b */
            public void m6354b(int i6) {
                this.f4957d = i6;
            }

            /* renamed from: c */
            void m6355c(RecyclerView recyclerView) {
                int i6 = this.f4957d;
                if (i6 >= 0) {
                    this.f4957d = -1;
                    recyclerView.m6006w0(i6);
                    this.f4959f = false;
                } else {
                    if (!this.f4959f) {
                        this.f4960g = 0;
                        return;
                    }
                    m6352e();
                    recyclerView.f4821j0.m6051e(this.f4954a, this.f4955b, this.f4956c, this.f4958e);
                    int i7 = this.f4960g + 1;
                    this.f4960g = i7;
                    if (i7 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f4959f = false;
                }
            }

            /* renamed from: d */
            public void m6356d(int i6, int i7, int i8, Interpolator interpolator) {
                this.f4954a = i6;
                this.f4955b = i7;
                this.f4956c = i8;
                this.f4958e = interpolator;
                this.f4959f = true;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$x$b */
        public interface b {
            /* renamed from: a */
            PointF mo5846a(int i6);
        }

        /* renamed from: a */
        public PointF m6334a(int i6) {
            Object m6338e = m6338e();
            if (m6338e instanceof b) {
                return ((b) m6338e).mo5846a(i6);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* renamed from: b */
        public View m6335b(int i6) {
            return this.f4947b.f4834q.mo5833C(i6);
        }

        /* renamed from: c */
        public int m6336c() {
            return this.f4947b.f4834q.m6193J();
        }

        /* renamed from: d */
        public int m6337d(View view) {
            return this.f4947b.m5969e0(view);
        }

        /* renamed from: e */
        public AbstractC1099o m6338e() {
            return this.f4948c;
        }

        /* renamed from: f */
        public int m6339f() {
            return this.f4946a;
        }

        /* renamed from: g */
        public boolean m6340g() {
            return this.f4949d;
        }

        /* renamed from: h */
        public boolean m6341h() {
            return this.f4950e;
        }

        /* renamed from: i */
        protected void m6342i(PointF pointF) {
            float f6 = pointF.x;
            float f7 = pointF.y;
            float sqrt = (float) Math.sqrt((f6 * f6) + (f7 * f7));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: j */
        void m6343j(int i6, int i7) {
            PointF m6334a;
            RecyclerView recyclerView = this.f4947b;
            if (this.f4946a == -1 || recyclerView == null) {
                m6351r();
            }
            if (this.f4949d && this.f4951f == null && this.f4948c != null && (m6334a = m6334a(this.f4946a)) != null) {
                float f6 = m6334a.x;
                if (f6 != 0.0f || m6334a.y != 0.0f) {
                    recyclerView.m5974h1((int) Math.signum(f6), (int) Math.signum(m6334a.y), null);
                }
            }
            this.f4949d = false;
            View view = this.f4951f;
            if (view != null) {
                if (m6337d(view) == this.f4946a) {
                    mo6348o(this.f4951f, recyclerView.f4827m0, this.f4952g);
                    this.f4952g.m6355c(recyclerView);
                    m6351r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f4951f = null;
                }
            }
            if (this.f4950e) {
                mo6345l(i6, i7, recyclerView.f4827m0, this.f4952g);
                boolean m6353a = this.f4952g.m6353a();
                this.f4952g.m6355c(recyclerView);
                if (m6353a && this.f4950e) {
                    this.f4949d = true;
                    recyclerView.f4821j0.m6050d();
                }
            }
        }

        /* renamed from: k */
        protected void m6344k(View view) {
            if (m6337d(view) == m6339f()) {
                this.f4951f = view;
            }
        }

        /* renamed from: l */
        protected abstract void mo6345l(int i6, int i7, C1109y c1109y, a aVar);

        /* renamed from: m */
        protected abstract void mo6346m();

        /* renamed from: n */
        protected abstract void mo6347n();

        /* renamed from: o */
        protected abstract void mo6348o(View view, C1109y c1109y, a aVar);

        /* renamed from: p */
        public void m6349p(int i6) {
            this.f4946a = i6;
        }

        /* renamed from: q */
        void m6350q(RecyclerView recyclerView, AbstractC1099o abstractC1099o) {
            recyclerView.f4821j0.m6052f();
            if (this.f4953h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f4947b = recyclerView;
            this.f4948c = abstractC1099o;
            int i6 = this.f4946a;
            if (i6 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f4827m0.f4961a = i6;
            this.f4950e = true;
            this.f4949d = true;
            this.f4951f = m6335b(m6339f());
            mo6346m();
            this.f4947b.f4821j0.m6050d();
            this.f4953h = true;
        }

        /* renamed from: r */
        protected final void m6351r() {
            if (this.f4950e) {
                this.f4950e = false;
                mo6347n();
                this.f4947b.f4827m0.f4961a = -1;
                this.f4951f = null;
                this.f4946a = -1;
                this.f4949d = false;
                this.f4948c.m6229f1(this);
                this.f4948c = null;
                this.f4947b = null;
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$y */
    public static class C1109y {

        /* renamed from: b */
        private SparseArray<Object> f4962b;

        /* renamed from: m */
        int f4973m;

        /* renamed from: n */
        long f4974n;

        /* renamed from: o */
        int f4975o;

        /* renamed from: p */
        int f4976p;

        /* renamed from: q */
        int f4977q;

        /* renamed from: a */
        int f4961a = -1;

        /* renamed from: c */
        int f4963c = 0;

        /* renamed from: d */
        int f4964d = 0;

        /* renamed from: e */
        int f4965e = 1;

        /* renamed from: f */
        int f4966f = 0;

        /* renamed from: g */
        boolean f4967g = false;

        /* renamed from: h */
        boolean f4968h = false;

        /* renamed from: i */
        boolean f4969i = false;

        /* renamed from: j */
        boolean f4970j = false;

        /* renamed from: k */
        boolean f4971k = false;

        /* renamed from: l */
        boolean f4972l = false;

        /* renamed from: a */
        void m6357a(int i6) {
            if ((this.f4965e & i6) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i6) + " but it is " + Integer.toBinaryString(this.f4965e));
        }

        /* renamed from: b */
        public int m6358b() {
            return this.f4968h ? this.f4963c - this.f4964d : this.f4966f;
        }

        /* renamed from: c */
        public int m6359c() {
            return this.f4961a;
        }

        /* renamed from: d */
        public boolean m6360d() {
            return this.f4961a != -1;
        }

        /* renamed from: e */
        public boolean m6361e() {
            return this.f4968h;
        }

        /* renamed from: f */
        void m6362f(Adapter adapter) {
            this.f4965e = 1;
            this.f4966f = adapter.mo6017e();
            this.f4968h = false;
            this.f4969i = false;
            this.f4970j = false;
        }

        /* renamed from: g */
        public boolean m6363g() {
            return this.f4972l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f4961a + ", mData=" + this.f4962b + ", mItemCount=" + this.f4966f + ", mIsMeasuring=" + this.f4970j + ", mPreviousLayoutItemCount=" + this.f4963c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f4964d + ", mStructureChanged=" + this.f4967g + ", mInPreLayout=" + this.f4968h + ", mRunSimpleAnimations=" + this.f4971k + ", mRunPredictiveAnimations=" + this.f4972l + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$z */
    public static abstract class AbstractC1110z {
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f4770G0 = false;
        f4771H0 = i6 >= 23;
        f4772I0 = true;
        f4773J0 = true;
        f4774K0 = false;
        f4775L0 = false;
        Class<?> cls = Integer.TYPE;
        f4776M0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f4777N0 = new InterpolatorC1087c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3254a.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f4808c = new C1107w();
        this.f4812f = new C1105u();
        this.f4820j = new C1131p();
        this.f4824l = new RunnableC1083a();
        this.f4826m = new Rect();
        this.f4828n = new Rect();
        this.f4830o = new RectF();
        this.f4838s = new ArrayList();
        this.f4840t = new ArrayList<>();
        this.f4842u = new ArrayList<>();
        this.f4778A = 0;
        this.f4791I = false;
        this.f4792J = false;
        this.f4793K = 0;
        this.f4794L = 0;
        this.f4795M = new C1095k();
        this.f4800R = new C1118c();
        this.f4801S = 0;
        this.f4802T = -1;
        this.f4815g0 = Float.MIN_VALUE;
        this.f4817h0 = Float.MIN_VALUE;
        this.f4819i0 = true;
        this.f4821j0 = new RunnableC1084a0();
        this.f4825l0 = f4773J0 ? new RunnableC1120e.b() : null;
        this.f4827m0 = new C1109y();
        this.f4833p0 = false;
        this.f4835q0 = false;
        this.f4837r0 = new C1097m();
        this.f4839s0 = false;
        this.f4843u0 = new int[2];
        this.f4847w0 = new int[2];
        this.f4849x0 = new int[2];
        this.f4851y0 = new int[2];
        this.f4853z0 = new ArrayList();
        this.f4779A0 = new RunnableC1085b();
        this.f4783C0 = 0;
        this.f4785D0 = 0;
        this.f4787E0 = new C1088d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4809c0 = viewConfiguration.getScaledTouchSlop();
        this.f4815g0 = C0780w2.m4091b(viewConfiguration, context);
        this.f4817h0 = C0780w2.m4093d(viewConfiguration, context);
        this.f4811e0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4813f0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f4800R.m6152x(this.f4837r0);
        m5988o0();
        m5918q0();
        m5917p0();
        if (C0664b1.m3553C(this) == 0) {
            C0664b1.m3560F0(this, 1);
        }
        this.f4789G = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C1126k(this));
        int[] iArr = C3256c.RecyclerView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, obtainStyledAttributes, i6, 0);
        String string = obtainStyledAttributes.getString(C3256c.RecyclerView_layoutManager);
        if (obtainStyledAttributes.getInt(C3256c.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f4822k = obtainStyledAttributes.getBoolean(C3256c.RecyclerView_android_clipToPadding, true);
        boolean z5 = obtainStyledAttributes.getBoolean(C3256c.RecyclerView_fastScrollEnabled, false);
        this.f4850y = z5;
        if (z5) {
            m5994r0((StateListDrawable) obtainStyledAttributes.getDrawable(C3256c.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes.getDrawable(C3256c.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes.getDrawable(C3256c.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes.getDrawable(C3256c.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        obtainStyledAttributes.recycle();
        m5922w(context, string, attributeSet, i6, 0);
        int[] iArr2 = f4769F0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i6, 0);
        C0664b1.m3634s0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i6, 0);
        boolean z6 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z6);
    }

    /* renamed from: B */
    private void m5885B() {
        int i6 = this.f4786E;
        this.f4786E = 0;
        if (i6 == 0 || !m5999t0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(2048);
        C0631b.m3398b(obtain, i6);
        sendAccessibilityEventUnchecked(obtain);
    }

    /* renamed from: D */
    private void m5886D() {
        this.f4827m0.m6357a(1);
        m5952R(this.f4827m0);
        this.f4827m0.f4970j = false;
        m5995r1();
        this.f4820j.m6666f();
        m5937H0();
        m5892P0();
        m5906e1();
        C1109y c1109y = this.f4827m0;
        c1109y.f4969i = c1109y.f4971k && this.f4835q0;
        this.f4835q0 = false;
        this.f4833p0 = false;
        c1109y.f4968h = c1109y.f4972l;
        c1109y.f4966f = this.f4832p.mo6017e();
        m5897V(this.f4843u0);
        if (this.f4827m0.f4971k) {
            int m6506g = this.f4818i.m6506g();
            for (int i6 = 0; i6 < m6506g; i6++) {
                AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6505f(i6));
                if (!m5909g0.m6065L() && (!m5909g0.m6088v() || this.f4832p.m6021i())) {
                    this.f4820j.m6665e(m5909g0, this.f4800R.m6148t(this.f4827m0, m5909g0, AbstractC1096l.m6129e(m5909g0), m5909g0.m6083q()));
                    if (this.f4827m0.f4969i && m5909g0.m6054A() && !m5909g0.m6090x() && !m5909g0.m6065L() && !m5909g0.m6088v()) {
                        this.f4820j.m6663c(m5968d0(m5909g0), m5909g0);
                    }
                }
            }
        }
        if (this.f4827m0.f4972l) {
            m5971f1();
            C1109y c1109y2 = this.f4827m0;
            boolean z5 = c1109y2.f4967g;
            c1109y2.f4967g = false;
            this.f4834q.mo5784X0(this.f4812f, c1109y2);
            this.f4827m0.f4967g = z5;
            for (int i7 = 0; i7 < this.f4818i.m6506g(); i7++) {
                AbstractC1086b0 m5909g02 = m5909g0(this.f4818i.m6505f(i7));
                if (!m5909g02.m6065L() && !this.f4820j.m6669i(m5909g02)) {
                    int m6129e = AbstractC1096l.m6129e(m5909g02);
                    boolean m6084r = m5909g02.m6084r(8192);
                    if (!m6084r) {
                        m6129e |= 4096;
                    }
                    AbstractC1096l.c m6148t = this.f4800R.m6148t(this.f4827m0, m5909g02, m6129e, m5909g02.m6083q());
                    if (m6084r) {
                        m5954S0(m5909g02, m6148t);
                    } else {
                        this.f4820j.m6661a(m5909g02, m6148t);
                    }
                }
            }
        }
        m5998t();
        m5939I0();
        m6000t1(false);
        this.f4827m0.f4965e = 2;
    }

    /* renamed from: E */
    private void m5887E() {
        m5995r1();
        m5937H0();
        this.f4827m0.m6357a(6);
        this.f4816h.m6483j();
        this.f4827m0.f4966f = this.f4832p.mo6017e();
        this.f4827m0.f4964d = 0;
        if (this.f4814g != null && this.f4832p.m6014b()) {
            Parcelable parcelable = this.f4814g.f4862g;
            if (parcelable != null) {
                this.f4834q.mo5849c1(parcelable);
            }
            this.f4814g = null;
        }
        C1109y c1109y = this.f4827m0;
        c1109y.f4968h = false;
        this.f4834q.mo5784X0(this.f4812f, c1109y);
        C1109y c1109y2 = this.f4827m0;
        c1109y2.f4967g = false;
        c1109y2.f4971k = c1109y2.f4971k && this.f4800R != null;
        c1109y2.f4965e = 4;
        m5939I0();
        m6000t1(false);
    }

    /* renamed from: F */
    private void m5888F() {
        this.f4827m0.m6357a(4);
        m5995r1();
        m5937H0();
        C1109y c1109y = this.f4827m0;
        c1109y.f4965e = 1;
        if (c1109y.f4971k) {
            for (int m6506g = this.f4818i.m6506g() - 1; m6506g >= 0; m6506g--) {
                AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6505f(m6506g));
                if (!m5909g0.m6065L()) {
                    long m5968d0 = m5968d0(m5909g0);
                    AbstractC1096l.c m6147s = this.f4800R.m6147s(this.f4827m0, m5909g0);
                    AbstractC1086b0 m6667g = this.f4820j.m6667g(m5968d0);
                    if (m6667g != null && !m6667g.m6065L()) {
                        boolean m6668h = this.f4820j.m6668h(m6667g);
                        boolean m6668h2 = this.f4820j.m6668h(m5909g0);
                        if (!m6668h || m6667g != m5909g0) {
                            AbstractC1096l.c m6673n = this.f4820j.m6673n(m6667g);
                            this.f4820j.m6664d(m5909g0, m6147s);
                            AbstractC1096l.c m6672m = this.f4820j.m6672m(m5909g0);
                            if (m6673n == null) {
                                m5914l0(m5968d0, m5909g0, m6667g);
                            } else {
                                m5915n(m6667g, m5909g0, m6673n, m6672m, m6668h, m6668h2);
                            }
                        }
                    }
                    this.f4820j.m6664d(m5909g0, m6147s);
                }
            }
            this.f4820j.m6674o(this.f4787E0);
        }
        this.f4834q.m6242l1(this.f4812f);
        C1109y c1109y2 = this.f4827m0;
        c1109y2.f4963c = c1109y2.f4966f;
        this.f4791I = false;
        this.f4792J = false;
        c1109y2.f4971k = false;
        c1109y2.f4972l = false;
        this.f4834q.f4914h = false;
        ArrayList<AbstractC1086b0> arrayList = this.f4812f.f4938b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o.f4920n) {
            abstractC1099o.f4919m = 0;
            abstractC1099o.f4920n = false;
            this.f4812f.m6306K();
        }
        this.f4834q.mo5785Y0(this.f4827m0);
        m5939I0();
        m6000t1(false);
        this.f4820j.m6666f();
        int[] iArr = this.f4843u0;
        if (m5924y(iArr[0], iArr[1])) {
            m5940J(0, 0);
        }
        m5894T0();
        m5902c1();
    }

    /* renamed from: K0 */
    private void m5889K0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4802T) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.f4802T = motionEvent.getPointerId(i6);
            int x5 = (int) (motionEvent.getX(i6) + 0.5f);
            this.f4806a0 = x5;
            this.f4804V = x5;
            int y5 = (int) (motionEvent.getY(i6) + 0.5f);
            this.f4807b0 = y5;
            this.f4805W = y5;
        }
    }

    /* renamed from: L */
    private boolean m5890L(MotionEvent motionEvent) {
        InterfaceC1102r interfaceC1102r = this.f4844v;
        if (interfaceC1102r == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m5895U(motionEvent);
        }
        interfaceC1102r.mo6277b(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f4844v = null;
        }
        return true;
    }

    /* renamed from: O0 */
    private boolean m5891O0() {
        return this.f4800R != null && this.f4834q.mo5773L1();
    }

    /* renamed from: P0 */
    private void m5892P0() {
        boolean z5;
        if (this.f4791I) {
            this.f4816h.m6495x();
            if (this.f4792J) {
                this.f4834q.mo5778S0(this);
            }
        }
        if (m5891O0()) {
            this.f4816h.m6493v();
        } else {
            this.f4816h.m6483j();
        }
        boolean z6 = false;
        boolean z7 = this.f4833p0 || this.f4835q0;
        this.f4827m0.f4971k = this.f4852z && this.f4800R != null && ((z5 = this.f4791I) || z7 || this.f4834q.f4914h) && (!z5 || this.f4832p.m6021i());
        C1109y c1109y = this.f4827m0;
        if (c1109y.f4971k && z7 && !this.f4791I && m5891O0()) {
            z6 = true;
        }
        c1109y.f4972l = z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    /* renamed from: R0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m5893R0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.m5946N()
            android.widget.EdgeEffect r3 = r6.f4796N
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
        L1c:
            androidx.core.widget.C0815h.m4235c(r3, r4, r9)
            r9 = 1
            goto L39
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L38
            r6.m5948O()
            android.widget.EdgeEffect r3 = r6.f4798P
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            goto L1c
        L38:
            r9 = 0
        L39:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L53
            r6.m5949P()
            android.widget.EdgeEffect r9 = r6.f4797O
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.C0815h.m4235c(r9, r0, r7)
            goto L6f
        L53:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L6e
            r6.m5944M()
            android.widget.EdgeEffect r9 = r6.f4799Q
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.C0815h.m4235c(r9, r3, r0)
            goto L6f
        L6e:
            r1 = r9
        L6f:
            if (r1 != 0) goto L79
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L79
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7c
        L79:
            androidx.core.view.C0664b1.m3620l0(r6)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m5893R0(float, float, float, float):void");
    }

    /* renamed from: T0 */
    private void m5894T0() {
        View findViewById;
        if (!this.f4819i0 || this.f4832p == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f4775L0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f4818i.m6511n(focusedChild)) {
                    return;
                }
            } else if (this.f4818i.m6506g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        AbstractC1086b0 m5961Z = (this.f4827m0.f4974n == -1 || !this.f4832p.m6021i()) ? null : m5961Z(this.f4827m0.f4974n);
        if (m5961Z != null && !this.f4818i.m6511n(m5961Z.f4873a) && m5961Z.f4873a.hasFocusable()) {
            view = m5961Z.f4873a;
        } else if (this.f4818i.m6506g() > 0) {
            view = m5899X();
        }
        if (view != null) {
            int i6 = this.f4827m0.f4975o;
            if (i6 != -1 && (findViewById = view.findViewById(i6)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    /* renamed from: U */
    private boolean m5895U(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f4842u.size();
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC1102r interfaceC1102r = this.f4842u.get(i6);
            if (interfaceC1102r.mo6276a(this, motionEvent) && action != 3) {
                this.f4844v = interfaceC1102r;
                return true;
            }
        }
        return false;
    }

    /* renamed from: U0 */
    private void m5896U0() {
        boolean z5;
        EdgeEffect edgeEffect = this.f4796N;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = this.f4796N.isFinished();
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = this.f4797O;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 |= this.f4797O.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f4798P;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 |= this.f4798P.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f4799Q;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z5 |= this.f4799Q.isFinished();
        }
        if (z5) {
            C0664b1.m3620l0(this);
        }
    }

    /* renamed from: V */
    private void m5897V(int[] iArr) {
        int m6506g = this.f4818i.m6506g();
        if (m6506g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MIN_VALUE;
        for (int i8 = 0; i8 < m6506g; i8++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6505f(i8));
            if (!m5909g0.m6065L()) {
                int m6081o = m5909g0.m6081o();
                if (m6081o < i6) {
                    i6 = m6081o;
                }
                if (m6081o > i7) {
                    i7 = m6081o;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    /* renamed from: W */
    static RecyclerView m5898W(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            RecyclerView m5898W = m5898W(viewGroup.getChildAt(i6));
            if (m5898W != null) {
                return m5898W;
            }
        }
        return null;
    }

    /* renamed from: X */
    private View m5899X() {
        AbstractC1086b0 m5959Y;
        C1109y c1109y = this.f4827m0;
        int i6 = c1109y.f4973m;
        if (i6 == -1) {
            i6 = 0;
        }
        int m6358b = c1109y.m6358b();
        for (int i7 = i6; i7 < m6358b; i7++) {
            AbstractC1086b0 m5959Y2 = m5959Y(i7);
            if (m5959Y2 == null) {
                break;
            }
            if (m5959Y2.f4873a.hasFocusable()) {
                return m5959Y2.f4873a;
            }
        }
        int min = Math.min(m6358b, i6);
        do {
            min--;
            if (min < 0 || (m5959Y = m5959Y(min)) == null) {
                return null;
            }
        } while (!m5959Y.f4873a.hasFocusable());
        return m5959Y.f4873a;
    }

    /* renamed from: b1 */
    private void m5900b1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f4826m.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f4860c) {
                Rect rect = layoutParams2.f4859b;
                Rect rect2 = this.f4826m;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f4826m);
            offsetRectIntoDescendantCoords(view, this.f4826m);
        }
        this.f4834q.mo6255s1(this, view, this.f4826m, !this.f4852z, view2 == null);
    }

    /* renamed from: c1 */
    private void m5902c1() {
        C1109y c1109y = this.f4827m0;
        c1109y.f4974n = -1L;
        c1109y.f4973m = -1;
        c1109y.f4975o = -1;
    }

    /* renamed from: d1 */
    private void m5904d1() {
        VelocityTracker velocityTracker = this.f4803U;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m6003u1(0);
        m5896U0();
    }

    /* renamed from: e1 */
    private void m5906e1() {
        View focusedChild = (this.f4819i0 && hasFocus() && this.f4832p != null) ? getFocusedChild() : null;
        AbstractC1086b0 m5955T = focusedChild != null ? m5955T(focusedChild) : null;
        if (m5955T == null) {
            m5902c1();
            return;
        }
        this.f4827m0.f4974n = this.f4832p.m6021i() ? m5955T.m6079m() : -1L;
        this.f4827m0.f4973m = this.f4791I ? -1 : m5955T.m6090x() ? m5955T.f4876d : m5955T.m6076j();
        this.f4827m0.f4975o = m5911i0(m5955T.f4873a);
    }

    /* renamed from: g */
    private void m5908g(AbstractC1086b0 abstractC1086b0) {
        View view = abstractC1086b0.f4873a;
        boolean z5 = view.getParent() == this;
        this.f4812f.m6305J(m5970f0(view));
        if (abstractC1086b0.m6092z()) {
            this.f4818i.m6502c(view, -1, view.getLayoutParams(), true);
            return;
        }
        C1117b c1117b = this.f4818i;
        if (z5) {
            c1117b.m6509k(view);
        } else {
            c1117b.m6501b(view, true);
        }
    }

    /* renamed from: g0 */
    static AbstractC1086b0 m5909g0(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f4858a;
    }

    private C0738o0 getScrollingChildHelper() {
        if (this.f4845v0 == null) {
            this.f4845v0 = new C0738o0(this);
        }
        return this.f4845v0;
    }

    /* renamed from: h0 */
    static void m5910h0(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f4859b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    /* renamed from: i0 */
    private int m5911i0(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    break;
                }
            }
        }
        return id;
    }

    /* renamed from: j0 */
    private String m5912j0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* renamed from: j1 */
    private void m5913j1(Adapter adapter, boolean z5, boolean z6) {
        Adapter adapter2 = this.f4832p;
        if (adapter2 != null) {
            adapter2.m6012A(this.f4808c);
            this.f4832p.m6032t(this);
        }
        if (!z5 || z6) {
            m5956V0();
        }
        this.f4816h.m6495x();
        Adapter adapter3 = this.f4832p;
        this.f4832p = adapter;
        if (adapter != null) {
            adapter.m6037y(this.f4808c);
            adapter.m6028p(this);
        }
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.mo6183E0(adapter3, this.f4832p);
        }
        this.f4812f.m6329x(adapter3, this.f4832p, z5);
        this.f4827m0.f4967g = true;
    }

    /* renamed from: l0 */
    private void m5914l0(long j6, AbstractC1086b0 abstractC1086b0, AbstractC1086b0 abstractC1086b02) {
        int m6506g = this.f4818i.m6506g();
        for (int i6 = 0; i6 < m6506g; i6++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6505f(i6));
            if (m5909g0 != abstractC1086b0 && m5968d0(m5909g0) == j6) {
                Adapter adapter = this.f4832p;
                if (adapter == null || !adapter.m6021i()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + m5909g0 + " \n View Holder 2:" + abstractC1086b0 + m5950Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + m5909g0 + " \n View Holder 2:" + abstractC1086b0 + m5950Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC1086b02 + " cannot be found but it is necessary for " + abstractC1086b0 + m5950Q());
    }

    /* renamed from: n */
    private void m5915n(AbstractC1086b0 abstractC1086b0, AbstractC1086b0 abstractC1086b02, AbstractC1096l.c cVar, AbstractC1096l.c cVar2, boolean z5, boolean z6) {
        abstractC1086b0.m6062I(false);
        if (z5) {
            m5908g(abstractC1086b0);
        }
        if (abstractC1086b0 != abstractC1086b02) {
            if (z6) {
                m5908g(abstractC1086b02);
            }
            abstractC1086b0.f4880h = abstractC1086b02;
            m5908g(abstractC1086b0);
            this.f4812f.m6305J(abstractC1086b0);
            abstractC1086b02.m6062I(false);
            abstractC1086b02.f4881i = abstractC1086b0;
        }
        if (this.f4800R.mo6131b(abstractC1086b0, abstractC1086b02, cVar, cVar2)) {
            m5947N0();
        }
    }

    /* renamed from: n0 */
    private boolean m5916n0() {
        int m6506g = this.f4818i.m6506g();
        for (int i6 = 0; i6 < m6506g; i6++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6505f(i6));
            if (m5909g0 != null && !m5909g0.m6065L() && m5909g0.m6054A()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: p0 */
    private void m5917p0() {
        if (C0664b1.m3555D(this) == 0) {
            C0664b1.m3562G0(this, 8);
        }
    }

    /* renamed from: q0 */
    private void m5918q0() {
        this.f4818i = new C1117b(new C1089e());
    }

    /* renamed from: r */
    private void m5919r() {
        m5904d1();
        setScrollState(0);
    }

    /* renamed from: s */
    static void m5920s(AbstractC1086b0 abstractC1086b0) {
        WeakReference<RecyclerView> weakReference = abstractC1086b0.f4874b;
        if (weakReference != null) {
            Object obj = weakReference.get();
            while (true) {
                for (View view = (View) obj; view != null; view = null) {
                    if (view == abstractC1086b0.f4873a) {
                        return;
                    }
                    obj = view.getParent();
                    if (obj instanceof View) {
                        break;
                    }
                }
                abstractC1086b0.f4874b = null;
                return;
            }
        }
    }

    /* renamed from: v0 */
    private boolean m5921v0(View view, View view2, int i6) {
        int i7;
        if (view2 == null || view2 == this || view2 == view || m5953S(view2) == null) {
            return false;
        }
        if (view == null || m5953S(view) == null) {
            return true;
        }
        this.f4826m.set(0, 0, view.getWidth(), view.getHeight());
        this.f4828n.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f4826m);
        offsetDescendantRectToMyCoords(view2, this.f4828n);
        char c6 = 65535;
        int i8 = this.f4834q.m6214Z() == 1 ? -1 : 1;
        Rect rect = this.f4826m;
        int i9 = rect.left;
        Rect rect2 = this.f4828n;
        int i10 = rect2.left;
        if ((i9 < i10 || rect.right <= i10) && rect.right < rect2.right) {
            i7 = 1;
        } else {
            int i11 = rect.right;
            int i12 = rect2.right;
            i7 = ((i11 > i12 || i9 >= i12) && i9 > i10) ? -1 : 0;
        }
        int i13 = rect.top;
        int i14 = rect2.top;
        if ((i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom) {
            c6 = 1;
        } else {
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if ((i15 <= i16 && i13 < i16) || i13 <= i14) {
                c6 = 0;
            }
        }
        if (i6 == 1) {
            return c6 < 0 || (c6 == 0 && i7 * i8 < 0);
        }
        if (i6 == 2) {
            return c6 > 0 || (c6 == 0 && i7 * i8 > 0);
        }
        if (i6 == 17) {
            return i7 < 0;
        }
        if (i6 == 33) {
            return c6 < 0;
        }
        if (i6 == 66) {
            return i7 > 0;
        }
        if (i6 == 130) {
            return c6 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i6 + m5950Q());
    }

    /* renamed from: w */
    private void m5922w(Context context, String str, AttributeSet attributeSet, int i6, int i7) {
        Constructor constructor;
        Object[] objArr;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String m5912j0 = m5912j0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(m5912j0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1099o.class);
                try {
                    constructor = asSubclass.getConstructor(f4776M0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i6), Integer.valueOf(i7)};
                } catch (NoSuchMethodException e6) {
                    try {
                        constructor = asSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e7) {
                        e7.initCause(e6);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + m5912j0, e7);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC1099o) constructor.newInstance(objArr));
            } catch (ClassCastException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + m5912j0, e8);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + m5912j0, e9);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + m5912j0, e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m5912j0, e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + m5912j0, e12);
            }
        }
    }

    /* renamed from: w1 */
    private void m5923w1() {
        this.f4821j0.m6052f();
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.m6195K1();
        }
    }

    /* renamed from: y */
    private boolean m5924y(int i6, int i7) {
        m5897V(this.f4843u0);
        int[] iArr = this.f4843u0;
        return (iArr[0] == i6 && iArr[1] == i7) ? false : true;
    }

    /* renamed from: z0 */
    private void m5925z0(int i6, int i7, MotionEvent motionEvent, int i8) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f4782C) {
            return;
        }
        int[] iArr = this.f4851y0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean mo5853k = abstractC1099o.mo5853k();
        boolean mo5855l = this.f4834q.mo5855l();
        m5997s1(mo5855l ? (mo5853k ? 1 : 0) | 2 : mo5853k ? 1 : 0, i8);
        if (m5934G(mo5853k ? i6 : 0, mo5855l ? i7 : 0, this.f4851y0, this.f4847w0, i8)) {
            int[] iArr2 = this.f4851y0;
            i6 -= iArr2[0];
            i7 -= iArr2[1];
        }
        m5972g1(mo5853k ? i6 : 0, mo5855l ? i7 : 0, motionEvent, i8);
        RunnableC1120e runnableC1120e = this.f4823k0;
        if (runnableC1120e != null && (i6 != 0 || i7 != 0)) {
            runnableC1120e.m6566f(this, i6, i7);
        }
        m6003u1(i8);
    }

    /* renamed from: A */
    void m5926A(View view) {
        AbstractC1086b0 m5909g0 = m5909g0(view);
        m5935G0(view);
        Adapter adapter = this.f4832p;
        if (adapter != null && m5909g0 != null) {
            adapter.m6035w(m5909g0);
        }
        List<InterfaceC1100p> list = this.f4790H;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4790H.get(size).mo6274b(view);
            }
        }
    }

    /* renamed from: A0 */
    public void m5927A0(int i6) {
        int m6506g = this.f4818i.m6506g();
        for (int i7 = 0; i7 < m6506g; i7++) {
            this.f4818i.m6505f(i7).offsetLeftAndRight(i6);
        }
    }

    /* renamed from: B0 */
    public void m5928B0(int i6) {
        int m6506g = this.f4818i.m6506g();
        for (int i7 = 0; i7 < m6506g; i7++) {
            this.f4818i.m6505f(i7).offsetTopAndBottom(i6);
        }
    }

    /* renamed from: C */
    void m5929C() {
        if (this.f4832p == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f4834q == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f4827m0.f4970j = false;
        boolean z5 = this.f4781B0 && !(this.f4783C0 == getWidth() && this.f4785D0 == getHeight());
        this.f4783C0 = 0;
        this.f4785D0 = 0;
        this.f4781B0 = false;
        if (this.f4827m0.f4965e == 1) {
            m5886D();
        } else if (!this.f4816h.m6489q() && !z5 && this.f4834q.m6247o0() == getWidth() && this.f4834q.m6211W() == getHeight()) {
            this.f4834q.m6266z1(this);
            m5888F();
        }
        this.f4834q.m6266z1(this);
        m5887E();
        m5888F();
    }

    /* renamed from: C0 */
    void m5930C0(int i6, int i7) {
        int m6508j = this.f4818i.m6508j();
        for (int i8 = 0; i8 < m6508j; i8++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i8));
            if (m5909g0 != null && !m5909g0.m6065L() && m5909g0.f4875c >= i6) {
                m5909g0.m6056C(i7, false);
                this.f4827m0.f4967g = true;
            }
        }
        this.f4812f.m6326u(i6, i7);
        requestLayout();
    }

    /* renamed from: D0 */
    void m5931D0(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int m6508j = this.f4818i.m6508j();
        if (i6 < i7) {
            i10 = -1;
            i9 = i6;
            i8 = i7;
        } else {
            i8 = i6;
            i9 = i7;
            i10 = 1;
        }
        for (int i12 = 0; i12 < m6508j; i12++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i12));
            if (m5909g0 != null && (i11 = m5909g0.f4875c) >= i9 && i11 <= i8) {
                if (i11 == i6) {
                    m5909g0.m6056C(i7 - i6, false);
                } else {
                    m5909g0.m6056C(i10, false);
                }
                this.f4827m0.f4967g = true;
            }
        }
        this.f4812f.m6327v(i6, i7);
        requestLayout();
    }

    /* renamed from: E0 */
    void m5932E0(int i6, int i7, boolean z5) {
        int i8 = i6 + i7;
        int m6508j = this.f4818i.m6508j();
        for (int i9 = 0; i9 < m6508j; i9++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i9));
            if (m5909g0 != null && !m5909g0.m6065L()) {
                int i10 = m5909g0.f4875c;
                if (i10 >= i8) {
                    m5909g0.m6056C(-i7, z5);
                } else if (i10 >= i6) {
                    m5909g0.m6075i(i6 - 1, -i7, z5);
                }
                this.f4827m0.f4967g = true;
            }
        }
        this.f4812f.m6328w(i6, i7, z5);
        requestLayout();
    }

    /* renamed from: F0 */
    public void m5933F0(View view) {
    }

    /* renamed from: G */
    public boolean m5934G(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return getScrollingChildHelper().m4002d(i6, i7, iArr, iArr2, i8);
    }

    /* renamed from: G0 */
    public void m5935G0(View view) {
    }

    /* renamed from: H */
    public final void m5936H(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        getScrollingChildHelper().m4003e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    /* renamed from: H0 */
    void m5937H0() {
        this.f4793K++;
    }

    /* renamed from: I */
    void m5938I(int i6) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.mo6227e1(i6);
        }
        m5943L0(i6);
        AbstractC1103s abstractC1103s = this.f4829n0;
        if (abstractC1103s != null) {
            abstractC1103s.mo6279a(this, i6);
        }
        List<AbstractC1103s> list = this.f4831o0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4831o0.get(size).mo6279a(this, i6);
            }
        }
    }

    /* renamed from: I0 */
    void m5939I0() {
        m5941J0(true);
    }

    /* renamed from: J */
    void m5940J(int i6, int i7) {
        this.f4794L++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i6, scrollY - i7);
        m5945M0(i6, i7);
        AbstractC1103s abstractC1103s = this.f4829n0;
        if (abstractC1103s != null) {
            abstractC1103s.mo6280b(this, i6, i7);
        }
        List<AbstractC1103s> list = this.f4831o0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4831o0.get(size).mo6280b(this, i6, i7);
            }
        }
        this.f4794L--;
    }

    /* renamed from: J0 */
    void m5941J0(boolean z5) {
        int i6 = this.f4793K - 1;
        this.f4793K = i6;
        if (i6 < 1) {
            this.f4793K = 0;
            if (z5) {
                m5885B();
                m5942K();
            }
        }
    }

    /* renamed from: K */
    void m5942K() {
        int i6;
        for (int size = this.f4853z0.size() - 1; size >= 0; size--) {
            AbstractC1086b0 abstractC1086b0 = this.f4853z0.get(size);
            if (abstractC1086b0.f4873a.getParent() == this && !abstractC1086b0.m6065L() && (i6 = abstractC1086b0.f4889q) != -1) {
                C0664b1.m3560F0(abstractC1086b0.f4873a, i6);
                abstractC1086b0.f4889q = -1;
            }
        }
        this.f4853z0.clear();
    }

    /* renamed from: L0 */
    public void m5943L0(int i6) {
    }

    /* renamed from: M */
    void m5944M() {
        int measuredWidth;
        int measuredHeight;
        if (this.f4799Q != null) {
            return;
        }
        EdgeEffect m6128a = this.f4795M.m6128a(this, 3);
        this.f4799Q = m6128a;
        if (this.f4822k) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        m6128a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: M0 */
    public void m5945M0(int i6, int i7) {
    }

    /* renamed from: N */
    void m5946N() {
        int measuredHeight;
        int measuredWidth;
        if (this.f4796N != null) {
            return;
        }
        EdgeEffect m6128a = this.f4795M.m6128a(this, 0);
        this.f4796N = m6128a;
        if (this.f4822k) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        m6128a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: N0 */
    void m5947N0() {
        if (this.f4839s0 || !this.f4846w) {
            return;
        }
        C0664b1.m3622m0(this, this.f4779A0);
        this.f4839s0 = true;
    }

    /* renamed from: O */
    void m5948O() {
        int measuredHeight;
        int measuredWidth;
        if (this.f4798P != null) {
            return;
        }
        EdgeEffect m6128a = this.f4795M.m6128a(this, 2);
        this.f4798P = m6128a;
        if (this.f4822k) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        m6128a.setSize(measuredHeight, measuredWidth);
    }

    /* renamed from: P */
    void m5949P() {
        int measuredWidth;
        int measuredHeight;
        if (this.f4797O != null) {
            return;
        }
        EdgeEffect m6128a = this.f4795M.m6128a(this, 1);
        this.f4797O = m6128a;
        if (this.f4822k) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        m6128a.setSize(measuredWidth, measuredHeight);
    }

    /* renamed from: Q */
    String m5950Q() {
        return " " + super.toString() + ", adapter:" + this.f4832p + ", layout:" + this.f4834q + ", context:" + getContext();
    }

    /* renamed from: Q0 */
    void m5951Q0(boolean z5) {
        this.f4792J = z5 | this.f4792J;
        this.f4791I = true;
        m6010y0();
    }

    /* renamed from: R */
    final void m5952R(C1109y c1109y) {
        if (getScrollState() != 2) {
            c1109y.f4976p = 0;
            c1109y.f4977q = 0;
        } else {
            OverScroller overScroller = this.f4821j0.f4866g;
            c1109y.f4976p = overScroller.getFinalX() - overScroller.getCurrX();
            c1109y.f4977q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m5953S(android.view.View r3) {
        /*
            r2 = this;
        L0:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L10
            if (r0 == r2) goto L10
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L10
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L0
        L10:
            if (r0 != r2) goto L13
            goto L14
        L13:
            r3 = 0
        L14:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m5953S(android.view.View):android.view.View");
    }

    /* renamed from: S0 */
    void m5954S0(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar) {
        abstractC1086b0.m6061H(0, 8192);
        if (this.f4827m0.f4969i && abstractC1086b0.m6054A() && !abstractC1086b0.m6090x() && !abstractC1086b0.m6065L()) {
            this.f4820j.m6663c(m5968d0(abstractC1086b0), abstractC1086b0);
        }
        this.f4820j.m6665e(abstractC1086b0, cVar);
    }

    /* renamed from: T */
    public AbstractC1086b0 m5955T(View view) {
        View m5953S = m5953S(view);
        if (m5953S == null) {
            return null;
        }
        return m5970f0(m5953S);
    }

    /* renamed from: V0 */
    void m5956V0() {
        AbstractC1096l abstractC1096l = this.f4800R;
        if (abstractC1096l != null) {
            abstractC1096l.mo6139k();
        }
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.m6240k1(this.f4812f);
            this.f4834q.m6242l1(this.f4812f);
        }
        this.f4812f.m6310c();
    }

    /* renamed from: W0 */
    boolean m5957W0(View view) {
        m5995r1();
        boolean m6515r = this.f4818i.m6515r(view);
        if (m6515r) {
            AbstractC1086b0 m5909g0 = m5909g0(view);
            this.f4812f.m6305J(m5909g0);
            this.f4812f.m6299C(m5909g0);
        }
        m6000t1(!m6515r);
        return m6515r;
    }

    /* renamed from: X0 */
    public void m5958X0(AbstractC1098n abstractC1098n) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.mo5852g("Cannot remove item decoration during a scroll  or layout");
        }
        this.f4840t.remove(abstractC1098n);
        if (this.f4840t.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m6008x0();
        requestLayout();
    }

    /* renamed from: Y */
    public AbstractC1086b0 m5959Y(int i6) {
        AbstractC1086b0 abstractC1086b0 = null;
        if (this.f4791I) {
            return null;
        }
        int m6508j = this.f4818i.m6508j();
        for (int i7 = 0; i7 < m6508j; i7++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i7));
            if (m5909g0 != null && !m5909g0.m6090x() && m5967c0(m5909g0) == i6) {
                if (!this.f4818i.m6511n(m5909g0.f4873a)) {
                    return m5909g0;
                }
                abstractC1086b0 = m5909g0;
            }
        }
        return abstractC1086b0;
    }

    /* renamed from: Y0 */
    public void m5960Y0(InterfaceC1102r interfaceC1102r) {
        this.f4842u.remove(interfaceC1102r);
        if (this.f4844v == interfaceC1102r) {
            this.f4844v = null;
        }
    }

    /* renamed from: Z */
    public AbstractC1086b0 m5961Z(long j6) {
        Adapter adapter = this.f4832p;
        AbstractC1086b0 abstractC1086b0 = null;
        if (adapter != null && adapter.m6021i()) {
            int m6508j = this.f4818i.m6508j();
            for (int i6 = 0; i6 < m6508j; i6++) {
                AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i6));
                if (m5909g0 != null && !m5909g0.m6090x() && m5909g0.m6079m() == j6) {
                    if (!this.f4818i.m6511n(m5909g0.f4873a)) {
                        return m5909g0;
                    }
                    abstractC1086b0 = m5909g0;
                }
            }
        }
        return abstractC1086b0;
    }

    /* renamed from: Z0 */
    public void m5962Z0(AbstractC1103s abstractC1103s) {
        List<AbstractC1103s> list = this.f4831o0;
        if (list != null) {
            list.remove(abstractC1103s);
        }
    }

    /* renamed from: a */
    void m5963a(int i6, int i7) {
        if (i6 < 0) {
            m5946N();
            if (this.f4796N.isFinished()) {
                this.f4796N.onAbsorb(-i6);
            }
        } else if (i6 > 0) {
            m5948O();
            if (this.f4798P.isFinished()) {
                this.f4798P.onAbsorb(i6);
            }
        }
        if (i7 < 0) {
            m5949P();
            if (this.f4797O.isFinished()) {
                this.f4797O.onAbsorb(-i7);
            }
        } else if (i7 > 0) {
            m5944M();
            if (this.f4799Q.isFinished()) {
                this.f4799Q.onAbsorb(i7);
            }
        }
        if (i6 == 0 && i7 == 0) {
            return;
        }
        C0664b1.m3620l0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.AbstractC1086b0 m5964a0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.b r0 = r5.f4818i
            int r0 = r0.m6508j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.b r3 = r5.f4818i
            android.view.View r3 = r3.m6507i(r2)
            androidx.recyclerview.widget.RecyclerView$b0 r3 = m5909g0(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.m6090x()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.f4875c
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.m6081o()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.b r1 = r5.f4818i
            android.view.View r4 = r3.f4873a
            boolean r1 = r1.m6511n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m5964a0(int, boolean):androidx.recyclerview.widget.RecyclerView$b0");
    }

    /* renamed from: a1 */
    void m5965a1() {
        AbstractC1086b0 abstractC1086b0;
        int m6506g = this.f4818i.m6506g();
        for (int i6 = 0; i6 < m6506g; i6++) {
            View m6505f = this.f4818i.m6505f(i6);
            AbstractC1086b0 m5970f0 = m5970f0(m6505f);
            if (m5970f0 != null && (abstractC1086b0 = m5970f0.f4881i) != null) {
                View view = abstractC1086b0.f4873a;
                int left = m6505f.getLeft();
                int top = m6505f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null || !abstractC1099o.m6185F0(this, arrayList, i6, i7)) {
            super.addFocusables(arrayList, i6, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: b0 */
    public boolean m5966b0(int i6, int i7) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f4782C) {
            return false;
        }
        int mo5853k = abstractC1099o.mo5853k();
        boolean mo5855l = this.f4834q.mo5855l();
        if (mo5853k == 0 || Math.abs(i6) < this.f4811e0) {
            i6 = 0;
        }
        if (!mo5855l || Math.abs(i7) < this.f4811e0) {
            i7 = 0;
        }
        if (i6 == 0 && i7 == 0) {
            return false;
        }
        float f6 = i6;
        float f7 = i7;
        if (!dispatchNestedPreFling(f6, f7)) {
            boolean z5 = mo5853k != 0 || mo5855l;
            dispatchNestedFling(f6, f7, z5);
            AbstractC1101q abstractC1101q = this.f4810d0;
            if (abstractC1101q != null && abstractC1101q.mo6275a(i6, i7)) {
                return true;
            }
            if (z5) {
                if (mo5855l) {
                    mo5853k = (mo5853k == true ? 1 : 0) | 2;
                }
                m5997s1(mo5853k, 1);
                int i8 = this.f4813f0;
                int max = Math.max(-i8, Math.min(i6, i8));
                int i9 = this.f4813f0;
                this.f4821j0.m6049b(max, Math.max(-i9, Math.min(i7, i9)));
                return true;
            }
        }
        return false;
    }

    /* renamed from: c0 */
    int m5967c0(AbstractC1086b0 abstractC1086b0) {
        if (abstractC1086b0.m6084r(524) || !abstractC1086b0.m6087u()) {
            return -1;
        }
        return this.f4816h.m6481e(abstractC1086b0.f4875c);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f4834q.mo5789m((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5853k()) {
            return this.f4834q.mo5861q(this.f4827m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5853k()) {
            return this.f4834q.mo5792r(this.f4827m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5853k()) {
            return this.f4834q.mo5793s(this.f4827m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5855l()) {
            return this.f4834q.mo5863t(this.f4827m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5855l()) {
            return this.f4834q.mo5794u(this.f4827m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null && abstractC1099o.mo5855l()) {
            return this.f4834q.mo5795v(this.f4827m0);
        }
        return 0;
    }

    /* renamed from: d0 */
    long m5968d0(AbstractC1086b0 abstractC1086b0) {
        return this.f4832p.m6021i() ? abstractC1086b0.m6079m() : abstractC1086b0.f4875c;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return getScrollingChildHelper().m3999a(f6, f7, z5);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().m4000b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m4001c(i6, i7, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().m4004f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z5;
        float f6;
        int i6;
        super.draw(canvas);
        int size = this.f4840t.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            this.f4840t.get(i7).mo6164i(canvas, this, this.f4827m0);
        }
        EdgeEffect edgeEffect = this.f4796N;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z5 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f4822k ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f4796N;
            z5 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f4797O;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f4822k) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f4797O;
            z5 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f4798P;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f4822k ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f4798P;
            z5 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f4799Q;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f4822k) {
                f6 = (-getWidth()) + getPaddingRight();
                i6 = (-getHeight()) + getPaddingBottom();
            } else {
                f6 = -getWidth();
                i6 = -getHeight();
            }
            canvas.translate(f6, i6);
            EdgeEffect edgeEffect8 = this.f4799Q;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z5 |= z6;
            canvas.restoreToCount(save4);
        }
        if ((z5 || this.f4800R == null || this.f4840t.size() <= 0 || !this.f4800R.mo6144p()) ? z5 : true) {
            C0664b1.m3620l0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j6) {
        return super.drawChild(canvas, view, j6);
    }

    /* renamed from: e0 */
    public int m5969e0(View view) {
        AbstractC1086b0 m5909g0 = m5909g0(view);
        if (m5909g0 != null) {
            return m5909g0.m6081o();
        }
        return -1;
    }

    /* renamed from: f0 */
    public AbstractC1086b0 m5970f0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m5909g0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: f1 */
    void m5971f1() {
        int m6508j = this.f4818i.m6508j();
        for (int i6 = 0; i6 < m6508j; i6++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i6));
            if (!m5909g0.m6065L()) {
                m5909g0.m6060G();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i6) {
        View view2;
        boolean z5;
        View m6204Q0 = this.f4834q.m6204Q0(view, i6);
        if (m6204Q0 != null) {
            return m6204Q0;
        }
        boolean z6 = (this.f4832p == null || this.f4834q == null || m6002u0() || this.f4782C) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z6 && (i6 == 2 || i6 == 1)) {
            if (this.f4834q.mo5855l()) {
                int i7 = i6 == 2 ? 130 : 33;
                z5 = focusFinder.findNextFocus(this, view, i7) == null;
                if (f4774K0) {
                    i6 = i7;
                }
            } else {
                z5 = false;
            }
            if (!z5 && this.f4834q.mo5853k()) {
                int i8 = (this.f4834q.m6214Z() == 1) ^ (i6 == 2) ? 66 : 17;
                boolean z7 = focusFinder.findNextFocus(this, view, i8) == null;
                if (f4774K0) {
                    i6 = i8;
                }
                z5 = z7;
            }
            if (z5) {
                m6004v();
                if (m5953S(view) == null) {
                    return null;
                }
                m5995r1();
                this.f4834q.mo5772J0(view, i6, this.f4812f, this.f4827m0);
                m6000t1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i6);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i6);
            if (findNextFocus == null && z6) {
                m6004v();
                if (m5953S(view) == null) {
                    return null;
                }
                m5995r1();
                view2 = this.f4834q.mo5772J0(view, i6, this.f4812f, this.f4827m0);
                m6000t1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return m5921v0(view, view2, i6) ? view2 : super.focusSearch(view, i6);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i6);
        }
        m5900b1(view2, null);
        return view;
    }

    /* renamed from: g1 */
    boolean m5972g1(int i6, int i7, MotionEvent motionEvent, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        m6004v();
        if (this.f4832p != null) {
            int[] iArr = this.f4851y0;
            iArr[0] = 0;
            iArr[1] = 0;
            m5974h1(i6, i7, iArr);
            int[] iArr2 = this.f4851y0;
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            i9 = i14;
            i10 = i13;
            i11 = i6 - i13;
            i12 = i7 - i14;
        } else {
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (!this.f4840t.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f4851y0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m5936H(i10, i9, i11, i12, this.f4847w0, i8, iArr3);
        int[] iArr4 = this.f4851y0;
        int i15 = iArr4[0];
        int i16 = i11 - i15;
        int i17 = iArr4[1];
        int i18 = i12 - i17;
        boolean z5 = (i15 == 0 && i17 == 0) ? false : true;
        int i19 = this.f4806a0;
        int[] iArr5 = this.f4847w0;
        int i20 = iArr5[0];
        this.f4806a0 = i19 - i20;
        int i21 = this.f4807b0;
        int i22 = iArr5[1];
        this.f4807b0 = i21 - i22;
        int[] iArr6 = this.f4849x0;
        iArr6[0] = iArr6[0] + i20;
        iArr6[1] = iArr6[1] + i22;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C0728m0.m3986a(motionEvent, 8194)) {
                m5893R0(motionEvent.getX(), i16, motionEvent.getY(), i18);
            }
            m6001u(i6, i7);
        }
        if (i10 != 0 || i9 != 0) {
            m5940J(i10, i9);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z5 && i10 == 0 && i9 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            return abstractC1099o.mo5769D();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m5950Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            return abstractC1099o.mo5770E(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m5950Q());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            return abstractC1099o.mo5771F(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m5950Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Adapter getAdapter() {
        return this.f4832p;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1099o abstractC1099o = this.f4834q;
        return abstractC1099o != null ? abstractC1099o.m6187G() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        return super.getChildDrawingOrder(i6, i7);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f4822k;
    }

    public C1126k getCompatAccessibilityDelegate() {
        return this.f4841t0;
    }

    public C1095k getEdgeEffectFactory() {
        return this.f4795M;
    }

    public AbstractC1096l getItemAnimator() {
        return this.f4800R;
    }

    public int getItemDecorationCount() {
        return this.f4840t.size();
    }

    public AbstractC1099o getLayoutManager() {
        return this.f4834q;
    }

    public int getMaxFlingVelocity() {
        return this.f4813f0;
    }

    public int getMinFlingVelocity() {
        return this.f4811e0;
    }

    long getNanoTime() {
        if (f4773J0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC1101q getOnFlingListener() {
        return this.f4810d0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f4819i0;
    }

    public C1104t getRecycledViewPool() {
        return this.f4812f.m6316i();
    }

    public int getScrollState() {
        return this.f4801S;
    }

    /* renamed from: h */
    public void m5973h(AbstractC1098n abstractC1098n) {
        m5975i(abstractC1098n, -1);
    }

    /* renamed from: h1 */
    void m5974h1(int i6, int i7, int[] iArr) {
        m5995r1();
        m5937H0();
        C0588g.m3245a("RV Scroll");
        m5952R(this.f4827m0);
        int mo5796w1 = i6 != 0 ? this.f4834q.mo5796w1(i6, this.f4812f, this.f4827m0) : 0;
        int mo5797y1 = i7 != 0 ? this.f4834q.mo5797y1(i7, this.f4812f, this.f4827m0) : 0;
        C0588g.m3246b();
        m5965a1();
        m5939I0();
        m6000t1(false);
        if (iArr != null) {
            iArr[0] = mo5796w1;
            iArr[1] = mo5797y1;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m4005j();
    }

    /* renamed from: i */
    public void m5975i(AbstractC1098n abstractC1098n, int i6) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.mo5852g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f4840t.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i6 < 0) {
            this.f4840t.add(abstractC1098n);
        } else {
            this.f4840t.add(i6, abstractC1098n);
        }
        m6008x0();
        requestLayout();
    }

    /* renamed from: i1 */
    public void m5976i1(int i6) {
        if (this.f4782C) {
            return;
        }
        m6005v1();
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1099o.mo5865x1(i6);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f4846w;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f4782C;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m4007l();
    }

    /* renamed from: j */
    public void m5977j(InterfaceC1100p interfaceC1100p) {
        if (this.f4790H == null) {
            this.f4790H = new ArrayList();
        }
        this.f4790H.add(interfaceC1100p);
    }

    /* renamed from: k */
    public void m5978k(InterfaceC1102r interfaceC1102r) {
        this.f4842u.add(interfaceC1102r);
    }

    /* renamed from: k0 */
    Rect m5979k0(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f4860c) {
            return layoutParams.f4859b;
        }
        if (this.f4827m0.m6361e() && (layoutParams.m6040b() || layoutParams.m6042d())) {
            return layoutParams.f4859b;
        }
        Rect rect = layoutParams.f4859b;
        rect.set(0, 0, 0, 0);
        int size = this.f4840t.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f4826m.set(0, 0, 0, 0);
            this.f4840t.get(i6).m6160e(this.f4826m, view, this, this.f4827m0);
            int i7 = rect.left;
            Rect rect2 = this.f4826m;
            rect.left = i7 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f4860c = false;
        return rect;
    }

    /* renamed from: k1 */
    boolean m5980k1(AbstractC1086b0 abstractC1086b0, int i6) {
        if (!m6002u0()) {
            C0664b1.m3560F0(abstractC1086b0.f4873a, i6);
            return true;
        }
        abstractC1086b0.f4889q = i6;
        this.f4853z0.add(abstractC1086b0);
        return false;
    }

    /* renamed from: l */
    public void m5981l(AbstractC1103s abstractC1103s) {
        if (this.f4831o0 == null) {
            this.f4831o0 = new ArrayList();
        }
        this.f4831o0.add(abstractC1103s);
    }

    /* renamed from: l1 */
    boolean m5982l1(AccessibilityEvent accessibilityEvent) {
        if (!m6002u0()) {
            return false;
        }
        int m3397a = accessibilityEvent != null ? C0631b.m3397a(accessibilityEvent) : 0;
        this.f4786E |= m3397a != 0 ? m3397a : 0;
        return true;
    }

    /* renamed from: m */
    void m5983m(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar, AbstractC1096l.c cVar2) {
        abstractC1086b0.m6062I(false);
        if (this.f4800R.mo6130a(abstractC1086b0, cVar, cVar2)) {
            m5947N0();
        }
    }

    /* renamed from: m0 */
    public boolean m5984m0() {
        return !this.f4852z || this.f4791I || this.f4816h.m6488p();
    }

    /* renamed from: m1 */
    public void m5985m1(int i6, int i7) {
        m5986n1(i6, i7, null);
    }

    /* renamed from: n1 */
    public void m5986n1(int i6, int i7, Interpolator interpolator) {
        m5989o1(i6, i7, interpolator, Integer.MIN_VALUE);
    }

    /* renamed from: o */
    void m5987o(AbstractC1086b0 abstractC1086b0, AbstractC1096l.c cVar, AbstractC1096l.c cVar2) {
        m5908g(abstractC1086b0);
        abstractC1086b0.m6062I(false);
        if (this.f4800R.mo6132c(abstractC1086b0, cVar, cVar2)) {
            m5947N0();
        }
    }

    /* renamed from: o0 */
    void m5988o0() {
        this.f4816h = new C1116a(new C1090f());
    }

    /* renamed from: o1 */
    public void m5989o1(int i6, int i7, Interpolator interpolator, int i8) {
        m5991p1(i6, i7, interpolator, i8, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f4793K = r0
            r1 = 1
            r5.f4846w = r1
            boolean r2 = r5.f4852z
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r5.f4852z = r1
            androidx.recyclerview.widget.RecyclerView$o r1 = r5.f4834q
            if (r1 == 0) goto L1e
            r1.m6264z(r5)
        L1e:
            r5.f4839s0 = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f4773J0
            if (r0 == 0) goto L61
            java.lang.ThreadLocal<androidx.recyclerview.widget.e> r0 = androidx.recyclerview.widget.RunnableC1120e.f5138i
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.e r1 = (androidx.recyclerview.widget.RunnableC1120e) r1
            r5.f4823k0 = r1
            if (r1 != 0) goto L5c
            androidx.recyclerview.widget.e r1 = new androidx.recyclerview.widget.e
            r1.<init>()
            r5.f4823k0 = r1
            android.view.Display r1 = androidx.core.view.C0664b1.m3643x(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            androidx.recyclerview.widget.e r2 = r5.f4823k0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f5142g = r3
            r0.set(r2)
        L5c:
            androidx.recyclerview.widget.e r0 = r5.f4823k0
            r0.m6565a(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC1120e runnableC1120e;
        super.onDetachedFromWindow();
        AbstractC1096l abstractC1096l = this.f4800R;
        if (abstractC1096l != null) {
            abstractC1096l.mo6139k();
        }
        m6005v1();
        this.f4846w = false;
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o != null) {
            abstractC1099o.m6174A(this, this.f4812f);
        }
        this.f4853z0.clear();
        removeCallbacks(this.f4779A0);
        this.f4820j.m6670j();
        if (!f4773J0 || (runnableC1120e = this.f4823k0) == null) {
            return;
        }
        runnableC1120e.m6568j(this);
        this.f4823k0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f4840t.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f4840t.get(i6).mo6162g(canvas, this, this.f4827m0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f4834q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f4782C
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L78
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$o r0 = r5.f4834q
            boolean r0 = r0.mo5855l()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f4834q
            boolean r3 = r3.mo5853k()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f4834q
            boolean r3 = r3.mo5855l()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            androidx.recyclerview.widget.RecyclerView$o r3 = r5.f4834q
            boolean r3 = r3.mo5853k()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L78
        L6a:
            float r2 = r5.f4815g0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f4817h0
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.m5925z0(r2, r0, r6, r3)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        if (this.f4782C) {
            return false;
        }
        this.f4844v = null;
        if (m5895U(motionEvent)) {
            m5919r();
            return true;
        }
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            return false;
        }
        boolean mo5853k = abstractC1099o.mo5853k();
        boolean mo5855l = this.f4834q.mo5855l();
        if (this.f4803U == null) {
            this.f4803U = VelocityTracker.obtain();
        }
        this.f4803U.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f4784D) {
                this.f4784D = false;
            }
            this.f4802T = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.f4806a0 = x5;
            this.f4804V = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            this.f4807b0 = y5;
            this.f4805W = y5;
            if (this.f4801S == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m6003u1(1);
            }
            int[] iArr = this.f4849x0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i6 = mo5853k;
            if (mo5855l) {
                i6 = (mo5853k ? 1 : 0) | 2;
            }
            m5997s1(i6, 0);
        } else if (actionMasked == 1) {
            this.f4803U.clear();
            m6003u1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f4802T);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f4802T + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x6 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f4801S != 1) {
                int i7 = x6 - this.f4804V;
                int i8 = y6 - this.f4805W;
                if (mo5853k == 0 || Math.abs(i7) <= this.f4809c0) {
                    z5 = false;
                } else {
                    this.f4806a0 = x6;
                    z5 = true;
                }
                if (mo5855l && Math.abs(i8) > this.f4809c0) {
                    this.f4807b0 = y6;
                    z5 = true;
                }
                if (z5) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m5919r();
        } else if (actionMasked == 5) {
            this.f4802T = motionEvent.getPointerId(actionIndex);
            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f4806a0 = x7;
            this.f4804V = x7;
            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f4807b0 = y7;
            this.f4805W = y7;
        } else if (actionMasked == 6) {
            m5889K0(motionEvent);
        }
        return this.f4801S == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        C0588g.m3245a("RV OnLayout");
        m5929C();
        C0588g.m3246b();
        this.f4852z = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            m6007x(i6, i7);
            return;
        }
        boolean z5 = false;
        if (abstractC1099o.mo5862s0()) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f4834q.m6215Z0(this.f4812f, this.f4827m0, i6, i7);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z5 = true;
            }
            this.f4781B0 = z5;
            if (z5 || this.f4832p == null) {
                return;
            }
            if (this.f4827m0.f4965e == 1) {
                m5886D();
            }
            this.f4834q.m6176A1(i6, i7);
            this.f4827m0.f4970j = true;
            m5887E();
            this.f4834q.m6182D1(i6, i7);
            if (this.f4834q.mo5834G1()) {
                this.f4834q.m6176A1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f4827m0.f4970j = true;
                m5887E();
                this.f4834q.m6182D1(i6, i7);
            }
            this.f4783C0 = getMeasuredWidth();
            this.f4785D0 = getMeasuredHeight();
            return;
        }
        if (this.f4848x) {
            this.f4834q.m6215Z0(this.f4812f, this.f4827m0, i6, i7);
            return;
        }
        if (this.f4788F) {
            m5995r1();
            m5937H0();
            m5892P0();
            m5939I0();
            C1109y c1109y = this.f4827m0;
            if (c1109y.f4972l) {
                c1109y.f4968h = true;
            } else {
                this.f4816h.m6483j();
                this.f4827m0.f4968h = false;
            }
            this.f4788F = false;
            m6000t1(false);
        } else if (this.f4827m0.f4972l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.f4832p;
        if (adapter != null) {
            this.f4827m0.f4966f = adapter.mo6017e();
        } else {
            this.f4827m0.f4966f = 0;
        }
        m5995r1();
        this.f4834q.m6215Z0(this.f4812f, this.f4827m0, i6, i7);
        m6000t1(false);
        this.f4827m0.f4968h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (m6002u0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f4814g = savedState;
        super.onRestoreInstanceState(savedState.m4322f());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f4814g;
        if (savedState2 != null) {
            savedState.m6043m(savedState2);
        } else {
            AbstractC1099o abstractC1099o = this.f4834q;
            savedState.f4862g = abstractC1099o != null ? abstractC1099o.mo5851d1() : null;
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 == i8 && i7 == i9) {
            return;
        }
        m5996s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    void m5990p(String str) {
        if (m6002u0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m5950Q());
        }
        if (this.f4794L > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m5950Q()));
        }
    }

    /* renamed from: p1 */
    void m5991p1(int i6, int i7, Interpolator interpolator, int i8, boolean z5) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f4782C) {
            return;
        }
        if (!abstractC1099o.mo5853k()) {
            i6 = 0;
        }
        if (!this.f4834q.mo5855l()) {
            i7 = 0;
        }
        if (i6 == 0 && i7 == 0) {
            return;
        }
        if (!(i8 == Integer.MIN_VALUE || i8 > 0)) {
            scrollBy(i6, i7);
            return;
        }
        if (z5) {
            int i9 = i6 != 0 ? 1 : 0;
            if (i7 != 0) {
                i9 |= 2;
            }
            m5997s1(i9, 1);
        }
        this.f4821j0.m6051e(i6, i7, i8, interpolator);
    }

    /* renamed from: q */
    boolean m5992q(AbstractC1086b0 abstractC1086b0) {
        AbstractC1096l abstractC1096l = this.f4800R;
        return abstractC1096l == null || abstractC1096l.mo6135g(abstractC1086b0, abstractC1086b0.m6083q());
    }

    /* renamed from: q1 */
    public void m5993q1(int i6) {
        if (this.f4782C) {
            return;
        }
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1099o.mo5836I1(this, this.f4827m0, i6);
        }
    }

    /* renamed from: r0 */
    void m5994r0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C1119d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C3255b.fastscroll_default_thickness), resources.getDimensionPixelSize(C3255b.fastscroll_minimum_range), resources.getDimensionPixelOffset(C3255b.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m5950Q());
        }
    }

    /* renamed from: r1 */
    void m5995r1() {
        int i6 = this.f4778A + 1;
        this.f4778A = i6;
        if (i6 != 1 || this.f4782C) {
            return;
        }
        this.f4780B = false;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z5) {
        AbstractC1086b0 m5909g0 = m5909g0(view);
        if (m5909g0 != null) {
            if (m5909g0.m6092z()) {
                m5909g0.m6073f();
            } else if (!m5909g0.m6065L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + m5909g0 + m5950Q());
            }
        }
        view.clearAnimation();
        m5926A(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f4834q.m6220b1(this, this.f4827m0, view, view2) && view2 != null) {
            m5900b1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.f4834q.m6254r1(this, view, rect, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        int size = this.f4842u.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f4842u.get(i6).mo6278c(z5);
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f4778A != 0 || this.f4782C) {
            this.f4780B = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s0 */
    void m5996s0() {
        this.f4799Q = null;
        this.f4797O = null;
        this.f4798P = null;
        this.f4796N = null;
    }

    /* renamed from: s1 */
    public boolean m5997s1(int i6, int i7) {
        return getScrollingChildHelper().m4010p(i6, i7);
    }

    @Override // android.view.View
    public void scrollBy(int i6, int i7) {
        AbstractC1099o abstractC1099o = this.f4834q;
        if (abstractC1099o == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f4782C) {
            return;
        }
        boolean mo5853k = abstractC1099o.mo5853k();
        boolean mo5855l = this.f4834q.mo5855l();
        if (mo5853k || mo5855l) {
            if (!mo5853k) {
                i6 = 0;
            }
            if (!mo5855l) {
                i7 = 0;
            }
            m5972g1(i6, i7, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m5982l1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C1126k c1126k) {
        this.f4841t0 = c1126k;
        C0664b1.m3638u0(this, c1126k);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        m5913j1(adapter, false, true);
        m5951Q0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC1094j interfaceC1094j) {
        if (interfaceC1094j == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f4822k) {
            m5996s0();
        }
        this.f4822k = z5;
        super.setClipToPadding(z5);
        if (this.f4852z) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C1095k c1095k) {
        C0622h.m3361f(c1095k);
        this.f4795M = c1095k;
        m5996s0();
    }

    public void setHasFixedSize(boolean z5) {
        this.f4848x = z5;
    }

    public void setItemAnimator(AbstractC1096l abstractC1096l) {
        AbstractC1096l abstractC1096l2 = this.f4800R;
        if (abstractC1096l2 != null) {
            abstractC1096l2.mo6139k();
            this.f4800R.m6152x(null);
        }
        this.f4800R = abstractC1096l;
        if (abstractC1096l != null) {
            abstractC1096l.m6152x(this.f4837r0);
        }
    }

    public void setItemViewCacheSize(int i6) {
        this.f4812f.m6303G(i6);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    public void setLayoutManager(AbstractC1099o abstractC1099o) {
        if (abstractC1099o == this.f4834q) {
            return;
        }
        m6005v1();
        if (this.f4834q != null) {
            AbstractC1096l abstractC1096l = this.f4800R;
            if (abstractC1096l != null) {
                abstractC1096l.mo6139k();
            }
            this.f4834q.m6240k1(this.f4812f);
            this.f4834q.m6242l1(this.f4812f);
            this.f4812f.m6310c();
            if (this.f4846w) {
                this.f4834q.m6174A(this, this.f4812f);
            }
            this.f4834q.m6184E1(null);
            this.f4834q = null;
        } else {
            this.f4812f.m6310c();
        }
        this.f4818i.m6512o();
        this.f4834q = abstractC1099o;
        if (abstractC1099o != null) {
            if (abstractC1099o.f4908b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC1099o + " is already attached to a RecyclerView:" + abstractC1099o.f4908b.m5950Q());
            }
            abstractC1099o.m6184E1(this);
            if (this.f4846w) {
                this.f4834q.m6264z(this);
            }
        }
        this.f4812f.m6306K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        getScrollingChildHelper().m4008m(z5);
    }

    public void setOnFlingListener(AbstractC1101q abstractC1101q) {
        this.f4810d0 = abstractC1101q;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC1103s abstractC1103s) {
        this.f4829n0 = abstractC1103s;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.f4819i0 = z5;
    }

    public void setRecycledViewPool(C1104t c1104t) {
        this.f4812f.m6301E(c1104t);
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC1106v interfaceC1106v) {
        this.f4836r = interfaceC1106v;
    }

    void setScrollState(int i6) {
        if (i6 == this.f4801S) {
            return;
        }
        this.f4801S = i6;
        if (i6 != 2) {
            m5923w1();
        }
        m5938I(i6);
    }

    public void setScrollingTouchSlop(int i6) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 0) {
            if (i6 == 1) {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.f4809c0 = scaledTouchSlop;
            } else {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i6 + "; using default value");
            }
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f4809c0 = scaledTouchSlop;
    }

    public void setViewCacheExtension(AbstractC1110z abstractC1110z) {
        this.f4812f.m6302F(abstractC1110z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().m4009o(i6);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m4011q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        if (z5 != this.f4782C) {
            m5990p("Do not suppressLayout in layout or scroll");
            if (z5) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f4782C = true;
                this.f4784D = true;
                m6005v1();
                return;
            }
            this.f4782C = false;
            if (this.f4780B && this.f4834q != null && this.f4832p != null) {
                requestLayout();
            }
            this.f4780B = false;
        }
    }

    /* renamed from: t */
    void m5998t() {
        int m6508j = this.f4818i.m6508j();
        for (int i6 = 0; i6 < m6508j; i6++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i6));
            if (!m5909g0.m6065L()) {
                m5909g0.m6070c();
            }
        }
        this.f4812f.m6311d();
    }

    /* renamed from: t0 */
    boolean m5999t0() {
        AccessibilityManager accessibilityManager = this.f4789G;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: t1 */
    void m6000t1(boolean z5) {
        if (this.f4778A < 1) {
            this.f4778A = 1;
        }
        if (!z5 && !this.f4782C) {
            this.f4780B = false;
        }
        if (this.f4778A == 1) {
            if (z5 && this.f4780B && !this.f4782C && this.f4834q != null && this.f4832p != null) {
                m5929C();
            }
            if (!this.f4782C) {
                this.f4780B = false;
            }
        }
        this.f4778A--;
    }

    /* renamed from: u */
    void m6001u(int i6, int i7) {
        boolean z5;
        EdgeEffect edgeEffect = this.f4796N;
        if (edgeEffect == null || edgeEffect.isFinished() || i6 <= 0) {
            z5 = false;
        } else {
            this.f4796N.onRelease();
            z5 = this.f4796N.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f4798P;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.f4798P.onRelease();
            z5 |= this.f4798P.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f4797O;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.f4797O.onRelease();
            z5 |= this.f4797O.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f4799Q;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.f4799Q.onRelease();
            z5 |= this.f4799Q.isFinished();
        }
        if (z5) {
            C0664b1.m3620l0(this);
        }
    }

    /* renamed from: u0 */
    public boolean m6002u0() {
        return this.f4793K > 0;
    }

    /* renamed from: u1 */
    public void m6003u1(int i6) {
        getScrollingChildHelper().m4012r(i6);
    }

    /* renamed from: v */
    void m6004v() {
        if (!this.f4852z || this.f4791I) {
            C0588g.m3245a("RV FullInvalidate");
            m5929C();
            C0588g.m3246b();
            return;
        }
        if (this.f4816h.m6488p()) {
            if (this.f4816h.m6487o(4) && !this.f4816h.m6487o(11)) {
                C0588g.m3245a("RV PartialInvalidate");
                m5995r1();
                m5937H0();
                this.f4816h.m6493v();
                if (!this.f4780B) {
                    if (m5916n0()) {
                        m5929C();
                    } else {
                        this.f4816h.m6482i();
                    }
                }
                m6000t1(true);
                m5939I0();
            } else {
                if (!this.f4816h.m6488p()) {
                    return;
                }
                C0588g.m3245a("RV FullInvalidate");
                m5929C();
            }
            C0588g.m3246b();
        }
    }

    /* renamed from: v1 */
    public void m6005v1() {
        setScrollState(0);
        m5923w1();
    }

    /* renamed from: w0 */
    void m6006w0(int i6) {
        if (this.f4834q == null) {
            return;
        }
        setScrollState(2);
        this.f4834q.mo5865x1(i6);
        awakenScrollBars();
    }

    /* renamed from: x */
    void m6007x(int i6, int i7) {
        setMeasuredDimension(AbstractC1099o.m6169n(i6, getPaddingLeft() + getPaddingRight(), C0664b1.m3561G(this)), AbstractC1099o.m6169n(i7, getPaddingTop() + getPaddingBottom(), C0664b1.m3559F(this)));
    }

    /* renamed from: x0 */
    void m6008x0() {
        int m6508j = this.f4818i.m6508j();
        for (int i6 = 0; i6 < m6508j; i6++) {
            ((LayoutParams) this.f4818i.m6507i(i6).getLayoutParams()).f4860c = true;
        }
        this.f4812f.m6324s();
    }

    /* renamed from: x1 */
    void m6009x1(int i6, int i7, Object obj) {
        int i8;
        int m6508j = this.f4818i.m6508j();
        int i9 = i6 + i7;
        for (int i10 = 0; i10 < m6508j; i10++) {
            View m6507i = this.f4818i.m6507i(i10);
            AbstractC1086b0 m5909g0 = m5909g0(m6507i);
            if (m5909g0 != null && !m5909g0.m6065L() && (i8 = m5909g0.f4875c) >= i6 && i8 < i9) {
                m5909g0.m6069b(2);
                m5909g0.m6068a(obj);
                ((LayoutParams) m6507i.getLayoutParams()).f4860c = true;
            }
        }
        this.f4812f.m6308M(i6, i7);
    }

    /* renamed from: y0 */
    void m6010y0() {
        int m6508j = this.f4818i.m6508j();
        for (int i6 = 0; i6 < m6508j; i6++) {
            AbstractC1086b0 m5909g0 = m5909g0(this.f4818i.m6507i(i6));
            if (m5909g0 != null && !m5909g0.m6065L()) {
                m5909g0.m6069b(6);
            }
        }
        m6008x0();
        this.f4812f.m6325t();
    }

    /* renamed from: z */
    void m6011z(View view) {
        AbstractC1086b0 m5909g0 = m5909g0(view);
        m5933F0(view);
        Adapter adapter = this.f4832p;
        if (adapter != null && m5909g0 != null) {
            adapter.m6034v(m5909g0);
        }
        List<InterfaceC1100p> list = this.f4790H;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4790H.get(size).mo6273a(view);
            }
        }
    }
}
