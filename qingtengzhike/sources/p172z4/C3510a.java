package p172z4;

import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.AbstractC3077b0;
import okhttp3.AbstractC3111s;
import okhttp3.C3075a0;
import okhttp3.C3078c;
import okhttp3.C3112t;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3114v;
import okhttp3.Protocol;
import okhttp3.internal.connection.C3092e;
import p160x4.C3479d;
import p172z4.C3511b;

/* renamed from: z4.a */
/* loaded from: classes.dex */
public final class C3510a implements InterfaceC3114v {

    /* renamed from: a */
    public static final a f14581a = new a(null);

    /* renamed from: z4.a$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final C3112t m17377c(C3112t c3112t, C3112t c3112t2) {
            boolean m14436q;
            C3112t.a aVar = new C3112t.a();
            int size = c3112t.size();
            for (int i6 = 0; i6 < size; i6++) {
                String m15806b = c3112t.m15806b(i6);
                String m15808d = c3112t.m15808d(i6);
                m14436q = C2749s.m14436q("Warning", m15806b, true);
                if ((!m14436q || !C2749s.m14431C(m15808d, "1", false, 2, null)) && (m17378d(m15806b) || !m17379e(m15806b) || c3112t2.m15805a(m15806b) == null)) {
                    aVar.m15812c(m15806b, m15808d);
                }
            }
            int size2 = c3112t2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String m15806b2 = c3112t2.m15806b(i7);
                if (!m17378d(m15806b2) && m17379e(m15806b2)) {
                    aVar.m15812c(m15806b2, c3112t2.m15808d(i7));
                }
            }
            return aVar.m15813d();
        }

        /* renamed from: d */
        private final boolean m17378d(String str) {
            boolean m14436q;
            boolean m14436q2;
            boolean m14436q3;
            m14436q = C2749s.m14436q("Content-Length", str, true);
            if (m14436q) {
                return true;
            }
            m14436q2 = C2749s.m14436q("Content-Encoding", str, true);
            if (m14436q2) {
                return true;
            }
            m14436q3 = C2749s.m14436q("Content-Type", str, true);
            return m14436q3;
        }

        /* renamed from: e */
        private final boolean m17379e(String str) {
            boolean m14436q;
            boolean m14436q2;
            boolean m14436q3;
            boolean m14436q4;
            boolean m14436q5;
            boolean m14436q6;
            boolean m14436q7;
            boolean m14436q8;
            m14436q = C2749s.m14436q("Connection", str, true);
            if (!m14436q) {
                m14436q2 = C2749s.m14436q("Keep-Alive", str, true);
                if (!m14436q2) {
                    m14436q3 = C2749s.m14436q("Proxy-Authenticate", str, true);
                    if (!m14436q3) {
                        m14436q4 = C2749s.m14436q("Proxy-Authorization", str, true);
                        if (!m14436q4) {
                            m14436q5 = C2749s.m14436q("TE", str, true);
                            if (!m14436q5) {
                                m14436q6 = C2749s.m14436q("Trailers", str, true);
                                if (!m14436q6) {
                                    m14436q7 = C2749s.m14436q("Transfer-Encoding", str, true);
                                    if (!m14436q7) {
                                        m14436q8 = C2749s.m14436q("Upgrade", str, true);
                                        if (!m14436q8) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final C3075a0 m17380f(C3075a0 c3075a0) {
            return (c3075a0 != null ? c3075a0.m15383c() : null) != null ? c3075a0.m15377D().m15396b(null).m15397c() : c3075a0;
        }
    }

    public C3510a(C3078c c3078c) {
    }

    @Override // okhttp3.InterfaceC3114v
    /* renamed from: a */
    public C3075a0 mo7474a(InterfaceC3114v.a chain) {
        AbstractC3111s abstractC3111s;
        C2706h.m14205f(chain, "chain");
        InterfaceC3081e call = chain.call();
        C3511b m17389b = new C3511b.b(System.currentTimeMillis(), chain.mo7501b(), null).m17389b();
        C3117y m17382b = m17389b.m17382b();
        C3075a0 m17381a = m17389b.m17381a();
        C3092e c3092e = call instanceof C3092e ? (C3092e) call : null;
        if (c3092e == null || (abstractC3111s = c3092e.m15534n()) == null) {
            abstractC3111s = AbstractC3111s.f13712b;
        }
        if (m17382b == null && m17381a == null) {
            C3075a0 m15397c = new C3075a0.a().m15410r(chain.mo7501b()).m15408p(Protocol.HTTP_1_1).m15399g(504).m15405m("Unsatisfiable Request (only-if-cached)").m15396b(C3479d.f14475c).m15411s(-1L).m15409q(System.currentTimeMillis()).m15397c();
            abstractC3111s.m15803z(call, m15397c);
            return m15397c;
        }
        if (m17382b == null) {
            C2706h.m14202c(m17381a);
            C3075a0 m15397c2 = m17381a.m15377D().m15398d(f14581a.m17380f(m17381a)).m15397c();
            abstractC3111s.m15779b(call, m15397c2);
            return m15397c2;
        }
        if (m17381a != null) {
            abstractC3111s.m15778a(call, m17381a);
        }
        C3075a0 mo7500a = chain.mo7500a(m17382b);
        if (m17381a != null) {
            boolean z5 = false;
            if (mo7500a != null && mo7500a.m15387j() == 304) {
                z5 = true;
            }
            if (z5) {
                C3075a0.a m15377D = m17381a.m15377D();
                a aVar = f14581a;
                m15377D.m15403k(aVar.m17377c(m17381a.m15391u(), mo7500a.m15391u())).m15411s(mo7500a.m15382I()).m15409q(mo7500a.m15380G()).m15398d(aVar.m17380f(m17381a)).m15406n(aVar.m17380f(mo7500a)).m15397c();
                AbstractC3077b0 m15383c = mo7500a.m15383c();
                C2706h.m14202c(m15383c);
                m15383c.close();
                C2706h.m14202c(null);
                throw null;
            }
            AbstractC3077b0 m15383c2 = m17381a.m15383c();
            if (m15383c2 != null) {
                C3479d.m17161l(m15383c2);
            }
        }
        C2706h.m14202c(mo7500a);
        C3075a0.a m15377D2 = mo7500a.m15377D();
        a aVar2 = f14581a;
        return m15377D2.m15398d(aVar2.m17380f(m17381a)).m15406n(aVar2.m17380f(mo7500a)).m15397c();
    }
}
