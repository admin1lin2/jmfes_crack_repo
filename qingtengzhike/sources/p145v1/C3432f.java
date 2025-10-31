package p145v1;

import java.util.ArrayList;
import java.util.List;
import p045g1.InterfaceC2472f;

/* renamed from: v1.f */
/* loaded from: classes.dex */
public class C3432f {

    /* renamed from: a */
    private final List<a<?>> f14353a = new ArrayList();

    /* renamed from: v1.f$a */
    private static final class a<T> {

        /* renamed from: a */
        private final Class<T> f14354a;

        /* renamed from: b */
        final InterfaceC2472f<T> f14355b;

        a(Class<T> cls, InterfaceC2472f<T> interfaceC2472f) {
            this.f14354a = cls;
            this.f14355b = interfaceC2472f;
        }

        /* renamed from: a */
        boolean m16998a(Class<?> cls) {
            return this.f14354a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m16996a(Class<Z> cls, InterfaceC2472f<Z> interfaceC2472f) {
        this.f14353a.add(new a<>(cls, interfaceC2472f));
    }

    /* renamed from: b */
    public synchronized <Z> InterfaceC2472f<Z> m16997b(Class<Z> cls) {
        int size = this.f14353a.size();
        for (int i6 = 0; i6 < size; i6++) {
            a<?> aVar = this.f14353a.get(i6);
            if (aVar.m16998a(cls)) {
                return (InterfaceC2472f<Z>) aVar.f14355b;
            }
        }
        return null;
    }
}
