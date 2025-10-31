package p013b5;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.C2662m;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.Regex;
import okhttp3.AbstractC3077b0;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3079c0;
import okhttp3.C3113u;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.InterfaceC3114v;
import okhttp3.internal.connection.C3090c;
import okhttp3.internal.connection.C3092e;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import p160x4.C3479d;

/* renamed from: b5.j */
/* loaded from: classes.dex */
public final class C1356j implements InterfaceC3114v {

    /* renamed from: b */
    public static final a f6073b = new a(null);

    /* renamed from: a */
    private final C3116x f6074a;

    /* renamed from: b5.j$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    public C1356j(C3116x client) {
        C2706h.m14205f(client, "client");
        this.f6074a = client;
    }

    /* renamed from: b */
    private final C3117y m7516b(C3075a0 c3075a0, String str) {
        String m15375s;
        C3113u m15838o;
        AbstractC3118z abstractC3118z = null;
        if (!this.f6074a.m15911o() || (m15375s = C3075a0.m15375s(c3075a0, "Location", null, 2, null)) == null || (m15838o = c3075a0.m15381H().m15963i().m15838o(m15375s)) == null) {
            return null;
        }
        if (!C2706h.m14200a(m15838o.m15839p(), c3075a0.m15381H().m15963i().m15839p()) && !this.f6074a.m15912p()) {
            return null;
        }
        C3117y.a m15962h = c3075a0.m15381H().m15962h();
        if (C1352f.m7495a(str)) {
            int m15387j = c3075a0.m15387j();
            C1352f c1352f = C1352f.f6059a;
            boolean z5 = c1352f.m7498c(str) || m15387j == 308 || m15387j == 307;
            if (c1352f.m7497b(str) && m15387j != 308 && m15387j != 307) {
                str = "GET";
            } else if (z5) {
                abstractC3118z = c3075a0.m15381H().m15955a();
            }
            m15962h.m15968e(str, abstractC3118z);
            if (!z5) {
                m15962h.m15970g("Transfer-Encoding");
                m15962h.m15970g("Content-Length");
                m15962h.m15970g("Content-Type");
            }
        }
        if (!C3479d.m17159j(c3075a0.m15381H().m15963i(), m15838o)) {
            m15962h.m15970g("Authorization");
        }
        return m15962h.m15972i(m15838o).m15965b();
    }

