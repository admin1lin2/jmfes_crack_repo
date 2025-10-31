package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p133t1.InterfaceC3357e;
import p133t1.InterfaceC3358f;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
class C1486a implements InterfaceC3357e {

    /* renamed from: a */
    private final Set<InterfaceC3358f> f6621a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f6622b;

    /* renamed from: c */
    private boolean f6623c;

    C1486a() {
    }

    @Override // p133t1.InterfaceC3357e
    /* renamed from: a */
    public void mo8067a(InterfaceC3358f interfaceC3358f) {
        this.f6621a.remove(interfaceC3358f);
    }

    @Override // p133t1.InterfaceC3357e
    /* renamed from: b */
    public void mo8068b(InterfaceC3358f interfaceC3358f) {
        this.f6621a.add(interfaceC3358f);
        if (this.f6623c) {
            interfaceC3358f.mo7698j();
        } else if (this.f6622b) {
            interfaceC3358f.mo7697b();
        } else {
            interfaceC3358f.onStop();
        }
    }

    /* renamed from: c */
    void m8069c() {
        this.f6623c = true;
        Iterator it = C3506k.m17347i(this.f6621a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3358f) it.next()).mo7698j();
        }
    }

    /* renamed from: d */
    void m8070d() {
        this.f6622b = true;
        Iterator it = C3506k.m17347i(this.f6621a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3358f) it.next()).mo7697b();
        }
    }

    /* renamed from: e */
    void m8071e() {
        this.f6622b = false;
        Iterator it = C3506k.m17347i(this.f6621a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3358f) it.next()).onStop();
        }
    }
}
