package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.core.util.InterfaceC0619e;
import com.bumptech.glide.C1390d;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.data.InterfaceC1400d;
import com.bumptech.glide.load.data.InterfaceC1401e;
import com.bumptech.glide.load.engine.C1424g;
import com.bumptech.glide.load.engine.InterfaceC1422e;
import com.bumptech.glide.load.resource.bitmap.C1473o;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p003a2.AbstractC0010c;
import p003a2.C0008a;
import p003a2.C0009b;
import p045g1.C2469c;
import p045g1.C2470d;
import p045g1.InterfaceC2468b;
import p045g1.InterfaceC2472f;
import p045g1.InterfaceC2473g;
import p066j1.InterfaceC2591a;
import p169z1.C3501f;

/* loaded from: classes.dex */
class DecodeJob<R> implements InterfaceC1422e.a, Runnable, Comparable<DecodeJob<?>>, C0008a.f {

    /* renamed from: A */
    private Thread f6303A;

    /* renamed from: B */
    private InterfaceC2468b f6304B;

    /* renamed from: C */
    private InterfaceC2468b f6305C;

    /* renamed from: D */
    private Object f6306D;

    /* renamed from: E */
    private DataSource f6307E;

    /* renamed from: F */
    private InterfaceC1400d<?> f6308F;

    /* renamed from: G */
    private volatile InterfaceC1422e f6309G;

    /* renamed from: H */
    private volatile boolean f6310H;

    /* renamed from: I */
    private volatile boolean f6311I;

    /* renamed from: J */
    private boolean f6312J;

    /* renamed from: h */
    private final InterfaceC1415e f6316h;

    /* renamed from: i */
    private final InterfaceC0619e<DecodeJob<?>> f6317i;

    /* renamed from: l */
    private C1390d f6320l;

    /* renamed from: m */
    private InterfaceC2468b f6321m;

    /* renamed from: n */
    private Priority f6322n;

    /* renamed from: o */
    private C1429l f6323o;

    /* renamed from: p */
    private int f6324p;

    /* renamed from: q */
    private int f6325q;

    /* renamed from: r */
    private AbstractC1425h f6326r;

    /* renamed from: s */
    private C2470d f6327s;

    /* renamed from: t */
    private InterfaceC1412b<R> f6328t;

    /* renamed from: u */
    private int f6329u;

    /* renamed from: v */
    private Stage f6330v;

    /* renamed from: w */
    private RunReason f6331w;

    /* renamed from: x */
    private long f6332x;

    /* renamed from: y */
    private boolean f6333y;

    /* renamed from: z */
    private Object f6334z;

    /* renamed from: c */
    private final C1423f<R> f6313c = new C1423f<>();

    /* renamed from: f */
    private final List<Throwable> f6314f = new ArrayList();

    /* renamed from: g */
    private final AbstractC0010c f6315g = AbstractC0010c.m87a();

    /* renamed from: j */
    private final C1414d<?> f6318j = new C1414d<>();

