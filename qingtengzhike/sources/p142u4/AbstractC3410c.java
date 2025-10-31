package p142u4;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.C2853n;
import kotlinx.coroutines.internal.C2824j;
import kotlinx.coroutines.internal.C2827m;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p142u4.C3415h;

/* renamed from: u4.c */
/* loaded from: classes.dex */
public abstract class AbstractC3410c<E> implements InterfaceC3424q<E> {

    /* renamed from: d */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14320d = AtomicReferenceFieldUpdater.newUpdater(AbstractC3410c.class, Object.class, "onCloseHandler");

    /* renamed from: b */
    protected final InterfaceC3031l<E, C2449h> f14321b;

    /* renamed from: c */
    private final C2827m f14322c = new C2827m();
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* renamed from: u4.c$a */
    public static final class a<E> extends AbstractC3423p {

        /* renamed from: h */
        public final E f14323h;

        public a(E e6) {
            this.f14323h = e6;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "SendBuffered@" + C2799g0.m14566b(this) + '(' + this.f14323h + ')';
        }

        @Override // p142u4.AbstractC3423p
        /* renamed from: w */
        public void mo16953w() {
        }

        @Override // p142u4.AbstractC3423p
        /* renamed from: x */
        public Object mo16954x() {
            return this.f14323h;
        }

        @Override // p142u4.AbstractC3423p
        /* renamed from: y */
        public C2840z mo16955y(LockFreeLinkedListNode.C2808b c2808b) {
            return C2853n.f12672a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3410c(InterfaceC3031l<? super E, C2449h> interfaceC3031l) {
        this.f14321b = interfaceC3031l;
    }

    /* renamed from: b */
    private final int m16941b() {
        C2827m c2827m = this.f14322c;
        int i6 = 0;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) c2827m.m14600m(); !C2706h.m14200a(lockFreeLinkedListNode, c2827m); lockFreeLinkedListNode = lockFreeLinkedListNode.m14601n()) {
            if (lockFreeLinkedListNode instanceof LockFreeLinkedListNode) {
                i6++;
            }
        }
        return i6;
    }

    /* renamed from: f */
    private final String m16942f() {
        LockFreeLinkedListNode m14601n = this.f14322c.m14601n();
        if (m14601n == this.f14322c) {
            return "EmptyQueue";
        }
        String lockFreeLinkedListNode = m14601n instanceof C3416i ? m14601n.toString() : m14601n instanceof AbstractC3419l ? "ReceiveQueued" : m14601n instanceof AbstractC3423p ? "SendQueued" : C2706h.m14211l("UNEXPECTED:", m14601n);
        LockFreeLinkedListNode m14602o = this.f14322c.m14602o();
        if (m14602o == m14601n) {
            return lockFreeLinkedListNode;
        }
        String str = lockFreeLinkedListNode + ",queueSize=" + m16941b();
        if (!(m14602o instanceof C3416i)) {
            return str;
        }
        return str + ",closedForSend=" + m14602o;
    }

