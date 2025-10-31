package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.C0162a;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0664b1;
import androidx.core.view.C0672c3;
import androidx.core.view.C0684e3;
import p014c.C1358a;
import p014c.C1362e;
import p014c.C1363f;
import p014c.C1365h;
import p014c.C1367j;
import p022d.C2348a;

/* renamed from: androidx.appcompat.widget.o2 */
/* loaded from: classes.dex */
public class C0320o2 implements InterfaceC0307l1 {

    /* renamed from: a */
    Toolbar f1487a;

    /* renamed from: b */
    private int f1488b;

    /* renamed from: c */
    private View f1489c;

    /* renamed from: d */
    private View f1490d;

    /* renamed from: e */
    private Drawable f1491e;

    /* renamed from: f */
    private Drawable f1492f;

    /* renamed from: g */
    private Drawable f1493g;

    /* renamed from: h */
    private boolean f1494h;

    /* renamed from: i */
    CharSequence f1495i;

    /* renamed from: j */
    private CharSequence f1496j;

    /* renamed from: k */
    private CharSequence f1497k;

    /* renamed from: l */
    Window.Callback f1498l;

    /* renamed from: m */
    boolean f1499m;

    /* renamed from: n */
    private ActionMenuPresenter f1500n;

    /* renamed from: o */
    private int f1501o;

    /* renamed from: p */
    private int f1502p;

    /* renamed from: q */
    private Drawable f1503q;

    /* renamed from: androidx.appcompat.widget.o2$a */
    class a implements View.OnClickListener {

        /* renamed from: c */
        final C0162a f1504c;

        a() {
            this.f1504c = new C0162a(C0320o2.this.f1487a.getContext(), 0, R.id.home, 0, 0, C0320o2.this.f1495i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0320o2 c0320o2 = C0320o2.this;
            Window.Callback callback = c0320o2.f1498l;
            if (callback == null || !c0320o2.f1499m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1504c);
        }
    }

    /* renamed from: androidx.appcompat.widget.o2$b */
    class b extends C0684e3 {

        /* renamed from: a */
        private boolean f1506a = false;

        /* renamed from: b */
        final /* synthetic */ int f1507b;

        b(int i6) {
            this.f1507b = i6;
        }

        @Override // androidx.core.view.C0684e3, androidx.core.view.InterfaceC0678d3
        /* renamed from: a */
        public void mo1126a(View view) {
            this.f1506a = true;
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            if (this.f1506a) {
                return;
            }
            C0320o2.this.f1487a.setVisibility(this.f1507b);
        }

        @Override // androidx.core.view.C0684e3, androidx.core.view.InterfaceC0678d3
        /* renamed from: c */
        public void mo420c(View view) {
            C0320o2.this.f1487a.setVisibility(0);
        }
    }

    public C0320o2(Toolbar toolbar, boolean z5) {
        this(toolbar, z5, C1365h.abc_action_bar_up_description, C1362e.abc_ic_ab_back_material);
    }

