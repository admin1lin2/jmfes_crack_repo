package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p059i1.InterfaceC2522b;
import p169z1.C3505j;

/* loaded from: classes.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a */
    static final byte[] f6521a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* renamed from: b */
    private static final int[] f6522b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    private interface Reader {

        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* renamed from: a */
        int mo7936a(byte[] bArr, int i6);

        /* renamed from: b */
        short mo7937b();

        /* renamed from: c */
        int mo7938c();

        long skip(long j6);
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$a */
    private static final class C1441a implements Reader {

        /* renamed from: a */
        private final ByteBuffer f6523a;

        C1441a(ByteBuffer byteBuffer) {
            this.f6523a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo7936a(byte[] bArr, int i6) {
            int min = Math.min(i6, this.f6523a.remaining());
            if (min == 0) {
                return -1;
            }
            this.f6523a.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo7937b() {
            if (this.f6523a.remaining() >= 1) {
                return (short) (this.f6523a.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public int mo7938c() {
            return (mo7937b() << 8) | mo7937b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j6) {
            int min = (int) Math.min(this.f6523a.remaining(), j6);
            ByteBuffer byteBuffer = this.f6523a;
            byteBuffer.position(byteBuffer.position() + min);
            return min;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$b */
    private static final class C1442b {

        /* renamed from: a */
        private final ByteBuffer f6524a;

        C1442b(byte[] bArr, int i6) {
            this.f6524a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i6);
        }

        /* renamed from: c */
        private boolean m7939c(int i6, int i7) {
            return this.f6524a.remaining() - i6 >= i7;
        }

        /* renamed from: a */
        short m7940a(int i6) {
            if (m7939c(i6, 2)) {
                return this.f6524a.getShort(i6);
            }
            return (short) -1;
        }

        /* renamed from: b */
        int m7941b(int i6) {
            if (m7939c(i6, 4)) {
                return this.f6524a.getInt(i6);
            }
            return -1;
        }

        /* renamed from: d */
        int m7942d() {
            return this.f6524a.remaining();
        }

        /* renamed from: e */
        void m7943e(ByteOrder byteOrder) {
            this.f6524a.order(byteOrder);
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$c */
    private static final class C1443c implements Reader {

        /* renamed from: a */
        private final InputStream f6525a;

        C1443c(InputStream inputStream) {
            this.f6525a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: a */
        public int mo7936a(byte[] bArr, int i6) {
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6 && (i8 = this.f6525a.read(bArr, i7, i6 - i7)) != -1) {
                i7 += i8;
            }
            if (i7 == 0 && i8 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i7;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: b */
        public short mo7937b() {
            int read = this.f6525a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        /* renamed from: c */
        public int mo7938c() {
            return (mo7937b() << 8) | mo7937b();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public long skip(long j6) {
            if (j6 < 0) {
                return 0L;
            }
            long j7 = j6;
            while (j7 > 0) {
                long skip = this.f6525a.skip(j7);
                if (skip <= 0) {
                    if (this.f6525a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j7 -= skip;
            }
            return j6 - j7;
        }
    }

    /* renamed from: d */
    private static int m7928d(int i6, int i7) {
        return i6 + 2 + (i7 * 12);
    }

    /* renamed from: e */
    private int m7929e(Reader reader, InterfaceC2522b interfaceC2522b) {
        try {
            int mo7938c = reader.mo7938c();
            if (!m7931g(mo7938c)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + mo7938c);
                }
                return -1;
            }
            int m7933i = m7933i(reader);
            if (m7933i == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC2522b.mo13419d(m7933i, byte[].class);
            try {
                return m7935k(reader, bArr, m7933i);
            } finally {
                interfaceC2522b.put(bArr);
            }
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    /* renamed from: f */
    private ImageHeaderParser.ImageType m7930f(Reader reader) {
        try {
            int mo7938c = reader.mo7938c();
            if (mo7938c == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int mo7937b = (mo7938c << 8) | reader.mo7937b();
            if (mo7937b == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int mo7937b2 = (mo7937b << 8) | reader.mo7937b();
            if (mo7937b2 == -1991225785) {
                reader.skip(21L);
                try {
                    return reader.mo7937b() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (mo7937b2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            reader.skip(4L);
            if (((reader.mo7938c() << 16) | reader.mo7938c()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int mo7938c2 = (reader.mo7938c() << 16) | reader.mo7938c();
            if ((mo7938c2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i6 = mo7938c2 & 255;
            if (i6 == 88) {
                reader.skip(4L);
                return (reader.mo7937b() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i6 != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            reader.skip(4L);
            return (reader.mo7937b() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* renamed from: g */
    private static boolean m7931g(int i6) {
        return (i6 & 65496) == 65496 || i6 == 19789 || i6 == 18761;
    }

    /* renamed from: h */
    private boolean m7932h(byte[] bArr, int i6) {
        boolean z5 = bArr != null && i6 > f6521a.length;
        if (z5) {
            int i7 = 0;
            while (true) {
                byte[] bArr2 = f6521a;
                if (i7 >= bArr2.length) {
                    break;
                }
                if (bArr[i7] != bArr2[i7]) {
                    return false;
                }
                i7++;
            }
        }
        return z5;
    }

    /* renamed from: i */
    private int m7933i(Reader reader) {
        short mo7937b;
        int mo7938c;
        long j6;
        long skip;
        do {
            short mo7937b2 = reader.mo7937b();
            if (mo7937b2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) mo7937b2));
                }
                return -1;
            }
            mo7937b = reader.mo7937b();
            if (mo7937b == 218) {
                return -1;
            }
            if (mo7937b == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            mo7938c = reader.mo7938c() - 2;
            if (mo7937b == 225) {
                return mo7938c;
            }
            j6 = mo7938c;
            skip = reader.skip(j6);
        } while (skip == j6);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) mo7937b) + ", wanted to skip: " + mo7938c + ", but actually skipped: " + skip);
        }
        return -1;
    }

    /* renamed from: j */
    private static int m7934j(C1442b c1442b) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String sb2;
        short m7940a = c1442b.m7940a(6);
        if (m7940a != 18761) {
            if (m7940a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) m7940a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        c1442b.m7943e(byteOrder);
        int m7941b = c1442b.m7941b(10) + 6;
        short m7940a2 = c1442b.m7940a(m7941b);
        for (int i6 = 0; i6 < m7940a2; i6++) {
            int m7928d = m7928d(m7941b, i6);
            short m7940a3 = c1442b.m7940a(m7928d);
            if (m7940a3 == 274) {
                short m7940a4 = c1442b.m7940a(m7928d + 2);
                if (m7940a4 >= 1 && m7940a4 <= 12) {
                    int m7941b2 = c1442b.m7941b(m7928d + 4);
                    if (m7941b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i6 + " tagType=" + ((int) m7940a3) + " formatCode=" + ((int) m7940a4) + " componentCount=" + m7941b2);
                        }
                        int i7 = m7941b2 + f6522b[m7940a4];
                        if (i7 <= 4) {
                            int i8 = m7928d + 8;
                            if (i8 >= 0 && i8 <= c1442b.m7942d()) {
                                if (i7 >= 0 && i7 + i8 <= c1442b.m7942d()) {
                                    return c1442b.m7940a(i8);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    sb = new StringBuilder();
                                    sb.append("Illegal number of bytes for TI tag data tagType=");
                                    sb.append((int) m7940a3);
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                sb2 = "Illegal tagValueOffset=" + i8 + " tagType=" + ((int) m7940a3);
                                Log.d("DfltImageHeaderParser", sb2);
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) m7940a4);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        sb2 = "Negative tiff component count";
                        Log.d("DfltImageHeaderParser", sb2);
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) m7940a4);
                }
                sb2 = sb.toString();
                Log.d("DfltImageHeaderParser", sb2);
            }
        }
        return -1;
    }

    /* renamed from: k */
    private int m7935k(Reader reader, byte[] bArr, int i6) {
        int mo7936a = reader.mo7936a(bArr, i6);
        if (mo7936a == i6) {
            if (m7932h(bArr, i6)) {
                return m7934j(new C1442b(bArr, i6));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i6 + ", actually read: " + mo7936a);
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo7715a(ByteBuffer byteBuffer) {
        return m7930f(new C1441a((ByteBuffer) C3505j.m17337d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo7716b(InputStream inputStream) {
        return m7930f(new C1443c((InputStream) C3505j.m17337d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo7717c(InputStream inputStream, InterfaceC2522b interfaceC2522b) {
        return m7929e(new C1443c((InputStream) C3505j.m17337d(inputStream)), (InterfaceC2522b) C3505j.m17337d(interfaceC2522b));
    }
}
