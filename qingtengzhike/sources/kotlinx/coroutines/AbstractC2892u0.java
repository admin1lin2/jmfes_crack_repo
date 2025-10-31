package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.AbstractC2889t0;

/* renamed from: kotlinx.coroutines.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC2892u0 extends AbstractC2869s0 {
    /* renamed from: P */
    protected abstract Thread mo14476P();

    /* renamed from: Q */
    protected void mo14586Q(long j6, AbstractC2889t0.a aVar) {
        RunnableC2802h0.f12590k.m14937c0(j6, aVar);
    }

    /* renamed from: R */
    protected final void m14941R() {
        Thread mo14476P = mo14476P();
        if (Thread.currentThread() != mo14476P) {
            C2762c.m14469a();
            LockSupport.unpark(mo14476P);
        }
    }
}
