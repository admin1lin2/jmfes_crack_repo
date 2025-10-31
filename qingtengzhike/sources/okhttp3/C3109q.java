package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.connection.C3092e;
import p041f4.C2449h;
import p160x4.C3479d;

/* renamed from: okhttp3.q */
/* loaded from: classes.dex */
public final class C3109q {

    /* renamed from: c */
    private Runnable f13703c;

    /* renamed from: d */
    private ExecutorService f13704d;

    /* renamed from: a */
    private int f13701a = 64;

    /* renamed from: b */
    private int f13702b = 5;

    /* renamed from: e */
    private final ArrayDeque<C3092e.a> f13705e = new ArrayDeque<>();

    /* renamed from: f */
    private final ArrayDeque<C3092e.a> f13706f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<C3092e> f13707g = new ArrayDeque<>();

    /* renamed from: c */
    private final C3092e.a m15768c(String str) {
        Iterator<C3092e.a> it = this.f13706f.iterator();
        while (it.hasNext()) {
            C3092e.a next = it.next();
            if (C2706h.m14200a(next.m15550d(), str)) {
                return next;
            }
        }
        Iterator<C3092e.a> it2 = this.f13705e.iterator();
        while (it2.hasNext()) {
            C3092e.a next2 = it2.next();
            if (C2706h.m14200a(next2.m15550d(), str)) {
                return next2;
            }
        }
        return null;
    }

    /* renamed from: d */
    private final <T> void m15769d(Deque<T> deque, T t5) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t5)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f13703c;
            C2449h c2449h = C2449h.f11828a;
        }
        if (m15770f() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: f */
    private final boolean m15770f() {
        int i6;
        boolean z5;
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<C3092e.a> it = this.f13705e.iterator();
            C2706h.m14204e(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                C3092e.a asyncCall = it.next();
                if (this.f13706f.size() >= this.f13701a) {
                    break;
                }
                if (asyncCall.m15549c().get() < this.f13702b) {
                    it.remove();
                    asyncCall.m15549c().incrementAndGet();
                    C2706h.m14204e(asyncCall, "asyncCall");
                    arrayList.add(asyncCall);
                    this.f13706f.add(asyncCall);
                }
            }
            z5 = m15774g() > 0;
            C2449h c2449h = C2449h.f11828a;
        }
        int size = arrayList.size();
        for (i6 = 0; i6 < size; i6++) {
            ((C3092e.a) arrayList.get(i6)).m15547a(m15772b());
        }
        return z5;
    }

    /* renamed from: a */
    public final void m15771a(C3092e.a call) {
        C3092e.a m15768c;
        C2706h.m14205f(call, "call");
        synchronized (this) {
            this.f13705e.add(call);
            if (!call.m15548b().m15535o() && (m15768c = m15768c(call.m15550d())) != null) {
                call.m15551e(m15768c);
            }
            C2449h c2449h = C2449h.f11828a;
        }
        m15770f();
    }

    /* renamed from: b */
    public final synchronized ExecutorService m15772b() {
        ExecutorService executorService;
        if (this.f13704d == null) {
            this.f13704d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C3479d.m17136L(C3479d.f14481i + " Dispatcher", false));
        }
        executorService = this.f13704d;
        C2706h.m14202c(executorService);
        return executorService;
    }

    /* renamed from: e */
    public final void m15773e(C3092e.a call) {
        C2706h.m14205f(call, "call");
        call.m15549c().decrementAndGet();
        m15769d(this.f13706f, call);
    }

    /* renamed from: g */
    public final synchronized int m15774g() {
        return this.f13706f.size() + this.f13707g.size();
    }
}
