package p028d5;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3075a0;
import okhttp3.C3112t;
import okhttp3.C3116x;
import okhttp3.C3117y;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.C3098b;
import okhttp3.internal.http2.ErrorCode;
import p013b5.C1351e;
import p013b5.C1353g;
import p013b5.C1355i;
import p013b5.C1357k;
import p013b5.InterfaceC1350d;
import p063i5.C2578x;
import p063i5.InterfaceC2575u;
import p063i5.InterfaceC2577w;
import p160x4.C3479d;

/* renamed from: d5.c */
/* loaded from: classes.dex */
public final class C2392c implements InterfaceC1350d {

    /* renamed from: g */
    public static final a f11559g = new a(null);

    /* renamed from: h */
    private static final List<String> f11560h = C3479d.m17171v("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: i */
    private static final List<String> f11561i = C3479d.m17171v("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a */
    private final RealConnection f11562a;

    /* renamed from: b */
    private final C1353g f11563b;

    /* renamed from: c */
    private final C3098b f11564c;

    /* renamed from: d */
    private volatile C2393d f11565d;

    /* renamed from: e */
    private final Protocol f11566e;

    /* renamed from: f */
    private volatile boolean f11567f;

    /* renamed from: d5.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final List<C2390a> m12970a(C3117y request) {
            C2706h.m14205f(request, "request");
            C3112t m15959e = request.m15959e();
            ArrayList arrayList = new ArrayList(m15959e.size() + 4);
            arrayList.add(new C2390a(C2390a.f11547g, request.m15961g()));
            arrayList.add(new C2390a(C2390a.f11548h, C1355i.f6072a.m7515c(request.m15963i())));
            String m15958d = request.m15958d("Host");
            if (m15958d != null) {
                arrayList.add(new C2390a(C2390a.f11550j, m15958d));
            }
            arrayList.add(new C2390a(C2390a.f11549i, request.m15963i().m15839p()));
            int size = m15959e.size();
            for (int i6 = 0; i6 < size; i6++) {
                String m15806b = m15959e.m15806b(i6);
                Locale US = Locale.US;
                C2706h.m14204e(US, "US");
                String lowerCase = m15806b.toLowerCase(US);
                C2706h.m14204e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!C2392c.f11560h.contains(lowerCase) || (C2706h.m14200a(lowerCase, "te") && C2706h.m14200a(m15959e.m15808d(i6), "trailers"))) {
                    arrayList.add(new C2390a(lowerCase, m15959e.m15808d(i6)));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C3075a0.a m12971b(C3112t headerBlock, Protocol protocol) {
            C2706h.m14205f(headerBlock, "headerBlock");
            C2706h.m14205f(protocol, "protocol");
            C3112t.a aVar = new C3112t.a();
            int size = headerBlock.size();
            C1357k c1357k = null;
            for (int i6 = 0; i6 < size; i6++) {
                String m15806b = headerBlock.m15806b(i6);
                String m15808d = headerBlock.m15808d(i6);
                if (C2706h.m14200a(m15806b, ":status")) {
                    c1357k = C1357k.f6075d.m7522a("HTTP/1.1 " + m15808d);
                } else if (!C2392c.f11561i.contains(m15806b)) {
                    aVar.m15812c(m15806b, m15808d);
                }
            }
            if (c1357k != null) {
                return new C3075a0.a().m15408p(protocol).m15399g(c1357k.f6077b).m15405m(c1357k.f6078c).m15403k(aVar.m15813d());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public C2392c(C3116x client, RealConnection connection, C1353g chain, C3098b http2Connection) {
        C2706h.m14205f(client, "client");
        C2706h.m14205f(connection, "connection");
        C2706h.m14205f(chain, "chain");
        C2706h.m14205f(http2Connection, "http2Connection");
        this.f11562a = connection;
        this.f11563b = chain;
        this.f11564c = http2Connection;
        List<Protocol> m15919w = client.m15919w();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f11566e = m15919w.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: a */
    public void mo7479a() {
        C2393d c2393d = this.f11565d;
        C2706h.m14202c(c2393d);
        c2393d.m12990n().close();
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: b */
    public void mo7480b(C3117y request) {
        C2706h.m14205f(request, "request");
        if (this.f11565d != null) {
            return;
        }
        this.f11565d = this.f11564c.m15637Y(f11559g.m12970a(request), request.m15955a() != null);
        if (this.f11567f) {
            C2393d c2393d = this.f11565d;
            C2706h.m14202c(c2393d);
            c2393d.m12982f(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        C2393d c2393d2 = this.f11565d;
        C2706h.m14202c(c2393d2);
        C2578x m12998v = c2393d2.m12998v();
        long m7506h = this.f11563b.m7506h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m12998v.mo13711g(m7506h, timeUnit);
        C2393d c2393d3 = this.f11565d;
        C2706h.m14202c(c2393d3);
        c2393d3.m12977E().mo13711g(this.f11563b.m7508j(), timeUnit);
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: c */
    public void mo7481c() {
        this.f11564c.flush();
    }

    @Override // p013b5.InterfaceC1350d
    public void cancel() {
        this.f11567f = true;
        C2393d c2393d = this.f11565d;
        if (c2393d != null) {
            c2393d.m12982f(ErrorCode.CANCEL);
        }
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: d */
    public long mo7482d(C3075a0 response) {
        C2706h.m14205f(response, "response");
        if (C1351e.m7488b(response)) {
            return C3479d.m17170u(response);
        }
        return 0L;
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: e */
    public InterfaceC2577w mo7483e(C3075a0 response) {
        C2706h.m14205f(response, "response");
        C2393d c2393d = this.f11565d;
        C2706h.m14202c(c2393d);
        return c2393d.m12992p();
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: f */
    public InterfaceC2575u mo7484f(C3117y request, long j6) {
        C2706h.m14205f(request, "request");
        C2393d c2393d = this.f11565d;
        C2706h.m14202c(c2393d);
        return c2393d.m12990n();
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: g */
    public C3075a0.a mo7485g(boolean z5) {
        C2393d c2393d = this.f11565d;
        if (c2393d == null) {
            throw new IOException("stream wasn't created");
        }
        C3075a0.a m12971b = f11559g.m12971b(c2393d.m12975C(), this.f11566e);
        if (z5 && m12971b.m15400h() == 100) {
            return null;
        }
        return m12971b;
    }

    @Override // p013b5.InterfaceC1350d
    /* renamed from: h */
    public RealConnection mo7486h() {
        return this.f11562a;
    }
}
