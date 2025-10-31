package p063i5;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C2706h;

/* renamed from: i5.j */
/* loaded from: classes.dex */
public final class C2564j implements InterfaceC2577w {

    /* renamed from: c */
    private final InterfaceC2559e f12159c;

    /* renamed from: f */
    private final Inflater f12160f;

    /* renamed from: g */
    private int f12161g;

    /* renamed from: h */
    private boolean f12162h;

    public C2564j(InterfaceC2559e source, Inflater inflater) {
        C2706h.m14205f(source, "source");
        C2706h.m14205f(inflater, "inflater");
        this.f12159c = source;
        this.f12160f = inflater;
    }

    /* renamed from: g */
    private final void m13718g() {
        int i6 = this.f12161g;
        if (i6 == 0) {
            return;
        }
        int remaining = i6 - this.f12160f.getRemaining();
        this.f12161g -= remaining;
        this.f12159c.skip(remaining);
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return this.f12159c.mo7618b();
    }

    /* renamed from: c */
    public final long m13719c(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(!this.f12162h)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j6 == 0) {
            return 0L;
        }
        try {
            C2573s m13668M = sink.m13668M(1);
            int min = (int) Math.min(j6, 8192 - m13668M.f12181c);
            m13720f();
            int inflate = this.f12160f.inflate(m13668M.f12179a, m13668M.f12181c, min);
            m13718g();
            if (inflate > 0) {
                m13668M.f12181c += inflate;
                long j7 = inflate;
                sink.m13665J(sink.size() + j7);
                return j7;
            }
            if (m13668M.f12180b == m13668M.f12181c) {
                sink.f12142c = m13668M.m13751b();
                C2574t.m13757b(m13668M);
            }
            return 0L;
        } catch (DataFormatException e6) {
            throw new IOException(e6);
        }
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12162h) {
            return;
        }
        this.f12160f.end();
        this.f12162h = true;
        this.f12159c.close();
    }

    /* renamed from: f */
    public final boolean m13720f() {
        if (!this.f12160f.needsInput()) {
            return false;
        }
        if (this.f12159c.mo13690m()) {
            return true;
        }
        C2573s c2573s = this.f12159c.mo13681a().f12142c;
        C2706h.m14202c(c2573s);
        int i6 = c2573s.f12181c;
        int i7 = c2573s.f12180b;
        int i8 = i6 - i7;
        this.f12161g = i8;
        this.f12160f.setInput(c2573s.f12179a, i7, i8);
        return false;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: k */
    public long mo7622k(C2557c sink, long j6) {
        C2706h.m14205f(sink, "sink");
        do {
            long m13719c = m13719c(sink, j6);
            if (m13719c > 0) {
                return m13719c;
            }
            if (this.f12160f.finished() || this.f12160f.needsDictionary()) {
                return -1L;
            }
        } while (!this.f12159c.mo13690m());
        throw new EOFException("source exhausted prematurely");
    }
}
