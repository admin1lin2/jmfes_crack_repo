package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C1431n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.request.InterfaceC1500f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p003a2.AbstractC0010c;
import p003a2.C0008a;
import p045g1.InterfaceC2468b;
import p073k1.ExecutorServiceC2617a;
import p169z1.C3500e;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.j */
/* loaded from: classes.dex */
class C1427j<R> implements DecodeJob.InterfaceC1412b<R>, C0008a.f {

    /* renamed from: D */
    private static final c f6431D = new c();

    /* renamed from: A */
    private DecodeJob<R> f6432A;

    /* renamed from: B */
    private volatile boolean f6433B;

    /* renamed from: C */
    private boolean f6434C;

    /* renamed from: c */
    final e f6435c;

    /* renamed from: f */
    private final AbstractC0010c f6436f;

    /* renamed from: g */
    private final C1431n.a f6437g;

    /* renamed from: h */
    private final InterfaceC0619e<C1427j<?>> f6438h;

    /* renamed from: i */
    private final c f6439i;

    /* renamed from: j */
    private final InterfaceC1428k f6440j;

    /* renamed from: k */
    private final ExecutorServiceC2617a f6441k;

    /* renamed from: l */
    private final ExecutorServiceC2617a f6442l;

    /* renamed from: m */
    private final ExecutorServiceC2617a f6443m;

    /* renamed from: n */
    private final ExecutorServiceC2617a f6444n;

    /* renamed from: o */
    private final AtomicInteger f6445o;

    /* renamed from: p */
    private InterfaceC2468b f6446p;

    /* renamed from: q */
    private boolean f6447q;

    /* renamed from: r */
    private boolean f6448r;

    /* renamed from: s */
    private boolean f6449s;

    /* renamed from: t */
    private boolean f6450t;

    /* renamed from: u */
    private InterfaceC1436s<?> f6451u;

    /* renamed from: v */
    DataSource f6452v;

    /* renamed from: w */
    private boolean f6453w;

    /* renamed from: x */
    GlideException f6454x;

    /* renamed from: y */
    private boolean f6455y;

    /* renamed from: z */
    C1431n<?> f6456z;

    /* renamed from: com.bumptech.glide.load.engine.j$a */
    private class a implements Runnable {

        /* renamed from: c */
        private final InterfaceC1500f f6457c;

