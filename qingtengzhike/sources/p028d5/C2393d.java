package p028d5;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3112t;
import okhttp3.internal.http2.C3098b;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p041f4.C2449h;
import p063i5.C2556b;
import p063i5.C2557c;
import p063i5.C2578x;
import p063i5.InterfaceC2559e;
import p063i5.InterfaceC2575u;
import p063i5.InterfaceC2577w;
import p160x4.C3479d;

/* renamed from: d5.d */
/* loaded from: classes.dex */
public final class C2393d {

    /* renamed from: o */
    public static final a f11568o = new a(null);

    /* renamed from: a */
    private final int f11569a;

    /* renamed from: b */
    private final C3098b f11570b;

    /* renamed from: c */
    private long f11571c;

    /* renamed from: d */
    private long f11572d;

    /* renamed from: e */
    private long f11573e;

    /* renamed from: f */
    private long f11574f;

    /* renamed from: g */
    private final ArrayDeque<C3112t> f11575g;

    /* renamed from: h */
    private boolean f11576h;

    /* renamed from: i */
    private final c f11577i;

    /* renamed from: j */
    private final b f11578j;

    /* renamed from: k */
    private final d f11579k;

    /* renamed from: l */
    private final d f11580l;

    /* renamed from: m */
    private ErrorCode f11581m;

    /* renamed from: n */
    private IOException f11582n;

    /* renamed from: d5.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: d5.d$b */
    public final class b implements InterfaceC2575u {

        /* renamed from: c */
        private boolean f11583c;

        /* renamed from: f */
        private final C2557c f11584f = new C2557c();

        /* renamed from: g */
        private C3112t f11585g;

        /* renamed from: h */
        private boolean f11586h;

        public b(boolean z5) {
            this.f11583c = z5;
        }

        /* renamed from: c */
        private final void m13003c(boolean z5) {
            long min;
            boolean z6;
            C2393d c2393d = C2393d.this;
            synchronized (c2393d) {
                c2393d.m12995s().m13644v();
                while (c2393d.m12994r() >= c2393d.m12993q() && !this.f11583c && !this.f11586h && c2393d.m12984h() == null) {
                    try {
                        c2393d.m12976D();
                    } finally {
                        c2393d.m12995s().m13013C();
                    }
                }
                c2393d.m12995s().m13013C();
                c2393d.m12980c();
                min = Math.min(c2393d.m12993q() - c2393d.m12994r(), this.f11584f.size());
                c2393d.m12974B(c2393d.m12994r() + min);
                z6 = z5 && min == this.f11584f.size();
                C2449h c2449h = C2449h.f11828a;
            }
            C2393d.this.m12995s().m13644v();
            try {
                C2393d.this.m12983g().m15650m0(C2393d.this.m12986j(), z6, this.f11584f, min);
            } finally {
                c2393d = C2393d.this;
            }
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: b */
        public C2578x mo7623b() {
            return C2393d.this.m12995s();
        }

        @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C2393d c2393d = C2393d.this;
            if (C3479d.f14480h && Thread.holdsLock(c2393d)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c2393d);
            }
            C2393d c2393d2 = C2393d.this;
            synchronized (c2393d2) {
                if (this.f11586h) {
                    return;
                }
                boolean z5 = c2393d2.m12984h() == null;
                C2449h c2449h = C2449h.f11828a;
                if (!C2393d.this.m12991o().f11583c) {
                    boolean z6 = this.f11584f.size() > 0;
                    if (this.f11585g != null) {
                        while (this.f11584f.size() > 0) {
                            m13003c(false);
                        }
                        C3098b m12983g = C2393d.this.m12983g();
                        int m12986j = C2393d.this.m12986j();
                        C3112t c3112t = this.f11585g;
                        C2706h.m14202c(c3112t);
                        m12983g.m15651n0(m12986j, z5, C3479d.m17138N(c3112t));
                    } else if (z6) {
                        while (this.f11584f.size() > 0) {
                            m13003c(true);
                        }
                    } else if (z5) {
                        C2393d.this.m12983g().m15650m0(C2393d.this.m12986j(), true, null, 0L);
                    }
                }
                synchronized (C2393d.this) {
                    this.f11586h = true;
                    C2449h c2449h2 = C2449h.f11828a;
                }
                C2393d.this.m12983g().flush();
                C2393d.this.m12979b();
            }
        }

