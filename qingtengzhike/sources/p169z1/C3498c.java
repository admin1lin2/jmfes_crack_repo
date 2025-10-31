package p169z1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: z1.c */
/* loaded from: classes.dex */
public final class C3498c extends FilterInputStream {

    /* renamed from: c */
    private final long f14549c;

    /* renamed from: f */
    private int f14550f;

    private C3498c(InputStream inputStream, long j6) {
        super(inputStream);
        this.f14549c = j6;
    }

    /* renamed from: c */
    private int m17314c(int i6) {
        if (i6 >= 0) {
            this.f14550f += i6;
        } else if (this.f14549c - this.f14550f > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f14549c + ", but read: " + this.f14550f);
        }
        return i6;
    }

    /* renamed from: f */
    public static InputStream m17315f(InputStream inputStream, long j6) {
        return new C3498c(inputStream, j6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f14549c - this.f14550f, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m17314c(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i6, int i7) {
        return m17314c(super.read(bArr, i6, i7));
    }
}
