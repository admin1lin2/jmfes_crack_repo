package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import com.bumptech.glide.load.engine.InterfaceC1422e;
import java.util.Collections;
import java.util.List;
import p045g1.InterfaceC2467a;
import p045g1.InterfaceC2468b;
import p080l1.InterfaceC2924n;
import p169z1.C3501f;

/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: classes.dex */
class C1440w implements InterfaceC1422e, InterfaceC1422e.a {

    /* renamed from: c */
    private final C1423f<?> f6512c;

    /* renamed from: f */
    private final InterfaceC1422e.a f6513f;

    /* renamed from: g */
    private int f6514g;

    /* renamed from: h */
    private C1419b f6515h;

    /* renamed from: i */
    private Object f6516i;

    /* renamed from: j */
    private volatile InterfaceC2924n.a<?> f6517j;

    /* renamed from: k */
    private C1420c f6518k;

    /* renamed from: com.bumptech.glide.load.engine.w$a */
    class a implements InterfaceC1400d.a<Object> {

        /* renamed from: c */
        final /* synthetic */ InterfaceC2924n.a f6519c;

        a(InterfaceC2924n.a aVar) {
            this.f6519c = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
        /* renamed from: c */
        public void mo7747c(Exception exc) {
            if (C1440w.this.m7925g(this.f6519c)) {
                C1440w.this.m7927i(this.f6519c, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
        /* renamed from: d */
        public void mo7748d(Object obj) {
            if (C1440w.this.m7925g(this.f6519c)) {
                C1440w.this.m7926h(this.f6519c, obj);
            }
        }
    }

    C1440w(C1423f<?> c1423f, InterfaceC1422e.a aVar) {
        this.f6512c = c1423f;
        this.f6513f = aVar;
    }

    /* renamed from: d */
    private void m7922d(Object obj) {
        long m17323b = C3501f.m17323b();
        try {
            InterfaceC2467a<X> m7845p = this.f6512c.m7845p(obj);
            C1421d c1421d = new C1421d(m7845p, obj, this.f6512c.m7840k());
            this.f6518k = new C1420c(this.f6517j.f12816a, this.f6512c.m7844o());
            this.f6512c.m7833d().mo13771a(this.f6518k, c1421d);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f6518k + ", data: " + obj + ", encoder: " + m7845p + ", duration: " + C3501f.m17322a(m17323b));
            }
            this.f6517j.f12818c.mo7739b();
            this.f6515h = new C1419b(Collections.singletonList(this.f6517j.f12816a), this.f6512c, this);
        } catch (Throwable th) {
            this.f6517j.f12818c.mo7739b();
            throw th;
        }
    }

    /* renamed from: f */
    private boolean m7923f() {
        return this.f6514g < this.f6512c.m7836g().size();
    }

    /* renamed from: j */
    private void m7924j(InterfaceC2924n.a<?> aVar) {
        this.f6517j.f12818c.mo7743f(this.f6512c.m7841l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: a */
    public void mo7791a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: b */
    public void mo7792b(InterfaceC2468b interfaceC2468b, Exception exc, InterfaceC1400d<?> interfaceC1400d, DataSource dataSource) {
        this.f6513f.mo7792b(interfaceC2468b, exc, interfaceC1400d, this.f6517j.f12818c.mo7742e());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: c */
    public void mo7793c(InterfaceC2468b interfaceC2468b, Object obj, InterfaceC1400d<?> interfaceC1400d, DataSource dataSource, InterfaceC2468b interfaceC2468b2) {
        this.f6513f.mo7793c(interfaceC2468b, obj, interfaceC1400d, this.f6517j.f12818c.mo7742e(), interfaceC2468b);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    public void cancel() {
        InterfaceC2924n.a<?> aVar = this.f6517j;
        if (aVar != null) {
            aVar.f12818c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    /* renamed from: e */
    public boolean mo7827e() {
        Object obj = this.f6516i;
        if (obj != null) {
            this.f6516i = null;
            m7922d(obj);
        }
        C1419b c1419b = this.f6515h;
        if (c1419b != null && c1419b.mo7827e()) {
            return true;
        }
        this.f6515h = null;
        this.f6517j = null;
        boolean z5 = false;
        while (!z5 && m7923f()) {
            List<InterfaceC2924n.a<?>> m7836g = this.f6512c.m7836g();
            int i6 = this.f6514g;
            this.f6514g = i6 + 1;
            this.f6517j = m7836g.get(i6);
            if (this.f6517j != null && (this.f6512c.m7834e().mo7859c(this.f6517j.f12818c.mo7742e()) || this.f6512c.m7849t(this.f6517j.f12818c.mo7734a()))) {
                m7924j(this.f6517j);
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: g */
    boolean m7925g(InterfaceC2924n.a<?> aVar) {
        InterfaceC2924n.a<?> aVar2 = this.f6517j;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: h */
    void m7926h(InterfaceC2924n.a<?> aVar, Object obj) {
        AbstractC1425h m7834e = this.f6512c.m7834e();
        if (obj != null && m7834e.mo7859c(aVar.f12818c.mo7742e())) {
            this.f6516i = obj;
            this.f6513f.mo7791a();
        } else {
            InterfaceC1422e.a aVar2 = this.f6513f;
            InterfaceC2468b interfaceC2468b = aVar.f12816a;
            InterfaceC1400d<?> interfaceC1400d = aVar.f12818c;
            aVar2.mo7793c(interfaceC2468b, obj, interfaceC1400d, interfaceC1400d.mo7742e(), this.f6518k);
        }
    }

    /* renamed from: i */
    void m7927i(InterfaceC2924n.a<?> aVar, Exception exc) {
        InterfaceC1422e.a aVar2 = this.f6513f;
        C1420c c1420c = this.f6518k;
        InterfaceC1400d<?> interfaceC1400d = aVar.f12818c;
        aVar2.mo7792b(c1420c, exc, interfaceC1400d, interfaceC1400d.mo7742e());
    }
}
