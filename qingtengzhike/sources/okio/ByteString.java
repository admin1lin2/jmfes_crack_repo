package okio;

import java.io.EOFException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.C2657h;
import kotlin.jvm.internal.C2704f;
import kotlin.jvm.internal.C2706h;
import kotlin.text.C2749s;
import p063i5.C2555a;
import p063i5.C2557c;
import p063i5.C2580z;
import p070j5.C2605b;

/* loaded from: classes.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final C3119a Companion = new C3119a(null);
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;

    /* renamed from: c */
    private transient int f13821c;
    private final byte[] data;

    /* renamed from: f */
    private transient String f13822f;

    /* renamed from: okio.ByteString$a */
    public static final class C3119a {
        private C3119a() {
        }

        public /* synthetic */ C3119a(C2704f c2704f) {
            this();
        }

        /* renamed from: h */
        public static /* synthetic */ ByteString m15985h(C3119a c3119a, byte[] bArr, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i6 = 0;
            }
            if ((i8 & 2) != 0) {
                i7 = C2555a.m13622c();
            }
            return c3119a.m15992g(bArr, i6, i7);
        }

        /* renamed from: a */
        public final ByteString m15986a(String str) {
            C2706h.m14205f(str, "<this>");
            byte[] m15995a = C3120a.m15995a(str);
            if (m15995a != null) {
                return new ByteString(m15995a);
            }
            return null;
        }

        /* renamed from: b */
        public final ByteString m15987b(String str) {
            int m13814e;
            int m13814e2;
            C2706h.m14205f(str, "<this>");
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 * 2;
                m13814e = C2605b.m13814e(str.charAt(i7));
                m13814e2 = C2605b.m13814e(str.charAt(i7 + 1));
                bArr[i6] = (byte) ((m13814e << 4) + m13814e2);
            }
            return new ByteString(bArr);
        }

        /* renamed from: c */
        public final ByteString m15988c(String str, Charset charset) {
            C2706h.m14205f(str, "<this>");
            C2706h.m14205f(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            C2706h.m14204e(bytes, "this as java.lang.String).getBytes(charset)");
            return new ByteString(bytes);
        }

        /* renamed from: d */
        public final ByteString m15989d(String str) {
            C2706h.m14205f(str, "<this>");
            ByteString byteString = new ByteString(C2580z.m13762a(str));
            byteString.setUtf8$okio(str);
            return byteString;
        }

        /* renamed from: e */
        public final ByteString m15990e(ByteBuffer byteBuffer) {
            C2706h.m14205f(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new ByteString(bArr);
        }

        /* renamed from: f */
        public final ByteString m15991f(byte... data) {
            C2706h.m14205f(data, "data");
            byte[] copyOf = Arrays.copyOf(data, data.length);
            C2706h.m14204e(copyOf, "copyOf(this, size)");
            return new ByteString(copyOf);
        }

        /* renamed from: g */
        public final ByteString m15992g(byte[] bArr, int i6, int i7) {
            byte[] m14031h;
            C2706h.m14205f(bArr, "<this>");
            int m13624e = C2555a.m13624e(bArr, i7);
            C2555a.m13621b(bArr.length, i6, m13624e);
            m14031h = C2657h.m14031h(bArr, i6, m13624e + i6);
            return new ByteString(m14031h);
        }

        /* renamed from: i */
        public final ByteString m15993i(InputStream inputStream, int i6) {
            C2706h.m14205f(inputStream, "<this>");
            int i7 = 0;
            if (!(i6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + i6).toString());
            }
            byte[] bArr = new byte[i6];
            while (i7 < i6) {
                int read = inputStream.read(bArr, i7, i6 - i7);
                if (read == -1) {
                    throw new EOFException();
                }
                i7 += read;
            }
            return new ByteString(bArr);
        }
    }

    public ByteString(byte[] data) {
        C2706h.m14205f(data, "data");
        this.data = data;
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, int i6, byte[] bArr, int i7, int i8, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
        }
        if ((i9 & 1) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        byteString.copyInto(i6, bArr, i7, i8);
    }

    public static final ByteString decodeBase64(String str) {
        return Companion.m15986a(str);
    }

    public static final ByteString decodeHex(String str) {
        return Companion.m15987b(str);
    }

    public static final ByteString encodeString(String str, Charset charset) {
        return Companion.m15988c(str, charset);
    }

    public static final ByteString encodeUtf8(String str) {
        return Companion.m15989d(str);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return byteString.indexOf(byteString2, i6);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        return byteString.indexOf(bArr, i6);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i7 & 2) != 0) {
            i6 = C2555a.m13622c();
        }
        return byteString.lastIndexOf(byteString2, i6);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i7 & 2) != 0) {
            i6 = C2555a.m13622c();
        }
        return byteString.lastIndexOf(bArr, i6);
    }

    /* renamed from: of */
    public static final ByteString m15982of(ByteBuffer byteBuffer) {
        return Companion.m15990e(byteBuffer);
    }

    /* renamed from: of */
    public static final ByteString m15983of(byte... bArr) {
        return Companion.m15991f(bArr);
    }

    /* renamed from: of */
    public static final ByteString m15984of(byte[] bArr, int i6, int i7) {
        return Companion.m15992g(bArr, i6, i7);
    }

    public static final ByteString read(InputStream inputStream, int i6) {
        return Companion.m15993i(inputStream, i6);
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        ByteString m15993i = Companion.m15993i(objectInputStream, objectInputStream.readInt());
        Field declaredField = ByteString.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, m15993i.data);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i6, int i7, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = C2555a.m13622c();
        }
        return byteString.substring(i6, i7);
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    /* renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m17403deprecated_getByte(int i6) {
        return getByte(i6);
    }

    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m17404deprecated_size() {
        return size();
    }

    public ByteBuffer asByteBuffer() {
        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        C2706h.m14204e(asReadOnlyBuffer, "asReadOnlyBuffer(...)");
        return asReadOnlyBuffer;
    }

    public String base64() {
        return C3120a.m15997c(getData$okio(), null, 1, null);
    }

    public String base64Url() {
        return C3120a.m15996b(getData$okio(), C3120a.m15998d());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(okio.ByteString r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.C2706h.m14205f(r10, r0)
            int r0 = r9.size()
            int r1 = r10.size()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2b
            byte r7 = r9.getByte(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.getByte(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L32
            goto L30
        L2b:
            if (r0 != r1) goto L2e
            goto L33
        L2e:
            if (r0 >= r1) goto L32
        L30:
            r3 = -1
            goto L33
        L32:
            r3 = 1
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.compareTo(okio.ByteString):int");
    }

    public void copyInto(int i6, byte[] target, int i7, int i8) {
        C2706h.m14205f(target, "target");
        C2657h.m14027d(getData$okio(), target, i7, i6, i8 + i6);
    }

    public ByteString digest$okio(String algorithm) {
        C2706h.m14205f(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.data, 0, size());
        byte[] digest = messageDigest.digest();
        C2706h.m14202c(digest);
        return new ByteString(digest);
    }

    public final boolean endsWith(ByteString suffix) {
        C2706h.m14205f(suffix, "suffix");
        return rangeEquals(size() - suffix.size(), suffix, 0, suffix.size());
    }

    public final boolean endsWith(byte[] suffix) {
        C2706h.m14205f(suffix, "suffix");
        return rangeEquals(size() - suffix.length, suffix, 0, suffix.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == getData$okio().length && byteString.rangeEquals(0, getData$okio(), 0, getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte getByte(int i6) {
        return internalGet$okio(i6);
    }

    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.f13821c;
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    public final String getUtf8$okio() {
        return this.f13822f;
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int hashCode = Arrays.hashCode(getData$okio());
        setHashCode$okio(hashCode);
        return hashCode;
    }

    public String hex() {
        String m14432m;
        char[] cArr = new char[getData$okio().length * 2];
        int i6 = 0;
        for (byte b6 : getData$okio()) {
            int i7 = i6 + 1;
            cArr[i6] = C2605b.m13815f()[(b6 >> 4) & 15];
            i6 = i7 + 1;
            cArr[i7] = C2605b.m13815f()[b6 & 15];
        }
        m14432m = C2749s.m14432m(cArr);
        return m14432m;
    }

    public ByteString hmac$okio(String algorithm, ByteString key) {
        C2706h.m14205f(algorithm, "algorithm");
        C2706h.m14205f(key, "key");
        try {
            Mac mac = Mac.getInstance(algorithm);
            mac.init(new SecretKeySpec(key.toByteArray(), algorithm));
            byte[] doFinal = mac.doFinal(this.data);
            C2706h.m14204e(doFinal, "doFinal(...)");
            return new ByteString(doFinal);
        } catch (InvalidKeyException e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public ByteString hmacSha1(ByteString key) {
        C2706h.m14205f(key, "key");
        return hmac$okio("HmacSHA1", key);
    }

    public ByteString hmacSha256(ByteString key) {
        C2706h.m14205f(key, "key");
        return hmac$okio("HmacSHA256", key);
    }

    public ByteString hmacSha512(ByteString key) {
        C2706h.m14205f(key, "key");
        return hmac$okio("HmacSHA512", key);
    }

    public final int indexOf(ByteString other) {
        C2706h.m14205f(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    public final int indexOf(ByteString other, int i6) {
        C2706h.m14205f(other, "other");
        return indexOf(other.internalArray$okio(), i6);
    }

    public final int indexOf(byte[] other) {
        C2706h.m14205f(other, "other");
        return indexOf$default(this, other, 0, 2, (Object) null);
    }

    public int indexOf(byte[] other, int i6) {
        C2706h.m14205f(other, "other");
        int length = getData$okio().length - other.length;
        int max = Math.max(i6, 0);
        if (max <= length) {
            while (!C2555a.m13620a(getData$okio(), max, other, 0, other.length)) {
                if (max != length) {
                    max++;
                }
            }
            return max;
        }
        return -1;
    }

    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int i6) {
        return getData$okio()[i6];
    }

    public final int lastIndexOf(ByteString other) {
        C2706h.m14205f(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    public final int lastIndexOf(ByteString other, int i6) {
        C2706h.m14205f(other, "other");
        return lastIndexOf(other.internalArray$okio(), i6);
    }

    public final int lastIndexOf(byte[] other) {
        C2706h.m14205f(other, "other");
        return lastIndexOf$default(this, other, 0, 2, (Object) null);
    }

    public int lastIndexOf(byte[] other, int i6) {
        C2706h.m14205f(other, "other");
        for (int min = Math.min(C2555a.m13623d(this, i6), getData$okio().length - other.length); -1 < min; min--) {
            if (C2555a.m13620a(getData$okio(), min, other, 0, other.length)) {
                return min;
            }
        }
        return -1;
    }

    public final ByteString md5() {
        return digest$okio("MD5");
    }

    public boolean rangeEquals(int i6, ByteString other, int i7, int i8) {
        C2706h.m14205f(other, "other");
        return other.rangeEquals(i7, getData$okio(), i6, i8);
    }

    public boolean rangeEquals(int i6, byte[] other, int i7, int i8) {
        C2706h.m14205f(other, "other");
        return i6 >= 0 && i6 <= getData$okio().length - i8 && i7 >= 0 && i7 <= other.length - i8 && C2555a.m13620a(getData$okio(), i6, other, i7, i8);
    }

    public final void setHashCode$okio(int i6) {
        this.f13821c = i6;
    }

    public final void setUtf8$okio(String str) {
        this.f13822f = str;
    }

    public final ByteString sha1() {
        return digest$okio("SHA-1");
    }

    public final ByteString sha256() {
        return digest$okio("SHA-256");
    }

    public final ByteString sha512() {
        return digest$okio("SHA-512");
    }

    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(ByteString prefix) {
        C2706h.m14205f(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.size());
    }

    public final boolean startsWith(byte[] prefix) {
        C2706h.m14205f(prefix, "prefix");
        return rangeEquals(0, prefix, 0, prefix.length);
    }

    public String string(Charset charset) {
        C2706h.m14205f(charset, "charset");
        return new String(this.data, charset);
    }

    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, null);
    }

    public final ByteString substring(int i6) {
        return substring$default(this, i6, 0, 2, null);
    }

    public ByteString substring(int i6, int i7) {
        byte[] m14031h;
        int m13623d = C2555a.m13623d(this, i7);
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (!(m13623d <= getData$okio().length)) {
            throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
        }
        if (!(m13623d - i6 >= 0)) {
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        if (i6 == 0 && m13623d == getData$okio().length) {
            return this;
        }
        m14031h = C2657h.m14031h(getData$okio(), i6, m13623d);
        return new ByteString(m14031h);
    }

    public ByteString toAsciiLowercase() {
        for (int i6 = 0; i6 < getData$okio().length; i6++) {
            byte b6 = getData$okio()[i6];
            if (b6 >= 65 && b6 <= 90) {
                byte[] data$okio = getData$okio();
                byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
                C2706h.m14204e(copyOf, "copyOf(this, size)");
                copyOf[i6] = (byte) (b6 + 32);
                for (int i7 = i6 + 1; i7 < copyOf.length; i7++) {
                    byte b7 = copyOf[i7];
                    if (b7 >= 65 && b7 <= 90) {
                        copyOf[i7] = (byte) (b7 + 32);
                    }
                }
                return new ByteString(copyOf);
            }
        }
        return this;
    }

    public ByteString toAsciiUppercase() {
        for (int i6 = 0; i6 < getData$okio().length; i6++) {
            byte b6 = getData$okio()[i6];
            if (b6 >= 97 && b6 <= 122) {
                byte[] data$okio = getData$okio();
                byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
                C2706h.m14204e(copyOf, "copyOf(this, size)");
                copyOf[i6] = (byte) (b6 - 32);
                for (int i7 = i6 + 1; i7 < copyOf.length; i7++) {
                    byte b7 = copyOf[i7];
                    if (b7 >= 97 && b7 <= 122) {
                        copyOf[i7] = (byte) (b7 - 32);
                    }
                }
                return new ByteString(copyOf);
            }
        }
        return this;
    }

    public byte[] toByteArray() {
        byte[] data$okio = getData$okio();
        byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
        C2706h.m14204e(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public String toString() {
        int m13812c;
        String m14444y;
        String m14444y2;
        String m14444y3;
        StringBuilder sb;
        ByteString byteString;
        byte[] m14031h;
        String str;
        if (!(getData$okio().length == 0)) {
            m13812c = C2605b.m13812c(getData$okio(), 64);
            if (m13812c != -1) {
                String utf8 = utf8();
                String substring = utf8.substring(0, m13812c);
                C2706h.m14204e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                m14444y = C2749s.m14444y(substring, "\\", "\\\\", false, 4, null);
                m14444y2 = C2749s.m14444y(m14444y, "\n", "\\n", false, 4, null);
                m14444y3 = C2749s.m14444y(m14444y2, "\r", "\\r", false, 4, null);
                if (m13812c >= utf8.length()) {
                    sb = new StringBuilder();
                    sb.append("[text=");
                    sb.append(m14444y3);
                    sb.append(']');
                    return sb.toString();
                }
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(getData$okio().length);
                sb.append(" text=");
                sb.append(m14444y3);
            } else if (getData$okio().length <= 64) {
                str = "[hex=" + hex() + ']';
            } else {
                sb = new StringBuilder();
                sb.append("[size=");
                sb.append(getData$okio().length);
                sb.append(" hex=");
                int m13623d = C2555a.m13623d(this, 64);
                if (!(m13623d <= getData$okio().length)) {
                    throw new IllegalArgumentException(("endIndex > length(" + getData$okio().length + ')').toString());
                }
                if (!(m13623d + 0 >= 0)) {
                    throw new IllegalArgumentException("endIndex < beginIndex".toString());
                }
                if (m13623d == getData$okio().length) {
                    byteString = this;
                } else {
                    m14031h = C2657h.m14031h(getData$okio(), 0, m13623d);
                    byteString = new ByteString(m14031h);
                }
                sb.append(byteString.hex());
            }
            sb.append("…]");
            return sb.toString();
        }
        str = "[size=0]";
        return str;
    }

    public String utf8() {
        String utf8$okio = getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String m13763b = C2580z.m13763b(internalArray$okio());
        setUtf8$okio(m13763b);
        return m13763b;
    }

    public void write(OutputStream out) {
        C2706h.m14205f(out, "out");
        out.write(this.data);
    }

    public void write$okio(C2557c buffer, int i6, int i7) {
        C2706h.m14205f(buffer, "buffer");
        C2605b.m13813d(this, buffer, i6, i7);
    }
}
