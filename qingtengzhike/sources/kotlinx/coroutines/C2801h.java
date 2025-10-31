package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: kotlinx.coroutines.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C2801h {
    /* renamed from: a */
    public static final InterfaceC2800g1 m14578a(InterfaceC2769e0 interfaceC2769e0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, InterfaceC3035p<? super InterfaceC2769e0, ? super InterfaceC2681c<? super C2449h>, ? extends Object> interfaceC3035p) {
        CoroutineContext m14451d = CoroutineContextKt.m14451d(interfaceC2769e0, coroutineContext);
        AbstractC2755a c2858o1 = coroutineStart.isLazy() ? new C2858o1(m14451d, interfaceC3035p) : new C2893u1(m14451d, true);
        c2858o1.m14465w0(coroutineStart, c2858o1, interfaceC3035p);
        return c2858o1;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC2800g1 m14579b(InterfaceC2769e0 interfaceC2769e0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, InterfaceC3035p interfaceC3035p, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i6 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return C2798g.m14563a(interfaceC2769e0, coroutineContext, coroutineStart, interfaceC3035p);
    }
}
