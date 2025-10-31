package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.AbstractC0148b;
import androidx.appcompat.view.C0147a;
import androidx.appcompat.view.C0153g;
import androidx.appcompat.view.C0154h;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.InterfaceC0307l1;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0664b1;
import androidx.core.view.C0672c3;
import androidx.core.view.C0684e3;
import androidx.core.view.InterfaceC0678d3;
import androidx.core.view.InterfaceC0690f3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p014c.C1358a;
import p014c.C1363f;
import p014c.C1367j;

/* renamed from: androidx.appcompat.app.q */
/* loaded from: classes.dex */
public class C0146q extends ActionBar implements ActionBarOverlayLayout.InterfaceC0186d {

    /* renamed from: E */
    private static final Interpolator f508E = new AccelerateInterpolator();

    /* renamed from: F */
    private static final Interpolator f509F = new DecelerateInterpolator();

    /* renamed from: A */
    boolean f510A;

    /* renamed from: a */
    Context f514a;

    /* renamed from: b */
    private Context f515b;

    /* renamed from: c */
    private Activity f516c;

    /* renamed from: d */
    ActionBarOverlayLayout f517d;

    /* renamed from: e */
    ActionBarContainer f518e;

    /* renamed from: f */
    InterfaceC0307l1 f519f;

    /* renamed from: g */
    ActionBarContextView f520g;

    /* renamed from: h */
    View f521h;

    /* renamed from: i */
    ScrollingTabContainerView f522i;

    /* renamed from: l */
    private boolean f525l;

    /* renamed from: m */
    d f526m;

    /* renamed from: n */
    AbstractC0148b f527n;

    /* renamed from: o */
    AbstractC0148b.a f528o;

    /* renamed from: p */
    private boolean f529p;

    /* renamed from: r */
    private boolean f531r;

    /* renamed from: u */
    boolean f534u;

    /* renamed from: v */
    boolean f535v;

    /* renamed from: w */
    private boolean f536w;

    /* renamed from: y */
    C0154h f538y;

    /* renamed from: z */
    private boolean f539z;

    /* renamed from: j */
    private ArrayList<Object> f523j = new ArrayList<>();

    /* renamed from: k */
    private int f524k = -1;

    /* renamed from: q */
    private ArrayList<ActionBar.InterfaceC0098a> f530q = new ArrayList<>();

    /* renamed from: s */
    private int f532s = 0;

    /* renamed from: t */
    boolean f533t = true;

    /* renamed from: x */
    private boolean f537x = true;

    /* renamed from: B */
    final InterfaceC0678d3 f511B = new a();

    /* renamed from: C */
    final InterfaceC0678d3 f512C = new b();

    /* renamed from: D */
    final InterfaceC0690f3 f513D = new c();

