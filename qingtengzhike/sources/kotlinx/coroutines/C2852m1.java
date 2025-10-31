package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C2706h;
import kotlinx.coroutines.InterfaceC2800g1;
import kotlinx.coroutines.internal.AbstractC2835u;
import kotlinx.coroutines.internal.C2828n;
import kotlinx.coroutines.internal.C2840z;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import p041f4.C2443b;
import p041f4.C2449h;
import p097n4.InterfaceC3031l;
import p097n4.InterfaceC3035p;

/* renamed from: kotlinx.coroutines.m1 */
/* loaded from: classes.dex */
public class C2852m1 implements InterfaceC2800g1, InterfaceC2888t, InterfaceC2890t1 {

    /* renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12663c = AtomicReferenceFieldUpdater.newUpdater(C2852m1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    /* renamed from: kotlinx.coroutines.m1$a */
    private static final class a extends AbstractC2849l1 {

        /* renamed from: i */
        private final C2852m1 f12664i;

        /* renamed from: j */
        private final b f12665j;

        /* renamed from: k */
        private final C2868s f12666k;

        /* renamed from: l */
        private final Object f12667l;

        public a(C2852m1 c2852m1, b bVar, C2868s c2868s, Object obj) {
            this.f12664i = c2852m1;
            this.f12665j = bVar;
            this.f12666k = c2868s;
            this.f12667l = obj;
        }

        @Override // p097n4.InterfaceC3031l
        public /* bridge */ /* synthetic */ C2449h invoke(Throwable th) {
            mo14475w(th);
            return C2449h.f11828a;
        }

        @Override // kotlinx.coroutines.AbstractC2903y
        /* renamed from: w */
        public void mo14475w(Throwable th) {
            this.f12664i.m14785F(this.f12665j, this.f12666k, this.f12667l);
        }
    }

    /* renamed from: kotlinx.coroutines.m1$b */
    private static final class b implements InterfaceC2761b1 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;

        /* renamed from: c */
        private final C2864q1 f12668c;

        public b(C2864q1 c2864q1, boolean z5, Throwable th) {
            this.f12668c = c2864q1;
            this._isCompleting = z5 ? 1 : 0;
            this._rootCause = th;
        }

        /* renamed from: b */
        private final ArrayList<Throwable> m14829b() {
            return new ArrayList<>(4);
        }

        /* renamed from: c */
        private final Object m14830c() {
            return this._exceptionsHolder;
        }

        /* renamed from: k */
        private final void m14831k(Object obj) {
            this._exceptionsHolder = obj;
        }

        /* renamed from: a */
        public final void m14832a(Throwable th) {
            Throwable m14833d = m14833d();
            if (m14833d == null) {
                m14839l(th);
                return;
            }
            if (th == m14833d) {
                return;
            }
            Object m14830c = m14830c();
            if (m14830c == null) {
                m14831k(th);
                return;
            }
            if (!(m14830c instanceof Throwable)) {
                if (!(m14830c instanceof ArrayList)) {
                    throw new IllegalStateException(C2706h.m14211l("State is ", m14830c).toString());
                }
                ((ArrayList) m14830c).add(th);
            } else {
                if (th == m14830c) {
                    return;
                }
                ArrayList<Throwable> m14829b = m14829b();
                m14829b.add(m14830c);
                m14829b.add(th);
                m14831k(m14829b);
            }
        }

        /* renamed from: d */
        public final Throwable m14833d() {
            return (Throwable) this._rootCause;
        }

        /* renamed from: e */
        public final boolean m14834e() {
            return m14833d() != null;
        }

