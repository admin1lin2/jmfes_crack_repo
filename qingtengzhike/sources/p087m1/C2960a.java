package p087m1;

import com.bumptech.glide.load.data.C1406j;
import java.io.InputStream;
import p045g1.C2469c;
import p045g1.C2470d;
import p080l1.C2917g;
import p080l1.C2923m;
import p080l1.C2928r;
import p080l1.InterfaceC2924n;
import p080l1.InterfaceC2925o;

/* renamed from: m1.a */
/* loaded from: classes.dex */
public class C2960a implements InterfaceC2924n<C2917g, InputStream> {

    /* renamed from: b */
    public static final C2469c<Integer> f13038b = C2469c.m13314f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a */
    private final C2923m<C2917g, C2917g> f13039a;

    /* renamed from: m1.a$a */
    public static class a implements InterfaceC2925o<C2917g, InputStream> {

        /* renamed from: a */
        private final C2923m<C2917g, C2917g> f13040a = new C2923m<>(500);

        @Override // p080l1.InterfaceC2925o
        /* renamed from: a */
        public InterfaceC2924n<C2917g, InputStream> mo14972a(C2928r c2928r) {
            return new C2960a(this.f13040a);
        }
    }

    public C2960a(C2923m<C2917g, C2917g> c2923m) {
        this.f13039a = c2923m;
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2924n.a<InputStream> mo14967a(C2917g c2917g, int i6, int i7, C2470d c2470d) {
        C2923m<C2917g, C2917g> c2923m = this.f13039a;
        if (c2923m != null) {
            C2917g m15011a = c2923m.m15011a(c2917g, 0, 0);
            if (m15011a == null) {
                this.f13039a.m15012b(c2917g, 0, 0, c2917g);
            } else {
                c2917g = m15011a;
            }
        }
        return new InterfaceC2924n.a<>(c2917g, new C1406j(c2917g, ((Integer) c2470d.m13318c(f13038b)).intValue()));
    }

    @Override // p080l1.InterfaceC2924n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14968b(C2917g c2917g) {
        return true;
    }
}
