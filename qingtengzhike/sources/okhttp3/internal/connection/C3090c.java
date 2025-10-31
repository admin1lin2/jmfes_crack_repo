package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.C2706h;
import okhttp3.AbstractC3077b0;
import okhttp3.AbstractC3111s;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3117y;
import p013b5.C1354h;
import p013b5.InterfaceC1350d;
import p063i5.AbstractC2560f;
import p063i5.AbstractC2561g;
import p063i5.C2557c;
import p063i5.C2566l;
import p063i5.InterfaceC2575u;
import p063i5.InterfaceC2577w;

/* renamed from: okhttp3.internal.connection.c */
/* loaded from: classes.dex */
public final class C3090c {

    /* renamed from: a */
    private final C3092e f13470a;

    /* renamed from: b */
    private final AbstractC3111s f13471b;

    /* renamed from: c */
    private final C3091d f13472c;

    /* renamed from: d */
    private final InterfaceC1350d f13473d;

    /* renamed from: e */
    private boolean f13474e;

    /* renamed from: f */
    private boolean f13475f;

    /* renamed from: g */
    private final RealConnection f13476g;

    /* renamed from: okhttp3.internal.connection.c$a */
    private final class a extends AbstractC2560f {

        /* renamed from: f */
        private final long f13477f;

        /* renamed from: g */
        private boolean f13478g;

        /* renamed from: h */
        private long f13479h;

        /* renamed from: i */
        private boolean f13480i;

        /* renamed from: j */
        final /* synthetic */ C3090c f13481j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3090c c3090c, InterfaceC2575u delegate, long j6) {
            super(delegate);
            C2706h.m14205f(delegate, "delegate");
            this.f13481j = c3090c;
            this.f13477f = j6;
        }

        /* renamed from: c */
        private final <E extends IOException> E m15509c(E e6) {
            if (this.f13478g) {
                return e6;
            }
            this.f13478g = true;
            return (E) this.f13481j.m15489a(this.f13479h, false, true, e6);
        }

