package p013b5;

import java.util.List;
import kotlin.collections.C2662m;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import okhttp3.AbstractC3077b0;
import okhttp3.AbstractC3118z;
import okhttp3.C3075a0;
import okhttp3.C3106n;
import okhttp3.C3115w;
import okhttp3.C3117y;
import okhttp3.InterfaceC3107o;
import okhttp3.InterfaceC3114v;
import p063i5.C2563i;
import p063i5.C2566l;
import p160x4.C3479d;

/* renamed from: b5.a */
/* loaded from: classes.dex */
public final class C1347a implements InterfaceC3114v {

    /* renamed from: a */
    private final InterfaceC3107o f6052a;

    public C1347a(InterfaceC3107o cookieJar) {
        C2706h.m14205f(cookieJar, "cookieJar");
        this.f6052a = cookieJar;
    }

    /* renamed from: b */
    private final String m7473b(List<C3106n> list) {
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                C2662m.m14100o();
            }
            C3106n c3106n = (C3106n) obj;
            if (i6 > 0) {
                sb.append("; ");
            }
            sb.append(c3106n.m15754e());
            sb.append('=');
            sb.append(c3106n.m15756g());
            i6 = i7;
        }
        String sb2 = sb.toString();
        C2706h.m14204e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // okhttp3.InterfaceC3114v
    /* renamed from: a */
    public C3075a0 mo7474a(InterfaceC3114v.a chain) {
        boolean m14436q;
        AbstractC3077b0 m15383c;
        C2706h.m14205f(chain, "chain");
        C3117y mo7501b = chain.mo7501b();
        C3117y.a m15962h = mo7501b.m15962h();
        AbstractC3118z m15955a = mo7501b.m15955a();
        if (m15955a != null) {
            C3115w mo15975b = m15955a.mo15975b();
            if (mo15975b != null) {
                m15962h.m15966c("Content-Type", mo15975b.toString());
            }
            long mo15974a = m15955a.mo15974a();
            if (mo15974a != -1) {
                m15962h.m15966c("Content-Length", String.valueOf(mo15974a));
                m15962h.m15970g("Transfer-Encoding");
            } else {
                m15962h.m15966c("Transfer-Encoding", "chunked");
                m15962h.m15970g("Content-Length");
            }
        }
        boolean z5 = false;
        if (mo7501b.m15958d("Host") == null) {
            m15962h.m15966c("Host", C3479d.m17141Q(mo7501b.m15963i(), false, 1, null));
        }
        if (mo7501b.m15958d("Connection") == null) {
            m15962h.m15966c("Connection", "Keep-Alive");
        }
        if (mo7501b.m15958d("Accept-Encoding") == null && mo7501b.m15958d("Range") == null) {
            m15962h.m15966c("Accept-Encoding", "gzip");
            z5 = true;
        }
        List<C3106n> mo15765a = this.f6052a.mo15765a(mo7501b.m15963i());
        if (!mo15765a.isEmpty()) {
            m15962h.m15966c("Cookie", m7473b(mo15765a));
        }
        if (mo7501b.m15958d("User-Agent") == null) {
            m15962h.m15966c("User-Agent", "okhttp/4.12.0");
        }
        C3075a0 mo7500a = chain.mo7500a(m15962h.m15965b());
        C1351e.m7492f(this.f6052a, mo7501b.m15963i(), mo7500a.m15391u());
        C3075a0.a m15410r = mo7500a.m15377D().m15410r(mo7501b);
        if (z5) {
            m14436q = C2749s.m14436q("gzip", C3075a0.m15375s(mo7500a, "Content-Encoding", null, 2, null), true);
            if (m14436q && C1351e.m7488b(mo7500a) && (m15383c = mo7500a.m15383c()) != null) {
                C2563i c2563i = new C2563i(m15383c.mo7512j());
                m15410r.m15403k(mo7500a.m15391u().m15807c().m15815f("Content-Encoding").m15815f("Content-Length").m15813d());
                m15410r.m15396b(new C1354h(C3075a0.m15375s(mo7500a, "Content-Type", null, 2, null), -1L, C2566l.m13722b(c2563i)));
            }
        }
        return m15410r.m15397c();
    }
}
