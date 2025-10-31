package p042f5;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p056h5.AbstractC2515c;

/* renamed from: f5.d */
/* loaded from: classes.dex */
public final class C2453d extends AbstractC2515c {

    /* renamed from: d */
    public static final a f11830d = new a(null);

    /* renamed from: b */
    private final X509TrustManager f11831b;

    /* renamed from: c */
    private final X509TrustManagerExtensions f11832c;

    /* renamed from: f5.d$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2453d m13286a(X509TrustManager trustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            C2706h.m14205f(trustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C2453d(trustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public C2453d(X509TrustManager trustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        C2706h.m14205f(trustManager, "trustManager");
        C2706h.m14205f(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f11831b = trustManager;
        this.f11832c = x509TrustManagerExtensions;
    }

    @Override // p056h5.AbstractC2515c
    /* renamed from: a */
    public List<Certificate> mo13285a(List<? extends Certificate> chain, String hostname) {
        C2706h.m14205f(chain, "chain");
        C2706h.m14205f(hostname, "hostname");
        try {
            List<X509Certificate> checkServerTrusted = this.f11832c.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            C2706h.m14204e(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e6) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e6.getMessage());
            sSLPeerUnverifiedException.initCause(e6);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2453d) && ((C2453d) obj).f11831b == this.f11831b;
    }

    public int hashCode() {
        return System.identityHashCode(this.f11831b);
    }
}
