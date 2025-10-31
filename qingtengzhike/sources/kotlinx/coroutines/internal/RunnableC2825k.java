package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.C2805i0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC2842j0;

/* renamed from: kotlinx.coroutines.internal.k */
/* loaded from: classes.dex */
public final class RunnableC2825k extends CoroutineDispatcher implements Runnable, InterfaceC2842j0 {

    /* renamed from: f */
    private final CoroutineDispatcher f12627f;

    /* renamed from: g */
    private final int f12628g;

    /* renamed from: h */
    private final /* synthetic */ InterfaceC2842j0 f12629h;

    /* renamed from: i */
    private final C2829o<Runnable> f12630i;

    /* renamed from: j */
    private final Object f12631j;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC2825k(CoroutineDispatcher coroutineDispatcher, int i6) {
        this.f12627f = coroutineDispatcher;
        this.f12628g = i6;
        InterfaceC2842j0 interfaceC2842j0 = coroutineDispatcher instanceof InterfaceC2842j0 ? (InterfaceC2842j0) coroutineDispatcher : null;
        this.f12629h = interfaceC2842j0 == null ? C2805i0.m14588a() : interfaceC2842j0;
        this.f12630i = new C2829o<>(false);
        this.f12631j = new Object();
    }

    /* renamed from: G */
    private final boolean m14682G(Runnable runnable) {
        this.f12630i.m14687a(runnable);
        return this.runningWorkers >= this.f12628g;
    }

    /* renamed from: H */
    private final boolean m14683H() {
        synchronized (this.f12631j) {
            if (this.runningWorkers >= this.f12628g) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: D */
    public void mo14454D(CoroutineContext coroutineContext, Runnable runnable) {
        if (!m14682G(runnable) && m14683H()) {
            this.f12627f.mo14454D(this, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        r1 = r4.f12631j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r4.f12630i.m14689c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = p041f4.C2449h.f11828a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            kotlinx.coroutines.internal.o<java.lang.Runnable> r2 = r4.f12630i
            java.lang.Object r2 = r2.m14690d()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            if (r2 == 0) goto L2a
            r2.run()     // Catch: java.lang.Throwable -> L10
            goto L16
        L10:
            r2 = move-exception
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.C2766d0.m14472a(r3, r2)
        L16:
            int r1 = r1 + 1
            r2 = 16
            if (r1 < r2) goto L2
            kotlinx.coroutines.CoroutineDispatcher r2 = r4.f12627f
            boolean r2 = r2.mo14455E(r4)
            if (r2 == 0) goto L2
            kotlinx.coroutines.CoroutineDispatcher r0 = r4.f12627f
            r0.mo14454D(r4, r4)
            return
        L2a:
            java.lang.Object r1 = r4.f12631j
            monitor-enter(r1)
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + (-1)
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            kotlinx.coroutines.internal.o<java.lang.Runnable> r2 = r4.f12630i     // Catch: java.lang.Throwable -> L47
            int r2 = r2.m14689c()     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L3d
            monitor-exit(r1)
            return
        L3d:
            int r2 = r4.runningWorkers     // Catch: java.lang.Throwable -> L47
            int r2 = r2 + 1
            r4.runningWorkers = r2     // Catch: java.lang.Throwable -> L47
            f4.h r2 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            goto L1
        L47:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.RunnableC2825k.run():void");
    }
}
