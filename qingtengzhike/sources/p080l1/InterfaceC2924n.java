package p080l1;

import com.bumptech.glide.load.data.InterfaceC1400d;
import java.util.Collections;
import java.util.List;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p169z1.C3505j;

/* renamed from: l1.n */
/* loaded from: classes.dex */
public interface InterfaceC2924n<Model, Data> {

    /* renamed from: l1.n$a */
    public static class a<Data> {

        /* renamed from: a */
        public final InterfaceC2468b f12816a;

        /* renamed from: b */
        public final List<InterfaceC2468b> f12817b;

        /* renamed from: c */
        public final InterfaceC1400d<Data> f12818c;

        public a(InterfaceC2468b interfaceC2468b, InterfaceC1400d<Data> interfaceC1400d) {
            this(interfaceC2468b, Collections.emptyList(), interfaceC1400d);
        }

        public a(InterfaceC2468b interfaceC2468b, List<InterfaceC2468b> list, InterfaceC1400d<Data> interfaceC1400d) {
            this.f12816a = (InterfaceC2468b) C3505j.m17337d(interfaceC2468b);
            this.f12817b = (List) C3505j.m17337d(list);
            this.f12818c = (InterfaceC1400d) C3505j.m17337d(interfaceC1400d);
        }
    }

    /* renamed from: a */
    a<Data> mo14967a(Model model, int i6, int i7, C2470d c2470d);

    /* renamed from: b */
    boolean mo14968b(Model model);
}
