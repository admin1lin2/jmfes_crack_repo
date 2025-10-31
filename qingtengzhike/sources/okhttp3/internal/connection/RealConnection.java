package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.C2663n;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.AbstractC3111s;
import okhttp3.C3074a;
import okhttp3.C3075a0;
import okhttp3.C3079c0;
import okhttp3.C3103k;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3085i;
import okhttp3.Protocol;
import okhttp3.internal.http2.C3098b;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p006a5.C0027e;
import p013b5.C1353g;
import p013b5.InterfaceC1350d;
import p020c5.C1386b;
import p028d5.C2392c;
import p028d5.C2393d;
import p028d5.C2396g;
import p035e5.C2427m;
import p056h5.AbstractC2515c;
import p056h5.C2516d;
import p063i5.C2566l;
import p063i5.C2578x;
import p063i5.InterfaceC2558d;
import p063i5.InterfaceC2559e;
import p097n4.InterfaceC3020a;
import p160x4.C3479d;

/* loaded from: classes.dex */
public final class RealConnection extends C3098b.c implements InterfaceC3085i {

    /* renamed from: t */
    public static final C3086a f13446t = new C3086a(null);

    /* renamed from: c */
    private final C3093f f13447c;

    /* renamed from: d */
    private final C3079c0 f13448d;

    /* renamed from: e */
    private Socket f13449e;

    /* renamed from: f */
    private Socket f13450f;

    /* renamed from: g */
    private Handshake f13451g;

    /* renamed from: h */
    private Protocol f13452h;

    /* renamed from: i */
    private C3098b f13453i;

    /* renamed from: j */
    private InterfaceC2559e f13454j;

    /* renamed from: k */
    private InterfaceC2558d f13455k;

    /* renamed from: l */
    private boolean f13456l;

    /* renamed from: m */
    private boolean f13457m;

    /* renamed from: n */
    private int f13458n;

    /* renamed from: o */
    private int f13459o;

    /* renamed from: p */
    private int f13460p;

    /* renamed from: q */
    private int f13461q;

    /* renamed from: r */
    private final List<Reference<C3092e>> f13462r;

    /* renamed from: s */
    private long f13463s;

    /* renamed from: okhttp3.internal.connection.RealConnection$a */
    public static final class C3086a {
        private C3086a() {
        }

