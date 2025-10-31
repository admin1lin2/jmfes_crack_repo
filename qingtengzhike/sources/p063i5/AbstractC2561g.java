package p063i5;

import kotlin.jvm.internal.C2706h;

/* renamed from: i5.g */
/* loaded from: classes.dex */
public abstract class AbstractC2561g implements InterfaceC2577w {

    /* renamed from: c */
    private final InterfaceC2577w f12152c;

    public AbstractC2561g(InterfaceC2577w delegate) {
        C2706h.m14205f(delegate, "delegate");
        this.f12152c = delegate;
    }

    @Override // p063i5.InterfaceC2577w
    /* renamed from: b */
    public C2578x mo7618b() {
        return this.f12152c.mo7618b();
    }

    /* renamed from: c */
    public final InterfaceC2577w m13704c() {
        return this.f12152c;
    }

    @Override // p063i5.InterfaceC2577w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12152c.close();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f12152c + ')';
    }
}
