package okhttp3.internal.connection;

import kotlin.jvm.internal.C2706h;
import okhttp3.C3075a0;
import okhttp3.InterfaceC3114v;
import p013b5.C1353g;

/* renamed from: okhttp3.internal.connection.a */
/* loaded from: classes.dex */
public final class C3088a implements InterfaceC3114v {

    /* renamed from: a */
    public static final C3088a f13465a = new C3088a();

    private C3088a() {
    }

    @Override // okhttp3.InterfaceC3114v
    /* renamed from: a */
    public C3075a0 mo7474a(InterfaceC3114v.a chain) {
        C2706h.m14205f(chain, "chain");
        C1353g c1353g = (C1353g) chain;
        return C1353g.m7499d(c1353g, 0, c1353g.m7503e().m15539s(c1353g), null, 0, 0, 0, 61, null).mo7500a(c1353g.m7507i());
    }
}
