package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p048g4.C2478b;
import p160x4.C3479d;

/* renamed from: okhttp3.k */
/* loaded from: classes.dex */
public final class C3103k {

    /* renamed from: e */
    public static final b f13668e = new b(null);

    /* renamed from: f */
    private static final C3084h[] f13669f;

    /* renamed from: g */
    private static final C3084h[] f13670g;

    /* renamed from: h */
    public static final C3103k f13671h;

    /* renamed from: i */
    public static final C3103k f13672i;

    /* renamed from: j */
    public static final C3103k f13673j;

    /* renamed from: k */
    public static final C3103k f13674k;

    /* renamed from: a */
    private final boolean f13675a;

    /* renamed from: b */
    private final boolean f13676b;

    /* renamed from: c */
    private final String[] f13677c;

    /* renamed from: d */
    private final String[] f13678d;

    /* renamed from: okhttp3.k$a */
    public static final class a {

        /* renamed from: a */
        private boolean f13679a;

        /* renamed from: b */
        private String[] f13680b;

        /* renamed from: c */
        private String[] f13681c;

        /* renamed from: d */
        private boolean f13682d;

        public a(C3103k connectionSpec) {
            C2706h.m14205f(connectionSpec, "connectionSpec");
            this.f13679a = connectionSpec.m15739f();
            this.f13680b = connectionSpec.f13677c;
            this.f13681c = connectionSpec.f13678d;
            this.f13682d = connectionSpec.m15740h();
        }

        public a(boolean z5) {
            this.f13679a = z5;
        }

        /* renamed from: a */
        public final C3103k m15742a() {
            return new C3103k(this.f13679a, this.f13682d, this.f13680b, this.f13681c);
        }

