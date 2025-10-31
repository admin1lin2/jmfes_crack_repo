package p063i5;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;

/* renamed from: i5.b */
/* loaded from: classes.dex */
public class C2556b extends C2578x {

    /* renamed from: i */
    public static final a f12129i = new a(null);

    /* renamed from: j */
    private static final ReentrantLock f12130j;

    /* renamed from: k */
    private static final Condition f12131k;

    /* renamed from: l */
    private static final long f12132l;

    /* renamed from: m */
    private static final long f12133m;

    /* renamed from: n */
    private static C2556b f12134n;

    /* renamed from: f */
    private boolean f12135f;

    /* renamed from: g */
    private C2556b f12136g;

    /* renamed from: h */
    private long f12137h;

    /* renamed from: i5.b$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public final boolean m13649d(C2556b c2556b) {
            ReentrantLock m13653f = C2556b.f12129i.m13653f();
            m13653f.lock();
            try {
                if (!c2556b.f12135f) {
                    return false;
                }
                c2556b.f12135f = false;
                for (C2556b c2556b2 = C2556b.f12134n; c2556b2 != null; c2556b2 = c2556b2.f12136g) {
                    if (c2556b2.f12136g == c2556b) {
                        c2556b2.f12136g = c2556b.f12136g;
                        c2556b.f12136g = null;
                        return false;
                    }
                }
                m13653f.unlock();
                return true;
            } finally {
                m13653f.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0061 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:3:0x0009, B:5:0x0011, B:7:0x001a, B:8:0x002a, B:11:0x0036, B:12:0x003f, B:13:0x0050, B:14:0x0058, B:16:0x0061, B:18:0x0071, B:21:0x0076, B:23:0x0086, B:24:0x008f, B:32:0x0049, B:33:0x0095, B:34:0x009a, B:35:0x009b, B:36:0x00a6), top: B:2:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:3:0x0009, B:5:0x0011, B:7:0x001a, B:8:0x002a, B:11:0x0036, B:12:0x003f, B:13:0x0050, B:14:0x0058, B:16:0x0061, B:18:0x0071, B:21:0x0076, B:23:0x0086, B:24:0x008f, B:32:0x0049, B:33:0x0095, B:34:0x009a, B:35:0x009b, B:36:0x00a6), top: B:2:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0076 A[EDGE_INSN: B:28:0x0076->B:21:0x0076 BREAK  A[LOOP:0: B:14:0x0058->B:18:0x0071], SYNTHETIC] */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m13650g(p063i5.C2556b r7, long r8, boolean r10) {
            /*
                r6 = this;
                i5.b$a r0 = p063i5.C2556b.f12129i
                java.util.concurrent.locks.ReentrantLock r0 = r0.m13653f()
                r0.lock()
                boolean r1 = p063i5.C2556b.m13633m(r7)     // Catch: java.lang.Throwable -> La7
                r2 = 1
                r1 = r1 ^ r2
                if (r1 == 0) goto L9b
                p063i5.C2556b.m13638s(r7, r2)     // Catch: java.lang.Throwable -> La7
                i5.b r1 = p063i5.C2556b.m13630j()     // Catch: java.lang.Throwable -> La7
                if (r1 != 0) goto L2a
                i5.b r1 = new i5.b     // Catch: java.lang.Throwable -> La7
                r1.<init>()     // Catch: java.lang.Throwable -> La7
                p063i5.C2556b.m13637r(r1)     // Catch: java.lang.Throwable -> La7
                i5.b$b r1 = new i5.b$b     // Catch: java.lang.Throwable -> La7
                r1.<init>()     // Catch: java.lang.Throwable -> La7
                r1.start()     // Catch: java.lang.Throwable -> La7
            L2a:
                long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> La7
                r3 = 0
                int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r5 == 0) goto L44
                if (r10 == 0) goto L44
                long r3 = r7.mo13707c()     // Catch: java.lang.Throwable -> La7
                long r3 = r3 - r1
                long r8 = java.lang.Math.min(r8, r3)     // Catch: java.lang.Throwable -> La7
            L3f:
                long r8 = r8 + r1
                p063i5.C2556b.m13640u(r7, r8)     // Catch: java.lang.Throwable -> La7
                goto L50
            L44:
                if (r5 == 0) goto L47
                goto L3f
            L47:
                if (r10 == 0) goto L95
                long r8 = r7.mo13707c()     // Catch: java.lang.Throwable -> La7
                p063i5.C2556b.m13640u(r7, r8)     // Catch: java.lang.Throwable -> La7
            L50:
                long r8 = p063i5.C2556b.m13636q(r7, r1)     // Catch: java.lang.Throwable -> La7
                i5.b r10 = p063i5.C2556b.m13630j()     // Catch: java.lang.Throwable -> La7
            L58:
                kotlin.jvm.internal.C2706h.m14202c(r10)     // Catch: java.lang.Throwable -> La7
                i5.b r3 = p063i5.C2556b.m13635o(r10)     // Catch: java.lang.Throwable -> La7
                if (r3 == 0) goto L76
                i5.b r3 = p063i5.C2556b.m13635o(r10)     // Catch: java.lang.Throwable -> La7
                kotlin.jvm.internal.C2706h.m14202c(r3)     // Catch: java.lang.Throwable -> La7
                long r3 = p063i5.C2556b.m13636q(r3, r1)     // Catch: java.lang.Throwable -> La7
                int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r5 >= 0) goto L71
                goto L76
            L71:
                i5.b r10 = p063i5.C2556b.m13635o(r10)     // Catch: java.lang.Throwable -> La7
                goto L58
            L76:
                i5.b r8 = p063i5.C2556b.m13635o(r10)     // Catch: java.lang.Throwable -> La7
                p063i5.C2556b.m13639t(r7, r8)     // Catch: java.lang.Throwable -> La7
                p063i5.C2556b.m13639t(r10, r7)     // Catch: java.lang.Throwable -> La7
                i5.b r7 = p063i5.C2556b.m13630j()     // Catch: java.lang.Throwable -> La7
                if (r10 != r7) goto L8f
                i5.b$a r7 = p063i5.C2556b.f12129i     // Catch: java.lang.Throwable -> La7
                java.util.concurrent.locks.Condition r7 = r7.m13652e()     // Catch: java.lang.Throwable -> La7
                r7.signal()     // Catch: java.lang.Throwable -> La7
            L8f:
                f4.h r7 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> La7
                r0.unlock()
                return
            L95:
                java.lang.AssertionError r7 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> La7
                r7.<init>()     // Catch: java.lang.Throwable -> La7
                throw r7     // Catch: java.lang.Throwable -> La7
            L9b:
                java.lang.String r7 = "Unbalanced enter/exit"
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La7
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> La7
                r8.<init>(r7)     // Catch: java.lang.Throwable -> La7
                throw r8     // Catch: java.lang.Throwable -> La7
            La7:
                r7 = move-exception
                r0.unlock()
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p063i5.C2556b.a.m13650g(i5.b, long, boolean):void");
        }

        /* renamed from: c */
        public final C2556b m13651c() {
            C2556b c2556b = C2556b.f12134n;
            C2706h.m14202c(c2556b);
            C2556b c2556b2 = c2556b.f12136g;
            long nanoTime = System.nanoTime();
            if (c2556b2 == null) {
                m13652e().await(C2556b.f12132l, TimeUnit.MILLISECONDS);
                C2556b c2556b3 = C2556b.f12134n;
                C2706h.m14202c(c2556b3);
                if (c2556b3.f12136g != null || System.nanoTime() - nanoTime < C2556b.f12133m) {
                    return null;
                }
                return C2556b.f12134n;
            }
            long m13641y = c2556b2.m13641y(nanoTime);
            if (m13641y > 0) {
                m13652e().await(m13641y, TimeUnit.NANOSECONDS);
                return null;
            }
            C2556b c2556b4 = C2556b.f12134n;
            C2706h.m14202c(c2556b4);
            c2556b4.f12136g = c2556b2.f12136g;
            c2556b2.f12136g = null;
            return c2556b2;
        }

        /* renamed from: e */
        public final Condition m13652e() {
            return C2556b.f12131k;
        }

        /* renamed from: f */
        public final ReentrantLock m13653f() {
            return C2556b.f12130j;
        }
    }

