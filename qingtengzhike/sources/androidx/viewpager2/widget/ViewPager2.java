package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0664b1;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.view.accessibility.InterfaceC0640f0;
import androidx.recyclerview.widget.C1125j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.InterfaceC1267a;
import p150w0.C3451a;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: y */
    static boolean f5849y = true;

    /* renamed from: c */
    private final Rect f5850c;

    /* renamed from: f */
    private final Rect f5851f;

    /* renamed from: g */
    private C1284b f5852g;

    /* renamed from: h */
    int f5853h;

    /* renamed from: i */
    boolean f5854i;

    /* renamed from: j */
    private RecyclerView.AbstractC1093i f5855j;

    /* renamed from: k */
    private LinearLayoutManager f5856k;

    /* renamed from: l */
    private int f5857l;

    /* renamed from: m */
    private Parcelable f5858m;

    /* renamed from: n */
    RecyclerView f5859n;

    /* renamed from: o */
    private C1125j f5860o;

    /* renamed from: p */
    C1287e f5861p;

    /* renamed from: q */
    private C1284b f5862q;

    /* renamed from: r */
    private C1285c f5863r;

    /* renamed from: s */
    private C1286d f5864s;

    /* renamed from: t */
    private RecyclerView.AbstractC1096l f5865t;

    /* renamed from: u */
    private boolean f5866u;

    /* renamed from: v */
    private boolean f5867v;

    /* renamed from: w */
    private int f5868w;

    /* renamed from: x */
    AbstractC1273e f5869x;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1268a();

        /* renamed from: c */
        int f5870c;

        /* renamed from: f */
        int f5871f;

        /* renamed from: g */
        Parcelable f5872g;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$SavedState$a */
        static class C1268a implements Parcelable.ClassLoaderCreator<SavedState> {
            C1268a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            m7237f(parcel, null);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m7237f(parcel, classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: f */
        private void m7237f(Parcel parcel, ClassLoader classLoader) {
            this.f5870c = parcel.readInt();
            this.f5871f = parcel.readInt();
            this.f5872g = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f5870c);
            parcel.writeInt(this.f5871f);
            parcel.writeParcelable(this.f5872g, i6);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    class C1269a extends AbstractC1275g {
        C1269a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1275g, androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: a */
        public void mo6123a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f5854i = true;
            viewPager2.f5861p.m7289l();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    class C1270b extends AbstractC1277i {
        C1270b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
        /* renamed from: a */
        public void mo7241a(int i6) {
            if (i6 == 0) {
                ViewPager2.this.m7236l();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
        /* renamed from: c */
        public void mo7242c(int i6) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f5853h != i6) {
                viewPager2.f5853h = i6;
                viewPager2.f5869x.mo7259q();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    class C1271c extends AbstractC1277i {
        C1271c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1277i
        /* renamed from: c */
        public void mo7242c(int i6) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f5859n.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    class C1272d implements RecyclerView.InterfaceC1100p {
        C1272d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1100p
        /* renamed from: a */
        public void mo6273a(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1100p
        /* renamed from: b */
        public void mo6274b(View view) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    private abstract class AbstractC1273e {
        private AbstractC1273e() {
        }

        /* synthetic */ AbstractC1273e(ViewPager2 viewPager2, C1269a c1269a) {
            this();
        }

        /* renamed from: a */
        boolean mo7243a() {
            return false;
        }

        /* renamed from: b */
        boolean mo7244b(int i6) {
            return false;
        }

        /* renamed from: c */
        boolean mo7245c(int i6, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        boolean mo7246d() {
            return false;
        }

        /* renamed from: e */
        void mo7247e(RecyclerView.Adapter<?> adapter) {
        }

        /* renamed from: f */
        void mo7248f(RecyclerView.Adapter<?> adapter) {
        }

        /* renamed from: g */
        String mo7249g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: h */
        void mo7250h(C1284b c1284b, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        void mo7251i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: j */
        void mo7252j(C0634c0 c0634c0) {
        }

        /* renamed from: k */
        boolean mo7253k(int i6) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        boolean mo7254l(int i6, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        void mo7255m() {
        }

        /* renamed from: n */
        CharSequence mo7256n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        void mo7257o(AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: p */
        void mo7258p() {
        }

        /* renamed from: q */
        void mo7259q() {
        }

        /* renamed from: r */
        void mo7260r() {
        }

        /* renamed from: s */
        void mo7261s() {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    class C1274f extends AbstractC1273e {
        C1274f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: b */
        public boolean mo7244b(int i6) {
            return (i6 == 8192 || i6 == 4096) && !ViewPager2.this.m7233e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: d */
        public boolean mo7246d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: j */
        public void mo7252j(C0634c0 c0634c0) {
            if (ViewPager2.this.m7233e()) {
                return;
            }
            c0634c0.m3445T(C0634c0.a.f3380r);
            c0634c0.m3445T(C0634c0.a.f3379q);
            c0634c0.m3491y0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: k */
        public boolean mo7253k(int i6) {
            if (mo7244b(i6)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: n */
        public CharSequence mo7256n() {
            if (mo7246d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    private static abstract class AbstractC1275g extends RecyclerView.AbstractC1093i {
        private AbstractC1275g() {
        }

        /* synthetic */ AbstractC1275g(C1269a c1269a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: a */
        public abstract void mo6123a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: b */
        public final void mo6124b(int i6, int i7) {
            mo6123a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: c */
        public final void mo6125c(int i6, int i7, Object obj) {
            mo6123a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: d */
        public final void mo6126d(int i6, int i7) {
            mo6123a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1093i
        /* renamed from: e */
        public final void mo6127e(int i6, int i7) {
            mo6123a();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    private class C1276h extends LinearLayoutManager {
        C1276h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: M1 */
        protected void mo5838M1(RecyclerView.C1109y c1109y, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo5838M1(c1109y, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
        /* renamed from: N0 */
        public void mo6199N0(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, C0634c0 c0634c0) {
            super.mo6199N0(c1105u, c1109y, c0634c0);
            ViewPager2.this.f5869x.mo7252j(c0634c0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
        /* renamed from: h1 */
        public boolean mo6234h1(RecyclerView.C1105u c1105u, RecyclerView.C1109y c1109y, int i6, Bundle bundle) {
            return ViewPager2.this.f5869x.mo7244b(i6) ? ViewPager2.this.f5869x.mo7253k(i6) : super.mo6234h1(c1105u, c1109y, i6, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1099o
        /* renamed from: s1 */
        public boolean mo6255s1(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
            return false;
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    public static abstract class AbstractC1277i {
        /* renamed from: a */
        public void mo7241a(int i6) {
        }

        /* renamed from: b */
        public void mo7262b(int i6, float f6, int i7) {
        }

        /* renamed from: c */
        public void mo7242c(int i6) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    class C1278j extends AbstractC1273e {

        /* renamed from: b */
        private final InterfaceC0640f0 f5880b;

        /* renamed from: c */
        private final InterfaceC0640f0 f5881c;

        /* renamed from: d */
        private RecyclerView.AbstractC1093i f5882d;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        class a implements InterfaceC0640f0 {
            a() {
            }

            @Override // androidx.core.view.accessibility.InterfaceC0640f0
            /* renamed from: a */
            public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
                C1278j.this.m7265v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        class b implements InterfaceC0640f0 {
            b() {
            }

            @Override // androidx.core.view.accessibility.InterfaceC0640f0
            /* renamed from: a */
            public boolean mo3518a(View view, InterfaceC0640f0.a aVar) {
                C1278j.this.m7265v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        class c extends AbstractC1275g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1275g, androidx.recyclerview.widget.RecyclerView.AbstractC1093i
            /* renamed from: a */
            public void mo6123a() {
                C1278j.this.m7266w();
            }
        }

        C1278j() {
            super(ViewPager2.this, null);
            this.f5880b = new a();
            this.f5881c = new b();
        }

        /* renamed from: t */
        private void m7263t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i6;
            int i7;
            if (ViewPager2.this.getAdapter() == null) {
                i6 = 0;
            } else {
                if (ViewPager2.this.getOrientation() != 1) {
                    i7 = ViewPager2.this.getAdapter().mo6017e();
                    i6 = 0;
                    C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(i6, i7, false, 0));
                }
                i6 = ViewPager2.this.getAdapter().mo6017e();
            }
            i7 = 0;
            C0634c0.m3407I0(accessibilityNodeInfo).m3458e0(C0634c0.b.m3498b(i6, i7, false, 0));
        }

        /* renamed from: u */
        private void m7264u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int mo6017e;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (mo6017e = adapter.mo6017e()) == 0 || !ViewPager2.this.m7233e()) {
                return;
            }
            if (ViewPager2.this.f5853h > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f5853h < mo6017e - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: a */
        public boolean mo7243a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: c */
        public boolean mo7245c(int i6, Bundle bundle) {
            return i6 == 8192 || i6 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: e */
        public void mo7247e(RecyclerView.Adapter<?> adapter) {
            m7266w();
            if (adapter != null) {
                adapter.m6037y(this.f5882d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: f */
        public void mo7248f(RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.m6012A(this.f5882d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: g */
        public String mo7249g() {
            if (mo7243a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: h */
        public void mo7250h(C1284b c1284b, RecyclerView recyclerView) {
            C0664b1.m3560F0(recyclerView, 2);
            this.f5882d = new c();
            if (C0664b1.m3553C(ViewPager2.this) == 0) {
                C0664b1.m3560F0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: i */
        public void mo7251i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m7263t(accessibilityNodeInfo);
            m7264u(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: l */
        public boolean mo7254l(int i6, Bundle bundle) {
            if (!mo7245c(i6, bundle)) {
                throw new IllegalStateException();
            }
            m7265v(i6 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: m */
        public void mo7255m() {
            m7266w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: o */
        public void mo7257o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo7249g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: p */
        public void mo7258p() {
            m7266w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: q */
        public void mo7259q() {
            m7266w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: r */
        public void mo7260r() {
            m7266w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC1273e
        /* renamed from: s */
        public void mo7261s() {
            m7266w();
        }

        /* renamed from: v */
        void m7265v(int i6) {
            if (ViewPager2.this.m7233e()) {
                ViewPager2.this.m7235i(i6, true);
            }
        }

        /* renamed from: w */
        void m7266w() {
            int mo6017e;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i6 = R.id.accessibilityActionPageLeft;
            C0664b1.m3626o0(viewPager2, R.id.accessibilityActionPageLeft);
            C0664b1.m3626o0(viewPager2, R.id.accessibilityActionPageRight);
            C0664b1.m3626o0(viewPager2, R.id.accessibilityActionPageUp);
            C0664b1.m3626o0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (mo6017e = ViewPager2.this.getAdapter().mo6017e()) == 0 || !ViewPager2.this.m7233e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f5853h < mo6017e - 1) {
                    C0664b1.m3630q0(viewPager2, new C0634c0.a(R.id.accessibilityActionPageDown, null), null, this.f5880b);
                }
                if (ViewPager2.this.f5853h > 0) {
                    C0664b1.m3630q0(viewPager2, new C0634c0.a(R.id.accessibilityActionPageUp, null), null, this.f5881c);
                    return;
                }
                return;
            }
            boolean m7232d = ViewPager2.this.m7232d();
            int i7 = m7232d ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (m7232d) {
                i6 = R.id.accessibilityActionPageRight;
            }
            if (ViewPager2.this.f5853h < mo6017e - 1) {
                C0664b1.m3630q0(viewPager2, new C0634c0.a(i7, null), null, this.f5880b);
            }
            if (ViewPager2.this.f5853h > 0) {
                C0664b1.m3630q0(viewPager2, new C0634c0.a(i6, null), null, this.f5881c);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    public interface InterfaceC1279k {
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    private class C1280l extends C1125j {
        C1280l() {
        }

        @Override // androidx.recyclerview.widget.C1125j, androidx.recyclerview.widget.AbstractC1129n
        /* renamed from: f */
        public View mo6622f(RecyclerView.AbstractC1099o abstractC1099o) {
            if (ViewPager2.this.m7231c()) {
                return null;
            }
            return super.mo6622f(abstractC1099o);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    private class C1281m extends RecyclerView {
        C1281m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f5869x.mo7246d() ? ViewPager2.this.f5869x.mo7256n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f5853h);
            accessibilityEvent.setToIndex(ViewPager2.this.f5853h);
            ViewPager2.this.f5869x.mo7257o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m7233e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m7233e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$n */
    private static class RunnableC1282n implements Runnable {

        /* renamed from: c */
        private final int f5889c;

        /* renamed from: f */
        private final RecyclerView f5890f;

        RunnableC1282n(int i6, RecyclerView recyclerView) {
            this.f5889c = i6;
            this.f5890f = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5890f.m5993q1(this.f5889c);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f5850c = new Rect();
        this.f5851f = new Rect();
        this.f5852g = new C1284b(3);
        this.f5854i = false;
        this.f5855j = new C1269a();
        this.f5857l = -1;
        this.f5865t = null;
        this.f5866u = false;
        this.f5867v = true;
        this.f5868w = -1;
        m7226b(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5850c = new Rect();
        this.f5851f = new Rect();
        this.f5852g = new C1284b(3);
        this.f5854i = false;
        this.f5855j = new C1269a();
        this.f5857l = -1;
        this.f5865t = null;
        this.f5866u = false;
        this.f5867v = true;
        this.f5868w = -1;
        m7226b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5850c = new Rect();
        this.f5851f = new Rect();
        this.f5852g = new C1284b(3);
        this.f5854i = false;
        this.f5855j = new C1269a();
        this.f5857l = -1;
        this.f5865t = null;
        this.f5866u = false;
        this.f5867v = true;
        this.f5868w = -1;
        m7226b(context, attributeSet);
    }

    /* renamed from: a */
    private RecyclerView.InterfaceC1100p m7225a() {
        return new C1272d();
    }

    /* renamed from: b */
    private void m7226b(Context context, AttributeSet attributeSet) {
        this.f5869x = f5849y ? new C1278j() : new C1274f();
        C1281m c1281m = new C1281m(context);
        this.f5859n = c1281m;
        c1281m.setId(C0664b1.m3621m());
        this.f5859n.setDescendantFocusability(131072);
        C1276h c1276h = new C1276h(context);
        this.f5856k = c1276h;
        this.f5859n.setLayoutManager(c1276h);
        this.f5859n.setScrollingTouchSlop(1);
        m7229j(context, attributeSet);
        this.f5859n.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f5859n.m5977j(m7225a());
        C1287e c1287e = new C1287e(this);
        this.f5861p = c1287e;
        this.f5863r = new C1285c(this, c1287e, this.f5859n);
        C1280l c1280l = new C1280l();
        this.f5860o = c1280l;
        c1280l.m6651b(this.f5859n);
        this.f5859n.m5981l(this.f5861p);
        C1284b c1284b = new C1284b(3);
        this.f5862q = c1284b;
        this.f5861p.m7291o(c1284b);
        C1270b c1270b = new C1270b();
        C1271c c1271c = new C1271c();
        this.f5862q.m7273d(c1270b);
        this.f5862q.m7273d(c1271c);
        this.f5869x.mo7250h(this.f5862q, this.f5859n);
        this.f5862q.m7273d(this.f5852g);
        C1286d c1286d = new C1286d(this.f5856k);
        this.f5864s = c1286d;
        this.f5862q.m7273d(c1286d);
        RecyclerView recyclerView = this.f5859n;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: f */
    private void m7227f(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.m6037y(this.f5855j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    private void m7228h() {
        RecyclerView.Adapter adapter;
        if (this.f5857l == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f5858m;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC1267a) {
                ((InterfaceC1267a) adapter).m7224b(parcelable);
            }
            this.f5858m = null;
        }
        int max = Math.max(0, Math.min(this.f5857l, adapter.mo6017e() - 1));
        this.f5853h = max;
        this.f5857l = -1;
        this.f5859n.m5976i1(max);
        this.f5869x.mo7255m();
    }

    /* renamed from: j */
    private void m7229j(Context context, AttributeSet attributeSet) {
        int[] iArr = C3451a.ViewPager2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(C3451a.ViewPager2_android_orientation, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: k */
    private void m7230k(RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.m6012A(this.f5855j);
        }
    }

    /* renamed from: c */
    public boolean m7231c() {
        return this.f5863r.m7274a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i6) {
        return this.f5859n.canScrollHorizontally(i6);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i6) {
        return this.f5859n.canScrollVertically(i6);
    }

    /* renamed from: d */
    boolean m7232d() {
        return this.f5856k.m6214Z() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i6 = ((SavedState) parcelable).f5870c;
            sparseArray.put(this.f5859n.getId(), sparseArray.get(i6));
            sparseArray.remove(i6);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m7228h();
    }

    /* renamed from: e */
    public boolean m7233e() {
        return this.f5867v;
    }

    /* renamed from: g */
    public void m7234g() {
        this.f5864s.m7275d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f5869x.mo7243a() ? this.f5869x.mo7249g() : super.getAccessibilityClassName();
    }

    public RecyclerView.Adapter getAdapter() {
        return this.f5859n.getAdapter();
    }

    public int getCurrentItem() {
        return this.f5853h;
    }

    public int getItemDecorationCount() {
        return this.f5859n.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f5868w;
    }

    public int getOrientation() {
        return this.f5856k.m5856l2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f5859n;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f5861p.m7286h();
    }

    /* renamed from: i */
    void m7235i(int i6, boolean z5) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f5857l != -1) {
                this.f5857l = Math.max(i6, 0);
                return;
            }
            return;
        }
        if (adapter.mo6017e() <= 0) {
            return;
        }
        int min = Math.min(Math.max(i6, 0), adapter.mo6017e() - 1);
        if (min == this.f5853h && this.f5861p.m7288j()) {
            return;
        }
        int i7 = this.f5853h;
        if (min == i7 && z5) {
            return;
        }
        double d6 = i7;
        this.f5853h = min;
        this.f5869x.mo7259q();
        if (!this.f5861p.m7288j()) {
            d6 = this.f5861p.m7285g();
        }
        this.f5861p.m7290m(min, z5);
        if (!z5) {
            this.f5859n.m5976i1(min);
            return;
        }
        double d7 = min;
        if (Math.abs(d7 - d6) <= 3.0d) {
            this.f5859n.m5993q1(min);
            return;
        }
        this.f5859n.m5976i1(d7 > d6 ? min - 3 : min + 3);
        RecyclerView recyclerView = this.f5859n;
        recyclerView.post(new RunnableC1282n(min, recyclerView));
    }

    /* renamed from: l */
    void m7236l() {
        C1125j c1125j = this.f5860o;
        if (c1125j == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View mo6622f = c1125j.mo6622f(this.f5856k);
        if (mo6622f == null) {
            return;
        }
        int m6233h0 = this.f5856k.m6233h0(mo6622f);
        if (m6233h0 != this.f5853h && getScrollState() == 0) {
            this.f5862q.mo7242c(m6233h0);
        }
        this.f5854i = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f5869x.mo7251i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int measuredWidth = this.f5859n.getMeasuredWidth();
        int measuredHeight = this.f5859n.getMeasuredHeight();
        this.f5850c.left = getPaddingLeft();
        this.f5850c.right = (i8 - i6) - getPaddingRight();
        this.f5850c.top = getPaddingTop();
        this.f5850c.bottom = (i9 - i7) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f5850c, this.f5851f);
        RecyclerView recyclerView = this.f5859n;
        Rect rect = this.f5851f;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f5854i) {
            m7236l();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        measureChild(this.f5859n, i6, i7);
        int measuredWidth = this.f5859n.getMeasuredWidth();
        int measuredHeight = this.f5859n.getMeasuredHeight();
        int measuredState = this.f5859n.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f5857l = savedState.f5871f;
        this.f5858m = savedState.f5872g;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5870c = this.f5859n.getId();
        int i6 = this.f5857l;
        if (i6 == -1) {
            i6 = this.f5853h;
        }
        savedState.f5871f = i6;
        Parcelable parcelable = this.f5858m;
        if (parcelable == null) {
            Object adapter = this.f5859n.getAdapter();
            if (adapter instanceof InterfaceC1267a) {
                parcelable = ((InterfaceC1267a) adapter).m7223a();
            }
            return savedState;
        }
        savedState.f5872g = parcelable;
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i6, Bundle bundle) {
        return this.f5869x.mo7245c(i6, bundle) ? this.f5869x.mo7254l(i6, bundle) : super.performAccessibilityAction(i6, bundle);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f5859n.getAdapter();
        this.f5869x.mo7248f(adapter2);
        m7230k(adapter2);
        this.f5859n.setAdapter(adapter);
        this.f5853h = 0;
        m7228h();
        this.f5869x.mo7247e(adapter);
        m7227f(adapter);
    }

    public void setCurrentItem(int i6) {
        setCurrentItem(i6, true);
    }

    public void setCurrentItem(int i6, boolean z5) {
        if (m7231c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m7235i(i6, z5);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i6) {
        super.setLayoutDirection(i6);
        this.f5869x.mo7258p();
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1 && i6 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f5868w = i6;
        this.f5859n.requestLayout();
    }

    public void setOrientation(int i6) {
        this.f5856k.m5867y2(i6);
        this.f5869x.mo7260r();
    }

    public void setPageTransformer(InterfaceC1279k interfaceC1279k) {
        boolean z5 = this.f5866u;
        if (interfaceC1279k != null) {
            if (!z5) {
                this.f5865t = this.f5859n.getItemAnimator();
                this.f5866u = true;
            }
            this.f5859n.setItemAnimator(null);
        } else if (z5) {
            this.f5859n.setItemAnimator(this.f5865t);
            this.f5865t = null;
            this.f5866u = false;
        }
        this.f5864s.m7275d();
        if (interfaceC1279k == null) {
            return;
        }
        this.f5864s.m7276e(interfaceC1279k);
        m7234g();
    }

    public void setUserInputEnabled(boolean z5) {
        this.f5867v = z5;
        this.f5869x.mo7261s();
    }
}
