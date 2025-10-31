package okhttp3;

import java.nio.charset.Charset;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2734d;
import p063i5.InterfaceC2558d;
import p160x4.C3479d;

/* renamed from: okhttp3.z */
/* loaded from: classes.dex */
public abstract class AbstractC3118z {

    /* renamed from: a */
    public static final a f13816a = new a(null);

    /* renamed from: okhttp3.z$a */
    public static final class a {

        /* renamed from: okhttp3.z$a$a, reason: collision with other inner class name */
        public static final class C3543a extends AbstractC3118z {

            /* renamed from: b */
            final /* synthetic */ C3115w f13817b;

            /* renamed from: c */
            final /* synthetic */ int f13818c;

            /* renamed from: d */
            final /* synthetic */ byte[] f13819d;

            /* renamed from: e */
            final /* synthetic */ int f13820e;

            C3543a(C3115w c3115w, int i6, byte[] bArr, int i7) {
                this.f13817b = c3115w;
                this.f13818c = i6;
                this.f13819d = bArr;
                this.f13820e = i7;
            }

            @Override // okhttp3.AbstractC3118z
            /* renamed from: a */
            public long mo15974a() {
                return this.f13818c;
            }

            @Override // okhttp3.AbstractC3118z
            /* renamed from: b */
            public C3115w mo15975b() {
                return this.f13817b;
            }

            @Override // okhttp3.AbstractC3118z
            /* renamed from: f */
            public void mo15978f(InterfaceC2558d sink) {
                C2706h.m14205f(sink, "sink");
                sink.write(this.f13819d, this.f13820e, this.f13818c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ AbstractC3118z m15979c(a aVar, byte[] bArr, C3115w c3115w, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                c3115w = null;
            }
            if ((i8 & 2) != 0) {
                i6 = 0;
            }
            if ((i8 & 4) != 0) {
                i7 = bArr.length;
            }
            return aVar.m15981b(bArr, c3115w, i6, i7);
        }

        /* renamed from: a */
        public final AbstractC3118z m15980a(String str, C3115w c3115w) {
            C2706h.m14205f(str, "<this>");
            Charset charset = C2734d.f12502b;
            if (c3115w != null) {
                Charset m15886d = C3115w.m15886d(c3115w, null, 1, null);
                if (m15886d == null) {
                    c3115w = C3115w.f13737e.m15891b(c3115w + "; charset=utf-8");
                } else {
                    charset = m15886d;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C2706h.m14204e(bytes, "this as java.lang.String).getBytes(charset)");
            return m15981b(bytes, c3115w, 0, bytes.length);
        }

        /* renamed from: b */
        public final AbstractC3118z m15981b(byte[] bArr, C3115w c3115w, int i6, int i7) {
            C2706h.m14205f(bArr, "<this>");
            C3479d.m17160k(bArr.length, i6, i7);
            return new C3543a(c3115w, i7, bArr, i6);
        }
    }

    /* renamed from: c */
    public static final AbstractC3118z m15973c(String str, C3115w c3115w) {
        return f13816a.m15980a(str, c3115w);
    }

    /* renamed from: a */
    public abstract long mo15974a();

    /* renamed from: b */
    public abstract C3115w mo15975b();

    /* renamed from: d */
    public boolean m15976d() {
        return false;
    }

    /* renamed from: e */
    public boolean m15977e() {
        return false;
    }

    /* renamed from: f */
    public abstract void mo15978f(InterfaceC2558d interfaceC2558d);
}
