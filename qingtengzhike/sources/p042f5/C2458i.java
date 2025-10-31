package p042f5;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p035e5.C2420f;
import p035e5.C2427m;
import p042f5.C2461l;

/* renamed from: f5.i */
/* loaded from: classes.dex */
public final class C2458i implements InterfaceC2462m {

    /* renamed from: a */
    public static final b f11845a = new b(null);

    /* renamed from: b */
    private static final C2461l.a f11846b = new a();

    /* renamed from: f5.i$a */
    public static final class a implements C2461l.a {
        a() {
        }

        @Override // p042f5.C2461l.a
        /* renamed from: a */
        public boolean mo13298a(SSLSocket sslSocket) {
            C2706h.m14205f(sslSocket, "sslSocket");
            return C2420f.f11750e.m13186b() && (sslSocket instanceof BCSSLSocket);
        }

        @Override // p042f5.C2461l.a
        /* renamed from: b */
        public InterfaceC2462m mo13299b(SSLSocket sslSocket) {
            C2706h.m14205f(sslSocket, "sslSocket");
            return new C2458i();
        }
    }

    /* renamed from: f5.i$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2461l.a m13301a() {
            return C2458i.f11846b;
        }
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: a */
    public boolean mo13279a(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return sslSocket instanceof BCSSLSocket;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: b */
    public String mo13280b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : C2706h.m14200a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: c */
    public boolean mo13281c() {
        return C2420f.f11750e.m13186b();
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: d */
    public void mo13282d(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (mo13279a(sslSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sslSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            parameters.setApplicationProtocols((String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
