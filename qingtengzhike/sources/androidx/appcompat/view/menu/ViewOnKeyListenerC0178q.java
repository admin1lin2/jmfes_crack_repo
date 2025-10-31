package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.C0664b1;
import p014c.C1361d;
import p014c.C1364g;

/* renamed from: androidx.appcompat.view.menu.q */
/* loaded from: classes.dex */
final class ViewOnKeyListenerC0178q extends AbstractC0172k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: z */
    private static final int f830z = C1364g.abc_popup_menu_item_layout;

    /* renamed from: f */
    private final Context f831f;

    /* renamed from: g */
    private final C0168g f832g;

    /* renamed from: h */
    private final C0167f f833h;

    /* renamed from: i */
    private final boolean f834i;

    /* renamed from: j */
    private final int f835j;

    /* renamed from: k */
    private final int f836k;

    /* renamed from: l */
    private final int f837l;

    /* renamed from: m */
    final MenuPopupWindow f838m;

    /* renamed from: p */
    private PopupWindow.OnDismissListener f841p;

    /* renamed from: q */
    private View f842q;

    /* renamed from: r */
    View f843r;

    /* renamed from: s */
    private InterfaceC0174m.a f844s;

    /* renamed from: t */
    ViewTreeObserver f845t;

    /* renamed from: u */
    private boolean f846u;

    /* renamed from: v */
    private boolean f847v;

    /* renamed from: w */
    private int f848w;

    /* renamed from: y */
    private boolean f850y;

    /* renamed from: n */
    final ViewTreeObserver.OnGlobalLayoutListener f839n = new a();

    /* renamed from: o */
    private final View.OnAttachStateChangeListener f840o = new b();

    /* renamed from: x */
    private int f849x = 0;

    /* renamed from: androidx.appcompat.view.menu.q$a */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0178q.this.mo661c() || ViewOnKeyListenerC0178q.this.f838m.m957B()) {
                return;
            }
            View view = ViewOnKeyListenerC0178q.this.f843r;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0178q.this.dismiss();
            } else {
                ViewOnKeyListenerC0178q.this.f838m.mo660a();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.q$b */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0178q.this.f845t;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0178q.this.f845t = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0178q viewOnKeyListenerC0178q = ViewOnKeyListenerC0178q.this;
                viewOnKeyListenerC0178q.f845t.removeGlobalOnLayoutListener(viewOnKeyListenerC0178q.f839n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0178q(Context context, C0168g c0168g, View view, int i6, int i7, boolean z5) {
        this.f831f = context;
        this.f832g = c0168g;
        this.f834i = z5;
        this.f833h = new C0167f(c0168g, LayoutInflater.from(context), z5, f830z);
        this.f836k = i6;
        this.f837l = i7;
        Resources resources = context.getResources();
        this.f835j = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1361d.abc_config_prefDialogWidth));
        this.f842q = view;
        this.f838m = new MenuPopupWindow(context, null, i6, i7);
        c0168g.m725c(this, context);
    }

    /* renamed from: B */
    private boolean m806B() {
        View view;
        if (mo661c()) {
            return true;
        }
        if (this.f846u || (view = this.f842q) == null) {
            return false;
        }
        this.f843r = view;
        this.f838m.m965K(this);
        this.f838m.m966L(this);
        this.f838m.m964J(true);
        View view2 = this.f843r;
        boolean z5 = this.f845t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f845t = viewTreeObserver;
        if (z5) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f839n);
        }
        view2.addOnAttachStateChangeListener(this.f840o);
        this.f838m.m958D(view2);
        this.f838m.m961G(this.f849x);
        if (!this.f847v) {
            this.f848w = AbstractC0172k.m787q(this.f833h, null, this.f831f, this.f835j);
            this.f847v = true;
        }
        this.f838m.m960F(this.f848w);
        this.f838m.m963I(2);
        this.f838m.m962H(m789p());
        this.f838m.mo660a();
        ListView mo663h = this.f838m.mo663h();
        mo663h.setOnKeyListener(this);
        if (this.f850y && this.f832g.m747z() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f831f).inflate(C1364g.abc_popup_menu_header_item_layout, (ViewGroup) mo663h, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f832g.m747z());
            }
            frameLayout.setEnabled(false);
            mo663h.addHeaderView(frameLayout, null, false);
        }
        this.f838m.mo926p(this.f833h);
        this.f838m.mo660a();
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: a */
    public void mo660a() {
        if (!m806B()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        if (c0168g != this.f832g) {
            return;
        }
        dismiss();
        InterfaceC0174m.a aVar = this.f844s;
        if (aVar != null) {
            aVar.mo423b(c0168g, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: c */
    public boolean mo661c() {
        return !this.f846u && this.f838m.mo661c();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    public void dismiss() {
        if (mo661c()) {
            this.f838m.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        if (subMenuC0179r.hasVisibleItems()) {
            C0173l c0173l = new C0173l(this.f831f, subMenuC0179r, this.f843r, this.f834i, this.f836k, this.f837l);
            c0173l.m801j(this.f844s);
            c0173l.m798g(AbstractC0172k.m788z(subMenuC0179r));
            c0173l.m800i(this.f841p);
            this.f841p = null;
            this.f832g.m729e(false);
            int m973d = this.f838m.m973d();
            int m977n = this.f838m.m977n();
            if ((Gravity.getAbsoluteGravity(this.f849x, C0664b1.m3557E(this.f842q)) & 7) == 5) {
                m973d += this.f842q.getWidth();
            }
            if (c0173l.m804n(m973d, m977n)) {
                InterfaceC0174m.a aVar = this.f844s;
                if (aVar == null) {
                    return true;
                }
                aVar.mo424c(subMenuC0179r);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        this.f847v = false;
        C0167f c0167f = this.f833h;
        if (c0167f != null) {
            c0167f.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: h */
    public ListView mo663h() {
        return this.f838m.mo663h();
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
    /* renamed from: m */
    public void mo640m(InterfaceC0174m.a aVar) {
        this.f844s = aVar;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: n */
    public void mo666n(C0168g c0168g) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f846u = true;
        this.f832g.close();
        ViewTreeObserver viewTreeObserver = this.f845t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f845t = this.f843r.getViewTreeObserver();
            }
            this.f845t.removeGlobalOnLayoutListener(this.f839n);
            this.f845t = null;
        }
        this.f843r.removeOnAttachStateChangeListener(this.f840o);
        PopupWindow.OnDismissListener onDismissListener = this.f841p;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: r */
    public void mo668r(View view) {
        this.f842q = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: t */
    public void mo669t(boolean z5) {
        this.f833h.m687d(z5);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: u */
    public void mo670u(int i6) {
        this.f849x = i6;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: v */
    public void mo671v(int i6) {
        this.f838m.m976l(i6);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: w */
    public void mo672w(PopupWindow.OnDismissListener onDismissListener) {
        this.f841p = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: x */
    public void mo673x(boolean z5) {
        this.f850y = z5;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: y */
    public void mo674y(int i6) {
        this.f838m.m975j(i6);
    }
}
