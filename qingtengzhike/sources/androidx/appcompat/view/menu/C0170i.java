package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.AbstractC0662b;
import p014c.C1365h;
import p022d.C2348a;
import p137u.InterfaceMenuItemC3370b;

/* renamed from: androidx.appcompat.view.menu.i */
/* loaded from: classes.dex */
public final class C0170i implements InterfaceMenuItemC3370b {

    /* renamed from: A */
    private View f772A;

    /* renamed from: B */
    private AbstractC0662b f773B;

    /* renamed from: C */
    private MenuItem.OnActionExpandListener f774C;

    /* renamed from: E */
    private ContextMenu.ContextMenuInfo f776E;

    /* renamed from: a */
    private final int f777a;

    /* renamed from: b */
    private final int f778b;

    /* renamed from: c */
    private final int f779c;

    /* renamed from: d */
    private final int f780d;

    /* renamed from: e */
    private CharSequence f781e;

    /* renamed from: f */
    private CharSequence f782f;

    /* renamed from: g */
    private Intent f783g;

    /* renamed from: h */
    private char f784h;

    /* renamed from: j */
    private char f786j;

    /* renamed from: l */
    private Drawable f788l;

    /* renamed from: n */
    C0168g f790n;

    /* renamed from: o */
    private SubMenuC0179r f791o;

    /* renamed from: p */
    private Runnable f792p;

    /* renamed from: q */
    private MenuItem.OnMenuItemClickListener f793q;

    /* renamed from: r */
    private CharSequence f794r;

    /* renamed from: s */
    private CharSequence f795s;

    /* renamed from: z */
    private int f802z;

    /* renamed from: i */
    private int f785i = 4096;

    /* renamed from: k */
    private int f787k = 4096;

    /* renamed from: m */
    private int f789m = 0;

    /* renamed from: t */
    private ColorStateList f796t = null;

    /* renamed from: u */
    private PorterDuff.Mode f797u = null;

    /* renamed from: v */
    private boolean f798v = false;

    /* renamed from: w */
    private boolean f799w = false;

    /* renamed from: x */
    private boolean f800x = false;

    /* renamed from: y */
    private int f801y = 16;

    /* renamed from: D */
    private boolean f775D = false;

    /* renamed from: androidx.appcompat.view.menu.i$a */
    class a implements AbstractC0662b.b {
        a() {
        }

        @Override // androidx.core.view.AbstractC0662b.b
        public void onActionProviderVisibilityChanged(boolean z5) {
            C0170i c0170i = C0170i.this;
            c0170i.f790n.m708L(c0170i);
        }
    }

    C0170i(C0168g c0168g, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f790n = c0168g;
        this.f777a = i7;
        this.f778b = i6;
        this.f779c = i8;
        this.f780d = i9;
        this.f781e = charSequence;
        this.f802z = i10;
    }

    /* renamed from: d */
    private static void m750d(StringBuilder sb, int i6, int i7, String str) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    /* renamed from: e */
    private Drawable m751e(Drawable drawable) {
        if (drawable != null && this.f800x && (this.f798v || this.f799w)) {
            drawable = C0537a.m3114r(drawable).mutate();
            if (this.f798v) {
                C0537a.m3111o(drawable, this.f796t);
            }
            if (this.f799w) {
                C0537a.m3112p(drawable, this.f797u);
            }
            this.f800x = false;
        }
        return drawable;
    }

    /* renamed from: A */
    boolean m752A() {
        return this.f790n.mo706J() && m756g() != 0;
    }

    /* renamed from: B */
    public boolean m753B() {
        return (this.f802z & 4) == 4;
    }

