package p063i5;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.i */
/* loaded from: classes.dex */
public final class C2563i implements InterfaceC2577w {

    /* renamed from: c */
    private byte f12154c;

    /* renamed from: f */
    private final C2572r f12155f;

    /* renamed from: g */
    private final Inflater f12156g;

    /* renamed from: h */
    private final C2564j f12157h;

    /* renamed from: i */
    private final CRC32 f12158i;

    public C2563i(InterfaceC2577w source) {
        C2706h.m14205f(source, "source");
        C2572r c2572r = new C2572r(source);
        this.f12155f = c2572r;
        Inflater inflater = new Inflater(true);
        this.f12156g = inflater;
        this.f12157h = new C2564j(c2572r, inflater);
        this.f12158i = new CRC32();
    }

    /* renamed from: c */
    private final void m13714c(String str, int i6, int i7) {
        if (i7 == i6) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i7), Integer.valueOf(i6)}, 3));
        C2706h.m14204e(format, "format(this, *args)");
        throw new IOException(format);
    }

    /* renamed from: f */
    private final void m13715f() {
        this.f12155f.mo13699w(10L);
        byte m13693p = this.f12155f.f12175f.m13693p(3L);
        boolean z5 = ((m13693p >> 1) & 1) == 1;
        if (z5) {
            m13717h(this.f12155f.f12175f, 0L, 10L);
        }
        m13714c("ID1ID2", 8075, this.f12155f.readShort());
        this.f12155f.skip(8L);
        if (((m13693p >> 2) & 1) == 1) {
            this.f12155f.mo13699w(2L);
            if (z5) {
                m13717h(this.f12155f.f12175f, 0L, 2L);
            }
            long m13661F = this.f12155f.f12175f.m13661F() & 65535;
            this.f12155f.mo13699w(m13661F);
            if (z5) {
                m13717h(this.f12155f.f12175f, 0L, m13661F);
            }
            this.f12155f.skip(m13661F);
        }
        if (((m13693p >> 3) & 1) == 1) {
            long m13745c = this.f12155f.m13745c((byte) 0);
            if (m13745c == -1) {
                throw new EOFException();
            }
            if (z5) {
                m13717h(this.f12155f.f12175f, 0L, m13745c + 1);
            }
            this.f12155f.skip(m13745c + 1);
        }
        if (((m13693p >> 4) & 1) == 1) {
            long m13745c2 = this.f12155f.m13745c((byte) 0);
            if (m13745c2 == -1) {
                throw new EOFException();
            }
            if (z5) {
                m13717h(this.f12155f.f12175f, 0L, m13745c2 + 1);
            }
            this.f12155f.skip(m13745c2 + 1);
        }
        if (z5) {
            m13714c("FHCRC", this.f12155f.m13748h(), (short) this.f12158i.getValue());
            this.f12158i.reset();
        }
    }

    /* renamed from: g */
    private final void m13716g() {
        m13714c("CRC", this.f12155f.m13747g(), (int) this.f12158i.getValue());
        m13714c("ISIZE", this.f12155f.m13747g(), (int) this.f12156g.getBytesWritten());
    }

    /* renamed from: h */
    private final void m13717h(C2557c c2557c, long j6, long j7) {
        C2573s c2573s = c2557c.f12142c;
        while (true) {
            C2706h.m14202c(c2573s);
            int i6 = c2573s.f12181c;
            int i7 = c2573s.f12180b;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= i6 - i7;
            c2573s = c2573s.f12184f;
        }
        while (j7 > 0) {
            int min = (int) Math.min(c2573s.f12181c - r7, j7);
            this.f12158i.update(c2573s.f12179a, (int) (c2573s.f12180b + j6), min);
            j7 -= min;
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j6 = 0;
        }
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return this.f12155f.mo7618b();
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12157h.close();
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: k */
    public long mo7622k(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (j6 == 0) {
            return 0L;
        }
        if (this.f12154c == 0) {
            m13715f();
            this.f12154c = (byte) 1;
        }
        if (this.f12154c == 1) {
            long size = sink.size();
            long mo7622k = this.f12157h.mo7622k(sink, j6);
            if (mo7622k != -1) {
                m13717h(sink, size, mo7622k);
                return mo7622k;
            }
            this.f12154c = (byte) 2;
        }
        if (this.f12154c == 2) {
            m13716g();
            this.f12154c = (byte) 3;
            if (!this.f12155f.mo13690m()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
