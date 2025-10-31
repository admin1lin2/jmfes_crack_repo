package okhttp3;

import java.io.Closeable;
import java.util.List;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3112t;
import okhttp3.internal.connection.C3090c;
import p013b5.C1351e;

/* renamed from: okhttp3.a0 */
/* loaded from: classes.dex */
public final class C3075a0 implements Closeable {

    /* renamed from: c */
    private final C3117y f13259c;

    /* renamed from: f */
    private final Protocol f13260f;

    /* renamed from: g */
    private final String f13261g;

    /* renamed from: h */
    private final int f13262h;

    /* renamed from: i */
    private final Handshake f13263i;

    /* renamed from: j */
    private final C3112t f13264j;

    /* renamed from: k */
    private final AbstractC3077b0 f13265k;

    /* renamed from: l */
    private final C3075a0 f13266l;

    /* renamed from: m */
    private final C3075a0 f13267m;

    /* renamed from: n */
    private final C3075a0 f13268n;

    /* renamed from: o */
    private final long f13269o;

    /* renamed from: p */
    private final long f13270p;

    /* renamed from: q */
    private final C3090c f13271q;

    /* renamed from: r */
    private C3080d f13272r;

    /* renamed from: okhttp3.a0$a */
    public static class a {

        /* renamed from: a */
        private C3117y f13273a;

        /* renamed from: b */
        private Protocol f13274b;

        /* renamed from: c */
        private int f13275c;

        /* renamed from: d */
        private String f13276d;

        /* renamed from: e */
        private Handshake f13277e;

        /* renamed from: f */
        private C3112t.a f13278f;

        /* renamed from: g */
        private AbstractC3077b0 f13279g;

        /* renamed from: h */
        private C3075a0 f13280h;

        /* renamed from: i */
        private C3075a0 f13281i;

        /* renamed from: j */
        private C3075a0 f13282j;

        /* renamed from: k */
        private long f13283k;

        /* renamed from: l */
        private long f13284l;

        /* renamed from: m */
        private C3090c f13285m;

        public a() {
            this.f13275c = -1;
            this.f13278f = new C3112t.a();
        }

        public a(C3075a0 response) {
            C2706h.m14205f(response, "response");
            this.f13275c = -1;
            this.f13273a = response.m15381H();
            this.f13274b = response.m15379F();
            this.f13275c = response.m15387j();
            this.f13276d = response.m15392y();
            this.f13277e = response.m15389p();
            this.f13278f = response.m15391u().m15807c();
            this.f13279g = response.m15383c();
            this.f13280h = response.m15376C();
            this.f13281i = response.m15385g();
            this.f13282j = response.m15378E();
            this.f13283k = response.m15382I();
            this.f13284l = response.m15380G();
            this.f13285m = response.m15388l();
        }

