package p020c5;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.C3075a0;
import okhttp3.C3112t;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3107o;
import okhttp3.internal.connection.RealConnection;
import p013b5.C1351e;
import p013b5.C1355i;
import p013b5.C1357k;
import p013b5.InterfaceC1350d;
import p063i5.C2557c;
import p063i5.C2562h;
import p063i5.C2578x;
import p063i5.InterfaceC2558d;
import p063i5.InterfaceC2559e;
import p063i5.InterfaceC2575u;
import p063i5.InterfaceC2577w;
import p160x4.C3479d;

/* renamed from: c5.b */
/* loaded from: classes.dex */
public final class C1386b implements InterfaceC1350d {

    /* renamed from: h */
    public static final d f6145h = new d(null);

    /* renamed from: a */
    private final C3116x f6146a;

    /* renamed from: b */
    private final RealConnection f6147b;

    /* renamed from: c */
    private final InterfaceC2559e f6148c;

    /* renamed from: d */
    private final InterfaceC2558d f6149d;

    /* renamed from: e */
    private int f6150e;

    /* renamed from: f */
    private final C1385a f6151f;

    /* renamed from: g */
    private C3112t f6152g;

    /* renamed from: c5.b$a */
    private abstract class a implements InterfaceC2577w {

        /* renamed from: c */
        private final C2562h f6153c;

        /* renamed from: f */
        private boolean f6154f;

        public a() {
            this.f6153c = new C2562h(C1386b.this.f6148c.mo7618b());
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: b */
        public C2578x mo7618b() {
            return this.f6153c;
        }

        /* renamed from: c */
        protected final boolean m7619c() {
            return this.f6154f;
        }

        /* renamed from: f */
        public final void m7620f() {
            if (C1386b.this.f6150e == 6) {
                return;
            }
            if (C1386b.this.f6150e == 5) {
                C1386b.this.m7608r(this.f6153c);
                C1386b.this.f6150e = 6;
            } else {
                throw new IllegalStateException("state: " + C1386b.this.f6150e);
            }
        }

        /* renamed from: g */
        protected final void m7621g(boolean z5) {
            this.f6154f = z5;
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            try {
                return C1386b.this.f6148c.mo7622k(sink, j6);
            } catch (IOException e6) {
                C1386b.this.mo7486h().m15483y();
                m7620f();
                throw e6;
            }
        }
    }

    /* renamed from: c5.b$b */
    private final class b implements InterfaceC2575u {

        /* renamed from: c */
        private final C2562h f6156c;

        /* renamed from: f */
        private boolean f6157f;

        public b() {
            this.f6156c = new C2562h(C1386b.this.f6149d.mo7623b());
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: b */
        public C2578x mo7623b() {
            return this.f6156c;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f6157f) {
                return;
            }
            this.f6157f = true;
            C1386b.this.f6149d.mo13700x("0\r\n\r\n");
            C1386b.this.m7608r(this.f6156c);
            C1386b.this.f6150e = 3;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Flushable
        public synchronized void flush() {
            if (this.f6157f) {
                return;
            }
            C1386b.this.f6149d.flush();
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: v */
        public void mo7624v(C2557c source, long j6) {
            C2706h.m14205f(source, "source");
            if (!(!this.f6157f)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j6 == 0) {
                return;
            }
            C1386b.this.f6149d.mo13683d(j6);
            C1386b.this.f6149d.mo13700x("\r\n");
            C1386b.this.f6149d.mo7624v(source, j6);
            C1386b.this.f6149d.mo13700x("\r\n");
        }
    }

    /* renamed from: c5.b$c */
    private final class c extends a {

        /* renamed from: h */
        private final C3113u f6159h;

        /* renamed from: i */
        private long f6160i;

        /* renamed from: j */
        private boolean f6161j;

        /* renamed from: k */
        final /* synthetic */ C1386b f6162k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1386b c1386b, C3113u url) {
            super();
            C2706h.m14205f(url, "url");
            this.f6162k = c1386b;
            this.f6159h = url;
            this.f6160i = -1L;
            this.f6161j = true;
        }

        /* renamed from: h */
        private final void m7625h() {
            CharSequence m14317B0;
            if (this.f6160i != -1) {
                this.f6162k.f6148c.mo13687i();
            }
            try {
                this.f6160i = this.f6162k.f6148c.mo13702z();
                m14317B0 = StringsKt__StringsKt.m14317B0(this.f6162k.f6148c.mo13687i());
                String obj = m14317B0.toString();
                if (this.f6160i >= 0) {
                    if (!(obj.length() > 0) || C2749s.m14431C(obj, ";", false, 2, null)) {
                        if (this.f6160i == 0) {
                            this.f6161j = false;
                            C1386b c1386b = this.f6162k;
                            c1386b.f6152g = c1386b.f6151f.m7597a();
                            C3116x c3116x = this.f6162k.f6146a;
                            C2706h.m14202c(c3116x);
                            InterfaceC3107o m15907k = c3116x.m15907k();
                            C3113u c3113u = this.f6159h;
                            C3112t c3112t = this.f6162k.f6152g;
                            C2706h.m14202c(c3112t);
                            C1351e.m7492f(m15907k, c3113u, c3112t);
                            m7620f();
                            return;
                        }
                        return;
                    }
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f6160i + obj + '\"');
            } catch (NumberFormatException e6) {
                throw new ProtocolException(e6.getMessage());
            }
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m7619c()) {
                return;
            }
            if (this.f6161j && !C3479d.m17167r(this, 100, TimeUnit.MILLISECONDS)) {
                this.f6162k.mo7486h().m15483y();
                m7620f();
            }
            m7621g(true);
        }

