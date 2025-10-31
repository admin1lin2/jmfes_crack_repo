package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.InterfaceC0175n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public class C0167f extends BaseAdapter {

    /* renamed from: c */
    C0168g f735c;

    /* renamed from: f */
    private int f736f = -1;

    /* renamed from: g */
    private boolean f737g;

    /* renamed from: h */
    private final boolean f738h;

    /* renamed from: i */
    private final LayoutInflater f739i;

    /* renamed from: j */
    private final int f740j;

    public C0167f(C0168g c0168g, LayoutInflater layoutInflater, boolean z5, int i6) {
        this.f738h = z5;
        this.f739i = layoutInflater;
        this.f735c = c0168g;
        this.f740j = i6;
        m684a();
    }

    /* renamed from: a */
    void m684a() {
        C0170i m745x = this.f735c.m745x();
        if (m745x != null) {
            ArrayList<C0170i> m699B = this.f735c.m699B();
            int size = m699B.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (m699B.get(i6) == m745x) {
                    this.f736f = i6;
                    return;
                }
            }
        }
        this.f736f = -1;
    }

    /* renamed from: b */
    public C0168g m685b() {
        return this.f735c;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0170i getItem(int i6) {
        ArrayList<C0170i> m699B = this.f738h ? this.f735c.m699B() : this.f735c.m703G();
        int i7 = this.f736f;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return m699B.get(i6);
    }

    /* renamed from: d */
    public void m687d(boolean z5) {
        this.f737g = z5;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C0170i> m699B = this.f738h ? this.f735c.m699B() : this.f735c.m703G();
        int i6 = this.f736f;
        int size = m699B.size();
        return i6 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f739i.inflate(this.f740j, viewGroup, false);
        }
        int groupId = getItem(i6).getGroupId();
        int i7 = i6 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f735c.mo704H() && groupId != (i7 >= 0 ? getItem(i7).getGroupId() : groupId));
        InterfaceC0175n.a aVar = (InterfaceC0175n.a) view;
        if (this.f737g) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo614d(getItem(i6), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m684a();
        super.notifyDataSetChanged();
    }
}