        /* renamed from: e */
        private final void m15393e(C3075a0 c3075a0) {
            if (c3075a0 != null) {
                if (!(c3075a0.m15383c() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        /* renamed from: f */
        private final void m15394f(String str, C3075a0 c3075a0) {
            if (c3075a0 != null) {
                if (!(c3075a0.m15383c() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(c3075a0.m15376C() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(c3075a0.m15385g() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c3075a0.m15378E() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* renamed from: a */
        public a m15395a(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            this.f13278f.m15810a(name, value);
            return this;
        }

        /* renamed from: b */
        public a m15396b(AbstractC3077b0 abstractC3077b0) {
            this.f13279g = abstractC3077b0;
            return this;
        }

        /* renamed from: c */
        public C3075a0 m15397c() {
            int i6 = this.f13275c;
            if (!(i6 >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f13275c).toString());
            }
            C3117y c3117y = this.f13273a;
            if (c3117y == null) {
                throw new IllegalStateException("request == null".toString());
            }
            Protocol protocol = this.f13274b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f13276d;
            if (str != null) {
                return new C3075a0(c3117y, protocol, str, i6, this.f13277e, this.f13278f.m15813d(), this.f13279g, this.f13280h, this.f13281i, this.f13282j, this.f13283k, this.f13284l, this.f13285m);
            }
            throw new IllegalStateException("message == null".toString());
        }

        /* renamed from: d */
        public a m15398d(C3075a0 c3075a0) {
            m15394f("cacheResponse", c3075a0);
            this.f13281i = c3075a0;
            return this;
        }

        /* renamed from: g */
        public a m15399g(int i6) {
            this.f13275c = i6;
            return this;
        }

        /* renamed from: h */
        public final int m15400h() {
            return this.f13275c;
        }

        /* renamed from: i */
        public a m15401i(Handshake handshake) {
            this.f13277e = handshake;
            return this;
        }

        /* renamed from: j */
        public a m15402j(String name, String value) {
            C2706h.m14205f(name, "name");
            C2706h.m14205f(value, "value");
            this.f13278f.m15816g(name, value);
            return this;
        }

        /* renamed from: k */
        public a m15403k(C3112t headers) {
            C2706h.m14205f(headers, "headers");
            this.f13278f = headers.m15807c();
            return this;
        }

        /* renamed from: l */
        public final void m15404l(C3090c deferredTrailers) {
            C2706h.m14205f(deferredTrailers, "deferredTrailers");
            this.f13285m = deferredTrailers;
        }

        /* renamed from: m */
        public a m15405m(String message) {
            C2706h.m14205f(message, "message");
            this.f13276d = message;
            return this;
        }

        /* renamed from: n */
        public a m15406n(C3075a0 c3075a0) {
            m15394f("networkResponse", c3075a0);
            this.f13280h = c3075a0;
            return this;
        }

        /* renamed from: o */
        public a m15407o(C3075a0 c3075a0) {
            m15393e(c3075a0);
            this.f13282j = c3075a0;
            return this;
        }

        /* renamed from: p */
        public a m15408p(Protocol protocol) {
            C2706h.m14205f(protocol, "protocol");
            this.f13274b = protocol;
            return this;
        }

        /* renamed from: q */
        public a m15409q(long j6) {
            this.f13284l = j6;
            return this;
        }

        /* renamed from: r */
        public a m15410r(C3117y request) {
            C2706h.m14205f(request, "request");
            this.f13273a = request;
            return this;
        }

        /* renamed from: s */
        public a m15411s(long j6) {
            this.f13283k = j6;
            return this;
        }
    }

    public C3075a0(C3117y request, Protocol protocol, String message, int i6, Handshake handshake, C3112t headers, AbstractC3077b0 abstractC3077b0, C3075a0 c3075a0, C3075a0 c3075a02, C3075a0 c3075a03, long j6, long j7, C3090c c3090c) {
        C2706h.m14205f(request, "request");
        C2706h.m14205f(protocol, "protocol");
        C2706h.m14205f(message, "message");
        C2706h.m14205f(headers, "headers");
        this.f13259c = request;
        this.f13260f = protocol;
        this.f13261g = message;
        this.f13262h = i6;
        this.f13263i = handshake;
        this.f13264j = headers;
        this.f13265k = abstractC3077b0;
        this.f13266l = c3075a0;
        this.f13267m = c3075a02;
        this.f13268n = c3075a03;
        this.f13269o = j6;
        this.f13270p = j7;
        this.f13271q = c3090c;
    }

    /* renamed from: s */
    public static /* synthetic */ String m15375s(C3075a0 c3075a0, String str, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        return c3075a0.m15390q(str, str2);
    }

    /* renamed from: C */
    public final C3075a0 m15376C() {
        return this.f13266l;
    }

    /* renamed from: D */
    public final a m15377D() {
        return new a(this);
    }

    /* renamed from: E */
    public final C3075a0 m15378E() {
        return this.f13268n;
    }

    /* renamed from: F */
    public final Protocol m15379F() {
        return this.f13260f;
    }

    /* renamed from: G */
    public final long m15380G() {
        return this.f13270p;
    }

    /* renamed from: H */
    public final C3117y m15381H() {
        return this.f13259c;
    }

    /* renamed from: I */
    public final long m15382I() {
        return this.f13269o;
    }

    /* renamed from: c */
    public final AbstractC3077b0 m15383c() {
        return this.f13265k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC3077b0 abstractC3077b0 = this.f13265k;
        if (abstractC3077b0 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        abstractC3077b0.close();
    }

    /* renamed from: f */
    public final C3080d m15384f() {
        C3080d c3080d = this.f13272r;
        if (c3080d != null) {
            return c3080d;
        }
        C3080d m15438b = C3080d.f13297n.m15438b(this.f13264j);
        this.f13272r = m15438b;
        return m15438b;
    }

    /* renamed from: g */
    public final C3075a0 m15385g() {
        return this.f13267m;
    }

    /* renamed from: h */
    public final List<C3083g> m15386h() {
        String str;
        C3112t c3112t = this.f13264j;
        int i6 = this.f13262h;
        if (i6 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i6 != 407) {
                return C2662m.m14091f();
            }
            str = "Proxy-Authenticate";
        }
        return C1351e.m7487a(c3112t, str);
    }

    /* renamed from: j */
    public final int m15387j() {
        return this.f13262h;
    }

    /* renamed from: l */
    public final C3090c m15388l() {
        return this.f13271q;
    }

    /* renamed from: p */
    public final Handshake m15389p() {
        return this.f13263i;
    }

    /* renamed from: q */
    public final String m15390q(String name, String str) {
        C2706h.m14205f(name, "name");
        String m15805a = this.f13264j.m15805a(name);
        return m15805a == null ? str : m15805a;
    }

    public String toString() {
        return "Response{protocol=" + this.f13260f + ", code=" + this.f13262h + ", message=" + this.f13261g + ", url=" + this.f13259c.m15963i() + '}';
    }

    /* renamed from: u */
    public final C3112t m15391u() {
        return this.f13264j;
    }

    /* renamed from: y */
    public final String m15392y() {
        return this.f13261g;
    }
}
