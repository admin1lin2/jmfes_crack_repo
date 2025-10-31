package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.InterfaceC0149c;
import androidx.core.view.AbstractC0662b;
import java.lang.reflect.Method;
import p137u.InterfaceMenuItemC3370b;

/* renamed from: androidx.appcompat.view.menu.j */
/* loaded from: classes.dex */
public class MenuItemC0171j extends AbstractC0164c implements MenuItem {

    /* renamed from: d */
    private final InterfaceMenuItemC3370b f804d;

    /* renamed from: e */
    private Method f805e;

    /* renamed from: androidx.appcompat.view.menu.j$a */
    private class a extends AbstractC0662b {

        /* renamed from: d */
        final ActionProvider f806d;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f806d = actionProvider;
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: a */
        public boolean mo777a() {
            return this.f806d.hasSubMenu();
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: c */
        public View mo778c() {
            return this.f806d.onCreateActionView();
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: e */
        public boolean mo779e() {
            return this.f806d.onPerformDefaultAction();
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: f */
        public void mo780f(SubMenu subMenu) {
            this.f806d.onPrepareSubMenu(MenuItemC0171j.this.m649d(subMenu));
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$b */
    private class b extends a implements ActionProvider.VisibilityListener {

        /* renamed from: f */
        private AbstractC0662b.b f808f;

        b(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: b */
        public boolean mo781b() {
            return this.f806d.isVisible();
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: d */
        public View mo782d(MenuItem menuItem) {
            return this.f806d.onCreateActionView(menuItem);
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: g */
        public boolean mo783g() {
            return this.f806d.overridesItemVisibility();
        }

        @Override // androidx.core.view.AbstractC0662b
        /* renamed from: j */
        public void mo784j(AbstractC0662b.b bVar) {
            this.f808f = bVar;
            this.f806d.setVisibilityListener(bVar != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z5) {
            AbstractC0662b.b bVar = this.f808f;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z5);
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$c */
    static class c extends FrameLayout implements InterfaceC0149c {

        /* renamed from: c */
        final CollapsibleActionView f810c;

        /* JADX WARN: Multi-variable type inference failed */
        c(View view) {
            super(view.getContext());
            this.f810c = (CollapsibleActionView) view;
            addView(view);
        }

        /* renamed from: a */
        View m785a() {
            return (View) this.f810c;
        }

        @Override // androidx.appcompat.view.InterfaceC0149c
        public void onActionViewCollapsed() {
            this.f810c.onActionViewCollapsed();
        }

        @Override // androidx.appcompat.view.InterfaceC0149c
        public void onActionViewExpanded() {
            this.f810c.onActionViewExpanded();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$d */
    private class d implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        private final MenuItem.OnActionExpandListener f811a;

        d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f811a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f811a.onMenuItemActionCollapse(MenuItemC0171j.this.m648c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f811a.onMenuItemActionExpand(MenuItemC0171j.this.m648c(menuItem));
        }
    }

    /* renamed from: androidx.appcompat.view.menu.j$e */
    private class e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        private final MenuItem.OnMenuItemClickListener f813a;

        e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f813a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f813a.onMenuItemClick(MenuItemC0171j.this.m648c(menuItem));
        }
    }

    public MenuItemC0171j(Context context, InterfaceMenuItemC3370b interfaceMenuItemC3370b) {
        super(context);
        if (interfaceMenuItemC3370b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f804d = interfaceMenuItemC3370b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f804d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f804d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC0662b mo628b = this.f804d.mo628b();
        if (mo628b instanceof a) {
            return ((a) mo628b).f806d;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f804d.getActionView();
        return actionView instanceof c ? ((c) actionView).m785a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f804d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f804d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f804d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f804d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f804d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f804d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f804d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f804d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f804d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f804d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f804d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f804d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f804d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m649d(this.f804d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f804d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f804d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f804d.getTooltipText();
    }

    /* renamed from: h */
    public void m776h(boolean z5) {
        try {
            if (this.f805e == null) {
                this.f805e = this.f804d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f805e.invoke(this.f804d, Boolean.valueOf(z5));
        } catch (Exception e6) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e6);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f804d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f804d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f804d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f804d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f804d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f804d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        b bVar = new b(this.f683a, actionProvider);
        InterfaceMenuItemC3370b interfaceMenuItemC3370b = this.f804d;
        if (actionProvider == null) {
            bVar = null;
        }
        interfaceMenuItemC3370b.mo627a(bVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i6) {
        this.f804d.setActionView(i6);
        View actionView = this.f804d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f804d.setActionView(new c(actionView));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new c(view);
        }
        this.f804d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f804d.setAlphabeticShortcut(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f804d.setAlphabeticShortcut(c6, i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f804d.setCheckable(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f804d.setChecked(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f804d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f804d.setEnabled(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f804d.setIcon(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f804d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f804d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f804d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f804d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f804d.setNumericShortcut(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f804d.setNumericShortcut(c6, i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f804d.setOnActionExpandListener(onActionExpandListener != null ? new d(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f804d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new e(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f804d.setShortcut(c6, c7);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f804d.setShortcut(c6, c7, i6, i7);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i6) {
        this.f804d.setShowAsAction(i6);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i6) {
        this.f804d.setShowAsActionFlags(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f804d.setTitle(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f804d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f804d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f804d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        return this.f804d.setVisible(z5);
    }
}
