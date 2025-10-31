package p162y0;

import p010b2.InterfaceC1341a;

/* renamed from: y0.b */
/* loaded from: classes.dex */
public class C3485b implements InterfaceC1341a {

    /* renamed from: a */
    private int f14526a;

    /* renamed from: b */
    private int f14527b;

    public C3485b(int i6, int i7) {
        this.f14526a = i6;
        this.f14527b = i7;
    }

    @Override // p010b2.InterfaceC1341a
    /* renamed from: a */
    public int mo7453a() {
        return (this.f14527b - this.f14526a) + 1;
    }

    @Override // p010b2.InterfaceC1341a
    public Object getItem(int i6) {
        if (i6 < 0 || i6 >= mo7453a()) {
            return 0;
        }
        return Integer.valueOf(this.f14526a + i6);
    }
}
