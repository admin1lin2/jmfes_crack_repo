package okio;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.C2657h;
import kotlin.jvm.internal.C2706h;
import p063i5.C2555a;
import p063i5.C2557c;
import p063i5.C2573s;
import p070j5.C2606c;

/* loaded from: classes.dex */
public final class SegmentedByteString extends ByteString {

    /* renamed from: g */
    private final transient byte[][] f13823g;

    /* renamed from: h */
    private final transient int[] f13824h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] segments, int[] directory) {
        super(ByteString.EMPTY.getData$okio());
        C2706h.m14205f(segments, "segments");
        C2706h.m14205f(directory, "directory");
        this.f13823g = segments;
        this.f13824h = directory;
    }

    /* renamed from: a */
    private final ByteString m15994a() {
        return new ByteString(toByteArray());
    }

    private final Object writeReplace() {
        ByteString m15994a = m15994a();
        C2706h.m14203d(m15994a, "null cannot be cast to non-null type java.lang.Object");
        return m15994a;
    }

    @Override // okio.ByteString
    public ByteBuffer asByteBuffer() {
        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
        C2706h.m14204e(asReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return asReadOnlyBuffer;
    }

    @Override // okio.ByteString
    public String base64() {
        return m15994a().base64();
    }

    @Override // okio.ByteString
    public String base64Url() {
        return m15994a().base64Url();
    }

    @Override // okio.ByteString
    public void copyInto(int i6, byte[] target, int i7, int i8) {
        C2706h.m14205f(target, "target");
        long j6 = i8;
        C2555a.m13621b(size(), i6, j6);
        C2555a.m13621b(target.length, i7, j6);
        int i9 = i8 + i6;
        int m13817b = C2606c.m13817b(this, i6);
        while (i6 < i9) {
            int i10 = m13817b == 0 ? 0 : getDirectory$okio()[m13817b - 1];
            int i11 = getDirectory$okio()[m13817b] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + m13817b];
            int min = Math.min(i9, i11 + i10) - i6;
            int i13 = i12 + (i6 - i10);
            C2657h.m14027d(getSegments$okio()[m13817b], target, i7, i13, i13 + min);
            i7 += min;
            i6 += min;
            m13817b++;
        }
    }

    @Override // okio.ByteString
    public ByteString digest$okio(String algorithm) {
        C2706h.m14205f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = getDirectory$okio()[length + i6];
            int i9 = getDirectory$okio()[i6];
            messageDigest.update(getSegments$okio()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
        byte[] digest = messageDigest.digest();
        C2706h.m14202c(digest);
        return new ByteString(digest);
    }

    @Override // okio.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == size() && rangeEquals(0, byteString, 0, size())) {
                return true;
            }
        }
        return false;
    }

    public final int[] getDirectory$okio() {
        return this.f13824h;
    }

    public final byte[][] getSegments$okio() {
        return this.f13823g;
    }

    @Override // okio.ByteString
    public int getSize$okio() {
        return getDirectory$okio()[getSegments$okio().length - 1];
    }

    @Override // okio.ByteString
    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int i9 = getDirectory$okio()[length + i6];
            int i10 = getDirectory$okio()[i6];
            byte[] bArr = getSegments$okio()[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        setHashCode$okio(i7);
        return i7;
    }

    @Override // okio.ByteString
    public String hex() {
        return m15994a().hex();
    }

    @Override // okio.ByteString
    public ByteString hmac$okio(String algorithm, ByteString key) {
        C2706h.m14205f(algorithm, "algorithm");
        C2706h.m14205f(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            int length = getSegments$okio().length;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length) {
                int i8 = getDirectory$okio()[length + i6];
                int i9 = getDirectory$okio()[i6];
                mac.update(getSegments$okio()[i6], i8, i9 - i7);
                i6++;
                i7 = i9;
            }
            byte[] doFinal = mac.doFinal();
            C2706h.m14204e(doFinal, "doFinal(...)");
            return new ByteString(doFinal);
        } catch (InvalidKeyException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    @Override // okio.ByteString
    public int indexOf(byte[] other, int i6) {
        C2706h.m14205f(other, "other");
        return m15994a().indexOf(other, i6);
    }

    @Override // okio.ByteString
    public byte[] internalArray$okio() {
        return toByteArray();
    }

    @Override // okio.ByteString
    public byte internalGet$okio(int i6) {
        C2555a.m13621b(getDirectory$okio()[getSegments$okio().length - 1], i6, 1L);
        int m13817b = C2606c.m13817b(this, i6);
        return getSegments$okio()[m13817b][(i6 - (m13817b == 0 ? 0 : getDirectory$okio()[m13817b - 1])) + getDirectory$okio()[getSegments$okio().length + m13817b]];
    }

    @Override // okio.ByteString
    public int lastIndexOf(byte[] other, int i6) {
        C2706h.m14205f(other, "other");
        return m15994a().lastIndexOf(other, i6);
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i6, ByteString other, int i7, int i8) {
        C2706h.m14205f(other, "other");
        if (i6 < 0 || i6 > size() - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int m13817b = C2606c.m13817b(this, i6);
        while (i6 < i9) {
            int i10 = m13817b == 0 ? 0 : getDirectory$okio()[m13817b - 1];
            int i11 = getDirectory$okio()[m13817b] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + m13817b];
            int min = Math.min(i9, i11 + i10) - i6;
            if (!other.rangeEquals(i7, getSegments$okio()[m13817b], i12 + (i6 - i10), min)) {
                return false;
            }
            i7 += min;
            i6 += min;
            m13817b++;
        }
        return true;
    }

    @Override // okio.ByteString
    public boolean rangeEquals(int i6, byte[] other, int i7, int i8) {
        C2706h.m14205f(other, "other");
        if (i6 < 0 || i6 > size() - i8 || i7 < 0 || i7 > other.length - i8) {
            return false;
        }
        int i9 = i8 + i6;
        int m13817b = C2606c.m13817b(this, i6);
        while (i6 < i9) {
            int i10 = m13817b == 0 ? 0 : getDirectory$okio()[m13817b - 1];
            int i11 = getDirectory$okio()[m13817b] - i10;
            int i12 = getDirectory$okio()[getSegments$okio().length + m13817b];
            int min = Math.min(i9, i11 + i10) - i6;
            if (!C2555a.m13620a(getSegments$okio()[m13817b], i12 + (i6 - i10), other, i7, min)) {
                return false;
            }
            i7 += min;
            i6 += min;
            m13817b++;
        }
        return true;
    }

    @Override // okio.ByteString
    public String string(Charset charset) {
        C2706h.m14205f(charset, "charset");
        return m15994a().string(charset);
    }

    @Override // okio.ByteString
    public ByteString substring(int i6, int i7) {
        Object[] m14032i;
        int m13623d = C2555a.m13623d(this, i7);
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException(("beginIndex=" + i6 + " < 0").toString());
        }
        if (!(m13623d <= size())) {
            throw new IllegalArgumentException(("endIndex=" + m13623d + " > length(" + size() + ')').toString());
        }
        int i8 = m13623d - i6;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("endIndex=" + m13623d + " < beginIndex=" + i6).toString());
        }
        if (i6 == 0 && m13623d == size()) {
            return this;
        }
        if (i6 == m13623d) {
            return ByteString.EMPTY;
        }
        int m13817b = C2606c.m13817b(this, i6);
        int m13817b2 = C2606c.m13817b(this, m13623d - 1);
        m14032i = C2657h.m14032i(getSegments$okio(), m13817b, m13817b2 + 1);
        byte[][] bArr = (byte[][]) m14032i;
        int[] iArr = new int[bArr.length * 2];
        if (m13817b <= m13817b2) {
            int i9 = m13817b;
            int i10 = 0;
            while (true) {
                iArr[i10] = Math.min(getDirectory$okio()[i9] - i6, i8);
                int i11 = i10 + 1;
                iArr[i10 + bArr.length] = getDirectory$okio()[getSegments$okio().length + i9];
                if (i9 == m13817b2) {
                    break;
                }
                i9++;
                i10 = i11;
            }
        }
        int i12 = m13817b != 0 ? getDirectory$okio()[m13817b - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i6 - i12);
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.ByteString
    public ByteString toAsciiLowercase() {
        return m15994a().toAsciiLowercase();
    }

    @Override // okio.ByteString
    public ByteString toAsciiUppercase() {
        return m15994a().toAsciiUppercase();
    }

    @Override // okio.ByteString
    public byte[] toByteArray() {
        byte[] bArr = new byte[size()];
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            int i9 = getDirectory$okio()[length + i6];
            int i10 = getDirectory$okio()[i6];
            int i11 = i10 - i7;
            C2657h.m14027d(getSegments$okio()[i6], bArr, i8, i9, i9 + i11);
            i8 += i11;
            i6++;
            i7 = i10;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public String toString() {
        return m15994a().toString();
    }

    @Override // okio.ByteString
    public void write(OutputStream out) {
        C2706h.m14205f(out, "out");
        int length = getSegments$okio().length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = getDirectory$okio()[length + i6];
            int i9 = getDirectory$okio()[i6];
            out.write(getSegments$okio()[i6], i8, i9 - i7);
            i6++;
            i7 = i9;
        }
    }

    @Override // okio.ByteString
    public void write$okio(C2557c buffer, int i6, int i7) {
        C2706h.m14205f(buffer, "buffer");
        int i8 = i6 + i7;
        int m13817b = C2606c.m13817b(this, i6);
        while (i6 < i8) {
            int i9 = m13817b == 0 ? 0 : getDirectory$okio()[m13817b - 1];
            int i10 = getDirectory$okio()[m13817b] - i9;
            int i11 = getDirectory$okio()[getSegments$okio().length + m13817b];
            int min = Math.min(i8, i10 + i9) - i6;
            int i12 = i11 + (i6 - i9);
            C2573s c2573s = new C2573s(getSegments$okio()[m13817b], i12, i12 + min, true, false);
            C2573s c2573s2 = buffer.f12142c;
            if (c2573s2 == null) {
                c2573s.f12185g = c2573s;
                c2573s.f12184f = c2573s;
                buffer.f12142c = c2573s;
            } else {
                C2706h.m14202c(c2573s2);
                C2573s c2573s3 = c2573s2.f12185g;
                C2706h.m14202c(c2573s3);
                c2573s3.m13752c(c2573s);
            }
            i6 += min;
            m13817b++;
        }
        buffer.m13665J(buffer.size() + i7);
    }
}
