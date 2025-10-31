package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.C0502a;
import androidx.core.graphics.C0529c;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.C0752r;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;
import p161y.C3483d;
import p161y.InterfaceC3482c;
import p167z.C3491a;
import p167z.C3492b;
import p167z.C3493c;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements InterfaceC3482c {

    /* renamed from: P */
    private static final int[] f3593P = {R.attr.colorPrimaryDark};

    /* renamed from: Q */
    static final int[] f3594Q = {R.attr.layout_gravity};

    /* renamed from: R */
    static final boolean f3595R;

    /* renamed from: S */
    private static final boolean f3596S;

    /* renamed from: T */
    private static boolean f3597T;

    /* renamed from: A */
    private Drawable f3598A;

    /* renamed from: B */
    private Drawable f3599B;

    /* renamed from: C */
    private Drawable f3600C;

    /* renamed from: D */
    private CharSequence f3601D;

    /* renamed from: E */
    private CharSequence f3602E;

    /* renamed from: F */
    private Object f3603F;

    /* renamed from: G */
    private boolean f3604G;

    /* renamed from: H */
    private Drawable f3605H;

    /* renamed from: I */
    private Drawable f3606I;

    /* renamed from: J */
    private Drawable f3607J;

    /* renamed from: K */
    private Drawable f3608K;

    /* renamed from: L */
    private final ArrayList<View> f3609L;

    /* renamed from: M */
    private Rect f3610M;

    /* renamed from: N */
    private Matrix f3611N;

    /* renamed from: O */
    private final InterfaceC0640f0 f3612O;

    /* renamed from: c */
    private final C0841d f3613c;

    /* renamed from: f */
    private float f3614f;

    /* renamed from: g */
    private int f3615g;

    /* renamed from: h */
    private int f3616h;

    /* renamed from: i */
    private float f3617i;

    /* renamed from: j */
    private Paint f3618j;

    /* renamed from: k */
    private final C3483d f3619k;

    /* renamed from: l */
    private final C3483d f3620l;

    /* renamed from: m */
    private final C0843f f3621m;

    /* renamed from: n */
    private final C0843f f3622n;

    /* renamed from: o */
    private int f3623o;

    /* renamed from: p */
    private boolean f3624p;

    /* renamed from: q */
    private boolean f3625q;

    /* renamed from: r */
    private int f3626r;

    /* renamed from: s */
    private int f3627s;

    /* renamed from: t */
    private int f3628t;

    /* renamed from: u */
    private int f3629u;

    /* renamed from: v */
    private boolean f3630v;

    /* renamed from: w */
    private InterfaceC0842e f3631w;

    /* renamed from: x */
    private List<InterfaceC0842e> f3632x;

    /* renamed from: y */
    private float f3633y;

    /* renamed from: z */
    private float f3634z;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f3635a;

        /* renamed from: b */
        float f3636b;

        /* renamed from: c */
        boolean f3637c;

        /* renamed from: d */
        int f3638d;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f3635a = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3635a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f3594Q);
            this.f3635a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3635a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3635a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f3635a = 0;
            this.f3635a = layoutParams.f3635a;
        }
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0837a();

        /* renamed from: g */
        int f3639g;

        /* renamed from: h */
        int f3640h;

        /* renamed from: i */
        int f3641i;

        /* renamed from: j */
        int f3642j;

        /* renamed from: k */
        int f3643k;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$SavedState$a */
        class C0837a implements Parcelable.ClassLoaderCreator<SavedState> {
            C0837a() {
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
            this.f3639g = 0;
            this.f3639g = parcel.readInt();
            this.f3640h = parcel.readInt();
            this.f3641i = parcel.readInt();
            this.f3642j = parcel.readInt();
            this.f3643k = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f3639g = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f3639g);
            parcel.writeInt(this.f3640h);
            parcel.writeInt(this.f3641i);
            parcel.writeInt(this.f3642j);
            parcel.writeInt(this.f3643k);
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    class C0838a implements InterfaceC0640f0 {
        C0838a() {
        }

        @Override // androidx.core.view.accessibility.InterfaceC0640f0
        /* renamed from: a */
        public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
            if (!DrawerLayout.this.m4340A(view) || DrawerLayout.this.m4363p(view) == 2) {
                return false;
            }
            DrawerLayout.this.m4352d(view);
            return true;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    class ViewOnApplyWindowInsetsListenerC0839b implements View.OnApplyWindowInsetsListener {
        ViewOnApplyWindowInsetsListenerC0839b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    class C0840c extends C0623a {

        /* renamed from: d */
        private final Rect f3646d = new Rect();

        C0840c() {
        }

        /* renamed from: n */
        private void m4371n(C0634c0 c0634c0, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (DrawerLayout.m4339y(childAt)) {
                    c0634c0.m3454c(childAt);
                }
            }
        }

        /* renamed from: o */
        private void m4372o(C0634c0 c0634c0, C0634c0 c0634c02) {
            Rect rect = this.f3646d;
            c0634c02.m3471n(rect);
            c0634c0.m3448Y(rect);
            c0634c0.m3434G0(c0634c02.m3442N());
            c0634c0.m3479r0(c0634c02.m3485v());
            c0634c0.m3455c0(c0634c02.m3475p());
            c0634c0.m3461g0(c0634c02.m3478r());
            c0634c0.m3462h0(c0634c02.m3431F());
            c0634c0.m3467k0(c0634c02.m3435H());
            c0634c0.m3446V(c0634c02.m3423B());
            c0634c0.m3492z0(c0634c02.m3440L());
            c0634c0.m3450a(c0634c02.m3466k());
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: a */
        public boolean mo3367a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo3367a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View m4361n = DrawerLayout.this.m4361n();
            if (m4361n == null) {
                return true;
            }
            CharSequence m4364q = DrawerLayout.this.m4364q(DrawerLayout.this.m4365r(m4361n));
            if (m4364q == null) {
                return true;
            }
            text.add(m4364q);
            return true;
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: f */
        public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo3370f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            if (DrawerLayout.f3595R) {
                super.mo3371g(view, c0634c0);
            } else {
                C0634c0 m3410Q = C0634c0.m3410Q(c0634c0);
                super.mo3371g(view, m3410Q);
                c0634c0.m3424B0(view);
                Object m3569K = C0664b1.m3569K(view);
                if (m3569K instanceof View) {
                    c0634c0.m3483t0((View) m3569K);
                }
                m4372o(c0634c0, m3410Q);
                m3410Q.m3444S();
                m4371n(c0634c0, (ViewGroup) view);
            }
            c0634c0.m3455c0("androidx.drawerlayout.widget.DrawerLayout");
            c0634c0.m3465j0(false);
            c0634c0.m3467k0(false);
            c0634c0.m3445T(C0634c0.a.f3367e);
            c0634c0.m3445T(C0634c0.a.f3368f);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: i */
        public boolean mo3373i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f3595R || DrawerLayout.m4339y(view)) {
                return super.mo3373i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    static final class C0841d extends C0623a {
        C0841d() {
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            if (DrawerLayout.m4339y(view)) {
                return;
            }
            c0634c0.m3483t0(null);
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    public interface InterfaceC0842e {
        /* renamed from: a */
        void m4373a(int i6);

        /* renamed from: b */
        void m4374b(View view, float f6);

        /* renamed from: c */
        void m4375c(View view);

        /* renamed from: d */
        void m4376d(View view);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    private class C0843f extends C3483d.c {

        /* renamed from: a */
        private final int f3648a;

        /* renamed from: b */
        private C3483d f3649b;

        /* renamed from: c */
        private final Runnable f3650c = new a();

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0843f.this.m4389o();
            }
        }

        C0843f(int i6) {
            this.f3648a = i6;
        }

        /* renamed from: n */
        private void m4377n() {
            View m4359l = DrawerLayout.this.m4359l(this.f3648a == 3 ? 5 : 3);
            if (m4359l != null) {
                DrawerLayout.this.m4352d(m4359l);
            }
        }

        @Override // p161y.C3483d.c
        /* renamed from: a */
        public int mo4378a(View view, int i6, int i7) {
            int width;
            int width2;
            if (DrawerLayout.this.m4351c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i6, width));
        }

        @Override // p161y.C3483d.c
        /* renamed from: b */
        public int mo4379b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // p161y.C3483d.c
        /* renamed from: d */
        public int mo4380d(View view) {
            if (DrawerLayout.this.m4341B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p161y.C3483d.c
        /* renamed from: f */
        public void mo4381f(int i6, int i7) {
            DrawerLayout drawerLayout;
            int i8;
            if ((i6 & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i8 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i8 = 5;
            }
            View m4359l = drawerLayout.m4359l(i8);
            if (m4359l == null || DrawerLayout.this.m4363p(m4359l) != 0) {
                return;
            }
            this.f3649b.m17265c(m4359l, i7);
        }

        @Override // p161y.C3483d.c
        /* renamed from: g */
        public boolean mo4382g(int i6) {
            return false;
        }

        @Override // p161y.C3483d.c
        /* renamed from: h */
        public void mo4383h(int i6, int i7) {
            DrawerLayout.this.postDelayed(this.f3650c, 160L);
        }

        @Override // p161y.C3483d.c
        /* renamed from: i */
        public void mo4384i(View view, int i6) {
            ((LayoutParams) view.getLayoutParams()).f3637c = false;
            m4377n();
        }

        @Override // p161y.C3483d.c
        /* renamed from: j */
        public void mo4385j(int i6) {
            DrawerLayout.this.m4348P(i6, this.f3649b.m17270w());
        }

        @Override // p161y.C3483d.c
        /* renamed from: k */
        public void mo4386k(View view, int i6, int i7, int i8, int i9) {
            float width = (DrawerLayout.this.m4351c(view, 3) ? i6 + r3 : DrawerLayout.this.getWidth() - i6) / view.getWidth();
            DrawerLayout.this.m4347M(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p161y.C3483d.c
        /* renamed from: l */
        public void mo4387l(View view, float f6, float f7) {
            int i6;
            float m4366s = DrawerLayout.this.m4366s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m4351c(view, 3)) {
                i6 = (f6 > 0.0f || (f6 == 0.0f && m4366s > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f6 < 0.0f || (f6 == 0.0f && m4366s > 0.5f)) {
                    width2 -= width;
                }
                i6 = width2;
            }
            this.f3649b.m17259P(i6, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p161y.C3483d.c
        /* renamed from: m */
        public boolean mo4388m(View view, int i6) {
            return DrawerLayout.this.m4341B(view) && DrawerLayout.this.m4351c(view, this.f3648a) && DrawerLayout.this.m4363p(view) == 0;
        }

        /* renamed from: o */
        void m4389o() {
            View m4359l;
            int width;
            int m17272y = this.f3649b.m17272y();
            boolean z5 = this.f3648a == 3;
            if (z5) {
                m4359l = DrawerLayout.this.m4359l(3);
                width = (m4359l != null ? -m4359l.getWidth() : 0) + m17272y;
            } else {
                m4359l = DrawerLayout.this.m4359l(5);
                width = DrawerLayout.this.getWidth() - m17272y;
            }
            if (m4359l != null) {
                if (((!z5 || m4359l.getLeft() >= width) && (z5 || m4359l.getLeft() <= width)) || DrawerLayout.this.m4363p(m4359l) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) m4359l.getLayoutParams();
                this.f3649b.m17261R(m4359l, width, m4359l.getTop());
                layoutParams.f3637c = true;
                DrawerLayout.this.invalidate();
                m4377n();
                DrawerLayout.this.m4350b();
            }
        }

        /* renamed from: p */
        public void m4390p() {
            DrawerLayout.this.removeCallbacks(this.f3650c);
        }

        /* renamed from: q */
        public void m4391q(C3483d c3483d) {
            this.f3649b = c3483d;
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f3595R = true;
        f3596S = true;
        f3597T = i6 >= 29;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3491a.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f3613c = new C0841d();
        this.f3616h = -1728053248;
        this.f3618j = new Paint();
        this.f3625q = true;
        this.f3626r = 3;
        this.f3627s = 3;
        this.f3628t = 3;
        this.f3629u = 3;
        this.f3605H = null;
        this.f3606I = null;
        this.f3607J = null;
        this.f3608K = null;
        this.f3612O = new C0838a();
        setDescendantFocusability(262144);
        float f6 = getResources().getDisplayMetrics().density;
        this.f3615g = (int) ((64.0f * f6) + 0.5f);
        float f7 = f6 * 400.0f;
        C0843f c0843f = new C0843f(3);
        this.f3621m = c0843f;
        C0843f c0843f2 = new C0843f(5);
        this.f3622n = c0843f2;
        C3483d m17241o = C3483d.m17241o(this, 1.0f, c0843f);
        this.f3619k = m17241o;
        m17241o.m17257N(1);
        m17241o.m17258O(f7);
        c0843f.m4391q(m17241o);
        C3483d m17241o2 = C3483d.m17241o(this, 1.0f, c0843f2);
        this.f3620l = m17241o2;
        m17241o2.m17257N(2);
        m17241o2.m17258O(f7);
        c0843f2.m4391q(m17241o2);
        setFocusableInTouchMode(true);
        C0664b1.m3560F0(this, 1);
        C0664b1.m3638u0(this, new C0840c());
        setMotionEventSplittingEnabled(false);
        if (C0664b1.m3551B(this)) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0839b());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f3593P);
            try {
                this.f3598A = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C3493c.DrawerLayout, i6, 0);
        try {
            int i7 = C3493c.DrawerLayout_elevation;
            this.f3614f = obtainStyledAttributes2.hasValue(i7) ? obtainStyledAttributes2.getDimension(i7, 0.0f) : getResources().getDimension(C3492b.def_drawer_elevation);
            obtainStyledAttributes2.recycle();
            this.f3609L = new ArrayList<>();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    /* renamed from: D */
    private boolean m4326D(float f6, float f7, View view) {
        if (this.f3610M == null) {
            this.f3610M = new Rect();
        }
        view.getHitRect(this.f3610M);
        return this.f3610M.contains((int) f6, (int) f7);
    }

    /* renamed from: E */
    private void m4327E(Drawable drawable, int i6) {
        if (drawable == null || !C0537a.m3104h(drawable)) {
            return;
        }
        C0537a.m3109m(drawable, i6);
    }

    /* renamed from: J */
    private Drawable m4328J() {
        int m3557E = C0664b1.m3557E(this);
        if (m3557E == 0) {
            Drawable drawable = this.f3605H;
            if (drawable != null) {
                m4327E(drawable, m3557E);
                return this.f3605H;
            }
        } else {
            Drawable drawable2 = this.f3606I;
            if (drawable2 != null) {
                m4327E(drawable2, m3557E);
                return this.f3606I;
            }
        }
        return this.f3607J;
    }

    /* renamed from: K */
    private Drawable m4329K() {
        int m3557E = C0664b1.m3557E(this);
        if (m3557E == 0) {
            Drawable drawable = this.f3606I;
            if (drawable != null) {
                m4327E(drawable, m3557E);
                return this.f3606I;
            }
        } else {
            Drawable drawable2 = this.f3605H;
            if (drawable2 != null) {
                m4327E(drawable2, m3557E);
                return this.f3605H;
            }
        }
        return this.f3608K;
    }

    /* renamed from: L */
    private void m4330L() {
        if (f3596S) {
            return;
        }
        this.f3599B = m4328J();
        this.f3600C = m4329K();
    }

    /* renamed from: N */
    private void m4331N(View view) {
        C0634c0.a aVar = C0634c0.a.f3387y;
        C0664b1.m3626o0(view, aVar.m3494b());
        if (!m4340A(view) || m4363p(view) == 2) {
            return;
        }
        C0664b1.m3630q0(view, aVar, null, this.f3612O);
    }

    /* renamed from: O */
    private void m4332O(View view, boolean z5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C0664b1.m3560F0(childAt, ((z5 || m4341B(childAt)) && !(z5 && childAt == view)) ? 4 : 1);
        }
    }

    /* renamed from: k */
    private boolean m4333k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent m4334t = m4334t(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(m4334t);
            m4334t.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    /* renamed from: t */
    private MotionEvent m4334t(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f3611N == null) {
                this.f3611N = new Matrix();
            }
            matrix.invert(this.f3611N);
            obtain.transform(this.f3611N);
        }
        return obtain;
    }

    /* renamed from: u */
    static String m4335u(int i6) {
        return (i6 & 3) == 3 ? "LEFT" : (i6 & 5) == 5 ? "RIGHT" : Integer.toHexString(i6);
    }

    /* renamed from: v */
    private static boolean m4336v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: w */
    private boolean m4337w() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((LayoutParams) getChildAt(i6).getLayoutParams()).f3637c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m4338x() {
        return m4361n() != null;
    }

    /* renamed from: y */
    static boolean m4339y(View view) {
        return (C0664b1.m3553C(view) == 4 || C0664b1.m3553C(view) == 2) ? false : true;
    }

    /* renamed from: A */
    public boolean m4340A(View view) {
        if (m4341B(view)) {
            return (((LayoutParams) view.getLayoutParams()).f3638d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: B */
    boolean m4341B(View view) {
        int m4035b = C0752r.m4035b(((LayoutParams) view.getLayoutParams()).f3635a, C0664b1.m3557E(view));
        return ((m4035b & 3) == 0 && (m4035b & 5) == 0) ? false : true;
    }

    /* renamed from: C */
    public boolean m4342C(View view) {
        if (m4341B(view)) {
            return ((LayoutParams) view.getLayoutParams()).f3636b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: F */
    void m4343F(View view, float f6) {
        float m4366s = m4366s(view);
        float width = view.getWidth();
        int i6 = ((int) (width * f6)) - ((int) (m4366s * width));
        if (!m4351c(view, 3)) {
            i6 = -i6;
        }
        view.offsetLeftAndRight(i6);
        m4347M(view, f6);
    }

    /* renamed from: G */
    public void m4344G(View view) {
        m4345H(view, true);
    }

    /* renamed from: H */
    public void m4345H(View view, boolean z5) {
        if (!m4341B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f3625q) {
            layoutParams.f3636b = 1.0f;
            layoutParams.f3638d = 1;
            m4332O(view, true);
            m4331N(view);
        } else if (z5) {
            layoutParams.f3638d |= 2;
            if (m4351c(view, 3)) {
                this.f3619k.m17261R(view, 0, view.getTop());
            } else {
                this.f3620l.m17261R(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m4343F(view, 1.0f);
            m4348P(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: I */
    public void m4346I(InterfaceC0842e interfaceC0842e) {
        List<InterfaceC0842e> list;
        if (interfaceC0842e == null || (list = this.f3632x) == null) {
            return;
        }
        list.remove(interfaceC0842e);
    }

    /* renamed from: M */
    void m4347M(View view, float f6) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f6 == layoutParams.f3636b) {
            return;
        }
        layoutParams.f3636b = f6;
        m4358j(view, f6);
    }

    /* renamed from: P */
    void m4348P(int i6, View view) {
        int i7;
        int m17250B = this.f3619k.m17250B();
        int m17250B2 = this.f3620l.m17250B();
        if (m17250B == 1 || m17250B2 == 1) {
            i7 = 1;
        } else {
            i7 = 2;
            if (m17250B != 2 && m17250B2 != 2) {
                i7 = 0;
            }
        }
        if (view != null && i6 == 0) {
            float f6 = ((LayoutParams) view.getLayoutParams()).f3636b;
            if (f6 == 0.0f) {
                m4356h(view);
            } else if (f6 == 1.0f) {
                m4357i(view);
            }
        }
        if (i7 != this.f3623o) {
            this.f3623o = i7;
            List<InterfaceC0842e> list = this.f3632x;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3632x.get(size).m4373a(i7);
                }
            }
        }
    }

    /* renamed from: a */
    public void m4349a(InterfaceC0842e interfaceC0842e) {
        if (interfaceC0842e == null) {
            return;
        }
        if (this.f3632x == null) {
            this.f3632x = new ArrayList();
        }
        this.f3632x.add(interfaceC0842e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z5 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (!m4341B(childAt)) {
                this.f3609L.add(childAt);
            } else if (m4340A(childAt)) {
                childAt.addFocusables(arrayList, i6, i7);
                z5 = true;
            }
        }
        if (!z5) {
            int size = this.f3609L.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = this.f3609L.get(i9);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i6, i7);
                }
            }
        }
        this.f3609L.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        C0664b1.m3560F0(view, (m4360m() != null || m4341B(view)) ? 4 : 1);
        if (f3595R) {
            return;
        }
        C0664b1.m3638u0(view, this.f3613c);
    }

    /* renamed from: b */
    void m4350b() {
        if (this.f3630v) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).dispatchTouchEvent(obtain);
        }
        obtain.recycle();
        this.f3630v = true;
    }

    /* renamed from: c */
    boolean m4351c(View view, int i6) {
        return (m4365r(view) & i6) == i6;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            f6 = Math.max(f6, ((LayoutParams) getChildAt(i6).getLayoutParams()).f3636b);
        }
        this.f3617i = f6;
        boolean m17268n = this.f3619k.m17268n(true);
        boolean m17268n2 = this.f3620l.m17268n(true);
        if (m17268n || m17268n2) {
            C0664b1.m3620l0(this);
        }
    }

    /* renamed from: d */
    public void m4352d(View view) {
        m4353e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f3617i <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt = getChildAt(i6);
            if (m4326D(x5, y5, childAt) && !m4367z(childAt) && m4333k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        Drawable drawable;
        int height = getHeight();
        boolean m4367z = m4367z(view);
        int width = getWidth();
        int save = canvas.save();
        int i6 = 0;
        if (m4367z) {
            int childCount = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt != view && childAt.getVisibility() == 0 && m4336v(childAt) && m4341B(childAt) && childAt.getHeight() >= height) {
                    if (m4351c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i7) {
                            i7 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i7, 0, width, getHeight());
            i6 = i7;
        }
        boolean drawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(save);
        float f6 = this.f3617i;
        if (f6 <= 0.0f || !m4367z) {
            if (this.f3599B != null && m4351c(view, 3)) {
                int intrinsicWidth = this.f3599B.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(right2 / this.f3619k.m17272y(), 1.0f));
                this.f3599B.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f3599B.setAlpha((int) (max * 255.0f));
                drawable = this.f3599B;
            } else if (this.f3600C != null && m4351c(view, 5)) {
                int intrinsicWidth2 = this.f3600C.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f3620l.m17272y(), 1.0f));
                this.f3600C.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
                this.f3600C.setAlpha((int) (max2 * 255.0f));
                drawable = this.f3600C;
            }
            drawable.draw(canvas);
        } else {
            this.f3618j.setColor((this.f3616h & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * f6)) << 24));
            canvas.drawRect(i6, 0.0f, width, getHeight(), this.f3618j);
        }
        return drawChild;
    }

    /* renamed from: e */
    public void m4353e(View view, boolean z5) {
        C3483d c3483d;
        int width;
        if (!m4341B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.f3625q) {
            layoutParams.f3636b = 0.0f;
            layoutParams.f3638d = 0;
        } else if (z5) {
            layoutParams.f3638d |= 4;
            if (m4351c(view, 3)) {
                c3483d = this.f3619k;
                width = -view.getWidth();
            } else {
                c3483d = this.f3620l;
                width = getWidth();
            }
            c3483d.m17261R(view, width, view.getTop());
        } else {
            m4343F(view, 0.0f);
            m4348P(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m4354f() {
        m4355g(false);
    }

    /* renamed from: g */
    void m4355g(boolean z5) {
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m4341B(childAt) && (!z5 || layoutParams.f3637c)) {
                z6 |= m4351c(childAt, 3) ? this.f3619k.m17261R(childAt, -childAt.getWidth(), childAt.getTop()) : this.f3620l.m17261R(childAt, getWidth(), childAt.getTop());
                layoutParams.f3637c = false;
            }
        }
        this.f3621m.m4390p();
        this.f3622n.m4390p();
        if (z6) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (f3596S) {
            return this.f3614f;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3598A;
    }

    /* renamed from: h */
    void m4356h(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f3638d & 1) == 1) {
            layoutParams.f3638d = 0;
            List<InterfaceC0842e> list = this.f3632x;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3632x.get(size).m4376d(view);
                }
            }
            m4332O(view, false);
            m4331N(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: i */
    void m4357i(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f3638d & 1) == 0) {
            layoutParams.f3638d = 1;
            List<InterfaceC0842e> list = this.f3632x;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f3632x.get(size).m4375c(view);
                }
            }
            m4332O(view, true);
            m4331N(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: j */
    void m4358j(View view, float f6) {
        List<InterfaceC0842e> list = this.f3632x;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f3632x.get(size).m4374b(view, f6);
            }
        }
    }

    /* renamed from: l */
    View m4359l(int i6) {
        int m4035b = C0752r.m4035b(i6, C0664b1.m3557E(this)) & 7;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((m4365r(childAt) & 7) == m4035b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    View m4360m() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((LayoutParams) childAt.getLayoutParams()).f3638d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    View m4361n() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (m4341B(childAt) && m4342C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: o */
    public int m4362o(int i6) {
        int m3557E = C0664b1.m3557E(this);
        if (i6 == 3) {
            int i7 = this.f3626r;
            if (i7 != 3) {
                return i7;
            }
            int i8 = m3557E == 0 ? this.f3628t : this.f3629u;
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        if (i6 == 5) {
            int i9 = this.f3627s;
            if (i9 != 3) {
                return i9;
            }
            int i10 = m3557E == 0 ? this.f3629u : this.f3628t;
            if (i10 != 3) {
                return i10;
            }
            return 0;
        }
        if (i6 == 8388611) {
            int i11 = this.f3628t;
            if (i11 != 3) {
                return i11;
            }
            int i12 = m3557E == 0 ? this.f3626r : this.f3627s;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i6 != 8388613) {
            return 0;
        }
        int i13 = this.f3629u;
        if (i13 != 3) {
            return i13;
        }
        int i14 = m3557E == 0 ? this.f3627s : this.f3626r;
        if (i14 != 3) {
            return i14;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3625q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3625q = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3604G || this.f3598A == null) {
            return;
        }
        Object obj = this.f3603F;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f3598A.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f3598A.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 != 3) goto L13;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            y.d r1 = r6.f3619k
            boolean r1 = r1.m17260Q(r7)
            y.d r2 = r6.f3620l
            boolean r2 = r2.m17260Q(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L38
            if (r0 == r2) goto L31
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L1e
            if (r0 == r4) goto L31
            goto L36
        L1e:
            y.d r7 = r6.f3619k
            boolean r7 = r7.m17266e(r4)
            if (r7 == 0) goto L36
            androidx.drawerlayout.widget.DrawerLayout$f r7 = r6.f3621m
            r7.m4390p()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = r6.f3622n
            r7.m4390p()
            goto L36
        L31:
            r6.m4355g(r2)
            r6.f3630v = r3
        L36:
            r7 = 0
            goto L60
        L38:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f3633y = r0
            r6.f3634z = r7
            float r4 = r6.f3617i
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
            y.d r4 = r6.f3619k
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.m17269u(r0, r7)
            if (r7 == 0) goto L5d
            boolean r7 = r6.m4367z(r7)
            if (r7 == 0) goto L5d
            r7 = 1
            goto L5e
        L5d:
            r7 = 0
        L5e:
            r6.f3630v = r3
        L60:
            if (r1 != 0) goto L70
            if (r7 != 0) goto L70
            boolean r7 = r6.m4337w()
            if (r7 != 0) goto L70
            boolean r7 = r6.f3630v
            if (r7 == 0) goto L6f
            goto L70
        L6f:
            r2 = 0
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 != 4 || !m4338x()) {
            return super.onKeyDown(i6, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            return super.onKeyUp(i6, keyEvent);
        }
        View m4361n = m4361n();
        if (m4361n != null && m4363p(m4361n) == 0) {
            m4354f();
        }
        return m4361n != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        WindowInsets rootWindowInsets;
        float f6;
        int i10;
        int measuredHeight;
        int i11;
        int i12;
        this.f3624p = true;
        int i13 = i8 - i6;
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m4367z(childAt)) {
                    int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i15, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i15, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (m4351c(childAt, 3)) {
                        float f7 = measuredWidth;
                        i10 = (-measuredWidth) + ((int) (layoutParams.f3636b * f7));
                        f6 = (measuredWidth + i10) / f7;
                    } else {
                        float f8 = measuredWidth;
                        f6 = (i13 - r11) / f8;
                        i10 = i13 - ((int) (layoutParams.f3636b * f8));
                    }
                    boolean z6 = f6 != layoutParams.f3636b;
                    int i16 = layoutParams.f3635a & 112;
                    if (i16 != 16) {
                        if (i16 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            i11 = measuredWidth + i10;
                            i12 = measuredHeight2 + measuredHeight;
                        } else {
                            int i17 = i9 - i7;
                            measuredHeight = (i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight();
                            i11 = measuredWidth + i10;
                            i12 = i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        childAt.layout(i10, measuredHeight, i11, i12);
                    } else {
                        int i18 = i9 - i7;
                        int i19 = (i18 - measuredHeight2) / 2;
                        int i20 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i19 < i20) {
                            i19 = i20;
                        } else {
                            int i21 = i19 + measuredHeight2;
                            int i22 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i21 > i18 - i22) {
                                i19 = (i18 - i22) - measuredHeight2;
                            }
                        }
                        childAt.layout(i10, i19, measuredWidth + i10, measuredHeight2 + i19);
                    }
                    if (z6) {
                        m4347M(childAt, f6);
                    }
                    int i23 = layoutParams.f3636b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i23) {
                        childAt.setVisibility(i23);
                    }
                }
            }
        }
        if (f3597T && (rootWindowInsets = getRootWindowInsets()) != null) {
            C0529c m3891h = C0708i3.m3882w(rootWindowInsets).m3891h();
            C3483d c3483d = this.f3619k;
            c3483d.m17256M(Math.max(c3483d.m17271x(), m3891h.f3174a));
            C3483d c3483d2 = this.f3620l;
            c3483d2.m17256M(Math.max(c3483d2.m17271x(), m3891h.f3176c));
        }
        this.f3624p = false;
        this.f3625q = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z5 = this.f3603F != null && C0664b1.m3551B(this);
        int m3557E = C0664b1.m3557E(this);
        int childCount = getChildCount();
        boolean z6 = false;
        boolean z7 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z5) {
                    int m4035b = C0752r.m4035b(layoutParams.f3635a, m3557E);
                    boolean m3551B = C0664b1.m3551B(childAt);
                    WindowInsets windowInsets = (WindowInsets) this.f3603F;
                    if (m3551B) {
                        if (m4035b == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (m4035b == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        if (m4035b == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (m4035b == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (m4367z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!m4341B(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f3596S) {
                        float m3645y = C0664b1.m3645y(childAt);
                        float f6 = this.f3614f;
                        if (m3645y != f6) {
                            C0664b1.m3554C0(childAt, f6);
                        }
                    }
                    int m4365r = m4365r(childAt) & 7;
                    boolean z8 = m4365r == 3;
                    if ((z8 && z6) || (!z8 && z7)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m4335u(m4365r) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z8) {
                        z6 = true;
                    } else {
                        z7 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i6, this.f3615g + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i7, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View m4359l;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        int i6 = savedState.f3639g;
        if (i6 != 0 && (m4359l = m4359l(i6)) != null) {
            m4344G(m4359l);
        }
        int i7 = savedState.f3640h;
        if (i7 != 3) {
            setDrawerLockMode(i7, 3);
        }
        int i8 = savedState.f3641i;
        if (i8 != 3) {
            setDrawerLockMode(i8, 5);
        }
        int i9 = savedState.f3642j;
        if (i9 != 3) {
            setDrawerLockMode(i9, 8388611);
        }
        int i10 = savedState.f3643k;
        if (i10 != 3) {
            setDrawerLockMode(i10, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        m4330L();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
            int i7 = layoutParams.f3638d;
            boolean z5 = i7 == 1;
            boolean z6 = i7 == 2;
            if (z5 || z6) {
                savedState.f3639g = layoutParams.f3635a;
                break;
            }
        }
        savedState.f3640h = this.f3626r;
        savedState.f3641i = this.f3627s;
        savedState.f3642j = this.f3628t;
        savedState.f3643k = this.f3629u;
        return savedState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (m4363p(r7) != 2) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            y.d r0 = r6.f3619k
            r0.m17254G(r7)
            y.d r0 = r6.f3620l
            r0.m17254G(r7)
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L60
            if (r0 == r2) goto L1e
            r7 = 3
            if (r0 == r7) goto L1a
            goto L6e
        L1a:
            r6.m4355g(r2)
            goto L6c
        L1e:
            float r0 = r7.getX()
            float r7 = r7.getY()
            y.d r3 = r6.f3619k
            int r4 = (int) r0
            int r5 = (int) r7
            android.view.View r3 = r3.m17269u(r4, r5)
            if (r3 == 0) goto L5b
            boolean r3 = r6.m4367z(r3)
            if (r3 == 0) goto L5b
            float r3 = r6.f3633y
            float r0 = r0 - r3
            float r3 = r6.f3634z
            float r7 = r7 - r3
            y.d r3 = r6.f3619k
            int r3 = r3.m17249A()
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r0 = r0 + r7
            int r3 = r3 * r3
            float r7 = (float) r3
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L5b
            android.view.View r7 = r6.m4360m()
            if (r7 == 0) goto L5b
            int r7 = r6.m4363p(r7)
            r0 = 2
            if (r7 != r0) goto L5c
        L5b:
            r1 = 1
        L5c:
            r6.m4355g(r1)
            goto L6e
        L60:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f3633y = r0
            r6.f3634z = r7
        L6c:
            r6.f3630v = r1
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public int m4363p(View view) {
        if (m4341B(view)) {
            return m4362o(((LayoutParams) view.getLayoutParams()).f3635a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: q */
    public CharSequence m4364q(int i6) {
        int m4035b = C0752r.m4035b(i6, C0664b1.m3557E(this));
        if (m4035b == 3) {
            return this.f3601D;
        }
        if (m4035b == 5) {
            return this.f3602E;
        }
        return null;
    }

    /* renamed from: r */
    int m4365r(View view) {
        return C0752r.m4035b(((LayoutParams) view.getLayoutParams()).f3635a, C0664b1.m3557E(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z5) {
        super.requestDisallowInterceptTouchEvent(z5);
        if (z5) {
            m4355g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3624p) {
            return;
        }
        super.requestLayout();
    }

    /* renamed from: s */
    float m4366s(View view) {
        return ((LayoutParams) view.getLayoutParams()).f3636b;
    }

    public void setChildInsets(Object obj, boolean z5) {
        this.f3603F = obj;
        this.f3604G = z5;
        setWillNotDraw(!z5 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f6) {
        this.f3614f = f6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (m4341B(childAt)) {
                C0664b1.m3554C0(childAt, this.f3614f);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC0842e interfaceC0842e) {
        InterfaceC0842e interfaceC0842e2 = this.f3631w;
        if (interfaceC0842e2 != null) {
            m4346I(interfaceC0842e2);
        }
        if (interfaceC0842e != null) {
            m4349a(interfaceC0842e);
        }
        this.f3631w = interfaceC0842e;
    }

    public void setDrawerLockMode(int i6) {
        setDrawerLockMode(i6, 3);
        setDrawerLockMode(i6, 5);
    }

    public void setDrawerLockMode(int i6, int i7) {
        View m4359l;
        int m4035b = C0752r.m4035b(i7, C0664b1.m3557E(this));
        if (i7 == 3) {
            this.f3626r = i6;
        } else if (i7 == 5) {
            this.f3627s = i6;
        } else if (i7 == 8388611) {
            this.f3628t = i6;
        } else if (i7 == 8388613) {
            this.f3629u = i6;
        }
        if (i6 != 0) {
            (m4035b == 3 ? this.f3619k : this.f3620l).m17264b();
        }
        if (i6 != 1) {
            if (i6 == 2 && (m4359l = m4359l(m4035b)) != null) {
                m4344G(m4359l);
                return;
            }
            return;
        }
        View m4359l2 = m4359l(m4035b);
        if (m4359l2 != null) {
            m4352d(m4359l2);
        }
    }

    public void setDrawerLockMode(int i6, View view) {
        if (m4341B(view)) {
            setDrawerLockMode(i6, ((LayoutParams) view.getLayoutParams()).f3635a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void setDrawerShadow(int i6, int i7) {
        setDrawerShadow(C0502a.m2899d(getContext(), i6), i7);
    }

    public void setDrawerShadow(Drawable drawable, int i6) {
        if (f3596S) {
            return;
        }
        if ((i6 & 8388611) == 8388611) {
            this.f3605H = drawable;
        } else if ((i6 & 8388613) == 8388613) {
            this.f3606I = drawable;
        } else if ((i6 & 3) == 3) {
            this.f3607J = drawable;
        } else if ((i6 & 5) != 5) {
            return;
        } else {
            this.f3608K = drawable;
        }
        m4330L();
        invalidate();
    }

    public void setDrawerTitle(int i6, CharSequence charSequence) {
        int m4035b = C0752r.m4035b(i6, C0664b1.m3557E(this));
        if (m4035b == 3) {
            this.f3601D = charSequence;
        } else if (m4035b == 5) {
            this.f3602E = charSequence;
        }
    }

    public void setScrimColor(int i6) {
        this.f3616h = i6;
        invalidate();
    }

    public void setStatusBarBackground(int i6) {
        this.f3598A = i6 != 0 ? C0502a.m2899d(getContext(), i6) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f3598A = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i6) {
        this.f3598A = new ColorDrawable(i6);
        invalidate();
    }

    /* renamed from: z */
    boolean m4367z(View view) {
        return ((LayoutParams) view.getLayoutParams()).f3635a == 0;
    }
}
