package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3111s;
import okhttp3.C3074a;
import okhttp3.C3109q;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.CertificatePinner;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3082f;
import p013b5.C1353g;
import p035e5.C2427m;
import p041f4.C2443b;
import p041f4.C2449h;
import p063i5.C2556b;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.connection.e */
/* loaded from: classes.dex */
public final class C3092e implements InterfaceC3081e {

    /* renamed from: c */
    private final C3116x f13498c;

    /* renamed from: f */
    private final C3117y f13499f;

    /* renamed from: g */
    private final boolean f13500g;

    /* renamed from: h */
    private final C3093f f13501h;

    /* renamed from: i */
    private final AbstractC3111s f13502i;

    /* renamed from: j */
    private final c f13503j;

    /* renamed from: k */
    private final AtomicBoolean f13504k;

    /* renamed from: l */
    private Object f13505l;

    /* renamed from: m */
    private C3091d f13506m;

    /* renamed from: n */
    private RealConnection f13507n;

    /* renamed from: o */
    private boolean f13508o;

    /* renamed from: p */
    private C3090c f13509p;

    /* renamed from: q */
    private boolean f13510q;

    /* renamed from: r */
    private boolean f13511r;

    /* renamed from: s */
    private boolean f13512s;

    /* renamed from: t */
    private volatile boolean f13513t;

    /* renamed from: u */
    private volatile C3090c f13514u;

    /* renamed from: v */
    private volatile RealConnection f13515v;

    /* renamed from: okhttp3.internal.connection.e$a */
    public final class a implements Runnable {

        /* renamed from: c */
        private final InterfaceC3082f f13516c;

        /* renamed from: f */
        private volatile AtomicInteger f13517f;

        /* renamed from: g */
        final /* synthetic */ C3092e f13518g;

        public a(C3092e c3092e, InterfaceC3082f responseCallback) {
            C2706h.m14205f(responseCallback, "responseCallback");
            this.f13518g = c3092e;
            this.f13516c = responseCallback;
            this.f13517f = new AtomicInteger(0);
        }