        @Override // p063i5.AbstractC2560f, p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f13480i) {
                return;
            }
            this.f13480i = true;
            long j6 = this.f13477f;
            if (j6 != -1 && this.f13479h != j6) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m15509c(null);
            } catch (IOException e6) {
                throw m15509c(e6);
            }
        }

        @Override // p063i5.AbstractC2560f, p063i5.InterfaceC2575u, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e6) {
                throw m15509c(e6);
            }
        }

        @Override // p063i5.AbstractC2560f, p063i5.InterfaceC2575u
        /* renamed from: v */
        public void mo7624v(C2557c source, long j6) {
            C2706h.m14205f(source, "source");
            if (!(!this.f13480i)) {
                throw new IllegalStateException("closed".toString());
            }
            long j7 = this.f13477f;
            if (j7 == -1 || this.f13479h + j6 <= j7) {
                try {
                    super.mo7624v(source, j6);
                    this.f13479h += j6;
                    return;
                } catch (IOException e6) {
                    throw m15509c(e6);
                }
            }
            throw new ProtocolException("expected " + this.f13477f + " bytes but received " + (this.f13479h + j6));
        }
    }

    /* renamed from: okhttp3.internal.connection.c$b */
    public final class b extends AbstractC2561g {

        /* renamed from: f */
        private final long f13482f;

        /* renamed from: g */
        private long f13483g;

        /* renamed from: h */
        private boolean f13484h;

        /* renamed from: i */
        private boolean f13485i;

        /* renamed from: j */
        private boolean f13486j;

        /* renamed from: k */
        final /* synthetic */ C3090c f13487k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3090c c3090c, InterfaceC2577w delegate, long j6) {
            super(delegate);
            C2706h.m14205f(delegate, "delegate");
            this.f13487k = c3090c;
            this.f13482f = j6;
            this.f13484h = true;
            if (j6 == 0) {
                m15510f(null);
            }
        }

        @Override // p063i5.AbstractC2561g, p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f13486j) {
                return;
            }
            this.f13486j = true;
            try {
                super.close();
                m15510f(null);
            } catch (IOException e6) {
                throw m15510f(e6);
            }
        }

        /* renamed from: f */
        public final <E extends IOException> E m15510f(E e6) {
            if (this.f13485i) {
                return e6;
            }
            this.f13485i = true;
            if (e6 == null && this.f13484h) {
                this.f13484h = false;
                this.f13487k.m15497i().m15799v(this.f13487k.m15495g());
            }
            return (E) this.f13487k.m15489a(this.f13483g, true, false, e6);
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            if (!(!this.f13486j)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long mo7622k = m13704c().mo7622k(sink, j6);
                if (this.f13484h) {
                    this.f13484h = false;
                    this.f13487k.m15497i().m15799v(this.f13487k.m15495g());
                }
                if (mo7622k == -1) {
                    m15510f(null);
                    return -1L;
                }
                long j7 = this.f13483g + mo7622k;
                long j8 = this.f13482f;
                if (j8 != -1 && j7 > j8) {
                    throw new ProtocolException("expected " + this.f13482f + " bytes but received " + j7);
                }
                this.f13483g = j7;
                if (j7 == j8) {
                    m15510f(null);
                }
                return mo7622k;
            } catch (IOException e6) {
                throw m15510f(e6);
            }
        }
    }

    public C3090c(C3092e call, AbstractC3111s eventListener, C3091d finder, InterfaceC1350d codec) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(eventListener, "eventListener");
        C2706h.m14205f(finder, "finder");
        C2706h.m14205f(codec, "codec");
        this.f13470a = call;
        this.f13471b = eventListener;
        this.f13472c = finder;
        this.f13473d = codec;
        this.f13476g = codec.mo7486h();
    }

    /* renamed from: t */
    private final void m15488t(IOException iOException) {
        this.f13475f = true;
        this.f13472c.m15518h(iOException);
        this.f13473d.mo7486h().m15466G(this.f13470a, iOException);
    }

    /* renamed from: a */
    public final <E extends IOException> E m15489a(long j6, boolean z5, boolean z6, E e6) {
        if (e6 != null) {
            m15488t(e6);
        }
        if (z6) {
            AbstractC3111s abstractC3111s = this.f13471b;
            C3092e c3092e = this.f13470a;
            if (e6 != null) {
                abstractC3111s.m15795r(c3092e, e6);
            } else {
                abstractC3111s.m15793p(c3092e, j6);
            }
        }
        if (z5) {
            if (e6 != null) {
                this.f13471b.m15800w(this.f13470a, e6);
            } else {
                this.f13471b.m15798u(this.f13470a, j6);
            }
        }
        return (E) this.f13470a.m15541u(this, z6, z5, e6);
    }

    /* renamed from: b */
    public final void m15490b() {
        this.f13473d.cancel();
    }

    /* renamed from: c */
    public final InterfaceC2575u m15491c(C3117y request, boolean z5) {
        C2706h.m14205f(request, "request");
        this.f13474e = z5;
        AbstractC3118z m15955a = request.m15955a();
        C2706h.m14202c(m15955a);
        long mo15974a = m15955a.mo15974a();
        this.f13471b.m15794q(this.f13470a);
        return new a(this, this.f13473d.mo7484f(request, mo15974a), mo15974a);
    }

    /* renamed from: d */
    public final void m15492d() {
        this.f13473d.cancel();
        this.f13470a.m15541u(this, true, true, null);
    }

    /* renamed from: e */
    public final void m15493e() {
        try {
            this.f13473d.mo7479a();
        } catch (IOException e6) {
            this.f13471b.m15795r(this.f13470a, e6);
            m15488t(e6);
            throw e6;
        }
    }

    /* renamed from: f */
    public final void m15494f() {
        try {
            this.f13473d.mo7481c();
        } catch (IOException e6) {
            this.f13471b.m15795r(this.f13470a, e6);
            m15488t(e6);
            throw e6;
        }
    }

    /* renamed from: g */
    public final C3092e m15495g() {
        return this.f13470a;
    }

    /* renamed from: h */
    public final RealConnection m15496h() {
        return this.f13476g;
    }

    /* renamed from: i */
    public final AbstractC3111s m15497i() {
        return this.f13471b;
    }

    /* renamed from: j */
    public final C3091d m15498j() {
        return this.f13472c;
    }

    /* renamed from: k */
    public final boolean m15499k() {
        return this.f13475f;
    }

    /* renamed from: l */
    public final boolean m15500l() {
        return !C2706h.m14200a(this.f13472c.m15515d().m15374l().m15831h(), this.f13476g.m15484z().m15419a().m15374l().m15831h());
    }

    /* renamed from: m */
    public final boolean m15501m() {
        return this.f13474e;
    }

    /* renamed from: n */
    public final void m15502n() {
        this.f13473d.mo7486h().m15483y();
    }

    /* renamed from: o */
    public final void m15503o() {
        this.f13470a.m15541u(this, true, false, null);
    }

    /* renamed from: p */
    public final AbstractC3077b0 m15504p(C3075a0 response) {
        C2706h.m14205f(response, "response");
        try {
            String m15375s = C3075a0.m15375s(response, "Content-Type", null, 2, null);
            long mo7482d = this.f13473d.mo7482d(response);
            return new C1354h(m15375s, mo7482d, C2566l.m13722b(new b(this, this.f13473d.mo7483e(response), mo7482d)));
        } catch (IOException e6) {
            this.f13471b.m15800w(this.f13470a, e6);
            m15488t(e6);
            throw e6;
        }
    }

    /* renamed from: q */
    public final C3075a0.a m15505q(boolean z5) {
        try {
            C3075a0.a mo7485g = this.f13473d.mo7485g(z5);
            if (mo7485g != null) {
                mo7485g.m15404l(this);
            }
            return mo7485g;
        } catch (IOException e6) {
            this.f13471b.m15800w(this.f13470a, e6);
            m15488t(e6);
            throw e6;
        }
    }

    /* renamed from: r */
    public final void m15506r(C3075a0 response) {
        C2706h.m14205f(response, "response");
        this.f13471b.m15801x(this.f13470a, response);
    }

    /* renamed from: s */
    public final void m15507s() {
        this.f13471b.m15802y(this.f13470a);
    }

    /* renamed from: u */
    public final void m15508u(C3117y request) {
        C2706h.m14205f(request, "request");
        try {
            this.f13471b.m15797t(this.f13470a);
            this.f13473d.mo7480b(request);
            this.f13471b.m15796s(this.f13470a, request);
        } catch (IOException e6) {
            this.f13471b.m15795r(this.f13470a, e6);
            m15488t(e6);
            throw e6;
        }
    }
}
