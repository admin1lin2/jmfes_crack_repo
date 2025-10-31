package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2473g;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: classes.dex */
class C1429l implements InterfaceC2468b {

    /* renamed from: b */
    private final Object f6464b;

    /* renamed from: c */
    private final int f6465c;

    /* renamed from: d */
    private final int f6466d;

    /* renamed from: e */
    private final Class<?> f6467e;

    /* renamed from: f */
    private final Class<?> f6468f;

    /* renamed from: g */
    private final InterfaceC2468b f6469g;

    /* renamed from: h */
    private final Map<Class<?>, InterfaceC2473g<?>> f6470h;

    /* renamed from: i */
    private final C2470d f6471i;

    /* renamed from: j */
    private int f6472j;

    C1429l(Object obj, InterfaceC2468b interfaceC2468b, int i6, int i7, Map<Class<?>, InterfaceC2473g<?>> map, Class<?> cls, Class<?> cls2, C2470d c2470d) {
        this.f6464b = C3505j.m17337d(obj);
        this.f6469g = (InterfaceC2468b) C3505j.m17338e(interfaceC2468b, "Signature must not be null");
        this.f6465c = i6;
        this.f6466d = i7;
        this.f6470h = (Map) C3505j.m17337d(map);
        this.f6467e = (Class) C3505j.m17338e(cls, "Resource class must not be null");
        this.f6468f = (Class) C3505j.m17338e(cls2, "Transcode class must not be null");
        this.f6471i = (C2470d) C3505j.m17337d(c2470d);
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (!(obj instanceof C1429l)) {
            return false;
        }
        C1429l c1429l = (C1429l) obj;
        return this.f6464b.equals(c1429l.f6464b) && this.f6469g.equals(c1429l.f6469g) && this.f6466d == c1429l.f6466d && this.f6465c == c1429l.f6465c && this.f6470h.equals(c1429l.f6470h) && this.f6467e.equals(c1429l.f6467e) && this.f6468f.equals(c1429l.f6468f) && this.f6471i.equals(c1429l.f6471i);
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        if (this.f6472j == 0) {
            int hashCode = this.f6464b.hashCode();
            this.f6472j = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.f6469g.hashCode()) * 31) + this.f6465c) * 31) + this.f6466d;
            this.f6472j = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.f6470h.hashCode();
            this.f6472j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f6467e.hashCode();
            this.f6472j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f6468f.hashCode();
            this.f6472j = hashCode5;
            this.f6472j = (hashCode5 * 31) + this.f6471i.hashCode();
        }
        return this.f6472j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f6464b + ", width=" + this.f6465c + ", height=" + this.f6466d + ", resourceClass=" + this.f6467e + ", transcodeClass=" + this.f6468f + ", signature=" + this.f6469g + ", hashCode=" + this.f6472j + ", transformations=" + this.f6470h + ", options=" + this.f6471i + '}';
    }
}
