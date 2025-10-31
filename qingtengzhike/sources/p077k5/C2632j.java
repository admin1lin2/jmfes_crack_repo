package p077k5;

/* renamed from: k5.j */
/* loaded from: classes.dex */
final class C2632j {

    /* renamed from: a */
    private C2631i f12382a;

    /* renamed from: b */
    private C2631i f12383b;

    C2632j() {
    }

    /* renamed from: a */
    synchronized void m13955a(C2631i c2631i) {
        try {
            if (c2631i == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C2631i c2631i2 = this.f12383b;
            if (c2631i2 != null) {
                c2631i2.f12381c = c2631i;
                this.f12383b = c2631i;
            } else {
                if (this.f12382a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f12383b = c2631i;
                this.f12382a = c2631i;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    synchronized C2631i m13956b() {
        C2631i c2631i;
        c2631i = this.f12382a;
        if (c2631i != null) {
            C2631i c2631i2 = c2631i.f12381c;
            this.f12382a = c2631i2;
            if (c2631i2 == null) {
                this.f12383b = null;
            }
        }
        return c2631i;
    }

    /* renamed from: c */
    synchronized C2631i m13957c(int i6) {
        if (this.f12382a == null) {
            wait(i6);
        }
        return m13956b();
    }
}
