package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.connection.C3092e;
import p006a5.AbstractC0023a;
import p006a5.C0026d;
import p006a5.C0027e;
import p035e5.C2427m;
import p041f4.C2449h;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.connection.f */
/* loaded from: classes.dex */
public final class C3093f {

    /* renamed from: f */
    public static final a f13521f = new a(null);

    /* renamed from: a */
    private final int f13522a;

    /* renamed from: b */
    private final long f13523b;

    /* renamed from: c */
    private final C0026d f13524c;

    /* renamed from: d */
    private final b f13525d;

    /* renamed from: e */
    private final ConcurrentLinkedQueue<RealConnection> f13526e;

    /* renamed from: okhttp3.internal.connection.f$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.connection.f$b */
    public static final class b extends AbstractC0023a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // p006a5.AbstractC0023a
        /* renamed from: f */
        public long mo142f() {
            return C3093f.this.m15555b(System.nanoTime());
        }
    }

    public C3093f(C0027e taskRunner, int i6, long j6, TimeUnit timeUnit) {
        C2706h.m14205f(taskRunner, "taskRunner");
        C2706h.m14205f(timeUnit, "timeUnit");
        this.f13522a = i6;
        this.f13523b = timeUnit.toNanos(j6);
        this.f13524c = taskRunner.m170i();
        this.f13525d = new b(C3479d.f14481i + " ConnectionPool");
        this.f13526e = new ConcurrentLinkedQueue<>();
        if (j6 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j6).toString());
    }

    /* renamed from: d */
    private final int m15553d(RealConnection realConnection, long j6) {
        if (C3479d.f14480h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List<Reference<C3092e>> m15472n = realConnection.m15472n();
        int i6 = 0;
        while (i6 < m15472n.size()) {
            Reference<C3092e> reference = m15472n.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                C2706h.m14203d(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                C2427m.f11771a.m13216g().mo13178l("A connection to " + realConnection.m15484z().m15419a().m15374l() + " was leaked. Did you forget to close a response body?", ((C3092e.b) reference).m15552a());
                m15472n.remove(i6);
                realConnection.m15464C(true);
                if (m15472n.isEmpty()) {
                    realConnection.m15463B(j6 - this.f13523b);
                    return 0;
                }
            }
        }
        return m15472n.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
    
        if (r1.m15480v() != false) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m15554a(okhttp3.C3074a r4, okhttp3.internal.connection.C3092e r5, java.util.List<okhttp3.C3079c0> r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = "address"
            kotlin.jvm.internal.C2706h.m14205f(r4, r0)
            java.lang.String r0 = "call"
            kotlin.jvm.internal.C2706h.m14205f(r5, r0)
            java.util.concurrent.ConcurrentLinkedQueue<okhttp3.internal.connection.RealConnection> r0 = r3.f13526e
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r0.next()
            okhttp3.internal.connection.RealConnection r1 = (okhttp3.internal.connection.RealConnection) r1
            java.lang.String r2 = "connection"
            kotlin.jvm.internal.C2706h.m14204e(r1, r2)
            monitor-enter(r1)
            if (r7 == 0) goto L2a
            boolean r2 = r1.m15480v()     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L36
        L2a:
            boolean r2 = r1.m15478t(r4, r6)     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L36
            r5.m15527c(r1)     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r1)
            r4 = 1
            return r4
        L36:
            f4.h r2 = p041f4.C2449h.f11828a     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r1)
            goto L10
        L3a:
            r4 = move-exception
            monitor-exit(r1)
            throw r4
        L3d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C3093f.m15554a(okhttp3.a, okhttp3.internal.connection.e, java.util.List, boolean):boolean");
    }

    /* renamed from: b */
    public final long m15555b(long j6) {
        Iterator<RealConnection> it = this.f13526e.iterator();
        int i6 = 0;
        long j7 = Long.MIN_VALUE;
        RealConnection realConnection = null;
        int i7 = 0;
        while (it.hasNext()) {
            RealConnection connection = it.next();
            C2706h.m14204e(connection, "connection");
            synchronized (connection) {
                if (m15553d(connection, j6) > 0) {
                    i7++;
                } else {
                    i6++;
                    long m15473o = j6 - connection.m15473o();
                    if (m15473o > j7) {
                        realConnection = connection;
                        j7 = m15473o;
                    }
                    C2449h c2449h = C2449h.f11828a;
                }
            }
        }
        long j8 = this.f13523b;
        if (j7 < j8 && i6 <= this.f13522a) {
            if (i6 > 0) {
                return j8 - j7;
            }
            if (i7 > 0) {
                return j8;
            }
            return -1L;
        }
        C2706h.m14202c(realConnection);
        synchronized (realConnection) {
            if (!realConnection.m15472n().isEmpty()) {
                return 0L;
            }
            if (realConnection.m15473o() + j7 != j6) {
                return 0L;
            }
            realConnection.m15464C(true);
            this.f13526e.remove(realConnection);
            C3479d.m17162m(realConnection.m15465D());
            if (this.f13526e.isEmpty()) {
                this.f13524c.m148a();
            }
            return 0L;
        }
    }

    /* renamed from: c */
    public final boolean m15556c(RealConnection connection) {
        C2706h.m14205f(connection, "connection");
        if (C3479d.f14480h && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.m15474p() && this.f13522a != 0) {
            C0026d.m147j(this.f13524c, this.f13525d, 0L, 2, null);
            return false;
        }
        connection.m15464C(true);
        this.f13526e.remove(connection);
        if (this.f13526e.isEmpty()) {
            this.f13524c.m148a();
        }
        return true;
    }

    /* renamed from: e */
    public final void m15557e(RealConnection connection) {
        C2706h.m14205f(connection, "connection");
        if (!C3479d.f14480h || Thread.holdsLock(connection)) {
            this.f13526e.add(connection);
            C0026d.m147j(this.f13524c, this.f13525d, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}
