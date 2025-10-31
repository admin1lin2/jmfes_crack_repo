package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.C0147a;
import androidx.appcompat.view.menu.AbstractC0163b;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.C0173l;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.view.menu.InterfaceC0177p;
import androidx.appcompat.view.menu.SubMenuC0179r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.AbstractC0662b;
import java.util.ArrayList;
import p014c.C1358a;
import p014c.C1364g;

/* loaded from: classes.dex */
class ActionMenuPresenter extends AbstractC0163b implements AbstractC0662b.a {

    /* renamed from: A */
    private int f915A;

    /* renamed from: B */
    private final SparseBooleanArray f916B;

    /* renamed from: C */
    C0192e f917C;

    /* renamed from: D */
    C0188a f918D;

    /* renamed from: E */
    RunnableC0190c f919E;

    /* renamed from: F */
    private C0189b f920F;

    /* renamed from: G */
    final C0193f f921G;

    /* renamed from: H */
    int f922H;

    /* renamed from: o */
    C0191d f923o;

    /* renamed from: p */
    private Drawable f924p;

    /* renamed from: q */
    private boolean f925q;

    /* renamed from: r */
    private boolean f926r;

    /* renamed from: s */
    private boolean f927s;

    /* renamed from: t */
    private int f928t;

    /* renamed from: u */
    private int f929u;

    /* renamed from: v */
    private int f930v;

    /* renamed from: w */
    private boolean f931w;

    /* renamed from: x */
    private boolean f932x;

    /* renamed from: y */
    private boolean f933y;

    /* renamed from: z */
    private boolean f934z;

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0187a();

