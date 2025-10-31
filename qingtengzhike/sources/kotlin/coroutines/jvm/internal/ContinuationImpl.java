package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.InterfaceC2682d;
import kotlin.jvm.internal.C2706h;

/* loaded from: classes.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;

    /* renamed from: c */
    private transient InterfaceC2681c<Object> f12430c;

    public ContinuationImpl(InterfaceC2681c<Object> interfaceC2681c) {
        this(interfaceC2681c, interfaceC2681c != null ? interfaceC2681c.getContext() : null);
    }

    public ContinuationImpl(InterfaceC2681c<Object> interfaceC2681c, CoroutineContext coroutineContext) {
        super(interfaceC2681c);
        this._context = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        C2706h.m14202c(coroutineContext);
        return coroutineContext;
    }

    public final InterfaceC2681c<Object> intercepted() {
        InterfaceC2681c<Object> interfaceC2681c = this.f12430c;
        if (interfaceC2681c == null) {
            InterfaceC2682d interfaceC2682d = (InterfaceC2682d) getContext().get(InterfaceC2682d.f12426b);
            if (interfaceC2682d == null || (interfaceC2681c = interfaceC2682d.mo14163f(this)) == null) {
                interfaceC2681c = this;
            }
            this.f12430c = interfaceC2681c;
        }
        return interfaceC2681c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void releaseIntercepted() {
        InterfaceC2681c<?> interfaceC2681c = this.f12430c;
        if (interfaceC2681c != null && interfaceC2681c != this) {
            CoroutineContext.InterfaceC2677a interfaceC2677a = getContext().get(InterfaceC2682d.f12426b);
            C2706h.m14202c(interfaceC2677a);
            ((InterfaceC2682d) interfaceC2677a).mo14162c(interfaceC2681c);
        }
        this.f12430c = C2691b.f12431c;
    }
}
