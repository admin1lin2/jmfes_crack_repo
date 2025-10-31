package p042f5;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;

/* renamed from: f5.l */
/* loaded from: classes.dex */
public final class C2461l implements InterfaceC2462m {

    /* renamed from: a */
    private final a f11853a;

    /* renamed from: b */
    private InterfaceC2462m f11854b;

    /* renamed from: f5.l$a */
    public interface a {
        /* renamed from: a */
        boolean mo13298a(SSLSocket sSLSocket);

        /* renamed from: b */
        InterfaceC2462m mo13299b(SSLSocket sSLSocket);
    }

    public C2461l(a socketAdapterFactory) {
        C2706h.m14205f(socketAdapterFactory, "socketAdapterFactory");
        this.f11853a = socketAdapterFactory;
    }

    /* renamed from: e */
    private final synchronized InterfaceC2462m m13307e(SSLSocket sSLSocket) {
        if (this.f11854b == null && this.f11853a.mo13298a(sSLSocket)) {
            this.f11854b = this.f11853a.mo13299b(sSLSocket);
        }
        return this.f11854b;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: a */
    public boolean mo13279a(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        return this.f11853a.mo13298a(sslSocket);
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: b */
    public String mo13280b(SSLSocket sslSocket) {
        C2706h.m14205f(sslSocket, "sslSocket");
        InterfaceC2462m m13307e = m13307e(sslSocket);
        if (m13307e != null) {
            return m13307e.mo13280b(sslSocket);
        }
        return null;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: c */
    public boolean mo13281c() {
        return true;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: d */
    public void mo13282d(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        InterfaceC2462m m13307e = m13307e(sslSocket);
        if (m13307e != null) {
            m13307e.mo13282d(sslSocket, str, protocols);
        }
    }
}
