package p066j1;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p169z1.C3505j;

/* renamed from: j1.c */
/* loaded from: classes.dex */
final class C2593c {

    /* renamed from: a */
    private final Map<String, a> f12203a = new HashMap();

    /* renamed from: b */
    private final b f12204b = new b();

    /* renamed from: j1.c$a */
    private static class a {

        /* renamed from: a */
        final Lock f12205a = new ReentrantLock();

        /* renamed from: b */
        int f12206b;

        a() {
        }
    }

    /* renamed from: j1.c$b */
    private static class b {

        /* renamed from: a */
        private final Queue<a> f12207a = new ArrayDeque();

        b() {
        }

        /* renamed from: a */
        a m13775a() {
            a poll;
            synchronized (this.f12207a) {
                poll = this.f12207a.poll();
            }
            return poll == null ? new a() : poll;
        }

        /* renamed from: b */
        void m13776b(a aVar) {
            synchronized (this.f12207a) {
                if (this.f12207a.size() < 10) {
                    this.f12207a.offer(aVar);
                }
            }
        }
    }

    C2593c() {
    }

    /* renamed from: a */
    void m13773a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f12203a.get(str);
            if (aVar == null) {
                aVar = this.f12204b.m13775a();
                this.f12203a.put(str, aVar);
            }
            aVar.f12206b++;
        }
        aVar.f12205a.lock();
    }

    /* renamed from: b */
    void m13774b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) C3505j.m17337d(this.f12203a.get(str));
            int i6 = aVar.f12206b;
            if (i6 < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f12206b);
            }
            int i7 = i6 - 1;
            aVar.f12206b = i7;
            if (i7 == 0) {
                a remove = this.f12203a.remove(str);
                if (!remove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                }
                this.f12204b.m13776b(remove);
            }
        }
        aVar.f12205a.unlock();
    }
}
