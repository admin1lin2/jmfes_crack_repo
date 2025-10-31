package p035e5;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

/* renamed from: e5.g */
/* loaded from: classes.dex */
public final class C2421g extends C2427m {

    /* renamed from: e */
    public static final a f11753e;

    /* renamed from: f */
    private static final boolean f11754f;

    /* renamed from: d */
    private final Provider f11755d;

    /* renamed from: e5.g$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final boolean m13189a(int i6, int i7, int i8) {
            Conscrypt.Version version = Conscrypt.version();
            return version.major() != i6 ? version.major() > i6 : version.minor() != i7 ? version.minor() > i7 : version.patch() >= i8;
        }

        /* renamed from: b */
        public final C2421g m13190b() {
            C2704f c2704f = null;
            if (m13191c()) {
                return new C2421g(c2704f);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m13191c() {
            return C2421g.f11754f;
        }
    }

    /* renamed from: e5.g$b */
    public static final class b implements ConscryptHostnameVerifier {

        /* renamed from: a */
        public static final b f11756a = new b();

        private b() {
        }
    }

    static {
        a aVar = new a(null);
        f11753e = aVar;
        boolean z5 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, aVar.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (aVar.m13189a(2, 1, 0)) {
                    z5 = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f11754f = z5;
    }

    private C2421g() {
        Provider newProvider = Conscrypt.newProvider();
        C2706h.m14204e(newProvider, "newProvider()");
        this.f11755d = newProvider;
    }

    public /* synthetic */ C2421g(C2704f c2704f) {
        this();
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (!Conscrypt.isConscrypt(sslSocket)) {
            super.mo13168e(sslSocket, str, protocols);
        } else {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket) ? Conscrypt.getApplicationProtocol(sslSocket) : super.mo13169g(sslSocket);
    }

    @Override // p035e5.C2427m
    /* renamed from: m */
    public SSLContext mo13183m() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f11755d);
        C2706h.m14204e(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p035e5.C2427m
    /* renamed from: n */
    public SSLSocketFactory mo13188n(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        SSLContext mo13183m = mo13183m();
        mo13183m.init(null, new TrustManager[]{trustManager}, null);
        SSLSocketFactory socketFactory = mo13183m.getSocketFactory();
        C2706h.m14204e(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // p035e5.C2427m
    /* renamed from: o */
    public X509TrustManager mo13184o() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C2706h.m14202c(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            C2706h.m14203d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            Conscrypt.setHostnameVerifier(x509TrustManager, b.f11756a);
            return x509TrustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C2706h.m14204e(arrays, "toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
