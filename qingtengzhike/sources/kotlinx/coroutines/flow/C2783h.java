package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.InterfaceC2800g1;

/* renamed from: kotlinx.coroutines.flow.h */
/* loaded from: classes.dex */
final class C2783h<T> implements InterfaceC2792k<T>, InterfaceC2776a {

    /* renamed from: c */
    private final InterfaceC2800g1 f12565c;

    /* renamed from: f */
    private final /* synthetic */ InterfaceC2792k<T> f12566f;

    /* JADX WARN: Multi-variable type inference failed */
    public C2783h(InterfaceC2792k<? extends T> interfaceC2792k, InterfaceC2800g1 interfaceC2800g1) {
        this.f12565c = interfaceC2800g1;
        this.f12566f = interfaceC2792k;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2792k, kotlinx.coroutines.flow.InterfaceC2776a
    /* renamed from: a */
    public Object mo6689a(InterfaceC2777b<? super T> interfaceC2777b, InterfaceC2681c<?> interfaceC2681c) {
        return this.f12566f.mo6689a(interfaceC2777b, interfaceC2681c);
    }
}
