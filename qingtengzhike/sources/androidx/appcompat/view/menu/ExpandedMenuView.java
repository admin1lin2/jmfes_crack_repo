package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.widget.C0312m2;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0168g.b, InterfaceC0175n, AdapterView.OnItemClickListener {

    /* renamed from: g */
    private static final int[] f633g = {R.attr.background, R.attr.divider};

    /* renamed from: c */
    private C0168g f634c;

    /* renamed from: f */
    private int f635f;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0312m2 m1332v = C0312m2.m1332v(context, attributeSet, f633g, i6, 0);
        if (m1332v.m1351s(0)) {
            setBackgroundDrawable(m1332v.m1339g(0));
        }
        if (m1332v.m1351s(1)) {
            setDivider(m1332v.m1339g(1));
        }
        m1332v.m1352w();
    }

    @Override // androidx.appcompat.view.menu.C0168g.b
    /* renamed from: a */
    public boolean mo619a(C0170i c0170i) {
        return this.f634c.m710N(c0170i, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0175n
    /* renamed from: b */
    public void mo620b(C0168g c0168g) {
        this.f634c = c0168g;
    }

    public int getWindowAnimations() {
        return this.f635f;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        mo619a((C0170i) getAdapter().getItem(i6));
    }
}
