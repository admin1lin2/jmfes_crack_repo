package p077k5;

/* renamed from: k5.p */
/* loaded from: classes.dex */
final class C2638p {

    /* renamed from: a */
    final Object f12406a;

    /* renamed from: b */
    final C2636n f12407b;

    /* renamed from: c */
    volatile boolean f12408c = true;

    C2638p(Object obj, C2636n c2636n) {
        this.f12406a = obj;
        this.f12407b = c2636n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2638p)) {
            return false;
        }
        C2638p c2638p = (C2638p) obj;
        return this.f12406a == c2638p.f12406a && this.f12407b.equals(c2638p.f12407b);
    }

    public int hashCode() {
        return this.f12406a.hashCode() + this.f12407b.f12393f.hashCode();
    }
}
