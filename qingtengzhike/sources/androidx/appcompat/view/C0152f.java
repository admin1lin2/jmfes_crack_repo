package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.AbstractC0148b;
import androidx.appcompat.view.menu.MenuC0176o;
import androidx.appcompat.view.menu.MenuItemC0171j;
import java.util.ArrayList;
import p071k.C2613g;
import p137u.InterfaceMenuC3369a;
import p137u.InterfaceMenuItemC3370b;

/* renamed from: androidx.appcompat.view.f */
/* loaded from: classes.dex */
public class C0152f extends ActionMode {

    /* renamed from: a */
    final Context f564a;

    /* renamed from: b */
    final AbstractC0148b f565b;

    /* renamed from: androidx.appcompat.view.f$a */
    public static class a implements AbstractC0148b.a {

        /* renamed from: a */
        final ActionMode.Callback f566a;

        /* renamed from: b */
        final Context f567b;

        /* renamed from: c */
        final ArrayList<C0152f> f568c = new ArrayList<>();

        /* renamed from: d */
        final C2613g<Menu, Menu> f569d = new C2613g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f567b = context;
            this.f566a = callback;
        }

        /* renamed from: f */
        private Menu m577f(Menu menu) {
            Menu menu2 = this.f569d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC0176o menuC0176o = new MenuC0176o(this.f567b, (InterfaceMenuC3369a) menu);
            this.f569d.put(menu, menuC0176o);
            return menuC0176o;
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: a */
        public boolean mo425a(AbstractC0148b abstractC0148b, Menu menu) {
            return this.f566a.onPrepareActionMode(m578e(abstractC0148b), m577f(menu));
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: b */
        public void mo426b(AbstractC0148b abstractC0148b) {
            this.f566a.onDestroyActionMode(m578e(abstractC0148b));
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: c */
        public boolean mo427c(AbstractC0148b abstractC0148b, MenuItem menuItem) {
            return this.f566a.onActionItemClicked(m578e(abstractC0148b), new MenuItemC0171j(this.f567b, (InterfaceMenuItemC3370b) menuItem));
        }

        @Override // androidx.appcompat.view.AbstractC0148b.a
        /* renamed from: d */
        public boolean mo428d(AbstractC0148b abstractC0148b, Menu menu) {
            return this.f566a.onCreateActionMode(m578e(abstractC0148b), m577f(menu));
        }

        /* renamed from: e */
        public ActionMode m578e(AbstractC0148b abstractC0148b) {
            int size = this.f568c.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0152f c0152f = this.f568c.get(i6);
                if (c0152f != null && c0152f.f565b == abstractC0148b) {
                    return c0152f;
                }
            }
            C0152f c0152f2 = new C0152f(this.f567b, abstractC0148b);
            this.f568c.add(c0152f2);
            return c0152f2;
        }
    }

    public C0152f(Context context, AbstractC0148b abstractC0148b) {
        this.f564a = context;
        this.f565b = abstractC0148b;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f565b.mo544c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f565b.mo545d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC0176o(this.f564a, (InterfaceMenuC3369a) this.f565b.mo546e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f565b.mo547f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f565b.mo548g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f565b.m567h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f565b.mo549i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f565b.m568j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f565b.mo550k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f565b.mo551l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f565b.mo552m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f565b.mo553n(i6);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f565b.mo554o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f565b.m569p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f565b.mo555q(i6);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f565b.mo556r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z5) {
        this.f565b.mo557s(z5);
    }
}
