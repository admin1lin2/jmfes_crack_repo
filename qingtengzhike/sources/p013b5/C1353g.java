package p013b5;

import java.util.List;
import kotlin.jvm.internal.C2706h;
import okhttp3.C3075a0;
import okhttp3.C3117y;
import okhttp3.InterfaceC3081e;
import okhttp3.InterfaceC3114v;
import okhttp3.internal.connection.C3090c;
import okhttp3.internal.connection.C3092e;

/* renamed from: b5.g */
/* loaded from: classes.dex */
public final class C1353g implements InterfaceC3114v.a {

    /* renamed from: a */
    private final C3092e f6060a;

    /* renamed from: b */
    private final List<InterfaceC3114v> f6061b;

    /* renamed from: c */
    private final int f6062c;

    /* renamed from: d */
    private final C3090c f6063d;

    /* renamed from: e */
    private final C3117y f6064e;

    /* renamed from: f */
    private final int f6065f;

    /* renamed from: g */
    private final int f6066g;

    /* renamed from: h */
    private final int f6067h;

    /* renamed from: i */
    private int f6068i;

    /* JADX WARN: Multi-variable type inference failed */
    public C1353g(C3092e call, List<? extends InterfaceC3114v> interceptors, int i6, C3090c c3090c, C3117y request, int i7, int i8, int i9) {
        C2706h.m14205f(call, "call");
        C2706h.m14205f(interceptors, "interceptors");
        C2706h.m14205f(request, "request");
        this.f6060a = call;
        this.f6061b = interceptors;
        this.f6062c = i6;
        this.f6063d = c3090c;
        this.f6064e = request;
        this.f6065f = i7;
        this.f6066g = i8;
        this.f6067h = i9;
    }

    /* renamed from: d */
    public static /* synthetic */ C1353g m7499d(C1353g c1353g, int i6, C3090c c3090c, C3117y c3117y, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = c1353g.f6062c;
        }
        if ((i10 & 2) != 0) {
            c3090c = c1353g.f6063d;
        }
        C3090c c3090c2 = c3090c;
        if ((i10 & 4) != 0) {
            c3117y = c1353g.f6064e;
        }
        C3117y c3117y2 = c3117y;
        if ((i10 & 8) != 0) {
            i7 = c1353g.f6065f;
        }
        int i11 = i7;
        if ((i10 & 16) != 0) {
            i8 = c1353g.f6066g;
        }
        int i12 = i8;
        if ((i10 & 32) != 0) {
            i9 = c1353g.f6067h;
        }
        return c1353g.m7502c(i6, c3090c2, c3117y2, i11, i12, i9);
    }

    @Override // okhttp3.InterfaceC3114v.a
    /* renamed from: a */
    public C3075a0 mo7500a(C3117y request) {
        C2706h.m14205f(request, "request");
        if (!(this.f6062c < this.f6061b.size())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f6068i++;
        C3090c c3090c = this.f6063d;
        if (c3090c != null) {
            if (!c3090c.m15498j().m15517g(request.m15963i())) {
                throw new IllegalStateException(("network interceptor " + this.f6061b.get(this.f6062c - 1) + " must retain the same host and port").toString());
            }
            if (!(this.f6068i == 1)) {
                throw new IllegalStateException(("network interceptor " + this.f6061b.get(this.f6062c - 1) + " must call proceed() exactly once").toString());
            }
        }
        C1353g m7499d = m7499d(this, this.f6062c + 1, null, request, 0, 0, 0, 58, null);
        InterfaceC3114v interfaceC3114v = this.f6061b.get(this.f6062c);
        C3075a0 mo7474a = interfaceC3114v.mo7474a(m7499d);
        if (mo7474a == null) {
            throw new NullPointerException("interceptor " + interfaceC3114v + " returned null");
        }
        if (this.f6063d != null) {
            if (!(this.f6062c + 1 >= this.f6061b.size() || m7499d.f6068i == 1)) {
                throw new IllegalStateException(("network interceptor " + interfaceC3114v + " must call proceed() exactly once").toString());
            }
        }
        if (mo7474a.m15383c() != null) {
            return mo7474a;
        }
        throw new IllegalStateException(("interceptor " + interfaceC3114v + " returned a response with no body").toString());
    }

    @Override // okhttp3.InterfaceC3114v.a
    /* renamed from: b */
    public C3117y mo7501b() {
        return this.f6064e;
    }

    /* renamed from: c */
    public final C1353g m7502c(int i6, C3090c c3090c, C3117y request, int i7, int i8, int i9) {
        C2706h.m14205f(request, "request");
        return new C1353g(this.f6060a, this.f6061b, i6, c3090c, request, i7, i8, i9);
    }

    @Override // okhttp3.InterfaceC3114v.a
    public InterfaceC3081e call() {
        return this.f6060a;
    }

    /* renamed from: e */
    public final C3092e m7503e() {
        return this.f6060a;
    }

    /* renamed from: f */
    public final int m7504f() {
        return this.f6065f;
    }

    /* renamed from: g */
    public final C3090c m7505g() {
        return this.f6063d;
    }

    /* renamed from: h */
    public final int m7506h() {
        return this.f6066g;
    }

    /* renamed from: i */
    public final C3117y m7507i() {
        return this.f6064e;
    }

    /* renamed from: j */
    public final int m7508j() {
        return this.f6067h;
    }

    /* renamed from: k */
    public int m7509k() {
        return this.f6066g;
    }
}
