package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import p041f4.C2443b;

/* renamed from: kotlinx.coroutines.d0 */
/* loaded from: classes.dex */
public final class C2766d0 {
    /* renamed from: a */
    public static final void m14472a(CoroutineContext coroutineContext, Throwable th) {
        try {
            InterfaceC2760b0 interfaceC2760b0 = (InterfaceC2760b0) coroutineContext.get(InterfaceC2760b0.f12530d);
            if (interfaceC2760b0 == null) {
                C2763c0.m14470a(coroutineContext, th);
            } else {
                interfaceC2760b0.handleException(coroutineContext, th);
            }
        } catch (Throwable th2) {
            C2763c0.m14470a(coroutineContext, m14473b(th, th2));
        }
    }

    /* renamed from: b */
    public static final Throwable m14473b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        C2443b.m13273a(runtimeException, th);
        return runtimeException;
    }
}
