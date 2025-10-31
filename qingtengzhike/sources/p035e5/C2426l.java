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
import org.openjsse.javax.net.ssl.SSLParameters;
import org.openjsse.net.ssl.OpenJSSE;

/* renamed from: e5.l */
/* loaded from: classes.dex */
public final class C2426l extends C2427m {

    /* renamed from: e */
    public static final a f11768e;

    /* renamed from: f */
    private static final boolean f11769f;

    /* renamed from: d */
    private final Provider f11770d;

    /* renamed from: e5.l$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2426l m13202a() {
            C2704f c2704f = null;
            if (m13203b()) {
                return new C2426l(c2704f);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13203b() {
            return C2426l.f11769f;
        }
    }

    static {
        a aVar = new a(null);
        f11768e = aVar;
        boolean z5 = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, aVar.getClass().getClassLoader());
            z5 = true;
        } catch (ClassNotFoundException unused) {
        }
        f11769f = z5;
    }

    private C2426l() {
        this.f11770d = new OpenJSSE();
    }

    public /* synthetic */ C2426l(C2704f c2704f) {
        this();
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (!(sslSocket instanceof org.openjsse.javax.net.ssl.SSLSocket)) {
            super.mo13168e(sslSocket, str, protocols);
            return;
        }
        org.openjsse.javax.net.ssl.SSLSocket sSLSocket = (org.openjsse.javax.net.ssl.SSLSocket) sslSocket;
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        if (sSLParameters instanceof SSLParameters) {
            sSLParameters.setApplicationProtocols((String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        if (!(sslSocket instanceof org.openjsse.javax.net.ssl.SSLSocket)) {
            return super.mo13169g(sslSocket);
        }
        String applicationProtocol = ((org.openjsse.javax.net.ssl.SSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : C2706h.m14200a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p035e5.C2427m
    /* renamed from: m */
    public SSLContext mo13183m() {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f11770d);
        C2706h.m14204e(sSLContext, "getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // p035e5.C2427m
    /* renamed from: o */
    public X509TrustManager mo13184o() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f11770d);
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