    /* renamed from: g */
    private final void m16943g(C3416i<?> c3416i) {
        Object m14680b = C2824j.m14680b(null, 1, null);
        while (true) {
            LockFreeLinkedListNode m14602o = c3416i.m14602o();
            AbstractC3419l abstractC3419l = m14602o instanceof AbstractC3419l ? (AbstractC3419l) m14602o : null;
            if (abstractC3419l == null) {
                break;
            } else if (abstractC3419l.m14606s()) {
                m14680b = C2824j.m14681c(m14680b, abstractC3419l);
            } else {
                abstractC3419l.m14603p();
            }
        }
        if (m14680b != null) {
            if (m14680b instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) m14680b;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i6 = size - 1;
                        ((AbstractC3419l) arrayList.get(size)).mo16938x(c3416i);
                        if (i6 < 0) {
                            break;
                        } else {
                            size = i6;
                        }
                    }
                }
            } else {
                ((AbstractC3419l) m14680b).mo16938x(c3416i);
            }
        }
        m16950j(c3416i);
    }

    /* renamed from: h */
    private final Throwable m16944h(C3416i<?> c3416i) {
        m16943g(c3416i);
        return c3416i.m16970D();
    }

    @Override // p142u4.InterfaceC3424q
    /* renamed from: a */
    public final Object mo16945a(E e6) {
        C3415h.b bVar;
        C3416i<?> c3416i;
        Object mo16949i = mo16949i(e6);
        if (mo16949i == C3409b.f14315b) {
            return C3415h.f14333a.m16966c(C2449h.f11828a);
        }
        if (mo16949i == C3409b.f14316c) {
            c3416i = m16947d();
            if (c3416i == null) {
                return C3415h.f14333a.m16965b();
            }
            bVar = C3415h.f14333a;
        } else {
            if (!(mo16949i instanceof C3416i)) {
                throw new IllegalStateException(C2706h.m14211l("trySend returned ", mo16949i).toString());
            }
            bVar = C3415h.f14333a;
            c3416i = (C3416i) mo16949i;
        }
        return bVar.m16964a(m16944h(c3416i));
    }

    /* renamed from: c */
    protected String mo16946c() {
        return "";
    }

    /* renamed from: d */
    protected final C3416i<?> m16947d() {
        LockFreeLinkedListNode m14602o = this.f14322c.m14602o();
        C3416i<?> c3416i = m14602o instanceof C3416i ? (C3416i) m14602o : null;
        if (c3416i == null) {
            return null;
        }
        m16943g(c3416i);
        return c3416i;
    }

    /* renamed from: e */
    protected final C2827m m16948e() {
        return this.f14322c;
    }

    /* renamed from: i */
    protected Object mo16949i(E e6) {
        InterfaceC3421n<E> mo16924l;
        do {
            mo16924l = mo16924l();
            if (mo16924l == null) {
                return C3409b.f14316c;
            }
        } while (mo16924l.mo16937e(e6, null) == null);
        mo16924l.mo16936b(e6);
        return mo16924l.mo16971c();
    }

    /* renamed from: j */
    protected void m16950j(LockFreeLinkedListNode lockFreeLinkedListNode) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    protected final InterfaceC3421n<?> m16951k(E e6) {
        LockFreeLinkedListNode m14602o;
        C2827m c2827m = this.f14322c;
        a aVar = new a(e6);
        do {
            m14602o = c2827m.m14602o();
            if (m14602o instanceof InterfaceC3421n) {
                return (InterfaceC3421n) m14602o;
            }
        } while (!m14602o.m14598h(aVar, c2827m));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.internal.LockFreeLinkedListNode] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: l */
    protected InterfaceC3421n<E> mo16924l() {
        ?? r12;
        LockFreeLinkedListNode m14607t;
        C2827m c2827m = this.f14322c;
        while (true) {
            r12 = (LockFreeLinkedListNode) c2827m.m14600m();
            if (r12 != c2827m && (r12 instanceof InterfaceC3421n)) {
                if (((((InterfaceC3421n) r12) instanceof C3416i) && !r12.mo14605r()) || (m14607t = r12.m14607t()) == null) {
                    break;
                }
                m14607t.m14604q();
            }
        }
        r12 = 0;
        return (InterfaceC3421n) r12;
    }

    /* renamed from: m */
    protected final AbstractC3423p m16952m() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode m14607t;
        C2827m c2827m = this.f14322c;
        while (true) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) c2827m.m14600m();
            if (lockFreeLinkedListNode != c2827m && (lockFreeLinkedListNode instanceof AbstractC3423p)) {
                if (((((AbstractC3423p) lockFreeLinkedListNode) instanceof C3416i) && !lockFreeLinkedListNode.mo14605r()) || (m14607t = lockFreeLinkedListNode.m14607t()) == null) {
                    break;
                }
                m14607t.m14604q();
            }
        }
        lockFreeLinkedListNode = null;
        return (AbstractC3423p) lockFreeLinkedListNode;
    }

    public String toString() {
        return C2799g0.m14565a(this) + '@' + C2799g0.m14566b(this) + '{' + m16942f() + '}' + mo16946c();
    }
}
