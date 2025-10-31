package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.C2847l;

/* renamed from: kotlinx.coroutines.scheduling.n */
/* loaded from: classes.dex */
public final class C2887n {

    /* renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f12738b = AtomicReferenceFieldUpdater.newUpdater(C2887n.class, Object.class, "lastScheduledTask");

    /* renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12739c = AtomicIntegerFieldUpdater.newUpdater(C2887n.class, "producerIndex");

    /* renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12740d = AtomicIntegerFieldUpdater.newUpdater(C2887n.class, "consumerIndex");

    /* renamed from: e */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f12741e = AtomicIntegerFieldUpdater.newUpdater(C2887n.class, "blockingTasksInBuffer");

    /* renamed from: a */
    private final AtomicReferenceArray<AbstractRunnableC2880g> f12742a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    /* renamed from: b */
    public static /* synthetic */ AbstractRunnableC2880g m14912b(C2887n c2887n, AbstractRunnableC2880g abstractRunnableC2880g, boolean z5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return c2887n.m14918a(abstractRunnableC2880g, z5);
    }

    /* renamed from: c */
    private final AbstractRunnableC2880g m14913c(AbstractRunnableC2880g abstractRunnableC2880g) {
        if (abstractRunnableC2880g.f12727f.mo14910b() == 1) {
            f12741e.incrementAndGet(this);
        }
        if (m14919e() == 127) {
            return abstractRunnableC2880g;
        }
        int i6 = this.producerIndex & 127;
        while (this.f12742a.get(i6) != null) {
            Thread.yield();
        }
        this.f12742a.lazySet(i6, abstractRunnableC2880g);
        f12739c.incrementAndGet(this);
        return null;
    }

    /* renamed from: d */
    private final void m14914d(AbstractRunnableC2880g abstractRunnableC2880g) {
        if (abstractRunnableC2880g != null) {
            if (abstractRunnableC2880g.f12727f.mo14910b() == 1) {
                f12741e.decrementAndGet(this);
            }
        }
    }

    /* renamed from: i */
    private final AbstractRunnableC2880g m14915i() {
        AbstractRunnableC2880g andSet;
        while (true) {
            int i6 = this.consumerIndex;
            if (i6 - this.producerIndex == 0) {
                return null;
            }
            int i7 = i6 & 127;
            if (f12740d.compareAndSet(this, i6, i6 + 1) && (andSet = this.f12742a.getAndSet(i7, null)) != null) {
                m14914d(andSet);
                return andSet;
            }
        }
    }

    /* renamed from: j */
    private final boolean m14916j(C2876c c2876c) {
        AbstractRunnableC2880g m14915i = m14915i();
        if (m14915i == null) {
            return false;
        }
        c2876c.m14687a(m14915i);
        return true;
    }

    /* renamed from: m */
    private final long m14917m(C2887n c2887n, boolean z5) {
        AbstractRunnableC2880g abstractRunnableC2880g;
        do {
            abstractRunnableC2880g = (AbstractRunnableC2880g) c2887n.lastScheduledTask;
            if (abstractRunnableC2880g == null) {
                return -2L;
            }
            if (z5) {
                if (!(abstractRunnableC2880g.f12727f.mo14910b() == 1)) {
                    return -2L;
                }
            }
            long mo14906a = C2884k.f12734e.mo14906a() - abstractRunnableC2880g.f12726c;
            long j6 = C2884k.f12730a;
            if (mo14906a < j6) {
                return j6 - mo14906a;
            }
        } while (!C2847l.m14743a(f12738b, c2887n, abstractRunnableC2880g, null));
        m14912b(this, abstractRunnableC2880g, false, 2, null);
        return -1L;
    }

    /* renamed from: a */
    public final AbstractRunnableC2880g m14918a(AbstractRunnableC2880g abstractRunnableC2880g, boolean z5) {
        if (z5) {
            return m14913c(abstractRunnableC2880g);
        }
        AbstractRunnableC2880g abstractRunnableC2880g2 = (AbstractRunnableC2880g) f12738b.getAndSet(this, abstractRunnableC2880g);
        if (abstractRunnableC2880g2 == null) {
            return null;
        }
        return m14913c(abstractRunnableC2880g2);
    }

    /* renamed from: e */
    public final int m14919e() {
        return this.producerIndex - this.consumerIndex;
    }

    /* renamed from: f */
    public final int m14920f() {
        return this.lastScheduledTask != null ? m14919e() + 1 : m14919e();
    }

    /* renamed from: g */
    public final void m14921g(C2876c c2876c) {
        AbstractRunnableC2880g abstractRunnableC2880g = (AbstractRunnableC2880g) f12738b.getAndSet(this, null);
        if (abstractRunnableC2880g != null) {
            c2876c.m14687a(abstractRunnableC2880g);
        }
        while (m14916j(c2876c)) {
        }
    }

    /* renamed from: h */
    public final AbstractRunnableC2880g m14922h() {
        AbstractRunnableC2880g abstractRunnableC2880g = (AbstractRunnableC2880g) f12738b.getAndSet(this, null);
        return abstractRunnableC2880g == null ? m14915i() : abstractRunnableC2880g;
    }

    /* renamed from: k */
    public final long m14923k(C2887n c2887n) {
        int i6 = c2887n.consumerIndex;
        int i7 = c2887n.producerIndex;
        AtomicReferenceArray<AbstractRunnableC2880g> atomicReferenceArray = c2887n.f12742a;
        while (true) {
            if (i6 == i7) {
                break;
            }
            int i8 = i6 & 127;
            if (c2887n.blockingTasksInBuffer == 0) {
                break;
            }
            AbstractRunnableC2880g abstractRunnableC2880g = atomicReferenceArray.get(i8);
            if (abstractRunnableC2880g != null) {
                if ((abstractRunnableC2880g.f12727f.mo14910b() == 1) && C2886m.m14911a(atomicReferenceArray, i8, abstractRunnableC2880g, null)) {
                    f12741e.decrementAndGet(c2887n);
                    m14912b(this, abstractRunnableC2880g, false, 2, null);
                    return -1L;
                }
            }
            i6++;
        }
        return m14917m(c2887n, true);
    }

    /* renamed from: l */
    public final long m14924l(C2887n c2887n) {
        AbstractRunnableC2880g m14915i = c2887n.m14915i();
        if (m14915i == null) {
            return m14917m(c2887n, false);
        }
        m14912b(this, m14915i, false, 2, null);
        return -1L;
    }
}
