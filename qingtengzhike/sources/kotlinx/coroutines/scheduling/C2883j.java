package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.C2799g0;

/* renamed from: kotlinx.coroutines.scheduling.j */
/* loaded from: classes.dex */
public final class C2883j extends AbstractRunnableC2880g {

    /* renamed from: g */
    public final Runnable f12729g;

    public C2883j(Runnable runnable, long j6, InterfaceC2881h interfaceC2881h) {
        super(j6, interfaceC2881h);
        this.f12729g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f12729g.run();
        } finally {
            this.f12727f.mo14909a();
        }
    }

    public String toString() {
        return "Task[" + C2799g0.m14565a(this.f12729g) + '@' + C2799g0.m14566b(this.f12729g) + ", " + this.f12726c + ", " + this.f12727f + ']';
    }
}
