package okhttp3.internal.connection;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.C2661l;
import kotlin.collections.C2662m;
import kotlin.collections.C2667r;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3111s;
import okhttp3.C3074a;
import okhttp3.C3079c0;
import okhttp3.C3113u;
import okhttp3.InterfaceC3081e;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.connection.h */
/* loaded from: classes.dex */
public final class C3095h {

    /* renamed from: i */
    public static final a f13529i = new a(null);

    /* renamed from: a */
    private final C3074a f13530a;

    /* renamed from: b */
    private final C3094g f13531b;

    /* renamed from: c */
    private final InterfaceC3081e f13532c;

    /* renamed from: d */
    private final AbstractC3111s f13533d;

    /* renamed from: e */
    private List<? extends Proxy> f13534e;

    /* renamed from: f */
    private int f13535f;

    /* renamed from: g */
    private List<? extends InetSocketAddress> f13536g;

    /* renamed from: h */
    private final List<C3079c0> f13537h;

    /* renamed from: okhttp3.internal.connection.h$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final String m15568a(InetSocketAddress inetSocketAddress) {
            String hostAddress;
            String str;
            C2706h.m14205f(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                hostAddress = inetSocketAddress.getHostName();
                str = "hostName";
            } else {
                hostAddress = address.getHostAddress();
                str = "address.hostAddress";
            }
            C2706h.m14204e(hostAddress, str);
            return hostAddress;
        }
    }

    /* renamed from: okhttp3.internal.connection.h$b */
    public static final class b {

        /* renamed from: a */
        private final List<C3079c0> f13538a;

        /* renamed from: b */
        private int f13539b;

        public b(List<C3079c0> routes) {
            C2706h.m14205f(routes, "routes");
            this.f13538a = routes;
        }

        /* renamed from: a */
        public final List<C3079c0> m15569a() {
            return this.f13538a;
        }

        /* renamed from: b */
        public final boolean m15570b() {
            return this.f13539b < this.f13538a.size();
        }

        /* renamed from: c */
        public final C3079c0 m15571c() {
            if (!m15570b()) {
                throw new NoSuchElementException();
            }
            List<C3079c0> list = this.f13538a;
            int i6 = this.f13539b;
            this.f13539b = i6 + 1;
            return list.get(i6);
        }
    }

    public C3095h(C3074a address, C3094g routeDatabase, InterfaceC3081e call, AbstractC3111s eventListener) {
        C2706h.m14205f(address, "address");
        C2706h.m14205f(routeDatabase, "routeDatabase");
        C2706h.m14205f(call, "call");
        C2706h.m14205f(eventListener, "eventListener");
        this.f13530a = address;
        this.f13531b = routeDatabase;
        this.f13532c = call;
        this.f13533d = eventListener;
        this.f13534e = C2662m.m14091f();
        this.f13536g = C2662m.m14091f();
        this.f13537h = new ArrayList();
        m15564f(address.m15374l(), address.m15369g());
    }

    /* renamed from: b */
    private final boolean m15561b() {
        return this.f13535f < this.f13534e.size();
    }

    /* renamed from: d */
    private final Proxy m15562d() {
        if (m15561b()) {
            List<? extends Proxy> list = this.f13534e;
            int i6 = this.f13535f;
            this.f13535f = i6 + 1;
            Proxy proxy = list.get(i6);
            m15563e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f13530a.m15374l().m15831h() + "; exhausted proxy configurations: " + this.f13534e);
    }

    /* renamed from: e */
    private final void m15563e(Proxy proxy) {
        String m15831h;
        int m15835l;
        List<InetAddress> mo15775a;
        ArrayList arrayList = new ArrayList();
        this.f13536g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            m15831h = this.f13530a.m15374l().m15831h();
            m15835l = this.f13530a.m15374l().m15835l();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            a aVar = f13529i;
            C2706h.m14204e(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            m15831h = aVar.m15568a(inetSocketAddress);
            m15835l = inetSocketAddress.getPort();
        }
        boolean z5 = false;
        if (1 <= m15835l && m15835l < 65536) {
            z5 = true;
        }
        if (!z5) {
            throw new SocketException("No route to " + m15831h + ':' + m15835l + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(m15831h, m15835l));
            return;
        }
        if (C3479d.m17158i(m15831h)) {
            mo15775a = C2661l.m14087b(InetAddress.getByName(m15831h));
        } else {
            this.f13533d.m15790m(this.f13532c, m15831h);
            mo15775a = this.f13530a.m15365c().mo15775a(m15831h);
            if (mo15775a.isEmpty()) {
                throw new UnknownHostException(this.f13530a.m15365c() + " returned no addresses for " + m15831h);
            }
            this.f13533d.m15789l(this.f13532c, m15831h, mo15775a);
        }
        Iterator<InetAddress> it = mo15775a.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), m15835l));
        }
    }

    /* renamed from: f */
    private final void m15564f(C3113u c3113u, Proxy proxy) {
        this.f13533d.m15792o(this.f13532c, c3113u);
        List<Proxy> m15565g = m15565g(proxy, c3113u, this);
        this.f13534e = m15565g;
        this.f13535f = 0;
        this.f13533d.m15791n(this.f13532c, c3113u, m15565g);
    }

    /* renamed from: g */
    private static final List<Proxy> m15565g(Proxy proxy, C3113u c3113u, C3095h c3095h) {
        if (proxy != null) {
            return C2661l.m14087b(proxy);
        }
        URI m15840q = c3113u.m15840q();
        if (m15840q.getHost() == null) {
            return C3479d.m17171v(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = c3095h.f13530a.m15371i().select(m15840q);
        if (proxiesOrNull == null || proxiesOrNull.isEmpty()) {
            return C3479d.m17171v(Proxy.NO_PROXY);
        }
        C2706h.m14204e(proxiesOrNull, "proxiesOrNull");
        return C3479d.m17142R(proxiesOrNull);
    }

    /* renamed from: a */
    public final boolean m15566a() {
        return m15561b() || (this.f13537h.isEmpty() ^ true);
    }

    /* renamed from: c */
    public final b m15567c() {
        if (!m15566a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (m15561b()) {
            Proxy m15562d = m15562d();
            Iterator<? extends InetSocketAddress> it = this.f13536g.iterator();
            while (it.hasNext()) {
                C3079c0 c3079c0 = new C3079c0(this.f13530a, m15562d, it.next());
                if (this.f13531b.m15560c(c3079c0)) {
                    this.f13537h.add(c3079c0);
                } else {
                    arrayList.add(c3079c0);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            C2667r.m14103r(arrayList, this.f13537h);
            this.f13537h.clear();
        }
        return new b(arrayList);
    }
}
