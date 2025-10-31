package p080l1;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p045g1.C2470d;
import p080l1.InterfaceC2924n;
import p169z1.C3505j;

/* renamed from: l1.r */
/* loaded from: classes.dex */
public class C2928r {

    /* renamed from: e */
    private static final c f12832e = new c();

    /* renamed from: f */
    private static final InterfaceC2924n<Object, Object> f12833f = new a();

    /* renamed from: a */
    private final List<b<?, ?>> f12834a;

    /* renamed from: b */
    private final c f12835b;

    /* renamed from: c */
    private final Set<b<?, ?>> f12836c;

    /* renamed from: d */
    private final InterfaceC0619e<List<Throwable>> f12837d;

    /* renamed from: l1.r$a */
    private static class a implements InterfaceC2924n<Object, Object> {
        a() {
        }

        @Override // p080l1.InterfaceC2924n
        /* renamed from: a */
        public InterfaceC2924n.a<Object> mo14967a(Object obj, int i6, int i7, C2470d c2470d) {
            return null;
        }

        @Override // p080l1.InterfaceC2924n
        /* renamed from: b */
        public boolean mo14968b(Object obj) {
            return false;
        }
    }

    /* renamed from: l1.r$b */
    private static class b<Model, Data> {

        /* renamed from: a */
        private final Class<Model> f12838a;

        /* renamed from: b */
        final Class<Data> f12839b;

        /* renamed from: c */
        final InterfaceC2925o<? extends Model, ? extends Data> f12840c;

        public b(Class<Model> cls, Class<Data> cls2, InterfaceC2925o<? extends Model, ? extends Data> interfaceC2925o) {
            this.f12838a = cls;
            this.f12839b = cls2;
            this.f12840c = interfaceC2925o;
        }

        /* renamed from: a */
        public boolean m15033a(Class<?> cls) {
            return this.f12838a.isAssignableFrom(cls);
        }

        /* renamed from: b */
        public boolean m15034b(Class<?> cls, Class<?> cls2) {
            return m15033a(cls) && this.f12839b.isAssignableFrom(cls2);
        }
    }

    /* renamed from: l1.r$c */
    static class c {
        c() {
        }

        /* renamed from: a */
        public <Model, Data> C2927q<Model, Data> m15035a(List<InterfaceC2924n<Model, Data>> list, InterfaceC0619e<List<Throwable>> interfaceC0619e) {
            return new C2927q<>(list, interfaceC0619e);
        }
    }

    public C2928r(InterfaceC0619e<List<Throwable>> interfaceC0619e) {
        this(interfaceC0619e, f12832e);
    }

    C2928r(InterfaceC0619e<List<Throwable>> interfaceC0619e, c cVar) {
        this.f12834a = new ArrayList();
        this.f12836c = new HashSet();
        this.f12837d = interfaceC0619e;
        this.f12835b = cVar;
    }

    /* renamed from: a */
    private <Model, Data> void m15026a(Class<Model> cls, Class<Data> cls2, InterfaceC2925o<? extends Model, ? extends Data> interfaceC2925o, boolean z5) {
        b<?, ?> bVar = new b<>(cls, cls2, interfaceC2925o);
        List<b<?, ?>> list = this.f12834a;
        list.add(z5 ? list.size() : 0, bVar);
    }

    /* renamed from: e */
    private <Model, Data> InterfaceC2924n<Model, Data> m15027e(b<?, ?> bVar) {
        return (InterfaceC2924n) C3505j.m17337d(bVar.f12840c.mo14972a(this));
    }

    /* renamed from: f */
    private static <Model, Data> InterfaceC2924n<Model, Data> m15028f() {
        return (InterfaceC2924n<Model, Data>) f12833f;
    }

    /* renamed from: b */
    synchronized <Model, Data> void m15029b(Class<Model> cls, Class<Data> cls2, InterfaceC2925o<? extends Model, ? extends Data> interfaceC2925o) {
        m15026a(cls, cls2, interfaceC2925o, true);
    }

    /* renamed from: c */
    synchronized <Model> List<InterfaceC2924n<Model, ?>> m15030c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f12834a) {
                if (!this.f12836c.contains(bVar) && bVar.m15033a(cls)) {
                    this.f12836c.add(bVar);
                    arrayList.add(m15027e(bVar));
                    this.f12836c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f12836c.clear();
            throw th;
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized <Model, Data> InterfaceC2924n<Model, Data> m15031d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (b<?, ?> bVar : this.f12834a) {
                if (this.f12836c.contains(bVar)) {
                    z5 = true;
                } else if (bVar.m15034b(cls, cls2)) {
                    this.f12836c.add(bVar);
                    arrayList.add(m15027e(bVar));
                    this.f12836c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f12835b.m15035a(arrayList, this.f12837d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC2924n) arrayList.get(0);
            }
            if (!z5) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return m15028f();
        } catch (Throwable th) {
            this.f12836c.clear();
            throw th;
        }
    }

    /* renamed from: g */
    synchronized List<Class<?>> m15032g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f12834a) {
            if (!arrayList.contains(bVar.f12839b) && bVar.m15033a(cls)) {
                arrayList.add(bVar.f12839b);
            }
        }
        return arrayList;
    }
}
