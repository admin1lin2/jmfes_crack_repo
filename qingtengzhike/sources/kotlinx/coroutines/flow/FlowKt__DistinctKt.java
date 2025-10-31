package kotlinx.coroutines.flow;

import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
final /* synthetic */ class FlowKt__DistinctKt {

    /* renamed from: a */
    private static final InterfaceC3031l<Object, Object> f12547a = new InterfaceC3031l<Object, Object>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultKeySelector$1
        @Override // p097n4.InterfaceC3031l
        public final Object invoke(Object obj) {
            return obj;
        }
    };

    /* renamed from: b */
    private static final InterfaceC3035p<Object, Object, Boolean> f12548b = new InterfaceC3035p<Object, Object, Boolean>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultAreEquivalent$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p097n4.InterfaceC3035p
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C2706h.m14200a(obj, obj2));
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <T> InterfaceC2776a<T> m14480a(InterfaceC2776a<? extends T> interfaceC2776a) {
        return interfaceC2776a instanceof InterfaceC2795n ? interfaceC2776a : m14481b(interfaceC2776a, f12547a, f12548b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private static final <T> InterfaceC2776a<T> m14481b(InterfaceC2776a<? extends T> interfaceC2776a, InterfaceC3031l<? super T, ? extends Object> interfaceC3031l, InterfaceC3035p<Object, Object, Boolean> interfaceC3035p) {
        if (interfaceC2776a instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) interfaceC2776a;
            if (distinctFlowImpl.f12542f == interfaceC3031l && distinctFlowImpl.f12543g == interfaceC3035p) {
                return interfaceC2776a;
            }
        }
        return new DistinctFlowImpl(interfaceC2776a, interfaceC3031l, interfaceC3035p);
    }
}
