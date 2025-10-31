package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes.dex */
class C0364a implements InterfaceC0366c {
    C0364a() {
    }

    /* renamed from: p */
    private C0367d m1530p(InterfaceC0365b interfaceC0365b) {
        return (C0367d) interfaceC0365b.mo1529f();
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: a */
    public float mo1531a(InterfaceC0365b interfaceC0365b) {
        return m1530p(interfaceC0365b).m1550c();
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: b */
    public ColorStateList mo1532b(InterfaceC0365b interfaceC0365b) {
        return m1530p(interfaceC0365b).m1549b();
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: c */
    public void mo1533c(InterfaceC0365b interfaceC0365b, Context context, ColorStateList colorStateList, float f6, float f7, float f8) {
        interfaceC0365b.mo1526c(new C0367d(colorStateList, f6));
        View mo1525b = interfaceC0365b.mo1525b();
        mo1525b.setClipToOutline(true);
        mo1525b.setElevation(f7);
        mo1545o(interfaceC0365b, f8);
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: d */
    public void mo1534d(InterfaceC0365b interfaceC0365b, float f6) {
        m1530p(interfaceC0365b).m1554h(f6);
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: e */
    public float mo1535e(InterfaceC0365b interfaceC0365b) {
        return interfaceC0365b.mo1525b().getElevation();
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: f */
    public void mo1536f(InterfaceC0365b interfaceC0365b) {
        if (!interfaceC0365b.mo1528e()) {
            interfaceC0365b.mo1524a(0, 0, 0, 0);
            return;
        }
        float mo1531a = mo1531a(interfaceC0365b);
        float mo1538h = mo1538h(interfaceC0365b);
        int ceil = (int) Math.ceil(C0368e.m1555a(mo1531a, mo1538h, interfaceC0365b.mo1527d()));
        int ceil2 = (int) Math.ceil(C0368e.m1556b(mo1531a, mo1538h, interfaceC0365b.mo1527d()));
        interfaceC0365b.mo1524a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: g */
    public void mo1537g() {
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: h */
    public float mo1538h(InterfaceC0365b interfaceC0365b) {
        return m1530p(interfaceC0365b).m1551d();
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: i */
    public float mo1539i(InterfaceC0365b interfaceC0365b) {
        return mo1538h(interfaceC0365b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: j */
    public float mo1540j(InterfaceC0365b interfaceC0365b) {
        return mo1538h(interfaceC0365b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: k */
    public void mo1541k(InterfaceC0365b interfaceC0365b) {
        mo1545o(interfaceC0365b, mo1531a(interfaceC0365b));
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: l */
    public void mo1542l(InterfaceC0365b interfaceC0365b, float f6) {
        interfaceC0365b.mo1525b().setElevation(f6);
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: m */
    public void mo1543m(InterfaceC0365b interfaceC0365b) {
        mo1545o(interfaceC0365b, mo1531a(interfaceC0365b));
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: n */
    public void mo1544n(InterfaceC0365b interfaceC0365b, ColorStateList colorStateList) {
        m1530p(interfaceC0365b).m1552f(colorStateList);
    }

    @Override // androidx.cardview.widget.InterfaceC0366c
    /* renamed from: o */
    public void mo1545o(InterfaceC0365b interfaceC0365b, float f6) {
        m1530p(interfaceC0365b).m1553g(f6, interfaceC0365b.mo1528e(), interfaceC0365b.mo1527d());
        mo1536f(interfaceC0365b);
    }
}
