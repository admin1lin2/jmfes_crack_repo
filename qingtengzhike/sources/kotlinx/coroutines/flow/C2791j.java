package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.flow.j */
/* loaded from: classes.dex */
final class C2791j<T> extends AbstractFlow<T> {

    /* renamed from: c */
    private final InterfaceC3035p<InterfaceC2777b<? super T>, InterfaceC2681c<? super C2449h>, Object> f12581c;

    /* JADX WARN: Multi-variable type inference failed */
    public C2791j(InterfaceC3035p<? super InterfaceC2777b<? super T>, ? super InterfaceC2681c<? super C2449h>, ? extends Object> interfaceC3035p) {
        this.f12581c = interfaceC3035p;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    /* renamed from: b */
    public Object mo14479b(InterfaceC2777b<? super T> interfaceC2777b, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        Object m14176d;
        Object invoke = this.f12581c.invoke(interfaceC2777b, interfaceC2681c);
        m14176d = C2689b.m14176d();
        return invoke == m14176d ? invoke : C2449h.f11828a;
    }
}