    /* renamed from: k */
    private final C1416f f6319k = new C1416f();

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$a */
    static /* synthetic */ class C1411a {

        /* renamed from: a */
        static final /* synthetic */ int[] f6337a;

        /* renamed from: b */
        static final /* synthetic */ int[] f6338b;

        /* renamed from: c */
        static final /* synthetic */ int[] f6339c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f6339c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6339c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f6338b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6338b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6338b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6338b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6338b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f6337a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6337a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6337a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$b */
    interface InterfaceC1412b<R> {
        /* renamed from: a */
        void mo7799a(GlideException glideException);

        /* renamed from: c */
        void mo7800c(InterfaceC1436s<R> interfaceC1436s, DataSource dataSource, boolean z5);

        /* renamed from: e */
        void mo7801e(DecodeJob<?> decodeJob);
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$c */
    private final class C1413c<Z> implements C1424g.a<Z> {

        /* renamed from: a */
        private final DataSource f6340a;

        C1413c(DataSource dataSource) {
            this.f6340a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.C1424g.a
        /* renamed from: a */
        public InterfaceC1436s<Z> mo7802a(InterfaceC1436s<Z> interfaceC1436s) {
            return DecodeJob.this.m7797v(this.f6340a, interfaceC1436s);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$d */
    private static class C1414d<Z> {

        /* renamed from: a */
        private InterfaceC2468b f6342a;

        /* renamed from: b */
        private InterfaceC2472f<Z> f6343b;

        /* renamed from: c */
        private C1435r<Z> f6344c;

        C1414d() {
        }

        /* renamed from: a */
        void m7803a() {
            this.f6342a = null;
            this.f6343b = null;
            this.f6344c = null;
        }

        /* renamed from: b */
        void m7804b(InterfaceC1415e interfaceC1415e, C2470d c2470d) {
            C0009b.m83a("DecodeJob.encode");
            try {
                interfaceC1415e.mo7807a().mo13771a(this.f6342a, new C1421d(this.f6343b, this.f6344c, c2470d));
            } finally {
                this.f6344c.m7917h();
                C0009b.m86d();
            }
        }

        /* renamed from: c */
        boolean m7805c() {
            return this.f6344c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        <X> void m7806d(InterfaceC2468b interfaceC2468b, InterfaceC2472f<X> interfaceC2472f, C1435r<X> c1435r) {
            this.f6342a = interfaceC2468b;
            this.f6343b = interfaceC2472f;
            this.f6344c = c1435r;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$e */
    interface InterfaceC1415e {
        /* renamed from: a */
        InterfaceC2591a mo7807a();
    }

    /* renamed from: com.bumptech.glide.load.engine.DecodeJob$f */
    private static class C1416f {

        /* renamed from: a */
        private boolean f6345a;

        /* renamed from: b */
        private boolean f6346b;

        /* renamed from: c */
        private boolean f6347c;

        C1416f() {
        }

        /* renamed from: a */
        private boolean m7808a(boolean z5) {
            return (this.f6347c || z5 || this.f6346b) && this.f6345a;
        }

        /* renamed from: b */
        synchronized boolean m7809b() {
            this.f6346b = true;
            return m7808a(false);
        }

        /* renamed from: c */
        synchronized boolean m7810c() {
            this.f6347c = true;
            return m7808a(false);
        }

        /* renamed from: d */
        synchronized boolean m7811d(boolean z5) {
            this.f6345a = true;
            return m7808a(z5);
        }

        /* renamed from: e */
        synchronized void m7812e() {
            this.f6346b = false;
            this.f6345a = false;
            this.f6347c = false;
        }
    }

    DecodeJob(InterfaceC1415e interfaceC1415e, InterfaceC0619e<DecodeJob<?>> interfaceC0619e) {
        this.f6316h = interfaceC1415e;
        this.f6317i = interfaceC0619e;
    }

    /* renamed from: A */
    private void m7771A() {
        int i6 = C1411a.f6337a[this.f6331w.ordinal()];
        if (i6 == 1) {
            this.f6330v = m7777k(Stage.INITIALIZE);
            this.f6309G = m7776j();
        } else if (i6 != 2) {
            if (i6 == 3) {
                m7775i();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f6331w);
        }
        m7788y();
    }

    /* renamed from: B */
    private void m7772B() {
        Throwable th;
        this.f6315g.mo89c();
        if (!this.f6310H) {
            this.f6310H = true;
            return;
        }
        if (this.f6314f.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f6314f;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    /* renamed from: g */
    private <Data> InterfaceC1436s<R> m7773g(InterfaceC1400d<?> interfaceC1400d, Data data, DataSource dataSource) {
        if (data == null) {
            interfaceC1400d.mo7739b();
            return null;
        }
        try {
            long m17323b = C3501f.m17323b();
            InterfaceC1436s<R> m7774h = m7774h(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                m7780o("Decoded result " + m7774h, m17323b);
            }
            return m7774h;
        } finally {
            interfaceC1400d.mo7739b();
        }
    }

    /* renamed from: h */
    private <Data> InterfaceC1436s<R> m7774h(Data data, DataSource dataSource) {
        return m7789z(data, dataSource, this.f6313c.m7837h(data.getClass()));
    }

    /* renamed from: i */
    private void m7775i() {
        InterfaceC1436s<R> interfaceC1436s;
        if (Log.isLoggable("DecodeJob", 2)) {
            m7781p("Retrieved data", this.f6332x, "data: " + this.f6306D + ", cache key: " + this.f6304B + ", fetcher: " + this.f6308F);
        }
        try {
            interfaceC1436s = m7773g(this.f6308F, this.f6306D, this.f6307E);
        } catch (GlideException e6) {
            e6.setLoggingDetails(this.f6305C, this.f6307E);
            this.f6314f.add(e6);
            interfaceC1436s = null;
        }
        if (interfaceC1436s != null) {
            m7783r(interfaceC1436s, this.f6307E, this.f6312J);
        } else {
            m7788y();
        }
    }

    /* renamed from: j */
    private InterfaceC1422e m7776j() {
        int i6 = C1411a.f6338b[this.f6330v.ordinal()];
        if (i6 == 1) {
            return new C1437t(this.f6313c, this);
        }
        if (i6 == 2) {
            return new C1419b(this.f6313c, this);
        }
        if (i6 == 3) {
            return new C1440w(this.f6313c, this);
        }
        if (i6 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f6330v);
    }

    /* renamed from: k */
    private Stage m7777k(Stage stage) {
        int i6 = C1411a.f6338b[stage.ordinal()];
        if (i6 == 1) {
            return this.f6326r.mo7857a() ? Stage.DATA_CACHE : m7777k(Stage.DATA_CACHE);
        }
        if (i6 == 2) {
            return this.f6333y ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i6 == 3 || i6 == 4) {
            return Stage.FINISHED;
        }
        if (i6 == 5) {
            return this.f6326r.mo7858b() ? Stage.RESOURCE_CACHE : m7777k(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    /* renamed from: l */
    private C2470d m7778l(DataSource dataSource) {
        C2470d c2470d = this.f6327s;
        if (Build.VERSION.SDK_INT < 26) {
            return c2470d;
        }
        boolean z5 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f6313c.m7852w();
        C2469c<Boolean> c2469c = C1473o.f6569j;
        Boolean bool = (Boolean) c2470d.m13318c(c2469c);
        if (bool != null && (!bool.booleanValue() || z5)) {
            return c2470d;
        }
        C2470d c2470d2 = new C2470d();
        c2470d2.m13319d(this.f6327s);
        c2470d2.m13320e(c2469c, Boolean.valueOf(z5));
        return c2470d2;
    }

    /* renamed from: m */
    private int m7779m() {
        return this.f6322n.ordinal();
    }

    /* renamed from: o */
    private void m7780o(String str, long j6) {
        m7781p(str, j6, null);
    }

    /* renamed from: p */
    private void m7781p(String str, long j6, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C3501f.m17322a(j6));
        sb.append(", load key: ");
        sb.append(this.f6323o);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    /* renamed from: q */
    private void m7782q(InterfaceC1436s<R> interfaceC1436s, DataSource dataSource, boolean z5) {
        m7772B();
        this.f6328t.mo7800c(interfaceC1436s, dataSource, z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    private void m7783r(InterfaceC1436s<R> interfaceC1436s, DataSource dataSource, boolean z5) {
        C1435r c1435r;
        if (interfaceC1436s instanceof InterfaceC1432o) {
            ((InterfaceC1432o) interfaceC1436s).mo7907b();
        }
        if (this.f6318j.m7805c()) {
            interfaceC1436s = C1435r.m7915f(interfaceC1436s);
            c1435r = interfaceC1436s;
        } else {
            c1435r = 0;
        }
        m7782q(interfaceC1436s, dataSource, z5);
        this.f6330v = Stage.ENCODE;
        try {
            if (this.f6318j.m7805c()) {
                this.f6318j.m7804b(this.f6316h, this.f6327s);
            }
            m7785t();
        } finally {
            if (c1435r != 0) {
                c1435r.m7917h();
            }
        }
    }

    /* renamed from: s */
    private void m7784s() {
        m7772B();
        this.f6328t.mo7799a(new GlideException("Failed to load resource", new ArrayList(this.f6314f)));
        m7786u();
    }

    /* renamed from: t */
    private void m7785t() {
        if (this.f6319k.m7809b()) {
            m7787x();
        }
    }

    /* renamed from: u */
    private void m7786u() {
        if (this.f6319k.m7810c()) {
            m7787x();
        }
    }

    /* renamed from: x */
    private void m7787x() {
        this.f6319k.m7812e();
        this.f6318j.m7803a();
        this.f6313c.m7830a();
        this.f6310H = false;
        this.f6320l = null;
        this.f6321m = null;
        this.f6327s = null;
        this.f6322n = null;
        this.f6323o = null;
        this.f6328t = null;
        this.f6330v = null;
        this.f6309G = null;
        this.f6303A = null;
        this.f6304B = null;
        this.f6306D = null;
        this.f6307E = null;
        this.f6308F = null;
        this.f6332x = 0L;
        this.f6311I = false;
        this.f6334z = null;
        this.f6314f.clear();
        this.f6317i.mo80a(this);
    }

    /* renamed from: y */
    private void m7788y() {
        this.f6303A = Thread.currentThread();
        this.f6332x = C3501f.m17323b();
        boolean z5 = false;
        while (!this.f6311I && this.f6309G != null && !(z5 = this.f6309G.mo7827e())) {
            this.f6330v = m7777k(this.f6330v);
            this.f6309G = m7776j();
            if (this.f6330v == Stage.SOURCE) {
                mo7791a();
                return;
            }
        }
        if ((this.f6330v == Stage.FINISHED || this.f6311I) && !z5) {
            m7784s();
        }
    }

    /* renamed from: z */
    private <Data, ResourceType> InterfaceC1436s<R> m7789z(Data data, DataSource dataSource, C1434q<Data, ResourceType, R> c1434q) {
        C2470d m7778l = m7778l(dataSource);
        InterfaceC1401e<Data> m7639l = this.f6320l.m7675h().m7639l(data);
        try {
            return c1434q.m7913a(m7639l, m7778l, this.f6324p, this.f6325q, new C1413c(dataSource));
        } finally {
            m7639l.mo7729b();
        }
    }

    /* renamed from: C */
    boolean m7790C() {
        Stage m7777k = m7777k(Stage.INITIALIZE);
        return m7777k == Stage.RESOURCE_CACHE || m7777k == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: a */
    public void mo7791a() {
        this.f6331w = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.f6328t.mo7801e(this);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: b */
    public void mo7792b(InterfaceC2468b interfaceC2468b, Exception exc, InterfaceC1400d<?> interfaceC1400d, DataSource dataSource) {
        interfaceC1400d.mo7739b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(interfaceC2468b, dataSource, interfaceC1400d.mo7734a());
        this.f6314f.add(glideException);
        if (Thread.currentThread() == this.f6303A) {
            m7788y();
        } else {
            this.f6331w = RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.f6328t.mo7801e(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1422e.a
    /* renamed from: c */
    public void mo7793c(InterfaceC2468b interfaceC2468b, Object obj, InterfaceC1400d<?> interfaceC1400d, DataSource dataSource, InterfaceC2468b interfaceC2468b2) {
        this.f6304B = interfaceC2468b;
        this.f6306D = obj;
        this.f6308F = interfaceC1400d;
        this.f6307E = dataSource;
        this.f6305C = interfaceC2468b2;
        this.f6312J = interfaceC2468b != this.f6313c.m7832c().get(0);
        if (Thread.currentThread() != this.f6303A) {
            this.f6331w = RunReason.DECODE_DATA;
            this.f6328t.mo7801e(this);
        } else {
            C0009b.m83a("DecodeJob.decodeFromRetrievedData");
            try {
                m7775i();
            } finally {
                C0009b.m86d();
            }
        }
    }

    @Override // p003a2.C0008a.f
    /* renamed from: d */
    public AbstractC0010c mo82d() {
        return this.f6315g;
    }

    /* renamed from: e */
    public void m7794e() {
        this.f6311I = true;
        InterfaceC1422e interfaceC1422e = this.f6309G;
        if (interfaceC1422e != null) {
            interfaceC1422e.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(DecodeJob<?> decodeJob) {
        int m7779m = m7779m() - decodeJob.m7779m();
        return m7779m == 0 ? this.f6329u - decodeJob.f6329u : m7779m;
    }

    /* renamed from: n */
    DecodeJob<R> m7796n(C1390d c1390d, Object obj, C1429l c1429l, InterfaceC2468b interfaceC2468b, int i6, int i7, Class<?> cls, Class<R> cls2, Priority priority, AbstractC1425h abstractC1425h, Map<Class<?>, InterfaceC2473g<?>> map, boolean z5, boolean z6, boolean z7, C2470d c2470d, InterfaceC1412b<R> interfaceC1412b, int i8) {
        this.f6313c.m7850u(c1390d, obj, interfaceC2468b, i6, i7, abstractC1425h, cls, cls2, priority, c2470d, map, z5, z6, this.f6316h);
        this.f6320l = c1390d;
        this.f6321m = interfaceC2468b;
        this.f6322n = priority;
        this.f6323o = c1429l;
        this.f6324p = i6;
        this.f6325q = i7;
        this.f6326r = abstractC1425h;
        this.f6333y = z7;
        this.f6327s = c2470d;
        this.f6328t = interfaceC1412b;
        this.f6329u = i8;
        this.f6331w = RunReason.INITIALIZE;
        this.f6334z = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0009b.m84b("DecodeJob#run(model=%s)", this.f6334z);
        InterfaceC1400d<?> interfaceC1400d = this.f6308F;
        try {
            try {
                try {
                    if (this.f6311I) {
                        m7784s();
                        if (interfaceC1400d != null) {
                            interfaceC1400d.mo7739b();
                        }
                        C0009b.m86d();
                        return;
                    }
                    m7771A();
                    if (interfaceC1400d != null) {
                        interfaceC1400d.mo7739b();
                    }
                    C0009b.m86d();
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f6311I + ", stage: " + this.f6330v, th);
                    }
                    if (this.f6330v != Stage.ENCODE) {
                        this.f6314f.add(th);
                        m7784s();
                    }
                    if (!this.f6311I) {
                        throw th;
                    }
                    throw th;
                }
            } catch (CallbackException e6) {
                throw e6;
            }
        } catch (Throwable th2) {
            if (interfaceC1400d != null) {
                interfaceC1400d.mo7739b();
            }
            C0009b.m86d();
            throw th2;
        }
    }

    /* renamed from: v */
    <Z> InterfaceC1436s<Z> m7797v(DataSource dataSource, InterfaceC1436s<Z> interfaceC1436s) {
        InterfaceC1436s<Z> interfaceC1436s2;
        InterfaceC2473g<Z> interfaceC2473g;
        EncodeStrategy encodeStrategy;
        InterfaceC2468b c1420c;
        Class<?> cls = interfaceC1436s.get().getClass();
        InterfaceC2472f<Z> interfaceC2472f = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            InterfaceC2473g<Z> m7847r = this.f6313c.m7847r(cls);
            interfaceC2473g = m7847r;
            interfaceC1436s2 = m7847r.mo8021a(this.f6320l, interfaceC1436s, this.f6324p, this.f6325q);
        } else {
            interfaceC1436s2 = interfaceC1436s;
            interfaceC2473g = null;
        }
        if (!interfaceC1436s.equals(interfaceC1436s2)) {
            interfaceC1436s.mo7900a();
        }
        if (this.f6313c.m7851v(interfaceC1436s2)) {
            interfaceC2472f = this.f6313c.m7843n(interfaceC1436s2);
            encodeStrategy = interfaceC2472f.mo7969a(this.f6327s);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        InterfaceC2472f interfaceC2472f2 = interfaceC2472f;
        if (!this.f6326r.mo7860d(!this.f6313c.m7853x(this.f6304B), dataSource, encodeStrategy)) {
            return interfaceC1436s2;
        }
        if (interfaceC2472f2 == null) {
            throw new Registry.NoResultEncoderAvailableException(interfaceC1436s2.get().getClass());
        }
        int i6 = C1411a.f6339c[encodeStrategy.ordinal()];
        if (i6 == 1) {
            c1420c = new C1420c(this.f6304B, this.f6321m);
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            c1420c = new C1438u(this.f6313c.m7831b(), this.f6304B, this.f6321m, this.f6324p, this.f6325q, interfaceC2473g, cls, this.f6327s);
        }
        C1435r m7915f = C1435r.m7915f(interfaceC1436s2);
        this.f6318j.m7806d(c1420c, interfaceC2472f2, m7915f);
        return m7915f;
    }

    /* renamed from: w */
    void m7798w(boolean z5) {
        if (this.f6319k.m7811d(z5)) {
            m7787x();
        }
    }
}
