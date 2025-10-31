package p145v1;

import java.util.ArrayList;
import java.util.List;
import p045g1.InterfaceC2467a;

/* renamed from: v1.a */
/* loaded from: classes.dex */
public class C3427a {

    /* renamed from: a */
    private final List<a<?>> f14339a = new ArrayList();

    /* renamed from: v1.a$a */
    private static final class a<T> {

        /* renamed from: a */
        private final Class<T> f14340a;

        /* renamed from: b */
        final InterfaceC2467a<T> f14341b;

        a(Class<T> cls, InterfaceC2467a<T> interfaceC2467a) {
            this.f14340a = cls;
            this.f14341b = interfaceC2467a;
        }

        /* renamed from: a */
        boolean m16981a(Class<?> cls) {
            return this.f14340a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <T> void m16979a(Class<T> cls, InterfaceC2467a<T> interfaceC2467a) {
        this.f14339a.add(new a<>(cls, interfaceC2467a));
    }

    /* renamed from: b */
    public synchronized <T> InterfaceC2467a<T> m16980b(Class<T> cls) {
        for (a<?> aVar : this.f14339a) {
            if (aVar.m16981a(cls)) {
                return (InterfaceC2467a<T>) aVar.f14341b;
            }
        }
        return null;
    }
}
