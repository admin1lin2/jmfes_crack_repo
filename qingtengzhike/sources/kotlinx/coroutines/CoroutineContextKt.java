package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.InterfaceC2682d;
import kotlin.coroutines.jvm.internal.InterfaceC2692c;
import kotlin.jvm.internal.Ref$ObjectRef;
import p097n4.InterfaceC3035p;

/* loaded from: classes.dex */
public final class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* renamed from: a */
    private static final CoroutineContext m14448a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z5) {
        boolean m14450c = m14450c(coroutineContext);
        boolean m14450c2 = m14450c(coroutineContext2);
        if (!m14450c && !m14450c2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new InterfaceC3035p<CoroutineContext, CoroutineContext.InterfaceC2677a, CoroutineContext>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.coroutines.CoroutineContext] */
            @Override // p097n4.InterfaceC3035p
            public final CoroutineContext invoke(CoroutineContext coroutineContext4, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                if (!(interfaceC2677a instanceof InterfaceC2756a0)) {
                    return coroutineContext4.plus(interfaceC2677a);
                }
                CoroutineContext.InterfaceC2677a interfaceC2677a2 = ref$ObjectRef.element.get(interfaceC2677a.getKey());
                if (interfaceC2677a2 != null) {
                    Ref$ObjectRef<CoroutineContext> ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = ref$ObjectRef2.element.minusKey(interfaceC2677a.getKey());
                    return coroutineContext4.plus(((InterfaceC2756a0) interfaceC2677a).m14466g(interfaceC2677a2));
                }
                InterfaceC2756a0 interfaceC2756a0 = (InterfaceC2756a0) interfaceC2677a;
                if (z5) {
                    interfaceC2756a0 = interfaceC2756a0.m14467h();
                }
                return coroutineContext4.plus(interfaceC2756a0);
            }
        });
        if (m14450c2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, new InterfaceC3035p<CoroutineContext, CoroutineContext.InterfaceC2677a, CoroutineContext>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // p097n4.InterfaceC3035p
                public final CoroutineContext invoke(CoroutineContext coroutineContext4, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                    return interfaceC2677a instanceof InterfaceC2756a0 ? coroutineContext4.plus(((InterfaceC2756a0) interfaceC2677a).m14467h()) : coroutineContext4.plus(interfaceC2677a);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    /* renamed from: b */
    public static final String m14449b(CoroutineContext coroutineContext) {
        return null;
    }

    /* renamed from: c */
    private static final boolean m14450c(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new InterfaceC3035p<Boolean, CoroutineContext.InterfaceC2677a, Boolean>() { // from class: kotlinx.coroutines.CoroutineContextKt$hasCopyableElements$1
            public final Boolean invoke(boolean z5, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                return Boolean.valueOf(z5 || (interfaceC2677a instanceof InterfaceC2756a0));
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                return invoke(bool.booleanValue(), interfaceC2677a);
            }
        })).booleanValue();
    }

    /* renamed from: d */
    public static final CoroutineContext m14451d(InterfaceC2769e0 interfaceC2769e0, CoroutineContext coroutineContext) {
        CoroutineContext m14448a = m14448a(interfaceC2769e0.mo5224e(), coroutineContext, true);
        return (m14448a == C2857o0.m14851a() || m14448a.get(InterfaceC2682d.f12426b) != null) ? m14448a : m14448a.plus(C2857o0.m14851a());
    }

    /* renamed from: e */
    public static final C2905y1<?> m14452e(InterfaceC2692c interfaceC2692c) {
        while (!(interfaceC2692c instanceof C2845k0) && (interfaceC2692c = interfaceC2692c.getCallerFrame()) != null) {
            if (interfaceC2692c instanceof C2905y1) {
                return (C2905y1) interfaceC2692c;
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final C2905y1<?> m14453f(InterfaceC2681c<?> interfaceC2681c, CoroutineContext coroutineContext, Object obj) {
        if (!(interfaceC2681c instanceof InterfaceC2692c)) {
            return null;
        }
        if (!(coroutineContext.get(C2908z1.f12765c) != null)) {
            return null;
        }
        C2905y1<?> m14452e = m14452e((InterfaceC2692c) interfaceC2681c);
        if (m14452e != null) {
            m14452e.m14960z0(coroutineContext, obj);
        }
        return m14452e;
    }
}
