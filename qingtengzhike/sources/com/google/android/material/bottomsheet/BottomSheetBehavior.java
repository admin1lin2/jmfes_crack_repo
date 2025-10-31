package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.C1698e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p004a3.C0014d;
import p026d3.C2365h;
import p026d3.C2370m;
import p088m2.C2969c;
import p088m2.C2971e;
import p088m2.C2977k;
import p088m2.C2978l;
import p088m2.C2979m;
import p143v.C3425a;
import p161y.C3483d;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: h0 */
    private static final int f7206h0 = C2978l.Widget_Design_BottomSheet_Modal;

    /* renamed from: A */
    private boolean f7207A;

    /* renamed from: B */
    private final BottomSheetBehavior<V>.C1573g f7208B;

    /* renamed from: C */
    private ValueAnimator f7209C;

    /* renamed from: D */
    int f7210D;

    /* renamed from: E */
    int f7211E;

    /* renamed from: F */
    int f7212F;

    /* renamed from: G */
    float f7213G;

    /* renamed from: H */
    int f7214H;

    /* renamed from: I */
    float f7215I;

    /* renamed from: J */
    boolean f7216J;

    /* renamed from: K */
    private boolean f7217K;

    /* renamed from: L */
    private boolean f7218L;

    /* renamed from: M */
    int f7219M;

    /* renamed from: N */
    int f7220N;

    /* renamed from: O */
    C3483d f7221O;

    /* renamed from: P */
    private boolean f7222P;

    /* renamed from: Q */
    private int f7223Q;

    /* renamed from: R */
    private boolean f7224R;

    /* renamed from: S */
    private float f7225S;

    /* renamed from: T */
    private int f7226T;

    /* renamed from: U */
    int f7227U;

    /* renamed from: V */
    int f7228V;

    /* renamed from: W */
    WeakReference<V> f7229W;

    /* renamed from: X */
    WeakReference<View> f7230X;

    /* renamed from: Y */
    WeakReference<View> f7231Y;

    /* renamed from: Z */
    private final ArrayList<AbstractC1572f> f7232Z;

    /* renamed from: a */
    private int f7233a;

    /* renamed from: a0 */
    private VelocityTracker f7234a0;

    /* renamed from: b */
    private boolean f7235b;

    /* renamed from: b0 */
    int f7236b0;

    /* renamed from: c */
    private boolean f7237c;

    /* renamed from: c0 */
    private int f7238c0;

    /* renamed from: d */
    private float f7239d;

    /* renamed from: d0 */
    boolean f7240d0;

    /* renamed from: e */
    private int f7241e;

    /* renamed from: e0 */
    private Map<View, Integer> f7242e0;

    /* renamed from: f */
    private int f7243f;

    /* renamed from: f0 */
    final SparseIntArray f7244f0;

    /* renamed from: g */
    private boolean f7245g;

    /* renamed from: g0 */
    private final C3483d.c f7246g0;

    /* renamed from: h */
    private int f7247h;

    /* renamed from: i */
    private int f7248i;

    /* renamed from: j */
    private C2365h f7249j;

    /* renamed from: k */
    private ColorStateList f7250k;

    /* renamed from: l */
    private int f7251l;

    /* renamed from: m */
    private int f7252m;

    /* renamed from: n */
    private int f7253n;

    /* renamed from: o */
    private boolean f7254o;

    /* renamed from: p */
    private boolean f7255p;

    /* renamed from: q */
    private boolean f7256q;

    /* renamed from: r */
    private boolean f7257r;

    /* renamed from: s */
    private boolean f7258s;

    /* renamed from: t */
    private boolean f7259t;

    /* renamed from: u */
    private boolean f7260u;

    /* renamed from: v */
    private boolean f7261v;

    /* renamed from: w */
    private int f7262w;

    /* renamed from: x */
    private int f7263x;

    /* renamed from: y */
    private boolean f7264y;

    /* renamed from: z */
    private C2370m f7265z;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1566a();

        /* renamed from: g */
        final int f7266g;

        /* renamed from: h */
        int f7267h;

        /* renamed from: i */
        boolean f7268i;

        /* renamed from: j */
        boolean f7269j;

        /* renamed from: k */
        boolean f7270k;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$SavedState$a */
        class C1566a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1566a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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
            this.f7266g = parcel.readInt();
            this.f7267h = parcel.readInt();
            this.f7268i = parcel.readInt() == 1;
            this.f7269j = parcel.readInt() == 1;
            this.f7270k = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f7266g = bottomSheetBehavior.f7219M;
            this.f7267h = ((BottomSheetBehavior) bottomSheetBehavior).f7243f;
            this.f7268i = ((BottomSheetBehavior) bottomSheetBehavior).f7235b;
            this.f7269j = bottomSheetBehavior.f7216J;
            this.f7270k = ((BottomSheetBehavior) bottomSheetBehavior).f7217K;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f7266g);
            parcel.writeInt(this.f7267h);
            parcel.writeInt(this.f7268i ? 1 : 0);
            parcel.writeInt(this.f7269j ? 1 : 0);
            parcel.writeInt(this.f7270k ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    class RunnableC1567a implements Runnable {

        /* renamed from: c */
        final /* synthetic */ View f7271c;

        /* renamed from: f */
        final /* synthetic */ int f7272f;

        RunnableC1567a(View view, int i6) {
            this.f7271c = view;
            this.f7272f = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m8759X0(this.f7271c, this.f7272f, false);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    class C1568b implements ValueAnimator.AnimatorUpdateListener {
        C1568b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f7249j != null) {
                BottomSheetBehavior.this.f7249j.m12784c0(floatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    class C1569c implements C1698e0.e {

        /* renamed from: a */
        final /* synthetic */ boolean f7275a;

        C1569c(boolean z5) {
            this.f7275a = z5;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
        @Override // com.google.android.material.internal.C1698e0.e
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.core.view.C0708i3 mo8711a(android.view.View r11, androidx.core.view.C0708i3 r12, com.google.android.material.internal.C1698e0.f r13) {
            /*
                r10 = this;
                int r0 = androidx.core.view.C0708i3.m.m3944d()
                androidx.core.graphics.c r0 = r12.m3889f(r0)
                int r1 = androidx.core.view.C0708i3.m.m3943c()
                androidx.core.graphics.c r1 = r12.m3889f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.f3175b
                com.google.android.material.bottomsheet.BottomSheetBehavior.m8748P(r2, r3)
                boolean r2 = com.google.android.material.internal.C1698e0.m9806n(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8749Q(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.m3892i()
                com.google.android.material.bottomsheet.BottomSheetBehavior.m8752S(r3, r6)
                int r3 = r13.f8073d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8750R(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8753T(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.f8072c
                goto L50
            L4e:
                int r4 = r13.f8070a
            L50:
                int r6 = r0.f3174a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8755U(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.f8070a
                goto L62
            L60:
                int r13 = r13.f8072c
            L62:
                int r2 = r0.f3176c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8756V(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.f3174a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = 1
                goto L81
            L80:
                r2 = 0
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8757W(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.f3176c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = 1
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8738F(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.f3175b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.f7275a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.f3177d
                com.google.android.material.bottomsheet.BottomSheetBehavior.m8739G(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.m8749Q(r11)
                if (r11 != 0) goto Lc7
                boolean r11 = r10.f7275a
                if (r11 == 0) goto Lcc
            Lc7:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.m8740H(r11, r6)
            Lcc:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C1569c.mo8711a(android.view.View, androidx.core.view.i3, com.google.android.material.internal.e0$f):androidx.core.view.i3");
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    class C1570d extends C3483d.c {

        /* renamed from: a */
        private long f7277a;

        C1570d() {
        }

        /* renamed from: n */
        private boolean m8816n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f7228V + bottomSheetBehavior.m8805l0()) / 2;
        }

        @Override // p161y.C3483d.c
        /* renamed from: a */
        public int mo4378a(View view, int i6, int i7) {
            return view.getLeft();
        }

        @Override // p161y.C3483d.c
        /* renamed from: b */
        public int mo4379b(View view, int i6, int i7) {
            return C3425a.m16976b(i6, BottomSheetBehavior.this.m8805l0(), mo8817e(view));
        }

        @Override // p161y.C3483d.c
        /* renamed from: e */
        public int mo8817e(View view) {
            return BottomSheetBehavior.this.m8769d0() ? BottomSheetBehavior.this.f7228V : BottomSheetBehavior.this.f7214H;
        }

        @Override // p161y.C3483d.c
        /* renamed from: j */
        public void mo4385j(int i6) {
            if (i6 == 1 && BottomSheetBehavior.this.f7218L) {
                BottomSheetBehavior.this.m8797Q0(1);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: k */
        public void mo4386k(View view, int i6, int i7, int i8, int i9) {
            BottomSheetBehavior.this.m8803i0(i7);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        
            if (r7.f7278b.m8798S0(r3, (r9 * 100.0f) / r10.f7228V) != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r9 > r7.f7278b.f7212F) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.f7278b.m8805l0()) < java.lang.Math.abs(r8.getTop() - r7.f7278b.f7212F)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
        
            if (r7.f7278b.m8800V0() == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
        
            if (java.lang.Math.abs(r9 - r7.f7278b.f7211E) < java.lang.Math.abs(r9 - r7.f7278b.f7214H)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x010e, code lost:
        
            if (r7.f7278b.m8800V0() != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
        
            if (r7.f7278b.m8800V0() == false) goto L63;
         */
        @Override // p161y.C3483d.c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo4387l(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 309
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C1570d.mo4387l(android.view.View, float, float):void");
        }

        @Override // p161y.C3483d.c
        /* renamed from: m */
        public boolean mo4388m(View view, int i6) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i7 = bottomSheetBehavior.f7219M;
            if (i7 == 1 || bottomSheetBehavior.f7240d0) {
                return false;
            }
            if (i7 == 3 && bottomSheetBehavior.f7236b0 == i6) {
                WeakReference<View> weakReference = bottomSheetBehavior.f7231Y;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f7277a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f7229W;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    class C1571e implements InterfaceC0640f0 {

        /* renamed from: a */
        final /* synthetic */ int f7279a;

        C1571e(int i6) {
            this.f7279a = i6;
        }

        @Override // androidx.core.view.accessibility.InterfaceC0640f0
        /* renamed from: a */
        public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
            BottomSheetBehavior.this.m8796P0(this.f7279a);
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    public static abstract class AbstractC1572f {
        /* renamed from: a */
        void m8818a(View view) {
        }

        /* renamed from: b */
        public abstract void mo8819b(View view, float f6);

        /* renamed from: c */
        public abstract void mo8820c(View view, int i6);
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    private class C1573g {

        /* renamed from: a */
        private int f7281a;

        /* renamed from: b */
        private boolean f7282b;

        /* renamed from: c */
        private final Runnable f7283c;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C1573g.this.f7282b = false;
                C3483d c3483d = BottomSheetBehavior.this.f7221O;
                if (c3483d != null && c3483d.m17268n(true)) {
                    C1573g c1573g = C1573g.this;
                    c1573g.m8823c(c1573g.f7281a);
                    return;
                }
                C1573g c1573g2 = C1573g.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f7219M == 2) {
                    bottomSheetBehavior.m8797Q0(c1573g2.f7281a);
                }
            }
        }

        private C1573g() {
            this.f7283c = new a();
        }

        /* synthetic */ C1573g(BottomSheetBehavior bottomSheetBehavior, RunnableC1567a runnableC1567a) {
            this();
        }

        /* renamed from: c */
        void m8823c(int i6) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.f7229W;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f7281a = i6;
            if (this.f7282b) {
                return;
            }
            C0664b1.m3622m0(BottomSheetBehavior.this.f7229W.get(), this.f7283c);
            this.f7282b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f7233a = 0;
        this.f7235b = true;
        this.f7237c = false;
        this.f7251l = -1;
        this.f7252m = -1;
        this.f7208B = new C1573g(this, null);
        this.f7213G = 0.5f;
        this.f7215I = -1.0f;
        this.f7218L = true;
        this.f7219M = 4;
        this.f7220N = 4;
        this.f7225S = 0.1f;
        this.f7232Z = new ArrayList<>();
        this.f7244f0 = new SparseIntArray();
        this.f7246g0 = new C1570d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i6;
        this.f7233a = 0;
        this.f7235b = true;
        this.f7237c = false;
        this.f7251l = -1;
        this.f7252m = -1;
        this.f7208B = new C1573g(this, null);
        this.f7213G = 0.5f;
        this.f7215I = -1.0f;
        this.f7218L = true;
        this.f7219M = 4;
        this.f7220N = 4;
        this.f7225S = 0.1f;
        this.f7232Z = new ArrayList<>();
        this.f7244f0 = new SparseIntArray();
        this.f7246g0 = new C1570d();
        this.f7248i = context.getResources().getDimensionPixelSize(C2971e.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2979m.BottomSheetBehavior_Layout);
        int i7 = C2979m.BottomSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f7250k = C0014d.m102a(context, obtainStyledAttributes, i7);
        }
        if (obtainStyledAttributes.hasValue(C2979m.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f7265z = C2370m.m12819e(context, attributeSet, C2969c.bottomSheetStyle, f7206h0).m12863m();
        }
        m8772g0(context);
        m8773h0();
        this.f7215I = obtainStyledAttributes.getDimension(C2979m.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i8 = C2979m.BottomSheetBehavior_Layout_android_maxWidth;
        if (obtainStyledAttributes.hasValue(i8)) {
            m8790J0(obtainStyledAttributes.getDimensionPixelSize(i8, -1));
        }
        int i9 = C2979m.BottomSheetBehavior_Layout_android_maxHeight;
        if (obtainStyledAttributes.hasValue(i9)) {
            m8789I0(obtainStyledAttributes.getDimensionPixelSize(i9, -1));
        }
        int i10 = C2979m.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i10);
        if (peekValue == null || (i6 = peekValue.data) != -1) {
            m8791K0(obtainStyledAttributes.getDimensionPixelSize(i10, -1));
        } else {
            m8791K0(i6);
        }
        m8788H0(obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_behavior_hideable, false));
        m8786F0(obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        m8785E0(obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m8795O0(obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        m8783C0(obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_behavior_draggable, true));
        m8793M0(obtainStyledAttributes.getInt(C2979m.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        m8787G0(obtainStyledAttributes.getFloat(C2979m.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i11 = C2979m.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i11);
        m8784D0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i11, 0) : peekValue2.data);
        m8794N0(obtainStyledAttributes.getInt(C2979m.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.f7255p = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f7256q = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f7257r = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f7258s = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f7259t = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f7260u = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f7261v = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.f7264y = obtainStyledAttributes.getBoolean(C2979m.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        obtainStyledAttributes.recycle();
        this.f7239d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: A0 */
    private void m8736A0(V v5, Runnable runnable) {
        if (m8778u0(v5)) {
            v5.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: R0 */
    private void m8751R0(View view) {
        boolean z5 = (Build.VERSION.SDK_INT < 29 || m8808r0() || this.f7245g) ? false : true;
        if (this.f7255p || this.f7256q || this.f7257r || this.f7259t || this.f7260u || this.f7261v || z5) {
            C1698e0.m9796d(view, new C1569c(z5));
        }
    }

    /* renamed from: T0 */
    private boolean m8754T0() {
        return this.f7221O != null && (this.f7218L || this.f7219M == 1);
    }

    /* renamed from: X */
    private int m8758X(View view, int i6, int i7) {
        return C0664b1.m3601c(view, view.getResources().getString(i6), m8771f0(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public void m8759X0(View view, int i6, boolean z5) {
        int m8775n0 = m8775n0(i6);
        C3483d c3483d = this.f7221O;
        if (!(c3483d != null && (!z5 ? !c3483d.m17261R(view, view.getLeft(), m8775n0) : !c3483d.m17259P(view.getLeft(), m8775n0)))) {
            m8797Q0(i6);
            return;
        }
        m8797Q0(2);
        m8764a1(i6, true);
        this.f7208B.m8823c(i6);
    }

    /* renamed from: Y0 */
    private void m8760Y0() {
        WeakReference<V> weakReference = this.f7229W;
        if (weakReference != null) {
            m8762Z0(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.f7230X;
        if (weakReference2 != null) {
            m8762Z0(weakReference2.get(), 1);
        }
    }

    /* renamed from: Z */
    private void m8761Z() {
        int m8765b0 = m8765b0();
        if (this.f7235b) {
            this.f7214H = Math.max(this.f7228V - m8765b0, this.f7211E);
        } else {
            this.f7214H = this.f7228V - m8765b0;
        }
    }

    /* renamed from: Z0 */
    private void m8762Z0(View view, int i6) {
        int i7;
        C0634c0.a aVar;
        if (view == null) {
            return;
        }
        m8770e0(view, i6);
        if (!this.f7235b && this.f7219M != 6) {
            this.f7244f0.put(i6, m8758X(view, C2977k.bottomsheet_action_expand_halfway, 6));
        }
        if (this.f7216J && m8810t0() && this.f7219M != 5) {
            m8779x0(view, C0634c0.a.f3387y, 5);
        }
        int i8 = this.f7219M;
        if (i8 == 3) {
            i7 = this.f7235b ? 4 : 6;
            aVar = C0634c0.a.f3386x;
        } else {
            if (i8 != 4) {
                if (i8 != 6) {
                    return;
                }
                m8779x0(view, C0634c0.a.f3386x, 4);
                m8779x0(view, C0634c0.a.f3385w, 3);
                return;
            }
            i7 = this.f7235b ? 3 : 6;
            aVar = C0634c0.a.f3385w;
        }
        m8779x0(view, aVar, i7);
    }

    /* renamed from: a0 */
    private void m8763a0() {
        this.f7212F = (int) (this.f7228V * (1.0f - this.f7213G));
    }

    /* renamed from: a1 */
    private void m8764a1(int i6, boolean z5) {
        boolean m8777p0;
        ValueAnimator valueAnimator;
        if (i6 == 2 || this.f7207A == (m8777p0 = m8777p0()) || this.f7249j == null) {
            return;
        }
        this.f7207A = m8777p0;
        if (!z5 || (valueAnimator = this.f7209C) == null) {
            ValueAnimator valueAnimator2 = this.f7209C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f7209C.cancel();
            }
            this.f7249j.m12784c0(this.f7207A ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f7209C.reverse();
            return;
        }
        float f6 = m8777p0 ? 0.0f : 1.0f;
        this.f7209C.setFloatValues(1.0f - f6, f6);
        this.f7209C.start();
    }

    /* renamed from: b0 */
    private int m8765b0() {
        int i6;
        return this.f7245g ? Math.min(Math.max(this.f7247h, this.f7228V - ((this.f7227U * 9) / 16)), this.f7226T) + this.f7262w : (this.f7254o || this.f7255p || (i6 = this.f7253n) <= 0) ? this.f7243f + this.f7262w : Math.max(this.f7243f, i6 + this.f7248i);
    }

    /* renamed from: b1 */
    private void m8766b1(boolean z5) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.f7229W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                if (this.f7242e0 != null) {
                    return;
                } else {
                    this.f7242e0 = new HashMap(childCount);
                }
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if (childAt != this.f7229W.get()) {
                    if (z5) {
                        this.f7242e0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f7237c) {
                            intValue = 4;
                            C0664b1.m3560F0(childAt, intValue);
                        }
                    } else if (this.f7237c && (map = this.f7242e0) != null && map.containsKey(childAt)) {
                        intValue = this.f7242e0.get(childAt).intValue();
                        C0664b1.m3560F0(childAt, intValue);
                    }
                }
            }
            if (!z5) {
                this.f7242e0 = null;
            } else if (this.f7237c) {
                this.f7229W.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* renamed from: c0 */
    private float m8767c0(int i6) {
        float f6;
        float f7;
        int i7 = this.f7214H;
        if (i6 > i7 || i7 == m8805l0()) {
            int i8 = this.f7214H;
            f6 = i8 - i6;
            f7 = this.f7228V - i8;
        } else {
            int i9 = this.f7214H;
            f6 = i9 - i6;
            f7 = i9 - m8805l0();
        }
        return f6 / f7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public void m8768c1(boolean z5) {
        V v5;
        if (this.f7229W != null) {
            m8761Z();
            if (this.f7219M != 4 || (v5 = this.f7229W.get()) == null) {
                return;
            }
            if (z5) {
                m8796P0(4);
            } else {
                v5.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d0 */
    public boolean m8769d0() {
        return m8809s0() && m8810t0();
    }

    /* renamed from: e0 */
    private void m8770e0(View view, int i6) {
        if (view == null) {
            return;
        }
        C0664b1.m3626o0(view, 524288);
        C0664b1.m3626o0(view, 262144);
        C0664b1.m3626o0(view, 1048576);
        int i7 = this.f7244f0.get(i6, -1);
        if (i7 != -1) {
            C0664b1.m3626o0(view, i7);
            this.f7244f0.delete(i6);
        }
    }

    /* renamed from: f0 */
    private InterfaceC0640f0 m8771f0(int i6) {
        return new C1571e(i6);
    }

    /* renamed from: g0 */
    private void m8772g0(Context context) {
        if (this.f7265z == null) {
            return;
        }
        C2365h c2365h = new C2365h(this.f7265z);
        this.f7249j = c2365h;
        c2365h.m12776Q(context);
        ColorStateList colorStateList = this.f7250k;
        if (colorStateList != null) {
            this.f7249j.m12783b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f7249j.setTint(typedValue.data);
    }

    /* renamed from: h0 */
    private void m8773h0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f7209C = ofFloat;
        ofFloat.setDuration(500L);
        this.f7209C.addUpdateListener(new C1568b());
    }

    /* renamed from: k0 */
    private int m8774k0(int i6, int i7, int i8, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, i7, i9);
        if (i8 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i8), 1073741824);
        }
        if (size != 0) {
            i8 = Math.min(size, i8);
        }
        return View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
    }

    /* renamed from: n0 */
    private int m8775n0(int i6) {
        if (i6 == 3) {
            return m8805l0();
        }
        if (i6 == 4) {
            return this.f7214H;
        }
        if (i6 == 5) {
            return this.f7228V;
        }
        if (i6 == 6) {
            return this.f7212F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i6);
    }

    /* renamed from: o0 */
    private float m8776o0() {
        VelocityTracker velocityTracker = this.f7234a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f7239d);
        return this.f7234a0.getYVelocity(this.f7236b0);
    }

    /* renamed from: p0 */
    private boolean m8777p0() {
        return this.f7219M == 3 && (this.f7264y || m8805l0() == 0);
    }

    /* renamed from: u0 */
    private boolean m8778u0(V v5) {
        ViewParent parent = v5.getParent();
        return parent != null && parent.isLayoutRequested() && C0664b1.m3594X(v5);
    }

    /* renamed from: x0 */
    private void m8779x0(View view, C0634c0.a aVar, int i6) {
        C0664b1.m3630q0(view, aVar, null, m8771f0(i6));
    }

    /* renamed from: y0 */
    private void m8780y0() {
        this.f7236b0 = -1;
        VelocityTracker velocityTracker = this.f7234a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7234a0 = null;
        }
    }

    /* renamed from: z0 */
    private void m8781z0(SavedState savedState) {
        int i6 = this.f7233a;
        if (i6 == 0) {
            return;
        }
        if (i6 == -1 || (i6 & 1) == 1) {
            this.f7243f = savedState.f7267h;
        }
        if (i6 == -1 || (i6 & 2) == 2) {
            this.f7235b = savedState.f7268i;
        }
        if (i6 == -1 || (i6 & 4) == 4) {
            this.f7216J = savedState.f7269j;
        }
        if (i6 == -1 || (i6 & 8) == 8) {
            this.f7217K = savedState.f7270k;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: A */
    public boolean mo2724A(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i6, int i7) {
        this.f7223Q = 0;
        this.f7224R = false;
        return (i6 & 2) != 0;
    }

    /* renamed from: B0 */
    void m8782B0(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.f7230X) == null) {
            this.f7230X = new WeakReference<>(view);
            m8762Z0(view, 1);
        } else {
            m8770e0(weakReference.get(), 1);
            this.f7230X = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        if (r4.getTop() <= r2.f7212F) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        r0 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f7211E) < java.lang.Math.abs(r3 - r2.f7214H)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        if (m8800V0() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f7214H)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f7212F) < java.lang.Math.abs(r3 - r2.f7214H)) goto L51;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo2726C(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m8805l0()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.m8797Q0(r0)
            return
        Lf:
            boolean r3 = r2.m8811v0()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference<android.view.View> r3 = r2.f7231Y
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.f7224R
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.f7223Q
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f7235b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.f7212F
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.f7216J
            if (r3 == 0) goto L49
            float r3 = r2.m8776o0()
            boolean r3 = r2.m8799U0(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.f7223Q
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f7235b
            if (r1 == 0) goto L68
            int r5 = r2.f7211E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f7214H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.f7212F
            if (r3 >= r1) goto L7e
            int r1 = r2.f7214H
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.m8800V0()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f7214H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f7235b
            if (r3 == 0) goto L94
        L92:
            r0 = 4
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.f7212F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f7214H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = 6
        Laa:
            r3 = 0
            r2.m8759X0(r4, r0, r3)
            r2.f7224R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo2726C(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    /* renamed from: C0 */
    public void m8783C0(boolean z5) {
        this.f7218L = z5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: D */
    public boolean mo2727D(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        if (!v5.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7219M == 1 && actionMasked == 0) {
            return true;
        }
        if (m8754T0()) {
            this.f7221O.m17254G(motionEvent);
        }
        if (actionMasked == 0) {
            m8780y0();
        }
        if (this.f7234a0 == null) {
            this.f7234a0 = VelocityTracker.obtain();
        }
        this.f7234a0.addMovement(motionEvent);
        if (m8754T0() && actionMasked == 2 && !this.f7222P && Math.abs(this.f7238c0 - motionEvent.getY()) > this.f7221O.m17249A()) {
            this.f7221O.m17265c(v5, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f7222P;
    }

    /* renamed from: D0 */
    public void m8784D0(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f7210D = i6;
        m8764a1(this.f7219M, true);
    }

    /* renamed from: E0 */
    public void m8785E0(boolean z5) {
        if (this.f7235b == z5) {
            return;
        }
        this.f7235b = z5;
        if (this.f7229W != null) {
            m8761Z();
        }
        m8797Q0((this.f7235b && this.f7219M == 6) ? 3 : this.f7219M);
        m8764a1(this.f7219M, true);
        m8760Y0();
    }

    /* renamed from: F0 */
    public void m8786F0(boolean z5) {
        this.f7254o = z5;
    }

    /* renamed from: G0 */
    public void m8787G0(float f6) {
        if (f6 <= 0.0f || f6 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f7213G = f6;
        if (this.f7229W != null) {
            m8763a0();
        }
    }

    /* renamed from: H0 */
    public void m8788H0(boolean z5) {
        if (this.f7216J != z5) {
            this.f7216J = z5;
            if (!z5 && this.f7219M == 5) {
                m8796P0(4);
            }
            m8760Y0();
        }
    }

    /* renamed from: I0 */
    public void m8789I0(int i6) {
        this.f7252m = i6;
    }

    /* renamed from: J0 */
    public void m8790J0(int i6) {
        this.f7251l = i6;
    }

    /* renamed from: K0 */
    public void m8791K0(int i6) {
        m8792L0(i6, false);
    }

    /* renamed from: L0 */
    public final void m8792L0(int i6, boolean z5) {
        boolean z6 = true;
        if (i6 == -1) {
            if (!this.f7245g) {
                this.f7245g = true;
            }
            z6 = false;
        } else {
            if (this.f7245g || this.f7243f != i6) {
                this.f7245g = false;
                this.f7243f = Math.max(0, i6);
            }
            z6 = false;
        }
        if (z6) {
            m8768c1(z5);
        }
    }

    /* renamed from: M0 */
    public void m8793M0(int i6) {
        this.f7233a = i6;
    }

    /* renamed from: N0 */
    public void m8794N0(int i6) {
        this.f7241e = i6;
    }

    /* renamed from: O0 */
    public void m8795O0(boolean z5) {
        this.f7217K = z5;
    }

    /* renamed from: P0 */
    public void m8796P0(int i6) {
        if (i6 == 1 || i6 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i6 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f7216J && i6 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i6);
            return;
        }
        int i7 = (i6 == 6 && this.f7235b && m8775n0(i6) <= this.f7211E) ? 3 : i6;
        WeakReference<V> weakReference = this.f7229W;
        if (weakReference == null || weakReference.get() == null) {
            m8797Q0(i6);
        } else {
            V v5 = this.f7229W.get();
            m8736A0(v5, new RunnableC1567a(v5, i7));
        }
    }

    /* renamed from: Q0 */
    void m8797Q0(int i6) {
        V v5;
        if (this.f7219M == i6) {
            return;
        }
        this.f7219M = i6;
        if (i6 == 4 || i6 == 3 || i6 == 6 || (this.f7216J && i6 == 5)) {
            this.f7220N = i6;
        }
        WeakReference<V> weakReference = this.f7229W;
        if (weakReference == null || (v5 = weakReference.get()) == null) {
            return;
        }
        if (i6 == 3) {
            m8766b1(true);
        } else if (i6 == 6 || i6 == 5 || i6 == 4) {
            m8766b1(false);
        }
        m8764a1(i6, true);
        for (int i7 = 0; i7 < this.f7232Z.size(); i7++) {
            this.f7232Z.get(i7).mo8820c(v5, i6);
        }
        m8760Y0();
    }

    /* renamed from: S0 */
    public boolean m8798S0(long j6, float f6) {
        return false;
    }

    /* renamed from: U0 */
    boolean m8799U0(View view, float f6) {
        if (this.f7217K) {
            return true;
        }
        if (m8810t0() && view.getTop() >= this.f7214H) {
            return Math.abs((((float) view.getTop()) + (f6 * this.f7225S)) - ((float) this.f7214H)) / ((float) m8765b0()) > 0.5f;
        }
        return false;
    }

    /* renamed from: V0 */
    public boolean m8800V0() {
        return false;
    }

    /* renamed from: W0 */
    public boolean m8801W0() {
        return true;
    }

    /* renamed from: Y */
    public void m8802Y(AbstractC1572f abstractC1572f) {
        if (this.f7232Z.contains(abstractC1572f)) {
            return;
        }
        this.f7232Z.add(abstractC1572f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: g */
    public void mo2734g(CoordinatorLayout.C0459e c0459e) {
        super.mo2734g(c0459e);
        this.f7229W = null;
        this.f7221O = null;
    }

    /* renamed from: i0 */
    void m8803i0(int i6) {
        V v5 = this.f7229W.get();
        if (v5 == null || this.f7232Z.isEmpty()) {
            return;
        }
        float m8767c0 = m8767c0(i6);
        for (int i7 = 0; i7 < this.f7232Z.size(); i7++) {
            this.f7232Z.get(i7).mo8819b(v5, m8767c0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: j */
    public void mo2737j() {
        super.mo2737j();
        this.f7229W = null;
        this.f7221O = null;
    }

    /* renamed from: j0 */
    View m8804j0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (C0664b1.m3596Z(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View m8804j0 = m8804j0(viewGroup.getChildAt(i6));
                if (m8804j0 != null) {
                    return m8804j0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: k */
    public boolean mo2738k(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        C3483d c3483d;
        if (!v5.isShown() || !this.f7218L) {
            this.f7222P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m8780y0();
        }
        if (this.f7234a0 == null) {
            this.f7234a0 = VelocityTracker.obtain();
        }
        this.f7234a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x5 = (int) motionEvent.getX();
            this.f7238c0 = (int) motionEvent.getY();
            if (this.f7219M != 2) {
                WeakReference<View> weakReference = this.f7231Y;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.m2705F(view, x5, this.f7238c0)) {
                    this.f7236b0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f7240d0 = true;
                }
            }
            this.f7222P = this.f7236b0 == -1 && !coordinatorLayout.m2705F(v5, x5, this.f7238c0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f7240d0 = false;
            this.f7236b0 = -1;
            if (this.f7222P) {
                this.f7222P = false;
                return false;
            }
        }
        if (!this.f7222P && (c3483d = this.f7221O) != null && c3483d.m17260Q(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f7231Y;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f7222P || this.f7219M == 1 || coordinatorLayout.m2705F(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f7221O == null || Math.abs(((float) this.f7238c0) - motionEvent.getY()) <= ((float) this.f7221O.m17249A())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6 A[LOOP:0: B:34:0x00de->B:36:0x00e6, LOOP_END] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo2739l(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, int r7) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo2739l(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    /* renamed from: l0 */
    public int m8805l0() {
        if (this.f7235b) {
            return this.f7211E;
        }
        return Math.max(this.f7210D, this.f7258s ? 0 : this.f7263x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: m */
    public boolean mo2740m(CoordinatorLayout coordinatorLayout, V v5, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v5.getLayoutParams();
        v5.measure(m8774k0(i6, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, this.f7251l, marginLayoutParams.width), m8774k0(i8, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, this.f7252m, marginLayoutParams.height));
        return true;
    }

    /* renamed from: m0 */
    public int m8806m0() {
        return this.f7219M;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: o */
    public boolean mo2742o(CoordinatorLayout coordinatorLayout, V v5, View view, float f6, float f7) {
        WeakReference<View> weakReference;
        if (m8811v0() && (weakReference = this.f7231Y) != null && view == weakReference.get()) {
            return this.f7219M != 3 || super.mo2742o(coordinatorLayout, v5, view, f6, f7);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: q */
    public void mo2744q(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int[] iArr, int i8) {
        int i9;
        if (i8 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f7231Y;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!m8811v0() || view == view2) {
            int top = v5.getTop();
            int i10 = top - i7;
            if (i7 > 0) {
                if (i10 < m8805l0()) {
                    int m8805l0 = top - m8805l0();
                    iArr[1] = m8805l0;
                    C0664b1.m3608f0(v5, -m8805l0);
                    i9 = 3;
                    m8797Q0(i9);
                } else {
                    if (!this.f7218L) {
                        return;
                    }
                    iArr[1] = i7;
                    C0664b1.m3608f0(v5, -i7);
                    m8797Q0(1);
                }
            } else if (i7 < 0 && !view.canScrollVertically(-1)) {
                if (i10 > this.f7214H && !m8769d0()) {
                    int i11 = top - this.f7214H;
                    iArr[1] = i11;
                    C0664b1.m3608f0(v5, -i11);
                    i9 = 4;
                    m8797Q0(i9);
                } else {
                    if (!this.f7218L) {
                        return;
                    }
                    iArr[1] = i7;
                    C0664b1.m3608f0(v5, -i7);
                    m8797Q0(1);
                }
            }
            m8803i0(v5.getTop());
            this.f7223Q = i7;
            this.f7224R = true;
        }
    }

    /* renamed from: q0 */
    public boolean m8807q0() {
        return this.f7235b;
    }

    /* renamed from: r0 */
    public boolean m8808r0() {
        return this.f7254o;
    }

    /* renamed from: s0 */
    public boolean m8809s0() {
        return this.f7216J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: t */
    public void mo2747t(CoordinatorLayout coordinatorLayout, V v5, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
    }

    /* renamed from: t0 */
    public boolean m8810t0() {
        return true;
    }

    /* renamed from: v0 */
    public boolean m8811v0() {
        return true;
    }

    /* renamed from: w0 */
    public void m8812w0(AbstractC1572f abstractC1572f) {
        this.f7232Z.remove(abstractC1572f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: x */
    public void mo2751x(CoordinatorLayout coordinatorLayout, V v5, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo2751x(coordinatorLayout, v5, savedState.m4322f());
        m8781z0(savedState);
        int i6 = savedState.f7266g;
        if (i6 == 1 || i6 == 2) {
            i6 = 4;
        }
        this.f7219M = i6;
        this.f7220N = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: y */
    public Parcelable mo2752y(CoordinatorLayout coordinatorLayout, V v5) {
        return new SavedState(super.mo2752y(coordinatorLayout, v5), (BottomSheetBehavior<?>) this);
    }
}
