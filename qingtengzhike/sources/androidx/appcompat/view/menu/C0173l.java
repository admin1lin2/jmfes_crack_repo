package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.core.view.C0664b1;
import androidx.core.view.C0752r;
import p014c.C1361d;

/* renamed from: androidx.appcompat.view.menu.l */
/* loaded from: classes.dex */
public class C0173l {

    /* renamed from: a */
    private final Context f816a;

    /* renamed from: b */
    private final C0168g f817b;

    /* renamed from: c */
    private final boolean f818c;

    /* renamed from: d */
    private final int f819d;

    /* renamed from: e */
    private final int f820e;

    /* renamed from: f */
    private View f821f;

    /* renamed from: g */
    private int f822g;

    /* renamed from: h */
    private boolean f823h;

    /* renamed from: i */
    private InterfaceC0174m.a f824i;

    /* renamed from: j */
    private AbstractC0172k f825j;

    /* renamed from: k */
    private PopupWindow.OnDismissListener f826k;

    /* renamed from: l */
    private final PopupWindow.OnDismissListener f827l;

    /* renamed from: androidx.appcompat.view.menu.l$a */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0173l.this.mo796e();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.l$b */
    static class b {
        /* renamed from: a */
        static void m805a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public C0173l(Context context, C0168g c0168g, View view, boolean z5, int i6) {
        this(context, c0168g, view, z5, i6, 0);
    }

    public C0173l(Context context, C0168g c0168g, View view, boolean z5, int i6, int i7) {
        this.f822g = 8388611;
        this.f827l = new a();
        this.f816a = context;
        this.f817b = c0168g;
        this.f821f = view;
        this.f818c = z5;
        this.f819d = i6;
        this.f820e = i7;
    }

    /* renamed from: a */
    private AbstractC0172k m791a() {
        Display defaultDisplay = ((WindowManager) this.f816a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.m805a(defaultDisplay, point);
        AbstractC0172k viewOnKeyListenerC0165d = Math.min(point.x, point.y) >= this.f816a.getResources().getDimensionPixelSize(C1361d.abc_cascading_menus_min_smallest_width) ? new ViewOnKeyListenerC0165d(this.f816a, this.f821f, this.f819d, this.f820e, this.f818c) : new ViewOnKeyListenerC0178q(this.f816a, this.f817b, this.f821f, this.f819d, this.f820e, this.f818c);
        viewOnKeyListenerC0165d.mo666n(this.f817b);
        viewOnKeyListenerC0165d.mo672w(this.f827l);
        viewOnKeyListenerC0165d.mo668r(this.f821f);
        viewOnKeyListenerC0165d.mo640m(this.f824i);
        viewOnKeyListenerC0165d.mo669t(this.f823h);
        viewOnKeyListenerC0165d.mo670u(this.f822g);
        return viewOnKeyListenerC0165d;
    }

    /* renamed from: l */
    private void m792l(int i6, int i7, boolean z5, boolean z6) {
        AbstractC0172k m794c = m794c();
        m794c.mo673x(z6);
        if (z5) {
            if ((C0752r.m4035b(this.f822g, C0664b1.m3557E(this.f821f)) & 7) == 5) {
                i6 -= this.f821f.getWidth();
            }
            m794c.mo671v(i6);
            m794c.mo674y(i7);
            int i8 = (int) ((this.f816a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            m794c.m790s(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        m794c.mo660a();
    }

    /* renamed from: b */
    public void m793b() {
        if (m795d()) {
            this.f825j.dismiss();
        }
    }

    /* renamed from: c */
    public AbstractC0172k m794c() {
        if (this.f825j == null) {
            this.f825j = m791a();
        }
        return this.f825j;
    }

    /* renamed from: d */
    public boolean m795d() {
        AbstractC0172k abstractC0172k = this.f825j;
        return abstractC0172k != null && abstractC0172k.mo661c();
    }

    /* renamed from: e */
    protected void mo796e() {
        this.f825j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f826k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void m797f(View view) {
        this.f821f = view;
    }

    /* renamed from: g */
    public void m798g(boolean z5) {
        this.f823h = z5;
        AbstractC0172k abstractC0172k = this.f825j;
        if (abstractC0172k != null) {
            abstractC0172k.mo669t(z5);
        }
    }

    /* renamed from: h */
    public void m799h(int i6) {
        this.f822g = i6;
    }

    /* renamed from: i */
    public void m800i(PopupWindow.OnDismissListener onDismissListener) {
        this.f826k = onDismissListener;
    }

    /* renamed from: j */
    public void m801j(InterfaceC0174m.a aVar) {
        this.f824i = aVar;
        AbstractC0172k abstractC0172k = this.f825j;
        if (abstractC0172k != null) {
            abstractC0172k.mo640m(aVar);
        }
    }

    /* renamed from: k */
    public void m802k() {
        if (!m803m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: m */
    public boolean m803m() {
        if (m795d()) {
            return true;
        }
        if (this.f821f == null) {
            return false;
        }
        m792l(0, 0, false, false);
        return true;
    }

    /* renamed from: n */
    public boolean m804n(int i6, int i7) {
        if (m795d()) {
            return true;
        }
        if (this.f821f == null) {
            return false;
        }
        m792l(i6, i7, true, true);
        return true;
    }
}
