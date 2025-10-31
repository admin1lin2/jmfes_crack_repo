package p056h5;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.C2706h;

/* renamed from: h5.b */
/* loaded from: classes.dex */
public final class C2514b implements InterfaceC2517e {

    /* renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f11926a;

    public C2514b(X509Certificate... caCerts) {
        C2706h.m14205f(caCerts, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : caCerts) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            C2706h.m14204e(subjectX500Principal, "caCert.subjectX500Principal");
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f11926a = linkedHashMap;
    }

    @Override // p056h5.InterfaceC2517e
    /* renamed from: a */
    public X509Certificate mo13181a(X509Certificate cert) {
        boolean z5;
        C2706h.m14205f(cert, "cert");
        Set<X509Certificate> set = this.f11926a.get(cert.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            try {
                cert.verify(((X509Certificate) next).getPublicKey());
                z5 = true;
            } catch (Exception unused) {
                z5 = false;
            }
            if (z5) {
                obj = next;
                break;
            }
        }
        return (X509Certificate) obj;
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C2514b) && C2706h.m14200a(((C2514b) obj).f11926a, this.f11926a));
    }

    public int hashCode() {
        return this.f11926a.hashCode();
    }
}
