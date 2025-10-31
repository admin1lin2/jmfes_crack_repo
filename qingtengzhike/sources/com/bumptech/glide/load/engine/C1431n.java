package com.bumptech.glide.load.engine;

import p045g1.InterfaceC2468b;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: classes.dex */
class C1431n<Z> implements InterfaceC1436s<Z> {

    /* renamed from: c */
    private final boolean f6473c;

    /* renamed from: f */
    private final boolean f6474f;

    /* renamed from: g */
    private final InterfaceC1436s<Z> f6475g;

    /* renamed from: h */
    private final a f6476h;

    /* renamed from: i */
    private final InterfaceC2468b f6477i;

    /* renamed from: j */
    private int f6478j;

    /* renamed from: k */
    private boolean f6479k;

    /* renamed from: com.bumptech.glide.load.engine.n$a */
    interface a {
        /* renamed from: b */
        void mo7868b(InterfaceC2468b interfaceC2468b, C1431n<?> c1431n);
    }

    C1431n(InterfaceC1436s<Z> interfaceC1436s, boolean z5, boolean z6, InterfaceC2468b interfaceC2468b, a aVar) {
        this.f6475g = (InterfaceC1436s) C3505j.m17337d(interfaceC1436s);
        this.f6473c = z5;
        this.f6474f = z6;
        this.f6477i = interfaceC2468b;
        this.f6476h = (a) C3505j.m17337d(aVar);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: a */
    public synchronized void mo7900a() {
        if (this.f6478j > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f6479k) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f6479k = true;
        if (this.f6474f) {
            this.f6475g.mo7900a();
        }
    }

    /* renamed from: b */
    synchronized void m7901b() {
        if (this.f6479k) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f6478j++;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: c */
    public int mo7902c() {
        return this.f6475g.mo7902c();
    }

    /* renamed from: d */
    InterfaceC1436s<Z> m7903d() {
        return this.f6475g;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    /* renamed from: e */
    public Class<Z> mo7904e() {
        return this.f6475g.mo7904e();
    }

    /* renamed from: f */
    boolean m7905f() {
        return this.f6473c;
    }

    /* renamed from: g */
    void m7906g() {
        boolean z5;
        synchronized (this) {
            int i6 = this.f6478j;
            if (i6 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z5 = true;
            int i7 = i6 - 1;
            this.f6478j = i7;
            if (i7 != 0) {
                z5 = false;
            }
        }
        if (z5) {
            this.f6476h.mo7868b(this.f6477i, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1436s
    public Z get() {
        return this.f6475g.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f6473c + ", listener=" + this.f6476h + ", key=" + this.f6477i + ", acquired=" + this.f6478j + ", isRecycled=" + this.f6479k + ", resource=" + this.f6475g + '}';
    }
}
