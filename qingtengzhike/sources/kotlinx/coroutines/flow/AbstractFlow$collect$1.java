package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2693d;

@InterfaceC2693d(m14178c = "kotlinx.coroutines.flow.AbstractFlow", m14179f = "Flow.kt", m14180l = {230}, m14181m = "collect")
/* loaded from: classes.dex */
final class AbstractFlow$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractFlow$collect$1(AbstractFlow<T> abstractFlow, InterfaceC2681c<? super AbstractFlow$collect$1> interfaceC2681c) {
        super(interfaceC2681c);
        this.this$0 = abstractFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo6689a(null, this);
    }
}
