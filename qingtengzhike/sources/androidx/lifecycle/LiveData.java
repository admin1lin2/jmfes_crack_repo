package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import p050h.C2484a;
import p057i.C2519b;

/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: k */
    static final Object f4279k = new Object();

    /* renamed from: a */
    final Object f4280a = new Object();

    /* renamed from: b */
    private C2519b<InterfaceC0998t<? super T>, LiveData<T>.AbstractC0961c> f4281b = new C2519b<>();

    /* renamed from: c */
    int f4282c = 0;

    /* renamed from: d */
    private boolean f4283d;

    /* renamed from: e */
    private volatile Object f4284e;

    /* renamed from: f */
    volatile Object f4285f;

    /* renamed from: g */
    private int f4286g;

    /* renamed from: h */
    private boolean f4287h;

    /* renamed from: i */
    private boolean f4288i;

    /* renamed from: j */
    private final Runnable f4289j;

    class LifecycleBoundObserver extends LiveData<T>.AbstractC0961c implements InterfaceC0990l {

        /* renamed from: i */
        final InterfaceC0992n f4290i;

        LifecycleBoundObserver(InterfaceC0992n interfaceC0992n, InterfaceC0998t<? super T> interfaceC0998t) {
            super(interfaceC0998t);
            this.f4290i = interfaceC0992n;
        }

        @Override // androidx.lifecycle.InterfaceC0990l
        /* renamed from: d */
        public void mo217d(InterfaceC0992n interfaceC0992n, Lifecycle.Event event) {
            Lifecycle.State mo5222b = this.f4290i.mo200a().mo5222b();
            if (mo5222b == Lifecycle.State.DESTROYED) {
                LiveData.this.mo5234i(this.f4294c);
                return;
            }
            Lifecycle.State state = null;
            while (state != mo5222b) {
                m5239e(mo5238k());
                state = mo5222b;
                mo5222b = this.f4290i.mo200a().mo5222b();
            }
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0961c
        /* renamed from: i */
        void mo5236i() {
            this.f4290i.mo200a().mo5223c(this);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0961c
        /* renamed from: j */
        boolean mo5237j(InterfaceC0992n interfaceC0992n) {
            return this.f4290i == interfaceC0992n;
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0961c
        /* renamed from: k */
        boolean mo5238k() {
            return this.f4290i.mo200a().mo5222b().isAtLeast(Lifecycle.State.STARTED);
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$a */
    class RunnableC0959a implements Runnable {
        RunnableC0959a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f4280a) {
                obj = LiveData.this.f4285f;
                LiveData.this.f4285f = LiveData.f4279k;
            }
            LiveData.this.mo5235j(obj);
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$b */
    private class C0960b extends LiveData<T>.AbstractC0961c {
        C0960b(InterfaceC0998t<? super T> interfaceC0998t) {
            super(interfaceC0998t);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC0961c
        /* renamed from: k */
        boolean mo5238k() {
            return true;
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$c */
    private abstract class AbstractC0961c {

        /* renamed from: c */
        final InterfaceC0998t<? super T> f4294c;

        /* renamed from: f */
        boolean f4295f;

        /* renamed from: g */
        int f4296g = -1;

        AbstractC0961c(InterfaceC0998t<? super T> interfaceC0998t) {
            this.f4294c = interfaceC0998t;
        }

        /* renamed from: e */
        void m5239e(boolean z5) {
            if (z5 == this.f4295f) {
                return;
            }
            this.f4295f = z5;
            LiveData.this.m5228b(z5 ? 1 : -1);
            if (this.f4295f) {
                LiveData.this.m5229d(this);
            }
        }

        /* renamed from: i */
        void mo5236i() {
        }

        /* renamed from: j */
        boolean mo5237j(InterfaceC0992n interfaceC0992n) {
            return false;
        }

        /* renamed from: k */
        abstract boolean mo5238k();
    }

    public LiveData() {
        Object obj = f4279k;
        this.f4285f = obj;
        this.f4289j = new RunnableC0959a();
        this.f4284e = obj;
        this.f4286g = -1;
    }

    /* renamed from: a */
    static void m5226a(String str) {
        if (C2484a.m13345d().mo13347b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* renamed from: c */
    private void m5227c(LiveData<T>.AbstractC0961c abstractC0961c) {
        if (abstractC0961c.f4295f) {
            if (!abstractC0961c.mo5238k()) {
                abstractC0961c.m5239e(false);
                return;
            }
            int i6 = abstractC0961c.f4296g;
            int i7 = this.f4286g;
            if (i6 >= i7) {
                return;
            }
            abstractC0961c.f4296g = i7;
            abstractC0961c.f4294c.mo4961a((Object) this.f4284e);
        }
    }

    /* renamed from: b */
    void m5228b(int i6) {
        int i7 = this.f4282c;
        this.f4282c = i6 + i7;
        if (this.f4283d) {
            return;
        }
        this.f4283d = true;
        while (true) {
            try {
                int i8 = this.f4282c;
                if (i7 == i8) {
                    return;
                }
                boolean z5 = i7 == 0 && i8 > 0;
                boolean z6 = i7 > 0 && i8 == 0;
                if (z5) {
                    mo5232g();
                } else if (z6) {
                    mo5233h();
                }
                i7 = i8;
            } finally {
                this.f4283d = false;
            }
        }
    }

    /* renamed from: d */
    void m5229d(LiveData<T>.AbstractC0961c abstractC0961c) {
        if (this.f4287h) {
            this.f4288i = true;
            return;
        }
        this.f4287h = true;
        do {
            this.f4288i = false;
            if (abstractC0961c != null) {
                m5227c(abstractC0961c);
                abstractC0961c = null;
            } else {
                C2519b<InterfaceC0998t<? super T>, LiveData<T>.AbstractC0961c>.d m13405c = this.f4281b.m13405c();
                while (m13405c.hasNext()) {
                    m5227c((AbstractC0961c) m13405c.next().getValue());
                    if (this.f4288i) {
                        break;
                    }
                }
            }
        } while (this.f4288i);
        this.f4287h = false;
    }

    /* renamed from: e */
    public void m5230e(InterfaceC0992n interfaceC0992n, InterfaceC0998t<? super T> interfaceC0998t) {
        m5226a("observe");
        if (interfaceC0992n.mo200a().mo5222b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC0992n, interfaceC0998t);
        LiveData<T>.AbstractC0961c mo13401f = this.f4281b.mo13401f(interfaceC0998t, lifecycleBoundObserver);
        if (mo13401f != null && !mo13401f.mo5237j(interfaceC0992n)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (mo13401f != null) {
            return;
        }
        interfaceC0992n.mo200a().mo5221a(lifecycleBoundObserver);
    }

    /* renamed from: f */
    public void m5231f(InterfaceC0998t<? super T> interfaceC0998t) {
        m5226a("observeForever");
        C0960b c0960b = new C0960b(interfaceC0998t);
        LiveData<T>.AbstractC0961c mo13401f = this.f4281b.mo13401f(interfaceC0998t, c0960b);
        if (mo13401f instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (mo13401f != null) {
            return;
        }
        c0960b.m5239e(true);
    }

    /* renamed from: g */
    protected void mo5232g() {
    }

    /* renamed from: h */
    protected void mo5233h() {
    }

    /* renamed from: i */
    public void mo5234i(InterfaceC0998t<? super T> interfaceC0998t) {
        m5226a("removeObserver");
        LiveData<T>.AbstractC0961c mo13402g = this.f4281b.mo13402g(interfaceC0998t);
        if (mo13402g == null) {
            return;
        }
        mo13402g.mo5236i();
        mo13402g.m5239e(false);
    }

    /* renamed from: j */
    protected void mo5235j(T t5) {
        m5226a("setValue");
        this.f4286g++;
        this.f4284e = t5;
        m5229d(null);
    }
}
