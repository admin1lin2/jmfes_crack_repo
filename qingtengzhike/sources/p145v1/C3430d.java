package p145v1;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p071k.C2607a;
import p169z1.C3504i;

/* renamed from: v1.d */
/* loaded from: classes.dex */
public class C3430d {

    /* renamed from: a */
    private final AtomicReference<C3504i> f14346a = new AtomicReference<>();

    /* renamed from: b */
    private final C2607a<C3504i, List<Class<?>>> f14347b = new C2607a<>();

    /* renamed from: a */
    public List<Class<?>> m16988a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C3504i andSet = this.f14346a.getAndSet(null);
        if (andSet == null) {
            andSet = new C3504i(cls, cls2, cls3);
        } else {
            andSet.m17333a(cls, cls2, cls3);
        }
        synchronized (this.f14347b) {
            list = this.f14347b.get(andSet);
        }
        this.f14346a.set(andSet);
        return list;
    }

    /* renamed from: b */
    public void m16989b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f14347b) {
            this.f14347b.put(new C3504i(cls, cls2, cls3), list);
        }
    }
}
