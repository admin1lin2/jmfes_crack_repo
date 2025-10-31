package p133t1;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p151w1.InterfaceC3455d;
import p169z1.C3506k;

/* renamed from: t1.j */
/* loaded from: classes.dex */
public final class C3362j implements InterfaceC3358f {

    /* renamed from: c */
    private final Set<InterfaceC3455d<?>> f14290c = Collections.newSetFromMap(new WeakHashMap());

    @Override // p133t1.InterfaceC3358f
    /* renamed from: b */
    public void mo7697b() {
        Iterator it = C3506k.m17347i(this.f14290c).iterator();
        while (it.hasNext()) {
            ((InterfaceC3455d) it.next()).mo7697b();
        }
    }

    @Override // p133t1.InterfaceC3358f
    /* renamed from: j */
    public void mo7698j() {
        Iterator it = C3506k.m17347i(this.f14290c).iterator();
        while (it.hasNext()) {
            ((InterfaceC3455d) it.next()).mo7698j();
        }
    }

    /* renamed from: k */
    public void m16864k() {
        this.f14290c.clear();
    }

    /* renamed from: l */
    public List<InterfaceC3455d<?>> m16865l() {
        return C3506k.m17347i(this.f14290c);
    }

    /* renamed from: m */
    public void m16866m(InterfaceC3455d<?> interfaceC3455d) {
        this.f14290c.add(interfaceC3455d);
    }

    /* renamed from: n */
    public void m16867n(InterfaceC3455d<?> interfaceC3455d) {
        this.f14290c.remove(interfaceC3455d);
    }

    @Override // p133t1.InterfaceC3358f
    public void onStop() {
        Iterator it = C3506k.m17347i(this.f14290c).iterator();
        while (it.hasNext()) {
            ((InterfaceC3455d) it.next()).onStop();
        }
    }
}
