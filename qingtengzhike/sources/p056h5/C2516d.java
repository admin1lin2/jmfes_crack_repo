package p056h5;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.C2662m;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import kotlin.text.StringsKt__StringsKt;
import p063i5.C2579y;
import p160x4.C3476a;
import p160x4.C3479d;

/* renamed from: h5.d */
/* loaded from: classes.dex */
public final class C2516d implements HostnameVerifier {

    /* renamed from: a */
    public static final C2516d f11928a = new C2516d();

    private C2516d() {
    }

    /* renamed from: b */
    private final String m13392b(String str) {
        if (!m13394d(str)) {
            return str;
        }
        Locale US = Locale.US;
        C2706h.m14204e(US, "US");
        String lowerCase = str.toLowerCase(US);
        C2706h.m14204e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    /* renamed from: c */
    private final List<String> m13393c(X509Certificate x509Certificate, int i6) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return C2662m.m14091f();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && C2706h.m14200a(list.get(0), Integer.valueOf(i6)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return C2662m.m14091f();
        }
    }

    /* renamed from: d */
    private final boolean m13394d(String str) {
        return str.length() == ((int) C2579y.m13761b(str, 0, 0, 3, null));
    }

    /* renamed from: f */
    private final boolean m13395f(String str, String str2) {
        String str3;
        boolean m14322H;
        String str4 = str;
        if ((str4 == null || str.length() == 0) || C2749s.m14431C(str4, ".", false, 2, null) || C2749s.m14435p(str4, "..", false, 2, null)) {
            return false;
        }
        if ((str2 == null || str2.length() == 0) || C2749s.m14431C(str2, ".", false, 2, null) || C2749s.m14435p(str2, "..", false, 2, null)) {
            return false;
        }
        if (!C2749s.m14435p(str4, ".", false, 2, null)) {
            str4 = str4 + '.';
        }
        String str5 = str4;
        if (C2749s.m14435p(str2, ".", false, 2, null)) {
            str3 = str2;
        } else {
            str3 = str2 + '.';
        }
        String m13392b = m13392b(str3);
        m14322H = StringsKt__StringsKt.m14322H(m13392b, "*", false, 2, null);
        if (!m14322H) {
            return C2706h.m14200a(str5, m13392b);
        }
        if (!C2749s.m14431C(m13392b, "*.", false, 2, null) || StringsKt__StringsKt.m14332R(m13392b, '*', 1, false, 4, null) != -1 || str5.length() < m13392b.length() || C2706h.m14200a("*.", m13392b)) {
            return false;
        }
        String substring = m13392b.substring(1);
        C2706h.m14204e(substring, "this as java.lang.String).substring(startIndex)");
        if (!C2749s.m14435p(str5, substring, false, 2, null)) {
            return false;
        }
        int length = str5.length() - substring.length();
        return length <= 0 || StringsKt__StringsKt.m14337W(str5, '.', length + (-1), false, 4, null) == -1;
    }

    /* renamed from: g */
    private final boolean m13396g(String str, X509Certificate x509Certificate) {
        String m13392b = m13392b(str);
        List<String> m13393c = m13393c(x509Certificate, 2);
        if ((m13393c instanceof Collection) && m13393c.isEmpty()) {
            return false;
        }
        Iterator<T> it = m13393c.iterator();
        while (it.hasNext()) {
            if (f11928a.m13395f(m13392b, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private final boolean m13397h(String str, X509Certificate x509Certificate) {
        String m17124e = C3476a.m17124e(str);
        List<String> m13393c = m13393c(x509Certificate, 7);
        if ((m13393c instanceof Collection) && m13393c.isEmpty()) {
            return false;
        }
        Iterator<T> it = m13393c.iterator();
        while (it.hasNext()) {
            if (C2706h.m14200a(m17124e, C3476a.m17124e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final List<String> m13398a(X509Certificate certificate) {
        List<String> m14126P;
        C2706h.m14205f(certificate, "certificate");
        m14126P = C2670u.m14126P(m13393c(certificate, 7), m13393c(certificate, 2));
        return m14126P;
    }

    /* renamed from: e */
    public final boolean m13399e(String host, X509Certificate certificate) {
        C2706h.m14205f(host, "host");
        C2706h.m14205f(certificate, "certificate");
        return C3479d.m17158i(host) ? m13397h(host, certificate) : m13396g(host, certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        C2706h.m14205f(host, "host");
        C2706h.m14205f(session, "session");
        if (!m13394d(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            C2706h.m14203d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return m13399e(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
