package p163y1;

import java.security.MessageDigest;
import p045g1.InterfaceC2468b;
import p169z1.C3505j;

/* renamed from: y1.b */
/* loaded from: classes.dex */
public final class C3487b implements InterfaceC2468b {

    /* renamed from: b */
    private final Object f14529b;

    public C3487b(Object obj) {
        this.f14529b = C3505j.m17337d(obj);
    }

    @Override // p045g1.InterfaceC2468b
    /* renamed from: b */
    public void mo7828b(MessageDigest messageDigest) {
        messageDigest.update(this.f14529b.toString().getBytes(InterfaceC2468b.f11859a));
    }

    @Override // p045g1.InterfaceC2468b
    public boolean equals(Object obj) {
        if (obj instanceof C3487b) {
            return this.f14529b.equals(((C3487b) obj).f14529b);
        }
        return false;
    }

    @Override // p045g1.InterfaceC2468b
    public int hashCode() {
        return this.f14529b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f14529b + '}';
    }
}
