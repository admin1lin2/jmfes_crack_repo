package p080l1;

import java.util.Queue;
import p169z1.C3502g;
import p169z1.C3506k;

/* renamed from: l1.m */
/* loaded from: classes.dex */
public class C2923m<A, B> {

    /* renamed from: a */
    private final C3502g<b<A>, B> f12810a;

    /* renamed from: l1.m$a */
    class a extends C3502g<b<A>, B> {
        a(long j6) {
            super(j6);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p169z1.C3502g
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo13785j(b<A> bVar, B b6) {
            bVar.m15016c();
        }
    }

    /* renamed from: l1.m$b */
    static final class b<A> {

        /* renamed from: d */
        private static final Queue<b<?>> f12812d = C3506k.m17343e(0);

        /* renamed from: a */
        private int f12813a;

        /* renamed from: b */
        private int f12814b;

        /* renamed from: c */
        private A f12815c;

        private b() {
        }

        /* renamed from: a */
        static <A> b<A> m15014a(A a6, int i6, int i7) {
            b<A> bVar;
            Queue<b<?>> queue = f12812d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.m15015b(a6, i6, i7);
            return bVar;
        }

        /* renamed from: b */
        private void m15015b(A a6, int i6, int i7) {
            this.f12815c = a6;
            this.f12814b = i6;
            this.f12813a = i7;
        }

        /* renamed from: c */
        public void m15016c() {
            Queue<b<?>> queue = f12812d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f12814b == bVar.f12814b && this.f12813a == bVar.f12813a && this.f12815c.equals(bVar.f12815c);
        }

        public int hashCode() {
            return (((this.f12813a * 31) + this.f12814b) * 31) + this.f12815c.hashCode();
        }
    }

    public C2923m(long j6) {
        this.f12810a = new a(j6);
    }

    /* renamed from: a */
    public B m15011a(A a6, int i6, int i7) {
        b<A> m15014a = b.m15014a(a6, i6, i7);
        B m17326g = this.f12810a.m17326g(m15014a);
        m15014a.m15016c();
        return m17326g;
    }

    /* renamed from: b */
    public void m15012b(A a6, int i6, int i7, B b6) {
        this.f12810a.m17328k(b.m15014a(a6, i6, i7), b6);
    }
}