        /* renamed from: c */
        public int f935c;

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$SavedState$a */
        class C0187a implements Parcelable.Creator<SavedState> {
            C0187a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f935c = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f935c);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    private class C0188a extends C0173l {
        public C0188a(Context context, SubMenuC0179r subMenuC0179r, View view) {
            super(context, subMenuC0179r, view, false, C1358a.actionOverflowMenuStyle);
            if (!((C0170i) subMenuC0179r.getItem()).m761l()) {
                View view2 = ActionMenuPresenter.this.f923o;
                m797f(view2 == null ? (View) ((AbstractC0163b) ActionMenuPresenter.this).f681m : view2);
            }
            m801j(ActionMenuPresenter.this.f921G);
        }

        @Override // androidx.appcompat.view.menu.C0173l
        /* renamed from: e */
        protected void mo796e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f918D = null;
            actionMenuPresenter.f922H = 0;
            super.mo796e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    private class C0189b extends ActionMenuItemView.AbstractC0161b {
        C0189b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0161b
        /* renamed from: a */
        public InterfaceC0177p mo618a() {
            C0188a c0188a = ActionMenuPresenter.this.f918D;
            if (c0188a != null) {
                return c0188a.m794c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    private class RunnableC0190c implements Runnable {

        /* renamed from: c */
        private C0192e f938c;

        public RunnableC0190c(C0192e c0192e) {
            this.f938c = c0192e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC0163b) ActionMenuPresenter.this).f675g != null) {
                ((AbstractC0163b) ActionMenuPresenter.this).f675g.m727d();
            }
            View view = (View) ((AbstractC0163b) ActionMenuPresenter.this).f681m;
            if (view != null && view.getWindowToken() != null && this.f938c.m803m()) {
                ActionMenuPresenter.this.f917C = this.f938c;
            }
            ActionMenuPresenter.this.f919E = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    private class C0191d extends AppCompatImageView implements ActionMenuView.InterfaceC0194a {

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d$a */
        class a extends AbstractViewOnTouchListenerC0343u1 {

            /* renamed from: n */
            final /* synthetic */ ActionMenuPresenter f941n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f941n = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
            /* renamed from: b */
            public InterfaceC0177p mo616b() {
                C0192e c0192e = ActionMenuPresenter.this.f917C;
                if (c0192e == null) {
                    return null;
                }
                return c0192e.m794c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
            /* renamed from: c */
            public boolean mo617c() {
                ActionMenuPresenter.this.m863N();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0343u1
            /* renamed from: d */
            public boolean mo867d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f919E != null) {
                    return false;
                }
                actionMenuPresenter.m854E();
                return true;
            }
        }

        public C0191d(Context context) {
            super(context, null, C1358a.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C0328q2.m1423a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0194a
        /* renamed from: a */
        public boolean mo611a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0194a
        /* renamed from: b */
        public boolean mo612b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m863N();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i6, int i7, int i8, int i9) {
            boolean frame = super.setFrame(i6, i7, i8, i9);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C0537a.m3108l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    private class C0192e extends C0173l {
        public C0192e(Context context, C0168g c0168g, View view, boolean z5) {
            super(context, c0168g, view, z5, C1358a.actionOverflowMenuStyle);
            m799h(8388613);
            m801j(ActionMenuPresenter.this.f921G);
        }

        @Override // androidx.appcompat.view.menu.C0173l
        /* renamed from: e */
        protected void mo796e() {
            if (((AbstractC0163b) ActionMenuPresenter.this).f675g != null) {
                ((AbstractC0163b) ActionMenuPresenter.this).f675g.close();
            }
            ActionMenuPresenter.this.f917C = null;
            super.mo796e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$f */
    private class C0193f implements InterfaceC0174m.a {
        C0193f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: b */
        public void mo423b(C0168g c0168g, boolean z5) {
            if (c0168g instanceof SubMenuC0179r) {
                c0168g.mo702F().m729e(false);
            }
            InterfaceC0174m.a m643p = ActionMenuPresenter.this.m643p();
            if (m643p != null) {
                m643p.mo423b(c0168g, z5);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0174m.a
        /* renamed from: c */
        public boolean mo424c(C0168g c0168g) {
            if (c0168g == ((AbstractC0163b) ActionMenuPresenter.this).f675g) {
                return false;
            }
            ActionMenuPresenter.this.f922H = ((SubMenuC0179r) c0168g).getItem().getItemId();
            InterfaceC0174m.a m643p = ActionMenuPresenter.this.m643p();
            if (m643p != null) {
                return m643p.mo424c(c0168g);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, C1364g.abc_action_menu_layout, C1364g.abc_action_menu_item_layout);
        this.f916B = new SparseBooleanArray();
        this.f921G = new C0193f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    private View m845C(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f681m;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof InterfaceC0175n.a) && ((InterfaceC0175n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: B */
    public boolean m852B() {
        return m854E() | m855F();
    }

    /* renamed from: D */
    public Drawable m853D() {
        C0191d c0191d = this.f923o;
        if (c0191d != null) {
            return c0191d.getDrawable();
        }
        if (this.f925q) {
            return this.f924p;
        }
        return null;
    }

    /* renamed from: E */
    public boolean m854E() {
        Object obj;
        RunnableC0190c runnableC0190c = this.f919E;
        if (runnableC0190c != null && (obj = this.f681m) != null) {
            ((View) obj).removeCallbacks(runnableC0190c);
            this.f919E = null;
            return true;
        }
        C0192e c0192e = this.f917C;
        if (c0192e == null) {
            return false;
        }
        c0192e.m793b();
        return true;
    }

    /* renamed from: F */
    public boolean m855F() {
        C0188a c0188a = this.f918D;
        if (c0188a == null) {
            return false;
        }
        c0188a.m793b();
        return true;
    }

    /* renamed from: G */
    public boolean m856G() {
        return this.f919E != null || m857H();
    }

    /* renamed from: H */
    public boolean m857H() {
        C0192e c0192e = this.f917C;
        return c0192e != null && c0192e.m795d();
    }

    /* renamed from: I */
    public void m858I(Configuration configuration) {
        if (!this.f931w) {
            this.f930v = C0147a.m559b(this.f674f).m562d();
        }
        C0168g c0168g = this.f675g;
        if (c0168g != null) {
            c0168g.mo709M(true);
        }
    }

    /* renamed from: J */
    public void m859J(boolean z5) {
        this.f934z = z5;
    }

    /* renamed from: K */
    public void m860K(ActionMenuView actionMenuView) {
        this.f681m = actionMenuView;
        actionMenuView.mo620b(this.f675g);
    }

    /* renamed from: L */
    public void m861L(Drawable drawable) {
        C0191d c0191d = this.f923o;
        if (c0191d != null) {
            c0191d.setImageDrawable(drawable);
        } else {
            this.f925q = true;
            this.f924p = drawable;
        }
    }

    /* renamed from: M */
    public void m862M(boolean z5) {
        this.f926r = z5;
        this.f927s = true;
    }

    /* renamed from: N */
    public boolean m863N() {
        C0168g c0168g;
        if (!this.f926r || m857H() || (c0168g = this.f675g) == null || this.f681m == null || this.f919E != null || c0168g.m699B().isEmpty()) {
            return false;
        }
        RunnableC0190c runnableC0190c = new RunnableC0190c(new C0192e(this.f674f, this.f675g, this.f923o, true));
        this.f919E = runnableC0190c;
        ((View) this.f681m).post(runnableC0190c);
        return true;
    }

    @Override // androidx.core.view.AbstractC0662b.a
    /* renamed from: a */
    public void mo864a(boolean z5) {
        if (z5) {
            super.mo635f(null);
            return;
        }
        C0168g c0168g = this.f675g;
        if (c0168g != null) {
            c0168g.m729e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b, androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        m852B();
        super.mo632b(c0168g, z5);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b, androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    public void mo634d(Context context, C0168g c0168g) {
        super.mo634d(context, c0168g);
        Resources resources = context.getResources();
        C0147a m559b = C0147a.m559b(context);
        if (!this.f927s) {
            this.f926r = m559b.m566h();
        }
        if (!this.f933y) {
            this.f928t = m559b.m561c();
        }
        if (!this.f931w) {
            this.f930v = m559b.m562d();
        }
        int i6 = this.f928t;
        if (this.f926r) {
            if (this.f923o == null) {
                C0191d c0191d = new C0191d(this.f673c);
                this.f923o = c0191d;
                if (this.f925q) {
                    c0191d.setImageDrawable(this.f924p);
                    this.f924p = null;
                    this.f925q = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f923o.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i6 -= this.f923o.getMeasuredWidth();
        } else {
            this.f923o = null;
        }
        this.f929u = i6;
        this.f915A = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
        int i6;
        MenuItem findItem;
        if ((parcelable instanceof SavedState) && (i6 = ((SavedState) parcelable).f935c) > 0 && (findItem = this.f675g.findItem(i6)) != null) {
            mo635f((SubMenuC0179r) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b, androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        boolean z5 = false;
        if (!subMenuC0179r.hasVisibleItems()) {
            return false;
        }
        SubMenuC0179r subMenuC0179r2 = subMenuC0179r;
        while (subMenuC0179r2.m807i0() != this.f675g) {
            subMenuC0179r2 = (SubMenuC0179r) subMenuC0179r2.m807i0();
        }
        View m845C = m845C(subMenuC0179r2.getItem());
        if (m845C == null) {
            return false;
        }
        this.f922H = subMenuC0179r.getItem().getItemId();
        int size = subMenuC0179r.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            MenuItem item = subMenuC0179r.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                z5 = true;
                break;
            }
            i6++;
        }
        C0188a c0188a = new C0188a(this.f674f, subMenuC0179r, m845C);
        this.f918D = c0188a;
        c0188a.m798g(z5);
        this.f918D.m802k();
        super.mo635f(subMenuC0179r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b, androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        super.mo636g(z5);
        ((View) this.f681m).requestLayout();
        C0168g c0168g = this.f675g;
        boolean z6 = false;
        if (c0168g != null) {
            ArrayList<C0170i> m742u = c0168g.m742u();
            int size = m742u.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0662b mo628b = m742u.get(i6).mo628b();
                if (mo628b != null) {
                    mo628b.m3546i(this);
                }
            }
        }
        C0168g c0168g2 = this.f675g;
        ArrayList<C0170i> m699B = c0168g2 != null ? c0168g2.m699B() : null;
        if (this.f926r && m699B != null) {
            int size2 = m699B.size();
            if (size2 == 1) {
                z6 = !m699B.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z6 = true;
            }
        }
        C0191d c0191d = this.f923o;
        if (z6) {
            if (c0191d == null) {
                this.f923o = new C0191d(this.f673c);
            }
            ViewGroup viewGroup = (ViewGroup) this.f923o.getParent();
            if (viewGroup != this.f681m) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f923o);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f681m;
                actionMenuView.addView(this.f923o, actionMenuView.m873D());
            }
        } else if (c0191d != null) {
            Object parent = c0191d.getParent();
            Object obj = this.f681m;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f923o);
            }
        }
        ((ActionMenuView) this.f681m).setOverflowReserved(this.f926r);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b
    /* renamed from: h */
    public void mo637h(C0170i c0170i, InterfaceC0175n.a aVar) {
        aVar.mo614d(c0170i, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f681m);
        if (this.f920F == null) {
            this.f920F = new C0189b();
        }
        actionMenuItemView.setPopupCallback(this.f920F);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: i */
    public boolean mo664i() {
        ArrayList<C0170i> arrayList;
        int i6;
        int i7;
        int i8;
        int i9;
        ActionMenuPresenter actionMenuPresenter = this;
        C0168g c0168g = actionMenuPresenter.f675g;
        View view = null;
        int i10 = 0;
        if (c0168g != null) {
            arrayList = c0168g.m703G();
            i6 = arrayList.size();
        } else {
            arrayList = null;
            i6 = 0;
        }
        int i11 = actionMenuPresenter.f930v;
        int i12 = actionMenuPresenter.f929u;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f681m;
        boolean z5 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i6; i15++) {
            C0170i c0170i = arrayList.get(i15);
            if (c0170i.m764o()) {
                i13++;
            } else if (c0170i.m763n()) {
                i14++;
            } else {
                z5 = true;
            }
            if (actionMenuPresenter.f934z && c0170i.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (actionMenuPresenter.f926r && (z5 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f916B;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f932x) {
            int i17 = actionMenuPresenter.f915A;
            i8 = i12 / i17;
            i7 = i17 + ((i12 % i17) / i8);
        } else {
            i7 = 0;
            i8 = 0;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < i6) {
            C0170i c0170i2 = arrayList.get(i18);
            if (c0170i2.m764o()) {
                View mo644q = actionMenuPresenter.mo644q(c0170i2, view, viewGroup);
                if (actionMenuPresenter.f932x) {
                    i8 -= ActionMenuView.m868J(mo644q, i7, i8, makeMeasureSpec, i10);
                } else {
                    mo644q.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = mo644q.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = c0170i2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0170i2.m770u(true);
                i9 = i6;
            } else if (c0170i2.m763n()) {
                int groupId2 = c0170i2.getGroupId();
                boolean z6 = sparseBooleanArray.get(groupId2);
                boolean z7 = (i16 > 0 || z6) && i12 > 0 && (!actionMenuPresenter.f932x || i8 > 0);
                boolean z8 = z7;
                i9 = i6;
                if (z7) {
                    View mo644q2 = actionMenuPresenter.mo644q(c0170i2, null, viewGroup);
                    if (actionMenuPresenter.f932x) {
                        int m868J = ActionMenuView.m868J(mo644q2, i7, i8, makeMeasureSpec, 0);
                        i8 -= m868J;
                        if (m868J == 0) {
                            z8 = false;
                        }
                    } else {
                        mo644q2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z9 = z8;
                    int measuredWidth2 = mo644q2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z7 = z9 & (!actionMenuPresenter.f932x ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z6) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        C0170i c0170i3 = arrayList.get(i20);
                        if (c0170i3.getGroupId() == groupId2) {
                            if (c0170i3.m761l()) {
                                i16++;
                            }
                            c0170i3.m770u(false);
                        }
                    }
                }
                if (z7) {
                    i16--;
                }
                c0170i2.m770u(z7);
            } else {
                i9 = i6;
                c0170i2.m770u(false);
                i18++;
                view = null;
                actionMenuPresenter = this;
                i6 = i9;
                i10 = 0;
            }
            i18++;
            view = null;
            actionMenuPresenter = this;
            i6 = i9;
            i10 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: j */
    public Parcelable mo665j() {
        SavedState savedState = new SavedState();
        savedState.f935c = this.f922H;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b
    /* renamed from: o */
    public boolean mo642o(ViewGroup viewGroup, int i6) {
        if (viewGroup.getChildAt(i6) == this.f923o) {
            return false;
        }
        return super.mo642o(viewGroup, i6);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b
    /* renamed from: q */
    public View mo644q(C0170i c0170i, View view, ViewGroup viewGroup) {
        View actionView = c0170i.getActionView();
        if (actionView == null || c0170i.m759j()) {
            actionView = super.mo644q(c0170i, view, viewGroup);
        }
        actionView.setVisibility(c0170i.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b
    /* renamed from: r */
    public InterfaceC0175n mo645r(ViewGroup viewGroup) {
        InterfaceC0175n interfaceC0175n = this.f681m;
        InterfaceC0175n mo645r = super.mo645r(viewGroup);
        if (interfaceC0175n != mo645r) {
            ((ActionMenuView) mo645r).setPresenter(this);
        }
        return mo645r;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0163b
    /* renamed from: t */
    public boolean mo647t(int i6, C0170i c0170i) {
        return c0170i.m761l();
    }
}