    /* renamed from: i5.b$b */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock m13653f;
            C2556b m13651c;
            while (true) {
                try {
                    a aVar = C2556b.f12129i;
                    m13653f = aVar.m13653f();
                    m13653f.lock();
                    try {
                        m13651c = aVar.m13651c();
                    } finally {
                        m13653f.unlock();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
                if (m13651c == C2556b.f12134n) {
                    C2556b.f12134n = null;
                    return;
                }
                C2449h c2449h = C2449h.f11828a;
                m13653f.unlock();
                if (m13651c != null) {
                    m13651c.mo13012B();
                }
            }
        }
    }

    /* renamed from: i5.b$c */
    public static final class c implements InterfaceC2575u {

        /* renamed from: f */
        final /* synthetic */ InterfaceC2575u f12139f;

        c(InterfaceC2575u interfaceC2575u) {
            this.f12139f = interfaceC2575u;
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C2556b mo7623b() {
            return C2556b.this;
        }

        @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C2556b c2556b = C2556b.this;
            InterfaceC2575u interfaceC2575u = this.f12139f;
            c2556b.m13644v();
            try {
                interfaceC2575u.close();
                C2449h c2449h = C2449h.f11828a;
                if (c2556b.m13645w()) {
                    throw c2556b.m13643p(null);
                }
            } catch (IOException e6) {
                if (!c2556b.m13645w()) {
                    throw e6;
                }
                throw c2556b.m13643p(e6);
            } finally {
                c2556b.m13645w();
            }
        }

