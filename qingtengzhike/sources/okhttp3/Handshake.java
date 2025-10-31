package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.C2641b;
import kotlin.collections.C2662m;
import kotlin.collections.C2663n;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p041f4.InterfaceC2445d;
import p097n4.InterfaceC3020a;
import p160x4.C3479d;

/* loaded from: classes.dex */
public final class Handshake {

    /* renamed from: e */
    public static final Companion f13241e = new Companion(null);

    /* renamed from: a */
    private final TlsVersion f13242a;

    /* renamed from: b */
    private final C3084h f13243b;

    /* renamed from: c */
    private final List<Certificate> f13244c;

    /* renamed from: d */
    private final InterfaceC2445d f13245d;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C2704f c2704f) {
            this();
        }

        /* renamed from: b */
        private final List<Certificate> m15357b(Certificate[] certificateArr) {
            return certificateArr != null ? C3479d.m17171v(Arrays.copyOf(certificateArr, certificateArr.length)) : C2662m.m14091f();
        }

        /* renamed from: a */
        public final Handshake m15358a(SSLSession sSLSession) {
            final List<Certificate> m14091f;
            C2706h.m14205f(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            if (C2706h.m14200a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : C2706h.m14200a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C3084h m15450b = C3084h.f13377b.m15450b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            if (C2706h.m14200a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion m15362a = TlsVersion.Companion.m15362a(protocol);
            try {
                m14091f = m15357b(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                m14091f = C2662m.m14091f();
            }
            return new Handshake(m15362a, m15450b, m15357b(sSLSession.getLocalCertificates()), new InterfaceC3020a<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$handshake$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // p097n4.InterfaceC3020a
                public final List<? extends Certificate> invoke() {
                    return m14091f;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Handshake(TlsVersion tlsVersion, C3084h cipherSuite, List<? extends Certificate> localCertificates, final InterfaceC3020a<? extends List<? extends Certificate>> peerCertificatesFn) {
        InterfaceC2445d m13972a;
        C2706h.m14205f(tlsVersion, "tlsVersion");
        C2706h.m14205f(cipherSuite, "cipherSuite");
        C2706h.m14205f(localCertificates, "localCertificates");
        C2706h.m14205f(peerCertificatesFn, "peerCertificatesFn");
        this.f13242a = tlsVersion;
        this.f13243b = cipherSuite;
        this.f13244c = localCertificates;
        m13972a = C2641b.m13972a(new InterfaceC3020a<List<? extends Certificate>>() { // from class: okhttp3.Handshake$peerCertificates$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final List<? extends Certificate> invoke() {
                try {
                    return peerCertificatesFn.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return C2662m.m14091f();
                }
            }
        });
        this.f13245d = m13972a;
    }

    /* renamed from: b */
    private final String m15352b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        C2706h.m14204e(type, "type");
        return type;
    }

    /* renamed from: a */
    public final C3084h m15353a() {
        return this.f13243b;
    }

    /* renamed from: c */
    public final List<Certificate> m15354c() {
        return this.f13244c;
    }

    /* renamed from: d */
    public final List<Certificate> m15355d() {
        return (List) this.f13245d.getValue();
    }

    /* renamed from: e */
    public final TlsVersion m15356e() {
        return this.f13242a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Handshake) {
            Handshake handshake = (Handshake) obj;
            if (handshake.f13242a == this.f13242a && C2706h.m14200a(handshake.f13243b, this.f13243b) && C2706h.m14200a(handshake.m15355d(), m15355d()) && C2706h.m14200a(handshake.f13244c, this.f13244c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f13242a.hashCode()) * 31) + this.f13243b.hashCode()) * 31) + m15355d().hashCode()) * 31) + this.f13244c.hashCode();
    }

    public String toString() {
        List<Certificate> m15355d = m15355d();
        ArrayList arrayList = new ArrayList(C2663n.m14101p(m15355d, 10));
        Iterator<T> it = m15355d.iterator();
        while (it.hasNext()) {
            arrayList.add(m15352b((Certificate) it.next()));
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.f13242a);
        sb.append(" cipherSuite=");
        sb.append(this.f13243b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f13244c;
        ArrayList arrayList2 = new ArrayList(C2663n.m14101p(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m15352b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
