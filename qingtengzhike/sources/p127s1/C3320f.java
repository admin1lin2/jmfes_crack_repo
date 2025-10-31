package p127s1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: s1.f */
/* loaded from: classes.dex */
public class C3320f {

    /* renamed from: a */
    private final List<a<?, ?>> f14178a = new ArrayList();

    /* renamed from: s1.f$a */
    private static final class a<Z, R> {

        /* renamed from: a */
        private final Class<Z> f14179a;

        /* renamed from: b */
        private final Class<R> f14180b;

        /* renamed from: c */
        final InterfaceC3319e<Z, R> f14181c;

        a(Class<Z> cls, Class<R> cls2, InterfaceC3319e<Z, R> interfaceC3319e) {
            this.f14179a = cls;
            this.f14180b = cls2;
            this.f14181c = interfaceC3319e;
        }

        /* renamed from: a */
        public boolean m16664a(Class<?> cls, Class<?> cls2) {
            return this.f14179a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f14180b);
        }
    }

    /* renamed from: a */
    public synchronized <Z, R> InterfaceC3319e<Z, R> m16661a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C3321g.m16665b();
        }
        for (a<?, ?> aVar : this.f14178a) {
            if (aVar.m16664a(cls, cls2)) {
                return (InterfaceC3319e<Z, R>) aVar.f14181c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m16662b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f14178a.iterator();
        while (it.hasNext()) {
            if (it.next().m16664a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m16663c(Class<Z> cls, Class<R> cls2, InterfaceC3319e<Z, R> interfaceC3319e) {
        this.f14178a.add(new a<>(cls, cls2, interfaceC3319e));
    }
}
