package p063i5;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.C2657h;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2734d;
import okio.ByteString;
import okio.SegmentedByteString;
import p070j5.C2604a;

/* renamed from: i5.c */
/* loaded from: classes.dex */
public final class C2557c implements InterfaceC2559e, InterfaceC2558d, Cloneable, ByteChannel {

    /* renamed from: c */
    public C2573s f12142c;

    /* renamed from: f */
    private long f12143f;

    /* renamed from: i5.c$a */
    public static final class a implements Closeable {

        /* renamed from: c */
        public C2557c f12144c;

        /* renamed from: f */
        private C2573s f12145f;

        /* renamed from: h */
        public byte[] f12147h;

        /* renamed from: g */
        public long f12146g = -1;

        /* renamed from: i */
        public int f12148i = -1;

        /* renamed from: j */
        public int f12149j = -1;

        /* renamed from: c */
        public final void m13703c(C2573s c2573s) {
            this.f12145f = c2573s;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.f12144c != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.f12144c = null;
            m13703c(null);
            this.f12146g = -1L;
            this.f12147h = null;
            this.f12148i = -1;
            this.f12149j = -1;
        }
    }

    /* renamed from: i5.c$b */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C2557c.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (C2557c.this.size() > 0) {
                return C2557c.this.readByte() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i6, int i7) {
            C2706h.m14205f(sink, "sink");
            return C2557c.this.read(sink, i6, i7);
        }

        public String toString() {
            return C2557c.this + ".inputStream()";
        }
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: A */
    public String mo13656A(Charset charset) {
        C2706h.m14205f(charset, "charset");
        return m13662G(this.f12143f, charset);
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: B */
    public InputStream mo13657B() {
        return new b();
    }

    /* renamed from: C */
    public ByteString m13658C() {
        return mo13684e(size());
    }

    /* renamed from: D */
    public void m13659D(byte[] sink) {
        C2706h.m14205f(sink, "sink");
        int i6 = 0;
        while (i6 < sink.length) {
            int read = read(sink, i6, sink.length - i6);
            if (read == -1) {
                throw new EOFException();
            }
            i6 += read;
        }
    }

    /* renamed from: E */
    public int m13660E() {
        return C2555a.m13625f(readInt());
    }

    /* renamed from: F */
    public short m13661F() {
        return C2555a.m13626g(readShort());
    }

    /* renamed from: G */
    public String m13662G(long j6, Charset charset) {
        C2706h.m14205f(charset, "charset");
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (this.f12143f < j6) {
            throw new EOFException();
        }
        if (j6 == 0) {
            return "";
        }
        C2573s c2573s = this.f12142c;
        C2706h.m14202c(c2573s);
        int i6 = c2573s.f12180b;
        if (i6 + j6 > c2573s.f12181c) {
            return new String(mo13691n(j6), charset);
        }
        int i7 = (int) j6;
        String str = new String(c2573s.f12179a, i6, i7, charset);
        int i8 = c2573s.f12180b + i7;
        c2573s.f12180b = i8;
        this.f12143f -= j6;
        if (i8 == c2573s.f12181c) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        }
        return str;
    }

    /* renamed from: H */
    public String m13663H() {
        return m13662G(this.f12143f, C2734d.f12502b);
    }

    /* renamed from: I */
    public String m13664I(long j6) {
        return m13662G(j6, C2734d.f12502b);
    }

    /* renamed from: J */
    public final void m13665J(long j6) {
        this.f12143f = j6;
    }

