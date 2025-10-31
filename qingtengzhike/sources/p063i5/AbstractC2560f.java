package p063i5;

import kotlin.jvm.internal.C2706h;

/* renamed from: i5.f */
/* loaded from: classes.dex */
public abstract class AbstractC2560f implements InterfaceC2575u {

    /* renamed from: c */
    private final InterfaceC2575u f12151c;

    public AbstractC2560f(InterfaceC2575u delegate) {
        C2706h.m14205f(delegate, "delegate");
        this.f12151c = delegate;
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: b */
    public C2578x mo7623b() {
        return this.f12151c.mo7623b();
    }

    @Override // p063i5.InterfaceC2575u, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12151c.close();
    }

    @Override // p063i5.InterfaceC2575u, java.io.Flushable
    public void flush() {
        this.f12151c.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f12151c + ')';
    }

    @Override // p063i5.InterfaceC2575u
    /* renamed from: v */
    public void mo7624v(C2557c source, long j6) {
        C2706h.m14205f(source, "source");
        this.f12151c.mo7624v(source, j6);
    }
}
