package p035e5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.Protocol;
import p042f5.C2452c;
import p042f5.C2453d;
import p042f5.C2457h;
import p042f5.C2458i;
import p042f5.C2460k;
import p042f5.C2461l;
import p042f5.InterfaceC2462m;
import p056h5.AbstractC2515c;

/* renamed from: e5.c */
/* loaded from: classes.dex */
public final class C2417c extends C2427m {

    /* renamed from: e */
    public static final a f11741e = new a(null);

    /* renamed from: f */
    private static final boolean f11742f;

    /* renamed from: d */
    private final List<InterfaceC2462m> f11743d;

    /* renamed from: e5.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final C2427m m13171a() {
            if (m13172b()) {
                return new C2417c();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m13172b() {
            return C2417c.f11742f;
        }
    }

    static {
        f11742f = C2427m.f11771a.m13217h() && Build.VERSION.SDK_INT >= 29;
    }

    public C2417c() {
        List m14095j;
        m14095j = C2662m.m14095j(C2452c.f11829a.m13283a(), new C2461l(C2457h.f11837f.m13297d()), new C2461l(C2460k.f11851a.m13306a()), new C2461l(C2458i.f11845a.m13301a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m14095j) {
            if (((InterfaceC2462m) obj).mo13281c()) {
                arrayList.add(obj);
            }
        }
        this.f11743d = arrayList;
    }

    @Override // p035e5.C2427m
    /* renamed from: c */
    public AbstractC2515c mo13167c(X509TrustManager trustManager) {
        C2706h.m14205f(trustManager, "trustManager");
        C2453d m13286a = C2453d.f11830d.m13286a(trustManager);
        return m13286a != null ? m13286a : super.mo13167c(trustManager);
    }

    @Override // p035e5.C2427m
    /* renamed from: e */
    public void mo13168e(SSLSocket sslSocket, String str, List<? extends Protocol> protocols) {
        Object obj;
        C2706h.m14205f(sslSocket, "sslSocket");
        C2706h.m14205f(protocols, "protocols");
        Iterator<T> it = this.f11743d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((InterfaceC2462m) obj).mo13279a(sslSocket)) {
                    break;
                }
            }
        }
        InterfaceC2462m interfaceC2462m = (InterfaceC2462m) obj;
        if (interfaceC2462m != null) {
            interfaceC2462m.mo13282d(sslSocket, str, protocols);
        }
    }

    @Override // p035e5.C2427m
    /* renamed from: g */
    public String mo13169g(SSLSocket sslSocket) {
        Object obj;
        C2706h.m14205f(sslSocket, "sslSocket");
        Iterator<T> it = this.f11743d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((InterfaceC2462m) obj).mo13279a(sslSocket)) {
                break;
            }
        }
        InterfaceC2462m interfaceC2462m = (InterfaceC2462m) obj;
        if (interfaceC2462m != null) {
            return interfaceC2462m.mo13280b(sslSocket);
        }
        return null;
    }

    @Override // p035e5.C2427m
    @SuppressLint({"NewApi"})
    /* renamed from: i */
    public boolean mo13170i(String hostname) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        C2706h.m14205f(hostname, "hostname");
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted(hostname);
        return isCleartextTrafficPermitted;
    }
}
