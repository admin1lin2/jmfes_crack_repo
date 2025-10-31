package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.C0672c3;
import androidx.core.widget.C0820l;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p014c.C1358a;
import p029e.C2399c;

/* renamed from: androidx.appcompat.widget.s1 */
/* loaded from: classes.dex */
class C0335s1 extends ListView {

    /* renamed from: c */
    private final Rect f1519c;

    /* renamed from: f */
    private int f1520f;

    /* renamed from: g */
    private int f1521g;

    /* renamed from: h */
    private int f1522h;

    /* renamed from: i */
    private int f1523i;

    /* renamed from: j */
    private int f1524j;

    /* renamed from: k */
    private Field f1525k;

    /* renamed from: l */
    private c f1526l;

    /* renamed from: m */
    private boolean f1527m;

    /* renamed from: n */
    private boolean f1528n;

    /* renamed from: o */
    private boolean f1529o;

    /* renamed from: p */
    private C0672c3 f1530p;

    /* renamed from: q */
    private C0820l f1531q;

    /* renamed from: r */
    d f1532r;

    /* renamed from: androidx.appcompat.widget.s1$a */
    static class a {
        /* renamed from: a */
        static void m1439a(View view, float f6, float f7) {
            view.drawableHotspotChanged(f6, f7);
        }
    }

    /* renamed from: androidx.appcompat.widget.s1$b */
    static class b {

        /* renamed from: a */
        private static Method f1533a;

        /* renamed from: b */
        private static Method f1534b;

        /* renamed from: c */
        private static Method f1535c;

