package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.C2706h;

/* renamed from: kotlin.coroutines.jvm.internal.g */
/* loaded from: classes.dex */
final class C2696g {

    /* renamed from: a */
    public static final C2696g f12432a = new C2696g();

    /* renamed from: b */
    private static final a f12433b = new a(null, null, null);

    /* renamed from: c */
    private static a f12434c;

    /* renamed from: kotlin.coroutines.jvm.internal.g$a */
    private static final class a {

        /* renamed from: a */
        public final Method f12435a;

        /* renamed from: b */
        public final Method f12436b;

        /* renamed from: c */
        public final Method f12437c;

        public a(Method method, Method method2, Method method3) {
            this.f12435a = method;
            this.f12436b = method2;
            this.f12437c = method3;
        }
    }

    private C2696g() {
    }

    /* renamed from: a */
    private final a m14190a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f12434c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f12433b;
            f12434c = aVar2;
            return aVar2;
        }
    }

    /* renamed from: b */
    public final String m14191b(BaseContinuationImpl continuation) {
        C2706h.m14205f(continuation, "continuation");
        a aVar = f12434c;
        if (aVar == null) {
            aVar = m14190a(continuation);
        }
        if (aVar == f12433b) {
            return null;
        }
        Method method = aVar.f12435a;
        Object invoke = method != null ? method.invoke(continuation.getClass(), new Object[0]) : null;
        if (invoke == null) {
            return null;
        }
        Method method2 = aVar.f12436b;
        Object invoke2 = method2 != null ? method2.invoke(invoke, new Object[0]) : null;
        if (invoke2 == null) {
            return null;
        }
        Method method3 = aVar.f12437c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            return (String) invoke3;
        }
        return null;
    }
}
