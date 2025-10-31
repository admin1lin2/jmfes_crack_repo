package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlinx.coroutines.k1 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2846k1 {
    /* renamed from: a */
    public static final InterfaceC2891u m14737a(InterfaceC2800g1 interfaceC2800g1) {
        return new C2806i1(interfaceC2800g1);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC2891u m14738b(InterfaceC2800g1 interfaceC2800g1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            interfaceC2800g1 = null;
        }
        return C2843j1.m14723a(interfaceC2800g1);
    }

    /* renamed from: c */
    public static final void m14739c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        InterfaceC2800g1 interfaceC2800g1 = (InterfaceC2800g1) coroutineContext.get(InterfaceC2800g1.f12588e);
        if (interfaceC2800g1 == null) {
            return;
        }
        interfaceC2800g1.mo14571s(cancellationException);
    }

    /* renamed from: d */
    public static /* synthetic */ void m14740d(CoroutineContext coroutineContext, CancellationException cancellationException, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            cancellationException = null;
        }
        C2843j1.m14725c(coroutineContext, cancellationException);
    }

    /* renamed from: e */
    public static final void m14741e(CoroutineContext coroutineContext) {
        InterfaceC2800g1 interfaceC2800g1 = (InterfaceC2800g1) coroutineContext.get(InterfaceC2800g1.f12588e);
        if (interfaceC2800g1 == null) {
            return;
        }
        C2843j1.m14728f(interfaceC2800g1);
    }

    /* renamed from: f */
    public static final void m14742f(InterfaceC2800g1 interfaceC2800g1) {
        if (!interfaceC2800g1.isActive()) {
            throw interfaceC2800g1.mo14570q();
        }
    }
}
