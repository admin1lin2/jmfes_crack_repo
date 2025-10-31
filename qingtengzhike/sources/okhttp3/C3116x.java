package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3111s;
import okhttp3.internal.connection.C3092e;
import okhttp3.internal.connection.C3094g;
import p056h5.AbstractC2515c;
import p056h5.C2516d;
import p160x4.C3479d;

/* renamed from: okhttp3.x */
/* loaded from: classes.dex */
public class C3116x implements Cloneable {

    /* renamed from: H */
    public static final b f13744H = new b(null);

    /* renamed from: I */
    private static final List<Protocol> f13745I = C3479d.m17171v(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: J */
    private static final List<C3103k> f13746J = C3479d.m17171v(C3103k.f13672i, C3103k.f13674k);

    /* renamed from: A */
    private final int f13747A;

    /* renamed from: B */
    private final int f13748B;

    /* renamed from: C */
    private final int f13749C;

    /* renamed from: D */
    private final int f13750D;

    /* renamed from: E */
    private final int f13751E;

    /* renamed from: F */
    private final long f13752F;

    /* renamed from: G */
    private final C3094g f13753G;

    /* renamed from: c */
    private final C3109q f13754c;

    /* renamed from: f */
    private final C3102j f13755f;

    /* renamed from: g */
    private final List<InterfaceC3114v> f13756g;

    /* renamed from: h */
    private final List<InterfaceC3114v> f13757h;

    /* renamed from: i */
    private final AbstractC3111s.c f13758i;

    /* renamed from: j */
    private final boolean f13759j;

    /* renamed from: k */
    private final InterfaceC3076b f13760k;

    /* renamed from: l */
    private final boolean f13761l;

    /* renamed from: m */
    private final boolean f13762m;

    /* renamed from: n */
    private final InterfaceC3107o f13763n;

    /* renamed from: o */
    private final InterfaceC3110r f13764o;

    /* renamed from: p */
    private final Proxy f13765p;

    /* renamed from: q */
    private final ProxySelector f13766q;

    /* renamed from: r */
    private final InterfaceC3076b f13767r;

    /* renamed from: s */
    private final SocketFactory f13768s;

    /* renamed from: t */
    private final SSLSocketFactory f13769t;

    /* renamed from: u */
    private final X509TrustManager f13770u;

    /* renamed from: v */
    private final List<C3103k> f13771v;

    /* renamed from: w */
    private final List<Protocol> f13772w;

    /* renamed from: x */
    private final HostnameVerifier f13773x;

    /* renamed from: y */
    private final CertificatePinner f13774y;

    /* renamed from: z */
    private final AbstractC2515c f13775z;

    /* renamed from: okhttp3.x$a */
    public static final class a {

        /* renamed from: A */
        private int f13776A;

        /* renamed from: B */
        private long f13777B;

        /* renamed from: C */
        private C3094g f13778C;

        /* renamed from: a */
        private C3109q f13779a = new C3109q();

        /* renamed from: b */
        private C3102j f13780b = new C3102j();

        /* renamed from: c */
        private final List<InterfaceC3114v> f13781c = new ArrayList();

        /* renamed from: d */
        private final List<InterfaceC3114v> f13782d = new ArrayList();

        /* renamed from: e */
        private AbstractC3111s.c f13783e = C3479d.m17156g(AbstractC3111s.f13712b);

        /* renamed from: f */
        private boolean f13784f = true;

        /* renamed from: g */
        private InterfaceC3076b f13785g;

        /* renamed from: h */
        private boolean f13786h;

        /* renamed from: i */
        private boolean f13787i;

        /* renamed from: j */
        private InterfaceC3107o f13788j;

        /* renamed from: k */
        private InterfaceC3110r f13789k;

        /* renamed from: l */
        private Proxy f13790l;

        /* renamed from: m */
        private ProxySelector f13791m;

        /* renamed from: n */
        private InterfaceC3076b f13792n;

        /* renamed from: o */
        private SocketFactory f13793o;

        /* renamed from: p */
        private SSLSocketFactory f13794p;

        /* renamed from: q */
        private X509TrustManager f13795q;

        /* renamed from: r */
        private List<C3103k> f13796r;

        /* renamed from: s */
        private List<? extends Protocol> f13797s;

        /* renamed from: t */
        private HostnameVerifier f13798t;

        /* renamed from: u */
        private CertificatePinner f13799u;

        /* renamed from: v */
        private AbstractC2515c f13800v;

        /* renamed from: w */
        private int f13801w;

        /* renamed from: x */
        private int f13802x;

        /* renamed from: y */
        private int f13803y;

        /* renamed from: z */
        private int f13804z;

        public a() {
            InterfaceC3076b interfaceC3076b = InterfaceC3076b.f13287b;
            this.f13785g = interfaceC3076b;
            this.f13786h = true;
            this.f13787i = true;
            this.f13788j = InterfaceC3107o.f13698b;
            this.f13789k = InterfaceC3110r.f13709b;
            this.f13792n = interfaceC3076b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C2706h.m14204e(socketFactory, "getDefault()");
            this.f13793o = socketFactory;
            b bVar = C3116x.f13744H;
            this.f13796r = bVar.m15953a();
            this.f13797s = bVar.m15954b();
            this.f13798t = C2516d.f11928a;
            this.f13799u = CertificatePinner.f13234d;
            this.f13802x = 10000;
            this.f13803y = 10000;
            this.f13804z = 10000;
            this.f13777B = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        /* renamed from: A */
        public final SocketFactory m15923A() {
            return this.f13793o;
        }

        /* renamed from: B */
        public final SSLSocketFactory m15924B() {
            return this.f13794p;
        }

        /* renamed from: C */
        public final int m15925C() {
            return this.f13804z;
        }

        /* renamed from: D */
        public final X509TrustManager m15926D() {
            return this.f13795q;
        }

        /* renamed from: a */
        public final InterfaceC3076b m15927a() {
            return this.f13785g;
        }

        /* renamed from: b */
        public final C3078c m15928b() {
            return null;
        }

        /* renamed from: c */
        public final int m15929c() {
            return this.f13801w;
        }

        /* renamed from: d */
        public final AbstractC2515c m15930d() {
            return this.f13800v;
        }

        /* renamed from: e */
        public final CertificatePinner m15931e() {
            return this.f13799u;
        }

        /* renamed from: f */
        public final int m15932f() {
            return this.f13802x;
        }

        /* renamed from: g */
        public final C3102j m15933g() {
            return this.f13780b;
        }

        /* renamed from: h */
        public final List<C3103k> m15934h() {
            return this.f13796r;
        }

        /* renamed from: i */
        public final InterfaceC3107o m15935i() {
            return this.f13788j;
        }

        /* renamed from: j */
        public final C3109q m15936j() {
            return this.f13779a;
        }

        /* renamed from: k */
        public final InterfaceC3110r m15937k() {
            return this.f13789k;
        }

        /* renamed from: l */
        public final AbstractC3111s.c m15938l() {
            return this.f13783e;
        }

        /* renamed from: m */
        public final boolean m15939m() {
            return this.f13786h;
        }

        /* renamed from: n */
        public final boolean m15940n() {
            return this.f13787i;
        }

        /* renamed from: o */
        public final HostnameVerifier m15941o() {
            return this.f13798t;
        }

        /* renamed from: p */
        public final List<InterfaceC3114v> m15942p() {
            return this.f13781c;
        }

        /* renamed from: q */
        public final long m15943q() {
            return this.f13777B;
        }

        /* renamed from: r */
        public final List<InterfaceC3114v> m15944r() {
            return this.f13782d;
        }

        /* renamed from: s */
        public final int m15945s() {
            return this.f13776A;
        }

        /* renamed from: t */
        public final List<Protocol> m15946t() {
            return this.f13797s;
        }

        /* renamed from: u */
        public final Proxy m15947u() {
            return this.f13790l;
        }

        /* renamed from: v */
        public final InterfaceC3076b m15948v() {
            return this.f13792n;
        }

        /* renamed from: w */
        public final ProxySelector m15949w() {
            return this.f13791m;
        }

        /* renamed from: x */
        public final int m15950x() {
            return this.f13803y;
        }

        /* renamed from: y */
        public final boolean m15951y() {
            return this.f13784f;
        }

        /* renamed from: z */
        public final C3094g m15952z() {
            return this.f13778C;
        }
    }

    /* renamed from: okhttp3.x$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final List<C3103k> m15953a() {
            return C3116x.f13746J;
        }

        /* renamed from: b */
        public final List<Protocol> m15954b() {
            return C3116x.f13745I;
        }
    }

    public C3116x() {
        this(new a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (r0 == null) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3116x(okhttp3.C3116x.a r4) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.C3116x.<init>(okhttp3.x$a):void");
    }

    /* renamed from: E */
    private final void m15892E() {
        boolean z5;
        C2706h.m14203d(this.f13756g, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r0.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f13756g).toString());
        }
        C2706h.m14203d(this.f13757h, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r0.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f13757h).toString());
        }
        List<C3103k> list = this.f13771v;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C3103k) it.next()).m15739f()) {
                    z5 = false;
                    break;
                }
            }
        }
        z5 = true;
        if (!z5) {
            if (this.f13769t == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f13775z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f13770u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.f13769t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f13775z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f13770u == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!C2706h.m14200a(this.f13774y, CertificatePinner.f13234d)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* renamed from: A */
    public final int m15895A() {
        return this.f13749C;
    }

    /* renamed from: B */
    public final boolean m15896B() {
        return this.f13759j;
    }

    /* renamed from: C */
    public final SocketFactory m15897C() {
        return this.f13768s;
    }

    /* renamed from: D */
    public final SSLSocketFactory m15898D() {
        SSLSocketFactory sSLSocketFactory = this.f13769t;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* renamed from: F */
    public final int m15899F() {
        return this.f13750D;
    }

    /* renamed from: c */
    public final InterfaceC3076b m15900c() {
        return this.f13760k;
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: d */
    public final C3078c m15901d() {
        return null;
    }

    /* renamed from: e */
    public final int m15902e() {
        return this.f13747A;
    }

    /* renamed from: g */
    public final CertificatePinner m15903g() {
        return this.f13774y;
    }

    /* renamed from: h */
    public final int m15904h() {
        return this.f13748B;
    }

    /* renamed from: i */
    public final C3102j m15905i() {
        return this.f13755f;
    }

    /* renamed from: j */
    public final List<C3103k> m15906j() {
        return this.f13771v;
    }

    /* renamed from: k */
    public final InterfaceC3107o m15907k() {
        return this.f13763n;
    }

    /* renamed from: l */
    public final C3109q m15908l() {
        return this.f13754c;
    }

    /* renamed from: m */
    public final InterfaceC3110r m15909m() {
        return this.f13764o;
    }

    /* renamed from: n */
    public final AbstractC3111s.c m15910n() {
        return this.f13758i;
    }

    /* renamed from: o */
    public final boolean m15911o() {
        return this.f13761l;
    }

    /* renamed from: p */
    public final boolean m15912p() {
        return this.f13762m;
    }

    /* renamed from: q */
    public final C3094g m15913q() {
        return this.f13753G;
    }

    /* renamed from: r */
    public final HostnameVerifier m15914r() {
        return this.f13773x;
    }

    /* renamed from: s */
    public final List<InterfaceC3114v> m15915s() {
        return this.f13756g;
    }

    /* renamed from: t */
    public final List<InterfaceC3114v> m15916t() {
        return this.f13757h;
    }

    /* renamed from: u */
    public InterfaceC3081e m15917u(C3117y request) {
        C2706h.m14205f(request, "request");
        return new C3092e(this, request, false);
    }

    /* renamed from: v */
    public final int m15918v() {
        return this.f13751E;
    }

    /* renamed from: w */
    public final List<Protocol> m15919w() {
        return this.f13772w;
    }

    /* renamed from: x */
    public final Proxy m15920x() {
        return this.f13765p;
    }

    /* renamed from: y */
    public final InterfaceC3076b m15921y() {
        return this.f13767r;
    }

    /* renamed from: z */
    public final ProxySelector m15922z() {
        return this.f13766q;
    }
}
