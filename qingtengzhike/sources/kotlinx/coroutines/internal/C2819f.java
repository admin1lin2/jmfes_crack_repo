package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.jvm.internal.InterfaceC2692c;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.AbstractC2848l0;
import kotlinx.coroutines.AbstractC2869s0;
import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.C2847l;
import kotlinx.coroutines.C2850m;
import kotlinx.coroutines.C2899w1;
import kotlinx.coroutines.C2900x;
import kotlinx.coroutines.C2906z;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC2844k;
import p041f4.C2449h;

/* renamed from: kotlinx.coroutines.internal.f */
/* loaded from: classes.dex */
public final class C2819f<T> extends AbstractC2848l0<T> implements InterfaceC2692c, InterfaceC2681c<T> {

    /* renamed from: l */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12614l = AtomicReferenceFieldUpdater.newUpdater(C2819f.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* renamed from: h */
    public final CoroutineDispatcher f12615h;

    /* renamed from: i */
    public final InterfaceC2681c<T> f12616i;

    /* renamed from: j */
    public Object f12617j;

    /* renamed from: k */
    public final Object f12618k;

    /* JADX WARN: Multi-variable type inference failed */
    public C2819f(CoroutineDispatcher coroutineDispatcher, InterfaceC2681c<? super T> interfaceC2681c) {
        super(-1);
        C2840z c2840z;
        this.f12615h = coroutineDispatcher;
        this.f12616i = interfaceC2681c;
        c2840z = C2821g.f12623a;
        this.f12617j = c2840z;
        this.f12618k = ThreadContextKt.m14616b(getContext());
        this._reusableCancellableContinuation = null;
    }

    /* renamed from: o */
    private final C2850m<?> m14657o() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof C2850m) {
            return (C2850m) obj;
        }
        return null;
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: c */
    public void mo14658c(Object obj, Throwable th) {
        if (obj instanceof C2900x) {
            ((C2900x) obj).f12761b.invoke(th);
        }
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: e */
    public InterfaceC2681c<T> mo14659e() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC2692c
    public InterfaceC2692c getCallerFrame() {
        InterfaceC2681c<T> interfaceC2681c = this.f12616i;
        if (interfaceC2681c instanceof InterfaceC2692c) {
            return (InterfaceC2692c) interfaceC2681c;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        return this.f12616i.getContext();
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: j */
    public Object mo14660j() {
        C2840z c2840z;
        Object obj = this.f12617j;
        c2840z = C2821g.f12623a;
        this.f12617j = c2840z;
        return obj;
    }

    /* renamed from: l */
    public final void m14661l() {
        while (this._reusableCancellableContinuation == C2821g.f12624b) {
        }
    }

    /* renamed from: n */
    public final C2850m<T> m14662n() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = C2821g.f12624b;
                return null;
            }
            if (obj instanceof C2850m) {
                if (C2847l.m14743a(f12614l, this, obj, C2821g.f12624b)) {
                    return (C2850m) obj;
                }
            } else if (obj != C2821g.f12624b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(C2706h.m14211l("Inconsistent state ", obj).toString());
            }
        }
    }

    /* renamed from: p */
    public final boolean m14663p() {
        return this._reusableCancellableContinuation != null;
    }

    /* renamed from: q */
    public final boolean m14664q(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            C2840z c2840z = C2821g.f12624b;
            if (C2706h.m14200a(obj, c2840z)) {
                if (C2847l.m14743a(f12614l, this, c2840z, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C2847l.m14743a(f12614l, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* renamed from: r */
    public final void m14665r() {
        m14661l();
        C2850m<?> m14657o = m14657o();
        if (m14657o == null) {
            return;
        }
        m14657o.m14773s();
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public void resumeWith(Object obj) {
        CoroutineContext context = this.f12616i.getContext();
        Object m14964d = C2906z.m14964d(obj, null, 1, null);
        if (this.f12615h.mo14455E(context)) {
            this.f12617j = m14964d;
            this.f12656g = 0;
            this.f12615h.mo14454D(context, this);
            return;
        }
        AbstractC2869s0 m14953a = C2899w1.f12758a.m14953a();
        if (m14953a.m14863M()) {
            this.f12617j = m14964d;
            this.f12656g = 0;
            m14953a.m14860I(this);
            return;
        }
        m14953a.m14862K(true);
        try {
            CoroutineContext context2 = getContext();
            Object m14617c = ThreadContextKt.m14617c(context2, this.f12618k);
            try {
                this.f12616i.resumeWith(obj);
                C2449h c2449h = C2449h.f11828a;
                while (m14953a.m14865O()) {
                }
            } finally {
                ThreadContextKt.m14615a(context2, m14617c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: s */
    public final Throwable m14666s(InterfaceC2844k<?> interfaceC2844k) {
        C2840z c2840z;
        do {
            Object obj = this._reusableCancellableContinuation;
            c2840z = C2821g.f12624b;
            if (obj != c2840z) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(C2706h.m14211l("Inconsistent state ", obj).toString());
                }
                if (C2847l.m14743a(f12614l, this, obj, null)) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } while (!C2847l.m14743a(f12614l, this, c2840z, interfaceC2844k));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f12615h + ", " + C2799g0.m14567c(this.f12616i) + ']';
    }
}
