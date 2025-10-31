package p080l1;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: l1.p */
/* loaded from: classes.dex */
public class C2926p {

    /* renamed from: a */
    private final C2928r f12819a;

    /* renamed from: b */
    private final a f12820b;

    /* renamed from: l1.p$a */
    private static class a {

        /* renamed from: a */
        private final Map<Class<?>, C3535a<?>> f12821a = new HashMap();

        /* renamed from: l1.p$a$a, reason: collision with other inner class name */
        private static class C3535a<Model> {

            /* renamed from: a */
            final List<InterfaceC2924n<Model, ?>> f12822a;

            public C3535a(List<InterfaceC2924n<Model, ?>> list) {
                this.f12822a = list;
            }
        }

        a() {
        }

        /* renamed from: a */
        public void m15022a() {
            this.f12821a.clear();
        }

        /* renamed from: b */
        public <Model> List<InterfaceC2924n<Model, ?>> m15023b(Class<Model> cls) {
            C3535a<?> c3535a = this.f12821a.get(cls);
            if (c3535a == null) {
                return null;
            }
            return (List<InterfaceC2924n<Model, ?>>) c3535a.f12822a;
        }

        /* renamed from: c */
        public <Model> void m15024c(Class<Model> cls, List<InterfaceC2924n<Model, ?>> list) {
            if (this.f12821a.put(cls, new C3535a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C2926p(InterfaceC0619e<List<Throwable>> interfaceC0619e) {
        this(new C2928r(interfaceC0619e));
    }

    private C2926p(C2928r c2928r) {
        this.f12820b = new a();
        this.f12819a = c2928r;
    }

    /* renamed from: b */
    private static <A> Class<A> m15017b(A a6) {
        return (Class<A>) a6.getClass();
    }

    /* renamed from: e */
    private synchronized <A> List<InterfaceC2924n<A, ?>> m15018e(Class<A> cls) {
        List<InterfaceC2924n<A, ?>> m15023b;
        m15023b = this.f12820b.m15023b(cls);
        if (m15023b == null) {
            m15023b = Collections.unmodifiableList(this.f12819a.m15030c(cls));
            this.f12820b.m15024c(cls, m15023b);
        }
        return m15023b;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m15019a(Class<Model> cls, Class<Data> cls2, InterfaceC2925o<? extends Model, ? extends Data> interfaceC2925o) {
        this.f12819a.m15029b(cls, cls2, interfaceC2925o);
        this.f12820b.m15022a();
    }

    /* renamed from: c */
    public synchronized List<Class<?>> m15020c(Class<?> cls) {
        return this.f12819a.m15032g(cls);
    }

    /* renamed from: d */
    public <A> List<InterfaceC2924n<A, ?>> m15021d(A a6) {
        List<InterfaceC2924n<A, ?>> m15018e = m15018e(m15017b(a6));
        if (m15018e.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a6);
        }
        int size = m15018e.size();
        List<InterfaceC2924n<A, ?>> emptyList = Collections.emptyList();
        boolean z5 = true;
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC2924n<A, ?> interfaceC2924n = m15018e.get(i6);
            if (interfaceC2924n.mo14968b(a6)) {
                if (z5) {
                    emptyList = new ArrayList<>(size - i6);
                    z5 = false;
                }
                emptyList.add(interfaceC2924n);
            }
        }
        if (emptyList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a6, m15018e);
        }
        return emptyList;
    }
}
