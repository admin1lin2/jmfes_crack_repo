package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.jvm.internal.InterfaceC2692c;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.InterfaceC2800g1;
import kotlinx.coroutines.internal.C2819f;
import kotlinx.coroutines.internal.C2840z;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: kotlinx.coroutines.m */
/* loaded from: classes.dex */
public class C2850m<T> extends AbstractC2848l0<T> implements InterfaceC2844k<T>, InterfaceC2692c {

    /* renamed from: k */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12658k = AtomicIntegerFieldUpdater.newUpdater(C2850m.class, "_decision");

    /* renamed from: l */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12659l = AtomicReferenceFieldUpdater.newUpdater(C2850m.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    /* renamed from: h */
    private final InterfaceC2681c<T> f12660h;

    /* renamed from: i */
    private final CoroutineContext f12661i;

    /* renamed from: j */
    private InterfaceC2860p0 f12662j;

    /* JADX WARN: Multi-variable type inference failed */
    public C2850m(InterfaceC2681c<? super T> interfaceC2681c, int i6) {
        super(i6);
        this.f12660h = interfaceC2681c;
        this.f12661i = interfaceC2681c.getContext();
        this._decision = 0;
        this._state = C2765d.f12535c;
    }

    /* renamed from: A */
    private final InterfaceC2860p0 m14749A() {
        InterfaceC2800g1 interfaceC2800g1 = (InterfaceC2800g1) getContext().get(InterfaceC2800g1.f12588e);
        if (interfaceC2800g1 == null) {
            return null;
        }
        InterfaceC2860p0 m14575d = InterfaceC2800g1.a.m14575d(interfaceC2800g1, true, false, new C2862q(this), 2, null);
        this.f12662j = m14575d;
        return m14575d;
    }

    /* renamed from: C */
    private final boolean m14750C() {
        return C2851m0.m14780c(this.f12656g) && ((C2819f) this.f12660h).m14663p();
    }

    /* renamed from: D */
    private final AbstractC2804i m14751D(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        return interfaceC3031l instanceof AbstractC2804i ? (AbstractC2804i) interfaceC3031l : new C2767d1(interfaceC3031l);
    }

    /* renamed from: E */
    private final void m14752E(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC3031l + ", already has " + obj).toString());
    }

    /* renamed from: H */
    private final void m14753H() {
        InterfaceC2681c<T> interfaceC2681c = this.f12660h;
        C2819f c2819f = interfaceC2681c instanceof C2819f ? (C2819f) interfaceC2681c : null;
        Throwable m14666s = c2819f != null ? c2819f.m14666s(this) : null;
        if (m14666s == null) {
            return;
        }
        m14773s();
        m14772q(m14666s);
    }

    /* renamed from: J */
    private final void m14754J(Object obj, int i6, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof InterfaceC2870s1)) {
                if (obj2 instanceof C2859p) {
                    C2859p c2859p = (C2859p) obj2;
                    if (c2859p.m14854c()) {
                        if (interfaceC3031l == null) {
                            return;
                        }
                        m14771p(interfaceC3031l, c2859p.f12755a);
                        return;
                    }
                }
                m14760l(obj);
                throw new KotlinNothingValueException();
            }
        } while (!C2847l.m14743a(f12659l, this, obj2, m14756L((InterfaceC2870s1) obj2, obj, i6, interfaceC3031l, null)));
        m14763t();
        m14764u(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    static /* synthetic */ void m14755K(C2850m c2850m, Object obj, int i6, InterfaceC3031l interfaceC3031l, int i7, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i7 & 4) != 0) {
            interfaceC3031l = null;
        }
        c2850m.m14754J(obj, i6, interfaceC3031l);
    }

    /* renamed from: L */
    private final Object m14756L(InterfaceC2870s1 interfaceC2870s1, Object obj, int i6, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Object obj2) {
        if (obj instanceof C2897w) {
            return obj;
        }
        if (!C2851m0.m14779b(i6) && obj2 == null) {
            return obj;
        }
        if (interfaceC3031l != null || (((interfaceC2870s1 instanceof AbstractC2804i) && !(interfaceC2870s1 instanceof AbstractC2768e)) || obj2 != null)) {
            return new C2894v(obj, interfaceC2870s1 instanceof AbstractC2804i ? (AbstractC2804i) interfaceC2870s1 : null, interfaceC3031l, obj2, null, 16, null);
        }
        return obj;
    }

    /* renamed from: M */
    private final boolean m14757M() {
        do {
            int i6 = this._decision;
            if (i6 != 0) {
                if (i6 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f12658k.compareAndSet(this, 0, 2));
        return true;
    }

    /* renamed from: N */
    private final C2840z m14758N(Object obj, Object obj2, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof InterfaceC2870s1)) {
                if ((obj3 instanceof C2894v) && obj2 != null && ((C2894v) obj3).f12752d == obj2) {
                    return C2853n.f12672a;
                }
                return null;
            }
        } while (!C2847l.m14743a(f12659l, this, obj3, m14756L((InterfaceC2870s1) obj3, obj, this.f12656g, interfaceC3031l, obj2)));
        m14763t();
        return C2853n.f12672a;
    }

    /* renamed from: O */
    private final boolean m14759O() {
        do {
            int i6 = this._decision;
            if (i6 != 0) {
                if (i6 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f12658k.compareAndSet(this, 0, 1));
        return true;
    }

    /* renamed from: l */
    private final Void m14760l(Object obj) {
        throw new IllegalStateException(C2706h.m14211l("Already resumed, but proposed with update ", obj).toString());
    }

    /* renamed from: o */
    private final void m14761o(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Throwable th) {
        try {
            interfaceC3031l.invoke(th);
        } catch (Throwable th2) {
            C2766d0.m14472a(getContext(), new CompletionHandlerException(C2706h.m14211l("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    /* renamed from: r */
    private final boolean m14762r(Throwable th) {
        if (m14750C()) {
            return ((C2819f) this.f12660h).m14664q(th);
        }
        return false;
    }

    /* renamed from: t */
    private final void m14763t() {
        if (m14750C()) {
            return;
        }
        m14773s();
    }

    /* renamed from: u */
    private final void m14764u(int i6) {
        if (m14757M()) {
            return;
        }
        C2851m0.m14778a(this, i6);
    }

    /* renamed from: y */
    private final String m14765y() {
        Object m14776x = m14776x();
        return m14776x instanceof InterfaceC2870s1 ? "Active" : m14776x instanceof C2859p ? "Cancelled" : "Completed";
    }

    /* renamed from: B */
    public boolean m14766B() {
        return !(m14776x() instanceof InterfaceC2870s1);
    }

    /* renamed from: F */
    protected String m14767F() {
        return "CancellableContinuation";
    }

    /* renamed from: G */
    public final void m14768G(Throwable th) {
        if (m14762r(th)) {
            return;
        }
        m14772q(th);
        m14763t();
    }

    /* renamed from: I */
    public final boolean m14769I() {
        Object obj = this._state;
        if ((obj instanceof C2894v) && ((C2894v) obj).f12752d != null) {
            m14773s();
            return false;
        }
        this._decision = 0;
        this._state = C2765d.f12535c;
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: a */
    public Object mo14729a(T t5, Object obj) {
        return m14758N(t5, obj, null);
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: b */
    public Object mo14730b(T t5, Object obj, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        return m14758N(t5, obj, interfaceC3031l);
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: c */
    public void mo14658c(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof InterfaceC2870s1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C2897w) {
                return;
            }
            if (obj2 instanceof C2894v) {
                C2894v c2894v = (C2894v) obj2;
                if (!(!c2894v.m14944c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (C2847l.m14743a(f12659l, this, obj2, C2894v.m14942b(c2894v, null, null, null, null, th, 15, null))) {
                    c2894v.m14945d(this, th);
                    return;
                }
            } else if (C2847l.m14743a(f12659l, this, obj2, new C2894v(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: d */
    public void mo14731d(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        AbstractC2804i m14751D = m14751D(interfaceC3031l);
        while (true) {
            Object obj = this._state;
            if (obj instanceof C2765d) {
                if (C2847l.m14743a(f12659l, this, obj, m14751D)) {
                    return;
                }
            } else if (obj instanceof AbstractC2804i) {
                m14752E(interfaceC3031l, obj);
            } else {
                boolean z5 = obj instanceof C2897w;
                if (z5) {
                    C2897w c2897w = (C2897w) obj;
                    if (!c2897w.m14950b()) {
                        m14752E(interfaceC3031l, obj);
                    }
                    if (obj instanceof C2859p) {
                        if (!z5) {
                            c2897w = null;
                        }
                        m14761o(interfaceC3031l, c2897w != null ? c2897w.f12755a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof C2894v) {
                    C2894v c2894v = (C2894v) obj;
                    if (c2894v.f12750b != null) {
                        m14752E(interfaceC3031l, obj);
                    }
                    if (m14751D instanceof AbstractC2768e) {
                        return;
                    }
                    if (c2894v.m14944c()) {
                        m14761o(interfaceC3031l, c2894v.f12753e);
                        return;
                    } else {
                        if (C2847l.m14743a(f12659l, this, obj, C2894v.m14942b(c2894v, null, m14751D, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (m14751D instanceof AbstractC2768e) {
                        return;
                    }
                    if (C2847l.m14743a(f12659l, this, obj, new C2894v(obj, m14751D, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: e */
    public final InterfaceC2681c<T> mo14659e() {
        return this.f12660h;
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: f */
    public Throwable mo14744f(Object obj) {
        Throwable mo14744f = super.mo14744f(obj);
        if (mo14744f == null) {
            return null;
        }
        mo14659e();
        return mo14744f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: g */
    public <T> T mo14745g(Object obj) {
        return obj instanceof C2894v ? (T) ((C2894v) obj).f12749a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC2692c
    public InterfaceC2692c getCallerFrame() {
        InterfaceC2681c<T> interfaceC2681c = this.f12660h;
        if (interfaceC2681c instanceof InterfaceC2692c) {
            return (InterfaceC2692c) interfaceC2681c;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public CoroutineContext getContext() {
        return this.f12661i;
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: i */
    public void mo14732i(T t5, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        m14754J(t5, this.f12656g, interfaceC3031l);
    }

    @Override // kotlinx.coroutines.AbstractC2848l0
    /* renamed from: j */
    public Object mo14660j() {
        return m14776x();
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: k */
    public Object mo14733k(Throwable th) {
        return m14758N(new C2897w(th, false, 2, null), null, null);
    }

    @Override // kotlinx.coroutines.InterfaceC2844k
    /* renamed from: m */
    public void mo14734m(Object obj) {
        m14764u(this.f12656g);
    }

    /* renamed from: n */
    public final void m14770n(AbstractC2804i abstractC2804i, Throwable th) {
        try {
            abstractC2804i.mo14474a(th);
        } catch (Throwable th2) {
            C2766d0.m14472a(getContext(), new CompletionHandlerException(C2706h.m14211l("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    /* renamed from: p */
    public final void m14771p(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, Throwable th) {
        try {
            interfaceC3031l.invoke(th);
        } catch (Throwable th2) {
            C2766d0.m14472a(getContext(), new CompletionHandlerException(C2706h.m14211l("Exception in resume onCancellation handler for ", this), th2));
        }
    }

    /* renamed from: q */
    public boolean m14772q(Throwable th) {
        Object obj;
        boolean z5;
        do {
            obj = this._state;
            if (!(obj instanceof InterfaceC2870s1)) {
                return false;
            }
            z5 = obj instanceof AbstractC2804i;
        } while (!C2847l.m14743a(f12659l, this, obj, new C2859p(this, th, z5)));
        AbstractC2804i abstractC2804i = z5 ? (AbstractC2804i) obj : null;
        if (abstractC2804i != null) {
            m14770n(abstractC2804i, th);
        }
        m14763t();
        m14764u(this.f12656g);
        return true;
    }

    @Override // kotlin.coroutines.InterfaceC2681c
    public void resumeWith(Object obj) {
        m14755K(this, C2906z.m14962b(obj, this), this.f12656g, null, 4, null);
    }

    /* renamed from: s */
    public final void m14773s() {
        InterfaceC2860p0 interfaceC2860p0 = this.f12662j;
        if (interfaceC2860p0 == null) {
            return;
        }
        interfaceC2860p0.mo14521a();
        this.f12662j = C2867r1.f12690c;
    }

    public String toString() {
        return m14767F() + '(' + C2799g0.m14567c(this.f12660h) + "){" + m14765y() + "}@" + C2799g0.m14566b(this);
    }

    /* renamed from: v */
    public Throwable m14774v(InterfaceC2800g1 interfaceC2800g1) {
        return interfaceC2800g1.mo14570q();
    }

    /* renamed from: w */
    public final Object m14775w() {
        InterfaceC2800g1 interfaceC2800g1;
        Object m14176d;
        boolean m14750C = m14750C();
        if (m14759O()) {
            if (this.f12662j == null) {
                m14749A();
            }
            if (m14750C) {
                m14753H();
            }
            m14176d = C2689b.m14176d();
            return m14176d;
        }
        if (m14750C) {
            m14753H();
        }
        Object m14776x = m14776x();
        if (m14776x instanceof C2897w) {
            throw ((C2897w) m14776x).f12755a;
        }
        if (!C2851m0.m14779b(this.f12656g) || (interfaceC2800g1 = (InterfaceC2800g1) getContext().get(InterfaceC2800g1.f12588e)) == null || interfaceC2800g1.isActive()) {
            return mo14745g(m14776x);
        }
        CancellationException mo14570q = interfaceC2800g1.mo14570q();
        mo14658c(m14776x, mo14570q);
        throw mo14570q;
    }

    /* renamed from: x */
    public final Object m14776x() {
        return this._state;
    }

    /* renamed from: z */
    public void m14777z() {
        InterfaceC2860p0 m14749A = m14749A();
        if (m14749A != null && m14766B()) {
            m14749A.mo14521a();
            this.f12662j = C2867r1.f12690c;
        }
    }
}