        @Override // p063i5.InterfaceC2575u, java.io.Flushable
        public void flush() {
            C2556b c2556b = C2556b.this;
            InterfaceC2575u interfaceC2575u = this.f12139f;
            c2556b.m13644v();
            try {
                interfaceC2575u.flush();
                C2449h c2449h = C2449h.f11828a;
                if (c2556b.m13645w()) {
                    throw c2556b.m13643p(null);
                }
            } catch (IOException e6) {
                if (!c2556b.m13645w()) {
                    throw e6;
                }
                throw c2556b.m13643p(e6);
            } finally {
                c2556b.m13645w();
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f12139f + ')';
        }

        @Override // p063i5.InterfaceC2575u
        /* renamed from: v */
        public void mo7624v(C2557c source, long j6) {
            C2706h.m14205f(source, "source");
            C2555a.m13621b(source.size(), 0L, j6);
            while (true) {
                long j7 = 0;
                if (j6 <= 0) {
                    return;
                }
                C2573s c2573s = source.f12142c;
                while (true) {
                    C2706h.m14202c(c2573s);
                    if (j7 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        break;
                    }
                    j7 += c2573s.f12181c - c2573s.f12180b;
                    if (j7 >= j6) {
                        j7 = j6;
                        break;
                    }
                    c2573s = c2573s.f12184f;
                }
                C2556b c2556b = C2556b.this;
                InterfaceC2575u interfaceC2575u = this.f12139f;
                c2556b.m13644v();
                try {
                    interfaceC2575u.mo7624v(source, j7);
                    C2449h c2449h = C2449h.f11828a;
                    if (c2556b.m13645w()) {
                        throw c2556b.m13643p(null);
                    }
                    j6 -= j7;
                } catch (IOException e6) {
                    if (!c2556b.m13645w()) {
                        throw e6;
                    }
                    throw c2556b.m13643p(e6);
                } finally {
                    c2556b.m13645w();
                }
            }
        }
    }

    /* renamed from: i5.b$d */
    public static final class d implements InterfaceC2577w {

        /* renamed from: f */
        final /* synthetic */ InterfaceC2577w f12141f;

        d(InterfaceC2577w interfaceC2577w) {
            this.f12141f = interfaceC2577w;
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C2556b mo7618b() {
            return C2556b.this;
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C2556b c2556b = C2556b.this;
            InterfaceC2577w interfaceC2577w = this.f12141f;
            c2556b.m13644v();
            try {
                interfaceC2577w.close();
                C2449h c2449h = C2449h.f11828a;
                if (c2556b.m13645w()) {
                    throw c2556b.m13643p(null);
                }
            } catch (IOException e6) {
                if (!c2556b.m13645w()) {
                    throw e6;
                }
                throw c2556b.m13643p(e6);
            } finally {
                c2556b.m13645w();
            }
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            C2556b c2556b = C2556b.this;
            InterfaceC2577w interfaceC2577w = this.f12141f;
            c2556b.m13644v();
            try {
                long mo7622k = interfaceC2577w.mo7622k(sink, j6);
                if (c2556b.m13645w()) {
                    throw c2556b.m13643p(null);
                }
                return mo7622k;
            } catch (IOException e6) {
                if (c2556b.m13645w()) {
                    throw c2556b.m13643p(e6);
                }
                throw e6;
            } finally {
                c2556b.m13645w();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f12141f + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f12130j = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        C2706h.m14204e(newCondition, "newCondition(...)");
        f12131k = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f12132l = millis;
        f12133m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public final long m13641y(long j6) {
        return this.f12137h - j6;
    }

    /* renamed from: A */
    public final InterfaceC2577w m13642A(InterfaceC2577w source) {
        C2706h.m14205f(source, "source");
        return new d(source);
    }

    /* renamed from: B */
    protected void mo13012B() {
    }

    /* renamed from: p */
    public final IOException m13643p(IOException iOException) {
        return mo13014x(iOException);
    }

    /* renamed from: v */
    public final void m13644v() {
        long m13759h = m13759h();
        boolean mo13709e = mo13709e();
        if (m13759h != 0 || mo13709e) {
            f12129i.m13650g(this, m13759h, mo13709e);
        }
    }

    /* renamed from: w */
    public final boolean m13645w() {
        return f12129i.m13649d(this);
    }

    /* renamed from: x */
    protected IOException mo13014x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: z */
    public final InterfaceC2575u m13646z(InterfaceC2575u sink) {
        C2706h.m14205f(sink, "sink");
        return new c(sink);
    }
}
