package p042f5;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import p035e5.C2427m;

@SuppressLint({"NewApi"})
/* renamed from: f5.c */
/* loaded from: classes.dex */
public final class C2452c implements InterfaceC2462m {

    /* renamed from: a */
    public static final a f11829a = new a(null);

    /* renamed from: f5.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC2462m m13283a() {
            if (m13284b()) {
                return new C2452c();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13284b() {
            return C2427m.f11771a.m13217h() && Build.VERSION.SDK_INT >= 29;
        }
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: a */
    public boolean mo13279a(SSLSocket sslSocket) {
        boolean isSupportedSocket;
        C2706h.m14205f(sslSocket, "sslSocket");
        isSupportedSocket = SSLSockets.isSupportedSocket(sslSocket);
        return isSupportedSocket;
    }

    @Override // p042f5.InterfaceC2462m
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public String mo13280b(SSLSocket sslSocket) {
        String applicationProtocol;
        C2706h.m14205f(sslSocket, "sslSocket");
        applicationProtocol = sslSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : C2706h.m14200a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p042f5.InterfaceC2462m
    /* renamed from: c */
    public boolean mo13281c() {
        return f11829a.m13284b();
    }

    @Override // p042f5.InterfaceC2462m
    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void mo13282d(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sslSocket, true);
            SSLParameters sSLParameters = sslSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) C2427m.f11771a.m13214b(protocols).toArray(new String[0]));
            sslSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e6) {
            throw new IOException("Android internal error", e6);
        }
    }
}
