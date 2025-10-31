package p077k5;

/* renamed from: k5.a */
/* loaded from: classes.dex */
class RunnableC2623a implements Runnable, InterfaceC2633k {

    /* renamed from: c */
    private final C2632j f12324c = new C2632j();

    /* renamed from: f */
    private final C2625c f12325f;

    RunnableC2623a(C2625c c2625c) {
        this.f12325f = c2625c;
    }

    @Override // p077k5.InterfaceC2633k
    /* renamed from: a */
    public void mo13924a(C2638p c2638p, Object obj) {
        this.f12324c.m13955a(C2631i.m13953a(c2638p, obj));
        this.f12325f.m13936d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C2631i m13956b = this.f12324c.m13956b();
        if (m13956b == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f12325f.m13938g(m13956b);
    }
}
