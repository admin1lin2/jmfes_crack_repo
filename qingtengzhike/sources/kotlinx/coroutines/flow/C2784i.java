package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlinx.coroutines.InterfaceC2800g1;

/* renamed from: kotlinx.coroutines.flow.i */
/* loaded from: classes.dex */
final class C2784i<T> implements InterfaceC2795n<T>, InterfaceC2776a {

    /* renamed from: c */
    private final InterfaceC2800g1 f12567c;

    /* renamed from: f */
    private final /* synthetic */ InterfaceC2795n<T> f12568f;

    /* JADX WARN: Multi-variable type inference failed */
    public C2784i(InterfaceC2795n<? extends T> interfaceC2795n, InterfaceC2800g1 interfaceC2800g1) {
        this.f12567c = interfaceC2800g1;
        this.f12568f = interfaceC2795n;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2792k, kotlinx.coroutines.flow.InterfaceC2776a
    /* renamed from: a */
    public Object mo6689a(InterfaceC2777b<? super T> interfaceC2777b, InterfaceC2681c<?> interfaceC2681c) {
        return this.f12568f.mo6689a(interfaceC2777b, interfaceC2681c);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2795n
    public T getValue() {
        return this.f12568f.getValue();
    }
}
