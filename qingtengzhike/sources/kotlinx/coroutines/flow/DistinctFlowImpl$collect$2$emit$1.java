package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;

@InterfaceC2693d(m14178c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m14179f = "Distinct.kt", m14180l = {81}, m14181m = "emit")
/* loaded from: classes.dex */
final class DistinctFlowImpl$collect$2$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DistinctFlowImpl$collect$2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DistinctFlowImpl$collect$2$emit$1(DistinctFlowImpl$collect$2<? super T> distinctFlowImpl$collect$2, InterfaceC2681c<? super DistinctFlowImpl$collect$2$emit$1> interfaceC2681c) {
        super(interfaceC2681c);
        this.this$0 = distinctFlowImpl$collect$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
