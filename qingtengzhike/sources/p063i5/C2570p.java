package p063i5;

import java.io.OutputStream;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.p */
/* loaded from: classes.dex */
final class C2570p implements InterfaceC2575u {

    /* renamed from: c */
    private final OutputStream f12169c;

    /* renamed from: f */
    private final C2578x f12170f;

    public C2570p(OutputStream out, C2578x timeout) {
        C2706h.m14205f(out, "out");
        C2706h.m14205f(timeout, "timeout");
        this.f12169c = out;
        this.f12170f = timeout;
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: b */
    public C2578x mo7623b() {
        return this.f12170f;
    }

    @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12169c.close();
    }

    @Override // p063i5.InterfaceC2575u, java.io.Flushable
    public void flush() {
        this.f12169c.flush();
    }

    public String toString() {
        return "sink(" + this.f12169c + ')';
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: v */
    public void mo7624v(C2557c source, long j6) {
        C2706h.m14205f(source, "source");
        C2555a.m13621b(source.size(), 0L, j6);
        while (j6 > 0) {
            this.f12170f.mo13710f();
            C2573s c2573s = source.f12142c;
            C2706h.m14202c(c2573s);
            int min = (int) Math.min(j6, c2573s.f12181c - c2573s.f12180b);
            this.f12169c.write(c2573s.f12179a, c2573s.f12180b, min);
            c2573s.f12180b += min;
            long j7 = min;
            j6 -= j7;
            source.m13665J(source.size() - j7);
            if (c2573s.f12180b == c2573s.f12181c) {
                source.f12142c = c2573s.m13751b();
                C2574t.m13757b(c2573s);
            }
        }
    }
}
