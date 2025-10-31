package okhttp3;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2734d;
import p063i5.C2557c;
import p063i5.InterfaceC2559e;
import p083l4.C2941a;
import p160x4.C3479d;

/* renamed from: okhttp3.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC3077b0 implements Closeable {

    /* renamed from: c */
    public static final a f13290c = new a(null);

    /* renamed from: okhttp3.b0$a */
    public static final class a {

        /* renamed from: okhttp3.b0$a$a, reason: collision with other inner class name */
        public static final class C3538a extends AbstractC3077b0 {

            /* renamed from: f */
            final /* synthetic */ C3115w f13291f;

            /* renamed from: g */
            final /* synthetic */ long f13292g;

            /* renamed from: h */
            final /* synthetic */ InterfaceC2559e f13293h;

            C3538a(C3115w c3115w, long j6, InterfaceC2559e interfaceC2559e) {
                this.f13291f = c3115w;
                this.f13292g = j6;
                this.f13293h = interfaceC2559e;
            }

            @Override // okhttp3.AbstractC3077b0
            /* renamed from: g */
            public long mo7510g() {
                return this.f13292g;
            }

            @Override // okhttp3.AbstractC3077b0
            /* renamed from: h */
            public C3115w mo7511h() {
                return this.f13291f;
            }

            @Override // okhttp3.AbstractC3077b0
            /* renamed from: j */
            public InterfaceC2559e mo7512j() {
                return this.f13293h;
            }
        }

        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ AbstractC3077b0 m15416c(a aVar, byte[] bArr, C3115w c3115w, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                c3115w = null;
            }
            return aVar.m15418b(bArr, c3115w);
        }

        /* renamed from: a */
        public final AbstractC3077b0 m15417a(InterfaceC2559e interfaceC2559e, C3115w c3115w, long j6) {
            C2706h.m14205f(interfaceC2559e, "<this>");
            return new C3538a(c3115w, j6, interfaceC2559e);
        }

        /* renamed from: b */
        public final AbstractC3077b0 m15418b(byte[] bArr, C3115w c3115w) {
            C2706h.m14205f(bArr, "<this>");
            return m15417a(new C2557c().write(bArr), c3115w, bArr.length);
        }
    }

    /* renamed from: f */
    private final Charset m15413f() {
        Charset m15888c;
        C3115w mo7511h = mo7511h();
        return (mo7511h == null || (m15888c = mo7511h.m15888c(C2734d.f12502b)) == null) ? C2734d.f12502b : m15888c;
    }

    /* renamed from: c */
    public final InputStream m15414c() {
        return mo7512j().mo13657B();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3479d.m17161l(mo7512j());
    }

    /* renamed from: g */
    public abstract long mo7510g();

    /* renamed from: h */
    public abstract C3115w mo7511h();

    /* renamed from: j */
    public abstract InterfaceC2559e mo7512j();

    /* renamed from: l */
    public final String m15415l() {
        InterfaceC2559e mo7512j = mo7512j();
        try {
            String mo13656A = mo7512j.mo13656A(C3479d.m17132H(mo7512j, m15413f()));
            C2941a.m15101a(mo7512j, null);
            return mo13656A;
        } finally {
        }
    }
}
