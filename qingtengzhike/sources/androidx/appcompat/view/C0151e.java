package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.AbstractC0148b;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* renamed from: androidx.appcompat.view.e */
/* loaded from: classes.dex */
public class C0151e extends AbstractC0148b implements C0168g.a {

    /* renamed from: g */
    private Context f557g;

    /* renamed from: h */
    private ActionBarContextView f558h;

    /* renamed from: i */
    private AbstractC0148b.a f559i;

    /* renamed from: j */
    private WeakReference<View> f560j;

    /* renamed from: k */
    private boolean f561k;

    /* renamed from: l */
    private boolean f562l;

    /* renamed from: m */
    private C0168g f563m;

    public C0151e(Context context, ActionBarContextView actionBarContextView, AbstractC0148b.a aVar, boolean z5) {
        this.f557g = context;
        this.f558h = actionBarContextView;
        this.f559i = aVar;
        C0168g m718W = new C0168g(actionBarContextView.getContext()).m718W(1);
        this.f563m = m718W;
        m718W.mo717V(this);
        this.f562l = z5;
    }

    @Override // androidx.appcompat.view.menu.C0168g.a
    /* renamed from: a */
    public boolean mo376a(C0168g c0168g, MenuItem menuItem) {
        return this.f559i.mo427c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0168g.a
    /* renamed from: b */
    public void mo377b(C0168g c0168g) {
        mo550k();
        this.f558h.m817l();
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: c */
    public void mo544c() {
        if (this.f561k) {
            return;
        }
        this.f561k = true;
        this.f559i.mo426b(this);
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: d */
    public View mo545d() {
        WeakReference<View> weakReference = this.f560j;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: e */
    public Menu mo546e() {
        return this.f563m;
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: f */
    public MenuInflater mo547f() {
        return new C0153g(this.f558h.getContext());
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: g */
    public CharSequence mo548g() {
        return this.f558h.getSubtitle();
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: i */
    public CharSequence mo549i() {
        return this.f558h.getTitle();
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: k */
    public void mo550k() {
        this.f559i.mo425a(this, this.f563m);
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: l */
    public boolean mo551l() {
        return this.f558h.m815j();
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: m */
    public void mo552m(View view) {
        this.f558h.setCustomView(view);
        this.f560j = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: n */
    public void mo553n(int i6) {
        mo554o(this.f557g.getString(i6));
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: o */
    public void mo554o(CharSequence charSequence) {
        this.f558h.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: q */
    public void mo555q(int i6) {
        mo556r(this.f557g.getString(i6));
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: r */
    public void mo556r(CharSequence charSequence) {
        this.f558h.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.AbstractC0148b
    /* renamed from: s */
    public void mo557s(boolean z5) {
        super.mo557s(z5);
        this.f558h.setTitleOptional(z5);
    }
}
