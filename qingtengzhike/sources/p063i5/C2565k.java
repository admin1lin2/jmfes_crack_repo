package p063i5;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.k */
/* loaded from: classes.dex */
class C2565k implements InterfaceC2577w {

    /* renamed from: c */
    private final InputStream f12163c;

    /* renamed from: f */
    private final C2578x f12164f;

    public C2565k(InputStream input, C2578x timeout) {
        C2706h.m14205f(input, "input");
        C2706h.m14205f(timeout, "timeout");
        this.f12163c = input;
        this.f12164f = timeout;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return this.f12164f;
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12163c.close();
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: k */
    public long mo7622k(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        if (j6 == 0) {
            return 0L;
        }
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        try {
            this.f12164f.mo13710f();
            C2573s m13668M = sink.m13668M(1);
            int read = this.f12163c.read(m13668M.f12179a, m13668M.f12181c, (int) Math.min(j6, 8192 - m13668M.f12181c));
            if (read != -1) {
                m13668M.f12181c += read;
                long j7 = read;
                sink.m13665J(sink.size() + j7);
                return j7;
            }
            if (m13668M.f12180b != m13668M.f12181c) {
                return -1L;
            }
            sink.f12142c = m13668M.m13751b();
            C2574t.m13757b(m13668M);
            return -1L;
        } catch (AssertionError e6) {
            if (C2566l.m13723c(e6)) {
                throw new IOException(e6);
            }
            throw e6;
        }
    }

    public String toString() {
        return "source(" + this.f12163c + ')';
    }
}
