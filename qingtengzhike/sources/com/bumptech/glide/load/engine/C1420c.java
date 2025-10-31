package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import p045g1.InterfaceC2468b;

/* renamed from: com.bumptech.glide.load.engine.c */
/* loaded from: classes.dex */
final class C1420c implements InterfaceC2468b {

    /* renamed from: b */
    private final InterfaceC2468b f6372b;

    /* renamed from: c */
    private final InterfaceC2468b f6373c;

    C1420c(InterfaceC2468b interfaceC2468b, InterfaceC2468b interfaceC2468b2) {
        this.f6372b = interfaceC2468b;
        this.f6373c = interfaceC2468b2;
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        this.f6372b.mo7828b(messageDigest);
        this.f6373c.mo7828b(messageDigest);
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (!(obj instanceof C1420c)) {
            return false;
        }
        C1420c c1420c = (C1420c) obj;
        return this.f6372b.equals(c1420c.f6372b) && this.f6373c.equals(c1420c.f6373c);
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        return (this.f6372b.hashCode() * 31) + this.f6373c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f6372b + ", signature=" + this.f6373c + '}';
    }
}
