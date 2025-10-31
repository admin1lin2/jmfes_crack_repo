package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p137u.InterfaceSubMenuC3371c;

/* renamed from: androidx.appcompat.view.menu.s */
/* loaded from: classes.dex */
class SubMenuC0180s extends MenuC0176o implements SubMenu {

    /* renamed from: e */
    private final InterfaceSubMenuC3371c f855e;

    SubMenuC0180s(Context context, InterfaceSubMenuC3371c interfaceSubMenuC3371c) {
        super(context, interfaceSubMenuC3371c);
        this.f855e = interfaceSubMenuC3371c;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f855e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m648c(this.f855e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        this.f855e.setHeaderIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f855e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        this.f855e.setHeaderTitle(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f855e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f855e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.f855e.setIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f855e.setIcon(drawable);
        return this;
    }
}
