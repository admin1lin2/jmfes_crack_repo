package p031e1;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: e1.c */
/* loaded from: classes.dex */
class C2407c implements Closeable {

    /* renamed from: c */
    private final InputStream f11721c;

    /* renamed from: f */
    private final Charset f11722f;

    /* renamed from: g */
    private byte[] f11723g;

    /* renamed from: h */
    private int f11724h;

    /* renamed from: i */
    private int f11725i;

    /* renamed from: e1.c$a */
    class a extends ByteArrayOutputStream {
        a(int i6) {
            super(i6);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i6 = ((ByteArrayOutputStream) this).count;
            if (i6 > 0 && ((ByteArrayOutputStream) this).buf[i6 - 1] == 13) {
                i6--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i6, C2407c.this.f11722f.name());
            } catch (UnsupportedEncodingException e6) {
                throw new AssertionError(e6);
            }
        }
    }

    public C2407c(InputStream inputStream, int i6, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C2408d.f11727a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f11721c = inputStream;
        this.f11722f = charset;
        this.f11723g = new byte[i6];
    }

    public C2407c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* renamed from: f */
    private void m13158f() {
        InputStream inputStream = this.f11721c;
        byte[] bArr = this.f11723g;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read == -1) {
            throw new EOFException();
        }
        this.f11724h = 0;
        this.f11725i = read;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f11721c) {
            if (this.f11723g != null) {
                this.f11723g = null;
                this.f11721c.close();
            }
        }
    }

    /* renamed from: g */
    public boolean m13159g() {
        return this.f11725i == -1;
    }

    /* renamed from: h */
    public String m13160h() {
        int i6;
        byte[] bArr;
        int i7;
        synchronized (this.f11721c) {
            if (this.f11723g == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f11724h >= this.f11725i) {
                m13158f();
            }
            for (int i8 = this.f11724h; i8 != this.f11725i; i8++) {
                byte[] bArr2 = this.f11723g;
                if (bArr2[i8] == 10) {
                    int i9 = this.f11724h;
                    if (i8 != i9) {
                        i7 = i8 - 1;
                        if (bArr2[i7] == 13) {
                            String str = new String(bArr2, i9, i7 - i9, this.f11722f.name());
                            this.f11724h = i8 + 1;
                            return str;
                        }
                    }
                    i7 = i8;
                    String str2 = new String(bArr2, i9, i7 - i9, this.f11722f.name());
                    this.f11724h = i8 + 1;
                    return str2;
                }
            }
            a aVar = new a((this.f11725i - this.f11724h) + 80);
            loop1: while (true) {
                byte[] bArr3 = this.f11723g;
                int i10 = this.f11724h;
                aVar.write(bArr3, i10, this.f11725i - i10);
                this.f11725i = -1;
                m13158f();
                i6 = this.f11724h;
                while (i6 != this.f11725i) {
                    bArr = this.f11723g;
                    if (bArr[i6] == 10) {
                        break loop1;
                    }
                    i6++;
                }
            }
            int i11 = this.f11724h;
            if (i6 != i11) {
                aVar.write(bArr, i11, i6 - i11);
            }
            this.f11724h = i6 + 1;
            return aVar.toString();
        }
    }
}
