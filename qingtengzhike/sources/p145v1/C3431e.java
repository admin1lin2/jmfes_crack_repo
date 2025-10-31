package p145v1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p045g1.InterfaceC2471e;

/* renamed from: v1.e */
/* loaded from: classes.dex */
public class C3431e {

    /* renamed from: a */
    private final List<String> f14348a = new ArrayList();

    /* renamed from: b */
    private final Map<String, List<a<?, ?>>> f14349b = new HashMap();

    /* renamed from: v1.e$a */
    private static class a<T, R> {

        /* renamed from: a */
        private final Class<T> f14350a;

        /* renamed from: b */
        final Class<R> f14351b;

        /* renamed from: c */
        final InterfaceC2471e<T, R> f14352c;

        public a(Class<T> cls, Class<R> cls2, InterfaceC2471e<T, R> interfaceC2471e) {
            this.f14350a = cls;
            this.f14351b = cls2;
            this.f14352c = interfaceC2471e;
        }

        /* renamed from: a */
        public boolean m16995a(Class<?> cls, Class<?> cls2) {
            return this.f14350a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14351b);
        }
    }

    /* renamed from: c */
    private synchronized List<a<?, ?>> m16990c(String str) {
        List<a<?, ?>> list;
        if (!this.f14348a.contains(str)) {
            this.f14348a.add(str);
        }
        list = this.f14349b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f14349b.put(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public synchronized <T, R> void m16991a(String str, InterfaceC2471e<T, R> interfaceC2471e, Class<T> cls, Class<R> cls2) {
        m16990c(str).add(new a<>(cls, cls2, interfaceC2471e));
    }

    /* renamed from: b */
    public synchronized <T, R> List<InterfaceC2471e<T, R>> m16992b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f14348a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f14349b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m16995a(cls, cls2)) {
                        arrayList.add(aVar.f14352c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m16993d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f14348a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f14349b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m16995a(cls, cls2) && !arrayList.contains(aVar.f14351b)) {
                        arrayList.add(aVar.f14351b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m16994e(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f14348a);
        this.f14348a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f14348a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f14348a.add(str);
            }
        }
    }
}
