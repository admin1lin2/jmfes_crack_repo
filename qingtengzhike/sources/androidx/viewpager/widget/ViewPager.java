package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.C0502a;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.InterfaceC0758s0;
import androidx.core.view.accessibility.C0634c0;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: k0 */
    static final int[] f5767k0 = {R.attr.layout_gravity};

    /* renamed from: l0 */
    private static final Comparator<C1259f> f5768l0 = new C1254a();

    /* renamed from: m0 */
    private static final Interpolator f5769m0 = new InterpolatorC1255b();

    /* renamed from: n0 */
    private static final C1265l f5770n0 = new C1265l();

    /* renamed from: A */
    private boolean f5771A;

    /* renamed from: B */
    private int f5772B;

    /* renamed from: C */
    private boolean f5773C;

    /* renamed from: D */
    private boolean f5774D;

    /* renamed from: E */
    private int f5775E;

    /* renamed from: F */
    private int f5776F;

    /* renamed from: G */
    private int f5777G;

    /* renamed from: H */
    private float f5778H;

    /* renamed from: I */
    private float f5779I;

    /* renamed from: J */
    private float f5780J;

    /* renamed from: K */
    private float f5781K;

    /* renamed from: L */
    private int f5782L;

    /* renamed from: M */
    private VelocityTracker f5783M;

    /* renamed from: N */
    private int f5784N;

    /* renamed from: O */
    private int f5785O;

    /* renamed from: P */
    private int f5786P;

    /* renamed from: Q */
    private int f5787Q;

    /* renamed from: R */
    private boolean f5788R;

    /* renamed from: S */
    private EdgeEffect f5789S;

    /* renamed from: T */
    private EdgeEffect f5790T;

    /* renamed from: U */
    private boolean f5791U;

    /* renamed from: V */
    private boolean f5792V;

    /* renamed from: W */
    private boolean f5793W;

    /* renamed from: a0 */
    private int f5794a0;

    /* renamed from: b0 */
    private List<InterfaceC1262i> f5795b0;

    /* renamed from: c */
    private int f5796c;

    /* renamed from: c0 */
    private InterfaceC1262i f5797c0;

    /* renamed from: d0 */
    private InterfaceC1262i f5798d0;

    /* renamed from: e0 */
    private List<InterfaceC1261h> f5799e0;

    /* renamed from: f */
    private final ArrayList<C1259f> f5800f;

    /* renamed from: f0 */
    private int f5801f0;

    /* renamed from: g */
    private final C1259f f5802g;

    /* renamed from: g0 */
    private int f5803g0;

    /* renamed from: h */
    private final Rect f5804h;

    /* renamed from: h0 */
    private ArrayList<View> f5805h0;

    /* renamed from: i */
    AbstractC1266a f5806i;

    /* renamed from: i0 */
    private final Runnable f5807i0;

    /* renamed from: j */
    int f5808j;

    /* renamed from: j0 */
    private int f5809j0;

    /* renamed from: k */
    private int f5810k;

    /* renamed from: l */
    private Parcelable f5811l;

    /* renamed from: m */
    private ClassLoader f5812m;

    /* renamed from: n */
    private Scroller f5813n;

    /* renamed from: o */
    private boolean f5814o;

    /* renamed from: p */
    private C1264k f5815p;

    /* renamed from: q */
    private int f5816q;

    /* renamed from: r */
    private Drawable f5817r;

    /* renamed from: s */
    private int f5818s;

    /* renamed from: t */
    private int f5819t;

    /* renamed from: u */
    private float f5820u;

    /* renamed from: v */
    private float f5821v;

    /* renamed from: w */
    private int f5822w;

    /* renamed from: x */
    private int f5823x;

    /* renamed from: y */
    private boolean f5824y;

    /* renamed from: z */
    private boolean f5825z;

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f5826a;

        /* renamed from: b */
        public int f5827b;

        /* renamed from: c */
        float f5828c;

        /* renamed from: d */
        boolean f5829d;

        /* renamed from: e */
        int f5830e;

        /* renamed from: f */
        int f5831f;

        public LayoutParams() {
            super(-1, -1);
            this.f5828c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5828c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f5767k0);
            this.f5827b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1253a();

        /* renamed from: g */
        int f5832g;

        /* renamed from: h */
        Parcelable f5833h;

        /* renamed from: i */
        ClassLoader f5834i;

        /* renamed from: androidx.viewpager.widget.ViewPager$SavedState$a */
        static class C1253a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1253a() {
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
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f5832g = parcel.readInt();
            this.f5833h = parcel.readParcelable(classLoader);
            this.f5834i = classLoader;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f5832g + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f5832g);
            parcel.writeParcelable(this.f5833h, i6);
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    static class C1254a implements Comparator<C1259f> {
        C1254a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1259f c1259f, C1259f c1259f2) {
            return c1259f.f5839b - c1259f2.f5839b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    static class InterpolatorC1255b implements Interpolator {
        InterpolatorC1255b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    class RunnableC1256c implements Runnable {
        RunnableC1256c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.m7174D();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    class C1257d implements InterfaceC0758s0 {

        /* renamed from: a */
        private final Rect f5836a = new Rect();

        C1257d() {
        }

        @Override // androidx.core.view.InterfaceC0758s0
        /* renamed from: a */
        public C0708i3 mo417a(View view, C0708i3 c0708i3) {
            C0708i3 m3610g0 = C0664b1.m3610g0(view, c0708i3);
            if (m3610g0.m3898p()) {
                return m3610g0;
            }
            Rect rect = this.f5836a;
            rect.left = m3610g0.m3893j();
            rect.top = m3610g0.m3895l();
            rect.right = m3610g0.m3894k();
            rect.bottom = m3610g0.m3892i();
            int childCount = ViewPager.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                C0708i3 m3613i = C0664b1.m3613i(ViewPager.this.getChildAt(i6), m3610g0);
                rect.left = Math.min(m3613i.m3893j(), rect.left);
                rect.top = Math.min(m3613i.m3895l(), rect.top);
                rect.right = Math.min(m3613i.m3894k(), rect.right);
                rect.bottom = Math.min(m3613i.m3892i(), rect.bottom);
            }
            return m3610g0.m3899q(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    public @interface InterfaceC1258e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    static class C1259f {

        /* renamed from: a */
        Object f5838a;

        /* renamed from: b */
        int f5839b;

        /* renamed from: c */
        boolean f5840c;

        /* renamed from: d */
        float f5841d;

        /* renamed from: e */
        float f5842e;

        C1259f() {
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    class C1260g extends C0623a {
        C1260g() {
        }

        /* renamed from: n */
        private boolean m7200n() {
            AbstractC1266a abstractC1266a = ViewPager.this.f5806i;
            return abstractC1266a != null && abstractC1266a.mo7206e() > 1;
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: f */
        public void mo3370f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC1266a abstractC1266a;
            super.mo3370f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m7200n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC1266a = ViewPager.this.f5806i) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC1266a.mo7206e());
            accessibilityEvent.setFromIndex(ViewPager.this.f5808j);
            accessibilityEvent.setToIndex(ViewPager.this.f5808j);
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3455c0(ViewPager.class.getName());
            c0634c0.m3491y0(m7200n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c0634c0.m3450a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c0634c0.m3450a(8192);
            }
        }

        @Override // androidx.core.view.C0623a
        /* renamed from: j */
        public boolean mo3374j(View view, int i6, Bundle bundle) {
            ViewPager viewPager;
            int i7;
            if (super.mo3374j(view, i6, bundle)) {
                return true;
            }
            if (i6 != 4096) {
                if (i6 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i7 = viewPager.f5808j - 1;
            } else {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i7 = viewPager.f5808j + 1;
            }
            viewPager.setCurrentItem(i7);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    public interface InterfaceC1261h {
        /* renamed from: d */
        void mo7152d(ViewPager viewPager, AbstractC1266a abstractC1266a, AbstractC1266a abstractC1266a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    public interface InterfaceC1262i {
        /* renamed from: a */
        void mo7149a(int i6, float f6, int i7);

        /* renamed from: b */
        void mo7150b(int i6);

        /* renamed from: c */
        void mo7151c(int i6);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    public interface InterfaceC1263j {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    private class C1264k extends DataSetObserver {
        C1264k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m7187h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m7187h();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    static class C1265l implements Comparator<View> {
        C1265l() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z5 = layoutParams.f5826a;
            return z5 != layoutParams2.f5826a ? z5 ? 1 : -1 : layoutParams.f5830e - layoutParams2.f5830e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.f5800f = new ArrayList<>();
        this.f5802g = new C1259f();
        this.f5804h = new Rect();
        this.f5810k = -1;
        this.f5811l = null;
        this.f5812m = null;
        this.f5820u = -3.4028235E38f;
        this.f5821v = Float.MAX_VALUE;
        this.f5772B = 1;
        this.f5782L = -1;
        this.f5791U = true;
        this.f5792V = false;
        this.f5807i0 = new RunnableC1256c();
        this.f5809j0 = 0;
        m7193u();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5800f = new ArrayList<>();
        this.f5802g = new C1259f();
        this.f5804h = new Rect();
        this.f5810k = -1;
        this.f5811l = null;
        this.f5812m = null;
        this.f5820u = -3.4028235E38f;
        this.f5821v = Float.MAX_VALUE;
        this.f5772B = 1;
        this.f5782L = -1;
        this.f5791U = true;
        this.f5792V = false;
        this.f5807i0 = new RunnableC1256c();
        this.f5809j0 = 0;
        m7193u();
    }

    /* renamed from: B */
    private boolean m7153B(int i6) {
        if (this.f5800f.size() == 0) {
            if (this.f5791U) {
                return false;
            }
            this.f5793W = false;
            m7194x(0, 0.0f, 0);
            if (this.f5793W) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C1259f m7169s = m7169s();
        int clientWidth = getClientWidth();
        int i7 = this.f5816q;
        int i8 = clientWidth + i7;
        float f6 = clientWidth;
        int i9 = m7169s.f5839b;
        float f7 = ((i6 / f6) - m7169s.f5842e) / (m7169s.f5841d + (i7 / f6));
        this.f5793W = false;
        m7194x(i9, f7, (int) (i8 * f7));
        if (this.f5793W) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* renamed from: C */
    private boolean m7154C(float f6) {
        boolean z5;
        boolean z6;
        float f7 = this.f5778H - f6;
        this.f5778H = f6;
        float scrollX = getScrollX() + f7;
        float clientWidth = getClientWidth();
        float f8 = this.f5820u * clientWidth;
        float f9 = this.f5821v * clientWidth;
        boolean z7 = false;
        C1259f c1259f = this.f5800f.get(0);
        ArrayList<C1259f> arrayList = this.f5800f;
        C1259f c1259f2 = arrayList.get(arrayList.size() - 1);
        if (c1259f.f5839b != 0) {
            f8 = c1259f.f5842e * clientWidth;
            z5 = false;
        } else {
            z5 = true;
        }
        if (c1259f2.f5839b != this.f5806i.mo7206e() - 1) {
            f9 = c1259f2.f5842e * clientWidth;
            z6 = false;
        } else {
            z6 = true;
        }
        if (scrollX < f8) {
            if (z5) {
                this.f5789S.onPull(Math.abs(f8 - scrollX) / clientWidth);
                z7 = true;
            }
            scrollX = f8;
        } else if (scrollX > f9) {
            if (z6) {
                this.f5790T.onPull(Math.abs(scrollX - f9) / clientWidth);
                z7 = true;
            }
            scrollX = f9;
        }
        int i6 = (int) scrollX;
        this.f5778H += scrollX - i6;
        scrollTo(i6, getScrollY());
        m7153B(i6);
        return z7;
    }

    /* renamed from: F */
    private void m7155F(int i6, int i7, int i8, int i9) {
        int min;
        if (i7 <= 0 || this.f5800f.isEmpty()) {
            C1259f m7192t = m7192t(this.f5808j);
            min = (int) ((m7192t != null ? Math.min(m7192t.f5842e, this.f5821v) : 0.0f) * ((i6 - getPaddingLeft()) - getPaddingRight()));
            if (min == getScrollX()) {
                return;
            } else {
                m7162g(false);
            }
        } else if (!this.f5813n.isFinished()) {
            this.f5813n.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i7 - getPaddingLeft()) - getPaddingRight()) + i9)) * (((i6 - getPaddingLeft()) - getPaddingRight()) + i8));
        }
        scrollTo(min, getScrollY());
    }

    /* renamed from: G */
    private void m7156G() {
        int i6 = 0;
        while (i6 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i6).getLayoutParams()).f5826a) {
                removeViewAt(i6);
                i6--;
            }
            i6++;
        }
    }

    /* renamed from: J */
    private void m7157J(boolean z5) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z5);
        }
    }

    /* renamed from: K */
    private boolean m7158K() {
        this.f5782L = -1;
        m7167n();
        this.f5789S.onRelease();
        this.f5790T.onRelease();
        return this.f5789S.isFinished() || this.f5790T.isFinished();
    }

    /* renamed from: L */
    private void m7159L(int i6, boolean z5, int i7, boolean z6) {
        C1259f m7192t = m7192t(i6);
        int clientWidth = m7192t != null ? (int) (getClientWidth() * Math.max(this.f5820u, Math.min(m7192t.f5842e, this.f5821v))) : 0;
        if (z5) {
            m7181P(clientWidth, 0, i7);
            if (z6) {
                m7165k(i6);
                return;
            }
            return;
        }
        if (z6) {
            m7165k(i6);
        }
        m7162g(false);
        scrollTo(clientWidth, 0);
        m7153B(clientWidth);
    }

    /* renamed from: Q */
    private void m7160Q() {
        if (this.f5803g0 != 0) {
            ArrayList<View> arrayList = this.f5805h0;
            if (arrayList == null) {
                this.f5805h0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                this.f5805h0.add(getChildAt(i6));
            }
            Collections.sort(this.f5805h0, f5770n0);
        }
    }

    /* renamed from: e */
    private void m7161e(C1259f c1259f, int i6, C1259f c1259f2) {
        int i7;
        int i8;
        C1259f c1259f3;
        C1259f c1259f4;
        int mo7206e = this.f5806i.mo7206e();
        int clientWidth = getClientWidth();
        float f6 = clientWidth > 0 ? this.f5816q / clientWidth : 0.0f;
        if (c1259f2 != null) {
            int i9 = c1259f2.f5839b;
            int i10 = c1259f.f5839b;
            if (i9 < i10) {
                float f7 = c1259f2.f5842e + c1259f2.f5841d + f6;
                int i11 = i9 + 1;
                int i12 = 0;
                while (i11 <= c1259f.f5839b && i12 < this.f5800f.size()) {
                    while (true) {
                        c1259f4 = this.f5800f.get(i12);
                        if (i11 <= c1259f4.f5839b || i12 >= this.f5800f.size() - 1) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    while (i11 < c1259f4.f5839b) {
                        f7 += this.f5806i.m7209h(i11) + f6;
                        i11++;
                    }
                    c1259f4.f5842e = f7;
                    f7 += c1259f4.f5841d + f6;
                    i11++;
                }
            } else if (i9 > i10) {
                int size = this.f5800f.size() - 1;
                float f8 = c1259f2.f5842e;
                while (true) {
                    i9--;
                    if (i9 < c1259f.f5839b || size < 0) {
                        break;
                    }
                    while (true) {
                        c1259f3 = this.f5800f.get(size);
                        if (i9 >= c1259f3.f5839b || size <= 0) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    while (i9 > c1259f3.f5839b) {
                        f8 -= this.f5806i.m7209h(i9) + f6;
                        i9--;
                    }
                    f8 -= c1259f3.f5841d + f6;
                    c1259f3.f5842e = f8;
                }
            }
        }
        int size2 = this.f5800f.size();
        float f9 = c1259f.f5842e;
        int i13 = c1259f.f5839b;
        int i14 = i13 - 1;
        this.f5820u = i13 == 0 ? f9 : -3.4028235E38f;
        int i15 = mo7206e - 1;
        this.f5821v = i13 == i15 ? (c1259f.f5841d + f9) - 1.0f : Float.MAX_VALUE;
        int i16 = i6 - 1;
        while (i16 >= 0) {
            C1259f c1259f5 = this.f5800f.get(i16);
            while (true) {
                i8 = c1259f5.f5839b;
                if (i14 <= i8) {
                    break;
                }
                f9 -= this.f5806i.m7209h(i14) + f6;
                i14--;
            }
            f9 -= c1259f5.f5841d + f6;
            c1259f5.f5842e = f9;
            if (i8 == 0) {
                this.f5820u = f9;
            }
            i16--;
            i14--;
        }
        float f10 = c1259f.f5842e + c1259f.f5841d + f6;
        int i17 = c1259f.f5839b + 1;
        int i18 = i6 + 1;
        while (i18 < size2) {
            C1259f c1259f6 = this.f5800f.get(i18);
            while (true) {
                i7 = c1259f6.f5839b;
                if (i17 >= i7) {
                    break;
                }
                f10 += this.f5806i.m7209h(i17) + f6;
                i17++;
            }
            if (i7 == i15) {
                this.f5821v = (c1259f6.f5841d + f10) - 1.0f;
            }
            c1259f6.f5842e = f10;
            f10 += c1259f6.f5841d + f6;
            i18++;
            i17++;
        }
        this.f5792V = false;
    }

    /* renamed from: g */
    private void m7162g(boolean z5) {
        boolean z6 = this.f5809j0 == 2;
        if (z6) {
            setScrollingCacheEnabled(false);
            if (!this.f5813n.isFinished()) {
                this.f5813n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f5813n.getCurrX();
                int currY = this.f5813n.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m7153B(currX);
                    }
                }
            }
        }
        this.f5771A = false;
        for (int i6 = 0; i6 < this.f5800f.size(); i6++) {
            C1259f c1259f = this.f5800f.get(i6);
            if (c1259f.f5840c) {
                c1259f.f5840c = false;
                z6 = true;
            }
        }
        if (z6) {
            if (z5) {
                C0664b1.m3622m0(this, this.f5807i0);
            } else {
                this.f5807i0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* renamed from: i */
    private int m7163i(int i6, float f6, int i7, int i8) {
        if (Math.abs(i8) <= this.f5786P || Math.abs(i7) <= this.f5784N) {
            i6 += (int) (f6 + (i6 >= this.f5808j ? 0.4f : 0.6f));
        } else if (i7 <= 0) {
            i6++;
        }
        if (this.f5800f.size() <= 0) {
            return i6;
        }
        return Math.max(this.f5800f.get(0).f5839b, Math.min(i6, this.f5800f.get(r4.size() - 1).f5839b));
    }

    /* renamed from: j */
    private void m7164j(int i6, float f6, int i7) {
        InterfaceC1262i interfaceC1262i = this.f5797c0;
        if (interfaceC1262i != null) {
            interfaceC1262i.mo7149a(i6, f6, i7);
        }
        List<InterfaceC1262i> list = this.f5795b0;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                InterfaceC1262i interfaceC1262i2 = this.f5795b0.get(i8);
                if (interfaceC1262i2 != null) {
                    interfaceC1262i2.mo7149a(i6, f6, i7);
                }
            }
        }
        InterfaceC1262i interfaceC1262i3 = this.f5798d0;
        if (interfaceC1262i3 != null) {
            interfaceC1262i3.mo7149a(i6, f6, i7);
        }
    }

    /* renamed from: k */
    private void m7165k(int i6) {
        InterfaceC1262i interfaceC1262i = this.f5797c0;
        if (interfaceC1262i != null) {
            interfaceC1262i.mo7151c(i6);
        }
        List<InterfaceC1262i> list = this.f5795b0;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                InterfaceC1262i interfaceC1262i2 = this.f5795b0.get(i7);
                if (interfaceC1262i2 != null) {
                    interfaceC1262i2.mo7151c(i6);
                }
            }
        }
        InterfaceC1262i interfaceC1262i3 = this.f5798d0;
        if (interfaceC1262i3 != null) {
            interfaceC1262i3.mo7151c(i6);
        }
    }

    /* renamed from: l */
    private void m7166l(int i6) {
        InterfaceC1262i interfaceC1262i = this.f5797c0;
        if (interfaceC1262i != null) {
            interfaceC1262i.mo7150b(i6);
        }
        List<InterfaceC1262i> list = this.f5795b0;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                InterfaceC1262i interfaceC1262i2 = this.f5795b0.get(i7);
                if (interfaceC1262i2 != null) {
                    interfaceC1262i2.mo7150b(i6);
                }
            }
        }
        InterfaceC1262i interfaceC1262i3 = this.f5798d0;
        if (interfaceC1262i3 != null) {
            interfaceC1262i3.mo7150b(i6);
        }
    }

    /* renamed from: n */
    private void m7167n() {
        this.f5773C = false;
        this.f5774D = false;
        VelocityTracker velocityTracker = this.f5783M;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5783M = null;
        }
    }

    /* renamed from: p */
    private Rect m7168p(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        int bottom = view.getBottom();
        while (true) {
            rect.bottom = bottom;
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                break;
            }
            view = (ViewGroup) parent;
            rect.left += view.getLeft();
            rect.right += view.getRight();
            rect.top += view.getTop();
            bottom = rect.bottom + view.getBottom();
        }
        return rect;
    }

    /* renamed from: s */
    private C1259f m7169s() {
        int i6;
        int clientWidth = getClientWidth();
        float f6 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f7 = clientWidth > 0 ? this.f5816q / clientWidth : 0.0f;
        C1259f c1259f = null;
        float f8 = 0.0f;
        int i7 = -1;
        int i8 = 0;
        boolean z5 = true;
        while (i8 < this.f5800f.size()) {
            C1259f c1259f2 = this.f5800f.get(i8);
            if (!z5 && c1259f2.f5839b != (i6 = i7 + 1)) {
                c1259f2 = this.f5802g;
                c1259f2.f5842e = f6 + f8 + f7;
                c1259f2.f5839b = i6;
                c1259f2.f5841d = this.f5806i.m7209h(i6);
                i8--;
            }
            C1259f c1259f3 = c1259f2;
            f6 = c1259f3.f5842e;
            float f9 = c1259f3.f5841d + f6 + f7;
            if (!z5 && scrollX < f6) {
                return c1259f;
            }
            if (scrollX < f9 || i8 == this.f5800f.size() - 1) {
                return c1259f3;
            }
            int i9 = c1259f3.f5839b;
            float f10 = c1259f3.f5841d;
            i8++;
            z5 = false;
            i7 = i9;
            f8 = f10;
            c1259f = c1259f3;
        }
        return c1259f;
    }

    private void setScrollingCacheEnabled(boolean z5) {
        if (this.f5825z != z5) {
            this.f5825z = z5;
        }
    }

    /* renamed from: v */
    private static boolean m7170v(View view) {
        return view.getClass().getAnnotation(InterfaceC1258e.class) != null;
    }

    /* renamed from: w */
    private boolean m7171w(float f6, float f7) {
        return (f6 < ((float) this.f5776F) && f7 > 0.0f) || (f6 > ((float) (getWidth() - this.f5776F)) && f7 < 0.0f);
    }

    /* renamed from: y */
    private void m7172y(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5782L) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.f5778H = motionEvent.getX(i6);
            this.f5782L = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f5783M;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* renamed from: A */
    boolean m7173A() {
        AbstractC1266a abstractC1266a = this.f5806i;
        if (abstractC1266a == null || this.f5808j >= abstractC1266a.mo7206e() - 1) {
            return false;
        }
        setCurrentItem(this.f5808j + 1, true);
        return true;
    }

    /* renamed from: D */
    void m7174D() {
        m7175E(this.f5808j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00ce, code lost:
    
        if (r10 >= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00dc, code lost:
    
        if (r10 >= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r9 == r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
    
        if (r10 >= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e7, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00de, code lost:
    
        r5 = r17.f5800f.get(r10);
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m7175E(int r18) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m7175E(int):void");
    }

    /* renamed from: H */
    public void m7176H(InterfaceC1261h interfaceC1261h) {
        List<InterfaceC1261h> list = this.f5799e0;
        if (list != null) {
            list.remove(interfaceC1261h);
        }
    }

    /* renamed from: I */
    public void m7177I(InterfaceC1262i interfaceC1262i) {
        List<InterfaceC1262i> list = this.f5795b0;
        if (list != null) {
            list.remove(interfaceC1262i);
        }
    }

    /* renamed from: M */
    void m7178M(int i6, boolean z5, boolean z6) {
        m7179N(i6, z5, z6, 0);
    }

    /* renamed from: N */
    void m7179N(int i6, boolean z5, boolean z6, int i7) {
        AbstractC1266a abstractC1266a = this.f5806i;
        if (abstractC1266a == null || abstractC1266a.mo7206e() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z6 && this.f5808j == i6 && this.f5800f.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i6 < 0) {
            i6 = 0;
        } else if (i6 >= this.f5806i.mo7206e()) {
            i6 = this.f5806i.mo7206e() - 1;
        }
        int i8 = this.f5772B;
        int i9 = this.f5808j;
        if (i6 > i9 + i8 || i6 < i9 - i8) {
            for (int i10 = 0; i10 < this.f5800f.size(); i10++) {
                this.f5800f.get(i10).f5840c = true;
            }
        }
        boolean z7 = this.f5808j != i6;
        if (!this.f5791U) {
            m7175E(i6);
            m7159L(i6, z5, i7, z7);
        } else {
            this.f5808j = i6;
            if (z7) {
                m7165k(i6);
            }
            requestLayout();
        }
    }

    /* renamed from: O */
    InterfaceC1262i m7180O(InterfaceC1262i interfaceC1262i) {
        InterfaceC1262i interfaceC1262i2 = this.f5798d0;
        this.f5798d0 = interfaceC1262i;
        return interfaceC1262i2;
    }

    /* renamed from: P */
    void m7181P(int i6, int i7, int i8) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f5813n;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.f5814o ? this.f5813n.getCurrX() : this.f5813n.getStartX();
            this.f5813n.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i9 = scrollX;
        int scrollY = getScrollY();
        int i10 = i6 - i9;
        int i11 = i7 - scrollY;
        if (i10 == 0 && i11 == 0) {
            m7162g(false);
            m7174D();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i12 = clientWidth / 2;
        float f6 = clientWidth;
        float f7 = i12;
        float m7188m = f7 + (m7188m(Math.min(1.0f, (Math.abs(i10) * 1.0f) / f6)) * f7);
        int abs = Math.abs(i8);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(m7188m / abs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / ((f6 * this.f5806i.m7209h(this.f5808j)) + this.f5816q)) + 1.0f) * 100.0f), 600);
        this.f5814o = false;
        this.f5813n.startScroll(i9, scrollY, i10, i11, min);
        C0664b1.m3620l0(this);
    }

    /* renamed from: a */
    C1259f m7182a(int i6, int i7) {
        C1259f c1259f = new C1259f();
        c1259f.f5839b = i6;
        c1259f.f5838a = this.f5806i.mo7211j(this, i6);
        c1259f.f5841d = this.f5806i.m7209h(i6);
        if (i7 < 0 || i7 >= this.f5800f.size()) {
            this.f5800f.add(c1259f);
        } else {
            this.f5800f.add(i7, c1259f);
        }
        return c1259f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i6, int i7) {
        C1259f m7191r;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && (m7191r = m7191r(childAt)) != null && m7191r.f5839b == this.f5808j) {
                    childAt.addFocusables(arrayList, i6, i7);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i7 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C1259f m7191r;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (m7191r = m7191r(childAt)) != null && m7191r.f5839b == this.f5808j) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean m7170v = layoutParams2.f5826a | m7170v(view);
        layoutParams2.f5826a = m7170v;
        if (!this.f5824y) {
            super.addView(view, i6, layoutParams);
        } else {
            if (m7170v) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f5829d = true;
            addViewInLayout(view, i6, layoutParams);
        }
    }

    /* renamed from: b */
    public void m7183b(InterfaceC1261h interfaceC1261h) {
        if (this.f5799e0 == null) {
            this.f5799e0 = new ArrayList();
        }
        this.f5799e0.add(interfaceC1261h);
    }

    /* renamed from: c */
    public void m7184c(InterfaceC1262i interfaceC1262i) {
        if (this.f5795b0 == null) {
            this.f5795b0 = new ArrayList();
        }
        this.f5795b0.add(interfaceC1262i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i6) {
        if (this.f5806i == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i6 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f5820u)) : i6 > 0 && scrollX < ((int) (((float) clientWidth) * this.f5821v));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f5814o = true;
        if (this.f5813n.isFinished() || !this.f5813n.computeScrollOffset()) {
            m7162g(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f5813n.getCurrX();
        int currY = this.f5813n.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m7153B(currX)) {
                this.f5813n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C0664b1.m3620l0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ca  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7185d(int r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.findFocus()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != r6) goto Lb
        L9:
            r0 = r3
            goto L69
        Lb:
            if (r0 == 0) goto L69
            android.view.ViewParent r4 = r0.getParent()
        L11:
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L1e
            if (r4 != r6) goto L19
            r4 = 1
            goto L1f
        L19:
            android.view.ViewParent r4 = r4.getParent()
            goto L11
        L1e:
            r4 = 0
        L1f:
            if (r4 != 0) goto L69
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
        L35:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L4e
            java.lang.String r5 = " => "
            r4.append(r5)
            java.lang.Class r5 = r0.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r4.append(r5)
            android.view.ViewParent r0 = r0.getParent()
            goto L35
        L4e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "ViewPager"
            android.util.Log.e(r4, r0)
            goto L9
        L69:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r3.findNextFocus(r6, r0, r7)
            r4 = 66
            r5 = 17
            if (r3 == 0) goto Lb5
            if (r3 == r0) goto Lb5
            if (r7 != r5) goto L9a
            android.graphics.Rect r1 = r6.f5804h
            android.graphics.Rect r1 = r6.m7168p(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f5804h
            android.graphics.Rect r2 = r6.m7168p(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L94
            if (r1 < r2) goto L94
            boolean r0 = r6.m7195z()
            goto L98
        L94:
            boolean r0 = r3.requestFocus()
        L98:
            r2 = r0
            goto Lc8
        L9a:
            if (r7 != r4) goto Lc8
            android.graphics.Rect r1 = r6.f5804h
            android.graphics.Rect r1 = r6.m7168p(r1, r3)
            int r1 = r1.left
            android.graphics.Rect r2 = r6.f5804h
            android.graphics.Rect r2 = r6.m7168p(r2, r0)
            int r2 = r2.left
            if (r0 == 0) goto L94
            if (r1 > r2) goto L94
            boolean r0 = r6.m7173A()
            goto L98
        Lb5:
            if (r7 == r5) goto Lc4
            if (r7 != r1) goto Lba
            goto Lc4
        Lba:
            if (r7 == r4) goto Lbf
            r0 = 2
            if (r7 != r0) goto Lc8
        Lbf:
            boolean r2 = r6.m7173A()
            goto Lc8
        Lc4:
            boolean r2 = r6.m7195z()
        Lc8:
            if (r2 == 0) goto Ld1
            int r7 = android.view.SoundEffectConstants.getContantForFocusDirection(r7)
            r6.playSoundEffect(r7)
        Ld1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m7185d(int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m7189o(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1259f m7191r;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (m7191r = m7191r(childAt)) != null && m7191r.f5839b == this.f5808j && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC1266a abstractC1266a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z5 = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC1266a = this.f5806i) != null && abstractC1266a.mo7206e() > 1)) {
            if (!this.f5789S.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f5820u * width);
                this.f5789S.setSize(height, width);
                z5 = false | this.f5789S.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.f5790T.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f5821v + 1.0f)) * width2);
                this.f5790T.setSize(height2, width2);
                z5 |= this.f5790T.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.f5789S.finish();
            this.f5790T.finish();
        }
        if (z5) {
            C0664b1.m3620l0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5817r;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* renamed from: f */
    protected boolean m7186f(View view, boolean z5, int i6, int i7, int i8) {
        int i9;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i10 = i7 + scrollX;
                if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && (i9 = i8 + scrollY) >= childAt.getTop() && i9 < childAt.getBottom() && m7186f(childAt, true, i6, i10 - childAt.getLeft(), i9 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z5 && view.canScrollHorizontally(-i6);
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
        return generateDefaultLayoutParams();
    }

    public AbstractC1266a getAdapter() {
        return this.f5806i;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        if (this.f5803g0 == 2) {
            i7 = (i6 - 1) - i7;
        }
        return ((LayoutParams) this.f5805h0.get(i7).getLayoutParams()).f5831f;
    }

    public int getCurrentItem() {
        return this.f5808j;
    }

    public int getOffscreenPageLimit() {
        return this.f5772B;
    }

    public int getPageMargin() {
        return this.f5816q;
    }

    /* renamed from: h */
    void m7187h() {
        int mo7206e = this.f5806i.mo7206e();
        this.f5796c = mo7206e;
        boolean z5 = this.f5800f.size() < (this.f5772B * 2) + 1 && this.f5800f.size() < mo7206e;
        int i6 = this.f5808j;
        int i7 = 0;
        boolean z6 = false;
        while (i7 < this.f5800f.size()) {
            C1259f c1259f = this.f5800f.get(i7);
            int mo7207f = this.f5806i.mo7207f(c1259f.f5838a);
            if (mo7207f != -1) {
                if (mo7207f == -2) {
                    this.f5800f.remove(i7);
                    i7--;
                    if (!z6) {
                        this.f5806i.m7221t(this);
                        z6 = true;
                    }
                    this.f5806i.mo7203b(this, c1259f.f5839b, c1259f.f5838a);
                    int i8 = this.f5808j;
                    if (i8 == c1259f.f5839b) {
                        i6 = Math.max(0, Math.min(i8, mo7206e - 1));
                    }
                } else {
                    int i9 = c1259f.f5839b;
                    if (i9 != mo7207f) {
                        if (i9 == this.f5808j) {
                            i6 = mo7207f;
                        }
                        c1259f.f5839b = mo7207f;
                    }
                }
                z5 = true;
            }
            i7++;
        }
        if (z6) {
            this.f5806i.m7205d(this);
        }
        Collections.sort(this.f5800f, f5768l0);
        if (z5) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
                if (!layoutParams.f5826a) {
                    layoutParams.f5828c = 0.0f;
                }
            }
            m7178M(i6, false, true);
            requestLayout();
        }
    }

    /* renamed from: m */
    float m7188m(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    /* renamed from: o */
    public boolean m7189o(KeyEvent keyEvent) {
        int i6;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return m7185d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return m7185d(1);
                        }
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        return m7173A();
                    }
                    i6 = 66;
                }
            } else {
                if (keyEvent.hasModifiers(2)) {
                    return m7195z();
                }
                i6 = 17;
            }
            return m7185d(i6);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5791U = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f5807i0);
        Scroller scroller = this.f5813n;
        if (scroller != null && !scroller.isFinished()) {
            this.f5813n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i6;
        float f6;
        float f7;
        super.onDraw(canvas);
        if (this.f5816q <= 0 || this.f5817r == null || this.f5800f.size() <= 0 || this.f5806i == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f8 = this.f5816q / width;
        int i7 = 0;
        C1259f c1259f = this.f5800f.get(0);
        float f9 = c1259f.f5842e;
        int size = this.f5800f.size();
        int i8 = c1259f.f5839b;
        int i9 = this.f5800f.get(size - 1).f5839b;
        while (i8 < i9) {
            while (true) {
                i6 = c1259f.f5839b;
                if (i8 <= i6 || i7 >= size) {
                    break;
                }
                i7++;
                c1259f = this.f5800f.get(i7);
            }
            if (i8 == i6) {
                float f10 = c1259f.f5842e;
                float f11 = c1259f.f5841d;
                f6 = (f10 + f11) * width;
                f9 = f10 + f11 + f8;
            } else {
                float m7209h = this.f5806i.m7209h(i8);
                f6 = (f9 + m7209h) * width;
                f9 += m7209h + f8;
            }
            if (this.f5816q + f6 > scrollX) {
                f7 = f8;
                this.f5817r.setBounds(Math.round(f6), this.f5818s, Math.round(this.f5816q + f6), this.f5819t);
                this.f5817r.draw(canvas);
            } else {
                f7 = f8;
            }
            if (f6 > scrollX + r2) {
                return;
            }
            i8++;
            f8 = f7;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m7158K();
            return false;
        }
        if (action != 0) {
            if (this.f5773C) {
                return true;
            }
            if (this.f5774D) {
                return false;
            }
        }
        if (action == 0) {
            float x5 = motionEvent.getX();
            this.f5780J = x5;
            this.f5778H = x5;
            float y5 = motionEvent.getY();
            this.f5781K = y5;
            this.f5779I = y5;
            this.f5782L = motionEvent.getPointerId(0);
            this.f5774D = false;
            this.f5814o = true;
            this.f5813n.computeScrollOffset();
            if (this.f5809j0 != 2 || Math.abs(this.f5813n.getFinalX() - this.f5813n.getCurrX()) <= this.f5787Q) {
                m7162g(false);
                this.f5773C = false;
            } else {
                this.f5813n.abortAnimation();
                this.f5771A = false;
                m7174D();
                this.f5773C = true;
                m7157J(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i6 = this.f5782L;
            if (i6 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i6);
                float x6 = motionEvent.getX(findPointerIndex);
                float f6 = x6 - this.f5778H;
                float abs = Math.abs(f6);
                float y6 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y6 - this.f5781K);
                if (f6 != 0.0f && !m7171w(this.f5778H, f6) && m7186f(this, false, (int) f6, (int) x6, (int) y6)) {
                    this.f5778H = x6;
                    this.f5779I = y6;
                    this.f5774D = true;
                    return false;
                }
                int i7 = this.f5777G;
                if (abs > i7 && abs * 0.5f > abs2) {
                    this.f5773C = true;
                    m7157J(true);
                    setScrollState(1);
                    float f7 = this.f5780J;
                    float f8 = this.f5777G;
                    this.f5778H = f6 > 0.0f ? f7 + f8 : f7 - f8;
                    this.f5779I = y6;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i7) {
                    this.f5774D = true;
                }
                if (this.f5773C && m7154C(x6)) {
                    C0664b1.m3620l0(this);
                }
            }
        } else if (action == 6) {
            m7172y(motionEvent);
        }
        if (this.f5783M == null) {
            this.f5783M = VelocityTracker.obtain();
        }
        this.f5783M.addMovement(motionEvent);
        return this.f5773C;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        int i7;
        int i8;
        int i9;
        C1259f m7191r;
        int childCount = getChildCount();
        if ((i6 & 2) != 0) {
            i8 = childCount;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = childCount - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (m7191r = m7191r(childAt)) != null && m7191r.f5839b == this.f5808j && childAt.requestFocus(i6, rect)) {
                return true;
            }
            i7 += i9;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        AbstractC1266a abstractC1266a = this.f5806i;
        if (abstractC1266a != null) {
            abstractC1266a.m7215n(savedState.f5833h, savedState.f5834i);
            m7178M(savedState.f5832g, false, true);
        } else {
            this.f5810k = savedState.f5832g;
            this.f5811l = savedState.f5833h;
            this.f5812m = savedState.f5834i;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5832g = this.f5808j;
        AbstractC1266a abstractC1266a = this.f5806i;
        if (abstractC1266a != null) {
            savedState.f5833h = abstractC1266a.m7216o();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8) {
            int i10 = this.f5816q;
            m7155F(i6, i8, i10, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: q */
    C1259f m7190q(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m7191r(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* renamed from: r */
    C1259f m7191r(View view) {
        for (int i6 = 0; i6 < this.f5800f.size(); i6++) {
            C1259f c1259f = this.f5800f.get(i6);
            if (this.f5806i.mo7212k(view, c1259f.f5838a)) {
                return c1259f;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f5824y) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC1266a abstractC1266a) {
        AbstractC1266a abstractC1266a2 = this.f5806i;
        if (abstractC1266a2 != null) {
            abstractC1266a2.m7219r(null);
            this.f5806i.m7221t(this);
            for (int i6 = 0; i6 < this.f5800f.size(); i6++) {
                C1259f c1259f = this.f5800f.get(i6);
                this.f5806i.mo7203b(this, c1259f.f5839b, c1259f.f5838a);
            }
            this.f5806i.m7205d(this);
            this.f5800f.clear();
            m7156G();
            this.f5808j = 0;
            scrollTo(0, 0);
        }
        AbstractC1266a abstractC1266a3 = this.f5806i;
        this.f5806i = abstractC1266a;
        this.f5796c = 0;
        if (abstractC1266a != null) {
            if (this.f5815p == null) {
                this.f5815p = new C1264k();
            }
            this.f5806i.m7219r(this.f5815p);
            this.f5771A = false;
            boolean z5 = this.f5791U;
            this.f5791U = true;
            this.f5796c = this.f5806i.mo7206e();
            if (this.f5810k >= 0) {
                this.f5806i.m7215n(this.f5811l, this.f5812m);
                m7178M(this.f5810k, false, true);
                this.f5810k = -1;
                this.f5811l = null;
                this.f5812m = null;
            } else if (z5) {
                requestLayout();
            } else {
                m7174D();
            }
        }
        List<InterfaceC1261h> list = this.f5799e0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f5799e0.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.f5799e0.get(i7).mo7152d(this, abstractC1266a3, abstractC1266a);
        }
    }

    public void setCurrentItem(int i6) {
        this.f5771A = false;
        m7178M(i6, !this.f5791U, false);
    }

    public void setCurrentItem(int i6, boolean z5) {
        this.f5771A = false;
        m7178M(i6, z5, false);
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i6 + " too small; defaulting to 1");
            i6 = 1;
        }
        if (i6 != this.f5772B) {
            this.f5772B = i6;
            m7174D();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC1262i interfaceC1262i) {
        this.f5797c0 = interfaceC1262i;
    }

    public void setPageMargin(int i6) {
        int i7 = this.f5816q;
        this.f5816q = i6;
        int width = getWidth();
        m7155F(width, width, i6, i7);
        requestLayout();
    }

    public void setPageMarginDrawable(int i6) {
        setPageMarginDrawable(C0502a.m2899d(getContext(), i6));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f5817r = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z5, InterfaceC1263j interfaceC1263j) {
        setPageTransformer(z5, interfaceC1263j, 2);
    }

    public void setPageTransformer(boolean z5, InterfaceC1263j interfaceC1263j, int i6) {
        boolean z6 = interfaceC1263j != null;
        setChildrenDrawingOrderEnabled(z6);
        if (z6) {
            this.f5803g0 = z5 ? 2 : 1;
            this.f5801f0 = i6;
        } else {
            this.f5803g0 = 0;
        }
        if (z6) {
            m7174D();
        }
    }

    void setScrollState(int i6) {
        if (this.f5809j0 == i6) {
            return;
        }
        this.f5809j0 = i6;
        m7166l(i6);
    }

    /* renamed from: t */
    C1259f m7192t(int i6) {
        for (int i7 = 0; i7 < this.f5800f.size(); i7++) {
            C1259f c1259f = this.f5800f.get(i7);
            if (c1259f.f5839b == i6) {
                return c1259f;
            }
        }
        return null;
    }

    /* renamed from: u */
    void m7193u() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f5813n = new Scroller(context, f5769m0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f5777G = viewConfiguration.getScaledPagingTouchSlop();
        this.f5784N = (int) (400.0f * f6);
        this.f5785O = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f5789S = new EdgeEffect(context);
        this.f5790T = new EdgeEffect(context);
        this.f5786P = (int) (25.0f * f6);
        this.f5787Q = (int) (2.0f * f6);
        this.f5775E = (int) (f6 * 16.0f);
        C0664b1.m3638u0(this, new C1260g());
        if (C0664b1.m3553C(this) == 0) {
            C0664b1.m3560F0(this, 1);
        }
        C0664b1.m3568J0(this, new C1257d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5817r;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m7194x(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.f5794a0
            r1 = 1
            if (r0 <= 0) goto L6a
            int r0 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = 0
        L1a:
            if (r6 >= r5) goto L6a
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r8 = (androidx.viewpager.widget.ViewPager.LayoutParams) r8
            boolean r9 = r8.f5826a
            if (r9 != 0) goto L2b
            goto L67
        L2b:
            int r8 = r8.f5827b
            r8 = r8 & 7
            if (r8 == r1) goto L4c
            r9 = 3
            if (r8 == r9) goto L46
            r9 = 5
            if (r8 == r9) goto L39
            r8 = r2
            goto L5b
        L39:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
            goto L58
        L46:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5b
        L4c:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
        L58:
            r10 = r8
            r8 = r2
            r2 = r10
        L5b:
            int r2 = r2 + r0
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L66
            r7.offsetLeftAndRight(r2)
        L66:
            r2 = r8
        L67:
            int r6 = r6 + 1
            goto L1a
        L6a:
            r11.m7164j(r12, r13, r14)
            r11.f5793W = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.m7194x(int, float, int):void");
    }

    /* renamed from: z */
    boolean m7195z() {
        int i6 = this.f5808j;
        if (i6 <= 0) {
            return false;
        }
        setCurrentItem(i6 - 1, true);
        return true;
    }
}