        /* renamed from: a */
        public final void m15547a(ExecutorService executorService) {
            C2706h.m14205f(executorService, "executorService");
            C3109q m15908l = this.f13518g.m15532l().m15908l();
            if (C3479d.f14480h && Thread.holdsLock(m15908l)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + m15908l);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e6) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e6);
                    this.f13518g.m15542v(interruptedIOException);
                    this.f13516c.mo11530b(this.f13518g, interruptedIOException);
                    this.f13518g.m15532l().m15908l().m15773e(this);
                }
            } catch (Throwable th) {
                this.f13518g.m15532l().m15908l().m15773e(this);
                throw th;
            }
        }

        /* renamed from: b */
        public final C3092e m15548b() {
            return this.f13518g;
        }

        /* renamed from: c */
        public final AtomicInteger m15549c() {
            return this.f13517f;
        }

        /* renamed from: d */
        public final String m15550d() {
            return this.f13518g.m15537q().m15963i().m15831h();
        }

        /* renamed from: e */
        public final void m15551e(a other) {
            C2706h.m14205f(other, "other");
            this.f13517f = other.f13517f;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z5;
            IOException e6;
            C3109q m15908l;
            String str = "OkHttp " + this.f13518g.m15543w();
            C3092e c3092e = this.f13518g;
            Thread currentThread = Thread.currentThread();
            String name = currentThread.getName();
            currentThread.setName(str);
            try {
                c3092e.f13503j.m13644v();
                try {
                    try {
                        z5 = true;
                    } catch (IOException e7) {
                        e6 = e7;
                        z5 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        z5 = false;
                    }
                    try {
                        this.f13516c.mo11529a(c3092e, c3092e.m15538r());
                        m15908l = c3092e.m15532l().m15908l();
                    } catch (IOException e8) {
                        e6 = e8;
                        if (z5) {
                            C2427m.f11771a.m13216g().m13206j("Callback failure for " + c3092e.m15520C(), 4, e6);
                        } else {
                            this.f13516c.mo11530b(c3092e, e6);
                        }
                        m15908l = c3092e.m15532l().m15908l();
                        m15908l.m15773e(this);
                    } catch (Throwable th3) {
                        th = th3;
                        c3092e.m15528g();
                        if (!z5) {
                            IOException iOException = new IOException("canceled due to " + th);
                            C2443b.m13273a(iOException, th);
                            this.f13516c.mo11530b(c3092e, iOException);
                        }
                        throw th;
                    }
                    m15908l.m15773e(this);
                } catch (Throwable th4) {
                    c3092e.m15532l().m15908l().m15773e(this);
                    throw th4;
                }
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* renamed from: okhttp3.internal.connection.e$b */
    public static final class b extends WeakReference<C3092e> {

        /* renamed from: a */
        private final Object f13519a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3092e referent, Object obj) {
            super(referent);
            C2706h.m14205f(referent, "referent");
            this.f13519a = obj;
        }

        /* renamed from: a */
        public final Object m15552a() {
            return this.f13519a;
        }
    }

    /* renamed from: okhttp3.internal.connection.e$c */
    public static final class c extends C2556b {
        c() {
        }

        @Override // p063i5.C2556b
        /* renamed from: B */
        protected void mo13012B() {
            C3092e.this.m15528g();
        }
    }

    public C3092e(C3116x client, C3117y originalRequest, boolean z5) {
        C2706h.m14205f(client, "client");
        C2706h.m14205f(originalRequest, "originalRequest");
        this.f13498c = client;
        this.f13499f = originalRequest;
        this.f13500g = z5;
        this.f13501h = client.m15905i().m15732a();
        this.f13502i = client.m15910n().mo15804a(this);
        c cVar = new c();
        cVar.mo13711g(client.m15902e(), TimeUnit.MILLISECONDS);
        this.f13503j = cVar;
        this.f13504k = new AtomicBoolean();
        this.f13512s = true;
    }

    /* renamed from: B */
    private final <E extends IOException> E m15519B(E e6) {
        if (this.f13508o || !this.f13503j.m13645w()) {
            return e6;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e6 != null) {
            interruptedIOException.initCause(e6);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public final String m15520C() {
        StringBuilder sb = new StringBuilder();
        sb.append(m15540t() ? "canceled " : "");
        sb.append(this.f13500g ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m15543w());
        return sb.toString();
    }

    /* renamed from: d */
    private final <E extends IOException> E m15523d(E e6) {
        Socket m15544x;
        boolean z5 = C3479d.f14480h;
        if (z5 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.f13507n;
        if (realConnection != null) {
            if (z5 && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                m15544x = m15544x();
            }
            if (this.f13507n == null) {
                if (m15544x != null) {
                    C3479d.m17162m(m15544x);
                }
                this.f13502i.m15788k(this, realConnection);
            } else {
                if (!(m15544x == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e7 = (E) m15519B(e6);
        if (e6 != null) {
            AbstractC3111s abstractC3111s = this.f13502i;
            C2706h.m14202c(e7);
            abstractC3111s.m15781d(this, e7);
        } else {
            this.f13502i.m15780c(this);
        }
        return e7;
    }

    /* renamed from: e */
    private final void m15524e() {
        this.f13505l = C2427m.f11771a.m13216g().mo13177h("response.body().close()");
        this.f13502i.m15782e(this);
    }

    /* renamed from: i */
    private final C3074a m15525i(C3113u c3113u) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (c3113u.m15832i()) {
            sSLSocketFactory = this.f13498c.m15898D();
            hostnameVerifier = this.f13498c.m15914r();
            certificatePinner = this.f13498c.m15903g();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new C3074a(c3113u.m15831h(), c3113u.m15835l(), this.f13498c.m15909m(), this.f13498c.m15897C(), sSLSocketFactory, hostnameVerifier, certificatePinner, this.f13498c.m15921y(), this.f13498c.m15920x(), this.f13498c.m15919w(), this.f13498c.m15906j(), this.f13498c.m15922z());
    }

    /* renamed from: A */
    public final void m15526A() {
        if (!(!this.f13508o)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f13508o = true;
        this.f13503j.m13645w();
    }

    /* renamed from: c */
    public final void m15527c(RealConnection connection) {
        C2706h.m14205f(connection, "connection");
        if (!C3479d.f14480h || Thread.holdsLock(connection)) {
            if (!(this.f13507n == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f13507n = connection;
            connection.m15472n().add(new b(this, this.f13505l));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    @Override // okhttp3.InterfaceC3081e
    /* renamed from: f */
    public void mo15439f(InterfaceC3082f responseCallback) {
        C2706h.m14205f(responseCallback, "responseCallback");
        if (!this.f13504k.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        m15524e();
        this.f13498c.m15908l().m15771a(new a(this, responseCallback));
    }

    /* renamed from: g */
    public void m15528g() {
        if (this.f13513t) {
            return;
        }
        this.f13513t = true;
        C3090c c3090c = this.f13514u;
        if (c3090c != null) {
            c3090c.m15490b();
        }
        RealConnection realConnection = this.f13515v;
        if (realConnection != null) {
            realConnection.m15469d();
        }
        this.f13502i.m15783f(this);
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C3092e clone() {
        return new C3092e(this.f13498c, this.f13499f, this.f13500g);
    }

    /* renamed from: j */
    public final void m15530j(C3117y request, boolean z5) {
        C2706h.m14205f(request, "request");
        if (!(this.f13509p == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            if (!(!this.f13511r)) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (!(!this.f13510q)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            C2449h c2449h = C2449h.f11828a;
        }
        if (z5) {
            this.f13506m = new C3091d(this.f13501h, m15525i(request.m15963i()), this, this.f13502i);
        }
    }

    /* renamed from: k */
    public final void m15531k(boolean z5) {
        C3090c c3090c;
        synchronized (this) {
            if (!this.f13512s) {
                throw new IllegalStateException("released".toString());
            }
            C2449h c2449h = C2449h.f11828a;
        }
        if (z5 && (c3090c = this.f13514u) != null) {
            c3090c.m15492d();
        }
        this.f13509p = null;
    }

    /* renamed from: l */
    public final C3116x m15532l() {
        return this.f13498c;
    }

    /* renamed from: m */
    public final RealConnection m15533m() {
        return this.f13507n;
    }

    /* renamed from: n */
    public final AbstractC3111s m15534n() {
        return this.f13502i;
    }

    /* renamed from: o */
    public final boolean m15535o() {
        return this.f13500g;
    }

    /* renamed from: p */
    public final C3090c m15536p() {
        return this.f13509p;
    }

    /* renamed from: q */
    public final C3117y m15537q() {
        return this.f13499f;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final okhttp3.C3075a0 m15538r() {
        /*
            r11 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            okhttp3.x r0 = r11.f13498c
            java.util.List r0 = r0.m15915s()
            kotlin.collections.C2660k.m14081r(r2, r0)
            b5.j r0 = new b5.j
            okhttp3.x r1 = r11.f13498c
            r0.<init>(r1)
            r2.add(r0)
            b5.a r0 = new b5.a
            okhttp3.x r1 = r11.f13498c
            okhttp3.o r1 = r1.m15907k()
            r0.<init>(r1)
            r2.add(r0)
            z4.a r0 = new z4.a
            okhttp3.x r1 = r11.f13498c
            r1.m15901d()
            r9 = 0
            r0.<init>(r9)
            r2.add(r0)
            okhttp3.internal.connection.a r0 = okhttp3.internal.connection.C3088a.f13465a
            r2.add(r0)
            boolean r0 = r11.f13500g
            if (r0 != 0) goto L46
            okhttp3.x r0 = r11.f13498c
            java.util.List r0 = r0.m15916t()
            kotlin.collections.C2660k.m14081r(r2, r0)
        L46:
            b5.b r0 = new b5.b
            boolean r1 = r11.f13500g
            r0.<init>(r1)
            r2.add(r0)
            b5.g r10 = new b5.g
            r3 = 0
            r4 = 0
            okhttp3.y r5 = r11.f13499f
            okhttp3.x r0 = r11.f13498c
            int r6 = r0.m15904h()
            okhttp3.x r0 = r11.f13498c
            int r7 = r0.m15895A()
            okhttp3.x r0 = r11.f13498c
            int r8 = r0.m15899F()
            r0 = r10
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            okhttp3.y r1 = r11.f13499f     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            okhttp3.a0 r1 = r10.mo7500a(r1)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            boolean r2 = r11.m15540t()     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            if (r2 != 0) goto L7e
            r11.m15542v(r9)
            return r1
        L7e:
            p160x4.C3479d.m17161l(r1)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            java.lang.String r2 = "Canceled"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
            throw r1     // Catch: java.lang.Throwable -> L89 java.io.IOException -> L8b
        L89:
            r1 = move-exception
            goto L9a
        L8b:
            r0 = move-exception
            r1 = 1
            java.io.IOException r0 = r11.m15542v(r0)     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Throwable"
            kotlin.jvm.internal.C2706h.m14203d(r0, r2)     // Catch: java.lang.Throwable -> L97
            throw r0     // Catch: java.lang.Throwable -> L97
        L97:
            r0 = move-exception
            r1 = r0
            r0 = 1
        L9a:
            if (r0 != 0) goto L9f
            r11.m15542v(r9)
        L9f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C3092e.m15538r():okhttp3.a0");
    }

    /* renamed from: s */
    public final C3090c m15539s(C1353g chain) {
        C2706h.m14205f(chain, "chain");
        synchronized (this) {
            if (!this.f13512s) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f13511r)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f13510q)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            C2449h c2449h = C2449h.f11828a;
        }
        C3091d c3091d = this.f13506m;
        C2706h.m14202c(c3091d);
        C3090c c3090c = new C3090c(this, this.f13502i, c3091d, c3091d.m15514a(this.f13498c, chain));
        this.f13509p = c3090c;
        this.f13514u = c3090c;
        synchronized (this) {
            this.f13510q = true;
            this.f13511r = true;
        }
        if (this.f13513t) {
            throw new IOException("Canceled");
        }
        return c3090c;
    }

    /* renamed from: t */
    public boolean m15540t() {
        return this.f13513t;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:44:0x0012, B:12:0x0021, B:14:0x0025, B:15:0x0027, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:27:0x0042, B:9:0x001b), top: B:43:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:44:0x0012, B:12:0x0021, B:14:0x0025, B:15:0x0027, B:17:0x002c, B:21:0x0035, B:23:0x0039, B:27:0x0042, B:9:0x001b), top: B:43:0x0012 }] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <E extends java.io.IOException> E m15541u(okhttp3.internal.connection.C3090c r2, boolean r3, boolean r4, E r5) {
        /*
            r1 = this;
            java.lang.String r0 = "exchange"
            kotlin.jvm.internal.C2706h.m14205f(r2, r0)
            okhttp3.internal.connection.c r0 = r1.f13514u
            boolean r2 = kotlin.jvm.internal.C2706h.m14200a(r2, r0)
            if (r2 != 0) goto Le
            return r5
        Le:
            monitor-enter(r1)
            r2 = 0
            if (r3 == 0) goto L19
            boolean r0 = r1.f13510q     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1f
            goto L19
        L17:
            r2 = move-exception
            goto L59
        L19:
            if (r4 == 0) goto L41
            boolean r0 = r1.f13511r     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L41
        L1f:
            if (r3 == 0) goto L23
            r1.f13510q = r2     // Catch: java.lang.Throwable -> L17
        L23:
            if (r4 == 0) goto L27
            r1.f13511r = r2     // Catch: java.lang.Throwable -> L17
        L27:
            boolean r3 = r1.f13510q     // Catch: java.lang.Throwable -> L17
            r4 = 1
            if (r3 != 0) goto L32
            boolean r0 = r1.f13511r     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L32
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            if (r3 != 0) goto L3e
            boolean r3 = r1.f13511r     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L3e
            boolean r3 = r1.f13512s     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L3e
            r2 = 1
        L3e:
            r3 = r2
            r2 = r0
            goto L42
        L41:
            r3 = 0
        L42:
            f4.h r4 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            if (r2 == 0) goto L51
            r2 = 0
            r1.f13514u = r2
            okhttp3.internal.connection.RealConnection r2 = r1.f13507n
            if (r2 == 0) goto L51
            r2.m15477s()
        L51:
            if (r3 == 0) goto L58
            java.io.IOException r2 = r1.m15523d(r5)
            return r2
        L58:
            return r5
        L59:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C3092e.m15541u(okhttp3.internal.connection.c, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    /* renamed from: v */
    public final IOException m15542v(IOException iOException) {
        boolean z5;
        synchronized (this) {
            z5 = false;
            if (this.f13512s) {
                this.f13512s = false;
                if (!this.f13510q && !this.f13511r) {
                    z5 = true;
                }
            }
            C2449h c2449h = C2449h.f11828a;
        }
        return z5 ? m15523d(iOException) : iOException;
    }

    /* renamed from: w */
    public final String m15543w() {
        return this.f13499f.m15963i().m15837n();
    }

    /* renamed from: x */
    public final Socket m15544x() {
        RealConnection realConnection = this.f13507n;
        C2706h.m14202c(realConnection);
        if (C3479d.f14480h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List<Reference<C3092e>> m15472n = realConnection.m15472n();
        Iterator<Reference<C3092e>> it = m15472n.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            }
            if (C2706h.m14200a(it.next().get(), this)) {
                break;
            }
            i6++;
        }
        if (!(i6 != -1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        m15472n.remove(i6);
        this.f13507n = null;
        if (m15472n.isEmpty()) {
            realConnection.m15463B(System.nanoTime());
            if (this.f13501h.m15556c(realConnection)) {
                return realConnection.m15465D();
            }
        }
        return null;
    }

    /* renamed from: y */
    public final boolean m15545y() {
        C3091d c3091d = this.f13506m;
        C2706h.m14202c(c3091d);
        return c3091d.m15516e();
    }

    /* renamed from: z */
    public final void m15546z(RealConnection realConnection) {
        this.f13515v = realConnection;
    }
}