        public /* synthetic */ C3086a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.connection.RealConnection$b */
    public /* synthetic */ class C3087b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13464a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13464a = iArr;
        }
    }

    public RealConnection(C3093f connectionPool, C3079c0 route) {
        C2706h.m14205f(connectionPool, "connectionPool");
        C2706h.m14205f(route, "route");
        this.f13447c = connectionPool;
        this.f13448d = route;
        this.f13461q = 1;
        this.f13462r = new ArrayList();
        this.f13463s = Long.MAX_VALUE;
    }

    /* renamed from: A */
    private final boolean m15452A(List<C3079c0> list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C3079c0 c3079c0 : list) {
            if (c3079c0.m15420b().type() == Proxy.Type.DIRECT && this.f13448d.m15420b().type() == Proxy.Type.DIRECT && C2706h.m14200a(this.f13448d.m15422d(), c3079c0.m15422d())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    private final void m15453E(int i6) {
        Socket socket = this.f13450f;
        C2706h.m14202c(socket);
        InterfaceC2559e interfaceC2559e = this.f13454j;
        C2706h.m14202c(interfaceC2559e);
        InterfaceC2558d interfaceC2558d = this.f13455k;
        C2706h.m14202c(interfaceC2558d);
        socket.setSoTimeout(0);
        C3098b m15656a = new C3098b.a(true, C0027e.f165i).m15672q(socket, this.f13448d.m15419a().m15374l().m15831h(), interfaceC2559e, interfaceC2558d).m15666k(this).m15667l(i6).m15656a();
        this.f13453i = m15656a;
        this.f13461q = C3098b.f13562G.m15673a().m13029d();
        C3098b.m15617k0(m15656a, false, null, 3, null);
    }

    /* renamed from: F */
    private final boolean m15454F(C3113u c3113u) {
        Handshake handshake;
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        C3113u m15374l = this.f13448d.m15419a().m15374l();
        if (c3113u.m15835l() != m15374l.m15835l()) {
            return false;
        }
        if (C2706h.m14200a(c3113u.m15831h(), m15374l.m15831h())) {
            return true;
        }
        if (this.f13457m || (handshake = this.f13451g) == null) {
            return false;
        }
        C2706h.m14202c(handshake);
        return m15456e(c3113u, handshake);
    }

    /* renamed from: e */
    private final boolean m15456e(C3113u c3113u, Handshake handshake) {
        List<Certificate> m15355d = handshake.m15355d();
        if (!m15355d.isEmpty()) {
            C2516d c2516d = C2516d.f11928a;
            String m15831h = c3113u.m15831h();
            Certificate certificate = m15355d.get(0);
            C2706h.m14203d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (c2516d.m13399e(m15831h, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private final void m15457h(int i6, int i7, InterfaceC3081e interfaceC3081e, AbstractC3111s abstractC3111s) {
        Socket createSocket;
        Proxy m15420b = this.f13448d.m15420b();
        C3074a m15419a = this.f13448d.m15419a();
        Proxy.Type type = m15420b.type();
        int i8 = type == null ? -1 : C3087b.f13464a[type.ordinal()];
        if (i8 == 1 || i8 == 2) {
            createSocket = m15419a.m15372j().createSocket();
            C2706h.m14202c(createSocket);
        } else {
            createSocket = new Socket(m15420b);
        }
        this.f13449e = createSocket;
        abstractC3111s.m15786i(interfaceC3081e, this.f13448d.m15422d(), m15420b);
        createSocket.setSoTimeout(i7);
        try {
            C2427m.f11771a.m13216g().mo13176f(createSocket, this.f13448d.m15422d(), i6);
            try {
                this.f13454j = C2566l.m13722b(C2566l.m13726f(createSocket));
                this.f13455k = C2566l.m13721a(C2566l.m13724d(createSocket));
            } catch (NullPointerException e6) {
                if (C2706h.m14200a(e6.getMessage(), "throw with null exception")) {
                    throw new IOException(e6);
                }
            }
        } catch (ConnectException e7) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f13448d.m15422d());
            connectException.initCause(e7);
            throw connectException;
        }
    }

    /* renamed from: i */
    private final void m15458i(C3089b c3089b) {
        String m14315h;
        final C3074a m15419a = this.f13448d.m15419a();
        SSLSocketFactory m15373k = m15419a.m15373k();
        SSLSocket sSLSocket = null;
        try {
            C2706h.m14202c(m15373k);
            Socket createSocket = m15373k.createSocket(this.f13449e, m15419a.m15374l().m15831h(), m15419a.m15374l().m15835l(), true);
            C2706h.m14203d(createSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                C3103k m15486a = c3089b.m15486a(sSLSocket2);
                if (m15486a.m15740h()) {
                    C2427m.f11771a.m13216g().mo13168e(sSLSocket2, m15419a.m15374l().m15831h(), m15419a.m15368f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f13241e;
                C2706h.m14204e(sslSocketSession, "sslSocketSession");
                final Handshake m15358a = companion.m15358a(sslSocketSession);
                HostnameVerifier m15367e = m15419a.m15367e();
                C2706h.m14202c(m15367e);
                if (m15367e.verify(m15419a.m15374l().m15831h(), sslSocketSession)) {
                    final CertificatePinner m15363a = m15419a.m15363a();
                    C2706h.m14202c(m15363a);
                    this.f13451g = new Handshake(m15358a.m15356e(), m15358a.m15353a(), m15358a.m15354c(), new InterfaceC3020a<List<? extends Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p097n4.InterfaceC3020a
                        public final List<? extends Certificate> invoke() {
                            AbstractC2515c m15343d = CertificatePinner.this.m15343d();
                            C2706h.m14202c(m15343d);
                            return m15343d.mo13285a(m15358a.m15355d(), m15419a.m15374l().m15831h());
                        }
                    });
                    m15363a.m15341b(m15419a.m15374l().m15831h(), new InterfaceC3020a<List<? extends X509Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // p097n4.InterfaceC3020a
                        public final List<? extends X509Certificate> invoke() {
                            Handshake handshake;
                            handshake = RealConnection.this.f13451g;
                            C2706h.m14202c(handshake);
                            List<Certificate> m15355d = handshake.m15355d();
                            ArrayList arrayList = new ArrayList(C2663n.m14101p(m15355d, 10));
                            for (Certificate certificate : m15355d) {
                                C2706h.m14203d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    String mo13169g = m15486a.m15740h() ? C2427m.f11771a.m13216g().mo13169g(sSLSocket2) : null;
                    this.f13450f = sSLSocket2;
                    this.f13454j = C2566l.m13722b(C2566l.m13726f(sSLSocket2));
                    this.f13455k = C2566l.m13721a(C2566l.m13724d(sSLSocket2));
                    this.f13452h = mo13169g != null ? Protocol.Companion.m15360a(mo13169g) : Protocol.HTTP_1_1;
                    C2427m.f11771a.m13216g().mo13192b(sSLSocket2);
                    return;
                }
                List<Certificate> m15355d = m15358a.m15355d();
                if (!(!m15355d.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + m15419a.m15374l().m15831h() + " not verified (no certificates)");
                }
                Certificate certificate = m15355d.get(0);
                C2706h.m14203d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                m14315h = StringsKt__IndentKt.m14315h("\n              |Hostname " + m15419a.m15374l().m15831h() + " not verified:\n              |    certificate: " + CertificatePinner.f13233c.m15346a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + C2516d.f11928a.m13398a(x509Certificate) + "\n              ", null, 1, null);
                throw new SSLPeerUnverifiedException(m14315h);
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C2427m.f11771a.m13216g().mo13192b(sSLSocket);
                }
                if (sSLSocket != null) {
                    C3479d.m17162m(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: j */
    private final void m15459j(int i6, int i7, int i8, InterfaceC3081e interfaceC3081e, AbstractC3111s abstractC3111s) {
        C3117y m15461l = m15461l();
        C3113u m15963i = m15461l.m15963i();
        for (int i9 = 0; i9 < 21; i9++) {
            m15457h(i6, i7, interfaceC3081e, abstractC3111s);
            m15461l = m15460k(i7, i8, m15461l, m15963i);
            if (m15461l == null) {
                return;
            }
            Socket socket = this.f13449e;
            if (socket != null) {
                C3479d.m17162m(socket);
            }
            this.f13449e = null;
            this.f13455k = null;
            this.f13454j = null;
            abstractC3111s.m15784g(interfaceC3081e, this.f13448d.m15422d(), this.f13448d.m15420b(), null);
        }
    }

    /* renamed from: k */
    private final C3117y m15460k(int i6, int i7, C3117y c3117y, C3113u c3113u) {
        boolean m14436q;
        String str = "CONNECT " + C3479d.m17140P(c3113u, true) + " HTTP/1.1";
        while (true) {
            InterfaceC2559e interfaceC2559e = this.f13454j;
            C2706h.m14202c(interfaceC2559e);
            InterfaceC2558d interfaceC2558d = this.f13455k;
            C2706h.m14202c(interfaceC2558d);
            C1386b c1386b = new C1386b(null, this, interfaceC2559e, interfaceC2558d);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC2559e.mo7618b().mo13711g(i6, timeUnit);
            interfaceC2558d.mo7623b().mo13711g(i7, timeUnit);
            c1386b.m7616A(c3117y.m15959e(), str);
            c1386b.mo7479a();
            C3075a0.a mo7485g = c1386b.mo7485g(false);
            C2706h.m14202c(mo7485g);
            C3075a0 m15397c = mo7485g.m15410r(c3117y).m15397c();
            c1386b.m7617z(m15397c);
            int m15387j = m15397c.m15387j();
            if (m15387j == 200) {
                if (interfaceC2559e.mo13681a().mo13690m() && interfaceC2558d.mo13681a().mo13690m()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (m15387j != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + m15397c.m15387j());
            }
            C3117y mo15412a = this.f13448d.m15419a().m15370h().mo15412a(this.f13448d, m15397c);
            if (mo15412a == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            m14436q = C2749s.m14436q("close", C3075a0.m15375s(m15397c, "Connection", null, 2, null), true);
            if (m14436q) {
                return mo15412a;
            }
            c3117y = mo15412a;
        }
    }

    /* renamed from: l */
    private final C3117y m15461l() {
        C3117y m15965b = new C3117y.a().m15972i(this.f13448d.m15419a().m15374l()).m15968e("CONNECT", null).m15966c("Host", C3479d.m17140P(this.f13448d.m15419a().m15374l(), true)).m15966c("Proxy-Connection", "Keep-Alive").m15966c("User-Agent", "okhttp/4.12.0").m15965b();
        C3117y mo15412a = this.f13448d.m15419a().m15370h().mo15412a(this.f13448d, new C3075a0.a().m15410r(m15965b).m15408p(Protocol.HTTP_1_1).m15399g(407).m15405m("Preemptive Authenticate").m15396b(C3479d.f14475c).m15411s(-1L).m15409q(-1L).m15402j("Proxy-Authenticate", "OkHttp-Preemptive").m15397c());
        return mo15412a == null ? m15965b : mo15412a;
    }

    /* renamed from: m */
    private final void m15462m(C3089b c3089b, int i6, InterfaceC3081e interfaceC3081e, AbstractC3111s abstractC3111s) {
        if (this.f13448d.m15419a().m15373k() != null) {
            abstractC3111s.m15777B(interfaceC3081e);
            m15458i(c3089b);
            abstractC3111s.m15776A(interfaceC3081e, this.f13451g);
            if (this.f13452h == Protocol.HTTP_2) {
                m15453E(i6);
                return;
            }
            return;
        }
        List<Protocol> m15368f = this.f13448d.m15419a().m15368f();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!m15368f.contains(protocol)) {
            this.f13450f = this.f13449e;
            this.f13452h = Protocol.HTTP_1_1;
        } else {
            this.f13450f = this.f13449e;
            this.f13452h = protocol;
            m15453E(i6);
        }
    }

    /* renamed from: B */
    public final void m15463B(long j6) {
        this.f13463s = j6;
    }

    /* renamed from: C */
    public final void m15464C(boolean z5) {
        this.f13456l = z5;
    }

    /* renamed from: D */
    public Socket m15465D() {
        Socket socket = this.f13450f;
        C2706h.m14202c(socket);
        return socket;
    }

    /* renamed from: G */
    public final synchronized void m15466G(C3092e call, IOException iOException) {
        int i6;
        C2706h.m14205f(call, "call");
        if (iOException instanceof StreamResetException) {
            if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                int i7 = this.f13460p + 1;
                this.f13460p = i7;
                if (i7 > 1) {
                    this.f13456l = true;
                    i6 = this.f13458n;
                    this.f13458n = i6 + 1;
                }
            } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.m15540t()) {
                this.f13456l = true;
                i6 = this.f13458n;
                this.f13458n = i6 + 1;
            }
        } else if (!m15480v() || (iOException instanceof ConnectionShutdownException)) {
            this.f13456l = true;
            if (this.f13459o == 0) {
                if (iOException != null) {
                    m15471g(call.m15532l(), this.f13448d, iOException);
                }
                i6 = this.f13458n;
                this.f13458n = i6 + 1;
            }
        }
    }

    @Override // okhttp3.internal.http2.C3098b.c
    /* renamed from: a */
    public synchronized void mo15467a(C3098b connection, C2396g settings) {
        C2706h.m14205f(connection, "connection");
        C2706h.m14205f(settings, "settings");
        this.f13461q = settings.m13029d();
    }

    @Override // okhttp3.internal.http2.C3098b.c
    /* renamed from: b */
    public void mo15468b(C2393d stream) {
        C2706h.m14205f(stream, "stream");
        stream.m12981d(ErrorCode.REFUSED_STREAM, null);
    }

    /* renamed from: d */
    public final void m15469d() {
        Socket socket = this.f13449e;
        if (socket != null) {
            C3479d.m17162m(socket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15470f(int r17, int r18, int r19, int r20, boolean r21, okhttp3.InterfaceC3081e r22, okhttp3.AbstractC3111s r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.m15470f(int, int, int, int, boolean, okhttp3.e, okhttp3.s):void");
    }

    /* renamed from: g */
    public final void m15471g(C3116x client, C3079c0 failedRoute, IOException failure) {
        C2706h.m14205f(client, "client");
        C2706h.m14205f(failedRoute, "failedRoute");
        C2706h.m14205f(failure, "failure");
        if (failedRoute.m15420b().type() != Proxy.Type.DIRECT) {
            C3074a m15419a = failedRoute.m15419a();
            m15419a.m15371i().connectFailed(m15419a.m15374l().m15840q(), failedRoute.m15420b().address(), failure);
        }
        client.m15913q().m15559b(failedRoute);
    }

    /* renamed from: n */
    public final List<Reference<C3092e>> m15472n() {
        return this.f13462r;
    }

    /* renamed from: o */
    public final long m15473o() {
        return this.f13463s;
    }

    /* renamed from: p */
    public final boolean m15474p() {
        return this.f13456l;
    }

    /* renamed from: q */
    public final int m15475q() {
        return this.f13458n;
    }

    /* renamed from: r */
    public Handshake m15476r() {
        return this.f13451g;
    }

    /* renamed from: s */
    public final synchronized void m15477s() {
        this.f13459o++;
    }

    /* renamed from: t */
    public final boolean m15478t(C3074a address, List<C3079c0> list) {
        C2706h.m14205f(address, "address");
        if (C3479d.f14480h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f13462r.size() >= this.f13461q || this.f13456l || !this.f13448d.m15419a().m15366d(address)) {
            return false;
        }
        if (C2706h.m14200a(address.m15374l().m15831h(), m15484z().m15419a().m15374l().m15831h())) {
            return true;
        }
        if (this.f13453i == null || list == null || !m15452A(list) || address.m15367e() != C2516d.f11928a || !m15454F(address.m15374l())) {
            return false;
        }
        try {
            CertificatePinner m15363a = address.m15363a();
            C2706h.m14202c(m15363a);
            String m15831h = address.m15374l().m15831h();
            Handshake m15476r = m15476r();
            C2706h.m14202c(m15476r);
            m15363a.m15340a(m15831h, m15476r.m15355d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f13448d.m15419a().m15374l().m15831h());
        sb.append(':');
        sb.append(this.f13448d.m15419a().m15374l().m15835l());
        sb.append(", proxy=");
        sb.append(this.f13448d.m15420b());
        sb.append(" hostAddress=");
        sb.append(this.f13448d.m15422d());
        sb.append(" cipherSuite=");
        Handshake handshake = this.f13451g;
        if (handshake == null || (obj = handshake.m15353a()) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f13452h);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean m15479u(boolean z5) {
        long j6;
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.f13449e;
        C2706h.m14202c(socket);
        Socket socket2 = this.f13450f;
        C2706h.m14202c(socket2);
        InterfaceC2559e interfaceC2559e = this.f13454j;
        C2706h.m14202c(interfaceC2559e);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C3098b c3098b = this.f13453i;
        if (c3098b != null) {
            return c3098b.m15636W(nanoTime);
        }
        synchronized (this) {
            j6 = nanoTime - this.f13463s;
        }
        if (j6 < 10000000000L || !z5) {
            return true;
        }
        return C3479d.m17129E(socket2, interfaceC2559e);
    }

    /* renamed from: v */
    public final boolean m15480v() {
        return this.f13453i != null;
    }

    /* renamed from: w */
    public final InterfaceC1350d m15481w(C3116x client, C1353g chain) {
        C2706h.m14205f(client, "client");
        C2706h.m14205f(chain, "chain");
        Socket socket = this.f13450f;
        C2706h.m14202c(socket);
        InterfaceC2559e interfaceC2559e = this.f13454j;
        C2706h.m14202c(interfaceC2559e);
        InterfaceC2558d interfaceC2558d = this.f13455k;
        C2706h.m14202c(interfaceC2558d);
        C3098b c3098b = this.f13453i;
        if (c3098b != null) {
            return new C2392c(client, this, chain, c3098b);
        }
        socket.setSoTimeout(chain.m7509k());
        C2578x mo7618b = interfaceC2559e.mo7618b();
        long m7506h = chain.m7506h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mo7618b.mo13711g(m7506h, timeUnit);
        interfaceC2558d.mo7623b().mo13711g(chain.m7508j(), timeUnit);
        return new C1386b(client, this, interfaceC2559e, interfaceC2558d);
    }

    /* renamed from: x */
    public final synchronized void m15482x() {
        this.f13457m = true;
    }

    /* renamed from: y */
    public final synchronized void m15483y() {
        this.f13456l = true;
    }

    /* renamed from: z */
    public C3079c0 m15484z() {
        return this.f13448d;
    }
}
