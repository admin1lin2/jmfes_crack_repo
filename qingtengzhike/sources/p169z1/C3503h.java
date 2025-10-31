package p169z1;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: z1.h */
/* loaded from: classes.dex */
public class C3503h extends FilterInputStream {

    /* renamed from: c */
    private int f14563c;

    public C3503h(InputStream inputStream) {
        super(inputStream);
        this.f14563c = Integer.MIN_VALUE;
    }

    /* renamed from: c */
    private long m17331c(long j6) {
        int i6 = this.f14563c;
        if (i6 == 0) {
            return -1L;
        }
        return (i6 == Integer.MIN_VALUE || j6 <= ((long) i6)) ? j6 : i6;
    }

    /* renamed from: f */
    private void m17332f(long j6) {
        int i6 = this.f14563c;
        if (i6 == Integer.MIN_VALUE || j6 == -1) {
            return;
        }
        this.f14563c = (int) (i6 - j6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i6 = this.f14563c;
        return i6 == Integer.MIN_VALUE ? super.available() : Math.min(i6, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i6) {
        super.mark(i6);
        this.f14563c = i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m17331c(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m17332f(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        int m17331c = (int) m17331c(i7);
        if (m17331c == -1) {
            return -1;
        }
        int read = super.read(bArr, i6, m17331c);
        m17332f(read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f14563c = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) {
        long m17331c = m17331c(j6);
        if (m17331c == -1) {
            return 0L;
        }
        long skip = super.skip(m17331c);
        m17332f(skip);
        return skip;
    }
}
