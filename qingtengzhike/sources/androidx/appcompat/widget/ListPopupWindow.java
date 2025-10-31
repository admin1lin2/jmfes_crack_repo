package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.InterfaceC0177p;
import androidx.core.view.C0664b1;
import androidx.core.widget.C0822n;
import java.lang.reflect.Method;
import p014c.C1358a;
import p014c.C1367j;

/* loaded from: classes.dex */
public class ListPopupWindow implements InterfaceC0177p {

    /* renamed from: K */
    private static Method f1096K;

    /* renamed from: L */
    private static Method f1097L;

    /* renamed from: M */
    private static Method f1098M;

    /* renamed from: A */
    final RunnableC0224i f1099A;

    /* renamed from: B */
    private final ViewOnTouchListenerC0223h f1100B;

    /* renamed from: C */
    private final C0222g f1101C;

    /* renamed from: D */
    private final RunnableC0220e f1102D;

    /* renamed from: E */
    private Runnable f1103E;

    /* renamed from: F */
    final Handler f1104F;

    /* renamed from: G */
    private final Rect f1105G;

    /* renamed from: H */
    private Rect f1106H;

    /* renamed from: I */
    private boolean f1107I;

    /* renamed from: J */
    PopupWindow f1108J;

    /* renamed from: c */
    private Context f1109c;

    /* renamed from: f */
    private ListAdapter f1110f;

    /* renamed from: g */
    C0335s1 f1111g;

    /* renamed from: h */
    private int f1112h;

    /* renamed from: i */
    private int f1113i;

    /* renamed from: j */
    private int f1114j;

    /* renamed from: k */
    private int f1115k;

    /* renamed from: l */
    private int f1116l;

    /* renamed from: m */
    private boolean f1117m;

    /* renamed from: n */
    private boolean f1118n;

    /* renamed from: o */
    private boolean f1119o;

    /* renamed from: p */
    private int f1120p;

    /* renamed from: q */
    private boolean f1121q;

    /* renamed from: r */
    private boolean f1122r;

    /* renamed from: s */
    int f1123s;

    /* renamed from: t */
    private View f1124t;

    /* renamed from: u */
    private int f1125u;

    /* renamed from: v */
    private DataSetObserver f1126v;

    /* renamed from: w */
    private View f1127w;

    /* renamed from: x */
    private Drawable f1128x;

    /* renamed from: y */
    private AdapterView.OnItemClickListener f1129y;

