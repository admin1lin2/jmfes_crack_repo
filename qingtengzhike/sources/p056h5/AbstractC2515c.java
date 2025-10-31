package p056h5;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import p035e5.C2427m;

/* renamed from: h5.c */
/* loaded from: classes.dex */
public abstract class AbstractC2515c {

    /* renamed from: a */
    public static final a f11927a = new a(null);

    /* renamed from: h5.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final AbstractC2515c m13391a(X509TrustManager trustManager) {
            C2706h.m14205f(trustManager, "trustManager");
            return C2427m.f11771a.m13216g().mo13167c(trustManager);
        }
    }

    /* renamed from: a */
    public abstract List<Certificate> mo13285a(List<? extends Certificate> list, String str);
}
