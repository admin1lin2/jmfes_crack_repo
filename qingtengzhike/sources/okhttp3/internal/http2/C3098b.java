package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.http2.C3099c;
import okio.ByteString;
import p006a5.AbstractC0023a;
import p006a5.C0025c;
import p006a5.C0026d;
import p006a5.C0027e;
import p028d5.C2390a;
import p028d5.C2393d;
import p028d5.C2396g;
import p028d5.InterfaceC2395f;
import p035e5.C2427m;
import p041f4.C2449h;
import p063i5.C2557c;
import p063i5.InterfaceC2558d;
import p063i5.InterfaceC2559e;
import p097n4.InterfaceC3020a;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.http2.b */
/* loaded from: classes.dex */
public final class C3098b implements Closeable {

    /* renamed from: G */
    public static final b f13562G = new b(null);

    /* renamed from: H */
    private static final C2396g f13563H;

    /* renamed from: A */
    private long f13564A;

    /* renamed from: B */
    private long f13565B;

    /* renamed from: C */
    private final Socket f13566C;

    /* renamed from: D */
    private final C3100d f13567D;

    /* renamed from: E */
    private final d f13568E;

    /* renamed from: F */
    private final Set<Integer> f13569F;

    /* renamed from: c */
    private final boolean f13570c;

    /* renamed from: f */
    private final c f13571f;

    /* renamed from: g */
    private final Map<Integer, C2393d> f13572g;

    /* renamed from: h */
    private final String f13573h;

    /* renamed from: i */
    private int f13574i;

    /* renamed from: j */
    private int f13575j;

    /* renamed from: k */
    private boolean f13576k;

    /* renamed from: l */
    private final C0027e f13577l;

    /* renamed from: m */
    private final C0026d f13578m;

    /* renamed from: n */
    private final C0026d f13579n;

    /* renamed from: o */
    private final C0026d f13580o;

    /* renamed from: p */
    private final InterfaceC2395f f13581p;

    /* renamed from: q */
    private long f13582q;

    /* renamed from: r */
    private long f13583r;

    /* renamed from: s */
    private long f13584s;

    /* renamed from: t */
    private long f13585t;

    /* renamed from: u */
    private long f13586u;

    /* renamed from: v */
    private long f13587v;

    /* renamed from: w */
    private final C2396g f13588w;

    /* renamed from: x */
    private C2396g f13589x;

    /* renamed from: y */
    private long f13590y;

    /* renamed from: z */
    private long f13591z;

    /* renamed from: okhttp3.internal.http2.b$a */
    public static final class a {

        /* renamed from: a */
        private boolean f13592a;

        /* renamed from: b */
        private final C0027e f13593b;

        /* renamed from: c */
        public Socket f13594c;

        /* renamed from: d */
        public String f13595d;

        /* renamed from: e */
        public InterfaceC2559e f13596e;

        /* renamed from: f */
        public InterfaceC2558d f13597f;

        /* renamed from: g */
        private c f13598g;

        /* renamed from: h */
        private InterfaceC2395f f13599h;

        /* renamed from: i */
        private int f13600i;

        public a(boolean z5, C0027e taskRunner) {
            C2706h.m14205f(taskRunner, "taskRunner");
            this.f13592a = z5;
            this.f13593b = taskRunner;
            this.f13598g = c.f13602b;
            this.f13599h = InterfaceC2395f.f11604b;
        }

        /* renamed from: a */
        public final C3098b m15656a() {
            return new C3098b(this);
        }

        /* renamed from: b */
        public final boolean m15657b() {
            return this.f13592a;
        }

        /* renamed from: c */
        public final String m15658c() {
            String str = this.f13595d;
            if (str != null) {
                return str;
            }
            C2706h.m14217r("connectionName");
            return null;
        }

        /* renamed from: d */
        public final c m15659d() {
            return this.f13598g;
        }

        /* renamed from: e */
        public final int m15660e() {
            return this.f13600i;
        }

        /* renamed from: f */
        public final InterfaceC2395f m15661f() {
            return this.f13599h;
        }

        /* renamed from: g */
        public final InterfaceC2558d m15662g() {
            InterfaceC2558d interfaceC2558d = this.f13597f;
            if (interfaceC2558d != null) {
                return interfaceC2558d;
            }
            C2706h.m14217r("sink");
            return null;
        }

        /* renamed from: h */
        public final Socket m15663h() {
            Socket socket = this.f13594c;
            if (socket != null) {
                return socket;
            }
            C2706h.m14217r("socket");
            return null;
        }

        /* renamed from: i */
        public final InterfaceC2559e m15664i() {
            InterfaceC2559e interfaceC2559e = this.f13596e;
            if (interfaceC2559e != null) {
                return interfaceC2559e;
            }
            C2706h.m14217r("source");
            return null;
        }

        /* renamed from: j */
        public final C0027e m15665j() {
            return this.f13593b;
        }

        /* renamed from: k */
        public final a m15666k(c listener) {
            C2706h.m14205f(listener, "listener");
            this.f13598g = listener;
            return this;
        }

        /* renamed from: l */
        public final a m15667l(int i6) {
            this.f13600i = i6;
            return this;
        }

