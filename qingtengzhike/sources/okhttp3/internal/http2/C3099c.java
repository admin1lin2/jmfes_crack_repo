package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import okhttp3.internal.http2.C3097a;
import okio.ByteString;
import p028d5.C2390a;
import p028d5.C2391b;
import p028d5.C2396g;
import p063i5.C2557c;
import p063i5.C2578x;
import p063i5.InterfaceC2559e;
import p063i5.InterfaceC2577w;
import p124r4.C3303a;
import p124r4.C3305c;
import p124r4.C3308f;
import p160x4.C3479d;

/* renamed from: okhttp3.internal.http2.c */
/* loaded from: classes.dex */
public final class C3099c implements Closeable {

    /* renamed from: i */
    public static final a f13639i = new a(null);

    /* renamed from: j */
    private static final Logger f13640j;

    /* renamed from: c */
    private final InterfaceC2559e f13641c;

    /* renamed from: f */
    private final boolean f13642f;

    /* renamed from: g */
    private final b f13643g;

    /* renamed from: h */
    private final C3097a.a f13644h;

    /* renamed from: okhttp3.internal.http2.c$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C2704f c2704f) {
            this();
        }

        /* renamed from: a */
        public final Logger m15700a() {
            return C3099c.f13640j;
        }

        /* renamed from: b */
        public final int m15701b(int i6, int i7, int i8) {
            if ((i7 & 8) != 0) {
                i6--;
            }
            if (i8 <= i6) {
                return i6 - i8;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i8 + " > remaining length " + i6);
        }
    }

    /* renamed from: okhttp3.internal.http2.c$b */
    public static final class b implements InterfaceC2577w {

        /* renamed from: c */
        private final InterfaceC2559e f13645c;

        /* renamed from: f */
        private int f13646f;

        /* renamed from: g */
        private int f13647g;

        /* renamed from: h */
        private int f13648h;

        /* renamed from: i */
        private int f13649i;

        /* renamed from: j */
        private int f13650j;

        public b(InterfaceC2559e source) {
            C2706h.m14205f(source, "source");
            this.f13645c = source;
        }

        /* renamed from: f */
        private final void m15702f() {
            int i6 = this.f13648h;
            int m17133I = C3479d.m17133I(this.f13645c);
            this.f13649i = m17133I;
            this.f13646f = m17133I;
            int m17153d = C3479d.m17153d(this.f13645c.readByte(), 255);
            this.f13647g = C3479d.m17153d(this.f13645c.readByte(), 255);
            a aVar = C3099c.f13639i;
            if (aVar.m15700a().isLoggable(Level.FINE)) {
                aVar.m15700a().fine(C2391b.f11554a.m12967c(true, this.f13648h, this.f13646f, m17153d, this.f13647g));
            }
            int readInt = this.f13645c.readInt() & Integer.MAX_VALUE;
            this.f13648h = readInt;
            if (m17153d == 9) {
                if (readInt != i6) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(m17153d + " != TYPE_CONTINUATION");
            }
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: b */
        public C2578x mo7618b() {
            return this.f13645c.mo7618b();
        }

        /* renamed from: c */
        public final int m15703c() {
            return this.f13649i;
        }

        @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* renamed from: g */
        public final void m15704g(int i6) {
            this.f13647g = i6;
        }

        /* renamed from: h */
        public final void m15705h(int i6) {
            this.f13649i = i6;
        }

        /* renamed from: j */
        public final void m15706j(int i6) {
            this.f13646f = i6;
        }

        @Override // p063i5.InterfaceC2577w
        /* renamed from: k */
        public long mo7622k(C2557c sink, long j6) {
            C2706h.m14205f(sink, "sink");
            while (true) {
                int i6 = this.f13649i;
                if (i6 != 0) {
                    long mo7622k = this.f13645c.mo7622k(sink, Math.min(j6, i6));
                    if (mo7622k == -1) {
                        return -1L;
                    }
                    this.f13649i -= (int) mo7622k;
                    return mo7622k;
                }
                this.f13645c.skip(this.f13650j);
                this.f13650j = 0;
                if ((this.f13647g & 4) != 0) {
                    return -1L;
                }
                m15702f();
            }
        }

        /* renamed from: l */
        public final void m15707l(int i6) {
            this.f13650j = i6;
        }

        /* renamed from: p */
        public final void m15708p(int i6) {
            this.f13648h = i6;
        }
    }

    /* renamed from: okhttp3.internal.http2.c$c */
    public interface c {
        /* renamed from: a */
        void mo15674a();

        /* renamed from: b */
        void mo15675b(boolean z5, int i6, InterfaceC2559e interfaceC2559e, int i7);

        /* renamed from: c */
        void mo15676c(boolean z5, int i6, int i7);

        /* renamed from: d */
        void mo15677d(int i6, int i7, int i8, boolean z5);

        /* renamed from: e */
        void mo15678e(int i6, ErrorCode errorCode);

        /* renamed from: f */
        void mo15679f(boolean z5, int i6, int i7, List<C2390a> list);

        /* renamed from: g */
        void mo15680g(int i6, long j6);

        /* renamed from: h */
        void mo15681h(int i6, int i7, List<C2390a> list);

        /* renamed from: i */
        void mo15682i(int i6, ErrorCode errorCode, ByteString byteString);

        /* renamed from: j */
        void mo15683j(boolean z5, C2396g c2396g);
    }

    static {
        Logger logger = Logger.getLogger(C2391b.class.getName());
        C2706h.m14204e(logger, "getLogger(Http2::class.java.name)");
        f13640j = logger;
    }

    public C3099c(InterfaceC2559e source, boolean z5) {
        C2706h.m14205f(source, "source");
        this.f13641c = source;
        this.f13642f = z5;
        b bVar = new b(source);
        this.f13643g = bVar;
        this.f13644h = new C3097a.a(bVar, 4096, 0, 4, null);
    }

    /* renamed from: C */
    private final void m15686C(c cVar, int i6, int i7, int i8) {
        if (i6 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i6 + " != 4");
        }
        if (i8 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int readInt = this.f13641c.readInt();
        ErrorCode m15573a = ErrorCode.Companion.m15573a(readInt);
        if (m15573a != null) {
            cVar.mo15678e(i8, m15573a);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + readInt);
    }

    /* renamed from: D */
    private final void m15687D(c cVar, int i6, int i7, int i8) {
        C3305c m16650i;
        C3303a m16649h;
        int readInt;
        if (i8 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i7 & 1) != 0) {
            if (i6 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.mo15674a();
            return;
        }
        if (i6 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i6);
        }
        C2396g c2396g = new C2396g();
        m16650i = C3308f.m16650i(0, i6);
        m16649h = C3308f.m16649h(m16650i, 6);
        int m16624a = m16649h.m16624a();
        int m16625b = m16649h.m16625b();
        int m16626c = m16649h.m16626c();
        if ((m16626c > 0 && m16624a <= m16625b) || (m16626c < 0 && m16625b <= m16624a)) {
            while (true) {
                int m17154e = C3479d.m17154e(this.f13641c.readShort(), 65535);
                readInt = this.f13641c.readInt();
                if (m17154e != 2) {
                    if (m17154e == 3) {
                        m17154e = 4;
                    } else if (m17154e != 4) {
                        if (m17154e == 5 && (readInt < 16384 || readInt > 16777215)) {
                            break;
                        }
                    } else {
                        if (readInt < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        m17154e = 7;
                    }
                } else if (readInt != 0 && readInt != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                c2396g.m13033h(m17154e, readInt);
                if (m16624a == m16625b) {
                    break;
                } else {
                    m16624a += m16626c;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + readInt);
        }
        cVar.mo15683j(false, c2396g);
    }

    /* renamed from: E */
    private final void m15688E(c cVar, int i6, int i7, int i8) {
        if (i6 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i6);
        }
        long m17155f = C3479d.m17155f(this.f13641c.readInt(), 2147483647L);
        if (m17155f == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.mo15680g(i8, m17155f);
    }

    /* renamed from: h */
    private final void m15690h(c cVar, int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z5 = (i7 & 1) != 0;
        if ((i7 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int m17153d = (i7 & 8) != 0 ? C3479d.m17153d(this.f13641c.readByte(), 255) : 0;
        cVar.mo15675b(z5, i8, this.f13641c, f13639i.m15701b(i6, i7, m17153d));
        this.f13641c.skip(m17153d);
    }

    /* renamed from: j */
    private final void m15691j(c cVar, int i6, int i7, int i8) {
        if (i6 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i6);
        }
        if (i8 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int readInt = this.f13641c.readInt();
        int readInt2 = this.f13641c.readInt();
        int i9 = i6 - 8;
        ErrorCode m15573a = ErrorCode.Companion.m15573a(readInt2);
        if (m15573a == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
        }
        ByteString byteString = ByteString.EMPTY;
        if (i9 > 0) {
            byteString = this.f13641c.mo13684e(i9);
        }
        cVar.mo15682i(readInt, m15573a, byteString);
    }

    /* renamed from: l */
    private final List<C2390a> m15692l(int i6, int i7, int i8, int i9) {
        this.f13643g.m15705h(i6);
        b bVar = this.f13643g;
        bVar.m15706j(bVar.m15703c());
        this.f13643g.m15707l(i7);
        this.f13643g.m15704g(i8);
        this.f13643g.m15708p(i9);
        this.f13644h.m15593k();
        return this.f13644h.m15591e();
    }

    /* renamed from: p */
    private final void m15693p(c cVar, int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z5 = (i7 & 1) != 0;
        int m17153d = (i7 & 8) != 0 ? C3479d.m17153d(this.f13641c.readByte(), 255) : 0;
        if ((i7 & 32) != 0) {
            m15695s(cVar, i8);
            i6 -= 5;
        }
        cVar.mo15679f(z5, i8, -1, m15692l(f13639i.m15701b(i6, i7, m17153d), m17153d, i7, i8));
    }

    /* renamed from: q */
    private final void m15694q(c cVar, int i6, int i7, int i8) {
        if (i6 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i6);
        }
        if (i8 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.mo15676c((i7 & 1) != 0, this.f13641c.readInt(), this.f13641c.readInt());
    }

    /* renamed from: s */
    private final void m15695s(c cVar, int i6) {
        int readInt = this.f13641c.readInt();
        cVar.mo15677d(i6, readInt & Integer.MAX_VALUE, C3479d.m17153d(this.f13641c.readByte(), 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    /* renamed from: u */
    private final void m15696u(c cVar, int i6, int i7, int i8) {
        if (i6 == 5) {
            if (i8 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            m15695s(cVar, i8);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i6 + " != 5");
        }
    }

    /* renamed from: y */
    private final void m15697y(c cVar, int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int m17153d = (i7 & 8) != 0 ? C3479d.m17153d(this.f13641c.readByte(), 255) : 0;
        cVar.mo15681h(i8, this.f13641c.readInt() & Integer.MAX_VALUE, m15692l(f13639i.m15701b(i6 - 4, i7, m17153d), m17153d, i7, i8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13641c.close();
    }

    /* renamed from: f */
    public final boolean m15698f(boolean z5, c handler) {
        C2706h.m14205f(handler, "handler");
        try {
            this.f13641c.mo13699w(9L);
            int m17133I = C3479d.m17133I(this.f13641c);
            if (m17133I > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + m17133I);
            }
            int m17153d = C3479d.m17153d(this.f13641c.readByte(), 255);
            int m17153d2 = C3479d.m17153d(this.f13641c.readByte(), 255);
            int readInt = this.f13641c.readInt() & Integer.MAX_VALUE;
            Logger logger = f13640j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C2391b.f11554a.m12967c(true, readInt, m17133I, m17153d, m17153d2));
            }
            if (z5 && m17153d != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + C2391b.f11554a.m12966b(m17153d));
            }
            switch (m17153d) {
                case 0:
                    m15690h(handler, m17133I, m17153d2, readInt);
                    return true;
                case 1:
                    m15693p(handler, m17133I, m17153d2, readInt);
                    return true;
                case 2:
                    m15696u(handler, m17133I, m17153d2, readInt);
                    return true;
                case 3:
                    m15686C(handler, m17133I, m17153d2, readInt);
                    return true;
                case 4:
                    m15687D(handler, m17133I, m17153d2, readInt);
                    return true;
                case 5:
                    m15697y(handler, m17133I, m17153d2, readInt);
                    return true;
                case 6:
                    m15694q(handler, m17133I, m17153d2, readInt);
                    return true;
                case 7:
                    m15691j(handler, m17133I, m17153d2, readInt);
                    return true;
                case 8:
                    m15688E(handler, m17133I, m17153d2, readInt);
                    return true;
                default:
                    this.f13641c.skip(m17133I);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public final void m15699g(c handler) {
        C2706h.m14205f(handler, "handler");
        if (this.f13642f) {
            if (!m15698f(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC2559e interfaceC2559e = this.f13641c;
        ByteString byteString = C2391b.f11555b;
        ByteString mo13684e = interfaceC2559e.mo13684e(byteString.size());
        Logger logger = f13640j;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C3479d.m17168s("<< CONNECTION " + mo13684e.hex(), new Object[0]));
        }
        if (C2706h.m14200a(byteString, mo13684e)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + mo13684e.utf8());
    }
}
