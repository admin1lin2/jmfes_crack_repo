package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;

@InterfaceC2693d(m14178c = "kotlinx.coroutines.flow.StateFlowImpl", m14179f = "StateFlow.kt", m14180l = {386, 398, 403}, m14181m = "collect")
/* loaded from: classes.dex */
final class StateFlowImpl$collect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StateFlowImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StateFlowImpl$collect$1(StateFlowImpl<T> stateFlowImpl, InterfaceC2681c<? super StateFlowImpl$collect$1> interfaceC2681c) {
        super(interfaceC2681c);
        this.this$0 = stateFlowImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo6689a(null, this);
    }
}
