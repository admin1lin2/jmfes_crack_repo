package p063i5;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.C2706h;
import okio.ByteString;

/* renamed from: i5.q */
/* loaded from: classes.dex */
public final class C2571q implements InterfaceC2558d {

    /* renamed from: c */
    public final InterfaceC2575u f12171c;

    /* renamed from: f */
    public final C2557c f12172f;

    /* renamed from: g */
    public boolean f12173g;

    public C2571q(InterfaceC2575u sink) {
        C2706h.m14205f(sink, "sink");
        this.f12171c = sink;
        this.f12172f = new C2557c();
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: a */
    public C2557c mo13681a() {
        return this.f12172f;
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: b */
    public C2578x mo7623b() {
        return this.f12171c.mo7623b();
    }

    /* renamed from: c */
    public InterfaceC2558d m13744c() {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        long m13686h = this.f12172f.m13686h();
        if (m13686h > 0) {
            this.f12171c.mo7624v(this.f12172f, m13686h);
        }
        return this;
    }

    @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12173g) {
            return;
        }
        try {
            if (this.f12172f.size() > 0) {
                InterfaceC2575u interfaceC2575u = this.f12171c;
                C2557c c2557c = this.f12172f;
                interfaceC2575u.mo7624v(c2557c, c2557c.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f12171c.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f12173g = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: d */
    public InterfaceC2558d mo13683d(long j6) {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.mo13683d(j6);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d, p063i5.InterfaceC2575u, java.io.Flushable
    public void flush() {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f12172f.size() > 0) {
            InterfaceC2575u interfaceC2575u = this.f12171c;
            C2557c c2557c = this.f12172f;
            interfaceC2575u.mo7624v(c2557c, c2557c.size());
        }
        this.f12171c.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f12173g;
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: o */
    public InterfaceC2558d mo13692o(ByteString byteString) {
        C2706h.m14205f(byteString, "byteString");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.mo13692o(byteString);
        return m13744c();
    }

    public String toString() {
        return "buffer(" + this.f12171c + ')';
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: v */
    public void mo7624v(C2557c source, long j6) {
        C2706h.m14205f(source, "source");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.mo7624v(source, j6);
        m13744c();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        C2706h.m14205f(source, "source");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        int write = this.f12172f.write(source);
        m13744c();
        return write;
    }

    @Override // p063i5.InterfaceC2558d
    public InterfaceC2558d write(byte[] source) {
        C2706h.m14205f(source, "source");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.write(source);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d
    public InterfaceC2558d write(byte[] source, int i6, int i7) {
        C2706h.m14205f(source, "source");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.write(source, i6, i7);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d
    public InterfaceC2558d writeByte(int i6) {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.writeByte(i6);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d
    public InterfaceC2558d writeInt(int i6) {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.writeInt(i6);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d
    public InterfaceC2558d writeShort(int i6) {
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.writeShort(i6);
        return m13744c();
    }

    @Override // p063i5.InterfaceC2558d
    /* renamed from: x */
    public InterfaceC2558d mo13700x(String string) {
        C2706h.m14205f(string, "string");
        if (!(!this.f12173g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f12172f.mo13700x(string);
        return m13744c();
    }
}
