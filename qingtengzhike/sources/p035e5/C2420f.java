package p035e5;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* renamed from: e5.f */
/* loaded from: classes.dex */
public final class C2420f extends C2427m {

    /* renamed from: e */
    public static final a f11750e;

    /* renamed from: f */
    private static final boolean f11751f;

    /* renamed from: d */
    private final Provider f11752d;

    /* renamed from: e5.f$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2420f m13185a() {
            C2704f c2704f = null;
            if (m13186b()) {
                return new C2420f(c2704f);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13186b() {
            return C2420f.f11751f;
        }
    }

    static {
        a aVar = new a(null);
        f11750e = aVar;
        boolean z5 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aVar.getClass().getClassLoader());
            z5 = true;
        } catch (ClassNotFoundException unused) {
        }
        f11751f = z5;
    }

    private C2420f() {
        this.f11752d = new BouncyCastleJsseProvider();
    }

    public /* synthetic */ C2420f(C2704f c2704f) {
        this();
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (!(sslSocket instanceof BCSSLSocket)) {
            super.mo13168e(sslSocket, str, protocols);
            return;
        }
        BCSSLSocket bCSSLSocket = (BCSSLSocket) sslSocket;
        BCSSLParameters parameters = bCSSLSocket.getParameters();
        parameters.setApplicationProtocols((String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
        bCSSLSocket.setParameters(parameters);
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        if (!(sslSocket instanceof BCSSLSocket)) {
            return super.mo13169g(sslSocket);
        }
        String applicationProtocol = ((BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : C2706h.m14200a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p035e5.C2427m
    /* renamed from: m */
    public SSLContext mo13183m() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f11752d);
        C2706h.m14204e(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p035e5.C2427m
    /* renamed from: o */
    public X509TrustManager mo13184o() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C2706h.m14202c(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            C2706h.m14203d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return (X509TrustManager) trustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C2706h.m14204e(arrays, "toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
