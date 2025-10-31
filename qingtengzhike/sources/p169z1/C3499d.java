package p169z1;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: z1.d */
/* loaded from: classes.dex */
public final class C3499d extends InputStream {

    /* renamed from: g */
    private static final Queue<C3499d> f14551g = C3506k.m17343e(0);

    /* renamed from: c */
    private InputStream f14552c;

    /* renamed from: f */
    private IOException f14553f;

    C3499d() {
    }

    /* renamed from: f */
    public static C3499d m17316f(InputStream inputStream) {
        C3499d poll;
        Queue<C3499d> queue = f14551g;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new C3499d();
        }
        poll.m17319h(inputStream);
        return poll;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f14552c.available();
    }

    /* renamed from: c */
    public IOException m17317c() {
        return this.f14553f;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14552c.close();
    }

    /* renamed from: g */
    public void m17318g() {
        this.f14553f = null;
        this.f14552c = null;
        Queue<C3499d> queue = f14551g;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    /* renamed from: h */
    void m17319h(InputStream inputStream) {
        this.f14552c = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i6) {
        this.f14552c.mark(i6);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14552c.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f14552c.read();
        } catch (IOException e6) {
            this.f14553f = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f14552c.read(bArr);
        } catch (IOException e6) {
            this.f14553f = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        try {
            return this.f14552c.read(bArr, i6, i7);
        } catch (IOException e6) {
            this.f14553f = e6;
            throw e6;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f14552c.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j6) {
        try {
            return this.f14552c.skip(j6);
        } catch (IOException e6) {
            this.f14553f = e6;
            throw e6;
        }
    }
}