        @Override // kotlinx.coroutines.InterfaceC2761b1
        /* renamed from: f */
        public C2864q1 mo14468f() {
            return this.f12668c;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        /* renamed from: g */
        public final boolean m14835g() {
            return this._isCompleting;
        }

        /* renamed from: h */
        public final boolean m14836h() {
            C2840z c2840z;
            Object m14830c = m14830c();
            c2840z = C2855n1.f12678e;
            return m14830c == c2840z;
        }

        /* renamed from: i */
        public final List<Throwable> m14837i(Throwable th) {
            ArrayList<Throwable> arrayList;
            C2840z c2840z;
            Object m14830c = m14830c();
            if (m14830c == null) {
                arrayList = m14829b();
            } else if (m14830c instanceof Throwable) {
                ArrayList<Throwable> m14829b = m14829b();
                m14829b.add(m14830c);
                arrayList = m14829b;
            } else {
                if (!(m14830c instanceof ArrayList)) {
                    throw new IllegalStateException(C2706h.m14211l("State is ", m14830c).toString());
                }
                arrayList = (ArrayList) m14830c;
            }
            Throwable m14833d = m14833d();
            if (m14833d != null) {
                arrayList.add(0, m14833d);
            }
            if (th != null && !C2706h.m14200a(th, m14833d)) {
                arrayList.add(th);
            }
            c2840z = C2855n1.f12678e;
            m14831k(c2840z);
            return arrayList;
        }

        @Override // kotlinx.coroutines.InterfaceC2761b1
        public boolean isActive() {
            return m14833d() == null;
        }

        /* renamed from: j */
        public final void m14838j(boolean z5) {
            this._isCompleting = z5 ? 1 : 0;
        }

        /* renamed from: l */
        public final void m14839l(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + m14834e() + ", completing=" + m14835g() + ", rootCause=" + m14833d() + ", exceptions=" + m14830c() + ", list=" + mo14468f() + ']';
        }
    }

    /* renamed from: kotlinx.coroutines.m1$c */
    public static final class c extends LockFreeLinkedListNode.AbstractC2807a {

        /* renamed from: d */
        final /* synthetic */ LockFreeLinkedListNode f12669d;

        /* renamed from: e */
        final /* synthetic */ C2852m1 f12670e;

        /* renamed from: f */
        final /* synthetic */ Object f12671f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedListNode lockFreeLinkedListNode, C2852m1 c2852m1, Object obj) {
            super(lockFreeLinkedListNode);
            this.f12669d = lockFreeLinkedListNode;
            this.f12670e = c2852m1;
            this.f12671f = obj;
        }

