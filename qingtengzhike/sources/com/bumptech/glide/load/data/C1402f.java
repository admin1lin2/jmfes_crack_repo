package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.InterfaceC1401e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes.dex */
public class C1402f {

    /* renamed from: b */
    private static final InterfaceC1401e.a<?> f6282b = new a();

    /* renamed from: a */
    private final Map<Class<?>, InterfaceC1401e.a<?>> f6283a = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.f$a */
    class a implements InterfaceC1401e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: a */
        public Class<Object> mo7731a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e.a
        /* renamed from: b */
        public InterfaceC1401e<Object> mo7732b(Object obj) {
            return new b(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.f$b */
    private static final class b implements InterfaceC1401e<Object> {

        /* renamed from: a */
        private final Object f6284a;

        b(Object obj) {
            this.f6284a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e
        /* renamed from: a */
        public Object mo7728a() {
            return this.f6284a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1401e
        /* renamed from: b */
        public void mo7729b() {
        }
    }

    /* renamed from: a */
    public synchronized <T> InterfaceC1401e<T> m7749a(T t5) {
        InterfaceC1401e.a<?> aVar;
        C3505j.m17337d(t5);
        aVar = this.f6283a.get(t5.getClass());
        if (aVar == null) {
            Iterator<InterfaceC1401e.a<?>> it = this.f6283a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1401e.a<?> next = it.next();
                if (next.mo7731a().isAssignableFrom(t5.getClass())) {
                    aVar = next;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f6282b;
        }
        return (InterfaceC1401e<T>) aVar.mo7732b(t5);
    }

    /* renamed from: b */
    public synchronized void m7750b(InterfaceC1401e.a<?> aVar) {
        this.f6283a.put(aVar.mo7731a(), aVar);
    }
}
