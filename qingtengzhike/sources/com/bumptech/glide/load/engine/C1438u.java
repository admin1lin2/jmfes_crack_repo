package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2473g;
import p059i1.InterfaceC2522b;
import p169z1.C3502g;
import p169z1.C3506k;

/* renamed from: com.bumptech.glide.load.engine.u */
/* loaded from: classes.dex */
final class C1438u implements InterfaceC2468b {

    /* renamed from: j */
    private static final C3502g<Class<?>, byte[]> f6501j = new C3502g<>(50);

    /* renamed from: b */
    private final InterfaceC2522b f6502b;

    /* renamed from: c */
    private final InterfaceC2468b f6503c;

    /* renamed from: d */
    private final InterfaceC2468b f6504d;

    /* renamed from: e */
    private final int f6505e;

    /* renamed from: f */
    private final int f6506f;

    /* renamed from: g */
    private final Class<?> f6507g;

    /* renamed from: h */
    private final C2470d f6508h;

    /* renamed from: i */
    private final InterfaceC2473g<?> f6509i;

    C1438u(InterfaceC2522b interfaceC2522b, InterfaceC2468b interfaceC2468b, InterfaceC2468b interfaceC2468b2, int i6, int i7, InterfaceC2473g<?> interfaceC2473g, Class<?> cls, C2470d c2470d) {
        this.f6502b = interfaceC2522b;
        this.f6503c = interfaceC2468b;
        this.f6504d = interfaceC2468b2;
        this.f6505e = i6;
        this.f6506f = i7;
        this.f6509i = interfaceC2473g;
        this.f6507g = cls;
        this.f6508h = c2470d;
    }

    /* renamed from: c */
    private byte[] m7920c() {
        C3502g<Class<?>, byte[]> c3502g = f6501j;
        byte[] m17326g = c3502g.m17326g(this.f6507g);
        if (m17326g != null) {
            return m17326g;
        }
        byte[] bytes = this.f6507g.getName().getBytes(InterfaceC2468b.f11859a);
        c3502g.m17328k(this.f6507g, bytes);
        return bytes;
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f6502b.mo13418c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f6505e).putInt(this.f6506f).array();
        this.f6504d.mo7828b(messageDigest);
        this.f6503c.mo7828b(messageDigest);
        messageDigest.update(bArr);
        InterfaceC2473g<?> interfaceC2473g = this.f6509i;
        if (interfaceC2473g != null) {
            interfaceC2473g.mo7828b(messageDigest);
        }
        this.f6508h.mo7828b(messageDigest);
        messageDigest.update(m7920c());
        this.f6502b.put(bArr);
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (!(obj instanceof C1438u)) {
            return false;
        }
        C1438u c1438u = (C1438u) obj;
        return this.f6506f == c1438u.f6506f && this.f6505e == c1438u.f6505e && C3506k.m17341c(this.f6509i, c1438u.f6509i) && this.f6507g.equals(c1438u.f6507g) && this.f6503c.equals(c1438u.f6503c) && this.f6504d.equals(c1438u.f6504d) && this.f6508h.equals(c1438u.f6508h);
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        int hashCode = (((((this.f6503c.hashCode() * 31) + this.f6504d.hashCode()) * 31) + this.f6505e) * 31) + this.f6506f;
        InterfaceC2473g<?> interfaceC2473g = this.f6509i;
        if (interfaceC2473g != null) {
            hashCode = (hashCode * 31) + interfaceC2473g.hashCode();
        }
        return (((hashCode * 31) + this.f6507g.hashCode()) * 31) + this.f6508h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f6503c + ", signature=" + this.f6504d + ", width=" + this.f6505e + ", height=" + this.f6506f + ", decodedResourceClass=" + this.f6507g + ", transformation='" + this.f6509i + "', options=" + this.f6508h + '}';
    }
}
