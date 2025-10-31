package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.InterfaceC0175n;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes.dex */
public abstract class AbstractC0163b implements InterfaceC0174m {

    /* renamed from: c */
    protected Context f673c;

    /* renamed from: f */
    protected Context f674f;

    /* renamed from: g */
    protected C0168g f675g;

    /* renamed from: h */
    protected LayoutInflater f676h;

    /* renamed from: i */
    protected LayoutInflater f677i;

    /* renamed from: j */
    private InterfaceC0174m.a f678j;

    /* renamed from: k */
    private int f679k;

    /* renamed from: l */
    private int f680l;

    /* renamed from: m */
    protected InterfaceC0175n f681m;

    /* renamed from: n */
    private int f682n;

    public AbstractC0163b(Context context, int i6, int i7) {
        this.f673c = context;
        this.f676h = LayoutInflater.from(context);
        this.f679k = i6;
        this.f680l = i7;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
        InterfaceC0174m.a aVar = this.f678j;
        if (aVar != null) {
            aVar.mo423b(c0168g, z5);
        }
    }

    /* renamed from: c */
    protected void m633c(View view, int i6) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f681m).addView(view, i6);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    public void mo634d(Context context, C0168g c0168g) {
        this.f674f = context;
        this.f677i = LayoutInflater.from(context);
        this.f675g = c0168g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        InterfaceC0174m.a aVar = this.f678j;
        SubMenuC0179r subMenuC0179r2 = subMenuC0179r;
        if (aVar == null) {
            return false;
        }
        if (subMenuC0179r == null) {
            subMenuC0179r2 = this.f675g;
        }
        return aVar.mo424c(subMenuC0179r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        ViewGroup viewGroup = (ViewGroup) this.f681m;
        if (viewGroup == null) {
            return;
        }
        C0168g c0168g = this.f675g;
        int i6 = 0;
        if (c0168g != null) {
            c0168g.m741t();
            ArrayList<C0170i> m703G = this.f675g.m703G();
            int size = m703G.size();
            int i7 = 0;
            for (int i8 = 0; i8 < size; i8++) {
                C0170i c0170i = m703G.get(i8);
                if (mo647t(i7, c0170i)) {
                    View childAt = viewGroup.getChildAt(i7);
                    C0170i itemData = childAt instanceof InterfaceC0175n.a ? ((InterfaceC0175n.a) childAt).getItemData() : null;
                    View mo644q = mo644q(c0170i, childAt, viewGroup);
                    if (c0170i != itemData) {
                        mo644q.setPressed(false);
                        mo644q.jumpDrawablesToCurrentState();
                    }
                    if (mo644q != childAt) {
                        m633c(mo644q, i7);
                    }
                    i7++;
                }
            }
            i6 = i7;
        }
        while (i6 < viewGroup.getChildCount()) {
            if (!mo642o(viewGroup, i6)) {
                i6++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    public int getId() {
        return this.f682n;
    }

    /* renamed from: h */
    public abstract void mo637h(C0170i c0170i, InterfaceC0175n.a aVar);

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
        this.f678j = aVar;
    }

    /* renamed from: n */
    public InterfaceC0175n.a m641n(ViewGroup viewGroup) {
        return (InterfaceC0175n.a) this.f676h.inflate(this.f680l, viewGroup, false);
    }

    /* renamed from: o */
    protected boolean mo642o(ViewGroup viewGroup, int i6) {
        viewGroup.removeViewAt(i6);
        return true;
    }

    /* renamed from: p */
    public InterfaceC0174m.a m643p() {
        return this.f678j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public View mo644q(C0170i c0170i, View view, ViewGroup viewGroup) {
        InterfaceC0175n.a m641n = view instanceof InterfaceC0175n.a ? (InterfaceC0175n.a) view : m641n(viewGroup);
        mo637h(c0170i, m641n);
        return (View) m641n;
    }

    /* renamed from: r */
    public InterfaceC0175n mo645r(ViewGroup viewGroup) {
        if (this.f681m == null) {
            InterfaceC0175n interfaceC0175n = (InterfaceC0175n) this.f676h.inflate(this.f679k, viewGroup, false);
            this.f681m = interfaceC0175n;
            interfaceC0175n.mo620b(this.f675g);
            mo636g(true);
        }
        return this.f681m;
    }

    /* renamed from: s */
    public void m646s(int i6) {
        this.f682n = i6;
    }

    /* renamed from: t */
    public abstract boolean mo647t(int i6, C0170i c0170i);
}