    @Override // p137u.InterfaceMenuItemC3370b
    /* renamed from: a */
    public InterfaceMenuItemC3370b mo627a(AbstractC0662b abstractC0662b) {
        AbstractC0662b abstractC0662b2 = this.f773B;
        if (abstractC0662b2 != null) {
            abstractC0662b2.m3545h();
        }
        this.f772A = null;
        this.f773B = abstractC0662b;
        this.f790n.mo709M(true);
        AbstractC0662b abstractC0662b3 = this.f773B;
        if (abstractC0662b3 != null) {
            abstractC0662b3.mo784j(new a());
        }
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b
    /* renamed from: b */
    public AbstractC0662b mo628b() {
        return this.f773B;
    }

    /* renamed from: c */
    public void m754c() {
        this.f790n.m707K(this);
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f802z & 8) == 0) {
            return false;
        }
        if (this.f772A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f774C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f790n.mo731f(this);
        }
        return false;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m759j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f774C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f790n.mo735m(this);
        }
        return false;
    }

    /* renamed from: f */
    public int m755f() {
        return this.f780d;
    }

    /* renamed from: g */
    char m756g() {
        return this.f790n.mo705I() ? this.f786j : this.f784h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public View getActionView() {
        View view = this.f772A;
        if (view != null) {
            return view;
        }
        AbstractC0662b abstractC0662b = this.f773B;
        if (abstractC0662b == null) {
            return null;
        }
        View mo782d = abstractC0662b.mo782d(this);
        this.f772A = mo782d;
        return mo782d;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f787k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f786j;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f794r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f778b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f788l;
        if (drawable != null) {
            return m751e(drawable);
        }
        if (this.f789m == 0) {
            return null;
        }
        Drawable m12578b = C2348a.m12578b(this.f790n.m744w(), this.f789m);
        this.f789m = 0;
        this.f788l = m12578b;
        return m751e(m12578b);
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f796t;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f797u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f783g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f777a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f776E;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f785i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f784h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f779c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f791o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f781e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f782f;
        return charSequence != null ? charSequence : this.f781e;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f795s;
    }

    /* renamed from: h */
    String m757h() {
        int i6;
        char m756g = m756g();
        if (m756g == 0) {
            return "";
        }
        Resources resources = this.f790n.m744w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f790n.m744w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(C1365h.abc_prepend_shortcut_label));
        }
        int i7 = this.f790n.mo705I() ? this.f787k : this.f785i;
        m750d(sb, i7, 65536, resources.getString(C1365h.abc_menu_meta_shortcut_label));
        m750d(sb, i7, 4096, resources.getString(C1365h.abc_menu_ctrl_shortcut_label));
        m750d(sb, i7, 2, resources.getString(C1365h.abc_menu_alt_shortcut_label));
        m750d(sb, i7, 1, resources.getString(C1365h.abc_menu_shift_shortcut_label));
        m750d(sb, i7, 4, resources.getString(C1365h.abc_menu_sym_shortcut_label));
        m750d(sb, i7, 8, resources.getString(C1365h.abc_menu_function_shortcut_label));
        if (m756g == '\b') {
            i6 = C1365h.abc_menu_delete_shortcut_label;
        } else if (m756g == '\n') {
            i6 = C1365h.abc_menu_enter_shortcut_label;
        } else {
            if (m756g != ' ') {
                sb.append(m756g);
                return sb.toString();
            }
            i6 = C1365h.abc_menu_space_shortcut_label;
        }
        sb.append(resources.getString(i6));
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f791o != null;
    }

    /* renamed from: i */
    CharSequence m758i(InterfaceC0175n.a aVar) {
        return (aVar == null || !aVar.mo613c()) ? getTitle() : getTitleCondensed();
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f775D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f801y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f801y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f801y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0662b abstractC0662b = this.f773B;
        return (abstractC0662b == null || !abstractC0662b.mo783g()) ? (this.f801y & 8) == 0 : (this.f801y & 8) == 0 && this.f773B.mo781b();
    }

    /* renamed from: j */
    public boolean m759j() {
        AbstractC0662b abstractC0662b;
        if ((this.f802z & 8) == 0) {
            return false;
        }
        if (this.f772A == null && (abstractC0662b = this.f773B) != null) {
            this.f772A = abstractC0662b.mo782d(this);
        }
        return this.f772A != null;
    }

    /* renamed from: k */
    public boolean m760k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f793q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0168g c0168g = this.f790n;
        if (c0168g.mo733h(c0168g, this)) {
            return true;
        }
        Runnable runnable = this.f792p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f783g != null) {
            try {
                this.f790n.m744w().startActivity(this.f783g);
                return true;
            } catch (ActivityNotFoundException e6) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e6);
            }
        }
        AbstractC0662b abstractC0662b = this.f773B;
        return abstractC0662b != null && abstractC0662b.mo779e();
    }

    /* renamed from: l */
    public boolean m761l() {
        return (this.f801y & 32) == 32;
    }

    /* renamed from: m */
    public boolean m762m() {
        return (this.f801y & 4) != 0;
    }

    /* renamed from: n */
    public boolean m763n() {
        return (this.f802z & 1) == 1;
    }

    /* renamed from: o */
    public boolean m764o() {
        return (this.f802z & 2) == 2;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setActionView(int i6) {
        Context m744w = this.f790n.m744w();
        setActionView(LayoutInflater.from(m744w).inflate(i6, (ViewGroup) new LinearLayout(m744w), false));
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setActionView(View view) {
        int i6;
        this.f772A = view;
        this.f773B = null;
        if (view != null && view.getId() == -1 && (i6 = this.f777a) > 0) {
            view.setId(i6);
        }
        this.f790n.m707K(this);
        return this;
    }

    /* renamed from: r */
    public void m767r(boolean z5) {
        this.f775D = z5;
        this.f790n.mo709M(false);
    }

    /* renamed from: s */
    void m768s(boolean z5) {
        int i6 = this.f801y;
        int i7 = (z5 ? 2 : 0) | (i6 & (-3));
        this.f801y = i7;
        if (i6 != i7) {
            this.f790n.mo709M(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        if (this.f786j == c6) {
            return this;
        }
        this.f786j = Character.toLowerCase(c6);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        if (this.f786j == c6 && this.f787k == i6) {
            return this;
        }
        this.f786j = Character.toLowerCase(c6);
        this.f787k = KeyEvent.normalizeMetaState(i6);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        int i6 = this.f801y;
        int i7 = (z5 ? 1 : 0) | (i6 & (-2));
        this.f801y = i7;
        if (i6 != i7) {
            this.f790n.mo709M(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        if ((this.f801y & 4) != 0) {
            this.f790n.m719X(this);
        } else {
            m768s(z5);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC3370b setContentDescription(CharSequence charSequence) {
        this.f794r = charSequence;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f801y = z5 ? this.f801y | 16 : this.f801y & (-17);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f788l = null;
        this.f789m = i6;
        this.f800x = true;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f789m = 0;
        this.f788l = drawable;
        this.f800x = true;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f796t = colorStateList;
        this.f798v = true;
        this.f800x = true;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f797u = mode;
        this.f799w = true;
        this.f800x = true;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f783g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        if (this.f784h == c6) {
            return this;
        }
        this.f784h = c6;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        if (this.f784h == c6 && this.f785i == i6) {
            return this;
        }
        this.f784h = c6;
        this.f785i = KeyEvent.normalizeMetaState(i6);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f774C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f793q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f784h = c6;
        this.f786j = Character.toLowerCase(c7);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f784h = c6;
        this.f785i = KeyEvent.normalizeMetaState(i6);
        this.f786j = Character.toLowerCase(c7);
        this.f787k = KeyEvent.normalizeMetaState(i7);
        this.f790n.mo709M(false);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f802z = i6;
        this.f790n.m707K(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        return setTitle(this.f790n.m744w().getString(i6));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f781e = charSequence;
        this.f790n.mo709M(false);
        SubMenuC0179r subMenuC0179r = this.f791o;
        if (subMenuC0179r != null) {
            subMenuC0179r.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f782f = charSequence;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC3370b setTooltipText(CharSequence charSequence) {
        this.f795s = charSequence;
        this.f790n.mo709M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        if (m774y(z5)) {
            this.f790n.m708L(this);
        }
        return this;
    }

    /* renamed from: t */
    public void m769t(boolean z5) {
        this.f801y = (z5 ? 4 : 0) | (this.f801y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f781e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: u */
    public void m770u(boolean z5) {
        this.f801y = z5 ? this.f801y | 32 : this.f801y & (-33);
    }

    /* renamed from: v */
    void m771v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f776E = contextMenuInfo;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    /* renamed from: x */
    public void m773x(SubMenuC0179r subMenuC0179r) {
        this.f791o = subMenuC0179r;
        subMenuC0179r.setHeaderTitle(getTitle());
    }

    /* renamed from: y */
    boolean m774y(boolean z5) {
        int i6 = this.f801y;
        int i7 = (z5 ? 0 : 8) | (i6 & (-9));
        this.f801y = i7;
        return i6 != i7;
    }

    /* renamed from: z */
    public boolean m775z() {
        return this.f790n.m700C();
    }
}
