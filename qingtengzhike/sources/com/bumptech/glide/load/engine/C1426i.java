package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.C1390d;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C1431n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.request.InterfaceC1500f;
import java.util.Map;
import java.util.concurrent.Executor;
import p003a2.C0008a;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2473g;
import p066j1.C2592b;
import p066j1.InterfaceC2591a;
import p066j1.InterfaceC2598h;
import p073k1.ExecutorServiceC2617a;
import p169z1.C3501f;
import p169z1.C3505j;

/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: classes.dex */
public class C1426i implements InterfaceC1428k, InterfaceC2598h.a, C1431n.a {

    /* renamed from: i */
    private static final boolean f6405i = Log.isLoggable("Engine", 2);

    /* renamed from: a */
    private final C1433p f6406a;

    /* renamed from: b */
    private final C1430m f6407b;

    /* renamed from: c */
    private final InterfaceC2598h f6408c;

    /* renamed from: d */
    private final b f6409d;

    /* renamed from: e */
    private final C1439v f6410e;

    /* renamed from: f */
    private final c f6411f;

    /* renamed from: g */
    private final a f6412g;

    /* renamed from: h */
    private final C1418a f6413h;

    /* renamed from: com.bumptech.glide.load.engine.i$a */
    static class a {

        /* renamed from: a */
        final DecodeJob.InterfaceC1415e f6414a;

        /* renamed from: b */
        final InterfaceC0619e<DecodeJob<?>> f6415b = C0008a.m73d(150, new C3522a());

        /* renamed from: c */
        private int f6416c;

