package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC1400d;
import com.bumptech.glide.load.engine.InterfaceC1422e;
import java.io.File;
import java.util.List;
import p045g1.InterfaceC2468b;
import p080l1.InterfaceC2924n;

/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: classes.dex */
class C1437t implements InterfaceC1422e, InterfaceC1400d.a<Object> {

    /* renamed from: c */
    private final InterfaceC1422e.a f6491c;

    /* renamed from: f */
    private final C1423f<?> f6492f;

    /* renamed from: g */
    private int f6493g;

    /* renamed from: h */
    private int f6494h = -1;

    /* renamed from: i */
    private InterfaceC2468b f6495i;

    /* renamed from: j */
    private List<InterfaceC2924n<File, ?>> f6496j;

    /* renamed from: k */
    private int f6497k;

    /* renamed from: l */
    private volatile InterfaceC2924n.a<?> f6498l;

    /* renamed from: m */
    private File f6499m;

    /* renamed from: n */
    private C1438u f6500n;

    C1437t(C1423f<?> c1423f, InterfaceC1422e.a aVar) {
        this.f6492f = c1423f;
        this.f6491c = aVar;
    }

    /* renamed from: a */
    private boolean m7919a() {
        return this.f6497k < this.f6496j.size();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
    /* renamed from: c */
    public void mo7747c(Exception exc) {
        this.f6491c.mo7792b(this.f6500n, exc, this.f6498l.f12818c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    public void cancel() {
        InterfaceC2924n.a<?> aVar = this.f6498l;
        if (aVar != null) {
            aVar.f12818c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d.a
    /* renamed from: d */
    public void mo7748d(Object obj) {
        this.f6491c.mo7793c(this.f6495i, obj, this.f6498l.f12818c, DataSource.RESOURCE_DISK_CACHE, this.f6500n);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e
    /* renamed from: e */
    public boolean mo7827e() {
        List<InterfaceC2468b> m7832c = this.f6492f.m7832c();
        boolean z5 = false;
        if (m7832c.isEmpty()) {
            return false;
        }
        List<Class<?>> m7842m = this.f6492f.m7842m();
        if (m7842m.isEmpty()) {
            if (File.class.equals(this.f6492f.m7846q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f6492f.m7838i() + " to " + this.f6492f.m7846q());
        }
        while (true) {
            if (this.f6496j != null && m7919a()) {
                this.f6498l = null;
                while (!z5 && m7919a()) {
                    List<InterfaceC2924n<File, ?>> list = this.f6496j;
                    int i6 = this.f6497k;
                    this.f6497k = i6 + 1;
                    this.f6498l = list.get(i6).mo14967a(this.f6499m, this.f6492f.m7848s(), this.f6492f.m7835f(), this.f6492f.m7840k());
                    if (this.f6498l != null && this.f6492f.m7849t(this.f6498l.f12818c.mo7734a())) {
                        this.f6498l.f12818c.mo7743f(this.f6492f.m7841l(), this);
                        z5 = true;
                    }
                }
                return z5;
            }
            int i7 = this.f6494h + 1;
            this.f6494h = i7;
            if (i7 >= m7842m.size()) {
                int i8 = this.f6493g + 1;
                this.f6493g = i8;
                if (i8 >= m7832c.size()) {
                    return false;
                }
                this.f6494h = 0;
            }
            InterfaceC2468b interfaceC2468b = m7832c.get(this.f6493g);
            Class<?> cls = m7842m.get(this.f6494h);
            this.f6500n = new C1438u(this.f6492f.m7831b(), interfaceC2468b, this.f6492f.m7844o(), this.f6492f.m7848s(), this.f6492f.m7835f(), this.f6492f.m7847r(cls), cls, this.f6492f.m7840k());
            File mo13772b = this.f6492f.m7833d().mo13772b(this.f6500n);
            this.f6499m = mo13772b;
            if (mo13772b != null) {
                this.f6495i = interfaceC2468b;
                this.f6496j = this.f6492f.m7839j(mo13772b);
                this.f6497k = 0;
            }
        }
    }
}
