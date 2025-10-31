package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.engine.C1431n;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p045g1.InterfaceC2468b;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.a */
/* loaded from: classes.dex */
final class C1418a {

    /* renamed from: a */
    private final boolean f6351a;

    /* renamed from: b */
    private final Executor f6352b;

    /* renamed from: c */
    final Map<InterfaceC2468b, c> f6353c;

    /* renamed from: d */
    private final ReferenceQueue<C1431n<?>> f6354d;

    /* renamed from: e */
    private C1431n.a f6355e;

    /* renamed from: f */
    private volatile boolean f6356f;

    /* renamed from: com.bumptech.glide.load.engine.a$a */
    class a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        class RunnableC3521a implements Runnable {

            /* renamed from: c */
            final /* synthetic */ Runnable f6357c;

            RunnableC3521a(Runnable runnable) {
                this.f6357c = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f6357c.run();
            }
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC3521a(runnable), "glide-active-resources");
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.a$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1418a.this.m7820b();
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.a$c */
    static final class c extends WeakReference<C1431n<?>> {

        /* renamed from: a */
        final InterfaceC2468b f6360a;

        /* renamed from: b */
        final boolean f6361b;

        /* renamed from: c */
        InterfaceC1436s<?> f6362c;

        c(InterfaceC2468b interfaceC2468b, C1431n<?> c1431n, ReferenceQueue<? super C1431n<?>> referenceQueue, boolean z5) {
            super(c1431n, referenceQueue);
            this.f6360a = (InterfaceC2468b) C3505j.m17337d(interfaceC2468b);
            this.f6362c = (c1431n.m7905f() && z5) ? (InterfaceC1436s) C3505j.m17337d(c1431n.m7903d()) : null;
            this.f6361b = c1431n.m7905f();
        }

        /* renamed from: a */
        void m7825a() {
            this.f6362c = null;
            clear();
        }
    }

    C1418a(boolean z5) {
        this(z5, Executors.newSingleThreadExecutor(new a()));
    }

    C1418a(boolean z5, Executor executor) {
        this.f6353c = new HashMap();
        this.f6354d = new ReferenceQueue<>();
        this.f6351a = z5;
        this.f6352b = executor;
        executor.execute(new b());
    }

    /* renamed from: a */
    synchronized void m7819a(InterfaceC2468b interfaceC2468b, C1431n<?> c1431n) {
        c put = this.f6353c.put(interfaceC2468b, new c(interfaceC2468b, c1431n, this.f6354d, this.f6351a));
        if (put != null) {
            put.m7825a();
        }
    }

    /* renamed from: b */
    void m7820b() {
        while (!this.f6356f) {
            try {
                m7821c((c) this.f6354d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    void m7821c(c cVar) {
        InterfaceC1436s<?> interfaceC1436s;
        synchronized (this) {
            this.f6353c.remove(cVar.f6360a);
            if (cVar.f6361b && (interfaceC1436s = cVar.f6362c) != null) {
                this.f6355e.mo7868b(cVar.f6360a, new C1431n<>(interfaceC1436s, true, false, cVar.f6360a, this.f6355e));
            }
        }
    }

    /* renamed from: d */
    synchronized void m7822d(InterfaceC2468b interfaceC2468b) {
        c remove = this.f6353c.remove(interfaceC2468b);
        if (remove != null) {
            remove.m7825a();
        }
    }

    /* renamed from: e */
    synchronized C1431n<?> m7823e(InterfaceC2468b interfaceC2468b) {
        c cVar = this.f6353c.get(interfaceC2468b);
        if (cVar == null) {
            return null;
        }
        C1431n<?> c1431n = cVar.get();
        if (c1431n == null) {
            m7821c(cVar);
        }
        return c1431n;
    }

    /* renamed from: f */
    void m7824f(C1431n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f6355e = aVar;
            }
        }
    }
}
