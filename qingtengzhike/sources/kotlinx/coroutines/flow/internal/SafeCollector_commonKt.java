package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC2800g1;
import kotlinx.coroutines.internal.C2838x;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
public final class SafeCollector_commonKt {
    /* renamed from: a */
    public static final void m14537a(final SafeCollector<?> safeCollector, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new InterfaceC3035p<Integer, CoroutineContext.InterfaceC2677a, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$checkContext$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final Integer invoke(int i6, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                CoroutineContext.InterfaceC2678b<?> key = interfaceC2677a.getKey();
                CoroutineContext.InterfaceC2677a interfaceC2677a2 = safeCollector.collectContext.get(key);
                if (key != InterfaceC2800g1.f12588e) {
                    return Integer.valueOf(interfaceC2677a != interfaceC2677a2 ? Integer.MIN_VALUE : i6 + 1);
                }
                InterfaceC2800g1 interfaceC2800g1 = (InterfaceC2800g1) interfaceC2677a2;
                InterfaceC2800g1 m14538b = SafeCollector_commonKt.m14538b((InterfaceC2800g1) interfaceC2677a, interfaceC2800g1);
                if (m14538b == interfaceC2800g1) {
                    if (interfaceC2800g1 != null) {
                        i6++;
                    }
                    return Integer.valueOf(i6);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + m14538b + ", expected child of " + interfaceC2800g1 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                return invoke(num.intValue(), interfaceC2677a);
            }
        })).intValue() == safeCollector.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* renamed from: b */
    public static final InterfaceC2800g1 m14538b(InterfaceC2800g1 interfaceC2800g1, InterfaceC2800g1 interfaceC2800g12) {
        while (interfaceC2800g1 != null) {
            if (interfaceC2800g1 == interfaceC2800g12 || !(interfaceC2800g1 instanceof C2838x)) {
                return interfaceC2800g1;
            }
            interfaceC2800g1 = ((C2838x) interfaceC2800g1).m14721x0();
        }
        return null;
    }
}
