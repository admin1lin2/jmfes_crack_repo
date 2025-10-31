package p024d1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import p002a1.C0007a;
import p009b1.InterfaceC1337b;
import p016c1.C1378c;
import p156x0.C3465b;
import p156x0.C3466c;
import p156x0.C3468e;

/* renamed from: d1.a */
/* loaded from: classes.dex */
public class C2351a {

    /* renamed from: c */
    private Context f11345c;

    /* renamed from: f */
    protected ViewGroup f11346f;

    /* renamed from: g */
    private ViewGroup f11347g;

    /* renamed from: h */
    private ViewGroup f11348h;

    /* renamed from: i */
    protected C0007a f11349i;

    /* renamed from: j */
    private boolean f11350j;

    /* renamed from: k */
    private Animation f11351k;

    /* renamed from: l */
    private Animation f11352l;

    /* renamed from: m */
    private boolean f11353m;

    /* renamed from: o */
    private Dialog f11355o;

    /* renamed from: p */
    protected View f11356p;

    /* renamed from: n */
    protected int f11354n = 80;

    /* renamed from: q */
    private boolean f11357q = true;

    /* renamed from: r */
    private View.OnKeyListener f11358r = new d();

    /* renamed from: s */
    private final View.OnTouchListener f11359s = new e();

    /* renamed from: d1.a$a */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2351a.this.m12649f();
        }
    }

    /* renamed from: d1.a$b */
    class b implements Animation.AnimationListener {
        b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C2351a.this.m12650h();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: d1.a$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2351a c2351a = C2351a.this;
            c2351a.f11349i.f67L.removeView(c2351a.f11347g);
            C2351a.this.f11353m = false;
            C2351a.this.f11350j = false;
            C2351a.m12642d(C2351a.this);
        }
    }

    /* renamed from: d1.a$d */
    class d implements View.OnKeyListener {
        d() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            if (i6 != 4 || keyEvent.getAction() != 0 || !C2351a.this.m12656p()) {
                return false;
            }
            C2351a.this.m12649f();
            return true;
        }
    }

    /* renamed from: d1.a$e */
    class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            C2351a.this.m12649f();
            return false;
        }
    }

    /* renamed from: d1.a$f */
    class f implements DialogInterface.OnDismissListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C2351a.m12642d(C2351a.this);
        }
    }

    public C2351a(Context context) {
        this.f11345c = context;
    }

    /* renamed from: d */
    static /* synthetic */ InterfaceC1337b m12642d(C2351a c2351a) {
        c2351a.getClass();
        return null;
    }

    /* renamed from: g */
    private void m12643g() {
        Dialog dialog = this.f11355o;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: j */
    private Animation m12644j() {
        return AnimationUtils.loadAnimation(this.f11345c, C1378c.m7572a(this.f11354n, true));
    }

    /* renamed from: k */
    private Animation m12645k() {
        return AnimationUtils.loadAnimation(this.f11345c, C1378c.m7572a(this.f11354n, false));
    }

    /* renamed from: q */
    private void m12646q(View view) {
        this.f11349i.f67L.addView(view);
        if (this.f11357q) {
            this.f11346f.startAnimation(this.f11352l);
        }
    }

    /* renamed from: v */
    private void m12647v() {
        Dialog dialog = this.f11355o;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* renamed from: e */
    public void m12648e() {
        if (this.f11348h != null) {
            Dialog dialog = new Dialog(this.f11345c, C3468e.custom_dialog2);
            this.f11355o = dialog;
            dialog.setCancelable(this.f11349i.f93f0);
            this.f11355o.setContentView(this.f11348h);
            Window window = this.f11355o.getWindow();
            if (window != null) {
                window.setWindowAnimations(C3468e.picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f11355o.setOnDismissListener(new f());
        }
    }

    /* renamed from: f */
    public void m12649f() {
        if (mo12655o()) {
            m12643g();
            return;
        }
        if (this.f11350j) {
            return;
        }
        if (this.f11357q) {
            this.f11351k.setAnimationListener(new b());
            this.f11346f.startAnimation(this.f11351k);
        } else {
            m12650h();
        }
        this.f11350j = true;
    }

    /* renamed from: h */
    public void m12650h() {
        this.f11349i.f67L.post(new c());
    }

    /* renamed from: i */
    public View m12651i(int i6) {
        return this.f11346f.findViewById(i6);
    }

    /* renamed from: l */
    protected void m12652l() {
        this.f11352l = m12644j();
        this.f11351k = m12645k();
    }

    /* renamed from: m */
    protected void m12653m() {
    }

    /* renamed from: n */
    protected void m12654n() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater from = LayoutInflater.from(this.f11345c);
        if (mo12655o()) {
            ViewGroup viewGroup = (ViewGroup) from.inflate(C3466c.layout_basepickerview, (ViewGroup) null, false);
            this.f11348h = viewGroup;
            viewGroup.setBackgroundColor(0);
            ViewGroup viewGroup2 = (ViewGroup) this.f11348h.findViewById(C3465b.content_container);
            this.f11346f = viewGroup2;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            viewGroup2.setLayoutParams(layoutParams);
            m12648e();
            this.f11348h.setOnClickListener(new a());
        } else {
            C0007a c0007a = this.f11349i;
            if (c0007a.f67L == null) {
                c0007a.f67L = (ViewGroup) ((Activity) this.f11345c).getWindow().getDecorView();
            }
            ViewGroup viewGroup3 = (ViewGroup) from.inflate(C3466c.layout_basepickerview, this.f11349i.f67L, false);
            this.f11347g = viewGroup3;
            viewGroup3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i6 = this.f11349i.f87c0;
            if (i6 != -1) {
                this.f11347g.setBackgroundColor(i6);
            }
            ViewGroup viewGroup4 = (ViewGroup) this.f11347g.findViewById(C3465b.content_container);
            this.f11346f = viewGroup4;
            viewGroup4.setLayoutParams(layoutParams);
        }
        m12658s(true);
    }

    /* renamed from: o */
    public boolean mo12655o() {
        throw null;
    }

    /* renamed from: p */
    public boolean m12656p() {
        if (mo12655o()) {
            return false;
        }
        return this.f11347g.getParent() != null || this.f11353m;
    }

    /* renamed from: r */
    public void m12657r() {
        Dialog dialog = this.f11355o;
        if (dialog != null) {
            dialog.setCancelable(this.f11349i.f93f0);
        }
    }

    /* renamed from: s */
    public void m12658s(boolean z5) {
        ViewGroup viewGroup = mo12655o() ? this.f11348h : this.f11347g;
        viewGroup.setFocusable(z5);
        viewGroup.setFocusableInTouchMode(z5);
        viewGroup.setOnKeyListener(z5 ? this.f11358r : null);
    }

    /* renamed from: t */
    protected C2351a m12659t(boolean z5) {
        ViewGroup viewGroup = this.f11347g;
        if (viewGroup != null) {
            viewGroup.findViewById(C3465b.outmost_container).setOnTouchListener(z5 ? this.f11359s : null);
        }
        return this;
    }

    /* renamed from: u */
    public void m12660u() {
        if (mo12655o()) {
            m12647v();
        } else {
            if (m12656p()) {
                return;
            }
            this.f11353m = true;
            m12646q(this.f11347g);
            this.f11347g.requestFocus();
        }
    }
}
