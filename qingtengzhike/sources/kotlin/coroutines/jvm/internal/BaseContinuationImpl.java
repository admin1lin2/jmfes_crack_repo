package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.jvm.internal.C2706h;
import p041f4.C2446e;
import p041f4.C2449h;

/* loaded from: classes.dex */
public abstract class BaseContinuationImpl implements InterfaceC2681c<Object>, InterfaceC2692c, Serializable {
    private final InterfaceC2681c<Object> completion;

    public BaseContinuationImpl(InterfaceC2681c<Object> interfaceC2681c) {
        this.completion = interfaceC2681c;
    }

    public InterfaceC2681c<C2449h> create(Object obj, InterfaceC2681c<?> completion) {
        C2706h.m14205f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public InterfaceC2681c<C2449h> create(InterfaceC2681c<?> completion) {
        C2706h.m14205f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC2692c
    public InterfaceC2692c getCallerFrame() {
        InterfaceC2681c<Object> interfaceC2681c = this.completion;
        if (interfaceC2681c instanceof InterfaceC2692c) {
            return (InterfaceC2692c) interfaceC2681c;
        }
        return null;
    }

    public final InterfaceC2681c<Object> getCompletion() {
        return this.completion;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public abstract /* synthetic */ CoroutineContext getContext();

    public StackTraceElement getStackTraceElement() {
        return C2694e.m14186d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.InterfaceC2681c
    public final void resumeWith(Object obj) {
        Object invokeSuspend;
        Object m14176d;
        InterfaceC2681c interfaceC2681c = this;
        while (true) {
            C2695f.m14188b(interfaceC2681c);
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) interfaceC2681c;
            InterfaceC2681c interfaceC2681c2 = baseContinuationImpl.completion;
            C2706h.m14202c(interfaceC2681c2);
            try {
                invokeSuspend = baseContinuationImpl.invokeSuspend(obj);
                m14176d = C2689b.m14176d();
            } catch (Throwable th) {
                Result.C2639a c2639a = Result.Companion;
                obj = Result.m17391constructorimpl(C2446e.m13274a(th));
            }
            if (invokeSuspend == m14176d) {
                return;
            }
            obj = Result.m17391constructorimpl(invokeSuspend);
            baseContinuationImpl.releaseIntercepted();
            if (!(interfaceC2681c2 instanceof BaseContinuationImpl)) {
                interfaceC2681c2.resumeWith(obj);
                return;
            }
            interfaceC2681c = interfaceC2681c2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
