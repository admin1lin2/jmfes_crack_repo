package p066j1;

import androidx.core.util.InterfaceC0619e;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p003a2.AbstractC0010c;
import p003a2.C0008a;
import p045g1.InterfaceC2468b;
import p169z1.C3502g;
import p169z1.C3505j;
import p169z1.C3506k;

/* renamed from: j1.j */
/* loaded from: classes.dex */
public class C2600j {

    /* renamed from: a */
    private final C3502g<InterfaceC2468b, String> f12232a = new C3502g<>(1000);

    /* renamed from: b */
    private final InterfaceC0619e<b> f12233b = C0008a.m73d(10, new a());

    /* renamed from: j1.j$a */
    class a implements C0008a.d<b> {
        a() {
        }

        @Override // p003a2.C0008a.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo77a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* renamed from: j1.j$b */
    private static final class b implements C0008a.f {

        /* renamed from: c */
        final MessageDigest f12235c;

        /* renamed from: f */
        private final AbstractC0010c f12236f = AbstractC0010c.m87a();

        b(MessageDigest messageDigest) {
            this.f12235c = messageDigest;
        }

        @Override // p003a2.C0008a.f
        /* renamed from: d */
        public AbstractC0010c mo82d() {
            return this.f12236f;
        }
    }

    /* renamed from: a */
    private String m13798a(InterfaceC2468b interfaceC2468b) {
        b bVar = (b) C3505j.m17337d(this.f12233b.mo81b());
        try {
            interfaceC2468b.mo7828b(bVar.f12235c);
            return C3506k.m17360v(bVar.f12235c.digest());
        } finally {
            this.f12233b.mo80a(bVar);
        }
    }

    /* renamed from: b */
    public String m13799b(InterfaceC2468b interfaceC2468b) {
        String m17326g;
        synchronized (this.f12232a) {
            m17326g = this.f12232a.m17326g(interfaceC2468b);
        }
        if (m17326g == null) {
            m17326g = m13798a(interfaceC2468b);
        }
        synchronized (this.f12232a) {
            this.f12232a.m17328k(interfaceC2468b, m17326g);
        }
        return m17326g;
    }
}
