package p142u4;

import kotlin.Result;
import kotlin.coroutines.InterfaceC2681c;
import kotlin.coroutines.intrinsics.C2689b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.C2690a;
import kotlin.coroutines.jvm.internal.C2695f;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.AbstractC2768e;
import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.C2850m;
import kotlinx.coroutines.C2853n;
import kotlinx.coroutines.C2856o;
import kotlinx.coroutines.InterfaceC2844k;
import kotlinx.coroutines.internal.C2828n;
import kotlinx.coroutines.internal.C2839y;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import p041f4.C2446e;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;

/* renamed from: u4.a */
/* loaded from: classes.dex */
public abstract class AbstractC3408a<E> extends AbstractC3410c<E> implements InterfaceC3412e<E> {

    /* renamed from: u4.a$a */
    private static final class a<E> implements InterfaceC3413f<E> {

        /* renamed from: a */
        public final AbstractC3408a<E> f14306a;

        /* renamed from: b */
        private Object f14307b = C3409b.f14317d;

        public a(AbstractC3408a<E> abstractC3408a) {
            this.f14306a = abstractC3408a;
        }

        /* renamed from: c */
        private final boolean m16931c(Object obj) {
            if (!(obj instanceof C3416i)) {
                return true;
            }
            C3416i c3416i = (C3416i) obj;
            if (c3416i.f14336h == null) {
                return false;
            }
            throw C2839y.m14722a(c3416i.m16969C());
        }

        /* renamed from: d */
        private final Object m16932d(InterfaceC2681c<? super Boolean> interfaceC2681c) {
            InterfaceC2681c m14171c;
            Object m14176d;
            Object m13274a;
            m14171c = IntrinsicsKt__IntrinsicsJvmKt.m14171c(interfaceC2681c);
            C2850m m14850b = C2856o.m14850b(m14171c);
            b bVar = new b(this, m14850b);
            while (true) {
                if (this.f14306a.m16922p(bVar)) {
                    this.f14306a.m16923w(m14850b, bVar);
                    break;
                }
                Object mo16930v = this.f14306a.mo16930v();
                m16935e(mo16930v);
                if (mo16930v instanceof C3416i) {
                    C3416i c3416i = (C3416i) mo16930v;
                    if (c3416i.f14336h == null) {
                        Result.C2639a c2639a = Result.Companion;
                        m13274a = C2690a.m14177a(false);
                    } else {
                        Result.C2639a c2639a2 = Result.Companion;
                        m13274a = C2446e.m13274a(c3416i.m16969C());
                    }
                    m14850b.resumeWith(Result.m17391constructorimpl(m13274a));
                } else if (mo16930v != C3409b.f14317d) {
                    Boolean m14177a = C2690a.m14177a(true);
                    InterfaceC3031l<E, C2449h> interfaceC3031l = this.f14306a.f14321b;
                    m14850b.mo14732i(m14177a, interfaceC3031l == null ? null : OnUndeliveredElementKt.m14611a(interfaceC3031l, mo16930v, m14850b.getContext()));
                }
            }
            Object m14775w = m14850b.m14775w();
            m14176d = C2689b.m14176d();
            if (m14775w == m14176d) {
                C2695f.m14189c(interfaceC2681c);
            }
            return m14775w;
        }

        @Override // p142u4.InterfaceC3413f
        /* renamed from: a */
        public Object mo16933a(InterfaceC2681c<? super Boolean> interfaceC2681c) {
            Object m16934b = m16934b();
            C2840z c2840z = C3409b.f14317d;
            if (m16934b == c2840z) {
                m16935e(this.f14306a.mo16930v());
                if (m16934b() == c2840z) {
                    return m16932d(interfaceC2681c);
                }
            }
            return C2690a.m14177a(m16931c(m16934b()));
        }

        /* renamed from: b */
        public final Object m16934b() {
            return this.f14307b;
        }

        /* renamed from: e */
        public final void m16935e(Object obj) {
            this.f14307b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p142u4.InterfaceC3413f
        public E next() {
            E e6 = (E) this.f14307b;
            if (e6 instanceof C3416i) {
                throw C2839y.m14722a(((C3416i) e6).m16969C());
            }
            C2840z c2840z = C3409b.f14317d;
            if (e6 == c2840z) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.f14307b = c2840z;
            return e6;
        }
    }

    /* renamed from: u4.a$b */
    private static class b<E> extends AbstractC3419l<E> {

        /* renamed from: h */
        public final a<E> f14308h;

        /* renamed from: i */
        public final InterfaceC2844k<Boolean> f14309i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(a<E> aVar, InterfaceC2844k<? super Boolean> interfaceC2844k) {
            this.f14308h = aVar;
            this.f14309i = interfaceC2844k;
        }

        @Override // p142u4.InterfaceC3421n
        /* renamed from: b */
        public void mo16936b(E e6) {
            this.f14308h.m16935e(e6);
            this.f14309i.mo14734m(C2853n.f12672a);
        }

        @Override // p142u4.InterfaceC3421n
        /* renamed from: e */
        public C2840z mo16937e(E e6, LockFreeLinkedListNode.C2808b c2808b) {
            if (this.f14309i.mo14730b(Boolean.TRUE, null, m16939y(e6)) == null) {
                return null;
            }
            return C2853n.f12672a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return C2706h.m14211l("ReceiveHasNext@", C2799g0.m14566b(this));
        }

