package p087m1;

import java.io.InputStream;
import java.net.URL;
import p045g1.C2470d;
import p080l1.C2917g;
import p080l1.C2928r;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;

/* renamed from: m1.g */
/* loaded from: classes.dex */
public class C2966g implements InterfaceC2924n<URL, InputStream> {

    /* renamed from: a */
    private final InterfaceC2924n<C2917g, InputStream> f13062a;

    /* renamed from: m1.g$a */
    public static class a implements InterfaceC2925o<URL, InputStream> {
        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<URL, InputStream> mo14972a(C2928r c2928r) {
            return new C2966g(c2928r.m15031d(C2917g.class, InputStream.class));
        }
    }

    public C2966g(InterfaceC2924n<C2917g, InputStream> interfaceC2924n) {
        this.f13062a = interfaceC2924n;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<InputStream> mo14967a(URL url, int i6, int i7, C2470d c2470d) {
        return this.f13062a.mo14967a(new C2917g(url), i6, i7, c2470d);
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(URL url) {
        return true;
    }
}
