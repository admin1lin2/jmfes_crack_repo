package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.view.menu.k */
/* loaded from: classes.dex */
public abstract class AbstractC0172k implements InterfaceC0177p, InterfaceC0174m, AdapterView.OnItemClickListener {

    /* renamed from: c */
    private Rect f815c;

    AbstractC0172k() {
    }

    /* renamed from: A */
    protected static C0167f m786A(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0167f) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0167f) listAdapter;
    }

    /* renamed from: q */
    protected static int m787q(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i6) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < count; i9++) {
            int itemViewType = listAdapter.getItemViewType(i9);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i9, view, viewGroup);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i6) {
                return i6;
            }
            if (measuredWidth > i7) {
                i7 = measuredWidth;
            }
        }
        return i7;
    }

    /* renamed from: z */
    protected static boolean m788z(C0168g c0168g) {
        int size = c0168g.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = c0168g.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    public void mo634d(Context context, C0168g c0168g) {
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    public int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: k */
    public boolean mo638k(C0168g c0168g, C0170i c0170i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: l */
    public boolean mo639l(C0168g c0168g, C0170i c0170i) {
        return false;
    }

    /* renamed from: n */
    public abstract void mo666n(C0168g c0168g);

    /* renamed from: o */
    protected boolean mo667o() {
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m786A(listAdapter).f735c.m711O((MenuItem) listAdapter.getItem(i6), this, mo667o() ? 0 : 4);
    }

    /* renamed from: p */
    public Rect m789p() {
        return this.f815c;
    }

    /* renamed from: r */
    public abstract void mo668r(View view);

    /* renamed from: s */
    public void m790s(Rect rect) {
        this.f815c = rect;
    }

    /* renamed from: t */
    public abstract void mo669t(boolean z5);

    /* renamed from: u */
    public abstract void mo670u(int i6);

    /* renamed from: v */
    public abstract void mo671v(int i6);

    /* renamed from: w */
    public abstract void mo672w(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: x */
    public abstract void mo673x(boolean z5);

    /* renamed from: y */
    public abstract void mo674y(int i6);
}
