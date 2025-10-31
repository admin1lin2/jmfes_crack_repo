package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3113u;
import p160x4.C3479d;

/* renamed from: okhttp3.a */
/* loaded from: classes.dex */
public final class C3074a {

    /* renamed from: a */
    private final InterfaceC3110r f13248a;

    /* renamed from: b */
    private final SocketFactory f13249b;

    /* renamed from: c */
    private final SSLSocketFactory f13250c;

    /* renamed from: d */
    private final HostnameVerifier f13251d;

    /* renamed from: e */
    private final CertificatePinner f13252e;

    /* renamed from: f */
    private final InterfaceC3076b f13253f;

    /* renamed from: g */
    private final Proxy f13254g;

    /* renamed from: h */
    private final ProxySelector f13255h;

    /* renamed from: i */
    private final C3113u f13256i;

    /* renamed from: j */
    private final List<Protocol> f13257j;

    /* renamed from: k */
    private final List<C3103k> f13258k;

    public C3074a(String uriHost, int i6, InterfaceC3110r dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, InterfaceC3076b proxyAuthenticator, Proxy proxy, List<? extends Protocol> protocols, List<C3103k> connectionSpecs, ProxySelector proxySelector) {
        C2706h.m14205f(uriHost, "uriHost");
        C2706h.m14205f(dns, "dns");
        C2706h.m14205f(socketFactory, "socketFactory");
        C2706h.m14205f(proxyAuthenticator, "proxyAuthenticator");
        C2706h.m14205f(protocols, "protocols");
        C2706h.m14205f(connectionSpecs, "connectionSpecs");
        C2706h.m14205f(proxySelector, "proxySelector");
        this.f13248a = dns;
        this.f13249b = socketFactory;
        this.f13250c = sSLSocketFactory;
        this.f13251d = hostnameVerifier;
        this.f13252e = certificatePinner;
        this.f13253f = proxyAuthenticator;
        this.f13254g = proxy;
        this.f13255h = proxySelector;
        this.f13256i = new C3113u.a().m15856o(sSLSocketFactory != null ? "https" : "http").m15851e(uriHost).m15854k(i6).m15848a();
        this.f13257j = C3479d.m17142R(protocols);
        this.f13258k = C3479d.m17142R(connectionSpecs);
    }

    /* renamed from: a */
    public final CertificatePinner m15363a() {
        return this.f13252e;
    }

    /* renamed from: b */
    public final List<C3103k> m15364b() {
        return this.f13258k;
    }

    /* renamed from: c */
    public final InterfaceC3110r m15365c() {
        return this.f13248a;
    }

    /* renamed from: d */
    public final boolean m15366d(C3074a that) {
        C2706h.m14205f(that, "that");
        return C2706h.m14200a(this.f13248a, that.f13248a) && C2706h.m14200a(this.f13253f, that.f13253f) && C2706h.m14200a(this.f13257j, that.f13257j) && C2706h.m14200a(this.f13258k, that.f13258k) && C2706h.m14200a(this.f13255h, that.f13255h) && C2706h.m14200a(this.f13254g, that.f13254g) && C2706h.m14200a(this.f13250c, that.f13250c) && C2706h.m14200a(this.f13251d, that.f13251d) && C2706h.m14200a(this.f13252e, that.f13252e) && this.f13256i.m15835l() == that.f13256i.m15835l();
    }

    /* renamed from: e */
    public final HostnameVerifier m15367e() {
        return this.f13251d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3074a) {
            C3074a c3074a = (C3074a) obj;
            if (C2706h.m14200a(this.f13256i, c3074a.f13256i) && m15366d(c3074a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final List<Protocol> m15368f() {
        return this.f13257j;
    }

    /* renamed from: g */
    public final Proxy m15369g() {
        return this.f13254g;
    }

    /* renamed from: h */
    public final InterfaceC3076b m15370h() {
        return this.f13253f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f13256i.hashCode()) * 31) + this.f13248a.hashCode()) * 31) + this.f13253f.hashCode()) * 31) + this.f13257j.hashCode()) * 31) + this.f13258k.hashCode()) * 31) + this.f13255h.hashCode()) * 31) + Objects.hashCode(this.f13254g)) * 31) + Objects.hashCode(this.f13250c)) * 31) + Objects.hashCode(this.f13251d)) * 31) + Objects.hashCode(this.f13252e);
    }

    /* renamed from: i */
    public final ProxySelector m15371i() {
        return this.f13255h;
    }

    /* renamed from: j */
    public final SocketFactory m15372j() {
        return this.f13249b;
    }

    /* renamed from: k */
    public final SSLSocketFactory m15373k() {
        return this.f13250c;
    }

    /* renamed from: l */
    public final C3113u m15374l() {
        return this.f13256i;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f13256i.m15831h());
        sb2.append(':');
        sb2.append(this.f13256i.m15835l());
        sb2.append(", ");
        if (this.f13254g != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f13254g;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f13255h;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append('}');
        return sb2.toString();
    }
}
