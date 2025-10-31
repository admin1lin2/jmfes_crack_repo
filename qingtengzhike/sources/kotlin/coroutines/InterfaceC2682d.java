package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.coroutines.d */
/* loaded from: classes.dex */
public interface InterfaceC2682d extends CoroutineContext.InterfaceC2677a {

    /* renamed from: b */
    public static final b f12426b = b.f12427c;

    /* renamed from: kotlin.coroutines.d$a */
    public static final class a {
        /* renamed from: a */
        public static <E extends CoroutineContext.InterfaceC2677a> E m14164a(InterfaceC2682d interfaceC2682d, CoroutineContext.InterfaceC2678b<E> key) {
            C2706h.m14205f(key, "key");
            if (!(key instanceof AbstractC2680b)) {
                if (InterfaceC2682d.f12426b != key) {
                    return null;
                }
                C2706h.m14203d(interfaceC2682d, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC2682d;
            }
            AbstractC2680b abstractC2680b = (AbstractC2680b) key;
            if (!abstractC2680b.m14160a(interfaceC2682d.getKey())) {
                return null;
            }
            E e6 = (E) abstractC2680b.m14161b(interfaceC2682d);
            if (e6 instanceof CoroutineContext.InterfaceC2677a) {
                return e6;
            }
            return null;
        }

        /* renamed from: b */
        public static CoroutineContext m14165b(InterfaceC2682d interfaceC2682d, CoroutineContext.InterfaceC2678b<?> key) {
            C2706h.m14205f(key, "key");
            if (!(key instanceof AbstractC2680b)) {
                return InterfaceC2682d.f12426b == key ? EmptyCoroutineContext.INSTANCE : interfaceC2682d;
            }
            AbstractC2680b abstractC2680b = (AbstractC2680b) key;
            return (!abstractC2680b.m14160a(interfaceC2682d.getKey()) || abstractC2680b.m14161b(interfaceC2682d) == null) ? interfaceC2682d : EmptyCoroutineContext.INSTANCE;
        }
    }

    /* renamed from: kotlin.coroutines.d$b */
    public static final class b implements CoroutineContext.InterfaceC2678b<InterfaceC2682d> {

        /* renamed from: c */
        static final /* synthetic */ b f12427c = new b();

        private b() {
        }
    }

    /* renamed from: c */
    void mo14162c(InterfaceC2681c<?> interfaceC2681c);

    /* renamed from: f */
    <T> InterfaceC2681c<T> mo14163f(InterfaceC2681c<? super T> interfaceC2681c);
}