        a(InterfaceC1500f interfaceC1500f) {
            this.f6457c = interfaceC1500f;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6457c.mo8129f()) {
                synchronized (C1427j.this) {
                    if (C1427j.this.f6435c.m7896b(this.f6457c)) {
                        C1427j.this.m7882f(this.f6457c);
                    }
                    C1427j.this.m7885i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$b */
    private class b implements Runnable {

        /* renamed from: c */
        private final InterfaceC1500f f6459c;

        b(InterfaceC1500f interfaceC1500f) {
            this.f6459c = interfaceC1500f;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6459c.mo8129f()) {
                synchronized (C1427j.this) {
                    if (C1427j.this.f6435c.m7896b(this.f6459c)) {
                        C1427j.this.f6456z.m7901b();
                        C1427j.this.m7883g(this.f6459c);
                        C1427j.this.m7891r(this.f6459c);
                    }
                    C1427j.this.m7885i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$c */
    static class c {
        c() {
        }

        /* renamed from: a */
        public <R> C1431n<R> m7893a(InterfaceC1436s<R> interfaceC1436s, boolean z5, InterfaceC2468b interfaceC2468b, C1431n.a aVar) {
            return new C1431n<>(interfaceC1436s, z5, true, interfaceC2468b, aVar);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$d */
    static final class d {

        /* renamed from: a */
        final InterfaceC1500f f6461a;

        /* renamed from: b */
        final Executor f6462b;

        d(InterfaceC1500f interfaceC1500f, Executor executor) {
            this.f6461a = interfaceC1500f;
            this.f6462b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f6461a.equals(((d) obj).f6461a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6461a.hashCode();
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$e */
    static final class e implements Iterable<d> {

        /* renamed from: c */
        private final List<d> f6463c;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> list) {
            this.f6463c = list;
        }

        /* renamed from: d */
        private static d m7894d(InterfaceC1500f interfaceC1500f) {
            return new d(interfaceC1500f, C3500e.m17320a());
        }

        /* renamed from: a */
        void m7895a(InterfaceC1500f interfaceC1500f, Executor executor) {
            this.f6463c.add(new d(interfaceC1500f, executor));
        }

        /* renamed from: b */
        boolean m7896b(InterfaceC1500f interfaceC1500f) {
            return this.f6463c.contains(m7894d(interfaceC1500f));
        }

        /* renamed from: c */
        e m7897c() {
            return new e(new ArrayList(this.f6463c));
        }

        void clear() {
            this.f6463c.clear();
        }

        /* renamed from: e */
        void m7898e(InterfaceC1500f interfaceC1500f) {
            this.f6463c.remove(m7894d(interfaceC1500f));
        }

        boolean isEmpty() {
            return this.f6463c.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f6463c.iterator();
        }

        int size() {
            return this.f6463c.size();
        }
    }

    C1427j(ExecutorServiceC2617a executorServiceC2617a, ExecutorServiceC2617a executorServiceC2617a2, ExecutorServiceC2617a executorServiceC2617a3, ExecutorServiceC2617a executorServiceC2617a4, InterfaceC1428k interfaceC1428k, C1431n.a aVar, InterfaceC0619e<C1427j<?>> interfaceC0619e) {
        this(executorServiceC2617a, executorServiceC2617a2, executorServiceC2617a3, executorServiceC2617a4, interfaceC1428k, aVar, interfaceC0619e, f6431D);
    }

    C1427j(ExecutorServiceC2617a executorServiceC2617a, ExecutorServiceC2617a executorServiceC2617a2, ExecutorServiceC2617a executorServiceC2617a3, ExecutorServiceC2617a executorServiceC2617a4, InterfaceC1428k interfaceC1428k, C1431n.a aVar, InterfaceC0619e<C1427j<?>> interfaceC0619e, c cVar) {
        this.f6435c = new e();
        this.f6436f = AbstractC0010c.m87a();
        this.f6445o = new AtomicInteger();
        this.f6441k = executorServiceC2617a;
        this.f6442l = executorServiceC2617a2;
        this.f6443m = executorServiceC2617a3;
        this.f6444n = executorServiceC2617a4;
        this.f6440j = interfaceC1428k;
        this.f6437g = aVar;
        this.f6438h = interfaceC0619e;
        this.f6439i = cVar;
    }

    /* renamed from: j */
    private ExecutorServiceC2617a m7878j() {
        return this.f6448r ? this.f6443m : this.f6449s ? this.f6444n : this.f6442l;
    }

    /* renamed from: m */
    private boolean m7879m() {
        return this.f6455y || this.f6453w || this.f6433B;
    }

    /* renamed from: q */
    private synchronized void m7880q() {
        if (this.f6446p == null) {
            throw new IllegalArgumentException();
        }
        this.f6435c.clear();
        this.f6446p = null;
        this.f6456z = null;
        this.f6451u = null;
        this.f6455y = false;
        this.f6433B = false;
        this.f6453w = false;
        this.f6434C = false;
        this.f6432A.m7798w(false);
        this.f6432A = null;
        this.f6454x = null;
        this.f6452v = null;
        this.f6438h.mo80a(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC1412b
    /* renamed from: a */
    public void mo7799a(GlideException glideException) {
        synchronized (this) {
            this.f6454x = glideException;
        }
        m7888n();
    }

    /* renamed from: b */
    synchronized void m7881b(InterfaceC1500f interfaceC1500f, Executor executor) {
        Runnable aVar;
        this.f6436f.mo89c();
        this.f6435c.m7895a(interfaceC1500f, executor);
        boolean z5 = true;
        if (this.f6453w) {
            m7886k(1);
            aVar = new b(interfaceC1500f);
        } else if (this.f6455y) {
            m7886k(1);
            aVar = new a(interfaceC1500f);
        } else {
            if (this.f6433B) {
                z5 = false;
            }
            C3505j.m17334a(z5, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC1412b
    /* renamed from: c */
    public void mo7800c(InterfaceC1436s<R> interfaceC1436s, DataSource dataSource, boolean z5) {
        synchronized (this) {
            this.f6451u = interfaceC1436s;
            this.f6452v = dataSource;
            this.f6434C = z5;
        }
        m7889o();
    }

    @Override // p003a2.C0008a.f
    /* renamed from: d */
    public AbstractC0010c mo82d() {
        return this.f6436f;
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC1412b
    /* renamed from: e */
    public void mo7801e(DecodeJob<?> decodeJob) {
        m7878j().execute(decodeJob);
    }

    /* renamed from: f */
    void m7882f(InterfaceC1500f interfaceC1500f) {
        try {
            interfaceC1500f.mo8125a(this.f6454x);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* renamed from: g */
    void m7883g(InterfaceC1500f interfaceC1500f) {
        try {
            interfaceC1500f.mo8126c(this.f6456z, this.f6452v, this.f6434C);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* renamed from: h */
    void m7884h() {
        if (m7879m()) {
            return;
        }
        this.f6433B = true;
        this.f6432A.m7794e();
        this.f6440j.mo7870d(this, this.f6446p);
    }

    /* renamed from: i */
    void m7885i() {
        C1431n<?> c1431n;
        synchronized (this) {
            this.f6436f.mo89c();
            C3505j.m17334a(m7879m(), "Not yet complete!");
            int decrementAndGet = this.f6445o.decrementAndGet();
            C3505j.m17334a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                c1431n = this.f6456z;
                m7880q();
            } else {
                c1431n = null;
            }
        }
        if (c1431n != null) {
            c1431n.m7906g();
        }
    }

    /* renamed from: k */
    synchronized void m7886k(int i6) {
        C1431n<?> c1431n;
        C3505j.m17334a(m7879m(), "Not yet complete!");
        if (this.f6445o.getAndAdd(i6) == 0 && (c1431n = this.f6456z) != null) {
            c1431n.m7901b();
        }
    }

    /* renamed from: l */
    synchronized C1427j<R> m7887l(InterfaceC2468b interfaceC2468b, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f6446p = interfaceC2468b;
        this.f6447q = z5;
        this.f6448r = z6;
        this.f6449s = z7;
        this.f6450t = z8;
        return this;
    }

    /* renamed from: n */
    void m7888n() {
        synchronized (this) {
            this.f6436f.mo89c();
            if (this.f6433B) {
                m7880q();
                return;
            }
            if (this.f6435c.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.f6455y) {
                throw new IllegalStateException("Already failed once");
            }
            this.f6455y = true;
            InterfaceC2468b interfaceC2468b = this.f6446p;
            e m7897c = this.f6435c.m7897c();
            m7886k(m7897c.size() + 1);
            this.f6440j.mo7867a(this, interfaceC2468b, null);
            Iterator<d> it = m7897c.iterator();
            while (it.hasNext()) {
                d next = it.next();
                next.f6462b.execute(new a(next.f6461a));
            }
            m7885i();
        }
    }

    /* renamed from: o */
    void m7889o() {
        synchronized (this) {
            this.f6436f.mo89c();
            if (this.f6433B) {
                this.f6451u.mo7900a();
                m7880q();
                return;
            }
            if (this.f6435c.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.f6453w) {
                throw new IllegalStateException("Already have resource");
            }
            this.f6456z = this.f6439i.m7893a(this.f6451u, this.f6447q, this.f6446p, this.f6437g);
            this.f6453w = true;
            e m7897c = this.f6435c.m7897c();
            m7886k(m7897c.size() + 1);
            this.f6440j.mo7867a(this, this.f6446p, this.f6456z);
            Iterator<d> it = m7897c.iterator();
            while (it.hasNext()) {
                d next = it.next();
                next.f6462b.execute(new b(next.f6461a));
            }
            m7885i();
        }
    }

    /* renamed from: p */
    boolean m7890p() {
        return this.f6450t;
    }

    /* renamed from: r */
    synchronized void m7891r(InterfaceC1500f interfaceC1500f) {
        boolean z5;
        this.f6436f.mo89c();
        this.f6435c.m7898e(interfaceC1500f);
        if (this.f6435c.isEmpty()) {
            m7884h();
            if (!this.f6453w && !this.f6455y) {
                z5 = false;
                if (z5 && this.f6445o.get() == 0) {
                    m7880q();
                }
            }
            z5 = true;
            if (z5) {
                m7880q();
            }
        }
    }

    /* renamed from: s */
    public synchronized void m7892s(DecodeJob<R> decodeJob) {
        this.f6432A = decodeJob;
        (decodeJob.m7790C() ? this.f6441k : m7878j()).execute(decodeJob);
    }
}
