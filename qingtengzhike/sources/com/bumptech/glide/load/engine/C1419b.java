package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import com.bumptech.glide.load.engine.InterfaceC1422e;
import java.io.File;
import java.util.List;
import p045g1.InterfaceC2468b;
import p080l1.InterfaceC2924n;

/* renamed from: com.bumptech.glide.load.engine.b */
/* loaded from: classes.dex */
class C1419b implements InterfaceC1422e, InterfaceC1400d.a<Object> {

    /* renamed from: c */
    private final List<InterfaceC2468b> f6363c;

    /* renamed from: f */
    private final C1423f<?> f6364f;

    /* renamed from: g */
    private final InterfaceC1422e.a f6365g;

    /* renamed from: h */
    private int f6366h;

    /* renamed from: i */
    private InterfaceC2468b f6367i;

    /* renamed from: j */
    private List<InterfaceC2924n<File, ?>> f6368j;

    /* renamed from: k */
    private int f6369k;

    /* renamed from: l */
    private volatile InterfaceC2924n.a<?> f6370l;

    /* renamed from: m */
    private File f6371m;

    C1419b(C1423f<?> c1423f, InterfaceC1422e.a aVar) {
        this(c1423f.m7832c(), c1423f, aVar);
    }

    C1419b(List<InterfaceC2468b> list, C1423f<?> c1423f, InterfaceC1422e.a aVar) {
        this.f6366h = -1;
        this.f6363c = list;
        this.f6364f = c1423f;
        this.f6365g = aVar;
    }

    /* renamed from: a */
    private boolean m7826a() {
        return this.f6369k < this.f6368j.size();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
    /* renamed from: c */
    public void mo7747c(Exception exc) {
        this.f6365g.mo7792b(this.f6367i, exc, this.f6370l.f12818c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    public void cancel() {
        InterfaceC2924n.a<?> aVar = this.f6370l;
        if (aVar != null) {
            aVar.f12818c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
    /* renamed from: d */
    public void mo7748d(Object obj) {
        this.f6365g.mo7793c(this.f6367i, obj, this.f6370l.f12818c, DataSource.DATA_DISK_CACHE, this.f6367i);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    /* renamed from: e */
    public boolean mo7827e() {
        while (true) {
            boolean z5 = false;
            if (this.f6368j != null && m7826a()) {
                this.f6370l = null;
                while (!z5 && m7826a()) {
                    List<InterfaceC2924n<File, ?>> list = this.f6368j;
                    int i6 = this.f6369k;
                    this.f6369k = i6 + 1;
                    this.f6370l = list.get(i6).mo14967a(this.f6371m, this.f6364f.m7848s(), this.f6364f.m7835f(), this.f6364f.m7840k());
                    if (this.f6370l != null && this.f6364f.m7849t(this.f6370l.f12818c.mo7734a())) {
                        this.f6370l.f12818c.mo7743f(this.f6364f.m7841l(), this);
                        z5 = true;
                    }
                }
                return z5;
            }
            int i7 = this.f6366h + 1;
            this.f6366h = i7;
            if (i7 >= this.f6363c.size()) {
                return false;
            }
            InterfaceC2468b interfaceC2468b = this.f6363c.get(this.f6366h);
            File mo13772b = this.f6364f.m7833d().mo13772b(new C1420c(interfaceC2468b, this.f6364f.m7844o()));
            this.f6371m = mo13772b;
            if (mo13772b != null) {
                this.f6367i = interfaceC2468b;
                this.f6368j = this.f6364f.m7839j(mo13772b);
                this.f6369k = 0;
            }
        }
    }
}
