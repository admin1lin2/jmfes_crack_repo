package p035e5;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.C2663n;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3116x;
import okhttp3.Protocol;
import p042f5.C2454e;
import p056h5.AbstractC2515c;
import p056h5.C2513a;
import p056h5.C2514b;
import p056h5.InterfaceC2517e;
import p063i5.C2557c;

/* renamed from: e5.m */
/* loaded from: classes.dex */
public class C2427m {

    /* renamed from: a */
    public static final a f11771a;

    /* renamed from: b */
    private static volatile C2427m f11772b;

    /* renamed from: c */
    private static final Logger f11773c;

    /* renamed from: e5.m$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: d */
        private final C2427m m13208d() {
            C2454e.f11833a.m13290b();
            C2427m m13171a = C2417c.f11741e.m13171a();
            if (m13171a != null) {
                return m13171a;
            }
            C2427m m13179a = C2419e.f11744f.m13179a();
            C2706h.m14202c(m13179a);
            return m13179a;
        }

        /* renamed from: e */
        private final C2427m m13209e() {
            C2426l m13202a;
            C2420f m13185a;
            C2421g m13190b;
            if (m13212j() && (m13190b = C2421g.f11753e.m13190b()) != null) {
                return m13190b;
            }
            if (m13211i() && (m13185a = C2420f.f11750e.m13185a()) != null) {
                return m13185a;
            }
            if (m13213k() && (m13202a = C2426l.f11768e.m13202a()) != null) {
                return m13202a;
            }
            C2425k m13199a = C2425k.f11766d.m13199a();
            if (m13199a != null) {
                return m13199a;
            }
            C2427m m13195a = C2422h.f11757i.m13195a();
            return m13195a != null ? m13195a : new C2427m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final C2427m m13210f() {
            return m13217h() ? m13208d() : m13209e();
        }

        /* renamed from: i */
        private final boolean m13211i() {
            return C2706h.m14200a("BC", Security.getProviders()[0].getName());
        }

        /* renamed from: j */
        private final boolean m13212j() {
            return C2706h.m14200a("Conscrypt", Security.getProviders()[0].getName());
        }

        /* renamed from: k */
        private final boolean m13213k() {
            return C2706h.m14200a("OpenJSSE", Security.getProviders()[0].getName());
        }

        /* renamed from: b */
        public final List<String> m13214b(List<? extends Protocol> protocols) {
            C2706h.m14205f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C2663n.m14101p(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).toString());
            }
            return arrayList2;
        }

        /* renamed from: c */
        public final byte[] m13215c(List<? extends Protocol> protocols) {
            C2706h.m14205f(protocols, "protocols");
            C2557c c2557c = new C2557c();
            for (String str : m13214b(protocols)) {
                c2557c.writeByte(str.length());
                c2557c.mo13700x(str);
            }
            return c2557c.m13701y();
        }

        /* renamed from: g */
        public final C2427m m13216g() {
            return C2427m.f11772b;
        }

        /* renamed from: h */
        public final boolean m13217h() {
            return C2706h.m14200a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        a aVar = new a(null);
        f11771a = aVar;
        f11772b = aVar.m13210f();
        f11773c = Logger.getLogger(C3116x.class.getName());
    }

    /* renamed from: k */
    public static /* synthetic */ void m13205k(C2427m c2427m, String str, int i6, Throwable th, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i7 & 2) != 0) {
            i6 = 4;
        }
        if ((i7 & 4) != 0) {
            th = null;
        }
        c2427m.m13206j(str, i6, th);
    }

    /* renamed from: b */
    public void mo13192b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
    }

    /* renamed from: c */
    public AbstractC2515c mo13167c(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        return new C2513a(mo13175d(trustManager));
    }

    /* renamed from: d */
    public InterfaceC2517e mo13175d(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        C2706h.m14204e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C2514b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
    }

    /* renamed from: f */
    public void mo13176f(Socket socket, InetSocketAddress address, int i6) {
        C2706h.m14205f(socket, "socket");
        C2706h.m14205f(address, "address");
        socket.connect(address, i6);
    }

    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return null;
    }

    /* renamed from: h */
    public Object mo13177h(String closer) {
        C2706h.m14205f(closer, "closer");
        if (f11773c.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    /* renamed from: i */
    public boolean mo13170i(String hostname) {
        C2706h.m14205f(hostname, "hostname");
        return true;
    }

    /* renamed from: j */
    public void m13206j(String message, int i6, Throwable th) {
        C2706h.m14205f(message, "message");
        f11773c.log(i6 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    /* renamed from: l */
    public void mo13178l(String message, Object obj) {
        C2706h.m14205f(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        m13206j(message, 5, (Throwable) obj);
    }

    /* renamed from: m */
    public SSLContext mo13183m() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        C2706h.m14204e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: n */
    public SSLSocketFactory mo13188n(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        try {
            SSLContext mo13183m = mo13183m();
            mo13183m.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = mo13183m.getSocketFactory();
            C2706h.m14204e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e6) {
            throw new AssertionError("No System TLS: " + e6, e6);
        }
    }

    /* renamed from: o */
    public X509TrustManager mo13184o() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        C2706h.m14204e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
