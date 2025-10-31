package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC0619e;
import p003a2.AbstractC0010c;
import p003a2.C0008a;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: classes.dex */
final class C1435r<Z> implements InterfaceC1436s<Z>, C0008a.f {

    /* renamed from: i */
    private static final InterfaceC0619e<C1435r<?>> f6486i = C0008a.m73d(20, new a());

    /* renamed from: c */
    private final AbstractC0010c f6487c = AbstractC0010c.m87a();

    /* renamed from: f */
    private InterfaceC1436s<Z> f6488f;

    /* renamed from: g */
    private boolean f6489g;

    /* renamed from: h */
    private boolean f6490h;

    /* renamed from: com.bumptech.glide.load.engine.r$a */
    class a implements C0008a.d<C1435r<?>> {
        a() {
        }

        @Override // p003a2.C0008a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1435r<?> mo77a() {
            return new C1435r<>();
        }
    }

    C1435r() {
    }

    /* renamed from: b */
    private void m7914b(InterfaceC1436s<Z> interfaceC1436s) {
        this.f6490h = false;
        this.f6489g = true;
        this.f6488f = interfaceC1436s;
    }

    /* renamed from: f */
    static <Z> C1435r<Z> m7915f(InterfaceC1436s<Z> interfaceC1436s) {
        C1435r<Z> c1435r = (C1435r) C3505j.m17337d(f6486i.mo81b());
        c1435r.m7914b(interfaceC1436s);
        return c1435r;
    }

    /* renamed from: g */
    private void m7916g() {
        this.f6488f = null;
        f6486i.mo80a(this);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public synchronized void mo7900a() {
        this.f6487c.mo89c();
        this.f6490h = true;
        if (!this.f6489g) {
            this.f6488f.mo7900a();
            m7916g();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return this.f6488f.mo7902c();
    }

    @Override // p003a2.C0008a.f
    /* renamed from: d */
    public AbstractC0010c mo82d() {
        return this.f6487c;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<Z> mo7904e() {
        return this.f6488f.mo7904e();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    public Z get() {
        return this.f6488f.get();
    }

    /* renamed from: h */
    synchronized void m7917h() {
        this.f6487c.mo89c();
        if (!this.f6489g) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f6489g = false;
        if (this.f6490h) {
            mo7900a();
        }
    }
}
