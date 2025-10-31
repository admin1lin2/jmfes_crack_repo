package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.snackbar.b */
/* loaded from: classes.dex */
class C1812b {

    /* renamed from: e */
    private static C1812b f8642e;

    /* renamed from: a */
    private final Object f8643a = new Object();

    /* renamed from: b */
    private final Handler f8644b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c */
    private c f8645c;

    /* renamed from: d */
    private c f8646d;

    /* renamed from: com.google.android.material.snackbar.b$a */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C1812b.this.m10457d((c) message.obj);
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.b$b */
    interface b {
        /* renamed from: a */
        void m10463a();

        /* renamed from: b */
        void m10464b(int i6);
    }

    /* renamed from: com.google.android.material.snackbar.b$c */
    private static class c {

        /* renamed from: a */
        final WeakReference<b> f8648a;

        /* renamed from: b */
        int f8649b;

        /* renamed from: c */
        boolean f8650c;

        /* renamed from: a */
        boolean m10465a(b bVar) {
            return bVar != null && this.f8648a.get() == bVar;
        }
    }

    private C1812b() {
    }

    /* renamed from: a */
    private boolean m10450a(c cVar, int i6) {
        b bVar = cVar.f8648a.get();
        if (bVar == null) {
            return false;
        }
        this.f8644b.removeCallbacksAndMessages(cVar);
        bVar.m10464b(i6);
        return true;
    }

    /* renamed from: c */
    static C1812b m10451c() {
        if (f8642e == null) {
            f8642e = new C1812b();
        }
        return f8642e;
    }

    /* renamed from: f */
    private boolean m10452f(b bVar) {
        c cVar = this.f8645c;
        return cVar != null && cVar.m10465a(bVar);
    }

    /* renamed from: g */
    private boolean m10453g(b bVar) {
        c cVar = this.f8646d;
        return cVar != null && cVar.m10465a(bVar);
    }

    /* renamed from: l */
    private void m10454l(c cVar) {
        int i6 = cVar.f8649b;
        if (i6 == -2) {
            return;
        }
        if (i6 <= 0) {
            i6 = i6 == -1 ? 1500 : 2750;
        }
        this.f8644b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f8644b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i6);
    }

    /* renamed from: m */
    private void m10455m() {
        c cVar = this.f8646d;
        if (cVar != null) {
            this.f8645c = cVar;
            this.f8646d = null;
            b bVar = cVar.f8648a.get();
            if (bVar != null) {
                bVar.m10463a();
            } else {
                this.f8645c = null;
            }
        }
    }

    /* renamed from: b */
    public void m10456b(b bVar, int i6) {
        c cVar;
        synchronized (this.f8643a) {
            if (m10452f(bVar)) {
                cVar = this.f8645c;
            } else if (m10453g(bVar)) {
                cVar = this.f8646d;
            }
            m10450a(cVar, i6);
        }
    }

    /* renamed from: d */
    void m10457d(c cVar) {
        synchronized (this.f8643a) {
            if (this.f8645c == cVar || this.f8646d == cVar) {
                m10450a(cVar, 2);
            }
        }
    }

    /* renamed from: e */
    public boolean m10458e(b bVar) {
        boolean z5;
        synchronized (this.f8643a) {
            z5 = m10452f(bVar) || m10453g(bVar);
        }
        return z5;
    }

    /* renamed from: h */
    public void m10459h(b bVar) {
        synchronized (this.f8643a) {
            if (m10452f(bVar)) {
                this.f8645c = null;
                if (this.f8646d != null) {
                    m10455m();
                }
            }
        }
    }

    /* renamed from: i */
    public void m10460i(b bVar) {
        synchronized (this.f8643a) {
            if (m10452f(bVar)) {
                m10454l(this.f8645c);
            }
        }
    }

    /* renamed from: j */
    public void m10461j(b bVar) {
        synchronized (this.f8643a) {
            if (m10452f(bVar)) {
                c cVar = this.f8645c;
                if (!cVar.f8650c) {
                    cVar.f8650c = true;
                    this.f8644b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    /* renamed from: k */
    public void m10462k(b bVar) {
        synchronized (this.f8643a) {
            if (m10452f(bVar)) {
                c cVar = this.f8645c;
                if (cVar.f8650c) {
                    cVar.f8650c = false;
                    m10454l(cVar);
                }
            }
        }
    }
}
