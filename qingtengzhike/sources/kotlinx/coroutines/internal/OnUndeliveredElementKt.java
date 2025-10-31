package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2766d0;
import p041f4.C2443b;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* loaded from: classes.dex */
public final class OnUndeliveredElementKt {
    /* renamed from: a */
    public static final <E> InterfaceC3031l<Throwable, C2449h> m14611a(final InterfaceC3031l<? super E, C2449h> interfaceC3031l, final E e6, final CoroutineContext coroutineContext) {
        return new InterfaceC3031l<Throwable, C2449h>() { // from class: kotlinx.coroutines.internal.OnUndeliveredElementKt$bindCancellationFun$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // p097n4.InterfaceC3031l
            public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
                invoke2(th);
                return C2449h.f11828a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                OnUndeliveredElementKt.m14612b(interfaceC3031l, e6, coroutineContext);
            }
        };
    }

    /* renamed from: b */
    public static final <E> void m14612b(InterfaceC3031l<? super E, C2449h> interfaceC3031l, E e6, CoroutineContext coroutineContext) {
        UndeliveredElementException m14613c = m14613c(interfaceC3031l, e6, null);
        if (m14613c == null) {
            return;
        }
        C2766d0.m14472a(coroutineContext, m14613c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <E> UndeliveredElementException m14613c(InterfaceC3031l<? super E, C2449h> interfaceC3031l, E e6, UndeliveredElementException undeliveredElementException) {
        try {
            interfaceC3031l.invoke(e6);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(C2706h.m14211l("Exception in undelivered element handler for ", e6), th);
            }
            C2443b.m13273a(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }

    /* renamed from: d */
    public static /* synthetic */ UndeliveredElementException m14614d(InterfaceC3031l interfaceC3031l, Object obj, UndeliveredElementException undeliveredElementException, int i6, Object obj2) {
        if ((i6 & 2) != 0) {
            undeliveredElementException = null;
        }
        return m14613c(interfaceC3031l, obj, undeliveredElementException);
    }
}