        /* renamed from: f */
        public final boolean m13004f() {
            return this.f11586h;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Flushable
        public void flush() {
            C2393d c2393d = C2393d.this;
            if (C3479d.f14480h && Thread.holdsLock(c2393d)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c2393d);
            }
            C2393d c2393d2 = C2393d.this;
            synchronized (c2393d2) {
                c2393d2.m12980c();
                C2449h c2449h = C2449h.f11828a;
            }
            while (this.f11584f.size() > 0) {
                m13003c(false);
                C2393d.this.m12983g().flush();
            }
        }

        /* renamed from: g */
        public final boolean m13005g() {
            return this.f11583c;
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: v */
        public void mo7624v(C2557c source, long j6) {
            C2706h.m14205f(source, "source");
            C2393d c2393d = C2393d.this;
            if (!C3479d.f14480h || !Thread.holdsLock(c2393d)) {
                this.f11584f.mo7624v(source, j6);
                while (this.f11584f.size() >= PlaybackStateCompat.ACTION_PREPARE) {
                    m13003c(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c2393d);
            }
        }
    }

    /* renamed from: d5.d$c */
    public final class c implements InterfaceC2577w {

        /* renamed from: c */
        private final long f11588c;

        /* renamed from: f */
        private boolean f11589f;

        /* renamed from: g */
        private final C2557c f11590g = new C2557c();

        /* renamed from: h */
        private final C2557c f11591h = new C2557c();

        /* renamed from: i */
        private C3112t f11592i;

        /* renamed from: j */
        private boolean f11593j;

        public c(long j6, boolean z5) {
            this.f11588c = j6;
            this.f11589f = z5;
        }

        /* renamed from: l */
        private final void m13006l(long j6) {
            C2393d c2393d = C2393d.this;
            if (!C3479d.f14480h || !Thread.holdsLock(c2393d)) {
                C2393d.this.m12983g().m15649l0(j6);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c2393d);
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: b */
        public C2578x mo7618b() {
            return C2393d.this.m12989m();
        }

        /* renamed from: c */
        public final boolean m13007c() {
            return this.f11593j;
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            C2393d c2393d = C2393d.this;
            synchronized (c2393d) {
                this.f11593j = true;
                size = this.f11591h.size();
                this.f11591h.m13682c();
                C2706h.m14203d(c2393d, "null cannot be cast to non-null type java.lang.Object");
                c2393d.notifyAll();
                C2449h c2449h = C2449h.f11828a;
            }
            if (size > 0) {
                m13006l(size);
            }
            C2393d.this.m12979b();
        }

        /* renamed from: f */
        public final boolean m13008f() {
            return this.f11589f;
        }

        /* renamed from: g */
        public final void m13009g(InterfaceC2559e source, long j6) {
            boolean z5;
            boolean z6;
            boolean z7;
            C2706h.m14205f(source, "source");
            C2393d c2393d = C2393d.this;
            if (C3479d.f14480h && Thread.holdsLock(c2393d)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c2393d);
            }
            long j7 = j6;
            while (j7 > 0) {
                synchronized (C2393d.this) {
                    z5 = this.f11589f;
                    z6 = true;
                    z7 = this.f11591h.size() + j7 > this.f11588c;
                    C2449h c2449h = C2449h.f11828a;
                }
                if (z7) {
                    source.skip(j7);
                    C2393d.this.m12982f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z5) {
                    source.skip(j7);
                    return;
                }
                long mo7622k = source.mo7622k(this.f11590g, j7);
                if (mo7622k == -1) {
                    throw new EOFException();
                }
                j7 -= mo7622k;
                C2393d c2393d2 = C2393d.this;
                synchronized (c2393d2) {
                    if (this.f11593j) {
                        this.f11590g.m13682c();
                    } else {
                        if (this.f11591h.size() != 0) {
                            z6 = false;
                        }
                        this.f11591h.m13672Q(this.f11590g);
                        if (z6) {
                            C2706h.m14203d(c2393d2, "null cannot be cast to non-null type java.lang.Object");
                            c2393d2.notifyAll();
                        }
                    }
                }
            }
            m13006l(j6);
        }

        /* renamed from: h */
        public final void m13010h(boolean z5) {
            this.f11589f = z5;
        }

        /* renamed from: j */
        public final void m13011j(C3112t c3112t) {
            this.f11592i = c3112t;
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            IOException iOException;
            long j7;
            boolean z5;
            C2706h.m14205f(sink, "sink");
            long j8 = 0;
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            while (true) {
                C2393d c2393d = C2393d.this;
                synchronized (c2393d) {
                    c2393d.m12989m().m13644v();
                    try {
                        if (c2393d.m12984h() == null || this.f11589f) {
                            iOException = null;
                        } else {
                            iOException = c2393d.m12985i();
                            if (iOException == null) {
                                ErrorCode m12984h = c2393d.m12984h();
                                C2706h.m14202c(m12984h);
                                iOException = new StreamResetException(m12984h);
                            }
                        }
                        if (this.f11593j) {
                            throw new IOException("stream closed");
                        }
                        if (this.f11591h.size() > j8) {
                            C2557c c2557c = this.f11591h;
                            j7 = c2557c.mo7622k(sink, Math.min(j6, c2557c.size()));
                            c2393d.m12973A(c2393d.m12988l() + j7);
                            long m12988l = c2393d.m12988l() - c2393d.m12987k();
                            if (iOException == null && m12988l >= c2393d.m12983g().m15630Q().m13028c() / 2) {
                                c2393d.m12983g().m15655r0(c2393d.m12986j(), m12988l);
                                c2393d.m13002z(c2393d.m12988l());
                            }
                        } else if (this.f11589f || iOException != null) {
                            j7 = -1;
                        } else {
                            c2393d.m12976D();
                            j7 = -1;
                            z5 = true;
                            c2393d.m12989m().m13013C();
                            C2449h c2449h = C2449h.f11828a;
                        }
                        z5 = false;
                        c2393d.m12989m().m13013C();
                        C2449h c2449h2 = C2449h.f11828a;
                    } finally {
                    }
                }
                if (!z5) {
                    if (j7 != -1) {
                        return j7;
                    }
                    if (iOException == null) {
                        return -1L;
                    }
                    throw iOException;
                }
                j8 = 0;
            }
        }
    }

    /* renamed from: d5.d$d */
    public final class d extends C2556b {
        public d() {
        }

        @Override // p063i5.C2556b
        /* renamed from: B */
        protected void mo13012B() {
            C2393d.this.m12982f(ErrorCode.CANCEL);
            C2393d.this.m12983g().m15644f0();
        }

        /* renamed from: C */
        public final void m13013C() {
            if (m13645w()) {
                throw mo13014x(null);
            }
        }

        @Override // p063i5.C2556b
        /* renamed from: x */
        protected IOException mo13014x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public C2393d(int i6, C3098b connection, boolean z5, boolean z6, C3112t c3112t) {
        C2706h.m14205f(connection, "connection");
        this.f11569a = i6;
        this.f11570b = connection;
        this.f11574f = connection.m15631R().m13028c();
        ArrayDeque<C3112t> arrayDeque = new ArrayDeque<>();
        this.f11575g = arrayDeque;
        this.f11577i = new c(connection.m15630Q().m13028c(), z6);
        this.f11578j = new b(z5);
        this.f11579k = new d();
        this.f11580l = new d();
        if (c3112t == null) {
            if (!m12996t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!m12996t())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(c3112t);
        }
    }

    /* renamed from: e */
    private final boolean m12972e(ErrorCode errorCode, IOException iOException) {
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f11581m != null) {
                return false;
            }
            this.f11581m = errorCode;
            this.f11582n = iOException;
            C2706h.m14203d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f11577i.m13008f() && this.f11578j.m13005g()) {
                return false;
            }
            C2449h c2449h = C2449h.f11828a;
            this.f11570b.m15643e0(this.f11569a);
            return true;
        }
    }

    /* renamed from: A */
    public final void m12973A(long j6) {
        this.f11571c = j6;
    }

    /* renamed from: B */
    public final void m12974B(long j6) {
        this.f11573e = j6;
    }

    /* renamed from: C */
    public final synchronized C3112t m12975C() {
        C3112t removeFirst;
        this.f11579k.m13644v();
        while (this.f11575g.isEmpty() && this.f11581m == null) {
            try {
                m12976D();
            } catch (Throwable th) {
                this.f11579k.m13013C();
                throw th;
            }
        }
        this.f11579k.m13013C();
        if (!(!this.f11575g.isEmpty())) {
            IOException iOException = this.f11582n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f11581m;
            C2706h.m14202c(errorCode);
            throw new StreamResetException(errorCode);
        }
        removeFirst = this.f11575g.removeFirst();
        C2706h.m14204e(removeFirst, "headersQueue.removeFirst()");
        return removeFirst;
    }

    /* renamed from: D */
    public final void m12976D() {
        try {
            C2706h.m14203d(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: E */
    public final C2578x m12977E() {
        return this.f11580l;
    }

    /* renamed from: a */
    public final void m12978a(long j6) {
        this.f11574f += j6;
        if (j6 > 0) {
            C2706h.m14203d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* renamed from: b */
    public final void m12979b() {
        boolean z5;
        boolean m12997u;
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            z5 = !this.f11577i.m13008f() && this.f11577i.m13007c() && (this.f11578j.m13005g() || this.f11578j.m13004f());
            m12997u = m12997u();
            C2449h c2449h = C2449h.f11828a;
        }
        if (z5) {
            m12981d(ErrorCode.CANCEL, null);
        } else {
            if (m12997u) {
                return;
            }
            this.f11570b.m15643e0(this.f11569a);
        }
    }

    /* renamed from: c */
    public final void m12980c() {
        if (this.f11578j.m13004f()) {
            throw new IOException("stream closed");
        }
        if (this.f11578j.m13005g()) {
            throw new IOException("stream finished");
        }
        if (this.f11581m != null) {
            IOException iOException = this.f11582n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f11581m;
            C2706h.m14202c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    /* renamed from: d */
    public final void m12981d(ErrorCode rstStatusCode, IOException iOException) {
        C2706h.m14205f(rstStatusCode, "rstStatusCode");
        if (m12972e(rstStatusCode, iOException)) {
            this.f11570b.m15653p0(this.f11569a, rstStatusCode);
        }
    }

    /* renamed from: f */
    public final void m12982f(ErrorCode errorCode) {
        C2706h.m14205f(errorCode, "errorCode");
        if (m12972e(errorCode, null)) {
            this.f11570b.m15654q0(this.f11569a, errorCode);
        }
    }

    /* renamed from: g */
    public final C3098b m12983g() {
        return this.f11570b;
    }

    /* renamed from: h */
    public final synchronized ErrorCode m12984h() {
        return this.f11581m;
    }

    /* renamed from: i */
    public final IOException m12985i() {
        return this.f11582n;
    }

    /* renamed from: j */
    public final int m12986j() {
        return this.f11569a;
    }

    /* renamed from: k */
    public final long m12987k() {
        return this.f11572d;
    }

    /* renamed from: l */
    public final long m12988l() {
        return this.f11571c;
    }

    /* renamed from: m */
    public final d m12989m() {
        return this.f11579k;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p063i5.InterfaceC2575u m12990n() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f11576h     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto Le
            boolean r0 = r2.m12996t()     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto Lc
            goto Le
        Lc:
            r0 = 0
            goto Lf
        Le:
            r0 = 1
        Lf:
            if (r0 == 0) goto L17
            f4.h r0 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)
            d5.d$b r0 = r2.f11578j
            return r0
        L17:
            java.lang.String r0 = "reply before requesting the sink"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L23
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L23
            throw r1     // Catch: java.lang.Throwable -> L23
        L23:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p028d5.C2393d.m12990n():i5.u");
    }

    /* renamed from: o */
    public final b m12991o() {
        return this.f11578j;
    }

    /* renamed from: p */
    public final c m12992p() {
        return this.f11577i;
    }

    /* renamed from: q */
    public final long m12993q() {
        return this.f11574f;
    }

    /* renamed from: r */
    public final long m12994r() {
        return this.f11573e;
    }

    /* renamed from: s */
    public final d m12995s() {
        return this.f11580l;
    }

    /* renamed from: t */
    public final boolean m12996t() {
        return this.f11570b.m15625L() == ((this.f11569a & 1) == 1);
    }

    /* renamed from: u */
    public final synchronized boolean m12997u() {
        if (this.f11581m != null) {
            return false;
        }
        if ((this.f11577i.m13008f() || this.f11577i.m13007c()) && (this.f11578j.m13005g() || this.f11578j.m13004f())) {
            if (this.f11576h) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public final C2578x m12998v() {
        return this.f11579k;
    }

    /* renamed from: w */
    public final void m12999w(InterfaceC2559e source, int i6) {
        C2706h.m14205f(source, "source");
        if (!C3479d.f14480h || !Thread.holdsLock(this)) {
            this.f11577i.m13009g(source, i6);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:10:0x0038, B:14:0x0040, B:16:0x004f, B:17:0x0054, B:24:0x0046), top: B:9:0x0038 }] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m13000x(okhttp3.C3112t r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.C2706h.m14205f(r3, r0)
            boolean r0 = p160x4.C3479d.f14480h
            if (r0 == 0) goto L37
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto L10
            goto L37
        L10:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Thread "
            r4.append(r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r0 = r0.getName()
            r4.append(r0)
            java.lang.String r0 = " MUST NOT hold lock on "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L37:
            monitor-enter(r2)
            boolean r0 = r2.f11576h     // Catch: java.lang.Throwable -> L6d
            r1 = 1
            if (r0 == 0) goto L46
            if (r4 != 0) goto L40
            goto L46
        L40:
            d5.d$c r0 = r2.f11577i     // Catch: java.lang.Throwable -> L6d
            r0.m13011j(r3)     // Catch: java.lang.Throwable -> L6d
            goto L4d
        L46:
            r2.f11576h = r1     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayDeque<okhttp3.t> r0 = r2.f11575g     // Catch: java.lang.Throwable -> L6d
            r0.add(r3)     // Catch: java.lang.Throwable -> L6d
        L4d:
            if (r4 == 0) goto L54
            d5.d$c r3 = r2.f11577i     // Catch: java.lang.Throwable -> L6d
            r3.m13010h(r1)     // Catch: java.lang.Throwable -> L6d
        L54:
            boolean r3 = r2.m12997u()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "null cannot be cast to non-null type java.lang.Object"
            kotlin.jvm.internal.C2706h.m14203d(r2, r4)     // Catch: java.lang.Throwable -> L6d
            r2.notifyAll()     // Catch: java.lang.Throwable -> L6d
            f4.h r4 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r2)
            if (r3 != 0) goto L6c
            okhttp3.internal.http2.b r3 = r2.f11570b
            int r4 = r2.f11569a
            r3.m15643e0(r4)
        L6c:
            return
        L6d:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p028d5.C2393d.m13000x(okhttp3.t, boolean):void");
    }

    /* renamed from: y */
    public final synchronized void m13001y(ErrorCode errorCode) {
        C2706h.m14205f(errorCode, "errorCode");
        if (this.f11581m == null) {
            this.f11581m = errorCode;
            C2706h.m14203d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m13002z(long j6) {
        this.f11572d = j6;
    }
}
