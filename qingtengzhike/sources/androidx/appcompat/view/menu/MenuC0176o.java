package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p137u.InterfaceMenuC3369a;

/* renamed from: androidx.appcompat.view.menu.o */
/* loaded from: classes.dex */
public class MenuC0176o extends AbstractC0164c implements Menu {

    /* renamed from: d */
    private final InterfaceMenuC3369a f829d;

    public MenuC0176o(Context context, InterfaceMenuC3369a interfaceMenuC3369a) {
        super(context);
        if (interfaceMenuC3369a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f829d = interfaceMenuC3369a;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return m648c(this.f829d.add(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return m648c(this.f829d.add(i6, i7, i8, i9));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return m648c(this.f829d.add(i6, i7, i8, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m648c(this.f829d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f829d.addIntentOptions(i6, i7, i8, componentName, intentArr, intent, i9, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i10 = 0; i10 < length; i10++) {
                menuItemArr[i10] = m648c(menuItemArr2[i10]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return m649d(this.f829d.addSubMenu(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return m649d(this.f829d.addSubMenu(i6, i7, i8, i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        return m649d(this.f829d.addSubMenu(i6, i7, i8, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m649d(this.f829d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m650e();
        this.f829d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f829d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        return m648c(this.f829d.findItem(i6));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return m648c(this.f829d.getItem(i6));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f829d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return this.f829d.isShortcutKey(i6, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return this.f829d.performIdentifierAction(i6, i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        return this.f829d.performShortcut(i6, keyEvent, i7);
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        m651f(i6);
        this.f829d.removeGroup(i6);
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        m652g(i6);
        this.f829d.removeItem(i6);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z5, boolean z6) {
        this.f829d.setGroupCheckable(i6, z5, z6);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z5) {
        this.f829d.setGroupEnabled(i6, z5);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z5) {
        this.f829d.setGroupVisible(i6, z5);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f829d.setQwertyMode(z5);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f829d.size();
    }
}
