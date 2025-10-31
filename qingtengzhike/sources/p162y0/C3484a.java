package p162y0;

import java.util.List;
import p010b2.InterfaceC1341a;

/* renamed from: y0.a */
/* loaded from: classes.dex */
public class C3484a<T> implements InterfaceC1341a {

    /* renamed from: a */
    private List<T> f14525a;

    public C3484a(List<T> list) {
        this.f14525a = list;
    }

    @Override // p010b2.InterfaceC1341a
    /* renamed from: a */
    public int mo7453a() {
        return this.f14525a.size();
    }

    @Override // p010b2.InterfaceC1341a
    public Object getItem(int i6) {
        return (i6 < 0 || i6 >= this.f14525a.size()) ? "" : this.f14525a.get(i6);
    }
}
