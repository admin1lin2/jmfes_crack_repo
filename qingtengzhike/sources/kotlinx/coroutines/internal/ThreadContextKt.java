package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.InterfaceC2896v1;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
public final class ThreadContextKt {

    /* renamed from: a */
    public static final C2840z f12600a = new C2840z("NO_THREAD_ELEMENTS");

    /* renamed from: b */
    private static final InterfaceC3035p<Object, CoroutineContext.InterfaceC2677a, Object> f12601b = new InterfaceC3035p<Object, CoroutineContext.InterfaceC2677a, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // p097n4.InterfaceC3035p
        public final Object invoke(Object obj, CoroutineContext.InterfaceC2677a interfaceC2677a) {
            if (!(interfaceC2677a instanceof InterfaceC2896v1)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int intValue = num == null ? 1 : num.intValue();
            return intValue == 0 ? interfaceC2677a : Integer.valueOf(intValue + 1);
        }
    };

    /* renamed from: c */
    private static final InterfaceC3035p<InterfaceC2896v1<?>, CoroutineContext.InterfaceC2677a, InterfaceC2896v1<?>> f12602c = new InterfaceC3035p<InterfaceC2896v1<?>, CoroutineContext.InterfaceC2677a, InterfaceC2896v1<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // p097n4.InterfaceC3035p
        public final InterfaceC2896v1<?> invoke(InterfaceC2896v1<?> interfaceC2896v1, CoroutineContext.InterfaceC2677a interfaceC2677a) {
            if (interfaceC2896v1 != null) {
                return interfaceC2896v1;
            }
            if (interfaceC2677a instanceof InterfaceC2896v1) {
                return (InterfaceC2896v1) interfaceC2677a;
            }
            return null;
        }
    };

    /* renamed from: d */
    private static final InterfaceC3035p<C2820f0, CoroutineContext.InterfaceC2677a, C2820f0> f12603d = new InterfaceC3035p<C2820f0, CoroutineContext.InterfaceC2677a, C2820f0>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // p097n4.InterfaceC3035p
        public final C2820f0 invoke(C2820f0 c2820f0, CoroutineContext.InterfaceC2677a interfaceC2677a) {
            if (interfaceC2677a instanceof InterfaceC2896v1) {
                InterfaceC2896v1<?> interfaceC2896v1 = (InterfaceC2896v1) interfaceC2677a;
                c2820f0.m14667a(interfaceC2896v1, interfaceC2896v1.m14948y(c2820f0.f12619a));
            }
            return c2820f0;
        }
    };

    /* renamed from: a */
    public static final void m14615a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f12600a) {
            return;
        }
        if (obj instanceof C2820f0) {
            ((C2820f0) obj).m14668b(coroutineContext);
            return;
        }
        Object fold = coroutineContext.fold(null, f12602c);
        if (fold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((InterfaceC2896v1) fold).m14947j(coroutineContext, obj);
    }

    /* renamed from: b */
    public static final Object m14616b(CoroutineContext coroutineContext) {
        Object fold = coroutineContext.fold(0, f12601b);
        C2706h.m14202c(fold);
        return fold;
    }

    /* renamed from: c */
    public static final Object m14617c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = m14616b(coroutineContext);
        }
        return obj == 0 ? f12600a : obj instanceof Integer ? coroutineContext.fold(new C2820f0(coroutineContext, ((Number) obj).intValue()), f12603d) : ((InterfaceC2896v1) obj).m14948y(coroutineContext);
    }
}
