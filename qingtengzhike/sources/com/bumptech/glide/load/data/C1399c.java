package com.bumptech.glide.load.data;

import java.io.OutputStream;
import p059i1.InterfaceC2522b;

/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes.dex */
public final class C1399c extends OutputStream {

    /* renamed from: c */
    private final OutputStream f6278c;

    /* renamed from: f */
    private byte[] f6279f;

    /* renamed from: g */
    private InterfaceC2522b f6280g;

    /* renamed from: h */
    private int f6281h;

    public C1399c(OutputStream outputStream, InterfaceC2522b interfaceC2522b) {
        this(outputStream, interfaceC2522b, 65536);
    }

    C1399c(OutputStream outputStream, InterfaceC2522b interfaceC2522b, int i6) {
        this.f6278c = outputStream;
        this.f6280g = interfaceC2522b;
        this.f6279f = (byte[]) interfaceC2522b.mo13419d(i6, byte[].class);
    }

    /* renamed from: c */
    private void m7744c() {
        int i6 = this.f6281h;
        if (i6 > 0) {
            this.f6278c.write(this.f6279f, 0, i6);
            this.f6281h = 0;
        }
    }

    /* renamed from: f */
    private void m7745f() {
        if (this.f6281h == this.f6279f.length) {
            m7744c();
        }
    }

    /* renamed from: g */
    private void m7746g() {
        byte[] bArr = this.f6279f;
        if (bArr != null) {
            this.f6280g.put(bArr);
            this.f6279f = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f6278c.close();
            m7746g();
        } catch (Throwable th) {
            this.f6278c.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        m7744c();
        this.f6278c.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i6) {
        byte[] bArr = this.f6279f;
        int i7 = this.f6281h;
        this.f6281h = i7 + 1;
        bArr[i7] = (byte) i6;
        m7745f();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) {
        int i8 = 0;
        do {
            int i9 = i7 - i8;
            int i10 = i6 + i8;
            int i11 = this.f6281h;
            if (i11 == 0 && i9 >= this.f6279f.length) {
                this.f6278c.write(bArr, i10, i9);
                return;
            }
            int min = Math.min(i9, this.f6279f.length - i11);
            System.arraycopy(bArr, i10, this.f6279f, this.f6281h, min);
            this.f6281h += min;
            i8 += min;
            m7745f();
        } while (i8 < i7);
    }
}
