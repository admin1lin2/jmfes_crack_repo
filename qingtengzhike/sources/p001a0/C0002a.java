package p001a0;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p071k.C2613g;

/* renamed from: a0.a */
/* loaded from: classes.dex */
class C0002a {

    /* renamed from: g */
    public static final ThreadLocal<C0002a> f2g = new ThreadLocal<>();

    /* renamed from: d */
    private c f6d;

    /* renamed from: a */
    private final C2613g<b, Long> f3a = new C2613g<>();

    /* renamed from: b */
    final ArrayList<b> f4b = new ArrayList<>();

    /* renamed from: c */
    private final a f5c = new a();

    /* renamed from: e */
    long f7e = 0;

    /* renamed from: f */
    private boolean f8f = false;

    /* renamed from: a0.a$a */
    class a {
        a() {
        }

        /* renamed from: a */
        void m11a() {
            C0002a.this.f7e = SystemClock.uptimeMillis();
            C0002a c0002a = C0002a.this;
            c0002a.m8c(c0002a.f7e);
            if (C0002a.this.f4b.size() > 0) {
                C0002a.this.m9e().mo13a();
            }
        }
    }

    /* renamed from: a0.a$b */
    interface b {
        /* renamed from: a */
        boolean mo12a(long j6);
    }

    /* renamed from: a0.a$c */
    static abstract class c {

        /* renamed from: a */
        final a f10a;

        c(a aVar) {
            this.f10a = aVar;
        }

        /* renamed from: a */
        abstract void mo13a();
    }

    /* renamed from: a0.a$d */
    private static class d extends c {

        /* renamed from: b */
        private final Choreographer f11b;

        /* renamed from: c */
        private final Choreographer.FrameCallback f12c;

        /* renamed from: a0.a$d$a */
        class a implements Choreographer.FrameCallback {
            a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j6) {
                d.this.f10a.m11a();
            }
        }

        d(a aVar) {
            super(aVar);
            this.f11b = Choreographer.getInstance();
            this.f12c = new a();
        }

        @Override // p001a0.C0002a.c
        /* renamed from: a */
        void mo13a() {
            this.f11b.postFrameCallback(this.f12c);
        }
    }

    C0002a() {
    }

    /* renamed from: b */
    private void m4b() {
        if (this.f8f) {
            for (int size = this.f4b.size() - 1; size >= 0; size--) {
                if (this.f4b.get(size) == null) {
                    this.f4b.remove(size);
                }
            }
            this.f8f = false;
        }
    }

    /* renamed from: d */
    public static C0002a m5d() {
        ThreadLocal<C0002a> threadLocal = f2g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C0002a());
        }
        return threadLocal.get();
    }

    /* renamed from: f */
    private boolean m6f(b bVar, long j6) {
        Long l6 = this.f3a.get(bVar);
        if (l6 == null) {
            return true;
        }
        if (l6.longValue() >= j6) {
            return false;
        }
        this.f3a.remove(bVar);
        return true;
    }

    /* renamed from: a */
    public void m7a(b bVar, long j6) {
        if (this.f4b.size() == 0) {
            m9e().mo13a();
        }
        if (!this.f4b.contains(bVar)) {
            this.f4b.add(bVar);
        }
        if (j6 > 0) {
            this.f3a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j6));
        }
    }

    /* renamed from: c */
    void m8c(long j6) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i6 = 0; i6 < this.f4b.size(); i6++) {
            b bVar = this.f4b.get(i6);
            if (bVar != null && m6f(bVar, uptimeMillis)) {
                bVar.mo12a(j6);
            }
        }
        m4b();
    }

    /* renamed from: e */
    c m9e() {
        if (this.f6d == null) {
            this.f6d = new d(this.f5c);
        }
        return this.f6d;
    }

    /* renamed from: g */
    public void m10g(b bVar) {
        this.f3a.remove(bVar);
        int indexOf = this.f4b.indexOf(bVar);
        if (indexOf >= 0) {
            this.f4b.set(indexOf, null);
            this.f8f = true;
        }
    }
}
