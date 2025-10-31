package p035e5;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import p042f5.C2453d;
import p042f5.C2457h;
import p042f5.C2458i;
import p042f5.C2459j;
import p042f5.C2460k;
import p042f5.C2461l;
import p042f5.C2463n;
import p042f5.InterfaceC2462m;
import p056h5.AbstractC2515c;
import p056h5.InterfaceC2517e;

/* renamed from: e5.e */
/* loaded from: classes.dex */
public final class C2419e extends C2427m {

    /* renamed from: f */
    public static final a f11744f = new a(null);

    /* renamed from: g */
    private static final boolean f11745g;

    /* renamed from: d */
    private final List<InterfaceC2462m> f11746d;

    /* renamed from: e */
    private final C2459j f11747e;

    /* renamed from: e5.e$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2427m m13179a() {
            if (m13180b()) {
                return new C2419e();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13180b() {
            return C2419e.f11745g;
        }
    }

    /* renamed from: e5.e$b */
    public static final class b implements InterfaceC2517e {

        /* renamed from: a */
        private final X509TrustManager f11748a;

        /* renamed from: b */
        private final Method f11749b;

        public b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            C2706h.m14205f(trustManager, "trustManager");
            C2706h.m14205f(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f11748a = trustManager;
            this.f11749b = findByIssuerAndSignatureMethod;
        }

        @Override // p056h5.InterfaceC2517e
        /* renamed from: a */
        public X509Certificate mo13181a(X509Certificate cert) {
            C2706h.m14205f(cert, "cert");
            try {
                Object invoke = this.f11749b.invoke(this.f11748a, cert);
                C2706h.m14203d(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) invoke).getTrustedCert();
            } catch (IllegalAccessException e6) {
                throw new AssertionError("unable to get issues and signature", e6);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C2706h.m14200a(this.f11748a, bVar.f11748a) && C2706h.m14200a(this.f11749b, bVar.f11749b);
        }

        public int hashCode() {
            return (this.f11748a.hashCode() * 31) + this.f11749b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f11748a + ", findByIssuerAndSignatureMethod=" + this.f11749b + ')';
        }
    }

    static {
        boolean z5 = false;
        if (C2427m.f11771a.m13217h() && Build.VERSION.SDK_INT < 30) {
            z5 = true;
        }
        f11745g = z5;
    }

    public C2419e() {
        List m14095j;
        m14095j = C2662m.m14095j(C2463n.a.m13308b(C2463n.f11855j, null, 1, null), new C2461l(C2457h.f11837f.m13297d()), new C2461l(C2460k.f11851a.m13306a()), new C2461l(C2458i.f11845a.m13301a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m14095j) {
            if (((InterfaceC2462m) obj).mo13281c()) {
                arrayList.add(obj);
            }
        }
        this.f11746d = arrayList;
        this.f11747e = C2459j.f11847d.m13304a();
    }

    @Override // p035e5.C2427m
    /* renamed from: c */
    public AbstractC2515c mo13167c(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        C2453d m13286a = C2453d.f11830d.m13286a(trustManager);
        return m13286a != null ? m13286a : super.mo13167c(trustManager);
    }

    @Override // p035e5.C2427m
    /* renamed from: d */
    public InterfaceC2517e mo13175d(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            method.setAccessible(true);
            C2706h.m14204e(method, "method");
            return new b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.mo13175d(trustManager);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<Protocol> protocols) {
        Object obj;
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        Iterator<T> it = this.f11746d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((InterfaceC2462m) obj).mo13279a(sslSocket)) {
                    break;
                }
            }
        }
        InterfaceC2462m interfaceC2462m = (InterfaceC2462m) obj;
        if (interfaceC2462m != null) {
            interfaceC2462m.mo13282d(sslSocket, str, protocols);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: f */
    public void mo13176f(Socket socket, InetSocketAddress address, int i6) {
        C2706h.m14205f(socket, "socket");
        C2706h.m14205f(address, "address");
        try {
            socket.connect(address, i6);
        } catch (ClassCastException e6) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e6;
            }
            throw new IOException("Exception in connect", e6);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        Object obj;
        C2706h.m14205f(sslSocket, "sslSocket");
        Iterator<T> it = this.f11746d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((InterfaceC2462m) obj).mo13279a(sslSocket)) {
                break;
            }
        }
        InterfaceC2462m interfaceC2462m = (InterfaceC2462m) obj;
        if (interfaceC2462m != null) {
            return interfaceC2462m.mo13280b(sslSocket);
        }
        return null;
    }

    @Override // p035e5.C2427m
    /* renamed from: h */
    public Object mo13177h(String closer) {
        C2706h.m14205f(closer, "closer");
        return this.f11747e.m13302a(closer);
    }

    @Override // p035e5.C2427m
    /* renamed from: i */
    public boolean mo13170i(String hostname) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        NetworkSecurityPolicy networkSecurityPolicy2;
        boolean isCleartextTrafficPermitted2;
        C2706h.m14205f(hostname, "hostname");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            networkSecurityPolicy2 = NetworkSecurityPolicy.getInstance();
            isCleartextTrafficPermitted2 = networkSecurityPolicy2.isCleartextTrafficPermitted(hostname);
            return isCleartextTrafficPermitted2;
        }
        if (i6 < 23) {
            return true;
        }
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted();
        return isCleartextTrafficPermitted;
    }

    @Override // p035e5.C2427m
    /* renamed from: l */
    public void mo13178l(String message, Object obj) {
        C2706h.m14205f(message, "message");
        if (this.f11747e.m13303b(obj)) {
            return;
        }
        C2427m.m13205k(this, message, 5, null, 4, null);
    }
}
