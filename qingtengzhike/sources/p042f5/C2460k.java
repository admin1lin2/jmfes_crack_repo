package p042f5;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;
import p035e5.C2421g;
import p035e5.C2427m;
import p042f5.C2461l;

/* renamed from: f5.k */
/* loaded from: classes.dex */
public final class C2460k implements InterfaceC2462m {

    /* renamed from: a */
    public static final b f11851a = new b(null);

    /* renamed from: b */
    private static final C2461l.a f11852b = new a();

    /* renamed from: f5.k$a */
    public static final class a implements C2461l.a {
        a() {
        }

        @Override // p042f5.C2461l.a
        /* renamed from: a */
        public boolean mo13298a(SSLSocket sslSocket) {
            C2706h.m14205f(sslSocket, "sslSocket");
            return C2421g.f11753e.m13191c() && Conscrypt.isConscrypt(sslSocket);
        }

        @Override // p042f5.C2461l.a
        /* renamed from: b */
        public InterfaceC2462m mo13299b(SSLSocket sslSocket) {
            C2706h.m14205f(sslSocket, "sslSocket");
            return new C2460k();
        }
    }

    /* renamed from: f5.k$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2461l.a m13306a() {
            return C2460k.f11852b;
        }
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: a */
    public boolean mo13279a(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket);
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: b */
    public String mo13280b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        if (mo13279a(sslSocket)) {
            return Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: c */
    public boolean mo13281c() {
        return C2421g.f11753e.m13191c();
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: d */
    public void mo13282d(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        if (mo13279a(sslSocket)) {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
        }
    }
}
