package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.u1 */
/* loaded from: classes.dex */
class C2893u1 extends AbstractC2755a<C2449h> {
    public C2893u1(CoroutineContext coroutineContext, boolean z5) {
        super(coroutineContext, true, z5);
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: Q */
    protected boolean mo14815Q(Throwable th) {
        C2766d0.m14472a(getContext(), th);
        return true;
    }
}
