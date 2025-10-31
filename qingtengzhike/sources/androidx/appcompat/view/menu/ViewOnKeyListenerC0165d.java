package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.widget.InterfaceC0359y1;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.C0664b1;
import androidx.core.view.C0752r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p014c.C1361d;
import p014c.C1364g;

/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
final class ViewOnKeyListenerC0165d extends AbstractC0172k implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: F */
    private static final int f686F = C1364g.abc_cascading_menu_item_layout;

    /* renamed from: A */
    private boolean f687A;

    /* renamed from: B */
    private InterfaceC0174m.a f688B;

    /* renamed from: C */
    ViewTreeObserver f689C;

    /* renamed from: D */
    private PopupWindow.OnDismissListener f690D;

    /* renamed from: E */
    boolean f691E;

    /* renamed from: f */
    private final Context f692f;

    /* renamed from: g */
    private final int f693g;

    /* renamed from: h */
    private final int f694h;

    /* renamed from: i */
    private final int f695i;

    /* renamed from: j */
    private final boolean f696j;

    /* renamed from: k */
    final Handler f697k;

    /* renamed from: s */
    private View f705s;

    /* renamed from: t */
    View f706t;

    /* renamed from: v */
    private boolean f708v;

    /* renamed from: w */
    private boolean f709w;

    /* renamed from: x */
    private int f710x;

    /* renamed from: y */
    private int f711y;

    /* renamed from: l */
    private final List<C0168g> f698l = new ArrayList();

    /* renamed from: m */
    final List<d> f699m = new ArrayList();

    /* renamed from: n */
    final ViewTreeObserver.OnGlobalLayoutListener f700n = new a();

    /* renamed from: o */
    private final View.OnAttachStateChangeListener f701o = new b();

    /* renamed from: p */
    private final InterfaceC0359y1 f702p = new c();

    /* renamed from: q */
    private int f703q = 0;

    /* renamed from: r */
    private int f704r = 0;

    /* renamed from: z */
    private boolean f712z = false;

    /* renamed from: u */
    private int f707u = m657F();

    /* renamed from: androidx.appcompat.view.menu.d$a */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0165d.this.mo661c() || ViewOnKeyListenerC0165d.this.f699m.size() <= 0 || ViewOnKeyListenerC0165d.this.f699m.get(0).f720a.m957B()) {
                return;
            }
            View view = ViewOnKeyListenerC0165d.this.f706t;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0165d.this.dismiss();
                return;
            }
            Iterator<d> it = ViewOnKeyListenerC0165d.this.f699m.iterator();
            while (it.hasNext()) {
                it.next().f720a.mo660a();
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$b */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0165d.this.f689C;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0165d.this.f689C = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0165d viewOnKeyListenerC0165d = ViewOnKeyListenerC0165d.this;
                viewOnKeyListenerC0165d.f689C.removeGlobalOnLayoutListener(viewOnKeyListenerC0165d.f700n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$c */
    class c implements InterfaceC0359y1 {

        /* renamed from: androidx.appcompat.view.menu.d$c$a */
        class a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ d f716c;

            /* renamed from: f */
            final /* synthetic */ MenuItem f717f;

            /* renamed from: g */
            final /* synthetic */ C0168g f718g;

            a(d dVar, MenuItem menuItem, C0168g c0168g) {
                this.f716c = dVar;
                this.f717f = menuItem;
                this.f718g = c0168g;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f716c;
                if (dVar != null) {
                    ViewOnKeyListenerC0165d.this.f691E = true;
                    dVar.f721b.m729e(false);
                    ViewOnKeyListenerC0165d.this.f691E = false;
                }
                if (this.f717f.isEnabled() && this.f717f.hasSubMenu()) {
                    this.f718g.m710N(this.f717f, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC0359y1
        /* renamed from: e */
        public void mo675e(C0168g c0168g, MenuItem menuItem) {
            ViewOnKeyListenerC0165d.this.f697k.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC0165d.this.f699m.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                } else if (c0168g == ViewOnKeyListenerC0165d.this.f699m.get(i6).f721b) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            ViewOnKeyListenerC0165d.this.f697k.postAtTime(new a(i7 < ViewOnKeyListenerC0165d.this.f699m.size() ? ViewOnKeyListenerC0165d.this.f699m.get(i7) : null, menuItem, c0168g), c0168g, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC0359y1
        /* renamed from: f */
        public void mo676f(C0168g c0168g, MenuItem menuItem) {
            ViewOnKeyListenerC0165d.this.f697k.removeCallbacksAndMessages(c0168g);
        }
    }

    /* renamed from: androidx.appcompat.view.menu.d$d */
    private static class d {

        /* renamed from: a */
        public final MenuPopupWindow f720a;

        /* renamed from: b */
        public final C0168g f721b;

        /* renamed from: c */
        public final int f722c;

        public d(MenuPopupWindow menuPopupWindow, C0168g c0168g, int i6) {
            this.f720a = menuPopupWindow;
            this.f721b = c0168g;
            this.f722c = i6;
        }

        /* renamed from: a */
        public ListView m677a() {
            return this.f720a.mo663h();
        }
    }

    public ViewOnKeyListenerC0165d(Context context, View view, int i6, int i7, boolean z5) {
        this.f692f = context;
        this.f705s = view;
        this.f694h = i6;
        this.f695i = i7;
        this.f696j = z5;
        Resources resources = context.getResources();
        this.f693g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C1361d.abc_config_prefDialogWidth));
        this.f697k = new Handler();
    }

    /* renamed from: B */
    private MenuPopupWindow m653B() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f692f, null, this.f694h, this.f695i);
        menuPopupWindow.m991U(this.f702p);
        menuPopupWindow.m966L(this);
        menuPopupWindow.m965K(this);
        menuPopupWindow.m958D(this.f705s);
        menuPopupWindow.m961G(this.f704r);
        menuPopupWindow.m964J(true);
        menuPopupWindow.m963I(2);
        return menuPopupWindow;
    }

    /* renamed from: C */
    private int m654C(C0168g c0168g) {
        int size = this.f699m.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (c0168g == this.f699m.get(i6).f721b) {
                return i6;
            }
        }
        return -1;
    }

    /* renamed from: D */
    private MenuItem m655D(C0168g c0168g, C0168g c0168g2) {
        int size = c0168g.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = c0168g.getItem(i6);
            if (item.hasSubMenu() && c0168g2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* renamed from: E */
    private View m656E(d dVar, C0168g c0168g) {
        C0167f c0167f;
        int i6;
        int firstVisiblePosition;
        MenuItem m655D = m655D(dVar.f721b, c0168g);
        if (m655D == null) {
            return null;
        }
        ListView m677a = dVar.m677a();
        ListAdapter adapter = m677a.getAdapter();
        int i7 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i6 = headerViewListAdapter.getHeadersCount();
            c0167f = (C0167f) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0167f = (C0167f) adapter;
            i6 = 0;
        }
        int count = c0167f.getCount();
        while (true) {
            if (i7 >= count) {
                i7 = -1;
                break;
            }
            if (m655D == c0167f.getItem(i7)) {
                break;
            }
            i7++;
        }
        if (i7 != -1 && (firstVisiblePosition = (i7 + i6) - m677a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < m677a.getChildCount()) {
            return m677a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* renamed from: F */
    private int m657F() {
        return C0664b1.m3557E(this.f705s) == 1 ? 0 : 1;
    }

    /* renamed from: G */
    private int m658G(int i6) {
        List<d> list = this.f699m;
        ListView m677a = list.get(list.size() - 1).m677a();
        int[] iArr = new int[2];
        m677a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f706t.getWindowVisibleDisplayFrame(rect);
        return this.f707u == 1 ? (iArr[0] + m677a.getWidth()) + i6 > rect.right ? 0 : 1 : iArr[0] - i6 < 0 ? 1 : 0;
    }

    /* renamed from: H */
    private void m659H(C0168g c0168g) {
        d dVar;
        View view;
        int i6;
        int i7;
        int i8;
        LayoutInflater from = LayoutInflater.from(this.f692f);
        C0167f c0167f = new C0167f(c0168g, from, this.f696j, f686F);
        if (!mo661c() && this.f712z) {
            c0167f.m687d(true);
        } else if (mo661c()) {
            c0167f.m687d(AbstractC0172k.m788z(c0168g));
        }
        int m787q = AbstractC0172k.m787q(c0167f, null, this.f692f, this.f693g);
        MenuPopupWindow m653B = m653B();
        m653B.mo926p(c0167f);
        m653B.m960F(m787q);
        m653B.m961G(this.f704r);
        if (this.f699m.size() > 0) {
            List<d> list = this.f699m;
            dVar = list.get(list.size() - 1);
            view = m656E(dVar, c0168g);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            m653B.m992V(false);
            m653B.m989S(null);
            int m658G = m658G(m787q);
            boolean z5 = m658G == 1;
            this.f707u = m658G;
            if (Build.VERSION.SDK_INT >= 26) {
                m653B.m958D(view);
                i7 = 0;
                i6 = 0;
            } else {
                int[] iArr = new int[2];
                this.f705s.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f704r & 7) == 5) {
                    iArr[0] = iArr[0] + this.f705s.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i6 = iArr2[0] - iArr[0];
                i7 = iArr2[1] - iArr[1];
            }
            if ((this.f704r & 5) == 5) {
                if (!z5) {
                    m787q = view.getWidth();
                    i8 = i6 - m787q;
                }
                i8 = i6 + m787q;
            } else {
                if (z5) {
                    m787q = view.getWidth();
                    i8 = i6 + m787q;
                }
                i8 = i6 - m787q;
            }
            m653B.m976l(i8);
            m653B.m968N(true);
            m653B.m975j(i7);
        } else {
            if (this.f708v) {
                m653B.m976l(this.f710x);
            }
            if (this.f709w) {
                m653B.m975j(this.f711y);
            }
            m653B.m962H(m789p());
        }
        this.f699m.add(new d(m653B, c0168g, this.f707u));
        m653B.mo660a();
        ListView mo663h = m653B.mo663h();
        mo663h.setOnKeyListener(this);
        if (dVar == null && this.f687A && c0168g.m747z() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(C1364g.abc_popup_menu_header_item_layout, (ViewGroup) mo663h, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0168g.m747z());
            mo663h.addHeaderView(frameLayout, null, false);
            m653B.mo660a();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: a */
    public void mo660a() {
        if (mo661c()) {
            return;
        }
        Iterator<C0168g> it = this.f698l.iterator();
        while (it.hasNext()) {
            m659H(it.next());
        }
        this.f698l.clear();
        View view = this.f705s;
        this.f706t = view;
        if (view != null) {
            boolean z5 = this.f689C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f689C = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f700n);
            }
            this.f706t.addOnAttachStateChangeListener(this.f701o);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        int m654C = m654C(c0168g);
        if (m654C < 0) {
            return;
        }
        int i6 = m654C + 1;
        if (i6 < this.f699m.size()) {
            this.f699m.get(i6).f721b.m729e(false);
        }
        d remove = this.f699m.remove(m654C);
        remove.f721b.m712Q(this);
        if (this.f691E) {
            remove.f720a.m990T(null);
            remove.f720a.m959E(0);
        }
        remove.f720a.dismiss();
        int size = this.f699m.size();
        this.f707u = size > 0 ? this.f699m.get(size - 1).f722c : m657F();
        if (size != 0) {
            if (z5) {
                this.f699m.get(0).f721b.m729e(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0174m.a aVar = this.f688B;
        if (aVar != null) {
            aVar.mo423b(c0168g, true);
        }
        ViewTreeObserver viewTreeObserver = this.f689C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f689C.removeGlobalOnLayoutListener(this.f700n);
            }
            this.f689C = null;
        }
        this.f706t.removeOnAttachStateChangeListener(this.f701o);
        this.f690D.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: c */
    public boolean mo661c() {
        return this.f699m.size() > 0 && this.f699m.get(0).f720a.mo661c();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    public void dismiss() {
        int size = this.f699m.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f699m.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f720a.mo661c()) {
                    dVar.f720a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        for (d dVar : this.f699m) {
            if (subMenuC0179r == dVar.f721b) {
                dVar.m677a().requestFocus();
                return true;
            }
        }
        if (!subMenuC0179r.hasVisibleItems()) {
            return false;
        }
        mo666n(subMenuC0179r);
        InterfaceC0174m.a aVar = this.f688B;
        if (aVar != null) {
            aVar.mo424c(subMenuC0179r);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        Iterator<d> it = this.f699m.iterator();
        while (it.hasNext()) {
            AbstractC0172k.m786A(it.next().m677a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0177p
    /* renamed from: h */
    public ListView mo663h() {
        if (this.f699m.isEmpty()) {
            return null;
        }
        return this.f699m.get(r0.size() - 1).m677a();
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
        this.f688B = aVar;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: n */
    public void mo666n(C0168g c0168g) {
        c0168g.m725c(this, this.f692f);
        if (mo661c()) {
            m659H(c0168g);
        } else {
            this.f698l.add(c0168g);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: o */
    protected boolean mo667o() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f699m.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f699m.get(i6);
            if (!dVar.f720a.mo661c()) {
                break;
            } else {
                i6++;
            }
        }
        if (dVar != null) {
            dVar.f721b.m729e(false);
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
        if (this.f705s != view) {
            this.f705s = view;
            this.f704r = C0752r.m4035b(this.f703q, C0664b1.m3557E(view));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: t */
    public void mo669t(boolean z5) {
        this.f712z = z5;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: u */
    public void mo670u(int i6) {
        if (this.f703q != i6) {
            this.f703q = i6;
            this.f704r = C0752r.m4035b(i6, C0664b1.m3557E(this.f705s));
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: v */
    public void mo671v(int i6) {
        this.f708v = true;
        this.f710x = i6;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: w */
    public void mo672w(PopupWindow.OnDismissListener onDismissListener) {
        this.f690D = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: x */
    public void mo673x(boolean z5) {
        this.f687A = z5;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0172k
    /* renamed from: y */
    public void mo674y(int i6) {
        this.f709w = true;
        this.f711y = i6;
    }
}
