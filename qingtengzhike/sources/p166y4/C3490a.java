package p166y4;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.C2670u;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.C3074a;
import okhttp3.C3075a0;
import okhttp3.C3079c0;
import okhttp3.C3083g;
import okhttp3.C3108p;
import okhttp3.C3113u;
import okhttp3.C3117y;
import okhttp3.InterfaceC3076b;
import okhttp3.InterfaceC3110r;

/* renamed from: y4.a */
/* loaded from: classes.dex */
public final class C3490a implements InterfaceC3076b {

    /* renamed from: d */
    private final InterfaceC3110r f14538d;

    /* renamed from: y4.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14539a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14539a = iArr;
        }
    }

    public C3490a(InterfaceC3110r defaultDns) {
        C2706h.m14205f(defaultDns, "defaultDns");
        this.f14538d = defaultDns;
    }

    public /* synthetic */ C3490a(InterfaceC3110r interfaceC3110r, int i6, C2704f c2704f) {
        this((i6 & 1) != 0 ? InterfaceC3110r.f13709b : interfaceC3110r);
    }

    /* renamed from: b */
    private final InetAddress m17287b(Proxy proxy, C3113u c3113u, InterfaceC3110r interfaceC3110r) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : a.f14539a[type.ordinal()]) == 1) {
            return (InetAddress) C2670u.m14114D(interfaceC3110r.mo15775a(c3113u.m15831h()));
        }
        SocketAddress address = proxy.address();
        C2706h.m14203d(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        C2706h.m14204e(address2, "address() as InetSocketAddress).address");
        return address2;
    }

    @Override // okhttp3.InterfaceC3076b
    /* renamed from: a */
    public C3117y mo15412a(C3079c0 c3079c0, C3075a0 response) {
        Proxy proxy;
        boolean m14436q;
        InterfaceC3110r interfaceC3110r;
        PasswordAuthentication requestPasswordAuthentication;
        C3074a m15419a;
        C2706h.m14205f(response, "response");
        List<C3083g> m15386h = response.m15386h();
        C3117y m15381H = response.m15381H();
        C3113u m15963i = m15381H.m15963i();
        boolean z5 = response.m15387j() == 407;
        if (c3079c0 == null || (proxy = c3079c0.m15420b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C3083g c3083g : m15386h) {
            m14436q = C2749s.m14436q("Basic", c3083g.m15442c(), true);
            if (m14436q) {
                if (c3079c0 == null || (m15419a = c3079c0.m15419a()) == null || (interfaceC3110r = m15419a.m15365c()) == null) {
                    interfaceC3110r = this.f14538d;
                }
                if (z5) {
                    SocketAddress address = proxy.address();
                    C2706h.m14203d(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    C2706h.m14204e(proxy, "proxy");
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m17287b(proxy, m15963i, interfaceC3110r), inetSocketAddress.getPort(), m15963i.m15839p(), c3083g.m15441b(), c3083g.m15442c(), m15963i.m15841r(), Authenticator.RequestorType.PROXY);
                } else {
                    String m15831h = m15963i.m15831h();
                    C2706h.m14204e(proxy, "proxy");
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(m15831h, m17287b(proxy, m15963i, interfaceC3110r), m15963i.m15835l(), m15963i.m15839p(), c3083g.m15441b(), c3083g.m15442c(), m15963i.m15841r(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    String str = z5 ? "Proxy-Authorization" : "Authorization";
                    String userName = requestPasswordAuthentication.getUserName();
                    C2706h.m14204e(userName, "auth.userName");
                    char[] password = requestPasswordAuthentication.getPassword();
                    C2706h.m14204e(password, "auth.password");
                    return m15381H.m15962h().m15966c(str, C3108p.m15767a(userName, new String(password), c3083g.m15440a())).m15965b();
                }
            }
        }
        return null;
    }
}
