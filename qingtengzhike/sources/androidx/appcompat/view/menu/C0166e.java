package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import java.util.ArrayList;
import p014c.C1364g;

/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes.dex */
public class C0166e implements InterfaceC0174m, AdapterView.OnItemClickListener {

    /* renamed from: c */
    Context f723c;

    /* renamed from: f */
    LayoutInflater f724f;

    /* renamed from: g */
    C0168g f725g;

    /* renamed from: h */
    ExpandedMenuView f726h;

    /* renamed from: i */
    int f727i;

    /* renamed from: j */
    int f728j;

    /* renamed from: k */
    int f729k;

    /* renamed from: l */
    private InterfaceC0174m.a f730l;

    /* renamed from: m */
    a f731m;

    /* renamed from: n */
    private int f732n;

    /* renamed from: androidx.appcompat.view.menu.e$a */
    private class a extends BaseAdapter {

        /* renamed from: c */
        private int f733c = -1;

        public a() {
            m682a();
        }

        /* renamed from: a */
        void m682a() {
            C0170i m745x = C0166e.this.f725g.m745x();
            if (m745x != null) {
                ArrayList<C0170i> m699B = C0166e.this.f725g.m699B();
                int size = m699B.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (m699B.get(i6) == m745x) {
                        this.f733c = i6;
                        return;
                    }
                }
            }
            this.f733c = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0170i getItem(int i6) {
            ArrayList<C0170i> m699B = C0166e.this.f725g.m699B();
            int i7 = i6 + C0166e.this.f727i;
            int i8 = this.f733c;
            if (i8 >= 0 && i7 >= i8) {
                i7++;
            }
            return m699B.get(i7);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0166e.this.f725g.m699B().size() - C0166e.this.f727i;
            return this.f733c < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.Adapter
        public View getView(int i6, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0166e c0166e = C0166e.this;
                view = c0166e.f724f.inflate(c0166e.f729k, viewGroup, false);
            }
            ((InterfaceC0175n.a) view).mo614d(getItem(i6), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m682a();
            super.notifyDataSetChanged();
        }
    }

    public C0166e(int i6, int i7) {
        this.f729k = i6;
        this.f728j = i7;
    }

    public C0166e(Context context, int i6) {
        this(i6, 0);
        this.f723c = context;
        this.f724f = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public ListAdapter m678a() {
        if (this.f731m == null) {
            this.f731m = new a();
        }
        return this.f731m;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        InterfaceC0174m.a aVar = this.f730l;
        if (aVar != null) {
            aVar.mo423b(c0168g, z5);
        }
    }

    /* renamed from: c */
    public InterfaceC0175n m679c(ViewGroup viewGroup) {
        if (this.f726h == null) {
            this.f726h = (ExpandedMenuView) this.f724f.inflate(C1364g.abc_expanded_menu_layout, viewGroup, false);
            if (this.f731m == null) {
                this.f731m = new a();
            }
            this.f726h.setAdapter((ListAdapter) this.f731m);
            this.f726h.setOnItemClickListener(this);
        }
        return this.f726h;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo634d(android.content.Context r3, androidx.appcompat.view.menu.C0168g r4) {
        /*
            r2 = this;
            int r0 = r2.f728j
            if (r0 == 0) goto L14
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = r2.f728j
            r0.<init>(r3, r1)
            r2.f723c = r0
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
        L11:
            r2.f724f = r3
            goto L23
        L14:
            android.content.Context r0 = r2.f723c
            if (r0 == 0) goto L23
            r2.f723c = r3
            android.view.LayoutInflater r0 = r2.f724f
            if (r0 != 0) goto L23
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            goto L11
        L23:
            r2.f725g = r4
            androidx.appcompat.view.menu.e$a r3 = r2.f731m
            if (r3 == 0) goto L2c
            r3.notifyDataSetChanged()
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C0166e.mo634d(android.content.Context, androidx.appcompat.view.menu.g):void");
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
        m680h((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        if (!subMenuC0179r.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC0169h(subMenuC0179r).m749d(null);
        InterfaceC0174m.a aVar = this.f730l;
        if (aVar == null) {
            return true;
        }
        aVar.mo424c(subMenuC0179r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        a aVar = this.f731m;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    public int getId() {
        return this.f732n;
    }

    /* renamed from: h */
    public void m680h(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f726h.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: i */
    public boolean mo664i() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: j */
    public Parcelable mo665j() {
        if (this.f726h == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m681n(bundle);
        return bundle;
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

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: m */
    public void mo640m(InterfaceC0174m.a aVar) {
        this.f730l = aVar;
    }

    /* renamed from: n */
    public void m681n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f726h;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i6, long j6) {
        this.f725g.m711O(this.f731m.getItem(i6), this, 0);
    }
}
