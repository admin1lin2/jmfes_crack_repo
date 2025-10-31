package p065j0;

import androidx.lifecycle.AbstractC0974c0;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;

/* renamed from: j0.f */
/* loaded from: classes.dex */
public final class C2590f<T extends AbstractC0974c0> {

    /* renamed from: a */
    private final Class<T> f12201a;

    /* renamed from: b */
    private final InterfaceC3031l<AbstractC2585a, T> f12202b;

    /* JADX WARN: Multi-variable type inference failed */
    public C2590f(Class<T> clazz, InterfaceC3031l<? super AbstractC2585a, ? extends T> initializer) {
        C2706h.m14205f(clazz, "clazz");
        C2706h.m14205f(initializer, "initializer");
        this.f12201a = clazz;
        this.f12202b = initializer;
    }

    /* renamed from: a */
    public final Class<T> m13769a() {
        return this.f12201a;
    }

    /* renamed from: b */
    public final InterfaceC3031l<AbstractC2585a, T> m13770b() {
        return this.f12202b;
    }
}
