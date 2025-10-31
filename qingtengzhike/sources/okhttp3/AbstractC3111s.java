package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: okhttp3.s */
/* loaded from: classes.dex */
public abstract class AbstractC3111s {

    /* renamed from: a */
    public static final b f13711a = new b(null);

    /* renamed from: b */
    public static final AbstractC3111s f13712b = new a();

    /* renamed from: okhttp3.s$a */
    public static final class a extends AbstractC3111s {
        a() {
        }
    }

    /* renamed from: okhttp3.s$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }
    }

    /* renamed from: okhttp3.s$c */
    public interface c {
        /* renamed from: a */
        AbstractC3111s mo15804a(InterfaceC3081e interfaceC3081e);
    }

    /* renamed from: A */
    public void m15776A(InterfaceC3081e call, Handshake handshake) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: B */
    public void m15777B(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: a */
    public void m15778a(InterfaceC3081e call, C3075a0 cachedResponse) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(cachedResponse, "cachedResponse");
    }

    /* renamed from: b */
    public void m15779b(InterfaceC3081e call, C3075a0 response) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(response, "response");
    }

    /* renamed from: c */
    public void m15780c(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: d */
    public void m15781d(InterfaceC3081e call, IOException ioe) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(ioe, "ioe");
    }

    /* renamed from: e */
    public void m15782e(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: f */
    public void m15783f(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: g */
    public void m15784g(InterfaceC3081e call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(inetSocketAddress, "inetSocketAddress");
        C2706h.m14205f(proxy, "proxy");
    }

    /* renamed from: h */
    public void m15785h(InterfaceC3081e call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(inetSocketAddress, "inetSocketAddress");
        C2706h.m14205f(proxy, "proxy");
        C2706h.m14205f(ioe, "ioe");
    }

    /* renamed from: i */
    public void m15786i(InterfaceC3081e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(inetSocketAddress, "inetSocketAddress");
        C2706h.m14205f(proxy, "proxy");
    }

    /* renamed from: j */
    public void m15787j(InterfaceC3081e call, InterfaceC3085i connection) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(connection, "connection");
    }

    /* renamed from: k */
    public void m15788k(InterfaceC3081e call, InterfaceC3085i connection) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(connection, "connection");
    }

    /* renamed from: l */
    public void m15789l(InterfaceC3081e call, String domainName, List<InetAddress> inetAddressList) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(domainName, "domainName");
        C2706h.m14205f(inetAddressList, "inetAddressList");
    }

    /* renamed from: m */
    public void m15790m(InterfaceC3081e call, String domainName) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(domainName, "domainName");
    }

    /* renamed from: n */
    public void m15791n(InterfaceC3081e call, C3113u url, List<Proxy> proxies) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(url, "url");
        C2706h.m14205f(proxies, "proxies");
    }

    /* renamed from: o */
    public void m15792o(InterfaceC3081e call, C3113u url) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(url, "url");
    }

    /* renamed from: p */
    public void m15793p(InterfaceC3081e call, long j6) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: q */
    public void m15794q(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: r */
    public void m15795r(InterfaceC3081e call, IOException ioe) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(ioe, "ioe");
    }

    /* renamed from: s */
    public void m15796s(InterfaceC3081e call, C3117y request) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(request, "request");
    }

    /* renamed from: t */
    public void m15797t(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: u */
    public void m15798u(InterfaceC3081e call, long j6) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: v */
    public void m15799v(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: w */
    public void m15800w(InterfaceC3081e call, IOException ioe) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(ioe, "ioe");
    }

    /* renamed from: x */
    public void m15801x(InterfaceC3081e call, C3075a0 response) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(response, "response");
    }

    /* renamed from: y */
    public void m15802y(InterfaceC3081e call) {
        C2706h.m14205f(call, "call");
    }

    /* renamed from: z */
    public void m15803z(InterfaceC3081e call, C3075a0 response) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(response, "response");
    }
}