    /* renamed from: c */
    private final C3117y m7517c(C3075a0 c3075a0, C3090c c3090c) {
        RealConnection m15496h;
        C3079c0 m15484z = (c3090c == null || (m15496h = c3090c.m15496h()) == null) ? null : m15496h.m15484z();
        int m15387j = c3075a0.m15387j();
        String m15961g = c3075a0.m15381H().m15961g();
        if (m15387j != 307 && m15387j != 308) {
            if (m15387j == 401) {
                return this.f6074a.m15900c().mo15412a(m15484z, c3075a0);
            }
            if (m15387j == 421) {
                AbstractC3118z m15955a = c3075a0.m15381H().m15955a();
                if ((m15955a != null && m15955a.m15977e()) || c3090c == null || !c3090c.m15500l()) {
                    return null;
                }
                c3090c.m15496h().m15482x();
                return c3075a0.m15381H();
            }
            if (m15387j == 503) {
                C3075a0 m15378E = c3075a0.m15378E();
                if ((m15378E == null || m15378E.m15387j() != 503) && m7521g(c3075a0, Integer.MAX_VALUE) == 0) {
                    return c3075a0.m15381H();
                }
                return null;
            }
            if (m15387j == 407) {
                C2706h.m14202c(m15484z);
                if (m15484z.m15420b().type() == Proxy.Type.HTTP) {
                    return this.f6074a.m15921y().mo15412a(m15484z, c3075a0);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (m15387j == 408) {
                if (!this.f6074a.m15896B()) {
                    return null;
                }
                AbstractC3118z m15955a2 = c3075a0.m15381H().m15955a();
                if (m15955a2 != null && m15955a2.m15977e()) {
                    return null;
                }
                C3075a0 m15378E2 = c3075a0.m15378E();
                if ((m15378E2 == null || m15378E2.m15387j() != 408) && m7521g(c3075a0, 0) <= 0) {
                    return c3075a0.m15381H();
                }
                return null;
            }
            switch (m15387j) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return m7516b(c3075a0, m15961g);
    }

    /* renamed from: d */
    private final boolean m7518d(IOException iOException, boolean z5) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z5 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* renamed from: e */
    private final boolean m7519e(IOException iOException, C3092e c3092e, C3117y c3117y, boolean z5) {
        if (this.f6074a.m15896B()) {
            return !(z5 && m7520f(iOException, c3117y)) && m7518d(iOException, z5) && c3092e.m15545y();
        }
        return false;
    }

    /* renamed from: f */
    private final boolean m7520f(IOException iOException, C3117y c3117y) {
        AbstractC3118z m15955a = c3117y.m15955a();
        return (m15955a != null && m15955a.m15977e()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: g */
    private final int m7521g(C3075a0 c3075a0, int i6) {
        String m15375s = C3075a0.m15375s(c3075a0, "Retry-After", null, 2, null);
        if (m15375s == null) {
            return i6;
        }
        if (!new Regex("\\d+").matches(m15375s)) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(m15375s);
        C2706h.m14204e(valueOf, "valueOf(header)");
        return valueOf.intValue();
    }

    @Override // okhttp3.InterfaceC3114v
    /* renamed from: a */
    public C3075a0 mo7474a(InterfaceC3114v.a chain) {
        C3090c m15536p;
        C3117y m7517c;
        C2706h.m14205f(chain, "chain");
        C1353g c1353g = (C1353g) chain;
        C3117y m7507i = c1353g.m7507i();
        C3092e m7503e = c1353g.m7503e();
        List m14091f = C2662m.m14091f();
        C3075a0 c3075a0 = null;
        boolean z5 = true;
        int i6 = 0;
        while (true) {
            m7503e.m15530j(m7507i, z5);
            try {
                if (m7503e.m15540t()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        C3075a0 mo7500a = c1353g.mo7500a(m7507i);
                        if (c3075a0 != null) {
                            mo7500a = mo7500a.m15377D().m15407o(c3075a0.m15377D().m15396b(null).m15397c()).m15397c();
                        }
                        c3075a0 = mo7500a;
                        m15536p = m7503e.m15536p();
                        m7517c = m7517c(c3075a0, m15536p);
                    } catch (IOException e6) {
                        e = e6;
                        if (!m7519e(e, m7503e, m7507i, !(e instanceof ConnectionShutdownException))) {
                            throw C3479d.m17148X(e, m14091f);
                        }
                        m14091f = C2670u.m14127Q(m14091f, e);
                        m7503e.m15531k(true);
                        z5 = false;
                    }
                } catch (RouteException e7) {
                    if (!m7519e(e7.getLastConnectException(), m7503e, m7507i, false)) {
                        throw C3479d.m17148X(e7.getFirstConnectException(), m14091f);
                    }
                    e = e7.getFirstConnectException();
                    m14091f = C2670u.m14127Q(m14091f, e);
                    m7503e.m15531k(true);
                    z5 = false;
                }
                if (m7517c == null) {
                    if (m15536p != null && m15536p.m15501m()) {
                        m7503e.m15526A();
                    }
                    m7503e.m15531k(false);
                    return c3075a0;
                }
                AbstractC3118z m15955a = m7517c.m15955a();
                if (m15955a != null && m15955a.m15977e()) {
                    m7503e.m15531k(false);
                    return c3075a0;
                }
                AbstractC3077b0 m15383c = c3075a0.m15383c();
                if (m15383c != null) {
                    C3479d.m17161l(m15383c);
                }
                i6++;
                if (i6 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i6);
                }
                m7503e.m15531k(true);
                m7507i = m7517c;
                z5 = true;
            } catch (Throwable th) {
                m7503e.m15531k(true);
                throw th;
            }
        }
    }
}
