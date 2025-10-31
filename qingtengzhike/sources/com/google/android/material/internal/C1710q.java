package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import androidx.appcompat.view.menu.SubMenuC0179r;
import androidx.core.view.C0623a;
import androidx.core.view.C0664b1;
import androidx.core.view.C0708i3;
import androidx.core.view.accessibility.C0634c0;
import androidx.core.widget.C0828t;
import androidx.recyclerview.widget.C1126k;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p088m2.C2971e;
import p088m2.C2975i;

/* renamed from: com.google.android.material.internal.q */
/* loaded from: classes.dex */
public class C1710q implements InterfaceC0174m {

    /* renamed from: A */
    boolean f8083A;

    /* renamed from: C */
    private int f8085C;

    /* renamed from: D */
    private int f8086D;

    /* renamed from: E */
    int f8087E;

    /* renamed from: c */
    private NavigationMenuView f8090c;

    /* renamed from: f */
    LinearLayout f8091f;

    /* renamed from: g */
    private InterfaceC0174m.a f8092g;

    /* renamed from: h */
    C0168g f8093h;

    /* renamed from: i */
    private int f8094i;

    /* renamed from: j */
    c f8095j;

    /* renamed from: k */
    LayoutInflater f8096k;

    /* renamed from: m */
    ColorStateList f8098m;

    /* renamed from: o */
    ColorStateList f8100o;

    /* renamed from: p */
    ColorStateList f8101p;

    /* renamed from: q */
    Drawable f8102q;

    /* renamed from: r */
    RippleDrawable f8103r;

    /* renamed from: s */
    int f8104s;

    /* renamed from: t */
    int f8105t;

    /* renamed from: u */
    int f8106u;

    /* renamed from: v */
    int f8107v;

    /* renamed from: w */
    int f8108w;

    /* renamed from: x */
    int f8109x;

    /* renamed from: y */
    int f8110y;

    /* renamed from: z */
    int f8111z;

    /* renamed from: l */
    int f8097l = 0;

    /* renamed from: n */
    int f8099n = 0;

    /* renamed from: B */
    boolean f8084B = true;

    /* renamed from: F */
    private int f8088F = -1;

    /* renamed from: G */
    final View.OnClickListener f8089G = new a();