        /* renamed from: d */
        private static boolean f1536d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f1533a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f1534b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f1535c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f1536d = true;
            } catch (NoSuchMethodException e6) {
                e6.printStackTrace();
            }
        }

        /* renamed from: a */
        static boolean m1440a() {
            return f1536d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: b */
        static void m1441b(C0335s1 c0335s1, int i6, View view) {
            try {
                f1533a.invoke(c0335s1, Integer.valueOf(i6), view, Boolean.FALSE, -1, -1);
                f1534b.invoke(c0335s1, Integer.valueOf(i6));
                f1535c.invoke(c0335s1, Integer.valueOf(i6));
            } catch (IllegalAccessException | InvocationTargetException e6) {
                e6.printStackTrace();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.s1$c */
    private static class c extends C2399c {

        /* renamed from: f */
        private boolean f1537f;

        c(Drawable drawable) {
            super(drawable);
            this.f1537f = true;
        }

        /* renamed from: b */
        void m1442b(boolean z5) {
            this.f1537f = z5;
        }

        @Override // p029e.C2399c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1537f) {
                super.draw(canvas);
            }
        }

        @Override // p029e.C2399c, android.graphics.drawable.Drawable
        public void setHotspot(float f6, float f7) {
            if (this.f1537f) {
                super.setHotspot(f6, f7);
            }
        }

        @Override // p029e.C2399c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i6, int i7, int i8, int i9) {
            if (this.f1537f) {
                super.setHotspotBounds(i6, i7, i8, i9);
            }
        }

        @Override // p029e.C2399c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1537f) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p029e.C2399c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z5, boolean z6) {
            if (this.f1537f) {
                return super.setVisible(z5, z6);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.s1$d */
    private class d implements Runnable {
        d() {
        }

        /* renamed from: a */
        public void m1443a() {
            C0335s1 c0335s1 = C0335s1.this;
            c0335s1.f1532r = null;
            c0335s1.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m1444b() {
            C0335s1.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C0335s1 c0335s1 = C0335s1.this;
            c0335s1.f1532r = null;
            c0335s1.drawableStateChanged();
        }
    }

    C0335s1(Context context, boolean z5) {
        super(context, null, C1358a.dropDownListViewStyle);
        this.f1519c = new Rect();
        this.f1520f = 0;
        this.f1521g = 0;
        this.f1522h = 0;
        this.f1523i = 0;
        this.f1528n = z5;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f1525k = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m1430a() {
        this.f1529o = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1524j - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C0672c3 c0672c3 = this.f1530p;
        if (c0672c3 != null) {
            c0672c3.m3819c();
            this.f1530p = null;
        }
    }

    /* renamed from: b */
    private void m1431b(View view, int i6) {
        performItemClick(view, i6, getItemIdAtPosition(i6));
    }

    /* renamed from: c */
    private void m1432c(Canvas canvas) {
        Drawable selector;
        if (this.f1519c.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f1519c);
        selector.draw(canvas);
    }

    /* renamed from: f */
    private void m1433f(int i6, View view) {
        Rect rect = this.f1519c;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1520f;
        rect.top -= this.f1521g;
        rect.right += this.f1522h;
        rect.bottom += this.f1523i;
        try {
            boolean z5 = this.f1525k.getBoolean(this);
            if (view.isEnabled() != z5) {
                this.f1525k.set(this, Boolean.valueOf(!z5));
                if (i6 != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e6) {
            e6.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m1434g(int i6, View view) {
        Drawable selector = getSelector();
        boolean z5 = (selector == null || i6 == -1) ? false : true;
        if (z5) {
            selector.setVisible(false, false);
        }
        m1433f(i6, view);
        if (z5) {
            Rect rect = this.f1519c;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C0537a.m3107k(selector, exactCenterX, exactCenterY);
        }
    }

    /* renamed from: h */
    private void m1435h(int i6, View view, float f6, float f7) {
        m1434g(i6, view);
        Drawable selector = getSelector();
        if (selector == null || i6 == -1) {
            return;
        }
        C0537a.m3107k(selector, f6, f7);
    }

    /* renamed from: i */
    private void m1436i(View view, int i6, float f6, float f7) {
        View childAt;
        this.f1529o = true;
        a.m1439a(this, f6, f7);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i7 = this.f1524j;
        if (i7 != -1 && (childAt = getChildAt(i7 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1524j = i6;
        a.m1439a(view, f6 - view.getLeft(), f7 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m1435h(i6, view, f6, f7);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    /* renamed from: j */
    private boolean m1437j() {
        return this.f1529o;
    }

    /* renamed from: k */
    private void m1438k() {
        Drawable selector = getSelector();
        if (selector != null && m1437j() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z5) {
        c cVar = this.f1526l;
        if (cVar != null) {
            cVar.m1442b(z5);
        }
    }

    /* renamed from: d */
    public int mo993d(int i6, int i7, int i8, int i9, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i11 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i11;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < count) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i13) {
                view = null;
                i13 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i15 = layoutParams.height;
            view.measure(i6, i15 > 0 ? View.MeasureSpec.makeMeasureSpec(i15, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                i11 += dividerHeight;
            }
            i11 += view.getMeasuredHeight();
            if (i11 >= i9) {
                return (i10 < 0 || i12 <= i10 || i14 <= 0 || i11 == i9) ? i9 : i14;
            }
            if (i10 >= 0 && i12 >= i10) {
                i14 = i11;
            }
            i12++;
        }
        return i11;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m1432c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1532r != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m1438k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
    
        if (r0 != 3) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[ADDED_TO_REGION] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo994e(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m1436i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.m1431b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.m1430a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.l r9 = r7.f1531q
            if (r9 != 0) goto L5a
            androidx.core.widget.l r9 = new androidx.core.widget.l
            r9.<init>(r7)
            r7.f1531q = r9
        L5a:
            androidx.core.widget.l r9 = r7.f1531q
            r9.m4186m(r1)
            androidx.core.widget.l r9 = r7.f1531q
            r9.onTouch(r7, r8)
            goto L6c
        L65:
            androidx.core.widget.l r8 = r7.f1531q
            if (r8 == 0) goto L6c
            r8.m4186m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0335s1.mo994e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1528n || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1528n || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1528n || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1528n && this.f1527m) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1532r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1532r == null) {
            d dVar = new d();
            this.f1532r = dVar;
            dVar.m1444b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i6 < 30 || !b.m1440a()) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        b.m1441b(this, pointToPosition, childAt);
                    }
                }
                m1438k();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1524j = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        d dVar = this.f1532r;
        if (dVar != null) {
            dVar.m1443a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z5) {
        this.f1527m = z5;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        c cVar = drawable != null ? new c(drawable) : null;
        this.f1526l = cVar;
        super.setSelector(cVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1520f = rect.left;
        this.f1521g = rect.top;
        this.f1522h = rect.right;
        this.f1523i = rect.bottom;
    }
}
