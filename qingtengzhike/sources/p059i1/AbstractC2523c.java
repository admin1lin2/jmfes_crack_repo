package p059i1;

import java.util.Queue;
import p059i1.InterfaceC2533m;
import p169z1.C3506k;

/* renamed from: i1.c */
/* loaded from: classes.dex */
abstract class AbstractC2523c<T extends InterfaceC2533m> {

    /* renamed from: a */
    private final Queue<T> f11943a = C3506k.m17343e(20);

    AbstractC2523c() {
    }

    /* renamed from: a */
    abstract T mo13420a();

    /* renamed from: b */
    T m13421b() {
        T poll = this.f11943a.poll();
        return poll == null ? mo13420a() : poll;
    }

    /* renamed from: c */
    public void m13422c(T t5) {
        if (this.f11943a.size() < 20) {
            this.f11943a.offer(t5);
        }
    }
}
