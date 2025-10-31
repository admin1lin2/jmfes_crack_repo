package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p059i1.InterfaceC2522b;

/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: c */
    private volatile byte[] f6536c;

    /* renamed from: f */
    private int f6537f;

    /* renamed from: g */
    private int f6538g;

    /* renamed from: h */
    private int f6539h;

    /* renamed from: i */
    private int f6540i;

    /* renamed from: j */
    private final InterfaceC2522b f6541j;

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, InterfaceC2522b interfaceC2522b) {
        this(inputStream, interfaceC2522b, 65536);
    }

    RecyclableBufferedInputStream(InputStream inputStream, InterfaceC2522b interfaceC2522b, int i6) {
        super(inputStream);
        this.f6539h = -1;
        this.f6541j = interfaceC2522b;
        this.f6536c = (byte[]) interfaceC2522b.mo13419d(i6, byte[].class);
    }

    /* renamed from: c */
    private int m7946c(InputStream inputStream, byte[] bArr) {
        int i6 = this.f6539h;
        if (i6 != -1) {
            int i7 = this.f6540i - i6;
            int i8 = this.f6538g;
            if (i7 < i8) {
                if (i6 == 0 && i8 > bArr.length && this.f6537f == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i8) {
                        i8 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f6541j.mo13419d(i8, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f6536c = bArr2;
                    this.f6541j.put(bArr);
                    bArr = bArr2;
                } else if (i6 > 0) {
                    System.arraycopy(bArr, i6, bArr, 0, bArr.length - i6);
                }
                int i9 = this.f6540i - this.f6539h;
                this.f6540i = i9;
                this.f6539h = 0;
                this.f6537f = 0;
                int read = inputStream.read(bArr, i9, bArr.length - i9);
                int i10 = this.f6540i;
                if (read > 0) {
                    i10 += read;
                }
                this.f6537f = i10;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f6539h = -1;
            this.f6540i = 0;
            this.f6537f = read2;
        }
        return read2;
    }

    /* renamed from: h */
    private static IOException m7947h() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f6536c == null || inputStream == null) {
            throw m7947h();
        }
        return (this.f6537f - this.f6540i) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f6536c != null) {
            this.f6541j.put(this.f6536c);
            this.f6536c = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: f */
    public synchronized void m7948f() {
        this.f6538g = this.f6536c.length;
    }

    /* renamed from: g */
    public synchronized void m7949g() {
        if (this.f6536c != null) {
            this.f6541j.put(this.f6536c);
            this.f6536c = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i6) {
        this.f6538g = Math.max(this.f6538g, i6);
        this.f6539h = this.f6540i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f6536c;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m7947h();
        }
        if (this.f6540i >= this.f6537f && m7946c(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f6536c && (bArr = this.f6536c) == null) {
            throw m7947h();
        }
        int i6 = this.f6537f;
        int i7 = this.f6540i;
        if (i6 - i7 <= 0) {
            return -1;
        }
        this.f6540i = i7 + 1;
        return bArr[i7] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        byte[] bArr2 = this.f6536c;
        if (bArr2 == null) {
            throw m7947h();
        }
        if (i7 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m7947h();
        }
        int i10 = this.f6540i;
        int i11 = this.f6537f;
        if (i10 < i11) {
            int i12 = i11 - i10 >= i7 ? i7 : i11 - i10;
            System.arraycopy(bArr2, i10, bArr, i6, i12);
            this.f6540i += i12;
            if (i12 == i7 || inputStream.available() == 0) {
                return i12;
            }
            i6 += i12;
            i8 = i7 - i12;
        } else {
            i8 = i7;
        }
        while (true) {
            if (this.f6539h == -1 && i8 >= bArr2.length) {
                i9 = inputStream.read(bArr, i6, i8);
                if (i9 == -1) {
                    return i8 != i7 ? i7 - i8 : -1;
                }
            } else {
                if (m7946c(inputStream, bArr2) == -1) {
                    return i8 != i7 ? i7 - i8 : -1;
                }
                if (bArr2 != this.f6536c && (bArr2 = this.f6536c) == null) {
                    throw m7947h();
                }
                int i13 = this.f6537f;
                int i14 = this.f6540i;
                i9 = i13 - i14 >= i8 ? i8 : i13 - i14;
                System.arraycopy(bArr2, i14, bArr, i6, i9);
                this.f6540i += i9;
            }
            i8 -= i9;
            if (i8 == 0) {
                return i7;
            }
            if (inputStream.available() == 0) {
                return i7 - i8;
            }
            i6 += i9;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f6536c == null) {
            throw new IOException("Stream is closed");
        }
        int i6 = this.f6539h;
        if (-1 == i6) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f6540i + " markLimit: " + this.f6538g);
        }
        this.f6540i = i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j6) {
        if (j6 < 1) {
            return 0L;
        }
        byte[] bArr = this.f6536c;
        if (bArr == null) {
            throw m7947h();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m7947h();
        }
        int i6 = this.f6537f;
        int i7 = this.f6540i;
        if (i6 - i7 >= j6) {
            this.f6540i = (int) (i7 + j6);
            return j6;
        }
        long j7 = i6 - i7;
        this.f6540i = i6;
        if (this.f6539h == -1 || j6 > this.f6538g) {
            long skip = inputStream.skip(j6 - j7);
            if (skip > 0) {
                this.f6539h = -1;
            }
            return j7 + skip;
        }
        if (m7946c(inputStream, bArr) == -1) {
            return j7;
        }
        int i8 = this.f6537f;
        int i9 = this.f6540i;
        if (i8 - i9 >= j6 - j7) {
            this.f6540i = (int) ((i9 + j6) - j7);
            return j6;
        }
        long j8 = (j7 + i8) - i9;
        this.f6540i = i8;
        return j8;
    }
}
