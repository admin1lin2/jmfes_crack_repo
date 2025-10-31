package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3111s;
import okhttp3.C3074a;
import okhttp3.C3079c0;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.internal.connection.C3095h;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p013b5.C1353g;
import p013b5.InterfaceC1350d;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.connection.d */
/* loaded from: classes.dex */
public final class C3091d {

    /* renamed from: a */
    private final C3093f f13488a;

    /* renamed from: b */
    private final C3074a f13489b;

    /* renamed from: c */
    private final C3092e f13490c;

    /* renamed from: d */
    private final AbstractC3111s f13491d;

    /* renamed from: e */
    private C3095h.b f13492e;

    /* renamed from: f */
    private C3095h f13493f;

    /* renamed from: g */
    private int f13494g;

    /* renamed from: h */
    private int f13495h;

    /* renamed from: i */
    private int f13496i;

    /* renamed from: j */
    private C3079c0 f13497j;

    public C3091d(C3093f connectionPool, C3074a address, C3092e call, AbstractC3111s eventListener) {
        C2706h.m14205f(connectionPool, "connectionPool");
        C2706h.m14205f(address, "address");
        C2706h.m14205f(call, "call");
        C2706h.m14205f(eventListener, "eventListener");
        this.f13488a = connectionPool;
        this.f13489b = address;
        this.f13490c = call;
        this.f13491d = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final okhttp3.internal.connection.RealConnection m15511b(int r15, int r16, int r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C3091d.m15511b(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    /* renamed from: c */
    private final RealConnection m15512c(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        while (true) {
            RealConnection m15511b = m15511b(i6, i7, i8, i9, z5);
            if (m15511b.m15479u(z6)) {
                return m15511b;
            }
            m15511b.m15483y();
            if (this.f13497j == null) {
                C3095h.b bVar = this.f13492e;
                if (bVar != null ? bVar.m15570b() : true) {
                    continue;
                } else {
                    C3095h c3095h = this.f13493f;
                    if (!(c3095h != null ? c3095h.m15566a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    /* renamed from: f */
    private final C3079c0 m15513f() {
        RealConnection m15533m;
        if (this.f13494g > 1 || this.f13495h > 1 || this.f13496i > 0 || (m15533m = this.f13490c.m15533m()) == null) {
            return null;
        }
        synchronized (m15533m) {
            if (m15533m.m15475q() != 0) {
                return null;
            }
            if (C3479d.m17159j(m15533m.m15484z().m15419a().m15374l(), this.f13489b.m15374l())) {
                return m15533m.m15484z();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final InterfaceC1350d m15514a(C3116x client, C1353g chain) {
        C2706h.m14205f(client, "client");
        C2706h.m14205f(chain, "chain");
        try {
            return m15512c(chain.m7504f(), chain.m7506h(), chain.m7508j(), client.m15918v(), client.m15896B(), !C2706h.m14200a(chain.m7507i().m15961g(), "GET")).m15481w(client, chain);
        } catch (IOException e6) {
            m15518h(e6);
            throw new RouteException(e6);
        } catch (RouteException e7) {
            m15518h(e7.getLastConnectException());
            throw e7;
        }
    }

    /* renamed from: d */
    public final C3074a m15515d() {
        return this.f13489b;
    }

    /* renamed from: e */
    public final boolean m15516e() {
        C3095h c3095h;
        boolean z5 = false;
        if (this.f13494g == 0 && this.f13495h == 0 && this.f13496i == 0) {
            return false;
        }
        if (this.f13497j != null) {
            return true;
        }
        C3079c0 m15513f = m15513f();
        if (m15513f != null) {
            this.f13497j = m15513f;
            return true;
        }
        C3095h.b bVar = this.f13492e;
        if (bVar != null && bVar.m15570b()) {
            z5 = true;
        }
        if (z5 || (c3095h = this.f13493f) == null) {
            return true;
        }
        return c3095h.m15566a();
    }

    /* renamed from: g */
    public final boolean m15517g(C3113u url) {
        C2706h.m14205f(url, "url");
        C3113u m15374l = this.f13489b.m15374l();
        return url.m15835l() == m15374l.m15835l() && C2706h.m14200a(url.m15831h(), m15374l.m15831h());
    }

    /* renamed from: h */
    public final void m15518h(IOException e6) {
        C2706h.m14205f(e6, "e");
        this.f13497j = null;
        if ((e6 instanceof StreamResetException) && ((StreamResetException) e6).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f13494g++;
        } else if (e6 instanceof ConnectionShutdownException) {
            this.f13495h++;
        } else {
            this.f13496i++;
        }
    }
}
