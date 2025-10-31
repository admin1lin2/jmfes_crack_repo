package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.C2790f;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
final class DistinctFlowImpl<T> implements InterfaceC2776a<T> {

    /* renamed from: c */
    private final InterfaceC2776a<T> f12541c;

    /* renamed from: f */
    public final InterfaceC3031l<T, Object> f12542f;

    /* renamed from: g */
    public final InterfaceC3035p<Object, Object, Boolean> f12543g;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(InterfaceC2776a<? extends T> interfaceC2776a, InterfaceC3031l<? super T, ? extends Object> interfaceC3031l, InterfaceC3035p<Object, Object, Boolean> interfaceC3035p) {
        this.f12541c = interfaceC2776a;
        this.f12542f = interfaceC3031l;
        this.f12543g = interfaceC3035p;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2776a
    /* renamed from: a */
    public Object mo6689a(InterfaceC2777b<? super T> interfaceC2777b, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        Object m14176d;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) C2790f.f12578a;
        Object mo6689a = this.f12541c.mo6689a(new DistinctFlowImpl$collect$2(this, ref$ObjectRef, interfaceC2777b), interfaceC2681c);
        m14176d = C2689b.m14176d();
        return mo6689a == m14176d ? mo6689a : C2449h.f11828a;
    }
}
