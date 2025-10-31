package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.C0153g;
import androidx.appcompat.view.InterfaceC0149c;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.SubMenuC0179r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.C0664b1;
import androidx.core.view.C0752r;
import androidx.core.view.C0767u;
import androidx.core.view.C0777w;
import androidx.core.view.InterfaceC0723l0;
import androidx.core.view.InterfaceC0772v;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p014c.C1358a;
import p014c.C1367j;
import p022d.C2348a;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0772v {

    /* renamed from: A */
    private int f1289A;

    /* renamed from: B */
    private CharSequence f1290B;

    /* renamed from: C */
    private CharSequence f1291C;

    /* renamed from: D */
    private ColorStateList f1292D;

    /* renamed from: E */
    private ColorStateList f1293E;

    /* renamed from: F */
    private boolean f1294F;

    /* renamed from: G */
    private boolean f1295G;

    /* renamed from: H */
    private final ArrayList<View> f1296H;

    /* renamed from: I */
    private final ArrayList<View> f1297I;

    /* renamed from: J */
    private final int[] f1298J;

    /* renamed from: K */
    final C0777w f1299K;

    /* renamed from: L */
    private ArrayList<MenuItem> f1300L;

    /* renamed from: M */
    private final ActionMenuView.InterfaceC0197d f1301M;

    /* renamed from: N */
    private C0320o2 f1302N;

    /* renamed from: O */
    private ActionMenuPresenter f1303O;

    /* renamed from: P */
    private C0258d f1304P;

    /* renamed from: Q */
    private InterfaceC0174m.a f1305Q;

    /* renamed from: R */
    private C0168g.a f1306R;

    /* renamed from: S */
    private boolean f1307S;

    /* renamed from: T */
    private final Runnable f1308T;

    /* renamed from: c */
    private ActionMenuView f1309c;

    /* renamed from: f */
    private TextView f1310f;

    /* renamed from: g */
    private TextView f1311g;

    /* renamed from: h */
    private ImageButton f1312h;

    /* renamed from: i */
    private ImageView f1313i;

    /* renamed from: j */
    private Drawable f1314j;

    /* renamed from: k */
    private CharSequence f1315k;

    /* renamed from: l */
    ImageButton f1316l;

    /* renamed from: m */
    View f1317m;

    /* renamed from: n */
    private Context f1318n;

    /* renamed from: o */
    private int f1319o;

    /* renamed from: p */
    private int f1320p;

    /* renamed from: q */
    private int f1321q;

    /* renamed from: r */
    int f1322r;

    /* renamed from: s */
    private int f1323s;

    /* renamed from: t */
    private int f1324t;

    /* renamed from: u */
    private int f1325u;

    /* renamed from: v */
    private int f1326v;

    /* renamed from: w */
    private int f1327w;

    /* renamed from: x */
    private C0280e2 f1328x;

    /* renamed from: y */
    private int f1329y;

    /* renamed from: z */
    private int f1330z;

    public static class LayoutParams extends ActionBar.LayoutParams {

        /* renamed from: b */
        int f1331b;

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f1331b = 0;
            this.f244a = 8388627;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1331b = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1331b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1331b = 0;
            m1116a(marginLayoutParams);
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1331b = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f1331b = 0;
            this.f1331b = layoutParams.f1331b;
        }

        /* renamed from: a */
        void m1116a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0254a();

        /* renamed from: g */
        int f1332g;

        /* renamed from: h */
        boolean f1333h;

        /* renamed from: androidx.appcompat.widget.Toolbar$SavedState$a */
        class C0254a implements Parcelable.ClassLoaderCreator<SavedState> {
            C0254a() {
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
            this.f1332g = parcel.readInt();
            this.f1333h = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f1332g);
            parcel.writeInt(this.f1333h ? 1 : 0);
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    class C0255a implements ActionMenuView.InterfaceC0197d {
        C0255a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0197d
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f1299K.m4084d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    class RunnableC0256b implements Runnable {
        RunnableC0256b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m1104N();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$c */
    class ViewOnClickListenerC0257c implements View.OnClickListener {
        ViewOnClickListenerC0257c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m1107f();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$d */
    private class C0258d implements InterfaceC0174m {

        /* renamed from: c */
        C0168g f1337c;

        /* renamed from: f */
        C0170i f1338f;

        C0258d() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: b */
        public void mo632b(C0168g c0168g, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: d */
        public void mo634d(Context context, C0168g c0168g) {
            C0170i c0170i;
            C0168g c0168g2 = this.f1337c;
            if (c0168g2 != null && (c0170i = this.f1338f) != null) {
                c0168g2.mo731f(c0170i);
            }
            this.f1337c = c0168g;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: e */
        public void mo662e(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: f */
        public boolean mo635f(SubMenuC0179r subMenuC0179r) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: g */
        public void mo636g(boolean z5) {
            if (this.f1338f != null) {
                C0168g c0168g = this.f1337c;
                boolean z6 = false;
                if (c0168g != null) {
                    int size = c0168g.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size) {
                            break;
                        }
                        if (this.f1337c.getItem(i6) == this.f1338f) {
                            z6 = true;
                            break;
                        }
                        i6++;
                    }
                }
                if (z6) {
                    return;
                }
                mo638k(this.f1337c, this.f1338f);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: i */
        public boolean mo664i() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: j */
        public Parcelable mo665j() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: k */
        public boolean mo638k(C0168g c0168g, C0170i c0170i) {
            KeyEvent.Callback callback = Toolbar.this.f1317m;
            if (callback instanceof InterfaceC0149c) {
                ((InterfaceC0149c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1317m);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1316l);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1317m = null;
            toolbar3.m1105a();
            this.f1338f = null;
            Toolbar.this.requestLayout();
            c0170i.m767r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m
        /* renamed from: l */
        public boolean mo639l(C0168g c0168g, C0170i c0170i) {
            Toolbar.this.m1109h();
            ViewParent parent = Toolbar.this.f1316l.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1316l);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1316l);
            }
            Toolbar.this.f1317m = c0170i.getActionView();
            this.f1338f = c0170i;
            ViewParent parent2 = Toolbar.this.f1317m.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1317m);
                }
                LayoutParams generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f244a = (toolbar4.f1322r & 112) | 8388611;
                generateDefaultLayoutParams.f1331b = 2;
                toolbar4.f1317m.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1317m);
            }
            Toolbar.this.m1103K();
            Toolbar.this.requestLayout();
            c0170i.m767r(true);
            KeyEvent.Callback callback = Toolbar.this.f1317m;
            if (callback instanceof InterfaceC0149c) {
                ((InterfaceC0149c) callback).onActionViewExpanded();
            }
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$e */
    public interface InterfaceC0259e {
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1358a.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1289A = 8388627;
        this.f1296H = new ArrayList<>();
        this.f1297I = new ArrayList<>();
        this.f1298J = new int[2];
        this.f1299K = new C0777w(new Runnable() { // from class: androidx.appcompat.widget.n2
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.m1100A();
            }
        });
        this.f1300L = new ArrayList<>();
        this.f1301M = new C0255a();
        this.f1308T = new RunnableC0256b();
        Context context2 = getContext();
        int[] iArr = C1367j.Toolbar;
        C0312m2 m1332v = C0312m2.m1332v(context2, attributeSet, iArr, i6, 0);
        C0664b1.m3634s0(this, context, iArr, attributeSet, m1332v.m1350r(), i6, 0);
        this.f1320p = m1332v.m1346n(C1367j.Toolbar_titleTextAppearance, 0);
        this.f1321q = m1332v.m1346n(C1367j.Toolbar_subtitleTextAppearance, 0);
        this.f1289A = m1332v.m1344l(C1367j.Toolbar_android_gravity, this.f1289A);
        this.f1322r = m1332v.m1344l(C1367j.Toolbar_buttonGravity, 48);
        int m1337e = m1332v.m1337e(C1367j.Toolbar_titleMargin, 0);
        int i7 = C1367j.Toolbar_titleMargins;
        m1337e = m1332v.m1351s(i7) ? m1332v.m1337e(i7, m1337e) : m1337e;
        this.f1327w = m1337e;
        this.f1326v = m1337e;
        this.f1325u = m1337e;
        this.f1324t = m1337e;
        int m1337e2 = m1332v.m1337e(C1367j.Toolbar_titleMarginStart, -1);
        if (m1337e2 >= 0) {
            this.f1324t = m1337e2;
        }
        int m1337e3 = m1332v.m1337e(C1367j.Toolbar_titleMarginEnd, -1);
        if (m1337e3 >= 0) {
            this.f1325u = m1337e3;
        }
        int m1337e4 = m1332v.m1337e(C1367j.Toolbar_titleMarginTop, -1);
        if (m1337e4 >= 0) {
            this.f1326v = m1337e4;
        }
        int m1337e5 = m1332v.m1337e(C1367j.Toolbar_titleMarginBottom, -1);
        if (m1337e5 >= 0) {
            this.f1327w = m1337e5;
        }
        this.f1323s = m1332v.m1338f(C1367j.Toolbar_maxButtonHeight, -1);
        int m1337e6 = m1332v.m1337e(C1367j.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int m1337e7 = m1332v.m1337e(C1367j.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int m1338f = m1332v.m1338f(C1367j.Toolbar_contentInsetLeft, 0);
        int m1338f2 = m1332v.m1338f(C1367j.Toolbar_contentInsetRight, 0);
        m1089i();
        this.f1328x.m1202e(m1338f, m1338f2);
        if (m1337e6 != Integer.MIN_VALUE || m1337e7 != Integer.MIN_VALUE) {
            this.f1328x.m1204g(m1337e6, m1337e7);
        }
        this.f1329y = m1332v.m1337e(C1367j.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1330z = m1332v.m1337e(C1367j.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1314j = m1332v.m1339g(C1367j.Toolbar_collapseIcon);
        this.f1315k = m1332v.m1348p(C1367j.Toolbar_collapseContentDescription);
        CharSequence m1348p = m1332v.m1348p(C1367j.Toolbar_title);
        if (!TextUtils.isEmpty(m1348p)) {
            setTitle(m1348p);
        }
        CharSequence m1348p2 = m1332v.m1348p(C1367j.Toolbar_subtitle);
        if (!TextUtils.isEmpty(m1348p2)) {
            setSubtitle(m1348p2);
        }
        this.f1318n = getContext();
        setPopupTheme(m1332v.m1346n(C1367j.Toolbar_popupTheme, 0));
        Drawable m1339g = m1332v.m1339g(C1367j.Toolbar_navigationIcon);
        if (m1339g != null) {
            setNavigationIcon(m1339g);
        }
        CharSequence m1348p3 = m1332v.m1348p(C1367j.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(m1348p3)) {
            setNavigationContentDescription(m1348p3);
        }
        Drawable m1339g2 = m1332v.m1339g(C1367j.Toolbar_logo);
        if (m1339g2 != null) {
            setLogo(m1339g2);
        }
        CharSequence m1348p4 = m1332v.m1348p(C1367j.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(m1348p4)) {
            setLogoDescription(m1348p4);
        }
        int i8 = C1367j.Toolbar_titleTextColor;
        if (m1332v.m1351s(i8)) {
            setTitleTextColor(m1332v.m1335c(i8));
        }
        int i9 = C1367j.Toolbar_subtitleTextColor;
        if (m1332v.m1351s(i9)) {
            setSubtitleTextColor(m1332v.m1335c(i9));
        }
        int i10 = C1367j.Toolbar_menu;
        if (m1332v.m1351s(i10)) {
            mo1115z(m1332v.m1346n(i10, 0));
        }
        m1332v.m1352w();
    }

    /* renamed from: B */
    private boolean m1078B(View view) {
        return view.getParent() == this || this.f1297I.contains(view);
    }

    /* renamed from: E */
    private int m1079E(View view, int i6, int[] iArr, int i7) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int max = i6 + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        int m1095s = m1095s(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, m1095s, max + measuredWidth, view.getMeasuredHeight() + m1095s);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    /* renamed from: F */
    private int m1080F(View view, int i6, int[] iArr, int i7) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int max = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int m1095s = m1095s(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, m1095s, max, view.getMeasuredHeight() + m1095s);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    /* renamed from: G */
    private int m1081G(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i10) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + max + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: H */
    private void m1082H(View view, int i6, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: I */
    private void m1083I() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f1299K.m4082b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1300L = currentMenuItems2;
        this.f1299K.m4085e(menu);
    }

    /* renamed from: J */
    private void m1084J() {
        removeCallbacks(this.f1308T);
        post(this.f1308T);
    }

    /* renamed from: L */
    private boolean m1085L() {
        if (!this.f1307S) {
            return false;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (m1086M(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: M */
    private boolean m1086M(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: b */
    private void m1087b(List<View> list, int i6) {
        boolean z5 = C0664b1.m3557E(this) == 1;
        int childCount = getChildCount();
        int m4035b = C0752r.m4035b(i6, C0664b1.m3557E(this));
        list.clear();
        if (!z5) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f1331b == 0 && m1086M(childAt) && m1094r(layoutParams.f244a) == m4035b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f1331b == 0 && m1086M(childAt2) && m1094r(layoutParams2.f244a) == m4035b) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: c */
    private void m1088c(View view, boolean z5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        generateDefaultLayoutParams.f1331b = 1;
        if (!z5 || this.f1317m == null) {
            addView(view, generateDefaultLayoutParams);
        } else {
            view.setLayoutParams(generateDefaultLayoutParams);
            this.f1297I.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C0153g(getContext());
    }

    /* renamed from: i */
    private void m1089i() {
        if (this.f1328x == null) {
            this.f1328x = new C0280e2();
        }
    }

    /* renamed from: j */
    private void m1090j() {
        if (this.f1313i == null) {
            this.f1313i = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: k */
    private void m1091k() {
        m1092l();
        if (this.f1309c.m879L() == null) {
            C0168g c0168g = (C0168g) this.f1309c.getMenu();
            if (this.f1304P == null) {
                this.f1304P = new C0258d();
            }
            this.f1309c.setExpandedActionViewsExclusive(true);
            c0168g.m725c(this.f1304P, this.f1318n);
        }
    }

    /* renamed from: l */
    private void m1092l() {
        if (this.f1309c == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1309c = actionMenuView;
            actionMenuView.setPopupTheme(this.f1319o);
            this.f1309c.setOnMenuItemClickListener(this.f1301M);
            this.f1309c.setMenuCallbacks(this.f1305Q, this.f1306R);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f244a = (this.f1322r & 112) | 8388613;
            this.f1309c.setLayoutParams(generateDefaultLayoutParams);
            m1088c(this.f1309c, false);
        }
    }

    /* renamed from: m */
    private void m1093m() {
        if (this.f1312h == null) {
            this.f1312h = new AppCompatImageButton(getContext(), null, C1358a.toolbarNavigationButtonStyle);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f244a = (this.f1322r & 112) | 8388611;
            this.f1312h.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    /* renamed from: r */
    private int m1094r(int i6) {
        int m3557E = C0664b1.m3557E(this);
        int m4035b = C0752r.m4035b(i6, m3557E) & 7;
        return (m4035b == 1 || m4035b == 3 || m4035b == 5) ? m4035b : m3557E == 1 ? 5 : 3;
    }

    /* renamed from: s */
    private int m1095s(View view, int i6) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = i6 > 0 ? (measuredHeight - i6) / 2 : 0;
        int m1096t = m1096t(layoutParams.f244a);
        if (m1096t == 48) {
            return getPaddingTop() - i7;
        }
        if (m1096t == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i7;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i8 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (i8 < i9) {
            i8 = i9;
        } else {
            int i10 = (((height - paddingBottom) - measuredHeight) - i8) - paddingTop;
            int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i10 < i11) {
                i8 = Math.max(0, i8 - (i11 - i10));
            }
        }
        return paddingTop + i8;
    }

    /* renamed from: t */
    private int m1096t(int i6) {
        int i7 = i6 & 112;
        return (i7 == 16 || i7 == 48 || i7 == 80) ? i7 : this.f1289A & 112;
    }

    /* renamed from: u */
    private int m1097u(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return C0767u.m4062b(marginLayoutParams) + C0767u.m4061a(marginLayoutParams);
    }

    /* renamed from: v */
    private int m1098v(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: w */
    private int m1099w(List<View> list, int[] iArr) {
        int i6 = iArr[0];
        int i7 = iArr[1];
        int size = list.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            View view = list.get(i8);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i6;
            int i11 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i7;
            int max = Math.max(0, i10);
            int max2 = Math.max(0, i11);
            int max3 = Math.max(0, -i10);
            int max4 = Math.max(0, -i11);
            i9 += max + view.getMeasuredWidth() + max2;
            i8++;
            i7 = max4;
            i6 = max3;
        }
        return i9;
    }

    /* renamed from: A */
    public void m1100A() {
        Iterator<MenuItem> it = this.f1300L.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        m1083I();
    }

    /* renamed from: C */
    public boolean m1101C() {
        ActionMenuView actionMenuView = this.f1309c;
        return actionMenuView != null && actionMenuView.m876G();
    }

    /* renamed from: D */
    public boolean m1102D() {
        ActionMenuView actionMenuView = this.f1309c;
        return actionMenuView != null && actionMenuView.m877H();
    }

    /* renamed from: K */
    void m1103K() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).f1331b != 2 && childAt != this.f1309c) {
                removeViewAt(childCount);
                this.f1297I.add(childAt);
            }
        }
    }

    /* renamed from: N */
    public boolean m1104N() {
        ActionMenuView actionMenuView = this.f1309c;
        return actionMenuView != null && actionMenuView.m880M();
    }

    /* renamed from: a */
    void m1105a() {
        for (int size = this.f1297I.size() - 1; size >= 0; size--) {
            addView(this.f1297I.get(size));
        }
        this.f1297I.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* renamed from: d */
    public boolean m1106d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1309c) != null && actionMenuView.m878I();
    }

    @Override // androidx.core.view.InterfaceC0772v
    /* renamed from: e */
    public void mo203e(InterfaceC0723l0 interfaceC0723l0) {
        this.f1299K.m4086f(interfaceC0723l0);
    }

    /* renamed from: f */
    public void m1107f() {
        C0258d c0258d = this.f1304P;
        C0170i c0170i = c0258d == null ? null : c0258d.f1338f;
        if (c0170i != null) {
            c0170i.collapseActionView();
        }
    }

    /* renamed from: g */
    public void m1108g() {
        ActionMenuView actionMenuView = this.f1309c;
        if (actionMenuView != null) {
            actionMenuView.m884z();
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1316l;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1316l;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0280e2 c0280e2 = this.f1328x;
        if (c0280e2 != null) {
            return c0280e2.m1198a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f1330z;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0280e2 c0280e2 = this.f1328x;
        if (c0280e2 != null) {
            return c0280e2.m1199b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0280e2 c0280e2 = this.f1328x;
        if (c0280e2 != null) {
            return c0280e2.m1200c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0280e2 c0280e2 = this.f1328x;
        if (c0280e2 != null) {
            return c0280e2.m1201d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f1329y;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0168g m879L;
        ActionMenuView actionMenuView = this.f1309c;
        return actionMenuView != null && (m879L = actionMenuView.m879L()) != null && m879L.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f1330z, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return C0664b1.m3557E(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return C0664b1.m3557E(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1329y, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1313i;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1313i;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m1091k();
        return this.f1309c.getMenu();
    }

    View getNavButtonView() {
        return this.f1312h;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1312h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1312h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f1303O;
    }

    public Drawable getOverflowIcon() {
        m1091k();
        return this.f1309c.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1318n;
    }

    public int getPopupTheme() {
        return this.f1319o;
    }

    public CharSequence getSubtitle() {
        return this.f1291C;
    }

    final TextView getSubtitleTextView() {
        return this.f1311g;
    }

    public CharSequence getTitle() {
        return this.f1290B;
    }

    public int getTitleMarginBottom() {
        return this.f1327w;
    }

    public int getTitleMarginEnd() {
        return this.f1325u;
    }

    public int getTitleMarginStart() {
        return this.f1324t;
    }

    public int getTitleMarginTop() {
        return this.f1326v;
    }

    final TextView getTitleTextView() {
        return this.f1310f;
    }

    public InterfaceC0307l1 getWrapper() {
        if (this.f1302N == null) {
            this.f1302N = new C0320o2(this, true);
        }
        return this.f1302N;
    }

    /* renamed from: h */
    void m1109h() {
        if (this.f1316l == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, C1358a.toolbarNavigationButtonStyle);
            this.f1316l = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1314j);
            this.f1316l.setContentDescription(this.f1315k);
            LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f244a = (this.f1322r & 112) | 8388611;
            generateDefaultLayoutParams.f1331b = 2;
            this.f1316l.setLayoutParams(generateDefaultLayoutParams);
            this.f1316l.setOnClickListener(new ViewOnClickListenerC0257c());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1308T);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1295G = false;
        }
        if (!this.f1295G) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1295G = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1295G = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0295 A[LOOP:0: B:46:0x0293->B:47:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b7 A[LOOP:1: B:50:0x02b5->B:51:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f0 A[LOOP:2: B:59:0x02ee->B:60:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = this.f1298J;
        boolean m1512b = C0352w2.m1512b(this);
        int i15 = !m1512b ? 1 : 0;
        if (m1086M(this.f1312h)) {
            m1082H(this.f1312h, i6, 0, i7, 0, this.f1323s);
            i8 = this.f1312h.getMeasuredWidth() + m1097u(this.f1312h);
            i9 = Math.max(0, this.f1312h.getMeasuredHeight() + m1098v(this.f1312h));
            i10 = View.combineMeasuredStates(0, this.f1312h.getMeasuredState());
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (m1086M(this.f1316l)) {
            m1082H(this.f1316l, i6, 0, i7, 0, this.f1323s);
            i8 = this.f1316l.getMeasuredWidth() + m1097u(this.f1316l);
            i9 = Math.max(i9, this.f1316l.getMeasuredHeight() + m1098v(this.f1316l));
            i10 = View.combineMeasuredStates(i10, this.f1316l.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i8);
        iArr[m1512b ? 1 : 0] = Math.max(0, currentContentInsetStart - i8);
        if (m1086M(this.f1309c)) {
            m1082H(this.f1309c, i6, max, i7, 0, this.f1323s);
            i11 = this.f1309c.getMeasuredWidth() + m1097u(this.f1309c);
            i9 = Math.max(i9, this.f1309c.getMeasuredHeight() + m1098v(this.f1309c));
            i10 = View.combineMeasuredStates(i10, this.f1309c.getMeasuredState());
        } else {
            i11 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i11);
        iArr[i15] = Math.max(0, currentContentInsetEnd - i11);
        if (m1086M(this.f1317m)) {
            max2 += m1081G(this.f1317m, i6, max2, i7, 0, iArr);
            i9 = Math.max(i9, this.f1317m.getMeasuredHeight() + m1098v(this.f1317m));
            i10 = View.combineMeasuredStates(i10, this.f1317m.getMeasuredState());
        }
        if (m1086M(this.f1313i)) {
            max2 += m1081G(this.f1313i, i6, max2, i7, 0, iArr);
            i9 = Math.max(i9, this.f1313i.getMeasuredHeight() + m1098v(this.f1313i));
            i10 = View.combineMeasuredStates(i10, this.f1313i.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (((LayoutParams) childAt.getLayoutParams()).f1331b == 0 && m1086M(childAt)) {
                max2 += m1081G(childAt, i6, max2, i7, 0, iArr);
                i9 = Math.max(i9, childAt.getMeasuredHeight() + m1098v(childAt));
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
            }
        }
        int i17 = this.f1326v + this.f1327w;
        int i18 = this.f1324t + this.f1325u;
        if (m1086M(this.f1310f)) {
            m1081G(this.f1310f, i6, max2 + i18, i7, i17, iArr);
            int measuredWidth = this.f1310f.getMeasuredWidth() + m1097u(this.f1310f);
            i14 = this.f1310f.getMeasuredHeight() + m1098v(this.f1310f);
            i12 = View.combineMeasuredStates(i10, this.f1310f.getMeasuredState());
            i13 = measuredWidth;
        } else {
            i12 = i10;
            i13 = 0;
            i14 = 0;
        }
        if (m1086M(this.f1311g)) {
            i13 = Math.max(i13, m1081G(this.f1311g, i6, max2 + i18, i7, i14 + i17, iArr));
            i14 += this.f1311g.getMeasuredHeight() + m1098v(this.f1311g);
            i12 = View.combineMeasuredStates(i12, this.f1311g.getMeasuredState());
        }
        int max3 = Math.max(i9, i14);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max2 + i13 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, (-16777216) & i12), m1085L() ? 0 : View.resolveSizeAndState(Math.max(max3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, i12 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m4322f());
        ActionMenuView actionMenuView = this.f1309c;
        C0168g m879L = actionMenuView != null ? actionMenuView.m879L() : null;
        int i6 = savedState.f1332g;
        if (i6 != 0 && this.f1304P != null && m879L != null && (findItem = m879L.findItem(i6)) != null) {
            findItem.expandActionView();
        }
        if (savedState.f1333h) {
            m1084J();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        m1089i();
        this.f1328x.m1203f(i6 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0170i c0170i;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C0258d c0258d = this.f1304P;
        if (c0258d != null && (c0170i = c0258d.f1338f) != null) {
            savedState.f1332g = c0170i.getItemId();
        }
        savedState.f1333h = m1102D();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1294F = false;
        }
        if (!this.f1294F) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1294F = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1294F = false;
        }
        return true;
    }

    @Override // androidx.core.view.InterfaceC0772v
    /* renamed from: p */
    public void mo211p(InterfaceC0723l0 interfaceC0723l0) {
        this.f1299K.m4081a(interfaceC0723l0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ActionBar.LayoutParams ? new LayoutParams((ActionBar.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1109h();
        }
        ImageButton imageButton = this.f1316l;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(C2348a.m12578b(getContext(), i6));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m1109h();
            this.f1316l.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1316l;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1314j);
            }
        }
    }

    public void setCollapsible(boolean z5) {
        this.f1307S = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f1330z) {
            this.f1330z = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f1329y) {
            this.f1329y = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i6, int i7) {
        m1089i();
        this.f1328x.m1202e(i6, i7);
    }

    public void setContentInsetsRelative(int i6, int i7) {
        m1089i();
        this.f1328x.m1204g(i6, i7);
    }

    public void setLogo(int i6) {
        setLogo(C2348a.m12578b(getContext(), i6));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m1090j();
            if (!m1078B(this.f1313i)) {
                m1088c(this.f1313i, true);
            }
        } else {
            ImageView imageView = this.f1313i;
            if (imageView != null && m1078B(imageView)) {
                removeView(this.f1313i);
                this.f1297I.remove(this.f1313i);
            }
        }
        ImageView imageView2 = this.f1313i;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1090j();
        }
        ImageView imageView = this.f1313i;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setMenu(C0168g c0168g, ActionMenuPresenter actionMenuPresenter) {
        if (c0168g == null && this.f1309c == null) {
            return;
        }
        m1092l();
        C0168g m879L = this.f1309c.m879L();
        if (m879L == c0168g) {
            return;
        }
        if (m879L != null) {
            m879L.m712Q(this.f1303O);
            m879L.m712Q(this.f1304P);
        }
        if (this.f1304P == null) {
            this.f1304P = new C0258d();
        }
        actionMenuPresenter.m859J(true);
        if (c0168g != null) {
            c0168g.m725c(actionMenuPresenter, this.f1318n);
            c0168g.m725c(this.f1304P, this.f1318n);
        } else {
            actionMenuPresenter.mo634d(this.f1318n, null);
            this.f1304P.mo634d(this.f1318n, null);
            actionMenuPresenter.mo636g(true);
            this.f1304P.mo636g(true);
        }
        this.f1309c.setPopupTheme(this.f1319o);
        this.f1309c.setPresenter(actionMenuPresenter);
        this.f1303O = actionMenuPresenter;
    }

    public void setMenuCallbacks(InterfaceC0174m.a aVar, C0168g.a aVar2) {
        this.f1305Q = aVar;
        this.f1306R = aVar2;
        ActionMenuView actionMenuView = this.f1309c;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(aVar, aVar2);
        }
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1093m();
        }
        ImageButton imageButton = this.f1312h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            C0328q2.m1423a(this.f1312h, charSequence);
        }
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(C2348a.m12578b(getContext(), i6));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m1093m();
            if (!m1078B(this.f1312h)) {
                m1088c(this.f1312h, true);
            }
        } else {
            ImageButton imageButton = this.f1312h;
            if (imageButton != null && m1078B(imageButton)) {
                removeView(this.f1312h);
                this.f1297I.remove(this.f1312h);
            }
        }
        ImageButton imageButton2 = this.f1312h;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m1093m();
        this.f1312h.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0259e interfaceC0259e) {
    }

    public void setOverflowIcon(Drawable drawable) {
        m1091k();
        this.f1309c.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f1319o != i6) {
            this.f1319o = i6;
            if (i6 == 0) {
                this.f1318n = getContext();
            } else {
                this.f1318n = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1311g;
            if (textView != null && m1078B(textView)) {
                removeView(this.f1311g);
                this.f1297I.remove(this.f1311g);
            }
        } else {
            if (this.f1311g == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1311g = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1311g.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1321q;
                if (i6 != 0) {
                    this.f1311g.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f1293E;
                if (colorStateList != null) {
                    this.f1311g.setTextColor(colorStateList);
                }
            }
            if (!m1078B(this.f1311g)) {
                m1088c(this.f1311g, true);
            }
        }
        TextView textView2 = this.f1311g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1291C = charSequence;
    }

    public void setSubtitleTextAppearance(Context context, int i6) {
        this.f1321q = i6;
        TextView textView = this.f1311g;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f1293E = colorStateList;
        TextView textView = this.f1311g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1310f;
            if (textView != null && m1078B(textView)) {
                removeView(this.f1310f);
                this.f1297I.remove(this.f1310f);
            }
        } else {
            if (this.f1310f == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1310f = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1310f.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f1320p;
                if (i6 != 0) {
                    this.f1310f.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f1292D;
                if (colorStateList != null) {
                    this.f1310f.setTextColor(colorStateList);
                }
            }
            if (!m1078B(this.f1310f)) {
                m1088c(this.f1310f, true);
            }
        }
        TextView textView2 = this.f1310f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1290B = charSequence;
    }

    public void setTitleMargin(int i6, int i7, int i8, int i9) {
        this.f1324t = i6;
        this.f1326v = i7;
        this.f1325u = i8;
        this.f1327w = i9;
        requestLayout();
    }

    public void setTitleMarginBottom(int i6) {
        this.f1327w = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f1325u = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f1324t = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f1326v = i6;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i6) {
        this.f1320p = i6;
        TextView textView = this.f1310f;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1292D = colorStateList;
        TextView textView = this.f1310f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* renamed from: x */
    public boolean m1113x() {
        C0258d c0258d = this.f1304P;
        return (c0258d == null || c0258d.f1338f == null) ? false : true;
    }

    /* renamed from: y */
    public boolean m1114y() {
        ActionMenuView actionMenuView = this.f1309c;
        return actionMenuView != null && actionMenuView.m875F();
    }

    /* renamed from: z */
    public void mo1115z(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }
}