        @Override // p142u4.AbstractC3419l
        /* renamed from: x */
        public void mo16938x(C3416i<?> c3416i) {
            Object m14735a = c3416i.f14336h == null ? InterfaceC2844k.a.m14735a(this.f14309i, Boolean.FALSE, null, 2, null) : this.f14309i.mo14733k(c3416i.m16969C());
            if (m14735a != null) {
                this.f14308h.m16935e(c3416i);
                this.f14309i.mo14734m(m14735a);
            }
        }

        /* renamed from: y */
        public InterfaceC3031l<Throwable, C2449h> m16939y(E e6) {
            InterfaceC3031l<E, C2449h> interfaceC3031l = this.f14308h.f14306a.f14321b;
            if (interfaceC3031l == null) {
                return null;
            }
            return OnUndeliveredElementKt.m14611a(interfaceC3031l, e6, this.f14309i.getContext());
        }
    }

    /* renamed from: u4.a$c */
    private final class c extends AbstractC2768e {

        /* renamed from: c */
        private final AbstractC3419l<?> f14310c;

        public c(AbstractC3419l<?> abstractC3419l) {
            this.f14310c = abstractC3419l;
        }

        @Override // kotlinx.coroutines.AbstractC2841j
        /* renamed from: a */
        public void mo14474a(Throwable th) {
            if (this.f14310c.m14606s()) {
                AbstractC3408a.this.m16928t();
            }
        }

        @Override // p097n4.InterfaceC3031l
        public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
            mo14474a(th);
            return C2449h.f11828a;
        }

        public String toString() {
            return "RemoveReceiveOnCancel[" + this.f14310c + ']';
        }
    }

    /* renamed from: u4.a$d */
    public static final class d extends LockFreeLinkedListNode.AbstractC2807a {

        /* renamed from: d */
        final /* synthetic */ LockFreeLinkedListNode f14312d;

        /* renamed from: e */
        final /* synthetic */ AbstractC3408a f14313e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockFreeLinkedListNode lockFreeLinkedListNode, AbstractC3408a abstractC3408a) {
            super(lockFreeLinkedListNode);
            this.f14312d = lockFreeLinkedListNode;
            this.f14313e = abstractC3408a;
        }

        @Override // kotlinx.coroutines.internal.AbstractC2813c
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object mo14635g(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.f14313e.mo16927s()) {
                return null;
            }
            return C2828n.m14685a();
        }
    }

    public AbstractC3408a(InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        super(interfaceC3031l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public final boolean m16922p(AbstractC3419l<? super E> abstractC3419l) {
        boolean mo16925q = mo16925q(abstractC3419l);
        if (mo16925q) {
            m16929u();
        }
        return mo16925q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final void m16923w(InterfaceC2844k<?> interfaceC2844k, AbstractC3419l<?> abstractC3419l) {
        interfaceC2844k.mo14731d(new c(abstractC3419l));
    }

    @Override // p142u4.InterfaceC3420m
    public final InterfaceC3413f<E> iterator() {
        return new a(this);
    }

    @Override // p142u4.AbstractC3410c
    /* renamed from: l */
    protected InterfaceC3421n<E> mo16924l() {
        InterfaceC3421n<E> mo16924l = super.mo16924l();
        if (mo16924l != null && !(mo16924l instanceof C3416i)) {
            m16928t();
        }
        return mo16924l;
    }

    /* renamed from: q */
    protected boolean mo16925q(AbstractC3419l<? super E> abstractC3419l) {
        int m14608v;
        LockFreeLinkedListNode m14602o;
        if (!mo16926r()) {
            LockFreeLinkedListNode m16948e = m16948e();
            d dVar = new d(abstractC3419l, this);
            do {
                LockFreeLinkedListNode m14602o2 = m16948e.m14602o();
                if (!(!(m14602o2 instanceof AbstractC3423p))) {
                    return false;
                }
                m14608v = m14602o2.m14608v(abstractC3419l, m16948e, dVar);
                if (m14608v != 1) {
                }
            } while (m14608v != 2);
            return false;
        }
        LockFreeLinkedListNode m16948e2 = m16948e();
        do {
            m14602o = m16948e2.m14602o();
            if (!(!(m14602o instanceof AbstractC3423p))) {
                return false;
            }
        } while (!m14602o.m14598h(abstractC3419l, m16948e2));
        return true;
    }

    /* renamed from: r */
    protected abstract boolean mo16926r();

    /* renamed from: s */
    protected abstract boolean mo16927s();

    /* renamed from: t */
    protected void m16928t() {
    }

    /* renamed from: u */
    protected void m16929u() {
    }

    /* renamed from: v */
    protected Object mo16930v() {
        while (true) {
            AbstractC3423p m16952m = m16952m();
            if (m16952m == null) {
                return C3409b.f14317d;
            }
            if (m16952m.mo16955y(null) != null) {
                m16952m.mo16953w();
                return m16952m.mo16954x();
            }
            m16952m.m16974z();
        }
    }
}