    /* renamed from: androidx.appcompat.app.q$a */
    class a extends C0684e3 {
        a() {
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            View view2;
            C0146q c0146q = C0146q.this;
            if (c0146q.f533t && (view2 = c0146q.f521h) != null) {
                view2.setTranslationY(0.0f);
                C0146q.this.f518e.setTranslationY(0.0f);
            }
            C0146q.this.f518e.setVisibility(8);
            C0146q.this.f518e.setTransitioning(false);
            C0146q c0146q2 = C0146q.this;
            c0146q2.f538y = null;
            c0146q2.m528B();
            ActionBarOverlayLayout actionBarOverlayLayout = C0146q.this.f517d;
            if (actionBarOverlayLayout != null) {
                C0664b1.m3632r0(actionBarOverlayLayout);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.q$b */
    class b extends C0684e3 {
        b() {
        }

        @Override // androidx.core.view.InterfaceC0678d3
        /* renamed from: b */
        public void mo419b(View view) {
            C0146q c0146q = C0146q.this;
            c0146q.f538y = null;
            c0146q.f518e.requestLayout();
        }
    }

    /* renamed from: androidx.appcompat.app.q$c */
    class c implements InterfaceC0690f3 {
        c() {
        }

        @Override // androidx.core.view.InterfaceC0690f3
        /* renamed from: a */
        public void mo543a(View view) {
            ((View) C0146q.this.f518e.getParent()).invalidate();
        }
    }

    /* renamed from: androidx.appcompat.app.q$d */
    public class d extends AbstractC0148b implements C0168g.a {

        /* renamed from: g */
        private final Context f543g;

        /* renamed from: h */
        private final C0168g f544h;

        /* renamed from: i */
        private AbstractC0148b.a f545i;

        /* renamed from: j */
        private WeakReference<View> f546j;

        public d(Context context, AbstractC0148b.a aVar) {
            this.f543g = context;
            this.f545i = aVar;
            C0168g m718W = new C0168g(context).m718W(1);
            this.f544h = m718W;
            m718W.mo717V(this);
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: a */
        public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
            AbstractC0148b.a aVar = this.f545i;
            if (aVar != null) {
                return aVar.mo427c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0168g.a
        /* renamed from: b */
        public void mo377b(C0168g c0168g) {
            if (this.f545i == null) {
                return;
            }
            mo550k();
            C0146q.this.f520g.m817l();
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: c */
        public void mo544c() {
            C0146q c0146q = C0146q.this;
            if (c0146q.f526m != this) {
                return;
            }
            if (C0146q.m520A(c0146q.f534u, c0146q.f535v, false)) {
                this.f545i.mo426b(this);
            } else {
                C0146q c0146q2 = C0146q.this;
                c0146q2.f527n = this;
                c0146q2.f528o = this.f545i;
            }
            this.f545i = null;
            C0146q.this.m542z(false);
            C0146q.this.f520g.m813g();
            C0146q c0146q3 = C0146q.this;
            c0146q3.f517d.setHideOnContentScrollEnabled(c0146q3.f510A);
            C0146q.this.f526m = null;
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: d */
        public View mo545d() {
            WeakReference<View> weakReference = this.f546j;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: e */
        public Menu mo546e() {
            return this.f544h;
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: f */
        public MenuInflater mo547f() {
            return new C0153g(this.f543g);
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: g */
        public CharSequence mo548g() {
            return C0146q.this.f520g.getSubtitle();
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: i */
        public CharSequence mo549i() {
            return C0146q.this.f520g.getTitle();
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: k */
        public void mo550k() {
            if (C0146q.this.f526m != this) {
                return;
            }
            this.f544h.m734h0();
            try {
                this.f545i.mo425a(this, this.f544h);
            } finally {
                this.f544h.m732g0();
            }
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: l */
        public boolean mo551l() {
            return C0146q.this.f520g.m815j();
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: m */
        public void mo552m(View view) {
            C0146q.this.f520g.setCustomView(view);
            this.f546j = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: n */
        public void mo553n(int i6) {
            mo554o(C0146q.this.f514a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: o */
        public void mo554o(CharSequence charSequence) {
            C0146q.this.f520g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: q */
        public void mo555q(int i6) {
            mo556r(C0146q.this.f514a.getResources().getString(i6));
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: r */
        public void mo556r(CharSequence charSequence) {
            C0146q.this.f520g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.AbstractC0148b
        /* renamed from: s */
        public void mo557s(boolean z5) {
            super.mo557s(z5);
            C0146q.this.f520g.setTitleOptional(z5);
        }

        /* renamed from: t */
        public boolean m558t() {
            this.f544h.m734h0();
            try {
                return this.f545i.mo428d(this, this.f544h);
            } finally {
                this.f544h.m732g0();
            }
        }
    }

    public C0146q(Activity activity, boolean z5) {
        this.f516c = activity;
        View decorView = activity.getWindow().getDecorView();
        m523H(decorView);
        if (z5) {
            return;
        }
        this.f521h = decorView.findViewById(R.id.content);
    }

    public C0146q(Dialog dialog) {
        m523H(dialog.getWindow().getDecorView());
    }

    /* renamed from: A */
    static boolean m520A(boolean z5, boolean z6, boolean z7) {
        if (z7) {
            return true;
        }
        return (z5 || z6) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    private InterfaceC0307l1 m521E(View view) {
        if (view instanceof InterfaceC0307l1) {
            return (InterfaceC0307l1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    /* renamed from: G */
    private void m522G() {
        if (this.f536w) {
            this.f536w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f517d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            m527P(false);
        }
    }

    /* renamed from: H */
    private void m523H(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C1363f.decor_content_parent);
        this.f517d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f519f = m521E(view.findViewById(C1363f.action_bar));
        this.f520g = (ActionBarContextView) view.findViewById(C1363f.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C1363f.action_bar_container);
        this.f518e = actionBarContainer;
        InterfaceC0307l1 interfaceC0307l1 = this.f519f;
        if (interfaceC0307l1 == null || this.f520g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f514a = interfaceC0307l1.getContext();
        boolean z5 = (this.f519f.mo1318k() & 4) != 0;
        if (z5) {
            this.f525l = true;
        }
        C0147a m559b = C0147a.m559b(this.f514a);
        m535M(m559b.m560a() || z5);
        m524K(m559b.m565g());
        TypedArray obtainStyledAttributes = this.f514a.obtainStyledAttributes(null, C1367j.ActionBar, C1358a.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(C1367j.ActionBar_hideOnContentScroll, false)) {
            m534L(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C1367j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            m533J(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: K */
    private void m524K(boolean z5) {
        this.f531r = z5;
        if (z5) {
            this.f518e.setTabContainer(null);
            this.f519f.mo1314g(this.f522i);
        } else {
            this.f519f.mo1314g(null);
            this.f518e.setTabContainer(this.f522i);
        }
        boolean z6 = m531F() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.f522i;
        if (scrollingTabContainerView != null) {
            if (z6) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f517d;
                if (actionBarOverlayLayout != null) {
                    C0664b1.m3632r0(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.f519f.mo1326s(!this.f531r && z6);
        this.f517d.setHasNonEmbeddedTabs(!this.f531r && z6);
    }

    /* renamed from: N */
    private boolean m525N() {
        return C0664b1.m3595Y(this.f518e);
    }

    /* renamed from: O */
    private void m526O() {
        if (this.f536w) {
            return;
        }
        this.f536w = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f517d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        m527P(false);
    }

    /* renamed from: P */
    private void m527P(boolean z5) {
        if (m520A(this.f534u, this.f535v, this.f536w)) {
            if (this.f537x) {
                return;
            }
            this.f537x = true;
            m530D(z5);
            return;
        }
        if (this.f537x) {
            this.f537x = false;
            m529C(z5);
        }
    }

    /* renamed from: B */
    void m528B() {
        AbstractC0148b.a aVar = this.f528o;
        if (aVar != null) {
            aVar.mo426b(this.f527n);
            this.f527n = null;
            this.f528o = null;
        }
    }

    /* renamed from: C */
    public void m529C(boolean z5) {
        View view;
        C0154h c0154h = this.f538y;
        if (c0154h != null) {
            c0154h.m591a();
        }
        if (this.f532s != 0 || (!this.f539z && !z5)) {
            this.f511B.mo419b(null);
            return;
        }
        this.f518e.setAlpha(1.0f);
        this.f518e.setTransitioning(true);
        C0154h c0154h2 = new C0154h();
        float f6 = -this.f518e.getHeight();
        if (z5) {
            this.f518e.getLocationInWindow(new int[]{0, 0});
            f6 -= r5[1];
        }
        C0672c3 m3827m = C0664b1.m3605e(this.f518e).m3827m(f6);
        m3827m.m3825k(this.f513D);
        c0154h2.m593c(m3827m);
        if (this.f533t && (view = this.f521h) != null) {
            c0154h2.m593c(C0664b1.m3605e(view).m3827m(f6));
        }
        c0154h2.m596f(f508E);
        c0154h2.m595e(250L);
        c0154h2.m597g(this.f511B);
        this.f538y = c0154h2;
        c0154h2.m598h();
    }

    /* renamed from: D */
    public void m530D(boolean z5) {
        View view;
        View view2;
        C0154h c0154h = this.f538y;
        if (c0154h != null) {
            c0154h.m591a();
        }
        this.f518e.setVisibility(0);
        if (this.f532s == 0 && (this.f539z || z5)) {
            this.f518e.setTranslationY(0.0f);
            float f6 = -this.f518e.getHeight();
            if (z5) {
                this.f518e.getLocationInWindow(new int[]{0, 0});
                f6 -= r5[1];
            }
            this.f518e.setTranslationY(f6);
            C0154h c0154h2 = new C0154h();
            C0672c3 m3827m = C0664b1.m3605e(this.f518e).m3827m(0.0f);
            m3827m.m3825k(this.f513D);
            c0154h2.m593c(m3827m);
            if (this.f533t && (view2 = this.f521h) != null) {
                view2.setTranslationY(f6);
                c0154h2.m593c(C0664b1.m3605e(this.f521h).m3827m(0.0f));
            }
            c0154h2.m596f(f509F);
            c0154h2.m595e(250L);
            c0154h2.m597g(this.f512C);
            this.f538y = c0154h2;
            c0154h2.m598h();
        } else {
            this.f518e.setAlpha(1.0f);
            this.f518e.setTranslationY(0.0f);
            if (this.f533t && (view = this.f521h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f512C.mo419b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f517d;
        if (actionBarOverlayLayout != null) {
            C0664b1.m3632r0(actionBarOverlayLayout);
        }
    }

    /* renamed from: F */
    public int m531F() {
        return this.f519f.mo1321n();
    }

    /* renamed from: I */
    public void m532I(int i6, int i7) {
        int mo1318k = this.f519f.mo1318k();
        if ((i7 & 4) != 0) {
            this.f525l = true;
        }
        this.f519f.mo1317j((i6 & i7) | ((~i7) & mo1318k));
    }

    /* renamed from: J */
    public void m533J(float f6) {
        C0664b1.m3554C0(this.f518e, f6);
    }

    /* renamed from: L */
    public void m534L(boolean z5) {
        if (z5 && !this.f517d.m842u()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f510A = z5;
        this.f517d.setHideOnContentScrollEnabled(z5);
    }

    /* renamed from: M */
    public void m535M(boolean z5) {
        this.f519f.mo1315h(z5);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: a */
    public void mo536a() {
        if (this.f535v) {
            this.f535v = false;
            m527P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: b */
    public void mo537b() {
        C0154h c0154h = this.f538y;
        if (c0154h != null) {
            c0154h.m591a();
            this.f538y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: c */
    public void mo538c(int i6) {
        this.f532s = i6;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: d */
    public void mo539d() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: e */
    public void mo540e(boolean z5) {
        this.f533t = z5;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0186d
    /* renamed from: f */
    public void mo541f() {
        if (this.f535v) {
            return;
        }
        this.f535v = true;
        m527P(true);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: h */
    public boolean mo255h() {
        InterfaceC0307l1 interfaceC0307l1 = this.f519f;
        if (interfaceC0307l1 == null || !interfaceC0307l1.mo1316i()) {
            return false;
        }
        this.f519f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: i */
    public void mo256i(boolean z5) {
        if (z5 == this.f529p) {
            return;
        }
        this.f529p = z5;
        int size = this.f530q.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f530q.get(i6).onMenuVisibilityChanged(z5);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: j */
    public int mo257j() {
        return this.f519f.mo1318k();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: k */
    public Context mo258k() {
        if (this.f515b == null) {
            TypedValue typedValue = new TypedValue();
            this.f514a.getTheme().resolveAttribute(C1358a.actionBarWidgetTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f515b = new ContextThemeWrapper(this.f514a, i6);
            } else {
                this.f515b = this.f514a;
            }
        }
        return this.f515b;
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: m */
    public void mo260m(Configuration configuration) {
        m524K(C0147a.m559b(this.f514a).m565g());
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: o */
    public boolean mo262o(int i6, KeyEvent keyEvent) {
        Menu mo546e;
        d dVar = this.f526m;
        if (dVar == null || (mo546e = dVar.mo546e()) == null) {
            return false;
        }
        mo546e.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return mo546e.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: r */
    public void mo265r(boolean z5) {
        if (this.f525l) {
            return;
        }
        mo266s(z5);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: s */
    public void mo266s(boolean z5) {
        m532I(z5 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: t */
    public void mo267t(int i6) {
        this.f519f.mo1320m(i6);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: u */
    public void mo268u(Drawable drawable) {
        this.f519f.mo1325r(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: v */
    public void mo269v(boolean z5) {
        C0154h c0154h;
        this.f539z = z5;
        if (z5 || (c0154h = this.f538y) == null) {
            return;
        }
        c0154h.m591a();
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: w */
    public void mo270w(CharSequence charSequence) {
        this.f519f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: x */
    public void mo271x(CharSequence charSequence) {
        this.f519f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    /* renamed from: y */
    public AbstractC0148b mo272y(AbstractC0148b.a aVar) {
        d dVar = this.f526m;
        if (dVar != null) {
            dVar.mo544c();
        }
        this.f517d.setHideOnContentScrollEnabled(false);
        this.f520g.m816k();
        d dVar2 = new d(this.f520g.getContext(), aVar);
        if (!dVar2.m558t()) {
            return null;
        }
        this.f526m = dVar2;
        dVar2.mo550k();
        this.f520g.m814h(dVar2);
        m542z(true);
        return dVar2;
    }

    /* renamed from: z */
    public void m542z(boolean z5) {
        C0672c3 mo1322o;
        C0672c3 mo812f;
        if (z5) {
            m526O();
        } else {
            m522G();
        }
        if (!m525N()) {
            if (z5) {
                this.f519f.setVisibility(4);
                this.f520g.setVisibility(0);
                return;
            } else {
                this.f519f.setVisibility(0);
                this.f520g.setVisibility(8);
                return;
            }
        }
        if (z5) {
            mo812f = this.f519f.mo1322o(4, 100L);
            mo1322o = this.f520g.mo812f(0, 200L);
        } else {
            mo1322o = this.f519f.mo1322o(0, 200L);
            mo812f = this.f520g.mo812f(8, 100L);
        }
        C0154h c0154h = new C0154h();
        c0154h.m594d(mo812f, mo1322o);
        c0154h.m598h();
    }
}