        /* renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        class C3522a implements C0008a.d<DecodeJob<?>> {
            C3522a() {
            }

            @Override // p003a2.C0008a.d
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> mo77a() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f6414a, aVar.f6415b);
            }
        }

        a(DecodeJob.InterfaceC1415e interfaceC1415e) {
            this.f6414a = interfaceC1415e;
        }

        /* renamed from: a */
        <R> DecodeJob<R> m7873a(C1390d c1390d, Object obj, C1429l c1429l, InterfaceC2468b interfaceC2468b, int i6, int i7, Class<?> cls, Class<R> cls2, Priority priority, AbstractC1425h abstractC1425h, Map<Class<?>, InterfaceC2473g<?>> map, boolean z5, boolean z6, boolean z7, C2470d c2470d, DecodeJob.InterfaceC1412b<R> interfaceC1412b) {
            DecodeJob decodeJob = (DecodeJob) C3505j.m17337d(this.f6415b.mo81b());
            int i8 = this.f6416c;
            this.f6416c = i8 + 1;
            return decodeJob.m7796n(c1390d, obj, c1429l, interfaceC2468b, i6, i7, cls, cls2, priority, abstractC1425h, map, z5, z6, z7, c2470d, interfaceC1412b, i8);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$b */
    static class b {

        /* renamed from: a */
        final ExecutorServiceC2617a f6418a;

        /* renamed from: b */
        final ExecutorServiceC2617a f6419b;

        /* renamed from: c */
        final ExecutorServiceC2617a f6420c;

        /* renamed from: d */
        final ExecutorServiceC2617a f6421d;

        /* renamed from: e */
        final InterfaceC1428k f6422e;

        /* renamed from: f */
        final C1431n.a f6423f;

        /* renamed from: g */
        final InterfaceC0619e<C1427j<?>> f6424g = C0008a.m73d(150, new a());

        /* renamed from: com.bumptech.glide.load.engine.i$b$a */
        class a implements C0008a.d<C1427j<?>> {
            a() {
            }

            @Override // p003a2.C0008a.d
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C1427j<?> mo77a() {
                b bVar = b.this;
                return new C1427j<>(bVar.f6418a, bVar.f6419b, bVar.f6420c, bVar.f6421d, bVar.f6422e, bVar.f6423f, bVar.f6424g);
            }
        }

        b(ExecutorServiceC2617a executorServiceC2617a, ExecutorServiceC2617a executorServiceC2617a2, ExecutorServiceC2617a executorServiceC2617a3, ExecutorServiceC2617a executorServiceC2617a4, InterfaceC1428k interfaceC1428k, C1431n.a aVar) {
            this.f6418a = executorServiceC2617a;
            this.f6419b = executorServiceC2617a2;
            this.f6420c = executorServiceC2617a3;
            this.f6421d = executorServiceC2617a4;
            this.f6422e = interfaceC1428k;
            this.f6423f = aVar;
        }

        /* renamed from: a */
        <R> C1427j<R> m7875a(InterfaceC2468b interfaceC2468b, boolean z5, boolean z6, boolean z7, boolean z8) {
            return ((C1427j) C3505j.m17337d(this.f6424g.mo81b())).m7887l(interfaceC2468b, z5, z6, z7, z8);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$c */
    private static class c implements DecodeJob.InterfaceC1415e {

        /* renamed from: a */
        private final InterfaceC2591a.a f6426a;

        /* renamed from: b */
        private volatile InterfaceC2591a f6427b;

        c(InterfaceC2591a.a aVar) {
            this.f6426a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC1415e
        /* renamed from: a */
        public InterfaceC2591a mo7807a() {
            if (this.f6427b == null) {
                synchronized (this) {
                    if (this.f6427b == null) {
                        this.f6427b = this.f6426a.build();
                    }
                    if (this.f6427b == null) {
                        this.f6427b = new C2592b();
                    }
                }
            }
            return this.f6427b;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$d */
    public class d {

        /* renamed from: a */
        private final C1427j<?> f6428a;

        /* renamed from: b */
        private final InterfaceC1500f f6429b;

        d(InterfaceC1500f interfaceC1500f, C1427j<?> c1427j) {
            this.f6429b = interfaceC1500f;
            this.f6428a = c1427j;
        }

        /* renamed from: a */
        public void m7877a() {
            synchronized (C1426i.this) {
                this.f6428a.m7891r(this.f6429b);
            }
        }
    }

    C1426i(InterfaceC2598h interfaceC2598h, InterfaceC2591a.a aVar, ExecutorServiceC2617a executorServiceC2617a, ExecutorServiceC2617a executorServiceC2617a2, ExecutorServiceC2617a executorServiceC2617a3, ExecutorServiceC2617a executorServiceC2617a4, C1433p c1433p, C1430m c1430m, C1418a c1418a, b bVar, a aVar2, C1439v c1439v, boolean z5) {
        this.f6408c = interfaceC2598h;
        c cVar = new c(aVar);
        this.f6411f = cVar;
        C1418a c1418a2 = c1418a == null ? new C1418a(z5) : c1418a;
        this.f6413h = c1418a2;
        c1418a2.m7824f(this);
        this.f6407b = c1430m == null ? new C1430m() : c1430m;
        this.f6406a = c1433p == null ? new C1433p() : c1433p;
        this.f6409d = bVar == null ? new b(executorServiceC2617a, executorServiceC2617a2, executorServiceC2617a3, executorServiceC2617a4, this, this) : bVar;
        this.f6412g = aVar2 == null ? new a(cVar) : aVar2;
        this.f6410e = c1439v == null ? new C1439v() : c1439v;
        interfaceC2598h.mo13781c(this);
    }

    public C1426i(InterfaceC2598h interfaceC2598h, InterfaceC2591a.a aVar, ExecutorServiceC2617a executorServiceC2617a, ExecutorServiceC2617a executorServiceC2617a2, ExecutorServiceC2617a executorServiceC2617a3, ExecutorServiceC2617a executorServiceC2617a4, boolean z5) {
        this(interfaceC2598h, aVar, executorServiceC2617a, executorServiceC2617a2, executorServiceC2617a3, executorServiceC2617a4, null, null, null, null, null, null, z5);
    }

    /* renamed from: e */
    private C1431n<?> m7861e(InterfaceC2468b interfaceC2468b) {
        InterfaceC1436s<?> mo13782d = this.f6408c.mo13782d(interfaceC2468b);
        if (mo13782d == null) {
            return null;
        }
        return mo13782d instanceof C1431n ? (C1431n) mo13782d : new C1431n<>(mo13782d, true, true, interfaceC2468b, this);
    }

    /* renamed from: g */
    private C1431n<?> m7862g(InterfaceC2468b interfaceC2468b) {
        C1431n<?> m7823e = this.f6413h.m7823e(interfaceC2468b);
        if (m7823e != null) {
            m7823e.m7901b();
        }
        return m7823e;
    }

    /* renamed from: h */
    private C1431n<?> m7863h(InterfaceC2468b interfaceC2468b) {
        C1431n<?> m7861e = m7861e(interfaceC2468b);
        if (m7861e != null) {
            m7861e.m7901b();
            this.f6413h.m7819a(interfaceC2468b, m7861e);
        }
        return m7861e;
    }

    /* renamed from: i */
    private C1431n<?> m7864i(C1429l c1429l, boolean z5, long j6) {
        if (!z5) {
            return null;
        }
        C1431n<?> m7862g = m7862g(c1429l);
        if (m7862g != null) {
            if (f6405i) {
                m7865j("Loaded resource from active resources", j6, c1429l);
            }
            return m7862g;
        }
        C1431n<?> m7863h = m7863h(c1429l);
        if (m7863h == null) {
            return null;
        }
        if (f6405i) {
            m7865j("Loaded resource from cache", j6, c1429l);
        }
        return m7863h;
    }

    /* renamed from: j */
    private static void m7865j(String str, long j6, InterfaceC2468b interfaceC2468b) {
        Log.v("Engine", str + " in " + C3501f.m17322a(j6) + "ms, key: " + interfaceC2468b);
    }

    /* renamed from: l */
    private <R> d m7866l(C1390d c1390d, Object obj, InterfaceC2468b interfaceC2468b, int i6, int i7, Class<?> cls, Class<R> cls2, Priority priority, AbstractC1425h abstractC1425h, Map<Class<?>, InterfaceC2473g<?>> map, boolean z5, boolean z6, C2470d c2470d, boolean z7, boolean z8, boolean z9, boolean z10, InterfaceC1500f interfaceC1500f, Executor executor, C1429l c1429l, long j6) {
        C1427j<?> m7909a = this.f6406a.m7909a(c1429l, z10);
        if (m7909a != null) {
            m7909a.m7881b(interfaceC1500f, executor);
            if (f6405i) {
                m7865j("Added to existing load", j6, c1429l);
            }
            return new d(interfaceC1500f, m7909a);
        }
        C1427j<R> m7875a = this.f6409d.m7875a(c1429l, z7, z8, z9, z10);
        DecodeJob<R> m7873a = this.f6412g.m7873a(c1390d, obj, c1429l, interfaceC2468b, i6, i7, cls, cls2, priority, abstractC1425h, map, z5, z6, z10, c2470d, m7875a);
        this.f6406a.m7910c(c1429l, m7875a);
        m7875a.m7881b(interfaceC1500f, executor);
        m7875a.m7892s(m7873a);
        if (f6405i) {
            m7865j("Started new load", j6, c1429l);
        }
        return new d(interfaceC1500f, m7875a);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1428k
    /* renamed from: a */
    public synchronized void mo7867a(C1427j<?> c1427j, InterfaceC2468b interfaceC2468b, C1431n<?> c1431n) {
        if (c1431n != null) {
            if (c1431n.m7905f()) {
                this.f6413h.m7819a(interfaceC2468b, c1431n);
            }
        }
        this.f6406a.m7911d(interfaceC2468b, c1427j);
    }

    @Override // com.bumptech.glide.load.engine.C1431n.a
    /* renamed from: b */
    public void mo7868b(InterfaceC2468b interfaceC2468b, C1431n<?> c1431n) {
        this.f6413h.m7822d(interfaceC2468b);
        if (c1431n.m7905f()) {
            this.f6408c.mo13783e(interfaceC2468b, c1431n);
        } else {
            this.f6410e.m7921a(c1431n, false);
        }
    }

    @Override // p066j1.InterfaceC2598h.a
    /* renamed from: c */
    public void mo7869c(InterfaceC1436s<?> interfaceC1436s) {
        this.f6410e.m7921a(interfaceC1436s, true);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1428k
    /* renamed from: d */
    public synchronized void mo7870d(C1427j<?> c1427j, InterfaceC2468b interfaceC2468b) {
        this.f6406a.m7911d(interfaceC2468b, c1427j);
    }

    /* renamed from: f */
    public <R> d m7871f(C1390d c1390d, Object obj, InterfaceC2468b interfaceC2468b, int i6, int i7, Class<?> cls, Class<R> cls2, Priority priority, AbstractC1425h abstractC1425h, Map<Class<?>, InterfaceC2473g<?>> map, boolean z5, boolean z6, C2470d c2470d, boolean z7, boolean z8, boolean z9, boolean z10, InterfaceC1500f interfaceC1500f, Executor executor) {
        long m17323b = f6405i ? C3501f.m17323b() : 0L;
        C1429l m7899a = this.f6407b.m7899a(obj, interfaceC2468b, i6, i7, map, cls, cls2, c2470d);
        synchronized (this) {
            C1431n<?> m7864i = m7864i(m7899a, z7, m17323b);
            if (m7864i == null) {
                return m7866l(c1390d, obj, interfaceC2468b, i6, i7, cls, cls2, priority, abstractC1425h, map, z5, z6, c2470d, z7, z8, z9, z10, interfaceC1500f, executor, m7899a, m17323b);
            }
            interfaceC1500f.mo8126c(m7864i, DataSource.MEMORY_CACHE, false);
            return null;
        }
    }

    /* renamed from: k */
    public void m7872k(InterfaceC1436s<?> interfaceC1436s) {
        if (!(interfaceC1436s instanceof C1431n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C1431n) interfaceC1436s).m7906g();
    }
}
