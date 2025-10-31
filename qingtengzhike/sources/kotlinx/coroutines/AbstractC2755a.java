package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.jvm.internal.C2706h;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.a */
/* loaded from: classes.dex */
public abstract class AbstractC2755a<T> extends C2852m1 implements InterfaceC2681c<T>, InterfaceC2769e0 {

    /* renamed from: f */
    private final CoroutineContext f12526f;

    public AbstractC2755a(CoroutineContext coroutineContext, boolean z5, boolean z6) {
        super(z6);
        if (z5) {
            m14816S((InterfaceC2800g1) coroutineContext.get(InterfaceC2800g1.f12588e));
        }
        this.f12526f = coroutineContext.plus(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: B */
    public String mo14458B() {
        return C2706h.m14211l(C2799g0.m14565a(this), " was cancelled");
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: R */
    public final void mo14459R(Throwable th) {
        C2766d0.m14472a(this.f12526f, th);
    }

    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: Y */
    public String mo14460Y() {
        String m14449b = CoroutineContextKt.m14449b(this.f12526f);
        if (m14449b == null) {
            return super.mo14460Y();
        }
        return '\"' + m14449b + "\":" + super.mo14460Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.C2852m1
    /* renamed from: d0 */
    protected final void mo14461d0(Object obj) {
        if (!(obj instanceof C2897w)) {
            m14464v0(obj);
        } else {
            C2897w c2897w = (C2897w) obj;
            m14463u0(c2897w.f12755a, c2897w.m14949a());
        }
    }

    @Override // kotlinx.coroutines.InterfaceC2769e0
    /* renamed from: e */
    public CoroutineContext mo5224e() {
        return this.f12526f;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public final CoroutineContext getContext() {
        return this.f12526f;
    }

    @Override // kotlinx.coroutines.C2852m1, kotlinx.coroutines.InterfaceC2800g1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public final void resumeWith(Object obj) {
        Object m14818W = m14818W(C2906z.m14964d(obj, null, 1, null));
        if (m14818W == C2855n1.f12675b) {
            return;
        }
        mo14462t0(m14818W);
    }

    /* renamed from: t0 */
    protected void mo14462t0(Object obj) {
        mo14720v(obj);
    }

    /* renamed from: u0 */
    protected void m14463u0(Throwable th, boolean z5) {
    }

    /* renamed from: v0 */
    protected void m14464v0(T t5) {
    }

    /* renamed from: w0 */
    public final <R> void m14465w0(CoroutineStart coroutineStart, R r5, InterfaceC3035p<? super R, ? super InterfaceC2681c<? super T>, ? extends Object> interfaceC3035p) {
        coroutineStart.invoke(interfaceC3035p, r5, this);
    }
}