        @Override // kotlinx.coroutines.internal.AbstractC2813c
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object mo14635g(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.f12670e.m14814P() == this.f12671f) {
                return null;
            }
            return C2828n.m14685a();
        }
    }

    public C2852m1(boolean z5) {
        this._state = z5 ? C2855n1.f12680g : C2855n1.f12679f;
        this._parentHandle = null;
    }

    /* renamed from: A */
    private final boolean m14783A(Throwable th) {
        if (mo14719U()) {
            return true;
        }
        boolean z5 = th instanceof CancellationException;
        InterfaceC2865r m14813O = m14813O();
        return (m14813O == null || m14813O == C2867r1.f12690c) ? z5 : m14813O.mo14856d(th) || z5;
    }

    /* renamed from: E */
    private final void m14784E(InterfaceC2761b1 interfaceC2761b1, Object obj) {
        InterfaceC2865r m14813O = m14813O();
        if (m14813O != null) {
            m14813O.mo14521a();
            m14822i0(C2867r1.f12690c);
        }
        C2897w c2897w = obj instanceof C2897w ? (C2897w) obj : null;
        Throwable th = c2897w != null ? c2897w.f12755a : null;
        if (!(interfaceC2761b1 instanceof AbstractC2849l1)) {
            C2864q1 mo14468f = interfaceC2761b1.mo14468f();
            if (mo14468f == null) {
                return;
            }
            m14796b0(mo14468f, th);
            return;
        }
        try {
            ((AbstractC2849l1) interfaceC2761b1).mo14475w(th);
        } catch (Throwable th2) {
            mo14459R(new CompletionHandlerException("Exception in completion handler " + interfaceC2761b1 + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public final void m14785F(b bVar, C2868s c2868s, Object obj) {
        C2868s m14794Z = m14794Z(c2868s);
        if (m14794Z == null || !m14809s0(bVar, m14794Z, obj)) {
            mo14720v(m14787H(bVar, obj));
        }
    }

    /* renamed from: G */
    private final Throwable m14786G(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(mo14458B(), null, this) : th;
        }
        if (obj != null) {
            return ((InterfaceC2890t1) obj).mo14825p();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    /* renamed from: H */
    private final Object m14787H(b bVar, Object obj) {
        boolean m14834e;
        Throwable m14790K;
        C2897w c2897w = obj instanceof C2897w ? (C2897w) obj : null;
        Throwable th = c2897w == null ? null : c2897w.f12755a;
        synchronized (bVar) {
            m14834e = bVar.m14834e();
            List<Throwable> m14837i = bVar.m14837i(th);
            m14790K = m14790K(bVar, m14837i);
            if (m14790K != null) {
                m14810t(m14790K, m14837i);
            }
        }
        if (m14790K != null && m14790K != th) {
            obj = new C2897w(m14790K, false, 2, null);
        }
        if (m14790K != null) {
            if (m14783A(m14790K) || mo14815Q(m14790K)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((C2897w) obj).m14950b();
            }
        }
        if (!m14834e) {
            m14819c0(m14790K);
        }
        mo14461d0(obj);
        C2847l.m14743a(f12663c, this, bVar, C2855n1.m14847g(obj));
        m14784E(bVar, obj);
        return obj;
    }

    /* renamed from: I */
    private final C2868s m14788I(InterfaceC2761b1 interfaceC2761b1) {
        C2868s c2868s = interfaceC2761b1 instanceof C2868s ? (C2868s) interfaceC2761b1 : null;
        if (c2868s != null) {
            return c2868s;
        }
        C2864q1 mo14468f = interfaceC2761b1.mo14468f();
        if (mo14468f == null) {
            return null;
        }
        return m14794Z(mo14468f);
    }

    /* renamed from: J */
    private final Throwable m14789J(Object obj) {
        C2897w c2897w = obj instanceof C2897w ? (C2897w) obj : null;
        if (c2897w == null) {
            return null;
        }
        return c2897w.f12755a;
    }

    /* renamed from: K */
    private final Throwable m14790K(b bVar, List<? extends Throwable> list) {
        Object obj;
        Object obj2 = null;
        if (list.isEmpty()) {
            if (bVar.m14834e()) {
                return new JobCancellationException(mo14458B(), null, this);
            }
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* renamed from: N */
    private final C2864q1 m14791N(InterfaceC2761b1 interfaceC2761b1) {
        C2864q1 mo14468f = interfaceC2761b1.mo14468f();
        if (mo14468f != null) {
            return mo14468f;
        }
        if (interfaceC2761b1 instanceof C2866r0) {
            return new C2864q1();
        }
        if (!(interfaceC2761b1 instanceof AbstractC2849l1)) {
            throw new IllegalStateException(C2706h.m14211l("State should have list: ", interfaceC2761b1).toString());
        }
        m14798g0((AbstractC2849l1) interfaceC2761b1);
        return null;
    }

    /* renamed from: V */
    private final Object m14792V(Object obj) {
        C2840z c2840z;
        C2840z c2840z2;
        C2840z c2840z3;
        C2840z c2840z4;
        C2840z c2840z5;
        C2840z c2840z6;
        Throwable th = null;
        while (true) {
            Object m14814P = m14814P();
            if (m14814P instanceof b) {
                synchronized (m14814P) {
                    if (((b) m14814P).m14836h()) {
                        c2840z2 = C2855n1.f12677d;
                        return c2840z2;
                    }
                    boolean m14834e = ((b) m14814P).m14834e();
                    if (obj != null || !m14834e) {
                        if (th == null) {
                            th = m14786G(obj);
                        }
                        ((b) m14814P).m14832a(th);
                    }
                    Throwable m14833d = m14834e ^ true ? ((b) m14814P).m14833d() : null;
                    if (m14833d != null) {
                        m14795a0(((b) m14814P).mo14468f(), m14833d);
                    }
                    c2840z = C2855n1.f12674a;
                    return c2840z;
                }
            }
            if (!(m14814P instanceof InterfaceC2761b1)) {
                c2840z3 = C2855n1.f12677d;
                return c2840z3;
            }
            if (th == null) {
                th = m14786G(obj);
            }
            InterfaceC2761b1 interfaceC2761b1 = (InterfaceC2761b1) m14814P;
            if (!interfaceC2761b1.isActive()) {
                Object m14806q0 = m14806q0(m14814P, new C2897w(th, false, 2, null));
                c2840z5 = C2855n1.f12674a;
                if (m14806q0 == c2840z5) {
                    throw new IllegalStateException(C2706h.m14211l("Cannot happen in ", m14814P).toString());
                }
                c2840z6 = C2855n1.f12676c;
                if (m14806q0 != c2840z6) {
                    return m14806q0;
                }
            } else if (m14805p0(interfaceC2761b1, th)) {
                c2840z4 = C2855n1.f12674a;
                return c2840z4;
            }
        }
    }

    /* renamed from: X */
    private final AbstractC2849l1 m14793X(InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l, boolean z5) {
        AbstractC2849l1 abstractC2849l1;
        if (z5) {
            abstractC2849l1 = interfaceC3031l instanceof AbstractC2803h1 ? (AbstractC2803h1) interfaceC3031l : null;
            if (abstractC2849l1 == null) {
                abstractC2849l1 = new C2770e1(interfaceC3031l);
            }
        } else {
            AbstractC2849l1 abstractC2849l12 = interfaceC3031l instanceof AbstractC2849l1 ? (AbstractC2849l1) interfaceC3031l : null;
            abstractC2849l1 = abstractC2849l12 != null ? abstractC2849l12 : null;
            if (abstractC2849l1 == null) {
                abstractC2849l1 = new C2773f1(interfaceC3031l);
            }
        }
        abstractC2849l1.m14748y(this);
        return abstractC2849l1;
    }

    /* renamed from: Z */
    private final C2868s m14794Z(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo14605r()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m14602o();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m14601n();
            if (!lockFreeLinkedListNode.mo14605r()) {
                if (lockFreeLinkedListNode instanceof C2868s) {
                    return (C2868s) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof C2864q1) {
                    return null;
                }
            }
        }
    }

    /* renamed from: a0 */
    private final void m14795a0(C2864q1 c2864q1, Throwable th) {
        CompletionHandlerException completionHandlerException;
        m14819c0(th);
        CompletionHandlerException completionHandlerException2 = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) c2864q1.m14600m(); !C2706h.m14200a(lockFreeLinkedListNode, c2864q1); lockFreeLinkedListNode = lockFreeLinkedListNode.m14601n()) {
            if (lockFreeLinkedListNode instanceof AbstractC2803h1) {
                AbstractC2849l1 abstractC2849l1 = (AbstractC2849l1) lockFreeLinkedListNode;
                try {
                    abstractC2849l1.mo14475w(th);
                } catch (Throwable th2) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        C2443b.m13273a(completionHandlerException2, th2);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + abstractC2849l1 + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException2 != null) {
            mo14459R(completionHandlerException2);
        }
        m14783A(th);
    }

    /* renamed from: b0 */
    private final void m14796b0(C2864q1 c2864q1, Throwable th) {
        CompletionHandlerException completionHandlerException;
        CompletionHandlerException completionHandlerException2 = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) c2864q1.m14600m(); !C2706h.m14200a(lockFreeLinkedListNode, c2864q1); lockFreeLinkedListNode = lockFreeLinkedListNode.m14601n()) {
            if (lockFreeLinkedListNode instanceof AbstractC2849l1) {
                AbstractC2849l1 abstractC2849l1 = (AbstractC2849l1) lockFreeLinkedListNode;
                try {
                    abstractC2849l1.mo14475w(th);
                } catch (Throwable th2) {
                    if (completionHandlerException2 == null) {
                        completionHandlerException = null;
                    } else {
                        C2443b.m13273a(completionHandlerException2, th2);
                        completionHandlerException = completionHandlerException2;
                    }
                    if (completionHandlerException == null) {
                        completionHandlerException2 = new CompletionHandlerException("Exception in completion handler " + abstractC2849l1 + " for " + this, th2);
                    }
                }
            }
        }
        if (completionHandlerException2 == null) {
            return;
        }
        mo14459R(completionHandlerException2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.a1] */
    /* renamed from: f0 */
    private final void m14797f0(C2866r0 c2866r0) {
        C2864q1 c2864q1 = new C2864q1();
        if (!c2866r0.isActive()) {
            c2864q1 = new C2757a1(c2864q1);
        }
        C2847l.m14743a(f12663c, this, c2866r0, c2864q1);
    }

    /* renamed from: g0 */
    private final void m14798g0(AbstractC2849l1 abstractC2849l1) {
        abstractC2849l1.m14599i(new C2864q1());
        C2847l.m14743a(f12663c, this, abstractC2849l1, abstractC2849l1.m14601n());
    }

    /* renamed from: j0 */
    private final int m14799j0(Object obj) {
        C2866r0 c2866r0;
        if (!(obj instanceof C2866r0)) {
            if (!(obj instanceof C2757a1)) {
                return 0;
            }
            if (!C2847l.m14743a(f12663c, this, obj, ((C2757a1) obj).mo14468f())) {
                return -1;
            }
            mo14820e0();
            return 1;
        }
        if (((C2866r0) obj).isActive()) {
            return 0;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12663c;
        c2866r0 = C2855n1.f12680g;
        if (!C2847l.m14743a(atomicReferenceFieldUpdater, this, obj, c2866r0)) {
            return -1;
        }
        mo14820e0();
        return 1;
    }

    /* renamed from: k0 */
    private final String m14800k0(Object obj) {
        if (!(obj instanceof b)) {
            return obj instanceof InterfaceC2761b1 ? ((InterfaceC2761b1) obj).isActive() ? "Active" : "New" : obj instanceof C2897w ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        return bVar.m14834e() ? "Cancelling" : bVar.m14835g() ? "Completing" : "Active";
    }

    /* renamed from: m0 */
    public static /* synthetic */ CancellationException m14801m0(C2852m1 c2852m1, Throwable th, String str, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i6 & 1) != 0) {
            str = null;
        }
        return c2852m1.m14823l0(th, str);
    }

    /* renamed from: o0 */
    private final boolean m14804o0(InterfaceC2761b1 interfaceC2761b1, Object obj) {
        if (!C2847l.m14743a(f12663c, this, interfaceC2761b1, C2855n1.m14847g(obj))) {
            return false;
        }
        m14819c0(null);
        mo14461d0(obj);
        m14784E(interfaceC2761b1, obj);
        return true;
    }

    /* renamed from: p0 */
    private final boolean m14805p0(InterfaceC2761b1 interfaceC2761b1, Throwable th) {
        C2864q1 m14791N = m14791N(interfaceC2761b1);
        if (m14791N == null) {
            return false;
        }
        if (!C2847l.m14743a(f12663c, this, interfaceC2761b1, new b(m14791N, false, th))) {
            return false;
        }
        m14795a0(m14791N, th);
        return true;
    }

    /* renamed from: q0 */
    private final Object m14806q0(Object obj, Object obj2) {
        C2840z c2840z;
        C2840z c2840z2;
        if (!(obj instanceof InterfaceC2761b1)) {
            c2840z2 = C2855n1.f12674a;
            return c2840z2;
        }
        if ((!(obj instanceof C2866r0) && !(obj instanceof AbstractC2849l1)) || (obj instanceof C2868s) || (obj2 instanceof C2897w)) {
            return m14808r0((InterfaceC2761b1) obj, obj2);
        }
        if (m14804o0((InterfaceC2761b1) obj, obj2)) {
            return obj2;
        }
        c2840z = C2855n1.f12676c;
        return c2840z;
    }

    /* renamed from: r */
    private final boolean m14807r(Object obj, C2864q1 c2864q1, AbstractC2849l1 abstractC2849l1) {
        int m14608v;
        c cVar = new c(abstractC2849l1, this, obj);
        do {
            m14608v = c2864q1.m14602o().m14608v(abstractC2849l1, c2864q1, cVar);
            if (m14608v == 1) {
                return true;
            }
        } while (m14608v != 2);
        return false;
    }

    /* renamed from: r0 */
    private final Object m14808r0(InterfaceC2761b1 interfaceC2761b1, Object obj) {
        C2840z c2840z;
        C2840z c2840z2;
        C2840z c2840z3;
        C2864q1 m14791N = m14791N(interfaceC2761b1);
        if (m14791N == null) {
            c2840z3 = C2855n1.f12676c;
            return c2840z3;
        }
        b bVar = interfaceC2761b1 instanceof b ? (b) interfaceC2761b1 : null;
        if (bVar == null) {
            bVar = new b(m14791N, false, null);
        }
        synchronized (bVar) {
            if (bVar.m14835g()) {
                c2840z2 = C2855n1.f12674a;
                return c2840z2;
            }
            bVar.m14838j(true);
            if (bVar != interfaceC2761b1 && !C2847l.m14743a(f12663c, this, interfaceC2761b1, bVar)) {
                c2840z = C2855n1.f12676c;
                return c2840z;
            }
            boolean m14834e = bVar.m14834e();
            C2897w c2897w = obj instanceof C2897w ? (C2897w) obj : null;
            if (c2897w != null) {
                bVar.m14832a(c2897w.f12755a);
            }
            Throwable m14833d = true ^ m14834e ? bVar.m14833d() : null;
            C2449h c2449h = C2449h.f11828a;
            if (m14833d != null) {
                m14795a0(m14791N, m14833d);
            }
            C2868s m14788I = m14788I(interfaceC2761b1);
            return (m14788I == null || !m14809s0(bVar, m14788I, obj)) ? m14787H(bVar, obj) : C2855n1.f12675b;
        }
    }

    /* renamed from: s0 */
    private final boolean m14809s0(b bVar, C2868s c2868s, Object obj) {
        while (InterfaceC2800g1.a.m14575d(c2868s.f12691i, false, false, new a(this, bVar, c2868s, obj), 1, null) == C2867r1.f12690c) {
            c2868s = m14794Z(c2868s);
            if (c2868s == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t */
    private final void m14810t(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                C2443b.m13273a(th, th2);
            }
        }
    }

    /* renamed from: z */
    private final Object m14811z(Object obj) {
        C2840z c2840z;
        Object m14806q0;
        C2840z c2840z2;
        do {
            Object m14814P = m14814P();
            if (!(m14814P instanceof InterfaceC2761b1) || ((m14814P instanceof b) && ((b) m14814P).m14835g())) {
                c2840z = C2855n1.f12674a;
                return c2840z;
            }
            m14806q0 = m14806q0(m14814P, new C2897w(m14786G(obj), false, 2, null));
            c2840z2 = C2855n1.f12676c;
        } while (m14806q0 == c2840z2);
        return m14806q0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: B */
    public String mo14458B() {
        return "Job was cancelled";
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    /* renamed from: C */
    public final InterfaceC2865r mo14568C(InterfaceC2888t interfaceC2888t) {
        return (InterfaceC2865r) InterfaceC2800g1.a.m14575d(this, true, false, new C2868s(interfaceC2888t), 2, null);
    }

    /* renamed from: D */
    public boolean m14812D(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m14827w(th) && mo14591L();
    }

    /* renamed from: L */
    public boolean mo14591L() {
        return true;
    }

    /* renamed from: M */
    public boolean mo14592M() {
        return false;
    }

    /* renamed from: O */
    public final InterfaceC2865r m14813O() {
        return (InterfaceC2865r) this._parentHandle;
    }

    /* renamed from: P */
    public final Object m14814P() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof AbstractC2835u)) {
                return obj;
            }
            ((AbstractC2835u) obj).mo14632c(this);
        }
    }

    /* renamed from: Q */
    protected boolean mo14815Q(Throwable th) {
        return false;
    }

    /* renamed from: R */
    public void mo14459R(Throwable th) {
        throw th;
    }

    /* renamed from: S */
    protected final void m14816S(InterfaceC2800g1 interfaceC2800g1) {
        if (interfaceC2800g1 == null) {
            m14822i0(C2867r1.f12690c);
            return;
        }
        interfaceC2800g1.start();
        InterfaceC2865r mo14568C = interfaceC2800g1.mo14568C(this);
        m14822i0(mo14568C);
        if (m14817T()) {
            mo14568C.mo14521a();
            m14822i0(C2867r1.f12690c);
        }
    }

    /* renamed from: T */
    public final boolean m14817T() {
        return !(m14814P() instanceof InterfaceC2761b1);
    }

    /* renamed from: U */
    protected boolean mo14719U() {
        return false;
    }

    /* renamed from: W */
    public final Object m14818W(Object obj) {
        Object m14806q0;
        C2840z c2840z;
        C2840z c2840z2;
        do {
            m14806q0 = m14806q0(m14814P(), obj);
            c2840z = C2855n1.f12674a;
            if (m14806q0 == c2840z) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m14789J(obj));
            }
            c2840z2 = C2855n1.f12676c;
        } while (m14806q0 == c2840z2);
        return m14806q0;
    }

    /* renamed from: Y */
    public String mo14460Y() {
        return C2799g0.m14565a(this);
    }

    /* renamed from: c0 */
    protected void m14819c0(Throwable th) {
    }

    /* renamed from: d0 */
    protected void mo14461d0(Object obj) {
    }

    /* renamed from: e0 */
    protected void mo14820e0() {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r5, InterfaceC3035p<? super R, ? super CoroutineContext.InterfaceC2677a, ? extends R> interfaceC3035p) {
        return (R) InterfaceC2800g1.a.m14573b(this, r5, interfaceC3035p);
    }

    @Override // kotlin.coroutines.CoroutineContext.InterfaceC2677a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.InterfaceC2677a> E get(CoroutineContext.InterfaceC2678b<E> interfaceC2678b) {
        return (E) InterfaceC2800g1.a.m14574c(this, interfaceC2678b);
    }

    @Override // kotlin.coroutines.CoroutineContext.InterfaceC2677a
    public final CoroutineContext.InterfaceC2678b<?> getKey() {
        return InterfaceC2800g1.f12588e;
    }

    /* renamed from: h0 */
    public final void m14821h0(AbstractC2849l1 abstractC2849l1) {
        Object m14814P;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C2866r0 c2866r0;
        do {
            m14814P = m14814P();
            if (!(m14814P instanceof AbstractC2849l1)) {
                if (!(m14814P instanceof InterfaceC2761b1) || ((InterfaceC2761b1) m14814P).mo14468f() == null) {
                    return;
                }
                abstractC2849l1.m14606s();
                return;
            }
            if (m14814P != abstractC2849l1) {
                return;
            }
            atomicReferenceFieldUpdater = f12663c;
            c2866r0 = C2855n1.f12680g;
        } while (!C2847l.m14743a(atomicReferenceFieldUpdater, this, m14814P, c2866r0));
    }

    /* renamed from: i0 */
    public final void m14822i0(InterfaceC2865r interfaceC2865r) {
        this._parentHandle = interfaceC2865r;
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    public boolean isActive() {
        Object m14814P = m14814P();
        return (m14814P instanceof InterfaceC2761b1) && ((InterfaceC2761b1) m14814P).isActive();
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    /* renamed from: l */
    public final InterfaceC2860p0 mo14569l(boolean z5, boolean z6, InterfaceC3031l<? super Throwable, C2449h> interfaceC3031l) {
        AbstractC2849l1 m14793X = m14793X(interfaceC3031l, z5);
        while (true) {
            Object m14814P = m14814P();
            if (m14814P instanceof C2866r0) {
                C2866r0 c2866r0 = (C2866r0) m14814P;
                if (!c2866r0.isActive()) {
                    m14797f0(c2866r0);
                } else if (C2847l.m14743a(f12663c, this, m14814P, m14793X)) {
                    return m14793X;
                }
            } else {
                if (!(m14814P instanceof InterfaceC2761b1)) {
                    if (z6) {
                        C2897w c2897w = m14814P instanceof C2897w ? (C2897w) m14814P : null;
                        interfaceC3031l.invoke(c2897w != null ? c2897w.f12755a : null);
                    }
                    return C2867r1.f12690c;
                }
                C2864q1 mo14468f = ((InterfaceC2761b1) m14814P).mo14468f();
                if (mo14468f != null) {
                    InterfaceC2860p0 interfaceC2860p0 = C2867r1.f12690c;
                    if (z5 && (m14814P instanceof b)) {
                        synchronized (m14814P) {
                            r3 = ((b) m14814P).m14833d();
                            if (r3 == null || ((interfaceC3031l instanceof C2868s) && !((b) m14814P).m14835g())) {
                                if (m14807r(m14814P, mo14468f, m14793X)) {
                                    if (r3 == null) {
                                        return m14793X;
                                    }
                                    interfaceC2860p0 = m14793X;
                                }
                            }
                            C2449h c2449h = C2449h.f11828a;
                        }
                    }
                    if (r3 != null) {
                        if (z6) {
                            interfaceC3031l.invoke(r3);
                        }
                        return interfaceC2860p0;
                    }
                    if (m14807r(m14814P, mo14468f, m14793X)) {
                        return m14793X;
                    }
                } else {
                    if (m14814P == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    m14798g0((AbstractC2849l1) m14814P);
                }
            }
        }
    }

    /* renamed from: l0 */
    protected final CancellationException m14823l0(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            if (str == null) {
                str = mo14458B();
            }
            cancellationException = new JobCancellationException(str, th, this);
        }
        return cancellationException;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC2678b<?> interfaceC2678b) {
        return InterfaceC2800g1.a.m14576e(this, interfaceC2678b);
    }

    /* renamed from: n0 */
    public final String m14824n0() {
        return mo14460Y() + '{' + m14800k0(m14814P()) + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // kotlinx.coroutines.InterfaceC2890t1
    /* renamed from: p */
    public CancellationException mo14825p() {
        CancellationException cancellationException;
        Object m14814P = m14814P();
        if (m14814P instanceof b) {
            cancellationException = ((b) m14814P).m14833d();
        } else if (m14814P instanceof C2897w) {
            cancellationException = ((C2897w) m14814P).f12755a;
        } else {
            if (m14814P instanceof InterfaceC2761b1) {
                throw new IllegalStateException(C2706h.m14211l("Cannot be cancelling child in this state: ", m14814P).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new JobCancellationException(C2706h.m14211l("Parent job is ", m14800k0(m14814P)), cancellationException, this) : cancellationException2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return InterfaceC2800g1.a.m14577f(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    /* renamed from: q */
    public final CancellationException mo14570q() {
        Object m14814P = m14814P();
        if (!(m14814P instanceof b)) {
            if (m14814P instanceof InterfaceC2761b1) {
                throw new IllegalStateException(C2706h.m14211l("Job is still new or active: ", this).toString());
            }
            return m14814P instanceof C2897w ? m14801m0(this, ((C2897w) m14814P).f12755a, null, 1, null) : new JobCancellationException(C2706h.m14211l(C2799g0.m14565a(this), " has completed normally"), null, this);
        }
        Throwable m14833d = ((b) m14814P).m14833d();
        CancellationException m14823l0 = m14833d != null ? m14823l0(m14833d, C2706h.m14211l(C2799g0.m14565a(this), " is cancelling")) : null;
        if (m14823l0 != null) {
            return m14823l0;
        }
        throw new IllegalStateException(C2706h.m14211l("Job is still new or active: ", this).toString());
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    /* renamed from: s */
    public void mo14571s(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(mo14458B(), null, this);
        }
        m14828x(cancellationException);
    }

    @Override // kotlinx.coroutines.InterfaceC2800g1
    public final boolean start() {
        int m14799j0;
        do {
            m14799j0 = m14799j0(m14814P());
            if (m14799j0 == 0) {
                return false;
            }
        } while (m14799j0 != 1);
        return true;
    }

    public String toString() {
        return m14824n0() + '@' + C2799g0.m14566b(this);
    }

    @Override // kotlinx.coroutines.InterfaceC2888t
    /* renamed from: u */
    public final void mo14826u(InterfaceC2890t1 interfaceC2890t1) {
        m14827w(interfaceC2890t1);
    }

    /* renamed from: v */
    protected void mo14720v(Object obj) {
    }

    /* renamed from: w */
    public final boolean m14827w(Object obj) {
        Object obj2;
        C2840z c2840z;
        C2840z c2840z2;
        C2840z c2840z3;
        obj2 = C2855n1.f12674a;
        if (mo14592M() && (obj2 = m14811z(obj)) == C2855n1.f12675b) {
            return true;
        }
        c2840z = C2855n1.f12674a;
        if (obj2 == c2840z) {
            obj2 = m14792V(obj);
        }
        c2840z2 = C2855n1.f12674a;
        if (obj2 == c2840z2 || obj2 == C2855n1.f12675b) {
            return true;
        }
        c2840z3 = C2855n1.f12677d;
        if (obj2 == c2840z3) {
            return false;
        }
        mo14720v(obj2);
        return true;
    }

    /* renamed from: x */
    public void m14828x(Throwable th) {
        m14827w(th);
    }
}