    /* renamed from: z */
    private AdapterView.OnItemSelectedListener f1130z;

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$a */
    class RunnableC0216a implements Runnable {
        RunnableC0216a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View m980t = ListPopupWindow.this.m980t();
            if (m980t == null || m980t.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.mo660a();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$b */
    class C0217b implements AdapterView.OnItemSelectedListener {
        C0217b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            C0335s1 c0335s1;
            if (i6 == -1 || (c0335s1 = ListPopupWindow.this.f1111g) == null) {
                return;
            }
            c0335s1.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$c */
    static class C0218c {
        /* renamed from: a */
        static int m986a(PopupWindow popupWindow, View view, int i6, boolean z5) {
            int maxAvailableHeight;
            maxAvailableHeight = popupWindow.getMaxAvailableHeight(view, i6, z5);
            return maxAvailableHeight;
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$d */
    static class C0219d {
        /* renamed from: a */
        static void m987a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* renamed from: b */
        static void m988b(PopupWindow popupWindow, boolean z5) {
            popupWindow.setIsClippedToScreen(z5);
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$e */
    private class RunnableC0220e implements Runnable {
        RunnableC0220e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.m978r();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$f */
    private class C0221f extends DataSetObserver {
        C0221f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.mo661c()) {
                ListPopupWindow.this.mo660a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$g */
    private class C0222g implements AbsListView.OnScrollListener {
        C0222g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i6) {
            if (i6 != 1 || ListPopupWindow.this.m956A() || ListPopupWindow.this.f1108J.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.f1104F.removeCallbacks(listPopupWindow.f1099A);
            ListPopupWindow.this.f1099A.run();
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$h */
    private class ViewOnTouchListenerC0223h implements View.OnTouchListener {
        ViewOnTouchListenerC0223h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.f1108J) != null && popupWindow.isShowing() && x5 >= 0 && x5 < ListPopupWindow.this.f1108J.getWidth() && y5 >= 0 && y5 < ListPopupWindow.this.f1108J.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.f1104F.postDelayed(listPopupWindow.f1099A, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.f1104F.removeCallbacks(listPopupWindow2.f1099A);
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ListPopupWindow$i */
    private class RunnableC0224i implements Runnable {
        RunnableC0224i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0335s1 c0335s1 = ListPopupWindow.this.f1111g;
            if (c0335s1 == null || !C0664b1.m3594X(c0335s1) || ListPopupWindow.this.f1111g.getCount() <= ListPopupWindow.this.f1111g.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f1111g.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f1123s) {
                listPopupWindow.f1108J.setInputMethodMode(2);
                ListPopupWindow.this.mo660a();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f1096K = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f1098M = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f1097L = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, C1358a.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.listPopupWindowStyle);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f1112h = -2;
        this.f1113i = -2;
        this.f1116l = 1002;
        this.f1120p = 0;
        this.f1121q = false;
        this.f1122r = false;
        this.f1123s = Integer.MAX_VALUE;
        this.f1125u = 0;
        this.f1099A = new RunnableC0224i();
        this.f1100B = new ViewOnTouchListenerC0223h();
        this.f1101C = new C0222g();
        this.f1102D = new RunnableC0220e();
        this.f1105G = new Rect();
        this.f1109c = context;
        this.f1104F = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1367j.ListPopupWindow, i6, i7);
        this.f1114j = obtainStyledAttributes.getDimensionPixelOffset(C1367j.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(C1367j.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1115k = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1117m = true;
        }
        obtainStyledAttributes.recycle();
        C0305l c0305l = new C0305l(context, attributeSet, i6, i7);
        this.f1108J = c0305l;
        c0305l.setInputMethodMode(1);
    }

    /* renamed from: C */
    private void m952C() {
        View view = this.f1124t;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1124t);
            }
        }
    }

    /* renamed from: O */
    private void m953O(boolean z5) {
        if (Build.VERSION.SDK_INT > 28) {
            C0219d.m988b(this.f1108J, z5);
            return;
        }
        Method method = f1096K;
        if (method != null) {
            try {
                method.invoke(this.f1108J, Boolean.valueOf(z5));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0151  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m954q() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ListPopupWindow.m954q():int");
    }

    /* renamed from: u */
    private int m955u(View view, int i6, boolean z5) {
        if (Build.VERSION.SDK_INT > 23) {
            return C0218c.m986a(this.f1108J, view, i6, z5);
        }
        Method method = f1097L;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f1108J, view, Integer.valueOf(i6), Boolean.valueOf(z5))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f1108J.getMaxAvailableHeight(view, i6);
    }

    /* renamed from: A */
    public boolean m956A() {
        return this.f1108J.getInputMethodMode() == 2;
    }

    /* renamed from: B */
    public boolean m957B() {
        return this.f1107I;
    }

    /* renamed from: D */
    public void m958D(View view) {
        this.f1127w = view;
    }

    /* renamed from: E */
    public void m959E(int i6) {
        this.f1108J.setAnimationStyle(i6);
    }

    /* renamed from: F */
    public void m960F(int i6) {
        Drawable background = this.f1108J.getBackground();
        if (background == null) {
            m971R(i6);
            return;
        }
        background.getPadding(this.f1105G);
        Rect rect = this.f1105G;
        this.f1113i = rect.left + rect.right + i6;
    }

    /* renamed from: G */
    public void m961G(int i6) {
        this.f1120p = i6;
    }

    /* renamed from: H */
    public void m962H(Rect rect) {
        this.f1106H = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: I */
    public void m963I(int i6) {
        this.f1108J.setInputMethodMode(i6);
    }

    /* renamed from: J */
    public void m964J(boolean z5) {
        this.f1107I = z5;
        this.f1108J.setFocusable(z5);
    }

    /* renamed from: K */
    public void m965K(PopupWindow.OnDismissListener onDismissListener) {
        this.f1108J.setOnDismissListener(onDismissListener);
    }

    /* renamed from: L */
    public void m966L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1129y = onItemClickListener;
    }

    /* renamed from: M */
    public void m967M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1130z = onItemSelectedListener;
    }

    /* renamed from: N */
    public void m968N(boolean z5) {
        this.f1119o = true;
        this.f1118n = z5;
    }

    /* renamed from: P */
    public void m969P(int i6) {
        this.f1125u = i6;
    }

    /* renamed from: Q */
    public void m970Q(int i6) {
        C0335s1 c0335s1 = this.f1111g;
        if (!mo661c() || c0335s1 == null) {
            return;
        }
        c0335s1.setListSelectionHidden(false);
        c0335s1.setSelection(i6);
        if (c0335s1.getChoiceMode() != 0) {
            c0335s1.setItemChecked(i6, true);
        }
    }

    /* renamed from: R */
    public void m971R(int i6) {
        this.f1113i = i6;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: a */
    public void mo660a() {
        int m954q = m954q();
        boolean m956A = m956A();
        C0822n.m4256b(this.f1108J, this.f1116l);
        if (this.f1108J.isShowing()) {
            if (C0664b1.m3594X(m980t())) {
                int i6 = this.f1113i;
                if (i6 == -1) {
                    i6 = -1;
                } else if (i6 == -2) {
                    i6 = m980t().getWidth();
                }
                int i7 = this.f1112h;
                if (i7 == -1) {
                    if (!m956A) {
                        m954q = -1;
                    }
                    if (m956A) {
                        this.f1108J.setWidth(this.f1113i == -1 ? -1 : 0);
                        this.f1108J.setHeight(0);
                    } else {
                        this.f1108J.setWidth(this.f1113i == -1 ? -1 : 0);
                        this.f1108J.setHeight(-1);
                    }
                } else if (i7 != -2) {
                    m954q = i7;
                }
                this.f1108J.setOutsideTouchable((this.f1122r || this.f1121q) ? false : true);
                this.f1108J.update(m980t(), this.f1114j, this.f1115k, i6 < 0 ? -1 : i6, m954q < 0 ? -1 : m954q);
                return;
            }
            return;
        }
        int i8 = this.f1113i;
        if (i8 == -1) {
            i8 = -1;
        } else if (i8 == -2) {
            i8 = m980t().getWidth();
        }
        int i9 = this.f1112h;
        if (i9 == -1) {
            m954q = -1;
        } else if (i9 != -2) {
            m954q = i9;
        }
        this.f1108J.setWidth(i8);
        this.f1108J.setHeight(m954q);
        m953O(true);
        this.f1108J.setOutsideTouchable((this.f1122r || this.f1121q) ? false : true);
        this.f1108J.setTouchInterceptor(this.f1100B);
        if (this.f1119o) {
            C0822n.m4255a(this.f1108J, this.f1118n);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f1098M;
            if (method != null) {
                try {
                    method.invoke(this.f1108J, this.f1106H);
                } catch (Exception e6) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e6);
                }
            }
        } else {
            C0219d.m987a(this.f1108J, this.f1106H);
        }
        C0822n.m4257c(this.f1108J, m980t(), this.f1114j, this.f1115k, this.f1120p);
        this.f1111g.setSelection(-1);
        if (!this.f1107I || this.f1111g.isInTouchMode()) {
            m978r();
        }
        if (this.f1107I) {
            return;
        }
        this.f1104F.post(this.f1102D);
    }

    /* renamed from: b */
    public void m972b(Drawable drawable) {
        this.f1108J.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: c */
    public boolean mo661c() {
        return this.f1108J.isShowing();
    }

    /* renamed from: d */
    public int m973d() {
        return this.f1114j;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    public void dismiss() {
        this.f1108J.dismiss();
        m952C();
        this.f1108J.setContentView(null);
        this.f1111g = null;
        this.f1104F.removeCallbacks(this.f1099A);
    }

    /* renamed from: g */
    public Drawable m974g() {
        return this.f1108J.getBackground();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: h */
    public ListView mo663h() {
        return this.f1111g;
    }

    /* renamed from: j */
    public void m975j(int i6) {
        this.f1115k = i6;
        this.f1117m = true;
    }

    /* renamed from: l */
    public void m976l(int i6) {
        this.f1114j = i6;
    }

    /* renamed from: n */
    public int m977n() {
        if (this.f1117m) {
            return this.f1115k;
        }
        return 0;
    }

    /* renamed from: p */
    public void mo926p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1126v;
        if (dataSetObserver == null) {
            this.f1126v = new C0221f();
        } else {
            ListAdapter listAdapter2 = this.f1110f;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1110f = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1126v);
        }
        C0335s1 c0335s1 = this.f1111g;
        if (c0335s1 != null) {
            c0335s1.setAdapter(this.f1110f);
        }
    }

    /* renamed from: r */
    public void m978r() {
        C0335s1 c0335s1 = this.f1111g;
        if (c0335s1 != null) {
            c0335s1.setListSelectionHidden(true);
            c0335s1.requestLayout();
        }
    }

    /* renamed from: s */
    C0335s1 mo979s(Context context, boolean z5) {
        return new C0335s1(context, z5);
    }

    /* renamed from: t */
    public View m980t() {
        return this.f1127w;
    }

    /* renamed from: v */
    public Object m981v() {
        if (mo661c()) {
            return this.f1111g.getSelectedItem();
        }
        return null;
    }

    /* renamed from: w */
    public long m982w() {
        if (mo661c()) {
            return this.f1111g.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* renamed from: x */
    public int m983x() {
        if (mo661c()) {
            return this.f1111g.getSelectedItemPosition();
        }
        return -1;
    }

    /* renamed from: y */
    public View m984y() {
        if (mo661c()) {
            return this.f1111g.getSelectedView();
        }
        return null;
    }

    /* renamed from: z */
    public int m985z() {
        return this.f1113i;
    }
}
