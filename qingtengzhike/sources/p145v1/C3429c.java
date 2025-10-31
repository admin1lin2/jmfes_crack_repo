package p145v1;

import com.bumptech.glide.load.engine.C1424g;
import com.bumptech.glide.load.engine.C1434q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p071k.C2607a;
import p127s1.C3321g;
import p169z1.C3504i;

/* renamed from: v1.c */
/* loaded from: classes.dex */
public class C3429c {

    /* renamed from: c */
    private static final C1434q<?, ?, ?> f14343c = new C1434q<>(Object.class, Object.class, Object.class, Collections.singletonList(new C1424g(Object.class, Object.class, Object.class, Collections.emptyList(), new C3321g(), null)), null);

    /* renamed from: a */
    private final C2607a<C3504i, C1434q<?, ?, ?>> f14344a = new C2607a<>();

    /* renamed from: b */
    private final AtomicReference<C3504i> f14345b = new AtomicReference<>();

    /* renamed from: b */
    private C3504i m16984b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C3504i andSet = this.f14345b.getAndSet(null);
        if (andSet == null) {
            andSet = new C3504i();
        }
        andSet.m17333a(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: a */
    public <Data, TResource, Transcode> C1434q<Data, TResource, Transcode> m16985a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C1434q<Data, TResource, Transcode> c1434q;
        C3504i m16984b = m16984b(cls, cls2, cls3);
        synchronized (this.f14344a) {
            c1434q = (C1434q) this.f14344a.get(m16984b);
        }
        this.f14345b.set(m16984b);
        return c1434q;
    }

    /* renamed from: c */
    public boolean m16986c(C1434q<?, ?, ?> c1434q) {
        return f14343c.equals(c1434q);
    }

    /* renamed from: d */
    public void m16987d(Class<?> cls, Class<?> cls2, Class<?> cls3, C1434q<?, ?, ?> c1434q) {
        synchronized (this.f14344a) {
            C2607a<C3504i, C1434q<?, ?, ?>> c2607a = this.f14344a;
            C3504i c3504i = new C3504i(cls, cls2, cls3);
            if (c1434q == null) {
                c1434q = f14343c;
            }
            c2607a.put(c3504i, c1434q);
        }
    }
}