    /* renamed from: com.google.android.material.internal.q$a */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z5 = true;
            C1710q.this.m9855W(true);
            C0170i itemData = ((NavigationMenuItemView) view).getItemData();
            C1710q c1710q = C1710q.this;
            boolean m711O = c1710q.f8093h.m711O(itemData, c1710q, 0);
            if (itemData != null && itemData.isCheckable() && m711O) {
                C1710q.this.f8095j.m9883N(itemData);
            } else {
                z5 = false;
            }
            C1710q.this.m9855W(false);
            if (z5) {
                C1710q.this.mo636g(false);
            }
        }
    }

    /* renamed from: com.google.android.material.internal.q$b */
    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* renamed from: com.google.android.material.internal.q$c */
    private class c extends RecyclerView.Adapter<l> {

        /* renamed from: d */
        private final ArrayList<e> f8113d = new ArrayList<>();

        /* renamed from: e */
        private C0170i f8114e;

        /* renamed from: f */
        private boolean f8115f;

        /* renamed from: com.google.android.material.internal.q$c$a */
        class a extends C0623a {

            /* renamed from: d */
            final /* synthetic */ int f8117d;

            /* renamed from: e */
            final /* synthetic */ boolean f8118e;

            a(int i6, boolean z5) {
                this.f8117d = i6;
                this.f8118e = z5;
            }

            @Override // androidx.core.view.C0623a
            /* renamed from: g */
            public void mo3371g(View view, C0634c0 c0634c0) {
                super.mo3371g(view, c0634c0);
                c0634c0.m3460f0(C0634c0.c.m3499a(c.this.m9872C(this.f8117d), 1, 1, 1, this.f8118e, view.isSelected()));
            }
        }

        c() {
            m9874K();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: C */
        public int m9872C(int i6) {
            int i7 = i6;
            for (int i8 = 0; i8 < i6; i8++) {
                if (C1710q.this.f8095j.mo6019g(i8) == 2) {
                    i7--;
                }
            }
            return C1710q.this.f8091f.getChildCount() == 0 ? i7 - 1 : i7;
        }

        /* renamed from: D */
        private void m9873D(int i6, int i7) {
            while (i6 < i7) {
                ((g) this.f8113d.get(i6)).f8123b = true;
                i6++;
            }
        }

        /* renamed from: K */
        private void m9874K() {
            if (this.f8115f) {
                return;
            }
            this.f8115f = true;
            this.f8113d.clear();
            this.f8113d.add(new d());
            int size = C1710q.this.f8093h.m703G().size();
            int i6 = -1;
            boolean z5 = false;
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                C0170i c0170i = C1710q.this.f8093h.m703G().get(i8);
                if (c0170i.isChecked()) {
                    m9883N(c0170i);
                }
                if (c0170i.isCheckable()) {
                    c0170i.m769t(false);
                }
                if (c0170i.hasSubMenu()) {
                    SubMenu subMenu = c0170i.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i8 != 0) {
                            this.f8113d.add(new f(C1710q.this.f8087E, 0));
                        }
                        this.f8113d.add(new g(c0170i));
                        int size2 = this.f8113d.size();
                        int size3 = subMenu.size();
                        boolean z6 = false;
                        for (int i9 = 0; i9 < size3; i9++) {
                            C0170i c0170i2 = (C0170i) subMenu.getItem(i9);
                            if (c0170i2.isVisible()) {
                                if (!z6 && c0170i2.getIcon() != null) {
                                    z6 = true;
                                }
                                if (c0170i2.isCheckable()) {
                                    c0170i2.m769t(false);
                                }
                                if (c0170i.isChecked()) {
                                    m9883N(c0170i);
                                }
                                this.f8113d.add(new g(c0170i2));
                            }
                        }
                        if (z6) {
                            m9873D(size2, this.f8113d.size());
                        }
                    }
                } else {
                    int groupId = c0170i.getGroupId();
                    if (groupId != i6) {
                        i7 = this.f8113d.size();
                        z5 = c0170i.getIcon() != null;
                        if (i8 != 0) {
                            i7++;
                            ArrayList<e> arrayList = this.f8113d;
                            int i10 = C1710q.this.f8087E;
                            arrayList.add(new f(i10, i10));
                        }
                    } else if (!z5 && c0170i.getIcon() != null) {
                        m9873D(i7, this.f8113d.size());
                        z5 = true;
                    }
                    g gVar = new g(c0170i);
                    gVar.f8123b = z5;
                    this.f8113d.add(gVar);
                    i6 = groupId;
                }
            }
            this.f8115f = false;
        }

        /* renamed from: M */
        private void m9875M(View view, int i6, boolean z5) {
            C0664b1.m3638u0(view, new a(i6, z5));
        }

        /* renamed from: E */
        public Bundle m9876E() {
            Bundle bundle = new Bundle();
            C0170i c0170i = this.f8114e;
            if (c0170i != null) {
                bundle.putInt("android:menu:checked", c0170i.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f8113d.size();
            for (int i6 = 0; i6 < size; i6++) {
                e eVar = this.f8113d.get(i6);
                if (eVar instanceof g) {
                    C0170i m9888a = ((g) eVar).m9888a();
                    View actionView = m9888a != null ? m9888a.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(m9888a.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: F */
        public C0170i m9877F() {
            return this.f8114e;
        }

        /* renamed from: G */
        int m9878G() {
            int i6 = C1710q.this.f8091f.getChildCount() == 0 ? 0 : 1;
            for (int i7 = 0; i7 < C1710q.this.f8095j.mo6017e(); i7++) {
                int mo6019g = C1710q.this.f8095j.mo6019g(i7);
                if (mo6019g == 0 || mo6019g == 1) {
                    i6++;
                }
            }
            return i6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public void mo6029q(l lVar, int i6) {
            boolean z5;
            View view;
            int mo6019g = mo6019g(i6);
            if (mo6019g != 0) {
                z5 = true;
                if (mo6019g == 1) {
                    TextView textView = (TextView) lVar.f4873a;
                    textView.setText(((g) this.f8113d.get(i6)).m9888a().getTitle());
                    int i7 = C1710q.this.f8097l;
                    if (i7 != 0) {
                        C0828t.m4282o(textView, i7);
                    }
                    textView.setPadding(C1710q.this.f8110y, textView.getPaddingTop(), C1710q.this.f8111z, textView.getPaddingBottom());
                    ColorStateList colorStateList = C1710q.this.f8098m;
                    view = textView;
                    if (colorStateList != null) {
                        textView.setTextColor(colorStateList);
                        view = textView;
                    }
                } else if (mo6019g == 2) {
                    f fVar = (f) this.f8113d.get(i6);
                    lVar.f4873a.setPadding(C1710q.this.f8108w, fVar.m9887b(), C1710q.this.f8109x, fVar.m9886a());
                    return;
                } else if (mo6019g != 3) {
                    return;
                } else {
                    view = lVar.f4873a;
                }
            } else {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f4873a;
                navigationMenuItemView.setIconTintList(C1710q.this.f8101p);
                int i8 = C1710q.this.f8099n;
                if (i8 != 0) {
                    navigationMenuItemView.setTextAppearance(i8);
                }
                ColorStateList colorStateList2 = C1710q.this.f8100o;
                if (colorStateList2 != null) {
                    navigationMenuItemView.setTextColor(colorStateList2);
                }
                Drawable drawable = C1710q.this.f8102q;
                C0664b1.m3646y0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
                RippleDrawable rippleDrawable = C1710q.this.f8103r;
                if (rippleDrawable != null) {
                    navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
                }
                g gVar = (g) this.f8113d.get(i6);
                navigationMenuItemView.setNeedsEmptyIcon(gVar.f8123b);
                C1710q c1710q = C1710q.this;
                int i9 = c1710q.f8104s;
                int i10 = c1710q.f8105t;
                navigationMenuItemView.setPadding(i9, i10, i9, i10);
                navigationMenuItemView.setIconPadding(C1710q.this.f8106u);
                C1710q c1710q2 = C1710q.this;
                if (c1710q2.f8083A) {
                    navigationMenuItemView.setIconSize(c1710q2.f8107v);
                }
                navigationMenuItemView.setMaxLines(C1710q.this.f8085C);
                z5 = false;
                navigationMenuItemView.mo614d(gVar.m9888a(), 0);
                view = navigationMenuItemView;
            }
            m9875M(view, i6, z5);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public l mo6031s(ViewGroup viewGroup, int i6) {
            if (i6 == 0) {
                C1710q c1710q = C1710q.this;
                return new i(c1710q.f8096k, viewGroup, c1710q.f8089G);
            }
            if (i6 == 1) {
                return new k(C1710q.this.f8096k, viewGroup);
            }
            if (i6 == 2) {
                return new j(C1710q.this.f8096k, viewGroup);
            }
            if (i6 != 3) {
                return null;
            }
            return new b(C1710q.this.f8091f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void mo6036x(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.f4873a).m9629B();
            }
        }

        /* renamed from: L */
        public void m9882L(Bundle bundle) {
            C0170i m9888a;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            C0170i m9888a2;
            int i6 = bundle.getInt("android:menu:checked", 0);
            if (i6 != 0) {
                this.f8115f = true;
                int size = this.f8113d.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        break;
                    }
                    e eVar = this.f8113d.get(i7);
                    if ((eVar instanceof g) && (m9888a2 = ((g) eVar).m9888a()) != null && m9888a2.getItemId() == i6) {
                        m9883N(m9888a2);
                        break;
                    }
                    i7++;
                }
                this.f8115f = false;
                m9874K();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f8113d.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    e eVar2 = this.f8113d.get(i8);
                    if ((eVar2 instanceof g) && (m9888a = ((g) eVar2).m9888a()) != null && (actionView = m9888a.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(m9888a.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        /* renamed from: N */
        public void m9883N(C0170i c0170i) {
            if (this.f8114e == c0170i || !c0170i.isCheckable()) {
                return;
            }
            C0170i c0170i2 = this.f8114e;
            if (c0170i2 != null) {
                c0170i2.setChecked(false);
            }
            this.f8114e = c0170i;
            c0170i.setChecked(true);
        }

        /* renamed from: O */
        public void m9884O(boolean z5) {
            this.f8115f = z5;
        }

        /* renamed from: P */
        public void m9885P() {
            m9874K();
            m6022j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: e */
        public int mo6017e() {
            return this.f8113d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: f */
        public long mo6018f(int i6) {
            return i6;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: g */
        public int mo6019g(int i6) {
            e eVar = this.f8113d.get(i6);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).m9888a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }
    }

    /* renamed from: com.google.android.material.internal.q$d */
    private static class d implements e {
        d() {
        }
    }

    /* renamed from: com.google.android.material.internal.q$e */
    private interface e {
    }

    /* renamed from: com.google.android.material.internal.q$f */
    private static class f implements e {

        /* renamed from: a */
        private final int f8120a;

        /* renamed from: b */
        private final int f8121b;

        public f(int i6, int i7) {
            this.f8120a = i6;
            this.f8121b = i7;
        }

        /* renamed from: a */
        public int m9886a() {
            return this.f8121b;
        }

        /* renamed from: b */
        public int m9887b() {
            return this.f8120a;
        }
    }

    /* renamed from: com.google.android.material.internal.q$g */
    private static class g implements e {

        /* renamed from: a */
        private final C0170i f8122a;

        /* renamed from: b */
        boolean f8123b;

        g(C0170i c0170i) {
            this.f8122a = c0170i;
        }

        /* renamed from: a */
        public C0170i m9888a() {
            return this.f8122a;
        }
    }

    /* renamed from: com.google.android.material.internal.q$h */
    private class h extends C1126k {
        h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C1126k, androidx.core.view.C0623a
        /* renamed from: g */
        public void mo3371g(View view, C0634c0 c0634c0) {
            super.mo3371g(view, c0634c0);
            c0634c0.m3458e0(C0634c0.b.m3497a(C1710q.this.f8095j.m9878G(), 1, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$i */
    private static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C2975i.design_navigation_item, viewGroup, false));
            this.f4873a.setOnClickListener(onClickListener);
        }
    }

    /* renamed from: com.google.android.material.internal.q$j */
    private static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2975i.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$k */
    private static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2975i.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.q$l */
    private static abstract class l extends RecyclerView.AbstractC1086b0 {
        public l(View view) {
            super(view);
        }
    }

    /* renamed from: X */
    private void m9831X() {
        int i6 = (this.f8091f.getChildCount() == 0 && this.f8084B) ? this.f8086D : 0;
        NavigationMenuView navigationMenuView = this.f8090c;
        navigationMenuView.setPadding(0, i6, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: A */
    public int m9833A() {
        return this.f8110y;
    }

    /* renamed from: B */
    public View m9834B(int i6) {
        View inflate = this.f8096k.inflate(i6, (ViewGroup) this.f8091f, false);
        m9856c(inflate);
        return inflate;
    }

    /* renamed from: C */
    public void m9835C(boolean z5) {
        if (this.f8084B != z5) {
            this.f8084B = z5;
            m9831X();
        }
    }

    /* renamed from: D */
    public void m9836D(C0170i c0170i) {
        this.f8095j.m9883N(c0170i);
    }

    /* renamed from: E */
    public void m9837E(int i6) {
        this.f8109x = i6;
        mo636g(false);
    }

    /* renamed from: F */
    public void m9838F(int i6) {
        this.f8108w = i6;
        mo636g(false);
    }

    /* renamed from: G */
    public void m9839G(int i6) {
        this.f8094i = i6;
    }

    /* renamed from: H */
    public void m9840H(Drawable drawable) {
        this.f8102q = drawable;
        mo636g(false);
    }

    /* renamed from: I */
    public void m9841I(RippleDrawable rippleDrawable) {
        this.f8103r = rippleDrawable;
        mo636g(false);
    }

    /* renamed from: J */
    public void m9842J(int i6) {
        this.f8104s = i6;
        mo636g(false);
    }

    /* renamed from: K */
    public void m9843K(int i6) {
        this.f8106u = i6;
        mo636g(false);
    }

    /* renamed from: L */
    public void m9844L(int i6) {
        if (this.f8107v != i6) {
            this.f8107v = i6;
            this.f8083A = true;
            mo636g(false);
        }
    }

    /* renamed from: M */
    public void m9845M(ColorStateList colorStateList) {
        this.f8101p = colorStateList;
        mo636g(false);
    }

    /* renamed from: N */
    public void m9846N(int i6) {
        this.f8085C = i6;
        mo636g(false);
    }

    /* renamed from: O */
    public void m9847O(int i6) {
        this.f8099n = i6;
        mo636g(false);
    }

    /* renamed from: P */
    public void m9848P(ColorStateList colorStateList) {
        this.f8100o = colorStateList;
        mo636g(false);
    }

    /* renamed from: Q */
    public void m9849Q(int i6) {
        this.f8105t = i6;
        mo636g(false);
    }

    /* renamed from: R */
    public void m9850R(int i6) {
        this.f8088F = i6;
        NavigationMenuView navigationMenuView = this.f8090c;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i6);
        }
    }

    /* renamed from: S */
    public void m9851S(ColorStateList colorStateList) {
        this.f8098m = colorStateList;
        mo636g(false);
    }

    /* renamed from: T */
    public void m9852T(int i6) {
        this.f8111z = i6;
        mo636g(false);
    }

    /* renamed from: U */
    public void m9853U(int i6) {
        this.f8110y = i6;
        mo636g(false);
    }

    /* renamed from: V */
    public void m9854V(int i6) {
        this.f8097l = i6;
        mo636g(false);
    }

    /* renamed from: W */
    public void m9855W(boolean z5) {
        c cVar = this.f8095j;
        if (cVar != null) {
            cVar.m9884O(z5);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        InterfaceC0174m.a aVar = this.f8092g;
        if (aVar != null) {
            aVar.mo423b(c0168g, z5);
        }
    }

    /* renamed from: c */
    public void m9856c(View view) {
        this.f8091f.addView(view);
        NavigationMenuView navigationMenuView = this.f8090c;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    public void mo634d(Context context, C0168g c0168g) {
        this.f8096k = LayoutInflater.from(context);
        this.f8093h = c0168g;
        this.f8087E = context.getResources().getDimensionPixelOffset(C2971e.design_navigation_separator_vertical_padding);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f8090c.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f8095j.m9882L(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f8091f.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        c cVar = this.f8095j;
        if (cVar != null) {
            cVar.m9885P();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    public int getId() {
        return this.f8094i;
    }

    /* renamed from: h */
    public void m9857h(C0708i3 c0708i3) {
        int m3895l = c0708i3.m3895l();
        if (this.f8086D != m3895l) {
            this.f8086D = m3895l;
            m9831X();
        }
        NavigationMenuView navigationMenuView = this.f8090c;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c0708i3.m3892i());
        C0664b1.m3613i(this.f8091f, c0708i3);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: i */
    public boolean mo664i() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: j */
    public Parcelable mo665j() {
        Bundle bundle = new Bundle();
        if (this.f8090c != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f8090c.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f8095j;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.m9876E());
        }
        if (this.f8091f != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f8091f.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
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

    /* renamed from: n */
    public C0170i m9858n() {
        return this.f8095j.m9877F();
    }

    /* renamed from: o */
    public int m9859o() {
        return this.f8109x;
    }

    /* renamed from: p */
    public int m9860p() {
        return this.f8108w;
    }

    /* renamed from: q */
    public int m9861q() {
        return this.f8091f.getChildCount();
    }

    /* renamed from: r */
    public Drawable m9862r() {
        return this.f8102q;
    }

    /* renamed from: s */
    public int m9863s() {
        return this.f8104s;
    }

    /* renamed from: t */
    public int m9864t() {
        return this.f8106u;
    }

    /* renamed from: u */
    public int m9865u() {
        return this.f8085C;
    }

    /* renamed from: v */
    public ColorStateList m9866v() {
        return this.f8100o;
    }

    /* renamed from: w */
    public ColorStateList m9867w() {
        return this.f8101p;
    }

    /* renamed from: x */
    public int m9868x() {
        return this.f8105t;
    }

    /* renamed from: y */
    public InterfaceC0175n m9869y(ViewGroup viewGroup) {
        if (this.f8090c == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f8096k.inflate(C2975i.design_navigation_menu, viewGroup, false);
            this.f8090c = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f8090c));
            if (this.f8095j == null) {
                this.f8095j = new c();
            }
            int i6 = this.f8088F;
            if (i6 != -1) {
                this.f8090c.setOverScrollMode(i6);
            }
            this.f8091f = (LinearLayout) this.f8096k.inflate(C2975i.design_navigation_item_header, (ViewGroup) this.f8090c, false);
            this.f8090c.setAdapter(this.f8095j);
        }
        return this.f8090c;
    }

    /* renamed from: z */
    public int m9870z() {
        return this.f8111z;
    }
}
