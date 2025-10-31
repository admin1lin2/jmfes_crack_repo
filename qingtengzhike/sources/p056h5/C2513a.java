package p056h5;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;

/* renamed from: h5.a */
/* loaded from: classes.dex */
public final class C2513a extends AbstractC2515c {

    /* renamed from: c */
    public static final a f11924c = new a(null);

    /* renamed from: b */
    private final InterfaceC2517e f11925b;

    /* renamed from: h5.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }
    }

    public C2513a(InterfaceC2517e trustRootIndex) {
        C2706h.m14205f(trustRootIndex, "trustRootIndex");
        this.f11925b = trustRootIndex;
    }

    /* renamed from: b */
    private final boolean m13390b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!C2706h.m14200a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // p056h5.AbstractC2515c
    /* renamed from: a */
    public List<Certificate> mo13285a(List<? extends Certificate> chain, String hostname) {
        C2706h.m14205f(chain, "chain");
        C2706h.m14205f(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        C2706h.m14204e(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        boolean z5 = false;
        for (int i6 = 0; i6 < 9; i6++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            C2706h.m14203d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo13181a = this.f11925b.mo13181a(x509Certificate);
            if (mo13181a == null) {
                Iterator it = arrayDeque.iterator();
                C2706h.m14204e(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    C2706h.m14203d(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (m13390b(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z5) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || !C2706h.m14200a(x509Certificate, mo13181a)) {
                arrayList.add(mo13181a);
            }
            if (m13390b(mo13181a, mo13181a)) {
                return arrayList;
            }
            z5 = true;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C2513a) && C2706h.m14200a(((C2513a) obj).f11925b, this.f11925b);
    }

    public int hashCode() {
        return this.f11925b.hashCode();
    }
}
