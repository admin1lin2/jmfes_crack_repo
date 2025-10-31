package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C2706h;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.C2799g0;
import kotlinx.coroutines.C2847l;

/* loaded from: classes.dex */
public class LockFreeLinkedListNode {

    /* renamed from: c */
    static final /* synthetic */ AtomicReferenceFieldUpdater f12595c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* renamed from: f */
    static final /* synthetic */ AtomicReferenceFieldUpdater f12596f = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* renamed from: g */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12597g = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    /* renamed from: kotlinx.coroutines.internal.LockFreeLinkedListNode$a */
    public static abstract class AbstractC2807a extends AbstractC2813c<LockFreeLinkedListNode> {

        /* renamed from: b */
        public final LockFreeLinkedListNode f12598b;

        /* renamed from: c */
        public LockFreeLinkedListNode f12599c;

        public AbstractC2807a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f12598b = lockFreeLinkedListNode;
        }

        @Override // kotlinx.coroutines.internal.AbstractC2813c
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo14609d(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            boolean z5 = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = z5 ? this.f12598b : this.f12599c;
            if (lockFreeLinkedListNode2 != null && C2847l.m14743a(LockFreeLinkedListNode.f12595c, lockFreeLinkedListNode, this, lockFreeLinkedListNode2) && z5) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f12598b;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = this.f12599c;
                C2706h.m14202c(lockFreeLinkedListNode4);
                lockFreeLinkedListNode3.m14596l(lockFreeLinkedListNode4);
            }
        }
    }

    /* renamed from: kotlinx.coroutines.internal.LockFreeLinkedListNode$b */
    public static final class C2808b extends AbstractC2835u {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (kotlinx.coroutines.C2847l.m14743a(kotlinx.coroutines.internal.LockFreeLinkedListNode.f12595c, r3, r2, ((kotlinx.coroutines.internal.C2836v) r4).f12650a) != false) goto L30;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final kotlinx.coroutines.internal.LockFreeLinkedListNode m14594j(kotlinx.coroutines.internal.AbstractC2835u r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = r7._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = 0
            r2 = r0
        L6:
            r3 = r1
        L7:
            java.lang.Object r4 = r2._next
            if (r4 != r7) goto L18
            if (r0 != r2) goto Le
            return r2
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.LockFreeLinkedListNode.f12596f
            boolean r0 = kotlinx.coroutines.C2847l.m14743a(r1, r7, r0, r2)
            if (r0 != 0) goto L17
            goto L0
        L17:
            return r2
        L18:
            boolean r5 = r7.mo14605r()
            if (r5 == 0) goto L1f
            return r1
        L1f:
            if (r4 != r8) goto L22
            return r2
        L22:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.AbstractC2835u
            if (r5 == 0) goto L38
            if (r8 == 0) goto L32
            r0 = r4
            kotlinx.coroutines.internal.u r0 = (kotlinx.coroutines.internal.AbstractC2835u) r0
            boolean r0 = r8.m14715b(r0)
            if (r0 == 0) goto L32
            return r1
        L32:
            kotlinx.coroutines.internal.u r4 = (kotlinx.coroutines.internal.AbstractC2835u) r4
            r4.mo14632c(r2)
            goto L0
        L38:
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.C2836v
            if (r5 == 0) goto L52
            if (r3 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.LockFreeLinkedListNode.f12595c
            kotlinx.coroutines.internal.v r4 = (kotlinx.coroutines.internal.C2836v) r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = r4.f12650a
            boolean r2 = kotlinx.coroutines.C2847l.m14743a(r5, r3, r2, r4)
            if (r2 != 0) goto L4b
            goto L0
        L4b:
            r2 = r3
            goto L6
        L4d:
            java.lang.Object r2 = r2._prev
            kotlinx.coroutines.internal.LockFreeLinkedListNode r2 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r2
            goto L7
        L52:
            r3 = r4
            kotlinx.coroutines.internal.LockFreeLinkedListNode r3 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.m14594j(kotlinx.coroutines.internal.u):kotlinx.coroutines.internal.LockFreeLinkedListNode");
    }

    /* renamed from: k */
    private final LockFreeLinkedListNode m14595k(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo14605r()) {
            lockFreeLinkedListNode = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
        }
        return lockFreeLinkedListNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final void m14596l(LockFreeLinkedListNode lockFreeLinkedListNode) {
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        do {
            lockFreeLinkedListNode2 = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
            if (m14600m() != lockFreeLinkedListNode) {
                return;
            }
        } while (!C2847l.m14743a(f12596f, lockFreeLinkedListNode, lockFreeLinkedListNode2, this));
        if (mo14605r()) {
            lockFreeLinkedListNode.m14594j(null);
        }
    }

    /* renamed from: u */
    private final C2836v m14597u() {
        C2836v c2836v = (C2836v) this._removedRef;
        if (c2836v != null) {
            return c2836v;
        }
        C2836v c2836v2 = new C2836v(this);
        f12597g.lazySet(this, c2836v2);
        return c2836v2;
    }

    /* renamed from: h */
    public final boolean m14598h(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2) {
        f12596f.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12595c;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        if (!C2847l.m14743a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, lockFreeLinkedListNode)) {
            return false;
        }
        lockFreeLinkedListNode.m14596l(lockFreeLinkedListNode2);
        return true;
    }

    /* renamed from: i */
    public final boolean m14599i(LockFreeLinkedListNode lockFreeLinkedListNode) {
        f12596f.lazySet(lockFreeLinkedListNode, this);
        f12595c.lazySet(lockFreeLinkedListNode, this);
        while (m14600m() == this) {
            if (C2847l.m14743a(f12595c, this, this, lockFreeLinkedListNode)) {
                lockFreeLinkedListNode.m14596l(this);
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final Object m14600m() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof AbstractC2835u)) {
                return obj;
            }
            ((AbstractC2835u) obj).mo14632c(this);
        }
    }

    /* renamed from: n */
    public final LockFreeLinkedListNode m14601n() {
        return C2828n.m14686b(m14600m());
    }

    /* renamed from: o */
    public final LockFreeLinkedListNode m14602o() {
        LockFreeLinkedListNode m14594j = m14594j(null);
        return m14594j == null ? m14595k((LockFreeLinkedListNode) this._prev) : m14594j;
    }

    /* renamed from: p */
    public final void m14603p() {
        ((C2836v) m14600m()).f12650a.m14604q();
    }

    /* renamed from: q */
    public final void m14604q() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this;
        while (true) {
            Object m14600m = lockFreeLinkedListNode.m14600m();
            if (!(m14600m instanceof C2836v)) {
                lockFreeLinkedListNode.m14594j(null);
                return;
            }
            lockFreeLinkedListNode = ((C2836v) m14600m).f12650a;
        }
    }

    /* renamed from: r */
    public boolean mo14605r() {
        return m14600m() instanceof C2836v;
    }

    /* renamed from: s */
    public boolean m14606s() {
        return m14607t() == null;
    }

    /* renamed from: t */
    public final LockFreeLinkedListNode m14607t() {
        Object m14600m;
        LockFreeLinkedListNode lockFreeLinkedListNode;
        do {
            m14600m = m14600m();
            if (m14600m instanceof C2836v) {
                return ((C2836v) m14600m).f12650a;
            }
            if (m14600m == this) {
                return (LockFreeLinkedListNode) m14600m;
            }
            lockFreeLinkedListNode = (LockFreeLinkedListNode) m14600m;
        } while (!C2847l.m14743a(f12595c, this, m14600m, lockFreeLinkedListNode.m14597u()));
        lockFreeLinkedListNode.m14594j(null);
        return null;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
            public Object get() {
                return C2799g0.m14565a(this.receiver);
            }
        } + '@' + C2799g0.m14566b(this);
    }

    /* renamed from: v */
    public final int m14608v(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, AbstractC2807a abstractC2807a) {
        f12596f.lazySet(lockFreeLinkedListNode, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f12595c;
        atomicReferenceFieldUpdater.lazySet(lockFreeLinkedListNode, lockFreeLinkedListNode2);
        abstractC2807a.f12599c = lockFreeLinkedListNode2;
        if (C2847l.m14743a(atomicReferenceFieldUpdater, this, lockFreeLinkedListNode2, abstractC2807a)) {
            return abstractC2807a.mo14632c(this) == null ? 1 : 2;
        }
        return 0;
    }
}
