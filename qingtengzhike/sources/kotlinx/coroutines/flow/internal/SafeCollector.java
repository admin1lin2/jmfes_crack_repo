package kotlinx.coroutines.flow.internal;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.InterfaceC2692c;
import kotlin.jvm.internal.C2706h;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.C2843j1;
import kotlinx.coroutines.flow.InterfaceC2777b;
import p041f4.C2449h;
import p097n4.InterfaceC3035p;
import p097n4.InterfaceC3036q;

/* loaded from: classes.dex */
public final class SafeCollector<T> extends ContinuationImpl implements InterfaceC2777b<T> {
    public final CoroutineContext collectContext;
    public final int collectContextSize;
    public final InterfaceC2777b<T> collector;
    private InterfaceC2681c<? super C2449h> completion;
    private CoroutineContext lastEmissionContext;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector(InterfaceC2777b<? super T> interfaceC2777b, CoroutineContext coroutineContext) {
        super(C2789e.f12576c, EmptyCoroutineContext.INSTANCE);
        this.collector = interfaceC2777b;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, new InterfaceC3035p<Integer, CoroutineContext.InterfaceC2677a, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector$collectContextSize$1
            public final Integer invoke(int i6, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                return Integer.valueOf(i6 + 1);
            }

            @Override // p097n4.InterfaceC3035p
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, CoroutineContext.InterfaceC2677a interfaceC2677a) {
                return invoke(num.intValue(), interfaceC2677a);
            }
        })).intValue();
    }

    /* renamed from: e */
    private final void m14533e(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, T t5) {
        if (coroutineContext2 instanceof C2788d) {
            m14535g((C2788d) coroutineContext2, t5);
        }
        SafeCollector_commonKt.m14537a(this, coroutineContext);
    }

    /* renamed from: f */
    private final Object m14534f(InterfaceC2681c<? super C2449h> interfaceC2681c, T t5) {
        InterfaceC3036q interfaceC3036q;
        Object m14176d;
        CoroutineContext context = interfaceC2681c.getContext();
        C2843j1.m14727e(context);
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != context) {
            m14533e(context, coroutineContext, t5);
            this.lastEmissionContext = context;
        }
        this.completion = interfaceC2681c;
        interfaceC3036q = SafeCollectorKt.f12569a;
        Object invoke = interfaceC3036q.invoke(this.collector, t5, this);
        m14176d = C2689b.m14176d();
        if (!C2706h.m14200a(invoke, m14176d)) {
            this.completion = null;
        }
        return invoke;
    }

    /* renamed from: g */
    private final void m14535g(C2788d c2788d, Object obj) {
        String m14313f;
        m14313f = StringsKt__IndentKt.m14313f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c2788d.f12574c + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ");
        throw new IllegalStateException(m14313f.toString());
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2777b
    public Object emit(T t5, InterfaceC2681c<? super C2449h> interfaceC2681c) {
        Object m14176d;
        Object m14176d2;
        try {
            Object m14534f = m14534f(interfaceC2681c, t5);
            m14176d = C2689b.m14176d();
            if (m14534f == m14176d) {
                C2695f.m14189c(interfaceC2681c);
            }
            m14176d2 = C2689b.m14176d();
            return m14534f == m14176d2 ? m14534f : C2449h.f11828a;
        } catch (Throwable th) {
            this.lastEmissionContext = new C2788d(th, interfaceC2681c.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.InterfaceC2692c
    public InterfaceC2692c getCallerFrame() {
        InterfaceC2681c<? super C2449h> interfaceC2681c = this.completion;
        if (interfaceC2681c instanceof InterfaceC2692c) {
            return (InterfaceC2692c) interfaceC2681c;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        return coroutineContext == null ? EmptyCoroutineContext.INSTANCE : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object obj) {
        Object m14176d;
        Throwable m17394exceptionOrNullimpl = Result.m17394exceptionOrNullimpl(obj);
        if (m17394exceptionOrNullimpl != null) {
            this.lastEmissionContext = new C2788d(m17394exceptionOrNullimpl, getContext());
        }
        InterfaceC2681c<? super C2449h> interfaceC2681c = this.completion;
        if (interfaceC2681c != null) {
            interfaceC2681c.resumeWith(obj);
        }
        m14176d = C2689b.m14176d();
        return m14176d;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