    /* renamed from: K */
    public final ByteString m13666K() {
        if (size() <= 2147483647L) {
            return m13667L((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* renamed from: L */
    public final ByteString m13667L(int i6) {
        if (i6 == 0) {
            return ByteString.EMPTY;
        }
        C2555a.m13621b(size(), 0L, i6);
        C2573s c2573s = this.f12142c;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            C2706h.m14202c(c2573s);
            int i10 = c2573s.f12181c;
            int i11 = c2573s.f12180b;
            if (i10 == i11) {
                throw new AssertionError("s.limit == s.pos");
            }
            i8 += i10 - i11;
            i9++;
            c2573s = c2573s.f12184f;
        }
        byte[][] bArr = new byte[i9][];
        int[] iArr = new int[i9 * 2];
        C2573s c2573s2 = this.f12142c;
        int i12 = 0;
        while (i7 < i6) {
            C2706h.m14202c(c2573s2);
            bArr[i12] = c2573s2.f12179a;
            i7 += c2573s2.f12181c - c2573s2.f12180b;
            iArr[i12] = Math.min(i7, i6);
            iArr[i12 + i9] = c2573s2.f12180b;
            c2573s2.f12182d = true;
            i12++;
            c2573s2 = c2573s2.f12184f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    /* renamed from: M */
    public final C2573s m13668M(int i6) {
        if (!(i6 >= 1 && i6 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        C2573s c2573s = this.f12142c;
        if (c2573s != null) {
            C2706h.m14202c(c2573s);
            C2573s c2573s2 = c2573s.f12185g;
            C2706h.m14202c(c2573s2);
            return (c2573s2.f12181c + i6 > 8192 || !c2573s2.f12183e) ? c2573s2.m13752c(C2574t.m13758c()) : c2573s2;
        }
        C2573s m13758c = C2574t.m13758c();
        this.f12142c = m13758c;
        m13758c.f12185g = m13758c;
        m13758c.f12184f = m13758c;
        return m13758c;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public C2557c mo13692o(ByteString byteString) {
        C2706h.m14205f(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public C2557c write(byte[] source) {
        C2706h.m14205f(source, "source");
        return write(source, 0, source.length);
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public C2557c write(byte[] source, int i6, int i7) {
        C2706h.m14205f(source, "source");
        long j6 = i7;
        C2555a.m13621b(source.length, i6, j6);
        int i8 = i7 + i6;
        while (i6 < i8) {
            C2573s m13668M = m13668M(1);
            int min = Math.min(i8 - i6, 8192 - m13668M.f12181c);
            int i9 = i6 + min;
            C2657h.m14027d(source, m13668M.f12179a, m13668M.f12181c, i6, i9);
            m13668M.f12181c += min;
            i6 = i9;
        }
        m13665J(size() + j6);
        return this;
    }

    /* renamed from: Q */
    public long m13672Q(InterfaceC2577w source) {
        C2706h.m14205f(source, "source");
        long j6 = 0;
        while (true) {
            long mo7622k = source.mo7622k(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (mo7622k == -1) {
                return j6;
            }
            j6 += mo7622k;
        }
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public C2557c writeByte(int i6) {
        C2573s m13668M = m13668M(1);
        byte[] bArr = m13668M.f12179a;
        int i7 = m13668M.f12181c;
        m13668M.f12181c = i7 + 1;
        bArr[i7] = (byte) i6;
        m13665J(size() + 1);
        return this;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public C2557c mo13683d(long j6) {
        if (j6 == 0) {
            return writeByte(48);
        }
        long j7 = (j6 >>> 1) | j6;
        long j8 = j7 | (j7 >>> 2);
        long j9 = j8 | (j8 >>> 4);
        long j10 = j9 | (j9 >>> 8);
        long j11 = j10 | (j10 >>> 16);
        long j12 = j11 | (j11 >>> 32);
        long j13 = j12 - ((j12 >>> 1) & 6148914691236517205L);
        long j14 = ((j13 >>> 2) & 3689348814741910323L) + (j13 & 3689348814741910323L);
        long j15 = ((j14 >>> 4) + j14) & 1085102592571150095L;
        long j16 = j15 + (j15 >>> 8);
        long j17 = j16 + (j16 >>> 16);
        int i6 = (int) ((((j17 & 63) + ((j17 >>> 32) & 63)) + 3) / 4);
        C2573s m13668M = m13668M(i6);
        byte[] bArr = m13668M.f12179a;
        int i7 = m13668M.f12181c;
        for (int i8 = (i7 + i6) - 1; i8 >= i7; i8--) {
            bArr[i8] = C2604a.m13806a()[(int) (15 & j6)];
            j6 >>>= 4;
        }
        m13668M.f12181c += i6;
        m13665J(size() + i6);
        return this;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public C2557c writeInt(int i6) {
        C2573s m13668M = m13668M(4);
        byte[] bArr = m13668M.f12179a;
        int i7 = m13668M.f12181c;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((i6 >>> 16) & 255);
        int i10 = i9 + 1;
        bArr[i9] = (byte) ((i6 >>> 8) & 255);
        bArr[i10] = (byte) (i6 & 255);
        m13668M.f12181c = i10 + 1;
        m13665J(size() + 4);
        return this;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public C2557c writeShort(int i6) {
        C2573s m13668M = m13668M(2);
        byte[] bArr = m13668M.f12179a;
        int i7 = m13668M.f12181c;
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i6 >>> 8) & 255);
        bArr[i8] = (byte) (i6 & 255);
        m13668M.f12181c = i8 + 1;
        m13665J(size() + 2);
        return this;
    }

    /* renamed from: V */
    public C2557c m13677V(String string, int i6, int i7, Charset charset) {
        C2706h.m14205f(string, "string");
        C2706h.m14205f(charset, "charset");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (!(i7 >= i6)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (!(i7 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + string.length()).toString());
        }
        if (C2706h.m14200a(charset, C2734d.f12502b)) {
            return m13679X(string, i6, i7);
        }
        String substring = string.substring(i6, i7);
        C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = substring.getBytes(charset);
        C2706h.m14204e(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public C2557c mo13700x(String string) {
        C2706h.m14205f(string, "string");
        return m13679X(string, 0, string.length());
    }

    /* renamed from: X */
    public C2557c m13679X(String string, int i6, int i7) {
        char charAt;
        long size;
        long j6;
        C2706h.m14205f(string, "string");
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
        }
        if (!(i7 >= i6)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        if (!(i7 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + string.length()).toString());
        }
        while (i6 < i7) {
            char charAt2 = string.charAt(i6);
            if (charAt2 < 128) {
                C2573s m13668M = m13668M(1);
                byte[] bArr = m13668M.f12179a;
                int i8 = m13668M.f12181c - i6;
                int min = Math.min(i7, 8192 - i8);
                int i9 = i6 + 1;
                bArr[i6 + i8] = (byte) charAt2;
                while (true) {
                    i6 = i9;
                    if (i6 >= min || (charAt = string.charAt(i6)) >= 128) {
                        break;
                    }
                    i9 = i6 + 1;
                    bArr[i6 + i8] = (byte) charAt;
                }
                int i10 = m13668M.f12181c;
                int i11 = (i8 + i6) - i10;
                m13668M.f12181c = i10 + i11;
                m13665J(size() + i11);
            } else {
                if (charAt2 < 2048) {
                    C2573s m13668M2 = m13668M(2);
                    byte[] bArr2 = m13668M2.f12179a;
                    int i12 = m13668M2.f12181c;
                    bArr2[i12] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i12 + 1] = (byte) ((charAt2 & '?') | 128);
                    m13668M2.f12181c = i12 + 2;
                    size = size();
                    j6 = 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    C2573s m13668M3 = m13668M(3);
                    byte[] bArr3 = m13668M3.f12179a;
                    int i13 = m13668M3.f12181c;
                    bArr3[i13] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i13 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i13 + 2] = (byte) ((charAt2 & '?') | 128);
                    m13668M3.f12181c = i13 + 3;
                    size = size();
                    j6 = 3;
                } else {
                    int i14 = i6 + 1;
                    char charAt3 = i14 < i7 ? string.charAt(i14) : (char) 0;
                    if (charAt2 <= 56319) {
                        if (56320 <= charAt3 && charAt3 < 57344) {
                            int i15 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                            C2573s m13668M4 = m13668M(4);
                            byte[] bArr4 = m13668M4.f12179a;
                            int i16 = m13668M4.f12181c;
                            bArr4[i16] = (byte) ((i15 >> 18) | 240);
                            bArr4[i16 + 1] = (byte) (((i15 >> 12) & 63) | 128);
                            bArr4[i16 + 2] = (byte) (((i15 >> 6) & 63) | 128);
                            bArr4[i16 + 3] = (byte) ((i15 & 63) | 128);
                            m13668M4.f12181c = i16 + 4;
                            m13665J(size() + 4);
                            i6 += 2;
                        }
                    }
                    writeByte(63);
                    i6 = i14;
                }
                m13665J(size + j6);
                i6++;
            }
        }
        return this;
    }

    /* renamed from: Y */
    public C2557c m13680Y(int i6) {
        long size;
        long j6;
        if (i6 < 128) {
            writeByte(i6);
        } else {
            if (i6 < 2048) {
                C2573s m13668M = m13668M(2);
                byte[] bArr = m13668M.f12179a;
                int i7 = m13668M.f12181c;
                bArr[i7] = (byte) ((i6 >> 6) | 192);
                bArr[i7 + 1] = (byte) ((i6 & 63) | 128);
                m13668M.f12181c = i7 + 2;
                size = size();
                j6 = 2;
            } else {
                boolean z5 = false;
                if (55296 <= i6 && i6 < 57344) {
                    z5 = true;
                }
                if (z5) {
                    writeByte(63);
                } else if (i6 < 65536) {
                    C2573s m13668M2 = m13668M(3);
                    byte[] bArr2 = m13668M2.f12179a;
                    int i8 = m13668M2.f12181c;
                    bArr2[i8] = (byte) ((i6 >> 12) | 224);
                    bArr2[i8 + 1] = (byte) (((i6 >> 6) & 63) | 128);
                    bArr2[i8 + 2] = (byte) ((i6 & 63) | 128);
                    m13668M2.f12181c = i8 + 3;
                    size = size();
                    j6 = 3;
                } else {
                    if (i6 > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: 0x" + C2555a.m13628i(i6));
                    }
                    C2573s m13668M3 = m13668M(4);
                    byte[] bArr3 = m13668M3.f12179a;
                    int i9 = m13668M3.f12181c;
                    bArr3[i9] = (byte) ((i6 >> 18) | 240);
                    bArr3[i9 + 1] = (byte) (((i6 >> 12) & 63) | 128);
                    bArr3[i9 + 2] = (byte) (((i6 >> 6) & 63) | 128);
                    bArr3[i9 + 3] = (byte) ((i6 & 63) | 128);
                    m13668M3.f12181c = i9 + 4;
                    size = size();
                    j6 = 4;
                }
            }
            m13665J(size + j6);
        }
        return this;
    }

    @Override // p063i5.InterfaceC2559e, p063i5.InterfaceC2558d
    /* renamed from: a */
    public C2557c mo13681a() {
        return this;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return C2578x.f12193e;
    }

    /* renamed from: c */
    public final void m13682c() {
        skip(size());
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: e */
    public ByteString mo13684e(long j6) {
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (size() < j6) {
            throw new EOFException();
        }
        if (j6 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(mo13691n(j6));
        }
        ByteString m13667L = m13667L((int) j6);
        skip(j6);
        return m13667L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2557c) {
            C2557c c2557c = (C2557c) obj;
            if (size() == c2557c.size()) {
                if (size() == 0) {
                    return true;
                }
                C2573s c2573s = this.f12142c;
                C2706h.m14202c(c2573s);
                C2573s c2573s2 = c2557c.f12142c;
                C2706h.m14202c(c2573s2);
                int i6 = c2573s.f12180b;
                int i7 = c2573s2.f12180b;
                long j6 = 0;
                while (j6 < size()) {
                    long min = Math.min(c2573s.f12181c - i6, c2573s2.f12181c - i7);
                    long j7 = 0;
                    while (j7 < min) {
                        int i8 = i6 + 1;
                        int i9 = i7 + 1;
                        if (c2573s.f12179a[i6] == c2573s2.f12179a[i7]) {
                            j7++;
                            i6 = i8;
                            i7 = i9;
                        }
                    }
                    if (i6 == c2573s.f12181c) {
                        c2573s = c2573s.f12184f;
                        C2706h.m14202c(c2573s);
                        i6 = c2573s.f12180b;
                    }
                    if (i7 == c2573s2.f12181c) {
                        c2573s2 = c2573s2.f12184f;
                        C2706h.m14202c(c2573s2);
                        i7 = c2573s2.f12180b;
                    }
                    j6 += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // p063i5.InterfaceC2558d, p063i5.InterfaceC2575u, java.io.Flushable
    public void flush() {
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C2557c clone() {
        return m13688j();
    }

    /* renamed from: h */
    public final long m13686h() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C2573s c2573s = this.f12142c;
        C2706h.m14202c(c2573s);
        C2573s c2573s2 = c2573s.f12185g;
        C2706h.m14202c(c2573s2);
        if (c2573s2.f12181c < 8192 && c2573s2.f12183e) {
            size -= r3 - c2573s2.f12180b;
        }
        return size;
    }

    public int hashCode() {
        C2573s c2573s = this.f12142c;
        if (c2573s == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = c2573s.f12181c;
            for (int i8 = c2573s.f12180b; i8 < i7; i8++) {
                i6 = (i6 * 31) + c2573s.f12179a[i8];
            }
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
        } while (c2573s != this.f12142c);
        return i6;
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: i */
    public String mo13687i() {
        return mo13695r(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: j */
    public final C2557c m13688j() {
        C2557c c2557c = new C2557c();
        if (size() != 0) {
            C2573s c2573s = this.f12142c;
            C2706h.m14202c(c2573s);
            C2573s m13753d = c2573s.m13753d();
            c2557c.f12142c = m13753d;
            m13753d.f12185g = m13753d;
            m13753d.f12184f = m13753d;
            for (C2573s c2573s2 = c2573s.f12184f; c2573s2 != c2573s; c2573s2 = c2573s2.f12184f) {
                C2573s c2573s3 = m13753d.f12185g;
                C2706h.m14202c(c2573s3);
                C2706h.m14202c(c2573s2);
                c2573s3.m13752c(c2573s2.m13753d());
            }
            c2557c.m13665J(size());
        }
        return c2557c;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: k */
    public long mo7622k(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j6 > size()) {
            j6 = size();
        }
        sink.mo7624v(this, j6);
        return j6;
    }

    /* renamed from: l */
    public final C2557c m13689l(C2557c out, long j6, long j7) {
        C2706h.m14205f(out, "out");
        C2555a.m13621b(size(), j6, j7);
        if (j7 != 0) {
            out.m13665J(out.size() + j7);
            C2573s c2573s = this.f12142c;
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
                C2706h.m14202c(c2573s);
                C2573s m13753d = c2573s.m13753d();
                int i8 = m13753d.f12180b + ((int) j6);
                m13753d.f12180b = i8;
                m13753d.f12181c = Math.min(i8 + ((int) j7), m13753d.f12181c);
                C2573s c2573s2 = out.f12142c;
                if (c2573s2 == null) {
                    m13753d.f12185g = m13753d;
                    m13753d.f12184f = m13753d;
                    out.f12142c = m13753d;
                } else {
                    C2706h.m14202c(c2573s2);
                    C2573s c2573s3 = c2573s2.f12185g;
                    C2706h.m14202c(c2573s3);
                    c2573s3.m13752c(m13753d);
                }
                j7 -= m13753d.f12181c - m13753d.f12180b;
                c2573s = c2573s.f12184f;
                j6 = 0;
            }
        }
        return this;
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: m */
    public boolean mo13690m() {
        return this.f12143f == 0;
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: n */
    public byte[] mo13691n(long j6) {
        if (!(j6 >= 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j6).toString());
        }
        if (size() < j6) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j6];
        m13659D(bArr);
        return bArr;
    }

    /* renamed from: p */
    public final byte m13693p(long j6) {
        C2555a.m13621b(size(), j6, 1L);
        C2573s c2573s = this.f12142c;
        if (c2573s == null) {
            C2706h.m14202c(null);
            throw null;
        }
        if (size() - j6 < j6) {
            long size = size();
            while (size > j6) {
                c2573s = c2573s.f12185g;
                C2706h.m14202c(c2573s);
                size -= c2573s.f12181c - c2573s.f12180b;
            }
            C2706h.m14202c(c2573s);
            return c2573s.f12179a[(int) ((c2573s.f12180b + j6) - size)];
        }
        long j7 = 0;
        while (true) {
            long j8 = (c2573s.f12181c - c2573s.f12180b) + j7;
            if (j8 > j6) {
                C2706h.m14202c(c2573s);
                return c2573s.f12179a[(int) ((c2573s.f12180b + j6) - j7)];
            }
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j7 = j8;
        }
    }

    /* renamed from: q */
    public long m13694q(byte b6, long j6, long j7) {
        C2573s c2573s;
        int i6;
        boolean z5 = false;
        long j8 = 0;
        if (0 <= j6 && j6 <= j7) {
            z5 = true;
        }
        if (!z5) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        if (j7 > size()) {
            j7 = size();
        }
        if (j6 == j7 || (c2573s = this.f12142c) == null) {
            return -1L;
        }
        if (size() - j6 < j6) {
            j8 = size();
            while (j8 > j6) {
                c2573s = c2573s.f12185g;
                C2706h.m14202c(c2573s);
                j8 -= c2573s.f12181c - c2573s.f12180b;
            }
            while (j8 < j7) {
                byte[] bArr = c2573s.f12179a;
                int min = (int) Math.min(c2573s.f12181c, (c2573s.f12180b + j7) - j8);
                i6 = (int) ((c2573s.f12180b + j6) - j8);
                while (i6 < min) {
                    if (bArr[i6] != b6) {
                        i6++;
                    }
                }
                j8 += c2573s.f12181c - c2573s.f12180b;
                c2573s = c2573s.f12184f;
                C2706h.m14202c(c2573s);
                j6 = j8;
            }
            return -1L;
        }
        while (true) {
            long j9 = (c2573s.f12181c - c2573s.f12180b) + j8;
            if (j9 > j6) {
                break;
            }
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j8 = j9;
        }
        while (j8 < j7) {
            byte[] bArr2 = c2573s.f12179a;
            int min2 = (int) Math.min(c2573s.f12181c, (c2573s.f12180b + j7) - j8);
            i6 = (int) ((c2573s.f12180b + j6) - j8);
            while (i6 < min2) {
                if (bArr2[i6] != b6) {
                    i6++;
                }
            }
            j8 += c2573s.f12181c - c2573s.f12180b;
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j6 = j8;
        }
        return -1L;
        return (i6 - c2573s.f12180b) + j8;
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: r */
    public String mo13695r(long j6) {
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j6).toString());
        }
        long j7 = j6 != Long.MAX_VALUE ? j6 + 1 : Long.MAX_VALUE;
        long m13694q = m13694q((byte) 10, 0L, j7);
        if (m13694q != -1) {
            return C2604a.m13807b(this, m13694q);
        }
        if (j7 < size() && m13693p(j7 - 1) == 13 && m13693p(j7) == 10) {
            return C2604a.m13807b(this, j7);
        }
        C2557c c2557c = new C2557c();
        m13689l(c2557c, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j6) + " content=" + c2557c.m13658C().hex() + (char) 8230);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        C2706h.m14205f(sink, "sink");
        C2573s c2573s = this.f12142c;
        if (c2573s == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), c2573s.f12181c - c2573s.f12180b);
        sink.put(c2573s.f12179a, c2573s.f12180b, min);
        int i6 = c2573s.f12180b + min;
        c2573s.f12180b = i6;
        this.f12143f -= min;
        if (i6 == c2573s.f12181c) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        }
        return min;
    }

    public int read(byte[] sink, int i6, int i7) {
        C2706h.m14205f(sink, "sink");
        C2555a.m13621b(sink.length, i6, i7);
        C2573s c2573s = this.f12142c;
        if (c2573s == null) {
            return -1;
        }
        int min = Math.min(i7, c2573s.f12181c - c2573s.f12180b);
        byte[] bArr = c2573s.f12179a;
        int i8 = c2573s.f12180b;
        C2657h.m14027d(bArr, sink, i6, i8, i8 + min);
        c2573s.f12180b += min;
        m13665J(size() - min);
        if (c2573s.f12180b == c2573s.f12181c) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        }
        return min;
    }

    @Override // p063i5.InterfaceC2559e
    public byte readByte() {
        if (size() == 0) {
            throw new EOFException();
        }
        C2573s c2573s = this.f12142c;
        C2706h.m14202c(c2573s);
        int i6 = c2573s.f12180b;
        int i7 = c2573s.f12181c;
        int i8 = i6 + 1;
        byte b6 = c2573s.f12179a[i6];
        m13665J(size() - 1);
        if (i8 == i7) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        } else {
            c2573s.f12180b = i8;
        }
        return b6;
    }

    @Override // p063i5.InterfaceC2559e
    public int readInt() {
        if (size() < 4) {
            throw new EOFException();
        }
        C2573s c2573s = this.f12142c;
        C2706h.m14202c(c2573s);
        int i6 = c2573s.f12180b;
        int i7 = c2573s.f12181c;
        if (i7 - i6 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c2573s.f12179a;
        int i8 = i6 + 1;
        int i9 = i8 + 1;
        int i10 = ((bArr[i6] & 255) << 24) | ((bArr[i8] & 255) << 16);
        int i11 = i9 + 1;
        int i12 = i10 | ((bArr[i9] & 255) << 8);
        int i13 = i11 + 1;
        int i14 = i12 | (bArr[i11] & 255);
        m13665J(size() - 4);
        if (i13 == i7) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        } else {
            c2573s.f12180b = i13;
        }
        return i14;
    }

    @Override // p063i5.InterfaceC2559e
    public short readShort() {
        if (size() < 2) {
            throw new EOFException();
        }
        C2573s c2573s = this.f12142c;
        C2706h.m14202c(c2573s);
        int i6 = c2573s.f12180b;
        int i7 = c2573s.f12181c;
        if (i7 - i6 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c2573s.f12179a;
        int i8 = i6 + 1;
        int i9 = i8 + 1;
        int i10 = ((bArr[i6] & 255) << 8) | (bArr[i8] & 255);
        m13665J(size() - 2);
        if (i9 == i7) {
            this.f12142c = c2573s.m13751b();
            C2574t.m13757b(c2573s);
        } else {
            c2573s.f12180b = i9;
        }
        return (short) i10;
    }

    /* renamed from: s */
    public long m13696s(ByteString targetBytes) {
        C2706h.m14205f(targetBytes, "targetBytes");
        return m13698u(targetBytes, 0L);
    }

    public final long size() {
        return this.f12143f;
    }

    @Override // p063i5.InterfaceC2559e
    public void skip(long j6) {
        while (j6 > 0) {
            C2573s c2573s = this.f12142c;
            if (c2573s == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j6, c2573s.f12181c - c2573s.f12180b);
            long j7 = min;
            m13665J(size() - j7);
            j6 -= j7;
            int i6 = c2573s.f12180b + min;
            c2573s.f12180b = i6;
            if (i6 == c2573s.f12181c) {
                this.f12142c = c2573s.m13751b();
                C2574t.m13757b(c2573s);
            }
        }
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: t */
    public int mo13697t(C2569o options) {
        C2706h.m14205f(options, "options");
        int m13809d = C2604a.m13809d(this, options, false, 2, null);
        if (m13809d == -1) {
            return -1;
        }
        skip(options.m13736c()[m13809d].size());
        return m13809d;
    }

    public String toString() {
        return m13666K().toString();
    }

    /* renamed from: u */
    public long m13698u(ByteString targetBytes, long j6) {
        int i6;
        C2706h.m14205f(targetBytes, "targetBytes");
        long j7 = 0;
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j6).toString());
        }
        C2573s c2573s = this.f12142c;
        if (c2573s == null) {
            return -1L;
        }
        if (size() - j6 < j6) {
            j7 = size();
            while (j7 > j6) {
                c2573s = c2573s.f12185g;
                C2706h.m14202c(c2573s);
                j7 -= c2573s.f12181c - c2573s.f12180b;
            }
            if (targetBytes.size() == 2) {
                byte b6 = targetBytes.getByte(0);
                byte b7 = targetBytes.getByte(1);
                while (j7 < size()) {
                    byte[] bArr = c2573s.f12179a;
                    i6 = (int) ((c2573s.f12180b + j6) - j7);
                    int i7 = c2573s.f12181c;
                    while (i6 < i7) {
                        byte b8 = bArr[i6];
                        if (b8 != b6 && b8 != b7) {
                            i6++;
                        }
                    }
                    j7 += c2573s.f12181c - c2573s.f12180b;
                    c2573s = c2573s.f12184f;
                    C2706h.m14202c(c2573s);
                    j6 = j7;
                }
                return -1L;
            }
            byte[] internalArray$okio = targetBytes.internalArray$okio();
            while (j7 < size()) {
                byte[] bArr2 = c2573s.f12179a;
                i6 = (int) ((c2573s.f12180b + j6) - j7);
                int i8 = c2573s.f12181c;
                while (i6 < i8) {
                    byte b9 = bArr2[i6];
                    for (byte b10 : internalArray$okio) {
                        if (b9 != b10) {
                        }
                    }
                    i6++;
                }
                j7 += c2573s.f12181c - c2573s.f12180b;
                c2573s = c2573s.f12184f;
                C2706h.m14202c(c2573s);
                j6 = j7;
            }
            return -1L;
        }
        while (true) {
            long j8 = (c2573s.f12181c - c2573s.f12180b) + j7;
            if (j8 > j6) {
                break;
            }
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j7 = j8;
        }
        if (targetBytes.size() == 2) {
            byte b11 = targetBytes.getByte(0);
            byte b12 = targetBytes.getByte(1);
            while (j7 < size()) {
                byte[] bArr3 = c2573s.f12179a;
                i6 = (int) ((c2573s.f12180b + j6) - j7);
                int i9 = c2573s.f12181c;
                while (i6 < i9) {
                    byte b13 = bArr3[i6];
                    if (b13 != b11 && b13 != b12) {
                        i6++;
                    }
                }
                j7 += c2573s.f12181c - c2573s.f12180b;
                c2573s = c2573s.f12184f;
                C2706h.m14202c(c2573s);
                j6 = j7;
            }
            return -1L;
        }
        byte[] internalArray$okio2 = targetBytes.internalArray$okio();
        while (j7 < size()) {
            byte[] bArr4 = c2573s.f12179a;
            i6 = (int) ((c2573s.f12180b + j6) - j7);
            int i10 = c2573s.f12181c;
            while (i6 < i10) {
                byte b14 = bArr4[i6];
                for (byte b15 : internalArray$okio2) {
                    if (b14 != b15) {
                    }
                }
                i6++;
            }
            j7 += c2573s.f12181c - c2573s.f12180b;
            c2573s = c2573s.f12184f;
            C2706h.m14202c(c2573s);
            j6 = j7;
        }
        return -1L;
        return (i6 - c2573s.f12180b) + j7;
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: v */
    public void mo7624v(C2557c source, long j6) {
        C2573s c2573s;
        C2706h.m14205f(source, "source");
        if (!(source != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        C2555a.m13621b(source.size(), 0L, j6);
        while (j6 > 0) {
            C2573s c2573s2 = source.f12142c;
            C2706h.m14202c(c2573s2);
            int i6 = c2573s2.f12181c;
            C2706h.m14202c(source.f12142c);
            if (j6 < i6 - r2.f12180b) {
                C2573s c2573s3 = this.f12142c;
                if (c2573s3 != null) {
                    C2706h.m14202c(c2573s3);
                    c2573s = c2573s3.f12185g;
                } else {
                    c2573s = null;
                }
                if (c2573s != null && c2573s.f12183e) {
                    if ((c2573s.f12181c + j6) - (c2573s.f12182d ? 0 : c2573s.f12180b) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        C2573s c2573s4 = source.f12142c;
                        C2706h.m14202c(c2573s4);
                        c2573s4.m13755f(c2573s, (int) j6);
                        source.m13665J(source.size() - j6);
                        m13665J(size() + j6);
                        return;
                    }
                }
                C2573s c2573s5 = source.f12142c;
                C2706h.m14202c(c2573s5);
                source.f12142c = c2573s5.m13754e((int) j6);
            }
            C2573s c2573s6 = source.f12142c;
            C2706h.m14202c(c2573s6);
            long j7 = c2573s6.f12181c - c2573s6.f12180b;
            source.f12142c = c2573s6.m13751b();
            C2573s c2573s7 = this.f12142c;
            if (c2573s7 == null) {
                this.f12142c = c2573s6;
                c2573s6.f12185g = c2573s6;
                c2573s6.f12184f = c2573s6;
            } else {
                C2706h.m14202c(c2573s7);
                C2573s c2573s8 = c2573s7.f12185g;
                C2706h.m14202c(c2573s8);
                c2573s8.m13752c(c2573s6).m13750a();
            }
            source.m13665J(source.size() - j7);
            m13665J(size() + j7);
            j6 -= j7;
        }
    }

    @Override // p063i5.InterfaceC2559e
    /* renamed from: w */
    public void mo13699w(long j6) {
        if (this.f12143f < j6) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        C2706h.m14205f(source, "source");
        int remaining = source.remaining();
        int i6 = remaining;
        while (i6 > 0) {
            C2573s m13668M = m13668M(1);
            int min = Math.min(i6, 8192 - m13668M.f12181c);
            source.get(m13668M.f12179a, m13668M.f12181c, min);
            i6 -= min;
            m13668M.f12181c += min;
        }
        this.f12143f += remaining;
        return remaining;
    }

    /* renamed from: y */
    public byte[] m13701y() {
        return mo13691n(size());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa A[EDGE_INSN: B:41:0x00aa->B:38:0x00aa BREAK  A[LOOP:0: B:4:0x000d->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    @Override // p063i5.InterfaceC2559e
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo13702z() {
        /*
            r15 = this;
            long r0 = r15.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lb4
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            i5.s r6 = r15.f12142c
            kotlin.jvm.internal.C2706h.m14202c(r6)
            byte[] r7 = r6.f12179a
            int r8 = r6.f12180b
            int r9 = r6.f12181c
        L18:
            if (r8 >= r9) goto L96
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3f
        L27:
            r11 = 97
            if (r10 < r11) goto L34
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L34
            int r11 = r10 + (-97)
        L31:
            int r11 = r11 + 10
            goto L3f
        L34:
            r11 = 65
            if (r10 < r11) goto L77
            r11 = 70
            if (r10 > r11) goto L77
            int r11 = r10 + (-65)
            goto L31
        L3f:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4f
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4f:
            i5.c r0 = new i5.c
            r0.<init>()
            i5.c r0 = r0.mo13683d(r4)
            i5.c r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.m13663H()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L77:
            if (r0 == 0) goto L7b
            r1 = 1
            goto L96
        L7b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = p063i5.C2555a.m13627h(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L96:
            if (r8 != r9) goto La2
            i5.s r7 = r6.m13751b()
            r15.f12142c = r7
            p063i5.C2574t.m13757b(r6)
            goto La4
        La2:
            r6.f12180b = r8
        La4:
            if (r1 != 0) goto Laa
            i5.s r6 = r15.f12142c
            if (r6 != 0) goto Ld
        Laa:
            long r1 = r15.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.m13665J(r1)
            return r4
        Lb4:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p063i5.C2557c.mo13702z():long");
    }
}
