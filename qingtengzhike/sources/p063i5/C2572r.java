package p063i5;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;
import p070j5.C2604a;

/* renamed from: i5.r */
/* loaded from: classes.dex */
public final class C2572r implements InterfaceC2559e {

    /* renamed from: c */
    public final InterfaceC2577w f12174c;

    /* renamed from: f */
    public final C2557c f12175f;

    /* renamed from: g */
    public boolean f12176g;

    /* renamed from: i5.r$a */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() {
            C2572r c2572r = C2572r.this;
            if (c2572r.f12176g) {
                throw new IOException("closed");
            }
            return (int) Math.min(c2572r.f12175f.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C2572r.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            C2572r c2572r = C2572r.this;
            if (c2572r.f12176g) {
                throw new IOException("closed");
            }
            if (c2572r.f12175f.size() == 0) {
                C2572r c2572r2 = C2572r.this;
                if (c2572r2.f12174c.mo7622k(c2572r2.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
            }
            return C2572r.this.f12175f.readByte() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i6, int i7) {
            C2706h.m14205f(data, "data");
            if (C2572r.this.f12176g) {
                throw new IOException("closed");
            }
            C2555a.m13621b(data.length, i6, i7);
            if (C2572r.this.f12175f.size() == 0) {
                C2572r c2572r = C2572r.this;
                if (c2572r.f12174c.mo7622k(c2572r.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
            }
            return C2572r.this.f12175f.read(data, i6, i7);
        }

        public String toString() {
            return C2572r.this + ".inputStream()";
        }
    }

    public C2572r(InterfaceC2577w source) {
        C2706h.m14205f(source, "source");
        this.f12174c = source;
        this.f12175f = new C2557c();
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: A */
    public String mo13656A(Charset charset) {
        C2706h.m14205f(charset, "charset");
        this.f12175f.m13672Q(this.f12174c);
        return this.f12175f.mo13656A(charset);
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: B */
    public InputStream mo13657B() {
        return new a();
    }

    @Override // p063i5.InterfaceC2559e, p063i5.InterfaceC2558d
    /* renamed from: a */
    public C2557c mo13681a() {
        return this.f12175f;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return this.f12174c.mo7618b();
    }

    /* renamed from: c */
    public long m13745c(byte b6) {
        return m13746f(b6, 0L, Long.MAX_VALUE);
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12176g) {
            return;
        }
        this.f12176g = true;
        this.f12174c.close();
        this.f12175f.m13682c();
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: e */
    public ByteString mo13684e(long j6) {
        mo13699w(j6);
        return this.f12175f.mo13684e(j6);
    }

    /* renamed from: f */
    public long m13746f(byte b6, long j6, long j7) {
        if (!(!this.f12176g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j6 && j6 <= j7)) {
            throw new IllegalArgumentException(("fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        while (j6 < j7) {
            long m13694q = this.f12175f.m13694q(b6, j6, j7);
            if (m13694q != -1) {
                return m13694q;
            }
            long size = this.f12175f.size();
            if (size >= j7 || this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j6 = Math.max(j6, size);
        }
        return -1L;
    }

    /* renamed from: g */
    public int m13747g() {
        mo13699w(4L);
        return this.f12175f.m13660E();
    }

    /* renamed from: h */
    public short m13748h() {
        mo13699w(2L);
        return this.f12175f.m13661F();
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: i */
    public String mo13687i() {
        return mo13695r(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f12176g;
    }

    /* renamed from: j */
    public boolean m13749j(long j6) {
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(!this.f12176g)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.f12175f.size() < j6) {
            if (this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: k */
    public long mo7622k(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(true ^ this.f12176g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f12175f.size() == 0 && this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.f12175f.mo7622k(sink, Math.min(j6, this.f12175f.size()));
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: m */
    public boolean mo13690m() {
        if (!this.f12176g) {
            return this.f12175f.mo13690m() && this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: n */
    public byte[] mo13691n(long j6) {
        mo13699w(j6);
        return this.f12175f.mo13691n(j6);
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: r */
    public String mo13695r(long j6) {
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 == Long.MAX_VALUE ? Long.MAX_VALUE : j6 + 1;
        long m13746f = m13746f((byte) 10, 0L, j7);
        if (m13746f != -1) {
            return C2604a.m13807b(this.f12175f, m13746f);
        }
        if (j7 < Long.MAX_VALUE && m13749j(j7) && this.f12175f.m13693p(j7 - 1) == 13 && m13749j(1 + j7) && this.f12175f.m13693p(j7) == 10) {
            return C2604a.m13807b(this.f12175f, j7);
        }
        C2557c c2557c = new C2557c();
        C2557c c2557c2 = this.f12175f;
        c2557c2.m13689l(c2557c, 0L, Math.min(32, c2557c2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f12175f.size(), j6) + " content=" + c2557c.m13658C().hex() + (char) 8230);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        C2706h.m14205f(sink, "sink");
        if (this.f12175f.size() == 0 && this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f12175f.read(sink);
    }

    @Override // p063i5.InterfaceC2559e
    public byte readByte() {
        mo13699w(1L);
        return this.f12175f.readByte();
    }

    @Override // p063i5.InterfaceC2559e
    public int readInt() {
        mo13699w(4L);
        return this.f12175f.readInt();
    }

    @Override // p063i5.InterfaceC2559e
    public short readShort() {
        mo13699w(2L);
        return this.f12175f.readShort();
    }

    @Override // p063i5.InterfaceC2559e
    public void skip(long j6) {
        if (!(!this.f12176g)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j6 > 0) {
            if (this.f12175f.size() == 0 && this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j6, this.f12175f.size());
            this.f12175f.skip(min);
            j6 -= min;
        }
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: t */
    public int mo13697t(C2569o options) {
        C2706h.m14205f(options, "options");
        if (!(!this.f12176g)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int m13808c = C2604a.m13808c(this.f12175f, options, true);
            if (m13808c != -2) {
                if (m13808c != -1) {
                    this.f12175f.skip(options.m13736c()[m13808c].size());
                    return m13808c;
                }
            } else if (this.f12174c.mo7622k(this.f12175f, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
        }
        return -1;
    }

    public String toString() {
        return "buffer(" + this.f12174c + ')';
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: w */
    public void mo13699w(long j6) {
        if (!m13749j(j6)) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9a-fA-F] character but was 0x");
        r3 = kotlin.text.C2732b.m14368a(16);
        r3 = kotlin.text.C2732b.m14368a(r3);
        r2 = java.lang.Integer.toString(r2, r3);
        kotlin.jvm.internal.C2706h.m14204e(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // p063i5.InterfaceC2559e
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo13702z() {
        /*
            r5 = this;
            r0 = 1
            r5.mo13699w(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r5.m13749j(r2)
            if (r2 == 0) goto L5e
            i5.c r2 = r5.f12175f
            long r3 = (long) r0
            byte r2 = r2.m13693p(r3)
            r3 = 48
            if (r2 < r3) goto L1e
            r3 = 57
            if (r2 <= r3) goto L2f
        L1e:
            r3 = 97
            if (r2 < r3) goto L26
            r3 = 102(0x66, float:1.43E-43)
            if (r2 <= r3) goto L2f
        L26:
            r3 = 65
            if (r2 < r3) goto L31
            r3 = 70
            if (r2 <= r3) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L5e
        L34:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r3)
            r3 = 16
            int r3 = kotlin.text.C2731a.m14367a(r3)
            int r3 = kotlin.text.C2731a.m14367a(r3)
            java.lang.String r2 = java.lang.Integer.toString(r2, r3)
            java.lang.String r3 = "toString(this, checkRadix(radix))"
            kotlin.jvm.internal.C2706h.m14204e(r2, r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L5e:
            i5.c r0 = r5.f12175f
            long r0 = r0.mo13702z()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p063i5.C2572r.mo13702z():long");
    }
}
