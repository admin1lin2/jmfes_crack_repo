package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2682d;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
public interface CoroutineContext {

    public static final class DefaultImpls {
        /* renamed from: a */
        public static CoroutineContext m14155a(CoroutineContext coroutineContext, CoroutineContext context) {
            C2706h.m14205f(context, "context");
            return context == EmptyCoroutineContext.INSTANCE ? coroutineContext : (CoroutineContext) context.fold(coroutineContext, new InterfaceC3035p<CoroutineContext, InterfaceC2677a, CoroutineContext>() { // from class: kotlin.coroutines.CoroutineContext$plus$1
                @Override // p097n4.InterfaceC3035p
                public final CoroutineContext invoke(CoroutineContext acc, CoroutineContext.InterfaceC2677a element) {
                    CombinedContext combinedContext;
                    C2706h.m14205f(acc, "acc");
                    C2706h.m14205f(element, "element");
                    CoroutineContext minusKey = acc.minusKey(element.getKey());
                    EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                    if (minusKey == emptyCoroutineContext) {
                        return element;
                    }
                    InterfaceC2682d.b bVar = InterfaceC2682d.f12426b;
                    InterfaceC2682d interfaceC2682d = (InterfaceC2682d) minusKey.get(bVar);
                    if (interfaceC2682d == null) {
                        combinedContext = new CombinedContext(minusKey, element);
                    } else {
                        CoroutineContext minusKey2 = minusKey.minusKey(bVar);
                        if (minusKey2 == emptyCoroutineContext) {
                            return new CombinedContext(element, interfaceC2682d);
                        }
                        combinedContext = new CombinedContext(new CombinedContext(minusKey2, element), interfaceC2682d);
                    }
                    return combinedContext;
                }
            });
        }
    }

    /* renamed from: kotlin.coroutines.CoroutineContext$a */
    public interface InterfaceC2677a extends CoroutineContext {

        /* renamed from: kotlin.coroutines.CoroutineContext$a$a */
        public static final class a {
            /* renamed from: a */
            public static <R> R m14156a(InterfaceC2677a interfaceC2677a, R r5, InterfaceC3035p<? super R, ? super InterfaceC2677a, ? extends R> operation) {
                C2706h.m14205f(operation, "operation");
                return operation.invoke(r5, interfaceC2677a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: b */
            public static <E extends InterfaceC2677a> E m14157b(InterfaceC2677a interfaceC2677a, InterfaceC2678b<E> key) {
                C2706h.m14205f(key, "key");
                if (!C2706h.m14200a(interfaceC2677a.getKey(), key)) {
                    return null;
                }
                C2706h.m14203d(interfaceC2677a, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return interfaceC2677a;
            }

            /* renamed from: c */
            public static CoroutineContext m14158c(InterfaceC2677a interfaceC2677a, InterfaceC2678b<?> key) {
                C2706h.m14205f(key, "key");
                return C2706h.m14200a(interfaceC2677a.getKey(), key) ? EmptyCoroutineContext.INSTANCE : interfaceC2677a;
            }

            /* renamed from: d */
            public static CoroutineContext m14159d(InterfaceC2677a interfaceC2677a, CoroutineContext context) {
                C2706h.m14205f(context, "context");
                return DefaultImpls.m14155a(interfaceC2677a, context);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        <E extends InterfaceC2677a> E get(InterfaceC2678b<E> interfaceC2678b);

        InterfaceC2678b<?> getKey();
    }

    /* renamed from: kotlin.coroutines.CoroutineContext$b */
    public interface InterfaceC2678b<E extends InterfaceC2677a> {
    }

    <R> R fold(R r5, InterfaceC3035p<? super R, ? super InterfaceC2677a, ? extends R> interfaceC3035p);

    <E extends InterfaceC2677a> E get(InterfaceC2678b<E> interfaceC2678b);

    CoroutineContext minusKey(InterfaceC2678b<?> interfaceC2678b);

    CoroutineContext plus(CoroutineContext coroutineContext);
}
