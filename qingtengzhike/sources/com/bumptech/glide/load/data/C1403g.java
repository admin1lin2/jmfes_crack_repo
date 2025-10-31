package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: classes.dex */
public final class C1403g extends FilterInputStream {

    /* renamed from: g */
    private static final byte[] f6285g;

    /* renamed from: h */
    private static final int f6286h;

    /* renamed from: i */
    private static final int f6287i;

    /* renamed from: c */
    private final byte f6288c;

    /* renamed from: f */
    private int f6289f;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f6285g = bArr;
        int length = bArr.length;
        f6286h = length;
        f6287i = length + 2;
    }

    public C1403g(InputStream inputStream, int i6) {
        super(inputStream);
        if (i6 >= -1 && i6 <= 8) {
            this.f6288c = (byte) i6;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i6;
        int i7 = this.f6289f;
        int read = (i7 < 2 || i7 > (i6 = f6287i)) ? super.read() : i7 == i6 ? this.f6288c : f6285g[i7 - 2] & 255;
        if (read != -1) {
            this.f6289f++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        int i8;
        int i9 = this.f6289f;
        int i10 = f6287i;
        if (i9 > i10) {
            i8 = super.read(bArr, i6, i7);
        } else if (i9 == i10) {
            bArr[i6] = this.f6288c;
            i8 = 1;
        } else if (i9 < 2) {
            i8 = super.read(bArr, i6, 2 - i9);
        } else {
            int min = Math.min(i10 - i9, i7);
            System.arraycopy(f6285g, this.f6289f - 2, bArr, i6, min);
            i8 = min;
        }
        if (i8 > 0) {
            this.f6289f += i8;
        }
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) {
        long skip = super.skip(j6);
        if (skip > 0) {
            this.f6289f = (int) (this.f6289f + skip);
        }
        return skip;
    }
}
