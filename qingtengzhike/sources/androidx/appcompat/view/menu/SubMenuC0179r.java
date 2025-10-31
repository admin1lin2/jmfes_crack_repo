package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0168g;

/* renamed from: androidx.appcompat.view.menu.r */
/* loaded from: classes.dex */
public class SubMenuC0179r extends C0168g implements SubMenu {

    /* renamed from: B */
    private C0168g f853B;

    /* renamed from: C */
    private C0170i f854C;

    public SubMenuC0179r(Context context, C0168g c0168g, C0170i c0170i) {
        super(context);
        this.f853B = c0168g;
        this.f854C = c0170i;
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: F */
    public C0168g mo702F() {
        return this.f853B.mo702F();
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: H */
    public boolean mo704H() {
        return this.f853B.mo704H();
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: I */
    public boolean mo705I() {
        return this.f853B.mo705I();
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: J */
    public boolean mo706J() {
        return this.f853B.mo706J();
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: V */
    public void mo717V(C0168g.a aVar) {
        this.f853B.mo717V(aVar);
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: f */
    public boolean mo731f(C0170i c0170i) {
        return this.f853B.mo731f(c0170i);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f854C;
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: h */
    boolean mo733h(C0168g c0168g, MenuItem menuItem) {
        return super.mo733h(c0168g, menuItem) || this.f853B.mo733h(c0168g, menuItem);
    }

    /* renamed from: i0 */
    public Menu m807i0() {
        return this.f853B;
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: m */
    public boolean mo735m(C0170i c0170i) {
        return this.f853B.mo735m(c0170i);
    }

    @Override // androidx.appcompat.view.menu.C0168g, android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f853B.setGroupDividerEnabled(z5);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i6) {
        return (SubMenu) super.m720Y(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m721Z(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i6) {
        return (SubMenu) super.m724b0(i6);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m726c0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m728d0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i6) {
        this.f854C.setIcon(i6);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f854C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C0168g, android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f853B.setQwertyMode(z5);
    }

    @Override // androidx.appcompat.view.menu.C0168g
    /* renamed from: v */
    public String mo743v() {
        C0170i c0170i = this.f854C;
        int itemId = c0170i != null ? c0170i.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo743v() + ":" + itemId;
    }
}
