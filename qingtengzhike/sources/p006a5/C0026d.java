package p006a5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.C2706h;
import p041f4.C2449h;
import p160x4.C3479d;

/* renamed from: a5.d */
/* loaded from: classes.dex */
public final class C0026d {

    /* renamed from: a */
    private final C0027e f158a;

    /* renamed from: b */
    private final String f159b;

    /* renamed from: c */
    private boolean f160c;

    /* renamed from: d */
    private AbstractC0023a f161d;

    /* renamed from: e */
    private final List<AbstractC0023a> f162e;

    /* renamed from: f */
    private boolean f163f;

    public C0026d(C0027e taskRunner, String name) {
        C2706h.m14205f(taskRunner, "taskRunner");
        C2706h.m14205f(name, "name");
        this.f158a = taskRunner;
        this.f159b = name;
        this.f162e = new ArrayList();
    }

    /* renamed from: j */
    public static /* synthetic */ void m147j(C0026d c0026d, AbstractC0023a abstractC0023a, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = 0;
        }
        c0026d.m156i(abstractC0023a, j6);
    }

    /* renamed from: a */
    public final void m148a() {
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f158a) {
            if (m149b()) {
                this.f158a.m169h(this);
            }
            C2449h c2449h = C2449h.f11828a;
        }
    }

    /* renamed from: b */
    public final boolean m149b() {
        AbstractC0023a abstractC0023a = this.f161d;
        if (abstractC0023a != null) {
            C2706h.m14202c(abstractC0023a);
            if (abstractC0023a.m137a()) {
                this.f163f = true;
            }
        }
        boolean z5 = false;
        for (int size = this.f162e.size() - 1; -1 < size; size--) {
            if (this.f162e.get(size).m137a()) {
                AbstractC0023a abstractC0023a2 = this.f162e.get(size);
                if (C0027e.f164h.m174a().isLoggable(Level.FINE)) {
                    C0024b.m146c(abstractC0023a2, this, "canceled");
                }
                this.f162e.remove(size);
                z5 = true;
            }
        }
        return z5;
    }

    /* renamed from: c */
    public final AbstractC0023a m150c() {
        return this.f161d;
    }

    /* renamed from: d */
    public final boolean m151d() {
        return this.f163f;
    }

    /* renamed from: e */
    public final List<AbstractC0023a> m152e() {
        return this.f162e;
    }

    /* renamed from: f */
    public final String m153f() {
        return this.f159b;
    }

    /* renamed from: g */
    public final boolean m154g() {
        return this.f160c;
    }

    /* renamed from: h */
    public final C0027e m155h() {
        return this.f158a;
    }

    /* renamed from: i */
    public final void m156i(AbstractC0023a task, long j6) {
        C2706h.m14205f(task, "task");
        synchronized (this.f158a) {
            if (!this.f160c) {
                if (m157k(task, j6, false)) {
                    this.f158a.m169h(this);
                }
                C2449h c2449h = C2449h.f11828a;
            } else if (task.m137a()) {
                if (C0027e.f164h.m174a().isLoggable(Level.FINE)) {
                    C0024b.m146c(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C0027e.f164h.m174a().isLoggable(Level.FINE)) {
                    C0024b.m146c(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: k */
    public final boolean m157k(AbstractC0023a task, long j6, boolean z5) {
        StringBuilder sb;
        String str;
        C2706h.m14205f(task, "task");
        task.m141e(this);
        long mo173c = this.f158a.m168g().mo173c();
        long j7 = mo173c + j6;
        int indexOf = this.f162e.indexOf(task);
        if (indexOf != -1) {
            if (task.m139c() <= j7) {
                if (C0027e.f164h.m174a().isLoggable(Level.FINE)) {
                    C0024b.m146c(task, this, "already scheduled");
                }
                return false;
            }
            this.f162e.remove(indexOf);
        }
        task.m143g(j7);
        if (C0027e.f164h.m174a().isLoggable(Level.FINE)) {
            if (z5) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(C0024b.m145b(j7 - mo173c));
            C0024b.m146c(task, this, sb.toString());
        }
        Iterator<AbstractC0023a> it = this.f162e.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            }
            if (it.next().m139c() - mo173c > j6) {
                break;
            }
            i6++;
        }
        if (i6 == -1) {
            i6 = this.f162e.size();
        }
        this.f162e.add(i6, task);
        return i6 == 0;
    }

    /* renamed from: l */
    public final void m158l(AbstractC0023a abstractC0023a) {
        this.f161d = abstractC0023a;
    }

    /* renamed from: m */
    public final void m159m(boolean z5) {
        this.f163f = z5;
    }

    /* renamed from: n */
    public final void m160n() {
        if (C3479d.f14480h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f158a) {
            this.f160c = true;
            if (m149b()) {
                this.f158a.m169h(this);
            }
            C2449h c2449h = C2449h.f11828a;
        }
    }

    public String toString() {
        return this.f159b;
    }
}
