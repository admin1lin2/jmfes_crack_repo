package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;

@InterfaceC2693d(m14178c = "kotlinx.coroutines.flow.SharedFlowImpl", m14179f = "SharedFlow.kt", m14180l = {373, 380, 383}, m14181m = "collect$suspendImpl")
/* loaded from: classes.dex */
final class SharedFlowImpl$collect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedFlowImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedFlowImpl$collect$1(SharedFlowImpl<T> sharedFlowImpl, InterfaceC2681c<? super SharedFlowImpl$collect$1> interfaceC2681c) {
        super(interfaceC2681c);
        this.this$0 = sharedFlowImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SharedFlowImpl.m14512x(this.this$0, null, this);
    }
}
