package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.C0502a;
import androidx.core.graphics.drawable.C0537a;
import androidx.core.view.AbstractC0662b;
import p137u.InterfaceMenuItemC3370b;

/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes.dex */
public class C0162a implements InterfaceMenuItemC3370b {

    /* renamed from: a */
    private final int f653a;

    /* renamed from: b */
    private final int f654b;

    /* renamed from: c */
    private final int f655c;

    /* renamed from: d */
    private CharSequence f656d;

    /* renamed from: e */
    private CharSequence f657e;

    /* renamed from: f */
    private Intent f658f;

    /* renamed from: g */
    private char f659g;

    /* renamed from: i */
    private char f661i;

    /* renamed from: k */
    private Drawable f663k;

    /* renamed from: l */
    private Context f664l;

    /* renamed from: m */
    private MenuItem.OnMenuItemClickListener f665m;

    /* renamed from: n */
    private CharSequence f666n;

    /* renamed from: o */
    private CharSequence f667o;

    /* renamed from: h */
    private int f660h = 4096;

    /* renamed from: j */
    private int f662j = 4096;

    /* renamed from: p */
    private ColorStateList f668p = null;

    /* renamed from: q */
    private PorterDuff.Mode f669q = null;

    /* renamed from: r */
    private boolean f670r = false;

    /* renamed from: s */
    private boolean f671s = false;

    /* renamed from: t */
    private int f672t = 16;

    public C0162a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f664l = context;
        this.f653a = i7;
        this.f654b = i6;
        this.f655c = i9;
        this.f656d = charSequence;
    }

    /* renamed from: c */
    private void m626c() {
        Drawable drawable = this.f663k;
        if (drawable != null) {
            if (this.f670r || this.f671s) {
                Drawable m3114r = C0537a.m3114r(drawable);
                this.f663k = m3114r;
                Drawable mutate = m3114r.mutate();
                this.f663k = mutate;
                if (this.f670r) {
                    C0537a.m3111o(mutate, this.f668p);
                }
                if (this.f671s) {
                    C0537a.m3112p(this.f663k, this.f669q);
                }
            }
        }
    }

    @Override // p137u.InterfaceMenuItemC3370b
    /* renamed from: a */
    public InterfaceMenuItemC3370b mo627a(AbstractC0662b abstractC0662b) {
        throw new UnsupportedOperationException();
    }

    @Override // p137u.InterfaceMenuItemC3370b
    /* renamed from: b */
    public AbstractC0662b mo628b() {
        return null;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC3370b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f662j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f661i;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f666n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f654b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f663k;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f668p;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f669q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f658f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f653a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f660h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f659g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f655c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f656d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f657e;
        return charSequence != null ? charSequence : this.f656d;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f667o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f672t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f672t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f672t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f672t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f661i = Character.toLowerCase(c6);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f661i = Character.toLowerCase(c6);
        this.f662j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f672t = (z5 ? 1 : 0) | (this.f672t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f672t = (z5 ? 2 : 0) | (this.f672t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC3370b setContentDescription(CharSequence charSequence) {
        this.f666n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f672t = (z5 ? 16 : 0) | (this.f672t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f663k = C0502a.m2899d(this.f664l, i6);
        m626c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f663k = drawable;
        m626c();
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f668p = colorStateList;
        this.f670r = true;
        m626c();
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f669q = mode;
        this.f671s = true;
        m626c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f658f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f659g = c6;
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f659g = c6;
        this.f660h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f665m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f659g = c6;
        this.f661i = Character.toLowerCase(c7);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f659g = c6;
        this.f660h = KeyEvent.normalizeMetaState(i6);
        this.f661i = Character.toLowerCase(c7);
        this.f662j = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // p137u.InterfaceMenuItemC3370b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f656d = this.f664l.getResources().getString(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f656d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f657e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC3370b setTooltipText(CharSequence charSequence) {
        this.f667o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        this.f672t = (this.f672t & 8) | (z5 ? 0 : 8);
        return this;
    }
}
