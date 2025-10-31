package p077k5;

import java.util.logging.Level;

/* renamed from: k5.b */
/* loaded from: classes.dex */
final class RunnableC2624b implements Runnable, InterfaceC2633k {

    /* renamed from: c */
    private final C2632j f12326c = new C2632j();

    /* renamed from: f */
    private final C2625c f12327f;

    /* renamed from: g */
    private volatile boolean f12328g;

    RunnableC2624b(C2625c c2625c) {
        this.f12327f = c2625c;
    }

    @Override // p077k5.InterfaceC2633k
    /* renamed from: a */
    public void mo13924a(C2638p c2638p, Object obj) {
        C2631i m13953a = C2631i.m13953a(c2638p, obj);
        synchronized (this) {
            this.f12326c.m13955a(m13953a);
            if (!this.f12328g) {
                this.f12328g = true;
                this.f12327f.m13936d().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                C2631i m13957c = this.f12326c.m13957c(1000);
                if (m13957c == null) {
                    synchronized (this) {
                        m13957c = this.f12326c.m13956b();
                        if (m13957c == null) {
                            return;
                        }
                    }
                }
                this.f12327f.m13938g(m13957c);
            } catch (InterruptedException e6) {
                this.f12327f.m13937e().mo13948b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e6);
                return;
            } finally {
                this.f12328g = false;
            }
        }
    }
}