        /* renamed from: b */
        public final a m15743b(String... cipherSuites) {
            C2706h.m14205f(cipherSuites, "cipherSuites");
            if (!this.f13679a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            if (!(!(cipherSuites.length == 0))) {
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            this.f13680b = (String[]) cipherSuites.clone();
            return this;
        }

        /* renamed from: c */
        public final a m15744c(C3084h... cipherSuites) {
            C2706h.m14205f(cipherSuites, "cipherSuites");
            if (!this.f13679a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C3084h c3084h : cipherSuites) {
                arrayList.add(c3084h.m15445c());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m15743b((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        /* renamed from: d */
        public final a m15745d(boolean z5) {
            if (!this.f13679a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
            }
            this.f13682d = z5;
            return this;
        }

        /* renamed from: e */
        public final a m15746e(String... tlsVersions) {
            C2706h.m14205f(tlsVersions, "tlsVersions");
            if (!this.f13679a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            if (!(!(tlsVersions.length == 0))) {
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            this.f13681c = (String[]) tlsVersions.clone();
            return this;
        }

        /* renamed from: f */
        public final a m15747f(TlsVersion... tlsVersions) {
            C2706h.m14205f(tlsVersions, "tlsVersions");
            if (!this.f13679a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (TlsVersion tlsVersion : tlsVersions) {
                arrayList.add(tlsVersion.javaName());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            return m15746e((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    /* renamed from: okhttp3.k$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }
    }

    static {
        C3084h c3084h = C3084h.f13418o1;
        C3084h c3084h2 = C3084h.f13421p1;
        C3084h c3084h3 = C3084h.f13424q1;
        C3084h c3084h4 = C3084h.f13376a1;
        C3084h c3084h5 = C3084h.f13388e1;
        C3084h c3084h6 = C3084h.f13379b1;
        C3084h c3084h7 = C3084h.f13391f1;
        C3084h c3084h8 = C3084h.f13409l1;
        C3084h c3084h9 = C3084h.f13406k1;
        C3084h[] c3084hArr = {c3084h, c3084h2, c3084h3, c3084h4, c3084h5, c3084h6, c3084h7, c3084h8, c3084h9};
        f13669f = c3084hArr;
        C3084h[] c3084hArr2 = {c3084h, c3084h2, c3084h3, c3084h4, c3084h5, c3084h6, c3084h7, c3084h8, c3084h9, C3084h.f13346L0, C3084h.f13348M0, C3084h.f13402j0, C3084h.f13405k0, C3084h.f13337H, C3084h.f13345L, C3084h.f13407l};
        f13670g = c3084hArr2;
        a m15744c = new a(true).m15744c((C3084h[]) Arrays.copyOf(c3084hArr, c3084hArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f13671h = m15744c.m15747f(tlsVersion, tlsVersion2).m15745d(true).m15742a();
        f13672i = new a(true).m15744c((C3084h[]) Arrays.copyOf(c3084hArr2, c3084hArr2.length)).m15747f(tlsVersion, tlsVersion2).m15745d(true).m15742a();
        f13673j = new a(true).m15744c((C3084h[]) Arrays.copyOf(c3084hArr2, c3084hArr2.length)).m15747f(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m15745d(true).m15742a();
        f13674k = new a(false).m15742a();
    }

    public C3103k(boolean z5, boolean z6, String[] strArr, String[] strArr2) {
        this.f13675a = z5;
        this.f13676b = z6;
        this.f13677c = strArr;
        this.f13678d = strArr2;
    }

    /* renamed from: g */
    private final C3103k m15735g(SSLSocket sSLSocket, boolean z5) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        Comparator m13342b;
        if (this.f13677c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            C2706h.m14204e(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = C3479d.m17128D(enabledCipherSuites, this.f13677c, C3084h.f13377b.m15451c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f13678d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            C2706h.m14204e(enabledProtocols, "sslSocket.enabledProtocols");
            String[] strArr = this.f13678d;
            m13342b = C2478b.m13342b();
            tlsVersionsIntersection = C3479d.m17128D(enabledProtocols, strArr, m13342b);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C2706h.m14204e(supportedCipherSuites, "supportedCipherSuites");
        int m17172w = C3479d.m17172w(supportedCipherSuites, "TLS_FALLBACK_SCSV", C3084h.f13377b.m15451c());
        if (z5 && m17172w != -1) {
            C2706h.m14204e(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[m17172w];
            C2706h.m14204e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = C3479d.m17163n(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        C2706h.m14204e(cipherSuitesIntersection, "cipherSuitesIntersection");
        a m15743b = aVar.m15743b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        C2706h.m14204e(tlsVersionsIntersection, "tlsVersionsIntersection");
        return m15743b.m15746e((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).m15742a();
    }

    /* renamed from: c */
    public final void m15736c(SSLSocket sslSocket, boolean z5) {
        C2706h.m14205f(sslSocket, "sslSocket");
        C3103k m15735g = m15735g(sslSocket, z5);
        if (m15735g.m15741i() != null) {
            sslSocket.setEnabledProtocols(m15735g.f13678d);
        }
        if (m15735g.m15737d() != null) {
            sslSocket.setEnabledCipherSuites(m15735g.f13677c);
        }
    }

    /* renamed from: d */
    public final List<C3084h> m15737d() {
        String[] strArr = this.f13677c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C3084h.f13377b.m15450b(str));
        }
        return C2670u.m14134X(arrayList);
    }

    /* renamed from: e */
    public final boolean m15738e(SSLSocket socket) {
        Comparator m13342b;
        C2706h.m14205f(socket, "socket");
        if (!this.f13675a) {
            return false;
        }
        String[] strArr = this.f13678d;
        if (strArr != null) {
            String[] enabledProtocols = socket.getEnabledProtocols();
            m13342b = C2478b.m13342b();
            if (!C3479d.m17169t(strArr, enabledProtocols, m13342b)) {
                return false;
            }
        }
        String[] strArr2 = this.f13677c;
        return strArr2 == null || C3479d.m17169t(strArr2, socket.getEnabledCipherSuites(), C3084h.f13377b.m15451c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3103k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z5 = this.f13675a;
        C3103k c3103k = (C3103k) obj;
        if (z5 != c3103k.f13675a) {
            return false;
        }
        return !z5 || (Arrays.equals(this.f13677c, c3103k.f13677c) && Arrays.equals(this.f13678d, c3103k.f13678d) && this.f13676b == c3103k.f13676b);
    }

    /* renamed from: f */
    public final boolean m15739f() {
        return this.f13675a;
    }

    /* renamed from: h */
    public final boolean m15740h() {
        return this.f13676b;
    }

    public int hashCode() {
        if (!this.f13675a) {
            return 17;
        }
        String[] strArr = this.f13677c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f13678d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f13676b ? 1 : 0);
    }

    /* renamed from: i */
    public final List<TlsVersion> m15741i() {
        String[] strArr = this.f13678d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.Companion.m15362a(str));
        }
        return C2670u.m14134X(arrayList);
    }

    public String toString() {
        if (!this.f13675a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m15737d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m15741i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f13676b + ')';
    }
}
