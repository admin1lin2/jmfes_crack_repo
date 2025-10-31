package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.AbstractC2889t0;
import p124r4.C3308f;

/* renamed from: kotlinx.coroutines.h0 */
/* loaded from: classes.dex */
public final class RunnableC2802h0 extends AbstractC2889t0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: k */
    public static final RunnableC2802h0 f12590k;

    /* renamed from: l */
    private static final long f12591l;

    static {
        Long l6;
        RunnableC2802h0 runnableC2802h0 = new RunnableC2802h0();
        f12590k = runnableC2802h0;
        AbstractC2869s0.m14858L(runnableC2802h0, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l6 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l6 = 1000L;
        }
        f12591l = timeUnit.toNanos(l6.longValue());
    }

    private RunnableC2802h0() {
    }

    /* renamed from: g0 */
    private final synchronized void m14580g0() {
        if (m14583j0()) {
            debugStatus = 3;
            m14936b0();
            notifyAll();
        }
    }

    /* renamed from: h0 */
    private final synchronized Thread m14581h0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* renamed from: i0 */
    private final boolean m14582i0() {
        return debugStatus == 4;
    }

    /* renamed from: j0 */
    private final boolean m14583j0() {
        int i6 = debugStatus;
        return i6 == 2 || i6 == 3;
    }

    /* renamed from: k0 */
    private final synchronized boolean m14584k0() {
        if (m14583j0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    /* renamed from: l0 */
    private final void m14585l0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.AbstractC2892u0
    /* renamed from: P */
    protected Thread mo14476P() {
        Thread thread = _thread;
        return thread == null ? m14581h0() : thread;
    }

    @Override // kotlinx.coroutines.AbstractC2892u0
    /* renamed from: Q */
    protected void mo14586Q(long j6, AbstractC2889t0.a aVar) {
        m14585l0();
    }

    @Override // kotlinx.coroutines.AbstractC2889t0
    /* renamed from: V */
    public void mo14587V(Runnable runnable) {
        if (m14582i0()) {
            m14585l0();
        }
        super.mo14587V(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean m14934Y;
        C2899w1.f12758a.m14955c(this);
        C2762c.m14469a();
        try {
            if (!m14584k0()) {
                if (m14934Y) {
                    return;
                } else {
                    return;
                }
            }
            long j6 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long m14935Z = m14935Z();
                if (m14935Z == Long.MAX_VALUE) {
                    C2762c.m14469a();
                    long nanoTime = System.nanoTime();
                    if (j6 == Long.MAX_VALUE) {
                        j6 = f12591l + nanoTime;
                    }
                    long j7 = j6 - nanoTime;
                    if (j7 <= 0) {
                        _thread = null;
                        m14580g0();
                        C2762c.m14469a();
                        if (m14934Y()) {
                            return;
                        }
                        mo14476P();
                        return;
                    }
                    m14935Z = C3308f.m16646e(m14935Z, j7);
                } else {
                    j6 = Long.MAX_VALUE;
                }
                if (m14935Z > 0) {
                    if (m14583j0()) {
                        _thread = null;
                        m14580g0();
                        C2762c.m14469a();
                        if (m14934Y()) {
                            return;
                        }
                        mo14476P();
                        return;
                    }
                    C2762c.m14469a();
                    LockSupport.parkNanos(this, m14935Z);
                }
            }
        } finally {
            _thread = null;
            m14580g0();
            C2762c.m14469a();
            if (!m14934Y()) {
                mo14476P();
            }
        }
    }

    @Override // kotlinx.coroutines.AbstractC2889t0, kotlinx.coroutines.AbstractC2869s0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