    public C0320o2(Toolbar toolbar, boolean z5, int i6, int i7) {
        Drawable drawable;
        this.f1501o = 0;
        this.f1502p = 0;
        this.f1487a = toolbar;
        this.f1495i = toolbar.getTitle();
        this.f1496j = toolbar.getSubtitle();
        this.f1494h = this.f1495i != null;
        this.f1493g = toolbar.getNavigationIcon();
        C0312m2 m1332v = C0312m2.m1332v(toolbar.getContext(), null, C1367j.ActionBar, C1358a.actionBarStyle, 0);
        this.f1503q = m1332v.m1339g(C1367j.ActionBar_homeAsUpIndicator);
        if (z5) {
            CharSequence m1348p = m1332v.m1348p(C1367j.ActionBar_title);
            if (!TextUtils.isEmpty(m1348p)) {
                setTitle(m1348p);
            }
            CharSequence m1348p2 = m1332v.m1348p(C1367j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(m1348p2)) {
                m1409y(m1348p2);
            }
            Drawable m1339g = m1332v.m1339g(C1367j.ActionBar_logo);
            if (m1339g != null) {
                m1407w(m1339g);
            }
            Drawable m1339g2 = m1332v.m1339g(C1367j.ActionBar_icon);
            if (m1339g2 != null) {
                setIcon(m1339g2);
            }
            if (this.f1493g == null && (drawable = this.f1503q) != null) {
                mo1325r(drawable);
            }
            mo1317j(m1332v.m1343k(C1367j.ActionBar_displayOptions, 0));
            int m1346n = m1332v.m1346n(C1367j.ActionBar_customNavigationLayout, 0);
            if (m1346n != 0) {
                m1405u(LayoutInflater.from(this.f1487a.getContext()).inflate(m1346n, (ViewGroup) this.f1487a, false));
                mo1317j(this.f1488b | 16);
            }
            int m1345m = m1332v.m1345m(C1367j.ActionBar_height, 0);
            if (m1345m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1487a.getLayoutParams();
                layoutParams.height = m1345m;
                this.f1487a.setLayoutParams(layoutParams);
            }
            int m1337e = m1332v.m1337e(C1367j.ActionBar_contentInsetStart, -1);
            int m1337e2 = m1332v.m1337e(C1367j.ActionBar_contentInsetEnd, -1);
            if (m1337e >= 0 || m1337e2 >= 0) {
                this.f1487a.setContentInsetsRelative(Math.max(m1337e, 0), Math.max(m1337e2, 0));
            }
            int m1346n2 = m1332v.m1346n(C1367j.ActionBar_titleTextStyle, 0);
            if (m1346n2 != 0) {
                Toolbar toolbar2 = this.f1487a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), m1346n2);
            }
            int m1346n3 = m1332v.m1346n(C1367j.ActionBar_subtitleTextStyle, 0);
            if (m1346n3 != 0) {
                Toolbar toolbar3 = this.f1487a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), m1346n3);
            }
            int m1346n4 = m1332v.m1346n(C1367j.ActionBar_popupTheme, 0);
            if (m1346n4 != 0) {
                this.f1487a.setPopupTheme(m1346n4);
            }
        } else {
            this.f1488b = m1403t();
        }
        m1332v.m1352w();
        m1406v(i6);
        this.f1497k = this.f1487a.getNavigationContentDescription();
        this.f1487a.setNavigationOnClickListener(new a());
    }

    /* renamed from: A */
    private void m1400A() {
        if ((this.f1488b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1497k)) {
                this.f1487a.setNavigationContentDescription(this.f1502p);
            } else {
                this.f1487a.setNavigationContentDescription(this.f1497k);
            }
        }
    }

    /* renamed from: B */
    private void m1401B() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f1488b & 4) != 0) {
            toolbar = this.f1487a;
            drawable = this.f1493g;
            if (drawable == null) {
                drawable = this.f1503q;
            }
        } else {
            toolbar = this.f1487a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* renamed from: C */
    private void m1402C() {
        Drawable drawable;
        int i6 = this.f1488b;
        if ((i6 & 2) == 0) {
            drawable = null;
        } else if ((i6 & 1) == 0 || (drawable = this.f1492f) == null) {
            drawable = this.f1491e;
        }
        this.f1487a.setLogo(drawable);
    }

    /* renamed from: t */
    private int m1403t() {
        if (this.f1487a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1503q = this.f1487a.getNavigationIcon();
        return 15;
    }

    /* renamed from: z */
    private void m1404z(CharSequence charSequence) {
        this.f1495i = charSequence;
        if ((this.f1488b & 8) != 0) {
            this.f1487a.setTitle(charSequence);
            if (this.f1494h) {
                C0664b1.m3644x0(this.f1487a.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: a */
    public boolean mo1308a() {
        return this.f1487a.m1102D();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: b */
    public boolean mo1309b() {
        return this.f1487a.m1101C();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: c */
    public boolean mo1310c() {
        return this.f1487a.m1114y();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void collapseActionView() {
        this.f1487a.m1107f();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: d */
    public boolean mo1311d() {
        return this.f1487a.m1104N();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: e */
    public boolean mo1312e() {
        return this.f1487a.m1106d();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: f */
    public void mo1313f() {
        this.f1487a.m1108g();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: g */
    public void mo1314g(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1489c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1487a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1489c);
            }
        }
        this.f1489c = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1501o != 2) {
            return;
        }
        this.f1487a.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1489c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.f244a = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public Context getContext() {
        return this.f1487a.getContext();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public CharSequence getTitle() {
        return this.f1487a.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: h */
    public void mo1315h(boolean z5) {
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: i */
    public boolean mo1316i() {
        return this.f1487a.m1113x();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: j */
    public void mo1317j(int i6) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i7 = this.f1488b ^ i6;
        this.f1488b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    m1400A();
                }
                m1401B();
            }
            if ((i7 & 3) != 0) {
                m1402C();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    this.f1487a.setTitle(this.f1495i);
                    toolbar = this.f1487a;
                    charSequence = this.f1496j;
                } else {
                    charSequence = null;
                    this.f1487a.setTitle((CharSequence) null);
                    toolbar = this.f1487a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i7 & 16) == 0 || (view = this.f1490d) == null) {
                return;
            }
            if ((i6 & 16) != 0) {
                this.f1487a.addView(view);
            } else {
                this.f1487a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: k */
    public int mo1318k() {
        return this.f1488b;
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: l */
    public void mo1319l(int i6) {
        m1407w(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: m */
    public void mo1320m(int i6) {
        m1408x(i6 == 0 ? null : getContext().getString(i6));
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: n */
    public int mo1321n() {
        return this.f1501o;
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: o */
    public C0672c3 mo1322o(int i6, long j6) {
        return C0664b1.m3605e(this.f1487a).m3818b(i6 == 0 ? 1.0f : 0.0f).m3821f(j6).m3823h(new b(i6));
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: p */
    public void mo1323p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: q */
    public void mo1324q() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: r */
    public void mo1325r(Drawable drawable) {
        this.f1493g = drawable;
        m1401B();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    /* renamed from: s */
    public void mo1326s(boolean z5) {
        this.f1487a.setCollapsible(z5);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setIcon(int i6) {
        setIcon(i6 != 0 ? C2348a.m12578b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setIcon(Drawable drawable) {
        this.f1491e = drawable;
        m1402C();
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setMenu(Menu menu, InterfaceC0174m.a aVar) {
        if (this.f1500n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1487a.getContext());
            this.f1500n = actionMenuPresenter;
            actionMenuPresenter.m646s(C1363f.action_menu_presenter);
        }
        this.f1500n.mo640m(aVar);
        this.f1487a.setMenu((C0168g) menu, this.f1500n);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setMenuPrepared() {
        this.f1499m = true;
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setTitle(CharSequence charSequence) {
        this.f1494h = true;
        m1404z(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setVisibility(int i6) {
        this.f1487a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setWindowCallback(Window.Callback callback) {
        this.f1498l = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC0307l1
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1494h) {
            return;
        }
        m1404z(charSequence);
    }

    /* renamed from: u */
    public void m1405u(View view) {
        View view2 = this.f1490d;
        if (view2 != null && (this.f1488b & 16) != 0) {
            this.f1487a.removeView(view2);
        }
        this.f1490d = view;
        if (view == null || (this.f1488b & 16) == 0) {
            return;
        }
        this.f1487a.addView(view);
    }

    /* renamed from: v */
    public void m1406v(int i6) {
        if (i6 == this.f1502p) {
            return;
        }
        this.f1502p = i6;
        if (TextUtils.isEmpty(this.f1487a.getNavigationContentDescription())) {
            mo1320m(this.f1502p);
        }
    }

    /* renamed from: w */
    public void m1407w(Drawable drawable) {
        this.f1492f = drawable;
        m1402C();
    }

    /* renamed from: x */
    public void m1408x(CharSequence charSequence) {
        this.f1497k = charSequence;
        m1400A();
    }

    /* renamed from: y */
    public void m1409y(CharSequence charSequence) {
        this.f1496j = charSequence;
        if ((this.f1488b & 8) != 0) {
            this.f1487a.setSubtitle(charSequence);
        }
    }
}
