package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.C2662m;
import kotlin.collections.C2663n;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.C2711m;
import kotlin.text.C2741k;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__StringsKt;
import okio.ByteString;
import p056h5.AbstractC2515c;
import p097n4.InterfaceC3020a;

/* loaded from: classes.dex */
public final class CertificatePinner {

    /* renamed from: c */
    public static final C3070b f13233c = new C3070b(null);

    /* renamed from: d */
    public static final CertificatePinner f13234d = new C3069a().m15345a();

    /* renamed from: a */
    private final Set<C3071c> f13235a;

    /* renamed from: b */
    private final AbstractC2515c f13236b;

    /* renamed from: okhttp3.CertificatePinner$a */
    public static final class C3069a {

        /* renamed from: a */
        private final List<C3071c> f13237a = new ArrayList();

        /* renamed from: a */
        public final CertificatePinner m15345a() {
            Set m14138b0;
            m14138b0 = C2670u.m14138b0(this.f13237a);
            return new CertificatePinner(m14138b0, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* renamed from: okhttp3.CertificatePinner$b */
    public static final class C3070b {
        private C3070b() {
        }

        public /* synthetic */ C3070b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final String m15346a(Certificate certificate) {
            C2706h.m14205f(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            return "sha256/" + m15348c((X509Certificate) certificate).base64();
        }

        /* renamed from: b */
        public final ByteString m15347b(X509Certificate x509Certificate) {
            C2706h.m14205f(x509Certificate, "<this>");
            ByteString.C3119a c3119a = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C2706h.m14204e(encoded, "publicKey.encoded");
            return ByteString.C3119a.m15985h(c3119a, encoded, 0, 0, 3, null).sha1();
        }

        /* renamed from: c */
        public final ByteString m15348c(X509Certificate x509Certificate) {
            C2706h.m14205f(x509Certificate, "<this>");
            ByteString.C3119a c3119a = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            C2706h.m14204e(encoded, "publicKey.encoded");
            return ByteString.C3119a.m15985h(c3119a, encoded, 0, 0, 3, null).sha256();
        }
    }

    /* renamed from: okhttp3.CertificatePinner$c */
    public static final class C3071c {

        /* renamed from: a */
        private final String f13238a;

        /* renamed from: b */
        private final String f13239b;

        /* renamed from: c */
        private final ByteString f13240c;

        /* renamed from: a */
        public final ByteString m15349a() {
            return this.f13240c;
        }

        /* renamed from: b */
        public final String m15350b() {
            return this.f13239b;
        }

        /* renamed from: c */
        public final boolean m15351c(String hostname) {
            C2706h.m14205f(hostname, "hostname");
            if (C2749s.m14431C(this.f13238a, "**.", false, 2, null)) {
                int length = this.f13238a.length() - 3;
                int length2 = hostname.length() - length;
                if (!C2741k.m14415t(hostname, hostname.length() - length, this.f13238a, 3, length, false, 16, null)) {
                    return false;
                }
                if (length2 != 0 && hostname.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!C2749s.m14431C(this.f13238a, "*.", false, 2, null)) {
                    return C2706h.m14200a(hostname, this.f13238a);
                }
                int length3 = this.f13238a.length() - 1;
                int length4 = hostname.length() - length3;
                if (!C2741k.m14415t(hostname, hostname.length() - length3, this.f13238a, 1, length3, false, 16, null) || StringsKt__StringsKt.m14337W(hostname, '.', length4 - 1, false, 4, null) != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3071c)) {
                return false;
            }
            C3071c c3071c = (C3071c) obj;
            return C2706h.m14200a(this.f13238a, c3071c.f13238a) && C2706h.m14200a(this.f13239b, c3071c.f13239b) && C2706h.m14200a(this.f13240c, c3071c.f13240c);
        }

        public int hashCode() {
            return (((this.f13238a.hashCode() * 31) + this.f13239b.hashCode()) * 31) + this.f13240c.hashCode();
        }

        public String toString() {
            return this.f13239b + '/' + this.f13240c.base64();
        }
    }

    public CertificatePinner(Set<C3071c> pins, AbstractC2515c abstractC2515c) {
        C2706h.m14205f(pins, "pins");
        this.f13235a = pins;
        this.f13236b = abstractC2515c;
    }

    public /* synthetic */ CertificatePinner(Set set, AbstractC2515c abstractC2515c, int i6, C2704f c2704f) {
        this(set, (i6 & 2) != 0 ? null : abstractC2515c);
    }

    /* renamed from: a */
    public final void m15340a(final String hostname, final List<? extends Certificate> peerCertificates) {
        C2706h.m14205f(hostname, "hostname");
        C2706h.m14205f(peerCertificates, "peerCertificates");
        m15341b(hostname, new InterfaceC3020a<List<? extends X509Certificate>>() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // p097n4.InterfaceC3020a
            public final List<? extends X509Certificate> invoke() {
                List<Certificate> list;
                AbstractC2515c m15343d = CertificatePinner.this.m15343d();
                if (m15343d == null || (list = m15343d.mo13285a(peerCertificates, hostname)) == null) {
                    list = peerCertificates;
                }
                ArrayList arrayList = new ArrayList(C2663n.m14101p(list, 10));
                for (Certificate certificate : list) {
                    C2706h.m14203d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    /* renamed from: b */
    public final void m15341b(String hostname, InterfaceC3020a<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) {
        C2706h.m14205f(hostname, "hostname");
        C2706h.m14205f(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<C3071c> m15342c = m15342c(hostname);
        if (m15342c.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> invoke = cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : invoke) {
            ByteString byteString = null;
            ByteString byteString2 = null;
            for (C3071c c3071c : m15342c) {
                String m15350b = c3071c.m15350b();
                if (C2706h.m14200a(m15350b, "sha256")) {
                    if (byteString == null) {
                        byteString = f13233c.m15348c(x509Certificate);
                    }
                    if (C2706h.m14200a(c3071c.m15349a(), byteString)) {
                        return;
                    }
                } else {
                    if (!C2706h.m14200a(m15350b, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + c3071c.m15350b());
                    }
                    if (byteString2 == null) {
                        byteString2 = f13233c.m15347b(x509Certificate);
                    }
                    if (C2706h.m14200a(c3071c.m15349a(), byteString2)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : invoke) {
            sb.append("\n    ");
            sb.append(f13233c.m15346a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(hostname);
        sb.append(":");
        for (C3071c c3071c2 : m15342c) {
            sb.append("\n    ");
            sb.append(c3071c2);
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(sb2);
    }

    /* renamed from: c */
    public final List<C3071c> m15342c(String hostname) {
        C2706h.m14205f(hostname, "hostname");
        Set<C3071c> set = this.f13235a;
        List<C3071c> m14091f = C2662m.m14091f();
        for (Object obj : set) {
            if (((C3071c) obj).m15351c(hostname)) {
                if (m14091f.isEmpty()) {
                    m14091f = new ArrayList<>();
                }
                C2706h.m14203d(m14091f, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                C2711m.m14231b(m14091f).add(obj);
            }
        }
        return m14091f;
    }

    /* renamed from: d */
    public final AbstractC2515c m15343d() {
        return this.f13236b;
    }

    /* renamed from: e */
    public final CertificatePinner m15344e(AbstractC2515c certificateChainCleaner) {
        C2706h.m14205f(certificateChainCleaner, "certificateChainCleaner");
        return C2706h.m14200a(this.f13236b, certificateChainCleaner) ? this : new CertificatePinner(this.f13235a, certificateChainCleaner);
    }

    public boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (C2706h.m14200a(certificatePinner.f13235a, this.f13235a) && C2706h.m14200a(certificatePinner.f13236b, this.f13236b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (1517 + this.f13235a.hashCode()) * 41;
        AbstractC2515c abstractC2515c = this.f13236b;
        return hashCode + (abstractC2515c != null ? abstractC2515c.hashCode() : 0);
    }
}
