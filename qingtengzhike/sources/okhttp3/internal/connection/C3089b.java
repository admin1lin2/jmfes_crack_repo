package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3103k;

/* renamed from: okhttp3.internal.connection.b */
/* loaded from: classes.dex */
public final class C3089b {

    /* renamed from: a */
    private final List<C3103k> f13466a;

    /* renamed from: b */
    private int f13467b;

    /* renamed from: c */
    private boolean f13468c;

    /* renamed from: d */
    private boolean f13469d;

    public C3089b(List<C3103k> connectionSpecs) {
        C2706h.m14205f(connectionSpecs, "connectionSpecs");
        this.f13466a = connectionSpecs;
    }

    /* renamed from: c */
    private final boolean m15485c(SSLSocket sSLSocket) {
        int size = this.f13466a.size();
        for (int i6 = this.f13467b; i6 < size; i6++) {
            if (this.f13466a.get(i6).m15738e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final C3103k m15486a(SSLSocket sslSocket) {
        C3103k c3103k;
        C2706h.m14205f(sslSocket, "sslSocket");
        int i6 = this.f13467b;
        int size = this.f13466a.size();
        while (true) {
            if (i6 >= size) {
                c3103k = null;
                break;
            }
            c3103k = this.f13466a.get(i6);
            i6++;
            if (c3103k.m15738e(sslSocket)) {
                this.f13467b = i6;
                break;
            }
        }
        if (c3103k != null) {
            this.f13468c = m15485c(sslSocket);
            c3103k.m15736c(sslSocket, this.f13469d);
            return c3103k;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f13469d);
        sb.append(", modes=");
        sb.append(this.f13466a);
        sb.append(", supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        C2706h.m14202c(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        C2706h.m14204e(arrays, "toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    /* renamed from: b */
    public final boolean m15487b(IOException e6) {
        C2706h.m14205f(e6, "e");
        this.f13469d = true;
        return (!this.f13468c || (e6 instanceof ProtocolException) || (e6 instanceof InterruptedIOException) || ((e6 instanceof SSLHandshakeException) && (e6.getCause() instanceof CertificateException)) || (e6 instanceof SSLPeerUnverifiedException) || !(e6 instanceof SSLException)) ? false : true;
    }
}