        @Override // p020c5.C1386b.a, p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (!(true ^ m7619c())) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f6161j) {
                return -1L;
            }
            long j7 = this.f6160i;
            if (j7 == 0 || j7 == -1) {
                m7625h();
                if (!this.f6161j) {
                    return -1L;
                }
            }
            long mo7622k = super.mo7622k(sink, Math.min(j6, this.f6160i));
            if (mo7622k != -1) {
                this.f6160i -= mo7622k;
                return mo7622k;
            }
            this.f6162k.mo7486h().m15483y();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m7620f();
            throw protocolException;
        }
    }

    /* renamed from: c5.b$d */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: c5.b$e */
    private final class e extends a {

        /* renamed from: h */
        private long f6163h;

        public e(long j6) {
            super();
            this.f6163h = j6;
            if (j6 == 0) {
                m7620f();
            }
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m7619c()) {
                return;
            }
            if (this.f6163h != 0 && !C3479d.m17167r(this, 100, TimeUnit.MILLISECONDS)) {
                C1386b.this.mo7486h().m15483y();
                m7620f();
            }
            m7621g(true);
        }

        @Override // p020c5.C1386b.a, p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (!(true ^ m7619c())) {
                throw new IllegalStateException("closed".toString());
            }
            long j7 = this.f6163h;
            if (j7 == 0) {
                return -1L;
            }
            long mo7622k = super.mo7622k(sink, Math.min(j7, j6));
            if (mo7622k == -1) {
                C1386b.this.mo7486h().m15483y();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m7620f();
                throw protocolException;
            }
            long j8 = this.f6163h - mo7622k;
            this.f6163h = j8;
            if (j8 == 0) {
                m7620f();
            }
            return mo7622k;
        }
    }

    /* renamed from: c5.b$f */
    private final class f implements InterfaceC2575u {

        /* renamed from: c */
        private final C2562h f6165c;

        /* renamed from: f */
        private boolean f6166f;

        public f() {
            this.f6165c = new C2562h(C1386b.this.f6149d.mo7623b());
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: b */
        public C2578x mo7623b() {
            return this.f6165c;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f6166f) {
                return;
            }
            this.f6166f = true;
            C1386b.this.m7608r(this.f6165c);
            C1386b.this.f6150e = 3;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Flushable
        public void flush() {
            if (this.f6166f) {
                return;
            }
            C1386b.this.f6149d.flush();
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: v */
        public void mo7624v(C2557c source, long j6) {
            C2706h.m14205f(source, "source");
            if (!(!this.f6166f)) {
                throw new IllegalStateException("closed".toString());
            }
            C3479d.m17160k(source.size(), 0L, j6);
            C1386b.this.f6149d.mo7624v(source, j6);
        }
    }

    /* renamed from: c5.b$g */
    private final class g extends a {

        /* renamed from: h */
        private boolean f6168h;

        public g() {
            super();
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m7619c()) {
                return;
            }
            if (!this.f6168h) {
                m7620f();
            }
            m7621g(true);
        }

        @Override // p020c5.C1386b.a, p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (!(!m7619c())) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.f6168h) {
                return -1L;
            }
            long mo7622k = super.mo7622k(sink, j6);
            if (mo7622k != -1) {
                return mo7622k;
            }
            this.f6168h = true;
            m7620f();
            return -1L;
        }
    }

    public C1386b(C3116x c3116x, RealConnection connection, InterfaceC2559e source, InterfaceC2558d sink) {
        C2706h.m14205f(connection, "connection");
        C2706h.m14205f(source, "source");
        C2706h.m14205f(sink, "sink");
        this.f6146a = c3116x;
        this.f6147b = connection;
        this.f6148c = source;
        this.f6149d = sink;
        this.f6151f = new C1385a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m7608r(C2562h c2562h) {
        C2578x m13712i = c2562h.m13712i();
        c2562h.m13713j(C2578x.f12193e);
        m13712i.mo13705a();
        m13712i.mo13706b();
    }

    /* renamed from: s */
    private final boolean m7609s(C3117y c3117y) {
        boolean m14436q;
        m14436q = C2749s.m14436q("chunked", c3117y.m15958d("Transfer-Encoding"), true);
        return m14436q;
    }

    /* renamed from: t */
    private final boolean m7610t(C3075a0 c3075a0) {
        boolean m14436q;
        m14436q = C2749s.m14436q("chunked", C3075a0.m15375s(c3075a0, "Transfer-Encoding", null, 2, null), true);
        return m14436q;
    }

    /* renamed from: u */
    private final InterfaceC2575u m7611u() {
        if (this.f6150e == 1) {
            this.f6150e = 2;
            return new b();
        }
        throw new IllegalStateException(("state: " + this.f6150e).toString());
    }

    /* renamed from: v */
    private final InterfaceC2577w m7612v(C3113u c3113u) {
        if (this.f6150e == 4) {
            this.f6150e = 5;
            return new c(this, c3113u);
        }
        throw new IllegalStateException(("state: " + this.f6150e).toString());
    }

    /* renamed from: w */
    private final InterfaceC2577w m7613w(long j6) {
        if (this.f6150e == 4) {
            this.f6150e = 5;
            return new e(j6);
        }
        throw new IllegalStateException(("state: " + this.f6150e).toString());
    }

    /* renamed from: x */
    private final InterfaceC2575u m7614x() {
        if (this.f6150e == 1) {
            this.f6150e = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f6150e).toString());
    }

    /* renamed from: y */
    private final InterfaceC2577w m7615y() {
        if (this.f6150e == 4) {
            this.f6150e = 5;
            mo7486h().m15483y();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f6150e).toString());
    }

    /* renamed from: A */
    public final void m7616A(C3112t headers, String requestLine) {
        C2706h.m14205f(headers, "headers");
        C2706h.m14205f(requestLine, "requestLine");
        if (!(this.f6150e == 0)) {
            throw new IllegalStateException(("state: " + this.f6150e).toString());
        }
        this.f6149d.mo13700x(requestLine).mo13700x("\r\n");
        int size = headers.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f6149d.mo13700x(headers.m15806b(i6)).mo13700x(": ").mo13700x(headers.m15808d(i6)).mo13700x("\r\n");
        }
        this.f6149d.mo13700x("\r\n");
        this.f6150e = 1;
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: a */
    public void mo7479a() {
        this.f6149d.flush();
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: b */
    public void mo7480b(C3117y request) {
        C2706h.m14205f(request, "request");
        C1355i c1355i = C1355i.f6072a;
        Proxy.Type type = mo7486h().m15484z().m15420b().type();
        C2706h.m14204e(type, "connection.route().proxy.type()");
        m7616A(request.m15959e(), c1355i.m7514a(request, type));
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: c */
    public void mo7481c() {
        this.f6149d.flush();
    }

    @Override // p013b5.InterfaceC1350d
    public void cancel() {
        mo7486h().m15469d();
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: d */
    public long mo7482d(C3075a0 response) {
        C2706h.m14205f(response, "response");
        if (!C1351e.m7488b(response)) {
            return 0L;
        }
        if (m7610t(response)) {
            return -1L;
        }
        return C3479d.m17170u(response);
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: e */
    public InterfaceC2577w mo7483e(C3075a0 response) {
        long m17170u;
        C2706h.m14205f(response, "response");
        if (!C1351e.m7488b(response)) {
            m17170u = 0;
        } else {
            if (m7610t(response)) {
                return m7612v(response.m15381H().m15963i());
            }
            m17170u = C3479d.m17170u(response);
            if (m17170u == -1) {
                return m7615y();
            }
        }
        return m7613w(m17170u);
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: f */
    public InterfaceC2575u mo7484f(C3117y request, long j6) {
        C2706h.m14205f(request, "request");
        if (request.m15955a() != null && request.m15955a().m15976d()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (m7609s(request)) {
            return m7611u();
        }
        if (j6 != -1) {
            return m7614x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: g */
    public C3075a0.a mo7485g(boolean z5) {
        int i6 = this.f6150e;
        boolean z6 = false;
        if (!(i6 == 1 || i6 == 2 || i6 == 3)) {
            throw new IllegalStateException(("state: " + this.f6150e).toString());
        }
        try {
            C1357k m7522a = C1357k.f6075d.m7522a(this.f6151f.m7598b());
            C3075a0.a m15403k = new C3075a0.a().m15408p(m7522a.f6076a).m15399g(m7522a.f6077b).m15405m(m7522a.f6078c).m15403k(this.f6151f.m7597a());
            if (z5 && m7522a.f6077b == 100) {
                return null;
            }
            int i7 = m7522a.f6077b;
            if (i7 != 100) {
                if (102 <= i7 && i7 < 200) {
                    z6 = true;
                }
                if (!z6) {
                    this.f6150e = 4;
                    return m15403k;
                }
            }
            this.f6150e = 3;
            return m15403k;
        } catch (EOFException e6) {
            throw new IOException("unexpected end of stream on " + mo7486h().m15484z().m15419a().m15374l().m15837n(), e6);
        }
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: h */
    public RealConnection mo7486h() {
        return this.f6147b;
    }

    /* renamed from: z */
    public final void m7617z(C3075a0 response) {
        C2706h.m14205f(response, "response");
        long m17170u = C3479d.m17170u(response);
        if (m17170u == -1) {
            return;
        }
        InterfaceC2577w m7613w = m7613w(m17170u);
        C3479d.m17135K(m7613w, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        m7613w.close();
    }
}
