package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p071k.C2613g;
import p137u.InterfaceMenuItemC3370b;
import p137u.InterfaceSubMenuC3371c;

/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
abstract class AbstractC0164c {

    /* renamed from: a */
    final Context f683a;

    /* renamed from: b */
    private C2613g<InterfaceMenuItemC3370b, MenuItem> f684b;

    /* renamed from: c */
    private C2613g<InterfaceSubMenuC3371c, SubMenu> f685c;

    AbstractC0164c(Context context) {
        this.f683a = context;
    }

    /* renamed from: c */
    final MenuItem m648c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC3370b)) {
            return menuItem;
        }
        InterfaceMenuItemC3370b interfaceMenuItemC3370b = (InterfaceMenuItemC3370b) menuItem;
        if (this.f684b == null) {
            this.f684b = new C2613g<>();
        }
        MenuItem menuItem2 = this.f684b.get(interfaceMenuItemC3370b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC0171j menuItemC0171j = new MenuItemC0171j(this.f683a, interfaceMenuItemC3370b);
        this.f684b.put(interfaceMenuItemC3370b, menuItemC0171j);
        return menuItemC0171j;
    }

    /* renamed from: d */
    final SubMenu m649d(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC3371c)) {
            return subMenu;
        }
        InterfaceSubMenuC3371c interfaceSubMenuC3371c = (InterfaceSubMenuC3371c) subMenu;
        if (this.f685c == null) {
            this.f685c = new C2613g<>();
        }
        SubMenu subMenu2 = this.f685c.get(interfaceSubMenuC3371c);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC0180s subMenuC0180s = new SubMenuC0180s(this.f683a, interfaceSubMenuC3371c);
        this.f685c.put(interfaceSubMenuC3371c, subMenuC0180s);
        return subMenuC0180s;
    }

    /* renamed from: e */
    final void m650e() {
        C2613g<InterfaceMenuItemC3370b, MenuItem> c2613g = this.f684b;
        if (c2613g != null) {
            c2613g.clear();
        }
        C2613g<InterfaceSubMenuC3371c, SubMenu> c2613g2 = this.f685c;
        if (c2613g2 != null) {
            c2613g2.clear();
        }
    }

    /* renamed from: f */
    final void m651f(int i6) {
        if (this.f684b == null) {
            return;
        }
        int i7 = 0;
        while (i7 < this.f684b.size()) {
            if (this.f684b.m13882i(i7).getGroupId() == i6) {
                this.f684b.mo13884k(i7);
                i7--;
            }
            i7++;
        }
    }

    /* renamed from: g */
    final void m652g(int i6) {
        if (this.f684b == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f684b.size(); i7++) {
            if (this.f684b.m13882i(i7).getItemId() == i6) {
                this.f684b.mo13884k(i7);
                return;
            }
        }
    }
}