        /* renamed from: m */
        public final void m15668m(String str) {
            C2706h.m14205f(str, "<set-?>");
            this.f13595d = str;
        }

        /* renamed from: n */
        public final void m15669n(InterfaceC2558d interfaceC2558d) {
            C2706h.m14205f(interfaceC2558d, "<set-?>");
            this.f13597f = interfaceC2558d;
        }

        /* renamed from: o */
        public final void m15670o(Socket socket) {
            C2706h.m14205f(socket, "<set-?>");
            this.f13594c = socket;
        }

        /* renamed from: p */
        public final void m15671p(InterfaceC2559e interfaceC2559e) {
            C2706h.m14205f(interfaceC2559e, "<set-?>");
            this.f13596e = interfaceC2559e;
        }

        /* renamed from: q */
        public final a m15672q(Socket socket, String peerName, InterfaceC2559e source, InterfaceC2558d sink) {
            StringBuilder sb;
            C2706h.m14205f(socket, "socket");
            C2706h.m14205f(peerName, "peerName");
            C2706h.m14205f(source, "source");
            C2706h.m14205f(sink, "sink");
            m15670o(socket);
            if (this.f13592a) {
                sb = new StringBuilder();
                sb.append(C3479d.f14481i);
                sb.append(' ');
            } else {
                sb = new StringBuilder();
                sb.append("MockWebServer ");
            }
            sb.append(peerName);
            m15668m(sb.toString());
            m15671p(source);
            m15669n(sink);
            return this;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2396g m15673a() {
            return C3098b.f13563H;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$c */
    public static abstract class c {

        /* renamed from: a */
        public static final b f13601a = new b(null);

        /* renamed from: b */
        public static final c f13602b = new a();

        /* renamed from: okhttp3.internal.http2.b$c$a */
        public static final class a extends c {
            a() {
            }

            @Override // okhttp3.internal.http2.C3098b.c
            /* renamed from: b */
            public void mo15468b(C2393d stream) {
                C2706h.m14205f(stream, "stream");
                stream.m12981d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* renamed from: okhttp3.internal.http2.b$c$b */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(C2704f c2704f) {
                this();
            }
        }

        /* renamed from: a */
        public void mo15467a(C3098b connection, C2396g settings) {
            C2706h.m14205f(connection, "connection");
            C2706h.m14205f(settings, "settings");
        }

        /* renamed from: b */
        public abstract void mo15468b(C2393d c2393d);
    }

    /* renamed from: okhttp3.internal.http2.b$d */
    public final class d implements C3099c.c, InterfaceC3020a<C2449h> {

        /* renamed from: c */
        private final C3099c f13603c;

        /* renamed from: f */
        final /* synthetic */ C3098b f13604f;

        /* renamed from: okhttp3.internal.http2.b$d$a */
        public static final class a extends AbstractC0023a {

            /* renamed from: e */
            final /* synthetic */ C3098b f13605e;

            /* renamed from: f */
            final /* synthetic */ Ref$ObjectRef f13606f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z5, C3098b c3098b, Ref$ObjectRef ref$ObjectRef) {
                super(str, z5);
                this.f13605e = c3098b;
                this.f13606f = ref$ObjectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p006a5.AbstractC0023a
            /* renamed from: f */
            public long mo142f() {
                this.f13605e.m15628O().mo15467a(this.f13605e, (C2396g) this.f13606f.element);
                return -1L;
            }
        }

        /* renamed from: okhttp3.internal.http2.b$d$b */
        public static final class b extends AbstractC0023a {

            /* renamed from: e */
            final /* synthetic */ C3098b f13607e;

            /* renamed from: f */
            final /* synthetic */ C2393d f13608f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z5, C3098b c3098b, C2393d c2393d) {
                super(str, z5);
                this.f13607e = c3098b;
                this.f13608f = c2393d;
            }

            @Override // p006a5.AbstractC0023a
            /* renamed from: f */
            public long mo142f() {
                try {
                    this.f13607e.m15628O().mo15468b(this.f13608f);
                    return -1L;
                } catch (IOException e6) {
                    C2427m.f11771a.m13216g().m13206j("Http2Connection.Listener failure for " + this.f13607e.m15626M(), 4, e6);
                    try {
                        this.f13608f.m12981d(ErrorCode.PROTOCOL_ERROR, e6);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* renamed from: okhttp3.internal.http2.b$d$c */
        public static final class c extends AbstractC0023a {

            /* renamed from: e */
            final /* synthetic */ C3098b f13609e;

            /* renamed from: f */
            final /* synthetic */ int f13610f;

            /* renamed from: g */
            final /* synthetic */ int f13611g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z5, C3098b c3098b, int i6, int i7) {
                super(str, z5);
                this.f13609e = c3098b;
                this.f13610f = i6;
                this.f13611g = i7;
            }

            @Override // p006a5.AbstractC0023a
            /* renamed from: f */
            public long mo142f() {
                this.f13609e.m15652o0(true, this.f13610f, this.f13611g);
                return -1L;
            }
        }

        /* renamed from: okhttp3.internal.http2.b$d$d, reason: collision with other inner class name */
        public static final class C3539d extends AbstractC0023a {

            /* renamed from: e */
            final /* synthetic */ d f13612e;

            /* renamed from: f */
            final /* synthetic */ boolean f13613f;

            /* renamed from: g */
            final /* synthetic */ C2396g f13614g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C3539d(String str, boolean z5, d dVar, boolean z6, C2396g c2396g) {
                super(str, z5);
                this.f13612e = dVar;
                this.f13613f = z6;
                this.f13614g = c2396g;
            }

            @Override // p006a5.AbstractC0023a
            /* renamed from: f */
            public long mo142f() {
                this.f13612e.m15684k(this.f13613f, this.f13614g);
                return -1L;
            }
        }

        public d(C3098b c3098b, C3099c reader) {
            C2706h.m14205f(reader, "reader");
            this.f13604f = c3098b;
            this.f13603c = reader;
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: a */
        public void mo15674a() {
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: b */
        public void mo15675b(boolean z5, int i6, InterfaceC2559e source, int i7) {
            C2706h.m14205f(source, "source");
            if (this.f13604f.m15642d0(i6)) {
                this.f13604f.m15638Z(i6, source, i7, z5);
                return;
            }
            C2393d m15632S = this.f13604f.m15632S(i6);
            if (m15632S == null) {
                this.f13604f.m15654q0(i6, ErrorCode.PROTOCOL_ERROR);
                long j6 = i7;
                this.f13604f.m15649l0(j6);
                source.skip(j6);
                return;
            }
            m15632S.m12999w(source, i7);
            if (z5) {
                m15632S.m13000x(C3479d.f14474b, true);
            }
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: c */
        public void mo15676c(boolean z5, int i6, int i7) {
            if (!z5) {
                this.f13604f.f13578m.m156i(new c(this.f13604f.m15626M() + " ping", true, this.f13604f, i6, i7), 0L);
                return;
            }
            C3098b c3098b = this.f13604f;
            synchronized (c3098b) {
                if (i6 == 1) {
                    c3098b.f13583r++;
                } else if (i6 != 2) {
                    if (i6 == 3) {
                        c3098b.f13586u++;
                        C2706h.m14203d(c3098b, "null cannot be cast to non-null type java.lang.Object");
                        c3098b.notifyAll();
                    }
                    C2449h c2449h = C2449h.f11828a;
                } else {
                    c3098b.f13585t++;
                }
            }
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: d */
        public void mo15677d(int i6, int i7, int i8, boolean z5) {
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: e */
        public void mo15678e(int i6, ErrorCode errorCode) {
            C2706h.m14205f(errorCode, "errorCode");
            if (this.f13604f.m15642d0(i6)) {
                this.f13604f.m15641c0(i6, errorCode);
                return;
            }
            C2393d m15643e0 = this.f13604f.m15643e0(i6);
            if (m15643e0 != null) {
                m15643e0.m13001y(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: f */
        public void mo15679f(boolean z5, int i6, int i7, List<C2390a> headerBlock) {
            C2706h.m14205f(headerBlock, "headerBlock");
            if (this.f13604f.m15642d0(i6)) {
                this.f13604f.m15639a0(i6, headerBlock, z5);
                return;
            }
            C3098b c3098b = this.f13604f;
            synchronized (c3098b) {
                C2393d m15632S = c3098b.m15632S(i6);
                if (m15632S != null) {
                    C2449h c2449h = C2449h.f11828a;
                    m15632S.m13000x(C3479d.m17139O(headerBlock), z5);
                    return;
                }
                if (c3098b.f13576k) {
                    return;
                }
                if (i6 <= c3098b.m15627N()) {
                    return;
                }
                if (i6 % 2 == c3098b.m15629P() % 2) {
                    return;
                }
                C2393d c2393d = new C2393d(i6, c3098b, false, z5, C3479d.m17139O(headerBlock));
                c3098b.m15645g0(i6);
                c3098b.m15633T().put(Integer.valueOf(i6), c2393d);
                c3098b.f13577l.m170i().m156i(new b(c3098b.m15626M() + '[' + i6 + "] onStream", true, c3098b, c2393d), 0L);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: g */
        public void mo15680g(int i6, long j6) {
            C2393d c2393d;
            if (i6 == 0) {
                C3098b c3098b = this.f13604f;
                synchronized (c3098b) {
                    c3098b.f13565B = c3098b.m15634U() + j6;
                    C2706h.m14203d(c3098b, "null cannot be cast to non-null type java.lang.Object");
                    c3098b.notifyAll();
                    C2449h c2449h = C2449h.f11828a;
                    c2393d = c3098b;
                }
            } else {
                C2393d m15632S = this.f13604f.m15632S(i6);
                if (m15632S == null) {
                    return;
                }
                synchronized (m15632S) {
                    m15632S.m12978a(j6);
                    C2449h c2449h2 = C2449h.f11828a;
                    c2393d = m15632S;
                }
            }
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: h */
        public void mo15681h(int i6, int i7, List<C2390a> requestHeaders) {
            C2706h.m14205f(requestHeaders, "requestHeaders");
            this.f13604f.m15640b0(i7, requestHeaders);
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: i */
        public void mo15682i(int i6, ErrorCode errorCode, ByteString debugData) {
            int i7;
            Object[] array;
            C2706h.m14205f(errorCode, "errorCode");
            C2706h.m14205f(debugData, "debugData");
            debugData.size();
            C3098b c3098b = this.f13604f;
            synchronized (c3098b) {
                array = c3098b.m15633T().values().toArray(new C2393d[0]);
                c3098b.f13576k = true;
                C2449h c2449h = C2449h.f11828a;
            }
            for (C2393d c2393d : (C2393d[]) array) {
                if (c2393d.m12986j() > i6 && c2393d.m12996t()) {
                    c2393d.m13001y(ErrorCode.REFUSED_STREAM);
                    this.f13604f.m15643e0(c2393d.m12986j());
                }
            }
        }

        @Override // p097n4.InterfaceC3020a
        public /* bridge */ /* synthetic */ C2449h invoke() {
            m15685l();
            return C2449h.f11828a;
        }

        @Override // okhttp3.internal.http2.C3099c.c
        /* renamed from: j */
        public void mo15683j(boolean z5, C2396g settings) {
            C2706h.m14205f(settings, "settings");
            this.f13604f.f13578m.m156i(new C3539d(this.f13604f.m15626M() + " applyAndAckSettings", true, this, z5, settings), 0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, d5.g] */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* renamed from: k */
        public final void m15684k(boolean z5, C2396g settings) {
            ?? r13;
            long m13028c;
            int i6;
            C2393d[] c2393dArr;
            C2706h.m14205f(settings, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            C3100d m15635V = this.f13604f.m15635V();
            C3098b c3098b = this.f13604f;
            synchronized (m15635V) {
                synchronized (c3098b) {
                    C2396g m15631R = c3098b.m15631R();
                    if (z5) {
                        r13 = settings;
                    } else {
                        C2396g c2396g = new C2396g();
                        c2396g.m13032g(m15631R);
                        c2396g.m13032g(settings);
                        r13 = c2396g;
                    }
                    ref$ObjectRef.element = r13;
                    m13028c = r13.m13028c() - m15631R.m13028c();
                    if (m13028c != 0 && !c3098b.m15633T().isEmpty()) {
                        c2393dArr = (C2393d[]) c3098b.m15633T().values().toArray(new C2393d[0]);
                        c3098b.m15646h0((C2396g) ref$ObjectRef.element);
                        c3098b.f13580o.m156i(new a(c3098b.m15626M() + " onSettings", true, c3098b, ref$ObjectRef), 0L);
                        C2449h c2449h = C2449h.f11828a;
                    }
                    c2393dArr = null;
                    c3098b.m15646h0((C2396g) ref$ObjectRef.element);
                    c3098b.f13580o.m156i(new a(c3098b.m15626M() + " onSettings", true, c3098b, ref$ObjectRef), 0L);
                    C2449h c2449h2 = C2449h.f11828a;
                }
                try {
                    c3098b.m15635V().m15712c((C2396g) ref$ObjectRef.element);
                } catch (IOException e6) {
                    c3098b.m15610K(e6);
                }
                C2449h c2449h3 = C2449h.f11828a;
            }
            if (c2393dArr != null) {
                for (C2393d c2393d : c2393dArr) {
                    synchronized (c2393d) {
                        c2393d.m12978a(m13028c);
                        C2449h c2449h4 = C2449h.f11828a;
                    }
                }
            }
        }

        /* renamed from: l */
        public void m15685l() {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e6 = null;
            try {
                this.f13603c.m15699g(this);
                while (this.f13603c.m15698f(false, this)) {
                }
                errorCode = ErrorCode.NO_ERROR;
            } catch (IOException e7) {
                e6 = e7;
                errorCode = errorCode2;
            } catch (Throwable th) {
                th = th;
                errorCode = errorCode2;
                this.f13604f.m15624J(errorCode, errorCode2, e6);
                C3479d.m17161l(this.f13603c);
                throw th;
            }
            try {
                try {
                    this.f13604f.m15624J(errorCode, ErrorCode.CANCEL, null);
                } catch (Throwable th2) {
                    th = th2;
                    this.f13604f.m15624J(errorCode, errorCode2, e6);
                    C3479d.m17161l(this.f13603c);
                    throw th;
                }
            } catch (IOException e8) {
                e6 = e8;
                ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                this.f13604f.m15624J(errorCode3, errorCode3, e6);
                C3479d.m17161l(this.f13603c);
            }
            C3479d.m17161l(this.f13603c);
        }
    }

    /* renamed from: okhttp3.internal.http2.b$e */
    public static final class e extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13615e;

        /* renamed from: f */
        final /* synthetic */ int f13616f;

        /* renamed from: g */
        final /* synthetic */ C2557c f13617g;

        /* renamed from: h */
        final /* synthetic */ int f13618h;

        /* renamed from: i */
        final /* synthetic */ boolean f13619i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z5, C3098b c3098b, int i6, C2557c c2557c, int i7, boolean z6) {
            super(str, z5);
            this.f13615e = c3098b;
            this.f13616f = i6;
            this.f13617g = c2557c;
            this.f13618h = i7;
            this.f13619i = z6;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            try {
                boolean mo13024c = this.f13615e.f13581p.mo13024c(this.f13616f, this.f13617g, this.f13618h, this.f13619i);
                if (mo13024c) {
                    this.f13615e.m15635V().m15722y(this.f13616f, ErrorCode.CANCEL);
                }
                if (!mo13024c && !this.f13619i) {
                    return -1L;
                }
                synchronized (this.f13615e) {
                    this.f13615e.f13569F.remove(Integer.valueOf(this.f13616f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.b$f */
    public static final class f extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13620e;

        /* renamed from: f */
        final /* synthetic */ int f13621f;

        /* renamed from: g */
        final /* synthetic */ List f13622g;

        /* renamed from: h */
        final /* synthetic */ boolean f13623h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z5, C3098b c3098b, int i6, List list, boolean z6) {
            super(str, z5);
            this.f13620e = c3098b;
            this.f13621f = i6;
            this.f13622g = list;
            this.f13623h = z6;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            boolean mo13023b = this.f13620e.f13581p.mo13023b(this.f13621f, this.f13622g, this.f13623h);
            if (mo13023b) {
                try {
                    this.f13620e.m15635V().m15722y(this.f13621f, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!mo13023b && !this.f13623h) {
                return -1L;
            }
            synchronized (this.f13620e) {
                this.f13620e.f13569F.remove(Integer.valueOf(this.f13621f));
            }
            return -1L;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$g */
    public static final class g extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13624e;

        /* renamed from: f */
        final /* synthetic */ int f13625f;

        /* renamed from: g */
        final /* synthetic */ List f13626g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z5, C3098b c3098b, int i6, List list) {
            super(str, z5);
            this.f13624e = c3098b;
            this.f13625f = i6;
            this.f13626g = list;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            if (!this.f13624e.f13581p.mo13022a(this.f13625f, this.f13626g)) {
                return -1L;
            }
            try {
                this.f13624e.m15635V().m15722y(this.f13625f, ErrorCode.CANCEL);
                synchronized (this.f13624e) {
                    this.f13624e.f13569F.remove(Integer.valueOf(this.f13625f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.b$h */
    public static final class h extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13627e;

        /* renamed from: f */
        final /* synthetic */ int f13628f;

        /* renamed from: g */
        final /* synthetic */ ErrorCode f13629g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z5, C3098b c3098b, int i6, ErrorCode errorCode) {
            super(str, z5);
            this.f13627e = c3098b;
            this.f13628f = i6;
            this.f13629g = errorCode;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            this.f13627e.f13581p.mo13025d(this.f13628f, this.f13629g);
            synchronized (this.f13627e) {
                this.f13627e.f13569F.remove(Integer.valueOf(this.f13628f));
                C2449h c2449h = C2449h.f11828a;
            }
            return -1L;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$i */
    public static final class i extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13630e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z5, C3098b c3098b) {
            super(str, z5);
            this.f13630e = c3098b;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            this.f13630e.m15652o0(false, 2, 0);
            return -1L;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$j */
    public static final class j extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13631e;

        /* renamed from: f */
        final /* synthetic */ long f13632f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, C3098b c3098b, long j6) {
            super(str, false, 2, null);
            this.f13631e = c3098b;
            this.f13632f = j6;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            boolean z5;
            synchronized (this.f13631e) {
                if (this.f13631e.f13583r < this.f13631e.f13582q) {
                    z5 = true;
                } else {
                    this.f13631e.f13582q++;
                    z5 = false;
                }
            }
            C3098b c3098b = this.f13631e;
            if (z5) {
                c3098b.m15610K(null);
                return -1L;
            }
            c3098b.m15652o0(false, 1, 0);
            return this.f13632f;
        }
    }

    /* renamed from: okhttp3.internal.http2.b$k */
    public static final class k extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13633e;

        /* renamed from: f */
        final /* synthetic */ int f13634f;

        /* renamed from: g */
        final /* synthetic */ ErrorCode f13635g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z5, C3098b c3098b, int i6, ErrorCode errorCode) {
            super(str, z5);
            this.f13633e = c3098b;
            this.f13634f = i6;
            this.f13635g = errorCode;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            try {
                this.f13633e.m15653p0(this.f13634f, this.f13635g);
                return -1L;
            } catch (IOException e6) {
                this.f13633e.m15610K(e6);
                return -1L;
            }
        }
    }

    /* renamed from: okhttp3.internal.http2.b$l */
    public static final class l extends AbstractC0023a {

        /* renamed from: e */
        final /* synthetic */ C3098b f13636e;

        /* renamed from: f */
        final /* synthetic */ int f13637f;

        /* renamed from: g */
        final /* synthetic */ long f13638g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z5, C3098b c3098b, int i6, long j6) {
            super(str, z5);
            this.f13636e = c3098b;
            this.f13637f = i6;
            this.f13638g = j6;
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            try {
                this.f13636e.m15635V().m15711D(this.f13637f, this.f13638g);
                return -1L;
            } catch (IOException e6) {
                this.f13636e.m15610K(e6);
                return -1L;
            }
        }
    }

    static {
        C2396g c2396g = new C2396g();
        c2396g.m13033h(7, 65535);
        c2396g.m13033h(5, 16384);
        f13563H = c2396g;
    }

    public C3098b(a builder) {
        C2706h.m14205f(builder, "builder");
        boolean m15657b = builder.m15657b();
        this.f13570c = m15657b;
        this.f13571f = builder.m15659d();
        this.f13572g = new LinkedHashMap();
        String m15658c = builder.m15658c();
        this.f13573h = m15658c;
        this.f13575j = builder.m15657b() ? 3 : 2;
        C0027e m15665j = builder.m15665j();
        this.f13577l = m15665j;
        C0026d m170i = m15665j.m170i();
        this.f13578m = m170i;
        this.f13579n = m15665j.m170i();
        this.f13580o = m15665j.m170i();
        this.f13581p = builder.m15661f();
        C2396g c2396g = new C2396g();
        if (builder.m15657b()) {
            c2396g.m13033h(7, 16777216);
        }
        this.f13588w = c2396g;
        this.f13589x = f13563H;
        this.f13565B = r2.m13028c();
        this.f13566C = builder.m15663h();
        this.f13567D = new C3100d(builder.m15662g(), m15657b);
        this.f13568E = new d(this, new C3099c(builder.m15664i(), m15657b));
        this.f13569F = new LinkedHashSet();
        if (builder.m15660e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.m15660e());
            m170i.m156i(new j(m15658c + " ping", this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public final void m15610K(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        m15624J(errorCode, errorCode, iOException);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[Catch: all -> 0x0081, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000e, B:9:0x0013, B:11:0x0017, B:13:0x002a, B:15:0x0032, B:19:0x0042, B:21:0x0048, B:22:0x0051, B:37:0x007b, B:38:0x0080), top: B:5:0x0007, outer: #1 }] */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final p028d5.C2393d m15611X(int r11, java.util.List<p028d5.C2390a> r12, boolean r13) {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.d r7 = r10.f13567D
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L84
            int r0 = r10.f13575j     // Catch: java.lang.Throwable -> L81
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L13
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L81
            r10.m15647i0(r0)     // Catch: java.lang.Throwable -> L81
        L13:
            boolean r0 = r10.f13576k     // Catch: java.lang.Throwable -> L81
            if (r0 != 0) goto L7b
            int r8 = r10.f13575j     // Catch: java.lang.Throwable -> L81
            int r0 = r8 + 2
            r10.f13575j = r0     // Catch: java.lang.Throwable -> L81
            d5.d r9 = new d5.d     // Catch: java.lang.Throwable -> L81
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L81
            r0 = 1
            if (r13 == 0) goto L41
            long r1 = r10.f13564A     // Catch: java.lang.Throwable -> L81
            long r3 = r10.f13565B     // Catch: java.lang.Throwable -> L81
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 >= 0) goto L41
            long r1 = r9.m12994r()     // Catch: java.lang.Throwable -> L81
            long r3 = r9.m12993q()     // Catch: java.lang.Throwable -> L81
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 < 0) goto L3f
            goto L41
        L3f:
            r13 = 0
            goto L42
        L41:
            r13 = 1
        L42:
            boolean r1 = r9.m12997u()     // Catch: java.lang.Throwable -> L81
            if (r1 == 0) goto L51
            java.util.Map<java.lang.Integer, d5.d> r1 = r10.f13572g     // Catch: java.lang.Throwable -> L81
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L81
            r1.put(r2, r9)     // Catch: java.lang.Throwable -> L81
        L51:
            f4.h r1 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L81
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L84
            if (r11 != 0) goto L5c
            okhttp3.internal.http2.d r11 = r10.f13567D     // Catch: java.lang.Throwable -> L84
            r11.m15718p(r6, r8, r12)     // Catch: java.lang.Throwable -> L84
            goto L66
        L5c:
            boolean r1 = r10.f13570c     // Catch: java.lang.Throwable -> L84
            r0 = r0 ^ r1
            if (r0 == 0) goto L6f
            okhttp3.internal.http2.d r0 = r10.f13567D     // Catch: java.lang.Throwable -> L84
            r0.m15721u(r11, r8, r12)     // Catch: java.lang.Throwable -> L84
        L66:
            monitor-exit(r7)
            if (r13 == 0) goto L6e
            okhttp3.internal.http2.d r11 = r10.f13567D
            r11.flush()
        L6e:
            return r9
        L6f:
            java.lang.String r11 = "client streams shouldn't have associated stream IDs"
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L84
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L84
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L84
            throw r12     // Catch: java.lang.Throwable -> L84
        L7b:
            okhttp3.internal.http2.ConnectionShutdownException r11 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L81
            r11.<init>()     // Catch: java.lang.Throwable -> L81
            throw r11     // Catch: java.lang.Throwable -> L81
        L81:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L84
            throw r11     // Catch: java.lang.Throwable -> L84
        L84:
            r11 = move-exception
            monitor-exit(r7)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.C3098b.m15611X(int, java.util.List, boolean):d5.d");
    }

    /* renamed from: k0 */
    public static /* synthetic */ void m15617k0(C3098b c3098b, boolean z5, C0027e c0027e, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            c0027e = C0027e.f165i;
        }
        c3098b.m15648j0(z5, c0027e);
    }

    /* renamed from: J */
    public final void m15624J(ErrorCode connectionCode, ErrorCode streamCode, IOException iOException) {
        int i6;
        Object[] objArr;
        C2706h.m14205f(connectionCode, "connectionCode");
        C2706h.m14205f(streamCode, "streamCode");
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            m15647i0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.f13572g.isEmpty()) {
                objArr = this.f13572g.values().toArray(new C2393d[0]);
                this.f13572g.clear();
            } else {
                objArr = null;
            }
            C2449h c2449h = C2449h.f11828a;
        }
        C2393d[] c2393dArr = (C2393d[]) objArr;
        if (c2393dArr != null) {
            for (C2393d c2393d : c2393dArr) {
                try {
                    c2393d.m12981d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f13567D.close();
        } catch (IOException unused3) {
        }
        try {
            this.f13566C.close();
        } catch (IOException unused4) {
        }
        this.f13578m.m160n();
        this.f13579n.m160n();
        this.f13580o.m160n();
    }

    /* renamed from: L */
    public final boolean m15625L() {
        return this.f13570c;
    }

    /* renamed from: M */
    public final String m15626M() {
        return this.f13573h;
    }

    /* renamed from: N */
    public final int m15627N() {
        return this.f13574i;
    }

    /* renamed from: O */
    public final c m15628O() {
        return this.f13571f;
    }

    /* renamed from: P */
    public final int m15629P() {
        return this.f13575j;
    }

    /* renamed from: Q */
    public final C2396g m15630Q() {
        return this.f13588w;
    }

    /* renamed from: R */
    public final C2396g m15631R() {
        return this.f13589x;
    }

    /* renamed from: S */
    public final synchronized C2393d m15632S(int i6) {
        return this.f13572g.get(Integer.valueOf(i6));
    }

    /* renamed from: T */
    public final Map<Integer, C2393d> m15633T() {
        return this.f13572g;
    }

    /* renamed from: U */
    public final long m15634U() {
        return this.f13565B;
    }

    /* renamed from: V */
    public final C3100d m15635V() {
        return this.f13567D;
    }

    /* renamed from: W */
    public final synchronized boolean m15636W(long j6) {
        if (this.f13576k) {
            return false;
        }
        if (this.f13585t < this.f13584s) {
            if (j6 >= this.f13587v) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Y */
    public final C2393d m15637Y(List<C2390a> requestHeaders, boolean z5) {
        C2706h.m14205f(requestHeaders, "requestHeaders");
        return m15611X(0, requestHeaders, z5);
    }

    /* renamed from: Z */
    public final void m15638Z(int i6, InterfaceC2559e source, int i7, boolean z5) {
        C2706h.m14205f(source, "source");
        C2557c c2557c = new C2557c();
        long j6 = i7;
        source.mo13699w(j6);
        source.mo7622k(c2557c, j6);
        this.f13579n.m156i(new e(this.f13573h + '[' + i6 + "] onData", true, this, i6, c2557c, i7, z5), 0L);
    }

    /* renamed from: a0 */
    public final void m15639a0(int i6, List<C2390a> requestHeaders, boolean z5) {
        C2706h.m14205f(requestHeaders, "requestHeaders");
        this.f13579n.m156i(new f(this.f13573h + '[' + i6 + "] onHeaders", true, this, i6, requestHeaders, z5), 0L);
    }

    /* renamed from: b0 */
    public final void m15640b0(int i6, List<C2390a> requestHeaders) {
        C2706h.m14205f(requestHeaders, "requestHeaders");
        synchronized (this) {
            if (this.f13569F.contains(Integer.valueOf(i6))) {
                m15654q0(i6, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f13569F.add(Integer.valueOf(i6));
            this.f13579n.m156i(new g(this.f13573h + '[' + i6 + "] onRequest", true, this, i6, requestHeaders), 0L);
        }
    }

    /* renamed from: c0 */
    public final void m15641c0(int i6, ErrorCode errorCode) {
        C2706h.m14205f(errorCode, "errorCode");
        this.f13579n.m156i(new h(this.f13573h + '[' + i6 + "] onReset", true, this, i6, errorCode), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m15624J(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    /* renamed from: d0 */
    public final boolean m15642d0(int i6) {
        return i6 != 0 && (i6 & 1) == 0;
    }

    /* renamed from: e0 */
    public final synchronized C2393d m15643e0(int i6) {
        C2393d remove;
        remove = this.f13572g.remove(Integer.valueOf(i6));
        C2706h.m14203d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return remove;
    }

    /* renamed from: f0 */
    public final void m15644f0() {
        synchronized (this) {
            long j6 = this.f13585t;
            long j7 = this.f13584s;
            if (j6 < j7) {
                return;
            }
            this.f13584s = j7 + 1;
            this.f13587v = System.nanoTime() + 1000000000;
            C2449h c2449h = C2449h.f11828a;
            this.f13578m.m156i(new i(this.f13573h + " ping", true, this), 0L);
        }
    }

    public final void flush() {
        this.f13567D.flush();
    }

    /* renamed from: g0 */
    public final void m15645g0(int i6) {
        this.f13574i = i6;
    }

    /* renamed from: h0 */
    public final void m15646h0(C2396g c2396g) {
        C2706h.m14205f(c2396g, "<set-?>");
        this.f13589x = c2396g;
    }

    /* renamed from: i0 */
    public final void m15647i0(ErrorCode statusCode) {
        C2706h.m14205f(statusCode, "statusCode");
        synchronized (this.f13567D) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.f13576k) {
                    return;
                }
                this.f13576k = true;
                int i6 = this.f13574i;
                ref$IntRef.element = i6;
                C2449h c2449h = C2449h.f11828a;
                this.f13567D.m15717l(i6, statusCode, C3479d.f14473a);
            }
        }
    }

    /* renamed from: j0 */
    public final void m15648j0(boolean z5, C0027e taskRunner) {
        C2706h.m14205f(taskRunner, "taskRunner");
        if (z5) {
            this.f13567D.m15713f();
            this.f13567D.m15710C(this.f13588w);
            if (this.f13588w.m13028c() != 65535) {
                this.f13567D.m15711D(0, r5 - 65535);
            }
        }
        taskRunner.m170i().m156i(new C0025c(this.f13573h, true, this.f13568E), 0L);
    }

    /* renamed from: l0 */
    public final synchronized void m15649l0(long j6) {
        long j7 = this.f13590y + j6;
        this.f13590y = j7;
        long j8 = j7 - this.f13591z;
        if (j8 >= this.f13588w.m13028c() / 2) {
            m15655r0(0, j8);
            this.f13591z += j8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f13567D.m15719q());
        r6 = r3;
        r8.f13564A += r6;
        r4 = p041f4.C2449h.f11828a;
     */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15650m0(int r9, boolean r10, p063i5.C2557c r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            okhttp3.internal.http2.d r12 = r8.f13567D
            r12.m15714g(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L71
            monitor-enter(r8)
        L12:
            long r3 = r8.f13564A     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            long r5 = r8.f13565B     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L37
            java.util.Map<java.lang.Integer, d5.d> r3 = r8.f13572g     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            if (r3 == 0) goto L2f
            java.lang.String r3 = "null cannot be cast to non-null type java.lang.Object"
            kotlin.jvm.internal.C2706h.m14203d(r8, r3)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            r8.wait()     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            goto L12
        L2f:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
            throw r9     // Catch: java.lang.Throwable -> L60 java.lang.InterruptedException -> L62
        L37:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch: java.lang.Throwable -> L60
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L60
            okhttp3.internal.http2.d r3 = r8.f13567D     // Catch: java.lang.Throwable -> L60
            int r3 = r3.m15719q()     // Catch: java.lang.Throwable -> L60
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L60
            long r4 = r8.f13564A     // Catch: java.lang.Throwable -> L60
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L60
            long r4 = r4 + r6
            r8.f13564A = r4     // Catch: java.lang.Throwable -> L60
            f4.h r4 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L60
            monitor-exit(r8)
            long r12 = r12 - r6
            okhttp3.internal.http2.d r4 = r8.f13567D
            if (r10 == 0) goto L5b
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L5b
            r5 = 1
            goto L5c
        L5b:
            r5 = 0
        L5c:
            r4.m15714g(r5, r9, r11, r3)
            goto Ld
        L60:
            r9 = move-exception
            goto L6f
        L62:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L60
            r9.interrupt()     // Catch: java.lang.Throwable -> L60
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L60
            r9.<init>()     // Catch: java.lang.Throwable -> L60
            throw r9     // Catch: java.lang.Throwable -> L60
        L6f:
            monitor-exit(r8)
            throw r9
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.C3098b.m15650m0(int, boolean, i5.c, long):void");
    }

    /* renamed from: n0 */
    public final void m15651n0(int i6, boolean z5, List<C2390a> alternating) {
        C2706h.m14205f(alternating, "alternating");
        this.f13567D.m15718p(z5, i6, alternating);
    }

    /* renamed from: o0 */
    public final void m15652o0(boolean z5, int i6, int i7) {
        try {
            this.f13567D.m15720s(z5, i6, i7);
        } catch (IOException e6) {
            m15610K(e6);
        }
    }

    /* renamed from: p0 */
    public final void m15653p0(int i6, ErrorCode statusCode) {
        C2706h.m14205f(statusCode, "statusCode");
        this.f13567D.m15722y(i6, statusCode);
    }

    /* renamed from: q0 */
    public final void m15654q0(int i6, ErrorCode errorCode) {
        C2706h.m14205f(errorCode, "errorCode");
        this.f13578m.m156i(new k(this.f13573h + '[' + i6 + "] writeSynReset", true, this, i6, errorCode), 0L);
    }

    /* renamed from: r0 */
    public final void m15655r0(int i6, long j6) {
        this.f13578m.m156i(new l(this.f13573h + '[' + i6 + "] windowUpdate", true, this, i6, j6), 0L);
    }
}
